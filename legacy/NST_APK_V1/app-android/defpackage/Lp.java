package defpackage;

import android.os.Build;
import android.util.Log;
import com.google.gson.Gson;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import javax.microedition.util.ContextHolder;

/* JADX INFO: compiled from: ProfilesManager.java */
/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public final class Lp {
    public static final Gson a;

    static {
        Ag ag = new Ag();
        ag.j = true;
        a = ag.a();
    }

    public static ArrayList<Ip> a() {
        File[] fileArrListFiles = new File(X9.e).listFiles();
        if (fileArrListFiles == null) {
            return new ArrayList<>();
        }
        int length = fileArrListFiles.length;
        Ip[] ipArr = new Ip[length];
        for (int i = 0; i < length; i++) {
            ipArr[i] = new Ip(fileArrListFiles[i].getName());
        }
        return new ArrayList<>(Arrays.asList(ipArr));
    }

    public static void b(Ip ip, String str, boolean z, boolean z2) {
        if (z || z2) {
            File file = new File(str, "/config.json");
            File file2 = new File(str, "/VirtualKeyboardLayout");
            if (z) {
                try {
                    ip.getClass();
                    File file3 = new File(X9.e, ip.b + "/config.json");
                    if (file3.exists()) {
                        Be.b(file3, file);
                    } else {
                        Jp jpC = c(new File(X9.e, ip.b));
                        if (jpC != null) {
                            jpC.b = file.getParentFile();
                            d(jpC);
                        }
                    }
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (z2) {
                ip.getClass();
                Be.b(new File(X9.e, ip.b + "/VirtualKeyboardLayout"), file2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x014b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0072  */
    /* JADX WARN: Code duplicated, block: B:34:0x008d A[Catch: all -> 0x00d7, TryCatch #3 {all -> 0x00d7, blocks: (B:32:0x0084, B:34:0x008d, B:39:0x00ad, B:38:0x00a4, B:35:0x0090), top: B:108:0x0084 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0090 A[Catch: all -> 0x00d7, TryCatch #3 {all -> 0x00d7, blocks: (B:32:0x0084, B:34:0x008d, B:39:0x00ad, B:38:0x00a4, B:35:0x0090), top: B:108:0x0084 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a4 A[Catch: all -> 0x00d7, TryCatch #3 {all -> 0x00d7, blocks: (B:32:0x0084, B:34:0x008d, B:39:0x00ad, B:38:0x00a4, B:35:0x0090), top: B:108:0x0084 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00bf A[Catch: all -> 0x00cb, TryCatch #8 {all -> 0x00cb, blocks: (B:40:0x00b7, B:44:0x00c1, B:46:0x00c7, B:43:0x00bf), top: B:118:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00c7 A[Catch: all -> 0x00cb, TRY_LEAVE, TryCatch #8 {all -> 0x00cb, blocks: (B:40:0x00b7, B:44:0x00c1, B:46:0x00c7, B:43:0x00bf), top: B:118:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0102  */
    /* JADX WARN: Code duplicated, block: B:74:0x0106  */
    /* JADX WARN: Code duplicated, block: B:76:0x010c  */
    /* JADX WARN: Code duplicated, block: B:77:0x010e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0120  */
    /* JADX WARN: Code duplicated, block: B:82:0x0123  */
    /* JADX WARN: Code duplicated, block: B:84:0x0130  */
    /* JADX WARN: Code duplicated, block: B:87:0x0143  */
    /* JADX WARN: Code duplicated, block: B:93:0x0159  */
    /* JADX WARN: Code duplicated, block: B:95:0x015d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0160  */
    /* JADX WARN: Code duplicated, block: B:97:0x0163  */
    /* JADX WARN: Instruction removed from duplicated block: B:82:0x0123, please report this as an issue */
    public static Jp c(File file) {
        Jp jp;
        Throwable th;
        Jp jp2;
        int i;
        String assetAsString;
        String str;
        StringBuilder sb;
        int i2;
        int i3;
        File file2;
        FileInputStream fileInputStream;
        Throwable th2;
        HashMap mapA;
        Zi ziQ;
        Object objC;
        Jp jp3;
        int i4;
        File file3 = new File(file, "/config.json");
        boolean zExists = file3.exists();
        Gson gson = a;
        if (zExists) {
            try {
                FileReader fileReader = new FileReader(file3);
                try {
                    gson.getClass();
                    C0227ej c0227ej = new C0227ej(fileReader);
                    c0227ej.c = gson.k;
                    Object objC2 = gson.c(c0227ej, Jp.class);
                    Gson.a(c0227ej, objC2);
                    jp = (Jp) C0509mf.J(Jp.class).cast(objC2);
                    try {
                        jp.b = file;
                        try {
                            fileReader.close();
                        } catch (Exception e) {
                            e = e;
                            Log.e("Lp", "loadConfig: ", e);
                        }
                    } catch (Throwable th3) {
                        jp2 = jp;
                        th = th3;
                        try {
                            fileReader.close();
                        } catch (Throwable th4) {
                            try {
                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th4);
                            } catch (Exception unused) {
                            }
                        }
                        try {
                            throw th;
                        } catch (Exception e2) {
                            e = e2;
                            jp = jp2;
                            Log.e("Lp", "loadConfig: ", e);
                            if (jp == null) {
                                file2 = new File(file, "config.xml");
                                if (file2.exists()) {
                                    try {
                                        fileInputStream = new FileInputStream(file2);
                                        try {
                                            mapA = ez.a(fileInputStream);
                                            gson.getClass();
                                            if (mapA == null) {
                                                ziQ = C0121bj.b;
                                            } else {
                                                Class<?> cls = mapA.getClass();
                                                C0335hj c0335hj = new C0335hj();
                                                gson.i(mapA, cls, c0335hj);
                                                ziQ = c0335hj.Q();
                                            }
                                            if (ziQ == null) {
                                                objC = null;
                                            } else {
                                                objC = gson.c(new C0299gj(ziQ), Jp.class);
                                            }
                                            jp3 = (Jp) C0509mf.J(Jp.class).cast(objC);
                                            try {
                                                jp3.b = file;
                                                i4 = jp3.C;
                                                if (i4 != 1) {
                                                    jp3.D = 2;
                                                } else {
                                                    jp3.D = 2;
                                                }
                                                if (d(jp3)) {
                                                    file2.delete();
                                                }
                                                try {
                                                    fileInputStream.close();
                                                    jp = jp3;
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    jp = jp3;
                                                    Log.e("Lp", "loadConfig: ", e);
                                                }
                                            } catch (Throwable th5) {
                                                th2 = th5;
                                                jp = jp3;
                                                try {
                                                    fileInputStream.close();
                                                    throw th2;
                                                } catch (Throwable th6) {
                                                    try {
                                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th6);
                                                        throw th2;
                                                    } catch (Exception unused2) {
                                                        throw th2;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th7) {
                                            th2 = th7;
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                    }
                                }
                            }
                            if (jp == null) {
                                return null;
                            }
                            i = jp.c;
                            if (i != 0) {
                                if (i != 1) {
                                    if (i == 2) {
                                    }
                                    return jp;
                                }
                                if (jp.i) {
                                    jp.k = 0;
                                } else if (jp.j) {
                                    jp.k = 1;
                                } else {
                                    jp.k = 2;
                                }
                                jp.l = 1;
                                jp.c = 3;
                                d(jp);
                                return jp;
                            }
                            if (jp.o) {
                                if (Build.VERSION.SDK_INT < 23) {
                                    i3 = 2;
                                } else {
                                    i3 = 3;
                                }
                                jp.p = i3;
                            }
                            assetAsString = ContextHolder.getAssetAsString("defaults/system.props");
                            str = jp.O;
                            sb = new StringBuilder();
                            if (str == null) {
                                jp.O = assetAsString;
                            } else {
                                sb.append(str);
                                for (String str2 : assetAsString.split("[\\n\\r]+")) {
                                    if (str.contains(str2.substring(0, str2.indexOf(58)))) {
                                        sb.append(str2);
                                        sb.append('\n');
                                    }
                                }
                                jp.O = sb.toString();
                            }
                            jp.z = true;
                            if (jp.i) {
                                jp.k = 0;
                            } else if (jp.j) {
                                jp.k = 1;
                            } else {
                                jp.k = 2;
                            }
                            jp.l = 1;
                            jp.c = 3;
                            d(jp);
                            return jp;
                        }
                    }
                } catch (Throwable th8) {
                    th = th8;
                    jp2 = null;
                }
            } catch (Exception e5) {
                e = e5;
                jp = null;
            }
        } else {
            jp = null;
        }
        if (jp == null) {
            file2 = new File(file, "config.xml");
            if (file2.exists()) {
                fileInputStream = new FileInputStream(file2);
                mapA = ez.a(fileInputStream);
                gson.getClass();
                if (mapA == null) {
                    ziQ = C0121bj.b;
                } else {
                    Class<?> cls2 = mapA.getClass();
                    C0335hj c0335hj2 = new C0335hj();
                    gson.i(mapA, cls2, c0335hj2);
                    ziQ = c0335hj2.Q();
                }
                if (ziQ == null) {
                    objC = null;
                } else {
                    objC = gson.c(new C0299gj(ziQ), Jp.class);
                }
                jp3 = (Jp) C0509mf.J(Jp.class).cast(objC);
                jp3.b = file;
                i4 = jp3.C;
                if (i4 != 1 || i4 == 2) {
                    jp3.D = 2;
                }
                if (d(jp3)) {
                    file2.delete();
                }
                fileInputStream.close();
                jp = jp3;
            }
        }
        if (jp == null) {
            return null;
        }
        i = jp.c;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                }
                return jp;
            }
            if (jp.i) {
                jp.k = 0;
            } else if (jp.j) {
                jp.k = 1;
            } else {
                jp.k = 2;
            }
            jp.l = 1;
            jp.c = 3;
            d(jp);
            return jp;
        }
        if (jp.o) {
            if (Build.VERSION.SDK_INT < 23) {
                i3 = 2;
            } else {
                i3 = 3;
            }
            jp.p = i3;
        }
        assetAsString = ContextHolder.getAssetAsString("defaults/system.props");
        str = jp.O;
        sb = new StringBuilder();
        if (str == null) {
            jp.O = assetAsString;
        } else {
            sb.append(str);
            while (i2 < r7) {
                if (str.contains(str2.substring(0, str2.indexOf(58)))) {
                    sb.append(str2);
                    sb.append('\n');
                }
            }
            jp.O = sb.toString();
        }
        jp.z = true;
        if (jp.i) {
            jp.k = 0;
        } else if (jp.j) {
            jp.k = 1;
        } else {
            jp.k = 2;
        }
        jp.l = 1;
        jp.c = 3;
        d(jp);
        return jp;
    }

    public static boolean d(Jp jp) {
        try {
            FileWriter fileWriter = new FileWriter(new File(jp.b, "/config.json"));
            try {
                Gson gson = a;
                gson.getClass();
                try {
                    gson.i(jp, Jp.class, gson.f(fileWriter));
                    fileWriter.close();
                    fileWriter.close();
                    return true;
                } catch (IOException e) {
                    throw new C0078aj(e);
                }
            } catch (Throwable th) {
                try {
                    fileWriter.close();
                } catch (Throwable th2) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    } catch (Exception unused) {
                    }
                }
                throw th;
            }
        } catch (Exception e2) {
            Log.e("Lp", "saveConfig: ", e2);
            return false;
        }
    }
}
