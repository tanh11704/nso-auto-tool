package nso.farm;

import java.nio.file.*;
import java.util.*;
import javax.microedition.lcdui.*;
import javax.microedition.lcdui.List;
import nso.poc.common.Json;
import static nso.farm.AutoMenu.*;
import static nso.farm.Data.section;

/** Draft editor. No point, item or map changes are issued from a form. */
final class LevelMenu {
    private final AutoMenu ui;
    private final DesktopSession session;
    private final Leveling level;
    private final Map<String,Object> draft,progress;
    private final Command done=new Command("Xong",Command.OK,1),back=new Command("Quay lại",Command.BACK,1);
    private final Command save=new Command("Lưu",Command.OK,1),exit=new Command("Về game",Command.BACK,1);
    private final String[] names;
    LevelMenu(AutoMenu parent,DesktopSession s)throws Exception{
        ui=parent;session=s;level=s.levels;draft=Data.copy(level.config);progress=section(draft,"progression");names=level.names();
    }
    private String map(int id){return id+(id>=0&&id<names.length?" · "+names[id]:"");}
    private void show(Displayable d){ui.show(d);}
    private ChoiceGroup toggle(Form f,String name,boolean on){return ui.choice(f,name,on?1:0,"Tắt","Bật");}
    private void form(Form f,Action update){
        f.addCommand(done);f.addCommand(back);
        f.setCommandListener((c,d)->ui.safe(()->{if(c==done)update.run();home();}));show(f);
    }
    void home(){
        boolean on=Data.bool(progress,"enabled");
        List menu=new List("Lên cấp",List.IMPLICIT);
        menu.append(on?"✓ Đang bật · Chạm để tắt":"Đang tắt · Chạm để bật",null);
        menu.append("Bãi theo cấp ("+rows().size()+")",null);
        menu.append("Cộng điểm và thanh kỹ năng",null);
        menu.append("Sách, trang bị và bình",null);
        menu.append("Nhiệm vụ đầu game",null);
        menu.append("So sánh EXP/giờ",null);
        menu.append("Xem lại và lưu",null);
        menu.addCommand(exit);
        menu.setCommandListener((c,d)->ui.safe(()->{
            if(c==exit){ui.game();return;}
            int i=menu.getSelectedIndex();
            if((session.active||ui.route.active())&&i!=5&&i!=6){ui.alert("Dừng Farm đá và Vận hành 24/7 trước khi sửa. Có thể xem EXP hoặc cấu hình.");return;}
            switch(i){
                case 0 -> {progress.put("enabled",!on);home();}
                case 1 -> bands();
                case 2 -> points();
                case 3 -> inventory();
                case 4 -> quest();
                case 5 -> stats();
                case 6 -> preview();
            }
        }));show(menu);
    }
    private java.util.List<?> rows(){return (java.util.List<?>)progress.get("bands");}
    private void bands(){
        List menu=new List("Bãi theo cấp",List.IMPLICIT);
        menu.append("+ Thêm bãi",null);
        for(Object raw:rows()){
            var b=Data.map(raw);
            menu.append(b.get("minLevel")+"–"+b.get("maxLevel")+" → "+map(((Number)b.get("map")).intValue())+
                " · K"+b.get("zone")+" · lùi "+b.getOrDefault("fallbackMap","tự chọn"),null);
        }
        int seen=level.mobs.seen().size();
        menu.append("Tạo từ quái đã gặp ("+seen+" bãi)",null);
        menu.append("Dùng mẫu server đã lưu",null);
        menu.append("Lưu các bãi thành mẫu server",null);
        menu.addCommand(back);
        menu.setCommandListener((c,d)->ui.safe(()->{
            if(c==back){home();return;}
            int i=menu.getSelectedIndex()-1;
            if(i<rows().size()){edit(i);return;}
            if(i==rows().size()){suggest();return;}
            if(i==rows().size()+1){
                if(!Files.exists(level.template)){ui.alert("Server chưa có mẫu");return;}
                var data=Data.object(Files.readString(level.template));Progression.bands(data);
                progress.put("bands",data.get("bands"));bands();return;
            }
            Progression.bands(progress);
            Data.save(level.template,Json.write(Map.of("bands",rows())));ui.alert("Đã lưu mẫu bãi cho server");
        }));show(menu);
    }
    private void suggest()throws Exception{
        var seen=level.mobs.seen();
        if(seen.isEmpty()){
            ui.alert("Chưa có dữ liệu. Đi qua các bãi quái (đứng vài giây ở mỗi bãi), auto sẽ ghi cấp quái server gửi về rồi tạo bảng.");
            return;
        }
        var rows=MobLevels.bands(seen);
        Form f=new Form("Bãi từ quái đã gặp");
        f.append("Cấp quái đọc từ dữ liệu server ở "+seen.size()+" bãi đã đi qua. Mỗi bãi dùng từ cấp quái thấp nhất của nó đến trước bãi kế tiếp. Kiểm tra lại rồi chạm Dùng bảng này, sau đó Xem lại và lưu.");
        for(var b:rows){
            int id=((Number)b.get("map")).intValue();
            var s=seen.stream().filter(x->x.map()==id).findFirst().orElseThrow();
            f.append(b.get("minLevel")+"–"+b.get("maxLevel")+" → "+map(id)+" · quái cấp "+s.min()+(s.max()>s.min()?"–"+s.max():""));
        }
        if(rows.size()<seen.size())f.append("Bỏ "+(seen.size()-rows.size())+" bãi có cùng cấp quái thấp nhất với bãi khác.");
        Command use=new Command("Dùng bảng này",Command.OK,1);
        f.addCommand(use);f.addCommand(back);
        f.setCommandListener((c,d)->ui.safe(()->{
            if(c==use){
                Progression.bands(Map.of("bands",rows));
                progress.put("bands",new ArrayList<Object>(rows));
            }
            bands();
        }));show(f);
    }
    private void edit(int index)throws Exception{
        var b=index<0?Map.<String,Object>of():Data.map(rows().get(index));
        Form f=new Form(index<0?"Thêm bãi":"Sửa bãi");
        var min=number(f,"Từ cấp",((Number)b.getOrDefault("minLevel",1)).intValue());
        var max=number(f,"Đến cấp",((Number)b.getOrDefault("maxLevel",150)).intValue());
        int id=((Number)b.getOrDefault("map",level.map())).intValue();
        var pick=new ChoiceGroup("Bãi quái",Choice.POPUP);
        pick.append("Nhập ID bên dưới",null);
        for(int k=0;k<names.length;k++)pick.append(map(k),null);
        pick.setSelectedIndex(id>=0&&id<names.length?id+1:0,true);f.append(pick);
        var manual=number(f,"ID bãi nếu nhập tay",id);
        var zone=number(f,"Khu (-1 tự chọn)",((Number)b.getOrDefault("zone",-1)).intValue());
        var fallback=number(f,"ID bãi lùi (-1 bãi trước)",((Number)b.getOrDefault("fallbackMap",-1)).intValue());
        Command remove=new Command("Xóa bãi",Command.ITEM,2);
        if(index>=0)f.addCommand(remove);f.addCommand(done);f.addCommand(back);
        f.setCommandListener((c,d)->ui.safe(()->{
            if(c==back){bands();return;}
            var next=new ArrayList<Object>(rows());if(index>=0)next.remove(index);
            if(c!=remove){
                int start=read(min,1,150),end=read(max,start,150),m=pick.getSelectedIndex()-1,lower=read(fallback,-1,255);
                if(m<0)m=read(manual,0,255);
                if(ui.inv.village(m)||lower>=0&&ui.inv.village(lower)||lower==m)throw new IllegalArgumentException("Chọn bãi quái và bãi lùi khác nhau, ngoài làng");
                Map<String,Object> row=new LinkedHashMap<>(Map.of("minLevel",start,"maxLevel",end,"map",m,"zone",read(zone,-1,29)));
                if(lower>=0)row.put("fallbackMap",lower);next.add(row);
            }
            if(next.size()>30)throw new IllegalArgumentException("Tối đa 30 bãi");
            next.sort(Comparator.comparingInt(v->((Number)Data.map(v).get("minLevel")).intValue()));
            try{Progression.bands(Map.of("bands",next));}catch(IllegalArgumentException bad){throw new IllegalArgumentException("Khoảng cấp bị trùng hoặc sai");}
            progress.put("bands",next);bands();
        }));show(f);
    }
    static java.util.List<Integer> ids(String input,int max,int limit){
        var out=new ArrayList<Integer>();
        if(input.isBlank())return out;
        for(String value:input.trim().split("[,\\s]+")){
            int id;
            try{id=Integer.parseInt(value);}catch(NumberFormatException bad){throw new IllegalArgumentException("Nhập các ID cách nhau bằng dấu phẩy");}
            if(id<0||id>max||out.contains(id)||out.size()>=limit)throw new IllegalArgumentException("ID trùng hoặc ngoài giới hạn");
            out.add(id);
        }
        return out;
    }
    private static String csv(java.util.List<?> rows){
        var s=new StringJoiner(",");for(Object v:rows)s.add(v.toString());return s.toString();
    }
    private void points(){
        var p=section(draft,"points");var weights=section(p,"potentialPlan");var combat=section(draft,"combat");
        Form f=new Form("Điểm và kỹ năng");
        var auto=toggle(f,"Cộng tiềm năng",Data.bool(p,"autoPotential"));
        f.append("Trọng số 0–100. Ví dụ 3, 1, 1, 0 chia theo tỉ lệ 3:1:1:0.");
        String[] keys={"str","agi","vit","chakra"},labels={"Sức mạnh","Thân pháp","Thể lực","Chakra"};
        TextField[] fields=new TextField[4];for(int k=0;k<4;k++)fields[k]=number(f,labels[k],Data.integer(weights,keys[k],0,100));
        Object bar=combat.get("skillBar");String manual=bar instanceof java.util.List<?> v?csv(v):"";
        int mode="AUTO".equals(bar)?("AREA".equals(combat.get("autoSkillOrder"))?2:1):manual.isEmpty()?0:3;
        var selection=ui.choice(f,"Thanh đánh",mode,"Giữ nguyên","Theo cấp","Ưu tiên diện rộng","Chọn ID thủ công");
        var skill=new TextField("Tối đa 5 ID đã học",manual,30,TextField.ANY);f.append(skill);
        var upgrade=toggle(f,"Cộng kỹ năng theo thanh",Data.bool(p,"autoSkill"));
        form(f,()->{
            int sum=0;var plan=new LinkedHashMap<String,Object>();
            for(int k=0;k<4;k++){int w=read(fields[k],0,100);plan.put(keys[k],w);sum+=w;}
            if(auto.getSelectedIndex()==1&&sum==0)throw new IllegalArgumentException("Cần ít nhất một trọng số dương");
            int n=selection.getSelectedIndex();
            var chosen=n==3?ids(skill.getString(),127,5):java.util.List.of();
            if(n==3&&chosen.isEmpty()||n==0&&upgrade.getSelectedIndex()==1)throw new IllegalArgumentException("Cần chọn thanh kỹ năng");
            p.put("potentialPlan",plan);p.put("autoPotential",auto.getSelectedIndex()==1);p.put("autoSkill",upgrade.getSelectedIndex()==1);
            combat.put("skillBar",n==1||n==2?"AUTO":chosen);combat.put("autoSkillOrder",n==2?"AREA":"LEVEL");
        });
    }
    private void inventory()throws Exception{
        var combat=section(draft,"combat");var eq=section(draft,"equip");var support=section(draft,"support");var pot=section(support,"potion");
        var w=ui.inv.world();Form f=new Form("Sách và trang bị");
        f.append("Chỉ dùng ID sách bạn xác nhận cho phái hiện tại. Để trống để tắt.");
        var book=new TextField("ID sách, cách nhau bằng dấu phẩy",csv(((java.util.List<?>)combat.get("books")).stream().map(v->Data.map(v).get("item")).toList()),600,TextField.ANY);f.append(book);
        var equip=ui.choice(f,"Tự mặc đồ",!Data.bool(eq,"autoEquip")?0:"LEVEL_HIGHER".equals(eq.get("rule"))?1:2,"Tắt","Cấp cao hơn","Ưu tiên MP và HP");
        f.append("Mặc có thể làm khóa món mới. Giữ đồ khóa và đồ đã nâng. Bỏ qua vũ khí chưa xác minh.");
        var warn=ui.choice(f,"Thiếu HP/MP",!Data.bool(pot,"monitor")?0:"STOP_GRIND".equals(support.get("onPotionLow"))?2:1,"Tắt","Báo","Dừng đánh");
        var low=number(f,"Còn tối đa bao nhiêu bình",Data.integer(pot,"lowBelow",0,100));f.append("Không tự mua bình.");
        form(f,()->{
            var books=ids(book.getString(),32767,100);int threshold=read(low,0,100);
            if(!books.isEmpty()&&w.school()==0)throw new IllegalArgumentException("Chọn phái trước khi dùng sách");
            combat.put("autoLearn",!books.isEmpty());
            combat.put("books",books.stream().map(id->Map.of("item",id,"school",w.school(),"gender",w.gender(),"minLevel",1)).toList());
            eq.put("autoEquip",equip.getSelectedIndex()!=0);eq.put("rule",equip.getSelectedIndex()==2?"SUSTAIN_MP_HP":"LEVEL_HIGHER");
            pot.put("monitor",warn.getSelectedIndex()!=0);pot.put("lowBelow",threshold);
            support.put("onPotionLow",warn.getSelectedIndex()==2?"STOP_GRIND":"NOTIFY");
        });
    }
    private void quest(){
        var q=section(draft,"newCharacter");Form f=new Form("Nhiệm vụ đầu game");
        var on=toggle(f,"Chạy khi bật Đánh quái",Data.bool(q,"enabled"));
        var until=number(f,"Dừng ở cấp (2–20)",Data.integer(q,"untilLevel",2,20));
        var school=ui.choice(f,"Phái muốn gia nhập",Data.integer(q,"school",0,6),"Dừng để chọn tay","Kiếm","Tiêu","Kunai","Cung","Đao","Quạt");
        f.append("Chọn phái có thể không hoàn tác được. Thêm bãi tương ứng cấp đích trước khi bắt đầu.");
        form(f,()->{int lv=read(until,2,20);q.put("enabled",on.getSelectedIndex()==1);q.put("untilLevel",lv);q.put("school",school.getSelectedIndex());});
    }
    private void stats()throws Exception{
        Form f=new Form("EXP/giờ theo nhóm 5 cấp");
        var data=new ArrayList<Map<String,Object>>();
        for(Object value:(java.util.List<?>)level.stats.summary(level.server).get("rows"))data.add(Data.map(value));
        data.sort(Comparator.comparingInt((Map<String,Object> v)->((Number)v.get("minLevel")).intValue()).thenComparingLong(v->-((Number)v.get("expPerHour")).longValue()));
        f.append("Đo ít nhất 2 phút mỗi bãi. Xếp theo EXP/giờ trung vị. Không tự sửa bảng.");
        for(var row:data)f.append("\nCấp "+row.get("minLevel")+"–"+row.get("maxLevel")+" · "+map(((Number)row.get("map")).intValue())+"\n"+row.get("expPerHour")+" EXP/h · "+Math.round(((Number)row.get("deathsPerHour")).doubleValue()*10)/10.0+" chết/h · "+Math.round(((Number)row.get("minutes")).doubleValue())+" phút\n");
        f.addCommand(back);f.setCommandListener((c,d)->home());show(f);
    }
    private void preview(){
        Form f=new Form("Xác nhận lên cấp");var p=section(draft,"points");var c=section(draft,"combat");var q=section(draft,"newCharacter");
        boolean enabled=Data.bool(progress,"enabled");
        var plan=section(p,"potentialPlan");
        String weights=plan.get("str")+" : "+plan.get("agi")+" : "+plan.get("vit")+" : "+plan.get("chakra");
        String[] schools={"chọn tay","Kiếm","Tiêu","Kunai","Cung","Đao","Quạt"};
        String attack="AUTO".equals(c.get("skillBar"))?("AREA".equals(c.get("autoSkillOrder"))?"diện rộng":"theo cấp"):
            ((java.util.List<?>)c.get("skillBar")).isEmpty()?"giữ nguyên":c.get("skillBar").toString();
        f.append((enabled?"BẬT":"TẮT")+" · "+rows().size()+" bãi\nTiềm năng "+(Data.bool(p,"autoPotential")?weights:"tắt")+
            "\nCộng kỹ năng "+(Data.bool(p,"autoSkill")?"bật":"tắt")+" · Thanh "+attack+
            "\nSách "+((java.util.List<?>)c.get("books")).size()+" ID · Mặc đồ "+(Data.bool(section(draft,"equip"),"autoEquip")?"bật":"tắt")+
            "\nNhiệm vụ "+(Data.bool(q,"enabled")?"đến cấp "+q.get("untilLevel")+" · phái "+schools[Data.integer(q,"school",0,6)]:"tắt")+
            "\nSau khi lưu hãy bật Vận hành 24/7. Dùng Theo dõi cho Farm đá, Đánh quái cho nhiệm vụ.");
        if(!session.active&&!ui.route.active())f.addCommand(save);f.addCommand(back);
        f.setCommandListener((cmd,d)->ui.safe(()->{
            if(cmd==back){home();return;}
            if(!enabled)q.put("enabled",false);
            level.save(draft);ui.game();
        }));show(f);
    }
}
