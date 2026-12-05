package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Environment;
import androidx.preference.e;
import java.io.File;
import javax.microedition.shell.MicroActivity;
import javax.microedition.util.ContextHolder;
import ru.playsoftware.j2meloader.config.ConfigActivity;

/* JADX INFO: compiled from: Config.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class X9 {
    public static final String a;
    public static String b;
    public static String c;
    public static String d;
    public static String e;
    public static String f;

    static {
        SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: V9
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                if (str.equals("emulator_dir")) {
                    X9.c(sharedPreferences.getString(str, X9.b));
                }
            }
        };
        Context appContext = ContextHolder.getAppContext();
        String string = appContext.getString(2131820650);
        a = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES) + "/" + string;
        SharedPreferences sharedPreferences = appContext.getSharedPreferences(e.b(appContext), 0);
        String path = appContext.getExternalFilesDir(null).getPath();
        if (path == null) {
            path = Environment.getExternalStorageDirectory() + "/" + string;
        }
        c(path);
        sharedPreferences.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    public static String a() {
        if (!Be.i()) {
            return Yt.d(new StringBuilder(), b, "/fs/e/");
        }
        return Environment.getExternalStorageDirectory().getPath() + "/";
    }

    public static String b() {
        return Yt.d(new StringBuilder(), b, "/fs/c/");
    }

    public static void c(String str) {
        b = str;
        c = Yt.d(new StringBuilder(), b, "/data/");
        d = Yt.d(new StringBuilder(), b, "/configs/");
        e = Yt.d(new StringBuilder(), b, "/templates/");
        f = Yt.d(new StringBuilder(), b, "/converted/");
    }

    public static void d(Context context, String str, String str2, boolean z, String str3) {
        File file = new File(str2);
        StringBuilder sbI = Wn.i(file.getParentFile().getParent(), "/configs/");
        sbI.append(file.getName());
        File file2 = new File(sbI.toString());
        if (z || !file2.exists()) {
            Intent intent = new Intent("config.edit", Uri.parse(str2), context, ConfigActivity.class);
            intent.putExtra("midletName", str);
            intent.putExtra("startArguments", str3);
            context.startActivity(intent);
            return;
        }
        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str2), context, MicroActivity.class);
        intent2.putExtra("midletName", str);
        intent2.putExtra("startArguments", str3);
        context.startActivity(intent2);
    }
}
