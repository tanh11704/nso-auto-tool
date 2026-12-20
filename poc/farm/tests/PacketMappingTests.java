package nso.farm;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import javax.microedition.io.SocketConnection;
import org.microemu.MIDletBridge;
import org.microemu.app.Headless;
import nso.poc.worker.NetAudit;

/** Real pinned binary, synthetic world, in-memory socket and outgoing packet queue. No login server. */
public final class PacketMappingTests {
    static final PrintStream REPORT=System.out;
    static int pass;
    static void check(boolean b,String message){if(!b)throw new AssertionError(message);}
    static void ok(String s){pass++;REPORT.println("PASS "+s);}
    static LegacyAccess r;
    static Object self,target,queue;
    static Class<?> type(String s)throws Exception{return r.type(s);}
    static Object singleton(String s)throws Exception{return r.invoke(s,"a",type(s),null,new Class<?>[0]);}
    static Object construct(String s)throws Exception{return type(s).getConstructor().newInstance();}
    static void put(String c,String n,Class<?> t,Object o,Object v)throws Exception{r.put(c,n,t,o,v);}
    static void add(Object vector,Object value)throws Exception{vector.getClass().getMethod("addElement",Object.class).invoke(vector,value);}
    static void clear(Object vector)throws Exception{vector.getClass().getMethod("removeAllElements").invoke(vector);}
    static List<Object> packets()throws Exception{return r.list(queue);}
    interface PacketAction {void run()throws Exception;}
    static List<Object> capture(PacketAction action)throws Exception {
        // The real game update thread can enqueue keepalives. Capture one API transaction atomically.
        synchronized(queue){clear(queue);action.run();return packets();}
    }
    static byte[] payload(Object packet)throws Exception{return (byte[])r.invoke("by","a",byte[].class,packet,new Class<?>[0]);}
    static int command(Object packet)throws Exception{return ((Byte)r.get("by","C",byte.class,packet))&255;}
    static boolean npcPacket(List<Object> sent,int option)throws Exception{
        var expected=capture(()->r.invoke("bK","a",void.class,singleton("bK"),new Class<?>[]{byte.class,int.class,int.class,int.class},(byte)0,7,1,option)).get(0);
        int count=0;
        for(Object packet:sent)if(command(packet)==command(expected)){
            if(!Arrays.equals(payload(packet),payload(expected)))return false;
            count++;
        }
        return count==1;
    }
    static Object skill(int id,int kind)throws Exception {
        Object t=construct("bt"),s=construct("bj");
        put("bt","B",byte.class,t,(byte)id);put("bt","ao",int.class,t,kind);put("bt","n",String.class,t,"Fixture skill "+id);
        put("bj","a",type("bt"),s,t);put("bj","O",short.class,s,(short)(1000+id));put("bj","fk",int.class,s,5);
        put("bj","fi",int.class,s,10_000);put("bj","dr",int.class,s,200);put("bj","ds",int.class,s,200);return s;
    }
    static void world()throws Exception {
        self=r.invoke("aM","f",type("aM"),null,new Class<?>[0]);target=construct("aM");
        for(Object ch:List.of(self,target)) {
            put("aM","cz",int.class,ch,100);put("aM","cB",int.class,ch,100);put("aM","cx",int.class,ch,100);put("aM","cy",int.class,ch,100);
            put("aM","ck",int.class,ch,100);put("aM","cl",int.class,ch,100);
            Object job=construct("be");put("be","E",int.class,job,6);put("aM","a",type("be"),ch,job);
        }
        put("aM","s",String.class,self,"fixtureSelf");put("aM","s",String.class,target,"fixtureTarget");put("aM","cq",int.class,self,42);put("aM","cq",int.class,target,43);
        Object visible=construct("cu");add(visible,target);put("bP","R",type("cu"),null,visible);
        Object learned=construct("cu");for(int id:List.of(10,67,72))add(learned,skill(id,2));add(learned,skill(25,4));add(learned,skill(99,1));put("aM","y",type("cu"),self,learned);
        Object party=construct("cu");Object row=type("bg").getConstructor(int.class,byte.class,String.class,boolean.class).newInstance(43,(byte)6,"fixtureTarget",true);add(party,row);put("bP","L",type("cu"),null,party);
        put("cF","W",short.class,null,(short)1);put("cF","Y",byte.class,null,(byte)0);
        put("a","a",type("cq"),null,singleton("bP"));
        Object session=singleton("bD");put("bD","a",SocketConnection.class,session,new MemorySocket());put("bD","c",DataInputStream.class,session,new DataInputStream(new ByteArrayInputStream(new byte[0])));put("bD","e",boolean.class,session,true);
        queue=r.get("bD","G",type("cu"),session);clear(queue);
    }
    public static void main(String[] args)throws Exception {
        try {
            System.setOut(new PrintStream(OutputStream.nullOutputStream()));System.setErr(new PrintStream(OutputStream.nullOutputStream()));
            NetAudit.setSink(s->{});NetAudit.installGcf(false);NetAudit.installProxySelector();
            Path game=Path.of(args[0]);
            try(var jar=new java.util.jar.JarFile(game.toFile())) {
                // "Ẩn thông tin phụ": the real bP has exactly one instance x(LaL;)V; it becomes a bare return, the class still
                // parses (patching again finds the same single method) and a class without it is refused (fail closed).
                byte[] hud=jar.getInputStream(jar.getEntry("bP.class")).readAllBytes(),patched=LegacyGuardAgent.hideHud(hud);
                check(patched.length<hud.length&&LegacyGuardAgent.hideHud(patched).length==patched.length,"hud patch");
                byte[] other=jar.getInputStream(jar.getEntry("bv.class")).readAllBytes();
                try{LegacyGuardAgent.hideHud(other);throw new AssertionError("patched a class without the HUD method");}catch(java.io.IOException expected){check("HUD_MAPPING_MISMATCH".equals(expected.getMessage()),"hud mismatch "+expected.getMessage());}
                // The patched class still defines and links in the JVM (the verifier accepts the new body).
                var loader=new ClassLoader(new java.net.URLClassLoader(new java.net.URL[]{game.toUri().toURL()},null)){
                    @Override protected Class<?> loadClass(String name,boolean resolve)throws ClassNotFoundException{
                        if(name.equals("bP")){synchronized(getClassLoadingLock(name)){Class<?> c=findLoadedClass(name);if(c==null)c=defineClass(name,patched,0,patched.length);return c;}}
                        return super.loadClass(name,resolve);}};
                Class<?> bp=Class.forName("bP",false,loader);
                check(bp.getDeclaredMethod("x",Class.forName("aL",false,loader)).getReturnType()==void.class,"patched bP");
                java.lang.invoke.MethodHandles.privateLookupIn(bp,java.lang.invoke.MethodHandles.lookup()).ensureInitialized(bp);
            }catch(ExceptionInInitializerError|NoClassDefFoundError initOnly){/* static init needs the running MIDlet; verification already passed */}
            ok("hide HUD: bP.x(aL) patched to a bare return, verified by the JVM; a mismatching class is refused");
            Headless.main(new String[]{"--rms","memory",game.toString()});
            long deadline=System.currentTimeMillis()+15000;
            while(MIDletBridge.getCurrentMIDlet()==null&&System.currentTimeMillis()<deadline)Thread.sleep(10);
            var midlet=MIDletBridge.getCurrentMIDlet();check(midlet!=null,"MIDlet startup");
            deadline=System.currentTimeMillis()+15000;
            while(System.currentTimeMillis()<deadline&&(MIDletBridge.getMIDletAccess()==null||MIDletBridge.getMIDletAccess().getDisplayAccess()==null||MIDletBridge.getMIDletAccess().getDisplayAccess().getCurrent()==null))Thread.sleep(10);
            check(MIDletBridge.getMIDletAccess()!=null&&MIDletBridge.getMIDletAccess().getDisplayAccess().getCurrent()!=null,"display startup");
            r=new LegacyAccess(midlet.getClass().getClassLoader());type("bv");LegacyGuardAgent.require();
            // Let the splash screen finish resetting the connection before installing the mock world.
            deadline=System.currentTimeMillis()+15000;
            while(!type("bW").isInstance(r.get("a","a",type("cq"),null))&&System.currentTimeMillis()<deadline)Thread.sleep(50);
            check(type("bW").isInstance(r.get("a","a",type("cq"),null)),"login screen startup");
            // Only in this isolated test JVM: a.run() loops on a.k:Z and returns at bytecode 577.
            // Wait for the last update before installing coordinates on a map without real terrain.
            Thread loop=Thread.getAllStackTraces().entrySet().stream()
                .filter(e->Arrays.stream(e.getValue()).anyMatch(frame->frame.getClassName().equals("a")&&frame.getMethodName().equals("run")))
                .map(Map.Entry::getKey).findFirst().orElseThrow(()->new AssertionError("no client update loop"));
            put("a","k",boolean.class,null,false);
            loop.join(5000);check(!loop.isAlive(),"client update loop did not finish");
            int attempts=NetAudit.attempts();Object fetched=r.invoke("bv","s",String.class,null,new Class<?>[0]);check(fetched==null&&NetAudit.attempts()==attempts,"fetch was not blocked before I/O");ok("bv.s patched in memory before HTTP/DNS, original JAR unchanged");
            var port=new LegacyGamePort(r);port.preflight();ok("login/select/buff/revive/activate descriptors resolve against real PC classes");
            var p=Profiles.defaults("02");p.put("role","BUFFER");Data.section(p,"account").put("username","fixture");Data.section(p,"buff").put("targetName","fixtureTarget");
            var bridge=new LegacyBridge(game,midlet.getClass().getClassLoader(),true);var stoneProfile=Profiles.defaults("01");
            bridge.configure(stoneProfile);
            check(Boolean.FALSE.equals(bridge.configuration().get("aM.bS")),"merge off by default");
            var lootCfg=Data.section(stoneProfile,"loot");lootCfg.put("mergeStones",true);lootCfg.put("mergeTo",6);
            bridge.configure(stoneProfile);
            var stateMerge=bridge.configuration();
            check(Boolean.TRUE.equals(stateMerge.get("aM.bS"))&&Integer.valueOf(6).equals(stateMerge.get("aM.eE"))&&Boolean.FALSE.equals(stateMerge.get("aM.bQ")),"merge independent of pickup");
            lootCfg.put("mergeMinYen",50000);bridge.configure(stoneProfile);
            check(Boolean.FALSE.equals(bridge.configuration().get("aM.bS")),"reserve waits for live yen before enabling");
            bridge.configure(p);world();
            check(Boolean.FALSE.equals(bridge.configuration().get("aM.bS")),"buffer merge disabled");ok("stone merge PC readback independent of pickup");
            List<?> catalog=(List<?>)Data.parse(new String(PacketMappingTests.class.getResourceAsStream("/farm/servers.json").readAllBytes()));
            port.configureServer(Data.map(catalog.get(0)));
            var skills=port.skillSnapshot();check(skills.stream().anyMatch(s->s.get("id").equals(67))&&skills.stream().anyMatch(s->s.get("id").equals(72))&&skills.size()==4,"learned support filter");ok("real learned skill model includes 67/72 and revive, excludes attack");
            {
                Object templates=java.lang.reflect.Array.newInstance(type("bp"),3);
                for(int i=0;i<3;i++){Object t=construct("bp");put("bp","a",byte.class,t,(byte)i);put("bp","n",byte.class,t,(byte)(i==2?2:0));java.lang.reflect.Array.set(templates,i,t);}
                put("an","a",templates.getClass(),null,templates);
                int now=(int)(System.currentTimeMillis()/1000L);
                var ctor=type("an").getConstructor(byte.class,int.class,int.class,short.class);
                Object effects=construct("cu");add(effects,ctor.newInstance((byte)2,now-20,90_000,(short)7));put("aM","A",type("cu"),self,effects);
                var read=port.effects(self);check(read.size()==1,"effect count "+read);var e=Data.map(read.get(0));
                check(e.get("template").equals(2)&&e.get("type").equals(2)&&e.get("length").equals(90)&&e.get("param").equals(7),"effect fields "+e);
                int left=(Integer)e.get("remaining");check(left>=68&&left<=70,"remaining computed like the client: "+left);
                put("aM","A",type("cu"),self,construct("cu"));check(port.effects(self).isEmpty(),"empty effect list");
                var ownPort=new LegacyGamePort(r);
                var own=Data.copy(p);var settings=Data.section(own,"buff");
                settings.put("targetName","notVisible");settings.put("selfBuff",true);settings.put("selfSkills",List.of(67));
                ownPort.activate(own,true);ownPort.buffEffects(Map.of("67",2));
                put("aM","A",type("cu"),self,effects);
                long when=System.currentTimeMillis();
                check(capture(()->ownPort.tickBuff(own,when)).isEmpty(),"covered self skill recast");
                put("aM","A",type("cu"),self,construct("cu"));
                var selfPackets=capture(()->ownPort.tickBuff(own,when+100));
                var referenceSelf=capture(()->r.invoke("bK","dp",void.class,singleton("bK"),new Class<?>[0]));
                check(selfPackets.size()==2&&command(selfPackets.get(1))==command(referenceSelf.get(0))&&Arrays.equals(payload(selfPackets.get(1)),payload(referenceSelf.get(0))),"self dp packet");
                check(capture(()->ownPort.tickBuff(own,when+500)).isEmpty(),"shared interval");
                settings.put("targetName","fixtureTarget");
                check("BUFFING".equals(ownPort.tickBuff(own,when+12000).get("reason")),"target should precede self");
                ownPort.deactivate();world();
                ok("Plan D: self dp, server effect suppression, shared interval and target priority");
                ok("real an/bp model: own effect template, length (ms/1000 in the client constructor) and remaining time read back");
            }
            char[] password="packet-fixture-canary".toCharArray();List<Object> loginPackets=capture(()->port.login("fixture",password));check(password[0]==0,"credential buffer");
            check(loginPackets.size()==2,"login packet count: "+loginPackets.size());
            byte[] bytes=payload(loginPackets.get(1));var loginData=new DataInputStream(new ByteArrayInputStream(bytes));loginData.readByte();
            check(loginData.readUTF().equals("fixture")&&loginData.readUTF().equals("packet-fixture-canary")&&loginData.readUTF().equals("2.5.1"),"login payload");
            check(((String)r.get("bW","o",String.class,null)).isEmpty(),"password retained in bW");check(Arrays.stream(Optional.ofNullable(javax.microedition.rms.RecordStore.listRecordStores()).orElse(new String[0])).noneMatch(s->s.equals("vjpass")),"password RMS store");ok("actual bK login packets encode credentials/version, no bW password or RMS pass");
            Object selectScreen=singleton("bV");put("bV","bh",String[].class,selectScreen,new String[]{"fixtureSelf","fixtureTarget"});var selectionPackets=capture(()->port.selectCharacter(0));
            byte[] character=payload(selectionPackets.get(0));var charData=new DataInputStream(new ByteArrayInputStream(character));charData.readByte();check(charData.readUTF().equals("fixtureSelf"),"J(String) selection");ok("actual character selection uses J(String) with exact character name");
            // A BUFFER activation must clear a preexisting grinder mode.
            put("B","c",type("c"),null,construct("w"));var ack=bridge.activate(p,true);check(Boolean.TRUE.equals(ack.get("buffActive"))&&r.get("B","c",type("c"),null)==null,"buff/grind exclusion");
            clear(queue);long now=System.currentTimeMillis();List<Integer> sent=new ArrayList<>();
            for(int n=0;n<3;n++){bridge.tick(); // exercise the public tick path once; subsequent deterministic ticks use the same port below
                break;}
            // Use a fresh scheduler port to control time while preserving real learned cooldowns.
            for(Object s:r.list(r.get("aM","y",type("cu"),self)))put("bj","aH",long.class,s,0L);
            port.activate(p,true);
            List<Object> buffPackets=capture(()->{for(int n=0;n<3;n++){var cast=port.tickBuff(p,now+n*1000);check(cast.containsKey("sentSkillId"),"no cast: "+cast);sent.add(((Number)cast.get("sentSkillId")).intValue());}});
            check(sent.equals(List.of(10,67,72)),"ALL_BUFF sequence: "+sent);check(buffPackets.size()==6,"buff packet pairs");
            for(int n=0;n<3;n++){check(command(buffPackets.get(n*2))==41&&command(buffPackets.get(n*2+1))==74,"select/use buff commands");check(new DataInputStream(new ByteArrayInputStream(payload(buffPackets.get(n*2)))).readUnsignedShort()==sent.get(n),"selected skill ID");}
            ok("BUFFER clears legacy grinding; ALL_BUFF emits real select41/use74 for 10/67/72");
            put("aM","cz",int.class,target,0);var revivePackets=capture(()->{var revive=port.tickBuff(p,now+3000);check(revive.get("sentSkillId").equals(25),"revive skill selection");});byte[] reviveData=payload(revivePackets.get(1));check(new DataInputStream(new ByteArrayInputStream(reviveData,reviveData.length-4,4)).readInt()==43,"revive target ID");ok("revive emits real legacy target packet for dead party member");
            var telemetry=port.telemetry(p);check(((Number)telemetry.get("buffCastsSent")).longValue()==3&&((Number)telemetry.get("reviveCastsSent")).longValue()==1,"cast telemetry counts");
            check(((Number)telemetry.get("lastCastSkillId")).intValue()==25&&telemetry.containsKey("partyMembers")&&telemetry.containsKey("buffTarget"),"target/party telemetry");
            ok("party/target and cast telemetry reflect real packet sends without claiming server effects");
            port.deactivate();check(!port.buffActive()&&!port.grindActive()&&r.get("B","c",type("c"),null)==null,"deactivate");ok("deactivate clears all active modes");
            int currentMap=((Number)r.get("cF","W",short.class,null)).intValue(),currentZone=((Number)r.get("cF","Y",byte.class,null)).intValue();
            check("ARRIVED".equals(port.travel(currentMap).get("travel"))&&"ARRIVED".equals(port.changeZone(currentZone).get("travel")),"same destination route");
            check(r.get("B","c",type("c"),null)==null,"buffer travel started grinding");ok("buffer map/zone travel descriptors resolve and same-destination requests never grind");
            check("DISABLED".equals(port.tickFollow(p,now+5000).get("reason")),"follow enabled by default");
            world();Data.section(p,"buff").put("followTarget",true);
            var followPackets=capture(()->{var follow=port.tickFollow(p,now+5001);check("FOLLOW_IN_RANGE".equals(follow.get("reason")),"visible party target not followed in range: "+follow);});
            check(followPackets.isEmpty()&&r.get("B","c",type("c"),null)==null,"in-range follow emitted movement or started grinding");
            Data.section(p,"buff").put("followTarget",false);ok("follow binds visible target/learned range and never moves or grinds when already in range");
            world();
            Object templates=java.lang.reflect.Array.newInstance(type("bf"),14),template=construct("bf");put("bf","fc",int.class,template,13);java.lang.reflect.Array.set(templates,13,template);
            put("cD","a",templates.getClass(),null,templates);
            Object pole=type("cD").getConstructor(int.class,int.class,int.class,int.class,int.class).newInstance(1,0,100,100,13);
            Object npcs=construct("cu");add(npcs,pole);put("bP","V",type("cu"),null,npcs);
            check(port.zonePole()!=null&&port.zonePole().x()==100,"zone pole template13 mapping");
            put("aM","co",int.class,pole,15);check(port.zonePole()==null,"unavailable pole used");put("aM","co",int.class,pole,0);
            ok("station resolves the exact zone NPC13 and rejects unavailable NPC state15 in the real binary");
            Data.section(p,"buff").put("returnAfterBuff",true);Data.section(p,"buff").put("skills",List.of(10,67,72));port.activate(p,true);
            // Isolate the trip from the previous burst and use one logical clock for all ticks.
            for(Object skill:r.list(r.get("aM","y",type("cu"),self)))put("bj","aH",long.class,skill,0L);
            long tripNow=Math.max(now+6000,System.currentTimeMillis());List<Object> tripPackets=capture(()->{
                for(int n=0;n<3;n++){port.tickFollow(p,tripNow+n*1000);check(port.tickBuff(p,tripNow+n*1000).containsKey("sentSkillId"),"station failed to cast selected burst: "+port.buffReason());}
                port.tickFollow(p,tripNow+3000);check(!port.tickBuff(p,tripNow+3000).containsKey("sentSkillId"),"cast after returning");
            });
            check(tripPackets.size()==6&&port.telemetry(p).get("visitPhase").equals("HOME"),"trip did not finish at home");
            check(r.get("B","c",type("c"),null)==null,"trip started grinding");ok("station sends each explicitly selected buff once and waits at home after the burst");
            port.deactivate();world();Data.section(p,"buff").put("skills","ALL_BUFF");
            var shared=Data.object("{\"managed\":true,\"available\":true,\"sourceSlot\":\"01\",\"server\":\"Bokken\",\"name\":\"fixtureTarget\",\"characterId\":999,\"map\":1,\"zone\":0,\"selfX\":100,\"selfY\":100,\"hp\":100}");
            shared.put("observedAt",System.currentTimeMillis());port.coordination(p,shared,Map.of());port.activate(p,true);
            List<Object> identityPackets=capture(()->{port.tickFollow(p,System.currentTimeMillis());check(!port.tickBuff(p,System.currentTimeMillis()).containsKey("sentSkillId"),"cast used wrong shared character identity");});
            check(identityPackets.isEmpty(),"sent packet to wrong character ID");
            shared.put("observedAt",System.currentTimeMillis()-6000);port.coordination(p,shared,Map.of());port.tickFollow(p,System.currentTimeMillis());
            check(!port.tickBuff(p,System.currentTimeMillis()).containsKey("sentSkillId"),"cast stale target");
            var home=Data.section(port.telemetry(p),"homeAnchor");var replacement=new LegacyGamePort(r);replacement.coordination(p,Map.of("managed",true,"available",false),home);replacement.activate(p,true);
            check(Data.section(replacement.telemetry(p),"homeAnchor").equals(home),"reconnect lost original anchor");
            put("B","c",type("c"),null,construct("w"));replacement.tickFollow(p,System.currentTimeMillis());
            check(!replacement.buffActive()&&r.get("B","c",type("c"),null)==null&&replacement.buffReason().equals("BUFF_WATCHDOG_DISABLED"),"station home did not stop unexpected grinding");
            ok("station watchdog disables buff and clears unexpected grinding even while waiting at home");
            replacement.deactivate();port.deactivate();Data.section(p,"buff").put("returnAfterBuff",false);
            ok("shared coordinates cannot bypass visible character identity/freshness; replacement worker restores original home");
            world();
            var multi=Data.copy(p);Data.section(multi,"buff").put("targetSlots",List.of("02","03"));Data.section(multi,"buff").put("targetName","");Data.section(multi,"buff").put("skills",List.of(10));
            Data.section(multi,"buff").put("anchorMode","START_POSITION");
            Object third=construct("aM");put("aM","s",String.class,third,"thirdTarget");put("aM","cq",int.class,third,44);put("aM","cz",int.class,third,100);put("aM","ck",int.class,third,100);put("aM","cl",int.class,third,100);
            add(r.get("bP","R",type("cu"),null),third);
            Object duration=construct("bk"),durationTemplate=construct("bs");put("bs","n",String.class,durationTemplate,"Thời gian tác dụng # giây");put("bk","a",type("bs"),duration,durationTemplate);put("bk","E",int.class,duration,60);
            Object options=java.lang.reflect.Array.newInstance(type("bk"),1);java.lang.reflect.Array.set(options,0,duration);
            for(Object skill:r.list(r.get("aM","y",type("cu"),self)))if(((Number)r.get("bj","O",short.class,skill)).intValue()==1010){put("bj","fi",int.class,skill,2000);put("bj","a",options.getClass(),skill,options);}
            check(((Number)port.skillSnapshot().get(0).get("effectDurationMs")).intValue()==60000,"duration option array descriptor failed");
            long multiNow=System.currentTimeMillis();
            var first=Data.object("{\"managed\":true,\"available\":true,\"sourceSlot\":\"02\",\"server\":\"Bokken\",\"name\":\"fixtureTarget\",\"characterId\":43,\"map\":1,\"zone\":0,\"selfX\":100,\"selfY\":100,\"hp\":100}");first.put("observedAt",multiNow);
            var second=Data.copy(first);second.put("sourceSlot","03");second.put("name","thirdTarget");second.put("characterId",44);
            port.coordination(multi,first,Map.of(),List.of(first,second));port.activate(multi,true);
            var multiPackets=capture(()->{
                port.tickFollow(multi,multiNow);check(port.tickBuff(multi,multiNow).containsKey("sentSkillId"),"first managed target not buffed");
                port.tickFollow(multi,multiNow+1000);check(port.telemetry(multi).get("sharedTargetSlot").equals("03"),"same-zone second target not selected");
                check(!port.tickBuff(multi,multiNow+1000).containsKey("sentSkillId")&&port.telemetry(multi).get("visitPhase").equals("OUTBOUND"),"group did not wait for the real cooldown");
                port.tickFollow(multi,multiNow+2000);check(port.tickBuff(multi,multiNow+2000).containsKey("sentSkillId"),"per-target skill was blocked by first target's trip counter");
                port.tickFollow(multi,multiNow+3000);check(!port.tickBuff(multi,multiNow+3000).containsKey("sentSkillId"),"repeat after burst");
                port.tickFollow(multi,multiNow+4000);check(!port.tickBuff(multi,multiNow+4000).containsKey("sentSkillId"),"departed before estimated expiry");
            });
            check(multiPackets.size()==4&&port.telemetry(multi).get("visitPhase").equals("HOME"),"grouped trip did not finish at home");
            check(r.get("B","c",type("c"),null)==null,"multi-target trip started grinding");
            port.coordination(multi,Map.of("managed",true,"available",false),Map.of(),List.of());
            check(!port.tickBuff(multi,multiNow+5000).containsKey("sentSkillId"),"revoked assignment could still cast");
            var unchecked=Data.copy(second);unchecked.put("sourceSlot","04");
            try{port.coordination(multi,first,Map.of(),List.of(unchecked));throw new AssertionError("unchecked target accepted");}catch(IllegalArgumentException expected){}
            port.deactivate();
            var compatible=Data.copy(multi);Data.section(compatible,"buff").put("targetSlots",List.of("02"));Data.section(compatible,"buff").put("followTarget",true);
            first.put("observedAt",System.currentTimeMillis());port.coordination(compatible,first,Map.of(),List.of(first));port.activate(compatible,true);
            check(port.tickFollow(compatible,System.currentTimeMillis()).get("reason").equals("FOLLOW_IN_RANGE")&&port.telemetry(compatible).get("visitPhase").equals("HOME"),"single-target continuous follow no longer behaves as before");
            port.deactivate();
            ok("two checked same-zone targets share a trip, cast counters are per target, duration is read from real option descriptors, and unchecked slots are refused");
            var grind=Profiles.defaults("01");port.activate(grind,false);
            check(port.grindActive()&&type("w").isInstance(r.get("B","c",type("c"),null)),"grinder mode");port.deactivate();
            ok("GRINDER activation enters real legacy w mode and deactivates cleanly");
            System.setProperty("nso.farm.targetMap","14");
            try {
                port.activate(grind,false);Object task=r.get("B","c",type("c"),null);
                check(((Integer)r.get("c","F",int.class,task))==14,"configured target map not used");
                check(port.grindActive(),"target map activation inactive");port.deactivate();
            }finally{System.clearProperty("nso.farm.targetMap");}
            ok("GRINDER retains explicit map 14 as legacy task destination for travel/reconnect");
            {
                // Food and potions: apply() maps the profile onto the client's own flags; its own code then decides.
                var fed=Profiles.defaults("01");Data.section(fed,"account").put("username","fixture");
                var sup=Data.section(fed,"support");Data.section(sup,"autoFood").put("enabled",true);Data.section(sup,"autoFood").put("foodLevel",30);sup.put("autoBuyFood",true);
                Data.section(sup,"autoHp").put("enabled",false);Data.section(sup,"autoMp").put("enabled",false);
                LegacyBridge.validateActivation(fed);
                var back=Data.section(bridge.apply(fed),"readback");
                check(Boolean.TRUE.equals(back.get("aM.bs"))&&((Number)back.get("aM.dp")).intValue()==30&&Boolean.TRUE.equals(back.get("aM.bO"))
                    &&Boolean.FALSE.equals(back.get("aM.bq"))&&Boolean.FALSE.equals(back.get("aM.br")),"food/potion readback "+back);
                check(Boolean.FALSE.equals(r.invoke("A","w",boolean.class,null,new Class<?>[0]))&&Boolean.FALSE.equals(r.invoke("A","u",boolean.class,null,new Class<?>[0])),"disabled HP/MP still used a potion");
                ok("food on (level 30, auto-buy) and HP/MP off read back from the client's own flags; its potion hooks honour the off flags");
                int nativeShop=((int[])r.get("B","$np_R33OHJ",int[].class,null))[15];
                short current=(short)r.get("cF","W",short.class,null);
                ObservedHooks.buy(nativeShop,3,1);
                check(Boolean.FALSE.equals(r.get("aM","bO",boolean.class,null)),"native food loop remained armed");
                check(Boolean.FALSE.equals(Data.section(bridge.apply(fed),"readback").get("aM.bO")),"same map retried");
                r.put("cF","W",short.class,null,(short)(current+1));
                ((LegacyObservation)ObservedHooks.sink).checkFoodMap();
                check(Boolean.TRUE.equals(r.get("aM","bO",boolean.class,null)),"food never rearmed");
                r.put("cF","W",short.class,null,current);
                ok("native food: one attempt per map visit, even when auto is reapplied");
                var advanced=Data.copy(fed);
                Data.section(advanced,"combat").putAll(Map.of("huntTatl",true,"followParty",true,"usePill",true,"autoHsl",true,"useClone",true,"dodgePk",true,"elite",false));
                Data.section(advanced,"support").putAll(Map.of("changeMapWhenNoBoss",true,"suicideWhenOutOfMp",true));
                LegacyBridge.validateActivation(advanced);
                var mapped=Data.section(bridge.apply(advanced),"readback");
                for(String k:List.of("aM.bG","aM.bI","aM.bK","aM.bW","aM.bN","aM.bM","aM.bJ","aM.bL","aM.bY","B.aw:Z","B.aq:Z"))
                    check(Boolean.TRUE.equals(mapped.get(k)),"missing "+k);
                check(Boolean.FALSE.equals(mapped.get("aM.bH")),"elite filter");
                bridge.apply(fed);
                ok("Plan C profile: mob selection, TATL, party, PK, clone, pills, HSL and MP restore independently");
                // The client's own auto toggles default to ON; a profile with them off must turn them off in the client
                // (live: "Chuyển map hết boss" left on made the hunt rotate zones instead of fighting).
                for(String f:List.of("bK","bW","bN","bM","bJ","bL","bY"))r.put("aM",f,boolean.class,null,true);
                back=Data.section(bridge.apply(fed),"readback");
                for(String f:List.of("bK","bW","bN","bM","bJ","bL","bY"))check(Boolean.FALSE.equals(back.get("aM."+f)),"client toggle aM."+f+" left on: "+back);
                ok("zone rotation, remap, suicide, TATL, dodge PK, party and clone toggles are written off from the profile");
                Data.section(fed,"support").put("remap",true);LegacyBridge.validateActivation(fed);
                back=Data.section(bridge.apply(fed),"readback");
                check(Boolean.TRUE.equals(back.get("aM.bW"))&&Boolean.FALSE.equals(back.get("aM.bL")),"remap readback "+back);
                Data.section(fed,"support").put("remap",false);bridge.apply(fed);
                ok("remap on writes the client's own aM.bW (its grind task handles death only with it), and only that toggle");
                Data.section(fed,"combat").put("attackRange",0);check(((Number)Data.section(bridge.apply(fed),"readback").get("B.aF:I")).intValue()==-1,"range 0 is not unlimited");
                Data.section(fed,"combat").put("attackRange",200);check(((Number)Data.section(bridge.apply(fed),"readback").get("B.aF:I")).intValue()==200,"range 200");
                ok("attack range 0 means no limit (-1, like the client's kts 0); other values are written as is");
                var dishType=type("aW").getConstructor(short.class,byte.class,byte.class,String.class,String.class,byte.class,short.class,short.class,boolean.class);
                Object meal=construct("aT"),dish=dishType.newInstance((short)26,(byte)0,(byte)2,"Sashimi","",(byte)0,(short)0,(short)0,false);put("aW","y",byte.class,dish,(byte)18);put("aW","A",byte.class,dish,(byte)30);put("aT","a",type("aW"),meal,dish);
                Object wrong=construct("aT"),other=dishType.newInstance((short)25,(byte)0,(byte)2,"Katsudon","",(byte)0,(short)0,(short)0,false);put("aW","y",byte.class,other,(byte)18);put("aW","A",byte.class,other,(byte)20);put("aT","a",type("aW"),wrong,other);
                Object bag=java.lang.reflect.Array.newInstance(type("aT"),6);java.lang.reflect.Array.set(bag,1,wrong);java.lang.reflect.Array.set(bag,4,meal);
                Object oldBag=r.get("aM","b",bag.getClass(),self);put("aM","b",bag.getClass(),self,bag);
                var bagSnap=bridge.snapshot();check(((Number)bagSnap.get("bagSize")).intValue()==6&&((Number)bagSnap.get("bagFree")).intValue()==4,"bag count "+bagSnap);
                ok("bag telemetry counts null slots in the real aM.b inventory");
                Object oldEffects=r.get("aM","A",type("cu"),self);put("aM","A",type("cu"),self,construct("cu"));
                put("a","f",int.class,null,0);put("bP","dw",boolean.class,null,false);put("aM","r",boolean.class,self,true);put("aM","co",int.class,self,0);
                try {
                    var reference=capture(()->r.invoke("bK","F",void.class,singleton("bK"),new Class<?>[]{int.class},4));
                    var eaten=capture(()->r.invoke("aM","bN",void.class,self,new Class<?>[0]));
                    int use=command(reference.get(0));
                    var uses=new ArrayList<Integer>();for(Object packet:eaten)if(command(packet)==use)uses.add((int)payload(packet)[0]);
                    check(uses.equals(List.of(4)),"client did not eat the level-30 food at bag slot 4: "+uses);
                    put("aM","bs",boolean.class,null,false);
                    var off=capture(()->r.invoke("aM","bN",void.class,self,new Class<?>[0]));
                    for(Object packet:off)check(command(packet)!=use,"ate with auto food off");
                    int oldMp=(int)r.get("aM","cx",int.class,self),oldLevel=(int)r.get("aM","cw",int.class,self);
                    try{
                        var fan=Profiles.defaults("02");fan.put("role","BUFFER");
                        Data.section(fan,"buff").put("targetName","fixtureTarget");
                        bridge.apply(fan);port.activate(fan,true);
                        int mpKind=((int[])r.get("bP","$np_vy7xTf",int[].class,null))[36];
                        ((Object[])bag)[0]=observedItem(0,200,mpKind,1,1);
                        put("aM","cw",int.class,self,10);
                        for(int value:new int[]{20,19,-1}){
                            put("aM","cx",int.class,self,Math.abs(value));put("aM","br",boolean.class,null,value>=0);
                            put("a","f",int.class,null,0);
                            var frames=capture(()->r.invoke("aM","bN",void.class,self,new Class<?>[0]));
                            int count=0;for(Object pkt:frames)if(command(pkt)==use&&payload(pkt)[0]==0)count++;
                            check(count==(value==19?1:0),"idle MP threshold "+value+" count="+count);
                        }
                        ok("Plan D: idle Fan MP potion below threshold only, disabled stays off");
                    }finally{port.deactivate();put("aM","cx",int.class,self,oldMp);put("aM","cw",int.class,self,oldLevel);bridge.apply(fed);}
                }finally{put("aM","b",bag.getClass(),self,oldBag);put("aM","A",type("cu"),self,oldEffects);}
                ok("client's own update eats exactly the configured food level (type 18) when no food effect is active, and never with auto food off");
            }
            {
                // Support skills (aM.bt): the client's own idle self-buff and in-task support use; grinders only.
                var sk=Profiles.defaults("01");Data.section(sk,"account").put("username","fixture");Data.section(sk,"support").put("useSupportSkill",true);
                check(Boolean.TRUE.equals(Data.section(bridge.apply(sk),"readback").get("aM.bt")),"support skill flag not written");
                var fanSk=Data.copy(p);Data.section(fanSk,"support").put("useSupportSkill",true);
                check(Boolean.FALSE.equals(Data.section(bridge.apply(fanSk),"readback").get("aM.bt")),"a Fan profile enabled the client's own support casting");
                bridge.apply(sk);
                var selfCast=command(capture(()->r.invoke("bK","dp",void.class,singleton("bK"),new Class<?>[0])).get(0));
                Object oldEffects=r.get("aM","A",type("cu"),self);
                Object gear=java.lang.reflect.Array.newInstance(type("aT"),16),oldGear=r.get("aM","d",gear.getClass(),self);
                java.lang.reflect.Array.set(gear,1,construct("aT")); // bP.aH() requires a weapon in slot 1 before any skill
                put("aM","d",gear.getClass(),self,gear);
                // Casting plays the skill animation from bP.a:[Laz; (indexed by skill group); the headless fixture has none loaded.
                Object anims=java.lang.reflect.Array.newInstance(type("az"),128),oldAnims=r.get("bP","a",anims.getClass(),null);
                for(int i=0;i<128;i++)java.lang.reflect.Array.set(anims,i,construct("az"));
                put("bP","a",anims.getClass(),null,anims);
                Runnable ready=()->{try{
                    put("aM","A",type("cu"),self,construct("cu"));put("aM","au",long.class,self,0L);put("aM","r",boolean.class,self,true);put("aM","co",int.class,self,0);
                    put("cF","em",boolean.class,null,false);put("aM","cz",int.class,self,100);
                    for(Object skill:r.list(r.get("aM","y",type("cu"),self)))put("bj","aH",long.class,skill,0L);
                }catch(Exception e){throw new RuntimeException(e);}};
                // After a cast the client plays the skill animation (aM.cd), whose frames a headless fixture does not have.
                // Only that exact failure is tolerated; the cast packets are sent before it.
                PacketAction frame=()->{try{r.invoke("aM","bN",void.class,self,new Class<?>[0]);}catch(IllegalStateException e){
                    Throwable root=e;while(root.getCause()!=null)root=root.getCause();
                    if(!(root instanceof NullPointerException)||!"aM".equals(root.getStackTrace()[0].getClassName())||!"cd".equals(root.getStackTrace()[0].getMethodName()))throw e;}};
                java.util.function.Function<List<Object>,Integer> casts=packets->{int n=0;try{for(Object packet:packets)if(command(packet)==selfCast)n++;}catch(Exception e){throw new RuntimeException(e);}return n;};
                try {
                    put("B","c",type("c"),null,null);ready.run();
                    int idle=casts.apply(capture(frame));
                    check(idle==1,"idle self-buff casts with support skills on: "+idle);
                    put("aM","bt",boolean.class,null,false);ready.run();
                    check(casts.apply(capture(frame))==0,"self-buff with support skills off");
                    put("aM","bt",boolean.class,null,true);put("B","c",type("c"),null,construct("w"));ready.run();
                    check(casts.apply(capture(frame))==0,"idle self-buff while a task runs");
                }finally{put("B","c",type("c"),null,null);put("aM","bt",boolean.class,null,false);put("aM","A",type("cu"),self,oldEffects);put("aM","d",gear.getClass(),self,oldGear);put("bP","a",anims.getClass(),null,oldAnims);}
                ok("support skills: the client's idle self-buff casts one learned self skill when on, none when off or while a task runs; a Fan never enables it");
            }
            {
                // Daily quests drive the client's own task o (chat "anv"): pushed on an EMPTY stack, so it pops back to nothing.
                var daily=Profiles.defaults("01");
                Object oldNpcs=r.get("bP","V",type("cu"),null),oldQuests=r.get("aM","D",type("cu"),self);
                Object oldTemplates=r.get("cD","a",type("[Lbf;"),null);
                short schoolBefore=(short)r.get("cF","W",short.class,null);
                try{
                    Object amejiTemplate=construct("bf"),amejiNPCs=construct("cu"),quests=construct("cu");
                    put("bf","fc",int.class,amejiTemplate,7);put("bf","C",String.class,amejiTemplate,"Ameji(7)");
                    put("bf","a",String[][].class,amejiTemplate,new String[][]{{"Khác"},{"Nhiệm vụ Danh Vọng","Huỷ","Nhận","Trả","Nhận Geningan"}});
                    Object[] amejiTemplates=(Object[])java.lang.reflect.Array.newInstance(type("bf"),8);amejiTemplates[7]=amejiTemplate;
                    put("cD","a",type("[Lbf;"),null,amejiTemplates);
                    add(amejiNPCs,type("cD").getConstructor(int.class,int.class,int.class,int.class,int.class).newInstance(0,1,100,100,7));
                    put("bP","V",type("cu"),null,amejiNPCs);put("aM","D",type("cu"),self,quests);put("cF","W",short.class,null,(short)1);
                    var a=port.ameji;var rep=Data.section(daily,"reputation");a.start(rep,1000);
                    var request=capture(()->a.tick(1001));
                    check(npcPacket(request,1)&&capture(()->a.tick(2000)).isEmpty(),"Ameji accept once "+a.status());
                    Object commission=type("bn").getConstructor(byte.class,int.class,int.class,String.class,String.class,int.class,int.class)
                        .newInstance((byte)3,0,4,"Nhiệm vụ Danh vọng","Ameji",6,22);
                    add(quests,commission);put("cF","W",short.class,null,(short)22);a.tick(3000);
                    check(port.grindActive()&&"HUNTING".equals(a.status().get("phase")),"Ameji hunt "+a.status());
                    put("bn","bR",int.class,commission,4);put("cF","W",short.class,null,(short)1);
                    var submit=capture(()->a.tick(4000));
                    check(npcPacket(submit,2)&&!port.grindActive()&&capture(()->a.tick(5000)).isEmpty(),"Ameji submit once");
                    clear(quests);a.tick(6000);
                    check(a.active()&&a.status().get("completed").equals(1)&&npcPacket(capture(()->a.tick(7000)),1),"chain stopped after first hand-in");
                    put("bn","B",String.class,commission,"Tiêu diệt boss");put("bn","bR",int.class,commission,0);add(quests,commission);
                    check(npcPacket(capture(()->a.tick(8000)),0)&&capture(()->a.tick(9000)).isEmpty(),"boss skip once");
                    clear(quests);a.tick(10000);
                    check(a.status().get("skipped").equals(1)&&npcPacket(capture(()->a.tick(11000)),1),"no next commission after cancel");
                    put("bn","B",String.class,commission,"Thu thập vật phẩm từ quái tinh anh");
                    boolean oldLoot=(boolean)r.get("aM","bU",boolean.class,null);
                    add(quests,commission);put("cF","W",short.class,null,(short)22);a.tick(12000);
                    check(port.grindActive()&&(boolean)r.get("aM","bU",boolean.class,null)&&(boolean)r.get("aM","bH",boolean.class,null),"collection flags");
                    put("bn","bR",int.class,commission,4);put("cF","W",short.class,null,(short)1);
                    check(npcPacket(capture(()->a.tick(13000)),2)&&oldLoot==(boolean)r.get("aM","bU",boolean.class,null),"second submission restores loot");
                    clear(quests);a.tick(14000);a.tick(15000);a.tick(30000);
                    check(!a.active()&&a.status().get("completed").equals(2)&&"NO_QUEST".equals(a.status().get("result")),"chain end "+a.status());
                    put("bn","a",String.class,commission,"Nhiệm vụ");put("bn","B",String.class,commission,"Tiêu diệt");
                    put("bn","E",int.class,commission,4);put("bn","bR",int.class,commission,1);
                    add(quests,commission);put("cF","W",short.class,null,(short)22);
                    rep.put("skipRare",true);a.start(rep,31000);a.tick(31001);
                    check(port.grindActive()&&"Elite".equals(a.status().get("kind"))&&"HUNTING".equals(a.status().get("phase")),"resume existing typed objective "+a.status());
                    check(a.objectives(self).get(0).get("progress")==1,"held progress");a.finish("STOPPED");
                    ok("Plan E Ameji: chain submits twice, skips boss, collects elite drops and restores flags");
                }finally{
                    port.ameji.finish("STOPPED");put("cD","a",type("[Lbf;"),null,oldTemplates);put("bP","V",type("cu"),null,oldNpcs);
                    put("aM","D",type("cu"),self,oldQuests);put("cF","W",short.class,null,schoolBefore);
                }
                int oldLv=(int)r.get("aM","cw",int.class,self),oldTurns=(int)r.get("aM","cY",int.class,self);
                Object oldParty=r.get("bP","L",type("cu"),null);
                try{
                    put("bP","L",type("cu"),null,construct("cu"));
                    put("aM","cw",int.class,self,50);put("aM","cY",int.class,self,1);
                    check(((int[])r.get("w","$np_G3G8yH",int[].class,null))[9]==280,"token");
                    put("aM","cY",int.class,self,0);
                    try{port.startCave(daily);throw new AssertionError("cave without turns");}
                    catch(IllegalStateException expected){check("CAVE_NO_TURNS".equals(expected.getMessage()),"wrong cave refusal");}
                    put("aM","cY",int.class,self,1);port.startCave(daily);
                    Object cave=r.get("B","c",type("c"),null);
                    check(type("j").isInstance(cave)&&r.get("c","a",type("c"),cave)==null,"cave isolated");
                    port.stopCave();check(r.get("B","c",type("c"),null)==null,"cave stop");
                    ok("Plan E cave task j starts alone and stops, token ID pinned");
                }finally{port.stopCave();put("aM","cw",int.class,self,oldLv);put("aM","cY",int.class,self,oldTurns);put("bP","L",type("cu"),null,oldParty);}
                port.activate(daily,false);check(port.grindActive(),"grinder before daily");
                var started=port.startDaily(daily);Object task=r.get("B","c",type("c"),null);
                check(type("o").isInstance(task)&&r.get("c","a",type("c"),task)==null,"quest task not alone on the stack");
                check(((Number)r.get("B","aF",int.class,null)).intValue()==-1,"attack range still limited while questing");
                check(!port.grindActive()&&Boolean.TRUE.equals(started.get("running"))&&Boolean.TRUE.equals(r.get("B","ac",boolean.class,null)),"daily start state "+started);
                r.invoke("o","j",void.class,null,new Class<?>[]{String.class},"Đây là lần nhận nhiệm vụ thứ 7 trong ngày hôm nay. Mỗi ngày được nhận tối đa 20 lần con nhé.");
                Object other=type("bn").getConstructor(byte.class,int.class,int.class,String.class,String.class,int.class,int.class)
                    .newInstance((byte)0,0,1,"other","other",255,255);
                put("o","a",type("bn"),task,other);
                check("OTHER".equals(port.dailyStatus().get("questKind")),"non-kill quest");
                put("o","a",type("bn"),task,null);
                check(((Number)port.dailyStatus().get("count")).intValue()==7,"headmaster count text not parsed by the real engine");
                r.invoke("o","j",void.class,null,new Class<?>[]{String.class},"Hôm nay con đã làm hết nhiệm vụ ta giao. Hãy quay lại vào ngày hôm sau.");
                long until=System.currentTimeMillis()+5000;
                while(System.currentTimeMillis()<until&&Boolean.TRUE.equals(port.dailyStatus().get("running")))Thread.sleep(20);
                check(!Boolean.TRUE.equals(port.dailyStatus().get("running"))&&r.get("B","c",type("c"),null)==null,"engine did not pop itself after 'done today'");
                check(((Number)port.dailyStatus().get("count")).intValue()==21,"done-today counter");
                ok("daily: real task o starts alone on the stack, syncs its counter from the headmaster text and pops itself when today is done");
                port.startDaily(daily);port.stopDaily();check(r.get("B","c",type("c"),null)==null&&!port.grindActive(),"stopDaily");
                var fanDaily=Data.copy(p);fanDaily.put("role","BUFFER");
                try{port.startDaily(fanDaily);throw new AssertionError("Fan daily accepted");}catch(IllegalStateException expected){check("DAILY_GRINDER_ONLY".equals(expected.getMessage()),"fan refusal");}
                port.activate(daily,false);check(port.grindActive(),"grinding not re-activated after daily");port.deactivate();
                ok("daily: user stop removes the task, a Fan is refused, and grinding re-activates on the normal path");
            }
            {
                // Tà Thú drives the client's own task v (chat "att": v.al(); B.a(v)), also alone on an empty stack.
                var hunt=Profiles.defaults("01");int oldTurns=((Number)r.get("aM","cT",int.class,self)).intValue();
                try {
                    r.put("aM","cT",int.class,self,0);
                    check(r.invoke("aM","a",type("bn"),null,new Class<?>[]{int.class},1)==null,"fixture already holds a Tà Thú quest");
                    try{port.startTaThu(hunt);throw new AssertionError("started without turns");}catch(IllegalStateException expected){check("TA_THU_NO_TURNS".equals(expected.getMessage()),"no-turn refusal "+expected.getMessage());}
                    check(r.get("B","c",type("c"),null)==null,"refused start left a task");
                    r.put("aM","cT",int.class,self,2);
                    port.activate(hunt,false);check(port.grindActive(),"grinder before Tà Thú");
                    var started=port.startTaThu(hunt);Object task=r.get("B","c",type("c"),null);
                    check(type("v").isInstance(task)&&task==r.get("B","a",type("v"),null)&&r.get("c","a",type("c"),task)==null,"Tà Thú task not alone on the stack");
                    check(((Number)r.get("B","aF",int.class,null)).intValue()==-1,"attack range still limited while hunting");
                    check(!port.grindActive()&&Boolean.TRUE.equals(started.get("running"))&&((Number)started.get("remaining")).intValue()==2&&Boolean.FALSE.equals(started.get("hasQuest")),"Tà Thú start state "+started);
                    port.huntZone(7);check((int)r.get("c","G",int.class,task)==7,"hunt route");
                    check("Auto Tà Thú".equals(task.toString()),"task name "+task);
                    port.stopTaThu();check(r.get("B","c",type("c"),null)==null&&!Boolean.TRUE.equals(port.taThuStatus().get("running")),"stopTaThu");
                    var fanHunt=Data.copy(p);fanHunt.put("role","BUFFER");
                    try{port.startTaThu(fanHunt);throw new AssertionError("Fan Tà Thú accepted");}catch(IllegalStateException expected){check("TA_THU_GRINDER_ONLY".equals(expected.getMessage()),"fan refusal");}
                    port.activate(hunt,false);check(port.grindActive(),"grinding not re-activated after Tà Thú");port.deactivate();
                }finally{r.put("B","c",type("c"),null,null);r.put("aM","cT",int.class,self,oldTurns);}
                ok("Tà Thú: real task v starts alone on the stack with the turn counter, is refused without turns or for a Fan, and stops cleanly");
            }
            {
                // Death in the real grind task w: without remap (aM.bW) w.F() does nothing, so the character lies dead;
                // with it, and "Đánh theo nhóm" (aM.bL) off, the client asks to return to the village (bK.di, command -9).
                var remapProfile=Profiles.defaults("01");int oldHp=((Number)r.get("aM","cz",int.class,self)).intValue();
                boolean oldAq=(boolean)r.get("B","aq",boolean.class,null);
                try {
                    port.activate(remapProfile,false);Object task=r.get("B","c",type("c"),null);
                    check(type("w").isInstance(task),"grind task not active");
                    put("B","c",type("c"),null,null); // drive F() by hand only, not from the auto loop as well
                    put("B","aq",boolean.class,null,false);put("c","x",boolean.class,null,false);put("c","y",boolean.class,null,false);
                    put("aM","cz",int.class,self,0);
                    java.util.function.Function<List<Object>,Long> village=packets->packets.stream().filter(x->{try{return command(x)==247;}catch(Exception e){throw new RuntimeException(e);}}).count();
                    put("aM","bW",boolean.class,null,false);put("aM","bL",boolean.class,null,false);
                    put("a","e",boolean.class,null,false);
                    check(village.apply(capture(()->port.returnToVillage()))==1,"returnToVillage did not send exactly -9");
                    put("aM","cz",int.class,self,100);
                    check(capture(()->{try{port.returnToVillage();throw new AssertionError("living return");}catch(IllegalStateException expected){check("NOT_DEAD".equals(expected.getMessage()),"living refusal");}}).isEmpty(),"living emitted packet");
                    put("aM","cz",int.class,self,0);put("a","e",boolean.class,null,true);
                    check(capture(()->{try{port.returnToVillage();throw new AssertionError("busy return");}catch(IllegalStateException expected){check("TRAVEL_IN_PROGRESS".equals(expected.getMessage()),"busy refusal");}}).isEmpty(),"busy emitted packet");
                    put("a","e",boolean.class,null,false);
                    check(village.apply(capture(()->r.invoke("w","F",void.class,task,new Class<?>[0])))==0,"remap off still left the dead character");
                    put("aM","bW",boolean.class,null,true);
                    check(village.apply(capture(()->r.invoke("w","F",void.class,task,new Class<?>[0])))==1,"remap on did not return to the village");
                    int gold=(int)r.get("aM","df",int.class,self);
                    try{
                        put("B","aq",boolean.class,null,true);put("aM","df",int.class,self,1);
                        var paid=capture(()->r.invoke("w","F",void.class,task,new Class<?>[0]));
                        check(paid.size()==1&&command(paid.get(0))==(((int[])r.get("bK","$np_G9OIxO",int[].class,null))[59]&255),"HSL request");
                        ok("Plan C HSL: paid revival with gold emits one native dj packet");
                    }finally{put("aM","df",int.class,self,gold);}
                    check(((Number)r.get("c","F",int.class,task)).intValue()==((Number)r.get("cF","W",short.class,null)).intValue()
                        &&((Number)r.get("c","G",int.class,task)).intValue()==((Number)r.get("cF","Y",byte.class,null)).intValue(),"grind task does not remember the map/zone to walk back to");
                }finally{put("B","c",type("c"),null,null);put("aM","cz",int.class,self,oldHp);put("aM","bW",boolean.class,null,false);put("B","aq",boolean.class,null,oldAq);port.deactivate();}
                var fanRecovery=Profiles.defaults("01");fanRecovery.put("role","BUFFER");Data.section(fanRecovery,"buff").putAll(Map.of("reviveSelf",true,"reviveSelfWaitSeconds",10,"anchorMode","START_POSITION","targetName","external"));
                put("aM","cz",int.class,self,100);port.activate(fanRecovery,true);port.tickSelfRecovery(fanRecovery,1000);
                put("aM","cz",int.class,self,0);
                check(capture(()->{port.tickSelfRecovery(fanRecovery,2000);port.tickBuff(fanRecovery,2000);}).isEmpty(),"dead Fan cast");
                var recoveryPackets=capture(()->port.tickSelfRecovery(fanRecovery,12_000));
                check(recoveryPackets.size()==1&&command(recoveryPackets.get(0))==247,"Fan did not request -9 once");
                check(capture(()->port.tickSelfRecovery(fanRecovery,13_000)).isEmpty(),"Fan repeated -9");
                put("aM","cz",int.class,self,100);check(!port.tickSelfRecovery(fanRecovery,14_000),"Fan did not release scheduling at home");
                check(r.get("B","c",type("c"),null)==null&&port.buffActive(),"Fan started a grind task");port.deactivate();
                put("aM","cz",int.class,self,0);port.activate(fanRecovery,true);port.tickSelfRecovery(fanRecovery,20_000);put("aM","cz",int.class,self,100);
                try{port.tickSelfRecovery(fanRecovery,21_000);throw new AssertionError("invented a home after starting dead");}catch(IllegalStateException expected){check("SELF_HOME_UNKNOWN".equals(expected.getMessage()),"missing-home code");}port.deactivate();
                ok("Fan self revive: no cast when dead, one -9 after wait, scheduler restored at home without grinding");
                ok("remap: the real grind task leaves a dead character alone when off, returns to the village when on, and keeps its map/zone");
            }
            progressionPackets();
            observedPackets();
            markedSalePackets();
            REPORT.println("TOTAL pass="+pass+" fail=0");System.exit(0);
        }catch(Throwable e){REPORT.println("FAIL packet fixture: "+e);e.printStackTrace(REPORT);System.exit(1);}
    }
    static void progressionPackets()throws Exception {
        world();put("B","c",type("c"),null,null);
        var p=Profiles.defaults("01");var actions=new LegacyProgression(r);var service=singleton("bK");
        put("aM","cF",int.class,self,12);put("aM","cG",int.class,self,0);put("aM","Q",int[].class,self,new int[]{0,0,0,0});
        Data.section(p,"points").put("autoPotential",true);Data.section(Data.section(p,"points"),"potentialPlan").put("chakra",100);
        var nativePackets=capture(()->r.invoke("bK","q",void.class,service,new Class<?>[]{int.class,int.class},3,10));
        var packets=capture(()->actions.tick(p,1000));check(packets.size()==1&&nativePackets.size()==1&&command(packets.get(0))==command(nativePackets.get(0))&&Arrays.equals(payload(packets.get(0)),payload(nativePackets.get(0))),"potential packet differs from original q");
        check(capture(()->actions.tick(p,1500)).isEmpty(),"unchanged model repeated potential");
        put("aM","cF",int.class,self,7);put("aM","Q",int[].class,self,new int[]{0,0,0,5});check(capture(()->actions.tick(p,2000)).isEmpty(),"partial acknowledgement repeated potential");
        put("aM","cF",int.class,self,2);put("aM","Q",int[].class,self,new int[]{0,0,0,10});check(capture(()->actions.tick(p,3000)).size()==1,"acknowledged points did not release next batch");
        check(((Number)actions.telemetry().get("pointsSpent")).longValue()==10,"unacknowledged points reported spent");
        put("aM","cF",int.class,self,0);put("aM","Q",int[].class,self,new int[]{0,0,0,12});actions.tick(p,4000);check(capture(()->actions.tick(p,5000)).isEmpty(),"no surplus still sends points");
        ok("progression potential: original q packet, bounded batch, wait for model acknowledgement, zero surplus sends none");
        Data.section(p,"points").put("autoPotential",false);Data.section(p,"combat").put("skillBar","AUTO");
        var attacks=construct("cu");Object first=skill(98,1),second=skill(99,1);put("bj","fh",int.class,first,10);put("bj","fh",int.class,second,20);add(attacks,first);add(attacks,second);put("aM","y",type("cu"),self,attacks);
        actions.skillBar(p);int[] bar=(int[])r.get("V","H",int[].class,null);check(Arrays.equals(bar,new int[]{99,98,-1,-1,-1}),"AUTO did not fill the bar by level requirement "+Arrays.toString(bar));
        put("V","H",int[].class,null,new int[]{-1,-1,-1,-1,-1});r.invoke("V","bz",void.class,null,new Class<?>[0]);check(((int[])r.get("V","H",int[].class,null))[0]==99,"native form did not persist RMS");
        Data.section(p,"combat").put("skillBar",List.of(98,99));actions.skillBar(p);check(Arrays.equals((int[])r.get("V","H",int[].class,null),new int[]{98,99,-1,-1,-1}),"explicit bar");
        Data.section(p,"combat").put("skillBar",List.of(97));try{actions.skillBar(p);throw new AssertionError("unlearned skill accepted");}catch(IllegalArgumentException expected){check("SKILL_NOT_LEARNED".equals(expected.getMessage()),"unlearned code");}
        ok("progression skill bar: AUTO/explicit learned attack IDs use native V save and RMS reload, -1 slots preserved");
        Data.section(p,"combat").put("skillBar",List.of(99));Data.section(p,"points").put("autoSkill",true);actions.skillBar(p);
        Object template=r.get("bj","a",type("bt"),second);Object[] ranks=(Object[])java.lang.reflect.Array.newInstance(type("bj"),2);ranks[0]=second;ranks[1]=skill(99,1);put("bj","fh",int.class,ranks[1],51);put("bt","a",type("[Lbj;"),template,ranks);put("bt","fl",int.class,template,1);put("aM","cw",int.class,self,50);put("aM","cG",int.class,self,2);
        check(capture(()->actions.tick(p,6000)).isEmpty(),"underlevel skill packet");put("bj","fh",int.class,ranks[1],50);
        nativePackets=capture(()->r.invoke("bK","r",void.class,service,new Class<?>[]{int.class,int.class},99,1));packets=capture(()->actions.tick(p,7000));
        check(packets.size()==1&&Arrays.equals(payload(packets.get(0)),payload(nativePackets.get(0)))&&command(packets.get(0))==command(nativePackets.get(0)),"skill upgrade differs from original handler");check(capture(()->actions.tick(p,8000)).isEmpty(),"unacknowledged skill sent twice");
        put("bj","fg",int.class,second,1);put("aM","cG",int.class,self,1);actions.tick(p,9000);check(capture(()->actions.tick(p,10000)).isEmpty(),"max rank sent upgrade");
        // The first skill on the bar is maxed: the surplus point goes to the next one instead of idling.
        Data.section(p,"combat").put("skillBar",List.of(99,98));actions.skillBar(p);
        Object t98=r.get("bj","a",type("bt"),first);Object[] r98=(Object[])java.lang.reflect.Array.newInstance(type("bj"),2);r98[0]=first;r98[1]=skill(98,1);
        put("bj","fh",int.class,r98[1],50);put("bt","a",type("[Lbj;"),t98,r98);put("bt","fl",int.class,t98,1);
        nativePackets=capture(()->r.invoke("bK","r",void.class,service,new Class<?>[]{int.class,int.class},98,1));
        var nextSkill=capture(()->actions.tick(p,11000));
        check(nextSkill.size()==1&&command(nextSkill.get(0))==command(nativePackets.get(0))&&Arrays.equals(payload(nextSkill.get(0)),payload(nativePackets.get(0))),"maxed first skill blocked the next one on the bar: packets="+nextSkill.size()+" bar="+Arrays.toString((int[])r.get("V","H",int[].class,null))+" telemetry="+actions.telemetry());
        put("bj","fg",int.class,first,1);put("aM","cG",int.class,self,0);actions.tick(p,12000);
        ok("progression skill upgrade: original r packet, respects rank/level/surplus, waits for acknowledgement, walks the bar past a maxed skill");
        var unresponsive=new LegacyProgression(r);var pendingProfile=Profiles.defaults("01");Data.section(pendingProfile,"points").put("autoPotential",true);Data.section(Data.section(pendingProfile,"points"),"potentialPlan").put("chakra",100);put("aM","cF",int.class,self,1);
        check(capture(()->unresponsive.tick(pendingProfile,100_000)).size()==1,"timeout fixture did not send initial command");
        check(capture(()->unresponsive.tick(pendingProfile,130_001)).isEmpty(),"timeout retransmitted points");
        check(((List<?>)unresponsive.telemetry().get("pointsPaused")).equals(List.of("POTENTIAL_ACK_TIMEOUT")),"timeout not reported as paused: "+unresponsive.telemetry());
        put("aM","cF",int.class,self,5);check(capture(()->unresponsive.tick(pendingProfile,140_000)).isEmpty(),"paused potential sent again");
        check(((Number)unresponsive.telemetry().get("pointsSpent")).longValue()==0,"unacknowledged points counted");
        var hunt=Profiles.defaults("01");var port=new LegacyGamePort(r);port.activate(hunt,false,7);
        Object task=r.get("B","c",type("c"),null);check(type("w").isInstance(task)&&(int)r.get("c","F",int.class,task)==7,"B.e(-1,map) ignored progression target");port.deactivate();
        port.startMainQuest(hunt);task=r.get("B","c",type("c"),null);check(type("r").isInstance(task)&&Boolean.TRUE.equals(port.mainQuestStatus().get("running")),"as20 task not started");port.stopMainQuest();check(r.get("B","c",type("c"),null)==null,"main quest stop left task");
        ok("progression real tasks: w receives new targetMap and native as20 r starts/stops through existing task API");
    }
    static Object observedItem(int slot,int id,int kind,int level,int count)throws Exception {
        Object template=type("aW").getConstructor(short.class,byte.class,byte.class,String.class,String.class,byte.class,short.class,short.class,boolean.class).newInstance((short)id,(byte)kind,(byte)2,"Fixture observed "+id,"fixture description",(byte)level,(short)0,(short)0,false);
        Object item=construct("aT");put("aT","a",type("aW"),item,template);put("aT","eQ",int.class,item,slot);put("aT","eZ",int.class,item,3);put("aT","eR",int.class,item,count);put("aT","ci",boolean.class,item,true);return item;
    }
    static void markedSalePackets()throws Exception {
        world();put("B","c",type("c"),null,null);put("a","a",type("ca"),null,null);put("a","e",boolean.class,null,false);
        put("aM","cw",int.class,self,50);put("aM","cr",int.class,self,0);put("aM","de",int.class,self,10000);put("aM","dc",int.class,self,12);put("aM","df",int.class,self,5);put("cF","W",short.class,null,(short)22);
        Object[] bag=(Object[])java.lang.reflect.Array.newInstance(type("aT"),32),gear=(Object[])java.lang.reflect.Array.newInstance(type("aT"),16);put("aM","b",type("[LaT;"),self,bag);put("aM","d",type("[LaT;"),self,gear);
        if(r.get("a","a",type("ck"),null)==null)put("a","a",type("ck"),null,construct("ck"));
        var inventory=new LegacyInventory(r);
        {
            var gamePort=new LegacyGamePort(r);
            var trip=new FarmTrip(inventory,gamePort);
            var marks=new MarkedSales(trip,inventory,gamePort);trip.deferred=marks::marked;
            var cfg=Data.section(Profiles.defaults("01"),"inventory");cfg.put("action","SELL_OTHER");
            Object fire=observedItem(5,913,1,30,1);bag[5]=fire;put("aT","eS",int.class,fire,1);
            Object water=observedItem(6,913,1,30,1);bag[6]=water;put("aT","eS",int.class,water,2);
            put("aT","ci",boolean.class,fire,false);
            var before=inventory.world();
            check(!trip.eligible(before.bagSlot(5),before,cfg),"must wait for detail response");
            check(capture(()->inventory.refreshElements(false,1000)).size()==1,"missing bag detail request");
            check(capture(()->inventory.refreshElements(false,2500)).isEmpty(),"detail request repeated early");
            put("aT","ci",boolean.class,fire,true);
            var w=inventory.world();check(trip.eligible(w.bagSlot(5),w,cfg)&&!trip.eligible(w.bagSlot(6),w,cfg),"keep water across same template");
            String key=marks.identify(w.bagSlot(5),1);
            marks.mark(5,key,true,cfg);
            check(capture(()->marks.tick(100,22,true,cfg,0)).isEmpty(),"sold without death");
            marks.tick(0,41,true,cfg,1);
            bag[5]=observedItem(5,913,1,30,1);put("aT","eS",int.class,bag[5],1);
            check(capture(()->marks.tick(100,22,true,cfg,2)).isEmpty(),"sold replacement");
            marks.mark(5,marks.identify(inventory.world().bagSlot(5),1),true,cfg);
            marks.tick(0,41,true,cfg,3);
            check(capture(()->marks.tick(100,22,true,cfg,4)).size()==1,"missing marked sale");
            check(capture(()->marks.tick(100,22,true,cfg,5)).isEmpty(),"duplicate sale");
            bag[5]=null;marks.tick(100,22,true,cfg,6);bag[6]=null;
            ok("marked sales: death and village required, replacement refused, water protected, no repeated sale");
        }
    }
    static void observedPackets()throws Exception {
        world();put("B","c",type("c"),null,null);put("a","a",type("ca"),null,null);put("a","e",boolean.class,null,false);
        put("aM","cw",int.class,self,50);put("aM","cr",int.class,self,0);put("aM","de",int.class,self,10000);put("aM","dc",int.class,self,12);put("aM","df",int.class,self,5);put("cF","W",short.class,null,(short)22);
        Object[] bag=(Object[])java.lang.reflect.Array.newInstance(type("aT"),32),gear=(Object[])java.lang.reflect.Array.newInstance(type("aT"),16);put("aM","b",type("[LaT;"),self,bag);put("aM","d",type("[LaT;"),self,gear);
        if(r.get("a","a",type("ck"),null)==null)put("a","a",type("ck"),null,construct("ck"));
        var inventory=new LegacyInventory(r);
        var observation=new LegacyObservation(inventory);observation.enabled(true);Object service=singleton("bK");long now=System.currentTimeMillis();
        r.invoke("bK","a",void.class,service,new Class<?>[]{byte.class,int.class,int.class,int.class},(byte)0,25,0,0);
        Object hp=observedItem(0,901,18,10,1);put("aT","eZ",int.class,hp,9);put("aT","eV",int.class,hp,10);Object[] shop=(Object[])java.lang.reflect.Array.newInstance(type("aT"),1);shop[0]=hp;put("bP","z",type("[LaT;"),null,shop);observation.poll(now+1);
        var evidence=ObservedCatalog.empty("Bokken");for(Object raw:(List<?>)observation.snapshot().get("records")){var record=Data.map(raw);if("shops".equals(record.get("kind")))evidence.put("shops",List.of(record.get("data")));}
        check(((List<?>)evidence.get("shops")).size()==1&&"YEN".equals(Data.map(((List<?>)evidence.get("shops")).get(0)).get("currency")),"shop price/yen not observed "+observation.snapshot());
        bag[0]=observedItem(0,900,24,20,2);var original=capture(()->r.invoke("bK","F",void.class,service,new Class<?>[]{int.class},0));check(original.size()==1,"use wrapper changed native packet count");put("aT","eR",int.class,bag[0],1);add(r.get("aM","y",type("cu"),self),skill(97,1));observation.poll(now+2);
        check(((List<?>)observation.snapshot().get("records")).stream().map(Data::map).anyMatch(row->"books".equals(row.get("kind"))&&((Number)Data.section(row,"data").get("skill")).intValue()==97),"book/skill not paired");
        int records=((List<?>)observation.snapshot().get("records")).size();bag[1]=observedItem(1,903,24,20,2);r.invoke("bK","F",void.class,service,new Class<?>[]{int.class},0);r.invoke("bK","F",void.class,service,new Class<?>[]{int.class},1);observation.poll(now+3);check(((List<?>)observation.snapshot().get("records")).size()==records,"ambiguous uses taught a mapping");observation.enabled(false);
        ok("recording: native use/buy/NPC wrappers preserve packets; fresh shop price uses yen field eV, unique book→skill confirms, overlapping uses teach nothing");
        var profile=Profiles.defaults("01");Data.section(profile,"combat").put("autoLearn",true);Data.section(profile,"combat").put("books",List.of(Map.of("item",902,"minLevel",50,"school",6,"gender",2)));bag[2]=observedItem(2,902,24,30,1);
        var auto=new LegacyAutomation(inventory,observation);check(capture(()->auto.tick(profile,1000,true)).size()==1,"whitelisted book did not go through native use");bag[2]=null;add(r.get("aM","y",type("cu"),self),skill(96,1));auto.tick(profile,2000,true);check(((List<?>)auto.telemetry().get("events")).stream().map(Data::map).anyMatch(row->"SKILL_LEARNED".equals(row.get("code"))),"learning reported without model confirmation");
        bag[2]=observedItem(2,902,24,30,1);var refused=new LegacyAutomation(inventory,observation);capture(()->refused.tick(profile,3000,true));refused.tick(profile,34001,true);check(capture(()->refused.tick(profile,35000,true)).isEmpty(),"unacknowledged book retried");bag[2]=null;Data.section(profile,"combat").put("autoLearn",false);
        ok("auto books: only explicit whitelist/observed class rule, native use, learned-skill acknowledgement, no-ack blacklist without repeat");
        Object old=observedItem(0,910,0,10,1);put("aT","eZ",int.class,old,5);put("aT","eT",int.class,old,5);gear[0]=old;bag[3]=observedItem(3,911,0,40,1);Data.section(profile,"equip").put("autoEquip",true);var equipment=new LegacyAutomation(inventory,observation);
        check(capture(()->equipment.tick(profile,40000,true)).isEmpty(),"lost upgrade without opt-in");Data.section(profile,"equip").put("allowUpgradeLoss",true);
        put("aT","cg",boolean.class,old,true);check(capture(()->equipment.tick(profile,41000,true)).isEmpty(),"replaced locked gear");put("aT","cg",boolean.class,old,false);put("aT","aD",long.class,old,1000L);check(capture(()->equipment.tick(profile,42000,true)).isEmpty(),"replaced timed gear");put("aT","aD",long.class,old,0L);
        check(capture(()->equipment.tick(profile,43000,true)).size()==1,"native gear use/lock confirmation missing");Object replacement=bag[3];gear[0]=replacement;put("aT","eQ",int.class,replacement,0);bag[3]=old;put("aT","eQ",int.class,old,3);equipment.tick(profile,44000,true);
        check(((List<?>)equipment.telemetry().get("events")).stream().map(Data::map).anyMatch(row->"EQUIPPED".equals(row.get("code"))),"no EQUIPPED after confirmed slot change");check(bag[3]==old,"old item destroyed");Data.section(profile,"equip").put("autoEquip",false);
        ok("auto equip: protects upgraded/locked/timed/reserved gear, uses original ha lock confirmation, confirms worn slot, keeps old item");
        Object npcTemplate=construct("bf");put("bf","fc",int.class,npcTemplate,25);Object[] templates=(Object[])java.lang.reflect.Array.newInstance(type("bf"),1);templates[0]=npcTemplate;put("cD","a",type("[Lbf;"),null,templates);Object npc=type("cD").getConstructor(int.class,int.class,int.class,int.class,int.class).newInstance(0,0,100,100,0);Object npcs=construct("cu");add(npcs,npc);put("bP","V",type("cu"),null,npcs);
        var supplies=new LegacyAutomation(inventory,observation);supplies.catalog(evidence);var support=Data.section(profile,"support");
        support.put("autoBuyPotion",true);
        check(!supplies.resupply(profile,49999),"old potion flag still triggers resupply");
        support.put("autoBuyFood",true);
        Data.section(support,"autoFood").put("foodLevel",10);
        Data.section(support,"foodPurchase").putAll(Map.of("enabled",true,"item",901,"maxUnitPrice",10,"reserveYen",0));
        check(supplies.resupply(profile,50000),"recorded shop not opened");Object fresh=observedItem(0,901,18,10,1);put("aT","eZ",int.class,fresh,9);put("aT","eV",int.class,fresh,10);Object[] freshShop=(Object[])java.lang.reflect.Array.newInstance(type("aT"),1);freshShop[0]=fresh;put("bP","z",type("[LaT;"),null,freshShop);
        var expected=capture(()->r.invoke("bK","b",void.class,service,new Class<?>[]{int.class,int.class,int.class},9,0,1));var bought=capture(()->check(supplies.resupply(profile,51000),"purchase not pending"));check(bought.size()==1&&Arrays.equals(payload(expected.get(0)),payload(bought.get(0)))&&command(expected.get(0))==command(bought.get(0)),"buy packet/quantity/reserve differs from original");bag[4]=observedItem(4,901,18,10,1);put("aM","de",int.class,self,9990);supplies.resupply(profile,52000);check(((List<?>)supplies.telemetry().get("events")).stream().map(Data::map).anyMatch(row->"FOOD_BOUGHT".equals(row.get("code"))),"purchase not confirmed");check((int)r.get("aM","dc",int.class,self)==12&&(int)r.get("aM","df",int.class,self)==5,"spent xu or gold");
        check(!supplies.resupply(profile,53000),"existing spare should prevent a purchase");
        bag[4]=null;put("aM","de",int.class,self,10000);
        // Simulate dismissal of the native loading dialog by the server reply.
        r.invoke("a","k",void.class,null,new Class<?>[0]);
        var changed=new LegacyAutomation(inventory,observation);changed.catalog(evidence);check(changed.resupply(profile,60000),"shop reopen missing");Object gold=observedItem(0,901,18,10,1);put("aT","eZ",int.class,gold,9);put("aT","eW",int.class,gold,10);Object[] goldShop=(Object[])java.lang.reflect.Array.newInstance(type("aT"),1);goldShop[0]=gold;put("bP","z",type("[LaT;"),null,goldShop);check(capture(()->changed.resupply(profile,61000)).isEmpty(),"used gold after currency changed");
        ok("auto buy: recorded village route, fresh shop identity/prices, original bK.b packet, reserve-limited quantity, inventory+yen confirmation, gold refused");
        r.invoke("a","k",void.class,null,new Class<?>[0]);
        var cached=new LegacyAutomation(inventory,observation);cached.catalog(evidence);
        put("bP","z",type("[LaT;"),null,freshShop);
        check(cached.resupply(profile,63000),"cached NPC open");
        check(capture(()->cached.resupply(profile,63500)).isEmpty(),"used stale shop price");
        check(capture(()->cached.resupply(profile,65000)).size()==1&&!inventory.item(fresh).details(),"missing price refresh");
        put("aT","ci",boolean.class,fresh,true);
        var retry=capture(()->cached.resupply(profile,66000));
        check(retry.size()==1&&Arrays.equals(payload(expected.get(0)),payload(retry.get(0)))&&command(expected.get(0))==command(retry.get(0)),"cached shop buy");
        cached.expirePurchase(96000);
        check(!cached.busy()&&"BUY_NO_ACK".equals(cached.telemetry().get("status")),"lost reply retried");
        ok("cached shop requires fresh price and does not replay an unconfirmed purchase");
        r.invoke("a","k",void.class,null,new Class<?>[0]);
        var timeout=new LegacyAutomation(inventory,observation);timeout.catalog(evidence);
        check(timeout.resupply(profile,70000),"missing NPC open");
        timeout.expirePurchase(99999);check(timeout.busy(),"premature timeout");
        timeout.expirePurchase(100000);
        check(!timeout.busy()&&"SHOP_NOT_READY".equals(timeout.telemetry().get("status")),"stale purchase after 30 seconds");
        check(!timeout.resupply(profile,100001),"repeated failed purchase");
        ok("food: detached shop request expires after 30 seconds and does not retry");
        observation.enabled(false);
        put("aM","de",int.class,self,10000);
        var buyRules=Data.section(Profiles.defaults("01"),"reputation");
        check(!AmejiPurchase.allowed(49,1,0,buyRules),"default purchase");
        buyRules.put("buyItems",true);buyRules.put("maxSpendYen",100);
        for(int lv:new int[]{50,51,49}){
            var purchase=new AmejiPurchase(r,905,1000);
            check("WAITING_SHOP".equals(purchase.open(Map.of(),buyRules,0)),"fresh shop expected");
            Object merchandise=observedItem(0,905,18,lv,1);
            put("aT","eZ",int.class,merchandise,9);put("aT","eV",int.class,merchandise,100);
            var stock=shop.clone();stock[0]=merchandise;put("bP","z",type("[LaT;"),null,stock);
            var sent=capture(()->purchase.tick(2000,0,buyRules));
            if(lv>=50)check(sent.isEmpty()&&!purchase.waiting(),"blocked item purchased");
            else{
                check(sent.size()==1&&purchase.waiting()&&capture(()->purchase.tick(3000,0,buyRules)).isEmpty(),"duplicate purchase");
                bag[8]=observedItem(8,905,18,lv,1);put("aM","de",int.class,self,9900);
                check("BOUGHT".equals(purchase.tick(4000,0,buyRules))&&!AmejiPurchase.allowed(lv,1,100,buyRules),"budget");
                bag[8]=null;put("aM","de",int.class,self,10000);
            }
        }
        put("bP","z",type("[LaT;"),null,shop);
        r.invoke("a","k",void.class,null,new Class<?>[0]);
        ok("Ameji item threshold: block 50 and 51, buy level 49 once and confirm yen budget");
    }
    static final class MemorySocket implements SocketConnection {
        public InputStream openInputStream(){return new ByteArrayInputStream(new byte[0]);}public DataInputStream openDataInputStream(){return new DataInputStream(openInputStream());}
        public OutputStream openOutputStream(){return OutputStream.nullOutputStream();}public DataOutputStream openDataOutputStream(){return new DataOutputStream(openOutputStream());}
        public void close(){}public void setSocketOption(byte option,int value){}public int getSocketOption(byte option){return 0;}
        public String getLocalAddress(){return "127.0.0.1";}public int getLocalPort(){return 1;}public String getAddress(){return "127.0.0.1";}public int getPort(){return 1;}
    }
}
