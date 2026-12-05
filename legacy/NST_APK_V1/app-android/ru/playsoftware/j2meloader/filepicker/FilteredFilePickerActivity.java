package ru.playsoftware.j2meloader.filepicker;

import android.os.Bundle;
import defpackage.De;
import defpackage.r;
import java.io.File;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class FilteredFilePickerActivity extends r<File> {
    public De h;

    @Override // defpackage.r
    public final De h(String str, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        De de = new De();
        this.h = de;
        if (i == 3 && z) {
            throw new IllegalArgumentException("MODE_NEW_FILE does not support 'allowMultiple'");
        }
        if (z4 && z) {
            throw new IllegalArgumentException("'singleClick' can not be used with 'allowMultiple'");
        }
        Bundle bundle = de.g;
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (str != null) {
            bundle.putString("KEY_START_PATH", str);
        }
        bundle.putBoolean("KEY_ALLOW_DIR_CREATE", z2);
        bundle.putBoolean("KEY_ALLOW_MULTIPLE", z);
        bundle.putBoolean("KEY_ALLOW_EXISTING_FILE", z3);
        bundle.putBoolean("KEY_SINGLE_CLICK", z4);
        bundle.putInt("KEY_MODE", i);
        de.c0(bundle);
        return this.h;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        De de = this.h;
        if (de != null) {
            de.getClass();
            if (!De.q0.empty()) {
                this.h.q0();
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // defpackage.r, defpackage.ActivityC0868wf, androidx.activity.ComponentActivity, defpackage.M9, android.app.Activity
    public final void onCreate(Bundle bundle) {
        setTheme(2131886371);
        super.onCreate(bundle);
    }
}
