package org.microemu.cldc.file;

import java.util.Enumeration;
import javax.microedition.io.file.FileSystemListener;

public interface FileSystemRegistryDelegate {
   boolean addFileSystemListener(FileSystemListener var1);

   boolean removeFileSystemListener(FileSystemListener var1);

   Enumeration listRoots();
}
