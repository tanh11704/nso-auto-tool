package javax.microedition.io.file;

import java.util.Enumeration;
import org.microemu.cldc.file.FileSystemRegistryDelegate;
import org.microemu.microedition.ImplFactory;

/* JADX INFO: loaded from: /Users/tanh11704/Documents/Codex/2026-11-30/t-i-c-3-file-auto-2/work/input/android-wrapper.dex */
public class FileSystemRegistry {
    private static FileSystemRegistryDelegate impl = (FileSystemRegistryDelegate) ImplFactory.getImplementation(FileSystemRegistry.class, FileSystemRegistryDelegate.class);

    public static boolean addFileSystemListener(FileSystemListener fileSystemListener) {
        return impl.addFileSystemListener(fileSystemListener);
    }

    public static Enumeration listRoots() {
        return impl.listRoots();
    }

    public static boolean removeFileSystemListener(FileSystemListener fileSystemListener) {
        return impl.removeFileSystemListener(fileSystemListener);
    }
}
