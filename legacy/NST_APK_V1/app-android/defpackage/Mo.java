package defpackage;

/* JADX INFO: compiled from: PngChunkITXT.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Mo extends To {
    public boolean d;

    public Mo(Dh dh) {
        super("iTXt", dh);
        this.d = false;
    }

    @Override // defpackage.Go
    public final void b(J8 j8) {
        byte[] bArr;
        int[] iArr = new int[3];
        int i = 0;
        int i2 = 0;
        while (true) {
            bArr = j8.d;
            if (i >= bArr.length) {
                break;
            }
            if (bArr[i] == 0) {
                iArr[i2] = i;
                i2++;
                if (i2 == 1) {
                    i += 2;
                }
                if (i2 == 3) {
                    break;
                }
            }
            i++;
        }
        if (i2 != 3) {
            throw new Zo("Bad formed PngChunkITXT chunk");
        }
        I8.b(0, iArr[0], bArr);
        int i3 = iArr[0];
        byte[] bArr2 = j8.d;
        boolean z = bArr2[i3 + 1] != 0;
        this.d = z;
        int i4 = i3 + 2;
        if (z && bArr2[i4] != 0) {
            throw new Zo("Bad formed PngChunkITXT chunk - bad compression method ");
        }
        I8.b(i4, iArr[1] - i4, bArr2);
        byte[] bArr3 = j8.d;
        int i5 = iArr[1];
        new String(bArr3, i5 + 1, (iArr[2] - i5) - 1, Vo.b);
        int i6 = iArr[2] + 1;
        if (this.d) {
            byte[] bArr4 = j8.d;
            new String(I8.a(i6, bArr4.length - i6, bArr4), Vo.b);
        } else {
            byte[] bArr5 = j8.d;
            new String(bArr5, i6, bArr5.length - i6, Vo.b);
        }
    }
}
