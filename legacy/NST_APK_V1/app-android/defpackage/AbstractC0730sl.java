package defpackage;

/* JADX INFO: renamed from: sl, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Maybe.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0730sl<T> implements InterfaceC0874wl<T> {
    @Override // defpackage.InterfaceC0874wl
    public final void a(InterfaceC0838vl<? super T> interfaceC0838vl) {
        try {
            b(interfaceC0838vl);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            C0505mb.J(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void b(InterfaceC0838vl<? super T> interfaceC0838vl);
}
