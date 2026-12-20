package nso.farm;

import java.nio.file.*;
import java.nio.file.attribute.PosixFilePermissions;
import java.io.IOException;
import java.util.*;
import nso.poc.common.Json;

/** Bounded per-slot history. Only numeric telemetry and machine codes cross this boundary. */
public final class SlotEvents {
    public static final int CAPACITY=200;
    static final long MAX_BYTES=1<<20;
    private static final Set<String> KEYS=Set.of("error","result","trigger","map","zone","level","bagFree","bagSize","sold","stored","dropped","reason","confirmed","action","deaths","from","to","points","skill","item","school");
    private final Map<String,Deque<Map<String,Object>>> rings=new HashMap<>();
    private final Path dir;
    private long writeFailures;
    public SlotEvents(Path root){dir=root.resolve("events");}
    public synchronized Map<String,Object> add(String id,long at,String code,Map<String,Object> detail) {
        Profiles.id(id);requireCode(code);
        Map<String,Object> safe=new LinkedHashMap<>();
        for(var e:detail.entrySet()) {
            if(!KEYS.contains(e.getKey()))throw new IllegalArgumentException("INVALID_EVENT_DETAIL");
            Object v=e.getValue();
            if(v instanceof String text){
                if(!("PROXY_FAILOVER".equals(code)&&Set.of("from","to").contains(e.getKey())&&text.matches("proxy-[a-zA-Z0-9_-]{1,40}")))requireCode(text);
            }
            else if(!(v instanceof Integer||v instanceof Long||v instanceof Short||v instanceof Byte))throw new IllegalArgumentException("INVALID_EVENT_DETAIL");
            safe.put(e.getKey(),v);
        }
        Map<String,Object> event=Map.of("at",at,"code",code,"detail",Map.copyOf(safe));
        var ring=rings.computeIfAbsent(id,k->new ArrayDeque<>());
        if(ring.size()==CAPACITY)ring.removeFirst();ring.addLast(event);
        try {
            Data.privateDir(dir);Path file=dir.resolve("slot-"+id+".jsonl");
            String line=Json.write(event)+"\n";
            if(Files.isSymbolicLink(file))throw new IOException("INVALID_EVENT_FILE");
            if(Files.exists(file))Files.setPosixFilePermissions(file,PosixFilePermissions.fromString("rw-------"));
            if(Files.exists(file)&&Files.size(file)+line.length()>MAX_BYTES)Files.move(file,file.resolveSibling(file.getFileName()+".1"),StandardCopyOption.REPLACE_EXISTING);
            if(!Files.exists(file))Files.createFile(file,PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rw-------")));
            Files.setPosixFilePermissions(file,PosixFilePermissions.fromString("rw-------"));
            Files.writeString(file,line,StandardOpenOption.APPEND);
        }catch(IOException failure){writeFailures++;} // disk evidence must not kill a healthy worker
        return event;
    }
    private static void requireCode(String code){if(code==null||!code.matches("[A-Z][A-Z0-9_]{0,80}"))throw new IllegalArgumentException("INVALID_EVENT_CODE");}
    public synchronized List<Map<String,Object>> since(String id,long at){Profiles.id(id);return rings.getOrDefault(id,new ArrayDeque<>()).stream().filter(e->((Number)e.get("at")).longValue()>at).toList();}
    public synchronized long writeFailures(){return writeFailures;}
    public synchronized void delete(String id)throws IOException{Profiles.id(id);rings.remove(id);Files.deleteIfExists(dir.resolve("slot-"+id+".jsonl"));Files.deleteIfExists(dir.resolve("slot-"+id+".jsonl.1"));}
}
