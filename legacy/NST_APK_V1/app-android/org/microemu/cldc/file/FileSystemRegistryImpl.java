package org.microemu.cldc.file;

import java.util.Enumeration;
import javax.microedition.io.file.FileSystemListener;
import org.microemu.microedition.Implementation;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class FileSystemRegistryImpl implements FileSystemRegistryDelegate, Implementation {
    @Override // org.microemu.cldc.file.FileSystemRegistryDelegate
    public boolean addFileSystemListener(FileSystemListener fileSystemListener) {
        return false;
    }

    @Override // org.microemu.cldc.file.FileSystemRegistryDelegate
    public Enumeration listRoots() {
        if (Connection.getConnectionType() == 0) {
            return FileSystemFileConnection.listRoots();
        }
        throw new RuntimeException("Invalid connectionType configuration");
    }

    @Override // org.microemu.cldc.file.FileSystemRegistryDelegate
    public boolean removeFileSystemListener(FileSystemListener fileSystemListener) {
        return false;
    }
}
