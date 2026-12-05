package androidx.preference;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import defpackage.ComponentCallbacksC0760tf;
import defpackage.Nw;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class PreferenceScreen extends PreferenceGroup {
    public final boolean U;

    public PreferenceScreen(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, Nw.a(context, 2130969509, R.attr.preferenceScreenStyle));
        this.U = true;
    }

    @Override // androidx.preference.Preference
    public final void m() {
        e.b bVar;
        if (this.n != null || this.o != null || this.P.size() == 0 || (bVar = this.c.j) == null) {
            return;
        }
        b bVar2 = (b) bVar;
        boolean zA = false;
        for (ComponentCallbacksC0760tf componentCallbacksC0760tf = bVar2; !zA && componentCallbacksC0760tf != null; componentCallbacksC0760tf = componentCallbacksC0760tf.v) {
            if (componentCallbacksC0760tf instanceof b.f) {
                zA = ((b.f) componentCallbacksC0760tf).a();
            }
        }
        if (!zA && (bVar2.i() instanceof b.f)) {
            zA = ((b.f) bVar2.i()).a();
        }
        if (zA || !(bVar2.g() instanceof b.f)) {
            return;
        }
        ((b.f) bVar2.g()).a();
    }
}
