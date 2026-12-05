package defpackage;

/* JADX INFO: compiled from: Deinterlacer.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Mb {
    public final Dh a;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int b = 0;
    public int i = -1;
    public int j = -1;

    public Mb(Dh dh) {
        this.a = dh;
        b(1);
        c(0);
    }

    public final boolean a() {
        int i;
        int i2 = this.c;
        if (i2 == 0 || (i = this.i) >= i2 - 1) {
            int i3 = this.b;
            if (i3 == 7) {
                return false;
            }
            b(i3 + 1);
            if (this.c == 0) {
                return a();
            }
            c(0);
        } else {
            c(i + 1);
        }
        return true;
    }

    public final void b(int i) {
        byte[] bArr;
        if (this.b == i) {
            return;
        }
        this.b = i;
        switch (i) {
            case 1:
                bArr = new byte[]{8, 8, 0, 0};
                break;
            case 2:
                bArr = new byte[]{8, 8, 4, 0};
                break;
            case 3:
                bArr = new byte[]{4, 8, 0, 4};
                break;
            case 4:
                bArr = new byte[]{4, 4, 2, 0};
                break;
            case 5:
                bArr = new byte[]{2, 4, 0, 2};
                break;
            case 6:
                bArr = new byte[]{2, 2, 1, 0};
                break;
            case 7:
                bArr = new byte[]{1, 2, 0, 1};
                break;
            default:
                throw new I9(Yt.c(i, "bad interlace pass"));
        }
        byte b = bArr[0];
        this.f = b;
        byte b2 = bArr[1];
        this.e = b2;
        byte b3 = bArr[2];
        this.h = b3;
        byte b4 = bArr[3];
        this.g = b4;
        Dh dh = this.a;
        int i2 = dh.b;
        this.c = i2 > b4 ? (((i2 + b2) - 1) - b4) / b2 : 0;
        int i3 = dh.a;
        int i4 = i3 > b3 ? (((i3 + b) - 1) - b3) / b : 0;
        this.d = i4;
        if (i4 == 0) {
            this.c = 0;
        }
        int i5 = dh.d;
    }

    public final void c(int i) {
        this.i = i;
        int i2 = (i * this.e) + this.g;
        this.j = i2;
        if (i2 < 0 || i2 >= this.a.b) {
            throw new I9("bad row - this should not happen");
        }
    }
}
