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
            Path game=Path.of(args[0]);Headless.main(new String[]{"--rms","memory",game.toString()});
            long deadline=System.currentTimeMillis()+15000;
            while(MIDletBridge.getCurrentMIDlet()==null&&System.currentTimeMillis()<deadline)Thread.sleep(10);
            var midlet=MIDletBridge.getCurrentMIDlet();check(midlet!=null,"MIDlet startup");
            while(System.currentTimeMillis()<deadline&&(MIDletBridge.getMIDletAccess()==null||MIDletBridge.getMIDletAccess().getDisplayAccess()==null||MIDletBridge.getMIDletAccess().getDisplayAccess().getCurrent()==null))Thread.sleep(10);
            check(MIDletBridge.getMIDletAccess()!=null&&MIDletBridge.getMIDletAccess().getDisplayAccess().getCurrent()!=null,"display startup");
            r=new LegacyAccess(midlet.getClass().getClassLoader());type("bv");LegacyGuardAgent.require();
            int attempts=NetAudit.attempts();Object fetched=r.invoke("bv","s",String.class,null,new Class<?>[0]);check(fetched==null&&NetAudit.attempts()==attempts,"fetch was not blocked before I/O");ok("bv.s patched in memory before HTTP/DNS, original JAR unchanged");
            var port=new LegacyGamePort(r);port.preflight();ok("login/select/buff/revive/activate descriptors resolve against real PC classes");
            var p=Profiles.defaults("02");p.put("role","BUFFER");Data.section(p,"account").put("username","fixture");Data.section(p,"buff").put("targetName","fixtureTarget");
            var bridge=new LegacyBridge(game,midlet.getClass().getClassLoader(),true);bridge.configure(p);world();
            List<?> catalog=(List<?>)Data.parse(new String(PacketMappingTests.class.getResourceAsStream("/farm/servers.json").readAllBytes()));
            port.configureServer(Data.map(catalog.get(0)));
            var skills=port.skillSnapshot();check(skills.stream().anyMatch(s->s.get("id").equals(67))&&skills.stream().anyMatch(s->s.get("id").equals(72))&&skills.size()==4,"learned support filter");ok("real learned skill model includes 67/72 and revive, excludes attack");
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
            REPORT.println("TOTAL pass="+pass+" fail=0");System.exit(0);
        }catch(Throwable e){REPORT.println("FAIL packet fixture: "+e);e.printStackTrace(REPORT);System.exit(1);}
    }
    static final class MemorySocket implements SocketConnection {
        public InputStream openInputStream(){return new ByteArrayInputStream(new byte[0]);}public DataInputStream openDataInputStream(){return new DataInputStream(openInputStream());}
        public OutputStream openOutputStream(){return OutputStream.nullOutputStream();}public DataOutputStream openDataOutputStream(){return new DataOutputStream(openOutputStream());}
        public void close(){}public void setSocketOption(byte option,int value){}public int getSocketOption(byte option){return 0;}
        public String getLocalAddress(){return "127.0.0.1";}public int getLocalPort(){return 1;}public String getAddress(){return "127.0.0.1";}public int getPort(){return 1;}
    }
}
