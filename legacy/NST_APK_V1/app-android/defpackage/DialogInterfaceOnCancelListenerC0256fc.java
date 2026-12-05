package defpackage;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.i;
import androidx.fragment.app.i.m;
import androidx.fragment.app.l;

/* JADX INFO: renamed from: fc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogFragment.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class DialogInterfaceOnCancelListenerC0256fc extends ComponentCallbacksC0760tf implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public Handler X;
    public boolean g0;
    public Dialog i0;
    public boolean j0;
    public boolean k0;
    public boolean l0;
    public final a Y = new a();
    public final b Z = new b();
    public final c a0 = new c();
    public int b0 = 0;
    public int c0 = 0;
    public boolean d0 = true;
    public boolean e0 = true;
    public int f0 = -1;
    public final d h0 = new d();
    public boolean m0 = false;

    /* JADX INFO: renamed from: fc$a */
    /* JADX INFO: compiled from: DialogFragment.java */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        @SuppressLint({"SyntheticAccessor"})
        public final void run() {
            DialogInterfaceOnCancelListenerC0256fc dialogInterfaceOnCancelListenerC0256fc = DialogInterfaceOnCancelListenerC0256fc.this;
            dialogInterfaceOnCancelListenerC0256fc.a0.onDismiss(dialogInterfaceOnCancelListenerC0256fc.i0);
        }
    }

    /* JADX INFO: renamed from: fc$b */
    /* JADX INFO: compiled from: DialogFragment.java */
    public class b implements DialogInterface.OnCancelListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        @SuppressLint({"SyntheticAccessor"})
        public final void onCancel(DialogInterface dialogInterface) {
            DialogInterfaceOnCancelListenerC0256fc dialogInterfaceOnCancelListenerC0256fc = DialogInterfaceOnCancelListenerC0256fc.this;
            Dialog dialog = dialogInterfaceOnCancelListenerC0256fc.i0;
            if (dialog != null) {
                dialogInterfaceOnCancelListenerC0256fc.onCancel(dialog);
            }
        }
    }

    /* JADX INFO: renamed from: fc$c */
    /* JADX INFO: compiled from: DialogFragment.java */
    public class c implements DialogInterface.OnDismissListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        @SuppressLint({"SyntheticAccessor"})
        public final void onDismiss(DialogInterface dialogInterface) {
            DialogInterfaceOnCancelListenerC0256fc dialogInterfaceOnCancelListenerC0256fc = DialogInterfaceOnCancelListenerC0256fc.this;
            Dialog dialog = dialogInterfaceOnCancelListenerC0256fc.i0;
            if (dialog != null) {
                dialogInterfaceOnCancelListenerC0256fc.onDismiss(dialog);
            }
        }
    }

    /* JADX INFO: renamed from: fc$d */
    /* JADX INFO: compiled from: DialogFragment.java */
    public class d implements Gn<Cj> {
        public d() {
        }

        @Override // defpackage.Gn
        @SuppressLint({"SyntheticAccessor"})
        public final void a(Cj cj) {
            if (cj != null) {
                DialogInterfaceOnCancelListenerC0256fc dialogInterfaceOnCancelListenerC0256fc = DialogInterfaceOnCancelListenerC0256fc.this;
                if (dialogInterfaceOnCancelListenerC0256fc.e0) {
                    View viewZ = dialogInterfaceOnCancelListenerC0256fc.Z();
                    if (viewZ.getParent() != null) {
                        throw new IllegalStateException("DialogFragment can not be attached to a container view");
                    }
                    if (dialogInterfaceOnCancelListenerC0256fc.i0 != null) {
                        if (Log.isLoggable("FragmentManager", 3)) {
                            V0.u(dialogInterfaceOnCancelListenerC0256fc.i0);
                        }
                        dialogInterfaceOnCancelListenerC0256fc.i0.setContentView(viewZ);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: fc$e */
    /* JADX INFO: compiled from: DialogFragment.java */
    public class e extends AbstractC0713s4 {
        public final /* synthetic */ AbstractC0713s4 c;

        public e(ComponentCallbacksC0760tf.a aVar) {
            this.c = aVar;
        }

        @Override // defpackage.AbstractC0713s4
        public final View f(int i) {
            AbstractC0713s4 abstractC0713s4 = this.c;
            if (abstractC0713s4.i()) {
                return abstractC0713s4.f(i);
            }
            Dialog dialog = DialogInterfaceOnCancelListenerC0256fc.this.i0;
            if (dialog != null) {
                return dialog.findViewById(i);
            }
            return null;
        }

        @Override // defpackage.AbstractC0713s4
        public final boolean i() {
            return this.c.i() || DialogInterfaceOnCancelListenerC0256fc.this.m0;
        }
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final void A() {
        this.F = true;
        if (!this.l0 && !this.k0) {
            this.k0 = true;
        }
        this.R.i(this.h0);
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final LayoutInflater B(Bundle bundle) {
        LayoutInflater layoutInflaterB = super.B(bundle);
        boolean z = this.e0;
        if (!z || this.g0) {
            if (Log.isLoggable("FragmentManager", 2)) {
                toString();
            }
            return layoutInflaterB;
        }
        if (z && !this.m0) {
            try {
                this.g0 = true;
                Dialog dialogG0 = g0();
                this.i0 = dialogG0;
                if (this.e0) {
                    int i = this.b0;
                    if (i == 1 || i == 2) {
                        dialogG0.requestWindowFeature(1);
                    } else if (i == 3) {
                        Window window = dialogG0.getWindow();
                        if (window != null) {
                            window.addFlags(24);
                        }
                        dialogG0.requestWindowFeature(1);
                    }
                    Context contextI = i();
                    if (contextI instanceof Activity) {
                        this.i0.setOwnerActivity((Activity) contextI);
                    }
                    this.i0.setCancelable(this.d0);
                    this.i0.setOnCancelListener(this.Z);
                    this.i0.setOnDismissListener(this.a0);
                    this.m0 = true;
                } else {
                    this.i0 = null;
                }
                this.g0 = false;
            } catch (Throwable th) {
                this.g0 = false;
                throw th;
            }
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            toString();
        }
        Dialog dialog = this.i0;
        return dialog != null ? layoutInflaterB.cloneInContext(dialog.getContext()) : layoutInflaterB;
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public void G(Bundle bundle) {
        Dialog dialog = this.i0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i = this.b0;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.c0;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.d0;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.e0;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.f0;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public void H() {
        this.F = true;
        Dialog dialog = this.i0;
        if (dialog != null) {
            this.j0 = false;
            dialog.show();
            View decorView = this.i0.getWindow().getDecorView();
            decorView.setTag(2131296932, this);
            decorView.setTag(2131296935, this);
            decorView.setTag(2131296934, this);
        }
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public void I() {
        this.F = true;
        Dialog dialog = this.i0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final void K(Bundle bundle) {
        Bundle bundle2;
        this.F = true;
        if (this.i0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.i0.onRestoreInstanceState(bundle2);
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final void N(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.N(layoutInflater, viewGroup, bundle);
        if (this.H != null || this.i0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.i0.onRestoreInstanceState(bundle2);
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final AbstractC0713s4 d() {
        return new e(new ComponentCallbacksC0760tf.a());
    }

    public final void f0(boolean z, boolean z2) {
        if (this.k0) {
            return;
        }
        this.k0 = true;
        this.l0 = false;
        Dialog dialog = this.i0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.i0.dismiss();
            if (!z2) {
                if (Looper.myLooper() == this.X.getLooper()) {
                    onDismiss(this.i0);
                } else {
                    this.X.post(this.Y);
                }
            }
        }
        this.j0 = true;
        if (this.f0 >= 0) {
            i iVarL = l();
            int i = this.f0;
            if (i < 0) {
                throw new IllegalArgumentException(Yt.c(i, "Bad id: "));
            }
            iVarL.q(iVarL.new m(i), false);
            this.f0 = -1;
            return;
        }
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(l());
        i iVar = this.s;
        if (iVar != null && iVar != aVar.q) {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + toString() + " is already attached to a FragmentManager.");
        }
        aVar.b(new l.a(3, this));
        if (z) {
            aVar.f(true);
        } else {
            aVar.f(false);
        }
    }

    public Dialog g0() {
        if (Log.isLoggable("FragmentManager", 3)) {
            toString();
        }
        return new Dialog(Y(), this.c0);
    }

    public final void h0(i iVar, String str) {
        this.k0 = false;
        this.l0 = true;
        iVar.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(iVar);
        aVar.c(0, this, str, 1);
        aVar.f(false);
    }

    public void onDismiss(DialogInterface dialogInterface) {
        if (this.j0) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            toString();
        }
        f0(true, true);
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public void t(Context context) {
        super.t(context);
        this.R.f(this.h0);
        if (this.l0) {
            return;
        }
        this.k0 = false;
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public void v(Bundle bundle) {
        super.v(bundle);
        this.X = new Handler();
        this.e0 = this.x == 0;
        if (bundle != null) {
            this.b0 = bundle.getInt("android:style", 0);
            this.c0 = bundle.getInt("android:theme", 0);
            this.d0 = bundle.getBoolean("android:cancelable", true);
            this.e0 = bundle.getBoolean("android:showsDialog", this.e0);
            this.f0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public void z() {
        this.F = true;
        Dialog dialog = this.i0;
        if (dialog != null) {
            this.j0 = true;
            dialog.setOnDismissListener(null);
            this.i0.dismiss();
            if (!this.k0) {
                onDismiss(this.i0);
            }
            this.i0 = null;
            this.m0 = false;
        }
    }

    public void onCancel(DialogInterface dialogInterface) {
    }
}
