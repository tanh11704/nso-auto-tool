package nso.farm;

import java.util.*;
import static nso.farm.AutoUpgradePlanner.Stone;

/** Indexed by current enhancement, grades are one-based. */
record WeaponRecipe(int req,int cap,int power,int max,List<Integer> grades) {
    private static final List<WeaponRecipe> STEPS=List.of(
        step(18,80,15,3,3), step(42,75,32,3,3,3),
        step(132,70,93,4,4,3,3), step(627,65,408,5,5,4,4,4),
        step(864,60,519,5,5,5,3), step(1360,55,748,5,5,5,5),
        step(2816,50,1408,6,6,5,5), step(13824,45,6221,7,7,6,6,5),
        step(17792,40,7117,7,7,6,6,6), step(26880,35,9408,7,7,7,6,5),
        step(54016,30,16205,8,8), step(267264,25,66816,9,9,7),
        step(315392,20,63079,9,9), step(489472,15,73421,9,9,7,7),
        step(1032192,10,103220,9,9,8,8,7,6), step(4587520,5,229376,10,9,9,9,8,8));
    private static WeaponRecipe step(int req,int cap,int power,int max,Integer... grades){
        return new WeaponRecipe(req,cap,power,max,List.of(grades));
    }
    static WeaponRecipe match(int lv,int[] weights,int req,int cap){
        if(lv<0||lv>=STEPS.size())return null;
        var recipe=STEPS.get(lv);
        if(recipe.req!=req||recipe.cap!=cap||weights==null||weights.length<recipe.max)return null;
        for(int i=0;i<recipe.max;i++)if(weights[i]!=(1<<(2*i)))return null;
        return recipe;
    }
    List<Stone> pick(List<Stone> available,int slots){
        if(grades.size()>slots)return List.of();
        var chosen=new ArrayList<Stone>();
        for(int grade:grades){
            Stone found=null;
            for(var s:available)if(s.template()==grade-1&&!chosen.contains(s)){found=s;break;}
            if(found==null)return List.of();
            chosen.add(found);
        }
        return chosen;
    }
}
