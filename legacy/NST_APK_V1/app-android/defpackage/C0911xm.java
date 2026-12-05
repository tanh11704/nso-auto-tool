package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: xm, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MpscLinkedQueue.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0911xm<T> implements Ns {
    public final AtomicReference<a<T>> b;
    public final AtomicReference<a<T>> c;

    /* JADX INFO: renamed from: xm$a */
    /* JADX INFO: compiled from: MpscLinkedQueue.java */
    public static final class a<E> extends AtomicReference<a<E>> {
        public E b;

        public a() {
        }

        public a(E e) {
            this.b = e;
        }
    }

    public C0911xm() {
        AtomicReference<a<T>> atomicReference = new AtomicReference<>();
        this.b = atomicReference;
        AtomicReference<a<T>> atomicReference2 = new AtomicReference<>();
        this.c = atomicReference2;
        a<T> aVar = new a<>();
        atomicReference2.lazySet(aVar);
        atomicReference.getAndSet(aVar);
    }

    @Override // defpackage.Ns
    public final void clear() {
        while (h() != null && !isEmpty()) {
        }
    }

    @Override // defpackage.Ns
    public final boolean e(T t) {
        if (t == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        a<T> aVar = new a<>(t);
        this.b.getAndSet(aVar).lazySet(aVar);
        return true;
    }

    @Override // defpackage.Ns
    public final T h() {
        a<T> aVar;
        AtomicReference<a<T>> atomicReference = this.c;
        a<T> aVar2 = atomicReference.get();
        a<T> aVar3 = (a) aVar2.get();
        if (aVar3 != null) {
            T t = aVar3.b;
            aVar3.b = null;
            atomicReference.lazySet(aVar3);
            return t;
        }
        if (aVar2 == this.b.get()) {
            return null;
        }
        do {
            aVar = (a) aVar2.get();
        } while (aVar == null);
        T t2 = aVar.b;
        aVar.b = null;
        atomicReference.lazySet(aVar);
        return t2;
    }

    @Override // defpackage.Ns
    public final boolean isEmpty() {
        return this.c.get() == this.b.get();
    }
}
