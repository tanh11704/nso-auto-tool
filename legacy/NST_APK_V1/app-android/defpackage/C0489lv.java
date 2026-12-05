package defpackage;

import androidx.camera.core.b;
import androidx.camera.core.c;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: lv, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TakePictureManager.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0489lv implements b.a, AbstractC0525mv.a {
    public final InterfaceC0762th b;
    public Mh c;
    public Sq d;
    public final ArrayList e;
    public final ArrayDeque a = new ArrayDeque();
    public boolean f = false;

    public C0489lv(InterfaceC0762th interfaceC0762th) {
        Pv.a();
        this.b = interfaceC0762th;
        this.e = new ArrayList();
    }

    public final void a() {
        Pv.a();
        C0798uh c0798uh = new C0798uh("Camera is closed.", null);
        ArrayDeque<AbstractC0525mv> arrayDeque = this.a;
        for (AbstractC0525mv abstractC0525mv : arrayDeque) {
            abstractC0525mv.a().execute(new N2(abstractC0525mv, 16, c0798uh));
        }
        arrayDeque.clear();
        for (Sq sq : new ArrayList(this.e)) {
            sq.getClass();
            Pv.a();
            if (!sq.d.c.isDone()) {
                Pv.a();
                sq.g = true;
                Xj<Void> xj = sq.h;
                xj.getClass();
                xj.cancel(true);
                sq.e.b(c0798uh);
                sq.f.a(null);
                Pv.a();
                AbstractC0525mv abstractC0525mv2 = sq.a;
                abstractC0525mv2.a().execute(new N2(abstractC0525mv2, 16, c0798uh));
            }
        }
    }

    public final void b() {
        AbstractC0525mv abstractC0525mv;
        Pv.a();
        if (this.d == null && !this.f) {
            Mh mh = this.c;
            mh.getClass();
            Pv.a();
            if (mh.c.a() == 0 || (abstractC0525mv = (AbstractC0525mv) this.a.poll()) == null) {
                return;
            }
            Sq sq = new Sq(abstractC0525mv, this);
            C0509mf.i(null, !(this.d != null));
            this.d = sq;
            Pv.a();
            sq.c.c.a(new RunnableC0453kv(this, 0), C0505mb.p());
            this.e.add(sq);
            Pv.a();
            sq.d.c.a(new RunnableC0459l1(this, 25, sq), C0505mb.p());
            Mh mh2 = this.c;
            Pv.a();
            C0607p5.d dVar = sq.c;
            mh2.getClass();
            Pv.a();
            S7 s7 = new S7(Arrays.asList(new InterfaceC0430k8.a()));
            C0726sh c0726sh = mh2.a;
            c0726sh.getClass();
            R7 r7 = (R7) ((Zn) c0726sh.r()).q(C0726sh.H, s7);
            r7.getClass();
            ArrayList arrayList = new ArrayList();
            String strValueOf = String.valueOf(r7.hashCode());
            List<InterfaceC0430k8> listA = r7.a();
            listA.getClass();
            for (InterfaceC0430k8 interfaceC0430k8 : listA) {
                W7.a aVar = new W7.a();
                W7 w7 = mh2.b;
                aVar.c = w7.c;
                aVar.c(w7.b);
                aVar.a(abstractC0525mv.j());
                Q3 q3 = mh2.f;
                Uh uh = q3.b;
                uh.getClass();
                aVar.a.add(uh);
                if (q3.d == 256) {
                    if (((Ah) Xb.a.b(Ah.class)) != null) {
                        S3 s3 = W7.i;
                    } else {
                        aVar.b.O(W7.i, Integer.valueOf(abstractC0525mv.h()));
                    }
                    aVar.b.O(W7.j, Integer.valueOf(((abstractC0525mv.f() != null) && C0777tw.b(abstractC0525mv.c(), q3.c)) ? abstractC0525mv.b() == 0 ? 100 : 95 : abstractC0525mv.e()));
                }
                aVar.c(interfaceC0430k8.a().b);
                aVar.g.a.put(strValueOf, 0);
                aVar.b(q3.a);
                arrayList.add(aVar.d());
            }
            V1 v1 = new V1(arrayList, sq);
            Hp hp = new Hp(r7, abstractC0525mv.g(), abstractC0525mv.c(), abstractC0525mv.h(), abstractC0525mv.e(), abstractC0525mv.i(), sq, dVar);
            Mh mh3 = this.c;
            mh3.getClass();
            Pv.a();
            mh3.f.h.accept(hp);
            Pv.a();
            C0690rh c0690rh = C0690rh.this;
            synchronized (c0690rh.o) {
                try {
                    if (c0690rh.o.get() == null) {
                        c0690rh.o.set(Integer.valueOf(c0690rh.E()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            C0690rh c0690rh2 = C0690rh.this;
            c0690rh2.getClass();
            Pv.a();
            RunnableC0753t8 runnableC0753t8F = C0797ug.f(c0690rh2.c().g(arrayList, c0690rh2.n, c0690rh2.p), new V1(6, new V0(20)), C0505mb.p());
            runnableC0753t8F.a(new C0797ug.b(runnableC0753t8F, new Vr(this, 2, v1)), C0505mb.E());
            Pv.a();
            C0509mf.i("CaptureRequestFuture can only be set once.", sq.h == null);
            sq.h = runnableC0753t8F;
        }
    }

    @Override // androidx.camera.core.b.a
    public final void d(c cVar) {
        C0505mb.E().execute(new RunnableC0453kv(this, 1));
    }
}
