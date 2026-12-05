package com.siemens.mp.game;

import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class Vibrator {
    public static void startVibrator() {
        ContextHolder.vibrate(3000);
    }

    public static void stopVibrator() {
        ContextHolder.vibrate(0);
    }

    public static void triggerVibrator(int i) {
        ContextHolder.vibrate(Math.max(i, 0));
    }
}
