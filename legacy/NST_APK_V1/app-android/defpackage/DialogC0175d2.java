package defpackage;

import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.d;

/* JADX INFO: renamed from: d2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatDialog.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class DialogC0175d2 extends N9 implements O1 {
    public U1 d;
    public final C0139c2 e;

    /* JADX WARN: Type inference failed for: r2v2, types: [c2] */
    public DialogC0175d2(ContextThemeWrapper contextThemeWrapper, int i) {
        int i2;
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(2130968963, typedValue, true);
            i2 = typedValue.resourceId;
        } else {
            i2 = i;
        }
        super(contextThemeWrapper, i2);
        final d dVar = (d) this;
        this.e = new C0585oj.a() { // from class: c2
            @Override // defpackage.C0585oj.a
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return dVar.d(keyEvent);
            }
        };
        T1 t1C = c();
        if (i == 0) {
            TypedValue typedValue2 = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(2130968963, typedValue2, true);
            i = typedValue2.resourceId;
        }
        ((U1) t1C).V = i;
        t1C.p();
    }

    @Override // android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        c().c(view, layoutParams);
    }

    public final T1 c() {
        if (this.d == null) {
            O2.a aVar = T1.b;
            this.d = new U1(getContext(), getWindow(), this, this);
        }
        return this.d;
    }

    public final boolean d(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        c().q();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return C0585oj.b(this.e, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public final <T extends View> T findViewById(int i) {
        return (T) c().f(i);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        c().m();
    }

    @Override // defpackage.N9, android.app.Dialog
    public void onCreate(Bundle bundle) {
        c().l();
        super.onCreate(bundle);
        c().p();
    }

    @Override // defpackage.N9, android.app.Dialog
    public final void onStop() {
        super.onStop();
        c().u();
    }

    @Override // defpackage.O1
    public final AbstractC0889x0 onWindowStartingSupportActionMode(AbstractC0889x0.a aVar) {
        return null;
    }

    @Override // android.app.Dialog
    public final void setContentView(int i) {
        c().x(i);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        c().D(charSequence);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view) {
        c().y(view);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        c().z(view, layoutParams);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i) {
        super.setTitle(i);
        c().D(getContext().getString(i));
    }

    @Override // defpackage.O1
    public final void onSupportActionModeFinished(AbstractC0889x0 abstractC0889x0) {
    }

    @Override // defpackage.O1
    public final void onSupportActionModeStarted(AbstractC0889x0 abstractC0889x0) {
    }
}
