package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* JADX INFO: renamed from: ln, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NotificationCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0481ln {

    /* JADX INFO: renamed from: ln$a */
    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class a {
        public final Bundle a;
        public IconCompat b;
        public final Aq[] c;
        public final Aq[] d;
        public final boolean e;
        public final boolean f;
        public final int g;
        public final boolean h;

        @Deprecated
        public final int i;
        public final CharSequence j;
        public final PendingIntent k;
        public final boolean l;

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, Aq[] aqArr, Aq[] aqArr2, boolean z, int i, boolean z2, boolean z3, boolean z4) {
            this.f = true;
            this.b = iconCompat;
            if (iconCompat != null) {
                int iC = iconCompat.a;
                if (iC == -1 && Build.VERSION.SDK_INT >= 23) {
                    iC = IconCompat.a.c(iconCompat.b);
                }
                if (iC == 2) {
                    this.i = iconCompat.c();
                }
            }
            this.j = b.c(charSequence);
            this.k = pendingIntent;
            this.a = bundle == null ? new Bundle() : bundle;
            this.c = aqArr;
            this.d = aqArr2;
            this.e = z;
            this.g = i;
            this.f = z2;
            this.h = z3;
            this.l = z4;
        }

        public final IconCompat a() {
            int i;
            if (this.b == null && (i = this.i) != 0) {
                this.b = IconCompat.b(null, "", i);
            }
            return this.b;
        }
    }

    /* JADX INFO: renamed from: ln$b */
    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class b {
        public final Context a;
        public CharSequence e;
        public CharSequence f;
        public PendingIntent g;
        public int h;
        public String j;
        public Bundle k;
        public final String l;
        public final boolean m;
        public final Notification n;
        public Icon o;

        @Deprecated
        public final ArrayList<String> p;
        public final ArrayList<a> b = new ArrayList<>();
        public final ArrayList<C0949yo> c = new ArrayList<>();
        public final ArrayList<a> d = new ArrayList<>();
        public boolean i = true;

        public b(Context context, String str) {
            Notification notification = new Notification();
            this.n = notification;
            this.a = context;
            this.l = str;
            notification.when = System.currentTimeMillis();
            notification.audioStreamType = -1;
            this.h = 0;
            this.p = new ArrayList<>();
            this.m = true;
        }

        public static CharSequence c(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        public final void a(String str, PendingIntent pendingIntent) {
            this.b.add(new a(null, str, pendingIntent, new Bundle(), null, null, true, 0, true, false, false));
        }

        public final Notification b() {
            C0517mn c0517mn = new C0517mn(this);
            c0517mn.b.getClass();
            int i = Build.VERSION.SDK_INT;
            Notification.Builder builder = c0517mn.a;
            if (i < 26 && i < 24) {
                Bundle bundle = c0517mn.d;
                if (i >= 21) {
                    builder.setExtras(bundle);
                    return builder.build();
                }
                if (i >= 20) {
                    builder.setExtras(bundle);
                    return builder.build();
                }
                ArrayList arrayList = c0517mn.c;
                if (i >= 19) {
                    SparseArray<? extends Parcelable> sparseArrayA = C0553nn.a(arrayList);
                    if (sparseArrayA != null) {
                        bundle.putSparseParcelableArray("android.support.actionExtras", sparseArrayA);
                    }
                    builder.setExtras(bundle);
                    return builder.build();
                }
                if (i < 16) {
                    return builder.getNotification();
                }
                Notification notificationBuild = builder.build();
                Bundle bundleA = C0481ln.a(notificationBuild);
                Bundle bundle2 = new Bundle(bundle);
                for (String str : bundle.keySet()) {
                    if (bundleA.containsKey(str)) {
                        bundle2.remove(str);
                    }
                }
                bundleA.putAll(bundle2);
                SparseArray<? extends Parcelable> sparseArrayA2 = C0553nn.a(arrayList);
                if (sparseArrayA2 != null) {
                    C0481ln.a(notificationBuild).putSparseParcelableArray("android.support.actionExtras", sparseArrayA2);
                }
                return notificationBuild;
            }
            return builder.build();
        }

        public final void d(int i) {
            Notification notification = this.n;
            notification.flags = i | notification.flags;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0052 A[Catch: all -> 0x0019, NoSuchFieldException -> 0x003f, IllegalAccessException -> 0x0041, TRY_LEAVE, TryCatch #3 {IllegalAccessException -> 0x0041, NoSuchFieldException -> 0x003f, blocks: (B:17:0x001c, B:19:0x0020, B:21:0x0034, B:28:0x0043, B:29:0x0048, B:31:0x0052), top: B:44:0x001c, outer: #1 }] */
    public static Bundle a(Notification notification) {
        Bundle bundle;
        int i = Build.VERSION.SDK_INT;
        if (i >= 19) {
            return notification.extras;
        }
        Bundle bundle2 = null;
        if (i < 16) {
            return null;
        }
        synchronized (C0553nn.a) {
            if (!C0553nn.c) {
                try {
                    if (C0553nn.b == null) {
                        Field declaredField = Notification.class.getDeclaredField("extras");
                        if (Bundle.class.isAssignableFrom(declaredField.getType())) {
                            declaredField.setAccessible(true);
                            C0553nn.b = declaredField;
                            bundle = (Bundle) C0553nn.b.get(notification);
                            if (bundle == null) {
                                bundle = new Bundle();
                                C0553nn.b.set(notification, bundle);
                            }
                            bundle2 = bundle;
                        } else {
                            Log.e("NotificationCompat", "Notification.extras field is not of type Bundle");
                            C0553nn.c = true;
                        }
                    } else {
                        bundle = (Bundle) C0553nn.b.get(notification);
                        if (bundle == null) {
                            bundle = new Bundle();
                            C0553nn.b.set(notification, bundle);
                        }
                        bundle2 = bundle;
                    }
                } catch (IllegalAccessException e) {
                    Log.e("NotificationCompat", "Unable to access notification extras", e);
                    C0553nn.c = true;
                } catch (NoSuchFieldException e2) {
                    Log.e("NotificationCompat", "Unable to access notification extras", e2);
                    C0553nn.c = true;
                }
            }
        }
        return bundle2;
    }
}
