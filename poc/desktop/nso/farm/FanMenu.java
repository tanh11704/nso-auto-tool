package nso.farm;

import java.util.LinkedHashSet;
import java.util.prefs.Preferences;
import javax.microedition.lcdui.*;
import static nso.farm.AutoMenu.*;

/** Single-character Fan settings; multi-slot routing belongs to the dashboard. */
final class FanMenu {
    private final AutoMenu ui;
    private final DesktopSession session;
    private final Preferences prefs;
    private boolean saved,mp,assist;
    private int threshold;
    FanMenu(AutoMenu ui,DesktopSession session){
        this.ui=ui;this.session=session;prefs=ui.prefs.node("fan");
    }
    static Object skills(String text){
        if(text.isBlank())return "ALL_BUFF";
        var ids=new LinkedHashSet<Integer>();
        for(String raw:text.trim().split("[,\\s]+")){
            if(!raw.matches("[0-9]{1,5}")||Integer.parseInt(raw)>32767||!ids.add(Integer.parseInt(raw)))
                throw new IllegalArgumentException("ID skill từ 0 đến 32767, không lặp");
        }
        return java.util.List.copyOf(ids);
    }
    void apply()throws Exception{
        var r=ui.r;
        if(!saved){
            mp=(boolean)r.get("aM","br",boolean.class,null);
            threshold=(int)r.get("aM","do",int.class,null);
            assist=(boolean)r.get("aM","bt",boolean.class,null);saved=true;
        }
        r.put("aM","bt",boolean.class,null,false);
        r.put("aM","do",int.class,null,prefs.getInt("threshold",20));
        r.put("aM","br",boolean.class,null,prefs.getBoolean("mp",true));
        var cfg=Data.section(session.profile,"buff");
        cfg.put("skills",skills(prefs.get("skills","")));
        cfg.put("skillOrder",prefs.getInt("order",0)==1?"PRIORITY":"ROUND_ROBIN");
        cfg.put("selfBuff",prefs.getBoolean("self",false));
        cfg.put("selfSkills",skills(prefs.get("own","")));
        cfg.put("mpReserve",prefs.getInt("reserve",25));
        cfg.put("returnAfterBuff",prefs.getInt("mode",0)==1);
        cfg.put("followTarget",prefs.getInt("mode",0)==2);
        cfg.put("followMaxSearchesPerHour",prefs.getInt("searches",20));
    }
    void restore()throws Exception{
        if(!saved)return;
        ui.r.put("aM","br",boolean.class,null,mp);
        ui.r.put("aM","do",int.class,null,threshold);
        ui.r.put("aM","bt",boolean.class,null,assist);saved=false;
    }
    void open(boolean defaults)throws Exception{
        if(session.active||ui.route.active()){
            if(session.active&&session.options.mode()==DesktopSession.FAN){ui.operations();return;}
            throw new IllegalStateException("Dừng tác vụ đang chạy trước khi bật Quạt");
        }
        Form f=new Form("Quạt buff");
        var name=new TextField("Tên đồng đội",ui.prefs.get("target",""),40,TextField.ANY);f.append(name);
        var mode=ui.choice(f,"Di chuyển",defaults?0:prefs.getInt("mode",0),"Tại chỗ","Đến buff rồi về","Bám theo tên");
        var wait=number(f,"Chờ hồi sinh (giây)",defaults?30:ui.prefs.getInt("fanWait",30));
        var searches=number(f,"Lượt dò khu / giờ",defaults?20:prefs.getInt("searches",20));
        f.append("Đứng tại điểm chờ trước khi bật. Chế độ đến rồi về cần thấy đồng đội trong cùng khu.");
        var order=ui.choice(f,"Thứ tự skill",defaults?0:prefs.getInt("order",0),"Luân phiên","Ưu tiên theo ID đã nhập");
        var team=new TextField("ID skill đồng đội",defaults?"":prefs.get("skills",""),160,TextField.ANY);f.append(team);
        var self=ui.choice(f,"Tự buff",!defaults&&prefs.getBoolean("self",false)?1:0,"Tắt","Bật");
        var own=new TextField("ID skill bản thân",defaults?"":prefs.get("own",""),160,TextField.ANY);f.append(own);
        f.append("Để trống để dùng tất cả. Các ID cách nhau bằng dấu cách. Skill hồi sinh chỉ dùng cho đồng đội.");
        for(var skill:ui.port.learnedSkills())f.append(skill.id()+" · "+skill.name()+(skill.type()==4?" (hồi sinh)":""));
        var reserve=number(f,"MP dự trữ (%)",defaults?25:prefs.getInt("reserve",25));
        var potion=ui.choice(f,"Tự dùng bình MP",defaults||prefs.getBoolean("mp",true)?1:0,"Tắt","Bật");
        var below=number(f,"Uống khi MP dưới (%)",defaults?20:prefs.getInt("threshold",20));
        var start=new Command("Bật Quạt",Command.OK,1);var save=new Command("Lưu",Command.SCREEN,2);
        var reset=new Command("Mặc định",Command.SCREEN,3);
        f.addCommand(start);f.addCommand(save);f.addCommand(reset);f.addCommand(ui.back);
        f.setCommandListener((c,d)->ui.safe(()->{
            if(c==ui.back){ui.hub();return;}
            if(c==reset){open(true);return;}
            String target=name.getString().trim();
            int seconds=read(wait,10,600),limit=read(searches,0,3600),keep=read(reserve,0,100),low=read(below,10,90);
            skills(team.getString());skills(own.getString());
            ui.prefs.put("target",target);ui.prefs.putInt("fanWait",seconds);
            prefs.putInt("mode",mode.getSelectedIndex());prefs.putInt("order",order.getSelectedIndex());
            prefs.putInt("searches",limit);prefs.putInt("reserve",keep);prefs.putInt("threshold",low);
            prefs.putBoolean("mp",potion.getSelectedIndex()==1);prefs.putBoolean("self",self.getSelectedIndex()==1);
            prefs.put("skills",team.getString());prefs.put("own",own.getString());
            if(c==save){ui.hub();return;}
            session.start(new DesktopSession.Options(DesktopSession.FAN,session.levels.map(),false,seconds,
                ui.prefs.getInt("bag",1),ui.prefs.getInt("bagAction",0),ui.prefs.getInt("deaths",0),
                Math.min(1,ui.prefs.getInt("deathAction",0)),target,session.zone),"",new char[0]);
            ui.game();
        }));
        ui.show(f);
    }
}
