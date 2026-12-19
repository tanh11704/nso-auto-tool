package nso.farm;

import java.nio.file.*;
import java.time.Instant;
import java.util.*;
import nso.poc.common.Json;

final class Dashboard {
    private final Path root;
    Dashboard(Path root){this.root=root;}

    static Map<String,Object> template(Map<String,Object> profile){
        var out=new LinkedHashMap<String,Object>();
        for(String key:List.of("support","combat","loot","buff","daily","taThu","limits","schedule","cave","reputation","equip","inventory","forge","progression","points"))
            if(profile.containsKey(key))out.put(key,Data.copy(Data.section(profile,key)));
        if(out.containsKey("buff"))Data.section(out,"buff").keySet().removeAll(Set.of("targetName","targetSlot","targetSlots","perTarget"));
        return out;
    }
    synchronized void saveTemplate(String name,Map<String,Object> profile)throws Exception{
        if(!name.matches("[\\p{L}0-9_-][\\p{L}0-9 _-]{0,39}"))throw new IllegalArgumentException("INVALID_TEMPLATE_NAME");
        var dir=root.resolve("templates");Data.privateDir(dir);
        Data.save(dir.resolve(name+".json"),Json.write(template(profile)));
    }
    synchronized Map<String,Object> templates()throws Exception{
        var dir=root.resolve("templates");Data.privateDir(dir);
        var result=new TreeMap<String,Object>();
        try(var files=Files.list(dir)){
            for(Path path:files.filter(p->Files.isRegularFile(p,LinkOption.NOFOLLOW_LINKS)&&p.toString().endsWith(".json")).sorted().limit(100).toList()){
                String name=path.getFileName().toString();
                result.put(name.substring(0,name.length()-5),template(Data.object(Files.readString(path))));
            }
        }
        return result;
    }

    // One sample per minute. Never bridge gaps in recording or forward arbitrary worker fields.
    List<Map<String,Long>> metrics(String id,String query,long now)throws Exception{
        Profiles.id(id);
        if(!"hours=24".equals(query)&&!"hours=168".equals(query))throw new IllegalArgumentException("INVALID_METRICS_HOURS");
        int hours=Integer.parseInt(query.substring(6));
        long step=hours==24?300000:3600000,cutoff=now-hours*3600000L,previous=-1;
        var rows=new TreeMap<Long,Map<String,Long>>();
        for(String ext:List.of(".1","")){
            var path=root.resolve("metrics/slot-"+id+".jsonl"+ext);
            if(!Files.isRegularFile(path,LinkOption.NOFOLLOW_LINKS)||Files.size(path)>SoakRecorder.MAX_BYTES)continue;
            try(var reader=Files.newBufferedReader(path)){
                String line;
                while((line=reader.readLine())!=null){
                    try{
                        var sample=Data.object(line);
                        long at=Instant.parse(Data.str(sample,"ts")).toEpochMilli();
                        if(at<cutoff||at>now)continue;
                        long bucket=at-at%step;
                        var row=rows.computeIfAbsent(bucket,k->new TreeMap<>(Map.of("at",k,"deaths",0L,"onlineSeconds",0L)));
                        for(String key:List.of("level","exp","yen","hp","rssKb"))
                            if(sample.get(key) instanceof Number n)row.put(key,n.longValue());
                        if(Boolean.TRUE.equals(sample.get("inGame")))row.put("onlineSeconds",Math.min(step/1000,row.get("onlineSeconds")+60));
                        if(sample.get("deathCount") instanceof Number n){
                            long deaths=n.longValue();
                            if(previous>=0&&deaths>=previous)row.merge("deaths",deaths-previous,Long::sum);
                            previous=deaths;
                        }
                    }catch(IllegalArgumentException|java.time.DateTimeException malformed){/* incomplete tail */}
                }
            }
        }
        return List.copyOf(rows.values());
    }
}
