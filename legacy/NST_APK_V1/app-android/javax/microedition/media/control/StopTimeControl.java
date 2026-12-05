package javax.microedition.media.control;

import javax.microedition.media.Control;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface StopTimeControl extends Control {
    public static final long RESET = Long.MAX_VALUE;

    long getStopTime();

    void setStopTime(long j);
}
