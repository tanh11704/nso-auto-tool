package defpackage;

import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: vx, reason: case insensitive filesystem */
/* JADX INFO: compiled from: VersionedParcel.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public abstract class AbstractC0850vx {
    public final C0497m3<String, Method> a;
    public final C0497m3<String, Method> b;
    public final C0497m3<String, Class> c;

    public AbstractC0850vx(C0497m3<String, Method> c0497m3, C0497m3<String, Method> c0497m4, C0497m3<String, Class> c0497m5) {
        this.a = c0497m3;
        this.b = c0497m4;
        this.c = c0497m5;
    }

    public abstract C0886wx a();

    public final Class b(Class<? extends InterfaceC0922xx> cls) throws ClassNotFoundException {
        String name = cls.getName();
        C0497m3<String, Class> c0497m3 = this.c;
        Class orDefault = c0497m3.getOrDefault(name, null);
        if (orDefault != null) {
            return orDefault;
        }
        Class<?> cls2 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        c0497m3.put(cls.getName(), cls2);
        return cls2;
    }

    public final Method c(String str) throws NoSuchMethodException {
        C0497m3<String, Method> c0497m3 = this.a;
        Method orDefault = c0497m3.getOrDefault(str, null);
        if (orDefault != null) {
            return orDefault;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, AbstractC0850vx.class.getClassLoader()).getDeclaredMethod("read", AbstractC0850vx.class);
        c0497m3.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Method d(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        C0497m3<String, Method> c0497m3 = this.b;
        Method orDefault = c0497m3.getOrDefault(name, null);
        if (orDefault != null) {
            return orDefault;
        }
        Class clsB = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsB.getDeclaredMethod("write", cls, AbstractC0850vx.class);
        c0497m3.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e();

    public abstract byte[] f();

    public abstract CharSequence g();

    public abstract boolean h(int i);

    public abstract int i();

    public final int j(int i, int i2) {
        return !h(i2) ? i : i();
    }

    public abstract <T extends Parcelable> T k();

    public abstract String l();

    public final <T extends InterfaceC0922xx> T m() {
        String strL = l();
        if (strL == null) {
            return null;
        }
        try {
            return (T) c(strL).invoke(null, a());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
        }
    }

    public abstract void n(int i);

    public abstract void o(boolean z);

    public abstract void p(byte[] bArr);

    public abstract void q(CharSequence charSequence);

    public abstract void r(int i);

    public final void s(int i, int i2) {
        n(i2);
        r(i);
    }

    public abstract void t(Parcelable parcelable);

    public abstract void u(String str);

    /* JADX WARN: Multi-variable type inference failed */
    public final void v(InterfaceC0922xx interfaceC0922xx) {
        if (interfaceC0922xx == null) {
            u(null);
            return;
        }
        try {
            u(b(interfaceC0922xx.getClass()).getName());
            C0886wx c0886wxA = a();
            try {
                d(interfaceC0922xx.getClass()).invoke(null, interfaceC0922xx, c0886wxA);
                c0886wxA.w();
            } catch (ClassNotFoundException e) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (!(e4.getCause() instanceof RuntimeException)) {
                    throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
                }
                throw ((RuntimeException) e4.getCause());
            }
        } catch (ClassNotFoundException e5) {
            throw new RuntimeException(interfaceC0922xx.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
