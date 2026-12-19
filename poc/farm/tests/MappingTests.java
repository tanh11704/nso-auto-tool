package nso.farm;

import java.util.*;

public final class MappingTests {
    static int pass,fail;
    interface Test { void run()throws Exception; }
    static void test(String name,Test t){try{t.run();pass++;System.out.println("PASS "+name);}catch(Throwable e){fail++;System.out.println("FAIL "+name+" "+e);}}
    static void check(boolean b,String why){if(!b)throw new AssertionError(why);}
    static Map<String,Object> config(){return Data.section(Profiles.defaults("02"),"buff");}
    static SkillScheduler.Skill skill(int id,int type,int mp,int cooldown,long last){return new SkillScheduler.Skill(id,id,"server-name-"+id,type,mp,cooldown,150,100,last);}
    static SkillScheduler.Context context(int mp,SkillScheduler.Target target){return new SkillScheduler.Context(true,6,100,mp,100,0,0,target);}
    static SkillScheduler.Target target(boolean alive,boolean party){return new SkillScheduler.Target(42,"leader",20,10,alive,party);}
    public static void main(String[] args)throws Exception {
        test("Plan D priority skips cooldown and respects per-target overrides",()->{
            var scheduler=new SkillScheduler();var cfg=config();
            cfg.put("skillOrder","PRIORITY");cfg.put("skills",List.of(72,10));
            cfg.put("perTarget",Map.of("03",List.of(10)));
            var skills=List.of(skill(10,2,5,0,0),skill(72,2,5,0,0));
            var ctx=context(100,target(true,true));
            for(int tick=1;tick<3;tick++)check(scheduler.choose(skills,cfg,ctx,tick*1000L).skill().id()==72,"priority");
            check(scheduler.choose(skills,SkillScheduler.forTarget(cfg,Map.of("sourceSlot","03")),ctx,3000).skill().id()==10,"slot 03");
            check(scheduler.choose(List.of(skills.get(0),skill(72,2,5,5000,3000)),cfg,ctx,4000).skill().id()==10,"cooldown");
        });
        test("ALL_BUFF includes learned IDs 67 and 72, no attack or unknown skills",()->{
            var scheduler=new SkillScheduler();var config=config();List<Integer> cast=new ArrayList<>();
            var learned=List.of(skill(10,2,5,0,0),skill(67,2,5,0,0),skill(72,2,5,0,0),skill(99,1,0,0,0));
            for(int i=0;i<3;i++){var d=scheduler.choose(learned,config,context(100,target(true,true)),1000+i*1000L);check(d.skill()!=null,d.reason());cast.add(d.skill().id());scheduler.sent(1000+i*1000L);}
            check(cast.equals(List.of(10,67,72)),"not ALL_BUFF: "+cast);
        });
        test("explicit selection must be learned support and is respected",()->{
            var config=config();config.put("skills",List.of(72));var scheduler=new SkillScheduler();var learned=List.of(skill(67,2,1,0,0),skill(72,2,1,0,0));
            check(scheduler.choose(learned,config,context(100,target(true,true)),1000).skill().id()==72,"selection");
            config.put("skills",List.of(99));check(scheduler.choose(learned,config,context(100,target(true,true)),1000).reason().equals("SKILL_NOT_LEARNED"),"unlearned skill accepted");
        });
        test("MP reserve includes cast cost / cooldown / cast interval",()->{
            var config=config();var scheduler=new SkillScheduler();
            check(scheduler.choose(List.of(skill(1,2,25,0,0)),config,context(50,target(true,true)),1000).reason().equals("RECOVERING_MP"),"overspent reserve");
            check(scheduler.choose(List.of(skill(1,2,1,5000,1000)),config,context(100,target(true,true)),2000).skill()==null,"cooldown ignored");
            scheduler.sent(2000);check(scheduler.choose(List.of(skill(1,2,1,0,0)),config,context(100,target(true,true)),2100).reason().equals("CAST_INTERVAL"),"rate limit");
        });
        test("revive requires dead target in party and revive enabled",()->{
            var config=config();var scheduler=new SkillScheduler();var skills=List.of(skill(25,4,5,0,0));
            check(scheduler.choose(skills,config,context(100,target(true,true)),1000).skill()==null,"revived alive target");
            check(scheduler.choose(skills,config,context(100,target(false,false)),1000).skill()==null,"revived non-party");
            check(scheduler.choose(skills,config,context(100,target(false,true)),1000).skill().id()==25,"missing revive");
            config.put("revive",false);check(scheduler.choose(skills,config,context(100,target(false,true)),1000).skill()==null,"revive flag ignored");
        });
        test("target/range/class validity",()->{
            var scheduler=new SkillScheduler();var skills=List.of(skill(1,2,1,0,0));
            check(scheduler.choose(skills,config(),context(100,null),1000).reason().equals("WAITING_TARGET"),"missing target");
            check(scheduler.choose(skills,config(),context(100,new SkillScheduler.Target(1,"far",500,0,true,true)),1000).reason().equals("WAITING_SKILL_RANGE"),"infinite range");
            var wrong=new SkillScheduler.Context(true,1,100,100,100,0,0,target(true,true));
            check(scheduler.choose(skills,config(),wrong,1000).reason().equals("FAN_CLASS_REQUIRED"),"wrong class");
        });
        test("login waits for fresh character/map signals, selects by name, wipes password",()->{
            var port=new Port();var controller=new LoginController(port);char[] password="fixture-canary".toCharArray();controller.begin("fixture",password,"beta",1000);
            check(password[0]==0&&port.connects==1,"begin");controller.tick(1100);check(port.logins==0,"sent before connected");
            port.connected=true;controller.tick(1200);check(port.logins==1&&port.passwordReference[0]==0,"password not erased");
            controller.tick(1300);check(port.selected==-1,"stale char list used");port.charVersion++;controller.tick(1400);check(port.selected==1,"wrong character");
            port.inGame=true;controller.tick(1500);check(controller.phase()==LoginController.Phase.WAITING_MAP,"stale map used");port.mapVersion++;controller.tick(1600);check(controller.phase()==LoginController.Phase.IN_GAME,"not in game");check(port.logins==1,"duplicate login");
        });
        test("ambiguous account requires explicit character selection",()->{
            var port=new Port();port.connected=true;var c=new LoginController(port);c.begin("fixture","test".toCharArray(),"",0);c.tick(1);port.charVersion++;c.tick(2);
            check(c.error().equals("CHARACTER_SELECTION_REQUIRED")&&port.selected==-1,"picked arbitrary character");
        });
        test("terminal login failure does not send more credentials or select",()->{
            var port=new Port();var c=new LoginController(port);c.begin("fixture","test".toCharArray(),"beta",0);port.fatal="BAD_PASSWORD";c.tick(1);port.connected=true;port.charVersion++;c.tick(2);
            check(c.phase()==LoginController.Phase.ERROR&&port.logins==0&&port.selected==-1,"retried terminal failure");
        });
        test("login timeout / disconnect",()->{
            var port=new Port();var c=new LoginController(port);c.begin("fixture","test".toCharArray(),"beta",0);c.tick(15000);check(c.error().equals("LOGIN_TIMEOUT"),"no timeout");
            port=new Port();port.connected=true;c=new LoginController(port);c.begin("fixture","test".toCharArray(),"beta",0);c.tick(1);port.connected=false;c.tick(2);check(c.error().equals("DISCONNECTED"),"ghost socket accepted");
        });
        test("server error classification returns only codes",()->{
            for(String message:List.of("Hãy cập nhật phiên bản mới","Phien ban qua cu","Vui lòng cập nhật game"))
                check("CLIENT_VERSION_REJECTED".equals(LegacyGamePort.classifyError(message)),"version rejection");
            check(LegacyGamePort.classifyError("Tài khoản bị khoá").equals("ACCOUNT_LOCKED"),"lock");
            check(LegacyGamePort.classifyError("Máy chủ bảo trì").equals("MAINTENANCE"),"maintenance");
            check(LegacyGamePort.classifyError("Sai mật khẩu").equals("BAD_PASSWORD"),"password");
            check(LegacyGamePort.classifyError("Cần xác minh CAPTCHA").equals("MANUAL_VERIFICATION_REQUIRED"),"manual");
        });
        System.out.println("TOTAL pass="+pass+" fail="+fail);System.exit(fail==0?0:1);
    }
    static class Port implements LoginController.Port {
        boolean connected,inGame;int charVersion=3,mapVersion=4,connects,logins,selected=-1;char[] passwordReference;String fatal="";
        public void connect(){connects++;}public boolean connected(){return connected;}public int characterListVersion(){return charVersion;}public int mapVersion(){return mapVersion;}
        public List<String> characters(){return List.of("alpha","beta");}public void login(String username,char[] password){logins++;passwordReference=password;}
        public void selectCharacter(int index){selected=index;}public boolean inGame(){return inGame;}public String fatalError(){return fatal;}
    }
}
