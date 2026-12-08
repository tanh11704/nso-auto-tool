package nso.farm;

import java.util.*;

/**
 * Server-confirmed buff state for managed targets. Each managed slot reads its OWN effect list ({@code aM.f().A}, the
 * {@code an} entries the server pushes) and the daemon forwards it in the coordination hint, so a Fan can see what a
 * target really has instead of estimating from sent packets.
 * <p>
 * The client does not say which skill creates which effect template, so the link is learned. The Fan's sends to one
 * target that are still open (within {@link #LEARN_WINDOW_MS}) form a group; effects of that target that are new, or
 * whose remaining time jumped up, compared with the list at the group's first send, and are not bound yet, are the
 * candidates. Only when there are exactly as many candidates as open sends are they paired: sends in order, effects by
 * elapsed time (length - remaining; any server clock offset is the same for all of them). More candidates than sends
 * is ambiguous and drops the group. A pairing must be seen twice before it becomes a binding. Bindings are keyed by
 * skill template id (per server), reported in telemetry and persisted by the daemon, so a restarted Fan does not
 * re-learn them. Without a binding, or without a fresh target list, callers fall back to the cast estimate.
 */
public final class BuffEffects {
    /** Refresh this long before the effect ends, matching the estimate's margin. */
    public static final int REFRESH_MARGIN_SECONDS=10;
    static final long LEARN_WINDOW_MS=8_000L,FRESH_MS=5_000L;
    private record Pending(String target,int skill,long sentAt,Map<Integer,Integer> before) {}
    private record Tentative(int template,int seen) {}
    static final int CONFIRMATIONS=2;
    private final List<Pending> pending=new ArrayList<>();
    private final Map<Integer,Tentative> tentative=new HashMap<>();
    private final Map<Integer,Integer> bindings=new TreeMap<>();

    /** Strict copy of a snapshot/hint effect list: template 0..255, remaining and length in seconds. */
    public static List<Map<String,Object>> validate(Object raw) {
        if(!(raw instanceof List<?> list)||list.size()>64)return List.of();
        List<Map<String,Object>> out=new ArrayList<>();
        for(Object row:list) {
            if(!(row instanceof Map<?,?>))return List.of();
            var m=Data.map(row);
            try {
                int template=Data.integer(m,"template",0,255),remaining=Data.integer(m,"remaining",-86_400,864_000),length=Data.integer(m,"length",0,864_000);
                out.add(Map.of("template",template,"remaining",remaining,"length",length));
            }catch(IllegalArgumentException invalid){return List.of();}
        }
        return out;
    }
    private static Map<Integer,Integer> remaining(List<Map<String,Object>> effects) {
        Map<Integer,Integer> out=new HashMap<>();
        for(var e:effects)out.merge((Integer)e.get("template"),(Integer)e.get("remaining"),Math::max);
        return out;
    }
    /** The Fan sent skill (template id) to target; effects is the target's last list, or empty when unknown. */
    public void sent(String target,int skill,long now,List<Map<String,Object>> effects) {
        pending.removeIf(p->p.target.equals(target)&&p.skill==skill||now-p.sentAt>LEARN_WINDOW_MS);
        if(!bindings.containsKey(skill))pending.add(new Pending(target,skill,now,remaining(effects)));
    }
    /** A fresh effect list of target observed at observedAt; may pair the open sends to that target with new effects. */
    public void observe(String target,List<Map<String,Object>> effects,long observedAt) {
        pending.removeIf(p->observedAt-p.sentAt>LEARN_WINDOW_MS);
        List<Pending> group=pending.stream().filter(p->p.target.equals(target)&&p.sentAt<=observedAt).sorted(Comparator.comparingLong(Pending::sentAt)).toList();
        if(group.isEmpty())return;
        Map<Integer,Integer> base=group.get(0).before,elapsed=new HashMap<>();Set<Integer> bound=new HashSet<>(bindings.values());
        for(var e:effects) {
            int template=(Integer)e.get("template"),left=(Integer)e.get("remaining");Integer before=base.get(template);
            if((before==null||left>before+3)&&!bound.contains(template))elapsed.merge(template,(Integer)e.get("length")-left,Math::min);
        }
        if(elapsed.size()<group.size())return; // the rest may still arrive within the window
        pending.removeAll(group);
        if(elapsed.size()>group.size()||new HashSet<>(elapsed.values()).size()!=elapsed.size())return; // ambiguous: bind nothing
        List<Integer> applied=elapsed.entrySet().stream().sorted(Map.Entry.<Integer,Integer>comparingByValue().reversed()).map(Map.Entry::getKey).toList();
        for(int i=0;i<group.size();i++) {
            int skill=group.get(i).skill,template=applied.get(i);
            Tentative t=tentative.get(skill);
            Tentative next=t!=null&&t.template==template?new Tentative(template,t.seen+1):new Tentative(template,1);
            if(next.seen>=CONFIRMATIONS&&!bindings.containsValue(template)){bindings.put(skill,template);tentative.remove(skill);}
            else tentative.put(skill,next);
        }
    }
    /**
     * true: the target has the skill's effect with more than the refresh margin left; false: it lacks it or it is about
     * to end; null: unknown (no binding yet, or the target's list is missing or older than FRESH_MS).
     */
    public Boolean covered(int skill,List<Map<String,Object>> effects,Object observedAt,long now) {
        Integer template=bindings.get(skill);
        if(template==null||!(observedAt instanceof Number at)||now<at.longValue()||now-at.longValue()>FRESH_MS)return null;
        Integer left=remaining(effects).get(template);
        return left!=null&&left>REFRESH_MARGIN_SECONDS;
    }
    public Map<Integer,Integer> bindings(){return Collections.unmodifiableMap(bindings);}
    /** Bindings from the daemon (persisted per server). A learned binding is never overwritten by a stale copy. */
    public void load(Map<?,?> known) {
        for(var e:known.entrySet())try {
            int skill=Integer.parseInt(String.valueOf(e.getKey()));int template=((Number)e.getValue()).intValue();
            if(skill>=0&&skill<=32767&&template>=0&&template<=255)bindings.putIfAbsent(skill,template);
        }catch(RuntimeException ignored){/* malformed entries are skipped */}
    }
    public void reset(){pending.clear();}
    /** Pairings seen once, awaiting confirmation; for telemetry and tests. */
    public Map<Integer,Integer> tentative(){Map<Integer,Integer> out=new TreeMap<>();tentative.forEach((k,v)->out.put(k,v.template));return out;}
}
