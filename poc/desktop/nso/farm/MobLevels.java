package nso.farm;

import java.nio.file.*;
import java.util.*;
import nso.poc.common.Json;

/**
 * Mob levels seen per map on one server, read from the client's own map mob list (bP.U, elements cC). The level is
 * cC.U (short): the map packet reads it with readUnsignedByte between hp and maxHp (bH, cC constructor parameter 10).
 * Only data the server sent is used; nothing is guessed. Bands are a suggestion the user confirms before saving.
 */
final class MobLevels {
    record Seen(int map,int min,int max){}
    private final LegacyAccess r;
    private final LegacyInventory inv;
    final Path file;
    private final TreeMap<Integer,int[]> maps=new TreeMap<>();
    private int lastMap=-1;
    private long lastAt;
    MobLevels(LegacyAccess access,LegacyInventory inventory,Path file)throws Exception{
        r=access;inv=inventory;this.file=file;
        if(Files.exists(file)){
            var raw=Data.map(Data.object(Files.readString(file)).get("maps"));
            for(var e:raw.entrySet()){
                var v=Data.map(e.getValue());
                int map=Integer.parseInt(e.getKey()),min=Data.integer(v,"min",1,255),max=Data.integer(v,"max",min,255);
                if(map<0||map>255)throw new IllegalStateException("MOB_LEVELS_INVALID");
                maps.put(map,new int[]{min,max});
            }
        }
    }
    List<Seen> seen(){
        var out=new ArrayList<Seen>();for(var e:maps.entrySet())out.add(new Seen(e.getKey(),e.getValue()[0],e.getValue()[1]));return out;
    }
    /** Called from the menu tick. Records only after the same map was seen twice, so a stale list is never stored. */
    void observe(long now)throws Exception{
        if(now-lastAt<5000)return;
        lastAt=now;
        if(Boolean.TRUE.equals(r.get("a","e",boolean.class,null))){lastMap=-1;return;}
        int map=(short)r.get("cF","W",short.class,null);
        boolean stable=map==lastMap;lastMap=map;
        if(!stable||map<0||map>255||inv.village(map))return;
        Object list=r.get("bP","U",r.type("cu"),null);
        if(list==null)return;
        int min=Integer.MAX_VALUE,max=0;
        for(Object mob:r.list(list)){
            if(mob==null)continue;
            int level=(short)r.get("cC","U",short.class,mob);
            if(level<1||level>255)continue;
            min=Math.min(min,level);max=Math.max(max,level);
        }
        if(max==0)return;
        int[] old=maps.get(map);
        if(old!=null&&old[0]<=min&&old[1]>=max)return;
        maps.put(map,old==null?new int[]{min,max}:new int[]{Math.min(old[0],min),Math.max(old[1],max)});
        save();
    }
    void record(int map,int min,int max)throws Exception{maps.put(map,new int[]{min,max});save();}
    private void save()throws Exception{
        var out=new LinkedHashMap<String,Object>();
        for(var e:maps.entrySet())out.put(String.valueOf(e.getKey()),Map.of("min",e.getValue()[0],"max",e.getValue()[1]));
        Files.createDirectories(file.getParent());
        Data.save(file,Json.write(Map.of("maps",out)));
    }
    /**
     * One band per distinct lowest mob level: a map is used from its lowest mob level until the next map's lowest
     * level minus one. The first band starts at level 1, the last ends at 150. At most 30 bands, zone chosen by client.
     */
    static List<Map<String,Object>> bands(List<Seen> seen){
        var sorted=new ArrayList<>(seen);
        sorted.sort(Comparator.comparingInt(Seen::min).thenComparingInt(Seen::max).thenComparingInt(Seen::map));
        var picked=new ArrayList<Seen>();
        for(var s:sorted)if(picked.isEmpty()||picked.get(picked.size()-1).min()!=s.min())picked.add(s);
        while(picked.size()>30)picked.remove(picked.size()-1);
        var out=new ArrayList<Map<String,Object>>();
        for(int i=0;i<picked.size();i++){
            int start=i==0?1:picked.get(i).min(),end=i+1<picked.size()?picked.get(i+1).min()-1:150;
            if(start>150)break;
            out.add(new LinkedHashMap<>(Map.of("minLevel",start,"maxLevel",Math.min(150,end),"map",picked.get(i).map(),"zone",-1)));
        }
        return out;
    }
}
