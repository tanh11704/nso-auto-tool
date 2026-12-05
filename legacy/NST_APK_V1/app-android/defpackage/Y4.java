package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.animation.OvershootInterpolator;

/* JADX INFO: compiled from: BubbleTrashView.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Y4 extends View {
    public final Paint b;
    public final Paint c;
    public final int d;
    public boolean e;

    public Y4(Context context) {
        super(context);
        float f = getResources().getDisplayMetrics().density;
        this.d = Math.round(64.0f * f);
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(f * 5.0f);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(this.e ? -286967499 : -870638821);
        paint2.setColor(-1);
    }

    public int getSizePx() {
        return this.d;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float fMin = Math.min(width, height) - 2.0f;
        canvas.drawCircle(width, height, fMin, this.b);
        float f = fMin * 0.4f;
        float f2 = width - f;
        float f3 = height - f;
        float f4 = width + f;
        float f5 = height + f;
        Paint paint = this.c;
        canvas.drawLine(f2, f3, f4, f5, paint);
        canvas.drawLine(f4, f3, f2, f5, paint);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.d;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
        setMeasuredDimension(i3, i3);
    }

    public void setHighlighted(boolean z) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        this.b.setColor(z ? -286967499 : -870638821);
        this.c.setColor(-1);
        animate().scaleX(z ? 1.25f : 1.0f).scaleY(z ? 1.25f : 1.0f).setDuration(150L).setInterpolator(new OvershootInterpolator(1.3f)).start();
        invalidate();
    }
}
