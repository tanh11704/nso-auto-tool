package defpackage;

/* JADX INFO: renamed from: w4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BasicFuseableObserver.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0857w4<T, R> implements Fn<T>, InterfaceC0128bq<R> {
    public final Fn<? super R> b;
    public InterfaceC0865wc c;
    public InterfaceC0128bq<T> d;
    public boolean e;

    public AbstractC0857w4(Fn<? super R> fn) {
        this.b = fn;
    }

    @Override // defpackage.Fn
    public final void a() {
        if (this.e) {
            return;
        }
        this.e = true;
        this.b.a();
    }

    @Override // defpackage.InterfaceC0865wc
    public final void c() {
        this.c.c();
    }

    @Override // defpackage.Ns
    public final void clear() {
        this.d.clear();
    }

    public final int d() {
        return 0;
    }

    @Override // defpackage.Ns
    public final boolean e(R r) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // defpackage.Ns
    public final boolean isEmpty() {
        return this.d.isEmpty();
    }

    public int k() {
        return d();
    }

    @Override // defpackage.Fn
    public final void onError(Throwable th) {
        if (this.e) {
            C0916xr.b(th);
        } else {
            this.e = true;
            this.b.onError(th);
        }
    }

    @Override // defpackage.Fn
    public final void onSubscribe(InterfaceC0865wc interfaceC0865wc) {
        if (EnumC0973zc.f(this.c, interfaceC0865wc)) {
            this.c = interfaceC0865wc;
            if (interfaceC0865wc instanceof InterfaceC0128bq) {
                this.d = (InterfaceC0128bq) interfaceC0865wc;
            }
            this.b.onSubscribe(this);
        }
    }
}
