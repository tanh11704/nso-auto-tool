package com.vodafone.v10.system.media;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface MediaPlayerListener {
    public static final int PAUSED = 2;
    public static final int PLAYED = 0;
    public static final int STOPPED = 1;

    void mediaStateChanged(int i);
}
