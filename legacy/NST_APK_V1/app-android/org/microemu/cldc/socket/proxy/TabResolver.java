package org.microemu.cldc.socket.proxy;

import com.android.dex.DexFormat;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class TabResolver {
    public static final String ROOT = "";
    private static final String[] IGNORE_PREFIXES = {"org.microemu.", "javax.microedition.", "javax.", "java.", "android.", "androidx.", "ru.playsoftware.", "com.nst.", "kotlin.", "dalvik.", "sun.", "com.android.", "libcore.", "lib.", "lib"};
    private static final ThreadLocal<String> CACHE = new ThreadLocal<>();

    private TabResolver() {
    }

    public static String currentTab() {
        ThreadLocal<String> threadLocal = CACHE;
        String str = threadLocal.get();
        String str2 = DexFormat.MAGIC_SUFFIX;
        if (str != null) {
            if (DexFormat.MAGIC_SUFFIX.equals(str)) {
                return null;
            }
            return str.isEmpty() ? "" : str;
        }
        String strResolve = resolve(Thread.currentThread().getStackTrace());
        if (strResolve != null) {
            str2 = strResolve;
        }
        threadLocal.set(str2);
        return strResolve;
    }

    private static boolean isIgnored(String str) {
        for (String str2 : IGNORE_PREFIXES) {
            if (str.equals(str2) || str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    private static String resolve(StackTraceElement[] stackTraceElementArr) {
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            String className = stackTraceElement.getClassName();
            if (!isIgnored(className)) {
                int iLastIndexOf = className.lastIndexOf(46);
                return iLastIndexOf < 0 ? "" : className.substring(0, iLastIndexOf);
            }
        }
        return null;
    }
}
