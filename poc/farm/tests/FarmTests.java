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
            Path root=Files.createTempDirectory("nso-process-test");String prefix="/private/tmp/nso-poc/farmtest-"+UUID.randomUUID().toString().substring(0,6);Map<String,ProcessWorker> workers=new HashMap<>();try(var m=new SlotManager(root,id->{
                var w=new ProcessWorker(Path.of(prefix,id),true);workers.put(id,w);return w;
            },new Secrets.Memory(),true,System::currentTimeMillis)){
                m.save("01",profile("01"));var p=buffer();Data.section(p,"party").put("leaderSlot","01");Data.section(p,"buff").put("target","LEADER");m.save("02",p);m.start("02");m.tick();m.tick();check(m.statuses().size()==2,"slots");check(Data.map(m.statuses().get(1)).get("reason").equals("BUFFING"),"pair not running: "+Json.write(m.statuses()));check(m.frame("01")[0]==(byte)137,"PNG");workers.get("02").request(Map.of("cmd","simulate","watchdogOff",true));m.tick();check(Data.map(m.statuses().get(1)).get("reason").equals("BUFF_WATCHDOG_DISABLED"),"watchdog");workers.get("01").request(Map.of("cmd","simulate","inGame",false));m.tick();check(!Boolean.TRUE.equals(Data.map(Data.map(m.statuses().get(1)).get("snapshot")).get("buffActive"))||Data.map(m.statuses().get(1)).get("reason").equals("BUFF_WATCHDOG_DISABLED"),"buff after disconnect");m.stop("02");check(!workers.get("02").alive(),"orphan worker");rejects(()->m.delete("01"),"LEADER_SLOT_IN_USE");
            }
        });
        test("HTTP auth, origin, loopback host, profile, secrets redaction, SSE, frame",()->{
            Path root=Files.createTempDirectory("nso-http-test");try(var daemon=new FarmDaemon(root,0,true,new Secrets.Memory())){
                daemon.start();String token=Files.readString(root.resolve("token")).trim(),base="http://127.0.0.1:"+daemon.port();HttpClient client=HttpClient.newBuilder().connectTimeout(java.time.Duration.ofSeconds(3)).build();check(client.send(HttpRequest.newBuilder(URI.create(base+"/api/slots")).build(),HttpResponse.BodyHandlers.ofString()).statusCode()==401,"missing auth");var wrong=HttpRequest.newBuilder(URI.create(base+"/api/slots")).header("Authorization","Bearer "+token).header("Origin","https://evil.invalid").build();check(client.send(wrong,HttpResponse.BodyHandlers.ofString()).statusCode()==403,"origin");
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
        test("fake worker crash reconnects and delete purges private state",()->{
            AtomicLong clock=new AtomicLong();Path root=Files.createTempDirectory("nso-kill-test");
            Path work=Path.of("/private/tmp/nso-poc/killtest-"+UUID.randomUUID().toString().substring(0,6));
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
                Data.section(edited,"buff").put("farBuff",true);
                var invalidPut=HttpRequest.newBuilder(URI.create(base+"/api/slots/01/profile")).header("Authorization","Bearer "+token).header("Content-Type","application/json").PUT(HttpRequest.BodyPublishers.ofString(Json.write(edited))).build();
                check(client.send(invalidPut,HttpResponse.BodyHandlers.ofString()).statusCode()==200,"configuration edit blocked");
                var diagnostic=HttpRequest.newBuilder(URI.create(base+"/api/slots/01/prepare-p5")).header("Authorization","Bearer "+token).POST(HttpRequest.BodyPublishers.noBody()).build();
                var invalid=Data.object(client.send(diagnostic,HttpResponse.BodyHandlers.ofString()).body());
                check(Data.bool(invalid,"networkApprovalActive")&&!Data.bool(invalid,"networkEnabled")&&!Data.bool(invalid,"secondaryAccountConfirmationRequired"),"unsupported option incorrectly revoked approval");
                check(((List<?>)invalid.get("blocking")).equals(List.of("UNSUPPORTED_FAR_BUFF")),"unsupported option requested another approval");
                check(Files.readString(policyFile).equals(approvedBytes),"diagnostic changed policy");
                Data.section(edited,"buff").put("farBuff",false);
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
                rejects(()->P5Policy.live("09",proxied,P5Policy.catalogServer("Bokken"),"203.0.113.7"),"PROXY_GCF_NOT_READY");
                rejects(()->P5Policy.catalogServer("NotAServer"),"SERVER_NOT_IN_CATALOG");
                var tampered=p1.data();tampered.put("kind","unlimited");Data.save(root.resolve("bad.json"),Json.write(tampered));
                rejects(()->P5Policy.read(root.resolve("bad.json")),"INVALID_POLICY_KIND");
            }
            try(var manager=new SlotManager(root,id->{throw new AssertionError("spawned");},secrets,false,System::currentTimeMillis,FarmDaemon.liveStartPolicy(dir,secrets,host->{throw new IllegalStateException("SERVER_DNS_FAILED");}))) {
                rejects(()->manager.start("01"),"SERVER_DNS_FAILED");
            }
        });
        System.out.println("TOTAL pass="+pass+" fail="+fail);
        System.exit(fail==0?0:1);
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
