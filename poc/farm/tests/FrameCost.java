package nso.farm;

import java.nio.file.Path;
import java.util.*;
import nso.poc.common.Json;
import nso.poc.launcher.NsoPoc;

public final class FrameCost {
    public static void main(String[] args)throws Exception {
        for(String screen:List.of("176x220","800x480")){
            var c=NsoPoc.Config.parse(new String[]{},0);
            c.state=Path.of(args[2],screen);
            c.farmGuard=true;
            c.extraProps.add("nso.farm.guard=true");
            c.extraProps.add("nso.worker.screen="+screen);
            c.pocJar=Path.of(System.getProperty("nso.soak.jar"));
            var runtime=new NsoPoc.Runtime(c);
            if(!c.sandbox||!Boolean.TRUE.equals(runtime.probe().get("ok")))throw new IllegalStateException("guard");
            try {
                if(!Boolean.TRUE.equals(runtime.start().get("ok")))throw new IllegalStateException("start");
                long pid=runtime.livePid().orElseThrow().pid();
                Thread.sleep(15000);
                for(int fps:List.of(0,2,10)){
                    var cpu=new DoubleSummaryStatistics();
                    var rss=new DoubleSummaryStatistics();
                    long start=System.nanoTime();
                    var before=SoakRecorder.hostStats(pid);
                    int count=0;
                    int hz=Math.max(1,fps);
                    for(int i=0;i<30*hz;i++){
                        if(i%hz==0){
                            call(runtime,"snapshot");
                            var stats=SoakRecorder.hostStats(pid);
                            if(stats.get("cpuPct") instanceof Number v)cpu.accept(v.doubleValue());
                            rss.accept(((Number)stats.get("rssKb")).doubleValue()/1024);
                        }
                        if(fps>0){call(runtime,"frame");count++;}
                        Thread.sleep(Math.max(0,(start+(i+1)*1000000000L/hz-System.nanoTime())/1000000));
                    }
                    double seconds=(System.nanoTime()-start)/1e9;
                    double percent=before.get("cpuMs") instanceof Number a&&SoakRecorder.hostStats(pid).get("cpuMs") instanceof Number b?
                        (b.doubleValue()-a.doubleValue())/10/seconds:cpu.getCount()>0?cpu.getAverage():-1;
                    System.out.printf(Locale.ROOT,"%s fps=%d measured=%.2f cpuPct=%.2f avgMiB=%.2f peakMiB=%.2f%n",screen,fps,count/seconds,percent,rss.getAverage(),rss.getMax());
                }
            }finally{runtime.stop();}
        }
    }
    static void call(NsoPoc.Runtime runtime,String cmd)throws Exception{
        var response=Data.object(runtime.call(Json.write(Map.of("cmd",cmd))));
        if(!Boolean.TRUE.equals(response.get("ok")))throw new IllegalStateException(cmd+" failed");
    }
}
