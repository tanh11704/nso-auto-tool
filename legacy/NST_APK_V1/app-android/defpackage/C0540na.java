package defpackage;

import com.mascotcapsule.micro3d.v3.Graphics3D;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: na, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConstraintAnchor.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0540na {
    public int b;
    public boolean c;
    public final C0648qa d;
    public final int e;
    public C0540na f;
    public C0487lt i;
    public HashSet<C0540na> a = null;
    public int g = 0;
    public int h = Graphics3D.COMMAND_END;

    public C0540na(C0648qa c0648qa, int i) {
        this.d = c0648qa;
        this.e = i;
    }

    public final void a(C0540na c0540na, int i) {
        b(c0540na, i, Graphics3D.COMMAND_END, false);
    }

    public final boolean b(C0540na c0540na, int i, int i2, boolean z) {
        if (c0540na == null) {
            j();
            return true;
        }
        if (!z && !i(c0540na)) {
            return false;
        }
        this.f = c0540na;
        if (c0540na.a == null) {
            c0540na.a = new HashSet<>();
        }
        HashSet<C0540na> hashSet = this.f.a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.g = i;
        this.h = i2;
        return true;
    }

    public final void c(int i, Jy jy, ArrayList arrayList) {
        HashSet<C0540na> hashSet = this.a;
        if (hashSet != null) {
            Iterator<C0540na> it = hashSet.iterator();
            while (it.hasNext()) {
                C0977zg.a(it.next().d, i, arrayList, jy);
            }
        }
    }

    public final int d() {
        if (this.c) {
            return this.b;
        }
        return 0;
    }

    public final int e() {
        C0540na c0540na;
        if (this.d.i0 == 8) {
            return 0;
        }
        int i = this.h;
        return (i == Integer.MIN_VALUE || (c0540na = this.f) == null || c0540na.d.i0 != 8) ? this.g : i;
    }

    public final C0540na f() {
        int i = this.e;
        int iS = P5.s(i);
        C0648qa c0648qa = this.d;
        switch (iS) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
                return c0648qa.M;
            case 2:
                return c0648qa.N;
            case 3:
                return c0648qa.K;
            case 4:
                return c0648qa.L;
            default:
                throw new AssertionError(P5.r(i));
        }
    }

    public final boolean g() {
        HashSet<C0540na> hashSet = this.a;
        if (hashSet == null) {
            return false;
        }
        Iterator<C0540na> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().f().h()) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        return this.f != null;
    }

    public final boolean i(C0540na c0540na) {
        if (c0540na == null) {
            return false;
        }
        int i = this.e;
        C0648qa c0648qa = c0540na.d;
        int i2 = c0540na.e;
        if (i2 == i) {
            return i != 6 || (c0648qa.F && this.d.F);
        }
        switch (P5.s(i)) {
            case 0:
            case 7:
            case 8:
                return false;
            case 1:
            case 3:
                boolean z = i2 == 2 || i2 == 4;
                if (c0648qa instanceof Bg) {
                    return z || i2 == 8;
                }
                return z;
            case 2:
            case 4:
                boolean z2 = i2 == 3 || i2 == 5;
                if (c0648qa instanceof Bg) {
                    return z2 || i2 == 9;
                }
                return z2;
            case 5:
                return (i2 == 2 || i2 == 4) ? false : true;
            case 6:
                return (i2 == 6 || i2 == 8 || i2 == 9) ? false : true;
            default:
                throw new AssertionError(P5.r(i));
        }
    }

    public final void j() {
        HashSet<C0540na> hashSet;
        C0540na c0540na = this.f;
        if (c0540na != null && (hashSet = c0540na.a) != null) {
            hashSet.remove(this);
            if (this.f.a.size() == 0) {
                this.f.a = null;
            }
        }
        this.a = null;
        this.f = null;
        this.g = 0;
        this.h = Graphics3D.COMMAND_END;
        this.c = false;
        this.b = 0;
    }

    public final void k() {
        C0487lt c0487lt = this.i;
        if (c0487lt == null) {
            this.i = new C0487lt(1);
        } else {
            c0487lt.c();
        }
    }

    public final void l(int i) {
        this.b = i;
        this.c = true;
    }

    public final String toString() {
        return this.d.j0 + ":" + P5.r(this.e);
    }
}
