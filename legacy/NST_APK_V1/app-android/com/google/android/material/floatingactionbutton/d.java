package com.google.android.material.floatingactionbutton;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Property;
import android.util.StateSet;
import android.view.View;
import defpackage.As;
import defpackage.C0413jr;
import defpackage.C0436ke;
import defpackage.C0449kr;
import defpackage.C0505mb;
import defpackage.C0509mf;
import defpackage.C0551nl;
import defpackage.C0694rl;
import defpackage.C0803um;
import defpackage.C0845vs;
import defpackage.C0854w1;
import defpackage.C0875wm;
import defpackage.C0954yt;
import defpackage.Dc;
import defpackage.G4;
import defpackage.He;
import defpackage.Ie;
import defpackage.InterfaceC0809us;
import defpackage.Jh;
import defpackage.V0;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: FloatingActionButtonImpl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class d {
    public static final C0436ke D = C0854w1.c;
    public static final int E = 2130969396;
    public static final int F = 2130969412;
    public static final int G = 2130969399;
    public static final int H = 2130969410;
    public static final int[] I = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] J = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};
    public static final int[] K = {R.attr.state_focused, R.attr.state_enabled};
    public static final int[] L = {R.attr.state_hovered, R.attr.state_enabled};
    public static final int[] M = {R.attr.state_enabled};
    public static final int[] N = new int[0];
    public Ie C;
    public C0845vs a;
    public C0551nl b;
    public Drawable c;
    public G4 d;
    public LayerDrawable e;
    public boolean f;
    public float h;
    public float i;
    public float j;
    public int k;
    public final C0954yt l;
    public Animator m;
    public C0803um n;
    public C0803um o;
    public float p;
    public int r;
    public ArrayList<Animator.AnimatorListener> t;
    public ArrayList<Animator.AnimatorListener> u;
    public ArrayList<e> v;
    public final FloatingActionButton w;
    public final InterfaceC0809us x;
    public boolean g = true;
    public float q = 1.0f;
    public int s = 0;
    public final Rect y = new Rect();
    public final RectF z = new RectF();
    public final RectF A = new RectF();
    public final Matrix B = new Matrix();

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    public class a extends C0694rl {
        public a() {
        }

        @Override // android.animation.TypeEvaluator
        public final Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
            d.this.q = f;
            float[] fArr = this.a;
            matrix.getValues(fArr);
            float[] fArr2 = this.b;
            matrix2.getValues(fArr2);
            for (int i = 0; i < 9; i++) {
                float f2 = fArr2[i];
                float f3 = fArr[i];
                fArr2[i] = V0.l(f2, f3, f, f3);
            }
            Matrix matrix3 = this.c;
            matrix3.setValues(fArr2);
            return matrix3;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    public class b extends h {
        public b(d dVar) {
            super();
        }

        @Override // com.google.android.material.floatingactionbutton.d.h
        public final float a() {
            return 0.0f;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    public class c extends h {
        public c() {
            super();
        }

        @Override // com.google.android.material.floatingactionbutton.d.h
        public final float a() {
            d dVar = d.this;
            return dVar.h + dVar.i;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    public class C0045d extends h {
        public C0045d() {
            super();
        }

        @Override // com.google.android.material.floatingactionbutton.d.h
        public final float a() {
            d dVar = d.this;
            return dVar.h + dVar.j;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    public interface e {
        void a();

        void b();
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    public interface f {
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    public class g extends h {
        public g() {
            super();
        }

        @Override // com.google.android.material.floatingactionbutton.d.h
        public final float a() {
            return d.this.h;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    public abstract class h extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {
        public boolean a;
        public float b;
        public float c;

        public h() {
        }

        public abstract float a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            float f = (int) this.c;
            C0551nl c0551nl = d.this.b;
            if (c0551nl != null) {
                c0551nl.k(f);
            }
            this.a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            boolean z = this.a;
            d dVar = d.this;
            if (!z) {
                C0551nl c0551nl = dVar.b;
                this.b = c0551nl == null ? 0.0f : c0551nl.b.n;
                this.c = a();
                this.a = true;
            }
            float f = this.b;
            float animatedFraction = (int) ((valueAnimator.getAnimatedFraction() * (this.c - f)) + f);
            C0551nl c0551nl2 = dVar.b;
            if (c0551nl2 != null) {
                c0551nl2.k(animatedFraction);
            }
        }
    }

    public d(FloatingActionButton floatingActionButton, FloatingActionButton.b bVar) {
        this.w = floatingActionButton;
        this.x = bVar;
        C0954yt c0954yt = new C0954yt();
        this.l = c0954yt;
        c0954yt.a(I, d(new C0045d()));
        c0954yt.a(J, d(new c()));
        c0954yt.a(K, d(new c()));
        c0954yt.a(L, d(new c()));
        c0954yt.a(M, d(new g()));
        c0954yt.a(N, d(new b(this)));
        this.p = floatingActionButton.getRotation();
    }

    public static ValueAnimator d(h hVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(D);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(hVar);
        valueAnimator.addUpdateListener(hVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    public final void a(float f2, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.w.getDrawable();
        if (drawable == null || this.r == 0) {
            return;
        }
        RectF rectF = this.z;
        RectF rectF2 = this.A;
        rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        int i = this.r;
        rectF2.set(0.0f, 0.0f, i, i);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i2 = this.r;
        matrix.postScale(f2, f2, i2 / 2.0f, i2 / 2.0f);
    }

    public final AnimatorSet b(C0803um c0803um, float f2, float f3, float f4) {
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float[] fArr = {f2};
        FloatingActionButton floatingActionButton = this.w;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) property, fArr);
        c0803um.d("opacity").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_X, f3);
        c0803um.d("scale").a(objectAnimatorOfFloat2);
        int i = Build.VERSION.SDK_INT;
        if (i == 26) {
            objectAnimatorOfFloat2.setEvaluator(new He());
        }
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_Y, f3);
        c0803um.d("scale").a(objectAnimatorOfFloat3);
        if (i == 26) {
            objectAnimatorOfFloat3.setEvaluator(new He());
        }
        arrayList.add(objectAnimatorOfFloat3);
        Matrix matrix = this.B;
        a(f4, matrix);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(floatingActionButton, new Jh(), new a(), new Matrix(matrix));
        c0803um.d("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        C0505mb.G(animatorSet, arrayList);
        return animatorSet;
    }

    public final AnimatorSet c(int i, int i2, float f2, float f3, float f4) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        FloatingActionButton floatingActionButton = this.w;
        valueAnimatorOfFloat.addUpdateListener(new com.google.android.material.floatingactionbutton.e(this, floatingActionButton.getAlpha(), f2, floatingActionButton.getScaleX(), f3, floatingActionButton.getScaleY(), this.q, f4, new Matrix(this.B)));
        arrayList.add(valueAnimatorOfFloat);
        C0505mb.G(animatorSet, arrayList);
        animatorSet.setDuration(C0875wm.c(floatingActionButton.getContext(), i, floatingActionButton.getContext().getResources().getInteger(2131361829)));
        animatorSet.setInterpolator(C0875wm.d(floatingActionButton.getContext(), i2, C0854w1.b));
        return animatorSet;
    }

    public C0551nl e() {
        C0845vs c0845vs = this.a;
        c0845vs.getClass();
        return new C0551nl(c0845vs);
    }

    public float f() {
        return this.h;
    }

    public void g(Rect rect) {
        int sizeDimension = this.f ? (this.k - this.w.getSizeDimension()) / 2 : 0;
        float f2 = this.g ? f() + this.j : 0.0f;
        int iMax = Math.max(sizeDimension, (int) Math.ceil(f2));
        int iMax2 = Math.max(sizeDimension, (int) Math.ceil(f2 * 1.5f));
        rect.set(iMax, iMax2, iMax, iMax2);
    }

    public void h(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        C0551nl c0551nlE = e();
        this.b = c0551nlE;
        c0551nlE.setTintList(colorStateList);
        if (mode != null) {
            this.b.setTintMode(mode);
        }
        this.b.m();
        this.b.j(this.w.getContext());
        C0413jr c0413jr = new C0413jr(this.b.b.a);
        c0413jr.setTintList(C0449kr.a(colorStateList2));
        this.c = c0413jr;
        C0551nl c0551nl = this.b;
        c0551nl.getClass();
        this.e = new LayerDrawable(new Drawable[]{c0551nl, c0413jr});
    }

    public void i() {
        C0954yt c0954yt = this.l;
        ValueAnimator valueAnimator = c0954yt.c;
        if (valueAnimator != null) {
            valueAnimator.end();
            c0954yt.c = null;
        }
    }

    public void k(int[] iArr) {
        C0954yt.b bVar;
        ValueAnimator valueAnimator;
        C0954yt c0954yt = this.l;
        ArrayList<C0954yt.b> arrayList = c0954yt.a;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                bVar = null;
                break;
            }
            bVar = arrayList.get(i);
            if (StateSet.stateSetMatches(bVar.a, iArr)) {
                break;
            } else {
                i++;
            }
        }
        C0954yt.b bVar2 = c0954yt.b;
        if (bVar == bVar2) {
            return;
        }
        if (bVar2 != null && (valueAnimator = c0954yt.c) != null) {
            valueAnimator.cancel();
            c0954yt.c = null;
        }
        c0954yt.b = bVar;
        if (bVar != null) {
            ValueAnimator valueAnimator2 = bVar.b;
            c0954yt.c = valueAnimator2;
            valueAnimator2.start();
        }
    }

    public void l(float f2, float f3, float f4) {
        r();
        C0551nl c0551nl = this.b;
        if (c0551nl != null) {
            c0551nl.k(f2);
        }
    }

    public final void m() {
        ArrayList<e> arrayList = this.v;
        if (arrayList != null) {
            Iterator<e> it = arrayList.iterator();
            if (it.hasNext()) {
                it.next().a();
                throw null;
            }
        }
    }

    public void n(ColorStateList colorStateList) {
        Drawable drawable = this.c;
        if (drawable != null) {
            Dc.h(drawable, C0449kr.a(colorStateList));
        }
    }

    public final void o(C0845vs c0845vs) {
        this.a = c0845vs;
        C0551nl c0551nl = this.b;
        if (c0551nl != null) {
            c0551nl.setShapeAppearanceModel(c0845vs);
        }
        Object obj = this.c;
        if (obj instanceof As) {
            ((As) obj).setShapeAppearanceModel(c0845vs);
        }
        G4 g4 = this.d;
        if (g4 != null) {
            g4.o = c0845vs;
            g4.invalidateSelf();
        }
    }

    public boolean p() {
        return true;
    }

    public void q() {
        if (Build.VERSION.SDK_INT == 19) {
            float f2 = this.p % 90.0f;
            FloatingActionButton floatingActionButton = this.w;
            if (f2 != 0.0f) {
                if (floatingActionButton.getLayerType() != 1) {
                    floatingActionButton.setLayerType(1, null);
                }
            } else if (floatingActionButton.getLayerType() != 0) {
                floatingActionButton.setLayerType(0, null);
            }
        }
        C0551nl c0551nl = this.b;
        if (c0551nl != null) {
            c0551nl.n((int) this.p);
        }
    }

    public final void r() {
        Rect rect = this.y;
        g(rect);
        C0509mf.g("Didn't initialize content background", this.e);
        boolean zP = p();
        InterfaceC0809us interfaceC0809us = this.x;
        if (zP) {
            super/*android.widget.ImageButton*/.setBackgroundDrawable(new InsetDrawable((Drawable) this.e, rect.left, rect.top, rect.right, rect.bottom));
        } else {
            LayerDrawable layerDrawable = this.e;
            FloatingActionButton.b bVar = (FloatingActionButton.b) interfaceC0809us;
            if (layerDrawable != null) {
                super/*android.widget.ImageButton*/.setBackgroundDrawable(layerDrawable);
            } else {
                bVar.getClass();
            }
        }
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        int i4 = rect.bottom;
        FloatingActionButton floatingActionButton = FloatingActionButton.this;
        floatingActionButton.m.set(i, i2, i3, i4);
        int i5 = floatingActionButton.j;
        floatingActionButton.setPadding(i + i5, i2 + i5, i3 + i5, i4 + i5);
    }

    public void j() {
    }
}
