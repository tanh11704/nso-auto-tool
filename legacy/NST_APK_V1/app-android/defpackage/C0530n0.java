package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;

/* JADX INFO: renamed from: n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AccessibilityNodeProviderCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0530n0 {
    public final Object a;

    /* JADX INFO: renamed from: n0$a */
    /* JADX INFO: compiled from: AccessibilityNodeProviderCompat.java */
    public static class a extends AccessibilityNodeProvider {
        public final C0530n0 a;

        public a(C0530n0 c0530n0) {
            this.a = c0530n0;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
            C0494m0 c0494m0A = this.a.a(i);
            if (c0494m0A == null) {
                return null;
            }
            return c0494m0A.a;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i) {
            this.a.getClass();
            return null;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final boolean performAction(int i, int i2, Bundle bundle) {
            return this.a.c(i, i2, bundle);
        }
    }

    /* JADX INFO: renamed from: n0$b */
    /* JADX INFO: compiled from: AccessibilityNodeProviderCompat.java */
    public static class b extends a {
        public b(C0530n0 c0530n0) {
            super(c0530n0);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final AccessibilityNodeInfo findFocus(int i) {
            C0494m0 c0494m0B = this.a.b(i);
            if (c0494m0B == null) {
                return null;
            }
            return c0494m0B.a;
        }
    }

    /* JADX INFO: renamed from: n0$c */
    /* JADX INFO: compiled from: AccessibilityNodeProviderCompat.java */
    public static class c extends b {
        public c(C0530n0 c0530n0) {
            super(c0530n0);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final void addExtraDataToAccessibilityNodeInfo(int i, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.a.getClass();
        }
    }

    public C0530n0() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            this.a = new c(this);
            return;
        }
        if (i >= 19) {
            this.a = new b(this);
        } else if (i >= 16) {
            this.a = new a(this);
        } else {
            this.a = null;
        }
    }

    public C0494m0 a(int i) {
        return null;
    }

    public C0494m0 b(int i) {
        return null;
    }

    public boolean c(int i, int i2, Bundle bundle) {
        return false;
    }

    public C0530n0(Object obj) {
        this.a = obj;
    }
}
