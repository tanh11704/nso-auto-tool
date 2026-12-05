package defpackage;

import android.app.LocaleManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: compiled from: AppCompatDelegate.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class T1 {
    public static final O2.a b = new O2.a(new O2.b());
    public static int c = -100;
    public static C0228ek d = null;
    public static C0228ek e = null;
    public static Boolean f = null;
    public static boolean g = false;
    public static final C0605p3<WeakReference<T1>> h = new C0605p3<>();
    public static final Object i = new Object();
    public static final Object j = new Object();

    /* JADX INFO: compiled from: AppCompatDelegate.java */
    public static class a {
        public static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegate.java */
    public static class b {
        public static LocaleList a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        public static void b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    public static void A(int i2) {
        if ((i2 == -1 || i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3) && c != i2) {
            c = i2;
            synchronized (i) {
                try {
                    Iterator<WeakReference<T1>> it = h.iterator();
                    while (true) {
                        Kk.a aVar = (Kk.a) it;
                        if (aVar.hasNext()) {
                            T1 t1 = (T1) ((WeakReference) aVar.next()).get();
                            if (t1 != null) {
                                t1.d();
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static boolean n(Context context) {
        if (f == null) {
            try {
                int i2 = M2.b;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) M2.class), Build.VERSION.SDK_INT >= 24 ? M2.a.a() | 128 : 640).metaData;
                if (bundle != null) {
                    f = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                f = Boolean.FALSE;
            }
        }
        return f.booleanValue();
    }

    public static void v(T1 t1) {
        synchronized (i) {
            try {
                Iterator<WeakReference<T1>> it = h.iterator();
                while (it.hasNext()) {
                    T1 t2 = it.next().get();
                    if (t2 == t1 || t2 == null) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void B(Toolbar toolbar);

    public abstract void D(CharSequence charSequence);

    public abstract AbstractC0889x0 E(AbstractC0889x0.a aVar);

    public abstract void c(View view, ViewGroup.LayoutParams layoutParams);

    public abstract boolean d();

    public abstract <T extends View> T f(int i2);

    public Context g() {
        return null;
    }

    public abstract U1.c h();

    public int i() {
        return -100;
    }

    public abstract MenuInflater j();

    public abstract AbstractC0709s0 k();

    public abstract void l();

    public abstract void m();

    public abstract void o(Configuration configuration);

    public abstract void p();

    public abstract void q();

    public abstract void r();

    public abstract void s();

    public abstract void t();

    public abstract void u();

    public abstract boolean w(int i2);

    public abstract void x(int i2);

    public abstract void y(View view);

    public abstract void z(View view, ViewGroup.LayoutParams layoutParams);

    public void C(int i2) {
    }

    public Context e(Context context) {
        return context;
    }
}
