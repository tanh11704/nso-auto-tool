package javax.microedition.util;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Vibrator;
import android.view.Display;
import android.view.WindowManager;
import defpackage.A0;
import defpackage.Da;
import defpackage.X9;
import defpackage.Yt;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import javax.microedition.lcdui.keyboard.VirtualKeyboard;
import javax.microedition.shell.AppClassLoader;
import javax.microedition.shell.MicroActivity;
import javax.microedition.shell.SlotRegistry;
import javax.microedition.shell.SlotSession;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class ContextHolder {
    private static Context appContext;
    private static WeakReference<MicroActivity> currentActivity;
    private static Display display;
    private static final ArrayList<ActivityResultListener> resultListeners = new ArrayList<>();
    private static boolean vibrationEnabled;
    private static Vibrator vibrator;
    private static VirtualKeyboard vk;

    public static void addActivityResultListener(ActivityResultListener activityResultListener) {
        ArrayList<ActivityResultListener> arrayList = resultListeners;
        if (arrayList.contains(activityResultListener)) {
            return;
        }
        arrayList.add(activityResultListener);
    }

    public static boolean deleteFile(String str) {
        return getFileByName(str).delete();
    }

    public static MicroActivity getActivity() {
        WeakReference<MicroActivity> weakReference = currentActivity;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public static Context getAppContext() {
        return appContext;
    }

    public static String getAssetAsString(String str) {
        StringBuilder sb = new StringBuilder();
        try {
            InputStream inputStreamOpen = getAppContext().getAssets().open(str);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charset.forName("UTF-8")));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb.append(line);
                        sb.append('\n');
                    } catch (Throwable th) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th2) {
                            try {
                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                            } catch (Exception unused) {
                            }
                        }
                        throw th;
                    }
                }
                bufferedReader.close();
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                return sb.toString();
            } catch (Throwable th3) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable th4) {
                        try {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                        } catch (Exception unused2) {
                        }
                    }
                }
                throw th3;
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static File getCacheDir() {
        File file = new File(Yt.d(new StringBuilder(), X9.b, "/cache"));
        return (file.isDirectory() || file.mkdirs()) ? file : getAppContext().getCacheDir();
    }

    private static Display getDisplay() {
        if (display == null) {
            Object systemService = getAppContext().getSystemService("window");
            systemService.getClass();
            display = ((WindowManager) systemService).getDefaultDisplay();
        }
        return display;
    }

    public static int getDisplayHeight() {
        return getDisplay().getHeight();
    }

    public static int getDisplayWidth() {
        return getDisplay().getWidth();
    }

    public static File getFileByName(String str) {
        return new File(AppClassLoader.getDataDir(), str);
    }

    public static InputStream getResourceAsStream(Class<?> cls, String str) {
        return AppClassLoader.getResourceAsStream(cls, str);
    }

    public static VirtualKeyboard getVk() {
        SlotSession slotSessionCurrent = SlotRegistry.current();
        if (slotSessionCurrent == null) {
            slotSessionCurrent = SlotRegistry.focused();
        }
        return slotSessionCurrent != null ? slotSessionCurrent.getVk() : vk;
    }

    private static boolean hasPermissions(Context context, String... strArr) {
        if (context == null || strArr == null) {
            return true;
        }
        for (String str : strArr) {
            if (Da.a(context, str) != 0) {
                return false;
            }
        }
        return true;
    }

    public static void notifyOnActivityResult(int i, int i2, Intent intent) {
        Iterator<ActivityResultListener> it = resultListeners.iterator();
        while (it.hasNext()) {
            it.next().onActivityResult(i, i2, intent);
        }
    }

    public static FileInputStream openFileInput(String str) {
        return new FileInputStream(getFileByName(str));
    }

    public static FileOutputStream openFileOutput(String str) throws FileNotFoundException {
        File file = new File(AppClassLoader.getDataDir());
        File file2 = new File(file, str);
        if (file.isDirectory() || file.mkdirs()) {
            return new FileOutputStream(file2);
        }
        throw new FileNotFoundException("Can't create directory: " + file);
    }

    public static void removeActivityResultListener(ActivityResultListener activityResultListener) {
        resultListeners.remove(activityResultListener);
    }

    public static boolean requestPermission(String str) {
        MicroActivity microActivity = currentActivity.get();
        if (microActivity == null) {
            return false;
        }
        if (Da.a(microActivity, str) == 0) {
            return true;
        }
        A0.f(microActivity, new String[]{str}, 0);
        return false;
    }

    public static boolean requestPermissions(String[] strArr) {
        MicroActivity microActivity = currentActivity.get();
        if (microActivity == null) {
            return false;
        }
        if (hasPermissions(microActivity, strArr)) {
            return true;
        }
        A0.f(microActivity, strArr, 0);
        return false;
    }

    public static void setApplication(Application application) {
        appContext = application;
    }

    public static void setCurrentActivity(MicroActivity microActivity) {
        currentActivity = new WeakReference<>(microActivity);
    }

    public static void setVibration(boolean z) {
        vibrationEnabled = z;
    }

    public static void setVk(VirtualKeyboard virtualKeyboard) {
        SlotSession slotSessionCurrent = SlotRegistry.current();
        if (slotSessionCurrent != null) {
            slotSessionCurrent.setVk(virtualKeyboard);
        }
        vk = virtualKeyboard;
    }

    public static boolean vibrate(int i) {
        if (!vibrationEnabled) {
            return false;
        }
        if (vibrator == null) {
            vibrator = (Vibrator) getAppContext().getSystemService("vibrator");
        }
        Vibrator vibrator2 = vibrator;
        if (vibrator2 == null || !vibrator2.hasVibrator()) {
            return false;
        }
        if (i > 0) {
            vibrator.vibrate(i);
            return true;
        }
        if (i < 0) {
            throw new IllegalStateException();
        }
        vibrator.cancel();
        return true;
    }

    public static void vibrateKey(int i) {
        if (vibrator == null) {
            vibrator = (Vibrator) getAppContext().getSystemService("vibrator");
        }
        Vibrator vibrator2 = vibrator;
        if (vibrator2 == null || !vibrator2.hasVibrator()) {
            return;
        }
        vibrator.vibrate(i);
    }
}
