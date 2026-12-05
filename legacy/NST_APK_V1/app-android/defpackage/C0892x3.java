package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: x3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AtomicThrowable.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0892x3 extends AtomicReference<Throwable> {
    public final boolean a(Throwable th) {
        Gd.a aVar = Gd.a;
        while (true) {
            Throwable th2 = get();
            if (th2 == Gd.a) {
                return false;
            }
            Throwable p9 = th2 == null ? th : new P9(th2, th);
            while (!compareAndSet(th2, p9)) {
                if (get() != th2) {
                }
            }
            return true;
        }
    }

    public final Throwable b() {
        Gd.a aVar = Gd.a;
        Throwable th = get();
        Gd.a aVar2 = Gd.a;
        return th != aVar2 ? getAndSet(aVar2) : th;
    }
}
