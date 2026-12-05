package javax.microedition.shell;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Environment;
import android.os.StrictMode;
import android.util.Log;
import android.util.SparseIntArray;
import defpackage.Be;
import defpackage.C0101b;
import defpackage.C0339hn;
import defpackage.C0548ni;
import defpackage.C0603p1;
import defpackage.C0723se;
import defpackage.C0975ze;
import defpackage.Da;
import defpackage.Jp;
import defpackage.Lp;
import defpackage.P5;
import defpackage.Ub;
import defpackage.Us;
import defpackage.V0;
import defpackage.Wr;
import defpackage.Ws;
import defpackage.X9;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.event.EventQueue;
import javax.microedition.lcdui.keyboard.KeyMapper;
import javax.microedition.lcdui.keyboard.VirtualKeyboard;
import javax.microedition.m3g.Graphics3D;
import javax.microedition.midlet.MIDlet;
import javax.microedition.util.ContextHolder;
import org.acra.ErrorReporter;
import ru.playsoftware.j2meloader.config.c;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class MicroLoader {
    private static final String TAG = "javax.microedition.shell.MicroLoader";
    private final File appDir;
    private final String appDirName;
    private final Context context;
    private Jp params;
    private final String workDir;

    public MicroLoader(Context context, String str) {
        this.context = context;
        File file = new File(str);
        this.appDir = file;
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            throw new NullPointerException(P5.l("Can't access to parent of ", str));
        }
        this.workDir = parentFile.getParent();
        this.appDirName = file.getName();
        AppClassLoader.setDataDir(file);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$takeScreenshot$0(Bitmap bitmap) throws IOException {
        Date time = Calendar.getInstance().getTime();
        String str = "Screenshot_" + new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(time) + ".png";
        File file = new File(X9.a);
        File file2 = new File(file, str);
        if (file.exists() || file.mkdirs()) {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, new FileOutputStream(file2));
            return file2.getAbsolutePath();
        }
        throw new IOException("Can't create directory: " + file);
    }

    private void setProperties(boolean z) {
        String str;
        Locale locale = Locale.getDefault();
        String country = locale.getCountry();
        StringBuilder sb = new StringBuilder();
        sb.append(locale.getLanguage());
        sb.append(country.length() == 2 ? "-".concat(country) : "");
        String string = sb.toString();
        MidletSystem.setProperty("microedition.locale", string);
        if (z) {
            System.setProperty("microedition.locale", string);
        }
        String path = Environment.getExternalStorageDirectory().getPath();
        String dataDir = AppClassLoader.getDataDir();
        if (dataDir == null || !dataDir.startsWith(path)) {
            str = "file:///c:" + X9.c.substring(path.length()) + this.appDirName;
        } else {
            str = "file:///c:" + dataDir.substring(path.length());
        }
        String str2 = "file:///c:" + Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC).getPath().substring(path.length());
        setProperty("fileconn.dir.cache", V0.q(str, "/cache"), z);
        setProperty("fileconn.dir.private", V0.q(str, "/private"), z);
        setProperty("fileconn.dir.music", str2, z);
        setProperty("user.home", X9.b(), z);
    }

    private static void setProperty(String str, String str2, boolean z) {
        MidletSystem.setProperty(str, str2);
        if (z) {
            System.setProperty(str, str2);
        }
    }

    public void applyConfiguration() {
        try {
            applyKeyboardConfiguration();
            setProperties(true);
            for (String str : this.params.O.split("\n")) {
                String[] strArrSplit = str.split(":[ ]*", 2);
                if (strArrSplit.length == 2) {
                    System.setProperty(strArrSplit[0], strArrSplit[1]);
                    MidletSystem.setProperty(strArrSplit[0], strArrSplit[1]);
                }
            }
            try {
                Charset.forName(System.getProperty("microedition.encoding"));
            } catch (Exception unused) {
                System.setProperty("microedition.encoding", "ISO-8859-1");
                MidletSystem.setProperty("microedition.encoding", "ISO-8859-1");
            }
            Jp jp = this.params;
            Displayable.setVirtualSize(jp.d, jp.e);
            Canvas.setBackgroundColor(this.params.f);
            Jp jp2 = this.params;
            Canvas.setScale(jp2.l, jp2.k, jp2.g);
            Canvas.setFilterBitmap(this.params.m);
            EventQueue.setImmediate(this.params.n);
            Jp jp3 = this.params;
            Canvas.setGraphicsMode(jp3.p, jp3.r);
            c cVar = this.params.q;
            if (cVar != null) {
                cVar.b = this.workDir + "/shaders/";
            }
            Canvas.setShaderFilter(cVar);
            Canvas.setForceFullscreen(this.params.u);
            Canvas.setShowFps(this.params.s);
            Canvas.setLimitFps(this.params.t);
            Font.applySettings(this.params);
            KeyMapper.setKeyMapping(this.params);
            Canvas.setHasTouchInput(this.params.A);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void applyKeyboardConfiguration() {
        Jp jp = this.params;
        ContextHolder.setVk(jp.B ? new VirtualKeyboard(jp) : null);
    }

    public void applySessionConfiguration() {
        try {
            setProperties(false);
            for (String str : this.params.O.split("\n")) {
                String[] strArrSplit = str.split(":[ ]*", 2);
                if (strArrSplit.length == 2) {
                    MidletSystem.setProperty(strArrSplit[0], strArrSplit[1]);
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "applySessionConfiguration", e);
        }
    }

    public int getMenuKeyCode() {
        int iIndexOfValue;
        SparseIntArray sparseIntArray = this.params.keyMappings;
        if (sparseIntArray != null && (iIndexOfValue = sparseIntArray.indexOfValue(0)) >= 0) {
            return sparseIntArray.keyAt(iIndexOfValue);
        }
        return 4;
    }

    public int getOrientation() {
        return this.params.h;
    }

    public boolean init() {
        Jp jpC = Lp.c(new File(this.workDir + "/configs/" + this.appDirName));
        this.params = jpC;
        if (jpC == null) {
            return false;
        }
        Display.initDisplay();
        SlotSession slotSessionCurrent = SlotRegistry.current();
        if (slotSessionCurrent == null || slotSessionCurrent.slot == 0) {
            Graphics3D.initGraphics3D();
        }
        File cacheDir = ContextHolder.getCacheDir();
        if ((slotSessionCurrent == null || slotSessionCurrent.slot == 0) && cacheDir != null && cacheDir.exists()) {
            Be.a(cacheDir);
        }
        File file = new File(X9.b());
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(X9.a());
        if (!file2.exists()) {
            file2.mkdirs();
        }
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().permitNetwork().penaltyLog().build());
        return true;
    }

    public MIDlet loadMIDlet(String str) throws NoSuchMethodException, IOException {
        File fileA;
        File file = new File(this.appDir, "/converted.dex");
        Context context = this.context;
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            fileA = Da.c.a(context);
        } else {
            File file2 = new File(context.getApplicationInfo().dataDir, "code_cache");
            synchronized (Da.b) {
                try {
                    if (!file2.exists()) {
                        if (!file2.mkdirs()) {
                            Log.w("ContextCompat", "Unable to create files subdir " + file2.getPath());
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            fileA = file2;
        }
        SlotSession slotSessionCurrent = SlotRegistry.current();
        StringBuilder sb = new StringBuilder("dex_opt");
        sb.append((slotSessionCurrent == null || slotSessionCurrent.slot <= 0) ? "" : "_slot" + slotSessionCurrent.slot);
        File file3 = new File(fileA, sb.toString());
        if (file3.exists()) {
            Be.a(file3);
        } else if (!file3.mkdir()) {
            throw new IOException("Can't create directory: [" + file3 + ']');
        }
        if (i >= 34) {
            File file4 = new File(file3, this.appDirName);
            if (!file.exists()) {
                throw new C0339hn(file);
            }
            if (file4.exists() && !file4.delete()) {
                throw new C0723se(file, file4, "Tried to overwrite the destination, but failed to delete it.");
            }
            if (!file.isDirectory()) {
                File parentFile = file4.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file4);
                    try {
                        byte[] bArr = new byte[8192];
                        for (int i2 = fileInputStream.read(bArr); i2 >= 0; i2 = fileInputStream.read(bArr)) {
                            fileOutputStream.write(bArr, 0, i2);
                        }
                        C0548ni.l(fileOutputStream, null);
                        C0548ni.l(fileInputStream, null);
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            C0548ni.l(fileOutputStream, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        C0548ni.l(fileInputStream, th4);
                        throw th5;
                    }
                }
            } else if (!file4.mkdirs()) {
                throw new C0975ze(file, file4, "Failed to create target directory.");
            }
            if (!file4.setReadOnly()) {
                throw new IOException("Can't set readOnly flag for dex cache file");
            }
            file = file4;
        }
        AppClassLoader appClassLoader = new AppClassLoader(file.getAbsolutePath(), file3.getAbsolutePath(), this.context.getClassLoader(), this.appDir);
        file.getPath();
        Constructor<?> declaredConstructor = appClassLoader.loadClass(str).getDeclaredConstructor(null);
        declaredConstructor.setAccessible(true);
        return (MIDlet) declaredConstructor.newInstance(null);
    }

    public LinkedHashMap<String, String> loadMIDletList() {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        Ub ub = new Ub(new File(this.appDir, "/converted.dex.conf"), false);
        HashMap map = ub.b;
        ErrorReporter errorReporter = C0101b.d;
        String strB = errorReporter.b();
        StringBuilder sb = new StringBuilder();
        if (strB != null) {
            sb.append(strB);
            sb.append("\n");
        }
        sb.append("MIDlet-Name: ");
        sb.append(ub.c());
        sb.append("\nMIDlet-Vendor: ");
        sb.append(ub.d());
        sb.append("\nMIDlet-Version: ");
        sb.append(ub.e());
        sb.append("\n");
        errorReporter.a(sb.toString());
        MIDlet.initProps(map);
        int i = 1;
        while (true) {
            String str = (String) map.get("MIDlet-" + i);
            if (str == null) {
                return linkedHashMap;
            }
            linkedHashMap.put(str.substring(str.lastIndexOf(44) + 1).trim(), str.substring(0, str.indexOf(44)).trim());
            i++;
        }
    }

    public void setLimitFps(int i) {
        if (i == -1) {
            Canvas.setLimitFps(this.params.t);
        } else {
            Canvas.setLimitFps(i);
        }
    }

    public void takeScreenshot(Canvas canvas, Ws<String> ws) {
        canvas.forceFlushToScreen();
        new Us(canvas.getScreenShot().d(Wr.b).a(Wr.c), new P5(29)).a(C0603p1.a()).b(ws);
    }
}
