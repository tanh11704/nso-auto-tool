package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import defpackage.O7;

/* JADX INFO: compiled from: DefaultSpecialEffectsController.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class f implements O7.a {
    public final /* synthetic */ View a;
    public final /* synthetic */ ViewGroup b;
    public final /* synthetic */ g.a c;

    public f(View view, ViewGroup viewGroup, g.a aVar) {
        this.a = view;
        this.b = viewGroup;
        this.c = aVar;
    }

    @Override // O7.a
    public final void a() {
        View view = this.a;
        view.clearAnimation();
        this.b.endViewTransition(view);
        this.c.a();
    }
}
