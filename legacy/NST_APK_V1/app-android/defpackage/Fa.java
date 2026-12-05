package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;

/* JADX INFO: compiled from: ContextUtil.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Fa {

    /* JADX INFO: compiled from: ContextUtil.java */
    public static class a {
        public static Context a(Context context, String str) {
            return context.createAttributionContext(str);
        }

        public static String b(Context context) {
            return context.getAttributionTag();
        }
    }

    public static Context a(Context context) {
        String strB;
        Context applicationContext = context.getApplicationContext();
        return (Build.VERSION.SDK_INT < 30 || (strB = a.b(context)) == null) ? applicationContext : a.a(applicationContext, strB);
    }

    public static Application b(Context context) {
        String strB;
        Context contextA = a(context);
        while (contextA instanceof ContextWrapper) {
            if (contextA instanceof Application) {
                return (Application) contextA;
            }
            ContextWrapper contextWrapper = (ContextWrapper) contextA;
            Context baseContext = contextWrapper.getBaseContext();
            contextA = (Build.VERSION.SDK_INT < 30 || (strB = a.b(contextWrapper)) == null) ? baseContext : a.a(baseContext, strB);
        }
        return null;
    }
}
