package defpackage;

import android.view.View;

/* JADX INFO: renamed from: pi, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class ViewOnClickListenerC0620pi implements View.OnClickListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ C0763ti c;

    public /* synthetic */ ViewOnClickListenerC0620pi(C0763ti c0763ti, int i) {
        this.b = i;
        this.c = c0763ti;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.b) {
            case 0:
                this.c.i0();
                break;
            case 1:
                C0763ti c0763ti = this.c;
                c0763ti.s0.b();
                Be.d(c0763ti.s0.d);
                c0763ti.f0(false, false);
                break;
            default:
                this.c.v0.a(null);
                break;
        }
    }
}
