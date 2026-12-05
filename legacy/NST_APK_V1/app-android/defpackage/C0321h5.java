package defpackage;

/* JADX INFO: renamed from: h5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ByteVector.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0321h5 {
    public int a;
    public Object b;

    public C0321h5() {
        this.b = new byte[64];
    }

    public Object a() {
        int i = this.a;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object[] objArr = (Object[]) this.b;
        Object obj = objArr[i2];
        objArr[i2] = null;
        this.a = i - 1;
        return obj;
    }

    public void b(String str, int i, int i2) {
        int length = str.length();
        int i3 = i;
        int i4 = i3;
        while (i3 < length) {
            char cCharAt = str.charAt(i3);
            if (cCharAt < 1 || cCharAt > 127) {
                i4 = cCharAt <= 2047 ? i4 + 2 : i4 + 3;
            } else {
                i4++;
            }
            i3++;
        }
        if (i4 > i2) {
            throw new IllegalArgumentException("UTF8 string too large");
        }
        int i5 = this.a;
        int i6 = i5 - i;
        int i7 = i6 - 2;
        if (i7 >= 0) {
            byte[] bArr = (byte[]) this.b;
            bArr[i7] = (byte) (i4 >>> 8);
            bArr[i6 - 1] = (byte) i4;
        }
        if ((i5 + i4) - i > ((byte[]) this.b).length) {
            c(i4 - i);
        }
        int i8 = this.a;
        while (i < length) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 >= 1 && cCharAt2 <= 127) {
                ((byte[]) this.b)[i8] = (byte) cCharAt2;
                i8++;
            } else if (cCharAt2 <= 2047) {
                byte[] bArr2 = (byte[]) this.b;
                int i9 = i8 + 1;
                bArr2[i8] = (byte) (((cCharAt2 >> 6) & 31) | 192);
                i8 += 2;
                bArr2[i9] = (byte) ((cCharAt2 & '?') | 128);
            } else {
                byte[] bArr3 = (byte[]) this.b;
                bArr3[i8] = (byte) (((cCharAt2 >> '\f') & 15) | 224);
                int i10 = i8 + 2;
                bArr3[i8 + 1] = (byte) (((cCharAt2 >> 6) & 63) | 128);
                i8 += 3;
                bArr3[i10] = (byte) ((cCharAt2 & '?') | 128);
            }
            i++;
        }
        this.a = i8;
    }

    public void c(int i) {
        int i2 = this.a;
        byte[] bArr = (byte[]) this.b;
        if (i2 > bArr.length) {
            throw new AssertionError("Internal error");
        }
        int length = bArr.length * 2;
        int i3 = i + i2;
        if (length <= i3) {
            length = i3;
        }
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, i2);
        this.b = bArr2;
    }

    public void d(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 + 2;
        if (i4 > ((byte[]) this.b).length) {
            c(2);
        }
        byte[] bArr = (byte[]) this.b;
        bArr[i3] = (byte) i;
        bArr[i3 + 1] = (byte) i2;
        this.a = i4;
    }

    public void e(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 + 4;
        if (i4 > ((byte[]) this.b).length) {
            c(4);
        }
        byte[] bArr = (byte[]) this.b;
        bArr[i3] = (byte) 15;
        bArr[i3 + 1] = (byte) i;
        bArr[i3 + 2] = (byte) (i2 >>> 8);
        bArr[i3 + 3] = (byte) i2;
        this.a = i4;
    }

    public void f(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 + 3;
        if (i4 > ((byte[]) this.b).length) {
            c(3);
        }
        byte[] bArr = (byte[]) this.b;
        bArr[i3] = (byte) i;
        bArr[i3 + 1] = (byte) (i2 >>> 8);
        bArr[i3 + 2] = (byte) i2;
        this.a = i4;
    }

    public void g(int i, int i2, int i3) {
        int i4 = this.a;
        int i5 = i4 + 5;
        if (i5 > ((byte[]) this.b).length) {
            c(5);
        }
        byte[] bArr = (byte[]) this.b;
        bArr[i4] = (byte) i;
        bArr[i4 + 1] = (byte) (i2 >>> 8);
        bArr[i4 + 2] = (byte) i2;
        bArr[i4 + 3] = (byte) (i3 >>> 8);
        bArr[i4 + 4] = (byte) i3;
        this.a = i5;
    }

    public void h(int i) {
        int i2 = this.a;
        int i3 = i2 + 1;
        if (i3 > ((byte[]) this.b).length) {
            c(1);
        }
        ((byte[]) this.b)[i2] = (byte) i;
        this.a = i3;
    }

    public void i(int i, int i2, byte[] bArr) {
        if (this.a + i2 > ((byte[]) this.b).length) {
            c(i2);
        }
        if (bArr != null) {
            System.arraycopy(bArr, i, (byte[]) this.b, this.a, i2);
        }
        this.a += i2;
    }

    public void j(int i) {
        int i2 = this.a;
        int i3 = i2 + 4;
        if (i3 > ((byte[]) this.b).length) {
            c(4);
        }
        byte[] bArr = (byte[]) this.b;
        bArr[i2] = (byte) (i >>> 24);
        bArr[i2 + 1] = (byte) (i >>> 16);
        bArr[i2 + 2] = (byte) (i >>> 8);
        bArr[i2 + 3] = (byte) i;
        this.a = i3;
    }

    public void k(int i) {
        int i2 = this.a;
        int i3 = i2 + 2;
        if (i3 > ((byte[]) this.b).length) {
            c(2);
        }
        byte[] bArr = (byte[]) this.b;
        bArr[i2] = (byte) (i >>> 8);
        bArr[i2 + 1] = (byte) i;
        this.a = i3;
    }

    public boolean l(Object obj) {
        int i = 0;
        while (true) {
            int i2 = this.a;
            Object[] objArr = (Object[]) this.b;
            if (i >= i2) {
                if (i2 >= objArr.length) {
                    return false;
                }
                objArr[i2] = obj;
                this.a = i2 + 1;
                return true;
            }
            if (objArr[i] == obj) {
                throw new IllegalStateException("Already in the pool!");
            }
            i++;
        }
    }

    public C0321h5(int i, int i2) {
        switch (i2) {
            case 1:
                if (i > 0) {
                    this.b = new Object[i];
                    return;
                }
                throw new IllegalArgumentException("The max pool size must be > 0");
            case 2:
                this.b = null;
                this.a = i;
                return;
            default:
                this.b = new byte[i];
                return;
        }
    }

    public C0321h5(byte[] bArr) {
        this.b = bArr;
        this.a = bArr.length;
    }
}
