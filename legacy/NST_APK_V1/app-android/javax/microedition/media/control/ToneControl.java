package javax.microedition.media.control;

import javax.microedition.media.Control;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface ToneControl extends Control {
    public static final byte BLOCK_END = -6;
    public static final byte BLOCK_START = -5;
    public static final byte C4 = 60;
    public static final byte PLAY_BLOCK = -7;
    public static final byte REPEAT = -9;
    public static final byte RESOLUTION = -4;
    public static final byte SET_VOLUME = -8;
    public static final byte SILENCE = -1;
    public static final byte TEMPO = -3;
    public static final byte VERSION = -2;

    void setSequence(byte[] bArr);
}
