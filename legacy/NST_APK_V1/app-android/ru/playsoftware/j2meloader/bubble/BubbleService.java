package ru.playsoftware.j2meloader.bubble;

import android.app.Service;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.WindowManager;
import android.widget.Toast;
import defpackage.Fw;
import defpackage.P5;
import defpackage.Q4;
import defpackage.R4;
import defpackage.S4;
import defpackage.V0;
import defpackage.Y4;
import defpackage.Yt;
import defpackage.Z4;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class BubbleService extends Service {
    public static final /* synthetic */ int m = 0;
    public WindowManager b;
    public Z4 c;
    public WindowManager.LayoutParams d;
    public c e;
    public S4 f;
    public final Handler g = new Handler(Looper.getMainLooper());
    public boolean h;
    public Y4 i;
    public WindowManager.LayoutParams j;
    public int k;
    public int l;

    public interface a {
    }

    public final void a() {
        int color;
        int iV;
        int iA;
        Z4 z4 = this.c;
        if (z4 == null) {
            return;
        }
        int iD = z4.d(R4.a(52, this, "pref_bubble_size_dp"));
        if (iD != z4.f) {
            z4.h = 0;
            z4.i = null;
        }
        z4.f = iD;
        z4.b.setTextSize(0, iD * 0.38f);
        z4.requestLayout();
        Z4 z5 = this.c;
        int iA2 = R4.a(85, this, "pref_bubble_opacity");
        if (iA2 < 10) {
            iA2 = 10;
        }
        if (iA2 > 100) {
            iA2 = 100;
        }
        z5.setAlpha(iA2 / 100.0f);
        Z4 z6 = this.c;
        try {
            color = Color.parseColor(R4.c(this).getString("pref_bubble_glow_color", "#00E5FF"));
        } catch (Exception unused) {
            color = -16718337;
        }
        z6.g = color;
        if (z6.e == 3) {
            z6.c(3);
        }
        Z4 z7 = this.c;
        try {
            iV = P5.v(R4.c(this).getString("pref_bubble_style", "ROUND"));
        } catch (Exception unused2) {
            iV = 2;
        }
        z7.c(iV);
        Z4 z8 = this.c;
        try {
            iA = V0.A(R4.c(this).getString("pref_bubble_icon_source", "BUBBLE_LOGO"));
        } catch (Exception unused3) {
            iA = 1;
        }
        int i = Fw.b().b;
        z8.b(iA, i != 0 ? Yt.e(i) : "·");
    }

    public final void b() {
        WindowManager windowManager;
        WindowManager windowManager2;
        S4 s4 = this.f;
        if (s4 != null) {
            this.g.removeCallbacks(s4);
            this.f = null;
        }
        c cVar = this.e;
        if (cVar != null) {
            Handler handler = cVar.h;
            handler.removeCallbacks(cVar.r);
            handler.removeCallbacks(cVar.s);
            cVar.a();
            this.e = null;
        }
        Z4 z4 = this.c;
        if (z4 != null && (windowManager2 = this.b) != null && this.h) {
            try {
                windowManager2.removeView(z4);
            } catch (Throwable unused) {
            }
        }
        this.c = null;
        this.d = null;
        this.h = false;
        Q4.a = false;
        Y4 y4 = this.i;
        if (y4 != null && (windowManager = this.b) != null) {
            try {
                windowManager.removeView(y4);
            } catch (Throwable unused2) {
            }
        }
        this.i = null;
        this.j = null;
    }

    public final void c() {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int sizePx = this.c.getSizePx();
        WindowManager.LayoutParams layoutParams = this.d;
        layoutParams.x = Math.max(0, Math.min(layoutParams.x, displayMetrics.widthPixels - sizePx));
        WindowManager.LayoutParams layoutParams2 = this.d;
        layoutParams2.y = Math.max(0, Math.min(layoutParams2.y, displayMetrics.heightPixels - sizePx));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6, types: [S4, java.lang.Runnable] */
    public final void d() {
        final int iZ;
        S4 s4 = this.f;
        Handler handler = this.g;
        if (s4 != null) {
            handler.removeCallbacks(s4);
            this.f = null;
        }
        try {
            iZ = V0.z(R4.c(this).getString("pref_bubble_autohide_mode", "FADE"));
        } catch (Exception unused) {
            iZ = 2;
        }
        int iA = R4.a(3000, this, "pref_bubble_autohide_ms");
        int iA2 = R4.a(85, this, "pref_bubble_opacity");
        if (iA2 < 10) {
            iA2 = 10;
        }
        if (iA2 > 100) {
            iA2 = 100;
        }
        final float f = iA2 / 100.0f;
        Z4 z4 = this.c;
        if (z4 != null) {
            z4.animate().alpha(f).setDuration(150L).start();
        }
        if (iZ == 1 || iA <= 0) {
            return;
        }
        ?? r4 = new Runnable() { // from class: S4
            @Override // java.lang.Runnable
            public final void run() {
                Z4 z5 = this.b.c;
                if (z5 == null) {
                    return;
                }
                if (iZ == 3) {
                    z5.animate().alpha(0.0f).setDuration(250L).start();
                } else {
                    z5.animate().alpha(f * 0.3f).setDuration(250L).start();
                }
            }
        };
        this.f = r4;
        handler.postDelayed(r4, iA);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!this.h || this.c == null || this.d == null || this.b == null) {
            return;
        }
        c();
        try {
            this.b.updateViewLayout(this.c, this.d);
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        b();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        int iA;
        int i3;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 23 && !Settings.canDrawOverlays(this)) {
            Toast.makeText(this, 2131820683, 1).show();
            stopSelf();
            return 2;
        }
        if (!R4.c(this).getBoolean("pref_bubble_enable", false)) {
            stopSelf();
            return 2;
        }
        if (R4.c(this).getBoolean("pref_bubble_only_when_treo", true) && !Fw.b().c()) {
            stopSelf();
            return 2;
        }
        String action = intent != null ? intent.getAction() : null;
        if ("ru.playsoftware.j2meloader.bubble.HIDE".equals(action)) {
            b();
            stopSelf();
            return 2;
        }
        if (!this.h) {
            if (!"ru.playsoftware.j2meloader.bubble.SHOW".equals(action)) {
                stopSelf();
                return 2;
            }
            WindowManager windowManager = (WindowManager) getSystemService("window");
            this.b = windowManager;
            if (windowManager == null) {
                Log.w("BubbleService", "no WindowManager");
                stopSelf();
            } else {
                this.c = new Z4(this);
                a();
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, i4 >= 26 ? 2038 : 2002, 808, -3);
                layoutParams.gravity = 8388659;
                this.d = layoutParams;
                SharedPreferences sharedPreferencesC = R4.c(this);
                int[] iArr = {sharedPreferencesC.getInt("pref_bubble_pos_x", -1), sharedPreferencesC.getInt("pref_bubble_pos_y", -1)};
                int i5 = iArr[0];
                if (i5 < 0 || (i3 = iArr[1]) < 0) {
                    DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
                    this.d.x = displayMetrics.widthPixels - this.c.getSizePx();
                    this.d.y = (int) (displayMetrics.density * 80.0f);
                } else {
                    WindowManager.LayoutParams layoutParams2 = this.d;
                    layoutParams2.x = i5;
                    layoutParams2.y = i3;
                }
                c();
                c cVar = new c(this, this.c, this.d, this.b, new ru.playsoftware.j2meloader.bubble.a(this));
                this.e = cVar;
                this.c.setOnTouchListener(cVar);
                try {
                    this.b.addView(this.c, this.d);
                    this.h = true;
                    Q4.a = true;
                    d();
                } catch (Throwable th) {
                    Log.e("BubbleService", "addView failed", th);
                    Toast.makeText(this, 2131820672, 1).show();
                    this.c = null;
                    this.d = null;
                    this.e = null;
                    Q4.a = false;
                    stopSelf();
                }
            }
        }
        if ("ru.playsoftware.j2meloader.bubble.UPDATE_MODE".equals(action)) {
            String stringExtra = intent.getStringExtra("mode_label");
            if (stringExtra == null) {
                int i6 = Fw.b().b;
                stringExtra = i6 != 0 ? Yt.e(i6) : "·";
            }
            Z4 z4 = this.c;
            if (z4 != null) {
                try {
                    iA = V0.A(R4.c(this).getString("pref_bubble_icon_source", "BUBBLE_LOGO"));
                } catch (Exception unused) {
                    iA = 1;
                }
                z4.b(iA, stringExtra);
            }
        } else if ("ru.playsoftware.j2meloader.bubble.REFRESH_STYLE".equals(action)) {
            a();
        }
        return 1;
    }
}
