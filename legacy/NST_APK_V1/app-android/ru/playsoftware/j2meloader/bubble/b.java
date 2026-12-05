package ru.playsoftware.j2meloader.bubble;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.view.WindowManager;
import defpackage.R4;

/* JADX INFO: compiled from: BubbleTouchHandler.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class b extends AnimatorListenerAdapter {
    public final /* synthetic */ c a;

    public b(c cVar) {
        this.a = cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        c cVar = this.a;
        Context context = cVar.b;
        WindowManager.LayoutParams layoutParams = cVar.e;
        int i = layoutParams.x;
        R4.c(context).edit().putInt("pref_bubble_pos_x", i).putInt("pref_bubble_pos_y", layoutParams.y).apply();
        a aVar = (a) cVar.f;
        aVar.getClass();
        int i2 = BubbleService.m;
        aVar.a.d();
    }
}
