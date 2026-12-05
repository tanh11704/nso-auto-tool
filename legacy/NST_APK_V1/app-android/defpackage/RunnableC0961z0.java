package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Handler;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final /* synthetic */ class RunnableC0961z0 implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ Activity c;

    public /* synthetic */ RunnableC0961z0(Activity activity, int i) {
        this.b = i;
        this.c = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Activity activity = this.c;
        switch (this.b) {
            case 0:
                if (activity.isFinishing()) {
                    return;
                }
                int i = Build.VERSION.SDK_INT;
                if (i >= 28) {
                    Class<?> cls = H0.a;
                    activity.recreate();
                    return;
                }
                Class<?> cls2 = H0.a;
                boolean z = i == 26 || i == 27;
                Method method = H0.f;
                if ((!z || method != null) && (H0.e != null || H0.d != null)) {
                    try {
                        Object obj2 = H0.c.get(activity);
                        if (obj2 != null && (obj = H0.b.get(activity)) != null) {
                            Application application = activity.getApplication();
                            H0.a aVar = new H0.a(activity);
                            application.registerActivityLifecycleCallbacks(aVar);
                            Handler handler = H0.g;
                            handler.post(new E0(aVar, obj2));
                            try {
                                if (i == 26 || i == 27) {
                                    Boolean bool = Boolean.FALSE;
                                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                                } else {
                                    activity.recreate();
                                }
                                handler.post(new F0(application, aVar));
                                return;
                            } catch (Throwable th) {
                                handler.post(new F0(application, aVar));
                                throw th;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                activity.recreate();
                return;
            default:
                Bi.e("$activity", activity);
                activity.finish();
                C0101b c0101b = C0101b.a;
                return;
        }
    }
}
