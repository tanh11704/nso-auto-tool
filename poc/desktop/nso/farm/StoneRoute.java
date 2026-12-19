package nso.farm;

import java.util.*;
import static nso.farm.LegacyInventory.*;

/** One chosen equipped weapon. Each paid action is gated by a fresh inventory snapshot. */
final class StoneRoute {
    enum Step {OFF, OUTBOUND, FARM, HOME, CHECK, SHOP, MERGING, FORGING}
    record Settings(int field,int village,int free,int goal,int limit,int reserve,int attempts,int streak){}
    record Need(int cap,long power,int cost,int recommended,int maxGrade){}
    record Batch(int id,int fee,List<Item> items){}
    private final LegacyAccess r;
    private final LegacyInventory inv;
    private final LegacyGamePort port;
    private final AutoUpgradeController forge;
    private final Map<String,Object> profile=Profiles.defaults("01");
    private Step step=Step.OFF;
    Step step(){return step;}
    private Settings settings;
    private Item weapon;
    private long since;
    private int lastGrade,tries,fails,merged;
    private Object previous;
    private Batch pending;
    private World before;
    private boolean savedPick,savedMerge,stopRequested;
    private int savedMin;
    String status="Chưa chạy";
    /** Seconds to wait before returning to the village after death. Set by the menu from the 24/7 settings. */
    java.util.function.IntSupplier reviveWait=()->60;
    java.util.function.LongSupplier clock=System::currentTimeMillis;
    private long diedAt=-1,reviveAsked=-1,missingSince=-1;
    private boolean revived;
    StoneRoute(LegacyAccess access, LegacyInventory inventory, LegacyGamePort game)throws Exception{
        r=access;inv=inventory;port=game;forge=new AutoUpgradeController(r,inv,port::deactivate);
    }
    boolean active(){return step!=Step.OFF;}
    String stats(){return "Ghép "+merged+" lần · Đập "+tries+" lần · Trượt liên tiếp "+fails;}
    int[] table(String name)throws Exception{return (int[])r.get("bP",name,int[].class,null);}
    static Need calculate(int lv,int[] weights,int[] req,int[] caps,int[] costs,int limit){
        if(weights==null||req==null||caps==null||costs==null||lv<0||lv>=req.length||lv>=caps.length||
            lv>=costs.length||req[lv]<=0||caps[lv]<=0||costs[lv]<0)throw new IllegalStateException("Chưa có bảng nâng cấp");
        var recipe=WeaponRecipe.match(lv,weights,req[lv],caps[lv]);
        if(recipe!=null)return new Need(recipe.cap(),recipe.power(),costs[lv],recipe.max(),
            limit==0?recipe.max():Math.min(limit,weights.length));
        long power=(req[lv]*(long)caps[lv]+99)/100;
        int recommended=0;
        for(int i=0;i<weights.length&&i<12;i++){
            if(weights[i]<=0)break;
            if(weights[i]*100L<=power*115L||recommended==0)recommended=i+1;
        }
        if(recommended==0)throw new IllegalStateException("Thiếu bảng đá");
        return new Need(caps[lv],power,costs[lv],recommended,limit==0?recommended:Math.min(limit,weights.length));
    }
    Need need(int lv,int limit)throws Exception{return calculate(lv,table("W"),table("Z"),table("ae"),table("ad"),limit);}
    static boolean usable(Item i,int max){return i.type()==26&&i.id()>=0&&i.id()<max&&i.count()==1&&!i.timed();}
    static long power(World w,int[] weights,int max){
        return w.bag().stream().filter(i->usable(i,max)&&i.id()<weights.length).mapToLong(i->weights[i.id()]).sum();
    }
    static Batch batch(World w,int[] weights,int[] fees,int max){
        // Only merge locked stones. Never accept a binding dialog or sacrifice stone power.
        for(int grade=1;grade<max&&grade<weights.length&&grade<fees.length;grade++){
            if(weights[grade]!=4L*weights[grade-1]||fees[grade]<0)continue;
            int id=grade-1;
            var four=w.bag().stream().filter(i->usable(i,max)&&i.bound()&&i.id()==id).limit(4).toList();
            if(four.size()==4)return new Batch(id,fees[grade],four);
        }
        return null;
    }
    static boolean confirmed(World before,World after,Batch b){
        return after.count(b.id())==before.count(b.id())-4&&after.count(b.id()+1)==before.count(b.id()+1)+1
            &&after.yen()==before.yen()-b.fee()&&after.xu()==before.xu()&&after.gold()==before.gold();
    }
    static Item weapon(World w){return w.gear().stream().filter(i->i.type()==1&&i.slot()==1).findFirst()
        .orElseThrow(()->new IllegalStateException("Hãy mặc vũ khí trước"));}

