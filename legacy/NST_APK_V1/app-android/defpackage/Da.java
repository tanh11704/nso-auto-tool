package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import java.io.File;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ContextCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public class Da {
    public static final Object a = new Object();
    public static final Object b = new Object();
    public static TypedValue c;

    /* JADX INFO: compiled from: ContextCompat.java */
    public static class a {
        public static void a(Context context, Intent[] intentArr, Bundle bundle) {
            context.startActivities(intentArr, bundle);
        }

        public static void b(Context context, Intent intent, Bundle bundle) {
            context.startActivity(intent, bundle);
        }
    }

    /* JADX INFO: compiled from: ContextCompat.java */
    public static class b {
        public static File[] a(Context context) {
            return context.getExternalCacheDirs();
        }

        public static File[] b(Context context, String str) {
            return context.getExternalFilesDirs(str);
        }

        public static File[] c(Context context) {
            return context.getObbDirs();
        }
    }

    /* JADX INFO: compiled from: ContextCompat.java */
    public static class c {
        public static File a(Context context) {
            return context.getCodeCacheDir();
        }

        public static Drawable b(Context context, int i) {
            return context.getDrawable(i);
        }

        public static File c(Context context) {
            return context.getNoBackupFilesDir();
        }
    }

    /* JADX INFO: compiled from: ContextCompat.java */
    public static class d {
        public static int a(Context context, int i) {
            return context.getColor(i);
        }

        public static <T> T b(Context context, Class<T> cls) {
            return (T) context.getSystemService(cls);
        }

        public static String c(Context context, Class<?> cls) {
            return context.getSystemServiceName(cls);
        }
    }

    /* JADX INFO: compiled from: ContextCompat.java */
    public static class e {
        public static Executor a(Context context) {
            return context.getMainExecutor();
        }
    }

    public static int a(Context context, String str) {
        if (str == null) {
            throw new NullPointerException("permission must be non-null");
        }
        if (C0107b5.a() || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        return new C0625pn(context).a() ? 0 : -1;
    }

    public static int b(Context context, int i) {
        return Build.VERSION.SDK_INT >= 23 ? d.a(context, i) : context.getResources().getColor(i);
    }

    public static ColorStateList c(Context context, int i) {
        ColorStateList colorStateListA;
        ColorStateList colorStateList;
        Yq.d dVar;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        Yq.e eVar = new Yq.e(resources, theme);
        synchronized (Yq.c) {
            try {
                SparseArray<Yq.d> sparseArray = Yq.b.get(eVar);
                colorStateListA = null;
                if (sparseArray == null || sparseArray.size() <= 0 || (dVar = sparseArray.get(i)) == null) {
                    colorStateList = null;
                } else {
                    if (dVar.b.equals(resources.getConfiguration())) {
                        if (theme != null || dVar.c != 0) {
                            if (theme == null || dVar.c != theme.hashCode()) {
                            }
                        }
                        colorStateList = dVar.a;
                    }
                    sparseArray.remove(i);
                    colorStateList = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (colorStateList != null) {
            return colorStateList;
        }
        ThreadLocal<TypedValue> threadLocal = Yq.a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i, typedValue, true);
        int i2 = typedValue.type;
        if (i2 < 28 || i2 > 31) {
            try {
                colorStateListA = C0790u9.a(resources, resources.getXml(i), theme);
            } catch (Exception e2) {
                Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e2);
            }
        }
        if (colorStateListA == null) {
            return Build.VERSION.SDK_INT >= 23 ? Yq.c.b(resources, i, theme) : resources.getColorStateList(i);
        }
        Yq.a(eVar, i, colorStateListA, theme);
        return colorStateListA;
    }

    public static Drawable d(Context context, int i) {
        int i2;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 21) {
            return c.b(context, i);
        }
        if (i3 >= 16) {
            return context.getResources().getDrawable(i);
        }
        synchronized (a) {
            try {
                if (c == null) {
                    c = new TypedValue();
                }
                context.getResources().getValue(i, c, true);
                i2 = c.resourceId;
            } catch (Throwable th) {
                throw th;
            }
        }
        return context.getResources().getDrawable(i2);
    }

    public static Executor e(Context context) {
        return Build.VERSION.SDK_INT >= 28 ? e.a(context) : new Jd(new Handler(context.getMainLooper()));
    }
}
