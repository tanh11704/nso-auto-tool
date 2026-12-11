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
        String server,fingerprint="UNSPECIFIED",label="Chưa có dấu cấu hình";int map,band,deaths;Integer hp;final FarmRates rates=new FarmRates();long at;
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
    void observe(String slot,String server,Map<String,Object> snapshot,boolean eligible,long now)throws Exception {observe(slot,server,snapshot,eligible,now,"UNSPECIFIED","Chưa có dấu cấu hình");}
    void observe(String slot,String server,Map<String,Object> snapshot,boolean eligible,long now,String fingerprint,String label)throws Exception {
        if(!eligible||!Boolean.TRUE.equals(snapshot.get("inGame"))||!(snapshot.get("level") instanceof Number level)||level.intValue()<1||level.intValue()>150||!(snapshot.get("map") instanceof Number map)||map.intValue()<0||map.intValue()>255){end(slot);return;}
        Segment s=slots.get(slot);int band=band(level.intValue());
        if(s==null||!s.server.equals(server)||s.map!=map.intValue()||!s.fingerprint.equals(fingerprint)||s.band!=band||now-s.at>FarmRates.MAX_GAP_MS) {
            s=new Segment();s.server=server;s.map=map.intValue();s.band=band;s.fingerprint=fingerprint;s.label=label;slots.put(slot,s);
        }
        s.at=now;s.rates.add(now,snapshot);
        if(snapshot.get("hp") instanceof Number hp){if(s.hp!=null&&s.hp>0&&hp.intValue()<=0)s.deaths++;s.hp=hp.intValue();}
        var rate=s.rates.summary(now);
        if(rate.get("expPerHour") instanceof Number exp) {
            add(server,s.map,s.band,exp.longValue(),((Number)rate.get("windowSeconds")).intValue(),s.deaths,s.fingerprint,s.label);
            s.rates.reset();s.rates.add(now,snapshot);s.deaths=0;
        }
    }
    void add(String server,int map,int band,long expPerHour,int seconds,int deaths)throws Exception {add(server,map,band,expPerHour,seconds,deaths,"UNSPECIFIED","Chưa có dấu cấu hình");}
    void add(String server,int map,int band,long expPerHour,int seconds,int deaths,String fingerprint,String label)throws Exception {
        var rows=samples(server);rows.add(new LinkedHashMap<>(Map.of("map",map,"minLevel",band,"expPerHour",expPerHour,"seconds",seconds,"deaths",deaths,"fingerprint",fingerprint,"configLabel",label)));
        // 120 independent windows per map and level band; retain bounded evidence without overlapping sliding samples.
        int count=0;for(int i=rows.size()-1;i>=0;i--)if(((Number)rows.get(i).get("map")).intValue()==map&&((Number)rows.get(i).get("minLevel")).intValue()==band&&++count>120)rows.remove(i);
        while(rows.size()>20_000)rows.remove(0);
        Data.save(file(server),Json.write(Map.of("schemaVersion",1,"server",server,"samples",rows)));
    }
    Map<String,Object> summary(String server)throws Exception {
        Map<String,List<Map<String,Object>>> grouped=new TreeMap<>();
        for(var row:samples(server))grouped.computeIfAbsent(row.get("map")+":"+row.get("minLevel")+":"+row.getOrDefault("fingerprint","UNSPECIFIED"),k->new ArrayList<>()).add(row);
        List<Object> out=new ArrayList<>();for(var rows:grouped.values()) {
            List<Long> rates=rows.stream().map(r->((Number)r.get("expPerHour")).longValue()).sorted().toList();int size=rates.size();
            double median=size%2==1?rates.get(size/2):rates.get(size/2-1)/2.0+rates.get(size/2)/2.0;
            long seconds=0,deaths=0;for(var r:rows){seconds+=((Number)r.get("seconds")).longValue();deaths+=((Number)r.get("deaths")).longValue();}
            var first=rows.get(0);out.add(Map.of("map",first.get("map"),"minLevel",first.get("minLevel"),"maxLevel",((Number)first.get("minLevel")).intValue()+4,"expPerHour",Math.round(median),"deathsPerHour",deaths*3600.0/seconds,"minutes",seconds/60.0,"measurements",size,"fingerprint",first.getOrDefault("fingerprint","UNSPECIFIED"),"configLabel",first.getOrDefault("configLabel","Chưa có dấu cấu hình")));
        }
        return Map.of("server",server,"rows",out);
    }
    static String fingerprint(Map<String,Object> profile,Map<String,Object> snapshot,boolean fan)throws Exception {
        var context=new TreeMap<String,Object>();context.put("loot",new TreeMap<>(Data.section(profile,"loot")));context.put("combat",new TreeMap<>(Data.section(profile,"combat")));context.put("support",new TreeMap<>(Data.section(profile,"support")));context.put("skills",snapshot.getOrDefault("skillBarModel",List.of()));context.put("equipment",snapshot.getOrDefault("equipmentSignature","UNKNOWN"));context.put("school",snapshot.getOrDefault("school",-1));context.put("fan",fan);
        return HexFormat.of().formatHex(java.security.MessageDigest.getInstance("SHA-256").digest(Json.write(context).getBytes(java.nio.charset.StandardCharsets.UTF_8)));
    }
    static String label(Map<String,Object> profile,Map<String,Object> snapshot,boolean fan){return "Nhặt xa "+Data.section(profile,"loot").get("range")+" · "+snapshot.getOrDefault("skillBarModel",List.of())+" · "+(fan?"có Quạt":"không Quạt")+" · trang bị #"+Objects.toString(snapshot.get("equipmentSignature"),"chưa đo").substring(0,Math.min(6,Objects.toString(snapshot.get("equipmentSignature"),"chưa đo").length()));}
    Map<String,Object> propose(String server,Map<String,Object> request)throws Exception {
        if(!request.keySet().equals(Set.of("fingerprint","maxDeathsPerHour","minMinutes")))throw new IllegalArgumentException("INVALID_MAP_PROPOSAL");
        String fingerprint=Data.str(request,"fingerprint");if(!fingerprint.matches("[a-f0-9]{64}"))throw new IllegalArgumentException("MAP_CONTEXT_REQUIRED");
        Object raw=request.get("maxDeathsPerHour");if(!(raw instanceof Number n)||!Double.isFinite(n.doubleValue())||n.doubleValue()<0||n.doubleValue()>60)throw new IllegalArgumentException("INVALID_MAP_PROPOSAL");
        double max=n.doubleValue();int minutes=Data.integer(request,"minMinutes",2,10080);Map<Integer,Map<String,Object>> best=new TreeMap<>();
        for(Object value:(List<?>)summary(server).get("rows")){var row=Data.map(value);if(!fingerprint.equals(row.get("fingerprint"))||((Number)row.get("deathsPerHour")).doubleValue()>max||((Number)row.get("minutes")).doubleValue()<minutes)continue;
            int band=((Number)row.get("minLevel")).intValue();var old=best.get(band);if(old==null||((Number)row.get("expPerHour")).longValue()>((Number)old.get("expPerHour")).longValue()||Objects.equals(row.get("expPerHour"),old.get("expPerHour"))&&((Number)row.get("map")).intValue()<((Number)old.get("map")).intValue())best.put(band,row);
        }
        List<Object> bands=new ArrayList<>();for(var row:best.values())bands.add(Map.of("minLevel",row.get("minLevel"),"maxLevel",row.get("maxLevel"),"map",row.get("map"),"zone",-1));
        return Map.of("bands",bands,"fingerprint",fingerprint,"reviewRequired",true);
    }

}
