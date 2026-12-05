package com.nokia.mid.ui;

import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class DeviceControl {
    public static int getUserInactivityTime() {
        return 0;
    }

    public static void startVibra(int i, long j) {
        if (i < 0 || i > 100) {
            throw new IllegalArgumentException();
        }
        ContextHolder.vibrate(j < 0 ? 0 : (int) j);
    }

    public static void stopVibra() {
        ContextHolder.vibrate(0);
    }

    public static void resetUserInactivityTime() {
    }

    public static void flashLights(long j) {
    }

    public static void setLights(int i, int i2) {
    }
}
