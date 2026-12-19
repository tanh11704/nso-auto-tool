package nso.farm;
import java.net.*;
import java.nio.*;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import nso.poc.common.Json;
/** Deterministic offline peer, in a separate JVM per slot. Never opens an Internet socket. */
public final class FakeWorkerMain {
    public static void main(String[] a)throws Exception {
        Path socket=Path.of(a[0]);
        long parent=Long.parseLong(a[1]);
        Files.deleteIfExists(socket);
        Thread watchdog=new Thread(()->{
            try{
                while(ProcessHandle.of(parent).map(ProcessHandle::isAlive).orElse(false))Thread.sleep(1000);
            }catch(InterruptedException ignored){
            }
            System.exit(0);
        });
        watchdog.setDaemon(true);
        watchdog.start();
        try(ServerSocketChannel server=ServerSocketChannel.open(StandardProtocolFamily.UNIX)) {
            server.bind(UnixDomainSocketAddress.of(socket));
            var permissions=java.nio.file.attribute.PosixFilePermissions.fromString("rw-------");
            Files.setPosixFilePermissions(socket,permissions);
            Map<String,Object> profile=null,sharedTarget=Map.of(),homeAnchor=Map.of();
            List<?> sharedTargets=List.of();
            boolean buff=false,inGame=true,watchdogOff=false;
            boolean forgeRunning=false;String forgeLastReason="";long forgeSeq=0;
            int hpPotions=10,mpPotions=10;int level=50,targetMap=-1;int map=1,zone=0,mp=100,bagSize=24,bagFree=24,hp=100;boolean mainQuestRunning=false;boolean grind=false;int villageRequests=0;var recovery=new BuffRecovery();long simulationOffset=0;
            // Simulated daily quests: one quest per dailyStepMs at the "school" map 22, 20 a day, then the task ends.
            long dailyStartedAt=0,dailyStepMs=2000;int dailyCount=0;boolean dailyRunning=false,dailyStalled=false;String loginError="",loginMessage="";
            // Simulated Tà Thú: each start takes one turn (when no quest is held) and kills the quest mob after taThuStepMs.
            int caveTicks=0,repTicks=0;
            long taThuStartedAt=0,taThuStepMs=2000;int taThuRemaining=2;boolean taThuRunning=false,taThuQuest=false,taThuRefused=false;
            long started=System.currentTimeMillis();
            String name="";
            Runtime.getRuntime().addShutdownHook(new Thread(()->{
                try{
                    Files.deleteIfExists(socket);
                }catch(Exception ignored){
                }
            }));
            while(true)try(SocketChannel ch=server.accept()) {
                ByteBuffer b=ByteBuffer.allocate(65536);
                while(b.hasRemaining()){
                    int n=ch.read(b);
                    if(n<0||b.position()>0&&b.get(b.position()-1)=='\n')break;
                }
                b.flip();
                Map<String,Object> cmd=Data.object(StandardCharsets.UTF_8.decode(b).toString().trim());
                Object result;String refusal=null; // a refused command answers {"ok":false,"error":CODE}, like the real worker
                switch(Data.str(cmd,"cmd")) {
                    case "ping":result=Map.of("ready",true);
                    break;
                    case "configure": profile=Data.section(cmd,"profile");
                    name=Data.str(Data.section(profile,"account"),"characterName");
                    if(name.isBlank())name=Data.str(Data.section(profile,"account"),"username");
                    result=Map.of("configured",true);
                    break;
                    case "inventory":
                    result=Map.of("gearKnown",true,"gear",List.of(),"bag",List.of(),"simulated",true);
                    break;
                    case "snapshot":
                    if(profile!=null&&"BUFFER".equals(profile.get("role"))) {
                        var cfg=Data.section(profile,"buff");boolean enabled=Data.bool(cfg,"reviveSelf");long now=System.currentTimeMillis()+simulationOffset;
                        if(enabled&&hp>0&&!recovery.recovering()&&homeAnchor.isEmpty())homeAnchor=Map.of("map",map,"zone",zone,"x",100,"y",100);
                        boolean atHome=!homeAnchor.isEmpty()&&map==((Number)homeAnchor.get("map")).intValue()&&zone==((Number)homeAnchor.get("zone")).intValue();
                        var action=recovery.tick(hp>0,enabled,atHome,Data.integer(cfg,"reviveSelfWaitSeconds",10,600),now);
                        if(action==BuffRecovery.Action.VILLAGE){villageRequests++;recovery.requested(now);}
                        if(action==BuffRecovery.Action.HOME&&!homeAnchor.isEmpty()){map=((Number)homeAnchor.get("map")).intValue();zone=((Number)homeAnchor.get("zone")).intValue();}
                    }
                    Map<String,Object> snap=new LinkedHashMap<>();
                    snap.put("inGame",inGame);
                    if(!loginError.isEmpty()){snap.put("loginPhase","ERROR");snap.put("fatalError",loginError);if(!loginMessage.isEmpty())snap.put("loginMessage",loginMessage);}
                    snap.put("characterName",name);
                    snap.put("map",map);
                    snap.put("zone",zone);
                    snap.put("selfX",100);snap.put("selfY",100);snap.put("characterId",Integer.parseInt(Data.str(profile,"slot")));
                    snap.put("sharedTargets",sharedTargets);snap.put("sharedTarget",sharedTarget);snap.put("homeAnchor",homeAnchor);
                    snap.put("hp",hp);snap.put("villageRequests",villageRequests);snap.put("bagSize",bagSize);snap.put("bagFree",bagFree);snap.put("grindActive",grind);
                    snap.put("maxHp",100);
                    snap.put("mp",mp);
                    snap.put("maxMp",100);
                    snap.put("hpPotions",hpPotions);snap.put("mpPotions",mpPotions);snap.put("school",6);snap.put("equipmentSignature","0".repeat(64));snap.put("skillBarModel",List.of(-1,-1,-1,-1,-1));snap.put("level",level);snap.put("targetMap",targetMap);
                    snap.put("exp",(System.currentTimeMillis()-started)/1000);
                    snap.put("yen",(System.currentTimeMillis()-started)/100);
                    snap.put("buffActive",buff);snap.put("buffReason",hp<=0?"SELF_DEAD":recovery.recovering()?"SELF_RETURNING":"BUFFING");snap.put("selfRecovering",recovery.recovering());snap.put("selfVillageRequests",villageRequests);snap.put("selfReviveFailed",recovery.failed());
                    snap.put("buffEnabled",buff);
                    snap.put("skills",List.of(Map.of("id",10,"name","Skill buff mô phỏng","type",2,"cooldownMs",10000,"mp",5)));
                    snap.put("visibleCharacters",List.of("external"));
                    if(dailyRunning&&!dailyStalled) {
                        dailyCount=(int)Math.min(21,(System.currentTimeMillis()-dailyStartedAt)/dailyStepMs);
                        if(dailyCount>20)dailyRunning=false;
                    }
                    snap.put("mainQuest",Map.of("running",mainQuestRunning,"questIndex",level));
                    snap.put("daily",dailyRunning?Map.of("running",true,"count",dailyCount,"progress",0,"target",10,"questMap",2):Map.of("running",false,"count",dailyCount));
                    if(taThuRunning&&taThuQuest&&System.currentTimeMillis()-taThuStartedAt>=taThuStepMs){taThuRunning=false;taThuQuest=false;}
                    snap.put("cave",Map.of("running",caveTicks>0,"score",caveTicks,"hasQuest",true));
                    snap.put("reputation",Map.of("running",repTicks>0,"progress",repTicks,"result",repTicks>0?"":"DONE"));
                    if(caveTicks>0)caveTicks--;if(repTicks>0)repTicks--;
                    snap.put("taThu",taThuRunning?Map.of("running",true,"remaining",taThuRemaining,"hasQuest",taThuQuest,"progress",0,"target",1,"questMap",30,"mobVisible",false)
                        :Map.of("running",false,"remaining",taThuRemaining));
                    snap.put("forge",Map.of("running",forgeRunning,"phase",forgeRunning?"OPENING":"IDLE","attempts",0,"successes",0,"failures",0,"failStreak",0,"lastReason",forgeLastReason,"resumeRequired",false,"events",List.of()));
                    result=snap;
                    break;
                    case "applyConfig":if(profile==null)throw new IllegalStateException();
                    profile=Data.copy(Data.section(cmd,"profile"));
                    targetMap=cmd.get("targetMap") instanceof Number n&&n.intValue()>=0?n.intValue():map;
                    grind=!"BUFFER".equals(profile.get("role"));
                    buff=Boolean.TRUE.equals(cmd.get("buffActive"))&&!watchdogOff;
                    result=Map.of("buffActive",buff,"grindActive",!"BUFFER".equals(profile.get("role"))&&List.of("normal","elite","leader","huntTatl").stream().anyMatch(k->Boolean.TRUE.equals(Data.section(Data.section(cmd,"profile"),"combat").get(k))));
                    break;
                    case "resupply":result=Map.of("busy",false,"deactivated",false);break;
                    case "returnToVillage":if(hp>0){refusal="NOT_DEAD";}else villageRequests++;result=Map.of("requested",hp<=0);break;
                    case "deactivate":mainQuestRunning=false;buff=false;grind=false;dailyRunning=false;taThuRunning=false;forgeRunning=false;result=Map.of("activated",false);break;
                    case "coordination":sharedTargets=(List<?>)cmd.getOrDefault("targets",List.of());
                    for(Object raw:sharedTargets)if(!Profiles.targetSlots(profile).contains(Data.str(Data.map(raw),"sourceSlot")))throw new IllegalArgumentException("BUFF_TARGET_SLOT_NOT_SELECTED");
                    sharedTarget=Data.copy(Data.section(cmd,"target"));if(!Data.section(cmd,"home").isEmpty())homeAnchor=Data.copy(Data.section(cmd,"home"));
                    result=Map.of("updated",true);break;
                    case "mainQuest":
                    switch(Data.str(cmd,"action")) {
                        case "start"->{mainQuestRunning=true;grind=false;}
                        case "stop"->mainQuestRunning=false;
                        case "travel"->map=Data.integer(cmd,"map",0,255);
                        case "zone"->zone=Data.integer(cmd,"zone",0,29);
                        default->throw new IllegalArgumentException("UNSUPPORTED_DAILY_ACTION");
                    }
                    result=Map.of("running",mainQuestRunning);break;
                    case "cave":case "rest":case "reputation":
                    switch(Data.str(cmd,"action")){
                        case "start"->{grind=false;map=1;zone=0;
                            if("rest".equals(cmd.get("cmd")))map=DailyQuestController.REST_MAP;
                            if("cave".equals(cmd.get("cmd"))){map=91;caveTicks=2;}
                            if("reputation".equals(cmd.get("cmd")))repTicks=2;
                        }
                        case "stop"->{caveTicks=repTicks=0;}
                        case "travel"->map=Data.integer(cmd,"map",0,255);
                        case "zone"->zone=Data.integer(cmd,"zone",0,127);
                        default->throw new IllegalArgumentException("INVALID_ACTIVITY");
                    }
                    result=Map.of("map",map);break;
                    case "daily":
                    if(profile==null)throw new IllegalStateException("CONFIGURE_REQUIRED");
                    if(!"GRINDER".equals(profile.get("role")))throw new IllegalStateException("DAILY_GRINDER_ONLY");
                    switch(Data.str(cmd,"action")) {
                        case "start"->{grind=false;dailyRunning=true;dailyStartedAt=System.currentTimeMillis();dailyCount=0;map=22;zone=0;}
                        case "stop"->dailyRunning=false;
                        case "travel"->map=Data.integer(cmd,"map",0,255);
                        case "zone"->zone=Data.integer(cmd,"zone",0,127);
                        default->throw new IllegalArgumentException("UNSUPPORTED_DAILY_ACTION");
                    }
                    result=Map.of("running",dailyRunning,"map",map,"zone",zone);
                    break;
                    case "taThu":
                    if(profile==null)throw new IllegalStateException("CONFIGURE_REQUIRED");
                    if(!"GRINDER".equals(profile.get("role")))throw new IllegalStateException("TA_THU_GRINDER_ONLY");
                    switch(Data.str(cmd,"action")) {
                        case "start"->{
                            if(!taThuQuest&&taThuRemaining<=0){refusal="TA_THU_NO_TURNS";break;}
                            grind=false;taThuRunning=true;taThuStartedAt=System.currentTimeMillis();map=1;zone=0;
                            if(!taThuQuest&&!taThuRefused){taThuQuest=true;taThuRemaining--;}
                        }
                        case "stop"->taThuRunning=false;
                        case "travel"->map=Data.integer(cmd,"map",0,255);
                        case "zone"->zone=Data.integer(cmd,"zone",0,127);
                        default->throw new IllegalArgumentException("UNSUPPORTED_TA_THU_ACTION");
                    }
                    result=Map.of("running",taThuRunning,"map",map,"zone",zone);
                    break;
                    case "forge":
                    if(profile==null)throw new IllegalStateException("CONFIGURE_REQUIRED");
                    switch(Data.str(cmd,"action")) {
                        case "start"->{forgeRunning=true;grind=false;forgeLastReason="";}
                        case "stop"->{forgeRunning=false;forgeLastReason="STOPPED";}
                        default->throw new IllegalArgumentException("UNSUPPORTED_FORGE_ACTION");
                    }
                    result=Map.of("running",forgeRunning,"phase",forgeRunning?"OPENING":"IDLE","attempts",0,"successes",0,"failures",0,"failStreak",0,"lastReason",forgeLastReason,"resumeRequired",false,"events",List.of());
                    break;
                    case "frame":result=Base64.getEncoder().encodeToString(frame(name));
                    break;
                    case "keyDown":case "keyUp":result=Map.of("ok",true,"key",Data.str(cmd,"key"));
                    break;
                    case "pointerDown":case "pointerDrag":case "pointerUp":result=Map.of("ok",true,"x",Data.integer(cmd,"x",0,4095),"y",Data.integer(cmd,"y",0,4095));
                    break;
                    case "releaseAll":result=Map.of("released",true);
                    break;
                    case "simulate":if(cmd.containsKey("inGame"))inGame=Data.bool(cmd,"inGame");
                    if(cmd.containsKey("mainQuestRunning"))mainQuestRunning=Data.bool(cmd,"mainQuestRunning");
                    if(cmd.containsKey("hpPotions"))hpPotions=Data.integer(cmd,"hpPotions",0,999);if(cmd.containsKey("mpPotions"))mpPotions=Data.integer(cmd,"mpPotions",0,999);
                    if(cmd.containsKey("level"))level=Data.integer(cmd,"level",1,150);
                    if(cmd.containsKey("map"))map=Data.integer(cmd,"map",0,999);
                    if(cmd.containsKey("zone"))zone=Data.integer(cmd,"zone",0,127);
                    if(cmd.containsKey("bagSize"))bagSize=Data.integer(cmd,"bagSize",0,255);
                    if(cmd.containsKey("bagFree"))bagFree=Data.integer(cmd,"bagFree",0,bagSize);
                    if(cmd.containsKey("advanceMs"))simulationOffset+=Data.integer(cmd,"advanceMs",0,3_600_000);
                    if(cmd.containsKey("hp"))hp=Data.integer(cmd,"hp",0,100);
                    if(cmd.containsKey("mp"))mp=Data.integer(cmd,"mp",0,100);
                    if(cmd.containsKey("dailyStepMs"))dailyStepMs=Data.integer(cmd,"dailyStepMs",1,600_000);
                    if(cmd.containsKey("dailyStalled"))dailyStalled=Data.bool(cmd,"dailyStalled");
                    if(cmd.containsKey("taThuStepMs"))taThuStepMs=Data.integer(cmd,"taThuStepMs",1,600_000);
                    if(cmd.containsKey("taThuRemaining"))taThuRemaining=Data.integer(cmd,"taThuRemaining",0,100);
                    if(cmd.containsKey("taThuRefused"))taThuRefused=Data.bool(cmd,"taThuRefused");
                    if(cmd.containsKey("loginError")){loginError=Data.str(cmd,"loginError");loginMessage=Data.str(cmd,"loginMessage");inGame=false;}
                    if(cmd.containsKey("watchdogOff")){
                        watchdogOff=Data.bool(cmd,"watchdogOff");
                        if(watchdogOff)buff=false;
                    }
                    result=Map.of("updated",true);
                    break;
                    case "stop":System.exit(0);
                    return;
                    case "crash":Runtime.getRuntime().halt(9);
                    return;
                    default:throw new IllegalArgumentException("UNKNOWN_COMMAND");
                }
                ByteBuffer out=StandardCharsets.UTF_8.encode(Json.write(refusal!=null?Map.of("ok",false,"error",refusal):Map.of("ok",true,"result",result))+"\n");
                while(out.hasRemaining())ch.write(out);
            }
        }
    }
    private static byte[] frame(String name)throws Exception {
        var image=new java.awt.image.BufferedImage(240,320,java.awt.image.BufferedImage.TYPE_INT_RGB);
        var g=image.createGraphics();
        g.setColor(new java.awt.Color(15,23,42));
        g.fillRect(0,0,240,320);
        g.setColor(new java.awt.Color(52,211,153));
        g.fillRect(35,100,170,8);
        g.setColor(java.awt.Color.WHITE);
        // Avoid OS font discovery in the offline protocol fixture (can block the control channel).
        for(int i=0;i<16;i++)if(((name.hashCode()>>>i)&1)!=0)g.fillRect(35+i*10,140,6,20);
        g.fillRect(35,180,110,4);
        g.dispose();
        var out=new java.io.ByteArrayOutputStream();
        javax.imageio.ImageIO.write(image,"png",out);
        return out.toByteArray();
    }
}
