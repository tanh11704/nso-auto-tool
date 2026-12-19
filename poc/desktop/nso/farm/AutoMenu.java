package nso.farm;

import java.lang.reflect.Proxy;
import java.util.prefs.Preferences;
import javax.microedition.lcdui.*;
import javax.microedition.midlet.MIDlet;
import static nso.farm.StoneRoute.*;

/** Native MIDP controls, opened from the client's own Auto menu or F6. */
final class AutoMenu {
    final MIDlet owner;
    final Display display;
    final LegacyAccess r;
    final LegacyInventory inv;
    final LegacyGamePort port;
    final StoneRoute route;
    final Command back=new Command("Quay lại",Command.BACK,1);
    private final Command save=new Command("Xem trước",Command.OK,1);
    private final Command start=new Command("Bắt đầu",Command.OK,1);
    private final Command exit=new Command("Về game",Command.BACK,1);
    private static final int[] MAPS={22,10,17,32,38,43,48,138};
    private static final String[] VILLAGES={"Tone · 22","Kojin · 10","Sanzu · 17","Làng chài · 32","Chakumi · 38","Echigo · 43","Oshin · 48","Fearri · 138"};
    private Displayable canvas;
    private Form monitor;
    private StringItem detail;
    private String error="";
    private boolean wasRunning;
    private Preferences prefs;
    AutoMenu(MIDlet midlet)throws Exception{
        owner=midlet;display=Display.getDisplay(owner);
        r=new LegacyAccess(owner.getClass().getClassLoader());
        inv=new LegacyInventory(r);port=new LegacyGamePort(r);route=new StoneRoute(r,inv,port);
    }
    void extendMenu(){
        try{
            Object menu=r.get("a","a",r.type("ci"),null);
            Object rows=r.get("ci","x",r.type("cu"),menu);
            Class<?> callback=r.type("cb");
            Object listener=Proxy.newProxyInstance(callback.getClassLoader(),new Class<?>[]{callback},(proxy,method,args)->{
                if(method.getName().equals("a"))display.callSerially(this::open);
                return null;
            });
            Object button=r.type("bZ").getConstructor(String.class,callback,int.class,Object.class)
                .newInstance("Farm đá",listener,1,null);
            rows.getClass().getMethod("insertElementAt",Object.class,int.class).invoke(rows,button,1);
            r.invoke("ci","b",void.class,menu,new Class<?>[]{r.type("cu")},rows);
        }catch(Exception e){error="Nhấn F6 để mở Farm đá";}
    }
    interface Action{void run()throws Exception;}
    private void safe(Action a){try{a.run();}catch(Exception e){alert(message(e));}}
    private static String message(Exception e){
        String text=e.getMessage();
        return text==null||text.contains("Exception")?"Không đọc được dữ liệu game":text;
    }
    private void alert(String text){
        Alert a=new Alert("Farm đá",text,null,AlertType.INFO);a.setTimeout(Alert.FOREVER);
        if(display.getCurrent() instanceof Alert)display.setCurrent(a,canvas);else display.setCurrent(a);
    }
    void failed(Exception e){
        error=message(e);
        try{if(route.active())route.finish(error);}catch(Exception ignored){}
    }
    void tick()throws Exception{
        if(!route.active())return;
        route.tick();
        if(display.getCurrent()==monitor)detail.setText(summary());
        if(wasRunning&&!route.active()){
            wasRunning=false;
            if(display.getCurrent()!=monitor)alert(route.status);
        }
    }
    void open(){
        safe(()->{
            canvas=(Displayable)r.get("cj","a",r.type("cj"),null);
            if(!port.inGame()&&!route.active()){alert("Vào nhân vật rồi nhấn F6.");return;}
            Object menu=r.get("a","a",r.type("ci"),null);
            if(menu!=null)r.put("ci","a",boolean.class,menu,false);
            if(route.active()){monitor();return;}
            Object self=r.invoke("aM","f",r.type("aM"),null,new Class<?>[0]);
            String identity=r.get("nso.GameMidlet","a",String.class,null)+"/"+r.get("aM","s",String.class,self);
            prefs=Preferences.userNodeForPackage(AutoMenu.class).node(java.util.UUID.nameUUIDFromBytes(identity.getBytes(java.nio.charset.StandardCharsets.UTF_8)).toString());
            home();
        });
    }
    void home(){
        List list=new List("Farm đá • Vũ khí",List.IMPLICIT);
        list.append("Chọn bãi và nâng cấp",null);
        list.append("Bảng đá theo mức cộng",null);
        list.append("Tiến độ và hành trang",null);
        list.append("Cách sử dụng",null);
        list.addCommand(exit);
        list.setCommandListener((c,d)->safe(()->{
            if(c==exit){display.setCurrent(canvas);return;}
            switch(list.getSelectedIndex()){
                case 0 -> settings();
                case 1 -> guide();
                case 2 -> monitor();
                case 3 -> alert("Mặc vũ khí khóa từ cấp 10. Chọn bãi quái và làng có Kenshinto. Đủ điểm đá hoặc túi chạm ngưỡng thì về làng. Chỉ ghép 4 đá khóa cùng cấp. Thiếu đá sẽ ra bãi tiếp. Nhấn F6 để xem hoặc dừng.");
            }
        }));
        display.setCurrent(list);
    }
    private static TextField number(Form f,String label,int value){
        var field=new TextField(label,String.valueOf(value),9,TextField.NUMERIC);f.append(field);return field;
    }
    private static int read(TextField field,int min,int max){
        try{int n=Integer.parseInt(field.getString());if(n>=min&&n<=max)return n;}catch(NumberFormatException ignored){}
        throw new IllegalArgumentException(field.getLabel()+" cần từ "+min+" đến "+max);
    }
    private String label(LegacyInventory.Item i)throws Exception{
        Object template=r.get("aT","a",r.type("aW"),i.object());
        return r.get("aW","C",String.class,template)+" +"+i.upgrade()+" · ID "+i.id();
    }
    private void settings()throws Exception{
        var w=inv.world();var item=weapon(w);
        int max=(int)r.invoke("aT","N",int.class,item.object(),new Class<?>[0]);
        if(max<=item.upgrade())throw new IllegalStateException("Vũ khí đã đạt cấp tối đa");
        Form f=new Form("Farm và đập");
        f.append(label(item)+"\n"+w.yen()+" Yên · "+inv.bagFree()+" ô trống");
        var field=number(f,"Map quái",prefs.getInt("field",inv.village(w.map())?0:w.map()));
        if(inv.village(w.map())&&prefs.getInt("field",-1)<0)field.setString("");
        var village=new ChoiceGroup("Làng về",Choice.POPUP,VILLAGES,null);
        for(int i=0;i<MAPS.length;i++)if(MAPS[i]==prefs.getInt("village",w.map()))village.setSelectedIndex(i,true);
        f.append(village);
        var target=number(f,"Đích cộng (tối đa "+max+")",Math.max(item.upgrade()+1,Math.min(max,prefs.getInt("goal",item.upgrade()+1))));
        var free=number(f,"Về khi còn ≤ ô trống",prefs.getInt("free",4));
        var limit=new ChoiceGroup("Cấp đá tối đa",Choice.POPUP);
        limit.append("Tự chọn từng bước",null);
        for(int k=1;k<=12;k++)limit.append("Đá "+k,null);
        limit.setSelectedIndex(prefs.getInt("limit",0),true);f.append(limit);
        var reserve=number(f,"Yên giữ lại",prefs.getInt("reserve",5000));
        var tries=number(f,"Tổng lần đập",prefs.getInt("tries",10));
        var streak=number(f,"Dừng sau số lần trượt",prefs.getInt("streak",3));
        f.addCommand(save);f.addCommand(back);
        f.setCommandListener((c,d)->safe(()->{
            if(c==back){home();return;}
            var cfg=new Settings(read(field,0,255),MAPS[village.getSelectedIndex()],read(free,1,99),read(target,item.upgrade()+1,max),
                limit.getSelectedIndex(),read(reserve,0,999999999),read(tries,1,50),read(streak,1,20));
            if(inv.village(cfg.field()))throw new IllegalArgumentException("Map quái không được là làng hoặc trường");
            preview(cfg,item,f);
        }));
        display.setCurrent(f);
    }
    private void preview(Settings cfg,LegacyInventory.Item item,Form previous)throws Exception{
        Form f=new Form("Xác nhận");
        f.append(label(item)+" → +"+cfg.goal()+"\nMap "+cfg.field()+" ↔ làng "+cfg.village());
        for(int lv=item.upgrade();lv<cfg.goal();lv++){
            var n=route.need(lv,cfg.limit());
            int[] weights=route.table("W");
            if(weights[n.maxGrade()-1]*18L<n.power())throw new IllegalArgumentException("Không đủ 18 ô ở +"+lv+". Hãy tăng cấp đá tối đa.");
            f.append(row(lv,n));
        }
        f.append("Chỉ Yên · giữ "+cfg.reserve()+". Tối đa "+cfg.attempts()+" lần. Tự tháo và mặc lại. Có thể trượt hoặc tụt cấp. Dừng nếu tụt cấp.");
        f.addCommand(start);f.addCommand(back);
        f.setCommandListener((c,d)->safe(()->{
            if(c==back){display.setCurrent(previous);return;}
            prefs.putInt("field",cfg.field());prefs.putInt("village",cfg.village());prefs.putInt("goal",cfg.goal());
            prefs.putInt("limit",cfg.limit());prefs.putInt("reserve",cfg.reserve());prefs.putInt("free",cfg.free());
            prefs.putInt("tries",cfg.attempts());prefs.putInt("streak",cfg.streak());
            route.start(cfg,item);wasRunning=true;error="";display.setCurrent(canvas);
        }));
        display.setCurrent(f);
    }
    private String row(int lv,Need n)throws Exception{
        var recipe=WeaponRecipe.match(lv,route.table("W"),route.table("Z")[lv],n.cap());
        String mix="Tính lại theo dữ liệu game";
        if(recipe!=null&&recipe.grades().get(0)<=n.maxGrade()){
            var parts=new java.util.StringJoiner(" + ");
            for(int grade:new java.util.LinkedHashSet<>(recipe.grades()))
                parts.add(java.util.Collections.frequency(recipe.grades(),grade)+"×Đ"+grade);
            mix="Ưu tiên "+parts;
        }
        return "\n+"+lv+" → +"+(lv+1)+"   "+n.cap()+"%\n"+n.power()+" điểm · đá ≤ "+n.maxGrade()+"\n"+mix+"\n"+n.cost()+" Yên/lần\n";
    }
    void guide()throws Exception{
        Form f=new Form("Trần vũ khí");
        f.append("Đọc từ server. Đá nhỏ có thể phối hợp. Trần không bảo đảm thành công.\n");
        int count=Math.min(16,route.table("ae").length);
        for(int i=0;i<count;i++)f.append(row(i,route.need(i,0)));
        f.addCommand(back);f.setCommandListener((c,d)->home());display.setCurrent(f);
    }
    private String summary()throws Exception{
        var w=inv.world();StringBuilder b=new StringBuilder(error.isEmpty()?route.status:error);
        b.append("\n").append(route.stats()).append("\nMap ").append(w.map()).append(" · ").append(w.yen()).append(" Yên\nTrống ").append(inv.bagFree()).append(" ô");
        for(int k=0;k<12;k++)if(w.count(k)>0)b.append("\nĐá ").append(k+1).append(" × ").append(w.count(k));
        return b.toString();
    }
    void monitor()throws Exception{
        monitor=new Form("Tiến độ");detail=new StringItem(null,summary());monitor.append(detail);
        Command stop=new Command("Dừng",Command.STOP,1);
        if(route.active())monitor.addCommand(stop);
        monitor.addCommand(exit);
        monitor.setCommandListener((c,d)->safe(()->{
            if(c==stop){route.stop();detail.setText(summary());monitor.removeCommand(stop);}
            else display.setCurrent(canvas);
        }));
        display.setCurrent(monitor);
    }
}
