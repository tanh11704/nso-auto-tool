package com.google.android.material.datepicker;

import android.R;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.Scroller;
import androidx.recyclerview.widget.A;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.u;
import com.google.android.material.button.MaterialButton;
import defpackage.AbstractC0363ib;
import defpackage.AbstractC0985zo;
import defpackage.C0080al;
import defpackage.C0123bl;
import defpackage.C0309gt;
import defpackage.C0397jb;
import defpackage.C0494m0;
import defpackage.C0535n5;
import defpackage.C0660qm;
import defpackage.Fx;
import defpackage.InterfaceC0327hb;
import defpackage.L;
import defpackage.ViewOnClickListenerC0158cl;
import defpackage.ViewOnClickListenerC0194dl;
import defpackage.Wk;
import defpackage.Xk;
import defpackage.Yk;
import defpackage.Zk;
import defpackage.gz;
import java.util.ArrayList;

/* JADX INFO: compiled from: MaterialCalendar.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class c<S> extends AbstractC0985zo<S> {
    public int Y;
    public InterfaceC0327hb<S> Z;
    public com.google.android.material.datepicker.a a0;
    public AbstractC0363ib b0;
    public C0660qm c0;
    public int d0;
    public C0535n5 e0;
    public RecyclerView f0;
    public RecyclerView g0;
    public View h0;
    public View i0;
    public View j0;
    public View k0;

    /* JADX INFO: compiled from: MaterialCalendar.java */
    public class a extends L {
        @Override // defpackage.L
        public final void d(View view, C0494m0 c0494m0) {
            this.a.onInitializeAccessibilityNodeInfo(view, c0494m0.a);
            c0494m0.i(null);
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    public class b extends C0309gt {
        public final /* synthetic */ int E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, int i2) {
            super(i);
            this.E = i2;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public final void x0(RecyclerView.x xVar, int[] iArr) {
            int i = this.E;
            c cVar = c.this;
            if (i == 0) {
                iArr[0] = cVar.g0.getWidth();
                iArr[1] = cVar.g0.getWidth();
            } else {
                iArr[0] = cVar.g0.getHeight();
                iArr[1] = cVar.g0.getHeight();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MaterialCalendar.java */
    public class C0043c implements d {
        public C0043c() {
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    public interface d {
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final void G(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.Y);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.Z);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.a0);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.b0);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.c0);
    }

    @Override // defpackage.AbstractC0985zo
    public final void f0(com.google.android.material.datepicker.d.C0044d c0044d) {
        this.X.add(c0044d);
    }

    public final void g0(C0660qm c0660qm) {
        g gVar = (g) this.g0.getAdapter();
        int iO = gVar.c.b.o(c0660qm);
        int iO2 = iO - gVar.c.b.o(this.c0);
        boolean z = Math.abs(iO2) > 3;
        boolean z2 = iO2 > 0;
        this.c0 = c0660qm;
        if (z && z2) {
            this.g0.a0(iO - 3);
            this.g0.post(new Xk(this, iO));
        } else if (!z) {
            this.g0.post(new Xk(this, iO));
        } else {
            this.g0.a0(iO + 3);
            this.g0.post(new Xk(this, iO));
        }
    }

    public final void h0(int i) {
        this.d0 = i;
        if (i == 2) {
            this.f0.getLayoutManager().k0(this.c0.d - ((gz) this.f0.getAdapter()).c.a0.b.d);
            this.j0.setVisibility(0);
            this.k0.setVisibility(8);
            this.h0.setVisibility(8);
            this.i0.setVisibility(8);
            return;
        }
        if (i == 1) {
            this.j0.setVisibility(8);
            this.k0.setVisibility(0);
            this.h0.setVisibility(0);
            this.i0.setVisibility(0);
            g0(this.c0);
        }
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final void v(Bundle bundle) {
        super.v(bundle);
        if (bundle == null) {
            bundle = this.g;
        }
        this.Y = bundle.getInt("THEME_RES_ID_KEY");
        this.Z = (InterfaceC0327hb) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.a0 = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.b0 = (AbstractC0363ib) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.c0 = (C0660qm) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final View x(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        int i2;
        u uVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(i(), this.Y);
        this.e0 = new C0535n5(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        C0660qm c0660qm = this.a0.b;
        if (com.google.android.material.datepicker.d.k0(contextThemeWrapper, R.attr.windowFullscreen)) {
            i = 2131492964;
            i2 = 1;
        } else {
            i = 2131492959;
            i2 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i, viewGroup, false);
        Resources resources = Y().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(2131165814) + resources.getDimensionPixelOffset(2131165816) + resources.getDimensionPixelSize(2131165815);
        int dimensionPixelSize = resources.getDimensionPixelSize(2131165799);
        int i3 = e.h;
        viewInflate.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(2131165813) * (i3 - 1)) + (resources.getDimensionPixelSize(2131165794) * i3) + resources.getDimensionPixelOffset(2131165791));
        GridView gridView = (GridView) viewInflate.findViewById(2131296661);
        Fx.G(gridView, new a());
        int i4 = this.a0.f;
        gridView.setAdapter((ListAdapter) (i4 > 0 ? new C0397jb(i4) : new C0397jb()));
        gridView.setNumColumns(c0660qm.e);
        gridView.setEnabled(false);
        this.g0 = (RecyclerView) viewInflate.findViewById(2131296664);
        i();
        this.g0.setLayoutManager(new b(i2, i2));
        this.g0.setTag("MONTHS_VIEW_GROUP_TAG");
        g gVar = new g(contextThemeWrapper, this.Z, this.a0, this.b0, new C0043c());
        this.g0.setAdapter(gVar);
        int integer = contextThemeWrapper.getResources().getInteger(2131361841);
        RecyclerView recyclerView3 = (RecyclerView) viewInflate.findViewById(2131296667);
        this.f0 = recyclerView3;
        if (recyclerView3 != null) {
            recyclerView3.setHasFixedSize(true);
            this.f0.setLayoutManager(new GridLayoutManager(integer));
            this.f0.setAdapter(new gz(this));
            this.f0.g(new Zk(this));
        }
        if (viewInflate.findViewById(2131296653) != null) {
            MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(2131296653);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            Fx.G(materialButton, new C0080al(this));
            View viewFindViewById = viewInflate.findViewById(2131296655);
            this.h0 = viewFindViewById;
            viewFindViewById.setTag("NAVIGATION_PREV_TAG");
            View viewFindViewById2 = viewInflate.findViewById(2131296654);
            this.i0 = viewFindViewById2;
            viewFindViewById2.setTag("NAVIGATION_NEXT_TAG");
            this.j0 = viewInflate.findViewById(2131296667);
            this.k0 = viewInflate.findViewById(2131296660);
            h0(1);
            materialButton.setText(this.c0.n());
            this.g0.h(new C0123bl(this, gVar, materialButton));
            materialButton.setOnClickListener(new ViewOnClickListenerC0158cl(this));
            this.i0.setOnClickListener(new ViewOnClickListenerC0194dl(this, gVar));
            this.h0.setOnClickListener(new Wk(this, gVar));
        }
        if (!com.google.android.material.datepicker.d.k0(contextThemeWrapper, R.attr.windowFullscreen) && (recyclerView2 = (uVar = new u()).a) != (recyclerView = this.g0)) {
            A.a aVar = uVar.b;
            if (recyclerView2 != null) {
                ArrayList arrayList = recyclerView2.h0;
                if (arrayList != null) {
                    arrayList.remove(aVar);
                }
                uVar.a.setOnFlingListener(null);
            }
            uVar.a = recyclerView;
            if (recyclerView != null) {
                if (recyclerView.getOnFlingListener() != null) {
                    throw new IllegalStateException("An instance of OnFlingListener already set.");
                }
                uVar.a.h(aVar);
                uVar.a.setOnFlingListener(uVar);
                new Scroller(uVar.a.getContext(), new DecelerateInterpolator());
                uVar.b();
            }
        }
        this.g0.a0(gVar.c.b.o(this.c0));
        Fx.G(this.g0, new Yk());
        return viewInflate;
    }
}
