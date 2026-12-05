package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: TypefaceCompatApi24Impl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Qw extends Ww {
    public static final Class<?> b;
    public static final Constructor<?> c;
    public static final Method d;
    public static final Method e;

    static {
        Method method;
        Class<?> cls;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class<?> cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e2) {
            Log.e("TypefaceCompatApi24Impl", e2.getClass().getName(), e2);
            method = null;
            cls = null;
            method2 = null;
        }
        c = constructor;
        b = cls;
        d = method2;
        e = method;
    }

    public static boolean h(Object obj, ByteBuffer byteBuffer, int i, int i2, boolean z) {
        try {
            return ((Boolean) d.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public static Typeface i(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(b, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) e.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // defpackage.Ww
    public final Typeface a(Context context, C0401jf.c cVar, Resources resources, int i) {
        Object objNewInstance;
        MappedByteBuffer mappedByteBufferF;
        try {
            objNewInstance = c.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        for (C0401jf.d dVar : cVar.a) {
            int i2 = dVar.f;
            File fileD = Xw.d(context);
            if (fileD == null) {
                mappedByteBufferF = null;
            } else {
                try {
                    if (Xw.b(fileD, resources, i2)) {
                        mappedByteBufferF = Xw.f(fileD);
                        fileD.delete();
                    } else {
                        fileD.delete();
                        mappedByteBufferF = null;
                    }
                } catch (Throwable th) {
                    fileD.delete();
                    throw th;
                }
            }
            if (mappedByteBufferF == null) {
                return null;
            }
            if (!h(objNewInstance, mappedByteBufferF, dVar.e, dVar.b, dVar.c)) {
                return null;
            }
        }
        return i(objNewInstance);
    }

    @Override // defpackage.Ww
    public final Typeface b(Context context, C0473lf[] c0473lfArr, int i) {
        Object objNewInstance;
        try {
            objNewInstance = c.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        Ms ms = new Ms();
        for (C0473lf c0473lf : c0473lfArr) {
            Uri uri = c0473lf.a;
            ByteBuffer byteBufferE = (ByteBuffer) ms.getOrDefault(uri, null);
            if (byteBufferE == null) {
                byteBufferE = Xw.e(context, uri);
                ms.put(uri, byteBufferE);
            }
            if (byteBufferE == null) {
                return null;
            }
            if (!h(objNewInstance, byteBufferE, c0473lf.b, c0473lf.c, c0473lf.d)) {
                return null;
            }
        }
        Typeface typefaceI = i(objNewInstance);
        if (typefaceI == null) {
            return null;
        }
        return Typeface.create(typefaceI, i);
    }
}
