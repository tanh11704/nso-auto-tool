package defpackage;

import android.app.AppOpsManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: pn, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NotificationManagerCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class C0625pn {
    public static String d;
    public static d g;
    public final Context a;
    public final NotificationManager b;
    public static final Object c = new Object();
    public static HashSet e = new HashSet();
    public static final Object f = new Object();

    /* JADX INFO: renamed from: pn$a */
    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    public static class a implements e {
        public final String a;
        public final int b;
        public final String c = null;

        public a(String str, int i) {
            this.a = str;
            this.b = i;
        }

        @Override // defpackage.C0625pn.e
        public final void a(InterfaceC0297gh interfaceC0297gh) {
            interfaceC0297gh.a(this.a, this.b, this.c);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("CancelTask[packageName:");
            sb.append(this.a);
            sb.append(", id:");
            sb.append(this.b);
            sb.append(", tag:");
            return Yt.d(sb, this.c, ", all:false]");
        }
    }

    /* JADX INFO: renamed from: pn$b */
    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    public static class b implements e {
        public final String a;
        public final int b;
        public final String c = null;
        public final Notification d;

        public b(String str, int i, Notification notification) {
            this.a = str;
            this.b = i;
            this.d = notification;
        }

        @Override // defpackage.C0625pn.e
        public final void a(InterfaceC0297gh interfaceC0297gh) {
            interfaceC0297gh.d(this.a, this.b, this.c, this.d);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("NotifyTask[packageName:");
            sb.append(this.a);
            sb.append(", id:");
            sb.append(this.b);
            sb.append(", tag:");
            return Yt.d(sb, this.c, "]");
        }
    }

    /* JADX INFO: renamed from: pn$c */
    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    public static class c {
        public final ComponentName a;
        public final IBinder b;

        public c(ComponentName componentName, IBinder iBinder) {
            this.a = componentName;
            this.b = iBinder;
        }
    }

    /* JADX INFO: renamed from: pn$d */
    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    public static class d implements Handler.Callback, ServiceConnection {
        public final Context b;
        public final Handler c;
        public final HashMap d = new HashMap();
        public HashSet e = new HashSet();

        /* JADX INFO: renamed from: pn$d$a */
        /* JADX INFO: compiled from: NotificationManagerCompat.java */
        public static class a {
            public final ComponentName a;
            public InterfaceC0297gh c;
            public boolean b = false;
            public final ArrayDeque<e> d = new ArrayDeque<>();
            public int e = 0;

            public a(ComponentName componentName) {
                this.a = componentName;
            }
        }

        public d(Context context) {
            this.b = context;
            HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
            handlerThread.start();
            this.c = new Handler(handlerThread.getLooper(), this);
        }

        public final void a(a aVar) {
            boolean z;
            ArrayDeque<e> arrayDeque;
            boolean zIsLoggable = Log.isLoggable("NotifManCompat", 3);
            ComponentName componentName = aVar.a;
            if (zIsLoggable) {
                V0.u(componentName);
                aVar.d.size();
            }
            if (aVar.d.isEmpty()) {
                return;
            }
            if (aVar.b) {
                z = true;
            } else {
                Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
                Context context = this.b;
                boolean zBindService = context.bindService(component, this, 33);
                aVar.b = zBindService;
                if (zBindService) {
                    aVar.e = 0;
                } else {
                    Log.w("NotifManCompat", "Unable to bind to listener " + componentName);
                    context.unbindService(this);
                }
                z = aVar.b;
            }
            if (!z || aVar.c == null) {
                b(aVar);
                return;
            }
            while (true) {
                arrayDeque = aVar.d;
                e eVarPeek = arrayDeque.peek();
                if (eVarPeek == null) {
                    break;
                }
                try {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        eVarPeek.toString();
                    }
                    eVarPeek.a(aVar.c);
                    arrayDeque.remove();
                } catch (DeadObjectException unused) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        V0.u(componentName);
                    }
                } catch (RemoteException e) {
                    Log.w("NotifManCompat", "RemoteException communicating with " + componentName, e);
                }
            }
            if (arrayDeque.isEmpty()) {
                return;
            }
            b(aVar);
        }

        public final void b(a aVar) {
            Handler handler = this.c;
            ComponentName componentName = aVar.a;
            if (handler.hasMessages(3, componentName)) {
                return;
            }
            int i = aVar.e;
            int i2 = i + 1;
            aVar.e = i2;
            if (i2 <= 6) {
                Log.isLoggable("NotifManCompat", 3);
                handler.sendMessageDelayed(handler.obtainMessage(3, componentName), (1 << i) * 1000);
                return;
            }
            StringBuilder sb = new StringBuilder("Giving up on delivering ");
            ArrayDeque<e> arrayDeque = aVar.d;
            sb.append(arrayDeque.size());
            sb.append(" tasks to ");
            sb.append(componentName);
            sb.append(" after ");
            sb.append(aVar.e);
            sb.append(" retries");
            Log.w("NotifManCompat", sb.toString());
            arrayDeque.clear();
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            HashSet hashSet;
            int i = message.what;
            InterfaceC0297gh c0052a = null;
            if (i != 0) {
                if (i == 1) {
                    c cVar = (c) message.obj;
                    ComponentName componentName = cVar.a;
                    IBinder iBinder = cVar.b;
                    a aVar = (a) this.d.get(componentName);
                    if (aVar != null) {
                        int i2 = InterfaceC0297gh.a.a;
                        if (iBinder != null) {
                            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("android.support.v4.app.INotificationSideChannel");
                            c0052a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC0297gh)) ? new InterfaceC0297gh.a.C0052a(iBinder) : (InterfaceC0297gh) iInterfaceQueryLocalInterface;
                        }
                        aVar.c = c0052a;
                        aVar.e = 0;
                        a(aVar);
                    }
                    return true;
                }
                if (i != 2) {
                    if (i != 3) {
                        return false;
                    }
                    a aVar2 = (a) this.d.get((ComponentName) message.obj);
                    if (aVar2 != null) {
                        a(aVar2);
                    }
                    return true;
                }
                a aVar3 = (a) this.d.get((ComponentName) message.obj);
                if (aVar3 != null) {
                    if (aVar3.b) {
                        this.b.unbindService(this);
                        aVar3.b = false;
                    }
                    aVar3.c = null;
                }
                return true;
            }
            e eVar = (e) message.obj;
            String string = Settings.Secure.getString(this.b.getContentResolver(), "enabled_notification_listeners");
            synchronized (C0625pn.c) {
                if (string != null) {
                    try {
                        if (!string.equals(C0625pn.d)) {
                            String[] strArrSplit = string.split(":", -1);
                            HashSet hashSet2 = new HashSet(strArrSplit.length);
                            for (String str : strArrSplit) {
                                ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                                if (componentNameUnflattenFromString != null) {
                                    hashSet2.add(componentNameUnflattenFromString.getPackageName());
                                }
                            }
                            C0625pn.e = hashSet2;
                            C0625pn.d = string;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                hashSet = C0625pn.e;
            }
            if (!hashSet.equals(this.e)) {
                this.e = hashSet;
                List<ResolveInfo> listQueryIntentServices = this.b.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
                HashSet<ComponentName> hashSet3 = new HashSet();
                for (ResolveInfo resolveInfo : listQueryIntentServices) {
                    if (hashSet.contains(resolveInfo.serviceInfo.packageName)) {
                        ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                        ComponentName componentName2 = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        if (resolveInfo.serviceInfo.permission != null) {
                            Log.w("NotifManCompat", "Permission present on component " + componentName2 + ", not adding listener record.");
                        } else {
                            hashSet3.add(componentName2);
                        }
                    }
                }
                for (ComponentName componentName3 : hashSet3) {
                    if (!this.d.containsKey(componentName3)) {
                        if (Log.isLoggable("NotifManCompat", 3) && componentName3 != null) {
                            componentName3.toString();
                        }
                        this.d.put(componentName3, new a(componentName3));
                    }
                }
                Iterator it = this.d.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!hashSet3.contains(entry.getKey())) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            V0.u(entry.getKey());
                        }
                        a aVar4 = (a) entry.getValue();
                        if (aVar4.b) {
                            this.b.unbindService(this);
                            aVar4.b = false;
                        }
                        aVar4.c = null;
                        it.remove();
                    }
                }
            }
            for (a aVar5 : this.d.values()) {
                aVar5.d.add(eVar);
                a(aVar5);
            }
            return true;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                V0.u(componentName);
            }
            this.c.obtainMessage(1, new c(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                V0.u(componentName);
            }
            this.c.obtainMessage(2, componentName).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: pn$e */
    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    public interface e {
        void a(InterfaceC0297gh interfaceC0297gh);
    }

    public C0625pn(Context context) {
        this.a = context;
        this.b = (NotificationManager) context.getSystemService("notification");
    }

    public final boolean a() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            return this.b.areNotificationsEnabled();
        }
        if (i >= 19) {
            Context context = this.a;
            AppOpsManager appOpsManagerF = Y.f(context.getSystemService("appops"));
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            String packageName = context.getApplicationContext().getPackageName();
            int i2 = applicationInfo.uid;
            try {
                Class<?> cls = Class.forName(C0102b0.j().getName());
                Class<?> cls2 = Integer.TYPE;
                Method method = cls.getMethod("checkOpNoThrow", cls2, cls2, String.class);
                Integer num = (Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class);
                num.intValue();
                return ((Integer) method.invoke(appOpsManagerF, num, Integer.valueOf(i2), packageName)).intValue() == 0;
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            }
        }
        return true;
    }

    public final void b(e eVar) {
        synchronized (f) {
            try {
                if (g == null) {
                    g = new d(this.a.getApplicationContext());
                }
                g.c.obtainMessage(0, eVar).sendToTarget();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
