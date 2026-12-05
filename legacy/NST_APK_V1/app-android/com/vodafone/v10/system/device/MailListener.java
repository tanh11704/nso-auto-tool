package com.vodafone.v10.system.device;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface MailListener {
    public static final int CBS = 3;
    public static final int MMS = 2;
    public static final int SMS = 1;
    public static final int WEB = 4;

    void received(int i);
}
