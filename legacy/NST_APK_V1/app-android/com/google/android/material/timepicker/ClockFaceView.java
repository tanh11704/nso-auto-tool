package com.google.android.material.timepicker;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import defpackage.C0494m0;
import defpackage.C0515ml;
import defpackage.C0628pq;
import defpackage.C0699rq;
import defpackage.Da;
import defpackage.Fx;
import defpackage.Y;
import java.util.Arrays;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
class ClockFaceView extends C0699rq implements ClockHandView.a {
    public final SparseArray<TextView> A;
    public final b B;
    public final int[] C;
    public final float[] D;
    public final int E;
    public final int F;
    public final int G;
    public final int H;
    public final String[] I;
    public float J;
    public final ColorStateList K;
    public final ClockHandView w;
    public final Rect x;
    public final RectF y;
    public final Rect z;

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130969348);
        this.x = new Rect();
        this.y = new RectF();
        this.z = new Rect();
        SparseArray<TextView> sparseArray = new SparseArray<>();
        this.A = sparseArray;
        this.D = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0628pq.d, 2130969348, 2131887221);
        Resources resources = getResources();
        ColorStateList colorStateListB = C0515ml.b(context, typedArrayObtainStyledAttributes, 1);
        this.K = colorStateListB;
        LayoutInflater.from(context).inflate(2131492941, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(2131296627);
        this.w = clockHandView;
        this.E = resources.getDimensionPixelSize(2131165714);
        int colorForState = colorStateListB.getColorForState(new int[]{R.attr.state_selected}, colorStateListB.getDefaultColor());
        this.C = new int[]{colorForState, colorForState, colorStateListB.getDefaultColor()};
        clockHandView.d.add(this);
        int defaultColor = Da.c(context, 2131100315).getDefaultColor();
        ColorStateList colorStateListB2 = C0515ml.b(context, typedArrayObtainStyledAttributes, 0);
        setBackgroundColor(colorStateListB2 != null ? colorStateListB2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new a(this));
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.B = new b(this);
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        this.I = strArr;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = sparseArray.size();
        boolean z = false;
        for (int i = 0; i < Math.max(this.I.length, size); i++) {
            TextView textView = sparseArray.get(i);
            if (i >= this.I.length) {
                removeView(textView);
                sparseArray.remove(i);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(2131492940, (ViewGroup) this, false);
                    sparseArray.put(i, textView);
                    addView(textView);
                }
                textView.setText(this.I[i]);
                textView.setTag(2131296643, Integer.valueOf(i));
                int i2 = (i / 12) + 1;
                textView.setTag(2131296628, Integer.valueOf(i2));
                z = i2 > 1 ? true : z;
                Fx.G(textView, this.B);
                textView.setTextColor(this.K);
            }
        }
        ClockHandView clockHandView2 = this.w;
        if (clockHandView2.c && !z) {
            clockHandView2.n = 1;
        }
        clockHandView2.c = z;
        clockHandView2.invalidate();
        this.F = resources.getDimensionPixelSize(2131165742);
        this.G = resources.getDimensionPixelSize(2131165743);
        this.H = resources.getDimensionPixelSize(2131165721);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.a
    public final void a(float f) {
        if (Math.abs(this.J - f) > 0.001f) {
            this.J = f;
            k();
        }
    }

    @Override // defpackage.C0699rq
    public final void j() {
        super.j();
        int i = 0;
        while (true) {
            SparseArray<TextView> sparseArray = this.A;
            if (i >= sparseArray.size()) {
                return;
            }
            sparseArray.get(i).setVisibility(0);
            i++;
        }
    }

    public final void k() {
        SparseArray<TextView> sparseArray;
        RectF rectF;
        Rect rect;
        RectF rectF2 = this.w.h;
        float f = Float.MAX_VALUE;
        TextView textView = null;
        int i = 0;
        while (true) {
            sparseArray = this.A;
            int size = sparseArray.size();
            rectF = this.y;
            rect = this.x;
            if (i >= size) {
                break;
            }
            TextView textView2 = sparseArray.get(i);
            if (textView2 != null) {
                textView2.getHitRect(rect);
                rectF.set(rect);
                rectF.union(rectF2);
                float fHeight = rectF.height() * rectF.width();
                if (fHeight < f) {
                    textView = textView2;
                    f = fHeight;
                }
            }
            i++;
        }
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            TextView textView3 = sparseArray.get(i2);
            if (textView3 != null) {
                textView3.setSelected(textView3 == textView);
                textView3.getHitRect(rect);
                rectF.set(rect);
                Rect rect2 = this.z;
                textView3.getLineBounds(0, rect2);
                rectF.inset(rect2.left, rect2.top);
                textView3.getPaint().setShader(RectF.intersects(rectF2, rectF) ? new RadialGradient(rectF2.centerX() - rectF.left, rectF2.centerY() - rectF.top, 0.5f * rectF2.width(), this.C, this.D, Shader.TileMode.CLAMP) : null);
                textView3.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C0494m0.b bVarA = C0494m0.b.a(1, this.I.length, 1);
        if (Build.VERSION.SDK_INT >= 19) {
            accessibilityNodeInfo.setCollectionInfo(Y.m(bVarA.a));
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        k();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iMax = (int) (this.H / Math.max(Math.max(this.F / displayMetrics.heightPixels, this.G / displayMetrics.widthPixels), 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
        setMeasuredDimension(iMax, iMax);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }
}
