package androidx.preference;

import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.TextView;
import androidx.appcompat.app.AlertController;
import defpackage.DialogInterfaceOnCancelListenerC0256fc;
import defpackage.Ux;
import defpackage.Yc;

/* JADX INFO: compiled from: PreferenceDialogFragmentCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class a extends DialogInterfaceOnCancelListenerC0256fc implements DialogInterface.OnClickListener {
    public DialogPreference n0;
    public CharSequence o0;
    public CharSequence p0;
    public CharSequence q0;
    public CharSequence r0;
    public int s0;
    public BitmapDrawable t0;
    public int u0;

    /* JADX INFO: renamed from: androidx.preference.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PreferenceDialogFragmentCompat.java */
    public static class C0033a {
        public static void a(Window window) {
            window.getDecorView().getWindowInsetsController().show(WindowInsets.Type.ime());
        }
    }

    @Override // defpackage.DialogInterfaceOnCancelListenerC0256fc, defpackage.ComponentCallbacksC0760tf
    public void G(Bundle bundle) {
        super.G(bundle);
        bundle.putCharSequence("PreferenceDialogFragment.title", this.o0);
        bundle.putCharSequence("PreferenceDialogFragment.positiveText", this.p0);
        bundle.putCharSequence("PreferenceDialogFragment.negativeText", this.q0);
        bundle.putCharSequence("PreferenceDialogFragment.message", this.r0);
        bundle.putInt("PreferenceDialogFragment.layout", this.s0);
        BitmapDrawable bitmapDrawable = this.t0;
        if (bitmapDrawable != null) {
            bundle.putParcelable("PreferenceDialogFragment.icon", bitmapDrawable.getBitmap());
        }
    }

    @Override // defpackage.DialogInterfaceOnCancelListenerC0256fc
    public final Dialog g0() {
        this.u0 = -2;
        androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(Y());
        CharSequence charSequence = this.o0;
        AlertController.b bVar = aVar.a;
        bVar.e = charSequence;
        bVar.d = this.t0;
        aVar.g(this.p0, this);
        aVar.e(this.q0, this);
        Y();
        int i = this.s0;
        View viewInflate = i != 0 ? j().inflate(i, (ViewGroup) null) : null;
        if (viewInflate != null) {
            j0(viewInflate);
            aVar.i(viewInflate);
        } else {
            bVar.g = this.r0;
        }
        l0(aVar);
        androidx.appcompat.app.d dVarA = aVar.a();
        if (this instanceof Yc) {
            Window window = dVarA.getWindow();
            if (Build.VERSION.SDK_INT >= 30) {
                C0033a.a(window);
            } else {
                m0();
            }
        }
        return dVarA;
    }

    public final DialogPreference i0() {
        if (this.n0 == null) {
            this.n0 = (DialogPreference) ((DialogPreference.a) p()).a(X().getString("key"));
        }
        return this.n0;
    }

    public void j0(View view) {
        int i;
        View viewFindViewById = view.findViewById(R.id.message);
        if (viewFindViewById != null) {
            CharSequence charSequence = this.r0;
            if (TextUtils.isEmpty(charSequence)) {
                i = 8;
            } else {
                if (viewFindViewById instanceof TextView) {
                    ((TextView) viewFindViewById).setText(charSequence);
                }
                i = 0;
            }
            if (viewFindViewById.getVisibility() != i) {
                viewFindViewById.setVisibility(i);
            }
        }
    }

    public abstract void k0(boolean z);

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.u0 = i;
    }

    @Override // defpackage.DialogInterfaceOnCancelListenerC0256fc, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        k0(this.u0 == -1);
    }

    @Override // defpackage.DialogInterfaceOnCancelListenerC0256fc, defpackage.ComponentCallbacksC0760tf
    public void v(Bundle bundle) {
        super.v(bundle);
        Ux uxP = p();
        if (!(uxP instanceof DialogPreference.a)) {
            throw new IllegalStateException("Target fragment must implement TargetFragment interface");
        }
        DialogPreference.a aVar = (DialogPreference.a) uxP;
        String string = X().getString("key");
        if (bundle != null) {
            this.o0 = bundle.getCharSequence("PreferenceDialogFragment.title");
            this.p0 = bundle.getCharSequence("PreferenceDialogFragment.positiveText");
            this.q0 = bundle.getCharSequence("PreferenceDialogFragment.negativeText");
            this.r0 = bundle.getCharSequence("PreferenceDialogFragment.message");
            this.s0 = bundle.getInt("PreferenceDialogFragment.layout", 0);
            Bitmap bitmap = (Bitmap) bundle.getParcelable("PreferenceDialogFragment.icon");
            if (bitmap != null) {
                this.t0 = new BitmapDrawable(m(), bitmap);
                return;
            }
            return;
        }
        DialogPreference dialogPreference = (DialogPreference) aVar.a(string);
        this.n0 = dialogPreference;
        this.o0 = dialogPreference.O;
        this.p0 = dialogPreference.R;
        this.q0 = dialogPreference.S;
        this.r0 = dialogPreference.P;
        this.s0 = dialogPreference.T;
        Drawable drawable = dialogPreference.Q;
        if (drawable == null || (drawable instanceof BitmapDrawable)) {
            this.t0 = (BitmapDrawable) drawable;
            return;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        this.t0 = new BitmapDrawable(m(), bitmapCreateBitmap);
    }

    public void m0() {
    }

    public void l0(androidx.appcompat.app.d.a aVar) {
    }
}
