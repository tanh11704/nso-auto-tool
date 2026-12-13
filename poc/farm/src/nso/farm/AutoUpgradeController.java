package nso.farm;

import java.util.*;

/**
 * Non-blocking controller for automatic equipment upgrading using the game's verified ForgeModel + packet 21 path.
 * Never invents packets: selects via native fW/gS/ga and submits via native fb()/fc().
 */
final class AutoUpgradeController {
    enum Phase{IDLE,OPENING,WAITING_ACK}
    private final LegacyAccess r;
    private final LegacyInventory inv;
    private final LegacyAutomation.Stopper stopper;
    private Phase phase=Phase.IDLE;
    private boolean resumeRequired;
    private int attempts,successes,failures,failStreak;
    private String lastReason="";
    private long sequence,waitAt,cooldownUntil;
    private Object pendingGearObject;
    private int pendingTemplate=-1,pendingLevelBefore=-1;
    private final ArrayDeque<Map<String,Object>> events=new ArrayDeque<>();

    AutoUpgradeController(LegacyAccess r,LegacyInventory inv,LegacyAutomation.Stopper stopper)throws Exception {
        this.r=r;this.inv=inv;this.stopper=stopper;
        r.method("bP","aw",void.class,int.class);
        r.method("bP","ey",void.class);
        r.method("bP","gS",void.class);
        r.method("bP","ga",void.class);
        r.field("bP","d",r.type("aT"));
        r.field("bP","G",r.type("[LaT;"));
        r.field("bP","dp",boolean.class);
        r.field("bP","fL",int.class);
        for(String f:List.of("W","X","Y","Z","ab","ac","ad","ae","af","$np_vy7xTf"))r.field("bP",f,int[].class);
        r.field("a","a",r.type("ca"));
        r.field("a","e",boolean.class);
        r.method("a","k",void.class);
        for(String f:List.of("aw","b","a"))r.field("ca",f,r.type("bZ"));
        r.field("bZ","ca",int.class);
        r.method("bZ","hY",void.class);
        r.field("aT","eT",int.class);
    }

    boolean running(){return phase!=Phase.IDLE;}
    boolean resumeRequired(){return resumeRequired;}
    void activated(){resumeRequired=false;}

    private void emit(String code,int item,String result,int level){
        if(events.size()==32)events.removeFirst();
        events.addLast(Map.of("seq",++sequence,"code",code,"item",item,"result",result,"level",level));
    }

    Map<String,Object> start(Map<String,Object> profile,long now)throws Exception {
        if(running())throw new IllegalStateException("FORGE_ALREADY_RUNNING");
        var world=inv.world();
        if(!inv.village(world.map()))throw new IllegalStateException("FORGE_VILLAGE_REQUIRED");
        if(!inv.idle())throw new IllegalStateException("FORGE_CLIENT_BUSY");
        stopper.stop();
        resumeRequired=true;
        attempts=0;successes=0;failures=0;failStreak=0;lastReason="";
        pendingGearObject=null;pendingTemplate=-1;pendingLevelBefore=-1;
        cooldownUntil=now;
        phase=Phase.OPENING;
        emit("FORGE_STARTED",-1,"STARTED",0);
        return telemetry();
    }

    Map<String,Object> stop(String reason)throws Exception {
        if(phase==Phase.IDLE)return telemetry();
        cleanupNative();
        phase=Phase.IDLE;
        lastReason=reason==null?"STOPPED":reason;
        pendingGearObject=null;
        emit("FORGE_FINISHED",pendingTemplate,lastReason,Math.max(0,pendingLevelBefore));
        return telemetry();
    }

