package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: ty, reason: case insensitive filesystem */
/* JADX INFO: compiled from: VirtualCamera.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0779ty implements InterfaceC0573o7 {
    public final Set<AbstractC0455kx> a;
    public final InterfaceC0563nx d;
    public final InterfaceC0573o7 e;
    public final C0851vy g;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final C0743sy f = new C0743sy(this);

    public C0779ty(InterfaceC0573o7 interfaceC0573o7, HashSet hashSet, InterfaceC0563nx interfaceC0563nx, S2 s2) {
        this.e = interfaceC0573o7;
        this.d = interfaceC0563nx;
        this.a = hashSet;
        this.g = new C0851vy(interfaceC0573o7.l(), s2);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            this.c.put((AbstractC0455kx) it.next(), Boolean.FALSE);
        }
    }

    public static void o(C0955yu c0955yu, Eb eb, C0414js c0414js) {
        c0955yu.c();
        try {
            Pv.a();
            c0955yu.a();
            c0955yu.l.g(eb);
        } catch (Eb.a unused) {
            Iterator<C0414js.c> it = c0414js.e.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    public static Eb p(AbstractC0455kx abstractC0455kx) {
        List<Eb> listB = abstractC0455kx instanceof C0690rh ? abstractC0455kx.m.b() : Collections.unmodifiableList(abstractC0455kx.m.f.a);
        C0509mf.i(null, listB.size() <= 1);
        if (listB.size() == 1) {
            return listB.get(0);
        }
        return null;
    }

    @Override // defpackage.InterfaceC0573o7, defpackage.InterfaceC0464l6
    public final InterfaceC0501m7 a() {
        return i();
    }

    @Override // defpackage.AbstractC0455kx.b
    public final void d(AbstractC0455kx abstractC0455kx) {
        Eb ebP;
        Pv.a();
        C0955yu c0955yu = (C0955yu) this.b.get(abstractC0455kx);
        c0955yu.getClass();
        c0955yu.c();
        Boolean bool = (Boolean) this.c.get(abstractC0455kx);
        bool.getClass();
        if (bool.booleanValue() && (ebP = p(abstractC0455kx)) != null) {
            o(c0955yu, ebP, abstractC0455kx.m);
        }
    }

    @Override // defpackage.InterfaceC0573o7
    public final boolean e() {
        return a().b() == 0;
    }

    @Override // defpackage.InterfaceC0573o7
    public final void f(ArrayList arrayList) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // defpackage.InterfaceC0573o7
    public final void g(ArrayList arrayList) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // defpackage.InterfaceC0573o7
    public final boolean h() {
        return false;
    }

    @Override // defpackage.InterfaceC0573o7
    public final InterfaceC0537n7 i() {
        return this.e.i();
    }

    @Override // defpackage.AbstractC0455kx.b
    public final void j(AbstractC0455kx abstractC0455kx) {
        Pv.a();
        HashMap map = this.c;
        Boolean bool = (Boolean) map.get(abstractC0455kx);
        bool.getClass();
        if (bool.booleanValue()) {
            return;
        }
        map.put(abstractC0455kx, Boolean.TRUE);
        Eb ebP = p(abstractC0455kx);
        if (ebP != null) {
            C0955yu c0955yu = (C0955yu) this.b.get(abstractC0455kx);
            c0955yu.getClass();
            o(c0955yu, ebP, abstractC0455kx.m);
        }
    }

    @Override // defpackage.InterfaceC0573o7
    public final InterfaceC0912xn<InterfaceC0573o7.a> k() {
        return this.e.k();
    }

    @Override // defpackage.InterfaceC0573o7
    public final R6 l() {
        return this.g;
    }

    @Override // defpackage.AbstractC0455kx.b
    public final void m(AbstractC0455kx abstractC0455kx) {
        Pv.a();
        HashMap map = this.c;
        Boolean bool = (Boolean) map.get(abstractC0455kx);
        bool.getClass();
        if (bool.booleanValue()) {
            map.put(abstractC0455kx, Boolean.FALSE);
            C0955yu c0955yu = (C0955yu) this.b.get(abstractC0455kx);
            c0955yu.getClass();
            Pv.a();
            c0955yu.a();
            c0955yu.l.a();
            Bu bu = c0955yu.i;
            if (bu != null) {
                bu.a();
                c0955yu.i = null;
            }
        }
    }

    @Override // defpackage.InterfaceC0573o7
    public final M6 n() {
        return P6.a;
    }

    @Override // defpackage.InterfaceC0573o7
    public final /* synthetic */ void b(boolean z) {
    }

    @Override // defpackage.InterfaceC0573o7
    public final /* synthetic */ void c(M6 m6) {
    }
}
