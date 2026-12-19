package nso.farm;

import java.util.Map;
import java.util.prefs.Preferences;
import java.time.*;
import javax.microedition.lcdui.*;
import static nso.farm.AutoMenu.*;
import static nso.farm.DailyQuestController.Spec.*;

/** PC activities share the same return and timeout policy as the slot supervisor. */
final class DayMenu {
    private static final DailyQuestController.Spec[] kinds={DAILY,TA_THU,CAVE,REPUTATION,REST};
    private static final String[] labels={"NV hằng ngày","Tà Thú","Hang động","Danh vọng Ameji","Nghỉ ở làng"};
    private final DesktopSession session;
    private final AutoMenu ui;
    private final LegacyGamePort port;
    private final Preferences prefs;
    private DailyQuestController job;
    private int index;
    private boolean standalone;
    private long deadSince;
    DayMenu(AutoMenu ui,DesktopSession s){
        this.ui=ui;session=s;port=ui.port;prefs=ui.prefs.node("activities");
    }
    boolean busy(){return job!=null;}
    void open(){
        List menu=new List("Nhiệm vụ ngày",List.IMPLICIT);
        for(int i=0;i<kinds.length;i++){
            var p=prefs.node(kinds[i].section());
            menu.append(labels[i]+(busy()&&i==index?" · Đang chạy":p.getBoolean("enabled",false)?" · "+p.get("at","06:00"):""),null);
        }
        menu.addCommand(ui.back);
        menu.setCommandListener((c,d)->ui.safe(()->{if(c==ui.back)ui.hub();else edit(menu.getSelectedIndex());}));
        ui.show(menu);
    }
    private void edit(int i){
        var spec=kinds[i];var p=prefs.node(spec.section());
        Form f=new Form(labels[i]);
        f.append(busy()?session.status:"Lịch chạy khi đang farm. Nếu trùng giờ, ưu tiên theo thứ tự trong danh sách.");
        if(spec==REPUTATION)f.append("Gặp Ameji tại trường, nhận nhiệm vụ đánh quái rồi về trả. Yêu cầu khác sẽ dừng.");
        if(spec==CAVE)f.append("Đi một mình. Chỉ dùng lệnh bài khi hết lượt.");
        if(!p.get("last","").isEmpty())f.append("Lần trước · "+p.get("last",""));
        var enabled=ui.choice(f,"Tự chạy mỗi ngày",p.getBoolean("enabled",false)?1:0,"Tắt","Bật");
        var at=new TextField("Giờ chạy HH:MM",p.get("at","06:00"),5,TextField.ANY);f.append(at);
        var minutes=number(f,"Thời lượng (phút)",p.getInt("duration",spec==REST?30:180));
        var school=spec==REPUTATION?number(f,"Map trường có Ameji",p.getInt("school",1)):null;
        var token=spec==CAVE?ui.choice(f,"Dùng lệnh bài",p.getBoolean("token",false)?1:0,"Tắt","Bật"):null;
        var wait=spec==TA_THU?number(f,"Chờ quái (phút)",p.getInt("wait",3)):null;
        var tries=spec==TA_THU?number(f,"Số lần đổi khu",p.getInt("tries",5)):null;
        var run=new Command("Chạy ngay",Command.OK,1);var save=new Command("Lưu",Command.SCREEN,2);
        var stop=new Command("Dừng",Command.STOP,1);
        if(!busy())f.addCommand(run);else if(index==i)f.addCommand(stop);
        f.addCommand(save);f.addCommand(ui.back);
        f.setCommandListener((c,d)->ui.safe(()->{
            if(c==ui.back){open();return;}
            if(c==stop){if(busy()&&index==i){remove();job.stop(System.currentTimeMillis());}ui.game();return;}
            String time=at.getString().trim();
            if(!time.matches("([01][0-9]|2[0-3]):[0-5][0-9]"))throw new IllegalArgumentException("Nhập giờ HH:MM");
            int duration=read(minutes,1,1440),map=school==null?1:read(school,0,254);
            int delay=wait==null?3:read(wait,1,9),limit=tries==null?5:read(tries,0,30);
            p.put("at",time);p.putBoolean("enabled",enabled.getSelectedIndex()==1);p.putInt("duration",duration);
            p.putInt("school",map);p.putBoolean("token",token!=null&&token.getSelectedIndex()==1);
            p.putInt("wait",delay);p.putInt("tries",limit);
            if(c==save){open();return;}
            begin(i,System.currentTimeMillis(),false,duration*60000L);ui.game();
        }));
        ui.show(f);
    }
    private void begin(int i,long now,boolean scheduled,long duration)throws Exception{
        if(busy()||ui.route.active()||session.trip.busy()||session.levels.busy()||session.active&&session.paused()||
            session.active&&session.options.mode()!=DesktopSession.GRIND)
            throw new IllegalStateException("Dừng tác vụ hiện tại trước");
        int map=(short)ui.r.get("cF","W",short.class,null),zone=(byte)ui.r.get("cF","Y",byte.class,null);
        if(map<0||zone<0)throw new IllegalStateException("Chờ tải bản đồ");
        standalone=!session.active;
        if(standalone&&ui.r.get("B","c",ui.r.type("c"),null)!=null)throw new IllegalStateException("Hãy dừng tác vụ trong game trước");
        if(standalone)session.start(new DesktopSession.Options(DesktopSession.WATCH,map,false,60,1,1,0,0,"",session.zone),"",new char[0]);
        deadSince=0;index=i;job=new DailyQuestController(kinds[i]);
        var p=prefs.node(kinds[i].section());
        job.start(scheduled?"SCHEDULE":"MANUAL",map,zone,now);
        job.limits(p.getInt("tries",5),p.getInt("wait",3),now+duration);
        p.put("date",Instant.ofEpochMilli(now).atZone(session.zone).toLocalDate().toString());
        session.status=labels[i];
    }
    private void remove()throws Exception{
        if(job==null)return;
        var spec=job.spec();
        if(spec==DAILY)port.stopDaily();
        if(spec==TA_THU)port.stopTaThu();
        if(spec==CAVE)port.stopCave();
        if(spec==REPUTATION)port.ameji.finish("STOPPED");
    }
    void cancel()throws Exception{remove();job=null;}
    boolean tick(long now,int hp)throws Exception{
        if(!busy()&&hp>0&&session.options.mode()==DesktopSession.GRIND&&!session.levels.busy()&&!session.trip.busy()&&!ui.route.active()&&port.grindActive()){
            var local=Instant.ofEpochMilli(now).atZone(session.zone);
            for(int i=0;i<kinds.length;i++){
                var p=prefs.node(kinds[i].section());
                if(!p.getBoolean("enabled",false))continue;
                var at=local.toLocalDate().atTime(LocalTime.parse(p.get("at","06:00"))).atZone(session.zone);
                if(kinds[i]==REST&&at.isAfter(local))at=at.minusDays(1);
                if(at.toLocalDate().toString().equals(p.get("date","")))continue;
                long duration=p.getInt("duration",180)*60000L;
                if(kinds[i]==REST)duration-=now-at.toInstant().toEpochMilli();
                if(!local.isBefore(at)&&duration>0){begin(i,now,true,duration);p.put("date",at.toLocalDate().toString());break;}
            }
        }
        if(!busy())return false;
        var spec=job.spec();var p=prefs.node(spec.section());
        if(hp<=0){
            if(deadSince==0)deadSince=now;
            if(now-deadSince<session.options.waitSeconds()*1000L)return true;
            session.stop("Đã dừng nhiệm vụ khi chết");return true;
        }
        deadSince=0;
        if(spec==REPUTATION)port.ameji.tick(now);
        if(spec==CAVE)port.tickCave(session.profile,now);
        var status=switch(spec.section()){
            case "daily"->port.dailyStatus();case "taThu"->port.taThuStatus();
            case "cave"->port.caveStatus();case "reputation"->port.ameji.status();default->Map.of();
        };
        var action=job.tick(Map.of(spec.section(),status,"map",ui.r.get("cF","W",short.class,null),
            "zone",ui.r.get("cF","Y",byte.class,null),"travelActive",ui.r.get("a","e",boolean.class,null)),now);
        session.status=labels[index]+" · "+action.reason();
        switch(action.kind()){
            case START->{
                try{
                    if(spec==DAILY)port.startDaily(session.profile);
                    if(spec==TA_THU)port.startTaThu(session.profile);
                    if(spec==CAVE){Data.section(session.profile,"cave").put("useToken",p.getBoolean("token",false));port.startCave(session.profile);}
                    if(spec==REPUTATION)port.ameji.start(p.getInt("school",1),now);
                    if(spec==REST){port.deactivate();port.travel(DailyQuestController.REST_MAP);}
                    job.started(now);
                }catch(IllegalStateException ex){job.refused(ex.getMessage(),now);}
            }
            case STOP->remove();
            case TRAVEL->port.travel(action.value());
            case ZONE->{if(spec==TA_THU)port.huntZone(action.value());else port.changeZone(action.value());}
            case RESUME->{
                String result=labels[index]+" · "+job.result();p.put("last",job.result());job=null;
                if(standalone)session.stop(result);else {session.levels.activateGrind();session.status="Đánh quái";}
                session.notice=result;
            }
            case NONE->{}
        }
        return true;
    }
}
