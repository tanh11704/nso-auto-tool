package org.microemu.cldc.file;

import java.util.Enumeration;
import javax.microedition.io.file.FileSystemListener;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public interface FileSystemRegistryDelegate {
    boolean addFileSystemListener(FileSystemListener fileSystemListener);

    Enumeration listRoots();

    boolean removeFileSystemListener(FileSystemListener fileSystemListener);
}
