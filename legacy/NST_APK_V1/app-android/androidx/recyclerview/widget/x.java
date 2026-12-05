package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import defpackage.C0494m0;
import defpackage.C0530n0;
import defpackage.L;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: RecyclerViewAccessibilityDelegate.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class x extends L {
    public final RecyclerView d;
    public final a e;

    /* JADX INFO: compiled from: RecyclerViewAccessibilityDelegate.java */
    public static class a extends L {
        public final x d;
        public final WeakHashMap e = new WeakHashMap();

        public a(x xVar) {
            this.d = xVar;
        }

        @Override // defpackage.L
        public final boolean a(View view, AccessibilityEvent accessibilityEvent) {
            L l = (L) this.e.get(view);
            return l != null ? l.a(view, accessibilityEvent) : this.a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // defpackage.L
        public final C0530n0 b(View view) {
            L l = (L) this.e.get(view);
            return l != null ? l.b(view) : super.b(view);
        }

        @Override // defpackage.L
        public final void c(View view, AccessibilityEvent accessibilityEvent) {
            L l = (L) this.e.get(view);
            if (l != null) {
                l.c(view, accessibilityEvent);
            } else {
                super.c(view, accessibilityEvent);
            }
        }

        @Override // defpackage.L
        public final void d(View view, C0494m0 c0494m0) {
            x xVar = this.d;
            boolean zK = xVar.d.K();
            View.AccessibilityDelegate accessibilityDelegate = this.a;
            AccessibilityNodeInfo accessibilityNodeInfo = c0494m0.a;
            if (!zK) {
                RecyclerView recyclerView = xVar.d;
                if (recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().Q(view, c0494m0);
                    L l = (L) this.e.get(view);
                    if (l != null) {
                        l.d(view, c0494m0);
                        return;
                    } else {
                        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                        return;
                    }
                }
            }
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        }

        @Override // defpackage.L
        public final void e(View view, AccessibilityEvent accessibilityEvent) {
            L l = (L) this.e.get(view);
            if (l != null) {
                l.e(view, accessibilityEvent);
            } else {
                super.e(view, accessibilityEvent);
            }
        }

        @Override // defpackage.L
        public final boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            L l = (L) this.e.get(viewGroup);
            return l != null ? l.f(viewGroup, view, accessibilityEvent) : this.a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }

        @Override // defpackage.L
        public final boolean g(View view, int i, Bundle bundle) {
            x xVar = this.d;
            if (!xVar.d.K()) {
                RecyclerView recyclerView = xVar.d;
                if (recyclerView.getLayoutManager() != null) {
                    L l = (L) this.e.get(view);
                    if (l != null) {
                        if (l.g(view, i, bundle)) {
                            return true;
                        }
                    } else if (super.g(view, i, bundle)) {
                        return true;
                    }
                    RecyclerView.s sVar = recyclerView.getLayoutManager().b.c;
                    return false;
                }
            }
            return super.g(view, i, bundle);
        }

        @Override // defpackage.L
        public final void h(View view, int i) {
            L l = (L) this.e.get(view);
            if (l != null) {
                l.h(view, i);
            } else {
                super.h(view, i);
            }
        }

        @Override // defpackage.L
        public final void i(View view, AccessibilityEvent accessibilityEvent) {
            L l = (L) this.e.get(view);
            if (l != null) {
                l.i(view, accessibilityEvent);
            } else {
                super.i(view, accessibilityEvent);
            }
        }
    }

    public x(RecyclerView recyclerView) {
        this.d = recyclerView;
        L lJ = j();
        if (lJ == null || !(lJ instanceof a)) {
            this.e = new a(this);
        } else {
            this.e = (a) lJ;
        }
    }

    @Override // defpackage.L
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        super.c(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || this.d.K()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().P(accessibilityEvent);
        }
    }

    @Override // defpackage.L
    public final void d(View view, C0494m0 c0494m0) {
        View.AccessibilityDelegate accessibilityDelegate = this.a;
        AccessibilityNodeInfo accessibilityNodeInfo = c0494m0.a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        RecyclerView recyclerView = this.d;
        if (recyclerView.K() || recyclerView.getLayoutManager() == null) {
            return;
        }
        RecyclerView.m layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.b;
        RecyclerView.s sVar = recyclerView2.c;
        if (recyclerView2.canScrollVertically(-1) || layoutManager.b.canScrollHorizontally(-1)) {
            c0494m0.a(8192);
            accessibilityNodeInfo.setScrollable(true);
        }
        if (layoutManager.b.canScrollVertically(1) || layoutManager.b.canScrollHorizontally(1)) {
            c0494m0.a(4096);
            accessibilityNodeInfo.setScrollable(true);
        }
        RecyclerView.x xVar = recyclerView2.f0;
        c0494m0.i(C0494m0.b.a(layoutManager.G(sVar, xVar), layoutManager.x(sVar, xVar), 0));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0056 A[PHI: r0
      0x0056: PHI (r0v8 int) = (r0v4 int), (r0v12 int) binds: [B:27:0x0073, B:19:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.L
    public final boolean g(View view, int i, Bundle bundle) {
        int iD;
        int iB;
        if (super.g(view, i, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.d;
        if (recyclerView.K() || recyclerView.getLayoutManager() == null) {
            return false;
        }
        RecyclerView.m layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.b;
        RecyclerView.s sVar = recyclerView2.c;
        if (i == 4096) {
            iD = recyclerView2.canScrollVertically(1) ? (layoutManager.o - layoutManager.D()) - layoutManager.A() : 0;
            if (layoutManager.b.canScrollHorizontally(1)) {
                iB = (layoutManager.n - layoutManager.B()) - layoutManager.C();
            } else {
                iB = 0;
            }
        } else if (i != 8192) {
            iB = 0;
            iD = 0;
        } else {
            iD = recyclerView2.canScrollVertically(-1) ? -((layoutManager.o - layoutManager.D()) - layoutManager.A()) : 0;
            if (layoutManager.b.canScrollHorizontally(-1)) {
                iB = -((layoutManager.n - layoutManager.B()) - layoutManager.C());
            } else {
                iB = 0;
            }
        }
        if (iD == 0 && iB == 0) {
            return false;
        }
        layoutManager.b.b0(iB, iD, true);
        return true;
    }

    public L j() {
        return this.e;
    }
}
