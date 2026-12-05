package defpackage;

/* JADX INFO: compiled from: PngChunkHIST.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Lo extends Qo {
    public int[] d;

    public Lo(Dh dh) {
        super("hIST", dh);
        this.d = new int[0];
    }

    @Override // defpackage.Go
    public final void b(J8 j8) {
        if (!this.b.g) {
            throw new Zo("only indexed images accept a HIST chunk");
        }
        this.d = new int[j8.d.length / 2];
        int i = 0;
        while (true) {
            int[] iArr = this.d;
            if (i >= iArr.length) {
                return;
            }
            iArr[i] = Vo.c(i * 2, j8.d);
            i++;
        }
    }
}
