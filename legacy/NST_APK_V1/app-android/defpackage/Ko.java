package defpackage;

/* JADX INFO: compiled from: PngChunkFDAT.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ko extends No {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ko(String str, Dh dh) {
        super(str, dh);
        this.d = 2;
    }

    @Override // defpackage.Go
    public final void b(J8 j8) {
        switch (this.d) {
            case 0:
                Vo.e(0, j8.d);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ko(Dh dh, int i) {
        super("fdAT", dh);
        this.d = i;
        switch (i) {
            case 1:
                super("IDAT", dh);
                break;
            default:
                break;
        }
    }

    private final void c(J8 j8) {
    }

    private final void d(J8 j8) {
    }
}
