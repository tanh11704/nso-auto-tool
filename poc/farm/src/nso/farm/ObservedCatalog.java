package nso.farm;

import java.nio.file.*;
import java.util.*;
import nso.poc.common.Json;

/** Per-server evidence, received only from the worker; HTTP cannot manufacture observations. */
final class ObservedCatalog {
    private final Path root;
    private final Map<String,Map<String,Object>> cache=new HashMap<>();
    ObservedCatalog(Path root){this.root=root;}
    static Map<String,Object> empty(String server){return new LinkedHashMap<>(Map.of("schemaVersion",1,"server",server,"generation",0,"shops",new ArrayList<>(),"books",new ArrayList<>(),"equipment",new ArrayList<>(),"blocked",new ArrayList<>()));}
    private Path file(String server){GameCatalog.file(root,server);return root.resolve("catalog").resolve(server.replace(' ','_')+"-observed.json");}
    synchronized Map<String,Object> get(String server)throws Exception {
        if(!cache.containsKey(server)) {
            Path f=file(server);var value=Files.exists(f)?Data.object(Files.readString(f),4_000_000):empty(server);
            if(!server.equals(value.get("server"))||Data.integer(value,"schemaVersion",1,1)!=1)throw new IllegalArgumentException("OBSERVED_DATA_INVALID");
            for(String kind:List.of("shops","books","equipment","blocked")){if(!(value.get(kind) instanceof List<?> rows)||rows.size()>2000)throw new IllegalArgumentException("OBSERVED_DATA_INVALID");for(Object row:rows)validate(kind,Data.map(row));}
            cache.put(server,value);
        }
        return Data.object(Json.write(cache.get(server)),4_000_000);
    }
    private static void signature(Map<String,Object> row){if(!Data.str(row,"signature").matches("[a-f0-9]{64}"))throw new IllegalArgumentException("OBSERVED_DATA_INVALID");}
    static Map<String,Object> validate(String kind,Map<String,Object> source) {
        var row=Data.copy(source);Set<String> expected=switch(kind){
            case "blocked"->Set.of("item","school","action","reason");
            case "shops"->Set.of("item","signature","type","level","gender","map","npc","menu","option","shop","index","currency","price");
            case "books"->Set.of("item","signature","type","level","gender","school","skill");
            case "equipment"->Set.of("item","signature","type","level","gender","school","slot");
            default->throw new IllegalArgumentException("OBSERVED_DATA_INVALID");};
        if(!row.keySet().equals(expected))throw new IllegalArgumentException("OBSERVED_DATA_INVALID");Data.integer(row,"item",0,32767);
        if(kind.equals("blocked")){Data.integer(row,"school",0,6);if(!Set.of("BUY","BOOK","EQUIP").contains(Data.str(row,"action"))||!Data.str(row,"reason").matches("[A-Z_]{1,60}"))throw new IllegalArgumentException("OBSERVED_DATA_INVALID");return row;}
        signature(row);Data.integer(row,"type",0,127);Data.integer(row,"level",0,150);Data.integer(row,"gender",0,2);
        if(kind.equals("shops")){
            Data.integer(row,"map",0,255);Data.integer(row,"npc",0,255);Data.integer(row,"menu",0,255);Data.integer(row,"option",0,255);Data.integer(row,"shop",2,38);Data.integer(row,"index",0,255);Data.integer(row,"price",1,Integer.MAX_VALUE);
            if(!Set.of("YEN","XU","GOLD","UNKNOWN").contains(Data.str(row,"currency")))throw new IllegalArgumentException("OBSERVED_DATA_INVALID");
        }else{Data.integer(row,"school",0,6);if(kind.equals("books"))Data.integer(row,"skill",0,127);else if(kind.equals("equipment"))Data.integer(row,"slot",0,31);else throw new IllegalArgumentException("OBSERVED_DATA_INVALID");}
        return row;
    }
    private static String key(String kind,Map<String,Object> row){
        if(kind.equals("shops"))return row.get("map")+":"+row.get("npc")+":"+row.get("menu")+":"+row.get("option")+":"+row.get("shop")+":"+row.get("index");
        return row.get("item")+":"+row.get("school")+":"+row.getOrDefault("gender","")+":"+row.getOrDefault("action","");
    }
    synchronized void merge(String server,String kind,Map<String,Object> source)throws Exception {
        var row=validate(kind,source);var value=get(server);List<Object> rows=new ArrayList<>((List<?>)value.get(kind));String key=key(kind,row);
        // A conflicting observed mapping is unsafe: blacklist instead of overwriting it with a guess.
        if(kind.equals("books"))for(Object old:rows){var existing=Data.map(old);if(key(kind,existing).equals(key)&&!Objects.equals(existing.get("skill"),row.get("skill"))){merge(server,"blocked",Map.of("item",row.get("item"),"school",row.get("school"),"action","BOOK","reason","OBSERVATION_CONFLICT"));return;}}
        rows.removeIf(old->key(kind,Data.map(old)).equals(key));rows.add(row);while(rows.size()>2000)rows.remove(0);value.put(kind,rows);
        Data.save(file(server),Json.write(value));cache.put(server,value);
    }
    synchronized Map<String,Object> clearBlocks(String server)throws Exception {var value=get(server);value.put("blocked",new ArrayList<>());value.put("generation",((Number)value.getOrDefault("generation",0)).intValue()+1);Data.save(file(server),Json.write(value));cache.put(server,value);return Data.object(Json.write(value),4_000_000);}
    synchronized Map<String,Object> hints(String server,Map<String,Object> profile,int school)throws Exception {
        var all=get(server);var out=empty(server);out.put("generation",all.getOrDefault("generation",0));
        Set<Integer> items=new HashSet<>();var support=Data.section(profile,"support");var potion=Data.section(support,"potion");
        for(String key:List.of("hpItem","mpItem"))items.add(((Number)potion.get(key)).intValue());items.add(((Number)Data.section(support,"foodPurchase").get("item")).intValue());
        for(String kind:List.of("shops","books","equipment","blocked")){
            List<Object> rows=new ArrayList<>();for(Object raw:(List<?>)all.get(kind)){var row=Data.map(raw);if(kind.equals("shops")?!items.contains(((Number)row.get("item")).intValue()):((Number)row.get("school")).intValue()!=school)continue;rows.add(row);}
            out.put(kind,rows.subList(Math.max(0,rows.size()-64),rows.size()));
        }
        return out;
    }
    static boolean blocked(Map<String,Object> catalog,String action,int item,int school){for(Object raw:(List<?>)catalog.getOrDefault("blocked",List.of())){var row=Data.map(raw);if(action.equals(row.get("action"))&&((Number)row.get("item")).intValue()==item&&((Number)row.get("school")).intValue()==school)return true;}return false;}
    static Map<String,Object> known(Map<String,Object> catalog,String kind,LegacyInventory.Item item,int school,int gender){
        for(Object raw:(List<?>)catalog.getOrDefault(kind,List.of())){var row=Data.map(raw);if(((Number)row.get("item")).intValue()==item.id()&&((Number)row.get("school")).intValue()==school&&((Number)row.get("gender")).intValue()==gender&&item.signature().equals(row.get("signature")))return row;}return null;
    }
    static Map<String,Object> itemEvidence(LegacyInventory.Item item,LegacyInventory.World world){return new LinkedHashMap<>(Map.of("item",item.id(),"type",item.type(),"level",item.level(),"gender",world.gender(),"school",world.school(),"signature",item.signature()));}
}
