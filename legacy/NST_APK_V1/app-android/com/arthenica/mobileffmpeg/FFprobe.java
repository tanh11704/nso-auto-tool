package com.arthenica.mobileffmpeg;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class FFprobe {
    private FFprobe() {
    }

    public static int execute(String[] strArr) {
        int iNativeFFprobeExecute = Config.nativeFFprobeExecute(strArr);
        Config.setLastReturnCode(iNativeFFprobeExecute);
        return iNativeFFprobeExecute;
    }

    public static MediaInformation getMediaInformation(String str) {
        if (execute(new String[]{"-v", "info", "-hide_banner", "-i", str}) == 0) {
            return MediaInformationParser.from(Config.getLastCommandOutput());
        }
        Config.getLastCommandOutput();
        return null;
    }

    public static int execute(String str) {
        return execute(FFmpeg.parseArguments(str));
    }

    public static MediaInformation getMediaInformation(String str, Long l) {
        return getMediaInformation(str);
    }
}
