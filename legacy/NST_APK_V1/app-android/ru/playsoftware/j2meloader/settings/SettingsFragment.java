package ru.playsoftware.j2meloader.settings;

import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.provider.DocumentsContract;
import androidx.preference.Preference;
import androidx.preference.b;
import androidx.preference.c;
import defpackage.C0666qs;
import defpackage.C0832vf;
import defpackage.M0;
import defpackage.S2;
import defpackage.X9;
import java.io.File;
import ru.playsoftware.j2meloader.config.ProfilesActivity;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class SettingsFragment extends b {
    public Preference f0;
    public final C0832vf g0 = (C0832vf) V(new M0(1), new C0666qs(this));

    @Override // androidx.preference.b
    public final void g0() {
        f0(2132017154);
        a("pref_default_settings").n = new Intent(W(), (Class<?>) ProfilesActivity.class);
        Preference preferenceA = a("emulator_dir");
        this.f0 = preferenceA;
        preferenceA.v(X9.b);
        this.f0.g = new S2(21, this);
        if (Build.VERSION.SDK_INT >= 28) {
            Preference preferenceA2 = a("pref_add_cutout_area");
            if (!preferenceA2.x) {
                preferenceA2.x = true;
                Preference.c cVar = preferenceA2.H;
                if (cVar != null) {
                    c cVar2 = (c) cVar;
                    Handler handler = cVar2.g;
                    c.a aVar = cVar2.h;
                    handler.removeCallbacks(aVar);
                    handler.post(aVar);
                }
            }
        }
        Preference preferenceA3 = a("pref_bubble_screen");
        if (preferenceA3 != null) {
            preferenceA3.g = new C0666qs(this);
        }
    }

    public final Intent h0(String str) {
        String str2 = Y().getPackageName() + ".documentProvider";
        String absolutePath = new File(X9.b).getAbsolutePath();
        Intent intent = new Intent(str);
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setData(DocumentsContract.buildRootUri(str2, absolutePath));
        intent.addFlags(194);
        return intent;
    }
}
