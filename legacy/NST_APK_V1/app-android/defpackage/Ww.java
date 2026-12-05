package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;
import javax.microedition.amms.control.audioeffect.ReverbSourceControl;

/* JADX INFO: compiled from: TypefaceCompatBaseImpl.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Ww {

    @SuppressLint({"BanConcurrentHashMap"})
    public final ConcurrentHashMap<Long, C0401jf.c> a = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: TypefaceCompatBaseImpl.java */
    public interface a<T> {
        int a(T t);

        boolean b(T t);
    }

    public static <T> T e(T[] tArr, int i, a<T> aVar) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        T t = null;
        int i3 = ReverbSourceControl.DISCONNECT;
        for (T t2 : tArr) {
            int iAbs = (Math.abs(aVar.a(t2) - i2) * 2) + (aVar.b(t2) == z ? 0 : 1);
            if (t == null || i3 > iAbs) {
                t = t2;
                i3 = iAbs;
            }
        }
        return t;
    }

    public static long g(Typeface typeface) {
        if (typeface == null) {
            return 0L;
        }
        try {
            Field declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
            return ((Number) declaredField.get(typeface)).longValue();
        } catch (IllegalAccessException e) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e);
            return 0L;
        } catch (NoSuchFieldException e2) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e2);
            return 0L;
        }
    }

    public Typeface a(Context context, C0401jf.c cVar, Resources resources, int i) {
        C0401jf.d dVar = (C0401jf.d) e(cVar.a, i, new Vw());
        if (dVar == null) {
            return null;
        }
        Ww ww = Ow.a;
        int i2 = dVar.f;
        String str = dVar.a;
        Typeface typefaceD = ww.d(context, resources, i2, str, i);
        if (typefaceD != null) {
            Ow.b.b(Ow.b(resources, i2, str, 0, i), typefaceD);
        }
        long jG = g(typefaceD);
        if (jG != 0) {
            this.a.put(Long.valueOf(jG), cVar);
        }
        return typefaceD;
    }

    public Typeface b(Context context, C0473lf[] c0473lfArr, int i) throws Throwable {
        InputStream inputStreamOpenInputStream;
        InputStream inputStream = null;
        if (c0473lfArr.length < 1) {
            return null;
        }
        try {
            inputStreamOpenInputStream = context.getContentResolver().openInputStream(f(i, c0473lfArr).a);
            try {
                Typeface typefaceC = c(context, inputStreamOpenInputStream);
                Xw.a(inputStreamOpenInputStream);
                return typefaceC;
            } catch (IOException unused) {
                Xw.a(inputStreamOpenInputStream);
                return null;
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpenInputStream;
                Xw.a(inputStream);
                throw th;
            }
        } catch (IOException unused2) {
            inputStreamOpenInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public Typeface c(Context context, InputStream inputStream) {
        File fileD = Xw.d(context);
        if (fileD == null) {
            return null;
        }
        try {
            if (Xw.c(fileD, inputStream)) {
                return Typeface.createFromFile(fileD.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileD.delete();
        }
    }

    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        File fileD = Xw.d(context);
        if (fileD == null) {
            return null;
        }
        try {
            if (Xw.b(fileD, resources, i)) {
                return Typeface.createFromFile(fileD.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileD.delete();
        }
    }

    public C0473lf f(int i, C0473lf[] c0473lfArr) {
        return (C0473lf) e(c0473lfArr, i, new Uw());
    }
}
