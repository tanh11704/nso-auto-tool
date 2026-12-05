package javax.microedition.lcdui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import defpackage.ViewOnClickListenerC0140c3;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class CustomItem extends Item {
    protected static final int KEY_PRESS = 4;
    protected static final int KEY_RELEASE = 8;
    protected static final int KEY_REPEAT = 16;
    protected static final int NONE = 0;
    protected static final int POINTER_DRAG = 128;
    protected static final int POINTER_PRESS = 32;
    protected static final int POINTER_RELEASE = 64;
    protected static final int TRAVERSE_HORIZONTAL = 1;
    protected static final int TRAVERSE_VERTICAL = 2;
    private final RectF bounds = new RectF();
    private Image offscreen;
    private InnerView view;

    public class InnerView extends View {
        public InnerView(Context context) {
            super(context);
            setWillNotDraw(false);
        }

        @Override // android.view.View
        public void onDraw(android.graphics.Canvas canvas) {
            super.onDraw(canvas);
            CustomItem.this.view.setMinimumHeight((int) CustomItem.this.bounds.bottom);
            canvas.drawBitmap(CustomItem.this.offscreen.getBitmap(), (Rect) null, CustomItem.this.bounds, (Paint) null);
        }

        @Override // android.view.View
        public void onSizeChanged(int i, int i2, int i3, int i4) {
            super.onSizeChanged(i, i2, i3, i4);
            CustomItem.this.updateSize();
            CustomItem.this.repaint();
        }

        @Override // android.view.View
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouchEvent(MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                CustomItem customItem = CustomItem.this;
                customItem.pointerPressed(customItem.convertPointerX(motionEvent.getX()), CustomItem.this.convertPointerY(motionEvent.getY()));
            } else if (actionMasked == 1) {
                CustomItem customItem2 = CustomItem.this;
                customItem2.pointerReleased(customItem2.convertPointerX(motionEvent.getX()), CustomItem.this.convertPointerY(motionEvent.getY()));
            } else {
                if (actionMasked != 2) {
                    return super.onTouchEvent(motionEvent);
                }
                CustomItem customItem3 = CustomItem.this;
                customItem3.pointerDragged(customItem3.convertPointerX(motionEvent.getX()), CustomItem.this.convertPointerY(motionEvent.getY()));
            }
            super.onTouchEvent(motionEvent);
            return true;
        }
    }

    public CustomItem(String str) {
        setLabel(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int convertPointerX(float f) {
        return (int) ((f * getMinContentWidth()) / this.bounds.right);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int convertPointerY(float f) {
        return (int) ((f * getMinContentHeight()) / this.bounds.bottom);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getItemContentView$0(View view) {
        fireDefaultCommandAction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSize() {
        float width = this.view.getWidth() / getMinContentWidth();
        this.bounds.right = getMinContentWidth() * width;
        this.bounds.bottom = getMinContentHeight() * width;
    }

    @Override // javax.microedition.lcdui.Item
    public void clearItemContentView() {
        this.view = null;
    }

    public int getGameAction(int i) {
        return 0;
    }

    public final int getInteractionModes() {
        return 0;
    }

    @Override // javax.microedition.lcdui.Item
    public View getItemContentView() {
        if (this.view == null) {
            this.view = new InnerView(ContextHolder.getActivity());
            int minContentWidth = getMinContentWidth();
            int minContentHeight = getMinContentHeight();
            this.view.setMinimumWidth(minContentWidth);
            this.view.setMinimumHeight(minContentHeight);
            this.offscreen = Image.createImage(minContentWidth, minContentHeight, 0);
            this.view.setOnClickListener(new ViewOnClickListenerC0140c3(2, this));
        }
        return this.view;
    }

    public abstract int getMinContentHeight();

    public abstract int getMinContentWidth();

    public abstract int getPrefContentHeight(int i);

    public abstract int getPrefContentWidth(int i);

    public abstract void paint(Graphics graphics, int i, int i2);

    public final void repaint() {
        repaint(0, 0, getMinContentWidth(), getMinContentHeight());
    }

    public boolean traverse(int i, int i2, int i3, int[] iArr) {
        return false;
    }

    public final void repaint(int i, int i2, int i3, int i4) {
        if (this.view == null) {
            return;
        }
        Graphics singleGraphics = this.offscreen.getSingleGraphics();
        singleGraphics.reset(i, i2, i + i3, i2 + i4);
        try {
            paint(singleGraphics, i3, i4);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.view.postInvalidate();
    }

    public void hideNotify() {
    }

    public final void invalidate() {
    }

    public void showNotify() {
    }

    public void traverseOut() {
    }

    public void keyPressed(int i) {
    }

    public void keyReleased(int i) {
    }

    public void keyRepeated(int i) {
    }

    public void pointerDragged(int i, int i2) {
    }

    public void pointerPressed(int i, int i2) {
    }

    public void pointerReleased(int i, int i2) {
    }

    public void sizeChanged(int i, int i2) {
    }
}
