package defpackage;

import java.io.ByteArrayInputStream;

/* JADX INFO: compiled from: PngChunkACTL.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ho extends Qo {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ho(Dh dh, int i) {
        super("acTL", dh);
        this.d = i;
        switch (i) {
            case 1:
                super("cHRM", dh);
                break;
            case 2:
                super("IHDR", dh);
                break;
            case 3:
                super("oFFs", dh);
                break;
            case 4:
                super("sBIT", dh);
                break;
            case 5:
                super("sRGB", dh);
                break;
            default:
                break;
        }
    }

    @Override // defpackage.Go
    public final void b(J8 j8) {
        switch (this.d) {
            case 0:
                Vo.e(0, j8.d);
                Vo.e(4, j8.d);
                return;
            case 1:
                if (j8.a != 32) {
                    throw new Zo("bad chunk " + j8);
                }
                Vo.e(0, j8.d);
                Vo.e(4, j8.d);
                Vo.e(8, j8.d);
                Vo.e(12, j8.d);
                Vo.e(16, j8.d);
                Vo.e(20, j8.d);
                Vo.e(24, j8.d);
                Vo.e(28, j8.d);
                return;
            case 2:
                if (j8.a != 13) {
                    throw new Zo("Bad IDHR len " + j8.a);
                }
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(j8.d);
                Vo.d(byteArrayInputStream);
                Vo.d(byteArrayInputStream);
                Vo.a(byteArrayInputStream);
                Vo.a(byteArrayInputStream);
                Vo.a(byteArrayInputStream);
                Vo.a(byteArrayInputStream);
                Vo.a(byteArrayInputStream);
                return;
            case 3:
                if (j8.a != 9) {
                    throw new Zo("bad chunk length " + j8);
                }
                Vo.e(0, j8.d);
                Vo.e(4, j8.d);
                Vo.b(8, j8.d);
                return;
            case 4:
                int i = j8.a;
                Dh dh = this.b;
                boolean z = dh.f;
                int i2 = z ? 1 : 3;
                if (dh.e) {
                    i2++;
                }
                if (i != i2) {
                    throw new Zo("bad chunk length " + j8);
                }
                if (z) {
                    Vo.b(0, j8.d);
                    if (dh.e) {
                        Vo.b(1, j8.d);
                        return;
                    }
                    return;
                }
                Vo.b(0, j8.d);
                Vo.b(1, j8.d);
                Vo.b(2, j8.d);
                if (dh.e) {
                    Vo.b(3, j8.d);
                    return;
                }
                return;
            default:
                if (j8.a == 1) {
                    Vo.b(0, j8.d);
                    return;
                } else {
                    throw new Zo("bad chunk length " + j8);
                }
        }
    }
}
