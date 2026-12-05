package defpackage;

import androidx.camera.core.c;

/* JADX INFO: renamed from: d4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_ProcessingNode_InputPacket.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0177d4 extends Gp.b {
    public final Hp a;
    public final c b;

    public C0177d4(Hp hp, c cVar) {
        if (hp == null) {
            throw new NullPointerException("Null processingRequest");
        }
        this.a = hp;
        if (cVar == null) {
            throw new NullPointerException("Null imageProxy");
        }
        this.b = cVar;
    }

    @Override // Gp.b
    public final c a() {
        return this.b;
    }

    @Override // Gp.b
    public final Hp b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Gp.b)) {
            return false;
        }
        Gp.b bVar = (Gp.b) obj;
        return this.a.equals(bVar.b()) && this.b.equals(bVar.a());
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        return "InputPacket{processingRequest=" + this.a + ", imageProxy=" + this.b + "}";
    }
}
