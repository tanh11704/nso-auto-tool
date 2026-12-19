package nso.farm;

import java.util.Set;

/** All times supplied by the caller, including the offline simulator. */
final class SessionPolicy {
    static final long STABLE=300_000L, MAX_WAIT=8*3600_000L;
    private static final Set<String> TRANSIENT=Set.of("DISCONNECTED","CONNECT_FAILED","LOGIN_TIMEOUT","LOGIN_REJECTED");
    final DeathTracker deaths=new DeathTracker();
    int retries,reconnects;
    long online=-1,maintenance=-1,next=-1,dead=-1,requested=-1;
    boolean alive,full,limited,reviveFailed;
    void entered(long now){
        online=now;maintenance=next=-1;
    }
    void stable(long now){if(online>=0&&now-online>=STABLE)retries=0;}
    String failed(String code,long now,boolean enabled){
        stable(now);online=next=-1;
        if(!enabled)return code;
        if("MAINTENANCE".equals(code)||maintenance>=0&&TRANSIENT.contains(code)){
            if(maintenance<0)maintenance=now;
            if(now-maintenance>=MAX_WAIT)return "MAINTENANCE_TOO_LONG";
            next=Math.min(maintenance+MAX_WAIT,now+300_000);
        }else{
            if(!TRANSIENT.contains(code)||retries>=5)return code;
            next=now+Math.max(1000L<<++retries,"LOGIN_REJECTED".equals(code)?30000:0);
        }
        return "";
    }
    boolean bag(int free,int threshold){
        boolean was=full;full=free<=threshold;return full&&!was;
    }
    String health(int hp,long now){
        if(hp>0){
            boolean revived=dead>=0;alive=true;dead=requested=-1;reviveFailed=false;
            return revived?"REVIVED":"";
        }
        if(dead<0)dead=now;
        if(!alive)return "";
        alive=false;deaths.died(now);return "DIED";
    }
    boolean limit(int max,long now){
        boolean was=limited;limited=max>0&&deaths.count(now)>=max;return limited&&!was;
    }
    boolean due(long now,int wait){return dead>=0&&requested<0&&now-dead>=wait*1000L;}
}
