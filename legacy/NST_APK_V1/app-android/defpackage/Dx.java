package defpackage;

import android.text.TextUtils;
import android.view.View;

/* JADX INFO: compiled from: ViewCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Dx extends Fx.b<CharSequence> {
    public Dx() {
        super(2131296879, CharSequence.class, 64, 30);
    }

    @Override // Fx.b
    public final CharSequence a(View view) {
        return Fx.n.a(view);
    }

    @Override // Fx.b
    public final void b(View view, CharSequence charSequence) {
        Fx.n.b(view, charSequence);
    }

    @Override // Fx.b
    public final boolean e(CharSequence charSequence, CharSequence charSequence2) {
        return !TextUtils.equals(charSequence, charSequence2);
    }
}
