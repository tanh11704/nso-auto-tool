package nso.farm;

import java.util.*;
import java.util.regex.Pattern;

/** One item per server-confirmed step, never infer an item from a monster ID. */
final class AmejiPurchase {
    private static final Pattern ITEM=Pattern.compile("\\b(?:id(?: vat pham| item)?|ma vat pham|ma item)\\s*[:#=]?\\s*(\\d{1,5})\\b");
    private final LegacyInventory inv;
    private final Set<Object> old=Collections.newSetFromMap(new IdentityHashMap<>());
    private final int id;
    private final long started;
    private final int before;
    private LegacyInventory.World sent;
    private int price;
    private long sentAt;
    private Map<String,Object> source;
    static int itemId(String label){
        var m=ITEM.matcher(label);
        if(!m.find())return -1;
        int id=Integer.parseInt(m.group(1));
        return id<=32767&&!m.find()?id:-1;
    }
    static boolean allowed(int level,int cost,int spent,Map<String,Object> cfg){
        return Data.bool(cfg,"buyItems")&&level>=0&&level<Data.integer(cfg,"noBuyFromLevel",1,150)
            &&cost>0&&(long)spent+cost<=Data.integer(cfg,"maxSpendYen",0,Integer.MAX_VALUE);
    }
    AmejiPurchase(LegacyAccess r,int id,long now)throws Exception{
        inv=new LegacyInventory(r);this.id=id;started=now;before=inv.world().count(id);
        for(var shop:inv.shops())old.add(shop.array());
    }
    String open(Map<String,Object> catalog,Map<String,Object> cfg,int spent)throws Exception{
        var world=inv.world();
        if(before>0)return "ITEM_ALREADY_HELD";
        if(!Data.bool(cfg,"buyItems")||Data.integer(cfg,"maxSpendYen",0,Integer.MAX_VALUE)==0)return "BUY_DISABLED";
        if(ObservedCatalog.blocked(catalog,"BUY",id,world.school()))return "BUY_BLOCKED";
        for(Object raw:(List<?>)catalog.getOrDefault("shops",List.of())){
            var row=Data.map(raw);
            if(((Number)row.get("item")).intValue()!=id||((Number)row.get("map")).intValue()!=world.map()||!"YEN".equals(row.get("currency")))continue;
            if(source!=null)return "SHOP_AMBIGUOUS";
            source=row;
        }
        if(source!=null){
            if(!allowed(((Number)source.get("level")).intValue(),((Number)source.get("price")).intValue(),spent,cfg))return "BUY_LIMIT";
            if(!inv.npc(((Number)source.get("npc")).intValue(),((Number)source.get("menu")).intValue(),((Number)source.get("option")).intValue()))return "NPC_NOT_VISIBLE";
        }
        return "WAITING_SHOP";
    }
    boolean waiting(){return sent!=null;}
    int cost(){return price;}
    String tick(long now,int spent,Map<String,Object> cfg)throws Exception{
        var world=inv.world();
        if(sent!=null){
            if(world.count(id)==before+1&&world.yen()==sent.yen()-price&&world.gold()==sent.gold()&&world.xu()==sent.xu())return "BOUGHT";
            return now-sentAt>=15000?"BUY_NO_ACK":"WAITING_BUY";
        }
        if(now-started>=30000)return "SHOP_NOT_READY";
        if(world.count(id)!=before||inv.bagFree()==0)return "BAG_CHANGED";
        LegacyInventory.Shop match=null;
        for(var shop:inv.shops()){
            if(old.contains(shop.array())||shop.item().id()!=id)continue;
            if(source!=null&&(shop.shop()!=((Number)source.get("shop")).intValue()||shop.index()!=((Number)source.get("index")).intValue()
                ||!shop.item().signature().equals(source.get("signature"))))continue;
            if(match!=null)return "SHOP_AMBIGUOUS";
            match=shop;
        }
        if(match==null)return "WAITING_SHOP";
        if(!match.item().details()){
            if(!requested){inv.details(match.item());requested=true;}
            return "WAITING_SHOP";
        }
        price=match.price();
        if(!"YEN".equals(match.currency())||price<=0||world.yen()<price||
            (int)inv.r.get("aT","eW",int.class,match.item().object())!=0||
            source!=null&&price!=((Number)source.get("price")).intValue())return "SHOP_CHANGED";
        if(!allowed(match.item().level(),price,spent,cfg))return "BUY_LIMIT";
        sent=world;sentAt=now;inv.buy(match,1);
        return "WAITING_BUY";
    }
    private boolean requested;
}
