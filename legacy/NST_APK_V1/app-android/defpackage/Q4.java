package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.provider.Settings;
import ru.playsoftware.j2meloader.bubble.BubbleService;

/* JADX INFO: compiled from: BubbleController.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Q4 {
    public static volatile boolean a;

    public static void a(Context context) {
        Intent action = new Intent(context.getApplicationContext(), (Class<?>) BubbleService.class).setAction("ru.playsoftware.j2meloader.bubble.HIDE");
        int i = BubbleService.m;
        try {
            context.getApplicationContext().startService(action);
        } catch (Exception unused) {
        }
    }

    public static void b(Context context) {
        if (R4.c(context).getBoolean("pref_bubble_enable", false)) {
            if (Build.VERSION.SDK_INT < 23 || Settings.canDrawOverlays(context)) {
                Intent action = new Intent(context.getApplicationContext(), (Class<?>) BubbleService.class).setAction("ru.playsoftware.j2meloader.bubble.SHOW");
                int i = BubbleService.m;
                try {
                    context.getApplicationContext().startService(action);
                } catch (Exception unused) {
                }
            }
        }
    }
}
