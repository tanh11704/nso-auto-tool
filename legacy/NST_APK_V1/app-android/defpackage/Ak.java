package defpackage;

/* JADX INFO: compiled from: MainCoroutineDispatcher.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class Ak extends Na {
    public abstract Ak L();

    @Override // defpackage.Na
    public String toString() {
        Ak akL;
        String str;
        ExecutorC0792ub executorC0792ub = C0721sc.a;
        Ak ak = Ck.a;
        if (this == ak) {
            str = "Dispatchers.Main";
        } else {
            try {
                akL = ak.L();
            } catch (UnsupportedOperationException unused) {
                akL = null;
            }
            str = this == akL ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        return getClass().getSimpleName() + '@' + C0505mb.u(this);
    }
}
