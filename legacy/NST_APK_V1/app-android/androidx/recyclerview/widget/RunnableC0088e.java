package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: androidx.recyclerview.widget.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultItemAnimator.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class RunnableC0088e implements Runnable {
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ k c;

    public RunnableC0088e(k kVar, ArrayList arrayList) {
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
                kVar.l.remove(arrayList);
                return;
            }
            RecyclerView.A a = (RecyclerView.A) it.next();
            kVar.getClass();
            View view = a.b;
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            kVar.o.add(a);
            viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(kVar.c).setListener(new g(view, viewPropertyAnimatorAnimate, kVar, a)).start();
        }
    }
}
