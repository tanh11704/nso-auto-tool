package javax.microedition.lcdui.event;

import android.util.Log;
import javax.microedition.lcdui.Canvas;
import javax.microedition.util.ArrayStack;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class CanvasEvent extends Event {
    public static final int HIDE_NOTIFY = 7;
    public static final int KEY_PRESSED = 0;
    public static final int KEY_RELEASED = 2;
    public static final int KEY_REPEATED = 1;
    public static final int POINTER_DRAGGED = 4;
    public static final int POINTER_PRESSED = 3;
    public static final int POINTER_RELEASED = 5;
    public static final int SHOW_NOTIFY = 6;
    public static final int SIZE_CHANGED = 8;
    private static final String TAG = "javax.microedition.lcdui.event.CanvasEvent";
    private Canvas canvas;
    private int eventType;
    private int height;
    private int keyCode;
    private int pointer;
    private int width;
    private float x;
    private float y;
    private static final ArrayStack<CanvasEvent> recycled = new ArrayStack<>();
    private static final int[] enqueued = new int[9];

    public static Event getInstance(Canvas canvas, int i) {
        return obtain(canvas, i);
    }

    private static CanvasEvent obtain(Canvas canvas, int i) {
        CanvasEvent canvasEventPop = recycled.pop();
        if (canvasEventPop == null) {
            canvasEventPop = new CanvasEvent();
        }
        canvasEventPop.canvas = canvas;
        canvasEventPop.eventType = i;
        return canvasEventPop;
    }

    @Override // javax.microedition.lcdui.event.Event
    public void enterQueue() {
        int[] iArr = enqueued;
        int i = this.eventType;
        iArr[i] = iArr[i] + 1;
    }

    @Override // javax.microedition.lcdui.event.Event
    public void leaveQueue() {
        int[] iArr = enqueued;
        int i = this.eventType;
        iArr[i] = iArr[i] - 1;
    }

    @Override // javax.microedition.lcdui.event.Event
    public boolean placeableAfter(Event event) {
        if (!(event instanceof CanvasEvent)) {
            return true;
        }
        int i = this.eventType;
        return !(i == 1 || i == 4) || enqueued[i] < 2;
    }

    @Override // javax.microedition.lcdui.event.Event
    public void process() {
        switch (this.eventType) {
            case 0:
                try {
                    this.canvas.doKeyPressed(this.keyCode);
                } catch (Exception e) {
                    Log.e(TAG, "keyPressed: ", e);
                }
                break;
            case 1:
                try {
                    this.canvas.doKeyRepeated(this.keyCode);
                } catch (Exception e2) {
                    Log.e(TAG, "keyRepeated: ", e2);
                    return;
                }
                break;
            case 2:
                try {
                    this.canvas.doKeyReleased(this.keyCode);
                } catch (Exception e3) {
                    Log.e(TAG, "keyReleased: ", e3);
                    return;
                }
                break;
            case 3:
                try {
                    this.canvas.pointerPressed(this.pointer, this.x, this.y);
                } catch (Exception e4) {
                    Log.e(TAG, "pointerPressed: ", e4);
                    return;
                }
                break;
            case 4:
                try {
                    this.canvas.pointerDragged(this.pointer, this.x, this.y);
                } catch (Exception e5) {
                    Log.e(TAG, "pointerDragged: ", e5);
                    return;
                }
                break;
            case 5:
                try {
                    this.canvas.pointerReleased(this.pointer, this.x, this.y);
                } catch (Exception e6) {
                    Log.e(TAG, "pointerReleased: ", e6);
                    return;
                }
                break;
            case 6:
                try {
                    this.canvas.doShowNotify();
                } catch (Exception e7) {
                    Log.e(TAG, "showNotify: ", e7);
                    return;
                }
                break;
            case 7:
                try {
                    this.canvas.doHideNotify();
                } catch (Exception e8) {
                    Log.e(TAG, "hideNotify: ", e8);
                    return;
                }
                break;
            case 8:
                try {
                    this.canvas.doSizeChanged(this.width, this.height);
                } catch (Exception e9) {
                    Log.e(TAG, "sizeChanged: ", e9);
                    return;
                }
                break;
        }
    }

    @Override // javax.microedition.lcdui.event.Event
    public void recycle() {
        this.canvas = null;
        recycled.push(this);
    }

    public static Event getInstance(Canvas canvas, int i, int i2) {
        CanvasEvent canvasEventObtain = obtain(canvas, i);
        canvasEventObtain.keyCode = i2;
        return canvasEventObtain;
    }

    public static Event getInstance(Canvas canvas, int i, int i2, float f, float f2) {
        CanvasEvent canvasEventObtain = obtain(canvas, i);
        canvasEventObtain.pointer = i2;
        canvasEventObtain.x = f;
        canvasEventObtain.y = f2;
        return canvasEventObtain;
    }

    public static Event getInstance(Canvas canvas, int i, int i2, int i3) {
        CanvasEvent canvasEventObtain = obtain(canvas, i);
        canvasEventObtain.width = i2;
        canvasEventObtain.height = i3;
        return canvasEventObtain;
    }
}
