package defpackage;

import android.view.accessibility.AccessibilityManager;

/* JADX INFO: compiled from: AccessibilityManagerCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class N {
    public static boolean a(AccessibilityManager accessibilityManager, O o) {
        return accessibilityManager.addTouchExplorationStateChangeListener(new P(o));
    }

    public static boolean b(AccessibilityManager accessibilityManager, O o) {
        return accessibilityManager.removeTouchExplorationStateChangeListener(new P(o));
    }
}
