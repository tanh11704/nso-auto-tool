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
    final TouchPanel touch;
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
    Preferences prefs;
    private DesktopSession session;
    DesktopSession session(){return session;}
    private Form dashboard;
    private StringItem sessionInfo;
    private final Command enable=new Command("Bật",Command.OK,1);
    private final Command disable=new Command("Dừng 24/7",Command.STOP,1);
    private final Command journal=new Command("Nhật ký",Command.SCREEN,2);
    private final Command notifySettings=new Command("Thông báo",Command.SCREEN,3);
    ChoiceGroup choice(Form form,String title,int selected,String... names){
        var group=new ChoiceGroup(title,Choice.POPUP,names,null);
        group.setSelectedIndex(selected,true);form.append(group);return group;
    }
    private static char[] take(TextField field){
        char[] data=new char[field.size()];field.getChars(data);field.setString("");return data;
    }
    void operations(){
        Form f=new Form("Vận hành 24/7");
        dashboard=f;sessionInfo=new StringItem(null,session.summary());f.append(sessionInfo);
        f.addCommand(exit);f.addCommand(journal);f.addCommand(notifySettings);
        if(session.active){
            f.addCommand(disable);
            f.setCommandListener((c,d)->safe(()->{
                if(c==disable){session.stop("Đã dừng");operations();}
                else sessionCommand(c);
            }));
        }else{
            var mode=choice(f,"Chế độ",prefs.getInt("mode",DesktopSession.GRIND),"Theo dõi / Farm đá","Đánh quái tại bãi hiện tại","Quạt buff");
            f.append("Farm đá: bật Theo dõi, rồi chọn bãi và nâng cấp. Cài di chuyển và skill trong mục Quạt buff.");
            f.append("Đánh quái · Hồi sinh");
            var remap=choice(f,"Hồi sinh khi đánh quái",prefs.getInt("remap",1),"Chờ đồng đội","Về làng rồi quay lại");
            var wait=number(f,"Chờ hồi sinh (giây)",prefs.getInt("wait",60));
            f.append("Quạt · Chỉ dùng khi chọn Quạt");
            var target=new TextField("Quạt · tên đồng đội",prefs.get("target",""),40,TextField.ANY);f.append(target);
            var fanWait=number(f,"Quạt · chờ về làng (giây)",prefs.getInt("fanWait",30));
            f.append("Hành trang và giới hạn");
            var bag=number(f,"Báo khi còn ≤ ô trống",prefs.getInt("bag",1));
            var bagAction=choice(f,"Khi túi đầy",prefs.getInt("bagAction",0),"Thông báo","Dừng tác vụ","Tiếp tục");
            var deaths=number(f,"Số lần chết/giờ (0 tắt)",prefs.getInt("deaths",0));
            var stop=choice(f,"Khi đạt giới hạn",prefs.getInt("deathAction",0),"Thông báo","Dừng tác vụ","Lùi bãi theo cấp");
            var zone=new TextField("Múi giờ",session.zone.getId(),64,TextField.ANY);f.append(zone);
            f.append("Để trống cả hai ô nếu không muốn tự đăng nhập lại. Chỉ giữ trong RAM của phiên này.");
            var user=new TextField("Tài khoản","",80,TextField.ANY|TextField.SENSITIVE);
            var pass=new TextField("Mật khẩu","",128,TextField.PASSWORD|TextField.SENSITIVE);
            f.append(user);f.append(pass);f.addCommand(enable);
            f.setCommandListener((c,d)->safe(()->{
                if(c!=enable){pass.setString("");user.setString("");sessionCommand(c);return;}
                int m=mode.getSelectedIndex(),seconds=read(wait,10,600),fan=m==DesktopSession.FAN?read(fanWait,10,600):prefs.getInt("fanWait",30);
                int field=(short)r.get("cF","W",short.class,null);
                if(m==DesktopSession.GRIND&&inv.village(field)&&!session.levels.starter())throw new IllegalArgumentException("Hãy đến bãi quái trước");
                java.time.ZoneId tz;
                try{tz=java.time.ZoneId.of(zone.getString().trim());}
                catch(java.time.DateTimeException e){throw new IllegalArgumentException("Múi giờ không hợp lệ");}
                var cfg=new DesktopSession.Options(m,field,remap.getSelectedIndex()==1,m==DesktopSession.FAN?fan:seconds,
                    read(bag,0,10),bagAction.getSelectedIndex(),read(deaths,0,60),stop.getSelectedIndex(),target.getString().trim(),tz);
                String account=user.getString().trim();user.setString("");
                session.start(cfg,account,take(pass));
                prefs.putInt("mode",m);prefs.putInt("remap",remap.getSelectedIndex());prefs.putInt("wait",seconds);
                prefs.putInt("fanWait",fan);prefs.putInt("bag",cfg.bagThreshold());prefs.putInt("bagAction",cfg.bagAction());
                prefs.putInt("deaths",cfg.deathLimit());prefs.putInt("deathAction",stop.getSelectedIndex());
                prefs.put("zone",tz.getId());prefs.put("target",cfg.target());game();
            }));
        }
        show(f);
    }
    private void sessionCommand(Command c)throws Exception{
        if(c==journal){
            var f=new Form("Nhật ký · 200 sự kiện");f.append(session.history());f.addCommand(back);
            f.setCommandListener((cmd,d)->operations());show(f);
        }else if(c==notifySettings)notificationForm();
        else game();
    }
    private void notificationForm()throws Exception{
        var f=new Form("Thông báo · phiên này");
        var status=session.notifier==null?java.util.Map.<String,Object>of():session.notifier.status();
        var kind=choice(f,"Kênh","discord".equals(status.get("kind"))?2:status.isEmpty()?0:1,"Tắt","Telegram","Discord");
        var chat=new TextField("Chat ID Telegram",(String)status.getOrDefault("chatId",""),66,TextField.ANY);
        var token=new TextField("Token hoặc URL webhook","",512,TextField.PASSWORD|TextField.SENSITIVE);
        f.append(chat);f.append(token);f.append("Khi lưu, nhập lại khóa. Tin gửi không gồm tên nhân vật.");
        Command apply=new Command("Lưu",Command.OK,1),test=new Command("Gửi thử",Command.SCREEN,2);
        if(!status.isEmpty()){f.addCommand(test);f.append("Đã gửi "+status.get("sent")+" · "+status.get("lastError"));}
        f.addCommand(apply);f.addCommand(back);
        f.setCommandListener((c,d)->safe(()->{
            if(c==apply){
                int k=kind.getSelectedIndex();
                try{session.configureNotice(k==2?"discord":"telegram",k==1?chat.getString().trim():"",take(token),k!=0);}
                catch(Exception e){throw new IllegalArgumentException("Đã tắt thông báo. Kiểm tra kênh và khóa.");}
            }else if(c==test){session.notifier.test();token.setString("");alert("Đã xếp hàng gửi thử");return;}
            token.setString("");operations();
        }));
        show(f);
    }

    AutoMenu(MIDlet midlet)throws Exception{
        owner=midlet;display=Display.getDisplay(owner);touch=new TouchPanel(this);
        r=new LegacyAccess(owner.getClass().getClassLoader());
        inv=new LegacyInventory(r);port=new LegacyGamePort(r);route=new StoneRoute(r,inv,port);
        route.reviveWait=()->session==null?60:session.reviveWait();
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
            Object ops=Proxy.newProxyInstance(callback.getClassLoader(),new Class<?>[]{callback},(proxy,method,args)->{
                if(method.getName().equals("a"))display.callSerially(()->open(true));
                return null;
            });
            Object item=r.type("bZ").getConstructor(String.class,callback,int.class,Object.class)
                .newInstance("Vận hành 24/7",ops,2,null);
            rows.getClass().getMethod("insertElementAt",Object.class,int.class).invoke(rows,item,2);
            Object levelButton=Proxy.newProxyInstance(callback.getClassLoader(),new Class<?>[]{callback},(proxy,method,args)->{
                if(method.getName().equals("a"))display.callSerially(this::openLevels);
                return null;
            });
            Object lv=r.type("bZ").getConstructor(String.class,callback,int.class,Object.class)
                .newInstance("Lên cấp",levelButton,3,null);
            rows.getClass().getMethod("insertElementAt",Object.class,int.class).invoke(rows,lv,3);
            Object farm=Proxy.newProxyInstance(callback.getClassLoader(),new Class<?>[]{callback},(proxy,method,args)->{
                if(method.getName().equals("a"))display.callSerially(()->open(false,false,true));
                return null;
            });
            Object quick=r.type("bZ").getConstructor(String.class,callback,int.class,Object.class)
                .newInstance("Farm tự động",farm,4,null);
            rows.getClass().getMethod("insertElementAt",Object.class,int.class).invoke(rows,quick,1);
            r.invoke("ci","b",void.class,menu,new Class<?>[]{r.type("cu")},rows);
        }catch(Exception e){error="Chọn Auto → Farm đá";}
    }
    interface Action{void run()throws Exception;}
    void safe(Action a){try{a.run();}catch(Exception e){alert(message(e));}}
    private static String message(Exception e){
        String text=e.getMessage();
        return text==null||text.contains("Exception")?"Không đọc được dữ liệu game":text;
    }
    void alert(String text){
        touch.message(text);
    }
    void failed(Exception e){
        error=message(e);
        if(session!=null&&session.active)try{
            session.event("ERROR",java.util.Map.of("error","SESSION_FAILED"));
            session.stop("Lỗi vận hành");alert("Vận hành đã dừng · "+error);
        }catch(Exception ignored){}
        try{if(route.active())route.finish(error);}catch(Exception ignored){}
    }
    void tick()throws Exception{
        if(session!=null){
            session.tick(System.currentTimeMillis());
            if(dashboard!=null&&visible(dashboard)){sessionInfo.setText(session.summary());touch.repaint();}
            if(!session.notice.isEmpty()){
                String notice=session.notice;session.notice="";
                if(!visible(dashboard))alert(notice);
            }
        }
        if(session!=null&&port.inGame()){
            // Learning mob levels must never stop a running task.
            try{session.levels.mobs.observe(System.currentTimeMillis());}catch(Exception ignored){}
        }
        if(route.active()&&(session==null||!session.levels.busy()))route.tick();
        if(route.active())wasRunning=true;
        if(!wasRunning&&!route.active()||!port.inGame()||session!=null&&session.active&&session.policy.online<0)return;
        if(visible(monitor)){detail.setText(summary());touch.repaint();}
        if(wasRunning&&!route.active()){
            wasRunning=false;
            if(!visible(monitor))alert(route.status);
        }
    }
    void open(){open(false);}
    void openLevels(){open(false,true);}
    void open(boolean ops){open(ops,false);}
    private void open(boolean ops,boolean levels){open(ops,levels,false);}
    private void open(boolean ops,boolean levels,boolean farm){open(ops,levels,farm,false);}
    private void open(boolean ops,boolean levels,boolean farm,boolean fan){open(ops,levels,farm,fan,false);}
    private void open(boolean ops,boolean levels,boolean farm,boolean fan,boolean day){
        safe(()->{
            canvas=(Displayable)r.get("cj","a",r.type("cj"),null);
            if(!port.inGame()&&session!=null){operations();return;}
            if(!port.inGame()&&!route.active()){alert("Vào nhân vật rồi chọn Auto.");return;}
            Object menu=r.get("a","a",r.type("ci"),null);
            if(menu!=null)r.put("ci","a",boolean.class,menu,false);
            String key=DesktopSession.current(r);
            if(session!=null&&!session.matches(key)){session.dispose();session=null;}
            Object self=r.invoke("aM","f",r.type("aM"),null,new Class<?>[0]);
            String identity=r.get("nso.GameMidlet","a",String.class,null)+"/"+r.get("aM","s",String.class,self);
            prefs=Preferences.userNodeForPackage(AutoMenu.class).node(java.util.UUID.nameUUIDFromBytes(identity.getBytes(java.nio.charset.StandardCharsets.UTF_8)).toString());
            if(session==null)session=new DesktopSession(this,key);
            if(day){session.day.open();return;}
            if(fan){session.fan.open(false);return;}
            if(farm){session.farm.home();return;}
            if(levels){new LevelMenu(this,session).home();return;}
            if(ops){operations();return;}
            if(route.active()){monitor();return;}
            home();
        });
    }
    void game(){
        touch.close();
        if(canvas!=null)display.setCurrent(canvas);
    }
    void show(Displayable model){touch.open(model);}
    private boolean visible(Displayable model){return display.getCurrent()==touch&&touch.page()==model;}
    void hub(){
        safe(()->{
            canvas=(Displayable)r.get("cj","a",r.type("cj"),null);
            List menu=new List("Tự động",List.IMPLICIT);
            menu.append("Farm tự động",null);menu.append("Lên cấp",null);
            menu.append("Farm đá",null);menu.append("Vận hành 24/7",null);menu.append("Quạt buff",null);menu.append("Nhiệm vụ ngày",null);
            menu.addCommand(exit);
            menu.setCommandListener((cmd,d)->{
                if(cmd==exit){game();return;}
                switch(menu.getSelectedIndex()){
                    case 0 -> open(false,false,true);
                    case 1 -> openLevels();
                    case 2 -> open();
                    case 3 -> open(true);
                    case 4 -> open(false,false,false,true);
                    case 5 -> open(false,false,false,false,true);
                }
            });
            show(menu);
        });
    }
    void home(){
        List list=new List("Farm đá • Vũ khí",List.IMPLICIT);
        list.append("Chọn bãi và nâng cấp",null);
        list.append("Bảng đá theo mức cộng",null);
        list.append("Tiến độ và hành trang",null);
        list.append("Cách sử dụng",null);
        list.append("Vận hành 24/7",null);
        list.append("Lên cấp",null);
        list.addCommand(exit);
        list.setCommandListener((c,d)->safe(()->{
            if(c==exit){game();return;}
            switch(list.getSelectedIndex()){
                case 4 -> operations();
                case 5 -> openLevels();
                case 0 -> settings();
                case 1 -> guide();
                case 2 -> monitor();
                case 3 -> alert("Mặc vũ khí khóa từ cấp 10. Chọn bãi quái và làng có Kenshinto. Đủ điểm đá hoặc túi chạm ngưỡng thì về làng. Chỉ ghép 4 đá khóa cùng cấp. Thiếu đá sẽ ra bãi tiếp. Chạm Farm đá để xem hoặc dừng.");
            }
        }));
        show(list);
    }
    static TextField number(Form f,String label,int value){
        var field=new TextField(label,String.valueOf(value),9,TextField.NUMERIC);f.append(field);return field;
    }
    static int read(TextField field,int min,int max){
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
        show(f);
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
            if(c==back){show(previous);return;}
            prefs.putInt("field",cfg.field());prefs.putInt("village",cfg.village());prefs.putInt("goal",cfg.goal());
            prefs.putInt("limit",cfg.limit());prefs.putInt("reserve",cfg.reserve());prefs.putInt("free",cfg.free());
            prefs.putInt("tries",cfg.attempts());prefs.putInt("streak",cfg.streak());
            if(!session.allowsFarm())throw new IllegalStateException("Hãy dừng chế độ 24/7 hiện tại");
            if(session.levels.safeField(inv.world().level(),cfg.field(),System.currentTimeMillis())!=cfg.field())
                throw new IllegalStateException("Bãi đang tránh sau khi chết. Chọn bãi lùi trong Farm đá.");
            route.start(cfg,item);wasRunning=true;error="";game();
        }));
        show(f);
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
        f.addCommand(back);f.setCommandListener((c,d)->home());show(f);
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
            else game();
        }));
        show(monitor);
    }
}
