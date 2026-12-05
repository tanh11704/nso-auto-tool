package defpackage;

import java.io.Serializable;

/* JADX INFO: renamed from: cv, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyJVM.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0168cv<T> implements Serializable {
    public Sf<? extends T> b;
    public volatile Object c = C0505mb.o;
    public final Object d = this;

    public C0168cv(Sf sf) {
        this.b = sf;
    }

    public final T a() {
        T tC;
        T t = (T) this.c;
        C0505mb c0505mb = C0505mb.o;
        if (t != c0505mb) {
            return t;
        }
        synchronized (this.d) {
            tC = (T) this.c;
            if (tC == c0505mb) {
                Sf<? extends T> sf = this.b;
                Bi.b(sf);
                tC = sf.c();
                this.c = tC;
                this.b = null;
            }
        }
        return tC;
    }

    public final String toString() {
        return this.c != C0505mb.o ? String.valueOf(a()) : "Lazy value not initialized yet.";
    }
}
