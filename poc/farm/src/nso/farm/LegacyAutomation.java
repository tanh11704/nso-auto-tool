package nso.farm;

import java.util.*;

/** Verified use/buy handlers with one pending operation, explicit resource limits and server acknowledgements. */
final class LegacyAutomation {
    private final LegacyInventory inv;
    private final LegacyObservation observation;
    private Map<String,Object> catalog=ObservedCatalog.empty("unknown");
    private final Set<String> localBlocks=new HashSet<>(),warned=new HashSet<>();
    private long generation=-1,sequence,detailsAt;
    private final ArrayDeque<Map<String,Object>> events=new ArrayDeque<>();
    private Use pending;
    private Purchase purchase;
    private String status="IDLE";private boolean resumeRequired;
    interface Stopper{void stop()throws Exception;}
    private Stopper stopper=()->{};
    void stopBeforeUse(Stopper stopper){this.stopper=stopper;}
    void activated(){resumeRequired=false;}
    private record Use(String action,LegacyInventory.Item item,LegacyInventory.World before,long at){}
    private static final class Purchase {
        Object refreshed;LegacyInventory.Item item;Map<String,Object> source;Map<String,Object> limits;LegacyInventory.World before;Set<Object> arrays;long at,detailsAt;boolean sent;int quantity;
    }
    LegacyAutomation(LegacyInventory inventory,LegacyObservation observation){inv=inventory;this.observation=observation;}
    void catalog(Map<String,Object> data){long gen=((Number)data.getOrDefault("generation",0)).longValue();if(gen!=generation){localBlocks.clear();warned.clear();generation=gen;}catalog=Data.copy(data);}
    private boolean blocked(String action,int item,int school){return localBlocks.contains(action+":"+item+":"+school)||ObservedCatalog.blocked(catalog,action,item,school);}
    private void event(String code,int item,String result,int skill){if(events.size()==32)events.removeFirst();events.add(Map.of("seq",++sequence,"code",code,"item",item,"result",result,"skill",skill));}
    private void warn(String action,int item,String reason){status=reason;if(warned.add(action+":"+item+":"+reason))event("AUTOMATION_BLOCKED",item,reason,-1);}
    private void block(String action,int item,int school,String reason){localBlocks.add(action+":"+item+":"+school);observation.emit("blocked",Map.of("item",item,"school",school,"action",action,"reason",reason));warn(action,item,reason);}
    private static boolean gender(LegacyInventory.Item item,LegacyInventory.World world){return item.gender()==2||item.gender()==world.gender();}
    private static boolean isBook(LegacyInventory.Item item){return item.type()>=10&&item.type()!=16&&item.type()!=17&&item.type()!=18;}
    boolean busy(){return pending!=null||purchase!=null;}
    Map<String,Object> telemetry() {return Map.of("status",status,"busy",pending!=null||purchase!=null,"resumeRequired",resumeRequired,"events",new ArrayList<>(events));}
    void tick(Map<String,Object> profile,long now,boolean grinding)throws Exception {
        var world=inv.world();if(pending!=null){ackUse(world,now);return;}
        if(!grinding||purchase!=null||!"GRINDER".equals(profile.get("role"))||!inv.idle())return;
        if(Data.bool(Data.section(profile,"combat"),"autoLearn"))for(var item:world.bag()) {
            if(!isBook(item)||blocked("BOOK",item.id(),world.school()))continue;
            var evidence=ObservedCatalog.known(catalog,"books",item,world.school(),world.gender());Map<String,Object> rule=null;
            for(Object raw:(List<?>)Data.section(profile,"combat").get("books")){var candidate=Data.map(raw);if(((Number)candidate.get("item")).intValue()==item.id()&&((Number)candidate.get("school")).intValue()==world.school()&&(((Number)candidate.get("gender")).intValue()==2||((Number)candidate.get("gender")).intValue()==world.gender()))rule=candidate;}
            if(evidence==null&&rule==null)continue;
            int required=Math.max(item.level(),rule!=null?((Number)rule.get("minLevel")).intValue():((Number)evidence.get("level")).intValue());
            if(world.level()<required||!gender(item,world)||item.timed()||inv.reserved(item))continue;
            if(evidence!=null&&world.skills().contains(((Number)evidence.get("skill")).intValue()))continue;
            if(!item.details()){details(item,now);return;}
            use("BOOK",item,world,now);return;
        }
        if(Data.bool(Data.section(profile,"equip"),"autoEquip")) {
            if(!world.gearKnown()){status="WAITING_EQUIPMENT_DATA";return;}
            var equipCfg=Data.section(profile,"equip");
            LegacyInventory.Item best=null;
            for(var item:world.bag()) {
                if(item.type()<0||item.type()>9||item.bound()||item.timed()||!gender(item,world)||item.level()>world.level()||blocked("EQUIP",item.id(),world.school())||inv.reserved(item))continue;
                if(item.type()==1&&ObservedCatalog.known(catalog,"equipment",item,world.school(),world.gender())==null){warn("EQUIP",item.id(),"WEAPON_NOT_OBSERVED");continue;}
                var old=world.gear().stream().filter(i->i.type()==item.type()).findFirst().orElse(null);
                if(old!=null&&!old.details()){details(old,now);return;}
                if(old!=null&&(old.bound()||old.timed()||inv.reserved(old)))continue;
                if(!item.details()){details(item,now);return;}
                if(!EquipmentScore.shouldReplace(item,old,world.school(),equipCfg))continue;
                if(best==null||EquipmentScore.compareCandidates(item,best,world.school(),equipCfg)>0)best=item;
            }
            if(best!=null)use("EQUIP",best,world,now);
        }
    }
    private void details(LegacyInventory.Item item,long now)throws Exception {if(now-detailsAt>=1000){inv.details(item);detailsAt=now;}status="WAITING_ITEM_DETAILS";}
    private void use(String action,LegacyInventory.Item item,LegacyInventory.World world,long now)throws Exception {
        stopper.stop();resumeRequired=true;pending=new Use(action,item,world,now);status="WAITING_"+action;
        if(!inv.use(item,action.equals("EQUIP"))){pending=null;block(action,item.id(),world.school(),action+"_CLIENT_REFUSED");}
    }
    private void ackUse(LegacyInventory.World world,long now)throws Exception {
        Use p=pending;if(p.before.map()!=world.map()||p.before.school()!=world.school()||p.before.gender()!=world.gender()){pending=null;block(p.action,p.item.id(),p.before.school(),"ACTION_CONTEXT_CHANGED");return;}
        boolean success=false;int skill=-1,slot=-1;
        if(p.action.equals("BOOK")){
            Set<Integer> added=new TreeSet<>(world.skills());added.removeAll(p.before.skills());
            success=added.size()==1&&LegacyObservation.unchangedOthers(p.before,world,p.item.id())&&world.skills().containsAll(p.before.skills())&&world.count(p.item.id())==p.before.count(p.item.id())-1;if(success)skill=added.iterator().next();
            if(added.size()>1){pending=null;block(p.action,p.item.id(),world.school(),"OBSERVATION_AMBIGUOUS");return;}
        }else for(var gear:world.gear())if(gear.id()==p.item.id()&&gear.signature().equals(p.item.signature())&&world.count(p.item.id())<p.before.count(p.item.id())&&p.before.gear().stream().noneMatch(old->old.slot()==gear.slot()&&old.id()==gear.id())){success=true;slot=gear.slot();break;}
        if(success){var row=ObservedCatalog.itemEvidence(p.item,world);if(p.action.equals("BOOK")){row.put("skill",skill);row.put("level",world.level());observation.emit("books",row);}else{row.put("slot",slot);observation.emit("equipment",row);}event(p.action.equals("BOOK")?"SKILL_LEARNED":"EQUIPPED",p.item.id(),"CONFIRMED",skill);pending=null;status="IDLE";}
        else if(now-p.at>30_000){pending=null;block(p.action,p.item.id(),world.school(),p.action+"_NO_ACK");}
    }
    /** Called only at a village/school visit before travelling/activating again. True keeps that visit on hold. */
    boolean resupply(Map<String,Object> profile,long now)throws Exception {
        var world=inv.world();if(pending!=null)return true;
        if(purchase!=null){
            expirePurchase(now);
            if(purchase==null)return false;
            try{return advancePurchase(world,now);}
            catch(Exception e){
                var p=purchase;purchase=null;
                if(p!=null)block("BUY",((Number)p.source.get("item")).intValue(),world.school(),"BUY_NO_ACK");
                throw e;
            }
        }
        if(!inv.village(world.map())||!inv.idle())return false;
        var support=Data.section(profile,"support");
        var food=Data.section(support,"foodPurchase");
        if(!Data.bool(support,"autoBuyFood")||!Data.bool(food,"enabled"))return false;
        int level=LegacyBridge.foodLevel(profile);
        int id=Data.integer(food,"item",-1,32767);
        if(id<0||blocked("BUY",id,world.school())||hasFood(world,level)||inv.bagFree()<=0)return false;
        Map<String,Object> source=null;
        for(Object raw:(List<?>)catalog.getOrDefault("shops",List.of())){
            var row=Data.map(raw);
            if(((Number)row.get("item")).intValue()==id&&((Number)row.get("type")).intValue()==18
                &&((Number)row.get("level")).intValue()==level&&((Number)row.get("map")).intValue()==world.map()
                &&"YEN".equals(row.get("currency")))source=row;
        }
        if(source==null){warn("BUY",id,"SHOP_NOT_OBSERVED");return false;}
        if(level>world.level()||((Number)source.get("gender")).intValue()!=2&&((Number)source.get("gender")).intValue()!=world.gender()){
            warn("BUY",id,"ITEM_LEVEL_REQUIRED");return false;
        }
        int price=((Number)source.get("price")).intValue();
        if(price<=0||price>Data.integer(food,"maxUnitPrice",0,Integer.MAX_VALUE)){warn("BUY",id,"PURCHASE_PRICE_LIMIT");return false;}
        if((long)world.yen()-Data.integer(food,"reserveYen",0,Integer.MAX_VALUE)<price){warn("BUY",id,"PURCHASE_RESERVE");return false;}
        var p=new Purchase();
        p.source=Data.copy(source);p.limits=Data.copy(food);p.before=world;p.at=now;
        p.arrays=Collections.newSetFromMap(new IdentityHashMap<>());
        for(var row:inv.shops())p.arrays.add(row.array());
        purchase=p;status="WAITING_SHOP";
        if(!inv.npc(((Number)source.get("npc")).intValue(),((Number)source.get("menu")).intValue(),((Number)source.get("option")).intValue())){
            purchase=null;status="IDLE";warn("BUY",id,"NPC_NOT_VISIBLE");return false;
        }
        return true;
    }
    private static boolean hasFood(LegacyInventory.World world,int level){
        return world.bag().stream().anyMatch(item->item.type()==18&&item.level()==level&&item.count()>0
            &&item.level()<=world.level()&&gender(item,world));
    }
    // Progress deadlines even if the supervisor cannot call resupply (travel, task change or death).
    void expirePurchase(long now){
        Purchase p=purchase;
        if(p==null||now-p.at<30000)return;
        purchase=null;
        block("BUY",((Number)p.source.get("item")).intValue(),p.before.school(),p.sent?"BUY_NO_ACK":"SHOP_NOT_READY");
    }
    private boolean advancePurchase(LegacyInventory.World world,long now)throws Exception {
        Purchase p=purchase;int id=((Number)p.source.get("item")).intValue();
        if(world.map()!=p.before.map()||world.school()!=p.before.school()){purchase=null;block("BUY",id,p.before.school(),"ACTION_CONTEXT_CHANGED");return false;}
        if(p.sent){
            int gain=world.count(id)-p.before.count(id);
            if(gain>=p.quantity&&world.yen()==p.before.yen()-p.quantity*((Number)p.source.get("price")).intValue()&&world.xu()==p.before.xu()&&world.gold()==p.before.gold()) {event("FOOD_BOUGHT",id,"CONFIRMED",-1);purchase=null;status="IDLE";return true;}
            return true;
        }

        for(var shop:inv.shops())if(shop.item().id()==id&&shop.shop()==((Number)p.source.get("shop")).intValue()&&shop.index()==((Number)p.source.get("index")).intValue()) {
            // A second visit can reuse the same array. Require a fresh server price before buying.
            if(p.arrays.contains(shop.array())&&shop.item().object()!=p.refreshed){
                if(now-p.at<1500)return true;
                p.refreshed=shop.item().object();
                inv.refreshPrice(shop.item());p.detailsAt=now;
                return true;
            }
            if(!shop.item().details()){if(now-p.detailsAt>=1000){inv.details(shop.item());p.detailsAt=now;}return true;}
            if(!"YEN".equals(shop.currency())||!shop.item().signature().equals(p.source.get("signature"))||shop.price()!=((Number)p.source.get("price")).intValue()||shop.price()>Data.integer(p.limits,"maxUnitPrice",0,Integer.MAX_VALUE)){purchase=null;block("BUY",id,world.school(),"SHOP_CHANGED");return false;}
            if(hasFood(world,shop.item().level())){purchase=null;status="IDLE";return false;}
            long available=(long)world.yen()-Data.integer(p.limits,"reserveYen",0,Integer.MAX_VALUE);
            if(available<shop.price()){purchase=null;warn("BUY",id,"PURCHASE_RESERVE");return false;}
            if(inv.bagFree()<=0){purchase=null;warn("BUY",id,"BAG_FULL");return false;}
            p.before=world;p.sent=true;p.at=now;p.quantity=1;p.item=shop.item();status="WAITING_PURCHASE_ACK";inv.buy(shop,1);return true;
        }
        return true;
    }
}
