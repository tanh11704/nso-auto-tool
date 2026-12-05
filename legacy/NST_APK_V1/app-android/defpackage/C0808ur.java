package defpackage;

import com.mascotcapsule.micro3d.v3.Graphics3D;

/* JADX INFO: renamed from: ur, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RtlSpacingHelper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0808ur {
    public int a = 0;
    public int b = 0;
    public int c = Graphics3D.COMMAND_END;
    public int d = Graphics3D.COMMAND_END;
    public int e = 0;
    public int f = 0;
    public boolean g = false;
    public boolean h = false;

    public final void a(int i, int i2) {
        this.c = i;
        this.d = i2;
        this.h = true;
        if (this.g) {
            if (i2 != Integer.MIN_VALUE) {
                this.a = i2;
            }
            if (i != Integer.MIN_VALUE) {
                this.b = i;
                return;
            }
            return;
        }
        if (i != Integer.MIN_VALUE) {
            this.a = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.b = i2;
        }
    }
}
