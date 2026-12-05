package com.arthenica.mobileffmpeg;

import java.util.ArrayList;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class FFmpeg {
    private FFmpeg() {
    }

    public static void cancel() {
        Config.nativeFFmpegCancel();
    }

    public static int execute(String[] strArr) {
        int iNativeFFmpegExecute = Config.nativeFFmpegExecute(strArr);
        Config.setLastReturnCode(iNativeFFmpegExecute);
        return iNativeFFmpegExecute;
    }

    public static String[] parseArguments(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (i < str.length()) {
            Character chValueOf = i > 0 ? Character.valueOf(str.charAt(i - 1)) : null;
            char cCharAt = str.charAt(i);
            if (cCharAt == ' ') {
                if (z || z2) {
                    sb.append(cCharAt);
                } else if (sb.length() > 0) {
                    arrayList.add(sb.toString());
                    sb = new StringBuilder();
                }
            } else if (cCharAt != '\'' || (chValueOf != null && chValueOf.charValue() == '\\')) {
                if (cCharAt != '\"' || (chValueOf != null && chValueOf.charValue() == '\\')) {
                    sb.append(cCharAt);
                } else if (z2) {
                    z2 = false;
                } else if (z) {
                    sb.append(cCharAt);
                } else {
                    z2 = true;
                }
            } else if (z) {
                z = false;
            } else if (z2) {
                sb.append(cCharAt);
            } else {
                z = true;
            }
            i++;
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static int execute(String str, String str2) {
        String[] strArrSplit;
        if (str == null) {
            strArrSplit = new String[]{""};
        } else {
            if (str2 == null) {
                str2 = " ";
            }
            strArrSplit = str.split(str2);
        }
        return execute(strArrSplit);
    }

    public static int execute(String str) {
        return execute(parseArguments(str));
    }
}
