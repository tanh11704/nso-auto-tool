package defpackage;

import android.view.View;

/* JADX INFO: renamed from: b9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class ViewOnFocusChangeListenerC0111b9 implements View.OnFocusChangeListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ AbstractC0974zd c;

    public /* synthetic */ ViewOnFocusChangeListenerC0111b9(AbstractC0974zd abstractC0974zd, int i) {
        this.b = i;
        this.c = abstractC0974zd;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        switch (this.b) {
            case 0:
                C0182d9 c0182d9 = (C0182d9) this.c;
                c0182d9.t(c0182d9.u());
                break;
            default:
                Mc mc = (Mc) this.c;
                mc.l = z;
                mc.q();
                if (!z) {
                    mc.t(false);
                    mc.m = false;
                }
                break;
        }
    }
}
