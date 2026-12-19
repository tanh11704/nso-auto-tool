package nso.farm;

import java.util.*;

/** Pure, deterministic planner for automatic equipment upgrading using the game's own rate/cost tables. */
final class AutoUpgradePlanner {
    record Gear(int slot,int template,int kind,int level,int maxLevel,boolean bound,String name){}
    record Stone(int slot,int template,int stoneLevel,int weight){}
    record Insurance(int slot,int template){}
    record Tables(int[] weights,int[] reqArmor,int[] reqAccessory,int[] reqWeapon,int[] costArmor,int[] costAccessory,int[] costWeapon,int[] cap,int[] carefulGold){
        int weight(int template){return weights!=null&&template>=0&&template<weights.length?weights[template]:-1;}
        int req(int kind,int level){return at(kind==1?reqWeapon:kind%2==0?reqArmor:reqAccessory,level);}
        int cost(int kind,int level){return at(kind==1?costWeapon:kind%2==0?costArmor:costAccessory,level);}
        int capAt(int level){return at(cap,level);}
        int goldAt(int level){return at(carefulGold,level);}
        private static int at(int[] arr,int idx){return arr!=null&&idx>=0&&idx<arr.length?arr[idx]:-1;}
    }
    record Plan(Gear gear,List<Stone> stones,Insurance insurance,boolean careful,int successPercent,int rawPercent,int moneyCost,int goldCost,String stopReason){
        boolean ready(){return stopReason.isEmpty();}
    }

    private AutoUpgradePlanner(){}
    static int ceiling(int base,boolean careful){return careful?base*3/2:base;}

    static Plan stop(String reason){return new Plan(null,List.of(),null,false,0,0,0,0,reason);}

