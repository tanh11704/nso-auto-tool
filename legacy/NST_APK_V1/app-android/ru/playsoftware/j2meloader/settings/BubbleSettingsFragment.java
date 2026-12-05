package ru.playsoftware.j2meloader.settings;

import android.content.Intent;
import android.content.SharedPreferences;
import androidx.preference.Preference;
import androidx.preference.SwitchPreferenceCompat;
import androidx.preference.b;
import defpackage.ActivityC0868wf;
import defpackage.C0832vf;
import defpackage.L0;
import defpackage.R4;
import defpackage.T4;
import defpackage.U4;
import ru.playsoftware.j2meloader.bubble.BubbleService;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class BubbleSettingsFragment extends b implements SharedPreferences.OnSharedPreferenceChangeListener {
    public final C0832vf f0 = (C0832vf) V(new L0(0), new T4(this));
    public final C0832vf g0 = (C0832vf) V(new L0(1), new U4(this));

    @Override // defpackage.ComponentCallbacksC0760tf
    public final void D() {
        this.F = true;
        this.Y.e().unregisterOnSharedPreferenceChangeListener(this);
    }

    @Override // defpackage.ComponentCallbacksC0760tf
    public final void F() {
        this.F = true;
        this.Y.e().registerOnSharedPreferenceChangeListener(this);
    }

    @Override // androidx.preference.b
    public final void g0() {
        f0(2132017152);
        Preference preferenceA = a("pref_bubble_custom_icon");
        if (preferenceA != null) {
            preferenceA.g = new T4(this);
        }
        SwitchPreferenceCompat switchPreferenceCompat = (SwitchPreferenceCompat) a("pref_bubble_enable");
        if (switchPreferenceCompat != null) {
            switchPreferenceCompat.f = new U4(this);
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        ActivityC0868wf activityC0868wfG;
        if (str == null || "pref_bubble_enable".equals(str) || (activityC0868wfG = g()) == null || !R4.c(activityC0868wfG).getBoolean("pref_bubble_enable", false)) {
            return;
        }
        Intent action = new Intent(activityC0868wfG.getApplicationContext(), (Class<?>) BubbleService.class).setAction("ru.playsoftware.j2meloader.bubble.REFRESH_STYLE");
        int i = BubbleService.m;
        try {
            activityC0868wfG.getApplicationContext().startService(action);
        } catch (Exception unused) {
        }
    }
}
