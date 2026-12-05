package com.samsung.util;

import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Vibration {
    public static boolean isSupported() {
        return true;
    }

    public static void start(int i, int i2) {
        ContextHolder.vibrate(i * 1000);
    }

    public static void stop() {
        ContextHolder.vibrate(0);
    }
}
