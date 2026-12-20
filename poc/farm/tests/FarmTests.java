package nso.farm;
import java.net.*;
import java.net.http.*;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.atomic.*;
import nso.poc.common.Json;
/** No game server, no third-party libraries. Real JVM/UDS/HTTP integration plus policy tests. */
public final class FarmTests {
    static int pass,fail;
    interface Test{
        void run()throws Exception;
    }
    static void test(String name,Test body){
        try{
            body.run();
            pass++;
            System.out.println("PASS "+name);
        }catch(Throwable e){
            fail++;
            System.out.println("FAIL "+name+" "+e);
            e.printStackTrace();
        }
    }
    static void check(boolean value,String message){
        if(!value)throw new AssertionError(message);
    }
    static void rejects(Test body,String code)throws Exception{
        try{
            body.run();
            throw new AssertionError("accepted "+code);
        }catch(IllegalArgumentException|IllegalStateException e){
            check(e.getMessage().contains(code),"expected "+code+" got "+e.getMessage());
        }
    }
    /** Raw HTTP/1.1 request, so tests can send any Host header (HttpClient refuses to set it). */
    static String raw(int port,String method,String path,String host,String origin,String token)throws Exception{
        return raw(port,method,path,host,origin,token,null);
    }
    static String raw(int port,String method,String path,String host,String origin,String token,String body)throws Exception{
        try(var socket=new Socket(InetAddress.getLoopbackAddress(),port)){
            socket.setSoTimeout(5000);
            byte[] payload=body==null?new byte[0]:body.getBytes(java.nio.charset.StandardCharsets.UTF_8);
            StringBuilder head=new StringBuilder(method+" "+path+" HTTP/1.1\r\nHost: "+host+"\r\nConnection: close\r\n");
            if(origin!=null)head.append("Origin: ").append(origin).append("\r\n");
            if(token!=null)head.append("Authorization: Bearer ").append(token).append("\r\n");
            if(body!=null)head.append("Content-Type: application/json\r\n");
            head.append("Content-Length: ").append(payload.length).append("\r\n\r\n");
            var out=socket.getOutputStream();out.write(head.toString().getBytes(java.nio.charset.StandardCharsets.US_ASCII));out.write(payload);out.flush();
            return new String(socket.getInputStream().readAllBytes(),java.nio.charset.StandardCharsets.UTF_8);
        }
    }
    static Map<String,Object> profile(String id){
        var p=Profiles.defaults(id);
        Data.section(p,"account").put("username","unit"+id);
        return p;
    }
    static Set<String> servers=Set.of("Bokken","Tessen");
    static Map<String,Object> valid(String id,Map<String,Object> p,Map<String,Map<String,Object>> all,Map<String,Map<String,Object>> proxies){
        return Profiles.validate(id,p,all,proxies,servers);
    }
    static Map<String,Object> self(){
        return Data.object("{\"inGame\":true,\"characterName\":\"fan\",\"map\":1,\"zone\":0,\"mp\":100,\"maxMp\":100,\"visibleCharacters\":[\"external\"]}");
    }
    static Map<String,Object> buffer(){
        var p=profile("02");
        p.put("role","BUFFER");
        Data.section(p,"buff").put("targetName","external");
        return valid("02",p,Map.of(),Map.of());
    }
    static Map<String,Object> first(SlotManager m){
        return Data.map(m.statuses().get(0));
    }
    public static void main(String[] args)throws Exception {
        test("platform: runtime root is fixed on macOS, configurable but validated on Linux, refused elsewhere",()->{
            var P=nso.poc.common.Platform.class;
            check(nso.poc.common.Platform.os("Mac OS X")==nso.poc.common.Platform.Os.MACOS&&nso.poc.common.Platform.os("Linux")==nso.poc.common.Platform.Os.LINUX
                &&nso.poc.common.Platform.os("Windows 11")==nso.poc.common.Platform.Os.OTHER,"os detection");
            var mac=nso.poc.common.Platform.Os.MACOS;var linux=nso.poc.common.Platform.Os.LINUX;
            check(nso.poc.common.Platform.runtimeRoot(mac,null).equals(Path.of("/private/tmp/nso-poc")),"mac default");
            check(nso.poc.common.Platform.runtimeRoot(mac,"/private/tmp/nso-poc/").equals(Path.of("/private/tmp/nso-poc")),"mac same root accepted");
            rejects(()->nso.poc.common.Platform.runtimeRoot(mac,"/var/lib/nso"),"NSO_POC_ROOT_UNSUPPORTED_ON_MACOS");
            check(nso.poc.common.Platform.runtimeRoot(linux,null).equals(Path.of("/tmp/nso-poc")),"linux default");
            check(nso.poc.common.Platform.runtimeRoot(linux,"/run/nso-farm").equals(Path.of("/run/nso-farm")),"linux override");
            for(String bad:List.of("relative/dir","/","/tmp","/tmp/../etc/nso","/tmp/nso/./x"))rejects(()->nso.poc.common.Platform.runtimeRoot(linux,bad),"INVALID_NSO_POC_ROOT");
            rejects(()->nso.poc.common.Platform.runtimeRoot(linux,"/tmp/"+"x".repeat(60)),"NSO_POC_ROOT_TOO_LONG");
            rejects(()->nso.poc.common.Platform.runtimeRoot(nso.poc.common.Platform.Os.OTHER,null),"UNSUPPORTED_PLATFORM");
            check(P!=null&&nso.poc.common.Platform.underRuntimeRoot(nso.poc.common.Platform.runtimeRoot().resolve("x/control.sock"))
                &&!nso.poc.common.Platform.underRuntimeRoot(nso.poc.common.Platform.runtimeRoot())&&!nso.poc.common.Platform.underRuntimeRoot(Path.of("/etc/x.sock")),"under root");
            String hdr1="Inter-|   Receive                                                |  Transmit",hdr2=" face |bytes    packets errs drop fifo frame compressed multicast|bytes";
            check(nso.poc.common.Platform.nonLoopbackInterfaces(List.of(hdr1,hdr2,"    lo:       0       0    0    0")).isEmpty(),"fresh netns: only lo");
            check(nso.poc.common.Platform.nonLoopbackInterfaces(List.of(hdr1,hdr2,"    lo: 0 0","  eth0: 1 2","dummy0: 0 0")).equals(List.of("eth0","dummy0")),"down or up, any non-lo counts");
            rejects(()->nso.poc.common.Platform.nonLoopbackInterfaces(List.of()),"PROC_NET_DEV_UNREADABLE");
            rejects(()->nso.poc.common.Platform.nonLoopbackInterfaces(List.of(hdr1,hdr2,"garbage")),"PROC_NET_DEV_UNREADABLE");
            Path mine=Files.createTempFile("nso-unshare",".bin");Files.setPosixFilePermissions(mine,java.nio.file.attribute.PosixFilePermissions.fromString("rwxr-xr-x"));
            check(nso.poc.common.Platform.unshareBinary("relative/unshare")==null&&nso.poc.common.Platform.unshareBinary("/nonexistent/unshare")==null,"NSO_POC_UNSHARE must be an existing absolute file");
            check(nso.poc.common.Platform.unshareBinary(mine.toString())==null,"NSO_POC_UNSHARE not owned by root must be refused");
            check(nso.poc.common.Platform.unshareBinary(null)==null||nso.poc.common.Platform.unshareBinary(null).endsWith("/unshare"),"default unshare lookup");
            check(nso.poc.common.Platform.networkDenyAvailable(),"this host must offer an OS network-deny layer for the real-worker suites");
            var prefix=nso.poc.common.Platform.networkDenyPrefix(Path.of("/x.sb"));
            check(prefix.get(0).endsWith("sandbox-exec")||prefix.get(0).endsWith("unshare"),"deny prefix "+prefix);
        });
        test("file secret store: AES-GCM round trip, owner-only files, tamper and swap detection, ref validation",()->{
            Path root=Files.createTempDirectory("nso-filestore");
            var store=new Secrets.FileStore(root.resolve("secrets"),root.resolve("secret.key"),true);
            check(!store.has("slot-01"),"empty store");
            char[] value="mật-khẩu \"x\"\n".toCharArray();store.put("slot-01",value);
            check(new String(value).chars().allMatch(c->c==0),"input cleared");
            check(new String(store.read("slot-01")).equals("mật-khẩu \"x\"\n"),"round trip");
            var perms=java.nio.file.attribute.PosixFilePermissions.toString(Files.getPosixFilePermissions(root.resolve("secrets/slot-01.sec")));
            check(perms.equals("rw-------"),"file perms "+perms);
            check(java.nio.file.attribute.PosixFilePermissions.toString(Files.getPosixFilePermissions(root.resolve("secret.key"))).equals("rw-------"),"key perms");
            check(java.nio.file.attribute.PosixFilePermissions.toString(Files.getPosixFilePermissions(root.resolve("secrets"))).equals("rwx------"),"dir perms");
            check(!new String(Files.readAllBytes(root.resolve("secrets/slot-01.sec")),java.nio.charset.StandardCharsets.ISO_8859_1).contains("khẩu")
                &&!Files.readString(root.resolve("secrets/slot-01.sec"),java.nio.charset.StandardCharsets.ISO_8859_1).contains("x\"\n"),"no plaintext on disk");
            store.put("notify","notify-file-canary".toCharArray());check(new String(store.read("notify")).equals("notify-file-canary"),"notification secret ref");
            store.put("proxy-p1","other".toCharArray());
            // A file moved to another ref fails authentication (AAD binds the ref).
            Files.copy(root.resolve("secrets/proxy-p1.sec"),root.resolve("secrets/slot-02.sec"));
            try{store.read("slot-02");throw new AssertionError("swapped secret accepted");}catch(java.io.IOException e){check(e.getMessage().equals("SECRET_FILE_INVALID"),e.getMessage());}
            byte[] bytes=Files.readAllBytes(root.resolve("secrets/slot-01.sec"));bytes[bytes.length-1]^=1;Files.write(root.resolve("secrets/slot-01.sec"),bytes);
            try{store.read("slot-01");throw new AssertionError("tampered secret accepted");}catch(java.io.IOException e){check(e.getMessage().equals("SECRET_FILE_INVALID"),e.getMessage());}
            // A new store instance (daemon restart) reads with the persisted key.
            check(new String(new Secrets.FileStore(root.resolve("secrets"),root.resolve("secret.key"),true).read("proxy-p1")).equals("other"),"key persisted");
            store.delete("proxy-p1");check(!store.has("proxy-p1"),"deleted");
            try{store.read("proxy-p1");throw new AssertionError("deleted read");}catch(java.io.IOException e){check(e.getMessage().equals("CREDENTIALS_REQUIRED"),e.getMessage());}
            for(String bad:List.of("../slot-01","slot-1","proxy-a/b","slot-01.sec"))rejects(()->store.has(bad),"INVALID_SECRET_REF");
            rejects(()->store.put("slot-03",new char[0]),"INVALID_SECRET_LENGTH");
            Files.setPosixFilePermissions(root.resolve("secret.key"),java.nio.file.attribute.PosixFilePermissions.fromString("rw-r--r--"));
            try{store.put("slot-03","x".toCharArray());throw new AssertionError("world-readable key used");}catch(java.io.IOException e){check(e.getMessage().equals("SECRET_KEY_PERMISSIONS"),e.getMessage());}
            Files.setPosixFilePermissions(root.resolve("secret.key"),java.nio.file.attribute.PosixFilePermissions.fromString("rw-------"));
            Files.setPosixFilePermissions(root.resolve("secrets"),java.nio.file.attribute.PosixFilePermissions.fromString("rwxr-xr-x"));
            try{store.has("slot-01");throw new AssertionError("open dir used");}catch(java.io.IOException e){check(e.getMessage().equals("SECRET_DIR_PERMISSIONS"),e.getMessage());}
            Files.setPosixFilePermissions(root.resolve("secrets"),java.nio.file.attribute.PosixFilePermissions.fromString("rwx------"));
            var noCreate=new Secrets.FileStore(root.resolve("s2"),root.resolve("missing.key"),false);
            try{noCreate.put("slot-01","x".toCharArray());throw new AssertionError("missing systemd key created");}catch(java.io.IOException e){check(e.getMessage().equals("SECRET_KEY_MISSING"),e.getMessage());}
            Files.write(root.resolve("short.key"),new byte[5]);Files.setPosixFilePermissions(root.resolve("short.key"),java.nio.file.attribute.PosixFilePermissions.fromString("r--------"));
            try{new Secrets.FileStore(root.resolve("s3"),root.resolve("short.key"),false).put("slot-01","x".toCharArray());throw new AssertionError("short key used");}catch(java.io.IOException e){check(e.getMessage().equals("SECRET_KEY_INVALID"),e.getMessage());}
            // Systemd 255+ ImportCredential mounts keys root:root 0440 (GROUP_READ is the ACL mask); self-managed keys remain 0600-only.
            byte[] validKey=new byte[32];for(int i=0;i<validKey.length;i++)validKey[i]=(byte)(i+1);
            Path sysKey=root.resolve("systemd.key");Files.write(sysKey,validKey);
            Files.setPosixFilePermissions(sysKey,java.nio.file.attribute.PosixFilePermissions.fromString("r--r-----"));
            var sysStore=new Secrets.FileStore(root.resolve("s4"),sysKey,false);
            sysStore.put("account-acc-12345678","pw-0440".toCharArray());
            check(new String(sysStore.read("account-acc-12345678")).equals("pw-0440"),"0440 systemd credential accepted");
            Files.setPosixFilePermissions(sysKey,java.nio.file.attribute.PosixFilePermissions.fromString("r--r--r--"));
            try{sysStore.put("account-acc-12345678","x".toCharArray());throw new AssertionError("world-readable systemd key used");}catch(java.io.IOException e){check(e.getMessage().equals("SECRET_KEY_PERMISSIONS"),e.getMessage());}
            Files.setPosixFilePermissions(sysKey,java.nio.file.attribute.PosixFilePermissions.fromString("rw-rw----"));
            try{sysStore.put("account-acc-12345678","x".toCharArray());throw new AssertionError("group-writable systemd key used");}catch(java.io.IOException e){check(e.getMessage().equals("SECRET_KEY_PERMISSIONS"),e.getMessage());}
            Files.setPosixFilePermissions(root.resolve("secret.key"),java.nio.file.attribute.PosixFilePermissions.fromString("rw-r-----"));
            try{store.put("slot-03","x".toCharArray());throw new AssertionError("0640 self-managed key used");}catch(java.io.IOException e){check(e.getMessage().equals("SECRET_KEY_PERMISSIONS"),e.getMessage());}
            Files.setPosixFilePermissions(root.resolve("secret.key"),java.nio.file.attribute.PosixFilePermissions.fromString("rw-------"));
        });
        test("frame pixels reflect subsequent repaints instead of cached first capture",()->{
            var image=new org.microemu.device.j2se.J2SEMutableImage(2,2);
            var graphics=((java.awt.image.BufferedImage)image.getImage()).createGraphics();
            try {
                graphics.setColor(new java.awt.Color(0x123456));graphics.fillRect(0,0,2,2);
                int[] first=nso.poc.worker.FramePixels.copy(image);
                graphics.setColor(new java.awt.Color(0xabcdef));graphics.fillRect(0,0,2,2);
                int[] second=nso.poc.worker.FramePixels.copy(image);
                check((first[0]&0xffffff)==0x123456&&(second[0]&0xffffff)==0xabcdef,"stale framebuffer");
                check((first[0]&0xffffff)==0x123456,"capture buffer mutated after repaint");
            }finally{graphics.dispose();}
        });
        test("json strict nested roundtrip / duplicates / trailing garbage",()->{
            var p=profile("01");check(Data.object(Json.write(p)).equals(p),"roundtrip");for(String s:List.of("{\"x\":1,\"x\":2}","{\"x\":tru}","{}x","{\"x\":01}","[1,]","{\"x\":\"\\q\"}"))rejects(()->Data.parse(s),"INVALID_JSON");
        });
        test("profile types, ranges and unknown fields",()->{
            var p=profile("01");Data.section(p,"combat").put("attackRange",2001);rejects(()->valid("01",p,Map.of(),Map.of()),"INVALID_NUMBER");p.put("bogus",true);rejects(()->valid("01",p,Map.of(),Map.of()),"UNKNOWN_SETTING");
        });
        test("no plaintext credentials in profiles",()->{
            var p=profile("01");Data.section(p,"account").put("password","canary-secret");rejects(()->valid("01",p,Map.of(),Map.of()),"SECRETS_NOT_ALLOWED");
        });
        test("secret store clears caller buffer and deletes reference",()->{
            var secretStore=new Secrets.Memory();char[] canary="test-secret".toCharArray();secretStore.put("slot-01",canary);
            check(canary[0]==0&&secretStore.has("slot-01"),"secret lifetime");
            char[] retrieved=secretStore.read("slot-01");check(new String(retrieved).equals("test-secret"),"secret retrieval");Arrays.fill(retrieved,'\0');
            check(secretStore.read("slot-01")[0]=='t',"read returned shared buffer");secretStore.delete("slot-01");check(!secretStore.has("slot-01"),"secret deletion");
        });
        test("BUFFER clears grinding, requires BY_NAME target",()->{
            var p=buffer();for(String k:List.of("normal","elite","leader","huntTatl"))check(!Data.bool(Data.section(p,"combat"),k),"combat enabled");Data.section(p,"buff").put("targetName","");rejects(()->valid("02",p,Map.of(),Map.of()),"BUFF_TARGET_NAME_REQUIRED");
        });
        test("leader validation: self, cycle, server, missing",()->{
            var a=profile("01");var b=profile("02");Data.section(a,"party").put("leaderSlot","01");rejects(()->valid("01",a,Map.of(),Map.of()),"LEADER_CYCLE");Data.section(a,"party").put("leaderSlot","02");rejects(()->valid("01",a,Map.of(),Map.of()),"LEADER_SLOT_NOT_FOUND");Data.section(b,"party").put("leaderSlot","01");rejects(()->valid("01",a,Map.of("02",b),Map.of()),"LEADER_CYCLE");Data.section(b,"party").put("leaderSlot","");Data.section(b,"account").put("server","Tessen");rejects(()->valid("01",a,Map.of("02",b),Map.of()),"LEADER_SERVER_MISMATCH");
        });
        test("proxy capacity counts configured assignments",()->{
            var p=profile("01");var other=profile("02");Data.section(p,"network").put("group","proxy-one");Data.section(other,"network").put("group","proxy-one");rejects(()->valid("01",p,Map.of(),Map.of()),"PROXY_NOT_FOUND");rejects(()->valid("01",p,Map.of("02",other),Map.of("proxy-one",Map.of("maxSlots",1))),"PROXY_CAPACITY");
        });
        test("automatic proxy assignment selects first available endpoint",()->{
            var p=profile("01"); Data.section(p,"network").put("group","auto");
            var other=profile("02"); Data.section(other,"network").put("group","proxy-a");
            var assigned=valid("01",p,Map.of("02",other),Map.of("proxy-a",Map.of("maxSlots",1),"proxy-b",Map.of("maxSlots",1)));
            check(Data.section(assigned,"network").get("group").equals("proxy-b"),"overfilled proxy");
        });
        test("buff waits for external target / low MP / watchdog",()->{
            var p=buffer();var s=self();check(BuffPolicy.decide(p,s,null,false).buffActive(),"not buffing");s.put("mp",20);check(BuffPolicy.decide(p,s,null,false).reason().equals("RECOVERING_MP"),"MP reserve");s.put("mp",100);s.put("visibleCharacters",List.of());check(BuffPolicy.decide(p,s,null,false).reason().equals("WAITING_TARGET"),"target missing");check(!BuffPolicy.decide(p,self(),null,true).grindActive(),"buffer became grinder");
        });
        test("buff waits when leader offline or changes map / zone",()->{
            var p=buffer();var s=self();var l=self();l.put("inGame",false);check(BuffPolicy.decide(p,s,l,false).reason().equals("WAITING_LEADER"),"offline");l.put("inGame",true);l.put("map",2);check(!BuffPolicy.decide(p,s,l,false).buffActive(),"map");l.put("map",1);l.put("zone",1);check(!BuffPolicy.decide(p,s,l,false).buffActive(),"zone");
        });
        test("persist 0600, reload CONFIGURED, no desired auto-resume",()->{
            Path root=Files.createTempDirectory("nso-profile-test");try(var m=new SlotManager(root,id->{
                throw new AssertionError();
            },new Secrets.Memory(),true,System::currentTimeMillis)){
                m.save("01",profile("01"));check(Files.getPosixFilePermissions(root.resolve("profiles/01.json")).equals(java.nio.file.attribute.PosixFilePermissions.fromString("rw-------")),"file permissions");
            }
            try(var m=new SlotManager(root,id->{
                throw new AssertionError();
            },new Secrets.Memory(),true,System::currentTimeMillis)){
                check(first(m).get("state").equals("CONFIGURED"),"reload state");
            }
        });
        test("real mode never enters simulated RUNNING",()->{
            try(var m=new SlotManager(Files.createTempDirectory("nso-gate"),id->{
                throw new AssertionError("must not spawn");
            },new Secrets.Memory(),false,System::currentTimeMillis)){
                m.save("01",profile("01"));rejects(()->m.start("01"),"NETWORK_GATE_P5");check(first(m).get("state").equals("CONFIGURED"),"false state");
            }
        });
        test("notifier: opt-in, loopback transport, coalescing, hourly cap, redaction and host rejection",()->{
            Path root=Files.createTempDirectory("nso-notify");var secrets=new Secrets.Memory();AtomicLong clock=new AtomicLong(1_000_000);List<String> payloads=Collections.synchronizedList(new ArrayList<>());
            var server=com.sun.net.httpserver.HttpServer.create(new InetSocketAddress("127.0.0.1",0),16);
            server.createContext("/",x->{payloads.add(new String(x.getRequestBody().readAllBytes(),java.nio.charset.StandardCharsets.UTF_8));x.sendResponseHeaders(204,-1);x.close();});server.start();
            try(var n=new Notifier(root,secrets,java.time.ZoneId.of("Asia/Ho_Chi_Minh"),clock::get,(target,bytes)->{
                check("api.telegram.org".equals(target.getHost()),"non-fixed target");
                var connection=(HttpURLConnection)URI.create("http://127.0.0.1:"+server.getAddress().getPort()+"/").toURL().openConnection(Proxy.NO_PROXY);
                connection.setConnectTimeout(2000);connection.setReadTimeout(2000);connection.setDoOutput(true);connection.setRequestMethod("POST");
                try{try(var out=connection.getOutputStream()){out.write(bytes);}check(connection.getResponseCode()==204,"loopback delivery");}finally{connection.disconnect();}
            })) {
                var event=Map.<String,Object>of("at",clock.get(),"code","ERROR","detail",Map.of("error","DISCONNECTED"));
                n.offer("01",event,"private-character");check(!Data.bool(n.status(),"enabled")&&payloads.isEmpty(),"default enabled");rejects(n::test,"NOTIFY_DISABLED");
                char[] secret="123456:unit-canary_token".toCharArray();n.credentials(secret);check(secret[0]==0,"secret not erased");
                var cfg=Notifier.defaults();cfg.putAll(Map.of("enabled",true,"chatId","-1234"));n.configure(cfg);
                n.offer("01",event,"private-character");await(()->number(n.status(),"sent")==1,"first delivery");
                check(!payloads.get(0).contains("private-character")&&!payloads.get(0).contains("unit-canary_token")&&payloads.get(0).contains("Ô 01"),"payload leak");
                n.offer("01",event,"private-character");await(()->number(n.status(),"coalesced")==1,"coalescing");
                n.offer("01",Map.of("at",clock.get(),"code","DAILY_FINISHED","detail",Map.of("result","DONE")),"private-character");
                for(int i=2;i<=22;i++)n.offer(String.format("%02d",i),event,"private-character");
                await(()->number(n.status(),"limited")==2&&number(n.status(),"sent")==20,"hourly cap");
                clock.addAndGet(3_600_001);cfg.put("includeCharacterName",true);n.configure(cfg);n.offer("01",event,"opt-in-character");await(()->number(n.status(),"sent")==21,"hourly reset");
                check(payloads.get(payloads.size()-1).contains("opt-in-character"),"name opt-in ignored");
                check(!Json.write(n.status()).contains("unit-canary_token")&&!Files.readString(root.resolve("notify.json")).contains("unit-canary_token"),"secret in JSON");
                check(Files.getPosixFilePermissions(root.resolve("notify.json")).equals(java.nio.file.attribute.PosixFilePermissions.fromString("rw-------")),"notify file perms");
            }finally{server.stop(0);}
            for(String bad:List.of("http://discord.com/api/webhooks/123/abcdefghijk","https://evil.invalid/api/webhooks/123/abcdefghijk","https://discord.com.evil.invalid/api/webhooks/123/abcdefghijk","https://discord.com@evil.invalid/api/webhooks/123/abcdefghijk","https://discord.com/api/webhooks/123/abcdefghijk?x=1","https://discord.com:444/api/webhooks/123/abcdefghijk"))rejects(()->Notifier.destination("discord",bad.toCharArray()),"INVALID_NOTIFY_SECRET");
            var discordConfig=Notifier.defaults();discordConfig.put("kind","discord");discordConfig.remove("chatId");check("".equals(Notifier.validate(discordConfig).get("chatId")),"optional Discord chatId");
            check(Notifier.destination("discord","https://discord.com/api/webhooks/123/abcdefghijk".toCharArray()).getHost().equals("discord.com"),"discord valid");
            rejects(()->Notifier.destination("telegram","1:abc/../../bad".toCharArray()),"INVALID_NOTIFY_SECRET");
        });
        test("notifier queue is bounded and a blocked transport never blocks the supervisor producer",()->{
            var secrets=new Secrets.Memory();var entered=new java.util.concurrent.CountDownLatch(1);var release=new java.util.concurrent.CountDownLatch(1);
            try(var n=new Notifier(Files.createTempDirectory("nso-notify-queue"),secrets,java.time.ZoneOffset.UTC,System::currentTimeMillis,(uri,bytes)->{entered.countDown();release.await();})) {
                n.credentials("123456:queue-test-canary".toCharArray());var cfg=Notifier.defaults();cfg.putAll(Map.of("enabled",true,"chatId","1"));n.configure(cfg);
                var event=Map.<String,Object>of("at",1L,"code","ERROR","detail",Map.of());n.offer("01",event,"");check(entered.await(2,java.util.concurrent.TimeUnit.SECONDS),"no transport");
                long begin=System.nanoTime();for(int i=0;i<1000;i++)n.offer("02",event,"");
                check(System.nanoTime()-begin<1_000_000_000L&&number(n.status(),"queued")<=128&&number(n.status(),"dropped")>0,"producer blocked / queue unbounded");
                cfg.put("enabled",false);n.configure(cfg);release.countDown();
            }finally{release.countDown();}
        });
        test("notification API is admin only, event history is viewer-readable and secrets stay redacted",()->{
            Path root=Files.createTempDirectory("nso-notify-api");var secrets=new Secrets.Memory();var remote=new RemoteAccess(List.of(),false,true);
            try(var daemon=new FarmDaemon(root,0,true,secrets,null,false,FarmDaemon.LIVE_DNS,remote)) {
                daemon.start();String admin=Files.readString(root.resolve("token")).trim(),viewer=Files.readString(root.resolve("viewer-token")).trim(),host="127.0.0.1:"+daemon.port();
                for(String path:List.of("/api/notify","/api/notify/credentials","/api/notify/test"))for(String method:List.of("GET","PUT","POST"))check(raw(daemon.port(),method,path,host,null,viewer,"{}").startsWith("HTTP/1.1 403"),"viewer notify access "+method+path);
                check(raw(daemon.port(),"PUT","/api/slots/01/profile",host,null,admin,Json.write(profile("01"))).startsWith("HTTP/1.1 200"),"profile");
                check(raw(daemon.port(),"GET","/api/slots/01/events?since=0",host,null,viewer).startsWith("HTTP/1.1 200"),"viewer events");
                check(raw(daemon.port(),"GET","/api/slots/01/events?since=bad",host,null,viewer).contains("INVALID_EVENT_SINCE"),"invalid since");
                check(raw(daemon.port(),"PUT","/api/notify/credentials",host,null,admin,Json.write(Map.of("secret","123456:api-test-canary"))).startsWith("HTTP/1.1 200"),"secret save");
                String state=raw(daemon.port(),"GET","/api/notify",host,null,admin);check(state.contains("secretStored")&&!state.contains("api-test-canary"),"response leak");
            }
        });
        test("Fan reconnect restores home before the first snapshot can recapture a village position",()->{
            AtomicLong clock=new AtomicLong(1000);AtomicBoolean online=new AtomicBoolean(true);List<SnapshotWorker> workers=new ArrayList<>();var home=Map.<String,Object>of("map",14,"zone",2,"x",100,"y",100);
            try(var m=new SlotManager(Files.createTempDirectory("nso-fan-home"),id->{var w=new SnapshotWorker(()->Map.of("inGame",online.get(),"homeAnchor",home,"mp",100,"maxMp",100,"visibleCharacters",List.of("external")));workers.add(w);return w;},new Secrets.Memory(),true,clock::get)) {
                var p=buffer();Data.section(p,"buff").put("reviveSelf",true);m.save("02",p);m.start("02");m.tick();online.set(false);m.tick();online.set(true);clock.addAndGet(60_000);m.tick();
                check(workers.size()==2,"no replacement");var commands=workers.get(1).commands;int coord=-1,snapshot=-1;
                for(int i=0;i<commands.size();i++){if("coordination".equals(commands.get(i).get("cmd"))&&coord<0){coord=i;check(Json.write(Data.section(commands.get(i),"home")).equals(Json.write(home)),"home changed");}if("snapshot".equals(commands.get(i).get("cmd"))&&snapshot<0)snapshot=i;}
                check(coord>=0&&coord<snapshot,"home restored too late");
            }
        });
        test("Fan self-revive profile migration and fake worker returns to its home anchor",()->{
            var old=buffer();Data.section(old,"buff").remove("reviveSelf");Data.section(old,"buff").remove("reviveSelfWaitSeconds");check(!Data.bool(Data.section(valid("02",old,Map.of(),Map.of()),"buff"),"reviveSelf"),"migration");
            var bad=profile("01");Data.section(bad,"buff").put("reviveSelf",true);rejects(()->valid("01",bad,Map.of(),Map.of()),"SELF_REVIVE_BUFFER_ONLY");
            Path root=Files.createTempDirectory("nso-fan-recovery"),work=nso.poc.common.Platform.runtimeRoot().resolve("fan-recovery-"+UUID.randomUUID().toString().substring(0,6));Map<String,ProcessWorker> workers=new HashMap<>();
            try(var m=new SlotManager(root,id->{var w=new ProcessWorker(work.resolve(id),true);workers.put(id,w);return w;},new Secrets.Memory(),true,System::currentTimeMillis)) {
                var p=buffer();Data.section(p,"buff").putAll(Map.of("reviveSelf",true,"reviveSelfWaitSeconds",10));m.save("02",p);m.start("02");m.tick();m.tick();
                var w=workers.get("02");w.request(Map.of("cmd","simulate","hp",0));m.tick();w.request(Map.of("cmd","simulate","advanceMs",10_001));m.tick();m.tick();
                check(number(Data.map(first(m).get("snapshot")),"villageRequests")==1,"no village or repeated village");
                w.request(Map.of("cmd","simulate","hp",100,"map",2,"zone",3));m.tick();m.tick();
                check(number(Data.map(first(m).get("snapshot")),"map")==1&&!Boolean.TRUE.equals(Data.map(first(m).get("snapshot")).get("grindActive")),"not back home / grinding");
                check(m.events("02",-1).stream().anyMatch(e->"REVIVE_TIMEOUT".equals(e.get("code"))),"no Fan event");
            }
        });
        test("revive timeout: remap only, one village request per death, failure after sixty seconds",()->{
            AtomicLong clock=new AtomicLong(1000);Map<String,Object> snap=new HashMap<>(Map.of("inGame",true,"map",14,"zone",0,"hp",100));var w=new SnapshotWorker(()->new HashMap<>(snap));
            try(var m=new SlotManager(Files.createTempDirectory("nso-revive"),id->w,new Secrets.Memory(),true,clock::get)) {
                var p=profile("01");Data.section(p,"support").putAll(Map.of("remap",true,"reviveWaitSeconds",10));m.save("01",p);m.start("01");m.tick();
                snap.put("hp",0);m.tick();clock.addAndGet(9999);m.tick();check(w.commands.stream().noneMatch(c->"returnToVillage".equals(c.get("cmd"))),"early return");
                clock.incrementAndGet();m.tick();clock.addAndGet(60_000);m.tick();m.tick();check(w.commands.stream().filter(c->"returnToVillage".equals(c.get("cmd"))).count()==1,"repeated return");
                check(m.events("01",-1).stream().filter(e->"REVIVE_FAILED".equals(e.get("code"))).count()==1,"failure event");
                snap.put("hp",100);m.tick();snap.put("hp",0);m.tick();clock.addAndGet(10_000);m.tick();check(w.commands.stream().filter(c->"returnToVillage".equals(c.get("cmd"))).count()==2,"next death not rearmed");
                m.stop("01");Data.section(p,"support").put("remap",false);m.save("01",p);m.start("01");m.tick();clock.addAndGet(600_000);m.tick();check(w.commands.stream().filter(c->"returnToVillage".equals(c.get("cmd"))).count()==2,"remap off ignored");
            }
            var old=profile("01");Data.section(old,"support").remove("reviveWaitSeconds");check(((Number)Data.section(valid("01",old,Map.of(),Map.of()),"support").get("reviveWaitSeconds")).intValue()==60,"migration");
            for(int bad:List.of(9,601)){var p=profile("01");Data.section(p,"support").put("reviveWaitSeconds",bad);rejects(()->valid("01",p,Map.of(),Map.of()),"reviveWaitSeconds");}
        });
        test("death safety: sliding hour, no repeated zero-HP deaths, sticky stop and explicit continue",()->{
            var tracker=new DeathTracker();tracker.died(1000);tracker.died(2000);check(tracker.count(3_600_999)==2&&tracker.count(3_601_000)==1,"window boundary");
            var old=profile("01");Data.section(old,"support").remove("deathLimitPerHour");Data.section(old,"support").remove("onDeathLimit");check(((Number)Data.section(valid("01",old,Map.of(),Map.of()),"support").get("deathLimitPerHour")).intValue()==0,"migration");
            for(int bad:List.of(-1,61)){var p=profile("01");Data.section(p,"support").put("deathLimitPerHour",bad);rejects(()->valid("01",p,Map.of(),Map.of()),"deathLimitPerHour");}
            for(String mode:List.of("NOTIFY","STOP_GRIND")) {
                AtomicLong clock=new AtomicLong(1000);Map<String,Object> snap=new HashMap<>(Map.of("inGame",true,"map",14,"zone",0,"hp",100));var w=new SnapshotWorker(()->new HashMap<>(snap));
                try(var m=new SlotManager(Files.createTempDirectory("nso-deaths"),id->w,new Secrets.Memory(),true,clock::get)) {
                    var p=profile("01");Data.section(p,"support").putAll(Map.of("deathLimitPerHour",2,"onDeathLimit",mode));m.save("01",p);m.start("01");m.tick();
                    snap.put("hp",0);m.tick();m.tick();check(((Number)first(m).get("deathsLastHour")).intValue()==1,"zero hp counted twice");
                    snap.put("hp",100);m.tick();snap.put("hp",0);m.tick();
                    check(w.commands.stream().anyMatch(c->"deactivate".equals(c.get("cmd")))==mode.equals("STOP_GRIND"),"wrong death action");
                    check(m.events("01",-1).stream().filter(e->"DEATH_LIMIT".equals(e.get("code"))).count()==1,"limit event");
                    if(mode.equals("NOTIFY")) {
                        Data.section(p,"support").put("onDeathLimit","STOP_GRIND");m.save("01",p);m.tick();check("DEATH_LIMIT".equals(first(m).get("reason")),"new stop policy not applied");
                        Data.section(p,"support").put("onDeathLimit","NOTIFY");m.save("01",p);m.tick();
                    }
                    clock.addAndGet(DeathTracker.WINDOW_MS+1);snap.put("hp",100);m.tick();check(((Number)first(m).get("deathsLastHour")).intValue()==0,"old deaths remain");
                    if(mode.equals("STOP_GRIND")){check("DEATH_LIMIT".equals(first(m).get("reason")),"auto-resumed");Data.section(p,"support").put("onDeathLimit","NOTIFY");m.save("01",p);m.tick();check("GRINDING".equals(first(m).get("reason")),"explicit continue failed");}
                }
            }
        });
        test("bag safety: migration, ranges, three actions, one event per full episode, early quest result",()->{
            var old=profile("01");Data.section(old,"support").remove("onBagFull");Data.section(old,"support").remove("bagFullBelow");
            check("NOTIFY".equals(Data.section(valid("01",old,Map.of(),Map.of()),"support").get("onBagFull")),"migration");
            for(Object bad:List.of(-1,11)){var p=profile("01");Data.section(p,"support").put("bagFullBelow",bad);rejects(()->valid("01",p,Map.of(),Map.of()),"bagFullBelow");}
            for(String mode:List.of("NOTIFY","STOP_GRIND","CONTINUE")) {
                AtomicLong clock=new AtomicLong(1_000_000);Map<String,Object> snap=new HashMap<>(Map.of("inGame",true,"map",14,"zone",0,"hp",100,"bagSize",24,"bagFree",24));
                var worker=new SnapshotWorker(()->new HashMap<>(snap));
                try(var m=new SlotManager(Files.createTempDirectory("nso-bag"),id->worker,new Secrets.Memory(),true,clock::get)) {
                    var p=profile("01");Data.section(p,"support").put("onBagFull",mode);m.save("01",p);m.start("01");m.tick();
                    m.daily("01","start");m.tick();snap.put("bagFree",1);m.tick();
                    check("BAG_FULL".equals(Data.map(first(m).get("daily")).get("lastResult")),"quest did not end early "+first(m));m.tick();m.tick();
                    check(worker.commands.stream().anyMatch(c->"deactivate".equals(c.get("cmd")))==mode.equals("STOP_GRIND"),"wrong action "+mode);
                    check(m.events("01",-1).stream().filter(e->"BAG_FULL".equals(e.get("code"))).count()==1,"repeated full event");
                    snap.remove("bagFree");m.tick();check(Boolean.TRUE.equals(first(m).get("bagFull")),"missing telemetry cleared bag latch");
                    snap.put("bagFree",24);m.tick();snap.put("bagFree",0);m.tick();check(m.events("01",-1).stream().filter(e->"BAG_FULL".equals(e.get("code"))).count()==2,"not rearmed");
                }
            }
        });
        test("slot events: bounded ring, private rotated files, safe details, death and disconnect transitions",()->{
            Path root=Files.createTempDirectory("nso-events");var events=new SlotEvents(root);
            for(int i=0;i<205;i++)events.add("01",i,"LEVEL_UP",Map.of("level",i));
            check(events.since("01",-1).size()==200&&events.since("01",203).size()==1,"ring/since");
            rejects(()->events.add("01",1,"ERROR",Map.of("username","private")),"INVALID_EVENT_DETAIL");
            Path file=root.resolve("events/slot-01.jsonl");check(Files.getPosixFilePermissions(file).equals(java.nio.file.attribute.PosixFilePermissions.fromString("rw-------")),"permissions");
            Files.writeString(file,"x".repeat((int)SlotEvents.MAX_BYTES));events.add("01",206,"DIED",Map.of("map",14));check(Files.exists(file.resolveSibling("slot-01.jsonl.1")),"rotation");
            AtomicLong clock=new AtomicLong(1000);Map<String,Object> snap=new HashMap<>(Map.of("inGame",true,"hp",10,"level",1,"map",14,"zone",2));
            try(var m=new SlotManager(root,id->new SnapshotWorker(()->new HashMap<>(snap)),new Secrets.Memory(),true,clock::get)) {
                m.save("01",profile("01"));m.start("01");m.tick();snap.put("hp",0);m.tick();m.tick();snap.put("hp",10);snap.put("level",2);m.tick();snap.put("inGame",false);m.tick();
                var codes=m.events("01",-1).stream().map(e->e.get("code")).toList();
                check(Collections.frequency(codes,"DIED")==1&&codes.containsAll(List.of("IN_GAME","REVIVED","LEVEL_UP","DISCONNECTED")),"transitions "+codes);
            }
            check(RemoteAccess.viewerAllowed("GET","/api/slots/01/events")&&!RemoteAccess.viewerAllowed("POST","/api/slots/01/events"),"viewer allowlist");
        });
        test("schedule time zone: flag overrides env, invalid IDs fail, 06:00 Vietnam is 23:00 UTC",()->{
            check(FarmDaemon.timeZone("Asia/Ho_Chi_Minh","UTC").getId().equals("Asia/Ho_Chi_Minh"),"precedence");
            check(FarmDaemon.timeZone(null,"UTC").getId().equals("UTC"),"env");
            check(FarmDaemon.timeZone(null,null).equals(java.time.ZoneId.systemDefault()),"default changed");
            rejects(()->FarmDaemon.timeZone("invalid/timezone",null),"INVALID_TIME_ZONE");
            AtomicLong clock=new AtomicLong(java.time.Instant.parse("2026-12-08T22:59:00Z").toEpochMilli());
            try(var m=new SlotManager(Files.createTempDirectory("nso-zone"),id->new SnapshotWorker(()->Map.of("inGame",true,"map",14,"zone",0)),new Secrets.Memory(),true,clock::get)) {
                m.zone(java.time.ZoneId.of("Asia/Ho_Chi_Minh"));var p=profile("01");Data.section(p,"daily").putAll(Map.of("schedule",true,"time","06:00"));
                m.save("01",p);m.start("01");m.tick();m.tick();check("IDLE".equals(Data.map(first(m).get("daily")).get("phase")),"early");
                clock.addAndGet(60_000);m.tick();check("QUESTING".equals(Data.map(first(m).get("daily")).get("phase")),"not due at Vietnam 06:00");
                check("+07:00".equals(m.timeInfo().get("utcOffset")),"offset");
            }
        });
        test("a terminal failure after maintenance clears the maintenance reason",()->{
            AtomicLong clock=new AtomicLong();AtomicReference<String> fatal=new AtomicReference<>("MAINTENANCE");
            try(var m=new SlotManager(Files.createTempDirectory("nso-maint-terminal"),id->new SnapshotWorker(()->Map.of("inGame",false,"fatalError",fatal.get())),new Secrets.Memory(),true,clock::get)) {
                m.save("01",profile("01"));m.start("01");m.tick();fatal.set("BAD_PASSWORD");clock.set(SlotManager.MAINTENANCE_RETRY_MS);m.tick();
                check("ERROR".equals(first(m).get("state"))&&"BAD_PASSWORD".equals(first(m).get("error"))&&"".equals(first(m).get("reason")),"stale maintenance reason");
            }
        });
        test("maintenance waits five minutes without spending retries, recovers or expires after eight hours",()->{
            AtomicLong clock=new AtomicLong(0);AtomicBoolean maintenance=new AtomicBoolean(true);AtomicInteger spawns=new AtomicInteger();
            try(var m=new SlotManager(Files.createTempDirectory("nso-maintenance"),id->{spawns.incrementAndGet();return new SnapshotWorker(()->maintenance.get()?Map.of("inGame",false,"fatalError","MAINTENANCE"):Map.of("inGame",true));},new Secrets.Memory(),true,clock::get)) {
                m.save("01",profile("01"));m.start("01");m.tick();
                check("WAITING_MAINTENANCE".equals(first(m).get("reason")),"maintenance branch");
                clock.set(SlotManager.MAINTENANCE_RETRY_MS-1);m.tick();check(spawns.get()==1,"early retry");
                clock.incrementAndGet();m.tick();check(spawns.get()==2&&((Number)first(m).get("retries")).intValue()==0,"retry spent budget");
                clock.set(SlotManager.MAINTENANCE_MAX_MS+1);m.tick();check("MAINTENANCE_TOO_LONG".equals(first(m).get("error"))&&"ERROR".equals(first(m).get("state")),"expiry");
                m.start("01");m.tick();maintenance.set(false);clock.addAndGet(SlotManager.MAINTENANCE_RETRY_MS);m.tick();check("RUNNING".equals(first(m).get("state")),"did not recover");
                m.stop("01");var p=profile("01");Data.section(p,"support").put("autoReconnect",false);m.save("01",p);maintenance.set(true);m.start("01");m.tick();check("ERROR".equals(first(m).get("state")),"autoReconnect false");
            }
        });
        test("stable sessions reset consecutive retries but retain cumulative reconnects",()->{
            AtomicLong clock=new AtomicLong(1000);AtomicBoolean online=new AtomicBoolean(true);
            try(var m=new SlotManager(Files.createTempDirectory("nso-stable"),id->new SnapshotWorker(()->Map.of("inGame",online.get())),new Secrets.Memory(),true,clock::get)) {
                m.save("01",profile("01"));m.start("01");m.tick();
                for(int i=0;i<5;i++) {
                    clock.addAndGet(SlotManager.STABLE_SESSION_MS);m.tick();online.set(false);m.tick();
                    check("RECONNECTING".equals(first(m).get("state")),"sporadic failure exhausted budget");
                    clock.addAndGet(60_000);online.set(true);m.tick();
                }
                check(((Number)first(m).get("reconnects")).intValue()==5,"lost reconnect total");
            }
        });
        test("server busy uses slow wait immediately and preserves terminal errors",()->{
            for(String text:List.of("Máy chủ đang quá tải","Vui lòng thử lại sau","Server busy"))
                check("SERVER_BUSY".equals(LegacyGamePort.classifyError(text)),text);
            check("BAD_PASSWORD".equals(LegacyGamePort.classifyError("Sai mật khẩu, thử lại sau")),"priority");
            for(String text:List.of("Tham gia lôi đài","Chiến trường","Mua vật phẩm","Nâng cấp vũ khí"))
                check("OTHER".equals(LegacyGamePort.dailyKind(0,"Nhiệm vụ",text)),text);
            check("KILL".equals(LegacyGamePort.dailyKind(10,"Mùa đông","Diệt quái")),"accent collision");
            try(var m=new SlotManager(Files.createTempDirectory("busy"),id->new SnapshotWorker(()->Map.of("inGame",false,"fatalError","SERVER_BUSY","loginPhase","ERROR")),new Secrets.Memory(),true,()->1000L)){
                m.save("01",profile("01"));m.start("01");m.tick();
                check("WAITING_SERVER".equals(first(m).get("reason"))&&((Number)first(m).get("nextRetry")).longValue()>=301000,"slow retry "+first(m));
            }
        });
        test("unexplained connection failures fall back to the slow maintenance wait, recover or expire",()->{
            AtomicLong clock=new AtomicLong(0);AtomicBoolean down=new AtomicBoolean(true);AtomicInteger spawns=new AtomicInteger();
            try(var m=new SlotManager(Files.createTempDirectory("nso-outage"),id->{spawns.incrementAndGet();return new SnapshotWorker(()->down.get()?Map.of("inGame",false,"loginPhase","ERROR","fatalError","CONNECT_FAILED"):Map.of("inGame",true));},new Secrets.Memory(),true,clock::get)) {
                m.save("01",profile("01"));m.start("01");m.tick();
                for(int i=0;i<5;i++){clock.set(((Number)first(m).get("nextRetry")).longValue());m.tick();}
                check(spawns.get()==6&&"RECONNECTING".equals(first(m).get("state"))&&"WAITING_SERVER".equals(first(m).get("reason")),"budget not converted: "+first(m));
                long start=clock.get();
                check(((Number)first(m).get("nextRetry")).longValue()==start+SlotManager.MAINTENANCE_RETRY_MS,"slow interval");
                check(((Number)first(m).get("retryInMs")).longValue()==SlotManager.MAINTENANCE_RETRY_MS,"countdown");
                clock.set(start+SlotManager.MAINTENANCE_RETRY_MS);m.tick();
                check(spawns.get()==7&&"WAITING_SERVER".equals(first(m).get("reason")),"slow retry");
                var codes=m.events("01",-1).stream().map(e->e.get("code")).toList();
                check(codes.contains("SERVER_UNREACHABLE_STARTED"),"start event "+codes);
                clock.set(start+SlotManager.MAINTENANCE_MAX_MS+1);m.tick();
                check("ERROR".equals(first(m).get("state"))&&"SERVER_UNREACHABLE_TOO_LONG".equals(first(m).get("error")),"expiry "+first(m));
                m.start("01");m.tick();for(int i=0;i<5;i++){clock.set(((Number)first(m).get("nextRetry")).longValue());m.tick();}
                down.set(false);clock.set(((Number)first(m).get("nextRetry")).longValue());m.tick();
                check("RUNNING".equals(first(m).get("state"))&&"".equals(first(m).get("error")),"did not recover "+first(m));
                check(m.events("01",-1).stream().anyMatch(e->"SERVER_REACHABLE".equals(e.get("code"))),"recovery event");
                // Back in game, the next unexplained failure that finds the budget spent waits slowly again.
                down.set(true);m.tick();check("WAITING_SERVER".equals(first(m).get("reason")),"outage state not reset");
            }
            try(var m=new SlotManager(Files.createTempDirectory("nso-outage-off"),id->new SnapshotWorker(()->Map.of("inGame",false,"loginPhase","ERROR","fatalError","CONNECT_FAILED")),new Secrets.Memory(),true,clock::get)) {
                var p=profile("01");Data.section(p,"support").put("autoReconnect",false);m.save("01",p);m.start("01");m.tick();
                check("ERROR".equals(first(m).get("state"))&&"CONNECT_FAILED".equals(first(m).get("error")),"autoReconnect false must stop");
            }
        });
        test("a maintenance message during the slow wait keeps the same eight-hour window",()->{
            AtomicLong clock=new AtomicLong(0);AtomicReference<String> fatal=new AtomicReference<>("CONNECT_FAILED");
            try(var m=new SlotManager(Files.createTempDirectory("nso-outage-maint"),id->new SnapshotWorker(()->Map.of("inGame",false,"loginPhase","ERROR","fatalError",fatal.get())),new Secrets.Memory(),true,clock::get)) {
                m.save("01",profile("01"));m.start("01");m.tick();
                for(int i=0;i<5;i++){clock.set(((Number)first(m).get("nextRetry")).longValue());m.tick();}
                long start=clock.get();fatal.set("MAINTENANCE");clock.addAndGet(SlotManager.MAINTENANCE_RETRY_MS);m.tick();
                check("WAITING_MAINTENANCE".equals(first(m).get("reason")),"label not switched");
                fatal.set("CONNECT_FAILED");clock.addAndGet(SlotManager.MAINTENANCE_RETRY_MS);m.tick();
                check("WAITING_MAINTENANCE".equals(first(m).get("reason")),"refused TCP during maintenance");
                clock.set(start+SlotManager.MAINTENANCE_MAX_MS+1);m.tick();
                check("MAINTENANCE_TOO_LONG".equals(first(m).get("error")),"window restarted: "+first(m));
            }
        });
        test("login text asking to wait N seconds/minutes sets the next retry",()->{
            check(SlotManager.loginWaitMs("Vui lòng chờ 30 giây rồi đăng nhập lại")==32_000,"giây");
            check(SlotManager.loginWaitMs("Hãy đợi 2 phút")==122_000,"phút");
            check(SlotManager.loginWaitMs("Thử lại sau 15s")==17_000,"s");
            check(SlotManager.loginWaitMs("Tài khoản đang đăng nhập nơi khác")==0,"no wait");
            check(SlotManager.loginWaitMs("Chờ 5 server")==0,"unit required");
            check(SlotManager.loginWaitMs("Vui lòng chờ 999 phút")==SlotManager.LOGIN_WAIT_MAX_MS,"cap");
            check(SlotManager.loginWaitMs(null)==0&&SlotManager.loginWaitMs("")==0,"empty");
            AtomicLong clock=new AtomicLong(1000);
            try(var m=new SlotManager(Files.createTempDirectory("nso-login-wait"),id->new SnapshotWorker(()->Map.of("inGame",false,"loginPhase","ERROR","fatalError","LOGIN_REJECTED","loginMessage","Vui lòng chờ 90 giây")),new Secrets.Memory(),true,clock::get)) {
                m.save("01",profile("01"));m.start("01");m.tick();
                check(((Number)first(m).get("nextRetry")).longValue()==1000+92_000,"wait ignored: "+first(m));
                clock.addAndGet(30_000);check(((Number)first(m).get("retryInMs")).longValue()==62_000,"countdown");
            }
        });
        test("unexplained connection failures are logged privately with the account masked",()->{
            Path root=Files.createTempDirectory("nso-connect-diag");AtomicLong clock=new AtomicLong(1000);
            try(var m=new SlotManager(root,id->new SnapshotWorker(()->Map.of("inGame",false,"loginPhase","ERROR","fatalError","LOGIN_REJECTED","loginMessage","Tài khoản UNIT01 đang online\nvui lòng chờ 10 giây")),new Secrets.Memory(),true,clock::get)) {
                var p=profile("01");Data.section(p,"account").put("characterName","phanh");m.save("01",p);m.start("01");m.tick();
                Path log=root.resolve("diagnostics/connect-slot-01.log");
                check(Files.isRegularFile(log),"no diagnostic log");
                check(Files.getPosixFilePermissions(log).equals(java.nio.file.attribute.PosixFilePermissions.fromString("rw-------")),"log permissions");
                String text=Files.readString(log);
                check(text.contains("LOGIN_REJECTED")&&text.contains("ERROR")&&text.contains("***")&&text.contains("10 gi"),"content: "+text);
                check(!text.toLowerCase().contains("unit01")&&!text.contains("\\n"),"account or control char leaked: "+text);
                check(m.events("01",-1).stream().noneMatch(e->Json.write(e).contains("online")),"alert text must stay out of events");
                m.stop("01");m.delete("01");check(!Files.exists(log),"log kept after delete");
            }
            check(ConnectDiagnostics.sanitize("Nhân vật Phanh bị kick",List.of("phanh"))
                .equals("Nhân vật *** bị kick"),"case-insensitive mask");
        });
        test("supervisor retry budget / backoff / terminal login errors",()->{
            AtomicLong clock=new AtomicLong();AtomicInteger spawns=new AtomicInteger();try(var m=new SlotManager(Files.createTempDirectory("nso-retry"),id->new Stub(spawns),new Secrets.Memory(),true,clock::get)){
                m.save("01",profile("01"));m.start("01");m.tick();check(first(m).get("state").equals("RECONNECTING"),"retry");m.tick();check(spawns.get()==1,"backoff ignored");for(int i=0;i<5;i++){
                    clock.addAndGet(60_000);m.tick();
                }
                check(first(m).get("state").equals("ERROR")&&spawns.get()==6,"budget");
            }
            try(var m=new SlotManager(Files.createTempDirectory("nso-terminal"),id->new Stub(new AtomicInteger()) {
                public void start(){
                    throw new IllegalStateException("BAD_PASSWORD");
                }
            },new Secrets.Memory(),true,clock::get)){
                m.save("01",profile("01"));m.start("01");m.tick();check(first(m).get("state").equals("ERROR"),"retried invalid login");
            }
        });
        test("separate JVM workers / leader first / watchdog / stop",()->{
            Path root=Files.createTempDirectory("nso-process-test");String prefix=nso.poc.common.Platform.runtimeRoot()+"/farmtest-"+UUID.randomUUID().toString().substring(0,6);Map<String,ProcessWorker> workers=new HashMap<>();try(var m=new SlotManager(root,id->{
                var w=new ProcessWorker(Path.of(prefix,id),true);workers.put(id,w);return w;
            },new Secrets.Memory(),true,System::currentTimeMillis)){
                m.save("01",profile("01"));var p=buffer();Data.section(p,"party").put("leaderSlot","01");Data.section(p,"buff").put("target","LEADER");m.save("02",p);m.start("02");m.tick();m.tick();check(m.statuses().size()==2,"slots");check(Data.map(m.statuses().get(1)).get("reason").equals("BUFFING"),"pair not running: "+Json.write(m.statuses()));check(m.frame("01")[0]==(byte)137,"PNG");workers.get("02").request(Map.of("cmd","simulate","watchdogOff",true));m.tick();check(Data.map(m.statuses().get(1)).get("reason").equals("BUFF_WATCHDOG_DISABLED"),"watchdog");workers.get("01").request(Map.of("cmd","simulate","inGame",false));m.tick();check(!Boolean.TRUE.equals(Data.map(Data.map(m.statuses().get(1)).get("snapshot")).get("buffActive"))||Data.map(m.statuses().get(1)).get("reason").equals("BUFF_WATCHDOG_DISABLED"),"buff after disconnect");m.stop("02");check(!workers.get("02").alive(),"orphan worker");rejects(()->m.delete("01"),"LEADER_SLOT_IN_USE");
            }
        });
        test("HTTP auth, origin, loopback host, profile, secrets redaction, SSE, frame",()->{
            Path root=Files.createTempDirectory("nso-http-test");try(var daemon=new FarmDaemon(root,0,true,new Secrets.Memory())){
                daemon.start();String token=Files.readString(root.resolve("token")).trim(),base="http://127.0.0.1:"+daemon.port();
                check(daemon.loginUrl().equals(base+"/#token="+token),"login link must carry this run's token in the fragment only: "+daemon.loginUrl());HttpClient client=HttpClient.newBuilder().connectTimeout(java.time.Duration.ofSeconds(3)).build();check(client.send(HttpRequest.newBuilder(URI.create(base+"/api/slots")).build(),HttpResponse.BodyHandlers.ofString()).statusCode()==401,"missing auth");var wrong=HttpRequest.newBuilder(URI.create(base+"/api/slots")).header("Authorization","Bearer "+token).header("Origin","https://evil.invalid").build();check(client.send(wrong,HttpResponse.BodyHandlers.ofString()).statusCode()==403,"origin");
                var put=HttpRequest.newBuilder(URI.create(base+"/api/slots/01/profile")).header("Authorization","Bearer "+token).header("Content-Type","application/json").PUT(HttpRequest.BodyPublishers.ofString(Json.write(profile("01")))).build();check(client.send(put,HttpResponse.BodyHandlers.ofString()).statusCode()==200,"save");
                var get=HttpRequest.newBuilder(URI.create(base+"/api/slots")).header("Authorization","Bearer "+token).build();var credentialRequest=HttpRequest.newBuilder(URI.create(base+"/api/slots/01/credentials")).header("Authorization","Bearer "+token).header("Content-Type","application/json").PUT(HttpRequest.BodyPublishers.ofString("{\"password\":\"nso-test-canary-credential\"}")).build();
                var credentialResponse=client.send(credentialRequest,HttpResponse.BodyHandlers.ofString());check(credentialResponse.statusCode()==200&&!credentialResponse.body().contains("nso-test-canary"),"credential response leak");
                check(!Files.readString(root.resolve("profiles/01.json")).contains("nso-test-canary"),"credential persisted in JSON");
                String response=client.send(get,HttpResponse.BodyHandlers.ofString()).body();check(!response.contains(token),"token leak");var sse=HttpRequest.newBuilder(URI.create(base+"/api/events")).header("Authorization","Bearer "+token).build();try(var in=client.send(sse,HttpResponse.BodyHandlers.ofInputStream()).body()){
                    check(new String(in.readNBytes(14)).startsWith("event: status"),"SSE");
                }
                try(var stream1=client.send(sse,HttpResponse.BodyHandlers.ofInputStream()).body();var stream2=client.send(sse,HttpResponse.BodyHandlers.ofInputStream()).body()){
                    stream1.readNBytes(14);stream2.readNBytes(14);
                    var whileStreaming=HttpRequest.newBuilder(URI.create(base+"/api/slots")).timeout(java.time.Duration.ofSeconds(2)).header("Authorization","Bearer "+token).build();
                    check(client.send(whileStreaming,HttpResponse.BodyHandlers.ofString()).statusCode()==200,"SSE starved API");
                }
                check(client.send(HttpRequest.newBuilder(URI.create(base+"/app.js")).build(),HttpResponse.BodyHandlers.ofString()).body().contains("MÔ PHỎNG"),"UI asset");
            }
        });
        test("remote access: public origin validation, Host/Origin allowlists, stable tokens, read-only viewer",()->{
            check(RemoteAccess.origin("https://Farm.Example.test/").equals("https://farm.example.test"),"normalize");
            check(RemoteAccess.origin("https://farm.example.test:443").equals("https://farm.example.test"),"default port dropped");
            check(RemoteAccess.origin("https://vps.tail1234.ts.net:8443").equals("https://vps.tail1234.ts.net:8443"),"custom port kept");
            check(RemoteAccess.origin("http://127.0.0.1:9000").equals("http://127.0.0.1:9000")&&RemoteAccess.origin("http://localhost:9000").equals("http://localhost:9000"),"ssh tunnel on another local port");
            rejects(()->RemoteAccess.origin("http://farm.example.test"),"PUBLIC_ORIGIN_REQUIRES_HTTPS");
            rejects(()->RemoteAccess.origin("http://203.0.113.5:8787"),"PUBLIC_ORIGIN_REQUIRES_HTTPS");
            for(String bad:List.of("farm.example.test","https://u:p@farm.example.test","https://farm.example.test/app","https://farm.example.test/?x=1","https://farm.example.test/#t",
                "https://[::1]:8787","ftp://farm.example.test","https://farm_example.test","https://farm.example.test:0","","https://-bad.test"))
                rejects(()->RemoteAccess.origin(bad),"INVALID_PUBLIC_ORIGIN");
            rejects(()->new RemoteAccess(List.of("https://a.test","https://b.test","https://c.test","https://d.test","https://e.test"),false,false),"TOO_MANY_PUBLIC_ORIGINS");
            check(new RemoteAccess(List.of("https://a.test","https://A.test/"),false,false).publicOrigins().equals(List.of("https://a.test")),"dedup");
            check(RemoteAccess.viewerAllowed("GET","/api/slots")&&RemoteAccess.viewerAllowed("GET","/api/slots/01/frame")&&RemoteAccess.viewerAllowed("GET","/api/catalog/Bokken")
                &&!RemoteAccess.viewerAllowed("POST","/api/slots/01/start")&&!RemoteAccess.viewerAllowed("GET","/api/slots/01/app")&&!RemoteAccess.viewerAllowed("GET","/api/slots/01/profile/x")
                &&!RemoteAccess.viewerAllowed("PUT","/api/slots/01/profile")&&!RemoteAccess.viewerAllowed("POST","/api/resume"),"viewer allowlist");
            Path root=Files.createTempDirectory("nso-remote");
            Files.writeString(root.resolve("viewer-token"),"f".repeat(64)+"\n");
            String oldToken;
            try(var daemon=new FarmDaemon(root,0,true,new Secrets.Memory())){
                oldToken=Files.readString(root.resolve("token")).trim();
                check(!Files.exists(root.resolve("viewer-token")),"stale viewer token kept while the viewer role is off");
            }
            var remote=new RemoteAccess(List.of("https://farm.example.test","http://localhost:9000"),true,true);
            String token,viewerToken;
            try(var daemon=new FarmDaemon(root,0,true,new Secrets.Memory(),null,false,FarmDaemon.LIVE_DNS,remote)){
                daemon.start();int port=daemon.port();
                token=Files.readString(root.resolve("token")).trim();viewerToken=Files.readString(root.resolve("viewer-token")).trim();
                check(token.equals(oldToken),"--keep-token must reuse the existing owner-only token");
                check(viewerToken.matches("[0-9a-f]{64}")&&!viewerToken.equals(token)&&!viewerToken.equals("f".repeat(64)),"fresh, distinct viewer token");
                check(java.nio.file.attribute.PosixFilePermissions.toString(Files.getPosixFilePermissions(root.resolve("viewer-token"))).equals("rw-------"),"viewer token perms");
                // Host allowlist (DNS rebinding) now includes exactly the public authorities.
                check(raw(port,"GET","/","farm.example.test",null,null).startsWith("HTTP/1.1 200"),"public host serves UI");
                check(raw(port,"GET","/","FARM.example.test",null,null).startsWith("HTTP/1.1 200"),"host is case-insensitive");
                check(raw(port,"GET","/","localhost:9000",null,null).startsWith("HTTP/1.1 200"),"tunnel host");
                check(raw(port,"GET","/","farm.example.test:8443",null,null).startsWith("HTTP/1.1 403"),"other port of the public host");
                check(raw(port,"GET","/","evil.test",null,null).startsWith("HTTP/1.1 403"),"unknown host");
                // Origin allowlist (CSRF): exact public origins only.
                check(raw(port,"GET","/api/slots","farm.example.test","https://farm.example.test",token).startsWith("HTTP/1.1 200"),"public origin");
                check(raw(port,"GET","/api/slots","farm.example.test","http://farm.example.test",token).contains("INVALID_ORIGIN"),"http variant of public origin");
                check(raw(port,"GET","/api/slots","farm.example.test","https://evil.test",token).contains("INVALID_ORIGIN"),"foreign origin");
                // Admin keeps full control.
                check(raw(port,"PUT","/api/slots/01/profile","farm.example.test","https://farm.example.test",token,Json.write(profile("01"))).startsWith("HTTP/1.1 200"),"admin save");
                String batch=Json.write(Map.of("ids",List.of("99","01"),"action","stop"));
                String results=raw(port,"POST","/api/slots/bulk","farm.example.test",null,token,batch);
                check(results.contains("SLOT_NOT_FOUND")&&results.contains("\"ok\":true"),"per-slot outcomes "+results);
                check(raw(port,"POST","/api/slots/bulk","farm.example.test",null,viewerToken,batch).contains("VIEWER_READ_ONLY"),"viewer batch");
                check(raw(port,"POST","/api/templates","farm.example.test",null,token,Json.write(Map.of("slot","01","name","safe"))).startsWith("HTTP/1.1 200"),"template save");
                String templates=raw(port,"GET","/api/templates","farm.example.test",null,token);
                check(templates.contains("safe")&&!templates.contains("unit01")&&!templates.contains("passwordRef"),"template leak");
                check(raw(port,"GET","/api/templates","farm.example.test",null,viewerToken).contains("VIEWER_READ_ONLY"),"viewer templates");
                check(raw(port,"GET","/api/slots/01/metrics?hours=168","farm.example.test",null,viewerToken).startsWith("HTTP/1.1 200"),"viewer numeric metrics");
                var bad=profile("01");Data.section(bad,"limits").put("jitterMinutes",31);
                check(raw(port,"POST","/api/templates/preview","farm.example.test",null,token,Json.write(bad)).startsWith("HTTP/1.1 400"),"unvalidated import");
                // Viewer: read-only allowlist, redacted account and proxies.
                String info=raw(port,"GET","/api/info","farm.example.test","https://farm.example.test",viewerToken);
                check(info.contains("\"role\":\"viewer\""),"viewer role in info "+info);
                check(raw(port,"GET","/api/info","farm.example.test",null,token).contains("\"role\":\"admin\""),"admin role in info");
                check(raw(port,"GET","/api/slots","farm.example.test",null,viewerToken).startsWith("HTTP/1.1 200"),"viewer reads slots");
                String prof=raw(port,"GET","/api/slots/01/profile","farm.example.test",null,viewerToken);
                check(prof.startsWith("HTTP/1.1 200")&&!prof.contains("unit01")&&!prof.contains("passwordRef")&&prof.contains("\"server\""),"viewer profile redacted "+prof);
                check(raw(port,"GET","/api/slots/01/profile","farm.example.test",null,token).contains("unit01"),"admin profile intact");
                check(raw(port,"PUT","/api/proxies/proxy-01","farm.example.test",null,token,"{\"host\":\"proxy.example.test\",\"port\":1080,\"username\":\"puser\",\"maxSlots\":2}").startsWith("HTTP/1.1 200"),"admin proxy");
                String px=raw(port,"GET","/api/proxies","farm.example.test",null,viewerToken);
                check(px.contains("proxy-01")&&px.contains("\"maxSlots\":2")&&!px.contains("proxy.example.test")&&!px.contains("puser"),"viewer proxies redacted "+px);
                for(String[] call:new String[][]{{"PUT","/api/slots/01/profile"},{"POST","/api/slots/01/start"},{"POST","/api/slots/01/stop"},{"PUT","/api/slots/01/credentials"},{"DELETE","/api/slots/01"},
                    {"POST","/api/resume"},{"GET","/api/slots/01/app"},{"POST","/api/slots/01/app-key"},{"POST","/api/slots/01/daily"},{"PUT","/api/proxies/proxy-02"}}) {
                    String r=raw(port,call[0],call[1],"farm.example.test",null,viewerToken,"{}");
                    check(r.startsWith("HTTP/1.1 403")&&r.contains("VIEWER_READ_ONLY"),"viewer allowed "+call[0]+" "+call[1]+": "+r);
                }
                check(raw(port,"GET","/api/slots","farm.example.test",null,"0".repeat(64)).contains("UNAUTHORIZED"),"unknown token");
                // Viewer streams have their own budget: a full viewer budget does not lock the admin out.
                HttpClient client=HttpClient.newBuilder().connectTimeout(java.time.Duration.ofSeconds(3)).build();
                var vsse=HttpRequest.newBuilder(URI.create("http://127.0.0.1:"+port+"/api/events")).header("Authorization","Bearer "+viewerToken).build();
                List<java.io.InputStream> open=new ArrayList<>();
                try{
                    for(int i=0;i<6;i++){var r=client.send(vsse,HttpResponse.BodyHandlers.ofInputStream());check(r.statusCode()==200,"viewer stream "+i);r.body().readNBytes(14);open.add(r.body());}
                    check(client.send(vsse,HttpResponse.BodyHandlers.ofString()).statusCode()==429,"viewer stream limit");
                    var asse=client.send(HttpRequest.newBuilder(URI.create("http://127.0.0.1:"+port+"/api/events")).header("Authorization","Bearer "+token).build(),HttpResponse.BodyHandlers.ofInputStream());
                    check(asse.statusCode()==200,"admin stream starved by viewers");open.add(asse.body());
                    check(raw(port,"GET","/api/slots","127.0.0.1:"+port,null,token).startsWith("HTTP/1.1 200"),"API starved by streams");
                }finally{for(var in:open)in.close();}
                var links=FarmDaemon.links(root,port,remote.publicOrigins());
                check(links.stream().anyMatch(l->l.endsWith("https://farm.example.test/#token="+token))&&links.stream().anyMatch(l->l.endsWith("https://farm.example.test/#token="+viewerToken))
                    &&links.stream().anyMatch(l->l.endsWith("http://127.0.0.1:"+port+"/#token="+viewerToken)),"links "+links);
            }
            try(var daemon=new FarmDaemon(root,0,true,new Secrets.Memory(),null,false,FarmDaemon.LIVE_DNS,remote)){
                check(Files.readString(root.resolve("token")).trim().equals(token)&&Files.readString(root.resolve("viewer-token")).trim().equals(viewerToken),"tokens survive a restart with --keep-token");
            }
            Files.setPosixFilePermissions(root.resolve("token"),java.nio.file.attribute.PosixFilePermissions.fromString("rw-r--r--"));
            rejects(()->new FarmDaemon(root,0,true,new Secrets.Memory(),null,false,FarmDaemon.LIVE_DNS,remote).close(),"TOKEN_FILE_PERMISSIONS");
            Files.setPosixFilePermissions(root.resolve("token"),java.nio.file.attribute.PosixFilePermissions.fromString("rw-------"));
            try(var daemon=new FarmDaemon(root,0,true,new Secrets.Memory())){
                check(!Files.readString(root.resolve("token")).trim().equals(token),"without --keep-token every start rotates the token");
            }
        });
        test("fake worker crash reconnects and delete purges private state",()->{
            AtomicLong clock=new AtomicLong();Path root=Files.createTempDirectory("nso-kill-test");
            Path work=Path.of(nso.poc.common.Platform.runtimeRoot()+"/killtest-"+UUID.randomUUID().toString().substring(0,6));
            Map<String,ProcessWorker> workers=new HashMap<>();
            try(var m=new SlotManager(root,id->{var w=new ProcessWorker(work.resolve(id),true);workers.put(id,w);return w;},new Secrets.Memory(),true,clock::get)) {
                m.save("01",profile("01"));m.start("01");m.tick();check(first(m).get("state").equals("RUNNING"),"initial worker");
                try {workers.get("01").request(Map.of("cmd","crash"));throw new AssertionError("crash acknowledged");}catch(java.io.IOException expected){}
                m.tick();check(first(m).get("state").equals("RECONNECTING"),"missing reconnect");
                clock.set(2000);m.tick();check(first(m).get("state").equals("RUNNING"),"restart");
                m.delete("01");check(!Files.exists(work.resolve("01"))&&!Files.exists(root.resolve("profiles/01.json")),"left RMS/profile");
            }
        });
        test("real-adapter lifecycle waits for login and sends credentials once, terminal errors stop",()->{
            var secretStore=new Secrets.Memory();secretStore.put("slot-01","lifecycle-test-canary".toCharArray());
            AtomicReference<Map<String,Object>> snapshot=new AtomicReference<>(Map.of("inGame",false,"loginPhase","CONNECTING"));
            AtomicInteger logins=new AtomicInteger(),activations=new AtomicInteger();AtomicBoolean alive=new AtomicBoolean();AtomicLong clock=new AtomicLong();
            Worker peer=new Worker(){
                public void start(){alive.set(true);}public boolean alive(){return alive.get();}public void close(){alive.set(false);}
                public Map<String,Object> request(Map<String,Object> command){
                    switch((String)command.get("cmd")){
                        case "configure":return Map.of("result",Map.of("configured",true));
                        case "login":check(command.get("password").equals("lifecycle-test-canary"),"credential channel");logins.incrementAndGet();return Map.of("result",Map.of("loginPhase","CONNECTING"));
                        case "snapshot":return Map.of("result",snapshot.get());
                        case "applyConfig":activations.incrementAndGet();return Map.of("result",Map.of("buffActive",false,"grindActive",true));
                        default:throw new AssertionError("unexpected request");
                    }
                }
            };
            try(var manager=new SlotManager(Files.createTempDirectory("nso-login-lifecycle"),id->peer,secretStore,false,clock::get,profile->{})){
                manager.save("01",profile("01"));manager.start("01");manager.tick();
                check(first(manager).get("state").equals("LOGGING_IN")&&logins.get()==1&&activations.get()==0,"premature activation");
                snapshot.set(Map.of("inGame",false,"loginPhase","WAITING_MAP"));clock.set(1000);manager.tick();
                check(first(manager).get("state").equals("LOGGING_IN")&&logins.get()==1,"login retried while pending");
                snapshot.set(self());manager.tick();check(first(manager).get("state").equals("RUNNING")&&activations.get()==1,"no activation after game ack");
                snapshot.set(Map.of("inGame",false,"fatalError","BAD_PASSWORD"));manager.tick();
                check(first(manager).get("state").equals("ERROR")&&!alive.get()&&logins.get()==1,"terminal error retried");
            }
        });
        test("P5 review is private, exact, redacted and never starts or enables a worker",()->{
            Path root=Files.createTempDirectory("nso-p5-review");var secretStore=new Secrets.Memory();
            try(var manager=new SlotManager(root,id->{throw new AssertionError("P5 review spawned worker");},secretStore,false,System::currentTimeMillis)){
                manager.save("01",profile("01"));secretStore.put("slot-01","p5-secret-canary".toCharArray());
                var review=manager.prepareP5("01");check(Boolean.FALSE.equals(review.get("networkEnabled")),"network enabled");
                check(Data.str(Data.section(review,"server"),"host").equals("nj1.teamobi.com"),"wrong endpoint");
                String text=Files.readString(Path.of((String)review.get("reviewFile")));check(!text.contains("p5-secret-canary")&&!text.contains("password"),"secret in review");
                check(Files.getPosixFilePermissions(Path.of((String)review.get("reviewFile"))).equals(java.nio.file.attribute.PosixFilePermissions.fromString("rw-------")),"permissions");
                check(Data.str(review,"profileSha256").length()==64,"profile binding");
                check(((List<?>)review.get("blocking")).contains("P5_NETWORK_APPROVAL_REQUIRED"),"approval gate absent");
                rejects(()->manager.start("01"),"NETWORK_GATE_P5");
            }
        });
        test("SOCKS remote DNS and auth via local fake proxy, no direct fallback",FarmTests::socks);
        test("P5 profile edits and repeated preflight preserve the approved window without spawning",()->{
            Path root=Files.createTempDirectory("nso-p5-reuse");var secrets=new Secrets.Memory();
            var original=profile("01");Data.section(original,"account").put("server","Bisento");
            var endpoint=Map.<String,Object>of("name","Bisento","host","27.0.12.11","port",14444,"index",0);
            var policy=P5Policy.prepare("01",original,endpoint).approveNow();Path policyFile=root.resolve("p5-allowlist/slot-01.json");policy.save(policyFile);
            Data.save(root.resolve("profiles/01.json"),Json.write(original));secrets.put("slot-01","reuse-secret-canary".toCharArray());
            Data.save(root.resolve("p5-evidence/operator.json"),Json.write(Map.of("endpoints",List.of(Map.of("server","Bisento","host","27.0.12.11","port",14444,"verifiedByUser",true)),"accounts",List.of())));
            String approvedBytes=Files.readString(policyFile);
            try(var daemon=new FarmDaemon(root,0,false,secrets,policyFile)) {
                daemon.start();String token=Files.readString(root.resolve("token")).trim(),base="http://127.0.0.1:"+daemon.port();var client=HttpClient.newHttpClient();
                var edited=Data.copy(original);edited.put("role","BUFFER");Data.section(edited,"account").put("username","changed-fixture");Data.section(edited,"buff").put("targetName","fixture-leader");
                for(int n=0;n<2;n++) {
                    Data.section(Data.section(edited,"support"),"autoHp").put("belowPercent",50+n);
                    var put=HttpRequest.newBuilder(URI.create(base+"/api/slots/01/profile")).header("Authorization","Bearer "+token).header("Content-Type","application/json").PUT(HttpRequest.BodyPublishers.ofString(Json.write(edited))).build();
                    var saved=client.send(put,HttpResponse.BodyHandlers.ofString());check(saved.statusCode()==200,"edit rejected: "+saved.body());
                    var request=HttpRequest.newBuilder(URI.create(base+"/api/slots/01/prepare-p5")).header("Authorization","Bearer "+token).header("Content-Type","application/json").POST(HttpRequest.BodyPublishers.ofString("{}")).build();
                    var response=client.send(request,HttpResponse.BodyHandlers.ofString());check(response.statusCode()==200,"preflight failed");var review=Data.object(response.body());
                    check("P5_READY".equals(review.get("status"))&&Boolean.TRUE.equals(review.get("networkEnabled")),"reapproval requested");
                    check(((List<?>)review.get("blocking")).isEmpty()&&!Data.bool(review,"profileApprovalRequired")&&!Data.bool(review,"secondaryAccountConfirmationRequired"),"repeated profile confirmation");
                    check(Files.readString(policyFile).equals(approvedBytes),"preflight revoked or renewed policy");
                    check(!response.body().contains("reuse-secret-canary"),"credential leak");
                }
                Data.section(edited,"buff").put("grindWhenIdle",true);
                var invalidPut=HttpRequest.newBuilder(URI.create(base+"/api/slots/01/profile")).header("Authorization","Bearer "+token).header("Content-Type","application/json").PUT(HttpRequest.BodyPublishers.ofString(Json.write(edited))).build();
                check(client.send(invalidPut,HttpResponse.BodyHandlers.ofString()).statusCode()==200,"configuration edit blocked");
                var diagnostic=HttpRequest.newBuilder(URI.create(base+"/api/slots/01/prepare-p5")).header("Authorization","Bearer "+token).POST(HttpRequest.BodyPublishers.noBody()).build();
                var invalid=Data.object(client.send(diagnostic,HttpResponse.BodyHandlers.ofString()).body());
                check(Data.bool(invalid,"networkApprovalActive")&&!Data.bool(invalid,"networkEnabled")&&!Data.bool(invalid,"secondaryAccountConfirmationRequired"),"unsupported option incorrectly revoked approval");
                check(((List<?>)invalid.get("blocking")).equals(List.of("UNSUPPORTED_IDLE_GRIND")),"unsupported option requested another approval");
                check(Files.readString(policyFile).equals(approvedBytes),"diagnostic changed policy");
                Data.section(edited,"buff").put("grindWhenIdle",false);
                var reset=HttpRequest.newBuilder(URI.create(base+"/api/slots/01/profile")).header("Authorization","Bearer "+token).header("Content-Type","application/json").PUT(HttpRequest.BodyPublishers.ofString(Json.write(edited))).build();
                check(client.send(reset,HttpResponse.BodyHandlers.ofString()).statusCode()==200,"reset fixture");
                var request=HttpRequest.newBuilder(URI.create(base+"/api/slots")).header("Authorization","Bearer "+token).build();
                var rows=(List<?>)Data.parse(client.send(request,HttpResponse.BodyHandlers.ofString()).body());
                check("CONFIGURED".equals(Data.map(rows.get(0)).get("state"))&&!Data.bool(Data.map(rows.get(0)),"desired"),"preflight started game");
            }
            try(var manager=new SlotManager(root,id->{throw new AssertionError("offline preflight spawned worker");},secrets,false,System::currentTimeMillis)) {
                var review=manager.prepareP5("01");check(Data.bool(review,"networkApprovalActive")&&!Data.bool(review,"networkEnabled"),"offline mode gained network");
                check(Files.readString(policyFile).equals(approvedBytes),"offline preflight overwrote approval");
                rejects(()->manager.start("01"),"NETWORK_GATE_P5");
            }
        });
        test("Plan C defaults, old profiles, item ID bounds and opt-in cleaning",()->{
            var p=profile("01");p.remove("inventory");p.put("loot",Map.of("filter",List.of("12"),"range",150));
            Data.section(p,"combat").remove("onPk");
            var migrated=valid("01",p,Map.of(),Map.of());
            check("NONE".equals(Data.section(migrated,"inventory").get("action"))&&!Data.bool(Data.section(migrated,"loot"),"stones"),"unsafe defaults");
            Data.section(migrated,"support").put("onBagFull","CLEAN");
            rejects(()->valid("01",migrated,Map.of(),Map.of()),"INVENTORY_LIST_REQUIRED");
            var cfg=Data.section(migrated,"inventory");cfg.put("action","SELL");cfg.put("sellIds",List.of("12"));
            LegacyBridge.validateActivation(valid("01",migrated,Map.of(),Map.of()));
            cfg.remove("keepElement");
            cfg.put("action","SELL_OTHER");cfg.put("sellIds",List.of());
            var byElement=valid("01",migrated,Map.of(),Map.of());
            check("WATER".equals(Data.section(byElement,"inventory").get("keepElement")),"default water");
            LegacyBridge.validateActivation(byElement);
            for(int i=1;i<=3;i++)for(int e=0;e<=4;e++)
                check(FarmPolicy.sellOther(1,1,e,List.of("","FIRE","WATER","WIND").get(i))==(e>=1&&e<=3&&e!=i),"element protection");
            check(!FarmPolicy.sellOther(26,1,1,"WATER")&&!FarmPolicy.sellOther(1,2,3,"WATER")&&!FarmPolicy.sellOther(1,1,3,null),"unknown or stacked");
            cfg.put("action","SELL");
            cfg.put("sellIds",List.of("32768"));
            rejects(()->valid("01",migrated,Map.of(),Map.of()),"ID vật phẩm");
        });
        test("dashboard setting locks name real profile paths and match activation validation",()->{
            var defaults=Profiles.defaults("01");
            for(String path:LegacyBridge.unsupportedPaths()){
                Object v=defaults;for(String k:path.split("\\."))v=Data.map(v).get(k);
                check(v!=null,"unknown path "+path);
                var p=Data.copy(defaults);Map<String,Object> parent=p;String[] keys=path.split("\\.");
                for(int i=0;i<keys.length-1;i++)parent=Data.section(parent,keys[i]);
                parent.put(keys[keys.length-1],v instanceof List?List.of(1):Boolean.TRUE);
                rejects(()->LegacyBridge.validateActivation(p),"UNSUPPORTED");
            }
            for(String path:LegacyBridge.grinderRequiredPaths()){
                var p=Data.copy(defaults);p.put("role","GRINDER");Map<String,Object> parent=p;String[] keys=path.split("\\.");
                for(int i=0;i<keys.length-1;i++)parent=Data.section(parent,keys[i]);
                check(Boolean.TRUE.equals(parent.get(keys[keys.length-1])),"required path not on by default "+path);
                parent.put(keys[keys.length-1],false);
                try{LegacyBridge.validateActivation(p);throw new AssertionError("accepted missing "+path);}catch(IllegalArgumentException expected){}
            }
            LegacyBridge.validateActivation(defaults);
            // Remap is the client's own death handling in its grind task: allowed for a GRINDER, refused for a Fan.
            check(!LegacyBridge.unsupportedPaths().contains("support.remap"),"remap still locked");
            var remap=Data.copy(defaults);Data.section(remap,"support").put("remap",true);LegacyBridge.validateActivation(remap);
            var fanRemap=Data.copy(remap);fanRemap.put("role","BUFFER");for(String k:LegacyBridge.GRINDER_MOB_FILTER)Data.section(fanRemap,"combat").put(k,false);
            rejects(()->LegacyBridge.validateActivation(fanRemap),"REMAP_GRINDER_ONLY");
        });
        test("live mode pins each slot's catalog server without approval, window or slot scope, and never spawns on start",()->{
            Path root=Files.createTempDirectory("nso-live");var secrets=new Secrets.Memory();Path dir=root.resolve("live-policy");
            var resolved=new ArrayList<String>();
            FarmDaemon.Resolver dns=host->{resolved.add(host);return host.matches("[0-9.]+")?host:"203.0.113.7";};
            try(var manager=new SlotManager(root,id->{throw new AssertionError("start spawned a worker");},secrets,false,System::currentTimeMillis,FarmDaemon.liveStartPolicy(dir,secrets,dns))) {
                var a=profile("01");Data.section(a,"account").put("server","Bokken");manager.save("01",a);
                var b=profile("02");Data.section(b,"account").put("server","Bisento");manager.save("02",b);
                var c=profile("03");Data.section(c,"account").put("server","Kunai");manager.save("03",c);
                rejects(()->manager.start("01"),"CREDENTIALS_REQUIRED");
                for(String id:List.of("01","02","03"))secrets.put("slot-"+id,("live-secret-"+id).toCharArray());
                for(String id:List.of("01","02","03"))manager.start(id);
                P5Policy p1=P5Policy.read(dir.resolve("slot-01.json")),p2=P5Policy.read(dir.resolve("slot-02.json"));
                check(p1.live()&&p1.host().equals("nj1.teamobi.com")&&p1.ip().equals("203.0.113.7")&&p1.port()==14444,"hostname not pinned to resolved IPv4");
                check(p2.ip().equals("27.0.12.11")&&p2.host().equals("27.0.12.11"),"literal endpoint changed");
                check(p1.deadline().getEpochSecond()>java.time.Instant.parse("9000-01-01T00:00:00Z").getEpochSecond(),"live policy has a window");
                p1.requireApproved();p1.checkProfile(manager.profile("01"));
                rejects(()->p1.checkProfile(manager.profile("02")),"LIVE_POLICY_SLOT_MISMATCH");
                check(resolved.contains("nj1.teamobi.com")&&resolved.contains("nj4.teamobi.com"),"daemon did not resolve");
                for(String id:List.of("01","02","03"))check(!Files.readString(dir.resolve("slot-"+id+".json")).contains("live-secret"),"credential in policy");
                check(Files.getPosixFilePermissions(dir.resolve("slot-01.json")).equals(java.nio.file.attribute.PosixFilePermissions.fromString("rw-------")),"policy permissions");
                var proxied=profile("09");Data.section(proxied,"network").put("group","private");
                rejects(()->P5Policy.live("09",proxied,P5Policy.catalogServer("Bokken"),"203.0.113.7"),"LIVE_DIRECT_REQUIRES_SHARED_NETWORK");
                rejects(()->P5Policy.catalogServer("NotAServer"),"SERVER_NOT_IN_CATALOG");
                var tampered=p1.data();tampered.put("kind","unlimited");Data.save(root.resolve("bad.json"),Json.write(tampered));
                rejects(()->P5Policy.read(root.resolve("bad.json")),"INVALID_POLICY_KIND");
            }
            try(var manager=new SlotManager(root,id->{throw new AssertionError("spawned");},secrets,false,System::currentTimeMillis,FarmDaemon.liveStartPolicy(dir,secrets,host->{throw new IllegalStateException("SERVER_DNS_FAILED");}))) {
                rejects(()->manager.start("01"),"SERVER_DNS_FAILED");
            }
        });
        test("live proxy slot pins a SOCKS5 policy: only the proxy host is resolved, game host stays a name, no IP or password",()->{
            Path root=Files.createTempDirectory("nso-live-proxy");var secrets=new Secrets.Memory();Path dir=root.resolve("live-policy");
            var resolved=new ArrayList<String>();
            FarmDaemon.Resolver dns=host->{resolved.add(host);return "198.51.100.9";};
            try(var manager=new SlotManager(root,id->{throw new AssertionError("start spawned a worker");},secrets,false,System::currentTimeMillis,FarmDaemon.liveStartPolicy(dir,secrets,dns))) {
                manager.proxy("proxy-a",Map.of("host","proxy.example.test","port",1080,"username","user","maxSlots",4));
                var a=profile("01");Data.section(a,"account").put("server","Bokken");Data.section(a,"network").put("group","proxy-a");manager.save("01",a);
                secrets.put("slot-01","slot-secret".toCharArray());
                rejects(()->manager.start("01"),"PROXY_CREDENTIALS_REQUIRED");
                manager.proxyCredentials("proxy-a","proxy-secret".toCharArray());
                manager.start("01");
                P5Policy policy=P5Policy.read(dir.resolve("slot-01.json"));
                check(policy.socks5()&&policy.live()&&policy.host().equals("nj1.teamobi.com"),"not a SOCKS5 live policy to the catalog host");
                var pin=policy.proxy();check(pin.keySet().equals(Set.of("id","ip","port","username"))&&"proxy-a".equals(pin.get("id"))&&"198.51.100.9".equals(pin.get("ip"))&&Data.integer(pin,"port",1,65535)==1080&&"user".equals(pin.get("username")),"proxy pin "+pin);
                check(resolved.equals(List.of("proxy.example.test")),"daemon resolved the game host or nothing: "+resolved);
                check(!policy.data().containsKey("ip"),"proxy policy carries a direct game IP");
                String text=Files.readString(dir.resolve("slot-01.json"));
                check(!text.contains("secret"),"credential in policy");
                policy.checkProfile(manager.profile("01"));
                var shared=manager.profile("01");Data.section(shared,"network").put("group","shared");
                rejects(()->policy.checkProfile(shared),"LIVE_POLICY_NETWORK_MISMATCH");
                for(var mutation:List.<java.util.function.Consumer<Map<String,Object>>>of(d->d.put("ip","203.0.113.7"),d->d.put("kind","p5"),d->Data.map(d.get("proxy")).put("password","x"),d->Data.map(d.get("proxy")).put("ip","proxy.example.test"))) {
                    var data=policy.data();mutation.accept(data);Data.save(root.resolve("bad.json"),Json.write(data));
                    try{P5Policy.read(root.resolve("bad.json"));throw new AssertionError("tampered proxy policy accepted");}catch(IllegalArgumentException expected){}
                }
            }
            try(var manager=new SlotManager(root,id->{throw new AssertionError("spawned");},secrets,false,System::currentTimeMillis,FarmDaemon.liveStartPolicy(dir,secrets,host->{throw new IllegalStateException("SERVER_DNS_FAILED");}))) {
                rejects(()->manager.start("01"),"PROXY_DNS_FAILED");
            }
        });
        test("old profiles default to no switching or rest, jitter is stable through midnight",()->{
            var old=profile("01");old.remove("limits");Data.section(old,"network").remove("failover");
            var migrated=valid("01",old,Map.of(),Map.of());
            var limits=Data.section(migrated,"limits");
            check("NONE".equals(Data.section(migrated,"network").get("failover"))&&RunLimits.until(limits,java.time.ZoneOffset.UTC,0,86400000,"unit")==0,"migration");
            limits.put("jitterMinutes",30);limits.put("restWindows",List.of(Map.of("from","22:30","to","02:00")));
            long a=RunLimits.until(limits,java.time.ZoneOffset.UTC,-60000,0,"unit");
            check(a>=5400000&&a<=9000000&&a==RunLimits.until(limits,java.time.ZoneOffset.UTC,1000,0,"unit"),"window jumped");
            limits.put("restWindows",List.of(Map.of("from","12:00","to","12:00")));
            rejects(()->RunLimits.validate(limits),"INVALID_REST_WINDOW");
        });
        test("failover honors reserved capacity, suspects and persistent three-switch budget",()->{
            var root=Files.createTempDirectory("nso-switches");
            var now=new AtomicLong(1000000);var error=new AtomicReference<String>();
            SlotManager.Factory factory=id->new SnapshotWorker(()->Map.of("inGame",true,"hp",50)){
                public String networkFailure(){return error.get();}
            };
            try(var m=new SlotManager(root,factory,new Secrets.Memory(),true,now::get)){
                for(String group:List.of("proxy-a","proxy-b","proxy-c","proxy-d","proxy-e","proxy-f"))
                    m.proxy(group,Map.of("host","127.0.0.1","port",1080,"username","","maxSlots",1));
                var busy=profile("02");Data.section(busy,"network").put("group","proxy-b");m.save("02",busy);
                var cfg=profile("01");Data.section(cfg,"network").putAll(Map.of("group","proxy-a","failover","NEXT_PROXY"));
                m.save("01",cfg);m.start("01");m.tick();
                for(String expected:List.of("proxy-c","proxy-d","proxy-e")){
                    error.set("PROXY_DOWN");m.tick();
                    check(expected.equals(first(m).get("effectiveGroup")),"failed switch "+first(m));
                    error.set(null);m.tick();
                }
                check(((Number)Data.section(m.poolStatus(),"proxy-a").get("suspectUntil")).longValue()==now.get()+1800000,"suspect expiry");
                var third=profile("03");Data.section(third,"network").put("group","auto");
                check("proxy-f".equals(Data.section(m.save("03",third),"network").get("group")),"auto ignored occupancy or suspects");
                m.delete("03");
            }
            try(var m=new SlotManager(root,factory,new Secrets.Memory(),true,now::get)){
                m.start("01");m.tick();error.set("PROXY_DOWN");m.tick();
                check("ERROR".equals(first(m).get("state")),"fourth switch after restart");
                now.addAndGet(86400001);error.set(null);m.start("01");m.tick();error.set("PROXY_DOWN");m.tick();
                check("proxy-c".equals(first(m).get("effectiveGroup")),"switch budget did not recover");
            }
        });
        test("rest windows, quota, hot update and automatic resume",()->{
            Path root=Files.createTempDirectory("nso-limits");
            var zone=java.time.ZoneId.of("Asia/Ho_Chi_Minh");
            var now=new AtomicLong(java.time.Instant.parse("2026-01-01T16:59:00Z").toEpochMilli());
            AtomicInteger started=new AtomicInteger();
            try(var m=new SlotManager(root,id->{started.incrementAndGet();return new SnapshotWorker(()->Map.of("inGame",true,"hp",50));},new Secrets.Memory(),true,now::get)){
                m.zone(zone);
                var p=profile("01");
                Data.section(p,"network").put("failover","NEXT_PROXY");
                rejects(()->m.save("01",p),"FAILOVER_REQUIRES_PROXY");
                Data.section(p,"network").put("failover","NONE");
                var limits=Data.section(p,"limits");
                limits.put("maxHoursPerDay",1);
                limits.put("restWindows",List.of(Map.of("from","23:59","to","00:10")));
                m.save("01",p);m.start("01");m.tick();
                check(started.get()==0&&"RESTING".equals(first(m).get("reason")),"start in rest");
                now.addAndGet(11*60000);m.tick();
                check(started.get()==1,"no resume");
                var edited=m.profile("01");Data.section(edited,"loot").put("range",200);
                m.save("01",edited);m.tick();check(started.get()==1,"restarted for hot change");
                Data.section(edited,"display").put("screen","800x480");
                rejects(()->m.save("01",edited),"STOP_BEFORE_CHANGING_DISPLAY");
                now.addAndGet(3600000);m.tick();
                check("RESTING".equals(first(m).get("reason"))&&((Number)first(m).get("retries")).intValue()==0,"daily quota");
                now.addAndGet(86400000);m.tick();check(started.get()==2,"no quota reset");
            }
        });
        test("metrics are numeric only, template omits account and targets",()->{
            Path root=Files.createTempDirectory("nso-dashboard");
            var d=new Dashboard(root);var p=profile("01");
            Data.section(p,"buff").put("targetName","hidden");d.saveTemplate("Mẫu 1",p);
            var json=Json.write(d.templates());check(!json.contains("account")&&!json.contains("hidden")&&!json.contains("password"),"secret");
            var r=new SoakRecorder(root,pid->Map.of());
            r.record(List.of(Map.of("slot","01","deathCount",1,"inGame",true,"level",20,"username","hidden"),Map.of("slot","01","deathCount",2,"hp",0)));
            var rows=d.metrics("01","hours=24",System.currentTimeMillis());
            check(rows.stream().mapToLong(row->row.get("deaths")).sum()==1&&!Json.write(rows).contains("hidden"),"metrics");
            rejects(()->d.metrics("01","hours=25",0),"INVALID_METRICS_HOURS");
        });
        test("latched proxy failure stops the slot as terminal PROXY_DOWN: no reconnect, no retry",()->{
            Path root=Files.createTempDirectory("nso-proxy-down");var secrets=new Secrets.Memory();secrets.put("slot-01","x".toCharArray());
            AtomicInteger starts=new AtomicInteger();AtomicReference<String> failure=new AtomicReference<>();AtomicInteger closed=new AtomicInteger();
            Worker worker=new Worker(){
                boolean up;
                public void start(){starts.incrementAndGet();up=true;}
                public boolean alive(){return up;}
                public Map<String,Object> request(Map<String,Object> c){return Map.of("result",Map.of("inGame",false,"loginPhase","CONNECTING"));}
                public String networkFailure(){return failure.get();}
                public void close(){up=false;closed.incrementAndGet();}
            };
            AtomicLong now=new AtomicLong(1000);
            try(var manager=new SlotManager(root,id->worker,secrets,false,now::get,profile->{})) {
                var a=profile("01");Data.section(a,"support").put("autoReconnect",true);manager.save("01",a);
                manager.start("01");manager.tick();
                check("LOGGING_IN".equals(first(manager).get("state")),"slot did not start logging in");
                failure.set("PROXY_DOWN");manager.tick();
                var row=first(manager);
                check("ERROR".equals(row.get("state"))&&"PROXY_DOWN".equals(row.get("error"))&&Boolean.FALSE.equals(row.get("desired")),"proxy failure not terminal: "+row);
                check(closed.get()==1,"worker not stopped");
                for(int i=0;i<5;i++){now.addAndGet(120_000);manager.tick();}
                check(starts.get()==1,"slot was retried after PROXY_DOWN");
            }
        });
        test("game catalog parses the client's own map/item caches strictly and is served per server",()->{
            Path root=Files.createTempDirectory("nso-catalog"),suite=root.resolve("suite");
            var maps=new java.io.ByteArrayOutputStream();var m=new java.io.DataOutputStream(maps);
            m.writeByte(8);m.writeByte(2);m.writeUTF("Làng Tone");m.writeUTF("Rừng\u0007 Aokigahara");
            m.writeByte(1);m.writeUTF("Kanata");m.writeShort(1);m.writeShort(2);m.writeShort(3);m.writeByte(1);m.writeByte(1);m.writeUTF("Nói chuyện");
            m.writeShort(1);m.writeByte(1);m.writeUTF("Ốc sên");m.writeInt(300);m.writeByte(0);m.writeByte(0);
            var items=new java.io.ByteArrayOutputStream();var it=new java.io.DataOutputStream(items);
            it.writeByte(39);it.writeByte(1);it.writeUTF("HP tối đa: +#");it.writeByte(1);
            it.writeShort(2);for(String name:List.of("Đá cấp 1","Bình HP cực tiểu")){it.writeByte(16);it.writeByte(2);it.writeUTF(name);it.writeUTF("mô tả");it.writeByte(1);it.writeShort(5);it.writeShort(-1);it.writeBoolean(false);}
            java.util.function.BiConsumer<String,byte[]> store=(name,record)->{try{
                var b=new java.io.ByteArrayOutputStream();var o=new java.io.DataOutputStream(b);o.writeUTF(name);o.writeInt(1);o.writeLong(0);o.writeInt(2);o.writeInt(1);o.writeInt(record.length);o.write(record);
                Files.createDirectories(suite);Files.write(suite.resolve("vj"+name+".rs"),b.toByteArray());}catch(Exception e){throw new RuntimeException(e);}};
            store.accept("map",maps.toByteArray());store.accept("item",items.toByteArray());
            var catalog=GameCatalog.fromRms(suite,"Bokken");
            check(Data.map(((List<?>)catalog.get("npcs")).get(0)).get("menus").equals(List.of(List.of("Nói chuyện"))),"npc menu");
            var example=new LegacyInventory.Item(new Object(),5,2,1,40,0,1,3,true,false,true,"secret","private",List.of(new LegacyInventory.Option(7,0,"HP",9,true)));
            var exposed=LegacyBridge.inventoryRows(List.of(example)).get(0);
            if(exposed.toString().contains("secret")||exposed.toString().contains("private")||!exposed.get("options").toString().contains("HP"))throw new AssertionError("inventory fields");
            var atlas=new WorldAtlas(root);
            for(int level:List.of(30,28,31))atlas.observe("Bokken",8,Map.of("map",1,"zone",2,"npcs",List.of(7),"mobs",List.of(Map.of("id",3,"level",level))),level);
            var saved=Data.object(new WorldAtlas(root).json("Bokken"));var loc=Data.section(Data.section(saved,"maps"),"1");
            check(Data.section(Data.section(loc,"mobs"),"3").equals(Map.of("min",28L,"max",31L))&&loc.get("npcs").equals(List.of(7L)),"atlas range");
            check(atlas.json("Bisento").equals("{}"),"server separation");
            atlas.observe("Bokken",9,Map.of("map",2,"zone",1,"npcs",List.of(),"mobs",List.of()),100);
            check(!Data.section(Data.object(atlas.json("Bokken")),"maps").containsKey("1"),"stale map version");
            check(!RemoteAccess.viewerAllowed("GET","/api/slots/01/inventory")&&RemoteAccess.viewerAllowed("GET","/api/atlas/Bokken")
                &&RemoteAccess.playerAllowed("GET","/api/slots/01/inventory",true)&&!RemoteAccess.playerAllowed("GET","/api/slots/01/inventory",false),"inventory visibility");
            check(((List<?>)catalog.get("maps")).equals(List.of(Map.of("id",0,"name","Làng Tone"),Map.of("id",1,"name","Rừng Aokigahara"))),"maps "+catalog.get("maps"));
            check(Data.map(((List<?>)catalog.get("items")).get(1)).get("name").equals("Bình HP cực tiểu")&&Integer.valueOf(1).equals(Data.map(((List<?>)catalog.get("items")).get(1)).get("id")),"items");
            check(Data.map(((List<?>)catalog.get("mobs")).get(0)).get("hp").equals(300)&&Data.map(((List<?>)catalog.get("npcs")).get(0)).get("name").equals("Kanata"),"mobs/npcs");
            check("mô tả".equals(Data.map(((List<?>)catalog.get("items")).get(1)).get("description")),"item description belongs to its template");
            byte[] trailing=Arrays.copyOf(maps.toByteArray(),maps.size()+1);
            try{GameCatalog.parseMaps(trailing);throw new AssertionError("trailing bytes accepted");}catch(java.io.IOException expected){}
            try{GameCatalog.parseItems(Arrays.copyOf(items.toByteArray(),items.size()-3));throw new AssertionError("truncated record accepted");}catch(java.io.IOException expected){}
            rejects(()->GameCatalog.fromRms(suite,"../x"),"INVALID_SERVER");
            Files.delete(suite.resolve("vjitem.rs"));
            try{GameCatalog.fromRms(suite,"Bokken");throw new AssertionError("missing cache accepted");}catch(java.io.IOException expected){check(expected.getMessage().equals("CATALOG_NOT_CACHED"),"missing cache code");}
            store.accept("item",items.toByteArray());
            AtomicReference<Path> rms=new AtomicReference<>(root.resolve("not-yet"));
            Worker worker=new Worker(){
                boolean up;public void start(){up=true;}public boolean alive(){return up;}public void close(){up=false;}
                public Map<String,Object> request(Map<String,Object> c){return Map.of("result","snapshot".equals(c.get("cmd"))?Map.of("inGame",true,"characterName","fan"):Map.of("buffActive",false));}
                public Path rmsSuite(){return rms.get();}
            };
            AtomicLong now=new AtomicLong(1000);var secrets=new Secrets.Memory();secrets.put("slot-01","x".toCharArray());
            Path state=root.resolve("state");
            try(var manager=new SlotManager(state,id->worker,secrets,false,now::get,profile->{})) {
                var a=profile("01");Data.section(a,"account").put("server","Bokken");manager.save("01",a);
                rejects(()->manager.catalog("Bokken"),"CATALOG_NOT_AVAILABLE");
                manager.start("01");manager.tick();
                check("RUNNING".equals(first(manager).get("state")),"slot not running: "+first(manager));
                rejects(()->manager.catalog("Bokken"),"CATALOG_NOT_AVAILABLE");
                rms.set(suite);now.addAndGet(10_000);manager.tick();
                rejects(()->manager.catalog("Bokken"),"CATALOG_NOT_AVAILABLE");
                now.addAndGet(30_000);manager.tick();
                String served=manager.catalog("Bokken");
                check(served.contains("Rừng Aokigahara")&&served.contains("\"server\":\"Bokken\""),"catalog not imported after login");
                check(Files.getPosixFilePermissions(GameCatalog.file(state,"Bokken")).equals(java.nio.file.attribute.PosixFilePermissions.fromString("rw-------")),"catalog permissions");
                rejects(()->manager.catalog("NotAServer"),"SERVER_NOT_IN_CATALOG");
                rejects(()->manager.catalog("Tessen"),"CATALOG_NOT_AVAILABLE");
            }
        });
        test("observed API: evidence is read-only, reset requires admin, point templates are scoped",()->{
            Path root=Files.createTempDirectory("nso-observed-http");var remote=new RemoteAccess(List.of(),false,true);
            try(var daemon=new FarmDaemon(root,0,true,new Secrets.Memory(),null,false,FarmDaemon.LIVE_DNS,remote)){
                daemon.start();int port=daemon.port();String host="127.0.0.1:"+port,admin=Files.readString(root.resolve("token")).trim(),viewer=Files.readString(root.resolve("viewer-token")).trim();
                check(raw(port,"GET","/api/observed/Bokken",host,null,viewer).startsWith("HTTP/1.1 200"),"viewer cannot inspect evidence");
                check(raw(port,"POST","/api/observed/Bokken/clear-blocks",host,null,viewer,"{}").contains("VIEWER_READ_ONLY"),"viewer reset blocks");
                check(!raw(port,"PUT","/api/observed/Bokken",host,null,admin,"{}").startsWith("HTTP/1.1 200"),"HTTP can forge evidence");
                check(raw(port,"POST","/api/observed/Bokken/clear-blocks",host,null,admin,"{}").startsWith("HTTP/1.1 200"),"admin reset failed");
                String plan=Json.write(Map.of("str",10,"agi",20,"vit",30,"chakra",40));
                check(raw(port,"PUT","/api/point-templates/Bokken/6",host,null,viewer,plan).contains("VIEWER_READ_ONLY"),"viewer wrote template");
                check(raw(port,"PUT","/api/point-templates/Bokken/6",host,null,admin,plan).startsWith("HTTP/1.1 200"),"template save");
                check(raw(port,"GET","/api/point-templates/Bokken/6",host,null,viewer).contains("\"chakra\":40"),"template read");
                check(raw(port,"GET","/api/point-templates/Tessen/6",host,null,admin).contains("\"chakra\":0"),"cross-server template leak");
            }
        });
        test("progression APIs: server template roundtrip, strict validation and read-only viewer",()->{
            Path root=Files.createTempDirectory("nso-progression-http");var remote=new RemoteAccess(List.of(),false,true);
            try(var daemon=new FarmDaemon(root,0,true,new Secrets.Memory(),null,false,FarmDaemon.LIVE_DNS,remote)) {
                daemon.start();int port=daemon.port();String host="127.0.0.1:"+port,admin=Files.readString(root.resolve("token")).trim(),viewer=Files.readString(root.resolve("viewer-token")).trim();
                String path="/api/progression/Bokken",cfg="{\"enabled\":false,\"bands\":[{\"minLevel\":1,\"maxLevel\":10,\"map\":2,\"zone\":-1}],\"checkEverySeconds\":90}";
                check(raw(port,"PUT",path,host,null,viewer,cfg).contains("VIEWER_READ_ONLY"),"viewer wrote template");
                check(raw(port,"PUT",path,host,null,admin,cfg).startsWith("HTTP/1.1 200"),"template PUT");
                check(raw(port,"GET",path,host,null,viewer).contains("\"checkEverySeconds\":90"),"viewer readback");
                Path file=root.resolve("catalog/Bokken-progression.json");String before=Files.readString(file);
                String invalid=cfg.replace("\"map\":2","\"map\":-1");check(raw(port,"PUT",path,host,null,admin,invalid).contains("PROGRESSION_BAND_INVALID")&&Files.readString(file).equals(before),"invalid template overwritten");
                check(raw(port,"PUT",path,host,null,admin,cfg.replace("\"enabled\":false","\"enabled\":false,\"typo\":true")).contains("PROGRESSION_BAND_INVALID"),"unknown setting accepted");
                check(raw(port,"GET","/api/progression/UnknownServer",host,null,admin).contains("UNKNOWN_SERVER"),"unknown server accepted");
                check(raw(port,"GET","/api/map-stats/Bokken",host,null,viewer).startsWith("HTTP/1.1 200"),"viewer cannot read stats");
                check(Files.getPosixFilePermissions(file).equals(java.nio.file.attribute.PosixFilePermissions.fromString("rw-------")),"public template file");
            }
        });
        test("farm rates: same-level EXP gains, net yen, no bridging across gaps or level changes, 2-minute minimum",()->{
            var r=new FarmRates();java.util.function.Function<Object[],Map<String,Object>> snap=v->Map.of("inGame",true,"level",v[0],"exp",v[1],"yen",v[2]);
            long t=0;r.add(t,snap.apply(new Object[]{10,1000L,500}));
            for(int i=1;i<=11;i++){t+=10_000;r.add(t,snap.apply(new Object[]{10,1000L+i*100,500+i*10}));}
            var early=r.summary(t);check(!early.containsKey("expPerHour")&&early.get("windowSeconds").equals(110L),"rate before 2 minutes? "+early);
            t+=10_000;r.add(t,snap.apply(new Object[]{10,2300L,630}));
            var m=r.summary(t);check(((Number)m.get("expPerHour")).longValue()==39000L&&((Number)m.get("yenPerHour")).longValue()==3900L,"rates "+m);
            t+=10_000;r.add(t,snap.apply(new Object[]{11,50L,630}));
            var lv=r.summary(t);check(((Number)lv.get("expPerHour")).longValue()==36000L,"level-up interval counted EXP "+lv);check(((Number)lv.get("levelsPerHour")).doubleValue()>25,"level not counted "+lv);
            t+=120_000;r.add(t,snap.apply(new Object[]{11,5000L,9999}));
            check(r.summary(t).get("windowSeconds").equals(130L),"a 2-minute gap was bridged "+r.summary(t));
            r.add(t+1000,snap.apply(new Object[]{11,6000L,9999}));check(r.summary(t+1000).get("windowSeconds").equals(130L),"samples closer than 5s counted");
            r.add(t+10_000,Map.of("inGame",false));r.add(t+20_000,snap.apply(new Object[]{11,9000L,9999}));
            check(r.summary(t+20_000).get("windowSeconds").equals(130L),"out-of-game segment bridged");
            t+=20_000;for(int i=0;i<400;i++){t+=10_000;r.add(t,snap.apply(new Object[]{11,9000L+i,9999}));}
            check(((Number)r.summary(t).get("windowSeconds")).longValue()<=3600,"window not bounded to one hour");
        });
        test("daemon restart shows previously running slots as resumable and never starts them by itself",()->{
            Path root=Files.createTempDirectory("nso-resume");AtomicInteger starts=new AtomicInteger();
            Worker.class.getName();
            SlotManager.Factory factory=id->new Worker(){boolean up;public void start(){starts.incrementAndGet();up=true;}public boolean alive(){return up;}public void close(){up=false;}
                public Map<String,Object> request(Map<String,Object> c){return Map.of("result","snapshot".equals(c.get("cmd"))?Map.of("inGame",true):Map.of("buffActive",false));}};
            try(var manager=new SlotManager(root,factory,new Secrets.Memory(),true,System::currentTimeMillis)) {
                manager.save("01",profile("01"));manager.save("02",profile("02"));manager.start("01");manager.tick();
                check(manager.resumable().isEmpty(),"running slot listed as resumable");
            }
            int before=starts.get();
            try(var manager=new SlotManager(root,factory,new Secrets.Memory(),true,System::currentTimeMillis)) {
                for(int i=0;i<3;i++)manager.tick();
                check(starts.get()==before,"daemon restart started a worker");
                check(manager.resumable().equals(List.of("01")),"resumable "+manager.resumable());
                check(Boolean.TRUE.equals(first(manager).get("resumable"))&&Boolean.FALSE.equals(first(manager).get("desired")),"status row");
                manager.stop("01");check(manager.resumable().isEmpty(),"explicit stop keeps resume offer");
                manager.start("02");
            }
            try(var manager=new SlotManager(root,factory,new Secrets.Memory(),true,System::currentTimeMillis)) {
                check(manager.resumable().equals(List.of("02")),"stopped slot offered again, or running one lost: "+manager.resumable());
            }
            Files.writeString(root.resolve("running.json"),"{not json");
            try(var manager=new SlotManager(root,factory,new Secrets.Memory(),true,System::currentTimeMillis)){check(manager.resumable().isEmpty(),"corrupt resume file");}
        });
        test("soak recorder appends private JSON lines per slot with process metrics and no credentials, and rotates",()->{
            Path root=Files.createTempDirectory("nso-soak");
            var rec=new SoakRecorder(root,pid->Map.of("rssKb",123456L,"threads",42L,"openFiles",77L));
            var line=rec.record(List.of(new LinkedHashMap<>(Map.of("slot","01","state","RUNNING","pid",4242L,"reconnects",2,"rates",Map.of("windowSeconds",0)))));
            Path file=root.resolve("metrics/slot-01.jsonl");
            check(Files.getPosixFilePermissions(file).equals(java.nio.file.attribute.PosixFilePermissions.fromString("rw-------")),"metrics permissions");
            var row=Data.object(Files.readString(file).trim());
            check(row.get("rssKb").equals(123456L)&&row.get("threads").equals(42L)&&!row.containsKey("pid")&&row.containsKey("ts"),"row "+row);
            rejects(()->rec.record(List.of(Map.of("slot","../x"))),"INVALID");
            String big="x".repeat(1<<16);
            for(int i=0;i<90;i++)rec.record(List.of(Map.of("slot","01","pad",big)));
            check(Files.exists(root.resolve("metrics/slot-01.jsonl.1"))&&Files.size(file)<=SoakRecorder.MAX_BYTES,"not rotated");
            var mac=SoakRecorder.hostStats(ProcessHandle.current().pid());
            check(((Number)mac.get("rssKb")).longValue()>1000&&((Number)mac.get("threads")).longValue()>3&&((Number)mac.get("openFiles")).longValue()>3,"host ps/lsof or /proc sampling "+mac);
            Path proc=Files.createTempDirectory("nso-proc");Files.createDirectories(proc.resolve("77/fd"));for(int i=0;i<3;i++)Files.createFile(proc.resolve("77/fd/"+i));
            Files.writeString(proc.resolve("77/status"),"Name:\tjava\nVmRSS:\t  204800 kB\nThreads:\t31\n");
            var lin=SoakRecorder.linuxStats(proc,77);
            check(lin.equals(Map.of("rssKb",204800L,"threads",31L,"openFiles",3L)),"linux /proc parsing "+lin);
            check(SoakRecorder.linuxStats(proc,78).isEmpty(),"missing process yields no metrics");
            try(var manager=new SlotManager(root.resolve("m"),id->new Worker(){boolean up;public void start(){up=true;}public boolean alive(){return up;}public void close(){up=false;}public long pid(){return 99;}
                public Map<String,Object> request(Map<String,Object> c){return Map.of("result","snapshot".equals(c.get("cmd"))?Map.of("inGame",true,"level",3,"exp",5L,"yen",7):Map.of("buffActive",false));}},new Secrets.Memory(),true,System::currentTimeMillis)) {
                var p=profile("01");Data.section(p,"account").put("username","secret-user");manager.save("01",p);manager.start("01");manager.tick();
                var targets=manager.metricsTargets();check(targets.size()==1&&targets.get(0).get("pid").equals(99L)&&targets.get(0).get("level").equals(3),"targets "+targets);
                check(!Json.write(targets).contains("secret-user"),"account name in metrics");
            }
        });
        test("daemon persists learned skill-to-effect bindings per server and sends them to every Fan coordination",()->{
            Path root=Files.createTempDirectory("nso-effects");List<Map<String,Object>> sent=Collections.synchronizedList(new ArrayList<>());
            AtomicReference<Map<String,Object>> learned=new AtomicReference<>(Map.of());
            SlotManager.Factory factory=id->new Worker(){boolean up;public void start(){up=true;}public boolean alive(){return up;}public void close(){up=false;}
                public Map<String,Object> request(Map<String,Object> c){
                    if("coordination".equals(c.get("cmd")))sent.add(c);
                    if("snapshot".equals(c.get("cmd"))){var m=new HashMap<String,Object>(self());m.put("buffEffectBindings",learned.get());return Map.of("result",m);}
                    return Map.of("result",Map.of("buffActive",true));}};
            try(var manager=new SlotManager(root,factory,new Secrets.Memory(),true,System::currentTimeMillis)) {
                manager.save("02",buffer());manager.start("02");manager.tick();
                check(!sent.isEmpty()&&Data.map(sent.get(sent.size()-1).get("buffEffects")).isEmpty(),"bindings before learning");
                learned.set(Map.of("10",9L,"bad","x","20",999L));manager.tick();manager.tick();
                check(Data.map(sent.get(sent.size()-1).get("buffEffects")).equals(Map.of("10",9L)),"learned binding not forwarded or invalid accepted: "+sent.get(sent.size()-1).get("buffEffects"));
            }
            Path file=root.resolve("catalog/Bokken-buff-effects.json");
            check(Files.exists(file)&&Files.getPosixFilePermissions(file).equals(java.nio.file.attribute.PosixFilePermissions.fromString("rw-------")),"bindings not persisted privately");
            sent.clear();learned.set(Map.of());
            try(var manager=new SlotManager(root,factory,new Secrets.Memory(),true,System::currentTimeMillis)) {
                manager.start("02");manager.tick();
                check(Data.map(sent.get(sent.size()-1).get("buffEffects")).equals(Map.of("10",9L)),"restart lost bindings");
            }
        });
        test("food and potions: HP/MP optional, food levels as the client menu, auto-buy only up to 50",()->{
            var p=profile("01");var sup=Data.section(p,"support");
            Data.section(sup,"autoHp").put("enabled",false);Data.section(sup,"autoMp").put("enabled",false);LegacyBridge.validateActivation(p);
            check(!LegacyBridge.grinderRequiredPaths().contains("support.autoHp.enabled")&&!LegacyBridge.unsupportedPaths().contains("support.autoBuyFood")&&!LegacyBridge.unsupportedPaths().contains("support.autoFood.enabled"),"dashboard locks");
            Data.section(sup,"autoFood").put("foodLevel",35);LegacyBridge.validateActivation(p); // unused level is not checked
            Data.section(sup,"autoFood").put("enabled",true);rejects(()->LegacyBridge.validateActivation(p),"UNSUPPORTED_FOOD_LEVEL");
            for(int level:LegacyBridge.FOOD_LEVELS){Data.section(sup,"autoFood").put("foodLevel",level);LegacyBridge.validateActivation(p);}
            sup.put("autoBuyFood",true);rejects(()->LegacyBridge.validateActivation(p),"FOOD_LEVEL_NOT_BUYABLE");
            Data.section(sup,"autoFood").put("foodLevel",50);LegacyBridge.validateActivation(p);
            Data.section(sup,"autoFood").put("enabled",false);Data.section(sup,"autoFood").put("foodLevel",80);rejects(()->LegacyBridge.validateActivation(p),"UNSUPPORTED_FOOD_LEVEL");
            var g=profile("01");Data.section(g,"support").put("useSupportSkill",true);LegacyBridge.validateActivation(g);
            check(!LegacyBridge.unsupportedPaths().contains("support.useSupportSkill"),"support skill still locked");
            var fan=buffer();Data.section(fan,"support").put("useSupportSkill",true);rejects(()->LegacyBridge.validateActivation(fan),"SUPPORT_SKILL_GRINDER_ONLY");
        });
        test("daily quests: start, quest until the engine ends, travel home, zone, resume; stall and restart",()->{
            var d=new DailyQuestController();long t=1_000_000;
            rejects(()->d.start("MANUAL",256,0,0),"INVALID_RETURN_MAP");
            d.start("MANUAL",14,3,t);rejects(()->d.start("MANUAL",14,3,t),"DAILY_ALREADY_RUNNING");
            var a=d.tick(Map.of("map",14,"zone",3),t);check(a.kind()==DailyQuestController.Kind.START,"start "+a);
            check(d.tick(Map.of(),t+1000).kind()==DailyQuestController.Kind.NONE,"start repeated within 5 s");
            d.started(t+1000);
            Map<String,Object> running=Map.of("map",22,"zone",0,"daily",Map.of("running",true,"count",3,"progress",1,"target",10,"questMap",30));
            check(d.tick(running,t+2000).kind()==DailyQuestController.Kind.NONE&&d.phase()==DailyQuestController.Phase.QUESTING,"questing");
            a=d.tick(Map.of("map",22,"zone",0,"daily",Map.of("running",false,"count",21)),t+60_000);
            check(a.kind()==DailyQuestController.Kind.TRAVEL&&a.value()==14&&"DONE".equals(d.result()),"travel home "+a+" "+d.result());
            check(d.tick(Map.of("map",22,"zone",0,"travelActive",true),t+61_000).kind()==DailyQuestController.Kind.NONE,"no second route while travelling");
            a=d.tick(Map.of("map",14,"zone",0),t+62_000);check(a.kind()==DailyQuestController.Kind.ZONE&&a.value()==3,"zone "+a);
            a=d.tick(Map.of("map",14,"zone",3),t+80_000);check(a.kind()==DailyQuestController.Kind.RESUME&&!d.active(),"resume "+a);
            // A run that stops progressing (inventory full, a quest kind the engine cannot do) is ended and still returns.
            var s=new DailyQuestController();s.start("SCHEDULE",14,-1,0);s.tick(Map.of(),0);s.started(0);
            s.tick(running,1000);
            a=s.tick(running,1000+DailyQuestController.STALL_MS+1);check(a.kind()==DailyQuestController.Kind.STOP&&"STALLED".equals(s.result()),"stall "+a);
            a=s.tick(Map.of("map",14,"zone",9),1000+DailyQuestController.STALL_MS+2);check(a.kind()==DailyQuestController.Kind.RESUME,"zone -1 is not enforced "+a);
            // A reconnect replaces the worker: its task stack is empty, so the quest phase starts again.
            var r=new DailyQuestController();r.start("MANUAL",14,-1,0);r.tick(Map.of(),0);r.started(0);r.tick(running,1000);
            r.workerReplaced(2000);check(r.phase()==DailyQuestController.Phase.STARTING&&r.tick(Map.of(),9000).kind()==DailyQuestController.Kind.START,"restart after reconnect");
            var n=new DailyQuestController();n.start("MANUAL",14,-1,0);n.tick(Map.of(),0);n.started(0);
            a=n.tick(Map.of("map",14,"zone",0,"daily",Map.of("running",false,"count",0)),11_000);check("NOT_STARTED".equals(n.result())&&a.kind()==DailyQuestController.Kind.RESUME,"task never seen "+a);
            var u=new DailyQuestController();u.start("MANUAL",14,-1,0);u.tick(Map.of(),0);u.started(0);u.tick(running,500);u.stop(1000);
            check("STOPPED".equals(u.result())&&u.phase()==DailyQuestController.Phase.RETURNING,"user stop returns home");
            var q=new DailyQuestController();q.start("MANUAL",14,-1,0);q.tick(Map.of(),0);q.refused("NOT_IN_GAME",1);check(q.result().equals("REFUSED_NOT_IN_GAME"),"refused");
        });
        test("large frame replies: only the frame path accepts more than 64 KiB / 1 MiB",()->{
            String big="{\"ok\":true,\"result\":\""+"A".repeat(3_000_000)+"\"}";
            rejects(()->Data.object(big),"JSON_TOO_LARGE");check(Data.object(big,ProcessWorker.FRAME_REPLY_LIMIT).get("result") instanceof String,"frame limit");
            Path sock=Path.of(nso.poc.common.Platform.runtimeRoot()+"/bigreply-"+UUID.randomUUID().toString().substring(0,6)+".sock");
            try(var server=java.nio.channels.ServerSocketChannel.open(java.net.StandardProtocolFamily.UNIX)) {
                server.bind(java.net.UnixDomainSocketAddress.of(sock));
                Thread t=new Thread(()->{for(int i=0;i<2;i++)try(var c=server.accept()){c.read(java.nio.ByteBuffer.allocate(256));var b=java.nio.ByteBuffer.wrap((big+"\n").getBytes());while(b.hasRemaining())c.write(b);}catch(Exception e){return;}});
                t.setDaemon(true);t.start();
                check(nso.poc.common.ControlClient.call(sock,"frame",10_000,ProcessWorker.FRAME_REPLY_LIMIT).length()==big.length(),"grown buffer");
                try{nso.poc.common.ControlClient.call(sock,"frame",10_000);throw new AssertionError("1 MiB default accepted 3 MB");}catch(java.io.IOException expected){check(expected.getMessage().contains("larger than"),expected.getMessage());}
            }finally{Files.deleteIfExists(sock);}
        });
        test("display profile: preset screen sizes only, HUD option, legacy profiles gain the section; worker refuses others",()->{
            Set<String> servers=Set.of("Bokken");
            var p=profile("01");var d=Data.section(p,"display");check("176x220".equals(d.get("screen"))&&!Data.bool(d,"hideHud"),"default "+d);
            var legacy=profile("01");legacy.remove("display");check("176x220".equals(Data.section(Profiles.validate("01",legacy,Map.of(),Map.of(),servers),"display").get("screen")),"legacy profile");
            for(String size:Profiles.SCREENS){var ok=profile("01");Data.section(ok,"display").put("screen",size);Data.section(ok,"display").put("hideHud",true);Profiles.validate("01",ok,Map.of(),Map.of(),servers);}
            var bad=profile("01");Data.section(bad,"display").put("screen","999x999");rejects(()->Profiles.validate("01",bad,Map.of(),Map.of(),servers),"INVALID_SCREEN_SIZE");
            var typo=profile("01");Data.section(typo,"display").put("zoom",2);rejects(()->Profiles.validate("01",typo,Map.of(),Map.of(),servers),"");
            rejects(()->new ProcessWorker(Path.of(nso.poc.common.Platform.runtimeRoot()+"/unused"),false,false).display(Map.of("screen","100x100","hideHud",false)),"INVALID_SCREEN_SIZE");
            check(Arrays.equals(nso.poc.worker.WorkerMain.screenSize("480x640"),new int[]{480,640}),"screen parse");
            rejects(()->nso.poc.worker.WorkerMain.screenSize("4800x640"),"INVALID_SCREEN_SIZE");
        });
        test("daily profile: schedule only for GRINDER, HH:MM required, legacy profiles gain the section",()->{
            Set<String> servers=Set.of("Bokken");
            var p=profile("01");var dd=Data.section(p,"daily");check(!Data.bool(dd,"schedule")&&"".equals(dd.get("time"))&&((Number)dd.get("returnMap")).intValue()==-1,"default "+dd);
            var legacy=profile("01");legacy.remove("daily");check(Data.section(Profiles.validate("01",legacy,Map.of(),Map.of(),servers),"daily").containsKey("time"),"legacy profile");
            var on=profile("01");Data.section(on,"daily").put("schedule",true);rejects(()->Profiles.validate("01",on,Map.of(),Map.of(),servers),"DAILY_TIME_REQUIRED");
            Data.section(on,"daily").put("time","24:00");rejects(()->Profiles.validate("01",on,Map.of(),Map.of(),servers),"INVALID_DAILY_TIME");
            Data.section(on,"daily").put("time","6:00");rejects(()->Profiles.validate("01",on,Map.of(),Map.of(),servers),"INVALID_DAILY_TIME");
            Data.section(on,"daily").put("time","06:30");Data.section(on,"daily").put("returnMap",14);Profiles.validate("01",on,Map.of(),Map.of(),servers);
            Data.section(on,"daily").put("returnMap",256);rejects(()->Profiles.validate("01",on,Map.of(),Map.of(),servers),"returnMap");
            var fan=buffer();Data.section(fan,"daily").put("schedule",true);Data.section(fan,"daily").put("time","06:30");
            rejects(()->Profiles.validate("02",fan,Map.of(),Map.of(),servers),"DAILY_GRINDER_ONLY");
            var noon=java.time.LocalDateTime.of(2026,12,8,12,0);
            check(DailyQuestController.due(on,"",noon)&&!DailyQuestController.due(on,"2026-12-08",noon)&&!DailyQuestController.due(on,"",noon.withHour(6).withMinute(29)),"due once a day from the set time");
        });
        test("daily schedule with a fake worker: due at 06:00, quests, back to the grind map, once a day, survives restart",()->{
            AtomicLong clock=new AtomicLong(java.time.Instant.parse("2026-12-08T05:59:00Z").toEpochMilli());Path root=Files.createTempDirectory("nso-daily");
            Path work=Path.of(nso.poc.common.Platform.runtimeRoot()+"/dailytest-"+UUID.randomUUID().toString().substring(0,6));Map<String,ProcessWorker> workers=new HashMap<>();
            Map<String,Object> daily;
            try(var m=new SlotManager(root,id->{var w=new ProcessWorker(work.resolve(id),true);workers.put(id,w);return w;},new Secrets.Memory(),true,clock::get)) {
                m.zone(java.time.ZoneOffset.UTC);
                var p=profile("01");Data.section(p,"daily").put("schedule",true);Data.section(p,"daily").put("time","06:00");m.save("01",p);
                m.save("02",buffer());rejects(()->m.daily("02","start"),"DAILY_GRINDER_ONLY");
                rejects(()->m.daily("01","start"),"DAILY_REQUIRES_RUNNING_SLOT");
                m.start("01");m.tick();check("RUNNING".equals(first(m).get("state"))&&"GRINDING".equals(first(m).get("reason")),"grinding first: "+first(m));
                m.tick();check("IDLE".equals(Data.map(first(m).get("daily")).get("phase")),"ran before 06:00");
                workers.get("01").request(Map.of("cmd","simulate","dailyStepMs",600_000));
                clock.set(java.time.Instant.parse("2026-12-08T06:00:00Z").toEpochMilli());m.tick();
                daily=Data.map(first(m).get("daily"));check("QUESTING".equals(daily.get("phase"))&&"SCHEDULE".equals(daily.get("trigger"))&&((Number)daily.get("returnMap")).intValue()==1,"not started: "+daily);
                clock.addAndGet(1000);m.tick();check(Boolean.TRUE.equals(Data.map(Data.map(first(m).get("snapshot")).get("daily")).get("running")),"quest task not visible");
                check(((Number)Data.map(first(m).get("snapshot")).get("map")).intValue()==22,"not at the quest NPC");
                workers.get("01").request(Map.of("cmd","simulate","dailyStepMs",1));Thread.sleep(50);
                clock.addAndGet(1000);m.tick(); // engine ended -> travel home
                clock.addAndGet(1000);m.tick(); // home -> resume
                daily=Data.map(first(m).get("daily"));check("IDLE".equals(daily.get("phase"))&&"DONE".equals(daily.get("lastResult"))&&"2026-12-08".equals(daily.get("lastDate")),"not finished: "+daily);
                check(((Number)Data.map(first(m).get("snapshot")).get("map")).intValue()==1,"not back on the grind map");
                clock.addAndGet(1000);m.tick();check("GRINDING".equals(first(m).get("reason"))&&"RUNNING".equals(first(m).get("state")),"grinding not resumed: "+first(m));
                clock.addAndGet(3_600_000);m.tick();check("IDLE".equals(Data.map(first(m).get("daily")).get("phase")),"ran twice on one day");
                check(Files.readString(root.resolve("daily.json")).contains("\"date\":\"2026-12-08\""),"daily record not persisted");
                m.stop("01");
            }
            try(var m=new SlotManager(root,id->{var w=new ProcessWorker(work.resolve(id),true);workers.put(id,w);return w;},new Secrets.Memory(),true,clock::get)) {
                m.zone(java.time.ZoneOffset.UTC);m.start("01");m.tick();m.tick();
                check("IDLE".equals(Data.map(first(m).get("daily")).get("phase"))&&"DONE".equals(Data.map(first(m).get("daily")).get("lastResult")),"daemon restart repeated today's quests");
                clock.set(java.time.Instant.parse("2026-12-09T06:01:00Z").toEpochMilli());m.tick();
                check("QUESTING".equals(Data.map(first(m).get("daily")).get("phase")),"next day not started");
                m.daily("01","stop");check("RETURNING".equals(Data.map(first(m).get("daily")).get("phase")),"manual stop");
                m.stop("01");check("IDLE".equals(Data.map(first(m).get("daily")).get("phase")),"stop leaves a run behind");
            }
            // A run cut short (slot stopped mid-quest, daemon restarted) still returns to the original grind spot.
            check(Files.readString(root.resolve("daily.json")).contains("\"returnMap\":1"),"pending return not persisted");
            try(var m=new SlotManager(root,id->{var w=new ProcessWorker(work.resolve(id),true);workers.put(id,w);return w;},new Secrets.Memory(),true,clock::get)) {
                m.zone(java.time.ZoneOffset.UTC);var manual=profile("01");m.save("01",manual); // schedule off: start by hand
                m.start("01");m.tick();
                workers.get("01").request(Map.of("cmd","simulate","map",22,"zone",3,"dailyStepMs",600_000));clock.addAndGet(1000);m.tick();
                check(((Number)Data.map(first(m).get("snapshot")).get("map")).intValue()==22,"not on the quest map");
                m.daily("01","start");clock.addAndGet(1000);m.tick();
                var resumed=Data.map(first(m).get("daily"));
                check(((Number)resumed.get("returnMap")).intValue()==1&&((Number)resumed.get("returnZone")).intValue()==0,"interrupted run forgot the grind spot: "+resumed);
                m.stop("01");
            }
        });
        test("Tà Thú controller: one round per turn while turns remain, NO_QUEST when refused, no loop on a held quest",()->{
            var spec=DailyQuestController.Spec.TA_THU;
            var c=new DailyQuestController(spec);long t=1_000_000;
            c.start("MANUAL",14,-1,t);rejects(()->c.start("MANUAL",14,-1,t),"TA_THU_ALREADY_RUNNING");
            var a=c.tick(Map.of("map",14,"zone",0,"taThu",Map.of("running",false,"remaining",2)),t);
            check(a.kind()==DailyQuestController.Kind.START&&"TA_THU_STARTING".equals(a.reason()),"start "+a);c.started(t);
            check(c.tick(Map.of("map",30,"zone",0,"taThu",Map.of("running",true,"remaining",1,"hasQuest",true,"progress",0,"target",1,"questMap",30)),t+1000).kind()==DailyQuestController.Kind.NONE,"hunting");
            // Engine popped after the kill, a turn was used and one is left: another round, not home.
            a=c.tick(Map.of("map",30,"zone",0,"taThu",Map.of("running",false,"remaining",1)),t+2000);
            check(a.kind()==DailyQuestController.Kind.START&&c.phase()==DailyQuestController.Phase.STARTING,"second round "+a);c.started(t+2000);
            c.tick(Map.of("map",30,"zone",0,"taThu",Map.of("running",true,"remaining",0,"hasQuest",true)),t+3000);
            a=c.tick(Map.of("map",30,"zone",0,"taThu",Map.of("running",false,"remaining",0)),t+4000);
            check(a.kind()==DailyQuestController.Kind.TRAVEL&&a.value()==14&&"DONE".equals(c.result()),"home after the last turn "+a);
            check(((Number)c.status().get("rounds")).intValue()==2,"rounds "+c.status());
            a=c.tick(Map.of("map",14,"zone",0),t+5000);check(a.kind()==DailyQuestController.Kind.RESUME&&"TA_THU_DONE".equals(a.reason()),"resume "+a);
            // A round that took no turn (quest already held, finished without a new one) is not repeated.
            var h=new DailyQuestController(spec);h.start("MANUAL",14,-1,0);h.tick(Map.of("taThu",Map.of("running",false,"remaining",3)),0);h.started(0);
            h.tick(Map.of("taThu",Map.of("running",true,"remaining",3,"hasQuest",true)),1000);
            a=h.tick(Map.of("map",14,"taThu",Map.of("running",false,"remaining",3)),2000);check("DONE".equals(h.result())&&a.kind()==DailyQuestController.Kind.RESUME,"looped on a held quest "+a);
            // The headmaster gives nothing: the engine would retry forever, so the run stops after NO_QUEST_MS.
            var n=new DailyQuestController(spec);n.start("MANUAL",14,-1,0);n.tick(Map.of(),0);n.started(0);
            Map<String,Object> asking=Map.of("map",22,"zone",0,"taThu",Map.of("running",true,"remaining",0,"hasQuest",false));
            check(n.tick(asking,1000).kind()==DailyQuestController.Kind.NONE,"too early");
            a=n.tick(asking,1000+DailyQuestController.NO_QUEST_MS+1);check(a.kind()==DailyQuestController.Kind.STOP&&"NO_QUEST".equals(n.result()),"no quest "+a);
            // The daily spec ignores hasQuest/remaining and keeps its own codes.
            var d=new DailyQuestController();d.start("MANUAL",14,-1,0);check("DAILY_STARTING".equals(d.status().get("reason")),"daily codes "+d.status());
        });
        test("Tà Thú profile: schedule only for GRINDER, HH:MM required, legacy profiles gain the section",()->{
            Set<String> servers=Set.of("Bokken");
            var p=profile("01");var tt=Data.section(p,"taThu");check(!Data.bool(tt,"schedule")&&"".equals(tt.get("time"))&&((Number)tt.get("returnMap")).intValue()==-1,"default "+tt);
            var legacy=profile("01");legacy.remove("taThu");check(Data.section(Profiles.validate("01",legacy,Map.of(),Map.of(),servers),"taThu").containsKey("time"),"legacy profile");
            var on=profile("01");Data.section(on,"taThu").put("schedule",true);rejects(()->Profiles.validate("01",on,Map.of(),Map.of(),servers),"TA_THU_TIME_REQUIRED");
            Data.section(on,"taThu").put("time","7:00");rejects(()->Profiles.validate("01",on,Map.of(),Map.of(),servers),"INVALID_TA_THU_TIME");
            Data.section(on,"taThu").put("time","07:00");Data.section(on,"taThu").put("returnMap",14);Profiles.validate("01",on,Map.of(),Map.of(),servers);
            Data.section(on,"taThu").put("returnMap",-2);rejects(()->Profiles.validate("01",on,Map.of(),Map.of(),servers),"returnMap");
            var fan=buffer();Data.section(fan,"taThu").put("schedule",true);Data.section(fan,"taThu").put("time","07:00");
            rejects(()->Profiles.validate("02",fan,Map.of(),Map.of(),servers),"TA_THU_GRINDER_ONLY");
            var noon=java.time.LocalDateTime.of(2026,12,8,12,0);
            check(DailyQuestController.due(on,"taThu","",noon)&&!DailyQuestController.due(on,"taThu","2026-12-08",noon)&&!DailyQuestController.due(on,"",noon),"due per section");
        });
        test("Ameji filtering and migration",()->{
            var p=profile("01");var cfg=Data.section(p,"reputation");
            cfg.keySet().retainAll(Set.of("time","schedule","schoolMap","returnMap"));
            var migrated=Data.section(valid("01",p,Map.of(),Map.of()),"reputation");
            check(Data.bool(migrated,"skipBoss")&&Data.bool(migrated,"skipPk")&&!Data.bool(migrated,"buyItems"),"legacy purchase enabled");
            for(var pair:Map.of("Quái thường","Normal","Thu thập vật phẩm","Collect","Quái tinh anh","Elite","Thủ lĩnh","Leader",
                "Vật phẩm tỷ lệ rơi thấp","Rare","Diệt boss","Boss","PK","Pk","Mua vật phẩm","Buy","Vật phẩm đắt tiền","Expensive").entrySet())
                check(Ameji.classify(Ameji.norm(pair.getKey()),22,10).equals(pair.getValue()),pair.getKey());
            check(Ameji.classify(Ameji.norm("Nhiệm vụ Danh vọng"),22,10).equals("Normal"),"nhiem is not hiem");
            check(Ameji.commission(3,"")&&Ameji.commission(4,"")&&Ameji.commission(5,""),"typed objectives");
            check(!Ameji.commission(0,"")&&!Ameji.commission(1,"")&&!Ameji.commission(2,""),"unrelated task");
            check(Ameji.classify("quai thuong",22,22).equals("Farm"),"farm map");
            check(AmejiPurchase.itemId("mua vat pham id 905")==905&&AmejiPurchase.itemId("id 905 id 906")==-1,"ambiguous item");
        });
        test("Plan E quest kind, bounded searches and Ameji menu safety",()->{
            check(Ameji.isAmeji("Ameji(2)",2)&&Ameji.isAmeji("Ameji (2)",2)&&Ameji.isAmeji("Ameji",2),"PC display name");
            check(!Ameji.isAmeji("Ameji(20)",2)&&!Ameji.isAmeji("Fake Ameji(2)",2),"wrong NPC");
            check(new Ameji.Menu(1,0,1,2).equals(Ameji.findMenu(new String[][]{{"Trang sức","Liên","Nhẫn"},{"Nhiệm vụ danh vọng","Nhận","Trả","Huỷ","Nhận Geningan","Nâng cấp","Nâng cấp vip","Hướng dẫn"}})),"Bisento short labels");
            check(Ameji.findMenu(new String[][]{{"Nhiệm vụ danh vọng","Nhận","Nhận nhiệm vụ","Trả"}})==null,"mixed duplicate");
            check(Ameji.findMenu(new String[][]{{"Khác","Nhận nhiệm vụ","Trả nhiệm vụ"}})==null,"wrong menu");
            check(Ameji.findMenu(new String[][]{{"Nhiệm vụ Danh vọng","Nhận nhiệm vụ","Nhận nhiệm vụ","Trả nhiệm vụ"}})==null,"ambiguous menu");
            var q=new DailyQuestController();q.start("MANUAL",1,0,10000);q.started(10000);
            check(q.tick(Map.of("daily",Map.of("running",true,"questKind","OTHER")),11000).kind()==DailyQuestController.Kind.STOP&&q.result().equals("UNSUPPORTED_QUEST_KIND"),"other quest");
            q=new DailyQuestController(DailyQuestController.Spec.TA_THU);q.start("MANUAL",1,0,10000);q.started(10000);q.limits(1,3,Long.MAX_VALUE);
            var snap=Map.<String,Object>of("map",22,"zone",3,"taThu",Map.of("running",true,"hasQuest",true,"questMap",22,"mobVisible",false,"progress",0));
            q.tick(snap,11000);q.tick(snap,12000);
            check(q.tick(snap,191999).kind()==DailyQuestController.Kind.NONE&&q.tick(snap,192000).value()==4,"search at 3 minutes");
            check(q.tick(snap,372000).kind()==DailyQuestController.Kind.NONE,"search cap");
            q=new DailyQuestController(DailyQuestController.Spec.TA_THU);q.start("MANUAL",1,0,10000);q.started(10000);
            var live=new HashMap<>(snap);
            for(int i=0;i<3;i++){
                live.put("hp",100);check(q.tick(live,11000+i*3000).kind()==DailyQuestController.Kind.NONE,"early zone");
                live.put("hp",0);q.tick(live,12000+i*3000);q.tick(live,12500+i*3000);
            }
            live.put("hp",100);
            var change=q.tick(live,21000);
            check(change.kind()==DailyQuestController.Kind.ZONE&&change.value()==4,"death edge count");
            var follow=new FollowController();
            var context=new FollowController.Context(true,true,false,1,2,1,300,500,"A",new FollowController.Target("A",1,2,300,100),30,30,10);
            for(int i=0;i<3;i++)check(follow.choose(context,10000+2000*i).kind()==FollowController.Kind.MOVE,"try climb");
            check(follow.choose(context,16000).reason().equals("FOLLOW_REPOSITION"),"climb stuck");
        });
        test("Plan E Tà Thú requests a new zone through the worker while the hunt stays active",()->{
            var clock=new AtomicLong(1000000);var workers=new HashMap<String,ProcessWorker>();
            var work=Files.createTempDirectory(nso.poc.common.Platform.runtimeRoot(),"hunt-");
            try(var m=new SlotManager(Files.createTempDirectory("zones"),id->{var w=new ProcessWorker(work.resolve(id),true);workers.put(id,w);return w;},new Secrets.Memory(),true,clock::get)){
                m.save("01",profile("01"));m.start("01");m.tick();m.taThu("01","start");m.tick();
                workers.get("01").request(Map.of("cmd","simulate","map",30,"zone",2,"taThuStepMs",600000));
                clock.addAndGet(1000);m.tick();clock.addAndGet(1000);m.tick();clock.addAndGet(180000);m.tick();
                clock.addAndGet(1000);m.tick();
                var snap=Data.section(first(m),"snapshot");
                check(((Number)snap.get("zone")).intValue()==3&&Data.bool(Data.section(snap,"taThu"),"running"),"hunt zone "+snap.get("zone"));
            }
        });
        test("Plan E overlap, cave, Ameji and rest across midnight survive restart",()->{
            var clock=new AtomicLong(java.time.Instant.parse("2026-12-08T23:59:00Z").toEpochMilli());
            Path root=Files.createTempDirectory("day-plan"),work=Files.createTempDirectory(nso.poc.common.Platform.runtimeRoot(),"planE-");
            for(int pass=0;pass<2;pass++)try(var m=new SlotManager(root,id->new ProcessWorker(work.resolve(id),true),new Secrets.Memory(),true,clock::get)){
                m.zone(java.time.ZoneOffset.UTC);
                if(pass==0){
                    var p=profile("01");
                    Data.section(p,"schedule").put("items",List.of(new DayPlan.Item("CAVE","23:59",5).json(),
                        new DayPlan.Item("REPUTATION","23:59",5).json(),new DayPlan.Item("REST","23:59",2).json()));
                    m.save("01",p);
                }
                m.start("01");m.tick();clock.addAndGet(1000);m.tick();
                if(pass==0){
                    check(Data.section(first(m),"cave").get("phase").equals("QUESTING"),"cave first "+first(m).get("reason"));
                    for(int i=0;i<20;i++){clock.addAndGet(1000);m.tick();}
                    check(Data.section(first(m),"rest").get("phase").equals("QUESTING"),"overlap "+first(m).get("reason"));
                    clock.set(java.time.Instant.parse("2026-12-09T00:00:20Z").toEpochMilli());
                }else{
                    check(Data.section(first(m),"rest").get("phase").equals("QUESTING"),"midnight rest");
                    clock.addAndGet(45000);
                    for(int i=0;i<6;i++){clock.addAndGet(1000);m.tick();}
                    var history=Data.section(first(m),"scheduleResults");
                    for(String kind:List.of("CAVE","REPUTATION","REST"))check("DONE".equals(history.get("2026-12-08/"+kind+"@23:59")),"missing item "+history);
                }
            }
        });
        test("Tà Thú with a fake worker: after the daily quests, every turn, back to the grind map, once a day, refusals",()->{
            AtomicLong clock=new AtomicLong(java.time.Instant.parse("2026-12-08T06:59:00Z").toEpochMilli());Path root=Files.createTempDirectory("nso-tathu");
            Path work=Path.of(nso.poc.common.Platform.runtimeRoot()+"/tathutest-"+UUID.randomUUID().toString().substring(0,6));Map<String,ProcessWorker> workers=new HashMap<>();
            try(var m=new SlotManager(root,id->{var w=new ProcessWorker(work.resolve(id),true);workers.put(id,w);return w;},new Secrets.Memory(),true,clock::get)) {
                m.zone(java.time.ZoneOffset.UTC);
                var p=profile("01");
                Data.section(p,"daily").put("schedule",true);Data.section(p,"daily").put("time","07:00");
                Data.section(p,"taThu").put("schedule",true);Data.section(p,"taThu").put("time","07:00");m.save("01",p);
                m.save("02",buffer());rejects(()->m.taThu("02","start"),"TA_THU_GRINDER_ONLY");
                rejects(()->m.taThu("01","start"),"TA_THU_REQUIRES_RUNNING_SLOT");
                m.start("01");m.tick();check("GRINDING".equals(first(m).get("reason")),"grinding first: "+first(m));
                workers.get("01").request(Map.of("cmd","simulate","dailyStepMs",600_000,"taThuStepMs",600_000));
                clock.set(java.time.Instant.parse("2026-12-08T07:00:00Z").toEpochMilli());m.tick();
                // Both due: the daily quests run first and Tà Thú cannot start beside them.
                check("QUESTING".equals(Data.map(first(m).get("daily")).get("phase"))&&"IDLE".equals(Data.map(first(m).get("taThu")).get("phase")),"daily first: "+first(m));
                rejects(()->m.taThu("01","start"),"QUEST_ALREADY_RUNNING");
                clock.addAndGet(1000);m.tick();check(Boolean.TRUE.equals(Data.map(Data.map(first(m).get("snapshot")).get("daily")).get("running")),"daily task not visible");
                workers.get("01").request(Map.of("cmd","simulate","dailyStepMs",1));Thread.sleep(50);
                for(int i=0;i<3;i++){clock.addAndGet(1000);m.tick();}
                check("DONE".equals(Data.map(first(m).get("daily")).get("lastResult"))&&"GRINDING".equals(first(m).get("reason")),"daily not finished: "+first(m));
                clock.addAndGet(1000);m.tick();
                var tt=Data.map(first(m).get("taThu"));check("QUESTING".equals(tt.get("phase"))&&"SCHEDULE".equals(tt.get("trigger")),"Tà Thú not started after daily: "+tt);
                rejects(()->m.daily("01","start"),"QUEST_ALREADY_RUNNING");
                clock.addAndGet(1000);m.tick();
                check(((Number)Data.map(Data.map(first(m).get("snapshot")).get("taThu")).get("remaining")).intValue()==1,"turn not taken");
                workers.get("01").request(Map.of("cmd","simulate","taThuStepMs",1));Thread.sleep(50);
                clock.addAndGet(1000);m.tick(); // first kill -> second round started
                check("QUESTING".equals(Data.map(first(m).get("taThu")).get("phase")),"second round not started: "+first(m));
                workers.get("01").request(Map.of("cmd","simulate","taThuStepMs",600_000));
                clock.addAndGet(1000);m.tick(); // second quest seen running
                workers.get("01").request(Map.of("cmd","simulate","taThuStepMs",1));Thread.sleep(50);
                for(int i=0;i<3;i++){clock.addAndGet(1000);m.tick();}
                tt=Data.map(first(m).get("taThu"));
                check("IDLE".equals(tt.get("phase"))&&"DONE".equals(tt.get("lastResult"))&&((Number)tt.get("rounds")).intValue()==2,"not every turn: "+tt);
                check(((Number)Data.map(Data.map(first(m).get("snapshot")).get("taThu")).get("remaining")).intValue()==0,"turns left");
                check(((Number)Data.map(first(m).get("snapshot")).get("map")).intValue()==1&&"GRINDING".equals(first(m).get("reason")),"not back grinding: "+first(m));
                clock.addAndGet(3_600_000);m.tick();check("IDLE".equals(Data.map(first(m).get("taThu")).get("phase")),"ran twice on one day");
                check(Files.readString(root.resolve("daily.json")).contains("\"taThuDate\":\"2026-12-08\""),"Tà Thú record not persisted");
                // No turns left and no quest held: the worker refuses, the run is recorded and grinding goes on.
                m.taThu("01","start");clock.addAndGet(1000);m.tick();
                tt=Data.map(first(m).get("taThu"));check("REFUSED_TA_THU_NO_TURNS".equals(tt.get("result")),"no-turn refusal: "+tt);
                for(int i=0;i<3;i++){clock.addAndGet(1000);m.tick();}
                check("IDLE".equals(Data.map(first(m).get("taThu")).get("phase"))&&"GRINDING".equals(first(m).get("reason")),"refused run not closed: "+first(m));
                m.stop("01");
            }
            try(var m=new SlotManager(root,id->{var w=new ProcessWorker(work.resolve(id),true);workers.put(id,w);return w;},new Secrets.Memory(),true,clock::get)) {
                m.zone(java.time.ZoneOffset.UTC);m.start("01");m.tick();m.tick();
                check("IDLE".equals(Data.map(first(m).get("taThu")).get("phase"))&&"2026-12-08".equals(Data.map(first(m).get("taThu")).get("lastDate")),"daemon restart repeated today's Tà Thú");
                // The headmaster gives nothing although turns are left: stopped as NO_QUEST, not retried forever.
                workers.get("01").request(Map.of("cmd","simulate","taThuRemaining",3,"taThuRefused",true));
                m.taThu("01","start");clock.addAndGet(1000);m.tick();clock.addAndGet(1000);m.tick();
                check("QUESTING".equals(Data.map(first(m).get("taThu")).get("phase")),"not questing");
                clock.addAndGet(DailyQuestController.NO_QUEST_MS+2000);m.tick();
                check("NO_QUEST".equals(Data.map(first(m).get("taThu")).get("result")),"no quest: "+first(m));
                m.taThu("01","stop");m.stop("01");check("IDLE".equals(Data.map(first(m).get("taThu")).get("phase")),"stop leaves a run behind");
            }
        });
        test("a failed login reports the controller's own reason and the game's message, not LOGIN_TIMEOUT",()->{
            Path root=Files.createTempDirectory("nso-loginerr");Path work=Path.of(nso.poc.common.Platform.runtimeRoot()+"/loginerr-"+UUID.randomUUID().toString().substring(0,6));Map<String,ProcessWorker> workers=new HashMap<>();
            try(var m=new SlotManager(root,id->{var w=new ProcessWorker(work.resolve(id),true);workers.put(id,w);return w;},new Secrets.Memory(),true,System::currentTimeMillis)) {
                m.save("01",profile("01"));m.start("01");m.tick();check("RUNNING".equals(first(m).get("state")),"not running: "+first(m));
                workers.get("01").request(Map.of("cmd","simulate","loginError","DISCONNECTED","loginMessage","Tài khoản đang được sử dụng"));
                m.tick();var row=first(m);
                check("DISCONNECTED".equals(row.get("error"))&&"Tài khoản đang được sử dụng".equals(row.get("loginMessage")),"masked login error: "+row);
                m.stop("01");
            }
        });
        test("a rejected login is retried after at least 30 s, not stopped",()->{
            AtomicLong clock=new AtomicLong(1_000_000);AtomicInteger spawns=new AtomicInteger();
            try(var m=new SlotManager(Files.createTempDirectory("nso-rejected"),id->new Stub(spawns) {
                public void start(){
                    spawns.incrementAndGet();throw new IllegalStateException("LOGIN_REJECTED");
                }
            },new Secrets.Memory(),true,clock::get)) {
                m.save("01",profile("01"));m.start("01");m.tick();var row=first(m);
                check("RECONNECTING".equals(row.get("state"))&&"LOGIN_REJECTED".equals(row.get("error"))&&Boolean.TRUE.equals(row.get("desired")),"rejected login was terminal: "+row);
                clock.addAndGet(29_000);m.tick();check(spawns.get()==1,"retried before 30 s");
                clock.addAndGet(1_000);m.tick();check(spawns.get()==2,"not retried after 30 s");
            }
        });
        System.out.println("TOTAL pass="+pass+" fail="+fail);
        System.exit(fail==0?0:1);
    }
    interface Condition {boolean get()throws Exception;}
    static void await(Condition condition,String message)throws Exception{long until=System.nanoTime()+3_000_000_000L;while(!condition.get()){if(System.nanoTime()>until)throw new AssertionError(message);Thread.sleep(10);}}
    static int number(Map<String,Object> map,String key){return ((Number)map.get(key)).intValue();}
    static class SnapshotWorker implements Worker {
        final java.util.function.Supplier<Map<String,Object>> snapshot;
        final List<Map<String,Object>> commands=new ArrayList<>();boolean alive;
        SnapshotWorker(java.util.function.Supplier<Map<String,Object>> snapshot){this.snapshot=snapshot;}
        public void start(){alive=true;}
        public boolean alive(){return alive;}
        public Map<String,Object> request(Map<String,Object> c){commands.add(c);return Map.of("ok",true,"result","snapshot".equals(c.get("cmd"))?snapshot.get():Map.of("buffActive",c.getOrDefault("buffActive",false)));}
        public void close(){alive=false;}
    }
    static class Stub implements Worker {
        final AtomicInteger starts;
        Stub(AtomicInteger a){
            starts=a;
        }
        public void start(){
            starts.incrementAndGet();
            throw new IllegalStateException("WORKER_EXITED");
        }
        public boolean alive(){
            return false;
        }
        public Map<String,Object> request(Map<String,Object> c){
            throw new AssertionError();
        }
        public void close(){
        }
    }
    static void socks()throws Exception {
        try(var server=new java.net.ServerSocket(0,1,InetAddress.getLoopbackAddress())){
            AtomicReference<Throwable> error=new AtomicReference<>();
            Thread proxy=new Thread(()->{
                try(var socket=server.accept()){
                    var in=new java.io.DataInputStream(socket.getInputStream());var out=socket.getOutputStream();check(Arrays.equals(in.readNBytes(3),new byte[]{
                        5,1,2
                    }),"auth greeting");out.write(new byte[]{
                        5,2
                    });check(in.readByte()==1,"auth version");String user=new String(in.readNBytes(in.readUnsignedByte()));String pass=new String(in.readNBytes(in.readUnsignedByte()));check(user.equals("test")&&pass.equals("sent-over-stdin-only"),"proxy credentials");out.write(new byte[]{
                        1,0
                    });check(Arrays.equals(in.readNBytes(4),new byte[]{
                        5,1,0,3
                    }),"ATYP must DOMAIN");String host=new String(in.readNBytes(in.readUnsignedByte()));check(host.equals("never-resolve-this.invalid"),"target resolved locally");check(in.readUnsignedShort()==14444,"port");out.write(new byte[]{
                        5,0,0,1,127,0,0,1,0,1
                    });out.flush();out.write(in.readUnsignedByte());out.flush();
                }catch(Throwable t){
                    error.set(t);
                }
            });
            proxy.start();
            char[] password="sent-over-stdin-only".toCharArray();
            try(var s=Socks5.connect("127.0.0.1",server.getLocalPort(),"test",password,"never-resolve-this.invalid",14444,3000)){
                s.getOutputStream().write(42);
                check(s.getInputStream().read()==42,"tunnel data");
            }
            check(password[0]==0,"password lifetime");
            proxy.join(4000);
            if(error.get()!=null)throw new AssertionError(error.get());
        }
    }
}
