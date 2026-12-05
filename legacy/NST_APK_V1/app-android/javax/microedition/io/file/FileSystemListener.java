package javax.microedition.io.file;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface FileSystemListener {
    public static final int ROOT_ADDED = 0;
    public static final int ROOT_REMOVED = 1;

    void rootChanged(int i, String str);
}
