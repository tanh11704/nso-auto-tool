package defpackage;

import java.util.ArrayList;

/* JADX INFO: renamed from: o3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ArrayRow.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0569o3 implements Gj.a {
    public final a d;
    public C0487lt a = null;
    public float b = 0.0f;
    public final ArrayList<C0487lt> c = new ArrayList<>();
    public boolean e = false;

    /* JADX INFO: renamed from: o3$a */
    /* JADX INFO: compiled from: ArrayRow.java */
    public interface a {
        float a(int i);

        float b(C0487lt c0487lt);

        boolean c(C0487lt c0487lt);

        void clear();

        int d();

        float e(C0487lt c0487lt, boolean z);

        C0487lt f(int i);

        void g(C0487lt c0487lt, float f, boolean z);

        float h(C0569o3 c0569o3, boolean z);

        void i(float f);

        void j(C0487lt c0487lt, float f);

        void k();
    }

    public C0569o3() {
    }

    @Override // Gj.a
    public C0487lt a(boolean[] zArr) {
        return f(zArr, null);
    }

    public final void b(Gj gj, int i) {
        this.d.j(gj.j(i), 1.0f);
        this.d.j(gj.j(i), -1.0f);
    }

    public final void c(C0487lt c0487lt, C0487lt c0487lt2, C0487lt c0487lt3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        if (z) {
            this.d.j(c0487lt, 1.0f);
            this.d.j(c0487lt2, -1.0f);
            this.d.j(c0487lt3, -1.0f);
        } else {
            this.d.j(c0487lt, -1.0f);
            this.d.j(c0487lt2, 1.0f);
            this.d.j(c0487lt3, 1.0f);
        }
    }

    public final void d(C0487lt c0487lt, C0487lt c0487lt2, C0487lt c0487lt3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        if (z) {
            this.d.j(c0487lt, 1.0f);
            this.d.j(c0487lt2, -1.0f);
            this.d.j(c0487lt3, 1.0f);
        } else {
            this.d.j(c0487lt, -1.0f);
            this.d.j(c0487lt2, 1.0f);
            this.d.j(c0487lt3, -1.0f);
        }
    }

    public boolean e() {
        return this.a == null && this.b == 0.0f && this.d.d() == 0;
    }

    public final C0487lt f(boolean[] zArr, C0487lt c0487lt) {
        int i;
        int iD = this.d.d();
        C0487lt c0487lt2 = null;
        float f = 0.0f;
        for (int i2 = 0; i2 < iD; i2++) {
            float fA = this.d.a(i2);
            if (fA < 0.0f) {
                C0487lt c0487ltF = this.d.f(i2);
                if ((zArr == null || !zArr[c0487ltF.c]) && c0487ltF != c0487lt && (((i = c0487ltF.m) == 3 || i == 4) && fA < f)) {
                    f = fA;
                    c0487lt2 = c0487ltF;
                }
            }
        }
        return c0487lt2;
    }

    public final void g(C0487lt c0487lt) {
        C0487lt c0487lt2 = this.a;
        if (c0487lt2 != null) {
            this.d.j(c0487lt2, -1.0f);
            this.a.d = -1;
            this.a = null;
        }
        float fE = this.d.e(c0487lt, true) * (-1.0f);
        this.a = c0487lt;
        if (fE == 1.0f) {
            return;
        }
        this.b /= fE;
        this.d.i(fE);
    }

    public final void h(Gj gj, C0487lt c0487lt, boolean z) {
        if (c0487lt == null || !c0487lt.g) {
            return;
        }
        float fB = this.d.b(c0487lt);
        this.b = (c0487lt.f * fB) + this.b;
        this.d.e(c0487lt, z);
        if (z) {
            c0487lt.b(this);
        }
        if (this.d.d() == 0) {
            this.e = true;
            gj.a = true;
        }
    }

    public void i(Gj gj, C0569o3 c0569o3, boolean z) {
        float fH = this.d.h(c0569o3, z);
        this.b = (c0569o3.b * fH) + this.b;
        if (z) {
            c0569o3.a.b(this);
        }
        if (this.a == null || this.d.d() != 0) {
            return;
        }
        this.e = true;
        gj.a = true;
    }

    public String toString() {
        boolean z;
        String strQ = V0.q(this.a == null ? "0" : "" + this.a, " = ");
        if (this.b != 0.0f) {
            strQ = strQ + this.b;
            z = true;
        } else {
            z = false;
        }
        int iD = this.d.d();
        for (int i = 0; i < iD; i++) {
            C0487lt c0487ltF = this.d.f(i);
            if (c0487ltF != null) {
                float fA = this.d.a(i);
                if (fA != 0.0f) {
                    String string = c0487ltF.toString();
                    if (z) {
                        if (fA > 0.0f) {
                            strQ = V0.q(strQ, " + ");
                        } else {
                            strQ = V0.q(strQ, " - ");
                            fA *= -1.0f;
                        }
                    } else if (fA < 0.0f) {
                        strQ = V0.q(strQ, "- ");
                        fA *= -1.0f;
                    }
                    strQ = fA == 1.0f ? V0.q(strQ, string) : strQ + fA + " " + string;
                    z = true;
                }
            }
        }
        return !z ? V0.q(strQ, "0.0") : strQ;
    }

    public C0569o3(C0391j5 c0391j5) {
        this.d = new C0425k3(this, c0391j5);
    }
}
