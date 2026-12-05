package defpackage;

import android.view.View;

/* JADX INFO: compiled from: ViewCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ex extends Fx.b<Boolean> {
    public Ex() {
        super(2131296873, Boolean.class, 0, 28);
    }

    @Override // Fx.b
    public final Boolean a(View view) {
        return Boolean.valueOf(Fx.l.c(view));
    }

    @Override // Fx.b
    public final void b(View view, Boolean bool) {
        Fx.l.g(view, bool.booleanValue());
    }

    @Override // Fx.b
    public final boolean e(Boolean bool, Boolean bool2) {
        Boolean bool3 = bool;
        Boolean bool4 = bool2;
        return !((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue()));
    }
}
