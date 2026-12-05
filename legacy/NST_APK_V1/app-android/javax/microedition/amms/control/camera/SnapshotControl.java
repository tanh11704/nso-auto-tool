package javax.microedition.amms.control.camera;

import javax.microedition.media.Control;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface SnapshotControl extends Control {
    public static final int FREEZE = -2;
    public static final int FREEZE_AND_CONFIRM = -1;
    public static final String SHOOTING_STOPPED = "SHOOTING_STOPPED";
    public static final String STORAGE_ERROR = "STORAGE_ERROR";
    public static final String WAITING_UNFREEZE = "WAITING_UNFREEZE";

    String getDirectory();

    String getFilePrefix();

    String getFileSuffix();

    void setDirectory(String str);

    void setFilePrefix(String str);

    void setFileSuffix(String str);

    void start(int i);

    void stop();

    void unfreeze(boolean z);
}
