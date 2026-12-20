package nso.farm;

import java.util.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/** Copies only server game data; every legacy field and call is resolved with its descriptor. */
final class LegacyInventory {
    record Option(int id,int type,String label,int param,boolean active){}
    record Item(Object object,int id,int type,int slot,int level,int gender,int count,int upgrade,boolean bound,boolean timed,boolean details,String signature,String description,List<Option> options){
        Item(Object object,int id,int type,int slot,int level,int gender,int count,int upgrade,boolean bound,boolean timed,boolean details,String signature,String description){
            this(object,id,type,slot,level,gender,count,upgrade,bound,timed,details,signature,description,List.of());
        }
    }
    record Shop(Object array,Item item,int shop,int index,String currency,int price){}
    record World(int school,int gender,int level,int map,int yen,int xu,int gold,List<Item> bag,List<Item> gear,Set<Integer> skills,boolean gearKnown) {
        int count(int id){return bag.stream().filter(i->i.id==id).mapToInt(Item::count).sum();}
        Item bagSlot(int slot){return bag.stream().filter(i->i.slot==slot).findFirst().orElse(null);}
    }
    static final List<String> SHOP_FIELDS=List.of("v","w","x","y","z","A","D","r","s","t","u","h","i","j","k","l","m","n","o","p","q","E","C","B","J");
    final LegacyAccess r;
    LegacyInventory(LegacyAccess r)throws Exception {
        this.r=r;
        for(String name:SHOP_FIELDS)r.field("bP",name,r.type("[LaT;"));
        r.field("aM","b",r.type("[LaT;"));r.field("aM","d",r.type("[LaT;"));r.field("aM","a",r.type("be"));
        r.field("aM","cr",int.class);r.field("be","E",int.class);r.field("aT","eZ",int.class);r.field("aT","eQ",int.class);r.field("aT","eR",int.class);r.field("aT","eT",int.class);
        r.field("aT","eU",int.class);r.field("aT","eV",int.class);r.field("aT","eW",int.class);r.field("aT","ci",boolean.class);r.field("aT","cg",boolean.class);
        r.field("aT","aD",long.class);r.field("aT","aE",long.class);r.field("aT","aF",long.class);r.field("aT","aG",long.class);
        r.field("aT","F",r.type("cu"));r.field("aU","a",r.type("bq"));r.field("aU","E",int.class);r.field("aU","n",byte.class);
        r.field("bq","E",int.class);r.field("bq","a",int.class);r.field("bq","n",String.class);
        r.field("aW","L",short.class);r.field("aW","y",byte.class);r.field("aW","z",byte.class);r.field("aW","A",byte.class);r.field("aW","D",String.class);
        r.method("bK","o",void.class,int.class,int.class);r.method("bP","ha",void.class);r.method("bZ","hY",void.class);
        r.field("bP","$np_vy7xTf",int[].class);
    }
    private Class<?> type(String name)throws Exception{return r.type(name);}
    private int n(String owner,String field,Object value)throws Exception{return ((Number)r.get(owner,field,int.class,value)).intValue();}
    World world()throws Exception {
        Object self=r.invoke("aM","f",type("aM"),null,new Class<?>[0]);if(self==null)throw new IllegalStateException("NOT_IN_GAME");
        Object school=r.get("aM","a",type("be"),self);Set<Integer> skills=new TreeSet<>();
        for(Object skill:r.list(r.get("aM","y",type("cu"),self)))skills.add((int)(byte)r.get("bt","B",byte.class,r.get("bj","a",type("bt"),skill)));
        return new World(school==null?0:n("be","E",school),n("aM","cr",self),n("aM","cw",self),((Number)r.get("cF","W",short.class,null)).intValue(),n("aM","de",self),n("aM","dc",self),n("aM","df",self),items((Object[])r.get("aM","b",type("[LaT;"),self)),items((Object[])r.get("aM","d",type("[LaT;"),self)),skills,r.get("aM","d",type("[LaT;"),self)!=null);
    }
    int bagFree()throws Exception {Object self=r.invoke("aM","f",type("aM"),null,new Class<?>[0]);Object[] bag=(Object[])r.get("aM","b",type("[LaT;"),self);return bag==null?0:(int)Arrays.stream(bag).filter(Objects::isNull).count();}
    List<Item> items(Object[] array)throws Exception {List<Item> result=new ArrayList<>();if(array!=null)for(Object obj:array)if(obj!=null)result.add(item(obj));return result;}
    Item item(Object obj)throws Exception {
        Object template=r.get("aT","a",type("aW"),obj);int id=(short)r.get("aW","L",short.class,template),kind=(byte)r.get("aW","y",byte.class,template),level=(byte)r.get("aW","A",byte.class,template),gender=(byte)r.get("aW","z",byte.class,template);
        String description=Objects.toString(r.get("aW","D",String.class,template),"");
        String identity=id+":"+kind+":"+level+":"+gender+":"+description;
        String signature=HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(identity.getBytes(StandardCharsets.UTF_8)));
        boolean timed=(long)r.get("aT","aD",long.class,obj)>0||(long)r.get("aT","aE",long.class,obj)>0||(long)r.get("aT","aF",long.class,obj)>0||(long)r.get("aT","aG",long.class,obj)>0;
        int upgrade=n("aT","eT",obj),where=n("aT","eZ",obj);
        List<Option> opts=readOptions(r.get("aT","F",type("cu"),obj),upgrade,where);
        return new Item(obj,id,kind,n("aT","eQ",obj),level,gender,Math.max(1,n("aT","eR",obj)),upgrade,(boolean)r.get("aT","cg",boolean.class,obj),timed,(boolean)r.get("aT","ci",boolean.class,obj),signature,description,opts);
    }
    private List<Option> readOptions(Object raw,int upgrade,int where)throws Exception {
        if(raw==null)return List.of();
        List<Option> out=new ArrayList<>();
        for(Object opt:r.list(raw)){
            if(opt==null)continue;
            Object tmpl=r.get("aU","a",type("bq"),opt);
            if(tmpl==null)continue;
            int optId=n("bq","E",tmpl),optType=n("bq","a",tmpl),param=n("aU","E",opt);
            byte activeFlag=(byte)r.get("aU","n",byte.class,opt);
            String label=Objects.toString(r.get("bq","n",String.class,tmpl),"");
            boolean active=optType==0||optType==1||optType==8
                ||(optType==2&&activeFlag==1)
                ||(optType==3&&upgrade>=4)||(optType==4&&upgrade>=8)
                ||(optType==5&&upgrade>=12)||(optType==6&&upgrade>=14)
                ||(optType==7&&upgrade>=16);
            out.add(new Option(optId,optType,label,param,active));
        }
        return List.copyOf(out);
    }
    List<Shop> shops()throws Exception {
        List<Shop> rows=new ArrayList<>();Set<Object> seen=Collections.newSetFromMap(new IdentityHashMap<>());
        for(String name:SHOP_FIELDS) {
            Object[] array=(Object[])r.get("bP",name,type("[LaT;"),null);if(array==null||!seen.add(array))continue;
            for(Object obj:array)if(obj!=null){Item item=item(obj);int shop=n("aT","eZ",obj),index=n("aT","eQ",obj);if(shop<2||shop>38||shop==3||shop==4||shop==5||index<0||index>255)continue;
                int xu=n("aT","eU",obj),yen=n("aT","eV",obj),gold=n("aT","eW",obj);
                String money=xu>0?"XU":yen>0?"YEN":gold>0?"GOLD":"UNKNOWN";int price=xu>0?xu:yen>0?yen:gold>0?gold:0;
                rows.add(new Shop(array,item,shop,index,money,price));
            }
        }
        return rows;
    }
    // The initial bag packet omits eS. Request details by container and slot, never by template ID.
    private record Lookup(Object object,int attempts,long retryAt){}
    private final Map<Integer,Lookup> lookups=new HashMap<>();
    private long nextLookup;
    int element(Item i)throws Exception{return n("aT","eS",i.object());}
    static boolean equipment(Item i){return i.type()>=0&&i.type()<=9;}
    void refreshElements(boolean includeGear,long now)throws Exception{
        if(now<nextLookup||!idle())return;
        nextLookup=now+1000;
        Object ch=r.invoke("aM","f",type("aM"),null,new Class<?>[0]);
        if(ch==null||n("aM","cz",ch)<=0)return;
        for(String container:includeGear?List.of("b","d"):List.of("b")){
            int where=container.equals("b")?3:5;
            Object[] slots=(Object[])r.get("aM",container,type("[LaT;"),ch);
            if(slots==null)continue;
            for(int slot=0;slot<slots.length&&slot<128;slot++){
                Object obj=slots[slot];int key=where*128+slot;
                if(obj==null||(boolean)r.get("aT","ci",boolean.class,obj)){lookups.remove(key);continue;}
                Lookup old=lookups.get(key);
                if(old!=null&&old.object()!=obj)old=null;
                if(old!=null&&(old.attempts()>=3||now<old.retryAt()))continue;
                Object template=r.get("aT","a",type("aW"),obj);
                if(template==null)continue;
                int kind=(byte)r.get("aW","y",byte.class,template);
                if(kind<0||kind>9||n("aT","eZ",obj)!=where||n("aT","eQ",obj)!=slot)continue;
                Item i=item(obj);
                if(reserved(i)||slots[slot]!=obj||i.details())continue;
                lookups.put(key,new Lookup(obj,old==null?1:old.attempts()+1,now+15000));
                details(i);return;
            }
        }
    }
    void refreshPrice(Item item)throws Exception {
        if(item.type()!=18)throw new IllegalArgumentException("FOOD_REQUIRED");
        r.put("aT","ci",boolean.class,item.object(),false);
        details(item);
    }
    void details(Item item)throws Exception {r.invoke("bK","o",void.class,r.invoke("bK","a",type("bK"),null,new Class<?>[0]),new Class<?>[]{int.class,int.class},n("aT","eZ",item.object),item.slot);}
    boolean village(int map)throws Exception{return Boolean.TRUE.equals(r.invoke("cF","n",boolean.class,null,new Class<?>[]{int.class},map))||Boolean.TRUE.equals(r.invoke("cF","p",boolean.class,null,new Class<?>[]{int.class},map));}
    boolean reserved(Item item)throws Exception {
        for(String name:List.of("d","e","f"))if(r.get("bP",name,type("aT"),null)==item.object)return true;
        for(String name:List.of("F","G","H","I","K")){Object[] array=(Object[])r.get("bP",name,type("[LaT;"),null);if(array!=null&&Arrays.asList(array).contains(item.object))return true;}
        return false;
    }
    boolean idle()throws Exception{return r.get("a","a",type("ca"),null)==null&&!Boolean.TRUE.equals(r.get("a","e",boolean.class,null));}
    /** Use the same gender/level/lock-confirmation path as the native bag's Sử dụng action. */
    boolean use(Item item,boolean allowBinding)throws Exception {
        if(!idle()||reserved(item))return false;
        World before=world();if(before.bagSlot(item.slot)==null||before.bagSlot(item.slot).object!=item.object)throw new IllegalStateException("APP_INVENTORY_CHANGED");
        int old=(int)r.get("bP","fL",int.class,null);
        try {
            r.put("bP","fL",int.class,null,item.slot);r.invoke("bP","ha",void.class,null,new Class<?>[0]);
            Object popup=r.get("a","a",type("ca"),null);
            if(popup==null)return true;
            // Only the exact lock-confirmation command created by ha(), never an arbitrary Yes dialog.
            int code=((int[])r.get("bP","$np_vy7xTf",int[].class,null))[763];
            if(allowBinding)for(String name:List.of("aw","b","a")){Object cmd=r.get("ca",name,type("bZ"),popup);if(cmd!=null&&(int)r.get("bZ","ca",int.class,cmd)==code){r.invoke("bZ","hY",void.class,cmd,new Class<?>[0]);return true;}}
            // This overlay was created by this call while idle; dismiss it through the native close handler.
            r.invoke("a","k",void.class,null,new Class<?>[0]);
            return false;
        }finally{r.put("bP","fL",int.class,null,old);}
    }
    void buy(Shop shop,int count)throws Exception {r.invoke("bK","b",void.class,r.invoke("bK","a",type("bK"),null,new Class<?>[0]),new Class<?>[]{int.class,int.class,int.class},shop.shop,shop.index,count);}
    boolean npc(int id,int menu,int option)throws Exception {
        if(r.invoke("bP","b",type("cD"),null,new Class<?>[]{int.class},id)==null)return false;
        r.invoke("bP","e",void.class,null,new Class<?>[]{int.class,int.class,int.class},id,menu,option);return true;
    }
}
