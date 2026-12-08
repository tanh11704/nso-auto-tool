package nso.farm;

import java.util.*;

/** Same-server, short-lived navigation hints. Only own character telemetry crosses worker boundaries. */
public final class SharedTargets {
    public record Peer(Map<String,Object> profile,Map<String,Object> snapshot,long observedAt,boolean running) {}
    /** Explicit selections only. Each unavailable peer keeps its own slot/reason. */
    public static List<Map<String,Object>> resolveAll(String owner,Map<String,Object> profile,Map<String,Peer> peers,long now) {
        List<Map<String,Object>> out=new ArrayList<>();
        for(String slot:Profiles.targetSlots(profile)) {
            var single=Data.copy(profile);var buff=Data.section(single,"buff");
            buff.put("targetSlot",slot);buff.put("targetName","");buff.put("target","BY_NAME");
            var hint=new LinkedHashMap<>(resolve(owner,single,peers,now));hint.put("sourceSlot",slot);out.add(hint);
        }
        return out;
    }
    public static Map<String,Object> resolve(String owner,Map<String,Object> profile,Map<String,Peer> peers,long now) {
        var buff=Data.section(profile,"buff");var party=Data.section(profile,"party");
        String server=Data.str(Data.section(profile,"account"),"server");
        String explicit=Objects.toString(buff.get("targetSlot"),"");
        if(explicit.isEmpty()&&"LEADER".equals(buff.get("target")))explicit=Data.str(party,"leaderSlot");
        String name="BY_NAME".equals(buff.get("target"))?Data.str(buff,"targetName"):Data.str(party,"leaderName");
        List<Map.Entry<String,Peer>> matches=new ArrayList<>();
        for(var row:peers.entrySet()) {
            var peer=row.getValue();var account=Data.section(peer.profile,"account");
            if(owner.equals(row.getKey())||!server.equals(account.get("server")))continue;
            if(!explicit.isEmpty()?explicit.equals(row.getKey()):!name.isBlank()&&
                (name.equals(account.get("characterName"))||name.equals(peer.snapshot.get("characterName"))))matches.add(row);
        }
        if(matches.isEmpty())return Map.of("managed",!explicit.isEmpty(),"available",false,"reason",explicit.isEmpty()?"EXTERNAL_TARGET":"WAITING_SHARED_TARGET");
        if(matches.size()!=1)return Map.of("managed",true,"available",false,"reason","AMBIGUOUS_SHARED_TARGET");
        var row=matches.get(0);var peer=row.getValue();var snap=peer.snapshot;
        Map<String,Object> hint=new LinkedHashMap<>();hint.put("managed",true);hint.put("available",false);hint.put("sourceSlot",row.getKey());
        hint.put("reason","WAITING_SHARED_TARGET");
        if(!peer.running||!Boolean.TRUE.equals(snap.get("inGame"))||peer.observedAt>now||now-peer.observedAt>5000)return hint;
        String actual=Objects.toString(snap.get("characterName"),"");
        if(actual.isBlank()||(!name.isBlank()&&!name.equals(actual)))return hint;
        for(String key:List.of("map","zone","selfX","selfY","characterId","hp","maxHp"))if(!(snap.get(key) instanceof Number))return hint;
        hint.put("available",true);hint.put("reason","SHARED_TARGET_READY");hint.put("name",actual);hint.put("server",server);hint.put("observedAt",peer.observedAt);
        for(String key:List.of("map","zone","selfX","selfY","characterId","hp","maxHp"))hint.put(key,snap.get(key));
        // The target's own server effects (read by its worker), so the Fan can schedule from what the target really has.
        if(snap.get("effects") instanceof List<?>){hint.put("effects",BuffEffects.validate(snap.get("effects")));hint.put("effectsObservedAt",peer.observedAt);}
        return hint;
    }
}
