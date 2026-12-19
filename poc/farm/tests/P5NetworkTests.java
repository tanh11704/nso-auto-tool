package nso.farm;

import java.io.*;
import java.net.*;
import java.nio.channels.*;
import java.nio.file.*;
import java.time.*;
import java.util.*;
import java.util.concurrent.atomic.*;
import javax.microedition.io.*;
import nso.poc.worker.NetAudit;
import nso.poc.common.Json;

/** Only numeric loopback fake servers are used; never the approved production endpoint. */
public final class P5NetworkTests {
    static int pass;static void check(boolean v,String why){if(!v)throw new AssertionError(why);}static void ok(String s){pass++;System.out.println("PASS "+s);}
    interface Test{void run()throws Exception;}
    static void denied(Test t)throws Exception {try{t.run();throw new AssertionError("operation was not denied");}catch(IOException|IllegalStateException|IllegalArgumentException expected){}}
    /** OS network-deny wrapper of the host (sandbox-exec profile on macOS, network namespace on Linux). */
    static List<String> sandboxed(Path macProfile,String... argv){List<String> cmd=new ArrayList<>(nso.poc.common.Platform.networkDenyPrefix(macProfile));cmd.addAll(Arrays.asList(argv));return cmd;}
    /** The relay dropped the connection: EOF (macOS) or ECONNRESET (Linux AF_UNIX closed with unread input). */
    static boolean closedByPeer(SocketChannel client)throws IOException{
        try{return ChannelStreams.input(client).read()==-1;}catch(SocketException reset){return "Connection reset".equals(reset.getMessage());}
    }
    static Map<String,Object> profile(){var p=Profiles.defaults("01");Data.section(p,"account").put("username","fixture");Data.section(p,"account").put("server","Bisento");return p;}
    public static void main(String[] args)throws Exception {
        if(args.length>0&&args[0].equals("child")){child(Path.of(args[1]),Integer.parseInt(args[2]),Path.of(args[3]));return;}
        if(args.length>0&&args[0].equals("proxy-child")){proxyChild(Path.of(args[1]),Path.of(args[2]));return;}
        var p=profile();var endpoint=Map.<String,Object>of("name","Bisento","host","27.0.12.11","port",14444,"index",0);
        var prepared=P5Policy.prepare("01",p,endpoint);denied(prepared::requireApproved);ok("prepared policy cannot enable network without approval");
        var approved=prepared.approveNow();approved.checkProfile(p);var changed=Data.copy(p);Data.section(changed,"account").put("username","different");approved.checkProfile(changed);
        var buffer=Data.copy(changed);buffer.put("role","BUFFER");Data.section(buffer,"buff").put("targetName","fixtureTarget");approved.checkProfile(buffer);
        check(!approved.profileApprovalRequired(),"profile approval still required");
        check(P5Policy.hash(p).equals(approved.data().get("profileSha256")),"profile audit hash was overwritten");
        var wrongServer=Data.copy(p);Data.section(wrongServer,"account").put("server","Bokken");denied(()->approved.checkProfile(wrongServer));
        var proxy=Data.copy(p);Data.section(proxy,"network").put("group","proxy-fixture");denied(()->approved.checkProfile(proxy));
        var leader=Data.copy(p);Data.section(leader,"party").put("leaderSlot","02");denied(()->approved.checkProfile(leader));
        ok("account/role edits reuse the window; other server, proxy and extra slot remain denied");
        var pair=prepared.withSlots(List.of("01","02")).approveNow();var peerProfile=profile();peerProfile.put("slot","02");Data.section(peerProfile,"account").put("passwordRef","keychain:nso/slot-02");
        pair.checkProfile(peerProfile);var pairBuffer=Data.copy(buffer);Data.section(pairBuffer,"buff").put("targetSlots",List.of("02"));pair.checkProfile(pairBuffer);
        denied(()->approved.checkProfile(pairBuffer));
        var thirdTarget=Data.copy(pairBuffer);Data.section(thirdTarget,"buff").put("targetSlots",List.of("02","03"));denied(()->pair.checkProfile(thirdTarget));
        peerProfile.put("slot","03");denied(()->pair.checkProfile(peerProfile));denied(()->approved.withSlots(List.of("01","02")));
        denied(()->prepared.withSlots(List.of("01","02","03")));denied(()->prepared.withSlots(List.of("02")));
        check(pair.deadline().isBefore(java.time.Instant.now().plusSeconds(3601)),"paired policy extended window");
        ok("explicit two-slot scope shares one endpoint/window, refuses third slot and cannot broaden an approved scope");
        for(String ip:List.of("127.1","127.0.0.01","localhost","127.0.0.1\"))","256.0.0.1"))try{P5Policy.ipv4(ip);throw new AssertionError("invalid IP accepted");}catch(IllegalArgumentException expected){}
        ok("sandbox address is a validated literal IPv4, no DNS or injected policy text");
        Data.privateDir(nso.poc.common.Platform.runtimeRoot());Path root=Files.createTempDirectory(nso.poc.common.Platform.runtimeRoot(),"p5-local-");
        var legacy=approved.data();legacy.remove("profileApprovalRequired");Path legacyFile=root.resolve("legacy-policy.json");Data.save(legacyFile,Json.write(legacy));
        P5Policy.read(legacyFile).checkProfile(p);denied(()->P5Policy.read(legacyFile).checkProfile(changed));
        for(var mutation:Map.<String,Object>of("slot","02","port",14445,"serverIndex",1,"gameSha256","0".repeat(64),"server","Bokken").entrySet()) {
            var data=approved.data();data.put(mutation.getKey(),mutation.getValue());Path file=root.resolve("wrong-policy.json");Data.save(file,Json.write(data));
            denied(()->P5Policy.read(file).checkProfile(p));
        }
        var expired=approved.data();expired.put("approvedAt",Instant.now().minusSeconds(7200).toString());expired.put("expiresAt",Instant.now().minusSeconds(3601).toString());
        Path expiredFile=root.resolve("expired.json");Data.save(expiredFile,Json.write(expired));denied(()->P5Policy.read(expiredFile).requireApproved());
        ok("wrong slot, endpoint, server index, game hash and expired window fail closed");
        var hour=prepared.data();hour.put("maxSeconds",3900);hour.put("testDurationSeconds",3600);hour.put("setupGraceSeconds",300);Path hourFile=root.resolve("hour.json");Data.save(hourFile,Json.write(hour));P5Policy.read(hourFile).approveNow().requireApproved();
        hour.put("setupGraceSeconds",301);Data.save(hourFile,Json.write(hour));denied(()->P5Policy.read(hourFile));
        hour.remove("setupGraceSeconds");Data.save(hourFile,Json.write(hour));denied(()->P5Policy.read(hourFile));
        ok("one-hour run permits at most five minutes setup; missing or excessive grace is rejected");
        try(ServerSocket allowed=new ServerSocket(0,16,InetAddress.getByAddress(new byte[]{127,0,0,1}));
            ServerSocket forbidden=new ServerSocket(0,1,InetAddress.getByAddress(new byte[]{127,0,0,1}))) {
            AtomicInteger accepted=new AtomicInteger();List<Thread> peers=Collections.synchronizedList(new ArrayList<>());
            Thread accept=new Thread(()->{while(!allowed.isClosed())try{Socket s=allowed.accept();accepted.incrementAndGet();Thread peer=new Thread(()->{try(s){int b;while((b=s.getInputStream().read())>=0){s.getOutputStream().write(b);s.getOutputStream().flush();}}catch(IOException ignored){}});peer.setDaemon(true);peers.add(peer);peer.start();}catch(IOException stopped){break;}});accept.setDaemon(true);accept.start();
            var local=P5Policy.prepare("01",p,Map.of("name","Bisento","host","127.0.0.1","port",allowed.getLocalPort(),"index",0)).approveNow();
            Path policy=root.resolve("policy.json"),sandbox=root.resolve("network.sb");local.save(policy);Data.save(sandbox,local.osSandbox());
            try(var relay=new GameEgressRelay(local,root.resolve("egress.sock"))) {
            relay.start();
            String cp=System.getProperty("java.class.path");
            Process child=new ProcessBuilder(sandboxed(sandbox,Path.of(System.getProperty("java.home"),"bin/java").toString(),"-cp",cp,P5NetworkTests.class.getName(),"child",policy.toString(),Integer.toString(forbidden.getLocalPort()),relay.socket().toString())).redirectErrorStream(true).redirectOutput(root.resolve("child.log").toFile()).start();
            if(!child.waitFor(15,java.util.concurrent.TimeUnit.SECONDS)){child.destroyForcibly();throw new AssertionError("child timeout");}
            String output=Files.readString(root.resolve("child.log"));System.out.print(output);check(child.exitValue()==0,"sandbox child failed");
            check(accepted.get()>=2,"fake server did not receive allowed connections");forbidden.setSoTimeout(300);
            try(Socket unexpected=forbidden.accept()){throw new AssertionError("disallowed endpoint received a connection");}catch(SocketTimeoutException expected){}
            ok("forbidden local server received zero connections");
            }
            int before=accepted.get();
            Path workerDir=root.resolve("worker");
            try(var worker=new ProcessWorker(workerDir,false,true,policy)) {
                worker.start();
                var snapshot=Data.map(ProcessWorker.result(worker.request(Map.of("cmd","snapshot"))));
                check(Boolean.FALSE.equals(snapshot.get("inGame")),"worker must stay out of game");
                check(Files.exists(workerDir.resolve("egress.sock")),"worker relay missing");
                var net=Data.object(nso.poc.common.ControlClient.call(workerDir.resolve("control.sock"),"net",6000));
                check(((List<?>)net.get("gcf_unhooked_schemes")).isEmpty(),"GCF hooks not retained after boot");
            }
            check(!Files.exists(workerDir.resolve("egress.sock")),"worker relay not removed");
            check(accepted.get()==before,"worker connected without login command");
            ok("real guarded worker boots with P5 relay/hooks, stays offline and cleans up on stop");
            var shortData=local.data();shortData.put("maxSeconds",1);shortData.put("approved",false);shortData.remove("approvedAt");shortData.put("expiresAt","");
            Path shortFile=root.resolve("relay-short.json");Data.save(shortFile,Json.write(shortData));
            Path shortSocket=root.resolve("short-egress.sock");
            try(var relay=new GameEgressRelay(P5Policy.read(shortFile).approveNow(),shortSocket)) {
                relay.start();
                try(SocketChannel client=SocketChannel.open(StandardProtocolFamily.UNIX)) {
                    client.connect(UnixDomainSocketAddress.of(shortSocket));
                    long start=System.nanoTime();check(closedByPeer(client),"relay did not close established connection");
                    check(System.nanoTime()-start<4_000_000_000L,"relay expiry exceeded bound");
                    check(!Files.exists(shortSocket),"expired relay socket remains");
                }
            }
            ok("relay independently expires existing TCP/UDS sessions and removes its listener");
            check(P5Policy.read(policy).data().equals(local.data()),"policy was mutated");
            ok("worker and relay do not renew the approved window");
        }
        proxy(root,p);
        System.out.println("TOTAL parent pass="+pass+" fail=0");
    }
    /** Loopback SOCKS5 server: username/password auth, CONNECT ATYP DOMAIN only, maps the fixture name to the echo port. */
    static final class FakeSocks implements AutoCloseable {
        final ServerSocket server;final List<String> requested=Collections.synchronizedList(new ArrayList<>());final AtomicInteger tunnels=new AtomicInteger();
        final String password;final int echoPort;final String fixtureHost;
        FakeSocks(String password,String fixtureHost,int echoPort)throws IOException {
            this.password=password;this.fixtureHost=fixtureHost;this.echoPort=echoPort;
            server=new ServerSocket(0,8,InetAddress.getByAddress(new byte[]{127,0,0,1}));
            Thread t=new Thread(()->{while(!server.isClosed())try{Socket s=server.accept();Thread c=new Thread(()->serve(s));c.setDaemon(true);c.start();}catch(IOException stopped){return;}});t.setDaemon(true);t.start();
        }
        int port(){return server.getLocalPort();}
        void serve(Socket client) {
            try(client) {
                var in=new DataInputStream(client.getInputStream());var out=client.getOutputStream();
                if(in.readUnsignedByte()!=5)return;int n=in.readUnsignedByte();byte[] methods=in.readNBytes(n);
                boolean offered=false;for(byte m:methods)offered|=m==2;if(!offered){out.write(new byte[]{5,(byte)0xFF});return;}
                out.write(new byte[]{5,2});in.readUnsignedByte();String user=new String(in.readNBytes(in.readUnsignedByte())),pass=new String(in.readNBytes(in.readUnsignedByte()));
                if(!user.equals("fixture-user")||!pass.equals(password)){out.write(new byte[]{1,1});return;}
                out.write(new byte[]{1,0});
                byte[] head=in.readNBytes(4);if(head[0]!=5||head[1]!=1||head[3]!=3){out.write(new byte[]{5,8,0,1,0,0,0,0,0,0});return;}
                String host=new String(in.readNBytes(in.readUnsignedByte()));int port=in.readUnsignedShort();requested.add(host+":"+port);
                if(!host.equals(fixtureHost)){out.write(new byte[]{5,4,0,1,0,0,0,0,0,0});return;}
                try(Socket upstream=new Socket(InetAddress.getByAddress(new byte[]{127,0,0,1}),echoPort)) {
                    tunnels.incrementAndGet();out.write(new byte[]{5,0,0,1,127,0,0,1,0,0});out.flush();
                    Thread back=new Thread(()->{try{upstream.getInputStream().transferTo(out);}catch(IOException ignored){}});back.setDaemon(true);back.start();
                    in.transferTo(upstream.getOutputStream());
                }
            }catch(IOException ignored){}
        }
        public void close()throws IOException{server.close();}
    }
    static void proxy(Path root,Map<String,Object> base)throws Exception {
        String fixtureHost="game.fixture.invalid";
        var secrets=new Secrets.Memory();secrets.put("proxy-fixture","proxy-pass".toCharArray());
        var profile=Data.copy(base);Data.section(profile,"network").put("group","proxy-fixture");
        try(ServerSocket echo=new ServerSocket(0,16,InetAddress.getByAddress(new byte[]{127,0,0,1}))) {
            AtomicInteger accepted=new AtomicInteger();
            Thread accept=new Thread(()->{while(!echo.isClosed())try{Socket s=echo.accept();accepted.incrementAndGet();Thread peer=new Thread(()->{try(s){int b;while((b=s.getInputStream().read())>=0){s.getOutputStream().write(b);s.getOutputStream().flush();}}catch(IOException ignored){}});peer.setDaemon(true);peer.start();}catch(IOException stopped){break;}});accept.setDaemon(true);accept.start();
            var server=Map.<String,Object>of("name","Bisento","host",fixtureHost,"port",echo.getLocalPort(),"index",0);
            FakeSocks socks=new FakeSocks("proxy-pass",fixtureHost,echo.getLocalPort());
            var policy=P5Policy.liveProxy("01",profile,server,"proxy-fixture",Map.of("port",socks.port(),"username","fixture-user"),"127.0.0.1");
            check(!policy.data().containsKey("ip")&&!Json.write(policy.data()).contains("proxy-pass"),"proxy policy holds direct IP or password");
            Path file=root.resolve("proxy-policy.json"),sandbox=root.resolve("proxy-network.sb");policy.save(file);Data.save(sandbox,policy.osSandbox());
            try(var relay=new GameEgressRelay(P5Policy.read(file),root.resolve("proxy-egress.sock"),secrets)) {
                relay.start();
                String cp=System.getProperty("java.class.path");
                Process child=new ProcessBuilder(sandboxed(sandbox,Path.of(System.getProperty("java.home"),"bin/java").toString(),"-cp",cp,P5NetworkTests.class.getName(),"proxy-child",file.toString(),relay.socket().toString())).redirectErrorStream(true).redirectOutput(root.resolve("proxy-child.log").toFile()).start();
                if(!child.waitFor(15,java.util.concurrent.TimeUnit.SECONDS)){child.destroyForcibly();throw new AssertionError("proxy child timeout");}
                System.out.print(Files.readString(root.resolve("proxy-child.log")));check(child.exitValue()==0,"sandboxed proxy child failed");
                check(socks.tunnels.get()>=1&&accepted.get()==socks.tunnels.get(),"game server saw a connection not tunnelled by the proxy: accepted="+accepted.get()+" tunnels="+socks.tunnels.get());
                check(socks.requested.stream().allMatch(r->r.equals(fixtureHost+":"+echo.getLocalPort())),"proxy got a resolved/other target "+socks.requested);
                check(relay.failure()==null,"healthy relay latched a failure");
                ok("sandboxed GCF reaches the game only via SOCKS5; target is sent as a name and resolved on the proxy side");
                int before=accepted.get();socks.close();
                try(SocketChannel client=SocketChannel.open(StandardProtocolFamily.UNIX)) {
                    client.connect(UnixDomainSocketAddress.of(relay.socket()));ChannelStreams.output(client).write(1);
                    check(closedByPeer(client),"relay kept a connection with a dead proxy");
                }
                for(int i=0;i<50&&relay.failure()==null;i++)Thread.sleep(20);
                check("PROXY_DOWN".equals(relay.failure()),"dead proxy not latched as PROXY_DOWN: "+relay.failure());
                check(!Files.exists(relay.socket()),"relay keeps listening after the proxy died");
                denied(()->{try(SocketChannel again=SocketChannel.open(StandardProtocolFamily.UNIX)){again.connect(UnixDomainSocketAddress.of(relay.socket()));}});
                check(accepted.get()==before,"game server received a direct connection after the proxy died");
                ok("dead proxy latches PROXY_DOWN, closes the relay for good and never falls back to a direct connection");
            }
            try(FakeSocks wrong=new FakeSocks("other-pass",fixtureHost,echo.getLocalPort());
                var relay=new GameEgressRelay(P5Policy.liveProxy("01",profile,server,"proxy-fixture",Map.of("port",wrong.port(),"username","fixture-user"),"127.0.0.1"),root.resolve("proxy-auth.sock"),secrets)) {
                relay.start();int before=accepted.get();
                try(SocketChannel client=SocketChannel.open(StandardProtocolFamily.UNIX)) {
                    client.connect(UnixDomainSocketAddress.of(relay.socket()));ChannelStreams.output(client).write(1);check(closedByPeer(client),"relay tunnelled with rejected credentials");
                }
                for(int i=0;i<50&&relay.failure()==null;i++)Thread.sleep(20);
                check("PROXY_AUTH_FAILED".equals(relay.failure())&&accepted.get()==before&&wrong.tunnels.get()==0,"auth failure not latched: "+relay.failure());
                ok("rejected proxy credentials latch PROXY_AUTH_FAILED with zero game connections");
            }
            for(boolean auth:List.of(false,true)){
                int before=accepted.get();
                try(var one=new FakeSocks(auth?"other-pass":"proxy-pass",fixtureHost,echo.getLocalPort());
                    var two=new FakeSocks("proxy-pass",fixtureHost,echo.getLocalPort())){
                    Path dir=root.resolve(auth?"auth":"down");
                    int port=one.port();
                    if(!auth)one.close();
                    secrets.put("slot-01","x".toCharArray());secrets.put("proxy-backup","proxy-pass".toCharArray());
                    var selected=new AtomicReference<P5Policy>();
                    SlotManager.StartPolicy pin=p->{
                        String group=Data.str(Data.section(p,"network"),"group");
                        check(Set.of("proxy-fixture","proxy-backup").contains(group),"direct fallback");
                        var next=P5Policy.liveProxy("01",p,server,group,Map.of("port",group.equals("proxy-fixture")?port:two.port(),"username","fixture-user"),"127.0.0.1");
                        next.save(file);selected.set(P5Policy.read(file));
                    };
                    try(var m=new SlotManager(dir,id->new Worker(){
                        GameEgressRelay relay;
                        public void start()throws Exception{
                            relay=new GameEgressRelay(selected.get(),root.resolve("switch.sock"),secrets);relay.start();
                            try(var client=SocketChannel.open(StandardProtocolFamily.UNIX)){
                                client.connect(UnixDomainSocketAddress.of(relay.socket()));
                                ChannelStreams.output(client).write(7);
                                if("proxy-backup".equals(selected.get().proxy().get("id")))
                                    check(ChannelStreams.input(client).read()==7,"second tunnel");
                                else check(closedByPeer(client),"first proxy should fail");
                            }
                            if("proxy-fixture".equals(selected.get().proxy().get("id")))
                                for(int i=0;i<100&&relay.failure()==null;i++)Thread.sleep(10);
                        }
                        public boolean alive(){return relay!=null;}
                        public String networkFailure(){return relay==null?null:relay.failure();}
                        public Map<String,Object> request(Map<String,Object> cmd){return Map.of("result",Map.of("inGame",false,"loginPhase","CONNECTING"));}
                        public void close()throws Exception{if(relay!=null)relay.close();relay=null;}
                    },secrets,false,System::currentTimeMillis,pin)){
                        for(String group:List.of("proxy-fixture","proxy-backup"))m.proxy(group,Map.of("port",group.equals("proxy-fixture")?port:two.port(),"host","127.0.0.1","username","fixture-user","maxSlots",1));
                        var cfg=Data.copy(profile);Data.section(cfg,"network").put("failover","NEXT_PROXY");
                        m.save("01",cfg);m.start("01");m.tick();m.tick();
                        var row=Data.map(m.statuses().get(0));
                        check(auth?"PROXY_AUTH_FAILED".equals(row.get("error")):"proxy-backup".equals(row.get("effectiveGroup")),"switch: "+row);
                        check(two.tunnels.get()==(auth?0:1)&&accepted.get()-before==two.tunnels.get(),"unexpected direct or missing tunnel");
                        check("proxy-fixture".equals(Data.section(m.profile("01"),"network").get("group")),"overwrote profile");
                        m.stop("01");check("proxy-fixture".equals(Data.map(m.statuses().get(0)).get("effectiveGroup")),"did not reset");
                    }
                }
            }
            ok("NEXT_PROXY switches only on dead relay, never on rejected credentials or to direct");
            var noSecret=new Secrets.Memory();
            try(var relay=new GameEgressRelay(policy,root.resolve("proxy-nosecret.sock"),noSecret)) {
                relay.start();
                try(SocketChannel client=SocketChannel.open(StandardProtocolFamily.UNIX)) {
                    client.connect(UnixDomainSocketAddress.of(relay.socket()));check(closedByPeer(client),"relay connected without a proxy password");
                }
                for(int i=0;i<50&&relay.failure()==null;i++)Thread.sleep(20);
                check("PROXY_CREDENTIALS_REQUIRED".equals(relay.failure()),"missing proxy password not latched: "+relay.failure());
            }
            denied(()->new GameEgressRelay(policy,root.resolve("proxy-null.sock"),null));
            ok("missing proxy password is refused; relay is never built without a credential source");
        }
    }
    static void proxyChild(Path file,Path relaySocket)throws Exception {
        P5Policy policy=P5Policy.read(file);NetAudit.setSink(s->{});NetAudit.enableDirect(policy,relaySocket);NetAudit.installGcf(true);NetAudit.installProxySelector();
        SocketConnection c=(SocketConnection)Connector.open("socket://"+policy.host()+":"+policy.port());
        try {
            c.openOutputStream().write(7);check(c.openInputStream().read()==7,"proxy tunnel data");
            check(c.getAddress().equals(policy.host()),"game sees a resolved address");
        }finally{c.close();}
        ok("child: GCF game URI by host name goes to the relay with no DNS in the worker");
        denied(()->InetAddress.getByName(policy.host()));
        int proxyPort=Data.integer(policy.proxy(),"port",1,65535);
        denied(()->{try(SocketChannel raw=SocketChannel.open()){raw.connect(new InetSocketAddress(InetAddress.getByAddress(new byte[]{127,0,0,1}),proxyPort));}});
        ok("child: OS sandbox denies DNS and direct TCP to the proxy itself");
        System.out.println("TOTAL proxy-child pass="+pass+" fail=0");
    }
    static void child(Path file,int forbiddenPort,Path relaySocket)throws Exception {
        P5Policy policy=P5Policy.read(file);NetAudit.setSink(s->{});NetAudit.enableDirect(policy,relaySocket);NetAudit.installGcf(true);NetAudit.installProxySelector();
        SocketConnection c=(SocketConnection)Connector.open("socket://127.0.0.1:"+policy.port());
        try {
            c.setSocketOption(SocketConnection.KEEPALIVE,1);c.openOutputStream().write(42);check(c.openInputStream().read()==42,"GCF tunnel data");
        }finally{c.close();}
        ok("GCF exact allowlisted URI reaches fake server through private fixed-target relay");
        for(String uri:List.of("socket://127.0.0.1:"+forbiddenPort,"socket://localhost:"+policy.port(),"socket://127.0.0.1:"+policy.port()+"/extra","http://127.0.0.1:"+policy.port(),"datagram://127.0.0.1:"+policy.port()))denied(()->Connector.open(uri));
        ok("GCF denies other port, host alias, path, HTTP and datagram");
        denied(()->{try(SocketChannel channel=SocketChannel.open()){channel.connect(new InetSocketAddress(InetAddress.getByAddress(new byte[]{127,0,0,1}),forbiddenPort));}});
        ok("OS sandbox blocks raw NIO bypass to a listening forbidden port");
        denied(()->{try(SocketChannel raw=SocketChannel.open()){raw.connect(new InetSocketAddress(InetAddress.getByAddress(new byte[]{127,0,0,1}),policy.port()));}});
        ok("OS sandbox denies direct TCP even to approved target; egress requires private relay");
        denied(()->InetAddress.getByName("p5-no-dns-"+System.nanoTime()+".invalid"));
        ok("DNS remains denied while game TCP is allowlisted");
        var data=policy.data();data.put("approved",false);data.put("maxSeconds",1);data.put("expiresAt","");data.remove("approvedAt");Path shortFile=file.resolveSibling("short.json");Data.save(shortFile,Json.write(data));
        try(var connector=new DirectGameConnector(P5Policy.read(shortFile).approveNow(),relaySocket)) {
            SocketConnection shortConnection=(SocketConnection)connector.open("socket://127.0.0.1:"+policy.port());InputStream blocked=shortConnection.openInputStream();long start=System.nanoTime();
            denied(()->blocked.read());check((System.nanoTime()-start)<4_000_000_000L,"deadline did not close established socket");denied(()->connector.open("socket://127.0.0.1:"+policy.port()));
        }
        ok("expiry closes established socket and forbids subsequent connects");
        check(NetAudit.recent().stream().anyMatch(s->s.contains("socket:allowed"))&&NetAudit.recent().stream().anyMatch(s->s.contains("socket:denied-or-failed")),"audit coverage");
        ok("allow/deny attempts remain in redacted network audit");
        System.out.println("TOTAL child pass="+pass+" fail=0");
    }
}
