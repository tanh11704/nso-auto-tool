package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: PlatformImplementations.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Bo {

    /* JADX INFO: compiled from: PlatformImplementations.kt */
    public static final class a {
        public static final Method a;

        static {
            Method method;
            Method[] methods = Throwable.class.getMethods();
            Bi.d("throwableMethods", methods);
            int length = methods.length;
            int i = 0;
            while (true) {
                method = null;
                if (i >= length) {
                    break;
                }
                Method method2 = methods[i];
                if (Bi.a(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    Bi.d("it.parameterTypes", parameterTypes);
                    if (Bi.a(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class)) {
                        method = method2;
                        break;
                    }
                }
                i++;
            }
            a = method;
            int length2 = methods.length;
            for (int i2 = 0; i2 < length2 && !Bi.a(methods[i2].getName(), "getSuppressed"); i2++) {
            }
        }
    }

    public void a(Throwable th, Throwable th2) {
        Bi.e("cause", th);
        Bi.e("exception", th2);
        Method method = a.a;
        if (method != null) {
            method.invoke(th, th2);
        }
    }

    public AbstractC0735sq b() {
        return new C0400je();
    }
}
