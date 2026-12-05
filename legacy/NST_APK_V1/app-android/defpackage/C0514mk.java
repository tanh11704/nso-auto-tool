package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: mk, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LockFreeTaskQueue.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0514mk<E> {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(C0514mk.class, Object.class, "_cur");
    private volatile /* synthetic */ Object _cur = new C0550nk(8, false);

    public final boolean a(E e) {
        while (true) {
            C0550nk c0550nk = (C0550nk) this._cur;
            int iA = c0550nk.a(e);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
                C0550nk<E> c0550nkE = c0550nk.e();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, c0550nk, c0550nkE) && atomicReferenceFieldUpdater.get(this) == c0550nk) {
                }
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final void b() {
        while (true) {
            C0550nk c0550nk = (C0550nk) this._cur;
            if (c0550nk.b()) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            C0550nk<E> c0550nkE = c0550nk.e();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, c0550nk, c0550nkE) && atomicReferenceFieldUpdater.get(this) == c0550nk) {
            }
        }
    }

    public final int c() {
        return ((C0550nk) this._cur).c();
    }

    public final E d() {
        while (true) {
            C0550nk c0550nk = (C0550nk) this._cur;
            E e = (E) c0550nk.f();
            if (e != C0550nk.g) {
                return e;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            C0550nk<E> c0550nkE = c0550nk.e();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, c0550nk, c0550nkE) && atomicReferenceFieldUpdater.get(this) == c0550nk) {
            }
        }
    }
}
