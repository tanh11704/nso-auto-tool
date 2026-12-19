package nso.farm;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.Instant;
import java.util.*;
import nso.poc.common.Json;
import nso.poc.rms.RmsStoreInspector;

/**
 * Map/NPC/mob/item names for one server, taken from the data the game server itself sent to the client: the RMS caches
 * the client writes after login ({@code vjmap}, {@code vjitem}). Record layouts follow the client's own loaders,
 * verified against the pinned PC binary: {@code bH.c(DataInputStream)} (map names → {@code cF.bm}, NPC → {@code cD.a},
 * mob → {@code cC.a}) and {@code bH.a(DataInputStream)} (item options → {@code bP.a}, item templates → {@code aX}).
 * IDs are the array index, as the client assigns them. Parsing is strict: bounded counts and no trailing bytes,
 * otherwise the record is rejected rather than half-read. Nothing here is downloaded; names differ per server.
 */
public final class GameCatalog {
    private GameCatalog() {
    }
    public static final String SUITE="suite-nsotien";
    private static final int MAX_NAME=120;

    /** Map record (vjmap): version, map names, NPC templates, mob templates. */
    public static Map<String,Object> parseMaps(byte[] record)throws IOException {
        DataInputStream in=new DataInputStream(new ByteArrayInputStream(record));
        Map<String,Object> out=new LinkedHashMap<>();
        out.put("mapVersion",(int)in.readByte());
        int count=in.readUnsignedByte();List<Object> maps=new ArrayList<>();
        for(int id=0;id<count;id++)maps.add(row(id,"name",name(in.readUTF())));
        int npcCount=in.readByte();if(npcCount<0)throw new IOException("CATALOG_RECORD_INVALID");
        List<Object> npcs=new ArrayList<>();
        for(int id=0;id<npcCount;id++) {
            String npc=name(in.readUTF());in.readShort();in.readShort();in.readShort();
            int menus=in.readByte();if(menus<0)throw new IOException("CATALOG_RECORD_INVALID");
            List<List<String>> choices=new ArrayList<>();
            for(int m=0;m<menus;m++){
                int lines=in.readByte();if(lines<0)throw new IOException("CATALOG_RECORD_INVALID");
                List<String> labels=new ArrayList<>();
                for(int l=0;l<lines;l++)labels.add(name(in.readUTF()));
                choices.add(labels);
            }
            var template=row(id,"name",npc);template.put("menus",choices);npcs.add(template);
        }
        int mobCount=in.readShort();if(mobCount<0)throw new IOException("CATALOG_RECORD_INVALID");
        List<Object> mobs=new ArrayList<>();
        for(int id=0;id<mobCount;id++) {
            int type=in.readByte();String mob=name(in.readUTF());int hp=in.readInt();in.readByte();in.readByte();
            Map<String,Object> m=row(id,"name",mob);m.put("type",type);m.put("hp",hp);mobs.add(m);
        }
        if(in.available()!=0)throw new IOException("CATALOG_RECORD_TRAILING_BYTES");
        out.put("maps",maps);out.put("npcs",npcs);out.put("mobs",mobs);
        return out;
    }
    /** Item record (vjitem): version, item option labels, item templates (type, gender, name, description, level, ...). */
    public static Map<String,Object> parseItems(byte[] record)throws IOException {
        DataInputStream in=new DataInputStream(new ByteArrayInputStream(record));
        Map<String,Object> out=new LinkedHashMap<>();
        out.put("itemVersion",(int)in.readByte());
        int optionCount=in.readUnsignedByte();List<Object> options=new ArrayList<>();
        for(int id=0;id<optionCount;id++){Map<String,Object> o=row(id,"label",name(in.readUTF()));o.put("kind",(int)in.readByte());options.add(o);}
        int count=in.readShort();if(count<0)throw new IOException("CATALOG_RECORD_INVALID");
        List<Object> items=new ArrayList<>();
        for(int id=0;id<count;id++) {
            int type=in.readByte(),gender=in.readByte();String item=name(in.readUTF());String description=name(in.readUTF());int level=in.readByte();in.readShort();in.readShort();in.readBoolean();
            Map<String,Object> m=row(id,"name",item);m.put("description",description);m.put("type",type);m.put("gender",gender);m.put("level",level);items.add(m);
        }
        if(in.available()!=0)throw new IOException("CATALOG_RECORD_TRAILING_BYTES");
        out.put("itemOptions",options);out.put("items",items);
        return out;
    }
    /** Reads the client's RMS caches from a MicroEmulator suite directory; neither file is modified. */
    public static Map<String,Object> fromRms(Path suite,String server)throws Exception {
        if(server==null||!server.matches("[A-Za-z0-9 _-]{1,40}"))throw new IllegalArgumentException("INVALID_SERVER");
        Map<String,Object> out=new LinkedHashMap<>();
        out.put("schemaVersion",2);out.put("server",server);out.put("source","client-rms");out.put("importedAt",Instant.now().toString());
        out.putAll(parseMaps(record(suite.resolve("vjmap.rs"))));
        out.putAll(parseItems(record(suite.resolve("vjitem.rs"))));
        return out;
    }
    private static byte[] record(Path file)throws IOException {
        if(!Files.isRegularFile(file))throw new IOException("CATALOG_NOT_CACHED");
        var store=RmsStoreInspector.parse(file);
        if(store.error!=null||store.records.size()!=1)throw new IOException("CATALOG_RECORD_INVALID");
        return store.records.values().iterator().next();
    }
    /** Stable cache key: a changed server data version means a new import. */
    public static String version(Map<String,Object> catalog){return catalog.get("mapVersion")+"/"+catalog.get("itemVersion");}
    public static Path file(Path root,String server){
        if(server==null||!server.matches("[A-Za-z0-9 _-]{1,40}"))throw new IllegalArgumentException("INVALID_SERVER");
        return root.resolve("catalog").resolve(server.replace(' ','_')+".json");
    }
    public static void save(Path root,Map<String,Object> catalog)throws Exception {
        Data.privateDir(root.resolve("catalog"));
        String json=Json.write(catalog);
        if(json.getBytes(StandardCharsets.UTF_8).length>4<<20)throw new IllegalStateException("CATALOG_TOO_LARGE");
        Data.save(file(root,Data.str(catalog,"server")),json);
    }
    /**
     * The stored catalog as JSON text. It is larger than the strict request parser's bound, and only ever written by
     * {@link #save} from a strictly parsed record, so the daemon serves it as is instead of re-parsing it.
     */
    public static String load(Path root,String server)throws Exception {
        Path f=file(root,server);
        if(!Files.isRegularFile(f,LinkOption.NOFOLLOW_LINKS))throw new IllegalStateException("CATALOG_NOT_AVAILABLE");
        if(Files.size(f)>4<<20)throw new IllegalStateException("CATALOG_TOO_LARGE");
        return Files.readString(f,StandardCharsets.UTF_8);
    }
    private static Map<String,Object> row(int id,String key,String value){Map<String,Object> m=new LinkedHashMap<>();m.put("id",id);m.put(key,value);return m;}
    /** Server strings go to a web page: strip control characters and bound the length; the UI still renders them as text. */
    private static String name(String raw){
        StringBuilder b=new StringBuilder();
        for(int i=0;i<raw.length()&&b.length()<MAX_NAME;i++){char c=raw.charAt(i);if(c>=32&&c!=127)b.append(c);}
        return b.toString().trim();
    }
}
