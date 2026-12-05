package defpackage;

/* JADX INFO: compiled from: PngChunkTEXT.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ro extends To {
    public Ro(Dh dh) {
        super("tEXt", dh);
    }

    @Override // defpackage.Go
    public final void b(J8 j8) {
        byte[] bArr;
        int i = 0;
        while (true) {
            bArr = j8.d;
            if (i >= bArr.length || bArr[i] == 0) {
                break;
            } else {
                i++;
            }
        }
        I8.b(0, i, bArr);
        int i2 = i + 1;
        byte[] bArr2 = j8.d;
        if (i2 < bArr2.length) {
            I8.b(i2, bArr2.length - i2, bArr2);
        }
    }
}
