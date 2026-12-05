package defpackage;

import android.view.View;
import java.util.List;

/* JADX INFO: renamed from: mi, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InsetsAnimationCallback.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0512mi extends Sy.b {
    public final View c;
    public int d;
    public int e;
    public final int[] f = new int[2];

    public C0512mi(View view) {
        this.c = view;
    }

    @Override // Sy.b
    public final Ty a(Ty ty, List<Sy> list) {
        for (Sy sy : list) {
            if ((sy.a.c() & 8) != 0) {
                this.c.setTranslationY(C0854w1.c(this.e, 0, sy.a.b()));
                break;
            }
        }
        return ty;
    }
}
