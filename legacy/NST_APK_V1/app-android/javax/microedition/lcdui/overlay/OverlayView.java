package javax.microedition.lcdui.overlay;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import javax.microedition.lcdui.graphics.CanvasWrapper;
import javax.microedition.lcdui.keyboard.VirtualKeyboard;
import javax.microedition.shell.SlotRegistry;
import javax.microedition.shell.SlotSession;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class OverlayView extends View {
    private final CanvasWrapper graphics;
    private final ArrayList<Layer> layers;
    private boolean visible;
    private int x;
    private int y;

    public OverlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.layers = new ArrayList<>();
        if (isInEditMode()) {
            this.graphics = null;
        } else {
            this.graphics = new CanvasWrapper(false);
        }
    }

    public void addLayer(Layer layer) {
        if (this.layers.contains(layer)) {
            return;
        }
        this.layers.add(layer);
        postInvalidate();
    }

    public int getLocationY() {
        return this.y;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.visible) {
            int iSave = canvas.save();
            canvas.translate(this.x, this.y);
            this.graphics.bind(canvas);
            Iterator<Layer> it = this.layers.iterator();
            while (it.hasNext()) {
                it.next().paint(this.graphics);
            }
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.visible) {
            return super.onTouchEvent(motionEvent);
        }
        SlotSession slotSessionFocused = SlotRegistry.focused();
        VirtualKeyboard vk = slotSessionFocused != null ? slotSessionFocused.getVk() : ContextHolder.getVk();
        if (vk == null) {
            return super.onTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        int pointerId = motionEvent.getPointerId(actionIndex);
        float x = motionEvent.getX(actionIndex) - this.x;
        float y = motionEvent.getY(actionIndex) - this.y;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    for (int i = 0; i < motionEvent.getPointerCount(); i++) {
                        vk.pointerDragged(motionEvent.getPointerId(i), motionEvent.getX(i) - this.x, motionEvent.getY(i) - this.y);
                    }
                    return true;
                }
                if (actionMasked == 3) {
                    vk.cancel();
                    return true;
                }
                if (actionMasked != 5) {
                    if (actionMasked != 6) {
                        return super.onTouchEvent(motionEvent);
                    }
                }
            }
            vk.pointerReleased(pointerId, x, y);
            return true;
        }
        return vk.pointerPressed(pointerId, x, y);
    }

    public void removeLayer(Layer layer) {
        this.layers.remove(layer);
        postInvalidate();
    }

    public void setLocation(int i, int i2) {
        this.x = i;
        this.y = i2;
    }

    public void setVisibility(boolean z) {
        this.visible = z && !this.layers.isEmpty();
        postInvalidate();
    }

    public void addLayer(Layer layer, int i) {
        if (this.layers.contains(layer)) {
            return;
        }
        ArrayList<Layer> arrayList = this.layers;
        arrayList.add(Math.max(0, Math.min(i, arrayList.size())), layer);
        postInvalidate();
    }
}
