package com.google.android.material.timepicker;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import defpackage.C0628pq;
import defpackage.C0854w1;
import defpackage.C0875wm;
import defpackage.Fx;
import defpackage.Vi;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
class ClockHandView extends View {
    public final ValueAnimator b;
    public boolean c;
    public final ArrayList d;
    public final int e;
    public final float f;
    public final Paint g;
    public final RectF h;
    public final int i;
    public float j;
    public boolean k;
    public double l;
    public int m;
    public int n;

    public interface a {
        void a(float f);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130969348);
        this.b = new ValueAnimator();
        this.d = new ArrayList();
        Paint paint = new Paint();
        this.g = paint;
        this.h = new RectF();
        this.n = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0628pq.e, 2130969348, 2131887221);
        C0875wm.c(context, 2130969396, 200);
        C0875wm.d(context, 2130969412, C0854w1.b);
        this.m = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.e = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        Resources resources = getResources();
        this.i = resources.getDimensionPixelSize(2131165715);
        this.f = resources.getDimensionPixelSize(2131165713);
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        b(0.0f);
        ViewConfiguration.get(context).getScaledTouchSlop();
        Fx.L(this, 2);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final int a(int i) {
        return i == 2 ? Math.round(this.m * 0.66f) : this.m;
    }

    public final void b(float f) {
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        c(f, false);
    }

    public final void c(float f, boolean z) {
        float f2 = f % 360.0f;
        this.j = f2;
        this.l = Math.toRadians(f2 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float fA = a(this.n);
        float fCos = (((float) Math.cos(this.l)) * fA) + width;
        float fSin = (fA * ((float) Math.sin(this.l))) + height;
        float f3 = this.e;
        this.h.set(fCos - f3, fSin - f3, fCos + f3, fSin + f3);
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(f2);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int iA = a(this.n);
        float f = width;
        float f2 = iA;
        float fCos = (((float) Math.cos(this.l)) * f2) + f;
        float f3 = height;
        float fSin = (f2 * ((float) Math.sin(this.l))) + f3;
        Paint paint = this.g;
        paint.setStrokeWidth(0.0f);
        int i = this.e;
        canvas.drawCircle(fCos, fSin, i, paint);
        double dSin = Math.sin(this.l);
        double dCos = Math.cos(this.l);
        double d = iA - i;
        Double.isNaN(d);
        Double.isNaN(d);
        paint.setStrokeWidth(this.i);
        canvas.drawLine(f, f3, width + ((int) (dCos * d)), height + ((int) (d * dSin)), paint);
        canvas.drawCircle(f, f3, this.f, paint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.b.isRunning()) {
            return;
        }
        b(this.j);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        boolean z3 = false;
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 2) {
                z = this.k;
                if (this.c) {
                    this.n = Vi.e((float) (getWidth() / 2), (float) (getHeight() / 2), x, y) <= ((float) a(2)) + TypedValue.applyDimension(1, (float) 12, getContext().getResources().getDisplayMetrics()) ? 2 : 1;
                }
            } else {
                z = false;
            }
            z2 = false;
        } else {
            this.k = false;
            z = false;
            z2 = true;
        }
        boolean z4 = this.k;
        int degrees = (int) Math.toDegrees(Math.atan2(y - (getHeight() / 2), x - (getWidth() / 2)));
        int i = degrees + 90;
        if (i < 0) {
            i = degrees + 450;
        }
        float f = i;
        boolean z5 = this.j != f;
        if (z2 && z5) {
            z3 = true;
        } else if (z5 || z) {
            b(f);
            z3 = true;
        }
        this.k = z4 | z3;
        return true;
    }
}
