package nso.farm;

import static nso.farm.PacketMappingTests.*;
import static nso.farm.Data.section;
import static nso.farm.DesktopSession.*;
import java.util.*;
import java.time.ZoneId;
import java.nio.file.Files;
import javax.microedition.lcdui.Display;
import org.microemu.MIDletBridge;

final class LevelTests {
    static void client()throws Exception{
        var midlet=MIDletBridge.getCurrentMIDlet();
        var ui=new AutoMenu(midlet);ui.openLevels();
        var display=Display.getDisplay(midlet);
        for(int i=0;i<100&&!"Lên cấp".equals(display.getCurrent().getTitle());i++)Thread.sleep(20);
        check("Lên cấp".equals(display.getCurrent().getTitle()),"F8 menu");
        var session=new DesktopSession(ui,current(r));
        var l=session.levels;
        check(!l.enabled()&&LevelMenu.ids("1, 3 7",127,5).equals(List.of(1,3,7)),"default and ID parser");
        var draft=Data.copy(l.config);
        var rows=List.of(Map.of("minLevel",1,"maxLevel",49,"map",14,"zone",-1),Map.of("minLevel",50,"maxLevel",150,"map",15,"zone",2));
        section(draft,"progression").putAll(Map.of("enabled",true,"bands",rows));
        section(section(draft,"support"),"potion").put("monitor",true);
        section(draft,"points").put("autoPotential",true);section(section(draft,"points"),"potentialPlan").put("str",1);
        l.save(draft);
        check(!Files.readString(l.file).contains("account")&&new DesktopSession(ui,current(r)).levels.enabled(),"reload");
        var cfg=new Options(GRIND,14,true,10,1,0,1,2,"",ZoneId.of("UTC"));
        put("aM","cF",int.class,self,1);put("aM","Q",int[].class,self,new int[4]);
        put("cF","W",short.class,null,(short)14);put("cF","Y",byte.class,null,(byte)0);
        put("a","e",boolean.class,null,false);put("a","a",type("ca"),null,null);
        long now=System.currentTimeMillis();session.start(cfg,"",new char[0]);clear(queue);
        session.tick(now);session.tick(now+500);
        check(session.history().contains("POTION_LOW")&&packets().size()==1,"potions and single point command "+session.history()+" "+packets().size());
        put("aM","cF",int.class,self,0);put("aM","Q",int[].class,self,new int[]{1,0,0,0});
        session.tick(now+59000);check(!l.busy()&&session.history().contains("POINTS_SPENT"),"wait stable");
        session.tick(now+60000);check(l.busy()&&!ui.port.grindActive(),"stop before route");
        put("cF","W",short.class,null,(short)15);put("cF","Y",byte.class,null,(byte)2);
        session.tick(now+60500);check(ui.port.grindActive()&&session.history().contains("MAP_PROGRESSED"),"resume map");
        put("aM","cz",int.class,self,0);session.tick(now+61000);check(l.busy(),"lower on death");
        put("aM","cz",int.class,self,100);put("cF","W",short.class,null,(short)14);
        session.tick(now+62000);check(session.history().contains("MAP_LOWERED")&&ui.port.grindActive(),"lower after revive");
        var policy=new Progression();policy.restore(Data.object(Files.readString(l.locks)),now+63000);
        check(policy.selected(l.bands(),50,now+63000).map()==14,"persisted fallback");
        session.stop("done");
        ok("F8 B1 B2 B6 B7 saved settings, map/zone, point confirmation, no purchase, lower after revival");
        section(draft,"newCharacter").put("enabled",true);
        l.save(draft);put("aM","cw",int.class,self,10);session.start(cfg,"",new char[0]);
        check(Boolean.TRUE.equals(ui.port.mainQuestStatus().get("running")),"starter");
        put("aM","cw",int.class,self,20);session.tick(now+65000);session.tick(now+66000);
        check(ui.port.grindActive()&&session.history().contains("MAIN_QUEST_FINISHED"),"quest to grind");
        for(int i=0;i<=25;i++){
            put("aM","ar",long.class,self,1000L+i*100);
            session.tick(now+67000+i*5000L);
        }
        check(!((List<?>)l.stats.summary(l.server).get("rows")).isEmpty(),"EXP stats");
        session.stop("done");clear(queue);put("cF","W",short.class,null,(short)22);put("aM","cw",int.class,self,50);
        ok("F8 B5 B8 native main quest to grind, EXP window persisted");
        var cfgWatch=new Options(WATCH,14,true,10,1,0,0,0,"",ZoneId.of("UTC"));
        var f6=new StoneRoute.Settings(14,22,1,2,0,5000,4,2);
        put("cF","W",short.class,null,(short)14);
        section(draft,"progression").put("bands",List.of(Map.of("minLevel",45,"maxLevel",60,"map",16,"zone",-1)));
        l.save(draft);session.start(cfgWatch,"",new char[0]);
        long later=now+900000;
        for(int i=0;i<2;i++){
            ui.route.start(f6,StoneRoute.weapon(ui.inv.world()));ui.route.tick();
            session.tick(later);session.tick(later+60000);
            check(l.busy()&&!ui.port.grindActive(),"F6 yields to navigation");
            if(i==0){
                ui.route.stop();session.tick(later+61000);
                check(!ui.port.grindActive()&&!l.busy(),"manual F6 stop must cancel navigation");
            }else{
                put("cF","W",short.class,null,(short)16);
                session.tick(later+61000);ui.route.tick();
                check(ui.port.grindActive()&&ui.route.field()==16&&ui.route.active(),"F6 did not adopt new map");
            }
            later+=120000;
        }
        session.stop("done");clear(queue);put("cF","W",short.class,null,(short)22);
        ok("F8 and F6 share the new field and respect manual stop during travel");
    }
}
