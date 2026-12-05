package defpackage;

import java.util.HashMap;

/* JADX INFO: renamed from: ce, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExtendedCameraConfigProviderStore.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0151ce {
    public static final Object a = new Object();
    public static final HashMap b = new HashMap();

    public static O6 a(AbstractC0475lh abstractC0475lh) {
        O6 o6;
        synchronized (a) {
            o6 = (O6) b.get(abstractC0475lh);
        }
        return o6 == null ? O6.a : o6;
    }
}
