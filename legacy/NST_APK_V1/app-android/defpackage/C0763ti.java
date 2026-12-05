package defpackage;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.d;

/* JADX INFO: renamed from: ti, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InstallerDialog.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0763ti extends DialogInterfaceOnCancelListenerC0256fc {
    public final O9 n0 = new O9(0);
    public W2 o0;
    public Button p0;
    public Button q0;
    public Button r0;
    public F2 s0;
    public d t0;
    public C0391j5 u0;
    public final C0832vf v0;

    public C0763ti() {
        this.v0 = (C0832vf) V(Be.i() ? new L0(2) : new M0(2), new C0656qi(this));
    }

    public static C0763ti l0(Uri uri) {
        C0763ti c0763ti = new C0763ti();
        Bundle bundle = new Bundle();
        bundle.putParcelable("InstallerDialog.uri", uri);
        c0763ti.c0(bundle);
        c0763ti.d0 = false;
        Dialog dialog = c0763ti.i0;
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        return c0763ti;
    }

    @Override // defpackage.DialogInterfaceOnCancelListenerC0256fc, defpackage.ComponentCallbacksC0760tf
    public final void H() {
        super.H();
        if (this.s0 != null) {
            return;
        }
        this.p0 = this.t0.e(-1);
        this.q0 = this.t0.e(-2);
        this.r0 = this.t0.e(-3);
        this.p0.setVisibility(8);
        this.q0.setVisibility(8);
        this.r0.setVisibility(8);
        Bundle bundleX = X();
        Uri uri = (Uri) bundleX.getParcelable("InstallerDialog.uri");
        if (uri != null) {
            k0(uri, null);
            return;
        }
        this.s0 = new F2(bundleX.getInt("InstallerDialog.id"), W().getApplication(), this.o0);
        this.q0.setOnClickListener(new ViewOnClickListenerC0584oi(this, 0));
        F2 f2 = this.s0;
        f2.getClass();
        Vs vsA = new Ss(new S2(13, f2)).d(Wr.b).a(C0603p1.a());
        C0899xa c0899xa = new C0899xa(new C0656qi(this), new S2(14, this));
        vsA.b(c0899xa);
        this.n0.a(c0899xa);
    }

    @Override // defpackage.DialogInterfaceOnCancelListenerC0256fc
    public final Dialog g0() {
        View viewInflate = LayoutInflater.from(i()).inflate(2131492918, (ViewGroup) null, false);
        int i = 2131296587;
        ProgressBar progressBar = (ProgressBar) Vi.f(2131296587, viewInflate);
        if (progressBar != null) {
            i = 2131296588;
            TextView textView = (TextView) Vi.f(2131296588, viewInflate);
            if (textView != null) {
                this.u0 = new C0391j5((LinearLayout) viewInflate, progressBar, textView);
                d.a aVar = new d.a(W(), this.c0);
                AlertController.b bVar = aVar.a;
                bVar.c = 2131689473;
                aVar.i((LinearLayout) this.u0.a);
                bVar.e = "MIDlet installer";
                bVar.g = "";
                bVar.n = false;
                aVar.f(2131820759, null);
                aVar.d(R.string.cancel, null);
                bVar.l = bVar.a.getText(2131820596);
                bVar.m = null;
                d dVarA = aVar.a();
                this.t0 = dVarA;
                return dVarA;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    public final void i0() {
        Ub ub = this.s0.g;
        System.currentTimeMillis();
        this.s0.getClass();
        d dVar = this.t0;
        SpannableStringBuilder spannableStringBuilderB = ub.b(W());
        AlertController alertController = dVar.f;
        alertController.f = spannableStringBuilderB;
        TextView textView = alertController.F;
        if (textView != null) {
            textView.setText(spannableStringBuilderB);
        }
        ((TextView) this.u0.c).setText(2131820720);
        ((ProgressBar) this.u0.b).setVisibility(0);
        ((TextView) this.u0.c).setVisibility(0);
        this.p0.setVisibility(8);
        this.q0.setVisibility(8);
        this.r0.setVisibility(8);
        F2 f2 = this.s0;
        f2.getClass();
        Vs vsA = new Ss(new R2(12, f2)).d(Wr.c).a(C0603p1.a());
        C0899xa c0899xa = new C0899xa(new C0656qi(this), new S2(14, this));
        vsA.b(c0899xa);
        this.n0.a(c0899xa);
    }

    public final void j0() {
        ((ProgressBar) this.u0.b).setVisibility(8);
        ((TextView) this.u0.c).setVisibility(8);
    }

    public final void k0(Uri uri, String str) {
        this.s0 = new F2(str, uri, W().getApplication(), this.o0);
        this.q0.setOnClickListener(new ViewOnClickListenerC0620pi(this, 1));
        F2 f2 = this.s0;
        f2.getClass();
        Vs vsA = new Ss(new S2(13, f2)).d(Wr.b).a(C0603p1.a());
        C0899xa c0899xa = new C0899xa(new C0656qi(this), new S2(14, this));
        vsA.b(c0899xa);
        this.n0.a(c0899xa);
    }

    @Override // defpackage.DialogInterfaceOnCancelListenerC0256fc, defpackage.ComponentCallbacksC0760tf
    public final void t(Context context) {
        super.t(context);
        this.o0 = ((L2) new Rx(W()).a(L2.class)).e;
    }

    @Override // defpackage.DialogInterfaceOnCancelListenerC0256fc, defpackage.ComponentCallbacksC0760tf
    public final void v(Bundle bundle) {
        super.v(bundle);
        if (bundle != null) {
            f0(true, false);
        }
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final void y() {
        this.n0.c();
        this.F = true;
    }

    @Override // defpackage.DialogInterfaceOnCancelListenerC0256fc, defpackage.ComponentCallbacksC0760tf
    public final void z() {
        super.z();
        this.u0 = null;
    }
}
