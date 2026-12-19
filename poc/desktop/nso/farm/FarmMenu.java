package nso.farm;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.prefs.Preferences;
import javax.microedition.lcdui.*;
import static nso.farm.DesktopSession.*;

/** Settings owned only by the PC grinder. Restore the native menu when it stops. */
final class FarmMenu {
    private record Setting(String field,String label,int initial,int... choices){
        boolean toggle(){return choices.length==0;}
    }
    private static Setting flag(String key,String label,boolean on){
        return new Setting(key,label,on?1:0);
    }
    private static final String[] titles={"Đánh quái","Nhặt đồ","Nhặt đá","Hồi phục","Kỹ năng và né PK"};
    private static final Setting[][] groups={
        {flag("bG","Quái thường",true),flag("bH","Tinh anh",true),flag("bI","Thủ lĩnh",true),
         flag("bM","Săn TATL",false),flag("bK","Đổi khu khi hết mục tiêu",false),
         new Setting("aF","Tầm đánh (-1 tự do)",-1,-1,50,100,150,200,300,500,1000,2000)},
        {flag("bR","Yên",true),flag("bT","Trang bị",true),new Setting("eF","Trang bị từ cấp",1,1,10,20,30,40,50,60),
         flag("bP","Bình HP / MP",true),new Setting("eC","Bình từ cấp",1,1,10,30,50,70),
         flag("bU","Vật phẩm nhiệm vụ",false),flag("bV","SVC",false),
         new Setting("aI","Tầm nhặt",150,50,100,150,200,300,500,1000,2000)},
        {flag("bQ","Nhặt đá",false),new Setting("eD","Đá từ cấp",1,1,2,3,4,5,6,7)},
        {flag("bq","Tự hồi HP",true),new Setting("dn","HP dưới (%)",50,10,20,30,40,50,60,70,80,90),
         flag("br","Tự hồi MP",true),new Setting("do","MP dưới (%)",20,10,20,30,40,50,60,70,80,90)},
        {flag("bt","Kỹ năng hỗ trợ",false),flag("bY","Dùng phân thân",false),flag("bJ","Né PK gần",false),
         flag("cb","Luyện TTTT",false),flag("cc","Luyện TTTC",false)}
    };
    private final AutoMenu ui;
    private final DesktopSession session;
    private final Preferences prefs;
    private short[] savedIds,temporaryIds;
    private final Map<String,Object> original=new LinkedHashMap<>();
    FarmMenu(AutoMenu ui,DesktopSession session){
        this.ui=ui;this.session=session;prefs=ui.prefs.node("farm");
    }
    private int index(Setting s,boolean defaults){
        int value=defaults?s.initial:prefs.getInt(s.field,s.initial);
        if(s.toggle())return value==1?1:0;
        for(int i=0;i<s.choices.length;i++)if(s.choices[i]==value)return i;
        return java.util.Arrays.binarySearch(s.choices,s.initial);
    }
    private void write(String field,Object value)throws Exception{
        Class<?> type=value instanceof Boolean?boolean.class:int.class;
        String owner=field.equals("aI")||field.equals("aF")?"B":"aM";
        if(!original.containsKey(field))original.put(field,ui.r.get(owner,field,type,null));
        ui.r.put(owner,field,type,null,value);
    }
    void apply()throws Exception{
        // B.b(aW) accepts IDs before evaluating any group, even when bQ is off.
        // Swap only the in-memory list. Keep its shape for the native editor.
        short[] current=(short[])ui.r.get("B","c",short[].class,null);
        if(current!=temporaryIds){
            savedIds=current;
            temporaryIds=new short[current.length];
            java.util.Arrays.fill(temporaryIds,(short)-1);
            ui.r.put("B","c",short[].class,null,temporaryIds);
        }
        for(var group:groups)for(var s:group){
            int i=index(s,false);
            if(s.toggle())write(s.field,i==1);else write(s.field,s.choices[i]);
        }
        // Native stone merging and party following can otherwise leak in from RMS.
        write("bS",false);write("bL",false);write("bN",false);write("bO",false);
    }
    void restore()throws Exception{
        if(temporaryIds!=null&&ui.r.get("B","c",short[].class,null)==temporaryIds)
            ui.r.put("B","c",short[].class,null,savedIds);
        savedIds=temporaryIds=null;
        for(var entry:original.entrySet())write(entry.getKey(),entry.getValue());
        original.clear();
    }
    private boolean running(){return session.active&&session.options.mode()==GRIND;}
    void home(){
        List list=new List("Farm tự động",List.IMPLICIT);
        list.append(running()?"Dừng farm":"Bắt đầu tại bãi",null);
        for(int i=0;i<titles.length;i++){
            int n=0,total=0;
            for(var s:groups[i])if(s.toggle()){total++;n+=index(s,false);}
            list.append(titles[i]+" · "+(total==1?(n==1?"Bật":"Tắt"):n+"/"+total),null);
        }
        list.append("Vận hành 24/7",null);
        list.addCommand(ui.back);
        list.setCommandListener((c,d)->ui.safe(()->{
            if(c==ui.back){ui.hub();return;}
            int i=list.getSelectedIndex();
            if(i==0){
                if(running()){session.stop("Đã dừng farm");home();}
                else start();
            }else if(i<=titles.length)edit(i-1,false);
            else ui.operations();
        }));
        ui.show(list);
    }
    private void start()throws Exception{
        if(session.active||ui.route.active())throw new IllegalStateException("Dừng tác vụ đang chạy trước khi farm");
        int field=session.levels.map();
        if(ui.inv.village(field)&&!session.levels.starter())throw new IllegalArgumentException("Hãy đến bãi quái trước");
        var p=ui.prefs;
        session.start(new Options(GRIND,field,p.getInt("remap",1)==1,p.getInt("wait",60),
            p.getInt("bag",1),p.getInt("bagAction",0),p.getInt("deaths",0),p.getInt("deathAction",0),
            "",session.zone),"",new char[0]);
        ui.game();
    }
    private void edit(int group,boolean defaults){
        Form f=new Form(titles[group]);
        var settings=groups[group];
        var controls=new ChoiceGroup[settings.length];
        for(int i=0;i<settings.length;i++){
            var s=settings[i];
            var names=s.toggle()?new String[]{"Tắt","Bật"}:
                java.util.Arrays.stream(s.choices).mapToObj(String::valueOf).toArray(String[]::new);
            controls[i]=ui.choice(f,s.label,index(s,defaults),names);
        }
        if(group==1)f.append("Khi farm, bộ lọc nhóm thay thế danh sách ID của game.");
        if(group==2)f.append("Chỉ nhặt vào túi. Muốn ghép đá và đập vũ khí, mở Farm đá riêng.");
        if(group==4)f.append("TTTT và TTTC có thể tiêu hao vật phẩm trong túi.");
        Command save=new Command("Lưu",Command.OK,1),reset=new Command("Mặc định nhóm",Command.SCREEN,2);
        f.addCommand(ui.back);f.addCommand(save);f.addCommand(reset);
        f.setCommandListener((c,d)->ui.safe(()->{
            if(c==reset){edit(group,true);return;}
            if(c==save){
                if(group==0&&controls[0].getSelectedIndex()+controls[1].getSelectedIndex()+controls[2].getSelectedIndex()==0)
                    throw new IllegalArgumentException("Chọn ít nhất một loại quái");
                for(int i=0;i<settings.length;i++){
                    var s=settings[i];int selected=controls[i].getSelectedIndex();
                    prefs.putInt(s.field,s.toggle()?selected:s.choices[selected]);
                }
                if(running()&&!original.isEmpty())apply();
            }
            home();
        }));
        ui.show(f);
    }
}
