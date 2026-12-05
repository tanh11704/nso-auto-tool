package javax.microedition.lcdui.overlay;

import android.view.View;
import com.mascotcapsule.micro3d.v3.Graphics3D;
import java.util.Timer;
import java.util.TimerTask;
import javax.microedition.lcdui.graphics.CanvasWrapper;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class FpsCounter extends TimerTask implements Layer {
    private String prevFrameCount = "0";
    private final Timer timer;
    private int totalFrameCount;
    private final View view;

    public FpsCounter(View view) {
        this.view = view;
        Timer timer = new Timer("FpsCounter", true);
        this.timer = timer;
        timer.scheduleAtFixedRate(this, 0L, 1000L);
    }

    public void increment() {
        this.totalFrameCount++;
    }

    @Override // javax.microedition.lcdui.overlay.Layer
    public void paint(CanvasWrapper canvasWrapper) {
        canvasWrapper.setFillColor(Graphics3D.COMMAND_PARALLEL_SCALE);
        canvasWrapper.setTextColor(-16711936);
        canvasWrapper.drawBackgroundedText(this.prevFrameCount);
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        this.prevFrameCount = String.valueOf(this.totalFrameCount);
        this.totalFrameCount = 0;
        this.view.postInvalidate();
    }

    public void stop() {
        this.timer.cancel();
    }
}
