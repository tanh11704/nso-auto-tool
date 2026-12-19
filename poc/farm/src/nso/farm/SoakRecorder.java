package nso.farm;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.nio.file.attribute.PosixFilePermissions;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.TimeUnit;
import nso.poc.common.Json;

/**
 * Soak evidence written by the daemon itself: one JSON line per running slot per interval in
 * {@code metrics/slot-XX.jsonl} (0600, rotated at {@link #MAX_BYTES} with one previous file kept). Process metrics come
 * from macOS {@code ps}/{@code lsof} or Linux {@code /proc} for the worker PID and are sampled outside the slot manager's lock. Lines hold
 * state, counters, game progress and rates only: no account name, password, token or network address.
 */
public final class SoakRecorder {
    public static final long MAX_BYTES=5L<<20;
    private final Path dir;
    private final ProcessStats stats;
    /** Reads RSS (KiB), thread count and open FDs of one process; any value may be absent. */
    public interface ProcessStats { Map<String,Object> sample(long pid); }
    public SoakRecorder(Path root){this(root,SoakRecorder::hostStats);}
    static Map<String,Object> hostStats(long pid){
        var result=nso.poc.common.Platform.os()==nso.poc.common.Platform.Os.LINUX?linuxStats(Path.of("/proc"),pid):macStats(pid);
        ProcessHandle.of(pid).flatMap(p->p.info().totalCpuDuration()).ifPresent(t->result.put("cpuMs",t.toMillis()));
        return result;
    }
    /** Linux: VmRSS and Threads from /proc/PID/status, open descriptors from /proc/PID/fd (same owner only). */
    static Map<String,Object> linuxStats(Path proc,long pid){
        Map<String,Object> out=new LinkedHashMap<>();
        Path base=proc.resolve(Long.toString(pid));
        try{
            for(String line:Files.readAllLines(base.resolve("status"),StandardCharsets.UTF_8)){
                String[] kv=line.split(":\\s+",2);if(kv.length!=2)continue;
                if(kv[0].equals("VmRSS")&&kv[1].matches("[0-9]+ kB"))out.put("rssKb",Long.parseLong(kv[1].split(" ")[0]));
                if(kv[0].equals("Threads")&&kv[1].matches("[0-9]+"))out.put("threads",Long.parseLong(kv[1]));
            }
        }catch(IOException|RuntimeException unreadable){/* process gone: metrics are evidence only */}
        try(var fds=Files.list(base.resolve("fd"))){out.put("openFiles",fds.count());}catch(IOException|RuntimeException unreadable){/* evidence only */}
        return out;
    }
    SoakRecorder(Path root,ProcessStats stats){dir=root.resolve("metrics");this.stats=stats;}
    /** Appends one line per target; returns the lines written, for tests. */
    public List<Map<String,Object>> record(List<Map<String,Object>> targets)throws IOException {
        Data.privateDir(dir);
        List<Map<String,Object>> written=new ArrayList<>();
        for(Map<String,Object> target:targets) {
            Map<String,Object> line=new LinkedHashMap<>();
            line.put("ts",Instant.now().toString());
            line.putAll(target);
            long pid=target.get("pid") instanceof Number n?n.longValue():-1;
            line.remove("pid");
            line.putAll(pid>0?stats.sample(pid):Map.of());
            String slot=(String)target.get("slot");Profiles.id(slot);
            append(dir.resolve("slot-"+slot+".jsonl"),Json.write(line)+"\n");
            written.add(line);
        }
        return written;
    }
    private static void append(Path file,String line)throws IOException {
        if(Files.exists(file)&&Files.size(file)+line.length()>MAX_BYTES)
            Files.move(file,file.resolveSibling(file.getFileName()+".1"),StandardCopyOption.REPLACE_EXISTING);
        if(!Files.exists(file))Files.createFile(file,PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rw-------")));
        Files.writeString(file,line,StandardCharsets.UTF_8,StandardOpenOption.APPEND);
    }
    /** macOS: ps for RSS and threads (-M prints one line per thread after a header), lsof for open descriptors. */
    static Map<String,Object> macStats(long pid) {
        Map<String,Object> out=new LinkedHashMap<>();
        String rss=run("/bin/ps","-o","rss=","-p",Long.toString(pid));
        if(rss!=null&&rss.trim().matches("[0-9]+"))out.put("rssKb",Long.parseLong(rss.trim()));
        String threads=run("/bin/ps","-M","-p",Long.toString(pid));
        if(threads!=null){long lines=threads.lines().filter(l->!l.isBlank()).count();if(lines>1)out.put("threads",lines-1);}
        String cpu=run("/bin/ps","-o","%cpu=","-p",Long.toString(pid));
        if(cpu!=null&&cpu.trim().matches("[0-9]+([.,][0-9]+)?"))out.put("cpuPct",Double.parseDouble(cpu.trim().replace(',','.')));
        String fds=run("/usr/sbin/lsof","-n","-P","-p",Long.toString(pid),"-Ff");
        if(fds!=null){long lines=fds.lines().filter(l->l.matches("f[0-9]+")).count();if(lines>0)out.put("openFiles",lines);}
        return out;
    }
    private static String run(String... command) {
        try {
            Process p=new ProcessBuilder(command).redirectError(ProcessBuilder.Redirect.DISCARD).start();
            byte[] out=p.getInputStream().readNBytes(1<<20);
            if(!p.waitFor(5,TimeUnit.SECONDS)){p.destroyForcibly();return null;}
            return p.exitValue()==0?new String(out,StandardCharsets.UTF_8):null;
        }catch(IOException|InterruptedException e){return null;}
    }
}
