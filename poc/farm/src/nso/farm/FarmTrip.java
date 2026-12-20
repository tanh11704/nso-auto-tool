package nso.farm;

import java.util.*;
import static nso.farm.LegacyInventory.*;

/** Single owner of navigation while the native grinder is suspended. */
final class FarmTrip {
    private final LegacyAccess r;
    private final LegacyInventory inv;
    private final LegacyGamePort port;
    interface Travel {void go(int map)throws Exception;}
    private final Travel travel;
    private enum Phase {IDLE, HOME, CLEAN, WAIT, BACK, ZONE, RETREAT, PAUSED}
    private Phase phase=Phase.IDLE;
    private int field,village,zone,freeBefore,count,oldMap=-1,oldZone=-1,lastTarget=-1;
    private long deadline,nextPk,entryUntil,sequence,nextFollow;
    private boolean attempted,requestedBox;
    private long checkAgain;
    java.util.function.Predicate<Item> deferred=i->false;
    private Item sent;
    private String action;
    private Map<String,Object> report=Map.of();
    private Map<String,Object> rules;
    FarmTrip(LegacyInventory inv,LegacyGamePort port){this(inv,port,port::travel);}
    FarmTrip(LegacyInventory inv,LegacyGamePort port,Travel travel){
        this.inv=inv;this.port=port;r=inv.r;this.travel=travel;
    }
    boolean busy(){return phase!=Phase.IDLE;}
    boolean pending(){return phase==Phase.WAIT;}
    Map<String,Object> report(){return report;}
    String status(){return switch(phase){
        case HOME -> "Về làng dọn túi";
        case CLEAN,WAIT -> "Dọn túi · "+count+" ô";
        case BACK -> "Quay lại bãi "+field;
        case ZONE -> "Né PK · đổi khu";
        case RETREAT -> "Né PK · về làng";
        case PAUSED -> "Đã tạm dừng · kiểm tra nhân vật và túi";
        default -> "Đánh quái";
    };}
    void reset(){
        phase=Phase.IDLE;sent=null;attempted=false;requestedBox=false;
        oldMap=oldZone=lastTarget=-1;entryUntil=0;
    }
    private void enter(Phase next,long now,long timeout){phase=next;deadline=now+timeout;}
    private void notify(String code,Map<String,Object> data){
        report=Map.of("sequence",++sequence,"code",code,"details",data);
    }
    private void pause(String reason){
        notify("FARM_PAUSED",Map.of("reason",reason,"confirmed",count));phase=Phase.PAUSED;
    }
    private Object self()throws Exception{return r.invoke("aM","f",r.type("aM"),null,new Class<?>[0]);}
    private Object service()throws Exception{return r.invoke("bK","a",r.type("bK"),null,new Class<?>[0]);}
    private int number(Object ch,String name)throws Exception{return (int)r.get("aM",name,int.class,ch);}
    private Object[] slots(String name)throws Exception{return (Object[])r.get("aM",name,r.type("[LaT;"),self());}
    private boolean matches(Item item,Map<String,Object> cfg)throws Exception{
        if(!"SELL_OTHER".equals(cfg.get("action")))return FarmPolicy.selected(cfg).contains(item.id());
        return item.details()&&FarmPolicy.sellOther(item.type(),item.count(),inv.element(item),cfg.get("keepElement"));
    }
    boolean eligible(Item item,World w,Map<String,Object> cfg)throws Exception{
        if(item==null||!w.gearKnown()||item.slot()<0||item.slot()>127||item.bound()||item.timed()||item.upgrade()!=0
            ||!matches(item,cfg)||FarmPolicy.ids(cfg,"keep").contains(item.id())
            ||inv.reserved(item)||w.gear().stream().anyMatch(g->g.object()==item.object()))return false;
        Object[] bag=slots("b");
        return bag!=null&&item.slot()<bag.length&&bag[item.slot()]==item.object()
            &&(int)r.get("aT","eZ",int.class,item.object())==3;
    }
    static int storagePriority(Item item){
        return item.type()==26&&item.id()>=3&&item.id()<12?item.id()+1:0;
    }
    private Item candidate(World w,Map<String,Object> cfg)throws Exception{
        Item best=null;
        boolean store="STORE".equals(cfg.get("action"));
        for(Item item:w.bag())if(!deferred.test(item)&&eligible(item,w,cfg)){
            if(!store)return item;
            if(best==null||storagePriority(item)>storagePriority(best))best=item;
        }
        return best;
    }
    boolean submit(Item expected,Map<String,Object> cfg)throws Exception{
        World w=inv.world();
        Item live=w.bagSlot(expected.slot());
        if(deferred.test(expected)||!inv.idle()||port.grindActive()||!expected.equals(live)||!eligible(live,w,cfg)||number(self(),"cz")<=0)return false;
        String mode=Data.str(cfg,"action");
        if(!mode.equals("DROP")&&!inv.village(w.map()))return false;
        if(mode.equals("STORE")&&(slots("c")==null||(int)r.invoke("B","k",int.class,null,new Class<?>[0])<=0))return false;
        Object api=service();
        if(slots("b")[live.slot()]!=live.object()||!live.equals(inv.item(live.object()))||!matches(live,cfg))return false;
        switch(mode){
            case "SELL","SELL_OTHER" -> r.invoke("bK","s",void.class,api,new Class<?>[]{int.class,int.class},live.slot(),live.count());
            case "STORE" -> r.invoke("bK","E",void.class,api,new Class<?>[]{int.class},live.slot());
            case "DROP" -> r.invoke("bK","R",void.class,api,new Class<?>[]{int.class},live.slot());
            default -> {return false;}
        }
        return true;
    }
    // Incoming command 68 sets the challenger's dh to our character ID. HP loss alone is ambiguous.
    boolean threat(Object me,boolean entry)throws Exception{
        int id=number(me,"cq");
        if(id<=0)return false;
        boolean stillTargeted=false;
        for(Object other:port.visibleCharacters()){
            if(other==null||other==me||number(other,"cz")<=0)continue;
            int target=number(other,"cq");
            if(number(other,"dh")==id){
                if(target!=lastTarget){lastTarget=target;return true;}
                stillTargeted=true;
            }
            if(entry&&Math.abs(number(me,"ck")-number(other,"ck"))<=120&&Math.abs(number(me,"cl")-number(other,"cl"))<=120
                &&(boolean)r.invoke("c","a",boolean.class,null,new Class<?>[]{r.type("aM"),r.type("aM")},me,other))return true;
        }
        if(!stillTargeted)lastTarget=-1;
        return false;
    }
    // Follow only the visible leader of the current party, never across maps or zones.
    boolean follow(Object me,long now)throws Exception{
        if(now<nextFollow||number(me,"cz")<=0)return false;
        var party=r.list(r.get("bP","L",r.type("cu"),null));
        if(party.isEmpty())return false;
        int leader=(int)r.get("bg","E",int.class,party.get(0));
        if(leader<=0||leader==number(me,"cq"))return false;
        for(Object other:port.visibleCharacters()){
            if(other==null||number(other,"cq")!=leader||number(other,"cz")<=0)continue;
            int x=number(other,"ck"),y=number(other,"cl");
            if(x<=0||y<=0||Math.abs(x-number(me,"ck"))<=150&&Math.abs(y-number(me,"cl"))<=100)return false;
            nextFollow=now+3000;
            return (boolean)r.invoke("aM","h",boolean.class,null,new Class<?>[]{int.class,int.class},x,y);
        }
        return false;
    }
    boolean tick(Map<String,Object> p,long now)throws Exception{
        if(phase==Phase.PAUSED)return true;
        if(!busy()&&!port.grindActive())return false;
        var support=Data.section(p,"support");
        var combat=Data.section(p,"combat");
        String reaction=Data.str(combat,"onPk");
        boolean clean="CLEAN".equals(support.get("onBagFull")),entry=Data.bool(support,"antiPkAtMapEntry");
        boolean group=Data.bool(combat,"followParty");
        if(!busy()&&!clean&&!entry&&!group&&reaction.equals("NONE"))return false;
        Object me=self();
        int map=(short)r.get("cF","W",short.class,null),here=(byte)r.get("cF","Y",byte.class,null);
        if(number(me,"cz")<=0){if(busy())pause("DEAD_DURING_TRIP");return busy();}
        if(!busy()){
            if(map!=oldMap||here!=oldZone){oldMap=map;oldZone=here;entryUntil=now+5000;lastTarget=-1;}
            if(!inv.idle()||inv.village(map)||!port.followSettled(now))return false;
            Object task=r.get("B","c",r.type("c"),null);
            if(task==null||(int)r.get("c","F",int.class,task)!=map)return false;
            var cfg=Data.section(p,"inventory");
            int home=Data.integer(cfg,"village",0,255);
            boolean atEntry=entry&&now<entryUntil;
            if(now>=nextPk&&(atEntry||!reaction.equals("NONE"))&&threat(me,atEntry)){
                boolean retreat=reaction.equals("RETURN_VILLAGE");
                if(retreat&&!inv.village(home))throw new IllegalArgumentException("Làng không hợp lệ");
                field=map;zone=here==0?1:0;village=home;nextPk=now+120000;
                port.deactivate();
                if(retreat){travel.go(home);enter(Phase.RETREAT,now,180000);}
                else{port.changeZone(zone);enter(Phase.ZONE,now,45000);}
                notify("PK_RESPONSE",Map.of("map",map,"zone",here,"action",retreat?"RETURN_VILLAGE":"CHANGE_ZONE"));
                return true;
            }
            if(group&&follow(me,now))return true;
            if(!clean)return false;
            if(inv.bagFree()>=Data.integer(cfg,"whenFreeBelow",1,99)){attempted=false;return false;}
            if(attempted&&now<checkAgain)return false;
            checkAgain=now+60000;
            attempted=true;count=0;requestedBox=false;
            if(candidate(inv.world(),cfg)==null){notify("INVENTORY_SKIPPED",Map.of("reason","NO_ELIGIBLE_ITEM"));return false;}
            rules=Data.copy(cfg);action=Data.str(cfg,"action");field=map;village=home;
            if(!action.equals("DROP")&&!inv.village(home))throw new IllegalArgumentException("Làng không hợp lệ");
            port.deactivate();
            if(action.equals("DROP"))enter(Phase.CLEAN,now,15000);
            else{travel.go(home);enter(Phase.HOME,now,180000);}
            return true;
        }
        if(now>=deadline){pause(pending()?"ITEM_UNCONFIRMED":"TRIP_TIMEOUT");return true;}
        if(!port.followSettled(now))return true;
        if(phase==Phase.RETREAT){if(map==village)pause("PK_SAFE_VILLAGE");return true;}
        if(phase==Phase.ZONE||phase==Phase.BACK){
            if(map==field&&(phase!=Phase.ZONE||zone==here)&&inv.idle()){
                port.activate(p,false,field);phase=Phase.IDLE;
            }
            return true;
        }
        if(phase==Phase.HOME){
            if(map!=village||!inv.idle())return true;
            enter(Phase.CLEAN,now,15000);
        }
        if(map!=(action.equals("DROP")?field:village)){pause("MAP_CHANGED");return true;}
        if(phase==Phase.WAIT){
            Object[] bag=slots("b");
            if(bag==null||sent.slot()>=bag.length)return true;
            if(bag[sent.slot()]==sent.object())return true;
            if(bag[sent.slot()]!=null||Arrays.asList(bag).contains(sent.object())||inv.bagFree()!=freeBefore+1){
                pause("BAG_CHANGED");return true;
            }
            count++;sent=null;enter(Phase.CLEAN,now,15000);return true;
        }
        if(!inv.idle())return true;
        if("SELL_OTHER".equals(action)&&(!clean||!rules.equals(Data.copy(Data.section(p,"inventory"))))){
            pause("INVENTORY_SETTINGS_CHANGED");return true;
        }
        freeBefore=inv.bagFree();
        Item next=!action.equals("SELL_OTHER")&&freeBefore>=Data.integer(rules,"whenFreeBelow",1,99)?null:candidate(inv.world(),rules);
        if(next==null){
            notify("INVENTORY_CLEANED",Map.of("sold",(action.equals("SELL")||action.equals("SELL_OTHER"))?count:0,"stored",action.equals("STORE")?count:0,"dropped",action.equals("DROP")?count:0));
            if(map!=field)travel.go(field);
            enter(Phase.BACK,now,180000);return true;
        }
        if(action.equals("STORE")&&slots("c")==null){
            if(!requestedBox){
                requestedBox=true;
                int box=((int[])r.get("B","$np_R33OHJ",int[].class,null))[21];
                r.invoke("bK","I",void.class,service(),new Class<?>[]{int.class},box);
            }
            return true;
        }
        if(!submit(next,rules)){pause("ITEM_CHANGED_OR_BOX_FULL");return true;}
        sent=next;enter(Phase.WAIT,now,15000);return true;
    }
}
