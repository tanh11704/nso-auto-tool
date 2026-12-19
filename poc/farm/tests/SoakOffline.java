package nso.farm;
import java.nio.file.*;
import java.time.*;
import java.util.*;
import nso.poc.common.*;
import nso.poc.launcher.NsoPoc;
/**
 * Offline soak: N real guarded workers (pinned game.jar, OS deny-all sandbox, never log in) polled the way the daemon
 * does (snapshot every second, frame every 2 s). SoakRecorder writes the same metrics/slot-XX.jsonl as the daemon, then
 * RSS slope and thread/FD drift after warm-up are judged. It exercises the worker JVM, emulator, control protocol and
 * frame capture; it does NOT exercise in-game logic, login or the network (that needs the P6 live soak).
 * Usage: SoakOffline MINUTES WORKERS STATE_DIR
 */
public final class SoakOffline {
    public static void main(String[] args)throws Exception {
        int minutes=Integer.parseInt(args[0]),count=Integer.parseInt(args[1]);Path state=Path.of(args[2]);
        if(!state.toString().startsWith(nso.poc.common.Platform.runtimeRoot()+"/"))throw new IllegalArgumentException("STATE_MUST_BE_UNDER_RUNTIME_ROOT "+nso.poc.common.Platform.runtimeRoot());
        if(minutes<1||minutes>24*60||count<1||count>16)throw new IllegalArgumentException("1-1440 minutes, 1-16 workers");
        String heap=System.getenv("NSO_WORKER_HEAP_MIB");
        if(heap!=null)System.out.println("heapLimitMiB="+heap);
        List<NsoPoc.Runtime> runtimes=new ArrayList<>();var recorder=new SoakRecorder(state);
        long warmup=Math.min(5,Math.max(1,minutes/6))*60_000L,end=System.currentTimeMillis()+minutes*60_000L,started=System.currentTimeMillis();
        int calls=0,errors=0;
        try {
            for(int i=1;i<=count;i++) {
                var c=NsoPoc.Config.parse(new String[]{},0);c.farmGuard=true;c.extraProps.add("nso.farm.guard=true");
                ProcessWorker.heapLimit(c,heap);
                c.state=state.resolve(String.format("%02d",i));
                if(System.getProperty("nso.soak.jar")!=null)c.pocJar=Path.of(System.getProperty("nso.soak.jar")); // isolated build, active JAR untouched
                if(!c.sandbox)throw new IllegalStateException("OS sandbox required");
                var r=new NsoPoc.Runtime(c);
                if(!Boolean.TRUE.equals(r.probe().get("ok")))throw new IllegalStateException("ARTIFACT_PIN_MISMATCH");
                if(!Boolean.TRUE.equals(r.start().get("ok")))throw new IllegalStateException("WORKER_START_FAILED");
                runtimes.add(r);
            }
            long nextSample=System.currentTimeMillis(),tick=0;
            while(System.currentTimeMillis()<end) {
                for(var r:runtimes) {
                    try {
                        calls++;var snap=Data.object(r.call(Json.write(Map.of("cmd","snapshot"))));
                        if(!Boolean.TRUE.equals(snap.get("ok"))||Boolean.TRUE.equals(Data.map(snap.get("result")).get("inGame")))errors++;
                        if(tick%2==0){calls++;var frame=Data.object(r.call(Json.write(Map.of("cmd","frame"))));if(!Boolean.TRUE.equals(frame.get("ok")))errors++;}
                    }catch(Exception failed){errors++;}
                }
                if(System.currentTimeMillis()>=nextSample) {
                    List<Map<String,Object>> targets=new ArrayList<>();
                    for(int i=0;i<runtimes.size();i++) {
                        long pid=runtimes.get(i).livePid().map(ProcessHandle::pid).orElse(-1L);
                        targets.add(new LinkedHashMap<>(Map.of("slot",String.format("%02d",i+1),"state",pid>0?"OFFLINE_POLLING":"EXITED","pid",pid,
                            "uptimeSeconds",(System.currentTimeMillis()-started)/1000,"calls",calls,"errors",errors)));
                    }
                    recorder.record(targets);nextSample+=30_000;
                }
                tick++;Thread.sleep(1000);
            }
        }finally{for(var r:runtimes)try{r.stop();}catch(Exception ignored){}}
        boolean ok=true;
        System.out.println("soak minutes="+minutes+" workers="+count+" calls="+calls+" errors="+errors+" warmupSeconds="+warmup/1000);
        if(errors>0){ok=false;System.out.println("FAIL control/frame errors="+errors);}
        for(int i=1;i<=count;i++) {
            List<Map<String,Object>> rows=new ArrayList<>();
            for(String line:Files.readAllLines(state.resolve("metrics/slot-"+String.format("%02d",i)+".jsonl")))rows.add(Data.object(line));
            var after=rows.stream().filter(r->((Number)r.get("uptimeSeconds")).longValue()*1000>=warmup&&r.containsKey("rssKb")).toList();
            if(after.size()<2){ok=false;System.out.println("INCONCLUSIVE slot "+i+": fewer than 2 samples after warm-up");continue;}
            double n=after.size(),sx=0,sy=0,sxx=0,sxy=0;
            for(var r:after){double x=((Number)r.get("uptimeSeconds")).doubleValue()/3600,y=((Number)r.get("rssKb")).doubleValue()/1024;sx+=x;sy+=y;sxx+=x*x;sxy+=x*y;}
            double slope=(n*sxy-sx*sy)/Math.max(1e-9,n*sxx-sx*sx);
            long tMin=after.stream().mapToLong(r->((Number)r.getOrDefault("threads",0L)).longValue()).min().orElse(0),tMax=after.stream().mapToLong(r->((Number)r.getOrDefault("threads",0L)).longValue()).max().orElse(0);
            long fMin=after.stream().mapToLong(r->((Number)r.getOrDefault("openFiles",0L)).longValue()).min().orElse(0),fMax=after.stream().mapToLong(r->((Number)r.getOrDefault("openFiles",0L)).longValue()).max().orElse(0);
            long rssFirst=((Number)after.get(0).get("rssKb")).longValue()/1024,rssLast=((Number)after.get(after.size()-1).get("rssKb")).longValue()/1024;
            var first=after.get(0);var last=after.get(after.size()-1);
            var memory=after.stream().mapToDouble(v->((Number)v.get("rssKb")).doubleValue()/1024).summaryStatistics();
            double cpu=first.get("cpuMs") instanceof Number a&&last.get("cpuMs") instanceof Number b?
                (b.doubleValue()-a.doubleValue())/10/(((Number)last.get("uptimeSeconds")).doubleValue()-((Number)first.get("uptimeSeconds")).doubleValue()):after.stream()
                .filter(v->v.get("cpuPct") instanceof Number).mapToDouble(v->((Number)v.get("cpuPct")).doubleValue()).average().orElse(-1);
            System.out.printf(Locale.ROOT,"slot %d avgMiB %.2f peakMiB %.2f cpuPct %.3f%n",i,memory.getAverage(),memory.getMax(),cpu);
            // Heuristic bounds; a short run cannot separate heap growth before the first full GC from a leak.
            boolean threads=tMax-tMin<=5,fds=fMax-fMin<=10,rss=minutes<30||slope<=50;
            ok&=threads&&fds&&rss;
            System.out.printf(Locale.ROOT,"%s slot %d rssMB %d->%d slopeMBperHour %.1f%s threads %d..%d fds %d..%d samples %d%n",threads&&fds&&rss?"PASS":"FAIL",i,rssFirst,rssLast,slope,minutes<30?" (not judged under 30 min)":"",tMin,tMax,fMin,fMax,after.size());
        }
        System.out.println(ok?"VERDICT PASS (offline worker only; in-game/network soak is P6)":"VERDICT FAIL");
        System.exit(ok?0:1);
    }
}
