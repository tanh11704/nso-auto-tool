package defpackage;

/* JADX INFO: compiled from: ChunkSeqReader.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class M8 extends K8 {
    public final /* synthetic */ L8 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M8(L8 l8, int i, String str, long j, int i2) {
        super(i, str, j, i2);
        this.h = l8;
    }

    @Override // defpackage.K8
    public final void b() {
        this.h.t(this);
    }

    @Override // defpackage.K8
    public final void c(int i, int i2, int i3, byte[] bArr) {
        throw new I9("should never happen");
    }
}
