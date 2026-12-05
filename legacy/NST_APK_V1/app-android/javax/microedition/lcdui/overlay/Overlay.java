package javax.microedition.lcdui.overlay;

import android.graphics.RectF;
import javax.microedition.lcdui.Canvas;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface Overlay extends Layer {
    void cancel();

    void hide();

    boolean keyPressed(int i);

    boolean keyReleased(int i);

    boolean keyRepeated(int i);

    boolean pointerDragged(int i, float f, float f2);

    boolean pointerPressed(int i, float f, float f2);

    boolean pointerReleased(int i, float f, float f2);

    void resize(RectF rectF, float f, float f2, float f3, float f4);

    void setTarget(Canvas canvas);

    void show();
}
