package nso.farm;
import java.nio.file.*;
import java.util.*;
import nso.poc.common.*;
import nso.poc.launcher.NsoPoc;
/** Real pinned PC binary, OS deny-all + JVM deny retained. Never logs in. */
public final class BridgeTests {
    static void check(boolean b,String reason){
        if(!b)throw new AssertionError(reason);
    }
    static Map<String,Object> call(NsoPoc.Runtime runtime,Map<String,Object> request)throws Exception {
        var response=Data.object(runtime.call(Json.write(request)));
        check(Boolean.TRUE.equals(response.get("ok")),Json.write(response));
        return Data.map(response.get("result"));
    }
    public static void main(String[] args)throws Exception {
        var c=NsoPoc.Config.parse(new String[]{
        },0);
        c.farmGuard=true;c.extraProps.add("nso.farm.guard=true");
        if(args.length>0)c.pocJar=Path.of(args[0]); // exercise a prepared build without replacing the active JAR
        c.state=Path.of(nso.poc.common.Platform.runtimeRoot()+"/bridge-test-"+ProcessHandle.current().pid());
        check(c.sandbox,"OS sandbox required");
        var runtime=new NsoPoc.Runtime(c);
        check(Boolean.TRUE.equals(runtime.probe().get("ok")),"hash pin");
        try{
            check(Boolean.TRUE.equals(runtime.start().get("ok")),"start");
            var snap=call(runtime,Map.of("cmd","snapshot"));
            check(Boolean.FALSE.equals(snap.get("inGame")),"must remain offline");
            System.out.println("PASS real bridge snapshot remains offline");
            var p=Profiles.defaults("01");
            Data.section(p,"account").put("username","offline-fixture");
            Data.section(Data.section(p,"support"),"autoHp").put("belowPercent",47);
            var configured=call(runtime,Map.of("cmd","configure","profile",p));
            check(Boolean.TRUE.equals(configured.get("guarded")),"fetch guard not installed");
            System.out.println("PASS real worker configure preflights guarded PC adapter");
            var denied=Data.object(runtime.call(Json.write(Map.of("cmd","login","username","offline-fixture","password","bridge-credential-canary"))));
            check(Boolean.FALSE.equals(denied.get("ok"))&&"NETWORK_GATE_P5".equals(denied.get("error")),"login gate");
            System.out.println("PASS credentials cannot trigger login before P5 authorization");
            var applied=call(runtime,Map.of("cmd","applyConfig","profile",p));
            var readback=Data.section(applied,"readback");
            check(((Number)readback.get("aM.dn")).intValue()==47,"HP threshold");
            check(Boolean.TRUE.equals(readback.get("B.at:Z")),"boolean at");
            check(((Number)readback.get("B.at:I")).intValue()==1,"int at collision");
            check(Boolean.FALSE.equals(readback.get("B.as:Z")),"buff activated offline");
            System.out.println("PASS real bridge config readback / duplicate names by descriptor");
            List<?> servers=(List<?>)Data.parse(new String(BridgeTests.class.getResourceAsStream("/farm/servers.json").readAllBytes()));
            var appliedServers=call(runtime,Map.of("cmd","setServers","servers",servers));
            check(((Number)appliedServers.get("count")).intValue()==14,"server count");
            check(((List<?>)appliedServers.get("names")).get(0).equals("Bokken"),"server names");
            System.out.println("PASS real bridge 14 server arrays + NJlink overwrite");
            var frame=Data.object(runtime.call("{\"cmd\":\"frame\"}"));
            check(Boolean.TRUE.equals(frame.get("ok")),Json.write(frame));
            byte[] png=Base64.getDecoder().decode((String)frame.get("result"));
            check(png.length>100&&png[0]==(byte)137&&png[1]==80,"PNG");
            Files.write(c.state.resolve("frame.png"),png);
            System.out.println("PASS real bridge PNG capture");
            call(runtime,Map.of("cmd","keyDown","key","UP"));
            call(runtime,Map.of("cmd","keyUp","key","UP"));
            call(runtime,Map.of("cmd","pointerDown","x",10,"y",10));
            call(runtime,Map.of("cmd","pointerDrag","x",20,"y",20));
            call(runtime,Map.of("cmd","pointerUp","x",20,"y",20));
            call(runtime,Map.of("cmd","releaseAll"));
            System.out.println("PASS real bridge keyDown/keyUp/pointerDown/pointerDrag/pointerUp/releaseAll");
            var canary=Data.object(runtime.call("canary"));
            check(canary.toString().contains("denied"),"network canary");
            var net=Data.object(runtime.call("net"));
            check(Boolean.TRUE.equals(net.get("proxy_selector_hooked"))&&((List<?>)net.get("gcf_unhooked_schemes")).isEmpty(),"deny hooks");
            System.out.println("PASS deny-all canaries and audit hooks retained");
        }finally{
            var stopped=runtime.stop();
            check(Boolean.TRUE.equals(stopped.get("ok")),"stop");
            System.out.println("PASS worker stopped, no orphan");
            String log=Files.readString(c.state.resolve("logs/worker.log"));check(!log.contains("bridge-credential-canary"),"credential log leak");
            System.out.println("PASS guarded worker logs exclude credential canary");
        }
    }
}
