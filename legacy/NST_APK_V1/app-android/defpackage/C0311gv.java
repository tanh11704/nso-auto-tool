package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: gv, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Table.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0311gv {
    public int a;
    public ByteBuffer b;
    public int c;
    public int d;

    public C0311gv() {
        if (C0509mf.c == null) {
            C0509mf.c = new C0509mf();
        }
    }

    public final int a(int i) {
        if (i < this.d) {
            return this.b.getShort(this.c + i);
        }
        return 0;
    }
}
