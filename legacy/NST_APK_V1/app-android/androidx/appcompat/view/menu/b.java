package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import defpackage.C0496m2;
import defpackage.C0941yg;
import defpackage.Fx;
import defpackage.Hl;
import defpackage.Ic;
import defpackage.Jl;
import defpackage.Kl;
import defpackage.V0;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: CascadingMenuPopup.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class b extends Jl implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public PopupWindow.OnDismissListener A;
    public boolean B;
    public final Context c;
    public final int d;
    public final int e;
    public final int f;
    public final boolean g;
    public final Handler h;
    public View p;
    public View q;
    public int r;
    public boolean s;
    public boolean t;
    public int u;
    public int v;
    public boolean x;
    public j.a y;
    public ViewTreeObserver z;
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final a k = new a();
    public final ViewOnAttachStateChangeListenerC0015b l = new ViewOnAttachStateChangeListenerC0015b();
    public final c m = new c();
    public int n = 0;
    public int o = 0;
    public boolean w = false;

    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            b bVar = b.this;
            if (bVar.b()) {
                ArrayList arrayList = bVar.j;
                if (arrayList.size() <= 0 || ((d) arrayList.get(0)).a.z) {
                    return;
                }
                View view = bVar.q;
                if (view == null || !view.isShown()) {
                    bVar.dismiss();
                    return;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).a.show();
                }
            }
        }
    }

    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    public class c implements Hl {
        public c() {
        }

        @Override // defpackage.Hl
        public final void a(f fVar, h hVar) {
            b bVar = b.this;
            bVar.h.removeCallbacksAndMessages(null);
            ArrayList arrayList = bVar.j;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                } else if (fVar == ((d) arrayList.get(i)).b) {
                    break;
                } else {
                    i++;
                }
            }
            if (i == -1) {
                return;
            }
            int i2 = i + 1;
            bVar.h.postAtTime(new androidx.appcompat.view.menu.c(this, i2 < arrayList.size() ? (d) arrayList.get(i2) : null, hVar, fVar), fVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // defpackage.Hl
        public final void m(f fVar, h hVar) {
            b.this.h.removeCallbacksAndMessages(fVar);
        }
    }

    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    public static class d {
        public final Kl a;
        public final f b;
        public final int c;

        public d(Kl kl, f fVar, int i) {
            this.a = kl;
            this.b = fVar;
            this.c = i;
        }
    }

    public b(Context context, View view, int i, int i2, boolean z) {
        this.c = context;
        this.p = view;
        this.e = i;
        this.f = i2;
        this.g = z;
        this.r = Fx.k(view) != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.d = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.h = new Handler();
    }

    @Override // androidx.appcompat.view.menu.j
    public final void a(f fVar, boolean z) {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (fVar == ((d) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            ((d) arrayList.get(i2)).b.c(false);
        }
        d dVar = (d) arrayList.remove(i);
        dVar.b.r(this);
        boolean z2 = this.B;
        Kl kl = dVar.a;
        if (z2) {
            if (Build.VERSION.SDK_INT >= 23) {
                Kl.a.b(kl.A, null);
            } else {
                kl.getClass();
            }
            kl.A.setAnimationStyle(0);
        }
        kl.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.r = ((d) arrayList.get(size2 - 1)).c;
        } else {
            this.r = Fx.k(this.p) == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z) {
                ((d) arrayList.get(0)).b.c(false);
                return;
            }
            return;
        }
        dismiss();
        j.a aVar = this.y;
        if (aVar != null) {
            aVar.a(fVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.z;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.z.removeGlobalOnLayoutListener(this.k);
            }
            this.z = null;
        }
        this.q.removeOnAttachStateChangeListener(this.l);
        this.A.onDismiss();
    }

    @Override // defpackage.Js
    public final boolean b() {
        ArrayList arrayList = this.j;
        return arrayList.size() > 0 && ((d) arrayList.get(0)).a.A.isShowing();
    }

    @Override // defpackage.Js
    public final void dismiss() {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        if (size > 0) {
            d[] dVarArr = (d[]) arrayList.toArray(new d[size]);
            for (int i = size - 1; i >= 0; i--) {
                d dVar = dVarArr[i];
                if (dVar.a.A.isShowing()) {
                    dVar.a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final void e() {
        Iterator it = this.j.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((d) it.next()).a.d.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((e) adapter).notifyDataSetChanged();
        }
    }

    @Override // defpackage.Js
    public final Ic f() {
        ArrayList arrayList = this.j;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((d) V0.n(arrayList, 1)).a.d;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean g(m mVar) {
        for (d dVar : this.j) {
            if (mVar == dVar.b) {
                dVar.a.d.requestFocus();
                return true;
            }
        }
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        k(mVar);
        j.a aVar = this.y;
        if (aVar != null) {
            aVar.b(mVar);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean h() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void i(j.a aVar) {
        this.y = aVar;
    }

    @Override // defpackage.Jl
    public final void k(f fVar) {
        fVar.b(this, this.c);
        if (b()) {
            u(fVar);
        } else {
            this.i.add(fVar);
        }
    }

    @Override // defpackage.Jl
    public final void m(View view) {
        if (this.p != view) {
            this.p = view;
            this.o = C0941yg.a(this.n, Fx.k(view));
        }
    }

    @Override // defpackage.Jl
    public final void n(boolean z) {
        this.w = z;
    }

    @Override // defpackage.Jl
    public final void o(int i) {
        if (this.n != i) {
            this.n = i;
            this.o = C0941yg.a(i, Fx.k(this.p));
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        d dVar;
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                dVar = null;
                break;
            }
            dVar = (d) arrayList.get(i);
            if (!dVar.a.A.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (dVar != null) {
            dVar.b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.Jl
    public final void p(int i) {
        this.s = true;
        this.u = i;
    }

    @Override // defpackage.Jl
    public final void q(PopupWindow.OnDismissListener onDismissListener) {
        this.A = onDismissListener;
    }

    @Override // defpackage.Jl
    public final void r(boolean z) {
        this.x = z;
    }

    @Override // defpackage.Jl
    public final void s(int i) {
        this.t = true;
        this.v = i;
    }

    @Override // defpackage.Js
    public final void show() {
        if (b()) {
            return;
        }
        ArrayList arrayList = this.i;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            u((f) it.next());
        }
        arrayList.clear();
        View view = this.p;
        this.q = view;
        if (view != null) {
            boolean z = this.z == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.z = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.k);
            }
            this.q.addOnAttachStateChangeListener(this.l);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0093  */
    public final void u(f fVar) {
        View childAt;
        d dVar;
        char c2;
        int i;
        int i2;
        int width;
        MenuItem item;
        e eVar;
        int headersCount;
        int i3;
        int firstVisiblePosition;
        Context context = this.c;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        e eVar2 = new e(fVar, layoutInflaterFrom, this.g, 2131492875);
        if (!b() && this.w) {
            eVar2.d = true;
        } else if (b()) {
            eVar2.d = Jl.t(fVar);
        }
        int iL = Jl.l(eVar2, context, this.d);
        Kl kl = new Kl(context, this.e, this.f);
        C0496m2 c0496m2 = kl.A;
        kl.E = this.m;
        kl.q = this;
        c0496m2.setOnDismissListener(this);
        kl.p = this.p;
        kl.m = this.o;
        kl.z = true;
        c0496m2.setFocusable(true);
        c0496m2.setInputMethodMode(2);
        kl.o(eVar2);
        kl.q(iL);
        kl.m = this.o;
        ArrayList arrayList = this.j;
        if (arrayList.size() > 0) {
            dVar = (d) V0.n(arrayList, 1);
            f fVar2 = dVar.b;
            int size = fVar2.f.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    item = null;
                    break;
                }
                item = fVar2.getItem(i4);
                if (item.hasSubMenu() && fVar == item.getSubMenu()) {
                    break;
                } else {
                    i4++;
                }
            }
            if (item == null) {
                childAt = null;
            } else {
                Ic ic = dVar.a.d;
                ListAdapter adapter = ic.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    eVar = (e) headerViewListAdapter.getWrappedAdapter();
                } else {
                    eVar = (e) adapter;
                    headersCount = 0;
                }
                int count = eVar.getCount();
                int i5 = 0;
                while (true) {
                    if (i5 >= count) {
                        i3 = -1;
                        i5 = -1;
                        break;
                    } else {
                        if (item == eVar.getItem(i5)) {
                            i3 = -1;
                            break;
                        }
                        i5++;
                    }
                }
                if (i5 != i3 && (firstVisiblePosition = (i5 + headersCount) - ic.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < ic.getChildCount()) {
                    childAt = ic.getChildAt(firstVisiblePosition);
                } else {
                    childAt = null;
                }
            }
        } else {
            childAt = null;
            dVar = null;
        }
        if (childAt != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = Kl.F;
                if (method != null) {
                    try {
                        method.invoke(c0496m2, Boolean.FALSE);
                    } catch (Exception unused) {
                    }
                }
            } else {
                Kl.b.a(c0496m2, false);
            }
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 23) {
                Kl.a.a(c0496m2, null);
            }
            Ic ic2 = ((d) V0.n(arrayList, 1)).a.d;
            int[] iArr = new int[2];
            ic2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.q.getWindowVisibleDisplayFrame(rect);
            int i7 = (this.r != 1 ? iArr[0] - iL >= 0 : (ic2.getWidth() + iArr[0]) + iL > rect.right) ? 0 : 1;
            boolean z = i7 == 1;
            this.r = i7;
            if (i6 >= 26) {
                kl.p = childAt;
                i2 = 0;
                i = 0;
            } else {
                int[] iArr2 = new int[2];
                this.p.getLocationOnScreen(iArr2);
                int[] iArr3 = new int[2];
                childAt.getLocationOnScreen(iArr3);
                if ((this.o & 7) == 5) {
                    c2 = 0;
                    iArr2[0] = this.p.getWidth() + iArr2[0];
                    iArr3[0] = childAt.getWidth() + iArr3[0];
                } else {
                    c2 = 0;
                }
                i = iArr3[c2] - iArr2[c2];
                i2 = iArr3[1] - iArr2[1];
            }
            if ((this.o & 5) == 5) {
                width = z ? i + iL : i - childAt.getWidth();
            } else {
                width = z ? i + childAt.getWidth() : i - iL;
            }
            kl.g = width;
            kl.l = true;
            kl.k = true;
            kl.h(i2);
        } else {
            if (this.s) {
                kl.g = this.u;
            }
            if (this.t) {
                kl.h(this.v);
            }
            Rect rect2 = this.b;
            kl.y = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new d(kl, fVar, this.r));
        kl.show();
        Ic ic3 = kl.d;
        ic3.setOnKeyListener(this);
        if (dVar == null && this.x && fVar.m != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(2131492882, (ViewGroup) ic3, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(fVar.m);
            ic3.addHeaderView(frameLayout, null, false);
            kl.show();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    public class ViewOnAttachStateChangeListenerC0015b implements View.OnAttachStateChangeListener {
        public ViewOnAttachStateChangeListenerC0015b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            b bVar = b.this;
            ViewTreeObserver viewTreeObserver = bVar.z;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    bVar.z = view.getViewTreeObserver();
                }
                bVar.z.removeGlobalOnLayoutListener(bVar.k);
            }
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }
    }
}
