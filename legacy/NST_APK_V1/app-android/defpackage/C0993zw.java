package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: zw, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Transition.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0993zw extends AnimatorListenerAdapter {
    public final /* synthetic */ AbstractC0921xw a;

    public C0993zw(AbstractC0921xw abstractC0921xw) {
        this.a = abstractC0921xw;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.m();
        animator.removeListener(this);
    }
}
