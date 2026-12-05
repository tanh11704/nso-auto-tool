package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: TypefaceCompatApi26Impl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Rw extends Pw {
    public final Class<?> g;
    public final Constructor<?> h;
    public final Method i;
    public final Method j;
    public final Method k;
    public final Method l;
    public final Method m;

    public Rw() throws NoSuchMethodException {
        Method methodR;
        Constructor<?> constructor;
        Method methodQ;
        Method method;
        Method method2;
        Method method3;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            methodQ = q(cls2);
            Class<?> cls3 = Integer.TYPE;
            method = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method2 = cls2.getMethod("freeze", null);
            method3 = cls2.getMethod("abortCreation", null);
            methodR = r(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e.getClass().getName()), e);
            methodR = null;
            constructor = null;
            methodQ = null;
            method = null;
            method2 = null;
            method3 = null;
        }
        this.g = cls;
        this.h = constructor;
        this.i = methodQ;
        this.j = method;
        this.k = method2;
        this.l = method3;
        this.m = methodR;
    }

    public static Method q(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    @Override // defpackage.Pw, defpackage.Ww
    public final Typeface a(Context context, C0401jf.c cVar, Resources resources, int i) {
        if (!o()) {
            return super.a(context, cVar, resources, i);
        }
        Object objP = p();
        if (objP == null) {
            return null;
        }
        for (C0401jf.d dVar : cVar.a) {
            if (!l(context, objP, dVar.a, dVar.e, dVar.b, dVar.c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(dVar.d))) {
                k(objP);
                return null;
            }
        }
        if (n(objP)) {
            return m(objP);
        }
        return null;
    }

    @Override // defpackage.Pw, defpackage.Ww
    public final Typeface b(Context context, C0473lf[] c0473lfArr, int i) {
        Typeface typefaceM;
        boolean zBooleanValue;
        if (c0473lfArr.length < 1) {
            return null;
        }
        if (!o()) {
            C0473lf c0473lfF = f(i, c0473lfArr);
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(c0473lfF.a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(c0473lfF.c).setItalic(c0473lfF.d).build();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceBuild;
                } catch (Throwable th) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (Throwable th2) {
                        try {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        } catch (Exception unused) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused2) {
                return null;
            }
        }
        HashMap map = new HashMap();
        for (C0473lf c0473lf : c0473lfArr) {
            if (c0473lf.e == 0) {
                Uri uri = c0473lf.a;
                if (!map.containsKey(uri)) {
                    map.put(uri, Xw.e(context, uri));
                }
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
        Object objP = p();
        if (objP == null) {
            return null;
        }
        boolean z = false;
        for (C0473lf c0473lf2 : c0473lfArr) {
            ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(c0473lf2.a);
            if (byteBuffer != null) {
                try {
                    zBooleanValue = ((Boolean) this.j.invoke(objP, byteBuffer, Integer.valueOf(c0473lf2.b), null, Integer.valueOf(c0473lf2.c), Integer.valueOf(c0473lf2.d ? 1 : 0))).booleanValue();
                } catch (IllegalAccessException | InvocationTargetException unused3) {
                    zBooleanValue = false;
                }
                if (!zBooleanValue) {
                    k(objP);
                    return null;
                }
                z = true;
            }
        }
        if (!z) {
            k(objP);
            return null;
        }
        if (n(objP) && (typefaceM = m(objP)) != null) {
            return Typeface.create(typefaceM, i);
        }
        return null;
    }

    @Override // defpackage.Ww
    public final Typeface d(Context context, Resources resources, int i, String str, int i2) {
        if (!o()) {
            return super.d(context, resources, i, str, i2);
        }
        Object objP = p();
        if (objP == null) {
            return null;
        }
        if (!l(context, objP, str, 0, -1, -1, null)) {
            k(objP);
            return null;
        }
        if (n(objP)) {
            return m(objP);
        }
        return null;
    }

    public final void k(Object obj) {
        try {
            this.l.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public final boolean l(Context context, Object obj, String str, int i, int i2, int i3, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.i.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface m(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(this.g, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.m.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean n(Object obj) {
        try {
            return ((Boolean) this.k.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final boolean o() {
        Method method = this.i;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return method != null;
    }

    public final Object p() {
        try {
            return this.h.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    public Method r(Class<?> cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
