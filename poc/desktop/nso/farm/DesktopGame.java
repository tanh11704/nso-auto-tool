package nso.farm;

import java.awt.KeyboardFocusManager;
import java.awt.event.KeyEvent;
import java.nio.file.*;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.microedition.lcdui.Display;
import org.microemu.MIDletBridge;
import nso.poc.launcher.NsoPoc;

/** Desktop entry point. The two original jars are extracted into a private run directory. */
public final class DesktopGame {
    private static volatile AutoMenu menu;
    // An always reachable entry even if a legacy skin hides the in-game Auto popup.
    private static void installTouchEntry(){
        for(var frame:java.awt.Frame.getFrames()){
            if(!(frame instanceof org.microemu.app.Main window))continue;
            var bar=window.getJMenuBar();
            if(bar==null||bar.getClientProperty("nso.auto")!=null)continue;
            var button=new javax.swing.JButton("Auto");
            button.setFocusable(false);
            button.setMargin(new java.awt.Insets(5,12,5,12));
            button.addActionListener(e->{
                var current=menu;
                if(current!=null)current.display.callSerially(current::hub);
            });
            bar.add(button,0);bar.putClientProperty("nso.auto",button);bar.revalidate();bar.repaint();
        }
    }
    public static void main(String[] args)throws Exception {
        if(args.length==2&&args[0].equals("--client")&&Boolean.getBoolean("nso.desktop")){
            run(Path.of(args[1]));return;
        }
        Path jar=Path.of(DesktopGame.class.getProtectionDomain().getCodeSource().getLocation().toURI());
        Path dir=Files.createTempDirectory("nso-auto-");
        dir.toFile().deleteOnExit();
        for(String name:new String[]{"game.jar","MICRO_NST.jar"}){
            Path file=dir.resolve(name);
            try(var in=DesktopGame.class.getResourceAsStream("/bundled/"+name)){Files.copy(in,file);}
            file.toFile().deleteOnExit();
            if(!NsoPoc.PINNED.get(name).equals(NsoPoc.sha256(file)))throw new IllegalStateException("Sai phiên bản "+name);
        }
        String game=dir.resolve("game.jar").toString();
        String javaBin=Path.of(System.getProperty("java.home"),"bin","java").toString();
        var cmd=new java.util.ArrayList<>(java.util.List.of(javaBin,"-Dnso.desktop=true","-javaagent:"+jar+"="+game,
            "-cp",jar+java.io.File.pathSeparator+dir.resolve("MICRO_NST.jar"),DesktopGame.class.getName(),"--client",game));
        String zone=System.getenv("NSO_FARM_TZ"),size=null;
        for(int i=0;i<args.length;i++){
            switch(args[i]){
                case "--verify" -> cmd.add(1,"-Dnso.verify=true");
                case "--time-zone" -> {if(++i>=args.length)usage();zone=args[i];}
                case "--size" -> {
                    if(++i>=args.length)usage();
                    try{size=size(args[i]);}catch(IllegalArgumentException e){System.err.println(e.getMessage());System.exit(2);}
                }
                default -> usage();
            }
        }
        if(zone!=null&&!zone.isBlank())cmd.add(1,"-Dnso.zone="+java.time.ZoneId.of(zone).getId());
        if(size!=null)cmd.add(1,"-Dnso.size="+size);
        int exit=new ProcessBuilder(cmd).inheritIO().start().waitFor();
        if(exit!=0)System.exit(exit);
    }
    private static void usage(){
        System.err.println("Dùng: java -jar NSO-Auto.jar [--size RỘNGxCAO] [--time-zone Asia/Ho_Chi_Minh] [--verify]");
        System.exit(2);
    }
    /** Screen size of the resizable device, e.g. 528x491. Bounded so the touch panel stays usable. */
    static String size(String value){
        var m=java.util.regex.Pattern.compile("(\\d{3,4})[xX×](\\d{3,4})").matcher(value.trim());
        if(!m.matches())throw new IllegalArgumentException("Kích thước phải dạng RỘNGxCAO, ví dụ 528x491");
        int w=Integer.parseInt(m.group(1)),h=Integer.parseInt(m.group(2));
        if(w<240||h<240||w>1920||h>1440)throw new IllegalArgumentException("Kích thước từ 240x240 đến 1920x1440");
        return w+"x"+h;
    }
    private static void run(Path game)throws Exception{
        if(Boolean.getBoolean("nso.verify")){
            try{DesktopCheck.run(game);System.exit(0);}catch(Throwable e){e.printStackTrace();System.exit(1);}
        }
        ObservedHooks.menuAction=()->{if(menu!=null)menu.extendMenu();};
        KeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(e->{
            if(menu==null||(e.getKeyCode()!=KeyEvent.VK_F6&&e.getKeyCode()!=KeyEvent.VK_F7&&e.getKeyCode()!=KeyEvent.VK_F8))return false;
            if(e.getID()==KeyEvent.KEY_RELEASED)menu.display.callSerially(()->{if(e.getKeyCode()==KeyEvent.VK_F8)menu.openLevels();else menu.open(e.getKeyCode()==KeyEvent.VK_F7);});
            return true;
        });
        var timer=new java.util.Timer("nso-auto",true);
        var queued=new AtomicBoolean();
        timer.schedule(new java.util.TimerTask(){
            public void run(){
                var m=MIDletBridge.getCurrentMIDlet();
                if(m==null||!m.getClass().getName().equals("nso.GameMidlet")||!queued.compareAndSet(false,true))return;
                try{Display.getDisplay(m).callSerially(()->{
                    try{
                        if(menu==null||menu.owner!=m){menu=new AutoMenu(m);java.awt.EventQueue.invokeLater(DesktopGame::installTouchEntry);}
                        menu.tick();
                    }catch(Exception e){if(menu!=null)menu.failed(e);}
                    finally{queued.set(false);}
                });}catch(Exception e){queued.set(false);}
            }
        },500,500);
        String size=System.getProperty("nso.size");
        if(size!=null){
            String[] wh=size(size).split("x");
            org.microemu.app.Main.main(new String[]{"--resizableDevice",wh[0],wh[1],game.toString()});
        }else org.microemu.app.Main.main(new String[]{game.toString()});
    }
}