    static Plan plan(List<Gear> bagGear,List<Stone> stones,List<Insurance> insurances,Tables tables,int maxMaterialSlots,int yen,int xu,int gold,Map<String,Object> forgeCfg){
        int targetLevel=Data.integer(forgeCfg,"targetLevel",1,16);

        int maxStoneLevel=Data.integer(forgeCfg,"maxStoneLevel",1,12);
        boolean yenOnly=Data.bool(forgeCfg,"yenOnly");
        if(yenOnly&&Data.bool(forgeCfg,"useCareful"))return stop("FORGE_YEN_ONLY");
        boolean useCareful=Data.bool(forgeCfg,"useCareful");
        boolean useInsurance=Data.bool(forgeCfg,"useInsurance");
        int insuranceFrom=Data.integer(forgeCfg,"insuranceFromLevel",1,16);
        boolean allowLockUnbound=Data.bool(forgeCfg,"allowLockUnbound");
        boolean allowExcess=Data.bool(forgeCfg,"allowExcessStones");
        long reserveYen=Data.integer(forgeCfg,"reserveYen",0,Integer.MAX_VALUE);
        long reserveGold=Data.integer(forgeCfg,"reserveGold",0,Integer.MAX_VALUE);
        Set<Integer> allowedKinds=new LinkedHashSet<>();
        for(Object k:(List<?>)forgeCfg.get("itemKinds"))allowedKinds.add(((Number)k).intValue());

        List<Gear> candidates=new ArrayList<>();
        for(Gear g:bagGear){
            if(allowedKinds.contains(g.kind())&&g.level()<targetLevel&&g.level()<g.maxLevel())candidates.add(g);
        }
        if(candidates.isEmpty())return stop("FORGE_DONE");
        candidates.sort(Comparator.comparingInt(Gear::level).thenComparingInt(Gear::slot));

        String firstFailure="";
        for(Gear g:candidates){
            if(!g.bound()&&!allowLockUnbound){
                if(firstFailure.isEmpty())firstFailure="FORGE_LOCK_CONFIRM_REQUIRED";
                continue;
            }
            int req=tables.req(g.kind(),g.level());
            int moneyCost=tables.cost(g.kind(),g.level());
            int cap=tables.capAt(g.level());
            int goldCost=useCareful?tables.goldAt(g.level()):0;
            if(req<=0||moneyCost<0||cap<=0||goldCost<0){
                if(firstFailure.isEmpty())firstFailure="FORGE_TABLE_UNAVAILABLE";
                continue;
            }
            long totalMoney=(long)yen+(yenOnly?0:xu);
            if(totalMoney<moneyCost||(long)yen-moneyCost<reserveYen&&totalMoney-moneyCost<reserveYen){
                if(firstFailure.isEmpty())firstFailure="FORGE_FUNDS_REQUIRED";
                continue;
            }
            if(useCareful&&(gold<goldCost||(long)gold-goldCost<reserveGold)){
                if(firstFailure.isEmpty())firstFailure="FORGE_FUNDS_REQUIRED";
                continue;
            }
            int maxChance=ceiling(cap,useCareful);
            Insurance ins=null;
            if(useInsurance&&g.level()>=insuranceFrom){
                if(insurances.isEmpty()){
                    if(firstFailure.isEmpty())firstFailure="FORGE_INSURANCE_REQUIRED";
                    continue;
                }
                ins=insurances.get(0);
            }
            int stoneCap=Math.max(0,maxMaterialSlots-(ins!=null?1:0));
            if(stoneCap<=0){
                if(firstFailure.isEmpty())firstFailure="FORGE_STONES_INSUFFICIENT";
                continue;
            }

            List<Stone> eligible=new ArrayList<>();
            for(Stone s:stones){
                int w=tables.weight(s.template());
                if(s.stoneLevel()<=maxStoneLevel&&w>0)eligible.add(new Stone(s.slot(),s.template(),s.stoneLevel(),w));
            }
            var recipe=g.kind()==1&&!useCareful&&Boolean.TRUE.equals(forgeCfg.get("preferWeaponRecipe"))
                ?WeaponRecipe.match(g.level(),tables.weights(),req,cap):null;
            List<Stone> chosen=recipe==null?List.of():recipe.pick(eligible,stoneCap);
            if(chosen.isEmpty())chosen=selectStones(eligible,stoneCap,((long)cap*req+99)/100);
            if(chosen.isEmpty()){
                if(firstFailure.isEmpty())firstFailure="FORGE_STONES_INSUFFICIENT";
                continue;
            }
            long power=0;for(Stone s:chosen)power+=s.weight();
            int raw=(int)(power*100L/req);
            int chance=ceiling(Math.min(raw,cap),useCareful);
            if(chance<maxChance){
                if(firstFailure.isEmpty())firstFailure="FORGE_STONES_INSUFFICIENT";
                continue;
            }
            if(raw>250&&!allowExcess){
                if(firstFailure.isEmpty())firstFailure="FORGE_EXCESS_STONES";
                continue;
            }
            return new Plan(g,List.copyOf(chosen),ins,useCareful,chance,raw,moneyCost,goldCost,"");
        }
        return stop(firstFailure.isEmpty()?"FORGE_DONE":firstFailure);
    }

    /** Picks up to {@code cap} stones reaching {@code neededPower} while minimizing wasted stone power. */
    private static List<Stone> selectStones(List<Stone> eligible,int cap,long neededPower){
        if(eligible.isEmpty()||cap<=0||neededPower<=0)return List.of();
        // Compare every one-stone finish against filling the gap with smaller stones.
        // In the native base-four grades this avoids consuming a large stone unnecessarily.
        List<Stone> sorted=new ArrayList<>(eligible);
        sorted.sort(Comparator.comparingInt(Stone::weight).reversed().thenComparingInt(Stone::slot));
        List<Stone> prefix=new ArrayList<>(),best=List.of();
        long sum=0,bestSum=Long.MAX_VALUE;
        for(Stone stone:sorted){
            if(prefix.size()==cap)break;
            long next=sum+stone.weight();
            if(next>=neededPower){
                if(next<bestSum||next==bestSum&&prefix.size()+1<best.size()){
                    best=new ArrayList<>(prefix);best.add(stone);bestSum=next;
                }
                if(next==neededPower)break;
            }else{
                prefix.add(stone);sum=next;
            }
        }
        return best;
    }
}
