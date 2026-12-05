package defpackage;

import javax.microedition.amms.control.audioeffect.ReverbSourceControl;

/* JADX INFO: compiled from: SymbolTable.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Tu {
    public final C0068a9 a;
    public int c;
    public String d;
    public int e;
    public int i;
    public C0321h5 j;
    public int k;
    public a[] l;
    public int m;
    public b[] n;
    public b[] o;
    public final W8 b = null;
    public a[] f = new a[256];
    public int g = 1;
    public final C0321h5 h = new C0321h5();

    /* JADX INFO: compiled from: SymbolTable.java */
    public static final class b {
        public final int a;
        public final C0621pj b;
        public b c;

        public b(int i, C0621pj c0621pj) {
            this.a = i;
            this.b = c0621pj;
        }
    }

    public Tu(C0068a9 c0068a9) {
        this.a = c0068a9;
    }

    public final a a(Dg dg, Object... objArr) {
        C0321h5 c0321h5 = this.j;
        if (c0321h5 == null) {
            c0321h5 = new C0321h5();
            this.j = c0321h5;
        }
        int length = objArr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = b(objArr[i]).a;
        }
        int i2 = c0321h5.a;
        c0321h5.k(g(dg.a, dg.b, dg.c, dg.d, dg.e).a);
        c0321h5.k(length);
        for (int i3 = 0; i3 < length; i3++) {
            c0321h5.k(iArr[i3]);
        }
        int i4 = c0321h5.a - i2;
        int iHashCode = dg.hashCode();
        for (Object obj : objArr) {
            iHashCode ^= obj.hashCode();
        }
        int i5 = iHashCode & ReverbSourceControl.DISCONNECT;
        byte[] bArr = (byte[]) this.j.b;
        for (a aVarN = n(i5); aVarN != null; aVarN = aVarN.i) {
            if (aVarN.b == 64 && aVarN.h == i5) {
                int i6 = (int) aVarN.f;
                int i7 = 0;
                while (true) {
                    if (i7 >= i4) {
                        this.j.a = i2;
                        return aVarN;
                    }
                    if (bArr[i2 + i7] != bArr[i6 + i7]) {
                        break;
                    }
                    i7++;
                }
            }
        }
        int i8 = this.i;
        this.i = i8 + 1;
        a aVar = new a(i8, 64, i5, i2);
        o(aVar);
        return aVar;
    }

    public final a b(Object obj) {
        if (obj instanceof Integer) {
            return d(3, ((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return d(3, ((Byte) obj).intValue());
        }
        if (obj instanceof Character) {
            return d(3, ((Character) obj).charValue());
        }
        if (obj instanceof Short) {
            return d(3, ((Short) obj).intValue());
        }
        if (obj instanceof Boolean) {
            return d(3, ((Boolean) obj).booleanValue() ? 1 : 0);
        }
        if (obj instanceof Float) {
            return d(4, Float.floatToRawIntBits(((Float) obj).floatValue()));
        }
        if (obj instanceof Long) {
            return e(5, ((Long) obj).longValue());
        }
        if (obj instanceof Double) {
            return e(6, Double.doubleToRawLongBits(((Double) obj).doubleValue()));
        }
        if (obj instanceof String) {
            return j(8, (String) obj);
        }
        if (obj instanceof Kw) {
            Kw kw = (Kw) obj;
            int i = kw.a;
            if (i == 12) {
                i = 10;
            }
            if (i == 10) {
                return j(7, kw.b.substring(kw.c, kw.d));
            }
            return i == 11 ? j(16, kw.c()) : j(7, kw.c());
        }
        if (obj instanceof Dg) {
            Dg dg = (Dg) obj;
            return g(dg.a, dg.b, dg.c, dg.d, dg.e);
        }
        if (!(obj instanceof C0432ka)) {
            throw new IllegalArgumentException("value ".concat(String.valueOf(obj)));
        }
        C0432ka c0432ka = (C0432ka) obj;
        return c(c0432ka.a, 17, a(c0432ka.c, c0432ka.d).a, c0432ka.b);
    }

    public final a c(String str, int i, int i2, String str2) {
        int iHashCode = (((i2 + 1) * str2.hashCode() * str.hashCode()) + i) & ReverbSourceControl.DISCONNECT;
        for (a aVarN = n(iHashCode); aVarN != null; aVarN = aVarN.i) {
            if (aVarN.b == i && aVarN.h == iHashCode && aVarN.f == i2 && aVarN.d.equals(str) && aVarN.e.equals(str2)) {
                return aVarN;
            }
        }
        this.h.g(i, i2, h(str, str2));
        int i3 = this.g;
        this.g = i3 + 1;
        a aVar = new a(i3, i, null, str, str2, i2, iHashCode);
        o(aVar);
        return aVar;
    }

    public final a d(int i, int i2) {
        int i3 = (i + i2) & ReverbSourceControl.DISCONNECT;
        for (a aVarN = n(i3); aVarN != null; aVarN = aVarN.i) {
            if (aVarN.b == i && aVarN.h == i3 && aVarN.f == i2) {
                return aVarN;
            }
        }
        C0321h5 c0321h5 = this.h;
        c0321h5.h(i);
        c0321h5.j(i2);
        int i4 = this.g;
        this.g = i4 + 1;
        a aVar = new a(i4, i, i3, i2);
        o(aVar);
        return aVar;
    }

    public final a e(int i, long j) {
        int i2 = (int) j;
        int i3 = (int) (j >>> 32);
        int i4 = (i + i2 + i3) & ReverbSourceControl.DISCONNECT;
        for (a aVarN = n(i4); aVarN != null; aVarN = aVarN.i) {
            if (aVarN.b == i && aVarN.h == i4 && aVarN.f == j) {
                return aVarN;
            }
        }
        int i5 = this.g;
        C0321h5 c0321h5 = this.h;
        c0321h5.h(i);
        int i6 = c0321h5.a;
        int i7 = i6 + 8;
        if (i7 > ((byte[]) c0321h5.b).length) {
            c0321h5.c(8);
        }
        byte[] bArr = (byte[]) c0321h5.b;
        bArr[i6] = (byte) (i3 >>> 24);
        bArr[i6 + 1] = (byte) (i3 >>> 16);
        bArr[i6 + 2] = (byte) (i3 >>> 8);
        bArr[i6 + 3] = (byte) i3;
        bArr[i6 + 4] = (byte) (i2 >>> 24);
        bArr[i6 + 5] = (byte) (i2 >>> 16);
        bArr[i6 + 6] = (byte) (i2 >>> 8);
        bArr[i6 + 7] = (byte) i2;
        c0321h5.a = i7;
        this.g += 2;
        a aVar = new a(i5, i, i4, j);
        o(aVar);
        return aVar;
    }

    public final a f(int i, String str, String str2, String str3) {
        int iHashCode = ((str3.hashCode() * str2.hashCode() * str.hashCode()) + i) & ReverbSourceControl.DISCONNECT;
        for (a aVarN = n(iHashCode); aVarN != null; aVarN = aVarN.i) {
            if (aVarN.b == i && aVarN.h == iHashCode && aVarN.c.equals(str) && aVarN.d.equals(str2) && aVarN.e.equals(str3)) {
                return aVarN;
            }
        }
        a aVarJ = j(7, str);
        this.h.g(i, aVarJ.a, h(str2, str3));
        int i2 = this.g;
        this.g = i2 + 1;
        a aVar = new a(i2, i, str, str2, str3, 0L, iHashCode);
        o(aVar);
        return aVar;
    }

    public final a g(int i, String str, String str2, String str3, boolean z) {
        int i2 = (i <= 4 || !z) ? i : i << 8;
        int iHashCode = Integer.MAX_VALUE & ((str3.hashCode() * str2.hashCode() * str.hashCode() * i2) + 15);
        for (a aVarN = n(iHashCode); aVarN != null; aVarN = aVarN.i) {
            if (aVarN.b == 15 && aVarN.h == iHashCode && aVarN.f == i2 && aVarN.c.equals(str) && aVarN.d.equals(str2) && aVarN.e.equals(str3)) {
                return aVarN;
            }
        }
        C0321h5 c0321h5 = this.h;
        if (i <= 4) {
            c0321h5.e(i, f(9, str, str2, str3).a);
        } else {
            c0321h5.e(i, f(z ? 11 : 10, str, str2, str3).a);
        }
        int i3 = this.g;
        this.g = i3 + 1;
        a aVar = new a(i3, 15, str, str2, str3, i2, iHashCode);
        o(aVar);
        return aVar;
    }

    public final int h(String str, String str2) {
        int iHashCode = ((str2.hashCode() * str.hashCode()) + 12) & ReverbSourceControl.DISCONNECT;
        for (a aVarN = n(iHashCode); aVarN != null; aVarN = aVarN.i) {
            if (aVarN.b == 12 && aVarN.h == iHashCode && aVarN.d.equals(str) && aVarN.e.equals(str2)) {
                return aVarN.a;
            }
        }
        this.h.g(12, i(str), i(str2));
        int i = this.g;
        this.g = i + 1;
        o(new a(str, i, iHashCode, str2));
        return i;
    }

    public final int i(String str) {
        int iHashCode = (str.hashCode() + 1) & ReverbSourceControl.DISCONNECT;
        for (a aVarN = n(iHashCode); aVarN != null; aVarN = aVarN.i) {
            if (aVarN.b == 1 && aVarN.h == iHashCode && aVarN.e.equals(str)) {
                return aVarN.a;
            }
        }
        C0321h5 c0321h5 = this.h;
        c0321h5.h(1);
        int length = str.length();
        if (length > 65535) {
            throw new IllegalArgumentException("UTF8 string too large");
        }
        int i = c0321h5.a;
        int i2 = i + 2;
        if (i2 + length > ((byte[]) c0321h5.b).length) {
            c0321h5.c(length + 2);
        }
        byte[] bArr = (byte[]) c0321h5.b;
        bArr[i] = (byte) (length >>> 8);
        bArr[i + 1] = (byte) length;
        int i3 = 0;
        while (i3 < length) {
            char cCharAt = str.charAt(i3);
            if (cCharAt < 1 || cCharAt > 127) {
                c0321h5.a = i2;
                c0321h5.b(str, i3, 65535);
                int i4 = this.g;
                this.g = i4 + 1;
                o(new a(i4, 1, iHashCode, str));
                return i4;
            }
            bArr[i2] = (byte) cCharAt;
            i3++;
            i2++;
        }
        c0321h5.a = i2;
        int i5 = this.g;
        this.g = i5 + 1;
        o(new a(i5, 1, iHashCode, str));
        return i5;
    }

    public final a j(int i, String str) {
        int iHashCode = (str.hashCode() + i) & ReverbSourceControl.DISCONNECT;
        for (a aVarN = n(iHashCode); aVarN != null; aVarN = aVarN.i) {
            if (aVarN.b == i && aVarN.h == iHashCode && aVarN.e.equals(str)) {
                return aVarN;
            }
        }
        this.h.f(i, i(str));
        int i2 = this.g;
        this.g = i2 + 1;
        a aVar = new a(i2, i, iHashCode, str);
        o(aVar);
        return aVar;
    }

    public final int k(String str) {
        int iHashCode = (str.hashCode() + 128) & ReverbSourceControl.DISCONNECT;
        for (a aVarN = n(iHashCode); aVarN != null; aVarN = aVarN.i) {
            if (aVarN.b == 128 && aVarN.h == iHashCode && aVarN.e.equals(str)) {
                return aVarN.a;
            }
        }
        return l(new a(this.k, 128, iHashCode, str));
    }

    public final int l(a aVar) {
        if (this.l == null) {
            this.l = new a[16];
        }
        int i = this.k;
        a[] aVarArr = this.l;
        if (i == aVarArr.length) {
            a[] aVarArr2 = new a[aVarArr.length * 2];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, aVarArr.length);
            this.l = aVarArr2;
        }
        a[] aVarArr3 = this.l;
        int i2 = this.k;
        this.k = i2 + 1;
        aVarArr3[i2] = aVar;
        o(aVar);
        return aVar.a;
    }

    public final int m(int i, String str) {
        int iHashCode = (str.hashCode() + 129 + i) & ReverbSourceControl.DISCONNECT;
        for (a aVarN = n(iHashCode); aVarN != null; aVarN = aVarN.i) {
            if (aVarN.b == 129 && aVarN.h == iHashCode && aVarN.f == i && aVarN.e.equals(str)) {
                return aVarN.a;
            }
        }
        return l(new a(this.k, 129, str, i, iHashCode));
    }

    public final a n(int i) {
        a[] aVarArr = this.f;
        return aVarArr[i % aVarArr.length];
    }

    public final void o(a aVar) {
        int i = this.e;
        a[] aVarArr = this.f;
        if (i > (aVarArr.length * 3) / 4) {
            int length = aVarArr.length;
            int i2 = (length * 2) + 1;
            a[] aVarArr2 = new a[i2];
            for (int i3 = length - 1; i3 >= 0; i3--) {
                a aVar2 = this.f[i3];
                while (aVar2 != null) {
                    int i4 = aVar2.h % i2;
                    a aVar3 = aVar2.i;
                    aVar2.i = aVarArr2[i4];
                    aVarArr2[i4] = aVar2;
                    aVar2 = aVar3;
                }
            }
            this.f = aVarArr2;
        }
        this.e++;
        a[] aVarArr3 = this.f;
        int length2 = aVar.h % aVarArr3.length;
        aVar.i = aVarArr3[length2];
        aVarArr3[length2] = aVar;
    }

    /* JADX INFO: compiled from: SymbolTable.java */
    public static final class a extends Su {
        public final int h;
        public a i;

        public a(int i, int i2, String str, String str2, String str3, long j, int i3) {
            super(i, i2, str, str2, str3, j);
            this.h = i3;
        }

        public a(int i, int i2, int i3, String str) {
            super(i, i2, null, null, str, 0L);
            this.h = i3;
        }

        public a(int i, int i2, String str, long j, int i3) {
            super(i, i2, null, null, str, j);
            this.h = i3;
        }

        public a(String str, int i, int i2, String str2) {
            super(i, 12, null, str, str2, 0L);
            this.h = i2;
        }

        public a(int i, int i2, int i3, long j) {
            super(i, i2, null, null, null, j);
            this.h = i3;
        }
    }
}
