package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: i1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AmbilWarnaDialog.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC0353i1 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ View b;
    public final /* synthetic */ C0387j1 c;

    public ViewTreeObserverOnGlobalLayoutListenerC0353i1(C0387j1 c0387j1, View view) {
        this.c = c0387j1;
        this.b = view;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        C0387j1 c0387j1 = this.c;
        c0387j1.b();
        c0387j1.getClass();
        c0387j1.c();
        c0387j1.getClass();
        this.b.getViewTreeObserver().removeGlobalOnLayoutListener(this);
    }
}
