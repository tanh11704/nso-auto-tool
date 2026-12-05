package defpackage;

import java.io.Serializable;

/* JADX INFO: renamed from: w9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CoroutineContextImpl.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0862w9 implements Ma, Serializable {
    public final Ma b;
    public final Ma.b c;

    /* JADX INFO: renamed from: w9$a */
    /* JADX INFO: compiled from: CoroutineContextImpl.kt */
    public static final class a extends AbstractC0657qj implements InterfaceC0367ig<String, Ma.b, String> {
        public static final a b = new a();

        public a() {
            super(2);
        }

        @Override // defpackage.InterfaceC0367ig
        public final String a(String str, Ma.b bVar) {
            String str2 = str;
            Ma.b bVar2 = bVar;
            Bi.e("acc", str2);
            Bi.e("element", bVar2);
            if (str2.length() == 0) {
                return bVar2.toString();
            }
            return str2 + ", " + bVar2;
        }
    }

    public C0862w9(Ma ma, Ma.b bVar) {
        Bi.e("left", ma);
        Bi.e("element", bVar);
        this.b = ma;
        this.c = bVar;
    }

    public final boolean equals(Object obj) {
        boolean zA;
        if (this != obj) {
            if (!(obj instanceof C0862w9)) {
                return false;
            }
            C0862w9 c0862w9 = (C0862w9) obj;
            c0862w9.getClass();
            int i = 2;
            C0862w9 c0862w10 = c0862w9;
            int i2 = 2;
            while (true) {
                Ma ma = c0862w10.b;
                c0862w10 = ma instanceof C0862w9 ? (C0862w9) ma : null;
                if (c0862w10 == null) {
                    break;
                }
                i2++;
            }
            C0862w9 c0862w11 = this;
            while (true) {
                Ma ma2 = c0862w11.b;
                c0862w11 = ma2 instanceof C0862w9 ? (C0862w9) ma2 : null;
                if (c0862w11 == null) {
                    break;
                }
                i++;
            }
            if (i2 != i) {
                return false;
            }
            C0862w9 c0862w12 = this;
            while (true) {
                Ma.b bVar = c0862w12.c;
                if (!Bi.a(c0862w9.get(bVar.getKey()), bVar)) {
                    zA = false;
                    break;
                }
                Ma ma3 = c0862w12.b;
                if (!(ma3 instanceof C0862w9)) {
                    Bi.c("null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element", ma3);
                    Ma.b bVar2 = (Ma.b) ma3;
                    zA = Bi.a(c0862w9.get(bVar2.getKey()), bVar2);
                    break;
                }
                c0862w12 = (C0862w9) ma3;
            }
            if (!zA) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.Ma
    public final <R> R fold(R r, InterfaceC0367ig<? super R, ? super Ma.b, ? extends R> interfaceC0367ig) {
        return interfaceC0367ig.a((Object) this.b.fold(r, interfaceC0367ig), this.c);
    }

    @Override // defpackage.Ma
    public final <E extends Ma.b> E get(Ma.c<E> cVar) {
        Bi.e("key", cVar);
        C0862w9 c0862w9 = this;
        while (true) {
            E e = (E) c0862w9.c.get(cVar);
            if (e != null) {
                return e;
            }
            Ma ma = c0862w9.b;
            if (!(ma instanceof C0862w9)) {
                return (E) ma.get(cVar);
            }
            c0862w9 = (C0862w9) ma;
        }
    }

    public final int hashCode() {
        return this.c.hashCode() + this.b.hashCode();
    }

    @Override // defpackage.Ma
    public final Ma minusKey(Ma.c<?> cVar) {
        Bi.e("key", cVar);
        Ma.b bVar = this.c;
        Ma.b bVar2 = bVar.get(cVar);
        Ma ma = this.b;
        if (bVar2 != null) {
            return ma;
        }
        Ma maMinusKey = ma.minusKey(cVar);
        if (maMinusKey == ma) {
            return this;
        }
        return maMinusKey == C0722sd.b ? bVar : new C0862w9(maMinusKey, bVar);
    }

    public final String toString() {
        return "[" + ((String) fold("", a.b)) + ']';
    }
}
