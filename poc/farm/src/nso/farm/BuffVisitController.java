package nso.farm;

import java.util.*;

/** Buff trips have a fixed home, bounded duration and one cast per learned skill per trip. */
public final class BuffVisitController {
    public enum Phase { HOME, OUTBOUND, RETURNING }
    private Phase phase=Phase.HOME;
    private FollowController.Target home;
    private long deadline;
    private final Map<String,Set<Integer>> sent=new HashMap<>();
    private String target="";
    public final BuffTargetQueue queue=new BuffTargetQueue();
    public void target(String key){target=key;}
    public void reset(){phase=Phase.HOME;home=null;deadline=0;sent.clear();queue.reset();}
    public void home(FollowController.Target position){if(home==null)home=position;}
    public FollowController.Target home(){return home;}
    public Phase phase(){return phase;}
    public boolean allowed(int learnedId){return !sent.getOrDefault(target,Set.of()).contains(learnedId);}
    public void cast(int learnedId){if(phase==Phase.OUTBOUND)sent.computeIfAbsent(target,k->new HashSet<>()).add(learnedId);}
    public boolean canCast(){return phase==Phase.OUTBOUND;}
    public boolean retreat(int hp,int max,int threshold){
        if(threshold<=0||max<=0||100L*hp>=(long)threshold*max)return false;
        if(phase==Phase.OUTBOUND)phase=Phase.RETURNING;
        return true;
    }
    public String update(boolean atHome,boolean targetFresh,boolean ready,boolean travelling,long now) {
        if(home==null)return "WAITING_ZONE_POLE";
        if(phase==Phase.OUTBOUND&&(!targetFresh||!ready||now>=deadline))phase=Phase.RETURNING;
        if(phase==Phase.RETURNING) {
            if(atHome&&!travelling){phase=Phase.HOME;sent.clear();return "BUFF_HOME";}
            return "BUFF_RETURNING";
        }
        if(phase==Phase.HOME) {
            if(!atHome||travelling)return "BUFF_RETURNING";
            if(!targetFresh)return "WAITING_SHARED_TARGET";
            if(!ready)return "BUFF_WAITING_READY";
            phase=Phase.OUTBOUND;deadline=now+90_000;sent.clear();
        }
        return "BUFF_OUTBOUND";
    }
}
