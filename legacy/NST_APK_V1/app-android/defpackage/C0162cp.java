package defpackage;

/* JADX INFO: renamed from: cp, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Pools.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0162cp<T> extends C0321h5 {
    public final Object c;

    public C0162cp() {
        super(12, 1);
        this.c = new Object();
    }

    @Override // defpackage.C0321h5
    public final T a() {
        T t;
        synchronized (this.c) {
            t = (T) super.a();
        }
        return t;
    }

    @Override // defpackage.C0321h5
    public final boolean l(T t) {
        boolean zL;
        synchronized (this.c) {
            zL = super.l(t);
        }
        return zL;
    }
}
