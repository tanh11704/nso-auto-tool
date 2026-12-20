package nso.farm;
import java.util.*;
public final class Profiles {
    private Profiles() {
    }
    public static void id(String id) {
        if(!id.matches("[0-9]{2,3}")) throw new IllegalArgumentException("INVALID_SLOT");
    }
    public static Map<String,Object> defaults(String id) {
        id(id);
        return Data.object("""
        {"schemaVersion":1,"slot":"%s","owner":"","role":"GRINDER",
        "account":{"accountRef":"","server":"Bokken","username":"","characterName":"","passwordRef":"keychain:nso/slot-%s"},
        "game":{"mod":""},
        "network":{"group":"shared","failover":"NONE"},
        "limits":{"maxHoursPerDay":0,"jitterMinutes":0,"restWindows":[]},
        "support":{"autoHp":{"enabled":true,"belowPercent":50},"autoMp":{"enabled":true,"belowPercent":20},"autoFood":{"enabled":false,"foodLevel":50},"useSupportSkill":false,"autoReconnect":true,"onBagFull":"NOTIFY","bagFullBelow":1,"reviveWaitSeconds":60,"deathLimitPerHour":0,"onDeathLimit":"NOTIFY","changeMapWhenNoBoss":false,"remap":false,"suicideWhenOutOfMp":false,"autoBuyFood":false,"onPotionLow":"NOTIFY","potion":{"monitor":false,"lowBelow":0},"foodPurchase":{"enabled":false,"item":-1,"maxUnitPrice":0,"reserveYen":0},"antiPkAtMapEntry":false},
        "combat":{"onPk":"NONE","skillBar":[],"autoLearn":false,"books":[],"autoSkillOrder":"LEVEL","normal":true,"elite":true,"leader":true,"huntTatl":false,"followParty":false,"dodgePk":false,"usePill":false,"useClone":false,"autoHsl":false,"attackRange":0},
        "loot":{"range":150,"filter":[],"yen":true,"equipment":true,"potions":true,"quest":false,"svc":false,"stones":false,"mergeStones":false,"mergeTo":4,"mergeMinYen":0,"stoneLevel":1,"equipmentLevel":1,"potionLevel":1},
        "inventory":{"action":"NONE","keepElement":"WATER","keep":[],"sellIds":[],"dropIds":[],"storeIds":[],"whenFreeBelow":3,"village":22},
        "party":{"autoParty":false,"role":"REQUEST","leaderName":"","leaderSlot":"","members":[]},
        "buff":{"skillOrder":"ROUND_ROBIN","perTarget":{},"selfBuff":false,"selfSkills":"ALL_BUFF","grindWhenIdle":false,"idleGrindRange":150,"followMaxSearchesPerHour":20,"buff":true,"revive":true,"reviveSelf":false,"reviveSelfWaitSeconds":30,"target":"BY_NAME","targetName":"","skills":"ALL_BUFF","farBuff":false,"farRevive":false,"mpReserve":30,"targetSlot":"","targetSlots":[],"retreatHp":0,"returnAfterBuff":false,"anchorMode":"ZONE_POLE","followTarget":false,"followZoneCount":30,"followMap":-1},
        "progression":{"enabled":false,"bands":[],"checkEverySeconds":60},
        "newCharacter":{"enabled":false,"untilLevel":20,"school":0},
        "equip":{"autoEquip":false,"rule":"LEVEL_HIGHER","allowUpgradeLoss":false,"keepHpMp":true,"mpWeight":3,"hpWeight":2,"atkWeight":2,"defWeight":1,"resistWeight":1,"dodgeWeight":1,"reductionWeight":1,"minScoreGain":1},
        "forge":{"yenOnly":true,"targetItem":-1,"targetSlot":-1,"fromEquipment":false,"enabled":false,"runAtVillage":false,"targetLevel":4,"maxStoneLevel":6,"useCareful":false,"useInsurance":false,"insuranceFromLevel":8,"allowLockUnbound":false,"allowExcessStones":false,"reserveYen":50000,"reserveGold":0,"maxAttempts":10,"stopOnFailStreak":3,"itemKinds":[1]},
        "points":{"autoPotential":false,"autoSkill":false,"potentialPlan":{"str":0,"agi":0,"vit":0,"chakra":0}},
        "daily":{"schedule":false,"time":"","returnMap":-1},
        "taThu":{"schedule":false,"time":"","returnMap":-1,"maxZoneTries":5,"waitMinutes":3},
        "reputation":{"schedule":false,"time":"","returnMap":-1,"schoolMap":1,"skipNormal":false,"skipFarm":false,"skipCollect":false,"skipElite":false,"skipLeader":false,"skipRare":false,"skipBoss":true,"skipPk":true,"skipBuy":false,"skipExpensive":true,"buyItems":false,"noBuyFromLevel":50,"maxSpendYen":0,"maxSkips":5},
        "cave":{"schedule":false,"time":"","returnMap":-1,"useToken":false,"minWeaponLevel":0},
        "schedule":{"items":[],"legacy":true,"generated":[]},
        "display":{"screen":"176x220","hideHud":false}}
        """.formatted(id,id));
    }
    /** Emulator screen sizes offered for the worker (portrait first, then landscape); 176x220 is the original device. */
    public static final List<String> SCREENS=List.of("176x220","240x320","360x640","480x640","480x800","640x360","800x480","1280x720");
    private static void choice(Map<String,Object> m,String key,String... values) {
        if(!Arrays.asList(values).contains(Data.str(m,key))) throw new IllegalArgumentException("INVALID_OPTION: "+key);
    }
    public static Map<String,Object> validate(String id,Map<String,Object> input,Map<String,Map<String,Object>> profiles,Map<String,Map<String,Object>> proxies,Set<String> servers) {
        id(id);
        Map<String,Object> p=Data.copy(input);
        p.putIfAbsent("owner","");
        Data.section(p,"account").putIfAbsent("accountRef","");
        Data.section(p,"account").putIfAbsent("characterName","");
        if(!p.containsKey("game"))p.put("game",new LinkedHashMap<>(Map.of("mod","")));
        Data.section(p,"game").putIfAbsent("mod","");
        var incomingSupport=Data.section(p,"support");
        incomingSupport.putIfAbsent("reviveWaitSeconds",60);
        incomingSupport.remove("autoBuyPotion");incomingSupport.putIfAbsent("onPotionLow","NOTIFY");
        for(String section:List.of("potion","foodPurchase"))incomingSupport.putIfAbsent(section,Data.copy(Data.section(Data.section(defaults(id),"support"),section)));
        var oldPotion = Data.section(incomingSupport,"potion");
        oldPotion.keySet().removeAll(Set.of("buyBelow","buyTo","hpItem","mpItem","maxUnitPrice","reserveYen"));
        var oldFoodPurchase = Data.section(incomingSupport,"foodPurchase");
        oldFoodPurchase.keySet().removeAll(Set.of("buyBelow","buyTo"));
        Data.section(p,"combat").putIfAbsent("books",List.of());Data.section(p,"combat").putIfAbsent("autoSkillOrder","LEVEL");
        Data.section(p,"combat").putIfAbsent("skillBar",List.of());Data.section(p,"combat").putIfAbsent("autoLearn",false);
        Data.section(p,"points").putIfAbsent("potentialPlan",Data.copy(Data.section(Data.section(defaults(id),"points"),"potentialPlan")));
        if(!p.containsKey("progression"))p.put("progression",Data.copy(Data.section(defaults(id),"progression")));
        if(!p.containsKey("newCharacter"))p.put("newCharacter",Data.copy(Data.section(defaults(id),"newCharacter")));
        if(!p.containsKey("equip"))p.put("equip",Data.copy(Data.section(defaults(id),"equip")));
        var equipSection=Data.section(p,"equip");
        equipSection.putIfAbsent("rule","LEVEL_HIGHER");
        equipSection.putIfAbsent("allowUpgradeLoss",false);
        equipSection.putIfAbsent("keepHpMp",true);
        equipSection.putIfAbsent("mpWeight",3);
        equipSection.putIfAbsent("hpWeight",2);
        equipSection.putIfAbsent("atkWeight",2);
        equipSection.putIfAbsent("defWeight",1);
        equipSection.putIfAbsent("resistWeight",equipSection.get("defWeight"));
        equipSection.putIfAbsent("dodgeWeight",1);
        equipSection.putIfAbsent("reductionWeight",1);
        equipSection.putIfAbsent("minScoreGain",1);
        if(!p.containsKey("forge"))p.put("forge",Data.copy(Data.section(defaults(id),"forge")));
        var forgeDefaults=Data.section(defaults(id),"forge");
        var incomingForge=Data.section(p,"forge");
        incomingForge.remove("minSuccessPercent"); // Old profiles used one percentage for all levels.
        // Existing careful-mode profiles already opt into spending gold.
        if(!incomingForge.containsKey("yenOnly")&&Boolean.TRUE.equals(incomingForge.get("useCareful")))incomingForge.put("yenOnly",false);
        for(var entry:forgeDefaults.entrySet())incomingForge.putIfAbsent(entry.getKey(),entry.getValue() instanceof List<?> l?new ArrayList<>(l):entry.getValue());
        incomingSupport.putIfAbsent("deathLimitPerHour",0);incomingSupport.putIfAbsent("onDeathLimit","NOTIFY");
        incomingSupport.putIfAbsent("onBagFull","NOTIFY");incomingSupport.putIfAbsent("bagFullBelow",1);
        var incomingBuff=Data.section(p,"buff");
        var fanDefaults=Data.section(defaults(id),"buff");
        for(String key:List.of("retreatHp","skillOrder","perTarget","selfBuff","selfSkills","grindWhenIdle","idleGrindRange","followMaxSearchesPerHour"))
            incomingBuff.putIfAbsent(key,fanDefaults.get(key));
        if("BUFFER".equals(p.get("role"))&&(Boolean.TRUE.equals(incomingBuff.get("farBuff"))||Boolean.TRUE.equals(incomingBuff.get("farRevive"))))
            incomingBuff.put("returnAfterBuff",true);
        incomingBuff.putIfAbsent("reviveSelf",false);incomingBuff.putIfAbsent("reviveSelfWaitSeconds",30);
        incomingBuff.putIfAbsent("targetSlot","");
        // An explicit list (including []) wins over the obsolete single selector.
        incomingBuff.putIfAbsent("targetSlots",Data.str(incomingBuff,"targetSlot").isEmpty()?List.of():List.of(Data.str(incomingBuff,"targetSlot")));
        incomingBuff.put("targetSlot","");
        Data.section(p,"buff").putIfAbsent("returnAfterBuff",false);
        Data.section(p,"buff").putIfAbsent("anchorMode","ZONE_POLE");
        Data.section(p,"buff").putIfAbsent("followTarget",false);
        Data.section(p,"buff").putIfAbsent("followZoneCount",30);
        Data.section(p,"buff").putIfAbsent("followMap",-1);
        if(!p.containsKey("daily"))p.put("daily",new LinkedHashMap<>(Map.of("schedule",false,"time","","returnMap",-1)));
        if(!p.containsKey("taThu"))p.put("taThu",new LinkedHashMap<>(Map.of("schedule",false,"time","","returnMap",-1)));
        if(!p.containsKey("display"))p.put("display",new LinkedHashMap<>(Map.of("screen","176x220","hideHud",false)));
        rejectSecrets(p);
        // Reject unknown keys/types recursively: a misspelled setting must never be silently ignored.
        var baseline=defaults(id);
        Data.section(baseline,"loot").forEach(Data.section(p,"loot")::putIfAbsent);
        Data.section(p,"combat").putIfAbsent("onPk","NONE");
        p.putIfAbsent("inventory",Data.section(baseline,"inventory"));
        Data.section(p,"inventory").putIfAbsent("keepElement","WATER");
        Data.section(p,"network").putIfAbsent("failover","NONE");
        for(String key:List.of("cave","schedule","taThu","reputation","limits")){
            p.putIfAbsent(key,Data.copy(Data.section(baseline,key)));
            Data.section(baseline,key).forEach(Data.section(p,key)::putIfAbsent);
        }
        shape(p,baseline,"");
        Data.integer(p,"schemaVersion",1,1);
        if(!id.equals(Data.str(p,"slot")))throw new IllegalArgumentException("SLOT_MISMATCH");
        String owner=Data.str(p,"owner");
        if(!owner.isEmpty()&&!owner.matches("[a-z0-9_.-]{3,32}"))throw new IllegalArgumentException("INVALID_OWNER");
        String mod=Data.str(Data.section(p,"game"),"mod");
        if(!mod.isEmpty()&&!mod.matches("[a-f0-9]{64}"))throw new IllegalArgumentException("INVALID_MOD_ID");
        choice(p,"role","GRINDER","BUFFER");
        Map<String,Object> account=Data.section(p,"account");
        String accRef=Data.str(account,"accountRef");
        if(!accRef.isEmpty()&&!accRef.matches("acc-[a-f0-9]{8}"))throw new IllegalArgumentException("INVALID_ACCOUNT_ID");
        if(!servers.contains(Data.str(account,"server")))throw new IllegalArgumentException("UNKNOWN_SERVER");
        String expectedPwRef=accRef.isEmpty()?"keychain:nso/slot-"+id:"keychain:nso/account-"+accRef;
        if(!Data.str(account,"passwordRef").equals(expectedPwRef))throw new IllegalArgumentException("INVALID_PASSWORD_REF");
        if(Data.str(account,"username").isBlank())throw new IllegalArgumentException("USERNAME_REQUIRED");
        Map<String,Object> support=Data.section(p,"support");
        Data.integer(support,"reviveWaitSeconds",10,600);
        Data.integer(support,"deathLimitPerHour",0,60);choice(support,"onDeathLimit","NOTIFY","STOP_GRIND","LOWER_MAP");
        Progression.validate(p);
        var newCharacter=Data.section(p,"newCharacter");Data.integer(newCharacter,"untilLevel",2,20);Data.integer(newCharacter,"school",0,6);
        if(Data.bool(newCharacter,"enabled")&&(!"GRINDER".equals(p.get("role"))||!Data.bool(Data.section(p,"progression"),"enabled")))throw new IllegalArgumentException("NEW_CHARACTER_REQUIRES_PROGRESSION");
        var equipCfg=Data.section(p,"equip");
        choice(equipCfg,"rule","LEVEL_HIGHER","SUSTAIN_MP_HP");
        for(String k:List.of("mpWeight","hpWeight","atkWeight","defWeight","resistWeight","dodgeWeight","reductionWeight"))Data.integer(equipCfg,k,0,20);
        Data.integer(equipCfg,"minScoreGain",0,10000);
        var forgeCfg=Data.section(p,"forge");
        int targetId=Data.integer(forgeCfg,"targetItem",-1,32767);
        int slot=Data.integer(forgeCfg,"targetSlot",-1,255);
        if((targetId<0)!=(slot<0)||Data.bool(forgeCfg,"fromEquipment")&&(slot<0||slot>9))
            throw new IllegalArgumentException("FORGE_EXACT_TARGET_REQUIRED");
        if(Data.bool(forgeCfg,"yenOnly")&&Data.bool(forgeCfg,"useCareful"))
            throw new IllegalArgumentException("FORGE_YEN_ONLY");
        Data.integer(forgeCfg,"targetLevel",1,16);

        Data.integer(forgeCfg,"maxStoneLevel",1,12);
        Data.integer(forgeCfg,"insuranceFromLevel",1,16);
        Data.integer(forgeCfg,"reserveYen",0,Integer.MAX_VALUE);
        Data.integer(forgeCfg,"reserveGold",0,Integer.MAX_VALUE);
        Data.integer(forgeCfg,"maxAttempts",1,50);
        Data.integer(forgeCfg,"stopOnFailStreak",0,20);
        if(!(forgeCfg.get("itemKinds") instanceof List<?> kinds)||kinds.size()>10)throw new IllegalArgumentException("FORGE_ITEM_KINDS_INVALID");
        Set<Integer> seenKinds=new HashSet<>();
        for(Object raw:kinds){
            if(!(raw instanceof Integer||raw instanceof Long)||((Number)raw).longValue()<0||((Number)raw).longValue()>9||!seenKinds.add(((Number)raw).intValue()))throw new IllegalArgumentException("FORGE_ITEM_KINDS_INVALID");
        }
        if(Data.bool(forgeCfg,"enabled")&&seenKinds.isEmpty())throw new IllegalArgumentException("FORGE_ITEM_KINDS_REQUIRED");
        if(Data.bool(forgeCfg,"runAtVillage")&&!"GRINDER".equals(p.get("role")))throw new IllegalArgumentException("FORGE_GRINDER_ONLY");
        choice(support,"onPotionLow","NOTIFY","STOP_GRIND");
        if(!"GRINDER".equals(p.get("role"))&&(Data.bool(Data.section(support,"foodPurchase"),"enabled")||Data.bool(Data.section(p,"combat"),"autoLearn")||Data.bool(Data.section(p,"equip"),"autoEquip")||"STOP_GRIND".equals(support.get("onPotionLow"))))throw new IllegalArgumentException("PROGRESSION_GRINDER_ONLY");
        Data.integer(Data.section(support,"potion"),"lowBelow",0,100);
        var foodPurchase=Data.section(support,"foodPurchase");
        Data.integer(foodPurchase,"item",-1,32767);
        Data.integer(foodPurchase,"maxUnitPrice",0,Integer.MAX_VALUE);
        Data.integer(foodPurchase,"reserveYen",0,Integer.MAX_VALUE);
        choice(Data.section(p,"combat"),"autoSkillOrder","LEVEL","AREA");
        var books=(List<?>)Data.section(p,"combat").get("books");if(books.size()>100)throw new IllegalArgumentException("INVALID_BOOK_RULE");Set<Integer> bookIds=new HashSet<>();
        for(Object raw:books){var book=Data.map(raw);if(!book.keySet().equals(Set.of("item","minLevel","school","gender")))throw new IllegalArgumentException("INVALID_BOOK_RULE");int item=Data.integer(book,"item",0,32767);Data.integer(book,"minLevel",1,150);Data.integer(book,"school",0,6);Data.integer(book,"gender",0,2);if(!bookIds.add(item))throw new IllegalArgumentException("INVALID_BOOK_RULE");}
        choice(support,"onBagFull","NOTIFY","STOP_GRIND","CONTINUE","CLEAN");Data.integer(support,"bagFullBelow",0,10);
        for(String k:List.of("autoHp","autoMp"))Data.integer(Data.section(support,k),"belowPercent",1,100);
        Data.integer(Data.section(support,"autoFood"),"foodLevel",1,130);
        Data.integer(Data.section(p,"combat"),"attackRange",0,2000);
        var plan=Data.section(Data.section(p,"points"),"potentialPlan");int total=0;
        for(String key:List.of("str","agi","vit","chakra"))total+=Data.integer(plan,key,0,100);
        if(Data.bool(Data.section(p,"points"),"autoPotential")&&total==0)throw new IllegalArgumentException("POTENTIAL_PLAN_REQUIRED");
        Object skillBar=Data.section(p,"combat").get("skillBar");
        if(!"AUTO".equals(skillBar)) {
            if(!(skillBar instanceof List<?> ids)||ids.size()>5)throw new IllegalArgumentException("INVALID_SKILL_BAR");
            Set<Integer> seen=new HashSet<>();for(Object raw:ids)if(!(raw instanceof Integer||raw instanceof Long)||((Number)raw).longValue()<0||((Number)raw).longValue()>127||!seen.add(((Number)raw).intValue()))throw new IllegalArgumentException("INVALID_SKILL_BAR");
        }
        if(Data.bool(Data.section(p,"points"),"autoSkill")&&skillBar instanceof List<?> ids&&ids.isEmpty())throw new IllegalArgumentException("SKILL_BAR_REQUIRED");
        if(!"GRINDER".equals(p.get("role"))&&(Data.bool(Data.section(p,"points"),"autoPotential")||Data.bool(Data.section(p,"points"),"autoSkill")||"AUTO".equals(skillBar)||skillBar instanceof List<?> ids&&!ids.isEmpty()))throw new IllegalArgumentException("PROGRESSION_GRINDER_ONLY");
        choice(Data.section(p,"combat"),"onPk","NONE","CHANGE_ZONE","RETURN_VILLAGE");
        var inventory=Data.section(p,"inventory");
        choice(inventory,"action","NONE","SELL","SELL_OTHER","STORE","DROP");
        choice(inventory,"keepElement","WATER","FIRE","WIND");
        Data.integer(inventory,"whenFreeBelow",1,99);
        Data.integer(inventory,"village",0,255);
        for(String key:List.of("sellIds","storeIds","dropIds","keep"))FarmPolicy.ids(inventory,key);
        if("CLEAN".equals(support.get("onBagFull"))&&!"SELL_OTHER".equals(inventory.get("action"))&&FarmPolicy.selected(inventory).isEmpty())
            throw new IllegalArgumentException("INVENTORY_LIST_REQUIRED");
        var loot=Data.section(p,"loot");
        FarmPolicy.ids(loot,"filter");
        Data.integer(loot,"stoneLevel",1,7);
        Data.integer(loot,"mergeTo",4,7);
        Data.integer(loot,"mergeMinYen",0,Integer.MAX_VALUE);
        Data.bool(loot,"mergeStones");
        Data.integer(loot,"equipmentLevel",1,60);
        Data.integer(loot,"potionLevel",1,70);
        Data.integer(loot,"range",0,2000);
        loot.put("filter",FarmPolicy.ids(loot,"filter").stream().map(String::valueOf).toList());
        Map<String,Object> party=Data.section(p,"party"),buff=Data.section(p,"buff");
        choice(party,"role","INVITE","REQUEST");
        choice(buff,"target","LEADER","BY_NAME");
        Data.integer(buff,"retreatHp",0,100);
        choice(buff,"anchorMode","ZONE_POLE","START_POSITION");
        Data.integer(buff,"reviveSelfWaitSeconds",10,600);
        if(Data.bool(buff,"reviveSelf")&&!"BUFFER".equals(p.get("role")))throw new IllegalArgumentException("SELF_REVIVE_BUFFER_ONLY");
        Data.integer(buff,"mpReserve",0,100);
        choice(buff,"skillOrder","ROUND_ROBIN","PRIORITY");
        Data.integer(buff,"idleGrindRange",1,2000);
        Data.integer(buff,"followMaxSearchesPerHour",0,3600);
        if(!"ALL_BUFF".equals(buff.get("selfSkills")))skillList(buff.get("selfSkills"));
        for(var row:Data.section(buff,"perTarget").entrySet()){
            if(!targetSlots(p).contains(row.getKey()))throw new IllegalArgumentException("BUFF_TARGET_SLOT_NOT_SELECTED");
            skillList(row.getValue());
        }
        Data.integer(buff,"followZoneCount",1,128);
        Data.integer(buff,"followMap",-1,255);
        if(!SCREENS.contains(Data.str(Data.section(p,"display"),"screen")))throw new IllegalArgumentException("INVALID_SCREEN_SIZE");
        var daily=Data.section(p,"daily");
        Data.integer(daily,"returnMap",-1,255);
        int dailyAt=DailyQuestController.minuteOfDay(Data.str(daily,"time"));
        if(Data.bool(daily,"schedule")&&dailyAt<0)throw new IllegalArgumentException("DAILY_TIME_REQUIRED");
        // Only a GRINDER has a grinding spot to return to; a Fan's schedule would be silently ignored, so it is refused.
        if(Data.bool(daily,"schedule")&&!"GRINDER".equals(p.get("role")))throw new IllegalArgumentException("DAILY_GRINDER_ONLY");
        var taThu=Data.section(p,"taThu");
        Data.integer(taThu,"returnMap",-1,255);
        int taThuAt=DailyQuestController.minuteOfDay(Data.str(taThu,"time"),"INVALID_TA_THU_TIME");
        if(Data.bool(taThu,"schedule")&&taThuAt<0)throw new IllegalArgumentException("TA_THU_TIME_REQUIRED");
        if(Data.bool(taThu,"schedule")&&!"GRINDER".equals(p.get("role")))throw new IllegalArgumentException("TA_THU_GRINDER_ONLY");
        Data.integer(taThu,"maxZoneTries",0,30);Data.integer(taThu,"waitMinutes",1,9);
        var cave=Data.section(p,"cave");
        int caveAt=DailyQuestController.minuteOfDay(Data.str(cave,"time"),"INVALID_CAVE_TIME");
        Data.integer(cave,"returnMap",-1,255);
        Data.integer(cave,"minWeaponLevel",0,150);
        if(Data.bool(cave,"schedule")&&!"GRINDER".equals(p.get("role")))throw new IllegalArgumentException("CAVE_GRINDER_ONLY");
        if(Data.bool(cave,"schedule")&&caveAt<0)throw new IllegalArgumentException("CAVE_TIME_REQUIRED");
        var rep=Data.section(p,"reputation");
        Data.integer(rep,"noBuyFromLevel",1,150);Data.integer(rep,"maxSpendYen",0,Integer.MAX_VALUE);
        Data.integer(rep,"maxSkips",0,50);
        Data.integer(rep,"schoolMap",0,254);Data.integer(rep,"returnMap",-1,255);
        if(DailyQuestController.minuteOfDay(Data.str(rep,"time"),"INVALID_REPUTATION_TIME")<0&&Data.bool(rep,"schedule"))throw new IllegalArgumentException("REPUTATION_TIME_REQUIRED");
        DayPlan.migrate(p);
        if(!"BUFFER".equals(p.get("role"))){buff.put("perTarget",Map.of());buff.put("selfBuff",false);buff.put("followTarget",false);buff.put("returnAfterBuff",false);buff.put("targetSlot","");buff.put("targetSlots",List.of());}
        Object skills=buff.get("skills");
        if(!"ALL_BUFF".equals(skills)){
            if(!(skills instanceof List<?> list)||list.isEmpty())throw new IllegalArgumentException("INVALID_SKILLS");
            Set<Long> seen=new HashSet<>();
            for(Object s:list){
                if(!(s instanceof Long || s instanceof Integer)||((Number)s).longValue()<0||((Number)s).longValue()>32767||!seen.add(((Number)s).longValue()))throw new IllegalArgumentException("INVALID_SKILLS");
            }
        }
        if(((List<?>)party.get("members")).size()>5)throw new IllegalArgumentException("PARTY_MEMBER_LIMIT");
        for(Object member:(List<?>)party.get("members"))if(!(member instanceof String s)||s.isBlank())throw new IllegalArgumentException("INVALID_PARTY_MEMBER");
        if("BUFFER".equals(p.get("role"))) {
            // Combat selection is cleared before persistence and before every apply.
            Map<String,Object> c=Data.section(p,"combat");
            for(String k:List.of("normal","elite","leader","huntTatl","followParty","usePill","useClone","dodgePk","autoHsl"))c.put(k,false);
            c.put("onPk","NONE");
            for(String key:List.of("changeMapWhenNoBoss","suicideWhenOutOfMp","antiPkAtMapEntry"))support.put(key,false);
            if(!Data.bool(buff,"buff")&&!Data.bool(buff,"revive"))throw new IllegalArgumentException("BUFF_OR_REVIVE_REQUIRED");
            if(targetSlots(p).isEmpty()&&"BY_NAME".equals(buff.get("target"))&&Data.str(buff,"targetName").isBlank())throw new IllegalArgumentException("BUFF_TARGET_NAME_REQUIRED");
            if(targetSlots(p).isEmpty()&&"LEADER".equals(buff.get("target"))&&Data.str(party,"leaderName").isBlank()&&Data.str(party,"leaderSlot").isBlank())throw new IllegalArgumentException("LEADER_REQUIRED");
        }
        if(Data.bool(party,"autoParty")&&"REQUEST".equals(party.get("role"))&&Data.str(party,"leaderName").isBlank()&&Data.str(party,"leaderSlot").isBlank())throw new IllegalArgumentException("LEADER_REQUIRED");
        Map<String,Map<String,Object>> all=new LinkedHashMap<>(profiles);
        all.put(id,p);
        for(var entry:all.entrySet()) {
            var selected=targetSlots(entry.getValue());
            if(selected.size()>15||new HashSet<>(selected).size()!=selected.size())throw new IllegalArgumentException("BUFF_TARGET_SLOT_LIST_INVALID");
            for(String target:selected) {
                Profiles.id(target);
                if(target.equals(entry.getKey()))throw new IllegalArgumentException("BUFF_SELF_TARGET");
                var destination=all.get(target);
                if(destination==null)throw new IllegalArgumentException("BUFF_TARGET_SLOT_NOT_FOUND");
                if(!Data.section(entry.getValue(),"account").get("server").equals(Data.section(destination,"account").get("server")))throw new IllegalArgumentException("BUFF_TARGET_SERVER_MISMATCH");
            }
        }
        for(String start:all.keySet()) {
            Set<String> visited=new HashSet<>();
            String cur=start;
            while(!cur.isEmpty()){
                if(!visited.add(cur))throw new IllegalArgumentException("LEADER_CYCLE");
                Map<String,Object> cp=all.get(cur);
                if(cp==null)throw new IllegalArgumentException("LEADER_SLOT_NOT_FOUND");
                String next=Data.str(Data.section(cp,"party"),"leaderSlot");
                if(!next.isEmpty()){
                    id(next);
                    Map<String,Object> leader=all.get(next);
                    if(leader==null)throw new IllegalArgumentException("LEADER_SLOT_NOT_FOUND");
                    if(!Data.str(Data.section(cp,"account"),"server").equals(Data.str(Data.section(leader,"account"),"server")))throw new IllegalArgumentException("LEADER_SERVER_MISMATCH");
                }
                cur=next;
            }
        }
        String group=Data.str(Data.section(p,"network"),"group");
        RunLimits.validate(Data.section(p,"limits"));
        var network=Data.section(p,"network");choice(network,"failover","NONE","NEXT_PROXY");
        if(group.equals("shared")&&"NEXT_PROXY".equals(network.get("failover")))throw new IllegalArgumentException("FAILOVER_REQUIRES_PROXY");
        if(group.equals("auto")) {
            String selected=null;
            for(String candidate:new TreeSet<>(proxies.keySet())) {
                long used=profiles.entrySet().stream().filter(e->!e.getKey().equals(id)&&candidate.equals(Data.section(e.getValue(),"network").get("group"))).count();
                if(used<Data.integer(proxies.get(candidate),"maxSlots",1,64)){
                    selected=candidate;
                    break;
                }
            }
            if(selected==null)throw new IllegalArgumentException("PROXY_CAPACITY");
            group=selected;
            Data.section(p,"network").put("group",group);
        }
        final String assignedGroup=group;
        if(!group.equals("shared")){
            Map<String,Object> proxy=proxies.get(group);
            if(proxy==null)throw new IllegalArgumentException("PROXY_NOT_FOUND");
            long count=all.values().stream().filter(v->assignedGroup.equals(Data.section(v,"network").get("group"))).count();
            if(count>Data.integer(proxy,"maxSlots",1,64))throw new IllegalArgumentException("PROXY_CAPACITY");
        }
        return p;
    }
    public static String secretRef(Map<String,Object> profile) {
        Map<String,Object> account=Data.section(profile,"account");
        String ref=Objects.toString(account.get("accountRef"),"");
        if(!ref.isEmpty()){
            if(!ref.matches("acc-[a-f0-9]{8}"))throw new IllegalArgumentException("INVALID_ACCOUNT_ID");
            return "account-"+ref;
        }
        return "slot-"+Data.str(profile,"slot");
    }
    private static void skillList(Object value){
        if(!(value instanceof List<?> list)||list.isEmpty()||list.size()>128)throw new IllegalArgumentException("INVALID_SKILLS");
        var seen=new HashSet<Long>();
        for(Object id:list)if(!(id instanceof Integer||id instanceof Long)||((Number)id).longValue()<0||((Number)id).longValue()>32767||!seen.add(((Number)id).longValue()))
            throw new IllegalArgumentException("INVALID_SKILLS");
    }
    public static boolean buffTrips(Map<String,Object> profile) {
        return Boolean.TRUE.equals(Data.section(profile,"buff").get("returnAfterBuff"))||targetSlots(profile).size()>1;
    }
    /** Also accepts old persisted profiles while the store is being loaded. */
    public static List<String> targetSlots(Map<String,Object> profile) {
        var buff=Data.section(profile,"buff");
        Object value=buff.get("targetSlots");
        if(value==null) {
            String old=Objects.toString(buff.get("targetSlot"),"");
            return old.isEmpty()?List.of():List.of(old);
        }
        if(!(value instanceof List<?> list))throw new IllegalArgumentException("BUFF_TARGET_SLOT_LIST_INVALID");
        List<String> out=new ArrayList<>();
        for(Object item:list) {
            if(!(item instanceof String id))throw new IllegalArgumentException("BUFF_TARGET_SLOT_LIST_INVALID");
            out.add(id);
        }
        return out;
    }
    private static void rejectSecrets(Object v){
        if(v instanceof Map<?,?> m){
            for(var e:m.entrySet()){
                if(e.getKey().toString().toLowerCase(Locale.ROOT).matches(".*(password|secret|token).*" )&&!e.getKey().equals("passwordRef")&&!("useToken".equals(e.getKey())&&e.getValue() instanceof Boolean))throw new IllegalArgumentException("SECRETS_NOT_ALLOWED_IN_PROFILE");
                rejectSecrets(e.getValue());
            }
        }else if(v instanceof List<?> l)l.forEach(Profiles::rejectSecrets);
    }
    private static void shape(Map<String,Object> value,Map<String,Object> template,String path){
        for(String k:value.keySet())if(!template.containsKey(k))throw new IllegalArgumentException("UNKNOWN_SETTING: "+path+k);
        for(var e:template.entrySet()){
            String k=e.getKey();
            Object a=value.get(k),b=e.getValue();
            if(path.equals("combat.")&&k.equals("skillBar")&&"AUTO".equals(a))continue;
            if(path.equals("buff.")&&k.equals("perTarget")){Data.map(a);continue;}
            if(path.equals("buff.")&&(k.equals("skills")||k.equals("selfSkills"))&&a instanceof List<?>)continue;
            if(b instanceof Map<?,?>)shape(Data.map(a),Data.map(b),path+k+".");
            else if(b instanceof Boolean)Data.bool(value,k);
            else if(b instanceof Number)Data.integer(value,k,Set.of("forge.targetItem","forge.targetSlot","buff.followMap","daily.returnMap","taThu.returnMap","cave.returnMap","reputation.returnMap","support.foodPurchase.item").contains(path+k)?-1:0,Integer.MAX_VALUE);
            else if(b instanceof String)Data.str(value,k);
            else if(!(a instanceof List<?>))throw new IllegalArgumentException("LIST_REQUIRED: "+path+k);
        }
    }
}
