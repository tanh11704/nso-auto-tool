package javax.microedition.amms.control.audioeffect;

import javax.microedition.media.Control;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface ReverbSourceControl extends Control {
    public static final int DISCONNECT = Integer.MAX_VALUE;

    int getRoomLevel();

    void setRoomLevel(int i);
}
