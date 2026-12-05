package defpackage;

/* JADX INFO: compiled from: Single.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class Ps<T> {
    public final Vs a(Sr sr) {
        C0840vn.b("scheduler is null", sr);
        return new Vs(this, sr);
    }

    public final void b(Ws<? super T> ws) {
        C0840vn.b("observer is null", ws);
        try {
            c(ws);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            C0505mb.J(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void c(Ws<? super T> ws);

    public final Zs d(Sr sr) {
        C0840vn.b("scheduler is null", sr);
        return new Zs(this, sr);
    }
}
