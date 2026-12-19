package nso.farm;

import java.nio.file.*;
import java.util.*;
import nso.poc.common.Json;
import static nso.farm.DesktopSession.*;

/** Level controls share the session's one native task and yield to all forge phases. */
final class Leveling {
    private static final List<String> SECTIONS=List.of("progression","newCharacter","points","combat","equip");
    final DesktopSession session;
    final AutoMenu ui;
    final LegacyGamePort port;
    final LegacyAccess r;
    final StoneRoute route;
    final Path file,locks,template;
    final MapStats stats;
    final MobLevels mobs;
    final String server;
    private final LegacyProgression points;
    private final LegacyAutomation items;
    private final Progression planner=new Progression();
    Map<String,Object> config;
    private boolean stoneMove,stoneUse;
    private boolean savedPotential,savedSkill,owns,quest,questDone,low,pausedPoints,lowering,zoneSent;
    private long pointsSpent,lastEvent,questAt,moveAt,sampleAt;
    private int field,from,fromZone;
    private Progression.Band target;
    String status="";
    private static Map<String,Object> section(Map<String,Object> p,String name){return Data.section(p,name);}
    Map<String,Object> bands(){return section(config,"progression");}
    boolean enabled(){return Data.bool(bands(),"enabled");}
    boolean starter(){return enabled()&&Data.bool(section(config,"newCharacter"),"enabled");}
    boolean pendingItem(){return items.busy();}
    boolean waitingForRevive(){return target!=null&&lowering;}
    boolean busy(){return owns&&(target!=null||items.busy()||quest);}
    Leveling(DesktopSession parent,AutoMenu menu,String key)throws Exception{
        session=parent;ui=menu;port=menu.port;r=menu.r;route=menu.route;
        file=parent.root.resolve("level.json");locks=parent.root.resolve("level-state.json");
        server=UUID.nameUUIDFromBytes(key.substring(0,key.lastIndexOf('/')).getBytes(java.nio.charset.StandardCharsets.UTF_8)).toString();
        template=parent.root.getParent().resolve("catalog").resolve(server+"-progression.json");
        stats=new MapStats(parent.root);
        mobs=new MobLevels(r,menu.inv,parent.root.getParent().resolve("catalog").resolve(server+"-mob-levels.json"));points=new LegacyProgression(r);
        items=new LegacyAutomation(menu.inv,new LegacyObservation(menu.inv));
        items.stopBeforeUse(()->{stoneUse=route.active();port.deactivate();});
        var raw=Files.exists(file)?Data.object(Files.readString(file)):Map.<String,Object>of();
        config=validated(raw);
        if(Files.exists(locks))planner.restore(Data.object(Files.readString(locks)),System.currentTimeMillis());
    }
    static Map<String,Object> validated(Map<String,Object> raw){
        var p=Profiles.defaults("01");
        for(String name:SECTIONS)if(raw.containsKey(name))p.put(name,Data.copy(section(raw,name)));
        var support=section(p,"support");
        if(raw.containsKey("potion"))support.put("potion",Data.copy(section(raw,"potion")));
        if(raw.containsKey("onPotionLow"))support.put("onPotionLow",raw.get("onPotionLow"));
        section(p,"account").put("username","desktop");
        return Profiles.validate("01",p,Map.of(),Map.of(),Set.of("Bokken"));
    }
    void save(Map<String,Object> draft)throws Exception{
        if(session.active||route.active())throw new IllegalStateException("Dừng Farm đá và Vận hành 24/7 trước khi sửa");
        Map<String,Object> out=new LinkedHashMap<>();
        for(String name:SECTIONS)out.put(name,draft.get(name));
        for(String name:List.of("potion","onPotionLow"))out.put(name,section(draft,"support").get(name));
        var checked=validated(out);if(Data.bool(section(checked,"progression"),"enabled"))points.validateSkills(checked);
        for(var b:Progression.bands(section(checked,"progression"))){
            if(ui.inv.village(b.map())||b.fallbackMap()>=0&&ui.inv.village(b.fallbackMap()))
                throw new IllegalArgumentException("Không chọn làng làm bãi quái");
        }
        Data.save(file,Json.write(out));config=checked;
    }
    String[] names()throws Exception{
        String[] names=(String[])r.get("cF","bm",String[].class,null);
        return names==null?new String[0]:names;
    }
    int map()throws Exception{return (short)r.get("cF","W",short.class,null);}
    int zone()throws Exception{return (byte)r.get("cF","Y",byte.class,null);}
    private void persist()throws Exception{Data.save(locks,Json.write(planner.state()));}
    void begin(Options opts)throws Exception{
        field=opts.field();status="";low=false;questDone=false;
        if(!enabled()||opts.mode()==FAN)return;
        if(items.busy())throw new IllegalStateException("Kiểm tra đồ và mở lại JAR sau giao dịch chưa xác nhận");
        points.validateSkills(config);
        savedPotential=(boolean)r.get("aM","bZ",boolean.class,null);
        savedSkill=(boolean)r.get("aM","ca",boolean.class,null);owns=true;
        disableNativePoints();planner.resetObservation();
    }
    private void disableNativePoints()throws Exception{
        r.put("aM","bZ",boolean.class,null,false);r.put("aM","ca",boolean.class,null,false);
    }
    void end()throws Exception{
        if(!owns)return;
        cancel();owns=false;
        r.put("aM","bZ",boolean.class,null,savedPotential);r.put("aM","ca",boolean.class,null,savedSkill);
    }
    void cancel()throws Exception{
        if(quest)port.stopMainQuest();
        quest=false;target=null;stats.end("01");planner.resetObservation();
    }
    void activateGrind()throws Exception{
        if(owns){
            disableNativePoints();
            var w=ui.inv.world();
            if(starter()&&!questDone&&w.level()<Data.integer(section(config,"newCharacter"),"untilLevel",2,20)){
                if(needsSchool()){schoolStop();return;}
                port.startMainQuest(config);quest=true;questAt=System.currentTimeMillis();
                session.event("MAIN_QUEST_STARTED",Map.of());status="Nhiệm vụ đầu game";return;
            }
            var chosen=planner.selected(bands(),w.level(),System.currentTimeMillis());
            if(chosen!=null&&(ui.inv.village(field)||planner.isLocked(bands(),w.level(),System.currentTimeMillis())))field=chosen.map();
        }
        if(owns&&ui.inv.village(field))throw new IllegalStateException("Chưa có bãi cho cấp hiện tại");
        port.activate(config,false,field);status="Bãi "+field;
    }
    private boolean needsSchool()throws Exception{
        return Data.integer(section(config,"newCharacter"),"school",0,6)==0&&Boolean.TRUE.equals(port.mainQuestStatus().get("requiresSchool"));
    }
    private void schoolStop()throws Exception{
        session.event("SCHOOL_SELECTION_REQUIRED",Map.of());halt("Cần chọn phái trong Lên cấp trước khi tiếp tục");
    }
    private void halt(String message)throws Exception{
        session.pause();session.notice=message;status=message;
    }
    int safeField(int lv,int fallback,long now){
        if(!owns||!planner.isLocked(bands(),lv,now))return fallback;
        var b=planner.selected(bands(),lv,now);return b==null?fallback:b.map();
    }
    void lower(int lv,long now)throws Exception{
        if(!owns||items.busy()||target!=null||quest||!port.grindActive()){halt("Không có bãi an toàn để lùi");return;}
        var b=planner.lower(bands(),lv,map(),now);
        if(b==null){halt("Chưa có bãi thấp hơn");return;}
        persist();beginMove(b,true);
    }
    private void beginMove(Progression.Band b,boolean lower)throws Exception{
        from=map();fromZone=zone();target=b;lowering=lower;moveAt=-1;zoneSent=false;stoneMove=route.active();
        stats.end("01");port.deactivate();status=(lower?"Lùi về ":"Đến bãi ")+b.map();
    }
    private void move(int lv,long now)throws Exception{
        if(moveAt<0){
            moveAt=now;
            if(map()!=target.map())port.travel(target.map());
        }
        if(now-moveAt>=180000){
            planner.travelFailed(bands(),target,from,fromZone,now);persist();
            session.event("PROGRESSION_FAILED",Map.of("map",target.map()));halt("Quá hạn chuyển bãi");return;
        }
        if(map()!=target.map()||!port.followSettled(now))return;
        if(target.zone()>=0&&zone()!=target.zone()){
            if(!zoneSent){port.changeZone(target.zone());zoneSent=true;}
            return;
        }
        field=target.map();
        if(route.active())route.retarget(field);
        port.activate(config,false,field);planner.moved(now);persist();
        session.event(lowering?"MAP_LOWERED":"MAP_PROGRESSED",Map.of("from",from,"to",field,"level",lv));
        target=null;status="Bãi "+field+" · khu "+zone();
    }
    private void pointTick(long now)throws Exception{
        points.tick(config,now);var data=points.telemetry();
        long spent=((Number)data.get("pointsSpent")).longValue();
        if(spent>pointsSpent){session.event("POINTS_SPENT",Map.of("points",spent-pointsSpent));pointsSpent=spent;}
        if(!pausedPoints&&!((List<?>)data.get("pointsPaused")).isEmpty()){
            pausedPoints=true;session.event("POINTS_PAUSED",Map.of());session.notice="Chưa xác nhận cộng điểm. Đã ngưng loại điểm đó.";
        }
    }
    private void itemTick(long now,boolean grind)throws Exception{
        items.tick(config,now,grind);
        var state=items.telemetry();
        for(Object raw:(List<?>)state.get("events")){
            var e=Data.map(raw);long seq=((Number)e.get("seq")).longValue();if(seq<=lastEvent)continue;
            lastEvent=seq;session.event((String)e.get("code"),Map.of("item",e.get("item"),"result",e.get("result")));
        }
        if(!items.busy()&&Boolean.TRUE.equals(state.get("resumeRequired"))){
            items.activated();
            if(stoneUse&&!route.active())return;
            if(!"IDLE".equals(state.get("status"))){halt("Chưa xác nhận dùng đồ. Hãy kiểm tra túi.");return;}
            port.activate(config,false,route.active()?route.field():field);
        }
    }
    private int potions(LegacyInventory.World w,int kind){
        return w.bag().stream().filter(i->i.type()==kind&&i.level()<=w.level()&&(i.gender()==2||i.gender()==w.gender())).mapToInt(LegacyInventory.Item::count).sum();
    }
    private void sample(Object self,int hp,int lv,long now)throws Exception{
        if(now<sampleAt&&hp>0)return;
        sampleAt=now+5000;var w=ui.inv.world();
        var snap=Map.<String,Object>of("inGame",true,"level",lv,"exp",r.get("aM","ar",long.class,self),"yen",w.yen(),"hp",hp,"map",w.map(),
            "school",w.school(),"equipmentSignature",w.gear().stream().map(i->i.id()+"+"+i.upgrade()).toList().toString());
        stats.observe("01",server,snap,true,now,MapStats.fingerprint(config,snap,false),"Phái "+w.school());
        var support=section(config,"support");var pot=section(support,"potion");
        if(hp>0&&Data.bool(pot,"monitor")){
            int h=potions(w,16),m=potions(w,17);boolean warn=Math.min(h,m)<=Data.integer(pot,"lowBelow",0,100);
            if(warn&&!low){
                session.event("POTION_LOW",Map.of());session.notice="Còn "+h+" bình HP · "+m+" bình MP";
                if("STOP_GRIND".equals(support.get("onPotionLow")))halt(session.notice);
            }
            low=warn;
        }
    }
    void tick(Object self,int hp,int lv,long now)throws Exception{
        if(!owns)return;
        if(target!=null){
            if(stoneMove&&!route.active()){target=null;planner.resetObservation();status="Đã dừng Farm đá";return;}
            if(hp>0)move(lv,now);
            return;
        }
        if(quest){
            if(hp<=0)return;
            if(now-questAt>3*3600000L){halt("Nhiệm vụ đã chạy quá 3 giờ");return;}
            if(needsSchool()){schoolStop();return;}
            if(lv>=Data.integer(section(config,"newCharacter"),"untilLevel",2,20)||
               now-questAt>2000&&!Boolean.TRUE.equals(port.mainQuestStatus().get("running"))){
                port.stopMainQuest();quest=false;questDone=true;session.event("MAIN_QUEST_FINISHED",Map.of("level",lv));
                var b=planner.selected(bands(),lv,now);
                if(b==null&&ui.inv.village(field)){halt("Cần chọn bãi sau nhiệm vụ");return;}
                if(b!=null)beginMove(b,false);else activateGrind();
            }else pointTick(now);
            return;
        }
        if(items.busy()){if(hp>0)itemTick(now,false);return;}
        if(!port.grindActive()||route.active()&&route.step()!=StoneRoute.Step.FARM){stats.end("01");planner.resetObservation();return;}
        int here=map();if(here!=(route.active()?route.field():field)){stats.end("01");return;}
        sample(self,hp,lv,now);
        if(hp<=0||!port.grindActive()||!ui.inv.idle())return;
        var next=planner.dueWithZone(bands(),lv,here,zone(),now);
        if(next!=null){beginMove(next,false);return;}
        pointTick(now);
        if(Data.bool(section(config,"combat"),"autoLearn")||Data.bool(section(config,"equip"),"autoEquip"))itemTick(now,true);
    }
}
