package nso.farm;
import java.util.*;
/** Pure orchestration policy; every BUFFER decision explicitly disables grinding. */
public final class BuffPolicy {
    public record Decision(boolean buffActive,boolean grindActive,String reason,String targetName) {
    }
    public static Decision decide(Map<String,Object> p,Map<String,Object> self,Map<String,Object> leader,boolean watchdog) {
        if(!"BUFFER".equals(p.get("role")))return new Decision(false,true,"GRINDING","");
        var buff=Data.section(p,"buff");
        var party=Data.section(p,"party");
        String target="BY_NAME".equals(buff.get("target"))?Data.str(buff,"targetName"):
        leader!=null?Objects.toString(leader.get("characterName"),""):Data.str(party,"leaderName");
        if(watchdog)return new Decision(false,false,"BUFF_WATCHDOG_DISABLED",target);
        if(!Boolean.TRUE.equals(self.get("inGame")))return new Decision(false,false,"WAITING_IN_GAME",target);
        // The visit controller must keep running while away, returning home, or recovering MP.
        if(Boolean.TRUE.equals(buff.get("selfBuff"))||Boolean.TRUE.equals(buff.get("returnAfterBuff"))||!Profiles.targetSlots(p).isEmpty())return new Decision(true,false,"BUFF_STATION",target);
        if(leader!=null&&(!Boolean.TRUE.equals(leader.get("inGame"))))return new Decision(false,false,"WAITING_LEADER",target);
        if(leader!=null&&(!Objects.equals(self.get("map"),leader.get("map"))||!Objects.equals(self.get("zone"),leader.get("zone"))))return new Decision(false,false,"WAITING_SAME_MAP_ZONE",target);
        // A BY_NAME target may be someone other than the managed party leader.
        boolean localMatch=leader!=null&&target.equals(leader.get("characterName"));
        if(!localMatch&&(!(self.get("visibleCharacters") instanceof List<?> visible)||!visible.contains(target)))return new Decision(false,false,"WAITING_TARGET",target);
        Number mp=(Number)self.get("mp"),max=(Number)self.get("maxMp");
        if(mp==null||max==null||max.longValue()<=0||mp.longValue()*100L<max.longValue()*Data.integer(buff,"mpReserve",0,100))return new Decision(false,false,"RECOVERING_MP",target);
        return new Decision(true,false,"BUFFING",target);
    }
}
