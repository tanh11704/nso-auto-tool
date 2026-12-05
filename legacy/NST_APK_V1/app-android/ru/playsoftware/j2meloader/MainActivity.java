package ru.playsoftware.j2meloader;

import android.R;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.ViewConfiguration;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.d;
import androidx.fragment.app.a;
import androidx.fragment.app.i;
import androidx.preference.e;
import defpackage.ActivityC0642q4;
import defpackage.Be;
import defpackage.C0211e3;
import defpackage.C0763ti;
import defpackage.DialogInterfaceOnClickListenerC0105b3;
import defpackage.DialogInterfaceOnClickListenerC0945yk;
import defpackage.DialogInterfaceOnClickListenerC0981zk;
import defpackage.L2;
import defpackage.M0;
import defpackage.N0;
import defpackage.R2;
import defpackage.Rx;
import defpackage.S2;
import defpackage.Sn;
import defpackage.Tg;
import defpackage.W2;
import defpackage.W4;
import defpackage.X9;
import java.io.File;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class MainActivity extends ActivityC0642q4 {
    public static final String[] g = {"android.permission.WRITE_EXTERNAL_STORAGE"};
    public final N0<String[]> b = registerForActivityResult(new M0(0), new S2(15, this));
    public final N0<String> c = registerForActivityResult(new M0(1), new R2(13, this));
    public SharedPreferences d;
    public L2 e;
    public boolean f;

    public final void h(String str) {
        d.a aVar = new d.a(this);
        aVar.h(2131820732);
        AlertController.b bVar = aVar.a;
        bVar.n = false;
        bVar.g = getString(2131820725, str);
        aVar.d(2131820739, new DialogInterfaceOnClickListenerC0945yk(this, 1));
        aVar.f(2131820716, new DialogInterfaceOnClickListenerC0981zk(this, 1));
        aVar.j();
    }

    public final void i(File file) {
        String absolutePath = file.getAbsolutePath();
        if (!Be.h(file)) {
            h(absolutePath);
        } else {
            this.d.edit().putString("emulator_dir", absolutePath).apply();
            Sn.c(this);
        }
    }

    public final boolean j() {
        String str = X9.b;
        File file = new File(str);
        if (file.isDirectory() && file.canWrite()) {
            Be.h(file);
            W2 w2 = this.e.e;
            if (w2.h == null) {
                w2.a(X9.b);
            }
            return true;
        }
        if (file.exists() || file.getParentFile() == null || !file.getParentFile().isDirectory() || !file.getParentFile().canWrite()) {
            h(str);
            return false;
        }
        String str2 = X9.b;
        String string = getString(2131820712);
        String string2 = getString(2131820647, str2, string);
        d.a aVar = new d.a(this);
        aVar.h(R.string.dialog_alert_title);
        AlertController.b bVar = aVar.a;
        bVar.n = false;
        bVar.g = string2;
        aVar.f(2131820724, new W4(this, 1, str2));
        DialogInterfaceOnClickListenerC0105b3 dialogInterfaceOnClickListenerC0105b3 = new DialogInterfaceOnClickListenerC0105b3(this, 4, str2);
        bVar.l = string;
        bVar.m = dialogInterfaceOnClickListenerC0105b3;
        aVar.d(2131820739, new DialogInterfaceOnClickListenerC0945yk(this, 2));
        aVar.j();
        return false;
    }

    @Override // defpackage.ActivityC0868wf, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 42821 && Sn.e) {
            Sn.e = false;
            Sn.a = 3;
            Sn.a(this);
        }
    }

    @Override // defpackage.ActivityC0642q4, defpackage.ActivityC0868wf, androidx.activity.ComponentActivity, defpackage.M9, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131492895);
        Tg.e(getApplicationContext(), false);
        if (Be.i()) {
            this.f = true;
            this.b.a(g);
        }
        this.e = (L2) new Rx(this).a(L2.class);
        Uri uri = null;
        if (bundle == null) {
            Intent intent = getIntent();
            Uri data = (intent.getFlags() & 1048576) == 0 ? intent.getData() : null;
            C0211e3 c0211e3 = new C0211e3();
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("appUri", data);
            c0211e3.c0(bundle2);
            i supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            a aVar = new a(supportFragmentManager);
            aVar.d(2131296458, c0211e3, null);
            aVar.f(false);
            uri = data;
        }
        SharedPreferences sharedPreferences = getSharedPreferences(e.b(this), 0);
        this.d = sharedPreferences;
        if (!sharedPreferences.contains("pref_actionbar_switch")) {
            this.d.edit().putBoolean("pref_actionbar_switch", !ViewConfiguration.get(this).hasPermanentMenuKey()).apply();
        }
        if (uri == null) {
            Sn.b(this);
        }
        setVolumeControlStream(3);
    }

    @Override // androidx.appcompat.app.e, defpackage.ActivityC0868wf, android.app.Activity
    public final void onDestroy() {
        Sn.a = 1;
        Sn.b = false;
        Sn.c = false;
        Sn.d = false;
        Sn.e = false;
        Sn.f = false;
        super.onDestroy();
    }

    @Override // defpackage.ActivityC0868wf, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Uri data = intent.getData();
        if (data != null) {
            C0763ti.l0(data).h0(getSupportFragmentManager(), "installer");
        } else {
            if (this.f) {
                return;
            }
            Sn.b(this);
        }
    }

    @Override // defpackage.ActivityC0868wf, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.f) {
            return;
        }
        if (Sn.b) {
            Sn.b = false;
            Sn.a(this);
        } else {
            if (Sn.d || Sn.e || Sn.a != 3) {
                return;
            }
            Sn.f = false;
            Sn.a = 1;
        }
    }
}
