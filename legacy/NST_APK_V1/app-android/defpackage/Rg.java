package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: HelperReferences.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Rg extends Ky {
    public Rg(C0648qa c0648qa) {
        super(c0648qa);
    }

    @Override // defpackage.Ky, defpackage.Qb
    public final void a(Qb qb) {
        C0606p4 c0606p4 = (C0606p4) this.b;
        int i = c0606p4.u0;
        Sb sb = this.h;
        Iterator it = sb.l.iterator();
        int i2 = 0;
        int i3 = -1;
        while (it.hasNext()) {
            int i4 = ((Sb) it.next()).g;
            if (i3 == -1 || i4 < i3) {
                i3 = i4;
            }
            if (i2 < i4) {
                i2 = i4;
            }
        }
        if (i == 0 || i == 2) {
            sb.d(i3 + c0606p4.w0);
        } else {
            sb.d(i2 + c0606p4.w0);
        }
    }

    @Override // defpackage.Ky
    public final void d() {
        C0648qa c0648qa = this.b;
        if (c0648qa instanceof C0606p4) {
            Sb sb = this.h;
            sb.b = true;
            C0606p4 c0606p4 = (C0606p4) c0648qa;
            int i = c0606p4.u0;
            boolean z = c0606p4.v0;
            int i2 = 0;
            if (i == 0) {
                sb.e = 4;
                while (i2 < c0606p4.t0) {
                    C0648qa c0648qa2 = c0606p4.s0[i2];
                    if (z || c0648qa2.i0 != 8) {
                        Sb sb2 = c0648qa2.d.h;
                        sb2.k.add(sb);
                        sb.l.add(sb2);
                    }
                    i2++;
                }
                m(this.b.d.h);
                m(this.b.d.i);
                return;
            }
            if (i == 1) {
                sb.e = 5;
                while (i2 < c0606p4.t0) {
                    C0648qa c0648qa3 = c0606p4.s0[i2];
                    if (z || c0648qa3.i0 != 8) {
                        Sb sb3 = c0648qa3.d.i;
                        sb3.k.add(sb);
                        sb.l.add(sb3);
                    }
                    i2++;
                }
                m(this.b.d.h);
                m(this.b.d.i);
                return;
            }
            if (i == 2) {
                sb.e = 6;
                while (i2 < c0606p4.t0) {
                    C0648qa c0648qa4 = c0606p4.s0[i2];
                    if (z || c0648qa4.i0 != 8) {
                        Sb sb4 = c0648qa4.e.h;
                        sb4.k.add(sb);
                        sb.l.add(sb4);
                    }
                    i2++;
                }
                m(this.b.e.h);
                m(this.b.e.i);
                return;
            }
            if (i != 3) {
                return;
            }
            sb.e = 7;
            while (i2 < c0606p4.t0) {
                C0648qa c0648qa5 = c0606p4.s0[i2];
                if (z || c0648qa5.i0 != 8) {
                    Sb sb5 = c0648qa5.e.i;
                    sb5.k.add(sb);
                    sb.l.add(sb5);
                }
                i2++;
            }
            m(this.b.e.h);
            m(this.b.e.i);
        }
    }

    @Override // defpackage.Ky
    public final void e() {
        C0648qa c0648qa = this.b;
        if (c0648qa instanceof C0606p4) {
            int i = ((C0606p4) c0648qa).u0;
            Sb sb = this.h;
            if (i == 0 || i == 1) {
                c0648qa.a0 = sb.g;
            } else {
                c0648qa.b0 = sb.g;
            }
        }
    }

    @Override // defpackage.Ky
    public final void f() {
        this.c = null;
        this.h.c();
    }

    @Override // defpackage.Ky
    public final boolean k() {
        return false;
    }

    public final void m(Sb sb) {
        Sb sb2 = this.h;
        sb2.k.add(sb);
        sb.l.add(sb2);
    }
}
