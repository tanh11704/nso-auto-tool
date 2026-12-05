package defpackage;

import android.view.View;
import java.io.File;

/* JADX INFO: renamed from: oi, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class ViewOnClickListenerC0584oi implements View.OnClickListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ C0763ti c;

    public /* synthetic */ ViewOnClickListenerC0584oi(C0763ti c0763ti, int i) {
        this.b = i;
        this.c = c0763ti;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.b) {
            case 0:
                C0763ti c0763ti = this.c;
                c0763ti.s0.b();
                Be.d(c0763ti.s0.d);
                c0763ti.f0(false, false);
                break;
            default:
                C0763ti c0763ti2 = this.c;
                File file = c0763ti2.s0.j;
                c0763ti2.k0(null, file == null ? null : file.getAbsolutePath());
                break;
        }
    }
}
