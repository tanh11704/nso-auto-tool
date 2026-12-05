package defpackage;

/* JADX INFO: compiled from: GuidelineReference.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Cg extends Ky {
    public Cg(Bg bg) {
        super(bg);
        bg.d.f();
        bg.e.f();
        this.f = bg.w0;
    }

    @Override // defpackage.Ky, defpackage.Qb
    public final void a(Qb qb) {
        Sb sb = this.h;
        if (sb.c && !sb.j) {
            sb.d((int) ((((Sb) sb.l.get(0)).g * ((Bg) this.b).s0) + 0.5f));
        }
    }

    @Override // defpackage.Ky
    public final void d() {
        C0648qa c0648qa = this.b;
        Bg bg = (Bg) c0648qa;
        int i = bg.t0;
        int i2 = bg.u0;
        int i3 = bg.w0;
        Sb sb = this.h;
        if (i3 == 1) {
            if (i != -1) {
                sb.l.add(c0648qa.V.d.h);
                this.b.V.d.h.k.add(sb);
                sb.f = i;
            } else if (i2 != -1) {
                sb.l.add(c0648qa.V.d.i);
                this.b.V.d.i.k.add(sb);
                sb.f = -i2;
            } else {
                sb.b = true;
                sb.l.add(c0648qa.V.d.i);
                this.b.V.d.i.k.add(sb);
            }
            m(this.b.d.h);
            m(this.b.d.i);
            return;
        }
        if (i != -1) {
            sb.l.add(c0648qa.V.e.h);
            this.b.V.e.h.k.add(sb);
            sb.f = i;
        } else if (i2 != -1) {
            sb.l.add(c0648qa.V.e.i);
            this.b.V.e.i.k.add(sb);
            sb.f = -i2;
        } else {
            sb.b = true;
            sb.l.add(c0648qa.V.e.i);
            this.b.V.e.i.k.add(sb);
        }
        m(this.b.e.h);
        m(this.b.e.i);
    }

    @Override // defpackage.Ky
    public final void e() {
        C0648qa c0648qa = this.b;
        int i = ((Bg) c0648qa).w0;
        Sb sb = this.h;
        if (i == 1) {
            c0648qa.a0 = sb.g;
        } else {
            c0648qa.b0 = sb.g;
        }
    }

    @Override // defpackage.Ky
    public final void f() {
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
