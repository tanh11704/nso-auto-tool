package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: ZipStandardCipherInputStream.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class sz extends O8<C0646q8> {
    public sz(nz nzVar, C0193dk c0193dk, char[] cArr, int i) {
        super(nzVar, c0193dk, cArr, i);
    }

    @Override // defpackage.O8
    public final InterfaceC0649qb o(C0193dk c0193dk, char[] cArr) throws IOException {
        long j = c0193dk.f;
        long j2 = c0193dk.e;
        byte[] bArr = new byte[12];
        q(bArr);
        return new C0646q8(cArr, j, j2, bArr);
    }
}
