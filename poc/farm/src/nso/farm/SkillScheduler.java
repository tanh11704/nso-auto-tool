package nso.farm;

import java.util.*;

/** All learned Fan support skills, selected fairly and with server-provided costs/cooldowns/ranges. */
public final class SkillScheduler {
    public record Skill(int id, int learnedId, String name, int type, int mp,
                        int cooldownMs, int rangeX, int rangeY, long lastCastMs, int effectDurationMs) {
        public Skill(int id,int learnedId,String name,int type,int mp,int cooldownMs,int rangeX,int rangeY,long lastCastMs) {
            this(id,learnedId,name,type,mp,cooldownMs,rangeX,rangeY,lastCastMs,0);
        }
        public boolean support() { return type == 2 || type == 4; }
    }
    public record Target(int id, String name, int x, int y, boolean alive, boolean partyMember) {}
    public record Context(boolean inGame, int classId, int hp, int mp, int maxMp, int x, int y, Target target) {}
    public record Decision(Skill skill, String reason) {}
    private int cursor,selfCursor;
    public Decision chooseSelf(List<Skill> learned,Map<String,Object> config,Context self,long now){
        int team=cursor;
        cursor=selfCursor;
        try{return choose(learned,config,self,now);}
        finally{selfCursor=cursor;cursor=team;}
    }
    private long nextCastAt;

    static Map<String,Object> forTarget(Map<String,Object> config,Map<String,Object> hint){
        if(!(config.get("perTarget") instanceof Map<?,?> overrides)||!(hint.get("sourceSlot") instanceof String slot)||!overrides.containsKey(slot))return config;
        var scoped=new HashMap<>(config);scoped.put("skills",overrides.get(slot));return scoped;
    }
    public Decision choose(List<Skill> learned, Map<String,Object> config, Context self, long now) {
        if (!self.inGame || self.hp <= 0) return new Decision(null, "WAITING_IN_GAME");
        if (self.classId != 6) return new Decision(null, "FAN_CLASS_REQUIRED");
        if (self.target == null) return new Decision(null, "WAITING_TARGET");
        List<Skill> skills = learned.stream().filter(Skill::support).toList();
        Set<Integer> selected = null;
        if (!"ALL_BUFF".equals(config.get("skills"))) {
            selected = new HashSet<>();
            for (Object item : (List<?>) config.get("skills")) selected.add(((Number)item).intValue());
            Set<Integer> known = new HashSet<>();
            for (Skill skill : skills) known.add(skill.id);
            if (!known.containsAll(selected)) return new Decision(null, "SKILL_NOT_LEARNED");
        }
        boolean priority="PRIORITY".equals(config.get("skillOrder"))&&selected!=null;
        if(priority){
            Map<Integer,Integer> ranks=new HashMap<>();
            for(Object id:(List<?>)config.get("skills"))ranks.put(((Number)id).intValue(),ranks.size());
            skills=skills.stream().sorted(Comparator.comparingInt(s->ranks.getOrDefault(s.id,Integer.MAX_VALUE))).toList();
        }
        if (now < nextCastAt) return new Decision(null, "CAST_INTERVAL");
        int reserve = Data.integer(config,"mpReserve",0,100);
        if (self.maxMp <= 0 || self.mp * 100L < self.maxMp * (long)reserve)
            return new Decision(null,"RECOVERING_MP");
        boolean lowMp = false, outOfRange = false;
        for (int n = 0; n < skills.size(); n++) {
            int at = priority?n:(cursor+n)%skills.size(); Skill skill = skills.get(at);
            if (selected != null && !selected.contains(skill.id)) continue;
            if (skill.type == 2 && (!Data.bool(config,"buff") || !self.target.alive)) continue;
            if (skill.type == 4 && (!Data.bool(config,"revive") || self.target.alive || !self.target.partyMember)) continue;
            if (skill.lastCastMs > 0 && now - skill.lastCastMs < skill.cooldownMs) continue;
            if (skill.mp < 0 || self.mp - skill.mp < 0 ||
                (self.mp - skill.mp) * 100L < self.maxMp * (long)reserve) { lowMp = true; continue; }
            // No fabricated infinite range or teleport. A zero range allows a cast only at the same position.
            if (Math.abs((long)self.x-self.target.x) > Math.max(0,skill.rangeX) ||
                Math.abs((long)self.y-self.target.y) > Math.max(0,skill.rangeY)) { outOfRange = true; continue; }
            if(!priority)cursor = (at + 1) % skills.size();
            return new Decision(skill,skill.type == 4 ? "REVIVING" : "BUFFING");
        }
        return new Decision(null,lowMp ? "RECOVERING_MP" : outOfRange ? "WAITING_SKILL_RANGE" : "WAITING_COOLDOWN_OR_TARGET");
    }
    /** Navigation preview never consumes the fair cursor or cast interval. Actual casts still check range. */
    public Decision preview(List<Skill> learned,Map<String,Object> config,Context self,long now) {
        if(self.target==null)return new Decision(null,"WAITING_TARGET");
        int savedCursor=cursor;long savedInterval=nextCastAt;
        Target t=self.target;
        try {
            nextCastAt=0;
            return choose(learned,config,new Context(self.inGame,self.classId,self.hp,self.mp,self.maxMp,self.x,self.y,
                new Target(t.id,t.name,self.x,self.y,t.alive,t.partyMember)),now);
        }finally{cursor=savedCursor;nextCastAt=savedInterval;}
    }
    public void sent(long now) { nextCastAt = now + 1000; }
    public void reset() { cursor = selfCursor = 0; nextCastAt = 0; }
}
