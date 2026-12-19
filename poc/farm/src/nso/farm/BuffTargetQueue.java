package nso.farm;

import java.util.*;

/**
 * Per-target buff schedule. With a learned skill → effect binding and a fresh effect list from the managed target, the
 * target's real server effects decide; otherwise the estimate from sent packets (cast time + effect duration or
 * cooldown) is used, which never claims an effect was received.
 */
public final class BuffTargetQueue {
    private record Cast(long at,int durationMs) {}
    private final Map<String,Map<Integer,Cast>> casts=new HashMap<>();
    private final Map<String,Long> serviced=new HashMap<>(),blocked=new HashMap<>();
    private final Set<String> completed=new HashSet<>(),tripCasts=new HashSet<>();
    private int pending;
    private List<Map<String,Object>> hints=List.of();
    private Map<String,Object> active=Map.of();
    private String group="";
    private int retargets;
    public final BuffEffects effects=new BuffEffects();
    private static List<Map<String,Object>> effectsOf(Map<String,Object> hint){return BuffEffects.validate(hint.get("effects"));}
    private static String key(Map<String,Object> hint){return hint.get("sourceSlot")+":"+hint.get("characterId");}
    private static String route(Map<String,Object> hint){return hint.get("map")+":"+hint.get("zone");}
    private static int number(Map<String,Object> hint,String field){return ((Number)hint.get(field)).intValue();}
    public void hints(List<Map<String,Object>> hints){
        this.hints=hints;
        for(var hint:hints)if(hint.get("effects")!=null&&hint.get("effectsObservedAt") instanceof Number at)effects.observe(key(hint),effectsOf(hint),at.longValue());
    }
    public Map<String,Object> active(){return active;}
    public boolean due(Map<String,Object> hint,SkillScheduler.Skill skill,long now) {
        Boolean covered=effects.covered(skill.id(),effectsOf(hint),hint.get("effectsObservedAt"),now);
        if(covered!=null)return !covered;
        Cast cast=casts.getOrDefault(key(hint),Map.of()).get(skill.learnedId());
        if(cast==null)return true;
        // Unknown duration: retry at the real cooldown, without inventing an effect lifetime.
        long interval=cast.durationMs>0?Math.max(1000,cast.durationMs-10_000L):Math.max(1000,skill.cooldownMs());
        return now>=cast.at+interval;
    }
    public void sent(SkillScheduler.Skill skill,long now) {
        if(active.isEmpty())return;
        casts.computeIfAbsent(key(active),k->new HashMap<>()).put(skill.learnedId(),new Cast(now,skill.effectDurationMs()));
        effects.sent(key(active),skill.id(),now,effectsOf(active));
        serviced.put(key(active),now);tripCasts.add(key(active)+":"+skill.learnedId());
    }
    public void begin(){completed.clear();tripCasts.clear();group=active.isEmpty()?"":route(active);retargets=0;}
    public void end(){completed.clear();tripCasts.clear();active=Map.of();group="";retargets=0;}
    public void reject(long now) {
        if(!active.isEmpty()) {
            String rejected=route(active);
            for(var hint:hints)if(rejected.equals(route(hint)))blocked.put(key(hint),now+30_000);
        }
        active=Map.of();
    }
    private boolean ready(Map<String,Object> hint,List<SkillScheduler.Skill> skills,Map<String,Object> cfg,int mp,int maxMp,long now,boolean requireCooldown) {
        if(!Boolean.TRUE.equals(hint.get("available"))||Boolean.FALSE.equals(hint.get("assigned"))||Boolean.FALSE.equals(hint.get("stable"))||now<blocked.getOrDefault(key(hint),0L))return false;
        if(!(hint.get("observedAt") instanceof Number at)||now<at.longValue()||now-at.longValue()>5000)return false;
        boolean alive=number(hint,"hp")>0;
        cfg=SkillScheduler.forTarget(cfg,hint);
        for(var skill:skills) {
            if(tripCasts.contains(key(hint)+":"+skill.learnedId()))continue;
            if(!"ALL_BUFF".equals(cfg.get("skills"))&&((List<?>)cfg.get("skills")).stream().noneMatch(v->((Number)v).intValue()==skill.id()))continue;
            if(skill.type()==2?(!alive||!Data.bool(cfg,"buff")):
                skill.type()==4?alive||!Data.bool(cfg,"revive")||!Boolean.TRUE.equals(hint.get("partyMember")):true)continue;
            if(requireCooldown&&skill.lastCastMs()>0&&now-skill.lastCastMs()<skill.cooldownMs())continue;
            if(skill.mp()<0||maxMp<=0||mp<skill.mp()||(mp-skill.mp())*100L<maxMp*(long)Data.integer(cfg,"mpReserve",0,100))continue;
            if(due(hint,skill,now))return true;
        }
        return false;
    }
    /** Retains the current target, then exhausts peers in its map/zone before returning home. */
    public Map<String,Object> select(List<SkillScheduler.Skill> skills,Map<String,Object> cfg,int map,int zone,int x,int y,int mp,int maxMp,long now,boolean outbound) {
        pending=(int)hints.stream().filter(h->!completed.contains(key(h))&&ready(h,skills,cfg,mp,maxMp,now,false)).count();
        if(!active.isEmpty()) {
            var current=hints.stream().filter(h->key(h).equals(key(active))).findFirst().orElse(Map.of());
            boolean sameRoute=!current.isEmpty()&&route(current).equals(route(active));
            if(!current.isEmpty()&&(!outbound||sameRoute)&&ready(current,skills,cfg,mp,maxMp,now,!outbound)){active=current;return active;}
            if(outbound){completed.add(key(active));if(!sameRoute)retargets++;}
        }
        active=Map.of();
        if(outbound&&retargets>=3)return active;
        Comparator<Map<String,Object>> order=Comparator.<Map<String,Object>>comparingInt(h->number(h,"hp")==0&&Data.bool(cfg,"revive")?0:1)
            .thenComparingLong(h->serviced.getOrDefault(key(h),0L))
            .thenComparingLong(h->(number(h,"map")==map?0:1_000_000_000L)+(number(h,"zone")==zone?0:1_000_000L)+Math.abs((long)number(h,"selfX")-x)+Math.abs((long)number(h,"selfY")-y))
            .thenComparing(h->Objects.toString(h.get("sourceSlot")));
        active=hints.stream().filter(h->!outbound||!completed.contains(key(h))&&group.equals(route(h)))
            .filter(h->ready(h,skills,cfg,mp,maxMp,now,!outbound)).min(order).orElse(Map.of());
        return active;
    }
    public int remaining(){return pending;}
    /** True when at least one skill is scheduled from server effects rather than the cast estimate. */
    public boolean serverTimed(){return !effects.bindings().isEmpty();}
    public void reset(){end();hints=List.of();casts.clear();serviced.clear();blocked.clear();pending=0;effects.reset();}
}
