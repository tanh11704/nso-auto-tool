package defpackage;

import android.annotation.SuppressLint;
import android.view.View;

/* JADX INFO: renamed from: t2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatSpinner.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0747t2 extends AbstractViewOnTouchListenerC0724sf {
    public final /* synthetic */ C0783u2.g k;
    public final /* synthetic */ C0783u2 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0747t2(C0783u2 c0783u2, View view, C0783u2.g gVar) {
        super(view);
        this.l = c0783u2;
        this.k = gVar;
    }

    @Override // defpackage.AbstractViewOnTouchListenerC0724sf
    public final Js b() {
        return this.k;
    }

    @Override // defpackage.AbstractViewOnTouchListenerC0724sf
    @SuppressLint({"SyntheticAccessor"})
    public final boolean c() {
        C0783u2 c0783u2 = this.l;
        if (c0783u2.getInternalPopup().b()) {
            return true;
        }
        c0783u2.b();
        return true;
    }
}
