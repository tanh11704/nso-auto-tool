package javax.microedition.io.file;

import java.util.Enumeration;
import org.microemu.cldc.file.FileSystemRegistryDelegate;
import org.microemu.microedition.ImplFactory;

public class FileSystemRegistry {
   private static FileSystemRegistryDelegate impl;
   static Class class$javax$microedition$io$file$FileSystemRegistry;
   static Class class$org$microemu$cldc$file$FileSystemRegistryDelegate;

   private FileSystemRegistry() {
   }

   public static boolean addFileSystemListener(FileSystemListener var0) {
      return impl.addFileSystemListener(var0);
   }

   public static boolean removeFileSystemListener(FileSystemListener var0) {
      return impl.removeFileSystemListener(var0);
   }

   public static Enumeration listRoots() {
      return impl.listRoots();
   }

   static Class class$(String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var1) {
         throw (new NoClassDefFoundError()).initCause(var1);
      }
   }

   static {
      impl = (FileSystemRegistryDelegate)ImplFactory.getImplementation(class$javax$microedition$io$file$FileSystemRegistry == null ? (class$javax$microedition$io$file$FileSystemRegistry = class$("javax.microedition.io.file.FileSystemRegistry")) : class$javax$microedition$io$file$FileSystemRegistry, class$org$microemu$cldc$file$FileSystemRegistryDelegate == null ? (class$org$microemu$cldc$file$FileSystemRegistryDelegate = class$("org.microemu.cldc.file.FileSystemRegistryDelegate")) : class$org$microemu$cldc$file$FileSystemRegistryDelegate);
   }
}
