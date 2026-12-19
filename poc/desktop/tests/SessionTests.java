package nso.farm;
import java.time.ZoneId;
import java.util.*;
import static nso.farm.PacketMappingTests.*;
import static nso.farm.DesktopSession.*;
import org.microemu.MIDletBridge;
import javax.microedition.lcdui.Display;

public class SessionTests {
    static void policy(){
        SessionPolicy p=new SessionPolicy();
        for(int i=0;i<5;i++){
            long now=i*400000L;p.entered(now);
            check(p.failed("DISCONNECTED",now+300000,true).isEmpty()&&p.next==now+302000,"stable reset");
        }
        p=new SessionPolicy();
        for(int i=1;i<=5;i++)check(p.failed("DISCONNECTED",0,true).isEmpty()&&p.next==(1000L<<i),"backoff");
        check(!p.failed("DISCONNECTED",0,true).isEmpty(),"budget");
        p=new SessionPolicy();
        check(p.failed("LOGIN_REJECTED",0,true).isEmpty()&&p.next==30000,"rejected");
        check(p.failed("BAD_PASSWORD",0,true).equals("BAD_PASSWORD"),"terminal");
        check(p.failed("MAINTENANCE",100,true).isEmpty()&&p.next==300100&&p.retries==1,"maintenance");
        check(p.failed("CONNECT_FAILED",100+SessionPolicy.MAX_WAIT,true).equals("MAINTENANCE_TOO_LONG"),"maintenance bound");
        check(!p.failed("DISCONNECTED",100,false).isEmpty(),"opt out");
        check(p.bag(1,1)&&!p.bag(0,1)&&!p.bag(3,1)&&p.bag(1,1),"bag edge");
        p.health(90,0);check(p.health(0,100).equals("DIED")&&p.health(0,200).isEmpty(),"death");
        check(p.limit(1,200)&&!p.limit(1,2000)&&!p.limit(1,3600100),"window");
        check(!p.due(10099,10)&&p.due(10100,10),"revive delay");
        p.requested=10100;check(!p.due(10101,10)&&p.health(1,10400).equals("REVIVED"),"one return");
        ok("A1 A2 A5 A6 A7 policy and terminal errors");
    }
    static void client()throws Exception{
        var midlet=MIDletBridge.getCurrentMIDlet();
        var ui=new AutoMenu(midlet);
        ui.open(true);
        var display=Display.getDisplay(midlet);
        for(int i=0;i<100&&!"Vận hành 24/7".equals(display.getCurrent().getTitle());i++)Thread.sleep(20);
        check("Vận hành 24/7".equals(display.getCurrent().getTitle()),"F7 form "+display.getCurrent().getTitle());
        var ops=new DesktopSession(ui,current(r));
        var tz=ZoneId.of("Asia/Ho_Chi_Minh");
        var cfg=new Options(WATCH,1,true,10,4,0,1,false,"",tz);
        ops.start(cfg,"",new char[0]);
        long t=System.currentTimeMillis();ops.tick(t);ops.tick(t+1000);
        check(ops.history().split("BAG_FULL",-1).length==2&&ops.time(1704067200000L).equals("07:00:00"),"bag and zone "+ops.history());
        put("aM","cz",int.class,self,0);ops.tick(t+2000);ops.tick(t+2100);
        check(ops.history().contains("DEATH_LIMIT")&&ops.policy.deaths.count(t+2100)==1,"death limit");
        put("aM","cz",int.class,self,100);ops.tick(t+2500);
        check(ops.history().contains("REVIVED"),"revived");
        ops.stop("stop");
        var grind=new Options(GRIND,14,true,10,1,0,0,false,"",tz);
        ops.start(grind,"",new char[0]);ops.tick(t+2600);
        clear(queue);put("aM","cz",int.class,self,0);ops.tick(t+2700);ops.tick(t+12699);
        check(packets().isEmpty(),"early return");
        ops.tick(t+12700);ops.tick(t+13000);
        check(packets().size()==1,"grind double return");
        ops.tick(t+72700);check(ops.history().contains("REVIVE_FAILED")&&!ui.port.grindActive(),"revive timeout");
        put("aM","cz",int.class,self,100);ops.stop("stop");clear(queue);
        ok("A7 grinder waits then sends once and pauses if still dead");
        var fan=new Options(FAN,1,false,10,1,0,0,false,"fixtureTarget",tz);
        ops.start(fan,"",new char[0]);ops.tick(t+3000);
        clear(queue);put("aM","cz",int.class,self,0);ops.tick(t+4000);ops.tick(t+14000);ops.tick(t+15000);
        check(packets().size()==1&&ops.history().split("REVIVE_TIMEOUT",-1).length==3,"Fan timeout");
        put("aM","cz",int.class,self,100);ops.tick(t+16000);ops.stop("stop");
        for(int i=0;i<205;i++)ops.event("LEVEL_UP",Map.of("level",i));
        check(ops.history().lines().count()==200&&!ops.history().contains("fixtureSelf"),"bounded journal");
        check(ops.notifier==null,"notify default");
        char[] fakeToken="123456:unit-canary_token".toCharArray();
        ops.configureNotice("telegram","123",fakeToken,true);
        check(fakeToken[0]==0&&!java.nio.file.Files.readString(ops.root.resolve("notify.json")).contains("canary"),"no token stored");
        ops.dispose();clear(queue);
        put("nso.GameMidlet","a",String.class,null,"27.0.12.11");
        put("nso.GameMidlet","a",int.class,null,14444);
        put("nso.GameMidlet","b",byte.class,null,(byte)0);
        var fake=new MappingTests.Port(){public List<String> characters(){return List.of("other","fixtureSelf");}};
        var relog=new DesktopSession(ui,current(r),fake);
        relog.start(cfg,"fixture","session-canary".toCharArray());
        put("bD","e",boolean.class,singleton("bD"),false);
        put("a","b",String.class,null,"Bảo trì");relog.tick(t+90000);
        check(relog.policy.next==t+390000&&relog.policy.retries==0,"maintenance timer");
        put("a","b",String.class,null,"");relog.tick(t+389999);
        check(fake.connects==0,"early login");
        relog.tick(t+390000);fake.connected=true;relog.tick(t+390500);
        fake.charVersion++;relog.tick(t+391000);
        check(fake.selected==1&&fake.passwordReference[0]==0,"character and password");
        fake.mapVersion++;fake.inGame=true;put("bD","e",boolean.class,singleton("bD"),true);
        relog.tick(t+391500);relog.tick(t+393500);
        check(relog.active&&relog.policy.reconnects==1&&relog.history().contains("MAINTENANCE_ENDED"),"resume");
        relog.dispose();
        ok("A1 A2 maintenance through simulated reconnect, exact character and cleared password");
        ok("A3 A4 A5 A6 A8 A9 desktop UI, fan return and private journal");
    }
}
