package nso.farm;
import com.sun.net.httpserver.*;
import java.io.*;
import java.net.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.Pattern;
import nso.poc.common.Json;
/** Authenticated loopback HTTP/SSE front end. No dependencies beyond JDK 21. */
public final class FarmDaemon implements AutoCloseable {
    private final HttpServer http;
    private final SlotManager manager;
    private final ModStore mods;
    private final Accounts accounts;
    private final Dashboard dashboard;
    private final Semaphore batch=new Semaphore(1);
    private final Set<String> pendingStarts=new HashSet<>();
    private void stopSlot(String id)throws Exception{
        synchronized(pendingStarts){pendingStarts.remove(id);manager.stop(id);}
    }
    private final Users users;
    private final Notifier notifier;
    private final String token,origin;
    /** Read-only token, or null when the viewer role is off. */
    private final String viewerToken;
    private final RemoteAccess remote;
    private final Set<String> allowedHosts,allowedOrigins;
    private final boolean fake;
    private final P5Policy p5;
    private final boolean live;
    private final ScheduledExecutorService supervisor=Executors.newSingleThreadScheduledExecutor();
    /** Separate thread: ps/lsof must never delay the slot supervisor tick. */
    private final ScheduledExecutorService metrics=Executors.newSingleThreadScheduledExecutor(r->{Thread t=new Thread(r,"farm-soak-metrics");t.setDaemon(true);return t;});
    /** SSE (4+6+6) + video streams (6) leave 6 threads for the API. */
    private final ExecutorService executor=new ThreadPoolExecutor(28,28,30,TimeUnit.SECONDS,new ArrayBlockingQueue<>(64));
    private final Semaphore streams=new Semaphore(4),viewerStreams=new Semaphore(6),playerStreams=new Semaphore(6),frameStreams=new Semaphore(6);
    private final FileChannel lockChannel;
    private final FileLock lock;
    private volatile boolean closed;
    public FarmDaemon(Path root,int port,boolean fake)throws Exception {
        this(root,port,fake,Secrets.forPlatform(root));
    }
    FarmDaemon(Path root,int port,boolean fake,Secrets secrets)throws Exception {
        this(root,port,fake,secrets,null);
    }
    FarmDaemon(Path root,int port,boolean fake,Secrets secrets,Path approvedPolicyFile)throws Exception {
        this(root,port,fake,secrets,approvedPolicyFile,false,LIVE_DNS);
    }
    /** Resolves a catalog host in the daemon, which owns the egress relay; workers stay INET-denied and never resolve. */
    interface Resolver { String ipv4(String host)throws Exception; }
    static final Resolver LIVE_DNS=host->{
        try{
            for(InetAddress a:InetAddress.getAllByName(host))if(a instanceof Inet4Address)return a.getHostAddress();
        }catch(UnknownHostException failed){/* reported below */}
        throw new IllegalStateException("SERVER_DNS_FAILED");
    };
    /**
     * Re-pinned on every (re)start: catalog server only, credentials present. No approval file or window. A "shared"
     * slot goes direct to the server IP resolved here; a proxy slot goes through its SOCKS5 proxy, whose host alone is
     * resolved here, while the game host is resolved by the proxy. A proxy slot never gets a direct policy.
     */
    static SlotManager.StartPolicy liveStartPolicy(Path dir,Secrets secrets,Resolver resolver) {
        return liveStartPolicy(dir,secrets,resolver,dir.resolveSibling("proxies.json"));
    }
    static SlotManager.StartPolicy liveStartPolicy(Path dir,Secrets secrets,Resolver resolver,Path proxyPool) {
        return liveStartPolicy(dir,secrets,resolver,proxyPool,null);
    }
    static SlotManager.StartPolicy liveStartPolicy(Path dir,Secrets secrets,Resolver resolver,Path proxyPool,ModStore mods) {
        return profile->{
            String slot=Data.str(profile,"slot");
            Map<String,Object> server=P5Policy.catalogServer(Data.str(Data.section(profile,"account"),"server"));
            if(!secrets.has(Profiles.secretRef(profile)))throw new IllegalStateException("CREDENTIALS_REQUIRED");
            String modId=Data.str(Data.section(profile,"game"),"mod");
            String gameSha=modId.isEmpty()?nso.poc.launcher.NsoPoc.PINNED.get("game.jar"):(mods==null?throwMissingMod():mods.resolve(modId).sha256());
            String group=Data.str(Data.section(profile,"network"),"group");
            P5Policy policy;
            if(group.equals("shared"))policy=P5Policy.live(slot,profile,server,resolver.ipv4(Data.str(server,"host")),gameSha);
            else {
                Map<String,Object> pool=Files.exists(proxyPool)?Data.object(Files.readString(proxyPool)):Map.of();
                if(!(pool.get(group) instanceof Map<?,?>))throw new IllegalStateException("PROXY_NOT_FOUND");
                Map<String,Object> proxy=Data.map(pool.get(group));
                if(!Data.str(proxy,"username").isEmpty()&&!secrets.has(group))throw new IllegalStateException("PROXY_CREDENTIALS_REQUIRED");
                String proxyIp;
                try{proxyIp=resolver.ipv4(Data.str(proxy,"host"));}catch(Exception unresolved){throw new IllegalStateException("PROXY_DNS_FAILED");}
                policy=P5Policy.liveProxy(slot,profile,server,group,proxy,proxyIp,gameSha);
            }
            policy.checkProfile(profile);
            policy.save(dir.resolve("slot-"+slot+".json"));
        };
    }
    private static String throwMissingMod(){throw new IllegalStateException("MOD_NOT_FOUND");}
    FarmDaemon(Path root,int port,boolean fake,Secrets secrets,Path approvedPolicyFile,boolean live,Resolver resolver)throws Exception {
        this(root,port,fake,secrets,approvedPolicyFile,live,resolver,RemoteAccess.LOCAL);
    }
    FarmDaemon(Path root,int port,boolean fake,Secrets secrets,Path approvedPolicyFile,boolean live,Resolver resolver,RemoteAccess remote)throws Exception {
        this(root,port,fake,secrets,approvedPolicyFile,live,resolver,remote,java.time.ZoneId.systemDefault());
    }
    FarmDaemon(Path root,int port,boolean fake,Secrets secrets,Path approvedPolicyFile,boolean live,Resolver resolver,RemoteAccess remote,java.time.ZoneId zone)throws Exception {
        dashboard=new Dashboard(root);
        this.remote=remote;
        this.fake=fake;
        this.live=live&&!fake;
        if(this.live&&approvedPolicyFile!=null)throw new IllegalArgumentException("LIVE_MODE_TAKES_NO_POLICY");
        p5=approvedPolicyFile==null?null:P5Policy.read(approvedPolicyFile);
        if(p5!=null)p5.requireApproved();
        Data.privateDir(root);
        lockChannel=FileChannel.open(root.resolve("daemon.lock"),StandardOpenOption.CREATE,StandardOpenOption.WRITE);
        lock=lockChannel.tryLock();
        if(lock==null)throw new IllegalStateException("DAEMON_ALREADY_RUNNING");
        String adminToken,readOnlyToken=null;
        try{
            adminToken=RemoteAccess.token(root.resolve("token"),remote.keepToken());
            if(remote.viewer())readOnlyToken=RemoteAccess.token(root.resolve("viewer-token"),remote.keepToken());
            else Files.deleteIfExists(root.resolve("viewer-token"));
        }catch(Exception refused){
            lock.release();lockChannel.close();
            throw refused;
        }
        token=adminToken;viewerToken=readOnlyToken;
        // Short, private UDS paths, with a distinct namespace per persistent state directory.
        String namespace=HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(root.toAbsolutePath().toString().getBytes(StandardCharsets.UTF_8))).substring(0,10);
        Path work=nso.poc.common.Platform.runtimeRoot().resolve("farm-"+namespace);
        Data.privateDir(work);
        Path livePolicies=root.resolve("live-policy");
        mods=new ModStore(root);
        users=new Users(root);
        SlotManager.StartPolicy liveCheck=liveStartPolicy(livePolicies,secrets,resolver,root.resolve("proxies.json"),mods);
        manager=new SlotManager(root,id->new ProcessWorker(work.resolve(id),fake,p5!=null||this.live,this.live?livePolicies.resolve("slot-"+id+".json"):approvedPolicyFile,secrets),secrets,fake,System::currentTimeMillis,profile->{
            if(fake)return;
            if(this.live){liveCheck.check(profile);return;}
            if(p5==null)throw new IllegalStateException("NETWORK_GATE_P5");
            p5.checkProfile(profile);
            Map<String,Object> endpoint=Map.of("name",p5.data().get("server"),"host",p5.host(),"port",p5.port());
            if(!P5Evidence.endpointVerified(root,endpoint))throw new IllegalStateException("SERVER_OWNERSHIP_UNVERIFIED");
            if(p5.profileApprovalRequired()&&!P5Evidence.secondaryAccount(root,profile))throw new IllegalStateException("SECONDARY_ACCOUNT_CONFIRMATION_REQUIRED");
            if(!secrets.has(Profiles.secretRef(profile)))throw new IllegalStateException("CREDENTIALS_REQUIRED");
        });
        accounts=new Accounts(root,secrets,manager.serverNames());
        manager.mods(mods);
        manager.accounts(accounts);
        manager.live(this.live);
        manager.zone(zone);
        notifier=new Notifier(root,secrets,zone);manager.eventSink(notifier::offer);
        http=HttpServer.create(new InetSocketAddress("127.0.0.1",port),32);
        origin="http://127.0.0.1:"+http.getAddress().getPort();
        Set<String> hosts=new LinkedHashSet<>(List.of("127.0.0.1:"+port(),"localhost:"+port())),origins=new LinkedHashSet<>(List.of(origin,"http://localhost:"+port()));
        for(String o:remote.publicOrigins()){origins.add(o);hosts.add(RemoteAccess.authority(o));}
        allowedHosts=Set.copyOf(hosts);allowedOrigins=Set.copyOf(origins);
        http.setExecutor(executor);
        http.createContext("/",this::handle);
        var expired=new java.util.concurrent.atomic.AtomicBoolean();
        manager.stableTimer(send->supervisor.schedule(()->{
            if(!closed&&(p5==null||java.time.Instant.now().isBefore(p5.deadline())))send.run();
        },1500,TimeUnit.MILLISECONDS));
        supervisor.scheduleWithFixedDelay(()->{
            if(p5!=null&&!java.time.Instant.now().isBefore(p5.deadline())) {
                if(expired.compareAndSet(false,true))for(String id:p5.allowedSlots())try{manager.expireP5(id);}catch(Exception ignored){}
                return;
            }
            manager.tick();
        },0,1,TimeUnit.SECONDS);
        SoakRecorder recorder=new SoakRecorder(root);
        metrics.scheduleWithFixedDelay(()->{try{recorder.record(manager.metricsTargets());}catch(Exception ignored){/* evidence only */}},60,60,TimeUnit.SECONDS);
    }
    static java.time.ZoneId timeZone(String flag,String env) {
        String id=flag!=null?flag:env;
        if(id==null)return java.time.ZoneId.systemDefault();
        try{return java.time.ZoneId.of(id);}catch(java.time.DateTimeException invalid){throw new IllegalArgumentException("INVALID_TIME_ZONE");}
    }
    public void start(){
        http.start();
    }
    public int port(){
        return http.getAddress().getPort();
    }
    public static void main(String[] args)throws Exception {
        Path root=nso.poc.common.Platform.defaultFarmState();
        int port=8787;
        String mode="offline",prepareP5=null,approveP5=null,catalogServer=null;Path policyFile=null,catalogSuite=null;boolean openBrowser=false;
        String timeZone=null,addUser=null,addRole=null;
        List<String> publicOrigins=new ArrayList<>();boolean keepToken=false,viewer=false,printLinks=false;
        for(int i=0;i<args.length;i++){
            switch(args[i]){
                case "--time-zone":if(i+1>=args.length)throw new IllegalArgumentException("INVALID_TIME_ZONE");timeZone=args[++i];break;
                case "--state":root=Path.of(args[++i]);
                break;
                case "--port":port=Integer.parseInt(args[++i]);
                break;
                case "--approve-p5":approveP5=args[++i];
                break;
                case "--policy":policyFile=Path.of(args[++i]);
                break;
                case "--prepare-p5":prepareP5=args[++i];
                break;
                case "--mode":mode=args[++i];
                break;
                case "--import-catalog":catalogSuite=Path.of(args[++i]);
                break;
                case "--server":catalogServer=args[++i];
                break;
                case "--open":openBrowser=true;
                break;
                case "--public-origin":publicOrigins.add(args[++i]);
                break;
                case "--keep-token":keepToken=true;
                break;
                case "--viewer":viewer=true;
                break;
                case "--print-links":printLinks=true;
                break;
                case "--add-user":addUser=args[++i];
                break;
                case "--role":addRole=args[++i];
                break;
                default:throw new IllegalArgumentException("usage: nso-farmd [--mode fake|offline|live|p5] [--policy FILE] [--state DIR] [--port 8787] [--prepare-p5 SLOT|--approve-p5 SLOT] [--import-catalog RMS_SUITE_DIR --server NAME] [--add-user NAME --role admin|player|viewer] [--open] [--public-origin https://HOST[:PORT]]... [--keep-token] [--viewer] [--print-links]");
            }
        }
        if(!Set.of("offline","fake","live","p5").contains(mode))throw new IllegalArgumentException("MODE_MUST_BE_fake_OR_offline_OR_live_OR_p5");
        java.time.ZoneId zone=timeZone(timeZone,System.getenv("NSO_FARM_TZ"));
        RemoteAccess remote=new RemoteAccess(publicOrigins,keepToken,viewer);
        if(addUser!=null) {
            if(addRole==null)throw new IllegalArgumentException("ROLE_REQUIRED");
            Data.privateDir(root);
            char[] password=readPasswordPrompt(addUser);
            System.out.println(Json.write(new Users(root).upsertCli(addUser,addRole,password)));
            return;
        }
        if(printLinks) {
            // Reads the current token files of a (running or stopped) daemon; prints to this terminal only, never to a log.
            for(String link:links(root,port,remote.publicOrigins()))System.out.println(link);
            return;
        }
        if(catalogSuite!=null) {
            // Offline: reads an existing client RMS cache (for example a worker's home/.microemulator/suite-nsotien).
            if(catalogServer==null)throw new IllegalArgumentException("SERVER_REQUIRED");
            P5Policy.catalogServer(catalogServer);
            var catalog=GameCatalog.fromRms(catalogSuite,catalogServer);GameCatalog.save(root,catalog);
            System.out.println(Json.write(Map.of("catalog",GameCatalog.file(root,catalogServer).toString(),"maps",((List<?>)catalog.get("maps")).size(),
                "items",((List<?>)catalog.get("items")).size(),"mobs",((List<?>)catalog.get("mobs")).size(),"npcs",((List<?>)catalog.get("npcs")).size())));
            return;
        }
        if(approveP5!=null) {
            try(var manager=new SlotManager(root,id->{throw new IllegalStateException("P5_REVIEW_CANNOT_START_WORKER");},Secrets.forPlatform(root),false,System::currentTimeMillis)) {
                Map<String,Object> review=manager.prepareP5(approveP5);
                List<?> blocking=(List<?>)review.get("blocking");
                if(blocking.stream().anyMatch(b->!b.equals("P5_NETWORK_APPROVAL_REQUIRED")))throw new IllegalStateException("P5_PREFLIGHT_BLOCKED");
                Path file=Path.of((String)review.get("policyFile"));P5Policy approved=P5Policy.read(file).approveNow();approved.checkProfile(manager.profile(approveP5));approved.save(file);
                System.out.println(Json.write(Map.of("approvedPolicy",file.toString(),"expiresAt",approved.deadline().toString(),"connected",false)));
            }
            return;
        }
        if(prepareP5!=null) {
            try(var manager=new SlotManager(root,id->{throw new IllegalStateException("P5_REVIEW_CANNOT_START_WORKER");},Secrets.forPlatform(root),false,System::currentTimeMillis)) {
                System.out.println(Json.write(manager.prepareP5(prepareP5)));
            }
            return;
        }
        if(mode.equals("p5")&&policyFile==null)throw new IllegalArgumentException("P5_POLICY_REQUIRED");
        if(!mode.equals("p5")&&policyFile!=null)throw new IllegalArgumentException("POLICY_REQUIRES_P5_MODE");
        FarmDaemon daemon=new FarmDaemon(root,port,mode.equals("fake"),Secrets.forPlatform(root),policyFile,mode.equals("live"),LIVE_DNS,remote,zone);
        Runtime.getRuntime().addShutdownHook(new Thread(()->{
            try{
                daemon.close();
            }catch(Exception ignored){
            }
        }));
        daemon.start();
        System.out.println("NSO farm: http://127.0.0.1:"+daemon.port()+" · mode="+mode+" · token file="+root.resolve("token")
            +(remote.publicOrigins().isEmpty()?"":" · public origin: "+String.join(", ",remote.publicOrigins()))+(viewer?" · có token chỉ xem":""));
        // The token travels in the URL fragment: the browser keeps it client-side (never in a request line or log).
        // Without a terminal (systemd, nohup) stdout is a log: the links are not printed there, see --print-links.
        String login=daemon.loginUrl();
        if(System.console()!=null) {
            for(String link:links(root,daemon.port(),remote.publicOrigins()))System.out.println(link);
        } else System.out.println("Không có terminal: link đăng nhập không được ghi vào log. Lấy link bằng: nso-farmd --state "+root+" --port "+daemon.port()+" [--public-origin …] --print-links");
        if(openBrowser&&System.console()!=null)try{new ProcessBuilder(nso.poc.common.Platform.os()==nso.poc.common.Platform.Os.LINUX?"xdg-open":"/usr/bin/open",login).inheritIO().start();}
        catch(Exception failed){System.out.println("Không mở được trình duyệt; hãy mở link ở trên.");}
    }
    /** Sign-in links from the token files: admin and (when present) viewer, for loopback and every public origin. */
    static List<String> links(Path root,int port,List<String> publicOrigins)throws IOException {
        List<String> origins=new ArrayList<>(publicOrigins);origins.add("http://127.0.0.1:"+port);
        List<String> out=new ArrayList<>();
        for(String[] kind:new String[][]{{"token","Mở dashboard (tự đăng nhập, toàn quyền)"},{"viewer-token","Link chỉ xem (gửi cho người theo dõi)"}}) {
            Path file=root.resolve(kind[0]);
            if(!Files.isRegularFile(file))continue;
            String value=Files.readString(file).trim();
            if(!value.matches("[0-9a-f]{64}"))continue;
            for(String o:origins)out.add(kind[1]+": "+o+"/#token="+value);
        }
        if(out.isEmpty())out.add("Chưa có token trong "+root+"; khởi động daemon trước.");
        return out;
    }
    /** Dashboard link that signs in by itself (the token is in the fragment, read by app.js and removed at once). */
    public String loginUrl(){return "http://127.0.0.1:"+port()+"/#token="+token;}
    private void handle(HttpExchange x)throws IOException {
        try {
            String path=x.getRequestURI().getPath(),method=x.getRequestMethod();
            x.getResponseHeaders().set("Cache-Control","no-store");
            x.getResponseHeaders().set("X-Content-Type-Options","nosniff");
            x.getResponseHeaders().set("Referrer-Policy","no-referrer");
            String host=x.getRequestHeaders().getFirst("Host");
            if(!allowedHosts.contains(host==null?"":host.toLowerCase(Locale.ROOT))){
                json(x,403,Map.of("error","INVALID_HOST"));
                return;
            }
            if(!path.startsWith("/api/")){
                if(!method.equals("GET")){
                    json(x,405,Map.of("error","METHOD_NOT_ALLOWED"));
                    return;
                }
                staticFile(x,path);
                return;
            }
            String requestOrigin=x.getRequestHeaders().getFirst("Origin");
            if(requestOrigin!=null&&!allowedOrigins.contains(requestOrigin)){
                json(x,403,Map.of("error","INVALID_ORIGIN"));
                return;
            }
            if(path.equals("/api/login")&&method.equals("POST")){
                Map<String,Object> req=body(x);
                String username=Data.str(req,"username");
                char[] password=Data.str(req,"password").toCharArray();
                try{
                    var login=users.login(username,password);
                    if(Boolean.TRUE.equals(req.get("browser"))){
                        String sid=Data.str(login,"token");
                        boolean remember=Boolean.TRUE.equals(req.get("remember"));
                        if(remember)users.remember(sid);
                        sessionCookie(x,sid,remember?2592000:-1);
                        json(x,200,Map.of("username",username,"role",login.get("role"),"browser",true));
                    }else json(x,200,login);
                }catch(IllegalStateException failed){
                    if("INVALID_CREDENTIALS".equals(failed.getMessage()))json(x,401,Map.of("error","INVALID_CREDENTIALS"));
                    else throw failed;
                }
                return;
            }
            String authorization=x.getRequestHeaders().getFirst("Authorization");
            byte[] presented=authorization==null?new byte[0]:authorization.getBytes(StandardCharsets.UTF_8);
            String bearer=authorization!=null&&authorization.startsWith("Bearer ")?authorization.substring(7):"";
            boolean browser="Session".equals(authorization);
            if(browser){
                for(String line:x.getRequestHeaders().getOrDefault("Cookie",List.of()))
                    for(String pair:line.split(";"))if(pair.trim().matches("nso_session=[a-f0-9]{64}"))
                        bearer=pair.trim().substring("nso_session=".length());
            }
            String role=null,sessionUser="";
            if(MessageDigest.isEqual(("Bearer "+token).getBytes(StandardCharsets.UTF_8),presented)){
                role="admin";
            }else if(viewerToken!=null&&MessageDigest.isEqual(("Bearer "+viewerToken).getBytes(StandardCharsets.UTF_8),presented)){
                role="viewer";
            }else{
                Users.Session s=users.resolveSession(bearer);
                if(s!=null){role=s.role();sessionUser=s.username();}
            }
            if(role==null){
                json(x,401,Map.of("error","UNAUTHORIZED"));
                return;
            }
            boolean viewer="viewer".equals(role),player="player".equals(role),admin="admin".equals(role);
            if(!sessionUser.isEmpty()&&path.equals("/api/logout")&&method.equals("POST")){
                users.logout(bearer);
                if(browser)sessionCookie(x,"",0);
                ok(x);return;
            }
            if(viewer&&!RemoteAccess.viewerAllowed(method,path)){
                json(x,403,Map.of("error","VIEWER_READ_ONLY"));
                return;
            }
            if(player){
                boolean ownsSlot=false;
                if(path.startsWith("/api/slots/")){
                    String[] slotParts=path.split("/");
                    if(slotParts.length>=4&&slotParts[3].matches("[0-9]{2,3}"))ownsSlot=sessionUser.equals(manager.ownerOf(slotParts[3]));
                }
                if(!RemoteAccess.playerAllowed(method,path,ownsSlot)){
                    json(x,403,Map.of("error","FORBIDDEN"));
                    return;
                }
            }
            if(path.equals("/api/logout")&&method.equals("POST")){
                users.logout(bearer);
                ok(x);
                return;
            }
            String sessionKey=sessionUser.isEmpty()?null:bearer;
            if(path.equals("/api/events")&&method.equals("GET")){
                try { events(x,viewer?viewerStreams:player?playerStreams:streams,player?sessionUser:null,sessionKey); } catch (IOException disconnected) { /* SSE clients may close at any time. */ }
                return;
            }
            if(viewer&&path.equals("/api/proxies")){
                json(x,200,RemoteAccess.viewerProxies(manager.proxies()));
                return;
            }
            if(viewer&&path.endsWith("/profile")){
                json(x,200,RemoteAccess.viewerProfile(manager.profile(path.split("/")[3])));
                return;
            }
            if(path.equals("/api/info")&&method.equals("GET")){
                Map<String,Object> info=new LinkedHashMap<>(Map.of("role",role,"username",sessionUser,"unsupported",LegacyBridge.unsupportedPaths(),"grinderRequired",LegacyBridge.grinderRequiredPaths(),"mode",fake?"fake":live?"live":p5==null?"offline":"p5","liveEnabled",live||p5!=null,"profileApprovalRequired",!live&&(p5==null||p5.profileApprovalRequired()),"appEntries",NativeApp.entries(),"message",fake?"Mô phỏng offline; chưa kết nối game.":live?"Chạy thật: ô Chung IP kết nối trực tiếp, ô IP riêng đi qua proxy SOCKS5 của nó; worker chỉ ra mạng qua relay đã ghim, proxy lỗi thì ô dừng.":p5==null?"P5 chưa mở; cấu hình đang offline.":"P5: ô "+p5.slot()+" → "+p5.ip()+":"+p5.port()+"; hết hạn "+p5.deadline()));
                info.put("sharedWarningThreshold",Math.max(0,Integer.getInteger("nso.farm.sharedWarningThreshold",3)));
                info.putAll(manager.timeInfo());json(x,200,info);
                return;
            }
            if(path.equals("/api/notify")&&method.equals("GET")){json(x,200,notifier.status());return;}
            if(path.equals("/api/notify")&&method.equals("PUT")){json(x,200,notifier.configure(body(x)));return;}
            if(path.equals("/api/notify/credentials")&&method.equals("PUT")){notifier.credentials(Data.str(body(x),"secret").toCharArray());ok(x);return;}
            if(path.equals("/api/notify/test")&&method.equals("POST")){notifier.test();json(x,202,Map.of("queued",true));return;}
            if(path.equals("/api/servers")&&method.equals("GET")){
                json(x,200,manager.servers());
                return;
            }
            if(path.equals("/api/slots")&&method.equals("GET")){
                List<Object> list=manager.statuses();
                json(x,200,player?playerStatuses(list,sessionUser):list);
                return;
            }
            if(path.equals("/api/play")&&method.equals("POST")){
                Map<String,Object> req=body(x);
                String mod=req.get("mod") instanceof String s?s:"";
                String accRef=req.get("accountRef") instanceof String s?s:"";
                json(x,200,Map.of("slot",manager.playSlot(mod,accRef,sessionUser)));
                return;
            }
            if(path.equals("/api/mods")){
                if(method.equals("GET")){json(x,200,mods.list());return;}
                if(method.equals("POST")){
                    String ct=x.getRequestHeaders().getFirst("Content-Type");
                    if(ct==null||!ct.split(";")[0].trim().equals("application/java-archive"))throw new IllegalArgumentException("INVALID_CONTENT_TYPE");
                    String rawName=x.getRequestHeaders().getFirst("X-Mod-Name");
                    String modName;
                    try{modName=rawName==null?"":URLDecoder.decode(rawName,StandardCharsets.UTF_8);}
                    catch(IllegalArgumentException badName){throw new IllegalArgumentException("INVALID_MOD_NAME");}
                    String cl=x.getRequestHeaders().getFirst("Content-Length");
                    long contentLength=-1;
                    if(cl!=null&&!cl.isBlank()){
                        try{contentLength=Long.parseLong(cl.trim());}
                        catch(NumberFormatException badLen){throw new IllegalArgumentException("INVALID_CONTENT_LENGTH");}
                    }
                    String uploader=sessionUser.isEmpty()?"admin":sessionUser;
                    json(x,200,mods.upload(modName,x.getRequestBody(),contentLength,uploader));
                    return;
                }
            }
            if(path.equals("/api/accounts")){
                if(method.equals("GET")){json(x,200,admin?accounts.listAdmin():accounts.listPlayer());return;}
                if(method.equals("POST")){json(x,200,accounts.create(body(x)));return;}
            }
            if(path.equals("/api/users")){
                if(method.equals("GET")){json(x,200,users.list());return;}
                if(method.equals("POST")){
                    Map<String,Object> req=body(x);
                    json(x,200,users.create(Data.str(req,"username"),Data.str(req,"role"),Data.str(req,"password").toCharArray()));
                    return;
                }
            }
            if(path.startsWith("/api/map-stats/")&&path.endsWith("/propose")&&method.equals("POST")){json(x,200,manager.mapProposal(path.substring("/api/map-stats/".length(),path.length()-"/propose".length()),body(x)));return;}
            if(path.matches("/api/point-templates/[^/]+/[0-6]")&&(method.equals("GET")||method.equals("PUT"))){String[] bits=path.split("/");int school=Integer.parseInt(bits[4]);json(x,200,method.equals("GET")?manager.pointTemplate(bits[3],school):manager.savePointTemplate(bits[3],school,body(x)));return;}
            if(path.startsWith("/api/observed/")&&method.equals("GET")){json(x,200,manager.observations(path.substring("/api/observed/".length())));return;}
            if(path.startsWith("/api/observed/")&&path.endsWith("/clear-blocks")&&method.equals("POST")){json(x,200,manager.clearObservedBlocks(path.substring("/api/observed/".length(),path.length()-"/clear-blocks".length())));return;}
            if(path.startsWith("/api/progression/")&&(method.equals("GET")||method.equals("PUT"))) {
                String server=path.substring("/api/progression/".length());
                json(x,200,method.equals("GET")?manager.progressionTemplate(server):manager.saveProgressionTemplate(server,body(x)));return;
            }
            if(path.startsWith("/api/map-stats/")&&method.equals("GET")){json(x,200,manager.mapStats(path.substring("/api/map-stats/".length())));return;}
            if(path.startsWith("/api/atlas/")&&method.equals("GET")){
                bytes(x,200,"application/json; charset=utf-8",manager.atlas(path.substring("/api/atlas/".length())).getBytes(StandardCharsets.UTF_8));return;
            }
            if(path.startsWith("/api/catalog/")&&method.equals("GET")){
                String server=path.substring("/api/catalog/".length());
                try{bytes(x,200,"application/json; charset=utf-8",manager.catalog(server).getBytes(StandardCharsets.UTF_8));}
                catch(IllegalStateException missing){json(x,404,Map.of("error","CATALOG_NOT_AVAILABLE"));}
                return;
            }
            if(path.equals("/api/resume")&&method.equals("POST")){
                // Explicit user action only: start the slots that were running when the daemon last stopped.
                List<String> started=new ArrayList<>(),failed=new ArrayList<>();
                for(String id:manager.resumable())try{manager.start(id);started.add(id);}catch(Exception e){failed.add(id);}
                json(x,200,Map.of("started",started,"failed",failed));
                return;
            }
            if(path.equals("/api/proxies")&&method.equals("GET")){
                json(x,200,manager.poolStatus());
                return;
            }
            String[] parts=path.split("/");
            if(parts.length==4&&parts[2].equals("mods")&&method.equals("DELETE")){
                mods.delete(parts[3],manager.allProfiles());
                ok(x);
                return;
            }
            if(parts.length>=4&&parts[2].equals("accounts")){
                String accId=parts[3];
                if(parts.length==4&&method.equals("PUT")){
                    manager.checkAccountEditable(accId);
                    Map<String,Object> updated=accounts.update(accId,body(x));
                    manager.syncAccount(accId);
                    json(x,200,updated);
                    return;
                }
                if(parts.length==4&&method.equals("DELETE")){
                    accounts.delete(accId,manager.allProfiles());
                    ok(x);
                    return;
                }
                if(parts.length==5&&parts[4].equals("credentials")&&method.equals("PUT")){
                    manager.checkAccountEditable(accId);
                    accounts.credentials(accId,Data.str(body(x),"password").toCharArray());
                    ok(x);
                    return;
                }
            }
            if(admin&&parts.length==5&&parts[2].equals("users")&&parts[4].equals("revoke")&&method.equals("POST")){
                users.revoke(parts[3]);ok(x);return;
            }
            if(parts.length==4&&parts[2].equals("users")){
                String uname=parts[3];
                if(method.equals("PUT")){
                    Map<String,Object> req=body(x);
                    String r=req.containsKey("role")?Data.str(req,"role"):null;
                    char[] pw=req.containsKey("password")?Data.str(req,"password").toCharArray():null;
                    json(x,200,users.update(uname,r,pw));
                    return;
                }
                if(method.equals("DELETE")){
                    users.delete(uname);
                    ok(x);
                    return;
                }
            }
            if(admin&&path.equals("/api/templates/preview")&&method.equals("POST")){
                var req=body(x);json(x,200,manager.preview(Data.str(req,"slot"),req));return;
            }
            if(admin&&path.equals("/api/templates")){
                if(method.equals("GET")){json(x,200,dashboard.templates());return;}
                if(method.equals("POST")){
                    var req=body(x);
                    dashboard.saveTemplate(Data.str(req,"name"),manager.profile(Data.str(req,"slot")));
                    ok(x);return;
                }
            }
            if(admin&&path.equals("/api/slots/bulk")&&method.equals("POST")){
                var req=body(x);String action=Data.str(req,"action");
                if(!Set.of("start","stop","daily","ta-thu").contains(action)||!(req.get("ids") instanceof List<?> ids)
                    ||ids.isEmpty()||ids.size()>16||new HashSet<>(ids).size()!=ids.size())throw new IllegalArgumentException("INVALID_BATCH");
                for(Object id:ids)Profiles.id(id instanceof String s?s:"");
                boolean starting=action.equals("start");
                if(starting&&!batch.tryAcquire())throw new IllegalStateException("BATCH_BUSY");
                var results=new LinkedHashMap<String,Object>();
                try{
                    if(starting)synchronized(pendingStarts){for(Object raw:ids)pendingStarts.add((String)raw);}
                    for(Object raw:ids){
                        String id=(String)raw;
                        if(starting&&!results.isEmpty())Thread.sleep(3000);
                        try{
                            switch(action){
                                case "start"->{
                                    synchronized(pendingStarts){
                                        if(!pendingStarts.remove(id))throw new IllegalStateException("BATCH_CANCELLED");
                                        manager.start(id);
                                    }
                                }
                                case "stop"->stopSlot(id);
                                case "daily"->manager.daily(id,"start");
                                case "ta-thu"->manager.taThu(id,"start");
                            }
                            results.put(id,Map.of("ok",true));
                        }catch(Exception error){results.put(id,Map.of("error",safe(error)));}
                    }
                }finally{
                    if(starting){
                        synchronized(pendingStarts){pendingStarts.clear();}
                        batch.release();
                    }
                }
                json(x,200,results);return;
            }
            if(parts.length>=4&&parts[2].equals("slots")) {
                String id=parts[3];
                Profiles.id(id);
                if(parts.length==4&&method.equals("DELETE")){
                    synchronized(pendingStarts){pendingStarts.remove(id);manager.delete(id);}
                    ok(x);
                    return;
                }
                if(parts.length==5){
                    String op=parts[4];
                    if(op.equals("school")&&method.equals("POST")){json(x,200,manager.chooseSchool(id,Data.integer(body(x),"school",1,6)));return;}
                    if(op.equals("mark-sale")&&method.equals("POST")&&!viewer){json(x,200,manager.markSale(id,body(x)));return;}
                    if(op.equals("inventory")&&method.equals("GET")&&!viewer){json(x,200,manager.inventory(id));return;}
                    if(op.equals("metrics")&&method.equals("GET")){
                        manager.profile(id);
                        json(x,200,dashboard.metrics(id,x.getRequestURI().getRawQuery(),System.currentTimeMillis()));return;
                    }
                    if(op.equals("events")&&method.equals("GET")) {
                        String query=x.getRequestURI().getRawQuery();long since=-1;
                        if(query!=null){if(!query.matches("since=[0-9]{1,18}"))throw new IllegalArgumentException("INVALID_EVENT_SINCE");since=Long.parseLong(query.substring(6));}
                        json(x,200,manager.events(id,since));return;
                    }
                    if(op.equals("prepare-p5")&&method.equals("POST")){json(x,200,manager.prepareP5(id,p5));return;}
                    if(op.equals("profile")&&method.equals("GET")){
                        json(x,200,manager.profile(id));
                        return;
                    }
                    if(op.equals("profile")&&method.equals("PUT")){
                        Map<String,Object> incoming=body(x);
                        if(!admin)incoming.put("owner",manager.ownerOf(id));
                        json(x,200,manager.save(id,incoming));
                        return;
                    }
                    if(op.equals("credentials")&&method.equals("PUT")){
                        char[] secret=Data.str(body(x),"password").toCharArray();
                        manager.credentials(id,secret);
                        ok(x);
                        return;
                    }
                    if(op.equals("start")&&method.equals("POST")){
                        manager.start(id);
                        ok(x);
                        return;
                    }
                    if(op.equals("stop")&&method.equals("POST")){
                        stopSlot(id);
                        ok(x);
                        return;
                    }
                    if((op.equals("cave")||op.equals("reputation"))&&method.equals("POST")){
                        json(x,200,manager.activity(id,op,Data.str(body(x),"action")));return;
                    }
                    if(op.equals("daily")&&method.equals("POST")){
                        json(x,200,manager.daily(id,Data.str(body(x),"action")));
                        return;
                    }
                    if(op.equals("ta-thu")&&method.equals("POST")){
                        json(x,200,manager.taThu(id,Data.str(body(x),"action")));
                        return;
                    }
                    if(op.equals("forge")&&method.equals("POST")){
                        json(x,200,manager.forge(id,Data.str(body(x),"action")));
                        return;
                    }
                    if(op.equals("skills")&&method.equals("GET")){
                        json(x,200,manager.skills(id));
                        return;
                    }
                    if(op.equals("app")&&method.equals("GET")){
                        json(x,200,manager.app(id,Map.of()));return;
                    }
                    if(op.equals("app")&&method.equals("POST")){
                        json(x,200,manager.app(id,body(x)));return;
                    }
                    if(op.equals("app-key")&&method.equals("POST")){
                        manager.appKey(id,body(x));ok(x);return;
                    }
                    if(op.equals("app-pointer")&&method.equals("POST")){
                        manager.appPointer(id,body(x));ok(x);return;
                    }
                    if(op.equals("frame")&&method.equals("GET")){
                        bytes(x,200,"image/png",manager.frame(id));
                        return;
                    }
                    if(op.equals("play-key")&&method.equals("POST")){
                        manager.playKey(id,body(x));ok(x);return;
                    }
                    if(op.equals("play-pointer")&&method.equals("POST")){
                        manager.playPointer(id,body(x));ok(x);return;
                    }
                    if(op.equals("play-release")&&method.equals("POST")){
                        manager.playRelease(id);ok(x);return;
                    }
                    if(op.equals("stream")&&method.equals("GET")){
                        stream(x,id,sessionKey);
                        return;
                    }
                }
            }
            if(parts.length>=4&&parts[2].equals("proxies")) {
                String id=parts[3];
                if(parts.length==4&&method.equals("PUT")){
                    manager.proxy(id,body(x));
                    ok(x);
                    return;
                }
                if(parts.length==4&&method.equals("DELETE")){
                    manager.deleteProxy(id);
                    ok(x);
                    return;
                }
                if(parts.length==5&&parts[4].equals("credentials")&&method.equals("PUT")){
                    manager.proxyCredentials(id,Data.str(body(x),"password").toCharArray());
                    ok(x);
                    return;
                }
                if(parts.length==5&&parts[4].equals("check")&&method.equals("POST")){
                    json(x,409,Map.of("error","NETWORK_GATE_P5","message","Chưa cho phép kiểm tra tới server thật."));
                    return;
                }
            }
            json(x,404,Map.of("error","NOT_FOUND"));
        } catch(Users.RateLimitException|SlotManager.InputRateLimitException e){
            json(x,429,Map.of("error",safe(e)));
        } catch(ModStore.IncompatibleException e){
            json(x,409,Map.of("error","MOD_INCOMPATIBLE","missing",e.missing));
        } catch(IllegalArgumentException e){
            json(x,400,Map.of("error",safe(e)));
        }
        catch(IllegalStateException e){
            json(x,409,Map.of("error",safe(e)));
        }
        catch(Exception e){
            System.err.println("nso-farmd HTTP 500 "+x.getRequestMethod()+" "+x.getRequestURI().getPath()+": "+e.getClass().getSimpleName()+" ("+safe(e)+")");
            json(x,500,Map.of("error","INTERNAL_ERROR"));
        }
        finally{
            x.close();
        }
    }
    private static String safe(Exception e){
        String text=e.getMessage();
        return text!=null&&text.matches("[A-Z0-9_: .a-z]{1,120}")?text:"INVALID_REQUEST";
    }
    private static Map<String,Object> body(HttpExchange x)throws IOException {
        String type=x.getRequestHeaders().getFirst("Content-Type");
        if(type==null||!type.split(";")[0].trim().equals("application/json"))throw new IllegalArgumentException("JSON_CONTENT_TYPE_REQUIRED");
        byte[] b=x.getRequestBody().readNBytes(65537);
        if(b.length>65536)throw new IllegalArgumentException("BODY_TOO_LARGE");
        return Data.object(new String(b,StandardCharsets.UTF_8));
    }
    private static void ok(HttpExchange x)throws IOException{
        json(x,200,Map.of("ok",true));
    }
    private static void json(HttpExchange x,int status,Object body)throws IOException{
        bytes(x,status,"application/json; charset=utf-8",Json.write(body).getBytes(StandardCharsets.UTF_8));
    }
    private static void bytes(HttpExchange x,int status,String type,byte[] b)throws IOException{
        x.getResponseHeaders().set("Content-Type",type);
        x.sendResponseHeaders(status,b.length);
        x.getResponseBody().write(b);
    }
    private static final Pattern ASSET_PATH=Pattern.compile("^/assets/([a-z0-9][a-z0-9._-]*\\.(?:png|webp|jpg|jpeg|svg))$");
    private void staticFile(HttpExchange x,String path)throws IOException {
        String name=switch(path){
            case "/"->"index.html";
            case "/app.js"->"app.js";
            case "/play.html"->"play.html";
            case "/play.js"->"play.js";
            case "/style.css"->"style.css";
            case "/favicon.ico"->"assets/brand-logo.png";
            default->{var m=ASSET_PATH.matcher(path);yield m.matches()?"assets/"+m.group(1):null;}
        };
        if(name==null){
            json(x,404,Map.of("error","NOT_FOUND"));
            return;
        }
        try(InputStream in=FarmDaemon.class.getResourceAsStream("/farm/"+name)){
            if(in==null){json(x,404,Map.of("error","NOT_FOUND"));return;}
            x.getResponseHeaders().set("Content-Security-Policy","default-src 'self'; script-src 'self'; style-src 'self'; img-src 'self' blob:; connect-src 'self'; frame-ancestors 'none'; base-uri 'none'; form-action 'self'");
            if(name.startsWith("assets/"))x.getResponseHeaders().set("Cache-Control","public, max-age=3600");
            String type=name.endsWith(".js")?"text/javascript; charset=utf-8"
                :name.endsWith(".css")?"text/css; charset=utf-8"
                :name.endsWith(".png")?"image/png"
                :name.endsWith(".webp")?"image/webp"
                :name.endsWith(".svg")?"image/svg+xml"
                :(name.endsWith(".jpg")||name.endsWith(".jpeg"))?"image/jpeg"
                :"text/html; charset=utf-8";
            bytes(x,200,type,in.readAllBytes());
        }
    }
    private static char[] readPasswordPrompt(String user)throws IOException {
        Console c=System.console();
        if(c!=null)return c.readPassword("Mật khẩu cho %s: ",user);
        BufferedReader r=new BufferedReader(new InputStreamReader(System.in,StandardCharsets.UTF_8));
        String line=r.readLine();
        return (line==null?"":line).toCharArray();
    }
    private static List<Object> playerStatuses(List<Object> list,String owner) {
        List<Object> out=new ArrayList<>();
        for(Object item:list)if(item instanceof Map<?,?> row&&owner.equals(row.get("owner")))out.add(item);
        return out;
    }
    private static void sessionCookie(HttpExchange x,String value,int seconds){
        String origin=x.getRequestHeaders().getFirst("Origin");
        boolean secure=origin==null||origin.startsWith("https://");
        x.getResponseHeaders().add("Set-Cookie","nso_session="+value+"; Path=/api/; HttpOnly; SameSite=Strict"
            +(secure?"; Secure":"")+(seconds<0?"":"; Max-Age="+seconds));
    }

    private void stream(HttpExchange x,String id,String sessionKey)throws IOException,InterruptedException {
        String query=x.getRequestURI().getRawQuery();
        int fps=15;
        if(query!=null&&!query.isEmpty()){
            if(!query.matches("fps=(5|10|15|20)"))throw new IllegalArgumentException("INVALID_FPS");
            fps=Integer.parseInt(query.substring(4));
        }
        manager.requireSlot(id);
        if(!frameStreams.tryAcquire()){
            json(x,429,Map.of("error","STREAM_LIMIT"));
            return;
        }
        try{
            x.getResponseHeaders().set("Content-Type","application/octet-stream");
            x.sendResponseHeaders(200,0);
            OutputStream out=x.getResponseBody();
            byte[] prev=null,lenBuf=new byte[4],zero=new byte[4];
            long lastSent=0,intervalMs=1000L/fps;
            while(!closed&&(sessionKey==null||users.resolveSession(sessionKey)!=null)){
                byte[] frame=null;
                if(manager.hasWorker(id))try{frame=manager.frameFast(id);}catch(Exception ignored){}
                long now=System.currentTimeMillis();
                if(frame!=null&&!Arrays.equals(frame,prev)){
                    ByteBuffer.wrap(lenBuf).putInt(frame.length);
                    out.write(lenBuf);
                    out.write(frame);
                    out.flush();
                    prev=frame;
                    lastSent=now;
                }else if(now-lastSent>=2000L){
                    out.write(zero);
                    out.flush();
                    lastSent=now;
                }
                Thread.sleep(intervalMs);
            }
        }catch(IOException disconnected){
            /* Stream closed by client. */
        }finally{
            frameStreams.release();
        }
    }
    private void events(HttpExchange x,Semaphore streams,String ownerFilter,String sessionKey)throws IOException,InterruptedException {
        if(!streams.tryAcquire()){
            json(x,429,Map.of("error","SSE_LIMIT"));
            return;
        }
        try{
            x.getResponseHeaders().set("Content-Type","text/event-stream; charset=utf-8");
            x.sendResponseHeaders(200,0);
            OutputStream out=x.getResponseBody();
            while(!closed&&(sessionKey==null||users.resolveSession(sessionKey)!=null)){
                List<Object> list=manager.statuses();
                out.write(("event: status\ndata: "+Json.write(ownerFilter==null?list:playerStatuses(list,ownerFilter))+"\n\n").getBytes(StandardCharsets.UTF_8));
                out.flush();
                Thread.sleep(1000);
            }
        }finally{
            streams.release();
        }
    }
    public void close()throws Exception {
        if(closed)return;
        closed=true;
        notifier.close();
        http.stop(1);
        supervisor.shutdownNow();
        metrics.shutdownNow();
        executor.shutdownNow();
        try{
            manager.close();
        }finally{
            lock.release();
            lockChannel.close();
        }
    }
}
