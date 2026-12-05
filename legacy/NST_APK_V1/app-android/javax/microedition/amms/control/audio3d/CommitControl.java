package javax.microedition.amms.control.audio3d;

import javax.microedition.media.Control;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface CommitControl extends Control {
    void commit();

    boolean isDeferred();

    void setDeferred(boolean z);
}
