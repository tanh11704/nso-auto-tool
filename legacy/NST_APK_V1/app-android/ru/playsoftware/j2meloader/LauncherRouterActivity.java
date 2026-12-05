package ru.playsoftware.j2meloader;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import defpackage.V4;
import java.util.Iterator;
import java.util.List;
import javax.microedition.shell.MicroActivity;
import javax.microedition.shell.SessionProbe;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class LauncherRouterActivity extends Activity {
    public final Handler b = new Handler(Looper.getMainLooper());
    public boolean c;

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            LauncherRouterActivity launcherRouterActivity = LauncherRouterActivity.this;
            launcherRouterActivity.b.removeCallbacksAndMessages(null);
            if (getResultCode() != 1) {
                launcherRouterActivity.b();
                return;
            }
            Bundle resultExtras = getResultExtras(true);
            String string = resultExtras.getString(SessionProbe.EXTRA_PATH);
            String string2 = resultExtras.getString(SessionProbe.EXTRA_NAME);
            if (launcherRouterActivity.c) {
                return;
            }
            if (TextUtils.isEmpty(string)) {
                Log.w("NSTROUTER", ":midlet báo còn phiên nhưng thiếu đường dẫn, mở danh sách");
                launcherRouterActivity.b();
                return;
            }
            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(string), launcherRouterActivity.getApplicationContext(), MicroActivity.class);
            if (string2 == null) {
                string2 = "";
            }
            intent2.putExtra("midletName", string2);
            intent2.putExtra("restoreOnly", true);
            intent2.addFlags(537001984);
            try {
                launcherRouterActivity.startActivity(intent2);
                launcherRouterActivity.a();
            } catch (Exception e) {
                Log.w("NSTROUTER", "không mở được MicroActivity", e);
                launcherRouterActivity.b();
            }
        }
    }

    public final void a() {
        this.c = true;
        this.b.removeCallbacksAndMessages(null);
        finish();
        overridePendingTransition(0, 0);
    }

    public final void b() {
        if (this.c) {
            return;
        }
        startActivity(new Intent(this, (Class<?>) GameBootActivity.class));
        a();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityManager activityManager = (ActivityManager) getSystemService("activity");
        if (activityManager != null) {
            try {
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
                if (runningAppProcesses != null) {
                    String str = getPackageName() + ":midlet";
                    Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                    while (it.hasNext()) {
                        if (str.equals(it.next().processName)) {
                        }
                    }
                    b();
                    return;
                }
            } catch (Exception unused) {
            }
        }
        this.b.postDelayed(new V4(13, this), 800L);
        sendOrderedBroadcast(new Intent(SessionProbe.ACTION).setPackage(getPackageName()), null, new a(), null, 0, null, null);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        this.b.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}
