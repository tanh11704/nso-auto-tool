package org.microemu.microedition;

import java.util.HashMap;
import java.util.Map;
import org.microemu.microedition.io.ConnectorDelegate;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class ImplFactory {
    public static final String DEFAULT = "org.microemu.default";
    private static final String IMPLEMENTATION_NAME_SUFIX = "Impl";
    private static final String INTERFACE_NAME_SUFIX = "Delegate";
    private Map implementations = new HashMap();
    private Map implementationsGCF = new HashMap();

    public static class SingletonHolder {
        private static ImplFactory instance = new ImplFactory();

        private SingletonHolder() {
        }
    }

    public static ConnectorDelegate getCGFImplementation(String str) {
        ConnectorDelegate connectorDelegate = (ConnectorDelegate) instance().implementationsGCF.get(getCGFScheme(str));
        if (connectorDelegate != null) {
            return connectorDelegate;
        }
        ConnectorDelegate connectorDelegate2 = (ConnectorDelegate) instance().implementationsGCF.get(DEFAULT);
        return connectorDelegate2 != null ? connectorDelegate2 : (ConnectorDelegate) instance().getDefaultImplementation(ConnectorDelegate.class);
    }

    public static String getCGFScheme(String str) {
        return str.substring(0, str.indexOf(58));
    }

    private Object getDefaultImplementation(Class cls) {
        try {
            String name = cls.getName();
            if (name.endsWith(INTERFACE_NAME_SUFIX)) {
                name = name.substring(0, name.length() - 8);
            }
            String str = name + IMPLEMENTATION_NAME_SUFIX;
            Class<?> clsLoadClass = ImplFactory.class.getClassLoader().loadClass(str);
            try {
                clsLoadClass.getConstructor(null);
                return clsLoadClass.newInstance();
            } catch (NoSuchMethodException unused) {
                throw new InstantiationException("No default constructor in class " + str);
            }
        } catch (Throwable th) {
            throw new RuntimeException("Unable create " + cls.getName() + " implementation", th);
        }
    }

    public static Implementation getImplementation(Class cls, Class cls2) {
        Object obj = instance().implementations.get(cls2);
        if (obj != null) {
            return obj instanceof Class ? (Implementation) instance().implementationNewInstance((Class) obj) : (Implementation) obj;
        }
        return (Implementation) instance().getDefaultImplementation(cls2);
    }

    private Object implementationNewInstance(Class cls) {
        try {
            return cls.newInstance();
        } catch (Throwable th) {
            throw new RuntimeException("Unable create " + cls.getName() + " implementation", th);
        }
    }

    public static ImplFactory instance() {
        return SingletonHolder.instance;
    }

    public static void register(Class cls, Class cls2) {
        instance().implementations.put(cls, cls2);
    }

    public static void registerGCF(String str, Object obj) {
        if (!ConnectorDelegate.class.isAssignableFrom(obj.getClass())) {
            throw new IllegalArgumentException();
        }
        if (str == null) {
            str = DEFAULT;
        }
        instance().implementationsGCF.get(str);
        instance().implementationsGCF.put(str, obj);
    }

    public static void unregistedGCF(String str, Object obj) {
        if (!ConnectorDelegate.class.isAssignableFrom(obj.getClass())) {
            throw new IllegalArgumentException();
        }
        if (str == null) {
            str = DEFAULT;
        }
        if (instance().implementationsGCF.get(str) == obj) {
            instance().implementationsGCF.remove(str);
        }
    }

    public static void register(Class cls, Object obj) {
        instance().implementations.put(cls, obj);
    }

    public static void unregister(Class cls, Class cls2) {
    }
}
