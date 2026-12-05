package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: CancellableContinuationImpl.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class E9 {
    public final Object a;
    public final K7 b;
    public final Uf<Throwable, C0505mb> c;
    public final Object d;
    public final Throwable e;

    /* JADX WARN: Multi-variable type inference failed */
    public E9(Object obj, K7 k7, Uf<? super Throwable, C0505mb> uf, Object obj2, Throwable th) {
        this.a = obj;
        this.b = k7;
        this.c = uf;
        this.d = obj2;
        this.e = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E9)) {
            return false;
        }
        E9 e9 = (E9) obj;
        return Bi.a(this.a, e9.a) && Bi.a(this.b, e9.b) && Bi.a(this.c, e9.c) && Bi.a(this.d, e9.d) && Bi.a(this.e, e9.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        K7 k7 = this.b;
        int iHashCode2 = (iHashCode + (k7 == null ? 0 : k7.hashCode())) * 31;
        Uf<Throwable, C0505mb> uf = this.c;
        int iHashCode3 = (iHashCode2 + (uf == null ? 0 : uf.hashCode())) * 31;
        Object obj2 = this.d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public /* synthetic */ E9(Object obj, K7 k7, Uf uf, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : k7, (Uf<? super Throwable, C0505mb>) ((i & 4) != 0 ? null : uf), (Object) null, (i & 16) != 0 ? null : cancellationException);
    }
}
