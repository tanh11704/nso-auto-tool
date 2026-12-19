package nso.farm;

import java.util.*;
import static nso.farm.PacketMappingTests.*;

final class PlanCTests {
    private static void tripTest(Map<String,Object> p,LegacyInventory inv,LegacyGamePort port,List<Integer> path,Object[] bag)throws Exception{
        var trip=new FarmTrip(inv,port,map->{path.add(map);put("cF","W",short.class,null,(short)map);});
        Data.section(p,"support").put("onBagFull","CLEAN");
        Data.section(p,"inventory").put("whenFreeBelow",4);
        put("cF","W",short.class,null,(short)14);
        port.activate(p,false,14);
        check(trip.tick(p,1000)&&!port.grindActive(),"interrupt grinder for village");
        var sale=capture(()->trip.tick(p,1100));
        check(trip.pending()&&sale.size()==1&&command(sale.get(0))==14,"sale");
        check(capture(()->trip.tick(p,1500)).isEmpty(),"no resend");
        bag[5]=null;put("a","a",type("ca"),null,null);
        trip.tick(p,1800);trip.tick(p,1900);trip.tick(p,2000);
        check(port.grindActive()&&!trip.busy()&&"INVENTORY_CLEANED".equals(trip.report().get("code")),"resume and report");
        check(Data.integer(Data.section(trip.report(),"details"),"sold",0,1)==1,"sold count");
        trip.tick(p,2100);
        bag[5]=observedItem(5,900,24,20,2);
        Data.section(p,"inventory").put("action","DROP");
        trip.tick(p,2200);trip.tick(p,2300);
        check(trip.pending()&&capture(()->trip.tick(p,20000)).isEmpty()&&"FARM_PAUSED".equals(trip.report().get("code")),"timeout pauses");
        bag[5]=null;port.deactivate();
        check(path.equals(List.of(22,14)),"home and back "+path);
        trip.reset();
        Data.section(p,"support").put("onBagFull","NOTIFY");
        Data.section(p,"combat").put("onPk","RETURN_VILLAGE");
        port.activate(p,false,14);
        put("aM","dh",int.class,target,42);
        check(trip.tick(p,22000)&&!port.grindActive()&&"PK_RESPONSE".equals(trip.report().get("code")),"PK retreat");
        trip.tick(p,23000);
        check(trip.busy()&&"FARM_PAUSED".equals(trip.report().get("code"))&&path.size()==3,"stay safe in village");
        trip.reset();put("cF","W",short.class,null,(short)14);port.activate(p,false,14);
        check(!trip.tick(p,24000)&&port.grindActive(),"PK cooldown");
        put("aM","dh",int.class,target,-1);port.deactivate();
        ok("Plan C: return to village on incoming PK, pause, 120 second cooldown");
        ok("Plan C: field to village and back, one confirmed sale, unconfirmed drop pauses");
    }
    static void client()throws Exception{
        var inv=new LegacyInventory(r);
        var port=new LegacyGamePort(r);
        var trip=new FarmTrip(inv,port);
        var p=Profiles.defaults("01");
        var combat=Data.section(p,"combat");
        for(String key:LegacyBridge.GRINDER_MOB_FILTER)combat.put(key,false);
        try{LegacyBridge.validateActivation(p);throw new AssertionError("empty mob filter");}
        catch(IllegalArgumentException ex){check("MOB_FILTER_EMPTY".equals(ex.getMessage()),ex.toString());}
        combat.put("normal",true);LegacyBridge.validateActivation(p);
        var cfg=Data.section(p,"inventory");
        int[] pills=(int[])r.get("c","$np_uPgFho",int[].class,null);
        Object[] supplies=StoneRouteTests.array("aT",8);
        Object savedBag=r.get("aM","b",type("[LaT;"),self);
        Object savedEffects=r.get("aM","A",type("cu"),self);
        Object savedCatalog=r.get("aX","b",type("cx"),null);
        try{
            put("aM","b",type("[LaT;"),self,supplies);
            put("aM","A",type("cu"),self,construct("cu"));
            put("aX","b",type("cx"),null,construct("cx"));
            for(int i=0;i<4;i++){
                supplies[i]=observedItem(i,pills[76+i],18,1,1);
                r.invoke("aX","a",void.class,null,new Class<?>[]{type("aW")},r.get("aT","a",type("aW"),supplies[i]));
            }
            var used=capture(()->r.invoke("c","D",void.class,null,new Class<?>[0]));
            check(used.size()==1&&command(used.get(0))==11&&payload(used.get(0))[0]==0,"native pill priority");
            Arrays.fill(supplies,null);
            check(capture(()->r.invoke("c","D",void.class,null,new Class<?>[0])).isEmpty(),"empty pill bag");
            ok("Plan C pills: first available native ID wins, no use when empty");
        }finally{
            put("aX","b",type("cx"),null,savedCatalog);put("aM","A",type("cu"),self,savedEffects);
            put("aM","b",type("[LaT;"),self,savedBag);
        }
        Object[] bag=(Object[])r.get("aM","b",type("[LaT;"),self);
        Object box=r.get("aM","c",type("[LaT;"),self);
        put("aM","c",type("[LaT;"),self,StoneRouteTests.array("aT",2));
        bag[5]=observedItem(5,900,24,20,2);
        var item=inv.item(bag[5]);
        cfg.put("action","DROP");cfg.put("dropIds",List.of("900"));cfg.put("keep",List.of("900"));
        check(!trip.submit(item,cfg),"keep");
        cfg.put("keep",List.of());put("aT","cg",boolean.class,bag[5],true);
        check(!trip.submit(inv.item(bag[5]),cfg),"locked");
        put("aT","cg",boolean.class,bag[5],false);
        bag[6]=bag[5];bag[5]=observedItem(5,900,24,20,2);
        check(!trip.submit(item,cfg),"reordered same template");
        bag[5]=bag[6];bag[6]=null;
        for(String mode:List.of("STORE","DROP","SELL")){
            cfg.put("action",mode);cfg.put(mode.toLowerCase(Locale.ROOT)+"Ids",List.of("900"));
            var sent=capture(()->check(trip.submit(item,cfg),"cannot submit "+mode));
            check(sent.size()==1&&payload(sent.get(0))[0]==5,"slot "+mode);
            int cmd=command(sent.get(0));
            check(cmd==switch(mode){case "STORE"->17;case "SELL"->14;default->((int[])r.get("bK","$np_G9OIxO",int[].class,null))[57]&255;},mode+" packet "+cmd);
            if(mode.equals("SELL"))check(Arrays.equals(payload(sent.get(0)),new byte[]{5,0,0,0,2}),"sell count");
            put("a","a",type("ca"),null,null);
        }
        ok("Plan C: native sell/store/drop, lock, keep, reordered identical item and quantity");
        put("aM","c",type("[LaT;"),self,box);
        Object old=r.get("bP","S",type("cu"),null),drops=construct("cu");
        put("bP","S",type("cu"),null,drops);
        for(int i=0;i<2;i++){
            Object row=type("cA").getConstructor(short.class,short.class,int.class,int.class).newInstance((short)(71+i),(short)0,10,10);
            put("cA","a",type("aW"),row,r.get("aT","a",type("aW"),bag[i==0?5:0]));add(drops,row);
        }
        var policy=new FarmPolicy(r);policy.filter(Set.of(900));port.activate(p,false,14);
        var selected=capture(()->{for(int id:new int[]{71,72,73})r.invoke("bK","Q",void.class,singleton("bK"),new Class<?>[]{int.class},id);});
        check(selected.size()==1&&payload(selected.get(0))[1]==71,"exclusive ID pickup");
        port.deactivate();policy.restore();put("bP","S",type("cu"),null,old);
        check(!trip.threat(self,false),"false PK");
        put("aM","dh",int.class,target,42);check(trip.threat(self,false)&&!trip.threat(self,false),"PK signal");
        put("aM","dh",int.class,target,-1);clear(queue);
        var path=new ArrayList<Integer>();
        tripTest(p,inv,port,path,bag);
        check(path.equals(List.of(22,14,22)),"PK trip "+path);
        put("cF","W",short.class,null,(short)22);clear(queue);
        ok("Plan C: exclusive ID at Q, missing drop refused, PK challenge edge");
    }
}
