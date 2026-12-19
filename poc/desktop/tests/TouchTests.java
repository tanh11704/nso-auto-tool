package nso.farm;

import static nso.farm.PacketMappingTests.*;
import java.util.*;
import java.util.concurrent.*;
import java.nio.file.Files;
import javax.microedition.lcdui.*;
import org.microemu.MIDletBridge;

/** Touch-only control of every Auto screen: tap, toggle, pick, on-screen keyboard, swipe, commands. */
final class TouchTests {
    private static Display display;
    private static TouchPanel panel;
    private static <T> T on(Callable<T> task)throws Exception{
        var f=new FutureTask<>(task);display.callSerially(f);return f.get(5,TimeUnit.SECONDS);
    }
    private static void tap(String label)throws Exception{
        on(()->{
            int[] p=panel.locate(label);
            check(p!=null,"no control '"+label+"' on "+panel.getTitle()+" "+panel.labels());
            panel.pointerPressed(p[0],p[1]);panel.pointerReleased(p[0],p[1]);return null;
        });
    }
    private static void swipe(int dy)throws Exception{
        on(()->{
            panel.locate("");int x=panel.getWidth()/2,y=panel.getHeight()/2;
            panel.pointerPressed(x,y);
            for(int i=1;i<=5;i++)panel.pointerDragged(x,y-dy*i/5);
            panel.pointerReleased(x,y-dy);return null;
        });
    }
    /** setCurrent is asynchronous in MicroEmulator: wait until the expected screen is shown. */
    private static String title()throws Exception{
        String t="";
        for(int i=0;i<50;i++){
            t=on(()->display.getCurrent()==panel?panel.getTitle():"<game>");
            if(!t.equals("<game>")||panel.page()==null)break;
            Thread.sleep(20);
        }
        return t;
    }
    private static void scrollTo(String label)throws Exception{
        for(int i=0;i<40&&on(()->panel.locate(label))==null;i++)swipe(60);
    }
    private static void type(String keys)throws Exception{for(char c:keys.toCharArray())tap(String.valueOf(c));}

