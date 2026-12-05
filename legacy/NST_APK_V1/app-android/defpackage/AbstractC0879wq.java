package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: wq, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReferenceDisposable.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0879wq<T> extends AtomicReference<T> implements InterfaceC0865wc {
    public AbstractC0879wq(T t) {
        super(t);
    }

    public final boolean a() {
        return get() == null;
    }

    public abstract void b(T t);

    @Override // defpackage.InterfaceC0865wc
    public final void c() {
        T andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        b(andSet);
    }
}
