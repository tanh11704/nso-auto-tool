package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: te, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FileHeader.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0759te extends AbstractC0601p {
    public int s;
    public byte[] t;
    public long u;

    @Override // defpackage.AbstractC0601p
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0759te.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        C0759te c0759te = (C0759te) obj;
        lz lzVar = this.n;
        long j = lzVar != null ? lzVar.e : this.u;
        lz lzVar2 = c0759te.n;
        return j == (lzVar2 != null ? lzVar2.e : c0759te.u);
    }

    public final int hashCode() {
        String str = this.j;
        lz lzVar = this.n;
        return Arrays.hashCode(new Object[]{str, Long.valueOf(lzVar != null ? lzVar.e : this.u)});
    }

    public final String toString() {
        return this.j;
    }
}
