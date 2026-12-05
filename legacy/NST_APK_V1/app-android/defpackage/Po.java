package defpackage;

/* JADX INFO: compiled from: PngChunkSPLT.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Po extends No {
    public int d;
    public int[] e;

    public Po(Dh dh) {
        super("sPLT", dh);
    }

    @Override // defpackage.Go
    public final void b(J8 j8) {
        byte[] bArr;
        int iC;
        int iC2;
        int iC3;
        int iC4;
        int i;
        int i2 = 0;
        while (true) {
            bArr = j8.d;
            if (i2 >= bArr.length) {
                i2 = -1;
                break;
            } else if (bArr[i2] == 0) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 <= 0 || i2 > bArr.length - 2) {
            throw new Zo("bad sPLT chunk: no separator found");
        }
        I8.b(0, i2, bArr);
        int iB = Vo.b(i2 + 1, j8.d);
        this.d = iB;
        int i3 = i2 + 2;
        int length = (j8.d.length - i3) / (iB == 8 ? 6 : 10);
        this.e = new int[length * 5];
        int i4 = i3;
        int i5 = 0;
        for (int i6 = 0; i6 < length; i6++) {
            if (this.d == 8) {
                iC = Vo.b(i4, j8.d);
                iC2 = Vo.b(i4 + 1, j8.d);
                iC3 = Vo.b(i4 + 2, j8.d);
                i = i4 + 4;
                iC4 = Vo.b(i4 + 3, j8.d);
            } else {
                iC = Vo.c(i4, j8.d);
                iC2 = Vo.c(i4 + 2, j8.d);
                iC3 = Vo.c(i4 + 4, j8.d);
                iC4 = Vo.c(i4 + 6, j8.d);
                i = i4 + 8;
            }
            int iC5 = Vo.c(i, j8.d);
            i4 = i + 2;
            int[] iArr = this.e;
            iArr[i5] = iC;
            iArr[i5 + 1] = iC2;
            iArr[i5 + 2] = iC3;
            int i7 = i5 + 4;
            iArr[i5 + 3] = iC4;
            i5 += 5;
            iArr[i7] = iC5;
        }
    }
}
