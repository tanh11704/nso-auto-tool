package defpackage;

import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;

/* JADX INFO: compiled from: AccessibilityManagerCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class P implements AccessibilityManager.TouchExplorationStateChangeListener {
    public final O a;

    public P(O o) {
        this.a = o;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof P) {
            return this.a.equals(((P) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        Mc mc = (Mc) ((S2) this.a).c;
        AutoCompleteTextView autoCompleteTextView = mc.h;
        if (autoCompleteTextView == null || C0505mb.B(autoCompleteTextView)) {
            return;
        }
        Fx.L(mc.d, z ? 2 : 1);
    }
}
