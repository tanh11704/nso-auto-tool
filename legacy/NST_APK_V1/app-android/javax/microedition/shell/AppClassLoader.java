package javax.microedition.shell;

import android.util.Log;
import dalvik.system.DexClassLoader;
import defpackage.Be;
import defpackage.C0759te;
import defpackage.Cl;
import defpackage.pz;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class AppClassLoader extends DexClassLoader {
    private static final String TAG = "javax.microedition.shell.AppClassLoader";
    private final File oldResDir;
    private final pz zipFile;

    public AppClassLoader(String str, String str2, ClassLoader classLoader, File file) {
        super(str, str2, null, classLoader);
        if (file == null) {
            throw new NullPointerException("App path is null");
        }
        this.oldResDir = new File(file, "/res");
        int i = Cl.a;
        synchronized (Cl.class) {
        }
        SlotSession slotSessionCurrent = SlotRegistry.current();
        if (slotSessionCurrent != null) {
            slotSessionCurrent.classLoader = this;
        }
        setDataDir(file);
        File file2 = new File(file, "/res.jar");
        this.zipFile = file2.exists() ? new pz(file2) : null;
    }

    public static String getDataDir() {
        SlotSession slotSessionCurrent = SlotRegistry.current();
        if (slotSessionCurrent != null) {
            return slotSessionCurrent.dataDir;
        }
        return null;
    }

    public static AppClassLoader getInstance() {
        SlotSession slotSessionCurrent = SlotRegistry.current();
        if (slotSessionCurrent != null) {
            return slotSessionCurrent.classLoader;
        }
        return null;
    }

    public static byte[] getResourceAsBytes(String str) {
        if (str == null || str.equals("")) {
            Log.w(TAG, "Can't load res on empty path");
            return null;
        }
        String strReplaceAll = str.replace('\\', '/').replaceAll("//+", "/");
        if (strReplaceAll.charAt(0) == '/') {
            strReplaceAll = strReplaceAll.substring(1);
        }
        byte[] resourceBytes = getResourceBytes(strReplaceAll);
        if (resourceBytes != null) {
            return resourceBytes;
        }
        Log.w(TAG, "Can't load res: ".concat(str));
        return null;
    }

    public static InputStream getResourceAsStream(Class<?> cls, String str) {
        String str2 = TAG;
        if (str == null || str.equals("")) {
            Log.w(str2, "Can't load res on empty path");
            return null;
        }
        String strReplaceAll = str.replace('\\', '/').replaceAll("//+", "/");
        if (strReplaceAll.charAt(0) != '/' && cls != null && cls.getPackage() != null) {
            strReplaceAll = cls.getPackage().getName().replace('.', '/') + "/" + strReplaceAll;
        }
        if (strReplaceAll.charAt(0) == '/') {
            strReplaceAll = strReplaceAll.substring(1);
        }
        byte[] resourceBytes = getResourceBytes(strReplaceAll);
        if (resourceBytes != null) {
            return new ByteArrayInputStream(resourceBytes);
        }
        Log.w(str2, "Can't load res: ".concat(str));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private static byte[] getResourceBytes(String str) throws Throwable {
        DataInputStream dataInputStream;
        DataInputStream dataInputStream2 = null;
        if (str.equals("")) {
            Log.w(TAG, "Can't load res on empty path");
            return null;
        }
        AppClassLoader appClassLoader = getInstance();
        if (appClassLoader == null) {
            Log.e(TAG, "getResourceBytes: no slot session for ".concat(str));
            return null;
        }
        pz pzVar = appClassLoader.zipFile;
        if (pzVar == null) {
            File file = new File(appClassLoader.oldResDir, str);
            try {
                return Be.e(file);
            } catch (Exception e) {
                Log.w(TAG, "getResourceBytes: from file=" + file, e);
                return null;
            }
        }
        try {
            C0759te c0759teA = pzVar.a(str);
            if (c0759teA == null) {
                return null;
            }
            dataInputStream = new DataInputStream(pzVar.o(c0759teA));
            try {
                try {
                    byte[] bArr = new byte[(int) c0759teA.h];
                    dataInputStream.readFully(bArr);
                    try {
                        dataInputStream.close();
                    } catch (IOException e2) {
                        Log.e(TAG, "getResourceBytes: error close stream", e2);
                    }
                    return bArr;
                } catch (Exception e3) {
                    e = e3;
                    Log.e(TAG, "getResourceBytes: ", e);
                    if (dataInputStream != null) {
                        try {
                            dataInputStream.close();
                        } catch (IOException e4) {
                            Log.e(TAG, "getResourceBytes: error close stream", e4);
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                dataInputStream2 = dataInputStream;
                if (dataInputStream2 != null) {
                    try {
                        dataInputStream2.close();
                    } catch (IOException e5) {
                        Log.e(TAG, "getResourceBytes: error close stream", e5);
                    }
                }
                throw th;
            }
        } catch (Exception e6) {
            e = e6;
            dataInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            if (dataInputStream2 != null) {
                dataInputStream2.close();
            }
            throw th;
        }
        Log.e(TAG, "getResourceBytes: ", e);
        if (dataInputStream != null) {
            dataInputStream.close();
        }
        return null;
    }

    public static void setDataDir(File file) {
        String str;
        SlotSession slotSessionCurrent = SlotRegistry.current();
        if (slotSessionCurrent == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(file.getParentFile().getParent());
        sb.append("/data/");
        sb.append(file.getName());
        if (slotSessionCurrent.slot > 0) {
            str = "_slot" + slotSessionCurrent.slot;
        } else {
            str = "";
        }
        sb.append(str);
        slotSessionCurrent.dataDir = sb.toString();
    }

    @Override // java.lang.ClassLoader
    public Class<?> loadClass(String str, boolean z) {
        Class<?> clsFindLoadedClass = findLoadedClass(str);
        if (clsFindLoadedClass != null) {
            return clsFindLoadedClass;
        }
        try {
            Class<?> clsFindClass = findClass(str);
            if (z) {
                resolveClass(clsFindClass);
            }
            return clsFindClass;
        } catch (ClassNotFoundException unused) {
            return super.loadClass(str, z);
        }
    }
}
