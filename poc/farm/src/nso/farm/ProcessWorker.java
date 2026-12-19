package nso.farm;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.TimeUnit;
import nso.poc.common.*;
import nso.poc.launcher.NsoPoc;
/** Both peers use JSON-line UDS. Real configure/login/activation remain gated. */
public final class ProcessWorker implements Worker {
    static void heapLimit(NsoPoc.Config config,String mib){
        if(mib==null||mib.isBlank())return;
        if(!mib.matches("[0-9]{2,4}")||Integer.parseInt(mib)<64||Integer.parseInt(mib)>4096)
            throw new IllegalArgumentException("INVALID_WORKER_HEAP");
        config.jvmOpts.add("-Xmx"+mib+"m");
    }
    private final Path dir;
    private final boolean fake;
    private final boolean activationAllowed;
    private final Path networkPolicy;
    private Process process;
    private NsoPoc.Runtime runtime;
    private GameEgressRelay relay;
    private final Secrets secrets;
    public ProcessWorker(Path dir,boolean fake){
        this(dir,fake,false);
    }
    public ProcessWorker(Path dir,boolean fake,boolean activationAllowed){
        this(dir,fake,activationAllowed,null);
    }
    public ProcessWorker(Path dir,boolean fake,boolean activationAllowed,Path networkPolicy){
        this(dir,fake,activationAllowed,networkPolicy,null);
    }
    /** secrets: only for a SOCKS5 live policy; the relay (in this daemon process) reads the proxy password per connection. */
    public ProcessWorker(Path dir,boolean fake,boolean activationAllowed,Path networkPolicy,Secrets secrets){
        this.secrets=secrets;
        this.networkPolicy=networkPolicy;
        this.activationAllowed=activationAllowed;
        this.dir=dir;
        this.fake=fake;
    }
    static final int FRAME_REPLY_LIMIT=8<<20;
    private String screen="176x220";private boolean hideHud;
    private Path gameJar;private String gameSha256;private String rmsSuiteName=GameCatalog.SUITE;
    @Override public void display(Map<String,Object> display) {
        String size=Data.str(display,"screen");
        if(!Profiles.SCREENS.contains(size))throw new IllegalArgumentException("INVALID_SCREEN_SIZE");
        screen=size;hideHud=Data.bool(display,"hideHud");
    }
    @Override public void game(Path jar,String sha256,String suite) {
        this.gameJar=jar;this.gameSha256=sha256;
        this.rmsSuiteName=(suite==null||suite.isBlank())?GameCatalog.SUITE:suite;
    }
    public void start()throws Exception {
        Data.privateDir(dir);
        if(fake){
            // A stale fake endpoint is never reused; workers terminate when their owning daemon exits.
            Files.deleteIfExists(dir.resolve("control.sock"));
            String cp=System.getProperty("java.class.path");
            process=new ProcessBuilder(Path.of(System.getProperty("java.home"),"bin/java").toString(),"-Djava.awt.headless=true","-cp",cp,FakeWorkerMain.class.getName(),dir.resolve("control.sock").toString(),Long.toString(ProcessHandle.current().pid())).redirectOutput(ProcessBuilder.Redirect.DISCARD).redirectError(ProcessBuilder.Redirect.DISCARD).start();
            long deadline=System.nanoTime()+5_000_000_000L;
            boolean ready=false;
            while(process.isAlive()&&System.nanoTime()<deadline) {
                if(Files.exists(dir.resolve("control.sock")))try {
                    request(Map.of("cmd","ping"));
                    ready=true;
                    break;
                }catch(java.io.IOException transientBindRace) {
                    /* bind creates a path before listen is ready */
                }
                Thread.sleep(10);
            }
            if(!ready)throw new IllegalStateException("WORKER_START_TIMEOUT");
        } else {
            NsoPoc.Config config=NsoPoc.Config.parse(new String[]{
            },0);
            config.state=dir;
            config.farmGuard=true;
            if(Platform.os()==Platform.Os.LINUX)heapLimit(config,System.getenv("NSO_WORKER_HEAP_MIB"));
            if(gameJar!=null) {
                if(gameSha256==null||!gameSha256.matches("[a-f0-9]{64}"))throw new IllegalStateException("INVALID_MOD_ID");
                if(!Files.isRegularFile(gameJar)||!gameSha256.equals(NsoPoc.sha256(gameJar)))throw new IllegalStateException("MOD_HASH_MISMATCH");
                Path modDir=dir.resolve("mod");Data.privateDir(modDir);
                Path copy=modDir.resolve("mod-"+gameSha256.substring(0,12)+".jar");
                Files.copy(gameJar,copy,StandardCopyOption.REPLACE_EXISTING);
                Files.setPosixFilePermissions(copy,java.nio.file.attribute.PosixFilePermissions.fromString("rw-------"));
                if(!gameSha256.equals(NsoPoc.sha256(copy)))throw new IllegalStateException("MOD_HASH_MISMATCH");
                config.game=copy;
                config.expectedGameSha256=gameSha256;
                config.extraProps.add("nso.farm.gameSha256="+gameSha256);
            }
            if(networkPolicy!=null) {
                P5Policy policy=P5Policy.read(networkPolicy);policy.requireApproved();
                relay=new GameEgressRelay(policy,dir.resolve("egress.sock"),secrets);relay.start();
                config.extraProps.add("nso.farm.relaySocket="+relay.socket());
                Path sandbox=dir.resolve("p5-network.sb");Data.save(sandbox,policy.osSandbox());config.sandboxProfile=sandbox;
                config.extraProps.add("nso.farm.networkPolicy="+networkPolicy.toAbsolutePath());
                if(policy.targetMap()>=0)config.extraProps.add("nso.farm.targetMap="+policy.targetMap());
            }
            config.extraProps.add("nso.farm.guard=true");
            config.extraProps.add("nso.worker.screen="+screen);
            if(hideHud)config.extraProps.add("nso.farm.hideHud=true");
            if(activationAllowed)config.extraProps.add("nso.farm.activation=true");
            config.extraProps.add("nso.farm.ownerPid="+ProcessHandle.current().pid());
            config.extraProps.add("nso.farm.ownerStart="+ProcessHandle.current().info().startInstant().orElseThrow());
            if(!config.sandbox)throw new IllegalStateException("OS_NETWORK_DENY_REQUIRED");
            runtime=new NsoPoc.Runtime(config);
            if(!Boolean.TRUE.equals(runtime.probe().get("ok")))throw new IllegalStateException("ARTIFACT_PIN_MISMATCH");
            if(!Boolean.TRUE.equals(runtime.start().get("ok")))throw new IllegalStateException("WORKER_START_FAILED");
        }
    }
    public boolean alive(){
        try{
            return fake?process!=null&&process.isAlive():runtime!=null&&runtime.livePid().isPresent();
        }catch(java.io.IOException e){
            return false;
        }
    }
    public long pid(){
        try{
            return fake?(process!=null&&process.isAlive()?process.pid():-1):runtime==null?-1:runtime.livePid().map(ProcessHandle::pid).orElse(-1L);
        }catch(java.io.IOException e){
            return -1;
        }
    }
    public Path rmsSuite(){
        return fake?null:dir.resolve("home/.microemulator").resolve(rmsSuiteName);
    }
    public String networkFailure(){
        return relay==null?null:relay.failure();
    }
    public Map<String,Object> request(Map<String,Object> command)throws Exception {
        Map<String,Object> wire=command;
        if(!fake&&"applyConfig".equals(command.get("cmd"))) {
            wire=new LinkedHashMap<>(command);wire.put("cmd","activate");
        }
        // A frame of a large screen (up to 1280x720 PNG, base64) is far above the 64 KiB control-reply limit.
        int limit="frame".equals(wire.get("cmd"))?FRAME_REPLY_LIMIT:"inventory".equals(wire.get("cmd"))?1<<20:65536;
        var response=Data.object(ControlClient.call(dir.resolve("control.sock"),Json.write(wire),6000,Math.max(limit,1<<20)),limit);
        if(!Boolean.TRUE.equals(response.get("ok"))){
            String code=Objects.toString(response.get("error"),"WORKER_COMMAND_FAILED");
            throw new IllegalStateException(code.matches("[A-Z][A-Z0-9_]{0,60}")?code:"WORKER_COMMAND_FAILED");
        }
        return Map.of("result",response.get("result"));
    }
    public void close()throws Exception {
        try {
        if(fake&&process!=null){
            process.destroy();
            if(!process.waitFor(2,TimeUnit.SECONDS)){
                process.destroyForcibly();
                if(!process.waitFor(2,TimeUnit.SECONDS))throw new IllegalStateException("STOP_FAILED");
            }
        }
        else if(runtime!=null){
            if(!Boolean.TRUE.equals(runtime.stop().get("ok")))throw new IllegalStateException("STOP_FAILED");
        }
        }finally{if(relay!=null)relay.close();}
    }
    public void purge()throws Exception {
        if(alive())throw new IllegalStateException("WORKER_STILL_ALIVE");
        if(Files.exists(dir))try(var files=Files.walk(dir)){
            for(Path path:files.sorted(Comparator.reverseOrder()).toList())Files.delete(path);
        }
    }
    public static Object result(Map<String,Object> response){
        return response.get("result");
    }
}
