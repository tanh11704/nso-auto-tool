package nso.farm;

/** Only numeric use/buy/NPC intent is intercepted. Credentials and packet payloads never enter this hook. */
public final class ObservedHooks {
    interface Sink {void before(int kind,int[] args)throws Exception;void failed();}
    static volatile Sink sink;
    private static void emit(int kind,int... args){Sink target=sink;if(target!=null)try{target.before(kind,args);}catch(Exception failed){target.failed();}}
    public static void use(int slot){emit(1,slot);}
    public static void buy(int shop,int index,int count){emit(2,shop,index,count);}
    public static void npc(byte mode,int npc,int menu,int option){emit(3,mode,npc,menu,option);}
    static volatile java.util.function.IntPredicate pickupFilter;
    public static boolean pickup(int drop){
        var filter=pickupFilter;
        return filter==null||filter.test(drop);
    }
    static volatile Runnable menuAction;
    public static void menu(){Runnable action=menuAction;if(action!=null)action.run();}
    private ObservedHooks(){}
}
