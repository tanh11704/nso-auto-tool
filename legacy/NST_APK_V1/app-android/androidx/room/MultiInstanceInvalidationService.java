package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.Log;
import defpackage.Bi;
import defpackage.InterfaceC0225eh;
import defpackage.InterfaceC0261fh;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: MultiInstanceInvalidationService.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class MultiInstanceInvalidationService extends Service {
    public int b;
    public final LinkedHashMap c = new LinkedHashMap();
    public final b d = new b();
    public final a e = new a();

    /* JADX INFO: compiled from: MultiInstanceInvalidationService.kt */
    public static final class a extends InterfaceC0261fh.a {
        public a() {
        }

        @Override // defpackage.InterfaceC0261fh
        public final void c(InterfaceC0225eh interfaceC0225eh, int i) {
            Bi.e("callback", interfaceC0225eh);
            MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
            synchronized (multiInstanceInvalidationService.d) {
                multiInstanceInvalidationService.d.unregister(interfaceC0225eh);
            }
        }

        public final void e(int i, String[] strArr) {
            Bi.e("tables", strArr);
            MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
            synchronized (multiInstanceInvalidationService.d) {
                try {
                    String str = (String) multiInstanceInvalidationService.c.get(Integer.valueOf(i));
                    if (str == null) {
                        Log.w("ROOM", "Remote invalidation client ID not registered");
                        return;
                    }
                    int iBeginBroadcast = multiInstanceInvalidationService.d.beginBroadcast();
                    for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
                        try {
                            Object broadcastCookie = multiInstanceInvalidationService.d.getBroadcastCookie(i2);
                            Bi.c("null cannot be cast to non-null type kotlin.Int", broadcastCookie);
                            Integer num = (Integer) broadcastCookie;
                            int iIntValue = num.intValue();
                            String str2 = (String) multiInstanceInvalidationService.c.get(num);
                            if (i != iIntValue && str.equals(str2)) {
                                try {
                                    multiInstanceInvalidationService.d.getBroadcastItem(i2).b(strArr);
                                } catch (RemoteException e) {
                                    Log.w("ROOM", "Error invoking a remote callback", e);
                                }
                            }
                        } catch (Throwable th) {
                            multiInstanceInvalidationService.d.finishBroadcast();
                            throw th;
                        }
                    }
                    multiInstanceInvalidationService.d.finishBroadcast();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final int f(InterfaceC0225eh interfaceC0225eh, String str) {
            Bi.e("callback", interfaceC0225eh);
            int i = 0;
            if (str == null) {
                return 0;
            }
            MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
            synchronized (multiInstanceInvalidationService.d) {
                try {
                    int i2 = multiInstanceInvalidationService.b + 1;
                    multiInstanceInvalidationService.b = i2;
                    if (multiInstanceInvalidationService.d.register(interfaceC0225eh, Integer.valueOf(i2))) {
                        multiInstanceInvalidationService.c.put(Integer.valueOf(i2), str);
                        i = i2;
                    } else {
                        multiInstanceInvalidationService.b--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return i;
        }
    }

    /* JADX INFO: compiled from: MultiInstanceInvalidationService.kt */
    public static final class b extends RemoteCallbackList<InterfaceC0225eh> {
        public b() {
        }

        @Override // android.os.RemoteCallbackList
        public final void onCallbackDied(IInterface iInterface, Object obj) {
            Bi.e("callback", (InterfaceC0225eh) iInterface);
            Bi.e("cookie", obj);
            MultiInstanceInvalidationService.this.c.remove((Integer) obj);
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        Bi.e("intent", intent);
        return this.e;
    }
}
