package defpackage;

/* JADX INFO: compiled from: PngChunkZTXT.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Uo extends To {
    public Uo(Dh dh) {
        super("zTXt", dh);
    }

    @Override // defpackage.Go
    public final void b(J8 j8) {
        byte[] bArr;
        int i = 0;
        while (true) {
            bArr = j8.d;
            if (i >= bArr.length) {
                i = -1;
                break;
            } else if (bArr[i] == 0) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0 || i > bArr.length - 2) {
            throw new Zo("bad zTXt chunk: no separator found");
        }
        I8.b(0, i, bArr);
        byte[] bArr2 = j8.d;
        if (bArr2[i + 1] != 0) {
            throw new Zo("bad zTXt chunk: unknown compression method");
        }
        new String(I8.a(i + 2, (bArr2.length - i) - 2, bArr2), Vo.a);
    }
}
