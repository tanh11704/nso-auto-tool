package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.preference.e;
import ru.playsoftware.j2meloader.keepalive.TreoOnlineService;

/* JADX INFO: compiled from: TreoController.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Fw {
    public static volatile Fw i;
    public volatile int a = 1;
    public volatile int b = 1;
    public final Handler c = new Handler(Looper.getMainLooper());
    public final V4 d = new V4(25, this);
    public final RunnableC0240ew e = new RunnableC0240ew(2, this);
    public a f;
    public Runnable g;
    public Context h;

    /* JADX INFO: compiled from: TreoController.java */
    public interface a {
        void a(boolean z);
    }

    public static Fw b() {
        if (i == null) {
            synchronized (Fw.class) {
                try {
                    if (i == null) {
                        i = new Fw();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return i;
    }

    public static void e(Context context, boolean z) {
        e.a(context.getApplicationContext()).edit().putBoolean("pref_treo_sticky_on", z).apply();
    }

    public final void a(boolean z) {
        this.c.removeCallbacks(this.d);
        if (z || this.a == 2) {
            this.a = z ? 3 : 5;
            a aVar = this.f;
            this.f = null;
            if (aVar != null) {
                aVar.a(z);
            }
        }
    }

    public final boolean c() {
        return this.a == 3;
    }

    public final void d(int i2, boolean z) {
        if (i2 != 0) {
            this.b = i2;
        }
        if (z) {
            a(true);
            return;
        }
        this.c.removeCallbacks(this.d);
        this.f = null;
        this.a = 1;
    }

    public final void f(Context context, a aVar) {
        this.h = context.getApplicationContext();
        if (this.a == 3) {
            aVar.a(true);
            return;
        }
        if (this.a == 2) {
            this.f = aVar;
            return;
        }
        this.a = 2;
        this.f = aVar;
        Intent intent = new Intent(this.h, (Class<?>) TreoOnlineService.class);
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                context.getApplicationContext().startForegroundService(intent);
            } else {
                context.getApplicationContext().startService(intent);
            }
            this.c.postDelayed(this.d, 5000L);
        } catch (Exception e) {
            Log.w("NSTTREO", "startForegroundService bị chặn", e);
            a(false);
        }
    }

    public final void g(Context context) {
        this.c.removeCallbacks(this.d);
        this.f = null;
        this.a = 4;
        Tg.a(context).c(context.getApplicationContext());
        Intent intent = new Intent(context.getApplicationContext(), (Class<?>) TreoOnlineService.class);
        intent.setAction("ru.playsoftware.j2meloader.treo.STOP");
        try {
            context.getApplicationContext().startService(intent);
        } catch (Exception unused) {
        }
        this.a = 1;
        Q4.a(context);
    }

    public final void h(Context context, Runnable runnable) {
        if (this.a == 1) {
            Tg.a(context).c(context.getApplicationContext());
            Q4.a(context);
            runnable.run();
        } else {
            this.g = runnable;
            g(context);
            this.c.postDelayed(this.e, 2000L);
        }
    }
}
