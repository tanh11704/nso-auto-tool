package nso.farm;

import java.util.*;

/**
 * Non-blocking controller for automatic equipment upgrading using the game's verified ForgeModel + packet 21 path.
 * Never invents packets: selects via native fW/gS/ga and submits via native fb()/fc().
 */
final class AutoUpgradeController {
    enum Phase{IDLE,WAITING_SMITH,REMOVING,OPENING,WAITING_ACK,RESTORING}
    private final LegacyAccess r;
    private final LegacyInventory inv;
    private final LegacyAutomation.Stopper stopper;
    private Phase phase=Phase.IDLE;
    private boolean resumeRequired;
    private int attempts,successes,failures,failStreak;
    private String lastReason="";
    private long sequence,waitAt,cooldownUntil;
    private Object exact,previousMaterials;
    private LegacyInventory.Item restoring;
    private int startMap;
    private Object materials()throws Exception{return r.get("bP","G",r.type("[LaT;"),null);}
    private int wornSlot=-1, beforeXu, beforeGold;
    private boolean protectedPayment;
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
        var cfg=Data.section(profile,"forge");
        int id=Data.integer(cfg,"targetItem",-1,32767), slot=Data.integer(cfg,"targetSlot",-1,255);
        boolean worn=Data.bool(cfg,"fromEquipment");
        if(Data.bool(cfg,"yenOnly")&&Data.bool(cfg,"useCareful"))throw new IllegalArgumentException("FORGE_YEN_ONLY");
        if((id<0)!=(slot<0)||worn&&slot<0)throw new IllegalArgumentException("FORGE_EXACT_TARGET_REQUIRED");
        exact=null;wornSlot=-1;
        if(id>=0){
            var item=(worn?world.gear():world.bag()).stream()
                .filter(i->i.id()==id&&i.slot()==slot).findFirst().orElseThrow(()->new IllegalStateException("FORGE_TARGET_CHANGED"));
            if(item.timed()||item.type()<0||item.type()>9||item.level()<10||
               ((List<?>)cfg.get("itemKinds")).stream().noneMatch(k->((Number)k).intValue()==item.type()))
                throw new IllegalStateException("FORGE_TARGET_INELIGIBLE");
            if(item.upgrade()>=Data.integer(cfg,"targetLevel",1,16)||
               item.upgrade()>=(int)r.invoke("aT","N",int.class,item.object(),new Class<?>[0]))
                throw new IllegalStateException("FORGE_DONE");
            if(worn&&(inv.bagFree()<1||slot!=item.type()||!item.bound()))
                throw new IllegalStateException("FORGE_REMOVE_UNSAFE");
            exact=item.object();wornSlot=worn?slot:-1;
        }
        stopper.stop();
        resumeRequired=true;
        attempts=0;successes=0;failures=0;failStreak=0;lastReason="";
        pendingGearObject=null;pendingTemplate=-1;pendingLevelBefore=-1;
        cooldownUntil=now;lastTick=now;
        // The native quest opens the blacksmith via menu 0/0. A local aw(10) alone
        // displays the form but leaves the server unaware of the NPC interaction.
        startMap=world.map();previousMaterials=materials();restoring=null;
        if(!inv.npc(6,0,0))throw new IllegalStateException("FORGE_NPC_NOT_VISIBLE");
        phase=Phase.WAITING_SMITH;waitAt=now;
        emit("FORGE_STARTED",-1,"STARTED",0);
        return telemetry();
    }

    Map<String,Object> stop(String reason)throws Exception {
        if(phase==Phase.IDLE)return telemetry();
        if(phase==Phase.OPENING||phase==Phase.WAITING_ACK)cleanupNative();
        if(wornSlot>=0&&(phase==Phase.OPENING||phase==Phase.WAITING_ACK)&&!reason.equals("FORGE_NO_ACK")){
            var world=inv.world();
            var item=world.bag().stream().filter(i->i.object()==exact).findFirst().orElse(null);
            if(item!=null&&world.gearKnown()&&world.gear().stream().noneMatch(i->i.slot()==wornSlot)
                &&inv.idle()&&inv.use(item,false)){
                restoring=item;lastReason=reason;
                phase=Phase.RESTORING;waitAt=lastTick;
                emit("FORGE_RESTORING",item.id(),reason,item.upgrade());
                return telemetry();
            }
            reason="FORGE_RESTORE_REQUIRED";
        }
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

    private long lastTick;
    void disconnected(){
        if(!running())return;
        phase=Phase.IDLE;
        lastReason="FORGE_DISCONNECTED";
        emit("FORGE_FINISHED",pendingTemplate,lastReason,Math.max(0,pendingLevelBefore));
        pendingGearObject=null;exact=null;wornSlot=-1;
    }
    void tick(Map<String,Object> profile,long now)throws Exception {
        lastTick=now;
        if(!running())return;
        var world=inv.world();
        if(phase==Phase.WAITING_SMITH){
            if(world.map()!=startMap){stop("FORGE_VILLAGE_REQUIRED");return;}
            if(now-waitAt>=10000){stop("FORGE_NPC_TIMEOUT");return;}
            Object current=materials();
            if(current==null||current==previousMaterials||!Boolean.TRUE.equals(r.get("bP","dn",boolean.class,null))||!inv.idle())return;
            if(wornSlot>=0){
                var gear=world.gear().stream().filter(i->i.slot()==wornSlot&&i.object()==exact).findFirst().orElse(null);
                if(gear==null||inv.bagFree()<1){stop("FORGE_REMOVE_UNSAFE");return;}
                Object service=r.invoke("bK","a",r.type("bK"),null,new Class<?>[0]);
                r.invoke("bK","B",void.class,service,new Class<?>[]{int.class},wornSlot);
                phase=Phase.REMOVING;waitAt=now;
                emit("FORGE_REMOVING",gear.id(),"REQUESTED",gear.upgrade());
                return;
            }
            phase=Phase.OPENING;
        }
        if(phase==Phase.RESTORING){
            // The server can replace the object on equip. Match the verified source and destination.
            boolean leftBag=world.bag().stream().noneMatch(i->i.object()==exact||i.slot()==restoring.slot()&&i.id()==restoring.id());
            if(leftBag&&world.gear().stream().anyMatch(i->i.slot()==wornSlot&&i.id()==restoring.id()
                &&i.type()==restoring.type()&&i.upgrade()==restoring.upgrade()&&i.bound()==restoring.bound()
                &&i.signature().equals(restoring.signature()))){
                emit("FORGE_RESTORED",restoring.id(),"OK",restoring.upgrade());
                stop(lastReason);
            }else if(now-waitAt>=30000)stop("FORGE_RESTORE_REQUIRED");
            return;
        }
        if(phase==Phase.REMOVING){
            if(world.bag().stream().noneMatch(i->i.object()==exact)||world.gear().stream().anyMatch(i->i.slot()==wornSlot)){
                if(now-waitAt>=30000)stop("FORGE_REMOVE_NO_ACK");
                return;
            }
            phase=Phase.OPENING;
        }
        if(!inv.village(world.map())){stop("FORGE_VILLAGE_REQUIRED");return;}
        var forgeCfg=Data.section(profile,"forge");
        if(phase==Phase.WAITING_ACK) {
            if(now-waitAt>=30000){stop("FORGE_NO_ACK");return;}
            Object popup=r.get("a","a",r.type("ca"),null);
            if(popup!=null) {
                int[] np=(int[])r.get("bP","$np_vy7xTf",int[].class,null);
                int excessCode=np!=null&&np.length>564?np[564]:88815;
                int lockCode=np!=null&&np.length>565?np[565]:11063;
                Object excessCmd=findPopupCommand(popup,excessCode);
                if(excessCmd!=null) {
                    if(Data.bool(forgeCfg,"allowExcessStones")) {
                        r.invoke("bZ","hY",void.class,excessCmd,new Class<?>[0]);
                        return;
                    }
                    stop("FORGE_EXCESS_STONES");return;
                }
                Object lockCmd=findPopupCommand(popup,lockCode);
                if(lockCmd!=null) {
                    if(Data.bool(forgeCfg,"allowLockUnbound")) {
                        r.invoke("bZ","hY",void.class,lockCmd,new Class<?>[0]);
                        return;
                    }
                    stop("FORGE_LOCK_CONFIRM_REQUIRED");return;
                }
                if(hasAnyPopupCommand(popup)){stop("FORGE_UNEXPECTED_DIALOG");return;}
                return;
            }
            boolean loading=Boolean.TRUE.equals(r.get("a","e",boolean.class,null));
            Object[] mats=(Object[])r.get("bP","G",r.type("[LaT;"),null);
            boolean matsCleared=mats==null||Arrays.stream(mats).allMatch(Objects::isNull);
            if(!loading&&matsCleared) {
                int after=pendingGearObject!=null?(int)r.get("aT","eT",int.class,pendingGearObject):pendingLevelBefore;
                if(protectedPayment&&(world.xu()!=beforeXu||world.gold()!=beforeGold)){
                    stop("FORGE_CURRENCY_CHANGED");return;
                }
                attempts++;
                if(after>pendingLevelBefore) {
                    successes++;failStreak=0;
                    emit("FORGE_SUCCESS",pendingTemplate,"OK",after);
                }else {
                    failures++;failStreak++;
                    boolean dropped=after<pendingLevelBefore;
                    emit(dropped?"FORGE_DOWNGRADED":"FORGE_FAILED",pendingTemplate,"FAIL",after);
                    if(dropped){stop("FORGE_DOWNGRADED");return;}
                }
                pendingGearObject=null;
                int maxAttempts=Data.integer(forgeCfg,"maxAttempts",1,50);
                int stopStreak=Data.integer(forgeCfg,"stopOnFailStreak",0,20);
                if(attempts>=maxAttempts){stop("FORGE_MAX_ATTEMPTS");return;}
                if(stopStreak>0&&failStreak>=stopStreak){stop("FORGE_FAIL_STREAK");return;}
                phase=Phase.OPENING;cooldownUntil=now+800;return;
            }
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
                if(exact!=null&&item.object()!=exact)continue;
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
            if(!plan.ready()){
                if(exact!=null&&model.equipment.stream().noneMatch(i->i.object()==exact)
                    &&Arrays.stream(model.bag).noneMatch(obj->obj==exact)){stop("FORGE_TARGET_CHANGED");return;}
                stop(plan.stopReason());return;
            }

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
            var quote=readyModel.quote();
            protectedPayment=Data.bool(forgeCfg,"yenOnly");
            if(readyModel.target.slot()!=plan.gear().slot()||readyModel.target.template()!=plan.gear().template()
                ||readyModel.target.level()!=plan.gear().level()||readyModel.target.bound()!=plan.gear().bound()
                ||(exact!=null&&readyModel.target.object()!=exact)||readyModel.careful!=plan.careful()
                ||!Objects.equals(quote.get("moneyCost"),plan.moneyCost())
                ||!Objects.equals(quote.get("successPercent"),plan.successPercent())
                ||!Objects.equals(quote.get("ceiling"),plan.successPercent())
                ||!Objects.equals(quote.get("insurance"),plan.insurance()==null?0:1)){
                stop("FORGE_SELECTION_CHANGED");return;
            }
            if(protectedPayment&&(readyModel.careful||readyModel.yen-(long)plan.moneyCost()<Data.integer(forgeCfg,"reserveYen",0,Integer.MAX_VALUE))){
                stop("FORGE_FUNDS_REQUIRED");return;
            }
            beforeXu=readyModel.xu;beforeGold=readyModel.gold;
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
