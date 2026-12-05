package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: androidx.recyclerview.widget.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultItemAnimator.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class RunnableC0086c implements Runnable {
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ k c;

    public RunnableC0086c(k kVar, ArrayList arrayList) {
        this.c = kVar;
        this.b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.b;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            k kVar = this.c;
            if (!zHasNext) {
                arrayList.clear();
                kVar.m.remove(arrayList);
                return;
            }
            k.b bVar = (k.b) it.next();
            RecyclerView.A a = bVar.a;
            kVar.getClass();
            View view = a.b;
            int i = bVar.d - bVar.b;
            int i2 = bVar.e - bVar.c;
            if (i != 0) {
                view.animate().translationX(0.0f);
            }
            if (i2 != 0) {
                view.animate().translationY(0.0f);
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            kVar.p.add(a);
            viewPropertyAnimatorAnimate.setDuration(kVar.e).setListener(new h(kVar, a, i, view, i2, viewPropertyAnimatorAnimate)).start();
        }
    }
}
