package defpackage;

import android.graphics.Typeface;

/* JADX INFO: compiled from: CancelableFontCallback.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class L7 extends AbstractC0713s4 {
    public final Typeface c;
    public final a d;
    public boolean e;

    /* JADX INFO: compiled from: CancelableFontCallback.java */
    public interface a {
    }

    public L7(C0289g9 c0289g9, Typeface typeface) {
        this.c = typeface;
        this.d = c0289g9;
    }

    @Override // defpackage.AbstractC0713s4
    public final void g(int i) {
        if (this.e) {
            return;
        }
        C0325h9 c0325h9 = ((C0289g9) this.d).a;
        if (c0325h9.k(this.c)) {
            c0325h9.i(false);
        }
    }

    @Override // defpackage.AbstractC0713s4
    public final void h(Typeface typeface, boolean z) {
        if (this.e) {
            return;
        }
        C0325h9 c0325h9 = ((C0289g9) this.d).a;
        if (c0325h9.k(typeface)) {
            c0325h9.i(false);
        }
    }
}
