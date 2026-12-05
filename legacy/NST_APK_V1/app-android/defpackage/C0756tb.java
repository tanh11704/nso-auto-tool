package defpackage;

/* JADX INFO: renamed from: tb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultExecutor.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0756tb {
    public static final Nb a;

    static {
        String property;
        Nb nb;
        int i = C0203dv.a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null ? false : Boolean.parseBoolean(property)) {
            ExecutorC0792ub executorC0792ub = C0721sc.a;
            Ma ma = Ck.a;
            ma.getClass();
            nb = !(ma instanceof Nb) ? RunnableC0720sb.h : (Nb) ma;
        } else {
            nb = RunnableC0720sb.h;
        }
        a = nb;
    }
}
