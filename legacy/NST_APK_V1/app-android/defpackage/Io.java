package defpackage;

/* JADX INFO: compiled from: PngChunkBKGD.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Io extends Qo {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Io(Dh dh, int i) {
        super("bKGD", dh);
        this.d = i;
        switch (i) {
            case 1:
                super("gAMA", dh);
                break;
            case 2:
                super("iCCP", dh);
                break;
            case 3:
                super("IEND", dh);
                break;
            case 4:
                super("pHYs", dh);
                break;
            case 5:
                super("sTER", dh);
                break;
            case 6:
                super("tIME", dh);
                break;
            default:
                break;
        }
    }

    @Override // defpackage.Go
    public final void b(J8 j8) {
        switch (this.d) {
            case 0:
                Dh dh = this.b;
                if (dh.f) {
                    Vo.c(0, j8.d);
                    return;
                } else {
                    if (dh.g) {
                        byte b = j8.d[0];
                        return;
                    }
                    Vo.c(0, j8.d);
                    Vo.c(2, j8.d);
                    Vo.c(4, j8.d);
                    return;
                }
            case 1:
                if (j8.a == 4) {
                    Vo.e(0, j8.d);
                    return;
                } else {
                    throw new Zo("bad chunk " + j8);
                }
            case 2:
                byte[] bArr = j8.d;
                byte[] bArr2 = I8.a;
                int i = 0;
                while (true) {
                    if (i >= bArr.length) {
                        i = -1;
                    } else if (bArr[i] != 0) {
                        i++;
                    }
                }
                I8.b(0, i, j8.d);
                byte[] bArr3 = j8.d;
                if ((bArr3[1 + i] & 255) != 0) {
                    throw new Zo("bad compression for ChunkTypeICCP");
                }
                int i2 = i + 2;
                int length = bArr3.length - i2;
                System.arraycopy(bArr3, i2, new byte[length], 0, length);
                return;
            case 3:
                return;
            case 4:
                if (j8.a != 9) {
                    throw new Zo("bad chunk length " + j8);
                }
                Vo.e(0, j8.d);
                Vo.e(4, j8.d);
                Vo.b(8, j8.d);
                return;
            case 5:
                if (j8.a == 1) {
                    byte b2 = j8.d[0];
                    return;
                } else {
                    throw new Zo("bad chunk length " + j8);
                }
            default:
                if (j8.a != 7) {
                    throw new Zo("bad chunk " + j8);
                }
                Vo.c(0, j8.d);
                Vo.b(2, j8.d);
                Vo.b(3, j8.d);
                Vo.b(4, j8.d);
                Vo.b(5, j8.d);
                Vo.b(6, j8.d);
                return;
        }
    }

    private final void c(J8 j8) {
    }
}
