package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: PriorityGoalRow.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ap extends C0569o3 {
    public C0487lt[] f;
    public int g;
    public final a h;

    /* JADX INFO: compiled from: PriorityGoalRow.java */
    public class a {
        public C0487lt a;

        public a() {
        }

        public final String toString() {
            String str = "[ ";
            if (this.a != null) {
                for (int i = 0; i < 9; i++) {
                    str = str + this.a.i[i] + " ";
                }
            }
            StringBuilder sbI = Wn.i(str, "] ");
            sbI.append(this.a);
            return sbI.toString();
        }
    }

    public Ap(C0391j5 c0391j5) {
        super(c0391j5);
        this.f = new C0487lt[128];
        this.g = 0;
        this.h = new a();
    }

    @Override // defpackage.C0569o3, Gj.a
    public final C0487lt a(boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.g; i2++) {
            C0487lt[] c0487ltArr = this.f;
            C0487lt c0487lt = c0487ltArr[i2];
            if (!zArr[c0487lt.c]) {
                a aVar = this.h;
                aVar.a = c0487lt;
                int i3 = 8;
                if (i != -1) {
                    C0487lt c0487lt2 = c0487ltArr[i];
                    while (i3 >= 0) {
                        float f = c0487lt2.i[i3];
                        float f2 = aVar.a.i[i3];
                        if (f2 != f) {
                            if (f2 >= f) {
                                break;
                            }
                            i = i2;
                            break;
                            break;
                        }
                        i3--;
                    }
                } else {
                    while (i3 >= 0) {
                        float f3 = aVar.a.i[i3];
                        if (f3 > 0.0f) {
                            break;
                        }
                        if (f3 < 0.0f) {
                            i = i2;
                            break;
                        }
                        i3--;
                    }
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.f[i];
    }

    @Override // defpackage.C0569o3
    public final boolean e() {
        return this.g == 0;
    }

    @Override // defpackage.C0569o3
    public final void i(Gj gj, C0569o3 c0569o3, boolean z) {
        C0487lt c0487lt = c0569o3.a;
        if (c0487lt == null) {
            return;
        }
        C0569o3.a aVar = c0569o3.d;
        int iD = aVar.d();
        for (int i = 0; i < iD; i++) {
            C0487lt c0487ltF = aVar.f(i);
            float fA = aVar.a(i);
            a aVar2 = this.h;
            aVar2.a = c0487ltF;
            boolean z2 = c0487ltF.b;
            float[] fArr = c0487lt.i;
            if (z2) {
                boolean z3 = true;
                for (int i2 = 0; i2 < 9; i2++) {
                    float[] fArr2 = aVar2.a.i;
                    float f = (fArr[i2] * fA) + fArr2[i2];
                    fArr2[i2] = f;
                    if (Math.abs(f) < 1.0E-4f) {
                        aVar2.a.i[i2] = 0.0f;
                    } else {
                        z3 = false;
                    }
                }
                if (z3) {
                    Ap.this.k(aVar2.a);
                }
            } else {
                for (int i3 = 0; i3 < 9; i3++) {
                    float f2 = fArr[i3];
                    if (f2 != 0.0f) {
                        float f3 = f2 * fA;
                        if (Math.abs(f3) < 1.0E-4f) {
                            f3 = 0.0f;
                        }
                        aVar2.a.i[i3] = f3;
                    } else {
                        aVar2.a.i[i3] = 0.0f;
                    }
                }
                j(c0487ltF);
            }
            this.b = (c0569o3.b * fA) + this.b;
        }
        k(c0487lt);
    }

    public final void j(C0487lt c0487lt) {
        int i = this.g + 1;
        C0487lt[] c0487ltArr = this.f;
        if (i > c0487ltArr.length) {
            C0487lt[] c0487ltArr2 = (C0487lt[]) Arrays.copyOf(c0487ltArr, c0487ltArr.length * 2);
            this.f = c0487ltArr2;
        }
        C0487lt[] c0487ltArr3 = this.f;
        int i2 = this.g;
        c0487ltArr3[i2] = c0487lt;
        int i3 = i2 + 1;
        this.g = i3;
        if (i3 > 1) {
            int i4 = c0487lt.c;
        }
        c0487lt.b = true;
        c0487lt.a(this);
    }

    public final void k(C0487lt c0487lt) {
        int i = 0;
        while (i < this.g) {
            if (this.f[i] == c0487lt) {
                while (true) {
                    int i2 = this.g;
                    if (i >= i2 - 1) {
                        this.g = i2 - 1;
                        c0487lt.b = false;
                        return;
                    } else {
                        C0487lt[] c0487ltArr = this.f;
                        int i3 = i + 1;
                        c0487ltArr[i] = c0487ltArr[i3];
                        i = i3;
                    }
                }
            } else {
                i++;
            }
        }
    }

    @Override // defpackage.C0569o3
    public final String toString() {
        String str = " goal -> (" + this.b + ") : ";
        for (int i = 0; i < this.g; i++) {
            C0487lt c0487lt = this.f[i];
            a aVar = this.h;
            aVar.a = c0487lt;
            str = str + aVar + " ";
        }
        return str;
    }
}
