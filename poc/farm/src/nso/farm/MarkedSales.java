package nso.farm;

import java.util.*;
import static nso.farm.LegacyInventory.*;

/** References live only inside this worker. Neither a template ID nor a bag index authorizes a sale. */
final class MarkedSales {
    private record Ref(Item item,int element,String key){}
    private final Map<Integer,Ref> seen=new HashMap<>();
    private final Set<String> marked=new HashSet<>(),due=new LinkedHashSet<>();
    private boolean dead,started;
    private Item pending;
    private long deadline;
    private int free,sold;
    private String result="";
    private final FarmTrip trip;
    private final LegacyInventory inv;
    private final LegacyGamePort port;
    MarkedSales(FarmTrip trip,LegacyInventory inv,LegacyGamePort port){this.trip=trip;this.inv=inv;this.port=port;}
    private int element(Item i)throws Exception{return inv.element(i);}
    private Map<String,Object> rules(Item i,Map<String,Object> cfg){
        var r=new LinkedHashMap<>(cfg);
        if(i.type()<0||i.type()>9||!"SELL_OTHER".equals(cfg.get("action"))){
            r.put("action","SELL");r.put("sellIds",List.of(i.id()));
        }
        return r;
    }
    boolean marked(Item i){
        Ref ref=seen.get(i.slot());
        return ref!=null&&ref.item.object()==i.object()&&marked.contains(ref.key);
    }
    boolean matches(Item i,int e,String key){
        Ref old=seen.get(i.slot());
        return old!=null&&old.item.object()==i.object()&&old.item.equals(i)&&old.element==e&&old.key.equals(key);
    }
    String identify(Item i,int e){
        Ref old=seen.get(i.slot());
        if(old!=null&&matches(i,e,old.key))return old.key;
        if(old!=null)marked.remove(old.key);
        Ref ref=new Ref(i,e,UUID.randomUUID().toString());seen.put(i.slot(),ref);return ref.key;
    }
    void describe(World w,List<Map<String,Object>> rows,Map<String,Object> cfg)throws Exception{
        seen.values().removeIf(ref->w.bagSlot(ref.item.slot())==null);
        for(int n=0;n<w.bag().size();n++){
            Item i=w.bag().get(n);int e=element(i);
            var row=rows.get(n);String key=identify(i,e);
            if(LegacyInventory.equipment(i)&&!i.details())continue;
            if(trip.eligible(i,w,rules(i,cfg))&&pending==null&&!started){
                row.put("saleKey",key);row.put("marked",marked.contains(key));
            }
        }
        marked.removeIf(k->seen.values().stream().noneMatch(ref->ref.key.equals(k)));
    }
    void mark(int slot,String key,boolean value,Map<String,Object> cfg)throws Exception{
        World w=inv.world();Item i=w.bagSlot(slot);
        if(started||pending!=null||i==null||!matches(i,element(i),key)||!trip.eligible(i,w,rules(i,cfg)))
            throw new IllegalStateException("ITEM_CHANGED");
        if(value)marked.add(key);else{marked.remove(key);due.remove(key);}
    }
    private boolean finish(String reason){
        result=reason;due.clear();started=false;pending=null;return false;
    }
    void snapshot(Map<String,Object> m){
        m.put("sellingMarked",started);
        if(!result.isEmpty()){m.put("markedSaleResult",result);m.put("markedSold",sold);result="";sold=0;}
    }
    boolean tick(int hp,int map,boolean available,Map<String,Object> cfg,long now)throws Exception{
        if(hp<=0){
            if(started)return finish("INTERRUPTED");
            if(!dead){due.clear();due.addAll(marked);dead=true;}
            return false;
        }
        dead=false;
        if(due.isEmpty()&&pending==null)return false;
        if(!available||!inv.village(map))return finish("NOT_IN_VILLAGE_OR_BUSY");
        if(!started){started=true;deadline=now+15000;}
        if(now>=deadline)return finish("TIMEOUT");
        if(!inv.idle())return true;
        World w=inv.world();
        if(pending!=null){
            Item live=w.bagSlot(pending.slot());
            if(live!=null&&live.object()==pending.object())return true;
            if(live!=null||inv.bagFree()!=free+1||w.bag().stream().anyMatch(i->i.object()==pending.object()))
                return finish("ITEM_CHANGED");
            sold++;pending=null;
        }
        for(Ref ref:seen.values()){
            if(!due.remove(ref.key)||!marked.remove(ref.key))continue;
            Item i=w.bagSlot(ref.item.slot());
            if(i==null||!matches(i,element(i),ref.key))continue;
            var rule=rules(i,cfg);
            if(!trip.eligible(i,w,rule))continue;
            if(port.grindActive())port.deactivate();
            free=inv.bagFree();
            if(!trip.submit(i,rule))return finish("ITEM_CHANGED");
            pending=i;deadline=now+15000;return true;
        }
        return finish("FINISHED");
    }
}

