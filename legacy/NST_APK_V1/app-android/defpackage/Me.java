package defpackage;

/* JADX INFO: compiled from: Flowable.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class Me<T> implements InterfaceC0091aq<T> {
    public static final int a = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());

    @Override // defpackage.InterfaceC0091aq
    public final void a(We we) {
        if (we instanceof We) {
            b(we);
        } else {
            C0840vn.b("s is null", we);
            b(new Nt(we));
        }
    }

    public final void b(We<? super T> we) {
        C0840vn.b("s is null", we);
        try {
            c(we);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            C0505mb.J(th);
            C0916xr.b(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void c(We we);
}
