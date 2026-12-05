package com.vodafone.v10.system.device;

import javax.microedition.lcdui.keyboard.VirtualKeyboard;
import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class DeviceControl {
    public static final int BACK_LIGHT = 5;
    public static final int BATTERY = 1;
    public static final int EIGHT_DIRECTIONS = 6;
    public static final int FIELD_INTENSITY = 2;
    public static final int KEY_STATE = 3;
    public static final int VIBRATION = 4;
    private static DeviceControl instance;

    public static synchronized DeviceControl getDefaultDeviceControl() {
        try {
            if (instance == null) {
                instance = new DeviceControl();
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    public int getDeviceState(int i) {
        if (i == 1 || i == 2) {
            return 100;
        }
        if (i != 3) {
            throw new IllegalStateException();
        }
        VirtualKeyboard vk = ContextHolder.getVk();
        if (vk == null) {
            return 0;
        }
        return vk.getKeyStatesVodafone();
    }

    public boolean getKeyRepeatState(int i) {
        return false;
    }

    public boolean isDeviceActive(int i) {
        return false;
    }

    public boolean setDeviceActive(int i, boolean z) {
        if (i == 4) {
            ContextHolder.vibrate(z ? 2000 : 0);
            return true;
        }
        if (i == 5 || i == 6) {
            return true;
        }
        throw new IllegalStateException();
    }

    public boolean setKeyRepeatState(int i, boolean z) {
        return false;
    }

    public static void setMailListener(MailListener mailListener) {
    }

    public static void setRingStateListener(RingStateListener ringStateListener) {
    }

    public static void setScheduledAlarmListener(ScheduledAlarmListener scheduledAlarmListener) {
    }

    public static void setTelephonyListener(TelephonyListener telephonyListener) {
    }

    public void blink(int i, int i2, int i3) {
    }
}
