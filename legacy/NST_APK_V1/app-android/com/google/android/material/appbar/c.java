package com.google.android.material.appbar;

import android.view.View;
import defpackage.InterfaceC0638q0;

/* JADX INFO: compiled from: AppBarLayout.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class c implements InterfaceC0638q0 {
    public final /* synthetic */ AppBarLayout a;
    public final /* synthetic */ boolean b;

    public c(AppBarLayout appBarLayout, boolean z) {
        this.a = appBarLayout;
        this.b = z;
    }

    @Override // defpackage.InterfaceC0638q0
    public final boolean a(View view) {
        this.a.setExpanded(this.b);
        return true;
    }
}
