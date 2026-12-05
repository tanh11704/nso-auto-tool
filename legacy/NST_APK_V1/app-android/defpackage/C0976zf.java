package defpackage;

/* JADX INFO: renamed from: zf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentFactory.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class C0976zf {
    public static final Ms<ClassLoader, Ms<String, Class<?>>> a = new Ms<>();

    public static Class<?> b(ClassLoader classLoader, String str) throws ClassNotFoundException {
        Ms<ClassLoader, Ms<String, Class<?>>> ms = a;
        Ms<String, Class<?>> orDefault = ms.getOrDefault(classLoader, null);
        if (orDefault == null) {
            orDefault = new Ms<>();
            ms.put(classLoader, orDefault);
        }
        Class<?> orDefault2 = orDefault.getOrDefault(str, null);
        if (orDefault2 != null) {
            return orDefault2;
        }
        Class<?> cls = Class.forName(str, false, classLoader);
        orDefault.put(str, cls);
        return cls;
    }

    public static Class<? extends ComponentCallbacksC0760tf> c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new ComponentCallbacksC0760tf.d(V0.r("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new ComponentCallbacksC0760tf.d(V0.r("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public ComponentCallbacksC0760tf a(String str) {
        throw null;
    }
}
