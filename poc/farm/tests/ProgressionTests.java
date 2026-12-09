package nso.farm;

import java.nio.file.*;
import java.util.*;
import java.util.concurrent.atomic.*;
import nso.poc.common.Json;

/** Plan B: pure policy, persisted measurements, real fake-worker UDS and daemon sequencing. */
public final class ProgressionTests {
    static int pass;
    static void check(boolean ok,String why){if(!ok)throw new AssertionError(why);}
    interface Test {void run()throws Exception;}
    static void test(String title,Test run)throws Exception{run.run();System.out.println("PASS "+title);pass++;}
    static void rejects(String code,Test run)throws Exception{try{run.run();throw new AssertionError("accepted "+code);}catch(IllegalArgumentException|IllegalStateException e){check(e.getMessage().contains(code),"expected "+code+" got "+e);}}
    static Map<String,Object> band(int min,int max,int map){return new LinkedHashMap<>(Map.of("minLevel",min,"maxLevel",max,"map",map,"zone",-1));}
    static Map<String,Object> profile(){var p=Profiles.defaults("01");Data.section(p,"account").put("username","fixture");Data.section(p,"progression").putAll(Map.of("enabled",true,"bands",new ArrayList<>(List.of(band(1,49,1),band(50,100,2),band(101,150,3)))));return p;}
    static Map<String,Object> validate(Map<String,Object> p){return Profiles.validate("01",p,Map.of(),Map.of(),Set.of("Bokken"));}
    static Map<String,Object> status(SlotManager m){return Data.map(m.statuses().get(0));}
    static Map<String,Object> snapshot(SlotManager m){return Data.section(status(m),"snapshot");}
    static void ticks(SlotManager m,int n){for(int i=0;i<n;i++)m.tick();}
    public static void main(String[] args)throws Exception {
        test("migration keeps old behavior; strict bands, points and skills reject invalid input",()->{
            var old=Profiles.defaults("01");Data.section(old,"account").put("username","fixture");old.remove("progression");old.remove("equip");old.remove("newCharacter");Data.section(old,"combat").remove("skillBar");Data.section(old,"combat").remove("autoLearn");Data.section(old,"support").remove("autoBuyPotion");Data.section(old,"points").remove("potentialPlan");
            var p=validate(old);check(!Data.bool(Data.section(p,"progression"),"enabled")&&((List<?>)Data.section(p,"combat").get("skillBar")).isEmpty(),"changed default");
            p=profile();Data.section(p,"progression").put("bands",List.of(band(1,10,1),band(10,20,2)));var overlap=p;rejects("PROGRESSION_BAND_OVERLAP",()->validate(overlap));
            for(var bad:List.of(band(0,10,1),band(10,9,1),band(1,151,1),band(1,2,-1),band(1,2,256),new LinkedHashMap<>(Map.of("minLevel",1,"maxLevel",2,"map",1,"zone",30)))){var invalid=profile();Data.section(invalid,"progression").put("bands",List.of(bad));rejects("PROGRESSION_BAND_INVALID",()->validate(invalid));}
            var many=profile();Data.section(many,"progression").put("bands",Collections.nCopies(31,band(1,2,1)));rejects("PROGRESSION_BAND_INVALID",()->validate(many));
            var typo=profile();Data.section(typo,"progression").put("targetMap",4);rejects("UNKNOWN_SETTING",()->validate(typo));
            var fan=profile();fan.put("role","BUFFER");rejects("PROGRESSION_GRINDER_ONLY",()->validate(fan));
            var lower=profile();Data.section(lower,"progression").put("enabled",false);Data.section(lower,"support").put("onDeathLimit","LOWER_MAP");rejects("PROGRESSION_REQUIRED",()->validate(lower));
            var potential=profile();Data.section(potential,"points").put("autoPotential",true);rejects("POTENTIAL_PLAN_REQUIRED",()->validate(potential));
            var skills=profile();Data.section(skills,"combat").put("skillBar",List.of(1,1));rejects("INVALID_SKILL_BAR",()->validate(skills));
            var unsupported=profile();Data.section(unsupported,"support").put("autoBuyPotion",true);rejects("UNSUPPORTED_POTION_SETTING",()->LegacyBridge.validateActivation(unsupported));
            Data.section(unsupported,"support").put("autoBuyPotion",false);Data.section(unsupported,"equip").put("autoEquip",true);rejects("UNSUPPORTED_AUTO_EQUIP",()->LegacyBridge.validateActivation(unsupported));
        });
        test("level stability, non-overlap boundaries, ten-minute cooldown and two-hour cascading locks",()->{
            var cfg=Data.section(profile(),"progression");var policy=new Progression();
            check(policy.due(cfg,50,1,0)==null&&policy.due(cfg,50,1,59_999)==null,"moved before stability");
            check(policy.due(cfg,51,1,60_000)==null&&policy.due(cfg,51,1,119_999)==null,"level jitter");
            check(policy.due(cfg,51,1,120_000).map()==2,"stable level did not select band");policy.moved(120_000);
            check(policy.due(cfg,110,2,180_000)==null&&policy.due(cfg,110,2,719_999)==null,"cooldown");check(policy.due(cfg,110,2,720_000).map()==3,"cooldown did not expire");
            var lowered=policy.lower(cfg,110,3,730_000);check(lowered.map()==2&&policy.selected(cfg,110,730_001).map()==2,"fallback not locked");
            check(policy.lower(cfg,110,2,740_000).map()==1&&policy.selected(cfg,110,740_001).map()==1,"second lowering did not cascade");
            var restored=new Progression();restored.restore(Data.copy(policy.state()),740_002);check(restored.selected(cfg,110,740_003).map()==1,"restart lost locks");check(restored.selected(cfg,110,7_930_000).map()==3,"lock did not expire");
            var fallbackCfg=Data.copy(cfg);var row=Data.map(((List<?>)fallbackCfg.get("bands")).get(2));row.put("fallbackMap",8);var custom=new Progression();check(custom.lower(fallbackCfg,110,3,0).map()==8&&custom.selected(fallbackCfg,110,100).map()==8,"explicit fallback");
            check(custom.selected(cfg,151,100)==null&&custom.selected(cfg,0,100)==null,"out-of-band guessed destination");
        });
        test("quest return target follows a changed band and explicit return map takes precedence",()->{
            var quest=new DailyQuestController();quest.start("MANUAL",2,3,100_000);quest.started(100_000);
            quest.tick(Map.of("map",22,"daily",Map.of("running",true)),101_000);
            quest.returnTo(3,-1);var action=quest.tick(Map.of("map",22,"daily",Map.of("running",false)),102_000);
            check(action.kind()==DailyQuestController.Kind.TRAVEL&&action.value()==3,"quest ignored updated band");
            var p=profile();Data.section(p,"daily").put("returnMap",9);check(Data.integer(Data.section(validate(p),"daily"),"returnMap",-1,255)==9,"explicit map lost");
        });
        test("map statistics: independent windows, median, time-weighted death rate and persistence",()->{
            Path root=Files.createTempDirectory("nso-mapstats");var stats=new MapStats(root);
            stats.add("Bokken",2,46,100,120,1);stats.add("Bokken",2,46,10000,120,0);stats.add("Bokken",2,46,300,240,1);stats.add("Bokken",3,46,900,120,0);
            var rows=(List<?>)new MapStats(root).summary("Bokken").get("rows");var row=rows.stream().map(Data::map).filter(r->((Number)r.get("map")).intValue()==2).findFirst().orElseThrow();
            check(((Number)row.get("expPerHour")).longValue()==300&&((Number)row.get("minutes")).doubleValue()==8&&((Number)row.get("deathsPerHour")).doubleValue()==15,"bad stats "+row);
            check(MapStats.band(1)==1&&MapStats.band(5)==1&&MapStats.band(6)==6&&MapStats.band(150)==146,"five-level boundaries");
            var live=new MapStats(root);for(int i=0;i<=24;i++)live.observe("01","Bokken",Map.of("inGame",true,"map",4,"level",50,"exp",i*10L,"yen",0,"hp",i==12?0:100),true,i*5000L);
            var measured=((List<?>)live.summary("Bokken").get("rows")).stream().map(Data::map).filter(r->((Number)r.get("map")).intValue()==4).findFirst().orElseThrow();check(((Number)measured.get("minutes")).doubleValue()==2,"sliding windows double-counted");
            live.observe("01","Bokken",Map.of("inGame",true,"map",4,"level",50,"exp",9999,"yen",0),false,125_000);check(((Number)measured.get("minutes")).doubleValue()==2,"quest included");
        });
        test("fake worker: stable level travels, selects zone, reactivates new target and quest returns to current band",()->{
            AtomicLong now=new AtomicLong(100_000);Path root=Files.createTempDirectory("nso-progress");Path work=Path.of(nso.poc.common.Platform.runtimeRoot()+"/progress-"+UUID.randomUUID().toString().substring(0,6));Map<String,ProcessWorker> workers=new HashMap<>();
            try(var m=new SlotManager(root,id->{var w=new ProcessWorker(work.resolve(id),true);workers.put(id,w);return w;},new Secrets.Memory(),true,now::get)) {
                var p=profile();Data.map(((List<?>)Data.section(p,"progression").get("bands")).get(1)).put("zone",3);m.save("01",p);m.start("01");m.tick();
                now.addAndGet(59_999);m.tick();check(((Number)snapshot(m).get("map")).intValue()==1,"early travel");
                now.incrementAndGet();ticks(m,5);check(((Number)snapshot(m).get("map")).intValue()==2&&((Number)snapshot(m).get("zone")).intValue()==3&&((Number)snapshot(m).get("targetMap")).intValue()==2,"new grind target "+snapshot(m));
                check(m.events("01",0).stream().filter(e->"MAP_PROGRESSED".equals(e.get("code"))).count()==1,"event repeated");
                workers.get("01").request(Map.of("cmd","simulate","dailyStepMs",10));m.daily("01","start");now.addAndGet(5000);m.tick();m.tick();Thread.sleep(240);m.tick();ticks(m,4);
                check(((Number)snapshot(m).get("map")).intValue()==2&&((Number)snapshot(m).get("zone")).intValue()==3,"quest returned elsewhere "+snapshot(m));
                m.saveProgressionTemplate("Bokken",Data.section(m.profile("01"),"progression"));check(((List<?>)m.progressionTemplate("Bokken").get("bands")).size()==3,"template roundtrip");rejects("UNKNOWN_SERVER",()->m.progressionTemplate("../bad"));
                check(Files.exists(root.resolve("catalog/Bokken-progression.json")),"template location");
            }
        });
        test("failed travel never activates at the wrong map; app control pauses progression",()->{
            AtomicLong now=new AtomicLong(100_000);AtomicInteger applied=new AtomicInteger(),travel=new AtomicInteger();AtomicBoolean up=new AtomicBoolean();
            Worker worker=new Worker(){public void start(){up.set(true);}public boolean alive(){return up.get();}public void close(){up.set(false);}
                public Map<String,Object> request(Map<String,Object> cmd){
                    if("applyConfig".equals(cmd.get("cmd")))applied.incrementAndGet();
                    if("travel".equals(cmd.get("action")))travel.incrementAndGet();
                    return Map.of("result","snapshot".equals(cmd.get("cmd"))?Map.of("inGame",true,"hp",100,"level",50,"map",1,"zone",0):Map.of("buffActive",false));
                }};
            var secrets=new Secrets.Memory();secrets.put("slot-01","fixture".toCharArray());
            try(var m=new SlotManager(Files.createTempDirectory("nso-progress-app"),id->worker,secrets,false,now::get,p->{})) {
                m.save("01",profile());m.start("01");m.tick();m.app("01",Map.of("op","control","enabled",true));
                now.addAndGet(100_000);m.tick();check(travel.get()==0&&applied.get()==1,"progression ran behind app");
                m.app("01",Map.of("op","control","enabled",false));m.tick();now.addAndGet(60_000);m.tick();m.tick();check(travel.get()==1,"travel command missing");
                int activations=applied.get();now.addAndGet(SlotManager.PROGRESSION_TRAVEL_MS+1);m.tick();
                check("RUNNING".equals(status(m).get("state"))&&"".equals(status(m).get("error")),"travel timeout stopped the slot "+status(m));
                check(applied.get()==activations&&m.events("01",0).stream().noneMatch(e->"MAP_PROGRESSED".equals(e.get("code"))),"failed route reported success");
                check(m.events("01",0).stream().anyMatch(e->"PROGRESSION_FAILED".equals(e.get("code"))),"failure event");
                m.tick();check(applied.get()==activations+1,"grinding not re-activated where it stands");
                now.addAndGet(30*60_000);ticks(m,3);check(travel.get()==1,"locked band retried within two hours: "+travel.get());
                now.addAndGet(Progression.LOCK_MS);ticks(m,3);check(travel.get()==2,"band not retried after the lock: "+travel.get());
            }
        });
        test("a blocked level-up route walks back and locks the band; a blocked way back grinds in place",()->{
            for(boolean homeReachable:List.of(true,false)) {
                AtomicLong now=new AtomicLong(100_000);AtomicInteger map=new AtomicInteger(1);AtomicReference<Object> target=new AtomicReference<>();AtomicBoolean up=new AtomicBoolean();List<Integer> travels=new ArrayList<>();
                Worker worker=new Worker(){public void start(){up.set(true);}public boolean alive(){return up.get();}public void close(){up.set(false);}
                    public Map<String,Object> request(Map<String,Object> cmd){
                        if("applyConfig".equals(cmd.get("cmd")))target.set(cmd.get("targetMap"));
                        if("travel".equals(cmd.get("action"))){int to=((Number)cmd.get("map")).intValue();travels.add(to);map.set(to==1&&homeReachable?1:3);}
                        return Map.of("result","snapshot".equals(cmd.get("cmd"))?Map.of("inGame",true,"hp",100,"level",50,"map",map.get(),"zone",0):Map.of("buffActive",false));
                    }};
                var secrets=new Secrets.Memory();secrets.put("slot-01","fixture".toCharArray());
                Path root=Files.createTempDirectory("nso-progress-back");
                try(var m=new SlotManager(root,id->worker,secrets,false,now::get,p->{})) {
                    m.save("01",profile());m.start("01");m.tick();now.addAndGet(60_000);m.tick();m.tick();
                    check(travels.equals(List.of(2))&&map.get()==3,"fixture did not get stuck en route "+travels);
                    now.addAndGet(SlotManager.PROGRESSION_TRAVEL_MS+1);m.tick();m.tick();
                    check(travels.equals(List.of(2,1)),"no walk back to the map it left: "+travels);
                    if(homeReachable) {
                        m.tick();
                        check(Integer.valueOf(1).equals(target.get())&&m.events("01",0).stream().anyMatch(e->"PROGRESSION_RETURNED".equals(e.get("code"))),"not grinding back home "+target.get());
                    }else {
                        now.addAndGet(SlotManager.PROGRESSION_TRAVEL_MS+1);m.tick();m.tick();
                        check(Integer.valueOf(3).equals(target.get()),"blocked way back did not grind in place: "+target.get());
                        check(m.events("01",0).stream().filter(e->"PROGRESSION_FAILED".equals(e.get("code"))).count()==2,"both failures reported");
                    }
                    check("RUNNING".equals(status(m).get("state")),"slot stopped "+status(m));
                    var state=Data.object(Files.readString(root.resolve("progression-state.json")));
                    check(Data.map(Data.map(state.get("01")).get("locks")).size()==1,"band lock not persisted "+state);
                }
            }
        });
        test("a failed MAP_LOWERED route has no safe destination: grinding stops, the slot keeps running",()->{
            AtomicLong now=new AtomicLong(100_000);AtomicInteger hp=new AtomicInteger(100);AtomicBoolean up=new AtomicBoolean();
            Worker worker=new Worker(){public void start(){up.set(true);}public boolean alive(){return up.get();}public void close(){up.set(false);}
                public Map<String,Object> request(Map<String,Object> cmd){
                    return Map.of("result","snapshot".equals(cmd.get("cmd"))?Map.of("inGame",true,"hp",hp.get(),"level",50,"map",2,"zone",0):Map.of("buffActive",false));
                }};
            var secrets=new Secrets.Memory();secrets.put("slot-01","fixture".toCharArray());
            try(var m=new SlotManager(Files.createTempDirectory("nso-lower-fail"),id->worker,secrets,false,now::get,p->{})) {
                var p=profile();Data.section(p,"support").putAll(Map.of("deathLimitPerHour",1,"onDeathLimit","LOWER_MAP"));m.save("01",p);m.start("01");m.tick();now.addAndGet(60_000);m.tick();
                hp.set(0);m.tick();hp.set(100);m.tick();check("PROGRESSION_TRAVELLING".equals(status(m).get("reason")),"did not start lowering "+status(m));
                now.addAndGet(SlotManager.PROGRESSION_TRAVEL_MS+1);m.tick();m.tick();
                check("RUNNING".equals(status(m).get("state"))&&"DEATH_LIMIT".equals(status(m).get("reason"))&&Boolean.TRUE.equals(status(m).get("grindStopped")),"not stopped safely "+status(m));
                check(m.events("01",0).stream().anyMatch(e->"PROGRESSION_FAILED".equals(e.get("code"))&&"MAP_LOWERED".equals(Data.map(e.get("detail")).get("result"))),"failure event");
            }
        });
        test("fake worker: death lowers once, persists locks, restarts without automatic start",()->{
            AtomicLong now=new AtomicLong(1_000_000);Path root=Files.createTempDirectory("nso-lower");Path work=Path.of(nso.poc.common.Platform.runtimeRoot()+"/lower-"+UUID.randomUUID().toString().substring(0,6));Map<String,ProcessWorker> workers=new HashMap<>();
            SlotManager.Factory factory=id->{var w=new ProcessWorker(work.resolve(id),true);workers.put(id,w);return w;};
            try(var m=new SlotManager(root,factory,new Secrets.Memory(),true,now::get)) {
                var p=profile();Data.section(p,"support").putAll(Map.of("deathLimitPerHour",1,"onDeathLimit","LOWER_MAP"));m.save("01",p);m.start("01");m.tick();now.addAndGet(60_000);ticks(m,4);
                workers.get("01").request(Map.of("cmd","simulate","hp",0));m.tick();workers.get("01").request(Map.of("cmd","simulate","hp",100));ticks(m,4);
                check(((Number)snapshot(m).get("map")).intValue()==1,"did not lower "+snapshot(m));check(m.events("01",0).stream().filter(e->"MAP_LOWERED".equals(e.get("code"))).count()==1,"lower event");
            }
            try(var m=new SlotManager(root,factory,new Secrets.Memory(),true,now::get)) {
                check(!Boolean.TRUE.equals(status(m).get("desired")),"restart started slot");m.start("01");m.tick();now.addAndGet(700_000);ticks(m,4);check(((Number)snapshot(m).get("map")).intValue()==1,"restart ignored two-hour lock");
            }
        });
        test("fake worker: main quest reaches cap then returns to progression and remains completed after restart",()->{
            AtomicLong now=new AtomicLong(100_000);Path root=Files.createTempDirectory("nso-mainquest");Path work=Path.of(nso.poc.common.Platform.runtimeRoot()+"/mainquest-"+UUID.randomUUID().toString().substring(0,6));Map<String,ProcessWorker> workers=new HashMap<>();SlotManager.Factory factory=id->{var w=new ProcessWorker(work.resolve(id),true);workers.put(id,w);return w;};
            try(var m=new SlotManager(root,factory,new Secrets.Memory(),true,now::get)) {
                var p=profile();Data.section(p,"newCharacter").putAll(Map.of("enabled",true,"untilLevel",20));m.save("01",p);m.start("01");m.tick(); // default fake level 50: first mark complete, then reset config while stopped
                m.stop("01");Data.section(p,"newCharacter").put("untilLevel",19);m.save("01",p);m.start("01");m.tick();workers.get("01").request(Map.of("cmd","simulate","level",10));
                // reconfigure resets completed flag, but retains the running fake worker
                Data.section(p,"newCharacter").put("untilLevel",20);m.save("01",p);m.tick();check(Boolean.TRUE.equals(Data.section(snapshot(m),"mainQuest").get("running"))==false,"snapshot precedes start");m.tick();check(Boolean.TRUE.equals(Data.section(snapshot(m),"mainQuest").get("running")),"main task not started");
                workers.get("01").request(Map.of("cmd","simulate","level",20));ticks(m,4);check(Boolean.TRUE.equals(status(m).get("mainQuestDone"))&&"IDLE".equals(Data.section(status(m),"mainQuest").get("phase")),"main task not handed back "+status(m));
                check(m.events("01",0).stream().anyMatch(e->"MAIN_QUEST_FINISHED".equals(e.get("code"))),"missing completion");
            }
            try(var m=new SlotManager(root,factory,new Secrets.Memory(),true,now::get)){check(Boolean.TRUE.equals(status(m).get("mainQuestDone")),"main quest completion lost");}
        });
        System.out.println("TOTAL pass="+pass+" fail=0");
    }
}
