package nso.farm;

import java.nio.file.*;
import java.util.*;
import nso.poc.common.Json;

/** Non-overlapping, bounded two-minute measurements per server/map/five-level band. No automatic recommendation. */
final class MapStats {
    private final Path root;
    private final Map<String,List<Map<String,Object>>> data=new HashMap<>();
    private final Map<String,Segment> slots=new HashMap<>();
    private static final class Segment {
        String server;int map,band,deaths;Integer hp;final FarmRates rates=new FarmRates();long at;
    }
    MapStats(Path root){this.root=root;}
    static int band(int level){return (level-1)/5*5+1;}
    private List<Map<String,Object>> samples(String server)throws Exception {
        if(!data.containsKey(server)) {
            List<Map<String,Object>> rows=new ArrayList<>();Path f=file(server);
            if(Files.exists(f))for(Object raw:(List<?>)Data.object(Files.readString(f),4_000_000).get("samples")) {
                var row=Data.map(raw);Data.integer(row,"map",0,255);Data.integer(row,"minLevel",1,146);Data.integer(row,"seconds",120,3600);Data.integer(row,"deaths",0,3600);
                if(!(row.get("expPerHour") instanceof Number n)||!Double.isFinite(n.doubleValue())||n.doubleValue()<0)throw new IllegalStateException("MAP_STATS_INVALID");rows.add(Data.copy(row));
            }
            data.put(server,rows);
        }
        return data.get(server);
    }
    private Path file(String server)throws Exception {GameCatalog.file(root,server);return root.resolve("catalog").resolve(server.replace(' ','_')+"-map-stats.json");}
    void end(String slot){slots.remove(slot);}
    void observe(String slot,String server,Map<String,Object> snapshot,boolean eligible,long now)throws Exception {
        if(!eligible||!Boolean.TRUE.equals(snapshot.get("inGame"))||!(snapshot.get("level") instanceof Number level)||level.intValue()<1||level.intValue()>150||!(snapshot.get("map") instanceof Number map)||map.intValue()<0||map.intValue()>255){end(slot);return;}
        Segment s=slots.get(slot);int band=band(level.intValue());
        if(s==null||!s.server.equals(server)||s.map!=map.intValue()||s.band!=band||now-s.at>FarmRates.MAX_GAP_MS) {
            s=new Segment();s.server=server;s.map=map.intValue();s.band=band;slots.put(slot,s);
        }
        s.at=now;s.rates.add(now,snapshot);
        if(snapshot.get("hp") instanceof Number hp){if(s.hp!=null&&s.hp>0&&hp.intValue()<=0)s.deaths++;s.hp=hp.intValue();}
        var rate=s.rates.summary(now);
        if(rate.get("expPerHour") instanceof Number exp) {
            add(server,s.map,s.band,exp.longValue(),((Number)rate.get("windowSeconds")).intValue(),s.deaths);
            s.rates.reset();s.rates.add(now,snapshot);s.deaths=0;
        }
    }
    void add(String server,int map,int band,long expPerHour,int seconds,int deaths)throws Exception {
        var rows=samples(server);rows.add(new LinkedHashMap<>(Map.of("map",map,"minLevel",band,"expPerHour",expPerHour,"seconds",seconds,"deaths",deaths)));
        // 120 independent windows per map and level band; retain bounded evidence without overlapping sliding samples.
        int count=0;for(int i=rows.size()-1;i>=0;i--)if(((Number)rows.get(i).get("map")).intValue()==map&&((Number)rows.get(i).get("minLevel")).intValue()==band&&++count>120)rows.remove(i);
        while(rows.size()>20_000)rows.remove(0);
        Data.save(file(server),Json.write(Map.of("schemaVersion",1,"server",server,"samples",rows)));
    }
    Map<String,Object> summary(String server)throws Exception {
        Map<String,List<Map<String,Object>>> grouped=new TreeMap<>();
        for(var row:samples(server))grouped.computeIfAbsent(row.get("map")+":"+row.get("minLevel"),k->new ArrayList<>()).add(row);
        List<Object> out=new ArrayList<>();for(var rows:grouped.values()) {
            List<Long> rates=rows.stream().map(r->((Number)r.get("expPerHour")).longValue()).sorted().toList();int size=rates.size();
            double median=size%2==1?rates.get(size/2):rates.get(size/2-1)/2.0+rates.get(size/2)/2.0;
            long seconds=0,deaths=0;for(var r:rows){seconds+=((Number)r.get("seconds")).longValue();deaths+=((Number)r.get("deaths")).longValue();}
            var first=rows.get(0);out.add(Map.of("map",first.get("map"),"minLevel",first.get("minLevel"),"maxLevel",((Number)first.get("minLevel")).intValue()+4,"expPerHour",Math.round(median),"deathsPerHour",deaths*3600.0/seconds,"minutes",seconds/60.0,"measurements",size));
        }
        return Map.of("server",server,"rows",out);
    }
}