    void start(Settings cfg,Item selected)throws Exception{
        if(active()||!port.inGame())throw new IllegalStateException("Cần vào game");
        World w=inv.world();
        if(weapon(w).object()!=selected.object()||!selected.bound()||selected.level()<10||selected.timed())
            throw new IllegalStateException("Cần vũ khí khóa, cấp 10 trở lên, không hạn dùng");
        int max=(int)r.invoke("aT","N",int.class,selected.object(),new Class<?>[0]);
        if(cfg.goal()<=selected.upgrade()||cfg.goal()>max)throw new IllegalArgumentException("Mức đích tối đa +"+max);
        if(inv.village(cfg.field())||!inv.village(cfg.village()))throw new IllegalArgumentException("Chọn map quái và làng khác nhau");
        if(!inv.idle()||r.get("B","c",r.type("c"),null)!=null)throw new IllegalStateException("Hãy dừng tác vụ cũ");
        settings=cfg;weapon=selected;lastGrade=selected.upgrade();tries=fails=merged=0;stopRequested=false;
        diedAt=reviveAsked=missingSince=-1;revived=false;
        Need n=need(lastGrade,cfg.limit());
        savedPick=(boolean)r.get("aM","bQ",boolean.class,null);
        savedMin=(int)r.get("aM","eD",int.class,null);
        savedMerge=(boolean)r.get("aM","bS",boolean.class,null);
        move(Step.CHECK,"Kiểm tra đá");
        try{
            r.put("aM","bQ",boolean.class,null,true);r.put("aM","eD",int.class,null,1);
            r.put("aM","bS",boolean.class,null,false);
            if(w.map()!=cfg.village()){
                if(power(w,table("W"),n.maxGrade())>=n.power()||inv.bagFree()<=cfg.free())home();
                else farm(w);
            }
        }catch(Exception e){finish("Không thể khởi động");throw e;}
    }
    private void move(Step next,String message){step=next;status=message;since=clock.getAsLong();}
    int field(){return settings.field();}
    void retarget(int field){
        var s=settings;
        settings=new Settings(field,s.village(),s.free(),s.goal(),s.limit(),s.reserve(),s.attempts(),s.streak());
    }
    boolean resumable(){
        return !stopRequested&&(step==Step.OUTBOUND||step==Step.FARM||step==Step.HOME||step==Step.CHECK);
    }
    void resumeAfterLogin()throws Exception{
        Item equipped=weapon(inv.world());
        if(equipped.id()!=weapon.id()||equipped.upgrade()!=lastGrade||!equipped.signature().equals(weapon.signature()))
            throw new IllegalStateException("Vũ khí khác sau đăng nhập");
        int count=tries,streak=fails,batches=merged;
        start(settings,equipped);
        tries=count;fails=streak;merged=batches;
    }
    void stop()throws Exception{
        if(step==Step.FORGING||step==Step.MERGING){stopRequested=true;status="Dừng sau phản hồi hiện tại";return;}
        finish("Đã dừng");
    }
    void finish(String reason)throws Exception{
        if(active()){
            if(forge.running())forge.disconnected();
            if(port.grindActive())port.deactivate();
            r.put("aM","bQ",boolean.class,null,savedPick);
            r.put("aM","eD",int.class,null,savedMin);
            r.put("aM","bS",boolean.class,null,savedMerge);
        }
        move(Step.OFF,reason);
    }
    private void farm(World w)throws Exception{
        if(inv.bagFree()<=settings.free()){finish("Túi chật, không còn nhóm đá để ghép. Cần dọn túi.");return;}

        port.activate(profile,false,settings.field());
        move(Step.OUTBOUND,"Ra bãi "+settings.field());
    }
    private void home()throws Exception{
        port.deactivate();move(Step.HOME,"Về làng "+settings.village());port.travel(settings.village());
    }
    private Object slots()throws Exception{return r.get("bP","F",r.type("[LaT;"),null);}
    private void openMerge(Batch b)throws Exception{
        pending=b;previous=slots();
        if(!inv.npc(6,1,1))throw new IllegalStateException("Không thấy Kenshinto");
        move(Step.SHOP,"Mở luyện đá bằng Yên");
    }
    private void submit(World w,Object[] slots)throws Exception{
        if(slots.length<4||Arrays.stream(slots).anyMatch(Objects::nonNull)||w.yen()-(long)pending.fee()<settings.reserve())
            throw new IllegalStateException("Kiểm tra lại ô ghép và Yên");
        Object screen=r.invoke("bP","a",r.type("bP"),null,new Class<?>[0]);
        for(Item item:pending.items()){
            var live=w.bagSlot(item.slot());
            if(live==null||live.object()!=item.object()||!live.bound()||live.id()!=pending.id())
                throw new IllegalStateException("Đá đã đổi vị trí");
        }
        try{
            for(int k=0;k<4;k++){
                Item i=pending.items().get(k);
                r.put("bP","fL",int.class,null,i.slot());
                r.invoke("bP","fQ",void.class,screen,new Class<?>[0]);
                if(slots[k]!=i.object())throw new IllegalStateException("Chọn đá thất bại");
            }
        }catch(Exception e){closeForm();throw e;}
        before=w;move(Step.MERGING,"Ghép 4 đá "+(pending.id()+1)+" → đá "+(pending.id()+2));
        r.invoke("bP","eZ",void.class,null,new Class<?>[0]);
    }
    private void closeForm()throws Exception{
        Object screen=r.invoke("bP","a",r.type("bP"),null,new Class<?>[0]);
        r.invoke("bP","ey",void.class,screen,new Class<?>[0]);
    }
    private boolean canForge(World w,Need n)throws Exception{
        int[] weights=table("W");int capacity=((int[])r.get("bP","$np_vy7xTf",int[].class,null))[17];
        long fit=w.bag().stream().filter(i->usable(i,n.maxGrade())).map(i->weights[i.id()])
            .sorted(Comparator.reverseOrder()).limit(capacity).mapToLong(Integer::longValue).sum();
        return fit>=n.power();
    }
    private void check(World w,Need n)throws Exception{
        if(!inv.idle())return;
        if(inv.bagFree()>0&&canForge(w,n)){
            if(w.yen()-(long)n.cost()<settings.reserve()){finish("Không đủ Yên sau dự trữ");return;}

            var f=Data.section(profile,"forge");
            f.put("preferWeaponRecipe",true);
            f.putAll(Map.of("targetItem",weapon.id(),"targetSlot",1,"fromEquipment",true,"targetLevel",lastGrade+1,
                "maxStoneLevel",n.maxGrade(),"reserveYen",settings.reserve(),"maxAttempts",1,"stopOnFailStreak",1,"yenOnly",true));
            forge.start(profile,System.currentTimeMillis());move(Step.FORGING,"Đập +"+lastGrade+" → +"+(lastGrade+1)+" · "+n.cap()+"%");return;
        }
        Batch b=batch(w,table("W"),table("aa"),n.maxGrade());
        if(b!=null&&(inv.bagFree()<=settings.free()||power(w,table("W"),n.maxGrade())>=n.power())){
            if(w.yen()-(long)b.fee()<settings.reserve()){finish("Không đủ Yên ghép đá");return;}
            openMerge(b);return;
        }
        if(power(w,table("W"),n.maxGrade())>=n.power()){finish("Quá nhiều viên nhỏ. Tăng cấp ghép hoặc kiểm tra đá khóa.");return;}
        farm(w);
    }
    private boolean dead()throws Exception{
        Object self=r.invoke("aM","f",r.type("aM"),null,new Class<?>[0]);
        return self!=null&&(int)r.get("aM","cz",int.class,self)<=0;
    }
    private void death(long now)throws Exception{
        if(diedAt<0){diedAt=now;reviveAsked=-1;}
        since=now; // travel deadlines restart after revival
        int wait=Math.max(0,reviveWait.getAsInt());
        if(reviveAsked<0){
            if(now-diedAt<wait*1000L){status="Đã chết · về làng sau "+Math.max(1,(wait*1000L-(now-diedAt)+999)/1000)+" giây";return;}
            try{port.returnToVillage();reviveAsked=now;status="Về làng hồi sinh";}
            catch(IllegalStateException e){if(!Set.of("NOT_DEAD","TRAVEL_IN_PROGRESS","NOT_IN_GAME").contains(e.getMessage()))throw e;}
        }else if(now-reviveAsked>=60000)finish("Hồi sinh thất bại. Kiểm tra nhân vật.");
    }
    private void afterRevive(World w,Need n)throws Exception{
        if(step==Step.HOME){home();return;}
        if(w.map()==settings.field()&&port.grindActive()){status="Đã hồi sinh · tiếp tục đánh";return;}
        if(power(w,table("W"),n.maxGrade())>=n.power()||inv.bagFree()<=settings.free()){home();return;}
        if(port.grindActive())port.deactivate();
        farm(w);
        if(active())status="Đã hồi sinh · quay lại bãi "+settings.field();
    }
    void tick()throws Exception{
        if(!active())return;
        if(!port.connected()){finish("Mất kết nối. Kiểm tra lại hành trang.");return;}
        long now=clock.getAsLong(),elapsed=now-since;
        if(!port.inGame()){if(elapsed>180000)finish("Quá hạn chuyển map");return;}
        World w=inv.world();
        if(step==Step.FORGING){
            forge.tick(profile,now);if(forge.running())return;
            var t=forge.telemetry();String reason=t.get("lastReason").toString();
            if(!reason.equals("FORGE_MAX_ATTEMPTS")){finish("Đã dừng · "+reason);return;}
            Item current=weapon(w);
            if(current.id()!=weapon.id()||!current.signature().equals(weapon.signature())){finish("Kiểm tra vũ khí");return;}
            weapon=current;tries++;fails=current.upgrade()>lastGrade?0:fails+1;lastGrade=current.upgrade();
            if(lastGrade>=settings.goal()){finish("Đạt mục tiêu +"+lastGrade);return;}
            if(stopRequested||tries>=settings.attempts()||fails>=settings.streak()){finish("Đã dừng · "+stats());return;}
            move(Step.CHECK,"Tính trần mới");return;
        }
        if(step==Step.OUTBOUND||step==Step.FARM||step==Step.HOME){
            if(dead()){death(now);return;}
            if(diedAt>=0){diedAt=reviveAsked=-1;revived=true;}
        }
        // The client may rebuild equipment objects on death, revival or map load: compare the stable identity.
        Item current=w.gear().stream().filter(i->i.type()==1&&i.slot()==1).findFirst().orElse(null);
        if(current==null){
            if(missingSince<0)missingSince=now;
            if(now-missingSince>60000)finish("Không thấy vũ khí đang mặc");
            return;
        }
        missingSince=-1;
        if(current.id()!=weapon.id()||!current.signature().equals(weapon.signature())||current.upgrade()!=lastGrade||current.bound()!=weapon.bound()){finish("Vũ khí đã thay đổi");return;}
        weapon=current;
        Need n=need(lastGrade,settings.limit());
        if(revived){revived=false;afterRevive(w,n);return;}
        switch(step){
            case OUTBOUND -> {
                if(w.map()==settings.field())move(Step.FARM,"Đang nhặt đá");
                else if(elapsed>180000)finish("Không tới được bãi");
            }
            case FARM -> {
                if(!port.grindActive()){finish("Đã ngừng đánh");return;}
                long total=power(w,table("W"),n.maxGrade());
                status="Đá "+total+"/"+n.power()+" · Trống "+inv.bagFree()+" ô";
                if(total>=n.power()||inv.bagFree()<=settings.free())home();
            }
            case HOME -> {
                if(w.map()==settings.village()&&port.followSettled(now))move(Step.CHECK,"Kiểm tra túi");
                else if(elapsed>180000)finish("Không tới được làng");
            }
            case CHECK -> {if(elapsed>30000)finish("Client đang bận");else check(w,n);}
            case SHOP -> {
                Object[] items=(Object[])slots();
                if(elapsed>12000)finish("Không mở được luyện đá");
                else if(items!=null&&items!=previous&&inv.idle()&&(boolean)r.get("bP","dq",boolean.class,null)
                    &&!(boolean)r.get("bP","bD",boolean.class,null))submit(w,items);
            }
            case MERGING -> {
                // aM.a(by,false) puts the result in F[0], not in the backpack.
                // Close the native form only after it replaces the four inputs with one new stone.
                Object[] result=(Object[])slots();
                if(result!=null&&result.length>0&&result[0]!=null&&inv.idle()
                    &&Arrays.stream(result).filter(Objects::nonNull).count()==1
                    &&pending.items().stream().noneMatch(i->i.object()==result[0])){
                    Item output=inv.item(result[0]);
                    if(w.bagSlot(output.slot())!=null){finish("Ô nhận đá đã đổi");return;}
                    closeForm();w=inv.world();
                    if(!confirmed(before,w,pending)){finish("Đá hoặc Yên khác dự kiến. Đã dừng.");return;}
                    merged++;
                    if(stopRequested)finish("Đã dừng sau ghép");else move(Step.CHECK,"Đã ghép đá");
                }else if(elapsed>=30000)finish("Chưa xác nhận ghép. Kiểm tra túi trước khi chạy lại.");
            }
            default -> {}
        }
    }
}
