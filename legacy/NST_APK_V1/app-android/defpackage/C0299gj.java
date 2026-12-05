package defpackage;

import java.io.Reader;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: gj, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JsonTreeReader.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0299gj extends C0227ej {
    public static final a u = new a();
    public static final Object v = new Object();
    public Object[] q;
    public int r;
    public String[] s;
    public int[] t;

    /* JADX INFO: renamed from: gj$a */
    /* JADX INFO: compiled from: JsonTreeReader.java */
    public class a extends Reader {
        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public final int read(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }
    }

    public C0299gj(Zi zi) {
        super(u);
        this.q = new Object[32];
        this.r = 0;
        this.s = new String[32];
        this.t = new int[32];
        i0(zi);
    }

    @Override // defpackage.C0227ej
    public final String D() {
        return e0(false);
    }

    @Override // defpackage.C0227ej
    public final String G() {
        return e0(true);
    }

    @Override // defpackage.C0227ej
    public final boolean J() {
        int iW = W();
        return (iW == 4 || iW == 2 || iW == 10) ? false : true;
    }

    @Override // defpackage.C0227ej
    public final boolean M() {
        d0(8);
        boolean zB = ((C0192dj) h0()).b();
        int i = this.r;
        if (i > 0) {
            int[] iArr = this.t;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return zB;
    }

    @Override // defpackage.C0227ej
    public final double N() {
        int iW = W();
        if (iW != 7 && iW != 6) {
            throw new IllegalStateException("Expected " + P5.t(7) + " but was " + P5.t(iW) + f0());
        }
        C0192dj c0192dj = (C0192dj) g0();
        double dDoubleValue = c0192dj.b instanceof Number ? c0192dj.c().doubleValue() : Double.parseDouble(c0192dj.d());
        if (!this.c && (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue))) {
            throw new NumberFormatException("JSON forbids NaN and infinities: " + dDoubleValue);
        }
        h0();
        int i = this.r;
        if (i > 0) {
            int[] iArr = this.t;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return dDoubleValue;
    }

    @Override // defpackage.C0227ej
    public final int O() {
        int iW = W();
        if (iW != 7 && iW != 6) {
            throw new IllegalStateException("Expected " + P5.t(7) + " but was " + P5.t(iW) + f0());
        }
        C0192dj c0192dj = (C0192dj) g0();
        int iIntValue = c0192dj.b instanceof Number ? c0192dj.c().intValue() : Integer.parseInt(c0192dj.d());
        h0();
        int i = this.r;
        if (i > 0) {
            int[] iArr = this.t;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return iIntValue;
    }

    @Override // defpackage.C0227ej
    public final long P() {
        int iW = W();
        if (iW != 7 && iW != 6) {
            throw new IllegalStateException("Expected " + P5.t(7) + " but was " + P5.t(iW) + f0());
        }
        C0192dj c0192dj = (C0192dj) g0();
        long jLongValue = c0192dj.b instanceof Number ? c0192dj.c().longValue() : Long.parseLong(c0192dj.d());
        h0();
        int i = this.r;
        if (i > 0) {
            int[] iArr = this.t;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return jLongValue;
    }

    @Override // defpackage.C0227ej
    public final String Q() {
        d0(5);
        Map.Entry entry = (Map.Entry) ((Iterator) g0()).next();
        String str = (String) entry.getKey();
        this.s[this.r - 1] = str;
        i0(entry.getValue());
        return str;
    }

    @Override // defpackage.C0227ej
    public final void S() {
        d0(9);
        h0();
        int i = this.r;
        if (i > 0) {
            int[] iArr = this.t;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // defpackage.C0227ej
    public final String U() {
        int iW = W();
        if (iW != 6 && iW != 7) {
            throw new IllegalStateException("Expected " + P5.t(6) + " but was " + P5.t(iW) + f0());
        }
        String strD = ((C0192dj) h0()).d();
        int i = this.r;
        if (i > 0) {
            int[] iArr = this.t;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return strD;
    }

    @Override // defpackage.C0227ej
    public final int W() {
        if (this.r == 0) {
            return 10;
        }
        Object objG0 = g0();
        if (objG0 instanceof Iterator) {
            boolean z = this.q[this.r - 2] instanceof C0156cj;
            Iterator it = (Iterator) objG0;
            if (!it.hasNext()) {
                return z ? 4 : 2;
            }
            if (z) {
                return 5;
            }
            i0(it.next());
            return W();
        }
        if (objG0 instanceof C0156cj) {
            return 3;
        }
        if (objG0 instanceof Xi) {
            return 1;
        }
        if (!(objG0 instanceof C0192dj)) {
            if (objG0 instanceof C0121bj) {
                return 9;
            }
            if (objG0 == v) {
                throw new IllegalStateException("JsonReader is closed");
            }
            throw new AssertionError();
        }
        Serializable serializable = ((C0192dj) objG0).b;
        if (serializable instanceof String) {
            return 6;
        }
        if (serializable instanceof Boolean) {
            return 8;
        }
        if (serializable instanceof Number) {
            return 7;
        }
        throw new AssertionError();
    }

    @Override // defpackage.C0227ej
    public final void a() {
        d0(1);
        i0(((Xi) g0()).b.iterator());
        this.t[this.r - 1] = 0;
    }

    @Override // defpackage.C0227ej
    public final void b0() {
        if (W() == 5) {
            Q();
            this.s[this.r - 2] = "null";
        } else {
            h0();
            int i = this.r;
            if (i > 0) {
                this.s[i - 1] = "null";
            }
        }
        int i2 = this.r;
        if (i2 > 0) {
            int[] iArr = this.t;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
    }

    @Override // defpackage.C0227ej, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.q = new Object[]{v};
        this.r = 1;
    }

    public final void d0(int i) {
        if (W() == i) {
            return;
        }
        throw new IllegalStateException("Expected " + P5.t(i) + " but was " + P5.t(W()) + f0());
    }

    public final String e0(boolean z) {
        StringBuilder sb = new StringBuilder("$");
        int i = 0;
        while (true) {
            int i2 = this.r;
            if (i >= i2) {
                return sb.toString();
            }
            Object[] objArr = this.q;
            Object obj = objArr[i];
            if (obj instanceof Xi) {
                i++;
                if (i < i2 && (objArr[i] instanceof Iterator)) {
                    int i3 = this.t[i];
                    if (z && i3 > 0 && (i == i2 - 1 || i == i2 - 2)) {
                        i3--;
                    }
                    sb.append('[');
                    sb.append(i3);
                    sb.append(']');
                }
            } else if ((obj instanceof C0156cj) && (i = i + 1) < i2 && (objArr[i] instanceof Iterator)) {
                sb.append('.');
                String str = this.s[i];
                if (str != null) {
                    sb.append(str);
                }
            }
            i++;
        }
    }

    public final String f0() {
        return " at path " + e0(false);
    }

    public final Object g0() {
        return this.q[this.r - 1];
    }

    public final Object h0() {
        Object[] objArr = this.q;
        int i = this.r - 1;
        this.r = i;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    public final void i0(Object obj) {
        int i = this.r;
        Object[] objArr = this.q;
        if (i == objArr.length) {
            int i2 = i * 2;
            this.q = Arrays.copyOf(objArr, i2);
            this.t = Arrays.copyOf(this.t, i2);
            this.s = (String[]) Arrays.copyOf(this.s, i2);
        }
        Object[] objArr2 = this.q;
        int i3 = this.r;
        this.r = i3 + 1;
        objArr2[i3] = obj;
    }

    @Override // defpackage.C0227ej
    public final void o() {
        d0(3);
        i0(new Hj.b.a((Hj.b) ((C0156cj) g0()).b.entrySet()));
    }

    @Override // defpackage.C0227ej
    public final String toString() {
        return C0299gj.class.getSimpleName() + f0();
    }

    @Override // defpackage.C0227ej
    public final void u() {
        d0(2);
        h0();
        h0();
        int i = this.r;
        if (i > 0) {
            int[] iArr = this.t;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // defpackage.C0227ej
    public final void v() {
        d0(4);
        h0();
        h0();
        int i = this.r;
        if (i > 0) {
            int[] iArr = this.t;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }
}
