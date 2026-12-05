package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: ResourcesCompat.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Yq {
    public static final ThreadLocal<TypedValue> a = new ThreadLocal<>();
    public static final WeakHashMap<e, SparseArray<d>> b = new WeakHashMap<>(0);
    public static final Object c = new Object();

    /* JADX INFO: compiled from: ResourcesCompat.java */
    public static class a {
        public static Drawable a(Resources resources, int i, int i2) {
            return resources.getDrawableForDensity(i, i2);
        }
    }

    /* JADX INFO: compiled from: ResourcesCompat.java */
    public static class b {
        public static Drawable a(Resources resources, int i, Resources.Theme theme) {
            return resources.getDrawable(i, theme);
        }

        public static Drawable b(Resources resources, int i, int i2, Resources.Theme theme) {
            return resources.getDrawableForDensity(i, i2, theme);
        }
    }

    /* JADX INFO: compiled from: ResourcesCompat.java */
    public static class c {
        public static int a(Resources resources, int i, Resources.Theme theme) {
            return resources.getColor(i, theme);
        }

        public static ColorStateList b(Resources resources, int i, Resources.Theme theme) {
            return resources.getColorStateList(i, theme);
        }
    }

    /* JADX INFO: compiled from: ResourcesCompat.java */
    public static class d {
        public final ColorStateList a;
        public final Configuration b;
        public final int c;

        public d(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
            this.a = colorStateList;
            this.b = configuration;
            this.c = theme == null ? 0 : theme.hashCode();
        }
    }

    /* JADX INFO: compiled from: ResourcesCompat.java */
    public static final class e {
        public final Resources a;
        public final Resources.Theme b;

        public e(Resources resources, Resources.Theme theme) {
            this.a = resources;
            this.b = theme;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || e.class != obj.getClass()) {
                return false;
            }
            e eVar = (e) obj;
            return this.a.equals(eVar.a) && C0876wn.a(this.b, eVar.b);
        }

        public final int hashCode() {
            return C0876wn.b(this.a, this.b);
        }
    }

    /* JADX INFO: compiled from: ResourcesCompat.java */
    public static abstract class f {
        public final void a(int i) {
            new Handler(Looper.getMainLooper()).post(new RunnableC0653qf(i, 1, this));
        }

        public abstract void b(int i);

        public abstract void c(Typeface typeface);
    }

    /* JADX INFO: compiled from: ResourcesCompat.java */
    public static final class g {

        /* JADX INFO: compiled from: ResourcesCompat.java */
        public static class a {
            public static final Object a = new Object();
            public static Method b;
            public static boolean c;
        }

        /* JADX INFO: compiled from: ResourcesCompat.java */
        public static class b {
            public static void a(Resources.Theme theme) {
                theme.rebase();
            }
        }

        public static void a(Resources.Theme theme) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 29) {
                b.a(theme);
                return;
            }
            if (i >= 23) {
                synchronized (a.a) {
                    if (!a.c) {
                        try {
                            Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", null);
                            a.b = declaredMethod;
                            declaredMethod.setAccessible(true);
                        } catch (NoSuchMethodException unused) {
                        }
                        a.c = true;
                    }
                    Method method = a.b;
                    if (method != null) {
                        try {
                            method.invoke(theme, null);
                        } catch (IllegalAccessException | InvocationTargetException unused2) {
                            a.b = null;
                        }
                    }
                }
            }
        }
    }

    public static void a(e eVar, int i, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (c) {
            try {
                WeakHashMap<e, SparseArray<d>> weakHashMap = b;
                SparseArray<d> sparseArray = weakHashMap.get(eVar);
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                    weakHashMap.put(eVar, sparseArray);
                }
                sparseArray.append(i, new d(colorStateList, eVar.a.getConfiguration(), theme));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Drawable b(Resources resources, int i, Resources.Theme theme) {
        return Build.VERSION.SDK_INT >= 21 ? b.a(resources, i, theme) : resources.getDrawable(i);
    }

    public static Typeface c(Context context, int i) {
        if (context.isRestricted()) {
            return null;
        }
        return d(context, i, new TypedValue(), 0, null, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00da  */
    public static Typeface d(Context context, int i, TypedValue typedValue, int i2, f fVar, boolean z, boolean z2) {
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i) + "\" (" + Integer.toHexString(i) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        Typeface typefaceA = null;
        if (string.startsWith("res/")) {
            int i3 = typedValue.assetCookie;
            C0873wk<String, Typeface> c0873wk = Ow.b;
            Typeface typefaceA2 = c0873wk.a(Ow.b(resources, i, string, i3, i2));
            if (typefaceA2 != null) {
                if (fVar != null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC0459l1(fVar, 20, typefaceA2));
                }
            } else if (!z2) {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        C0401jf.b bVarA = C0401jf.a(resources.getXml(i), resources);
                        if (bVarA == null) {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            if (fVar != null) {
                                fVar.a(-3);
                            }
                        } else {
                            typefaceA = Ow.a(context, bVarA, resources, i, string, typedValue.assetCookie, i2, fVar, z);
                        }
                    } else {
                        int i4 = typedValue.assetCookie;
                        typefaceA2 = Ow.a.d(context, resources, i, string, i2);
                        if (typefaceA2 != null) {
                            c0873wk.b(Ow.b(resources, i, string, i4, i2), typefaceA2);
                        }
                        if (fVar != null) {
                            if (typefaceA2 != null) {
                                new Handler(Looper.getMainLooper()).post(new RunnableC0459l1(fVar, 20, typefaceA2));
                            } else {
                                fVar.a(-3);
                            }
                        }
                    }
                } catch (IOException e2) {
                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), e2);
                    if (fVar != null) {
                        fVar.a(-3);
                    }
                } catch (XmlPullParserException e3) {
                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), e3);
                    if (fVar != null) {
                        fVar.a(-3);
                    }
                }
            }
            typefaceA = typefaceA2;
        } else if (fVar != null) {
            fVar.a(-3);
        }
        if (typefaceA != null || fVar != null || z2) {
            return typefaceA;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i) + " could not be retrieved.");
    }
}
