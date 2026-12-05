package defpackage;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* JADX INFO: renamed from: ol, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MaterialTextInputPicker.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0587ol<S> extends AbstractC0985zo<S> {
    public int Y;
    public InterfaceC0327hb<S> Z;
    public com.google.android.material.datepicker.a a0;

    /* JADX INFO: renamed from: ol$a */
    /* JADX INFO: compiled from: MaterialTextInputPicker.java */
    public class a extends Pn<S> {
        public a() {
        }

        @Override // defpackage.Pn
        public final void a(S s) {
            Iterator<Pn<S>> it = C0587ol.this.X.iterator();
            while (it.hasNext()) {
                it.next().a(s);
            }
        }
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final void G(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.Y);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.Z);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.a0);
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final void v(Bundle bundle) {
        super.v(bundle);
        if (bundle == null) {
            bundle = this.g;
        }
        this.Y = bundle.getInt("THEME_RES_ID_KEY");
        this.Z = (InterfaceC0327hb) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.a0 = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final View x(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.cloneInContext(new ContextThemeWrapper(i(), this.Y));
        InterfaceC0327hb<S> interfaceC0327hb = this.Z;
        new a();
        return interfaceC0327hb.j();
    }
}
