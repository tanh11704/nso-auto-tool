package ru.playsoftware.j2meloader.keepalive;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import android.os.SystemClock;
import androidx.preference.e;
import defpackage.C0481ln;
import defpackage.C0800uj;
import defpackage.Fw;
import defpackage.P5;
import defpackage.R4;
import defpackage.RunnableC0240ew;
import defpackage.Tg;
import defpackage.Yt;
import javax.microedition.pim.RepeatRule;
import javax.microedition.shell.MicroActivity;
import ru.playsoftware.j2meloader.bubble.BubbleService;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class TreoOnlineService extends Service {
    public PowerManager.WakeLock b;
    public WifiManager.WifiLock c;
    public WifiManager.MulticastLock d;
    public int e = 1;
    public long f;
    public boolean g;

    public final Notification a() {
        int i;
        int i2;
        Tg tgA = Tg.a(this);
        long jElapsedRealtime = (SystemClock.elapsedRealtime() - this.f) / 60000;
        int iS = P5.s(this.e);
        if (iS != 1) {
            i = iS != 2 ? 2131821060 : 2131821061;
        } else {
            i = 2131821062;
        }
        String string = getString(2131821066, getString(i), Long.valueOf(jElapsedRealtime));
        C0481ln.b bVar = new C0481ln.b(this, (tgA == Tg.STEALTH || tgA == Tg.NINJA) ? "nst_treo_min" : "nst_treo");
        bVar.n.icon = 2131230900;
        bVar.e = C0481ln.b.c(getString(2131821071));
        bVar.f = C0481ln.b.c(string);
        bVar.d(2);
        bVar.i = false;
        bVar.d(8);
        int iOrdinal = tgA.ordinal();
        if (iOrdinal != 1) {
            i2 = (iOrdinal == 2 || iOrdinal == 3) ? -2 : 0;
        } else {
            i2 = -1;
        }
        bVar.h = i2;
        Intent intentA = C0800uj.a(this);
        if (intentA == null) {
            intentA = new Intent(this, (Class<?>) MicroActivity.class);
        }
        intentA.setAction("ru.playsoftware.j2meloader.treo.OPEN_GAME");
        intentA.addFlags(805437440);
        bVar.g = PendingIntent.getActivity(this, 0, intentA, Build.VERSION.SDK_INT >= 23 ? 201326592 : RepeatRule.NOVEMBER);
        bVar.a(getString(2131821050), b("ru.playsoftware.j2meloader.treo.STOP"));
        bVar.a(getString(2131821049), b("ru.playsoftware.j2meloader.treo.CYCLE_MODE"));
        return bVar.b();
    }

    public final PendingIntent b(String str) {
        Intent action = new Intent(this, (Class<?>) TreoOnlineService.class).setAction(str);
        int i = Build.VERSION.SDK_INT;
        int i2 = i >= 23 ? 201326592 : RepeatRule.NOVEMBER;
        return i >= 26 ? PendingIntent.getForegroundService(this, str.hashCode(), action, i2) : PendingIntent.getService(this, str.hashCode(), action, i2);
    }

    public final void c() {
        try {
            PowerManager.WakeLock wakeLock = this.b;
            if (wakeLock != null && wakeLock.isHeld()) {
                this.b.release();
            }
        } catch (Exception unused) {
        }
        try {
            WifiManager.WifiLock wifiLock = this.c;
            if (wifiLock != null && wifiLock.isHeld()) {
                this.c.release();
            }
        } catch (Exception unused2) {
        }
        try {
            WifiManager.MulticastLock multicastLock = this.d;
            if (multicastLock != null && multicastLock.isHeld()) {
                this.d.release();
            }
        } catch (Exception unused3) {
        }
        this.b = null;
        this.c = null;
        this.d = null;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        NotificationManager notificationManager;
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26 && (notificationManager = (NotificationManager) getSystemService("notification")) != null) {
            if (notificationManager.getNotificationChannel("nst_treo") == null) {
                NotificationChannel notificationChannel = new NotificationChannel("nst_treo", getString(2131821055), 2);
                notificationChannel.setShowBadge(false);
                notificationChannel.setSound(null, null);
                notificationChannel.enableVibration(false);
                notificationChannel.setDescription(getString(2131821054));
                notificationManager.createNotificationChannel(notificationChannel);
            }
            if (notificationManager.getNotificationChannel("nst_treo_min") == null) {
                NotificationChannel notificationChannel2 = new NotificationChannel("nst_treo_min", getString(2131821055), 1);
                notificationChannel2.setShowBadge(false);
                notificationChannel2.setSound(null, null);
                notificationChannel2.enableVibration(false);
                notificationChannel2.setDescription(getString(2131821054));
                notificationManager.createNotificationChannel(notificationChannel2);
            }
        }
        if (this.f == 0) {
            this.f = SystemClock.elapsedRealtime();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        c();
        Fw.b().d(0, false);
        super.onDestroy();
        Fw fwB = Fw.b();
        fwB.c.post(new RunnableC0240ew(2, fwB));
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        int iF;
        WifiManager wifiManager;
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        if (!this.g) {
            Notification notificationA = a();
            if (Build.VERSION.SDK_INT >= 29) {
                try {
                    startForeground(42818, notificationA, 1);
                } catch (Throwable unused) {
                    startForeground(42818, notificationA);
                }
            } else {
                startForeground(42818, notificationA);
            }
            this.g = true;
        }
        String action = intent != null ? intent.getAction() : null;
        if ("ru.playsoftware.j2meloader.treo.STOP".equals(action)) {
            c();
            Fw.b().d(0, false);
            if (Build.VERSION.SDK_INT >= 24) {
                stopForeground(1);
            } else {
                stopForeground(true);
            }
            stopSelf();
            return 2;
        }
        if ("ru.playsoftware.j2meloader.treo.CYCLE_MODE".equals(action)) {
            int i3 = this.e;
            if (i3 == 0) {
                throw null;
            }
            int i4 = P5.w(3)[(P5.s(i3) + 1) % P5.w(3).length];
            this.e = i4;
            if (i4 == 0) {
                throw null;
            }
            getSharedPreferences(e.b(this), 0).edit().putString("pref_treo_mode", Yt.e(i4)).apply();
        } else {
            try {
                iF = Yt.f(getSharedPreferences(e.b(this), 0).getString("pref_treo_mode", "LIGHT"));
            } catch (Exception unused2) {
                iF = 1;
            }
            this.e = iF;
        }
        c();
        PowerManager powerManager = (PowerManager) getSystemService("power");
        if (powerManager != null) {
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "NST:TreoCPU");
            this.b = wakeLockNewWakeLock;
            wakeLockNewWakeLock.setReferenceCounted(false);
            this.b.acquire();
        }
        if (this.e != 1 && (wifiManager = (WifiManager) getApplicationContext().getSystemService("wifi")) != null && (connectivityManager = (ConnectivityManager) getSystemService("connectivity")) != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected() && activeNetworkInfo.getType() == 1) {
            try {
                WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(this.e != 3 ? 1 : 3, "NST:TreoWifi");
                this.c = wifiLockCreateWifiLock;
                wifiLockCreateWifiLock.setReferenceCounted(false);
                this.c.acquire();
            } catch (Exception unused3) {
            }
            try {
                WifiManager.MulticastLock multicastLockCreateMulticastLock = wifiManager.createMulticastLock("NST:TreoMulticast");
                this.d = multicastLockCreateMulticastLock;
                multicastLockCreateMulticastLock.setReferenceCounted(false);
                this.d.acquire();
            } catch (Exception unused4) {
            }
        }
        Fw.b().d(this.e, true);
        try {
            startForeground(42818, a());
        } catch (Throwable unused5) {
            NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.notify(42818, a());
            }
        }
        Context applicationContext = getApplicationContext();
        int i5 = this.e;
        if (R4.c(applicationContext).getBoolean("pref_bubble_enable", false)) {
            Intent action2 = new Intent(applicationContext.getApplicationContext(), (Class<?>) BubbleService.class).setAction("ru.playsoftware.j2meloader.bubble.UPDATE_MODE");
            if (i5 != 0) {
                action2.putExtra("mode_label", Yt.e(i5));
            }
            try {
                applicationContext.getApplicationContext().startService(action2);
            } catch (Exception unused6) {
            }
        }
        return 1;
    }
}
