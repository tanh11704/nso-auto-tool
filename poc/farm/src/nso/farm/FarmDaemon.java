package nso.farm;
import com.sun.net.httpserver.*;
import java.io.*;
import java.net.*;
import java.nio.channels.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import java.util.concurrent.*;
import nso.poc.common.Json;
/** Authenticated loopback HTTP/SSE front end. No dependencies beyond JDK 21. */
public final class FarmDaemon implements AutoCloseable {
    private final HttpServer http;
    private final SlotManager manager;
    private final String token,origin;
    private final boolean fake;
    private final P5Policy p5;
    private final boolean live;
    private final ScheduledExecutorService supervisor=Executors.newSingleThreadScheduledExecutor();
    /** Separate thread: ps/lsof must never delay the slot supervisor tick. */
    private final ScheduledExecutorService metrics=Executors.newSingleThreadScheduledExecutor(r->{Thread t=new Thread(r,"farm-soak-metrics");t.setDaemon(true);return t;});
    private final ExecutorService executor=new ThreadPoolExecutor(12,12,30,TimeUnit.SECONDS,new ArrayBlockingQueue<>(64));
    private final Semaphore streams=new Semaphore(4);
    private final FileChannel lockChannel;
    private final FileLock lock;
    private volatile boolean closed;
    public FarmDaemon(Path root,int port,boolean fake)throws Exception {
        this(root,port,fake,new Secrets.Keychain());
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
        return profile->{
            String slot=Data.str(profile,"slot");
            Map<String,Object> server=P5Policy.catalogServer(Data.str(Data.section(profile,"account"),"server"));
            if(!secrets.has("slot-"+slot))throw new IllegalStateException("CREDENTIALS_REQUIRED");
            String group=Data.str(Data.section(profile,"network"),"group");
            P5Policy policy;
            if(group.equals("shared"))policy=P5Policy.live(slot,profile,server,resolver.ipv4(Data.str(server,"host")));
            else {
                Map<String,Object> pool=Files.exists(proxyPool)?Data.object(Files.readString(proxyPool)):Map.of();
                if(!(pool.get(group) instanceof Map<?,?>))throw new IllegalStateException("PROXY_NOT_FOUND");
                Map<String,Object> proxy=Data.map(pool.get(group));
                if(!Data.str(proxy,"username").isEmpty()&&!secrets.has(group))throw new IllegalStateException("PROXY_CREDENTIALS_REQUIRED");
                String proxyIp;
                try{proxyIp=resolver.ipv4(Data.str(proxy,"host"));}catch(Exception unresolved){throw new IllegalStateException("PROXY_DNS_FAILED");}
                policy=P5Policy.liveProxy(slot,profile,server,group,proxy,proxyIp);
            }
            policy.checkProfile(profile);
            policy.save(dir.resolve("slot-"+slot+".json"));
        };
    }
    FarmDaemon(Path root,int port,boolean fake,Secrets secrets,Path approvedPolicyFile,boolean live,Resolver resolver)throws Exception {
        this.fake=fake;
        this.live=live&&!fake;
        if(this.live&&approvedPolicyFile!=null)throw new IllegalArgumentException("LIVE_MODE_TAKES_NO_POLICY");
        p5=approvedPolicyFile==null?null:P5Policy.read(approvedPolicyFile);
        if(p5!=null)p5.requireApproved();
        Data.privateDir(root);
        lockChannel=FileChannel.open(root.resolve("daemon.lock"),StandardOpenOption.CREATE,StandardOpenOption.WRITE);
        lock=lockChannel.tryLock();
        if(lock==null)throw new IllegalStateException("DAEMON_ALREADY_RUNNING");
        byte[] random=new byte[32];
        new SecureRandom().nextBytes(random);
        token=HexFormat.of().formatHex(random);
        Data.save(root.resolve("token"),token+"\n");
        // Short, private UDS paths, with a distinct namespace per persistent state directory.
        String namespace=HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(root.toAbsolutePath().toString().getBytes(StandardCharsets.UTF_8))).substring(0,10);
        Path work=Path.of("/private/tmp/nso-poc/farm-"+namespace);
        Data.privateDir(work);
        Path livePolicies=root.resolve("live-policy");
        SlotManager.StartPolicy liveCheck=liveStartPolicy(livePolicies,secrets,resolver);
        manager=new SlotManager(root,id->new ProcessWorker(work.resolve(id),fake,p5!=null||this.live,this.live?livePolicies.resolve("slot-"+id+".json"):approvedPolicyFile,secrets),secrets,fake,System::currentTimeMillis,profile->{
            if(fake)return;
            if(this.live){liveCheck.check(profile);return;}
            if(p5==null)throw new IllegalStateException("NETWORK_GATE_P5");
            p5.checkProfile(profile);
            Map<String,Object> endpoint=Map.of("name",p5.data().get("server"),"host",p5.host(),"port",p5.port());
            if(!P5Evidence.endpointVerified(root,endpoint))throw new IllegalStateException("SERVER_OWNERSHIP_UNVERIFIED");
            if(p5.profileApprovalRequired()&&!P5Evidence.secondaryAccount(root,profile))throw new IllegalStateException("SECONDARY_ACCOUNT_CONFIRMATION_REQUIRED");
            if(!secrets.has("slot-"+Data.str(profile,"slot")))throw new IllegalStateException("CREDENTIALS_REQUIRED");
        });
        http=HttpServer.create(new InetSocketAddress("127.0.0.1",port),32);
        origin="http://127.0.0.1:"+http.getAddress().getPort();
        http.setExecutor(executor);
        http.createContext("/",this::handle);
        var expired=new java.util.concurrent.atomic.AtomicBoolean();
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
    public void start(){
        http.start();
    }
    public int port(){
        return http.getAddress().getPort();
    }
    public static void main(String[] args)throws Exception {
        Path root=Path.of(System.getProperty("user.home"),"Library/Application Support/NSO/farm");
        int port=8787;
        String mode="offline",prepareP5=null,approveP5=null,catalogServer=null;Path policyFile=null,catalogSuite=null;boolean openBrowser=false;
        for(int i=0;i<args.length;i++){
            switch(args[i]){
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
                default:throw new IllegalArgumentException("usage: nso-farmd [--mode fake|offline|live|p5] [--policy FILE] [--state DIR] [--port 8787] [--prepare-p5 SLOT|--approve-p5 SLOT] [--import-catalog RMS_SUITE_DIR --server NAME] [--open]");
            }
        }
        if(!Set.of("offline","fake","live","p5").contains(mode))throw new IllegalArgumentException("MODE_MUST_BE_fake_OR_offline_OR_live_OR_p5");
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
            try(var manager=new SlotManager(root,id->{throw new IllegalStateException("P5_REVIEW_CANNOT_START_WORKER");},new Secrets.Keychain(),false,System::currentTimeMillis)) {
                Map<String,Object> review=manager.prepareP5(approveP5);
                List<?> blocking=(List<?>)review.get("blocking");
                if(blocking.stream().anyMatch(b->!b.equals("P5_NETWORK_APPROVAL_REQUIRED")))throw new IllegalStateException("P5_PREFLIGHT_BLOCKED");
                Path file=Path.of((String)review.get("policyFile"));P5Policy approved=P5Policy.read(file).approveNow();approved.checkProfile(manager.profile(approveP5));approved.save(file);
                System.out.println(Json.write(Map.of("approvedPolicy",file.toString(),"expiresAt",approved.deadline().toString(),"connected",false)));
            }
            return;
        }
        if(prepareP5!=null) {
            try(var manager=new SlotManager(root,id->{throw new IllegalStateException("P5_REVIEW_CANNOT_START_WORKER");},new Secrets.Keychain(),false,System::currentTimeMillis)) {
                System.out.println(Json.write(manager.prepareP5(prepareP5)));
            }
            return;
        }
        if(mode.equals("p5")&&policyFile==null)throw new IllegalArgumentException("P5_POLICY_REQUIRED");
        if(!mode.equals("p5")&&policyFile!=null)throw new IllegalArgumentException("POLICY_REQUIRES_P5_MODE");
        FarmDaemon daemon=new FarmDaemon(root,port,mode.equals("fake"),new Secrets.Keychain(),policyFile,mode.equals("live"),LIVE_DNS);
        Runtime.getRuntime().addShutdownHook(new Thread(()->{
            try{
                daemon.close();
            }catch(Exception ignored){
            }
        }));
        daemon.start();
        System.out.println("NSO farm: http://127.0.0.1:"+daemon.port()+" · mode="+mode+" · token file="+root.resolve("token"));
        // The token travels in the URL fragment: the browser keeps it client-side (never in a request line or log).
        String login=daemon.loginUrl();
        System.out.println("Mở dashboard (tự đăng nhập): "+login);
        if(openBrowser)try{new ProcessBuilder("/usr/bin/open",login).inheritIO().start();}
        catch(Exception failed){System.out.println("Không mở được trình duyệt; hãy mở link ở trên.");}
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
            if(!Set.of("127.0.0.1:"+port(),"localhost:"+port()).contains(host==null?"":host)){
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
            String authorization=x.getRequestHeaders().getFirst("Authorization");
            if(authorization==null||!MessageDigest.isEqual(("Bearer "+token).getBytes(StandardCharsets.UTF_8),authorization.getBytes(StandardCharsets.UTF_8))){
                json(x,401,Map.of("error","UNAUTHORIZED"));
                return;
            }
            String requestOrigin=x.getRequestHeaders().getFirst("Origin");
            if(requestOrigin!=null&&!Set.of(origin,origin.replace("127.0.0.1","localhost")).contains(requestOrigin)){
                json(x,403,Map.of("error","INVALID_ORIGIN"));
                return;
            }
            if(path.equals("/api/events")&&method.equals("GET")){
                try { events(x); } catch (IOException disconnected) { /* SSE clients may close at any time. */ }
                return;
            }
            if(path.equals("/api/info")&&method.equals("GET")){
                json(x,200,Map.of("unsupported",LegacyBridge.unsupportedPaths(),"grinderRequired",LegacyBridge.grinderRequiredPaths(),"mode",fake?"fake":live?"live":p5==null?"offline":"p5","liveEnabled",live||p5!=null,"profileApprovalRequired",!live&&(p5==null||p5.profileApprovalRequired()),"appEntries",NativeApp.entries(),"message",fake?"Mô phỏng offline; chưa kết nối game.":live?"Chạy thật: ô Chung IP kết nối trực tiếp, ô IP riêng đi qua proxy SOCKS5 của nó; worker chỉ ra mạng qua relay đã ghim, proxy lỗi thì ô dừng.":p5==null?"P5 chưa mở; cấu hình đang offline.":"P5: ô "+p5.slot()+" → "+p5.ip()+":"+p5.port()+"; hết hạn "+p5.deadline()));
                return;
            }
            if(path.equals("/api/servers")&&method.equals("GET")){
                json(x,200,manager.servers());
                return;
            }
            if(path.equals("/api/slots")&&method.equals("GET")){
                json(x,200,manager.statuses());
                return;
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
                json(x,200,manager.proxies());
                return;
            }
            String[] parts=path.split("/");
            if(parts.length>=4&&parts[2].equals("slots")) {
                String id=parts[3];
                Profiles.id(id);
                if(parts.length==4&&method.equals("DELETE")){
                    manager.delete(id);
                    ok(x);
                    return;
                }
                if(parts.length==5){
                    String op=parts[4];
                    if(op.equals("prepare-p5")&&method.equals("POST")){json(x,200,manager.prepareP5(id,p5));return;}
                    if(op.equals("profile")&&method.equals("GET")){
                        json(x,200,manager.profile(id));
                        return;
                    }
                    if(op.equals("profile")&&method.equals("PUT")){
                        json(x,200,manager.save(id,body(x)));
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
                        manager.stop(id);
                        ok(x);
                        return;
                    }
                    if(op.equals("daily")&&method.equals("POST")){
                        json(x,200,manager.daily(id,Data.str(body(x),"action")));
                        return;
                    }
                    if(op.equals("ta-thu")&&method.equals("POST")){
                        json(x,200,manager.taThu(id,Data.str(body(x),"action")));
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
        } catch(IllegalArgumentException e){
            json(x,400,Map.of("error",safe(e)));
        }
        catch(IllegalStateException e){
            json(x,409,Map.of("error",safe(e)));
        }
        catch(Exception e){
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
    private void staticFile(HttpExchange x,String path)throws IOException {
        String name=switch(path){
            case "/"->"index.html";
            case "/app.js"->"app.js";
            case "/style.css"->"style.css";
            default->null;
        };
        if(name==null){
            json(x,404,Map.of("error","NOT_FOUND"));
            return;
        }
        x.getResponseHeaders().set("Content-Security-Policy","default-src 'self'; script-src 'self'; style-src 'self'; img-src 'self' blob:; connect-src 'self'; frame-ancestors 'none'; base-uri 'none'; form-action 'self'");
        try(InputStream in=FarmDaemon.class.getResourceAsStream("/farm/"+name)){
            bytes(x,200,name.endsWith(".js")?"text/javascript; charset=utf-8":name.endsWith(".css")?"text/css; charset=utf-8":"text/html; charset=utf-8",in.readAllBytes());
        }
    }
    private void events(HttpExchange x)throws IOException,InterruptedException {
        if(!streams.tryAcquire()){
            json(x,429,Map.of("error","SSE_LIMIT"));
            return;
        }
        try{
            x.getResponseHeaders().set("Content-Type","text/event-stream; charset=utf-8");
            x.sendResponseHeaders(200,0);
            OutputStream out=x.getResponseBody();
            while(!closed){
                out.write(("event: status\ndata: "+Json.write(manager.statuses())+"\n\n").getBytes(StandardCharsets.UTF_8));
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
