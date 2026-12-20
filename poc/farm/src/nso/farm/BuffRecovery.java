package nso.farm;
/** Worker-owned, nonblocking self-resurrection; the existing navigation controller returns to the home anchor. */
public final class BuffRecovery {
    public enum Action { READY, WAIT, VILLAGE, HOME }
    private long deadAt=-1,requestedAt=-1;
    private boolean recovering,failed;
    public Action tick(boolean alive,boolean enabled,boolean atHome,int waitSeconds,long now) {
        if(!alive) {
            recovering=true;if(deadAt<0)deadAt=now;
            if(enabled&&requestedAt<0&&now-deadAt>=waitSeconds*1000L)return Action.VILLAGE;
            if(requestedAt>=0&&now-requestedAt>=60_000)failed=true;
            return Action.WAIT;
        }
        // A positive HP sample acknowledges this death, even before the return trip ends.
        deadAt=-1;requestedAt=-1;failed=false;
        if(recovering&&enabled&&!atHome)return Action.HOME;
        reset();return Action.READY;
    }
    void returnHome(){recovering=true;}
    public void requested(long now){requestedAt=now;}
    public boolean failed(){return failed;}
    public boolean recovering(){return recovering;}
    public void reset(){deadAt=-1;requestedAt=-1;recovering=false;failed=false;}
}
