package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: w3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Atomic.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0856w3<T> extends Vn {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(AbstractC0856w3.class, Object.class, "_consensus");
    private volatile /* synthetic */ Object _consensus = C0548ni.d;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.Vn
    public final Object a(Object obj) {
        Object obj2 = this._consensus;
        C0755ta c0755ta = C0548ni.d;
        if (obj2 == c0755ta) {
            C0755ta c0755taC = c(obj);
            obj2 = this._consensus;
            if (obj2 == c0755ta) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, c0755ta, c0755taC)) {
                    if (atomicReferenceFieldUpdater.get(this) != c0755ta) {
                        obj2 = this._consensus;
                    }
                }
                obj2 = c0755taC;
            }
        }
        b(obj, obj2);
        return obj2;
    }

    public abstract void b(T t, Object obj);

    public abstract C0755ta c(Object obj);
}
