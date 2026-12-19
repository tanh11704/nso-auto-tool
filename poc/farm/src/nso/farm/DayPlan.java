package nso.farm;

import java.time.*;
import java.util.*;

/** Timed items are identified by kind and time, independently of their drag order. */
final class DayPlan {
    static final Map<String,String> sections=Map.of("DAILY","daily","TA_THU","taThu","CAVE","cave","REST","rest","REPUTATION","reputation");
    record Item(String kind,String at,int minutes){
        String key(){return kind+"@"+at;}
        Map<String,Object> json(){return Map.of("kind",kind,"at",at,"durationMinutes",minutes);}
        long start(LocalDate date,ZoneId zone){return date.atTime(LocalTime.parse(at)).atZone(zone).toInstant().toEpochMilli();}
    }
    static List<Item> items(Map<String,Object> p){
        var list=new ArrayList<Item>();
        var keys=new HashSet<String>();
        var schedule=Data.section(p,"schedule");
        for(Object raw:(List<?>)schedule.get("items")){
            var row=Data.map(raw);
            String kind=Data.str(row,"kind"),at=Data.str(row,"at");
            if(row.size()!=3||!sections.containsKey(kind)||DailyQuestController.minuteOfDay(at,"INVALID_SCHEDULE_TIME")<0)
                throw new IllegalArgumentException("INVALID_SCHEDULE_ITEM");
            var item=new Item(kind,at,Data.integer(row,"durationMinutes",1,1440));
            if(!keys.add(item.key())||list.size()>=64)throw new IllegalArgumentException("INVALID_SCHEDULE_ITEM");
            list.add(item);
        }
        return list;
    }
    static void migrate(Map<String,Object> p){
        var schedule=Data.section(p,"schedule");
        var list=items(p);
        if(Data.bool(schedule,"legacy")){
            if(!nso.poc.common.Json.write(schedule.get("generated")).equals(nso.poc.common.Json.write(schedule.get("items"))))schedule.put("legacy",false);
            else {
                list.clear();
                for(String kind:List.of("DAILY","TA_THU","CAVE","REPUTATION")){
                    var cfg=Data.section(p,sections.get(kind));
                    if(Data.bool(cfg,"schedule"))list.add(new Item(kind,Data.str(cfg,"time"),180));
                }
                var rows=list.stream().map(Item::json).toList();
                schedule.put("items",rows);schedule.put("generated",rows);
            }
        }
        if(!list.isEmpty()&&!"GRINDER".equals(p.get("role")))throw new IllegalArgumentException("SCHEDULE_GRINDER_ONLY");
    }
}
