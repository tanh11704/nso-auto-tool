package com.google.android.material.floatingactionbutton;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import defpackage.C0854w1;

/* JADX INFO: compiled from: FloatingActionButtonImpl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class e implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float g;
    public final /* synthetic */ Matrix h;
    public final /* synthetic */ d i;

    public e(d dVar, float f, float f2, float f3, float f4, float f5, float f6, float f7, Matrix matrix) {
        this.i = dVar;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
        this.g = f7;
        this.h = matrix;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        d dVar = this.i;
        dVar.w.setAlpha(C0854w1.b(this.a, this.b, 0.0f, 0.2f, fFloatValue));
        FloatingActionButton floatingActionButton = dVar.w;
        float f = this.c;
        float f2 = this.d;
        floatingActionButton.setScaleX(C0854w1.a(f, f2, fFloatValue));
        dVar.w.setScaleY(C0854w1.a(this.e, f2, fFloatValue));
        float f3 = this.f;
        float f4 = this.g;
        dVar.q = C0854w1.a(f3, f4, fFloatValue);
        float fA = C0854w1.a(f3, f4, fFloatValue);
        Matrix matrix = this.h;
        dVar.a(fA, matrix);
        dVar.w.setImageMatrix(matrix);
    }
}
