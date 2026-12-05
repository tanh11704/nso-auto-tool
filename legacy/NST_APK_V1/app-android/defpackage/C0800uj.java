package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import javax.microedition.shell.MicroActivity;

/* JADX INFO: renamed from: uj, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LastGame.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0800uj {
    public static Intent a(Context context) {
        SharedPreferences sharedPreferencesC = R4.c(context);
        String string = sharedPreferencesC.getString("pref_bubble_last_game_path", null);
        String string2 = sharedPreferencesC.getString("pref_bubble_last_game_name", "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(string), context.getApplicationContext(), MicroActivity.class);
        intent.putExtra("midletName", string2);
        intent.addFlags(805437440);
        return intent;
    }
}
