package nso.farm;

import java.nio.file.*;
import java.util.*;
import nso.poc.common.Json;

/** Numeric observations only. A template's existence in RMS is not evidence of a spawn location. */
final class WorldAtlas {
    private final Path root;
    private final Map<String,Map<String,Object>> cache=new HashMap<>();
    private static final int MAX_BYTES=2<<20;
    WorldAtlas(Path root){this.root=root;}
    private Path file(String server){
        GameCatalog.file(root,server);
        return root.resolve("atlas").resolve(server+".json");
    }
    private Map<String,Object> read(String server)throws Exception{
        var data=cache.get(server);
        if(data!=null)return data;
        Path path=file(server);
        if(!Files.isRegularFile(path,LinkOption.NOFOLLOW_LINKS))return Map.of();
        if(Files.size(path)>MAX_BYTES)throw new IllegalStateException("CATALOG_TOO_LARGE");
        data=Data.object(Files.readString(path),MAX_BYTES);
        if(!server.equals(data.get("server")))throw new IllegalStateException("INVALID_SERVER");
        cache.put(server,data);
        return data;
    }
    synchronized String json(String server)throws Exception{return Json.write(read(server));}
    synchronized void observe(String server,int version,Map<String,Object> sample,long now)throws Exception{
        int map=Data.integer(sample,"map",0,255),zone=Data.integer(sample,"zone",0,127);
        var data=read(server);
        Map<String,Object> maps=new TreeMap<>();
        if(Objects.equals(data.get("version"),(long)version))maps.putAll(Data.section(data,"maps"));
        String key=Integer.toString(map);
        var prior=maps.containsKey(key)?Data.section(maps,key):Map.<String,Object>of();
        var mobs=new TreeMap<String,Object>();var npcs=new TreeSet<Integer>();var zones=new TreeSet<Integer>();
        if(!prior.isEmpty()){
            mobs.putAll(Data.section(prior,"mobs"));
            collect(prior,"npcs",npcs,255);collect(prior,"zones",zones,127);
        }
        zones.add(zone);collect(sample,"npcs",npcs,255);
        for(Object raw:(List<?>)sample.get("mobs")){
            var entry=Data.map(raw);
            String id=Integer.toString(Data.integer(entry,"id",0,32767));
            int level=Data.integer(entry,"level",1,255);
            var old=mobs.get(id);
            int min=level,max=level;
            if(old!=null){
                min=Math.min(level,Data.integer(Data.map(old),"min",1,255));
                max=Math.max(level,Data.integer(Data.map(old),"max",1,255));
            }
            mobs.put(id,Map.of("min",(long)min,"max",(long)max));
        }
        var row=new LinkedHashMap<String,Object>();
        row.put("mobs",mobs);row.put("npcs",npcs.stream().map(Integer::longValue).toList());
        row.put("zones",zones.stream().map(Integer::longValue).toList());
        row.put("changedAt",prior.getOrDefault("changedAt",now));
        if(row.equals(prior))return;
        row.put("changedAt",now);maps.put(key,row);
        var next=Map.<String,Object>of("server",server,"version",(long)version,"maps",maps);
        String json=Json.write(next);
        if(json.length()>MAX_BYTES)throw new IllegalStateException("CATALOG_TOO_LARGE");
        Data.save(file(server),json);cache.put(server,next);
    }
    private static void collect(Map<String,Object> source,String key,Set<Integer> result,int max){
        for(Object value:(List<?>)source.get(key))result.add(Data.integer(Map.of("id",value),"id",0,max));
    }
}
