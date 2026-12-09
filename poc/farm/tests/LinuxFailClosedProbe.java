package nso.farm;
import java.nio.file.*;
/** Linux fail-closed probe, run where unshare -rn is blocked: no netns layer means no real worker (exit 1 otherwise). */
public final class LinuxFailClosedProbe {
    public static void main(String[] a)throws Exception{
        System.out.println("networkDenyAvailable="+nso.poc.common.Platform.networkDenyAvailable());
        try{nso.poc.common.Platform.networkDenyPrefix(Path.of("/x.sb"));System.out.println("FAIL prefix returned");}catch(IllegalStateException e){System.out.println("prefix refused: "+e.getMessage());}
        try(var w=new ProcessWorker(nso.poc.common.Platform.runtimeRoot().resolve("probe"),false,false)){w.start();System.out.println("FAIL worker started");System.exit(1);}
        catch(IllegalStateException e){System.out.println("ProcessWorker refused: "+e.getMessage());}
    }
}
