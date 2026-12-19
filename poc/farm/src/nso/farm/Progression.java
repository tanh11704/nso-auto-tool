package nso.farm;

import java.util.*;

/** Pure level-band selection, stability, cooldown and persisted death fallback. */
public final class Progression {
    static final long STABLE_MS=60_000,COOLDOWN_MS=600_000,LOCK_MS=7_200_000;
    public record Band(int minLevel,int maxLevel,int map,int zone,int fallbackMap) {
        String key(){return minLevel+":"+maxLevel+":"+map+":"+zone+":"+fallbackMap;}
    }
    private final Map<String,Map<String,Object>> locks=new LinkedHashMap<>();
    private int observedLevel=-1;
    private long stableSince,nextCheck,lastMove=-COOLDOWN_MS;
    public static List<Band> bands(Map<String,Object> cfg) {
        try {
            Object raw=cfg.get("bands");
            if(!(raw instanceof List<?> rows)||rows.size()>30)throw new IllegalArgumentException();
            List<Band> out=new ArrayList<>();
            for(Object row:rows) {
                var b=Data.map(row);
                if(!Set.of("minLevel","maxLevel","map","zone","fallbackMap").containsAll(b.keySet()))throw new IllegalArgumentException();
                int min=Data.integer(b,"minLevel",1,150),max=Data.integer(b,"maxLevel",min,150);
                out.add(new Band(min,max,Data.integer(b,"map",0,255),Data.integer(b,"zone",-1,29),b.containsKey("fallbackMap")?Data.integer(b,"fallbackMap",0,255):-1));
            }
            out.sort(Comparator.comparingInt(Band::minLevel));
            for(int i=1;i<out.size();i++)if(out.get(i).minLevel<=out.get(i-1).maxLevel)throw new IllegalArgumentException("PROGRESSION_BAND_OVERLAP");
            return out;
        }catch(IllegalArgumentException e){if("PROGRESSION_BAND_OVERLAP".equals(e.getMessage()))throw e;throw new IllegalArgumentException("PROGRESSION_BAND_INVALID");}
    }
    public static void validate(Map<String,Object> profile) {
        var cfg=Data.section(profile,"progression");bands(cfg);Data.integer(cfg,"checkEverySeconds",1,3600);
        if(Data.bool(cfg,"enabled")&&!"GRINDER".equals(profile.get("role")))throw new IllegalArgumentException("PROGRESSION_GRINDER_ONLY");
        if("LOWER_MAP".equals(Data.section(profile,"support").get("onDeathLimit"))&&!Data.bool(cfg,"enabled"))throw new IllegalArgumentException("PROGRESSION_REQUIRED");
    }
    public void observe(int level,long now){if(level!=observedLevel){observedLevel=level;stableSince=now;}}
    public void resetObservation(){observedLevel=-1;nextCheck=0;}
    public Band selected(Map<String,Object> cfg,int level,long now) {
        locks.entrySet().removeIf(e->((Number)e.getValue().get("until")).longValue()<=now);
        List<Band> bands=bands(cfg);int index=-1;
        for(int i=0;i<bands.size();i++)if(level>=bands.get(i).minLevel&&level<=bands.get(i).maxLevel){index=i;break;}
        if(index<0)return null;
        for(int i=index;i>=0;i--) {
            Band b=bands.get(i);var lock=locks.get(b.key());
            if(lock==null||((Number)lock.get("until")).longValue()<=now)return b;
            if(lock.get("map") instanceof Number m) {
                int destination=-1;for(int j=i-1;j>=0;j--)if(bands.get(j).map==m.intValue()&&bands.get(j).zone==((Number)lock.get("zone")).intValue()){destination=j;break;}
                if(destination>=0){i=destination+1;continue;}
                return new Band(b.minLevel,b.maxLevel,m.intValue(),((Number)lock.get("zone")).intValue(),-1);
            }
        }
        return null;
    }
    boolean isLocked(Map<String,Object> cfg,int level,long now){
        for(var b:bands(cfg))if(level>=b.minLevel&&level<=b.maxLevel){
            var lock=locks.get(b.key());return lock!=null&&((Number)lock.get("until")).longValue()>now;
        }
        return false;
    }
    public Band due(Map<String,Object> cfg,int level,int map,long now) {
        return dueWithZone(cfg,level,map,-1,now);
    }
    Band dueWithZone(Map<String,Object> cfg,int level,int map,int zone,long now) {
        observe(level,now);
        if(now<nextCheck||now-stableSince<STABLE_MS||now-lastMove<COOLDOWN_MS)return null;
        nextCheck=now+1000L*Data.integer(cfg,"checkEverySeconds",1,3600);
        Band b=selected(cfg,level,now);return b!=null&&(b.map!=map||zone>=0&&b.zone>=0&&b.zone!=zone)?b:null;
    }
    public Band lower(Map<String,Object> cfg,int level,int currentMap,long now) {
        List<Band> list=bands(cfg);Band current=selected(cfg,level,now);
        if(current==null)return null;
        int index=-1;for(int i=0;i<list.size();i++)if(list.get(i).map==currentMap&&list.get(i).equals(current)){index=i;break;}
        if(index<0)return null;
        Band b=list.get(index),target=null;
        if(b.fallbackMap>=0&&b.fallbackMap!=currentMap)target=new Band(b.minLevel,b.maxLevel,b.fallbackMap,-1,-1);
        else for(int i=index-1;i>=0;i--){Band candidate=list.get(i);var lock=locks.get(candidate.key());if(candidate.map!=currentMap&&(lock==null||((Number)lock.get("until")).longValue()<=now)){target=candidate;break;}}
        // No safe lower destination: caller latches STOP_GRIND instead of looping at the lethal map.
        if(target==null)return null;
        locks.put(b.key(),Map.of("until",now+LOCK_MS,"map",target.map,"zone",target.zone));return target;
    }
    /**
     * The route to {@code band} did not arrive in time: send this band back to the map it was left from for
     * {@link #LOCK_MS}, the same lock {@link #lower} uses, so the slot grinds where it was instead of retrying the
     * blocked route every cooldown. Bands built from a lock (not in the table) are not locked again.
     */
    public boolean travelFailed(Map<String,Object> cfg,Band band,int fromMap,int fromZone,long now) {
        if(band==null||fromMap<0||fromMap>255||!bands(cfg).contains(band))return false;
        locks.put(band.key(),Map.of("until",now+LOCK_MS,"map",fromMap,"zone",fromZone>=-1&&fromZone<=29?fromZone:-1));
        return true;
    }
    public void moved(long now){lastMove=now;}
    public Map<String,Object> state(){return Map.of("lastMove",lastMove,"locks",locks);}
    public void restore(Map<String,Object> state,long now) {
        if(state.get("lastMove") instanceof Number n)lastMove=Math.min(now,n.longValue());
        if(state.get("locks") instanceof Map<?,?> rows)for(var e:rows.entrySet()) {
            var row=Data.map(e.getValue());long until=((Number)row.get("until")).longValue();
            if(until>now&&until<=now+LOCK_MS){Data.integer(row,"map",0,255);Data.integer(row,"zone",-1,29);locks.put(e.getKey().toString(),Data.copy(row));}
        }
    }
}
