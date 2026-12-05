package defpackage;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.appcompat.app.e;

/* JADX INFO: renamed from: q4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseActivity.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
@SuppressLint({"Registered"})
public class ActivityC0642q4 extends e {
    @Override // defpackage.ActivityC0868wf, androidx.activity.ComponentActivity, defpackage.M9, android.app.Activity
    public void onCreate(Bundle bundle) {
        if (androidx.preference.e.a(getApplicationContext()).getBoolean("pref_black_background", false)) {
            setTheme(2131886748);
        }
        if (getSupportActionBar() != null) {
            getSupportActionBar().o(getResources().getDisplayMetrics().density * 2.0f);
        }
        super.onCreate(bundle);
    }
}
