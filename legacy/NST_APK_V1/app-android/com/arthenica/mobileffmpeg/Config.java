package com.arthenica.mobileffmpeg;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import defpackage.V0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Config {
    public static final String MOBILE_FFMPEG_PIPE_PREFIX = "mf_pipe_";
    public static final int RETURN_CODE_CANCEL = 255;
    public static final int RETURN_CODE_SUCCESS = 0;
    public static final String TAG = "mobile-ffmpeg";
    private static Level activeLogLevel;
    private static int lastCreatedPipeIndex;
    private static Statistics lastReceivedStatistics;
    private static int lastReturnCode;
    private static LogCallback logCallbackFunction;
    private static StatisticsCallback statisticsCallbackFunction;

    /* JADX INFO: renamed from: com.arthenica.mobileffmpeg.Config$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$arthenica$mobileffmpeg$Level;

        static {
            int[] iArr = new int[Level.values().length];
            $SwitchMap$com$arthenica$mobileffmpeg$Level = iArr;
            try {
                iArr[Level.AV_LOG_QUIET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$arthenica$mobileffmpeg$Level[Level.AV_LOG_TRACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$arthenica$mobileffmpeg$Level[Level.AV_LOG_DEBUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$arthenica$mobileffmpeg$Level[Level.AV_LOG_STDERR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$arthenica$mobileffmpeg$Level[Level.AV_LOG_VERBOSE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$arthenica$mobileffmpeg$Level[Level.AV_LOG_INFO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$arthenica$mobileffmpeg$Level[Level.AV_LOG_WARNING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$arthenica$mobileffmpeg$Level[Level.AV_LOG_ERROR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$arthenica$mobileffmpeg$Level[Level.AV_LOG_FATAL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$arthenica$mobileffmpeg$Level[Level.AV_LOG_PANIC.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    static {
        boolean z;
        if (Build.VERSION.SDK_INT < 21) {
            List<String> externalLibraries = getExternalLibraries();
            if (externalLibraries.contains("tesseract") || externalLibraries.contains("x265") || externalLibraries.contains("snappy") || externalLibraries.contains("openh264") || externalLibraries.contains("rubberband")) {
                System.loadLibrary("c++_shared");
            }
            System.loadLibrary("cpufeatures");
            System.loadLibrary("avutil");
            System.loadLibrary("swscale");
            System.loadLibrary("swresample");
            System.loadLibrary("avcodec");
            System.loadLibrary("avformat");
            System.loadLibrary("avfilter");
            System.loadLibrary("avdevice");
        }
        if ("arm-v7a".equals(AbiDetect.getNativeAbi())) {
            z = true;
            if (AbiDetect.isNativeLTSBuild()) {
                try {
                    System.loadLibrary("mobileffmpeg_armv7a_neon");
                    try {
                        AbiDetect.setArmV7aNeonLoaded(true);
                    } catch (UnsatisfiedLinkError unused) {
                    }
                } catch (UnsatisfiedLinkError unused2) {
                    z = false;
                }
            } else {
                AbiDetect.setArmV7aNeonLoaded(true);
            }
            z = false;
        } else {
            z = false;
        }
        if (!z) {
            System.loadLibrary("mobileffmpeg");
        }
        String packageName = getPackageName();
        String abi = AbiDetect.getAbi();
        String version = getVersion();
        String buildDate = getBuildDate();
        StringBuilder sb = new StringBuilder("Loaded mobile-ffmpeg-");
        sb.append(packageName);
        sb.append("-");
        sb.append(abi);
        sb.append("-");
        sb.append(version);
        sb.append("-");
        sb.append(buildDate);
        sb.append(".");
        activeLogLevel = Level.from(getNativeLogLevel());
        lastReceivedStatistics = new Statistics();
        enableRedirection();
        lastCreatedPipeIndex = 0;
    }

    private Config() {
    }

    public static void closeFFmpegPipe(String str) {
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
    }

    private static native void disableNativeRedirection();

    public static void disableRedirection() {
        disableNativeRedirection();
    }

    public static void enableLogCallback(LogCallback logCallback) {
        logCallbackFunction = logCallback;
    }

    private static native void enableNativeRedirection();

    public static void enableRedirection() {
        enableNativeRedirection();
    }

    public static void enableStatisticsCallback(StatisticsCallback statisticsCallback) {
        statisticsCallbackFunction = statisticsCallback;
    }

    public static String getBuildDate() {
        return getNativeBuildDate();
    }

    public static List<String> getExternalLibraries() {
        return Packages.getExternalLibraries();
    }

    public static String getFFmpegVersion() {
        return getNativeFFmpegVersion();
    }

    public static String getLastCommandOutput() {
        String nativeLastCommandOutput = getNativeLastCommandOutput();
        return nativeLastCommandOutput != null ? nativeLastCommandOutput.replace('\r', '\n') : nativeLastCommandOutput;
    }

    public static Statistics getLastReceivedStatistics() {
        return lastReceivedStatistics;
    }

    public static int getLastReturnCode() {
        return lastReturnCode;
    }

    public static Level getLogLevel() {
        return activeLogLevel;
    }

    public static native String getNativeBuildDate();

    public static native String getNativeFFmpegVersion();

    public static native String getNativeLastCommandOutput();

    private static native int getNativeLogLevel();

    public static native String getNativeVersion();

    public static String getPackageName() {
        return Packages.getPackageName();
    }

    public static List<String> getSupportedCameraIds(Context context) {
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 24) {
            arrayList.addAll(CameraSupport.extractSupportedCameraIds(context));
        }
        return arrayList;
    }

    public static String getVersion() {
        return AbiDetect.isNativeLTSBuild() ? V0.q(getNativeVersion(), "-lts") : getNativeVersion();
    }

    public static boolean isLTSBuild() {
        return AbiDetect.isNativeLTSBuild();
    }

    private static void log(int i, byte[] bArr) {
        Level levelFrom = Level.from(i);
        String str = new String(bArr);
        if ((activeLogLevel != Level.AV_LOG_QUIET || i == Level.AV_LOG_STDERR.getValue()) && i <= activeLogLevel.getValue()) {
            LogCallback logCallback = logCallbackFunction;
            if (logCallback != null) {
                try {
                    logCallback.apply(new LogMessage(levelFrom, str));
                    return;
                } catch (Exception e) {
                    Log.e(TAG, "Exception thrown inside LogCallback block", e);
                    return;
                }
            }
            switch (AnonymousClass1.$SwitchMap$com$arthenica$mobileffmpeg$Level[levelFrom.ordinal()]) {
                case 7:
                    Log.w(TAG, str);
                    break;
                case 8:
                case 9:
                case 10:
                    Log.e(TAG, str);
                    break;
            }
        }
    }

    public static native void nativeFFmpegCancel();

    public static native int nativeFFmpegExecute(String[] strArr);

    public static native int nativeFFprobeExecute(String[] strArr);

    public static void printLastCommandOutput(int i) {
        String lastCommandOutput = getLastCommandOutput();
        do {
            if (lastCommandOutput.length() <= 4000) {
                Log.println(i, TAG, lastCommandOutput);
                lastCommandOutput = "";
            } else {
                int iLastIndexOf = lastCommandOutput.substring(0, 4000).lastIndexOf(10);
                if (iLastIndexOf < 0) {
                    Log.println(i, TAG, lastCommandOutput.substring(0, 4000));
                    lastCommandOutput = lastCommandOutput.substring(4000);
                } else {
                    Log.println(i, TAG, lastCommandOutput.substring(0, iLastIndexOf));
                    lastCommandOutput = lastCommandOutput.substring(iLastIndexOf);
                }
            }
        } while (lastCommandOutput.length() > 0);
    }

    public static String registerNewFFmpegPipe(Context context) {
        File cacheDir = context.getCacheDir();
        StringBuilder sb = new StringBuilder();
        sb.append(cacheDir);
        sb.append(File.separator);
        sb.append(MOBILE_FFMPEG_PIPE_PREFIX);
        int i = lastCreatedPipeIndex + 1;
        lastCreatedPipeIndex = i;
        sb.append(i);
        String string = sb.toString();
        closeFFmpegPipe(string);
        int iRegisterNewNativeFFmpegPipe = registerNewNativeFFmpegPipe(string);
        if (iRegisterNewNativeFFmpegPipe == 0) {
            return string;
        }
        Log.e(TAG, String.format("Failed to register new FFmpeg pipe %s. Operation failed with rc=%d.", string, Integer.valueOf(iRegisterNewNativeFFmpegPipe)));
        return null;
    }

    public static native int registerNewNativeFFmpegPipe(String str);

    public static void resetStatistics() {
        lastReceivedStatistics = new Statistics();
    }

    public static void setFontDirectory(Context context, String str, Map<String, String> map) {
        int i;
        Object obj;
        File file = new File(context.getCacheDir(), ".mobileffmpeg");
        if (!file.exists()) {
            boolean zMkdirs = file.mkdirs();
            StringBuilder sb = new StringBuilder("Created temporary font conf directory: ");
            sb.append(zMkdirs);
            sb.append(".");
        }
        File file2 = new File(file, "fonts.conf");
        if (file2.exists()) {
            boolean zDelete = file2.delete();
            StringBuilder sb2 = new StringBuilder("Deleted old temporary font configuration: ");
            sb2.append(zDelete);
            sb2.append(".");
        }
        StringBuilder sb3 = new StringBuilder("");
        if (map == null || map.size() <= 0) {
            i = 0;
        } else {
            map.entrySet();
            i = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (key != null && value != null && key.trim().length() > 0 && value.trim().length() > 0) {
                    sb3.append("        <match target=\"pattern\">\n                <test qual=\"any\" name=\"family\">\n");
                    sb3.append("                        <string>" + key + "</string>\n");
                    sb3.append("                </test>\n                <edit name=\"family\" mode=\"assign\" binding=\"same\">\n");
                    sb3.append("                        <string>" + value + "</string>\n");
                    sb3.append("                </edit>\n        </match>\n");
                    i++;
                }
            }
        }
        String str2 = "<?xml version=\"1.0\"?>\n<!DOCTYPE fontconfig SYSTEM \"fonts.dtd\">\n<fontconfig>\n    <dir>.</dir>\n    <dir>" + str + "</dir>\n" + ((Object) sb3) + "</fontconfig>";
        AtomicReference atomicReference = new AtomicReference();
        try {
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    atomicReference.set(fileOutputStream);
                    fileOutputStream.write(str2.getBytes());
                    fileOutputStream.flush();
                    String.format("Saved new temporary font configuration with %d font name mappings.", Integer.valueOf(i));
                    setFontconfigConfigurationPath(file.getAbsolutePath());
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("Font directory ");
                    sb4.append(str);
                    sb4.append(" registered successfully.");
                    if (atomicReference.get() != null) {
                        obj = atomicReference.get();
                        ((FileOutputStream) obj).close();
                    }
                } catch (Throwable th) {
                    if (atomicReference.get() != null) {
                        try {
                            ((FileOutputStream) atomicReference.get()).close();
                        } catch (IOException unused) {
                        }
                    }
                    throw th;
                }
            } catch (IOException e) {
                Log.e(TAG, "Failed to set font directory: " + str + ".", e);
                if (atomicReference.get() != null) {
                    obj = atomicReference.get();
                }
            }
        } catch (IOException unused2) {
        }
    }

    public static int setFontconfigConfigurationPath(String str) {
        return setNativeEnvironmentVariable("FONTCONFIG_PATH", str);
    }

    public static void setLastReturnCode(int i) {
        lastReturnCode = i;
    }

    public static void setLogLevel(Level level) {
        if (level != null) {
            activeLogLevel = level;
            setNativeLogLevel(level.getValue());
        }
    }

    public static native int setNativeEnvironmentVariable(String str, String str2);

    private static native void setNativeLogLevel(int i);

    private static void statistics(int i, float f, float f2, long j, int i2, double d, double d2) {
        lastReceivedStatistics.update(new Statistics(i, f, f2, j, i2, d, d2));
        StatisticsCallback statisticsCallback = statisticsCallbackFunction;
        if (statisticsCallback != null) {
            try {
                statisticsCallback.apply(lastReceivedStatistics);
            } catch (Exception e) {
                Log.e(TAG, "Exception thrown inside StatisticsCallback block", e);
            }
        }
    }
}
