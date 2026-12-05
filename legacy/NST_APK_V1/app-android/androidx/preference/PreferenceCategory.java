package androidx.preference;

import android.R;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.TextView;
import defpackage.C0447kp;
import defpackage.Da;
import defpackage.Nw;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class PreferenceCategory extends PreferenceGroup {
    public PreferenceCategory(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, Nw.a(context, 2130969502, R.attr.preferenceCategoryStyle), 0);
    }

    @Override // androidx.preference.Preference
    public final boolean g() {
        return false;
    }

    @Override // androidx.preference.Preference
    public final void l(C0447kp c0447kp) {
        TextView textView;
        super.l(c0447kp);
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            c0447kp.b.setAccessibilityHeading(true);
            return;
        }
        if (i < 21) {
            TypedValue typedValue = new TypedValue();
            Context context = this.b;
            if (context.getTheme().resolveAttribute(2130968824, typedValue, true) && (textView = (TextView) c0447kp.s(R.id.title)) != null) {
                if (textView.getCurrentTextColor() != Da.b(context, 2131100378)) {
                    return;
                }
                textView.setTextColor(typedValue.data);
            }
        }
    }

    @Override // androidx.preference.Preference
    public final boolean w() {
        return !super.g();
    }
}
