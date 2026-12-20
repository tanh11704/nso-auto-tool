package nso.farm;

import java.nio.file.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

public final class VisitTests {
    static int pass;
    static void check(boolean b,String reason){if(!b)throw new AssertionError(reason);}
    static void ok(String s){pass++;System.out.println("PASS "+s);}
    static Map<String,Object> profile(String id,String name,boolean buffer) {
        var p=Profiles.defaults(id);p.put("role",buffer?"BUFFER":"GRINDER");
        var a=Data.section(p,"account");a.put("username","fixture-"+id);a.put("characterName",name);
        if(buffer){var b=Data.section(p,"buff");b.put("targetName","fighter");b.put("returnAfterBuff",true);b.put("targetSlots",List.of("02"));}
        return p;
    }
    static Map<String,Object> position(){return Data.object("{\"inGame\":true,\"characterName\":\"fighter\",\"characterId\":43,\"map\":15,\"zone\":7,\"selfX\":900,\"selfY\":200,\"hp\":100,\"maxHp\":100,\"password\":\"must-not-forward\"}");}
    public static void main(String[] args)throws Exception {
        var safety=new BuffVisitController();
        safety.home(new FollowController.Target("home",41,1,10,10));
        safety.update(true,true,true,false,0);
        check(!safety.retreat(50,100,50)&&safety.canCast(),"threshold");
        check(safety.retreat(49,100,50)&&!safety.canCast(),"must break off at low HP");
        check(safety.update(false,true,true,false,1).equals("BUFF_RETURNING"),"retreat");
        check(safety.update(true,true,false,false,2).equals("BUFF_HOME"),"home");
        var repeatDeath=new BuffRecovery();
        repeatDeath.tick(false,true,false,30,0);
        check(repeatDeath.tick(false,true,false,30,30000)==BuffRecovery.Action.VILLAGE,"first death");
        repeatDeath.requested(30000);
        check(repeatDeath.tick(true,true,false,30,31000)==BuffRecovery.Action.HOME,"village acknowledged");
        check(repeatDeath.tick(false,true,false,30,41000)==BuffRecovery.Action.WAIT,"died returning");
        check(repeatDeath.tick(false,true,false,30,70999)==BuffRecovery.Action.WAIT,"new grace period");
        check(repeatDeath.tick(false,true,false,30,71000)==BuffRecovery.Action.VILLAGE,"second death blocked");
        repeatDeath.requested(71000);
        check(repeatDeath.tick(false,true,false,30,72000)==BuffRecovery.Action.WAIT,"duplicate request");
        ok("Fan can revive again after dying before reaching the zone pole");
        var recovery=new BuffRecovery();
        check(recovery.tick(false,true,false,30,0)==BuffRecovery.Action.WAIT,"self revive too early");
        check(recovery.tick(false,true,false,30,30_000)==BuffRecovery.Action.VILLAGE,"missing village");recovery.requested(30_000);
        check(recovery.tick(false,true,false,30,90_000)==BuffRecovery.Action.WAIT&&recovery.failed(),"repeat village or missing failure");
        check(recovery.tick(true,true,false,30,91_000)==BuffRecovery.Action.HOME,"no home return");
        check(recovery.tick(true,true,true,30,92_000)==BuffRecovery.Action.READY&&!recovery.recovering(),"buff did not resume");
        check(recovery.tick(false,false,false,30,93_000)==BuffRecovery.Action.WAIT&&recovery.tick(false,false,false,30,193_000)==BuffRecovery.Action.WAIT,"disabled self revive sent village");
        ok("Fan self recovery waits, requests once, reports failure, returns home and releases buff scheduling");
        var home=new FollowController.Target("home",15,5,100,100);var v=new BuffVisitController();
        check(v.update(true,true,true,false,0).equals("WAITING_ZONE_POLE"),"left without home");v.home(home);
        check(v.update(true,true,false,false,0).equals("BUFF_WAITING_READY")&&!v.canCast(),"left on cooldown");
        check(v.update(true,false,true,false,1).equals("WAITING_SHARED_TARGET"),"left without location");ok("station waits for an anchor, fresh target and a ready affordable skill");
        check(v.update(true,true,true,false,2).equals("BUFF_OUTBOUND")&&v.canCast(),"no outbound");v.cast(1010);
        check(!v.allowed(1010)&&v.allowed(1067),"trip repeated a skill");
        check(v.update(false,true,true,false,3).equals("BUFF_OUTBOUND"),"did not finish burst");v.cast(1067);
        check(v.update(false,true,false,false,4).equals("BUFF_RETURNING")&&!v.canCast(),"did not return after burst");
        check(v.update(true,true,true,true,5).equals("BUFF_RETURNING"),"declared arrived while travelling");
        check(v.update(true,true,true,false,6).equals("BUFF_HOME")&&v.allowed(1010),"did not restore home");ok("one cast per skill per trip, then return; no cast on the way home");
        v.update(true,true,true,false,10);check(v.update(false,false,true,false,11).equals("BUFF_RETURNING"),"lost target ignored");
        v.update(true,false,false,false,12);v.update(true,true,true,false,20);
        check(v.update(false,true,true,false,90020).equals("BUFF_RETURNING"),"trip deadline ignored");
        v.reset();v.home(home);v.home(new FollowController.Target("bad",1,1,1,1));check(v.home().equals(home),"home overwritten while away");ok("lost target and trip timeout return to the immutable home");
        var f=new FollowController();var c=new FollowController.Context(true,true,false,15,5,15,100,100,"fighter",null,100,100,30);
        var target=new FollowController.Target("fighter",15,27,900,200);var action=f.known(c,target,0);
        check(action.kind()==FollowController.Kind.ZONE&&action.first()==27,"searched instead of direct route");
        check(f.known(c,null,20000).reason().equals("WAITING_SHARED_TARGET"),"scanned without managed target");
        action=f.known(c,new FollowController.Target("fighter",14,2,900,200),20001);
        check(action.kind()==FollowController.Kind.MAP&&action.first()==14,"ignored new map");ok("managed navigation chooses the advertised zone/map directly and never scans when unavailable");
        var scheduler=new SkillScheduler();var cfg=Data.section(profile("01","fan",true),"buff");cfg.put("skills",List.of(10,67));
        var skills=List.of(new SkillScheduler.Skill(10,1010,"one",2,5,10000,10,10,0),new SkillScheduler.Skill(67,1067,"two",2,5,10000,10,10,0));
        var far=new SkillScheduler.Context(true,6,100,100,100,100,100,new SkillScheduler.Target(43,"fighter",900,200,true,true));
        check(scheduler.preview(skills,cfg,far,1).skill().id()==10,"no ready navigation skill");
        check(scheduler.choose(skills,cfg,far,1).reason().equals("WAITING_SKILL_RANGE"),"preview bypassed cast range");
        var near=new SkillScheduler.Context(true,6,100,100,100,100,100,new SkillScheduler.Target(43,"fighter",100,100,true,true));
        check(scheduler.choose(skills,cfg,near,1).skill().id()==10,"preview consumed cursor");scheduler.sent(1);
        check(scheduler.preview(skills,cfg,far,2).skill().id()==67&&scheduler.choose(skills,cfg,near,2).reason().equals("CAST_INTERVAL"),"preview changed global interval");
        var poor=new SkillScheduler.Context(true,6,100,31,100,100,100,near.target());check(scheduler.preview(skills,cfg,poor,2000).reason().equals("RECOVERING_MP"),"left without reserve");ok("readiness preview preserves cast cursor, interval, real range and MP reserve");
        var fan=profile("01","fan",true);var fighter=profile("02","fighter",false);var snap=position();
        var peers=new HashMap<String,SharedTargets.Peer>();peers.put("02",new SharedTargets.Peer(fighter,snap,1000,true));
        Data.section(fan,"buff").put("targetSlot","02");
        var hint=SharedTargets.resolve("01",fan,peers,2000);check(Data.bool(hint,"available")&&hint.get("zone").equals(7L),"missing fresh position");
        check(!hint.containsKey("password")&&!hint.containsKey("username")&&!hint.containsKey("account"),"forwarded account data");
        check(!Data.bool(SharedTargets.resolve("01",fan,peers,6001),"available"),"stale hint accepted");
        check(!Data.bool(SharedTargets.resolve("01",fan,peers,999),"available"),"future hint accepted");
        peers.put("02",new SharedTargets.Peer(fighter,snap,1000,false));check(!Data.bool(SharedTargets.resolve("01",fan,peers,2000),"available"),"offline peer still available");ok("shared hints expire after five seconds, stop immediately and whitelist position fields");
        Data.section(fan,"buff").put("targetSlot","");peers.put("02",new SharedTargets.Peer(fighter,snap,1000,true));
        check(Data.bool(SharedTargets.resolve("01",fan,peers,2000),"available"),"name auto-discovery failed");
        peers.put("03",new SharedTargets.Peer(profile("03","fighter",false),snap,1000,true));check(!Data.bool(SharedTargets.resolve("01",fan,peers,2000),"available"),"ambiguous name used");
        peers.clear();Data.section(fighter,"account").put("server","Tessen");peers.put("02",new SharedTargets.Peer(fighter,snap,1000,true));
        check(!Data.bool(SharedTargets.resolve("01",fan,peers,2000),"available"),"cross-server position used");ok("same-server name discovery refuses ambiguous and cross-server characters");
        var old=Profiles.defaults("01");for(String key:List.of("targetSlot","targetSlots","returnAfterBuff","anchorMode"))Data.section(old,"buff").remove(key);
        Data.section(old,"account").put("username","fixture");var migrated=Profiles.validate("01",old,Map.of(),Map.of(),Set.of("Bokken"));
        check(!Data.bool(Data.section(migrated,"buff"),"returnAfterBuff"),"old profile changed behaviour");
        check(BuffPolicy.decide(fan,Map.of("inGame",true),Map.of("inGame",false),false).buffActive(),"station disabled before return");ok("old profiles retain behaviour; visit automation remains enabled while target is away");
        var configured=profile("01","fan",true);var destination=profile("02","fighter",false);
        Profiles.validate("01",configured,Map.of("02",destination),Map.of(),Set.of("Bokken","Tessen"));
        var legacy=Data.copy(configured);var settings=Data.section(legacy,"buff");
        for(String key:List.of("skillOrder","perTarget","selfBuff","selfSkills","grindWhenIdle","idleGrindRange","followMaxSearchesPerHour"))settings.remove(key);
        settings.put("farBuff",true);settings.put("returnAfterBuff",false);
        var upgraded=Profiles.validate("01",legacy,Map.of("02",destination),Map.of(),Set.of("Bokken"));
        var merged=Data.section(upgraded,"buff");
        check(Profiles.buffTrips(upgraded)&&"ROUND_ROBIN".equals(merged.get("skillOrder"))&&!Data.bool(merged,"selfBuff")&&Data.integer(merged,"followMaxSearchesPerHour",0,3600)==20,"D migration");
        merged.put("perTarget",Map.of("02",List.of(67,10)));
        Profiles.validate("01",upgraded,Map.of("02",destination),Map.of(),Set.of("Bokken"));
        merged.put("perTarget",Map.of("03",List.of(67)));
        try{Profiles.validate("01",upgraded,Map.of("02",destination),Map.of(),Set.of("Bokken"));throw new AssertionError("unselected override");}
        catch(IllegalArgumentException ex){check(ex.getMessage().equals("BUFF_TARGET_SLOT_NOT_SELECTED"),ex.toString());}
        ok("Plan D migration, automatic far trips and selected slots only");
        for(String mode:List.of("self","missing","server","duplicate","type")) {
            var invalid=Data.copy(configured);var other=Data.copy(destination);
            if(mode.equals("self"))Data.section(invalid,"buff").put("targetSlots",List.of("01"));
            if(mode.equals("missing"))Data.section(invalid,"buff").put("targetSlots",List.of("03"));
            if(mode.equals("server"))Data.section(other,"account").put("server","Tessen");
            if(mode.equals("duplicate"))Data.section(invalid,"buff").put("targetSlots",List.of("02","02"));
            if(mode.equals("type"))Data.section(invalid,"buff").put("targetSlots",List.of(2));
            try{Profiles.validate("01",invalid,Map.of("02",other),Map.of(),Set.of("Bokken","Tessen"));throw new AssertionError("accepted target "+mode);}
            catch(IllegalArgumentException expected){check(expected.getMessage().startsWith("BUFF_"),"wrong target rejection");}
        }
        ok("explicit peer validation refuses self, missing slot, wrong server, duplicate and non-string slots");
        multiTargetTests();
        integration();
        assignmentIntegration();
        {
            var fx=new BuffEffects();java.util.function.Function<int[],List<Map<String,Object>>> list=vals->{List<Map<String,Object>> out=new ArrayList<>();for(int i=0;i+1<vals.length;i+=2)out.add(Map.of("template",vals[i],"remaining",vals[i+1],"length",300));return out;};
            fx.sent("02:43",10,1000,list.apply(new int[]{5,100}));fx.observe("02:43",list.apply(new int[]{5,99,9,299}),2000);
            check(fx.bindings().isEmpty()&&fx.tentative().equals(Map.of(10,9)),"one observation must stay tentative: "+fx.bindings()+fx.tentative());
            fx.sent("02:43",10,20_000,list.apply(new int[]{5,80,9,280}));fx.observe("02:43",list.apply(new int[]{5,79,9,299}),21_000);
            check(fx.bindings().equals(Map.of(10,9)),"refresh (remaining jumped up) did not confirm: "+fx.bindings());
            fx.sent("02:43",67,30_000,list.apply(new int[]{9,290}));fx.sent("02:43",72,31_500,list.apply(new int[]{9,290}));
            fx.observe("02:43",list.apply(new int[]{9,289,11,297}),32_000);check(fx.tentative().getOrDefault(67,-1)==-1,"paired before every send's effect arrived");
            fx.observe("02:43",list.apply(new int[]{9,288,11,296,12,299}),33_000);
            check(fx.tentative().get(67)==11&&fx.tentative().get(72)==12,"sends not paired in application order: "+fx.tentative());
            fx.sent("02:43",67,50_000,list.apply(new int[]{9,270,11,280,12,282}));fx.sent("02:43",72,51_500,list.apply(new int[]{9,270,11,279,12,281}));
            fx.observe("02:43",list.apply(new int[]{9,269,11,298,12,300}),52_500);
            check(fx.bindings().get(67)==11&&fx.bindings().get(72)==12,"two-skill trip not confirmed: "+fx.bindings());
            fx.sent("02:43",25,60_000,list.apply(new int[]{}));fx.observe("02:43",list.apply(new int[]{20,300,21,300}),61_000);
            check(!fx.tentative().containsKey(25)&&!fx.bindings().containsKey(25),"ambiguous observation paired a skill");
            fx.sent("02:43",30,70_000,list.apply(new int[]{}));fx.observe("02:43",list.apply(new int[]{}),71_000);
            fx.sent("02:43",31,70_000+BuffEffects.LEARN_WINDOW_MS+1000,list.apply(new int[]{}));fx.observe("02:43",list.apply(new int[]{22,300}),70_000+BuffEffects.LEARN_WINDOW_MS+2000);
            check(!fx.tentative().containsKey(30)&&fx.tentative().get(31)==22,"an expired send captured a later effect: "+fx.tentative());
            fx.sent("03:44",99,90_000,List.of());fx.observe("02:43",list.apply(new int[]{30,300}),90_500);check(!fx.tentative().containsKey(99),"other target's effect paired");
            check(Boolean.TRUE.equals(fx.covered(10,list.apply(new int[]{9,60}),10_000L,12_000)),"active effect not covered");
            check(Boolean.FALSE.equals(fx.covered(10,list.apply(new int[]{9,BuffEffects.REFRESH_MARGIN_SECONDS}),10_000L,12_000)),"ending effect still covered");
            check(Boolean.FALSE.equals(fx.covered(10,list.apply(new int[]{5,60}),10_000L,12_000)),"missing effect covered");
            check(fx.covered(10,list.apply(new int[]{9,60}),1000L,12_000)==null,"stale list trusted");
            check(fx.covered(25,list.apply(new int[]{9,60}),10_000L,12_000)==null,"unbound skill decided");
            check(BuffEffects.validate(List.of(Map.of("template",300,"remaining",1,"length",1))).isEmpty()&&BuffEffects.validate("x").isEmpty(),"invalid effects accepted");
            ok("skill → effect binding: open sends to one target paired with new/refreshed effects in order, ambiguity binds nothing, confirmed twice");
            var queue=new BuffTargetQueue();queue.effects.load(Map.of("10",9L));
            var skill=new SkillScheduler.Skill(10,1010,"one",2,5,10000,10,10,0,30_000);
            Map<String,Object> fxHint=new HashMap<>(Map.of("sourceSlot","02","characterId",43,"effects",list.apply(new int[]{9,200}),"effectsObservedAt",50_000L));
            check(!queue.due(fxHint,skill,51_000),"restarted Fan re-buffs a target that still has the effect");
            fxHint.put("effects",list.apply(new int[]{9,5}));check(queue.due(fxHint,skill,51_000),"ending effect not refreshed");
            fxHint.put("effects",list.apply(new int[]{}));check(queue.due(fxHint,skill,51_000),"missing effect not cast");
            fxHint.put("effectsObservedAt",1_000L);check(queue.due(fxHint,skill,51_000),"stale list must fall back to the estimate (never cast) → due");
            var learning=new BuffTargetQueue();var fxTarget=new HashMap<String,Object>(Map.of("sourceSlot","02","characterId",43,"available",true,"effects",list.apply(new int[]{}),"effectsObservedAt",60_000L));
            learning.hints(List.of(fxTarget));
            check(!learning.serverTimed(),"no binding yet");
            java.lang.reflect.Field active=BuffTargetQueue.class.getDeclaredField("active");active.setAccessible(true);active.set(learning,fxTarget);
            learning.sent(skill,60_500);var after=new HashMap<>(fxTarget);after.put("effects",list.apply(new int[]{9,30}));after.put("effectsObservedAt",62_000L);learning.hints(List.of(after));
            check(!learning.serverTimed(),"bound after a single observation");
            active.set(learning,after);learning.sent(skill,80_000);var again=new HashMap<>(fxTarget);again.put("effects",list.apply(new int[]{9,300}));again.put("effectsObservedAt",81_000L);
            after=again;learning.hints(List.of(again));
            check(learning.serverTimed()&&learning.effects.bindings().equals(Map.of(10,9)),"queue did not learn from the target's next list");
            check(!learning.due(after,skill,82_000),"just-buffed target due again");
            ok("buff schedule uses the target's real effects when bound and fresh; restart with persisted bindings does not re-buff");
        }
        {
            var fxPeers=new TreeMap<String,SharedTargets.Peer>();var fxFan=profile("01","fan",true);var fxSnap=new HashMap<>(position());fxSnap.put("effects",List.of(Map.of("template",9,"remaining",120,"length",300,"type",0,"param",0)));
            fxPeers.put("02",new SharedTargets.Peer(profile("02","fighter",false),fxSnap,10_000,true));
            var fxShared=SharedTargets.resolveAll("01",fxFan,fxPeers,11_000).get(0);
            check(fxShared.get("effectsObservedAt").equals(10_000L)&&BuffEffects.validate(fxShared.get("effects")).size()==1&&!fxShared.containsKey("password"),"effects not forwarded: "+fxShared);
            ok("shared hint forwards the managed target's own effect list with its observation time");
        }
        System.out.println("TOTAL pass="+pass+" fail=0");
    }
    static Map<String,Object> hint(String slot,int zone,int x,int hp,long now) {
        var h=position();h.remove("password");h.put("sourceSlot",slot);h.put("characterId",Integer.parseInt(slot));h.put("zone",zone);h.put("selfX",x);h.put("hp",hp);
        h.put("managed",true);h.put("available",true);h.put("server","Bokken");h.put("name","fighter"+slot);h.put("observedAt",now);h.put("partyMember",true);return h;
    }
    static Map<String,Object> choose(BuffTargetQueue q,List<SkillScheduler.Skill> skills,Map<String,Object> cfg,long now,boolean trip) {
        return q.select(skills,cfg,15,5,100,100,100,100,now,trip);
    }
    static void multiTargetTests()throws Exception {
        var fan=profile("01","fan",true);var b=Data.section(fan,"buff");b.remove("targetSlots");b.put("targetSlot","02");
        var fighter=profile("02","fighter",false);var third=profile("03","third",false);
        var migrated=Profiles.validate("01",fan,Map.of("02",fighter),Map.of(),Set.of("Bokken"));
        check(Profiles.targetSlots(migrated).equals(List.of("02"))&&Data.str(Data.section(migrated,"buff"),"targetSlot").isEmpty(),"single target migration failed");
        var continuous=Data.copy(fan);Data.section(continuous,"buff").put("returnAfterBuff",false);Data.section(continuous,"buff").put("followTarget",true);
        check(!Profiles.buffTrips(Profiles.validate("01",continuous,Map.of("02",fighter),Map.of(),Set.of("Bokken"))),"migration forced a continuous follower into trips");
        b.put("targetSlots",List.of());check(Profiles.targetSlots(Profiles.validate("01",fan,Map.of("02",fighter),Map.of(),Set.of("Bokken"))).isEmpty(),"empty list revived obsolete selection");
        b.put("targetSlots",List.of("02","03"));b.put("targetName","");
        Profiles.validate("01",fan,Map.of("02",fighter,"03",third),Map.of(),Set.of("Bokken"));
        var peers=Map.of("02",new SharedTargets.Peer(fighter,position(),1000,true),"03",new SharedTargets.Peer(third,position(),1000,false));
        var hints=SharedTargets.resolveAll("01",fan,peers,1001);
        check(hints.size()==2&&Data.bool(hints.get(0),"available")&&!Data.bool(hints.get(1),"available")&&hints.get(1).get("sourceSlot").equals("03"),"not independently resolved");
        b.put("targetSlots",List.of());check(SharedTargets.resolveAll("01",fan,peers,1001).isEmpty(),"implicit server-wide targeting");
        ok("legacy single selection migrates once; an explicit empty list selects nobody; each checked slot resolves independently");
        var cfg=Data.section(profile("01","fan",true),"buff");
        var buff=new SkillScheduler.Skill(10,1010,"buff",2,5,10000,100,100,0,60000);
        var revive=new SkillScheduler.Skill(25,1025,"revive",4,5,10000,100,100,0,0);
        var skills=List.of(buff,revive);long now=1000;
        var near=hint("02",5,110,100,now);var far=hint("03",5,900,100,now);var dead=hint("04",7,900,0,now);
        var q=new BuffTargetQueue();q.hints(List.of(near,far,dead));check(choose(q,skills,cfg,now,false).get("sourceSlot").equals("04"),"death not first");
        cfg.put("revive",false);q.reset();q.hints(List.of(near,far,dead));check(choose(q,skills,cfg,now,false).get("sourceSlot").equals("02"),"nearest tie not chosen");
        q.begin();q.sent(buff,now);check(choose(q,skills,cfg,now+1,true).get("sourceSlot").equals("03"),"same-zone group not retained");q.sent(buff,now+1);
        check(choose(q,skills,cfg,now+2,true).isEmpty(),"trip revisited served targets");q.end();
        var different=hint("05",9,100,100,now+2);q.hints(List.of(near,far,different));
        check(choose(q,skills,cfg,now+2,false).get("sourceSlot").equals("05"),"fresh target starved by recent targets");
        q.reset();q.hints(List.of(near));choose(q,skills,cfg,now,false);q.begin();q.sent(buff,now);q.end();
        var fresh=hint("02",5,110,100,now+49999);q.hints(List.of(fresh));check(choose(q,skills,cfg,now+49999,false).isEmpty(),"departed while estimated buff still active");
        fresh.put("observedAt",now+50000);check(!choose(q,skills,cfg,now+50000,false).isEmpty(),"did not refresh ten seconds before expiry");
        ok("queue prioritizes dead, oldest then nearest; groups same-zone targets and suppresses trips until estimated expiry");
        q.reset();near.put("observedAt",now);q.hints(List.of(near));near.put("stable",false);check(choose(q,skills,cfg,now,false).isEmpty(),"unstable route used");near.put("stable",true);near.put("assigned",false);
        check(choose(q,skills,cfg,now,false).isEmpty(),"another Fan's target used");near.put("assigned",true);choose(q,skills,cfg,now,false);q.begin();q.reject(now);q.end();
        near.put("observedAt",now+29999);check(choose(q,skills,cfg,now+29999,false).isEmpty(),"rejected zone retried early");near.put("observedAt",now+30000);check(!choose(q,skills,cfg,now+30000,false).isEmpty(),"rejected target never recovered");
        q.reset();near.put("observedAt",now);q.hints(List.of(near));check(choose(q,skills,cfg,now+5001,false).isEmpty(),"queue routed stale data");
        check(q.select(skills,cfg,15,5,100,100,31,100,now,false).isEmpty(),"queue departed below reserve");
        ok("queue waits for stable fresh assigned telemetry, respects MP, and quarantines rejected destinations for thirty seconds");
        var f=new FollowController();var c=new FollowController.Context(true,true,false,15,5,15,100,100,"fighter",null,100,100,30);var t=new FollowController.Target("fighter",15,7,100,100);
        check(f.known(c,t,0).kind()==FollowController.Kind.ZONE,"no zone request");
        check(f.known(c,t,12000).kind()==FollowController.Kind.WAIT&&f.known(c,t,17999).kind()==FollowController.Kind.WAIT,"first backoff missing");
        check(f.known(c,t,18000).kind()==FollowController.Kind.ZONE,"first retry missing");f.known(c,t,30000);
        check(f.known(c,t,41999).kind()==FollowController.Kind.WAIT&&f.known(c,t,42000).kind()==FollowController.Kind.ZONE,"second backoff missing");f.known(c,t,54000);
        check(f.known(c,t,77999).kind()==FollowController.Kind.WAIT&&f.known(c,t,78000).reason().equals("ZONE_REJECTED"),"third backoff or rejection missing");
        check(f.known(c,t,107999).reason().equals("ZONE_REJECTED")&&f.known(c,t,108000).kind()==FollowController.Kind.ZONE,"rejection expiry missing");
        ok("known-zone navigation waits for acknowledgements, backs off 6/12/24 seconds, rejects and later recovers without scanning");
        check(LegacyGamePort.durationOption("Thời gian tác dụng # giây",60)==60000&&LegacyGamePort.durationOption("Duy trì # giây",40)==40000,"effect duration decoding");
        check(LegacyGamePort.durationOption("Thời gian hồi # giây",60)==0&&LegacyGamePort.durationOption("Thời gian tác dụng # phút",1)==0,"guessed duration units/cooldown");
        ok("effect duration recognizes explicit server option labels and seconds, without guessing cooldown or unsupported units");
    }
    static void assignmentIntegration()throws Exception {
        Path root=Files.createTempDirectory("nso-multi");Path work=Files.createTempDirectory(nso.poc.common.Platform.runtimeRoot(),"multi-");
        var clock=new AtomicLong(1000);Map<String,ProcessWorker> workers=new HashMap<>();
        try(var m=new SlotManager(root,id->{var w=new ProcessWorker(work.resolve(id),true);workers.put(id,w);return w;},new Secrets.Memory(),true,clock::get)) {
            m.save("03",profile("03","third",false));m.save("04",profile("04","fourth",false));
            for(String id:List.of("01","02")){var fan=profile(id,"fan"+id,true);Data.section(fan,"buff").put("targetSlots",List.of("03","04"));Data.section(fan,"buff").put("targetName","");m.save(id,fan);}
            for(String id:List.of("01","02","03","04"))m.start(id);
            for(int i=0;i<5;i++){m.tick();clock.addAndGet(1000);}
            Map<String,Integer> owners=new HashMap<>();
            for(int i=0;i<2;i++)for(Object row:(List<?>)Data.section(Data.map(m.statuses().get(i)),"snapshot").get("sharedTargets")) {
                var h=Data.map(row);check(Data.bool(h,"stable"),"stable route never accepted");if(Data.bool(h,"assigned"))owners.merge(Data.str(h,"sourceSlot"),1,Integer::sum);
            }
            check(owners.equals(Map.of("03",1,"04",1)),"duplicated/missing Fan assignment: "+owners);
            try{m.delete("03");throw new AssertionError("deleted checked target");}catch(IllegalArgumentException expected){check(expected.getMessage().equals("BUFF_TARGET_SLOT_IN_USE"),"wrong delete error");}
            m.stop("01");clock.addAndGet(1000);m.tick();
            for(Object row:(List<?>)Data.section(Data.map(m.statuses().get(1)),"snapshot").get("sharedTargets"))check(Data.bool(Data.map(row),"assigned"),"stopped Fan did not release its targets");
            var edited=m.profile("02");Data.section(edited,"buff").put("targetSlots",List.of("04"));m.save("02",edited);clock.addAndGet(1000);m.tick();clock.addAndGet(1000);m.tick();
            check(Data.map(m.statuses().get(1)).get("state").equals("RUNNING"),"hot target edit restarted worker");
            var updated=(List<?>)Data.section(Data.map(m.statuses().get(1)),"snapshot").get("sharedTargets");check(updated.size()==1&&Data.map(updated.get(0)).get("sourceSlot").equals("04"),"hot edit retained unchecked target");
            Data.section(edited,"buff").put("targetSlots",List.of("03","04"));m.save("02",edited);m.start("01");
            for(int i=0;i<3;i++){clock.addAndGet(1000);m.tick();}
            owners.clear();
            for(int i=0;i<2;i++)for(Object row:(List<?>)Data.section(Data.map(m.statuses().get(i)),"snapshot").get("sharedTargets"))if(Data.bool(Data.map(row),"assigned"))owners.merge(Data.str(Data.map(row),"sourceSlot"),1,Integer::sum);
            check(owners.equals(Map.of("03",1,"04",1)),"joining Fan did not rebalance: "+owners);
            var timers=new ArrayList<Runnable>();m.stableTimer(timers::add);
            workers.get("03").request(Map.of("cmd","simulate","map",16));clock.addAndGet(1000);m.tick();clock.addAndGet(1000);m.tick();
            var h=Data.map(((List<?>)Data.section(Data.map(m.statuses().get(1)),"snapshot").get("sharedTargets")).get(0));check(!Data.bool(h,"stable"),"route change did not wait for stability");
            check(!timers.isEmpty(),"missing stability timer");
            for(int delay:new int[]{499,1}){
                clock.addAndGet(delay);timers.forEach(Runnable::run);
                int stableOwners=0;
                for(String id:List.of("01","02"))for(Object raw:(List<?>)Data.map(ProcessWorker.result(workers.get(id).snapshot())).get("sharedTargets")){
                    var row=Data.map(raw);
                    if("03".equals(row.get("sourceSlot"))&&Data.bool(row,"assigned")&&Data.bool(row,"stable"))stableOwners++;
                }
                check(stableOwners==(delay==499?0:1),"early or missing location push");
            }
            ok("Plan D: no hint at 1499 ms, assigned Fan receives stable route at 1500 ms without supervisor tick");
        }
        ok("four offline JVMs exchange per-target positions, split ownership, reassign after stop and wait on changed routes; checked slots cannot be deleted");
    }
    static void integration()throws Exception {
        Path root=Files.createTempDirectory("nso-coordination");Path work=Files.createTempDirectory(nso.poc.common.Platform.runtimeRoot(),"coord-");
        var clock=new AtomicLong(1000);Map<String,ProcessWorker> workers=new HashMap<>();
        try(var m=new SlotManager(root,id->{var w=new ProcessWorker(work.resolve(id),true);workers.put(id,w);return w;},new Secrets.Memory(),true,clock::get)) {
            m.save("02",profile("02","fighter",false));m.save("01",profile("01","fan",true));m.start("02");m.start("01");m.tick();clock.addAndGet(1000);m.tick();
            var status=Data.map(m.statuses().get(0));check(status.get("state").equals("RUNNING"),"buffer worker not running: "+status);
            var fan=Data.section(status,"snapshot");var hint=Data.section(fan,"sharedTarget");
            check(Data.bool(hint,"available")&&hint.get("sourceSlot").equals("02"),"two JVMs did not exchange telemetry");
            workers.get("02").request(Map.of("cmd","simulate","map",15,"zone",23));clock.addAndGet(1000);m.tick();clock.addAndGet(1000);m.tick();
            hint=Data.section(Data.section(Data.map(m.statuses().get(0)),"snapshot"),"sharedTarget");check(((Number)hint.get("zone")).intValue()==23,"zone change not propagated");
            m.stop("02");clock.addAndGet(1000);m.tick();hint=Data.section(Data.section(Data.map(m.statuses().get(0)),"snapshot"),"sharedTarget");
            check(Data.bool(hint,"managed")&&!Data.bool(hint,"available"),"stopped target became a blind-search target");
            m.start("02");clock.addAndGet(1000);m.tick();clock.addAndGet(1000);m.tick();
            hint=Data.section(Data.section(Data.map(m.statuses().get(0)),"snapshot"),"sharedTarget");check(Data.bool(hint,"available")&&((Number)hint.get("zone")).intValue()==0,"restarted worker retained old location");
        }
        ok("two real offline worker JVMs share zone changes, invalidate on stop and replace location after restart");
    }
}
