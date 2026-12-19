package nso.farm;
import java.nio.file.Path;
import org.microemu.MIDletBridge;
import javax.microedition.lcdui.*;
import java.util.concurrent.*;

/** Explicit offline startup test; no login, purchases or persistent profile edits. */
final class DesktopCheck {
    static void run(Path game)throws Exception{
        org.microemu.app.Headless.main(new String[]{"--rms","memory",game.toString()});
        long end=System.nanoTime()+15000000000L;
        while(MIDletBridge.getCurrentMIDlet()==null&&System.nanoTime()<end)Thread.sleep(20);
        var m=MIDletBridge.getCurrentMIDlet();
        var r=new LegacyAccess(m.getClass().getClassLoader());
        while(!r.type("bW").isInstance(r.get("a","a",r.type("cq"),null))&&System.nanoTime()<end)Thread.sleep(50);
        var task=new FutureTask<Void>(()->{
            AutoMenu menu=new AutoMenu(m);
            ObservedHooks.menuAction=menu::extendMenu;
            r.invoke("n","R",void.class,null,new Class<?>[0]);
            var popup=r.get("a","a",r.type("ci"),null);
            var rows=r.list(r.get("ci","x",r.type("cu"),popup));
            if(!"Farm đá".equals(r.get("bZ","u",String.class,rows.get(1))))throw new AssertionError("menu");
            System.out.println("PASS Menu Auto + Farm đá");
            if(!"Vận hành 24/7".equals(r.get("bZ","u",String.class,rows.get(2))))throw new AssertionError("24/7");
            System.out.println("PASS Menu Auto + Vận hành 24/7");
            if(!"Lên cấp".equals(r.get("bZ","u",String.class,rows.get(3))))throw new AssertionError("F8");
            System.out.println("PASS Menu Auto + Lên cấp");
            menu.hub();
            return null;
        });
        Display.getDisplay(m).callSerially(task);task.get(5,TimeUnit.SECONDS);
        Thread.sleep(300);
        if(!(Display.getDisplay(m).getCurrent() instanceof TouchPanel panel)||!(panel.page() instanceof List list)||list.size()!=3)
            throw new AssertionError("Touch panel");
        System.out.println("Touch size "+panel.getWidth()+" x "+panel.getHeight()+" pointer="+panel.hasPointerEvents());
        var da=MIDletBridge.getMIDletAccess().getDisplayAccess();
        da.pointerPressed(40,44);da.pointerReleased(40,44);
        System.out.println("PASS TouchPanel");
    }
}
