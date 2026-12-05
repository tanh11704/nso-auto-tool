package defpackage;

import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: TransitionSet.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Cw extends AbstractC0921xw {
    public int z;
    public ArrayList<AbstractC0921xw> x = new ArrayList<>();
    public boolean y = true;
    public boolean A = false;
    public int B = 0;

    /* JADX INFO: compiled from: TransitionSet.java */
    public class a extends Aw {
        public final /* synthetic */ AbstractC0921xw a;

        public a(AbstractC0921xw abstractC0921xw) {
            this.a = abstractC0921xw;
        }

        @Override // defpackage.AbstractC0921xw.d
        public final void d(AbstractC0921xw abstractC0921xw) {
            this.a.w();
            abstractC0921xw.u(this);
        }
    }

    /* JADX INFO: compiled from: TransitionSet.java */
    public static class b extends Aw {
        public final Cw a;

        public b(Cw cw) {
            this.a = cw;
        }

        @Override // defpackage.Aw, defpackage.AbstractC0921xw.d
        public final void a(AbstractC0921xw abstractC0921xw) {
            Cw cw = this.a;
            if (cw.A) {
                return;
            }
            cw.D();
            cw.A = true;
        }

        @Override // defpackage.AbstractC0921xw.d
        public final void d(AbstractC0921xw abstractC0921xw) {
            Cw cw = this.a;
            int i = cw.z - 1;
            cw.z = i;
            if (i == 0) {
                cw.A = false;
                cw.m();
            }
            abstractC0921xw.u(this);
        }
    }

    @Override // defpackage.AbstractC0921xw
    public final void A(AbstractC0921xw.a aVar) {
        super.A(aVar);
        this.B |= 4;
        if (this.x != null) {
            for (int i = 0; i < this.x.size(); i++) {
                this.x.get(i).A(aVar);
            }
        }
    }

    @Override // defpackage.AbstractC0921xw
    public final void B() {
        this.B |= 2;
        int size = this.x.size();
        for (int i = 0; i < size; i++) {
            this.x.get(i).B();
        }
    }

    @Override // defpackage.AbstractC0921xw
    public final void C(long j) {
        this.c = j;
    }

    @Override // defpackage.AbstractC0921xw
    public final String E(String str) {
        String strE = super.E(str);
        for (int i = 0; i < this.x.size(); i++) {
            StringBuilder sbI = Wn.i(strE, "\n");
            sbI.append(this.x.get(i).E(str + "  "));
            strE = sbI.toString();
        }
        return strE;
    }

    public final void F(AbstractC0921xw abstractC0921xw) {
        this.x.add(abstractC0921xw);
        abstractC0921xw.j = this;
        long j = this.d;
        if (j >= 0) {
            abstractC0921xw.x(j);
        }
        if ((this.B & 1) != 0) {
            abstractC0921xw.z(this.e);
        }
        if ((this.B & 2) != 0) {
            abstractC0921xw.B();
        }
        if ((this.B & 4) != 0) {
            abstractC0921xw.A((AbstractC0921xw.a) this.t);
        }
        if ((this.B & 8) != 0) {
            abstractC0921xw.y(null);
        }
    }

    @Override // defpackage.AbstractC0921xw
    public final void c() {
        super.c();
        int size = this.x.size();
        for (int i = 0; i < size; i++) {
            this.x.get(i).c();
        }
    }

    @Override // defpackage.AbstractC0921xw
    public final void d(Ew ew) {
        if (s(ew.b)) {
            for (AbstractC0921xw abstractC0921xw : this.x) {
                if (abstractC0921xw.s(ew.b)) {
                    abstractC0921xw.d(ew);
                    ew.c.add(abstractC0921xw);
                }
            }
        }
    }

    @Override // defpackage.AbstractC0921xw
    public final void f(Ew ew) {
        int size = this.x.size();
        for (int i = 0; i < size; i++) {
            this.x.get(i).f(ew);
        }
    }

    @Override // defpackage.AbstractC0921xw
    public final void g(Ew ew) {
        if (s(ew.b)) {
            for (AbstractC0921xw abstractC0921xw : this.x) {
                if (abstractC0921xw.s(ew.b)) {
                    abstractC0921xw.g(ew);
                    ew.c.add(abstractC0921xw);
                }
            }
        }
    }

    @Override // defpackage.AbstractC0921xw
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final AbstractC0921xw clone() {
        Cw cw = (Cw) super.clone();
        cw.x = new ArrayList<>();
        int size = this.x.size();
        for (int i = 0; i < size; i++) {
            AbstractC0921xw abstractC0921xwClone = this.x.get(i).clone();
            cw.x.add(abstractC0921xwClone);
            abstractC0921xwClone.j = cw;
        }
        return cw;
    }

    @Override // defpackage.AbstractC0921xw
    public final void l(ViewGroup viewGroup, C0506mc c0506mc, C0506mc c0506mc2, ArrayList<Ew> arrayList, ArrayList<Ew> arrayList2) {
        long j = this.c;
        int size = this.x.size();
        for (int i = 0; i < size; i++) {
            AbstractC0921xw abstractC0921xw = this.x.get(i);
            if (j > 0 && (this.y || i == 0)) {
                long j2 = abstractC0921xw.c;
                if (j2 > 0) {
                    abstractC0921xw.C(j2 + j);
                } else {
                    abstractC0921xw.C(j);
                }
            }
            abstractC0921xw.l(viewGroup, c0506mc, c0506mc2, arrayList, arrayList2);
        }
    }

    @Override // defpackage.AbstractC0921xw
    public final void t(View view) {
        super.t(view);
        int size = this.x.size();
        for (int i = 0; i < size; i++) {
            this.x.get(i).t(view);
        }
    }

    @Override // defpackage.AbstractC0921xw
    public final void v(View view) {
        super.v(view);
        int size = this.x.size();
        for (int i = 0; i < size; i++) {
            this.x.get(i).v(view);
        }
    }

    @Override // defpackage.AbstractC0921xw
    public final void w() {
        if (this.x.isEmpty()) {
            D();
            m();
            return;
        }
        b bVar = new b(this);
        Iterator<AbstractC0921xw> it = this.x.iterator();
        while (it.hasNext()) {
            it.next().a(bVar);
        }
        this.z = this.x.size();
        if (this.y) {
            Iterator<AbstractC0921xw> it2 = this.x.iterator();
            while (it2.hasNext()) {
                it2.next().w();
            }
            return;
        }
        for (int i = 1; i < this.x.size(); i++) {
            this.x.get(i - 1).a(new a(this.x.get(i)));
        }
        AbstractC0921xw abstractC0921xw = this.x.get(0);
        if (abstractC0921xw != null) {
            abstractC0921xw.w();
        }
    }

    @Override // defpackage.AbstractC0921xw
    public final void x(long j) {
        ArrayList<AbstractC0921xw> arrayList;
        this.d = j;
        if (j < 0 || (arrayList = this.x) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            this.x.get(i).x(j);
        }
    }

    @Override // defpackage.AbstractC0921xw
    public final void y(AbstractC0921xw.c cVar) {
        this.B |= 8;
        int size = this.x.size();
        for (int i = 0; i < size; i++) {
            this.x.get(i).y(cVar);
        }
    }

    @Override // defpackage.AbstractC0921xw
    public final void z(TimeInterpolator timeInterpolator) {
        this.B |= 1;
        ArrayList<AbstractC0921xw> arrayList = this.x;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.x.get(i).z(timeInterpolator);
            }
        }
        this.e = timeInterpolator;
    }
}
