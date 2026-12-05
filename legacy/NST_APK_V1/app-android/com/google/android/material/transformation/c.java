package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import defpackage.U8;

/* JADX INFO: compiled from: FabTransformationBehavior.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class c extends AnimatorListenerAdapter {
    public final /* synthetic */ U8 a;

    public c(U8 u8) {
        this.a = u8;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        U8 u8 = this.a;
        U8.d revealInfo = u8.getRevealInfo();
        revealInfo.c = Float.MAX_VALUE;
        u8.setRevealInfo(revealInfo);
    }
}