    private void cleanupNative() {
        try {
            if(r.get("a","a",r.type("ca"),null)!=null)r.invoke("a","k",void.class,null,new Class<?>[0]);
        }catch(Exception ignored){}
        try {
            Object screen=r.invoke("bP","a",r.type("bP"),null,new Class<?>[0]);
            if(screen!=null) {
                if(r.get("bP","d",r.type("aT"),null)!=null)r.invoke("bP","gS",void.class,screen,new Class<?>[0]);
                Object[] mats=(Object[])r.get("bP","G",r.type("[LaT;"),null);
                if(mats!=null)for(int i=0;i<mats.length;i++)if(mats[i]!=null){
                    r.put("bP","fL",int.class,null,i);
                    r.invoke("bP","ga",void.class,screen,new Class<?>[0]);
                }
                r.invoke("bP","ey",void.class,screen,new Class<?>[0]);
            }
        }catch(Exception ignored){}
    }

    void tick(Map<String,Object> profile,long now)throws Exception {
        if(!running())return;
        var world=inv.world();
        if(!inv.village(world.map())){stop("FORGE_VILLAGE_REQUIRED");return;}
        var forgeCfg=Data.section(profile,"forge");
        if(phase==Phase.WAITING_ACK) {
            Object popup=r.get("a","a",r.type("ca"),null);
            if(popup!=null) {
                int[] np=(int[])r.get("bP","$np_vy7xTf",int[].class,null);
                int excessCode=np!=null&&np.length>564?np[564]:88815;
                int lockCode=np!=null&&np.length>565?np[565]:11063;
                Object excessCmd=findPopupCommand(popup,excessCode);
                if(excessCmd!=null) {
                    if(Data.bool(forgeCfg,"allowExcessStones")) {
                        r.invoke("bZ","hY",void.class,excessCmd,new Class<?>[0]);
                        waitAt=now;return;
                    }
                    stop("FORGE_EXCESS_STONES");return;
                }
                Object lockCmd=findPopupCommand(popup,lockCode);
                if(lockCmd!=null) {
                    if(Data.bool(forgeCfg,"allowLockUnbound")) {
                        r.invoke("bZ","hY",void.class,lockCmd,new Class<?>[0]);
                        waitAt=now;return;
                    }
                    stop("FORGE_LOCK_CONFIRM_REQUIRED");return;
                }
                if(hasAnyPopupCommand(popup)){stop("FORGE_UNEXPECTED_DIALOG");return;}
                if(now-waitAt>30_000){stop("FORGE_NO_ACK");return;}
                return;
            }
            boolean loading=Boolean.TRUE.equals(r.get("a","e",boolean.class,null));
            Object[] mats=(Object[])r.get("bP","G",r.type("[LaT;"),null);
            boolean matsCleared=mats==null||Arrays.stream(mats).allMatch(Objects::isNull);
            if(!loading&&matsCleared) {
                int after=pendingGearObject!=null?(int)r.get("aT","eT",int.class,pendingGearObject):pendingLevelBefore;
                attempts++;
                if(after>pendingLevelBefore) {
                    successes++;failStreak=0;
                    emit("FORGE_SUCCESS",pendingTemplate,"OK",after);
                }else {
                    failures++;failStreak++;
                    emit("FORGE_FAILED",pendingTemplate,"FAIL",after);
                }
                pendingGearObject=null;
                int maxAttempts=Data.integer(forgeCfg,"maxAttempts",1,50);
                int stopStreak=Data.integer(forgeCfg,"stopOnFailStreak",0,20);
                if(attempts>=maxAttempts){stop("FORGE_MAX_ATTEMPTS");return;}
                if(stopStreak>0&&failStreak>=stopStreak){stop("FORGE_FAIL_STREAK");return;}
                phase=Phase.OPENING;cooldownUntil=now+800;return;
            }
            if(now-waitAt>30_000){stop("FORGE_NO_ACK");return;}
            return;
        }
        if(phase==Phase.OPENING&&now>=cooldownUntil) {
            if(r.get("a","a",r.type("ca"),null)!=null)r.invoke("a","k",void.class,null,new Class<?>[0]);
            Object screen=r.invoke("bP","a",r.type("bP"),null,new Class<?>[0]);
            if(r.get("bP","d",r.type("aT"),null)!=null)r.invoke("bP","gS",void.class,screen,new Class<?>[0]);
            r.invoke("bP","ey",void.class,screen,new Class<?>[0]);
            r.invoke("bP","aw",void.class,screen,new Class<?>[]{int.class},10);
            ForgeModel model=new ForgeModel(r);
            int[] weights=(int[])r.get("bP","W",int[].class,null);
            AutoUpgradePlanner.Tables tables=new AutoUpgradePlanner.Tables(
                weights,
                (int[])r.get("bP","X",int[].class,null),
                (int[])r.get("bP","Y",int[].class,null),
                (int[])r.get("bP","Z",int[].class,null),
                (int[])r.get("bP","ab",int[].class,null),
                (int[])r.get("bP","ac",int[].class,null),
                (int[])r.get("bP","ad",int[].class,null),
                (int[])r.get("bP","ae",int[].class,null),
                (int[])r.get("bP","af",int[].class,null));
            List<AutoUpgradePlanner.Gear> bagGear=new ArrayList<>();
            for(ForgeModel.Item item:model.equipment) {
                int maxLv=(int)r.invoke("aT","N",int.class,item.object(),new Class<?>[0]);
                bagGear.add(new AutoUpgradePlanner.Gear(item.slot(),item.template(),item.kind(),item.level(),maxLv,item.bound(),item.name()));
            }
            List<AutoUpgradePlanner.Stone> stones=new ArrayList<>();
            List<AutoUpgradePlanner.Insurance> insurances=new ArrayList<>();
            for(ForgeModel.Item res:model.resources) {
                if(res.kind()==26)stones.add(new AutoUpgradePlanner.Stone(res.slot(),res.template(),res.template()+1,tables.weight(res.template())));
                else if(res.kind()==28)insurances.add(new AutoUpgradePlanner.Insurance(res.slot(),res.template()));
            }
            var plan=AutoUpgradePlanner.plan(bagGear,stones,insurances,tables,model.materials==null?0:model.materials.length,model.yen,model.xu,model.gold,forgeCfg);
            if(!plan.ready()){stop(plan.stopReason());return;}

            // Apply selection via ForgeModel (which calls fW/gS/ga) then submit via native fb().
            model.mode(List.of(!plan.careful(),plan.careful()));
            List<Boolean> gearFlags=new ArrayList<>();gearFlags.add(false);
            for(ForgeModel.Item item:model.equipment)gearFlags.add(item.slot()==plan.gear().slot());
            model.selectEquipment(gearFlags);

            Set<Integer> wantedSlots=new HashSet<>();
            for(var s:plan.stones())wantedSlots.add(s.slot());
            if(plan.insurance()!=null)wantedSlots.add(plan.insurance().slot());
            ForgeModel refreshed=new ForgeModel(r);
            List<Boolean> matFlags=new ArrayList<>();
            for(ForgeModel.Item res:refreshed.resources)matFlags.add(wantedSlots.contains(res.slot()));
            refreshed.selectMaterials(matFlags);

            ForgeModel readyModel=new ForgeModel(r);
            if(readyModel.target==null)throw new IllegalStateException("APP_UPGRADE_SELECTION_FAILED");
            pendingGearObject=readyModel.target.object();
            pendingTemplate=readyModel.target.template();
            pendingLevelBefore=readyModel.target.level();
            readyModel.submit();
            waitAt=now;phase=Phase.WAITING_ACK;
        }
    }

    private Object findPopupCommand(Object popup,int code)throws Exception {
        for(String name:List.of("aw","b","a")) {
            Object cmd=r.get("ca",name,r.type("bZ"),popup);
            if(cmd!=null&&(int)r.get("bZ","ca",int.class,cmd)==code)return cmd;
        }
        return null;
    }

    private boolean hasAnyPopupCommand(Object popup)throws Exception {
        for(String name:List.of("aw","b","a")) {
            if(r.get("ca",name,r.type("bZ"),popup)!=null)return true;
        }
        return false;
    }

    Map<String,Object> telemetry() {
        return Map.of("running",running(),"phase",phase.name(),"attempts",attempts,"successes",successes,"failures",failures,"failStreak",failStreak,"lastReason",lastReason,"resumeRequired",resumeRequired,"events",new ArrayList<>(events));
    }
}
