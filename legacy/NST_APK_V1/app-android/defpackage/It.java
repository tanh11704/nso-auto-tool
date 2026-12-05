package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import android.util.Size;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: StreamSharing.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class It extends AbstractC0455kx {
    public final Kt n;
    public final C0779ty o;
    public Du p;
    public C0955yu q;
    public C0955yu r;
    public C0414js.b s;

    /* JADX INFO: compiled from: StreamSharing.java */
    public interface a {
    }

    public It(InterfaceC0573o7 interfaceC0573o7, HashSet hashSet, InterfaceC0563nx interfaceC0563nx) {
        super(E(hashSet));
        this.n = E(hashSet);
        this.o = new C0779ty(interfaceC0573o7, hashSet, interfaceC0563nx, new S2(22, this));
    }

    public static Kt E(HashSet hashSet) {
        Hm hmL = Hm.L();
        new Jt(hmL);
        hmL.O(Fh.d, 34);
        hmL.O(InterfaceC0527mx.C, InterfaceC0563nx.b.STREAM_SHARING);
        ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            AbstractC0455kx abstractC0455kx = (AbstractC0455kx) it.next();
            if (abstractC0455kx.f.C(InterfaceC0527mx.C)) {
                arrayList.add(abstractC0455kx.f.d());
            } else {
                Log.e("StreamSharing", "A child does not have capture type.");
            }
        }
        hmL.O(Kt.F, arrayList);
        return new Kt(Zn.K(hmL));
    }

    public final void C() {
        C0955yu c0955yu = this.q;
        if (c0955yu != null) {
            Pv.a();
            c0955yu.l.a();
            Bu bu = c0955yu.i;
            if (bu != null) {
                bu.a();
                c0955yu.i = null;
            }
            c0955yu.n = true;
            this.q = null;
        }
        C0955yu c0955yu2 = this.r;
        if (c0955yu2 != null) {
            Pv.a();
            c0955yu2.l.a();
            Bu bu2 = c0955yu2.i;
            if (bu2 != null) {
                bu2.a();
                c0955yu2.i = null;
            }
            c0955yu2.n = true;
            this.r = null;
        }
        Du du = this.p;
        if (du != null) {
            du.b();
            this.p = null;
        }
    }

    public final C0414js D(String str, InterfaceC0527mx<?> interfaceC0527mx, Lt lt) {
        Pv.a();
        InterfaceC0573o7 interfaceC0573o7B = b();
        interfaceC0573o7B.getClass();
        Matrix matrix = this.j;
        boolean zH = interfaceC0573o7B.h();
        Size sizeD = lt.d();
        Rect rect = this.i;
        int i = 0;
        if (rect == null) {
            rect = new Rect(0, 0, sizeD.getWidth(), sizeD.getHeight());
        }
        C0955yu c0955yu = new C0955yu(3, 34, lt, matrix, zH, rect, 0, -1, false);
        this.q = c0955yu;
        if (this.l != null) {
            throw null;
        }
        this.r = c0955yu;
        this.p = new Du(interfaceC0573o7B, new Cb(lt.a()));
        C0955yu c0955yu2 = this.r;
        C0779ty c0779ty = this.o;
        c0779ty.getClass();
        HashMap map = new HashMap();
        for (AbstractC0455kx abstractC0455kx : c0779ty.a) {
            boolean z = abstractC0455kx instanceof C0519mp;
            int iG = z ? c0779ty.e.a().g(((Lh) ((C0519mp) abstractC0455kx).f).b()) : 0;
            int i2 = z ? 1 : abstractC0455kx instanceof C0690rh ? 4 : 2;
            int i3 = abstractC0455kx instanceof C0690rh ? 256 : 34;
            Rect rect2 = c0955yu2.d;
            map.put(abstractC0455kx, new C0426k4(UUID.randomUUID(), i2, i3, rect2, C0777tw.f(C0777tw.e(rect2), iG), iG, abstractC0455kx.l(c0779ty)));
        }
        Du du = this.p;
        C0390j4 c0390j4 = new C0390j4(this.r, new ArrayList(map.values()));
        du.getClass();
        Pv.a();
        du.c = new Du.c();
        Iterator<Du.d> it = c0390j4.b.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            C0955yu c0955yu3 = c0390j4.a;
            if (!zHasNext) {
                Du.c cVar = du.c;
                Iu iuB = c0955yu3.b(du.b);
                iuB.b(C0505mb.E(), new S2(25, cVar));
                du.a.c(iuB);
                for (Map.Entry<Du.d, C0955yu> entry : du.c.entrySet()) {
                    du.a(c0955yu3, entry);
                    C0955yu value = entry.getValue();
                    RunnableC0221ed runnableC0221ed = new RunnableC0221ed(du, c0955yu3, entry, 4);
                    value.getClass();
                    Pv.a();
                    value.a();
                    value.m.add(runnableC0221ed);
                }
                Du.c cVar2 = du.c;
                HashMap map2 = new HashMap();
                for (Map.Entry entry2 : map.entrySet()) {
                    map2.put((AbstractC0455kx) entry2.getKey(), cVar2.get(entry2.getValue()));
                }
                HashMap map3 = c0779ty.b;
                map3.clear();
                map3.putAll(map2);
                for (Map.Entry entry3 : map3.entrySet()) {
                    AbstractC0455kx abstractC0455kx2 = (AbstractC0455kx) entry3.getKey();
                    C0955yu c0955yu4 = (C0955yu) entry3.getValue();
                    abstractC0455kx2.z(c0955yu4.d);
                    abstractC0455kx2.y(c0955yu4.b);
                    abstractC0455kx2.g = abstractC0455kx2.w(c0955yu4.f);
                    abstractC0455kx2.p();
                }
                C0414js.b bVarD = C0414js.b.d(interfaceC0527mx, lt.d());
                C0955yu c0955yu5 = this.q;
                c0955yu5.getClass();
                Pv.a();
                c0955yu5.a();
                C0509mf.i("Consumer can only be linked once.", !c0955yu5.j);
                c0955yu5.j = true;
                bVarD.b(c0955yu5.l, Nc.d);
                bVarD.b.b(c0779ty.f);
                if (lt.c() != null) {
                    bVarD.a(lt.c());
                }
                bVarD.e.add(new C0655qh(this, str, interfaceC0527mx, lt, 1));
                this.s = bVarD;
                return bVarD.c();
            }
            Du.d next = it.next();
            Du.c cVar3 = du.c;
            Rect rectA = next.a();
            int iD = next.d();
            boolean zC = next.c();
            Matrix matrix2 = new Matrix(c0955yu3.b);
            RectF rectF = new RectF(rectA);
            Size sizeE = next.e();
            RectF rectF2 = C0777tw.a;
            Iterator<Du.d> it2 = it;
            float f = i;
            C0390j4 c0390j5 = c0390j4;
            matrix2.postConcat(C0777tw.a(rectF, new RectF(f, f, sizeE.getWidth(), sizeE.getHeight()), iD, zC));
            C0509mf.d(C0777tw.d(C0777tw.f(C0777tw.e(rectA), iD), false, next.e()));
            C0248f4.a aVarE = c0955yu3.f.e();
            Size sizeE2 = next.e();
            if (sizeE2 == null) {
                throw new NullPointerException("Null resolution");
            }
            aVarE.a = sizeE2;
            C0248f4 c0248f4A = aVarE.a();
            int iF = next.f();
            int iB = next.b();
            Size sizeE3 = next.e();
            cVar3.put(next, new C0955yu(iF, iB, c0248f4A, matrix2, false, new Rect(0, 0, sizeE3.getWidth(), sizeE3.getHeight()), c0955yu3.h - iD, -1, c0955yu3.e != zC));
            it = it2;
            c0390j4 = c0390j5;
            i = 0;
        }
    }

    @Override // defpackage.AbstractC0455kx
    public final InterfaceC0527mx<?> e(boolean z, InterfaceC0563nx interfaceC0563nx) {
        Kt kt = this.n;
        kt.getClass();
        W9 w9A = interfaceC0563nx.a(Wn.a(kt), 1);
        if (z) {
            w9A = V0.v(w9A, kt.E);
        }
        if (w9A == null) {
            return null;
        }
        return ((Jt) i(w9A)).b();
    }

    @Override // defpackage.AbstractC0455kx
    public final Set<Integer> h() {
        HashSet hashSet = new HashSet();
        hashSet.add(3);
        return hashSet;
    }

    @Override // defpackage.AbstractC0455kx
    public final InterfaceC0527mx.a<?, ?, ?> i(W9 w9) {
        return new Jt(Hm.M(w9));
    }

    @Override // defpackage.AbstractC0455kx
    public final void q() {
        C0779ty c0779ty = this.o;
        for (AbstractC0455kx abstractC0455kx : c0779ty.a) {
            abstractC0455kx.a(c0779ty, null, abstractC0455kx.e(true, c0779ty.d));
        }
    }

    @Override // defpackage.AbstractC0455kx
    public final InterfaceC0527mx<?> s(InterfaceC0537n7 interfaceC0537n7, InterfaceC0527mx.a<?, ?, ?> aVar) {
        InterfaceC0573o7 interfaceC0573o7;
        Cm cmA = aVar.a();
        C0779ty c0779ty = this.o;
        c0779ty.getClass();
        HashSet hashSet = new HashSet();
        Iterator<AbstractC0455kx> it = c0779ty.a.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            interfaceC0573o7 = c0779ty.e;
            if (!zHasNext) {
                break;
            }
            AbstractC0455kx next = it.next();
            hashSet.add(next.m(interfaceC0573o7.i(), null, next.e(true, c0779ty.d)));
        }
        List arrayList = new ArrayList(interfaceC0573o7.i().j(34));
        C0777tw.e(interfaceC0573o7.l().e());
        S3 s3 = Lh.o;
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            List list = (List) ((InterfaceC0527mx) it2.next()).q(Lh.o, null);
            if (list != null) {
                arrayList = list;
                break;
            }
        }
        Hm hm = (Hm) cmA;
        hm.O(s3, arrayList);
        S3 s4 = InterfaceC0527mx.x;
        Iterator it3 = hashSet.iterator();
        int iMax = 0;
        while (it3.hasNext()) {
            iMax = Math.max(iMax, ((InterfaceC0527mx) it3.next()).y());
        }
        hm.O(s4, Integer.valueOf(iMax));
        return aVar.b();
    }

    @Override // defpackage.AbstractC0455kx
    public final void t() {
        Iterator<AbstractC0455kx> it = this.o.a.iterator();
        while (it.hasNext()) {
            it.next().t();
        }
    }

    @Override // defpackage.AbstractC0455kx
    public final void u() {
        Iterator<AbstractC0455kx> it = this.o.a.iterator();
        while (it.hasNext()) {
            it.next().u();
        }
    }

    @Override // defpackage.AbstractC0455kx
    public final C0248f4 v(W9 w9) {
        this.s.b.c(w9);
        B(this.s.c());
        C0248f4.a aVarE = this.g.e();
        aVarE.d = w9;
        return aVarE.a();
    }

    @Override // defpackage.AbstractC0455kx
    public final Lt w(Lt lt) {
        B(D(d(), this.f, lt));
        n();
        return lt;
    }

    @Override // defpackage.AbstractC0455kx
    public final void x() {
        C();
        C0779ty c0779ty = this.o;
        Iterator<AbstractC0455kx> it = c0779ty.a.iterator();
        while (it.hasNext()) {
            it.next().A(c0779ty);
        }
    }
}
