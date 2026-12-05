package fake;

import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Graphics;
import javax.microedition.midlet.MIDlet;

/**
 * Synthetic MIDlet used to test the PoC harness without the real game.
 * Mode is read from system property nso.fake.mode:
 *   game-like (default)  non-daemon loop thread repaint+sleep, destroyApp empty (mimics legacy GameMidlet)
 *   cooperative          same loop, but destroyApp stops the loop (graceful reference)
 *   hang-startup         startApp blocks forever (startup timeout test)
 *   throw-startup        startApp throws (startup failure test)
 */
public class FakeMidlet extends MIDlet implements Runnable {
    private final String mode = modeProp(); // CLDC API: only System.getProperty(String) exists

    private static String modeProp() {
        String m = System.getProperty("nso.fake.mode");
        return m == null ? "game-like" : m;
    }
    private volatile boolean running = true;
    private final FakeCanvas canvas = new FakeCanvas();
    private Thread loop;

    public FakeMidlet() {
        loop = new Thread(this, "fake-game-loop");
        loop.start();
    }

    public void startApp() {
        if ("hang-startup".equals(mode)) {
            try { Thread.sleep(Long.MAX_VALUE); } catch (InterruptedException ignored) {}
        }
        if ("throw-startup".equals(mode)) {
            throw new RuntimeException("fake startup failure");
        }
        Display.getDisplay(this).setCurrent(canvas);
    }

    public void pauseApp() {
        if ("cooperative".equals(mode)) running = false;
    }

    public void destroyApp(boolean unconditional) {
        if ("cooperative".equals(mode)) {
            running = false;
            try { loop.join(2000); } catch (InterruptedException ignored) {}
        }
    }

    public void run() {
        while (running) {
            canvas.tick++;
            canvas.repaint();
            canvas.serviceRepaints();
            try { Thread.sleep(50); } catch (InterruptedException e) { return; }
        }
    }

    static final class FakeCanvas extends Canvas {
        volatile int tick;
        public void paint(Graphics g) {
            g.setColor(tick * 2654435 & 0xFFFFFF);
            g.fillRect(0, 0, getWidth(), getHeight());
        }
    }
}
