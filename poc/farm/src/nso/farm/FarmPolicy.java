package nso.farm;

import java.util.*;

/** Client group selection plus a last check for special pickups that bypass B.b(aW). */
final class FarmPolicy {
    static Set<Integer> ids(Map<String,Object> config,String key){
        var out=new LinkedHashSet<Integer>();
        for(Object v:(List<?>)config.get(key)){
            String id=String.valueOf(v);
            if(!id.matches("[0-9]{1,5}")||Integer.parseInt(id)>32767)
                throw new IllegalArgumentException("ID vật phẩm phải từ 0 đến 32767");
            out.add(Integer.parseInt(id));
        }
        return out;
    }
    static Set<Integer> selected(Map<String,Object> cfg){
        return switch(Data.str(cfg,"action")){
            case "SELL" -> ids(cfg,"sellIds");
            case "STORE" -> ids(cfg,"storeIds");
            case "DROP" -> ids(cfg,"dropIds");
            default -> Set.of();
        };
    }
    // Client bP renders bM.aB[aT.eS] for equipment. Zero means no known element.
    static boolean sellOther(int type,int count,int element,Object keep){
        if(type<0||type>9||count!=1||element<1||element>3)return false;
        return switch(String.valueOf(keep)){
            case "FIRE" -> element!=1;
            case "WATER" -> element!=2;
            case "WIND" -> element!=3;
            default -> false;
        };
    }
    static final Map<String,String> GROUPS=Map.of("yen","bR","equipment","bT","potions","bP","quest","bU","svc","bV","stones","bQ");
    private final LegacyAccess r;
    private short[] saved,active;
    FarmPolicy(LegacyAccess r){this.r=r;}
    void filter(Set<Integer> ids)throws Exception{
        short[] current=(short[])r.get("B","c",short[].class,null);
        if(current!=active)saved=current;
        short[] next=new short[Math.max(saved==null?0:saved.length,ids.size())];
        Arrays.fill(next,(short)-1);
        int i=0;
        for(int id:ids)next[i++]=(short)id;
        if(!ids.isEmpty())for(String flag:GROUPS.values())r.put("aM",flag,boolean.class,null,false);
        r.put("B","c",short[].class,null,next);active=next;
        ObservedHooks.pickupFilter=drop->allowed(drop,ids);
    }
    private boolean allowed(int drop,Set<Integer> ids){
        try{
            if(!r.type("w").isInstance(r.get("B","c",r.type("c"),null)))return true;
            for(Object row:r.list(r.get("bP","S",r.type("cu"),null))){
                if((int)r.get("cA","hW",int.class,row)!=drop)continue;
                Object template=r.get("cA","a",r.type("aW"),row);
                if(ids.isEmpty())return (boolean)r.invoke("B","b",boolean.class,null,new Class<?>[]{r.type("aW")},template);
                return ids.contains((int)(short)r.get("aW","L",short.class,template));
            }
        }catch(Exception unavailable){return false;}
        return false;
    }
    void restore()throws Exception{
        if(active==null)return;
        ObservedHooks.pickupFilter=null;
        if(r.get("B","c",short[].class,null)==active)r.put("B","c",short[].class,null,saved);
        active=saved=null;
    }
}
