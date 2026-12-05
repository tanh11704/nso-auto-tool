package defpackage;

/* JADX INFO: renamed from: hs, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SerializedObserver.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0344hs<T> implements Fn<T>, InterfaceC0865wc {
    public final Fn<? super T> b;
    public InterfaceC0865wc c;
    public boolean d;
    public X2 e;
    public volatile boolean f;

    public C0344hs(Fn<? super T> fn) {
        this.b = fn;
    }

    @Override // defpackage.Fn
    public final void a() {
        if (this.f) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f) {
                    return;
                }
                if (!this.d) {
                    this.f = true;
                    this.d = true;
                    this.b.a();
                } else {
                    X2 x2 = this.e;
                    if (x2 == null) {
                        x2 = new X2();
                        this.e = x2;
                    }
                    x2.a(EnumC0589on.COMPLETE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.Fn
    public final void b(T t) {
        if (this.f) {
            return;
        }
        if (t == null) {
            this.c.c();
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return;
        }
        synchronized (this) {
            try {
                if (this.f) {
                    return;
                }
                if (!this.d) {
                    this.d = true;
                    this.b.b(t);
                    d();
                } else {
                    X2 x2 = this.e;
                    if (x2 == null) {
                        x2 = new X2();
                        this.e = x2;
                    }
                    x2.a(t);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC0865wc
    public final void c() {
        this.c.c();
    }

    public final void d() {
        Object obj;
        while (true) {
            synchronized (this) {
                try {
                    X2 x2 = this.e;
                    if (x2 == null) {
                        this.d = false;
                        return;
                    }
                    this.e = null;
                    Fn<? super T> fn = this.b;
                    for (Object[] objArr = (Object[]) x2.b; objArr != null; objArr = (Object[]) objArr[4]) {
                        for (int i = 0; i < 4 && (obj = objArr[i]) != null; i++) {
                            if (obj == EnumC0589on.COMPLETE) {
                                fn.a();
                                return;
                            } else {
                                if (obj instanceof EnumC0589on.b) {
                                    fn.onError(((EnumC0589on.b) obj).b);
                                    return;
                                }
                                if (obj instanceof EnumC0589on.a) {
                                    fn.onSubscribe(null);
                                } else {
                                    fn.b(obj);
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // defpackage.Fn
    public final void onError(Throwable th) {
        if (this.f) {
            C0916xr.b(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z = true;
                if (!this.f) {
                    if (this.d) {
                        this.f = true;
                        X2 x2 = this.e;
                        if (x2 == null) {
                            x2 = new X2();
                            this.e = x2;
                        }
                        ((Object[]) x2.b)[0] = new EnumC0589on.b(th);
                        return;
                    }
                    this.f = true;
                    this.d = true;
                    z = false;
                }
                if (z) {
                    C0916xr.b(th);
                } else {
                    this.b.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.Fn
    public final void onSubscribe(InterfaceC0865wc interfaceC0865wc) {
        if (EnumC0973zc.f(this.c, interfaceC0865wc)) {
            this.c = interfaceC0865wc;
            this.b.onSubscribe(this);
        }
    }
}
