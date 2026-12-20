package nso.farm;

import java.text.Normalizer;
import java.util.*;

/** Pure stat evaluator for F2P equipment comparison (prioritizes MP, HP, class-matching attack and defense). */
final class EquipmentScore {
    record Summary(int hp,int mp,int hpRegen,int mpRegen,int atk,int def,int critAcc,double score){}
    private EquipmentScore(){}

    static boolean isMagicalSchool(int school){return school==2||school==4||school==6;}
    static boolean isPhysicalSchool(int school){return school==1||school==3||school==5;}

    static String normalize(String raw){
        if(raw==null||raw.isEmpty())return "";
        return Normalizer.normalize(raw,Normalizer.Form.NFD).replaceAll("\\p{M}+","").toLowerCase(Locale.ROOT).replace('đ','d');
    }

    static Summary evaluate(LegacyInventory.Item item,int school,Map<String,Object> equipCfg){
        int hp=0,mp=0,hpRegen=0,mpRegen=0,atk=0,def=0,critAcc=0,resist=0,dodge=0,reduction=0;
        for(LegacyInventory.Option opt:item.options()){
            if(!opt.active()||opt.param()<=0)continue;
            int p=opt.param();
            String norm=normalize(opt.label());
            if(norm.contains("giam tru sat thuong")||norm.contains("giam sat thuong nhan"))reduction+=p;
            else if(norm.contains("ne tranh")||norm.contains("ne don"))dodge+=p;
            else if(norm.contains("khang")&&!norm.contains("giam khang")&&!norm.contains("xuyen khang"))resist+=p;
            else if(norm.contains("hoi phuc mp")||(norm.contains("mp")&&norm.contains("5s")))mpRegen+=p;
            else if(norm.contains("mp")&&!norm.contains("tieu hao")&&!norm.contains("gia"))mp+=p;
            else if(norm.contains("hoi phuc hp")||(norm.contains("hp")&&norm.contains("5s")))hpRegen+=p;
            else if(norm.contains("hp")&&!norm.contains("gia"))hp+=p;
            else if(norm.contains("tan cong")){
                if(norm.contains("ngoai")){if(!isMagicalSchool(school))atk+=p;}
                else if(norm.contains("noi")){if(!isPhysicalSchool(school))atk+=p;}
                else atk+=p;
            }else if(norm.contains("phong thu")||norm.contains("giap"))def+=p;
            else if(norm.contains("chi mang")||norm.contains("chinh xac"))critAcc+=p;
        }
        int mpW=weight(equipCfg,"mpWeight",3),hpW=weight(equipCfg,"hpWeight",2),atkW=weight(equipCfg,"atkWeight",2),defW=weight(equipCfg,"defWeight",1);
        double score=mp*(double)mpW+mpRegen*(mpW*2.0)+hp*(double)hpW+hpRegen*(hpW*2.0)+atk*(double)atkW+def*(double)defW+critAcc*(atkW*0.6)+item.upgrade()*20.0+item.level()*1.0;
        score+=resist*(double)weight(equipCfg,"resistWeight",defW)+dodge*(double)weight(equipCfg,"dodgeWeight",1)+reduction*(double)weight(equipCfg,"reductionWeight",1);
        return new Summary(hp,mp,hpRegen,mpRegen,atk,def,critAcc,score);
    }

    private static int weight(Map<String,Object> cfg,String key,int fallback){
        Object v=cfg.get(key);
        return v instanceof Number n?Math.max(0,Math.min(20,n.intValue())):fallback;
    }

    static boolean shouldReplace(LegacyInventory.Item candidate,LegacyInventory.Item worn,int school,Map<String,Object> equipCfg){
        String rule=Objects.toString(equipCfg.getOrDefault("rule","LEVEL_HIGHER"),"LEVEL_HIGHER");
        boolean allowUpgradeLoss=Boolean.TRUE.equals(equipCfg.get("allowUpgradeLoss"));
        if("LEVEL_HIGHER".equals(rule)){
            return worn==null||(candidate.level()>worn.level()&&(allowUpgradeLoss||candidate.upgrade()>=worn.upgrade()));
        }
        if(worn==null)return true;
        if(!allowUpgradeLoss&&candidate.upgrade()<worn.upgrade())return false;
        Summary wornSum=evaluate(worn,school,equipCfg),candSum=evaluate(candidate,school,equipCfg);
        boolean keepHpMp=!equipCfg.containsKey("keepHpMp")||Boolean.TRUE.equals(equipCfg.get("keepHpMp"));
        if(keepHpMp){
            boolean wornHp=wornSum.hp()>0||wornSum.hpRegen()>0,candHp=candSum.hp()>0||candSum.hpRegen()>0;
            boolean wornMp=wornSum.mp()>0||wornSum.mpRegen()>0,candMp=candSum.mp()>0||candSum.mpRegen()>0;
            if((wornHp&&!candHp)||(wornMp&&!candMp))return false;
        }
        int minGain=equipCfg.get("minScoreGain") instanceof Number n?Math.max(0,Math.min(10000,n.intValue())):1;
        return candSum.score()>=wornSum.score()+minGain;
    }

    static int compareCandidates(LegacyInventory.Item a,LegacyInventory.Item b,int school,Map<String,Object> equipCfg){
        String rule=Objects.toString(equipCfg.getOrDefault("rule","LEVEL_HIGHER"),"LEVEL_HIGHER");
        if("SUSTAIN_MP_HP".equals(rule)){
            int cmp=Double.compare(evaluate(a,school,equipCfg).score(),evaluate(b,school,equipCfg).score());
            if(cmp!=0)return cmp;
        }
        return Integer.compare(a.level(),b.level());
    }
}
