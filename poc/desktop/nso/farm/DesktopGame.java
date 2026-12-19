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
        if(args.length==1&&args[0].equals("--verify"))cmd.add(1,"-Dnso.verify=true");
        String zone=System.getenv("NSO_FARM_TZ");
        if(args.length==2&&args[0].equals("--time-zone"))zone=args[1];
        if(zone!=null&&!zone.isBlank())cmd.add(1,"-Dnso.zone="+java.time.ZoneId.of(zone).getId());
        int exit=new ProcessBuilder(cmd).inheritIO().start().waitFor();
        if(exit!=0)System.exit(exit);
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
        org.microemu.app.Main.main(new String[]{game.toString()});
    }
}
