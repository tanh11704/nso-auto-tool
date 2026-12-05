package com.nokia.mid.ui;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.Aq;
import defpackage.C0446ko;
import defpackage.C0481ln;
import defpackage.C0625pn;
import java.util.ArrayList;
import java.util.Hashtable;
import javax.microedition.shell.MicroActivity;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class SoftNotificationImpl extends SoftNotification {
    static final int EVENT_ACCEPT = 1;
    static final int EVENT_DISMISS = 2;

    @SuppressLint({"StaticFieldLeak"})
    private static MicroActivity activity = null;
    private static int ids = 1;
    static Hashtable<Integer, SoftNotificationImpl> instanceMap;

    @SuppressLint({"StaticFieldLeak"})
    private static C0625pn notificationmgr;
    private Bitmap bitmap;
    private String groupText;
    private int id;
    private SoftNotificationListener[] listeners;
    private Notification notification;
    private SoftNotificationImpl old;
    private String softAction1;
    private String softAction2;
    private String text;

    static {
        try {
            MicroActivity activity2 = ContextHolder.getActivity();
            activity = activity2;
            notificationmgr = new C0625pn(activity2);
            instanceMap = new Hashtable<>();
        } catch (Exception unused) {
        }
    }

    public SoftNotificationImpl(int i) {
        initialize(i);
    }

    @Override // com.nokia.mid.ui.SoftNotification
    public int getId() {
        if (this.notification == null) {
            return -1;
        }
        return this.id;
    }

    public void initialize(int i) {
        this.id = i;
        this.listeners = new SoftNotificationListener[1];
        if (i != -1) {
            SoftNotificationImpl softNotificationImpl = instanceMap.get(Integer.valueOf(i));
            this.old = softNotificationImpl;
            this.notification = softNotificationImpl.notification;
        }
    }

    public void notificationCallback(int i) {
        synchronized (this.listeners) {
            try {
                SoftNotificationListener softNotificationListener = this.listeners[0];
                if (softNotificationListener != null) {
                    if (i == 1) {
                        softNotificationListener.notificationSelected(this);
                    } else if (i == 2) {
                        softNotificationListener.notificationDismissed(this);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.nokia.mid.ui.SoftNotification
    public void post() throws SoftNotificationException {
        NotificationChannel notificationChannel;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33 && !ContextHolder.requestPermission("android.permission.POST_NOTIFICATIONS")) {
            throw new SoftNotificationException();
        }
        try {
            if (this.id == -1) {
                int i2 = ids;
                ids = i2 + 1;
                this.id = i2;
            }
            instanceMap.put(Integer.valueOf(this.id), this);
            String appName = activity.getAppName();
            String lowerCase = appName.toLowerCase();
            if (i >= 26) {
                C0625pn c0625pn = notificationmgr;
                if (i >= 26) {
                    notificationChannel = c0625pn.b.getNotificationChannel(lowerCase);
                } else {
                    c0625pn.getClass();
                    notificationChannel = null;
                }
                if (notificationChannel == null) {
                    NotificationChannel notificationChannel2 = new NotificationChannel(lowerCase, appName, 3);
                    notificationChannel2.setDescription("MIDlet");
                    C0625pn c0625pn2 = notificationmgr;
                    if (i >= 26) {
                        c0625pn2.b.createNotificationChannel(notificationChannel2);
                    } else {
                        c0625pn2.getClass();
                    }
                }
            }
            C0481ln.b bVar = new C0481ln.b(activity, lowerCase);
            bVar.e = C0481ln.b.c(appName);
            String str = this.text;
            if (str != null) {
                bVar.f = C0481ln.b.c(str);
            }
            String str2 = this.groupText;
            if (str2 != null && i >= 21) {
                bVar.j = str2;
            }
            Bitmap bitmap = this.bitmap;
            if (bitmap == null || i < 23) {
                bVar.n.icon = 2131689473;
            } else {
                IconCompat iconCompat = new IconCompat(1);
                iconCompat.b = bitmap;
                bVar.o = iconCompat.f(bVar.a);
            }
            bVar.h = 0;
            bVar.d(16);
            int i3 = i >= 23 ? 67108864 : 0;
            Intent intent = new Intent(activity, (Class<?>) NotificationBroadcastReceiver.class);
            intent.putExtra("id", this.id);
            intent.putExtra("event", 1);
            PendingIntent broadcast = PendingIntent.getBroadcast(activity, (int) System.currentTimeMillis(), intent, i3);
            bVar.g = broadcast;
            String string = this.softAction1 != null ? this.softAction2 : activity.getString(2131821024);
            Bundle bundle = new Bundle();
            CharSequence charSequenceC = C0481ln.b.c(string);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            bVar.b.add(new C0481ln.a(null, charSequenceC, broadcast, bundle, arrayList2.isEmpty() ? null : (Aq[]) arrayList2.toArray(new Aq[arrayList2.size()]), arrayList.isEmpty() ? null : (Aq[]) arrayList.toArray(new Aq[arrayList.size()]), true, 0, true, false, false));
            Intent intent2 = new Intent(activity, (Class<?>) NotificationBroadcastReceiver.class);
            intent2.putExtra("id", this.id);
            intent2.putExtra("event", 2);
            PendingIntent broadcast2 = PendingIntent.getBroadcast(activity, (int) System.currentTimeMillis(), intent2, i3);
            String string2 = this.softAction2;
            if (string2 == null) {
                string2 = activity.getString(2131820727);
            }
            Bundle bundle2 = new Bundle();
            CharSequence charSequenceC2 = C0481ln.b.c(string2);
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            bVar.b.add(new C0481ln.a(null, charSequenceC2, broadcast2, bundle2, arrayList4.isEmpty() ? null : (Aq[]) arrayList4.toArray(new Aq[arrayList4.size()]), arrayList3.isEmpty() ? null : (Aq[]) arrayList3.toArray(new Aq[arrayList3.size()]), true, 0, true, false, false));
            Notification notificationB = bVar.b();
            this.notification = notificationB;
            C0625pn c0625pn3 = notificationmgr;
            int i4 = this.id;
            c0625pn3.getClass();
            Bundle bundleA = C0481ln.a(notificationB);
            NotificationManager notificationManager = c0625pn3.b;
            if (bundleA == null || !bundleA.getBoolean("android.support.useSideChannel")) {
                notificationManager.notify(null, i4, notificationB);
            } else {
                c0625pn3.b(new C0625pn.b(c0625pn3.a.getPackageName(), i4, notificationB));
                notificationManager.cancel(null, i4);
            }
        } catch (Throwable th) {
            throw new SoftNotificationException(th);
        }
    }

    @Override // com.nokia.mid.ui.SoftNotification
    public void remove() throws SoftNotificationException {
        if (this.notification == null) {
            throw new SoftNotificationException("not posted");
        }
        C0625pn c0625pn = notificationmgr;
        int i = this.id;
        c0625pn.b.cancel(null, i);
        if (Build.VERSION.SDK_INT <= 19) {
            c0625pn.b(new C0625pn.a(c0625pn.a.getPackageName(), i));
        }
    }

    @Override // com.nokia.mid.ui.SoftNotification
    public void setImage(byte[] bArr) throws SoftNotificationException {
        Bitmap bitmapB = C0446ko.b(0, bArr.length, bArr);
        if (bitmapB == null) {
            throw new SoftNotificationException("Can't decode image");
        }
        this.bitmap = bitmapB;
    }

    @Override // com.nokia.mid.ui.SoftNotification
    public void setListener(SoftNotificationListener softNotificationListener) {
        synchronized (this.listeners) {
            this.listeners[0] = softNotificationListener;
        }
    }

    @Override // com.nokia.mid.ui.SoftNotification
    public void setSoftkeyLabels(String str, String str2) {
        this.softAction1 = str;
        this.softAction2 = str2;
    }

    @Override // com.nokia.mid.ui.SoftNotification
    public void setText(String str, String str2) {
        this.text = str;
        this.groupText = str2;
    }

    public SoftNotificationImpl() {
        initialize(-1);
    }
}
