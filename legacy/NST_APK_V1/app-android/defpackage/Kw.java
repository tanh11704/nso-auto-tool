package defpackage;

/* JADX INFO: compiled from: Type.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Kw {
    public static final Kw e = new Kw(0, 0, 1, "VZCBSIFJD");
    public static final Kw f = new Kw(1, 1, 2, "VZCBSIFJD");
    public static final Kw g = new Kw(2, 2, 3, "VZCBSIFJD");
    public static final Kw h = new Kw(3, 3, 4, "VZCBSIFJD");
    public static final Kw i = new Kw(4, 4, 5, "VZCBSIFJD");
    public static final Kw j = new Kw(5, 5, 6, "VZCBSIFJD");
    public static final Kw k = new Kw(6, 6, 7, "VZCBSIFJD");
    public static final Kw l = new Kw(7, 7, 8, "VZCBSIFJD");
    public static final Kw m = new Kw(8, 8, 9, "VZCBSIFJD");
    public final int a;
    public final String b;
    public final int c;
    public final int d;

    public Kw(int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = str;
        this.c = i3;
        this.d = i4;
    }

    public static int a(String str) {
        int i2 = 0;
        int iMax = 1;
        while (str.charAt(iMax) != ')') {
            while (str.charAt(iMax) == '[') {
                iMax++;
            }
            int i3 = iMax + 1;
            iMax = str.charAt(iMax) == 'L' ? Math.max(i3, str.indexOf(59, i3) + 1) : i3;
            i2++;
        }
        return i2;
    }

    public static int b(String str) {
        char cCharAt = str.charAt(1);
        int i2 = 1;
        int i3 = 1;
        while (cCharAt != ')') {
            if (cCharAt == 'J' || cCharAt == 'D') {
                i2++;
                i3 += 2;
            } else {
                while (str.charAt(i2) == '[') {
                    i2++;
                }
                int iMax = i2 + 1;
                if (str.charAt(i2) == 'L') {
                    iMax = Math.max(iMax, str.indexOf(59, iMax) + 1);
                }
                i3++;
                i2 = iMax;
            }
            cCharAt = str.charAt(i2);
        }
        char cCharAt2 = str.charAt(i2 + 1);
        if (cCharAt2 == 'V') {
            return i3 << 2;
        }
        return (i3 << 2) | ((cCharAt2 == 'J' || cCharAt2 == 'D') ? 2 : 1);
    }

    public static Kw d(String str, int i2, int i3) {
        char cCharAt = str.charAt(i2);
        if (cCharAt == '(') {
            return new Kw(11, i2, i3, str);
        }
        if (cCharAt == 'F') {
            return k;
        }
        if (cCharAt == 'L') {
            return new Kw(10, i2 + 1, i3 - 1, str);
        }
        if (cCharAt == 'S') {
            return i;
        }
        if (cCharAt == 'V') {
            return e;
        }
        if (cCharAt == 'I') {
            return j;
        }
        if (cCharAt == 'J') {
            return l;
        }
        if (cCharAt == 'Z') {
            return f;
        }
        if (cCharAt == '[') {
            return new Kw(9, i2, i3, str);
        }
        switch (cCharAt) {
            case 'B':
                return h;
            case 'C':
                return g;
            case 'D':
                return m;
            default:
                throw new IllegalArgumentException("Invalid descriptor: ".concat(str));
        }
    }

    public final String c() {
        int i2 = this.d;
        int i3 = this.c;
        String str = this.b;
        int i4 = this.a;
        if (i4 == 10) {
            return str.substring(i3 - 1, i2 + 1);
        }
        return i4 == 12 ? V0.r("L", str.substring(i3, i2), ";") : str.substring(i3, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Kw)) {
            return false;
        }
        Kw kw = (Kw) obj;
        int i2 = this.a;
        if (i2 == 12) {
            i2 = 10;
        }
        int i3 = kw.a;
        if (i2 != (i3 != 12 ? i3 : 10)) {
            return false;
        }
        int i4 = this.d;
        int i5 = this.c;
        int i6 = i4 - i5;
        int i7 = kw.d;
        int i8 = kw.c;
        if (i6 != i7 - i8) {
            return false;
        }
        while (i5 < i4) {
            if (this.b.charAt(i5) != kw.b.charAt(i8)) {
                return false;
            }
            i5++;
            i8++;
        }
        return true;
    }

    public final int hashCode() {
        int i2 = this.a;
        int iCharAt = (i2 == 12 ? 10 : i2) * 13;
        if (i2 >= 9) {
            for (int i3 = this.c; i3 < this.d; i3++) {
                iCharAt = (this.b.charAt(i3) + iCharAt) * 17;
            }
        }
        return iCharAt;
    }

    public final String toString() {
        return c();
    }
}
