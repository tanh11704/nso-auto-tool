package defpackage;

/* JADX INFO: compiled from: PngChunkTRNS.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class So extends Qo {
    public int d;
    public int e;
    public int f;
    public int g;
    public int[] h;

    public So(Dh dh) {
        super("tRNS", dh);
        this.h = new int[0];
    }

    @Override // defpackage.Go
    public final void b(J8 j8) {
        Dh dh = this.b;
        if (dh.f) {
            this.d = Vo.c(0, j8.d);
            return;
        }
        if (!dh.g) {
            this.e = Vo.c(0, j8.d);
            this.f = Vo.c(2, j8.d);
            this.g = Vo.c(4, j8.d);
        } else {
            int length = j8.d.length;
            this.h = new int[length];
            for (int i = 0; i < length; i++) {
                this.h[i] = j8.d[i] & 255;
            }
        }
    }

    public final int c() {
        Dh dh = this.b;
        if (dh.f || dh.g) {
            throw new Zo("only rgb or rgba images support this");
        }
        return (this.e << 16) | (this.f << 8) | this.g;
    }
}