    static void client()throws Exception{
        var midlet=MIDletBridge.getCurrentMIDlet();
        display=Display.getDisplay(midlet);
        var ui=new AutoMenu(midlet);panel=ui.touch;

        // Generic form: every control the Auto screens use.
        var f=new Form("Thử cảm ứng");
        var toggle=ui.choice(f,"Bật thử",0,"Tắt","Bật");
        var pick=ui.choice(f,"Chọn chế độ",0,"Một","Hai","Ba");
        var number=AutoMenu.number(f,"Số lượt",10);
        var secret=new TextField("Mật khẩu","",20,TextField.ANY|TextField.PASSWORD);f.append(secret);
        for(int i=0;i<25;i++)f.append("Dòng mô tả dài số "+i+" để cần cuộn danh sách.");
        var ok=new Command("Lưu",Command.OK,1);var more=new Command("Gửi thử",Command.SCREEN,2);
        var back=new Command("Quay lại",Command.BACK,1);
        f.addCommand(ok);f.addCommand(more);f.addCommand(back);
        var got=new ArrayList<String>();
        f.setCommandListener((c,d)->got.add(c.getLabel()));
        on(()->{ui.show(f);return null;});
        check("Thử cảm ứng".equals(title()),"form opens on touch panel");

        tap("Bật thử");check(toggle.getSelectedIndex()==1,"tap toggles Tắt/Bật");
        tap("Bật thử");check(toggle.getSelectedIndex()==0,"tap toggles back");
        tap("Chọn chế độ");check("Chọn chế độ".equals(on(()->panel.locate("Ba")!=null?"Chọn chế độ":"")),"picker lists options");
        tap("Ba");check(pick.getSelectedIndex()==2&&on(()->panel.locate("Số lượt"))!=null,"pick option returns to form");
        tap("Chọn chế độ");tap("Quay lại");check(pick.getSelectedIndex()==2&&got.isEmpty(),"picker back keeps value");
        ok("TOUCH tap toggle, picker select and back");

        tap("Số lượt");check(on(()->panel.locate("Xong"))!=null&&on(()->panel.locate("q"))==null,"numeric keypad");
        tap("Xóa hết");type("12");tap("⌫");type("5");tap("Xong");
        check("15".equals(number.getString()),"numeric keyboard sets value "+number.getString());
        tap("Số lượt");type("9");tap("Hủy");check("15".equals(number.getString()),"cancel keeps value");
        tap("Mật khẩu");type("a");tap("ABC");type("B");tap("#+=");type("!");tap("Xong");
        check("aB!".equals(secret.getString()),"text keyboard with shift and symbols "+secret.getString());
        check(on(()->panel.locate("Mật khẩu"))!=null,"back to form after keyboard");
        ok("TOUCH on-screen keyboard: numeric, text, shift, symbols, cancel");

        int before=on(panel::offset);swipe(80);
        check(on(panel::offset)>before&&got.isEmpty()&&toggle.getSelectedIndex()==0,"swipe scrolls without tapping");
        on(()->{panel.keyPressed(panel.getKeyCode(Canvas.UP));return null;});
        check(on(panel::offset)<before+80,"arrow key scrolls");
        scrollTo("Gửi thử");tap("Gửi thử");check(got.equals(java.util.List.of("Gửi thử")),"extra command row "+got);
        tap("Lưu");tap("Quay lại");check(got.equals(java.util.List.of("Gửi thử","Lưu","Quay lại")),"footer buttons "+got);
        ok("TOUCH swipe scroll, arrow keys, command rows and footer buttons");

        on(()->{ui.alert("Thông báo thử");return null;});
        check(on(()->panel.locate("Đóng"))!=null,"alert on panel");tap("Đóng");
        check("Thử cảm ứng".equals(title()),"alert returns to page");
        ok("TOUCH notice close returns to the open page");

        // Real Auto screens without F6/F7/F8.
        on(()->{ui.hub();return null;});
        check("Tự động".equals(title()),"hub "+title());
        tap("Farm tự động");tap("Nhặt đá · Tắt");tap("Nhặt đá");tap("Lưu");
        tap("Nhặt đá · Bật");scrollTo("Mặc định nhóm");tap("Mặc định nhóm");tap("Lưu");
        check(on(()->panel.locate("Nhặt đá · Tắt"))!=null,"reset pickup");
        scrollTo("Lọc ID và dọn túi");tap("Lọc ID và dọn túi");
        tap("Chỉ nhặt ID");type("900");tap("Xong");tap("Lưu");
        check(ui.prefs.node("farm").get("filter","").equals("900"),"saved pickup ID");
        scrollTo("Lọc ID và dọn túi");tap("Lọc ID và dọn túi");
        scrollTo("Mặc định nhóm");tap("Mặc định nhóm");tap("Lưu");
        check(ui.prefs.node("farm").get("filter","x").isEmpty(),"reset pickup ID");
        scrollTo("Xử lý PK");tap("Xử lý PK");tap("Quay lại");
        tap("Quay lại");
        tap("Lên cấp");check("Lên cấp".equals(title()),"hub -> Lên cấp "+title());
        tap(on(()->panel.labels().stream().filter(l->l.startsWith("Bãi theo cấp")).findFirst().orElse("Bãi theo cấp")));check("Bãi theo cấp".equals(title()),"bands "+title());
        tap("Quay lại");tap("Về game");check("<game>".equals(title()),"back to game");
        on(()->{ui.hub();return null;});tap("Vận hành 24/7");
        check("Vận hành 24/7".equals(title())&&on(()->panel.locate("Bật"))!=null,"24/7 with Bật button "+title());
        tap("Chế độ");tap("Đánh quái tại bãi hiện tại");tap("Về game");
        on(()->{ui.hub();return null;});tap("Farm đá");check("Farm đá • Vũ khí".equals(title()),"stone home "+title());
        tap("Chọn bãi và nâng cấp");check("Farm và đập".equals(title()),"stone settings "+title());
        scrollTo("Xem trước");check(on(()->panel.locate("Xem trước"))!=null&&on(()->panel.locate("Quay lại"))!=null,"stone footer");
        tap("Quay lại");tap("Về game");check("<game>".equals(title()),"stone back to game");
        on(()->{ui.hub();return null;});scrollTo("Quạt buff");tap("Quạt buff");
        check("Quạt buff".equals(title()),"fan menu "+title());
        tap("Quay lại");tap("Về game");
        on(()->{ui.hub();return null;});scrollTo("Nhiệm vụ ngày");tap("Nhiệm vụ ngày");
        scrollTo("Danh vọng Ameji");tap("Danh vọng Ameji");check("Danh vọng Ameji".equals(title()),"Ameji form");
        tap("Quay lại");tap("Quay lại");tap("Về game");
        ok("TOUCH hub opens Farm đá, Vận hành 24/7 and Lên cấp without function keys");

        // Bands from mob levels the server sent: real cC constructor, level is parameter 10.
        var seen=java.util.List.of(new MobLevels.Seen(14,10,12),new MobLevels.Seen(2,1,3),new MobLevels.Seen(16,20,25),new MobLevels.Seen(15,20,22));
        var bands=MobLevels.bands(seen);
        check(bands.size()==3&&bands.get(0).equals(Map.of("minLevel",1,"maxLevel",9,"map",2,"zone",-1))
            &&bands.get(1).equals(Map.of("minLevel",10,"maxLevel",19,"map",14,"zone",-1))
            &&bands.get(2).equals(Map.of("minLevel",20,"maxLevel",150,"map",15,"zone",-1)),"bands "+bands);
        Progression.bands(Map.of("bands",bands));
        var mobs=ui.session().levels.mobs;
        Files.deleteIfExists(mobs.file);
        var ctor=PacketMappingTests.type("cC").getConstructor(short.class,boolean.class,boolean.class,boolean.class,boolean.class,boolean.class,
            int.class,int.class,int.class,int.class,int.class,short.class,short.class,byte.class,byte.class,boolean.class,boolean.class);
        Object mapBefore=PacketMappingTests.r.get("cF","W",short.class,null),mobsBefore=PacketMappingTests.r.get("bP","U",PacketMappingTests.type("cu"),null);
        Object templatesBefore=PacketMappingTests.r.get("cC","a",PacketMappingTests.type("[Lbr;"),null);
        Object[] templates=(Object[])java.lang.reflect.Array.newInstance(PacketMappingTests.type("br"),2);
        for(int i=0;i<2;i++)templates[i]=construct("br");
        put("cC","a",PacketMappingTests.type("[Lbr;"),null,templates);
        Object list=construct("cu");
        for(int lv:new int[]{31,33})add(list,ctor.newInstance((short)0,false,false,false,false,false,1,0,100,lv,100,(short)0,(short)0,(byte)0,(byte)0,false,false));
        put("bP","U",PacketMappingTests.type("cu"),null,list);put("cF","W",short.class,null,(short)14);put("a","e",boolean.class,null,false);
        put("cC","a",PacketMappingTests.type("[Lbr;"),null,templatesBefore);
        long t=System.currentTimeMillis();mobs.observe(t);
        check(mobs.seen().isEmpty(),"first sight of a map is not stored");
        mobs.observe(t+5000);
        check(mobs.seen().equals(java.util.List.of(new MobLevels.Seen(14,31,33)))&&Files.exists(mobs.file),"observed "+mobs.seen());
        on(()->{ui.openLevels();return null;});
        tap(on(()->panel.labels().stream().filter(l->l.startsWith("Bãi theo cấp")).findFirst().orElse("Bãi theo cấp")));
        tap("Tạo từ quái đã gặp (1 bãi)");check("Bãi từ quái đã gặp".equals(title()),"suggestion "+title());
        tap("Dùng bảng này");check("Bãi theo cấp".equals(title()),"back to bands");
        check(on(()->panel.labels().stream().anyMatch(l->l.startsWith("1–150 → 14"))),"band applied "+on(panel::labels));
        tap("Quay lại");tap("Về game");
        Files.deleteIfExists(mobs.file);
        put("cF","W",short.class,null,mapBefore);put("bP","U",PacketMappingTests.type("cu"),null,mobsBefore);
        ok("TOUCH Bãi theo cấp from mob levels read off cC.U, applied to the draft");
    }
}
