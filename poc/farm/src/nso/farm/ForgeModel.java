package nso.farm;

import java.util.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import nso.poc.common.Json;

/** Pinned PC upgrade canvas model. Selection delegates to the same local inventory handlers as the game. */
final class ForgeModel {
    record Item(Object object,int slot,int template,int kind,int level,int count,boolean bound,String name,boolean eligible) {
        String label(){return "Ô "+(slot+1)+" · "+name+(kind<10?" +"+level:"")+(bound?" · đã khóa":"");}
        List<Object> identity(){return List.of(System.identityHashCode(object),slot,template,kind,level,count,bound,name);}
    }
    final LegacyAccess r;
    final Object self,screen;
    final Object[] bag,materials;
    final Item target;
    final List<Item> equipment=new ArrayList<>(),resources=new ArrayList<>();
    final boolean careful;
    final int yen,xu,gold;
    ForgeModel(LegacyAccess access)throws Exception {
        r=access;self=r.invoke("aM","f",r.type("aM"),null,new Class<?>[0]);
        screen=r.invoke("bP","a",r.type("bP"),null,new Class<?>[0]);
        bag=(Object[])r.get("aM","b",r.type("[LaT;"),self);
        materials=(Object[])r.get("bP","G",r.type("[LaT;"),null);
        Object selected=r.get("bP","d",r.type("aT"),null);target=selected==null?null:item(selected);
        careful=(boolean)r.get("bP","dp",boolean.class,null);
        yen=number("aM","de",self);xu=number("aM","dc",self);gold=number("aM","df",self);
        TreeMap<Integer,Item> all=new TreeMap<>();
        if(bag!=null)for(Object object:bag)if(object!=null){Item item=item(object);all.put(item.slot,item);}
        if(target!=null)addReserved(all,target);
        if(materials!=null)for(Object object:materials)if(object!=null)addReserved(all,item(object));
        for(Item item:all.values()) {
            if(item.eligible||target!=null&&item.object==target.object)equipment.add(item);
            if(item.kind==26||item.kind==28)resources.add(item);
        }
    }
    private static void addReserved(Map<Integer,Item> items,Item item) {
        if(items.containsKey(item.slot))throw new IllegalStateException("APP_INVENTORY_CHANGED");
        items.put(item.slot,item);
    }
    private int number(String owner,String field,Object object)throws Exception{return (int)r.get(owner,field,int.class,object);}
    private Item item(Object object)throws Exception {
        Object template=r.get("aT","a",r.type("aW"),object);
        int kind=(byte)r.get("aW","y",byte.class,template),level=number("aT","eT",object);
        boolean eligible=kind>=0&&kind<10&&(byte)r.get("aW","A",byte.class,template)>=10
            &&level<(int)r.invoke("aT","N",int.class,object,new Class<?>[0]);
        return new Item(object,number("aT","eQ",object),(short)r.get("aW","L",short.class,template),kind,level,
            number("aT","eR",object),(boolean)r.get("aT","cg",boolean.class,object),
            Objects.toString(r.get("aW","C",String.class,template),"Vật phẩm"),eligible);
    }
    List<Boolean> equipmentFlags(){List<Boolean> flags=new ArrayList<>();flags.add(target==null);for(Item item:equipment)flags.add(target!=null&&target.object==item.object);return flags;}
    List<Boolean> materialFlags(){return resources.stream().map(item->contains(materials,item.object)).toList();}
    private static boolean contains(Object[] array,Object item){return array!=null&&Arrays.asList(array).contains(item);}
    private void local(String method)throws Exception {r.invoke("bP",method,void.class,screen,new Class<?>[0]);}
    void selectEquipment(List<?> flags)throws Exception {
        int index=flags.indexOf(true)-1;
        Item next=index<0?null:equipment.get(index);
        if(next!=null&&!next.eligible)throw new IllegalArgumentException("APP_UPGRADE_MAX_LEVEL");
        if(target!=null&&(next==null||next.object!=target.object))local("gS");
        if(next!=null&&(target==null||next.object!=target.object))reserve(next);
    }
    void selectMaterials(List<?> flags)throws Exception {
        Set<Object> desired=Collections.newSetFromMap(new IdentityHashMap<>());
        for(int i=0;i<flags.size();i++)if(Boolean.TRUE.equals(flags.get(i)))desired.add(resources.get(i).object);
        for(int i=0;i<materials.length;i++)if(materials[i]!=null&&!desired.contains(materials[i])) {
            r.put("bP","fL",int.class,null,i);local("ga");
        }
        for(Item item:resources)if(desired.contains(item.object)&&!contains(materials,item.object))reserve(item);
    }
    private void reserve(Item item)throws Exception {
        if(item.slot<0||item.slot>=bag.length||bag[item.slot]!=item.object)throw new IllegalStateException("APP_INVENTORY_CHANGED");
        r.put("bP","fN",int.class,null,1);r.put("bP","fK",int.class,null,1);
        r.put("bP","fL",int.class,null,item.slot);local("fW");
        r.put("bP","fN",int.class,null,0);r.put("bP","fK",int.class,null,1);r.put("bP","fL",int.class,null,0);local("eX");
        Object selected=r.get("bP","d",r.type("aT"),null);
        if(selected!=item.object&&!contains(materials,item.object))throw new IllegalStateException("APP_UPGRADE_SELECTION_FAILED");
    }
    void mode(List<?> flags)throws Exception {r.put("bP","dp",boolean.class,null,Boolean.TRUE.equals(flags.get(1)));}
    Map<String,Object> quote()throws Exception {
        Map<String,Object> out=new LinkedHashMap<>();
        out.put("yen",yen);out.put("xu",xu);out.put("gold",gold);out.put("careful",careful);
        int stones=0,insurance=0;long power=0;
        boolean valid=target!=null&&target.eligible;
        int[] weights=(int[])r.get("bP","W",int[].class,null);
        if(materials!=null)for(Object object:materials)if(object!=null){
            Item item=item(object);
            if(item.kind==28)insurance++;
            if(item.kind==26){stones++;if(weights==null||item.template<0||item.template>=weights.length)valid=false;else power+=weights[item.template];}
        }
        out.put("stones",stones);out.put("insurance",insurance);
        if(target!=null) {
            out.put("equipment",target.name);out.put("level",target.level);out.put("nextLevel",target.level+1);out.put("bound",target.bound);
            int maxLevel=(int)r.invoke("aT","N",int.class,target.object,new Class<?>[0]);out.put("maxLevel",maxLevel);out.put("atMaxLevel",target.level>=maxLevel);
            String rate=target.kind==1?"Z":target.kind%2==0?"X":"Y";
            String cost=target.kind==1?"ad":target.kind%2==0?"ab":"ac";
            int required=table(rate,target.level),money=table(cost,target.level),cap=table("ae",target.level),goldCost=careful?table("af",target.level):0;
            valid&=required>0&&money>=0&&cap>=0&&goldCost>=0;
            if(valid){
                long raw=power*100/required;int chance=AutoUpgradePlanner.ceiling((int)Math.min(raw,cap),careful);
                out.put("ceiling",AutoUpgradePlanner.ceiling(cap,careful));
                out.put("successPercent",chance);out.put("stoneRatioPercent",raw);out.put("moneyCost",money);out.put("goldCost",goldCost);
                out.put("enoughMoney",(long)yen+xu>=money&&gold>=goldCost);
            }
        }
        out.put("quoteAvailable",valid);return out;
    }
    private int table(String name,int level)throws Exception {
        int[] table=(int[])r.get("bP",name,int[].class,null);
        return table==null||level<0||level>=table.length?-1:table[level];
    }
    void submit()throws Exception {
        Map<String,Object> quote=quote();
        if(target==null)throw new IllegalArgumentException("APP_UPGRADE_EQUIPMENT_REQUIRED");
        if(!target.eligible)throw new IllegalArgumentException("APP_UPGRADE_MAX_LEVEL");
        if(((Number)quote.get("stones")).intValue()==0)throw new IllegalArgumentException("APP_UPGRADE_STONES_REQUIRED");
        if(!Boolean.TRUE.equals(quote.get("quoteAvailable")))throw new IllegalStateException("APP_UPGRADE_TABLE_UNAVAILABLE");
        if(!Boolean.TRUE.equals(quote.get("enoughMoney")))throw new IllegalArgumentException("APP_UPGRADE_FUNDS_REQUIRED");
        // fb() retains both native confirmations: excess stones and locking an unbound item.
        local("fb");
    }
    String revision()throws Exception {
        List<Object> state=new ArrayList<>();state.add(quote());
        if(bag!=null)for(Object object:bag)state.add(object==null?"empty":item(object).identity());
        state.add(target==null?"none":target.identity());
        if(materials!=null)for(Object object:materials)state.add(object==null?"empty":item(object).identity());
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Json.write(state).getBytes(StandardCharsets.UTF_8)));
    }
}
