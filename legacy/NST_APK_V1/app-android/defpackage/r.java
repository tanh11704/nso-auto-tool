package defpackage;

import android.annotation.TargetApi;
import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.appcompat.app.e;
import androidx.fragment.app.a;
import androidx.fragment.app.i;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: AbstractFilePickerActivity.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class r<T> extends e implements AbstractC0708s.h {
    public String b = null;
    public int c = 0;
    public boolean d = false;
    public boolean e = false;
    public boolean f = true;
    public boolean g = false;

    @Override // defpackage.AbstractC0708s.h
    @TargetApi(16)
    public final void b(ArrayList arrayList) {
        Intent intent = new Intent();
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        ArrayList<String> arrayList2 = new ArrayList<>();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Uri) it.next()).toString());
        }
        intent.putStringArrayListExtra("nononsense.intent.PATHS", arrayList2);
        if (Build.VERSION.SDK_INT >= 16) {
            Iterator it2 = arrayList.iterator();
            ClipData clipData = null;
            while (it2.hasNext()) {
                Uri uri = (Uri) it2.next();
                if (clipData == null) {
                    clipData = new ClipData("Paths", new String[0], new ClipData.Item(uri));
                } else {
                    clipData.addItem(new ClipData.Item(uri));
                }
            }
            intent.setClipData(clipData);
        }
        setResult(-1, intent);
        finish();
    }

    @Override // defpackage.AbstractC0708s.h
    public final void c() {
        setResult(0);
        finish();
    }

    @Override // defpackage.AbstractC0708s.h
    public final void d(Uri uri) {
        Intent intent = new Intent();
        intent.setData(uri);
        setResult(-1, intent);
        finish();
    }

    public abstract De h(String str, int i, boolean z, boolean z2, boolean z3, boolean z4);

    @Override // defpackage.ActivityC0868wf, androidx.activity.ComponentActivity, defpackage.M9, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(2131492981);
        Intent intent = getIntent();
        if (intent != null) {
            this.b = intent.getStringExtra("nononsense.intent.START_PATH");
            this.c = intent.getIntExtra("nononsense.intent.MODE", this.c);
            this.d = intent.getBooleanExtra("nononsense.intent.ALLOW_CREATE_DIR", this.d);
            this.e = intent.getBooleanExtra("android.intent.extra.ALLOW_MULTIPLE", this.e);
            this.f = intent.getBooleanExtra("android.intent.extra.ALLOW_EXISTING_FILE", this.f);
            this.g = intent.getBooleanExtra("nononsense.intent.SINGLE_CLICK", this.g);
        }
        setResult(0);
    }

    @Override // defpackage.ActivityC0868wf, android.app.Activity
    public final void onResume() {
        super.onResume();
        i supportFragmentManager = getSupportFragmentManager();
        ComponentCallbacksC0760tf componentCallbacksC0760tfX = supportFragmentManager.x("filepicker_fragment");
        if (componentCallbacksC0760tfX == null) {
            componentCallbacksC0760tfX = h(this.b, this.c, this.e, this.d, this.f, this.g);
        }
        if (componentCallbacksC0760tfX != null) {
            a aVar = new a(supportFragmentManager);
            aVar.d(2131296553, componentCallbacksC0760tfX, "filepicker_fragment");
            aVar.f(false);
        }
    }

    @Override // androidx.activity.ComponentActivity, defpackage.M9, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.putString("WORKAROUND_FOR_BUG_19917_KEY", "WORKAROUND_FOR_BUG_19917_VALUE");
        super.onSaveInstanceState(bundle);
    }
}
