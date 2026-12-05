package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import defpackage.C0556nq;
import defpackage.C0947ym;
import defpackage.ComponentCallbacksC0760tf;
import defpackage.DialogInterfaceOnCancelListenerC0256fc;
import defpackage.Nw;
import defpackage.Tj;
import defpackage.Yc;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class DialogPreference extends Preference {
    public final CharSequence O;
    public final String P;
    public final Drawable Q;
    public final String R;
    public final String S;
    public final int T;

    public interface a {
        Preference a(String str);
    }

    public DialogPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0556nq.c, i, 0);
        String string = typedArrayObtainStyledAttributes.getString(9);
        string = string == null ? typedArrayObtainStyledAttributes.getString(0) : string;
        this.O = string;
        if (string == null) {
            this.O = this.i;
        }
        String string2 = typedArrayObtainStyledAttributes.getString(8);
        this.P = string2 == null ? typedArrayObtainStyledAttributes.getString(1) : string2;
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(6);
        this.Q = drawable == null ? typedArrayObtainStyledAttributes.getDrawable(2) : drawable;
        String string3 = typedArrayObtainStyledAttributes.getString(11);
        this.R = string3 == null ? typedArrayObtainStyledAttributes.getString(3) : string3;
        String string4 = typedArrayObtainStyledAttributes.getString(10);
        this.S = string4 == null ? typedArrayObtainStyledAttributes.getString(4) : string4;
        this.T = typedArrayObtainStyledAttributes.getResourceId(7, typedArrayObtainStyledAttributes.getResourceId(5, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public void m() {
        DialogInterfaceOnCancelListenerC0256fc c0947ym;
        e.a aVar = this.c.i;
        if (aVar != null) {
            b bVar = (b) aVar;
            boolean zA = false;
            for (ComponentCallbacksC0760tf componentCallbacksC0760tf = bVar; !zA && componentCallbacksC0760tf != null; componentCallbacksC0760tf = componentCallbacksC0760tf.v) {
                if (componentCallbacksC0760tf instanceof b.d) {
                    zA = ((b.d) componentCallbacksC0760tf).a();
                }
            }
            if (!zA && (bVar.i() instanceof b.d)) {
                zA = ((b.d) bVar.i()).a();
            }
            if (!zA && (bVar.g() instanceof b.d)) {
                zA = ((b.d) bVar.g()).a();
            }
            if (!zA && bVar.l().x("androidx.preference.PreferenceFragment.DIALOG") == null) {
                if (this instanceof EditTextPreference) {
                    c0947ym = new Yc();
                    Bundle bundle = new Bundle(1);
                    bundle.putString("key", this.m);
                    c0947ym.c0(bundle);
                } else if (this instanceof ListPreference) {
                    c0947ym = new Tj();
                    Bundle bundle2 = new Bundle(1);
                    bundle2.putString("key", this.m);
                    c0947ym.c0(bundle2);
                } else {
                    if (!(this instanceof MultiSelectListPreference)) {
                        throw new IllegalArgumentException("Cannot display dialog for an unknown Preference type: " + getClass().getSimpleName() + ". Make sure to implement onPreferenceDisplayDialog() to handle displaying a custom dialog for this Preference.");
                    }
                    c0947ym = new C0947ym();
                    Bundle bundle3 = new Bundle(1);
                    bundle3.putString("key", this.m);
                    c0947ym.c0(bundle3);
                }
                c0947ym.d0(bVar);
                c0947ym.h0(bVar.l(), "androidx.preference.PreferenceFragment.DIALOG");
            }
        }
    }

    public DialogPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, Nw.a(context, 2130968961, R.attr.dialogPreferenceStyle));
    }
}
