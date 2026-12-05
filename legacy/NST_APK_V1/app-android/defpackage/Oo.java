package defpackage;

/* JADX INFO: compiled from: PngChunkPLTE.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Oo extends Qo {
    public int d;
    public int[] e;

    public Oo(Dh dh) {
        super("PLTE", dh);
        this.d = 0;
    }

    @Override // defpackage.Go
    public final void b(J8 j8) {
        int i = j8.a / 3;
        this.d = i;
        if (i < 1 || i > 256) {
            throw new Zo("invalid pallette - nentries=" + this.d);
        }
        int[] iArr = this.e;
        if (iArr == null || iArr.length != i) {
            this.e = new int[i];
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.d; i3++) {
            byte[] bArr = j8.d;
            int i4 = bArr[i2] & 255;
            int i5 = i2 + 2;
            int i6 = bArr[i2 + 1] & 255;
            i2 += 3;
            this.e[i3] = (bArr[i5] & 255) | (i6 << 8) | (i4 << 16);
        }
    }
}
