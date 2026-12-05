package com.kddi.system;

import javax.microedition.util.ContextHolder;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class PhoneSystem {
    public static int getKeyState(boolean z) {
        return ContextHolder.getVk().getKeyStatesVodafone();
    }
}
