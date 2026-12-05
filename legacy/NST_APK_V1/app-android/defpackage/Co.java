package defpackage;

/* JADX INFO: compiled from: PlatformImplementations.kt */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Co {
    public static final Bo a;

    static {
        Bo bo;
        try {
            Object objNewInstance = Ki.class.newInstance();
            Bi.d("forName(\"kotlin.internal…entations\").newInstance()", objNewInstance);
            try {
                try {
                    bo = (Bo) objNewInstance;
                } catch (ClassCastException e) {
                    ClassLoader classLoader = objNewInstance.getClass().getClassLoader();
                    ClassLoader classLoader2 = Bo.class.getClassLoader();
                    if (Bi.a(classLoader, classLoader2)) {
                        throw e;
                    }
                    throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader + ", base type classloader: " + classLoader2, e);
                }
            } catch (ClassNotFoundException unused) {
                Object objNewInstance2 = Ji.class.newInstance();
                Bi.d("forName(\"kotlin.internal…entations\").newInstance()", objNewInstance2);
                try {
                    try {
                        bo = (Bo) objNewInstance2;
                    } catch (ClassNotFoundException unused2) {
                        bo = new Bo();
                    }
                } catch (ClassCastException e2) {
                    ClassLoader classLoader3 = objNewInstance2.getClass().getClassLoader();
                    ClassLoader classLoader4 = Bo.class.getClassLoader();
                    if (Bi.a(classLoader3, classLoader4)) {
                        throw e2;
                    }
                    throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader3 + ", base type classloader: " + classLoader4, e2);
                }
            }
        } catch (ClassNotFoundException unused3) {
            Object objNewInstance3 = Class.forName("kotlin.internal.JRE8PlatformImplementations").newInstance();
            Bi.d("forName(\"kotlin.internal…entations\").newInstance()", objNewInstance3);
            try {
                try {
                    bo = (Bo) objNewInstance3;
                } catch (ClassNotFoundException unused4) {
                    Object objNewInstance4 = Class.forName("kotlin.internal.JRE7PlatformImplementations").newInstance();
                    Bi.d("forName(\"kotlin.internal…entations\").newInstance()", objNewInstance4);
                    try {
                        bo = (Bo) objNewInstance4;
                    } catch (ClassCastException e3) {
                        ClassLoader classLoader5 = objNewInstance4.getClass().getClassLoader();
                        ClassLoader classLoader6 = Bo.class.getClassLoader();
                        if (Bi.a(classLoader5, classLoader6)) {
                            throw e3;
                        }
                        throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader5 + ", base type classloader: " + classLoader6, e3);
                    }
                }
            } catch (ClassCastException e4) {
                ClassLoader classLoader7 = objNewInstance3.getClass().getClassLoader();
                ClassLoader classLoader8 = Bo.class.getClassLoader();
                if (Bi.a(classLoader7, classLoader8)) {
                    throw e4;
                }
                throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader7 + ", base type classloader: " + classLoader8, e4);
            }
        }
        a = bo;
    }
}
