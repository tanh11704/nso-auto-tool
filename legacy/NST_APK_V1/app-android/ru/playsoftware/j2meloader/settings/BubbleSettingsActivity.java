package ru.playsoftware.j2meloader.settings;

import android.os.Bundle;
import android.view.MenuItem;
import defpackage.AbstractC0709s0;
import defpackage.ActivityC0642q4;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class BubbleSettingsActivity extends ActivityC0642q4 {
    @Override // defpackage.ActivityC0642q4, defpackage.ActivityC0868wf, androidx.activity.ComponentActivity, defpackage.M9, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131492892);
        AbstractC0709s0 supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.n(true);
        }
        setTitle(2131820705);
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        finish();
        return true;
    }
}
