package androidx.recyclerview.widget;

import android.view.View;
import javax.microedition.amms.control.audioeffect.ReverbSourceControl;

/* JADX INFO: compiled from: PagerSnapHelper.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class u extends A {
    public r c;
    public q d;

    public static int c(View view, s sVar) {
        return ((sVar.c(view) / 2) + sVar.e(view)) - ((sVar.l() / 2) + sVar.k());
    }

    public static View d(RecyclerView.m mVar, s sVar) {
        int iV = mVar.v();
        View view = null;
        if (iV == 0) {
            return null;
        }
        int iL = (sVar.l() / 2) + sVar.k();
        int i = ReverbSourceControl.DISCONNECT;
        for (int i2 = 0; i2 < iV; i2++) {
            View viewU = mVar.u(i2);
            int iAbs = Math.abs(((sVar.c(viewU) / 2) + sVar.e(viewU)) - iL);
            if (iAbs < i) {
                view = viewU;
                i = iAbs;
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.A
    public final int[] a(RecyclerView.m mVar, View view) {
        int[] iArr = new int[2];
        if (mVar.d()) {
            iArr[0] = c(view, e(mVar));
        } else {
            iArr[0] = 0;
        }
        if (mVar.e()) {
            iArr[1] = c(view, f(mVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    public final s e(RecyclerView.m mVar) {
        q qVar = this.d;
        if (qVar == null || qVar.a != mVar) {
            this.d = new q(mVar);
        }
        return this.d;
    }

    public final s f(RecyclerView.m mVar) {
        r rVar = this.c;
        if (rVar == null || rVar.a != mVar) {
            this.c = new r(mVar);
        }
        return this.c;
    }
}
