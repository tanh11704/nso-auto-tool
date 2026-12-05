package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: ImageLineSetDefault.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ih {
    public final int b;
    public final /* synthetic */ Dh g;
    public final /* synthetic */ V1 h;
    public int f = -1;
    public final boolean a = false;
    public final int c = 0;
    public final int d = 1;
    public final ArrayList e = new ArrayList();

    public Ih(V1 v1, int i, Dh dh) {
        this.h = v1;
        this.g = dh;
        this.b = i;
        for (int i2 = 0; i2 < this.b; i2++) {
            this.e.add(a());
        }
    }

    public final Hh a() {
        ((C0509mf) this.h.c).getClass();
        return new Hh(this.g);
    }

    public final InterfaceC0154ch b(int i) {
        this.f = i;
        if (this.a) {
            return null;
        }
        int iC = c(i);
        if (iC >= 0) {
            return (InterfaceC0154ch) this.e.get(iC);
        }
        throw new Zo("Invalid row number");
    }

    public final int c(int i) {
        int i2;
        int i3 = i - this.c;
        int i4 = (i3 < 0 || !((i2 = this.d) == 1 || i3 % i2 == 0)) ? -1 : i3 / i2;
        if (i4 < this.b) {
            return i4;
        }
        return -1;
    }
}
