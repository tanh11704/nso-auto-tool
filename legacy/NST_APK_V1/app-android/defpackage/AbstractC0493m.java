package defpackage;

/* JADX INFO: renamed from: m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractCoroutine.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0493m<T> extends Qi implements Ga<T> {
    @Override // defpackage.Qi
    public final void C(Object obj) {
        if (obj instanceof F9) {
            Throwable th = ((F9) obj).a;
        }
    }

    @Override // defpackage.Ga
    public final Ma c() {
        return null;
    }

    @Override // defpackage.Ga
    public final void d(Object obj) {
        Throwable thA = C0271fr.a(obj);
        if (thA != null) {
            obj = new F9(thA);
        }
        Object objY = y(obj);
        if (objY == C0505mb.j) {
            return;
        }
        g(objY);
    }

    @Override // defpackage.Qi
    public final String j() {
        return Bi.g(getClass().getSimpleName(), " was cancelled");
    }

    @Override // defpackage.Qi
    public final void s(I9 i9) {
        C0505mb.w(null, i9);
    }
}
