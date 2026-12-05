package com.google.android.material.datepicker;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.i;
import com.google.android.material.internal.CheckableImageButton;
import defpackage.AbstractC0363ib;
import defpackage.AbstractC0985zo;
import defpackage.C0372il;
import defpackage.C0494m0;
import defpackage.C0509mf;
import defpackage.C0548ni;
import defpackage.C0551nl;
import defpackage.C0587ol;
import defpackage.C0660qm;
import defpackage.C0706rx;
import defpackage.C0826v9;
import defpackage.DialogInterfaceOnCancelListenerC0256fc;
import defpackage.Fx;
import defpackage.InterfaceC0327hb;
import defpackage.InterfaceC0443kl;
import defpackage.L;
import defpackage.My;
import defpackage.Ny;
import defpackage.Pn;
import defpackage.Sk;
import defpackage.Uy;
import defpackage.Vi;
import defpackage.ViewOnClickListenerC0407jl;
import defpackage.ViewOnTouchListenerC0440ki;
import defpackage.Vy;
import defpackage.Wy;
import defpackage.Xy;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: MaterialDatePicker.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class d<S> extends DialogInterfaceOnCancelListenerC0256fc {
    public int A0;
    public int B0;
    public CharSequence C0;
    public int D0;
    public CharSequence E0;
    public TextView F0;
    public TextView G0;
    public CheckableImageButton H0;
    public C0551nl I0;
    public Button J0;
    public boolean K0;
    public CharSequence L0;
    public CharSequence M0;
    public final LinkedHashSet<InterfaceC0443kl<? super S>> n0 = new LinkedHashSet<>();
    public final LinkedHashSet<View.OnClickListener> o0 = new LinkedHashSet<>();
    public final LinkedHashSet<DialogInterface.OnCancelListener> p0 = new LinkedHashSet<>();
    public final LinkedHashSet<DialogInterface.OnDismissListener> q0 = new LinkedHashSet<>();
    public int r0;
    public InterfaceC0327hb<S> s0;
    public AbstractC0985zo<S> t0;
    public com.google.android.material.datepicker.a u0;
    public AbstractC0363ib v0;
    public com.google.android.material.datepicker.c<S> w0;
    public int x0;
    public CharSequence y0;
    public boolean z0;

    /* JADX INFO: compiled from: MaterialDatePicker.java */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            d dVar = d.this;
            for (InterfaceC0443kl<? super S> interfaceC0443kl : dVar.n0) {
                dVar.i0().i();
                interfaceC0443kl.a();
            }
            dVar.f0(false, false);
        }
    }

    /* JADX INFO: compiled from: MaterialDatePicker.java */
    public class b extends L {
        public b() {
        }

        @Override // defpackage.L
        public final void d(View view, C0494m0 c0494m0) {
            View.AccessibilityDelegate accessibilityDelegate = this.a;
            AccessibilityNodeInfo accessibilityNodeInfo = c0494m0.a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setContentDescription(d.this.i0().k() + ", " + ((Object) c0494m0.g()));
        }
    }

    /* JADX INFO: compiled from: MaterialDatePicker.java */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            d dVar = d.this;
            Iterator<View.OnClickListener> it = dVar.o0.iterator();
            while (it.hasNext()) {
                it.next().onClick(view);
            }
            dVar.f0(false, false);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MaterialDatePicker.java */
    public class C0044d extends Pn<S> {
        public C0044d() {
        }

        @Override // defpackage.Pn
        public final void a(S s) {
            d dVar = d.this;
            InterfaceC0327hb<S> interfaceC0327hbI0 = dVar.i0();
            dVar.i();
            String strB = interfaceC0327hbI0.b();
            TextView textView = dVar.G0;
            InterfaceC0327hb<S> interfaceC0327hbI1 = dVar.i0();
            dVar.Y();
            textView.setContentDescription(interfaceC0327hbI1.g());
            dVar.G0.setText(strB);
            dVar.J0.setEnabled(dVar.i0().f());
        }
    }

    public static int j0(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(2131165792);
        Calendar calendarD = C0706rx.d();
        calendarD.set(5, 1);
        Calendar calendarC = C0706rx.c(calendarD);
        calendarC.get(2);
        calendarC.get(1);
        int maximum = calendarC.getMaximum(7);
        calendarC.getActualMaximum(5);
        calendarC.getTimeInMillis();
        int dimensionPixelSize = resources.getDimensionPixelSize(2131165798) * maximum;
        return ((maximum - 1) * resources.getDimensionPixelOffset(2131165812)) + dimensionPixelSize + (dimensionPixelOffset * 2);
    }

    public static boolean k0(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Sk.c(2130969340, context, com.google.android.material.datepicker.c.class.getCanonicalName()).data, new int[]{i});
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z;
    }

    @Override // defpackage.DialogInterfaceOnCancelListenerC0256fc, defpackage.ComponentCallbacksC0760tf
    public final void G(Bundle bundle) {
        super.G(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.r0);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.s0);
        com.google.android.material.datepicker.a.b bVar = new com.google.android.material.datepicker.a.b(this.u0);
        com.google.android.material.datepicker.c<S> cVar = this.w0;
        C0660qm c0660qm = cVar == null ? null : cVar.c0;
        if (c0660qm != null) {
            bVar.c = Long.valueOf(c0660qm.g);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", bVar.e);
        C0660qm c0660qmM = C0660qm.m(bVar.a);
        C0660qm c0660qmM2 = C0660qm.m(bVar.b);
        com.google.android.material.datepicker.a.c cVar2 = (com.google.android.material.datepicker.a.c) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l = bVar.c;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new com.google.android.material.datepicker.a(c0660qmM, c0660qmM2, cVar2, l != null ? C0660qm.m(l.longValue()) : null, bVar.d));
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.v0);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.x0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.y0);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.B0);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.C0);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.D0);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.E0);
    }

    @Override // defpackage.DialogInterfaceOnCancelListenerC0256fc, defpackage.ComponentCallbacksC0760tf
    public final void H() {
        C0509mf uy;
        C0509mf uy2;
        super.H();
        Dialog dialog = this.i0;
        if (dialog == null) {
            throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
        }
        Window window = dialog.getWindow();
        if (this.z0) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.I0);
            if (!this.K0) {
                View viewFindViewById = Z().findViewById(2131296556);
                Integer numValueOf = viewFindViewById.getBackground() instanceof ColorDrawable ? Integer.valueOf(((ColorDrawable) viewFindViewById.getBackground()).getColor()) : null;
                int i = Build.VERSION.SDK_INT;
                if (i >= 21) {
                    boolean z = false;
                    boolean z2 = numValueOf == null || numValueOf.intValue() == 0;
                    int iH = Vi.h(window.getContext(), R.attr.colorBackground, -16777216);
                    if (z2) {
                        numValueOf = Integer.valueOf(iH);
                    }
                    if (i >= 30) {
                        Ny.a(window, false);
                    } else if (i >= 16) {
                        My.a(window, false);
                    }
                    int iD = i < 23 ? C0826v9.d(Vi.h(window.getContext(), R.attr.statusBarColor, -16777216), 128) : 0;
                    int iD2 = i < 27 ? C0826v9.d(Vi.h(window.getContext(), R.attr.navigationBarColor, -16777216), 128) : 0;
                    window.setStatusBarColor(iD);
                    window.setNavigationBarColor(iD2);
                    boolean z3 = Vi.k(iD) || (iD == 0 && Vi.k(numValueOf.intValue()));
                    window.getDecorView();
                    int i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 30) {
                        uy = new Xy(window);
                    } else if (i2 >= 26) {
                        uy = new Wy(window);
                    } else if (i2 >= 23) {
                        uy = new Vy(window);
                    } else {
                        uy = i2 >= 20 ? new Uy(window) : new C0509mf();
                    }
                    uy.B(z3);
                    boolean zK = Vi.k(iH);
                    if (Vi.k(iD2) || (iD2 == 0 && zK)) {
                        z = true;
                    }
                    window.getDecorView();
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 30) {
                        uy2 = new Xy(window);
                    } else if (i3 >= 26) {
                        uy2 = new Wy(window);
                    } else if (i3 >= 23) {
                        uy2 = new Vy(window);
                    } else {
                        uy2 = i3 >= 20 ? new Uy(window) : new C0509mf();
                    }
                    uy2.A(z);
                }
                Fx.M(viewFindViewById, new C0372il(viewFindViewById, viewFindViewById.getLayoutParams().height, viewFindViewById.getPaddingTop()));
                this.K0 = true;
            }
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = m().getDimensionPixelOffset(2131165800);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.I0, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            View decorView = window.getDecorView();
            Dialog dialog2 = this.i0;
            if (dialog2 == null) {
                throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
            }
            decorView.setOnTouchListener(new ViewOnTouchListenerC0440ki(dialog2, rect));
        }
        l0();
    }

    @Override // defpackage.DialogInterfaceOnCancelListenerC0256fc, defpackage.ComponentCallbacksC0760tf
    public final void I() {
        this.t0.X.clear();
        super.I();
    }

    @Override // defpackage.DialogInterfaceOnCancelListenerC0256fc
    public final Dialog g0() {
        Context contextY = Y();
        Y();
        int iC = this.r0;
        if (iC == 0) {
            iC = i0().c();
        }
        Dialog dialog = new Dialog(contextY, iC);
        Context context = dialog.getContext();
        this.z0 = k0(context, R.attr.windowFullscreen);
        int i = Sk.c(2130968869, context, d.class.getCanonicalName()).data;
        C0551nl c0551nl = new C0551nl(context, null, 2130969340, 2131887162);
        this.I0 = c0551nl;
        c0551nl.j(context);
        this.I0.l(ColorStateList.valueOf(i));
        this.I0.k(Fx.g(dialog.getWindow().getDecorView()));
        return dialog;
    }

    public final InterfaceC0327hb<S> i0() {
        if (this.s0 == null) {
            this.s0 = (InterfaceC0327hb) this.g.getParcelable("DATE_SELECTOR_KEY");
        }
        return this.s0;
    }

    public final void l0() {
        Y();
        int iC = this.r0;
        if (iC == 0) {
            iC = i0().c();
        }
        InterfaceC0327hb<S> interfaceC0327hbI0 = i0();
        com.google.android.material.datepicker.a aVar = this.u0;
        AbstractC0363ib abstractC0363ib = this.v0;
        C0587ol cVar = new com.google.android.material.datepicker.c<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", iC);
        bundle.putParcelable("GRID_SELECTOR_KEY", interfaceC0327hbI0);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", abstractC0363ib);
        bundle.putParcelable("CURRENT_MONTH_KEY", aVar.e);
        cVar.c0(bundle);
        this.w0 = cVar;
        boolean z = this.H0.e;
        if (z) {
            InterfaceC0327hb<S> interfaceC0327hbI1 = i0();
            com.google.android.material.datepicker.a aVar2 = this.u0;
            C0587ol c0587ol = new C0587ol();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("THEME_RES_ID_KEY", iC);
            bundle2.putParcelable("DATE_SELECTOR_KEY", interfaceC0327hbI1);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar2);
            c0587ol.c0(bundle2);
            cVar = c0587ol;
        }
        this.t0 = cVar;
        this.F0.setText((z && m().getConfiguration().orientation == 2) ? this.M0 : this.L0);
        InterfaceC0327hb<S> interfaceC0327hbI2 = i0();
        i();
        String strB = interfaceC0327hbI2.b();
        TextView textView = this.G0;
        InterfaceC0327hb<S> interfaceC0327hbI3 = i0();
        Y();
        textView.setContentDescription(interfaceC0327hbI3.g());
        this.G0.setText(strB);
        i iVarH = h();
        iVarH.getClass();
        androidx.fragment.app.a aVar3 = new androidx.fragment.app.a(iVarH);
        aVar3.d(2131296662, this.t0, null);
        if (aVar3.g) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        aVar3.h = false;
        aVar3.q.t(aVar3, false);
        this.t0.f0(new C0044d());
    }

    public final void m0(CheckableImageButton checkableImageButton) {
        this.H0.setContentDescription(this.H0.e ? checkableImageButton.getContext().getString(2131820880) : checkableImageButton.getContext().getString(2131820882));
    }

    @Override // defpackage.DialogInterfaceOnCancelListenerC0256fc, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.p0.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
    }

    @Override // defpackage.DialogInterfaceOnCancelListenerC0256fc, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.q0.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) this.H;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // defpackage.DialogInterfaceOnCancelListenerC0256fc, defpackage.ComponentCallbacksC0760tf
    public final void v(Bundle bundle) {
        super.v(bundle);
        if (bundle == null) {
            bundle = this.g;
        }
        this.r0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.s0 = (InterfaceC0327hb) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.u0 = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.v0 = (AbstractC0363ib) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.x0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.y0 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.A0 = bundle.getInt("INPUT_MODE_KEY");
        this.B0 = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.C0 = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.D0 = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.E0 = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        CharSequence text = this.y0;
        if (text == null) {
            text = Y().getResources().getText(this.x0);
        }
        this.L0 = text;
        if (text != null) {
            CharSequence[] charSequenceArrSplit = TextUtils.split(String.valueOf(text), "\n");
            if (charSequenceArrSplit.length > 1) {
                text = charSequenceArrSplit[0];
            }
        } else {
            text = null;
        }
        this.M0 = text;
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final View x(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.z0 ? 2131492971 : 2131492970, viewGroup);
        Context context = viewInflate.getContext();
        AbstractC0363ib abstractC0363ib = this.v0;
        if (abstractC0363ib != null) {
            abstractC0363ib.getClass();
        }
        if (this.z0) {
            viewInflate.findViewById(2131296662).setLayoutParams(new LinearLayout.LayoutParams(j0(context), -2));
        } else {
            viewInflate.findViewById(2131296663).setLayoutParams(new LinearLayout.LayoutParams(j0(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(2131296674);
        this.G0 = textView;
        Fx.H(textView, 1);
        this.H0 = (CheckableImageButton) viewInflate.findViewById(2131296676);
        this.F0 = (TextView) viewInflate.findViewById(2131296680);
        this.H0.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.H0;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, C0548ni.s(context, 2131230913));
        stateListDrawable.addState(new int[0], C0548ni.s(context, 2131230915));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.H0.setChecked(this.A0 != 0);
        Fx.G(this.H0, null);
        m0(this.H0);
        this.H0.setOnClickListener(new ViewOnClickListenerC0407jl(this));
        this.J0 = (Button) viewInflate.findViewById(2131296456);
        if (i0().f()) {
            this.J0.setEnabled(true);
        } else {
            this.J0.setEnabled(false);
        }
        this.J0.setTag("CONFIRM_BUTTON_TAG");
        CharSequence charSequence = this.C0;
        if (charSequence != null) {
            this.J0.setText(charSequence);
        } else {
            int i = this.B0;
            if (i != 0) {
                this.J0.setText(i);
            }
        }
        this.J0.setOnClickListener(new a());
        Fx.G(this.J0, new b());
        Button button = (Button) viewInflate.findViewById(2131296429);
        button.setTag("CANCEL_BUTTON_TAG");
        CharSequence charSequence2 = this.E0;
        if (charSequence2 != null) {
            button.setText(charSequence2);
        } else {
            int i2 = this.D0;
            if (i2 != 0) {
                button.setText(i2);
            }
        }
        button.setOnClickListener(new c());
        return viewInflate;
    }
}
