package nso.farm;

import java.util.*;

/** One explicit native intent and one unambiguous server-model outcome; overlapping actions teach nothing. */
final class LegacyObservation implements ObservedHooks.Sink {
    private final LegacyInventory inventory;
    private boolean enabled;
    private int foodAttemptMap=-1;
    private boolean nativeFood;
    synchronized boolean nativeFood(boolean requested) {
        nativeFood=requested;
        return requested&&foodAttemptMap<0;
    }
    synchronized void checkFoodMap()throws Exception {
        if(foodAttemptMap>=0&&(short)inventory.r.get("cF","W",short.class,null)!=foodAttemptMap){
            foodAttemptMap=-1;
            if(nativeFood)inventory.r.put("aM","bO",boolean.class,null,true);
        }
    }
    // B.aV runs on every auto cycle. Its native purchase has no acknowledgement gate.
    private void limitFood(int shop)throws Exception {
        int[] constants=(int[])inventory.r.get("B","$np_R33OHJ",int[].class,null);
        if(shop!=constants[15])return;
        foodAttemptMap=(short)inventory.r.get("cF","W",short.class,null);
        inventory.r.put("aM","bO",boolean.class,null,false);
    }
    private String status="OFF";
    private long seq,detailsAt,routeBlockedUntil;
    private final ArrayDeque<Map<String,Object>> records=new ArrayDeque<>();
    private Pending pending;
    private Route route;
    private final Set<String> emitted=new HashSet<>();
    private record Pending(int kind,int[] args,LegacyInventory.World before,LegacyInventory.Item item,LegacyInventory.Shop shop,long at){}
    private record Route(int map,int npc,int menu,int option,Set<Object> baseline,long at){}
    LegacyObservation(LegacyInventory inventory){this.inventory=inventory;ObservedHooks.sink=this;}
    synchronized void enabled(boolean on)throws Exception {LegacyGuardAgent.requireObservation();enabled=on;pending=null;route=null;routeBlockedUntil=0;emitted.clear();status=on?"READY":"OFF";}
    private Class<?> type(String name)throws Exception{return inventory.r.type(name);}
    @Override public synchronized void failed(){pending=null;route=null;enabled=false;status="OBSERVATION_READ_FAILED";}
    @Override public synchronized void before(int kind,int[] args)throws Exception {
        if(nativeFood&&kind==2&&!enabled)limitFood(args[0]);
        if(!enabled)return;
        if(inventory.r.get("B","c",type("c"),null)!=null){pending=null;return;}
        long now=System.currentTimeMillis();var world=inventory.world();
        if(kind==3){
            if(pending!=null){pending=null;route=null;routeBlockedUntil=now+30_000;status="OBSERVATION_AMBIGUOUS";return;}
            if(now<routeBlockedUntil||route!=null&&now-route.at<30_000&&emitted.isEmpty()){route=null;routeBlockedUntil=now+30_000;status="OBSERVATION_AMBIGUOUS";return;}
            emitted.clear();
            Set<Object> baseline=Collections.newSetFromMap(new IdentityHashMap<>());for(var shop:inventory.shops())baseline.add(shop.array());
            // mode 0 is the NPC menu request used by bP.e(); other modes are never replayed.
            route=args[0]==0&&args[1]>=0&&args[1]<=255&&args[2]>=0&&args[2]<=255&&args[3]>=0&&args[3]<=255?new Route(world.map(),args[1],args[2],args[3],baseline,now):null;return;
        }
        if(pending!=null){pending=null;status="OBSERVATION_AMBIGUOUS";return;}
        LegacyInventory.Item item=null;LegacyInventory.Shop shop=null;
        if(kind==1)item=world.bagSlot(args[0]);
        else if(kind==2)for(var row:inventory.shops())if(row.shop()==args[0]&&row.index()==args[1]){shop=row;item=row.item();break;}
        if(item!=null){pending=new Pending(kind,args.clone(),world,item,shop,now);status="WAITING_RESULT";}
    }
    synchronized void poll(long now)throws Exception {
        if(!enabled)return;var world=inventory.world();
        if(route!=null&&now-route.at<120_000&&route.map==world.map()) {
            for(var shop:inventory.shops())if(!route.baseline.contains(shop.array())) {
                if(!shop.item().details()){if(now-detailsAt>=500){inventory.details(shop.item());detailsAt=now;}continue;}
                if(shop.price()<=0)continue;
                var row=ObservedCatalog.itemEvidence(shop.item(),world);row.remove("school");row.put("gender",shop.item().gender());row.put("map",route.map);row.put("npc",route.npc);row.put("menu",route.menu);row.put("option",route.option);row.put("shop",shop.shop());row.put("index",shop.index());row.put("currency",shop.currency());row.put("price",shop.price());
                String key=row.toString();if(emitted.add(key))emit("shops",row);
            }
        }
        if(pending==null)return;Pending p=pending;
        if(p.before.map()!=world.map()||p.before.school()!=world.school()||p.before.gender()!=world.gender()){pending=null;status="OBSERVATION_AMBIGUOUS";return;}
        int count=world.count(p.item.id());
        if(p.kind==1) {
            Set<Integer> added=new TreeSet<>(world.skills());added.removeAll(p.before.skills());
            if(count==p.before.count(p.item.id())-1&&added.size()==1&&unchangedOthers(p.before,world,p.item.id())&&world.skills().containsAll(p.before.skills())&&p.item.type()>=10&&p.item.type()!=16&&p.item.type()!=17&&p.item.type()!=18) {
                var row=ObservedCatalog.itemEvidence(p.item,world);row.put("skill",added.iterator().next());row.put("level",world.level());emit("books",row);pending=null;status="BOOK_CONFIRMED";return;
            }
            for(var worn:world.gear())if(worn.id()==p.item.id()&&p.item.type()<10&&p.before.gear().stream().noneMatch(old->old.slot()==worn.slot()&&old.id()==worn.id())){
                var row=ObservedCatalog.itemEvidence(p.item,world);row.put("slot",worn.slot());emit("equipment",row);pending=null;status="EQUIP_CONFIRMED";return;
            }
            if(added.size()>1){pending=null;status="OBSERVATION_AMBIGUOUS";return;}
        }else if(count>p.before.count(p.item.id())){pending=null;status="BUY_CONFIRMED";return;}
        if(now-p.at>30_000){pending=null;status="OBSERVATION_UNCONFIRMED";}
    }
    static boolean unchangedOthers(LegacyInventory.World before,LegacyInventory.World after,int except){
        Set<Integer> ids=new HashSet<>();before.bag().forEach(i->ids.add(i.id()));after.bag().forEach(i->ids.add(i.id()));
        return ids.stream().filter(id->id!=except).allMatch(id->before.count(id)==after.count(id));
    }
    synchronized void emit(String kind,Map<String,Object> row){if(records.size()==32)records.removeFirst();records.addLast(Map.of("seq",++seq,"kind",kind,"data",Data.copy(row)));}
    synchronized Map<String,Object> snapshot(){return Map.of("enabled",enabled,"status",status,"records",new ArrayList<>(records));}
}
