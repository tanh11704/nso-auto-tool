package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextUtils;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import androidx.preference.c;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: ExpandButton.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Ud extends Preference {
    public final long O;

    public Ud(Context context, ArrayList arrayList, long j) {
        super(context);
        this.F = 2131492923;
        Context context2 = this.b;
        Drawable drawableS = C0548ni.s(context2, 2131230870);
        if (this.l != drawableS) {
            this.l = drawableS;
            this.k = 0;
            h();
        }
        this.k = 2131230870;
        String string = context2.getString(2131820740);
        if (!TextUtils.equals(string, this.i)) {
            this.i = string;
            h();
        }
        if (999 != this.h) {
            this.h = 999;
            Preference.c cVar = this.H;
            if (cVar != null) {
                c cVar2 = (c) cVar;
                Handler handler = cVar2.g;
                c.a aVar = cVar2.h;
                handler.removeCallbacks(aVar);
                handler.post(aVar);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        CharSequence string2 = null;
        while (it.hasNext()) {
            Preference preference = (Preference) it.next();
            CharSequence charSequence = preference.i;
            boolean z = preference instanceof PreferenceGroup;
            if (z && !TextUtils.isEmpty(charSequence)) {
                arrayList2.add((PreferenceGroup) preference);
            }
            if (arrayList2.contains(preference.J)) {
                if (z) {
                    arrayList2.add((PreferenceGroup) preference);
                }
            } else if (!TextUtils.isEmpty(charSequence)) {
                string2 = string2 == null ? charSequence : this.b.getString(2131821047, string2, charSequence);
            }
        }
        v(string2);
        this.O = j + 1000000;
    }

    @Override // androidx.preference.Preference
    public final long d() {
        return this.O;
    }

    @Override // androidx.preference.Preference
    public final void l(C0447kp c0447kp) {
        super.l(c0447kp);
        c0447kp.x = false;
    }
}
