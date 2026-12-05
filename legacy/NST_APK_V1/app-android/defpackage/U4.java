package defpackage;

import android.os.Build;
import android.provider.Settings;
import android.widget.Toast;
import androidx.preference.Preference;
import androidx.preference.SwitchPreferenceCompat;
import ru.playsoftware.j2meloader.settings.BubbleSettingsFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class U4 implements Preference.d, J0 {
    public final /* synthetic */ BubbleSettingsFragment b;

    public /* synthetic */ U4(BubbleSettingsFragment bubbleSettingsFragment) {
        this.b = bubbleSettingsFragment;
    }

    @Override // defpackage.J0
    public void b(Object obj) {
        BubbleSettingsFragment bubbleSettingsFragment = this.b;
        ActivityC0868wf activityC0868wfG = bubbleSettingsFragment.g();
        if (activityC0868wfG == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 23 || !Settings.canDrawOverlays(activityC0868wfG)) {
            Toast.makeText(activityC0868wfG, 2131820683, 0).show();
            return;
        }
        R4.b(activityC0868wfG);
        SwitchPreferenceCompat switchPreferenceCompat = (SwitchPreferenceCompat) bubbleSettingsFragment.a("pref_bubble_enable");
        if (switchPreferenceCompat != null) {
            switchPreferenceCompat.z(true);
        }
        Q4.b(activityC0868wfG);
    }
}
