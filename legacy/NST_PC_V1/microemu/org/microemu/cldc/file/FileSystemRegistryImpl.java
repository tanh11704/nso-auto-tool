package org.microemu.cldc.file;

import java.security.AccessControlContext;
import java.security.AccessController;
import java.util.Enumeration;
import javax.microedition.io.file.FileSystemListener;
import org.microemu.microedition.Implementation;

public class FileSystemRegistryImpl implements FileSystemRegistryDelegate, Implementation {
   private AccessControlContext a;
   private String b;
   private String c;

   public FileSystemRegistryImpl() {
      this.a = AccessController.getContext();
   }

   public FileSystemRegistryImpl(String var1, String var2) {
      this();
      this.b = var1;
      this.c = var2;
   }

   public Enumeration listRoots() {
      switch (Connection.a()) {
         case 0:
            return (Enumeration)AccessController.doPrivileged(new .bM(this), this.a);
         default:
            throw new RuntimeException("Invalid connectionType configuration");
      }
   }

   public boolean addFileSystemListener(FileSystemListener var1) {
      return false;
   }

   public boolean removeFileSystemListener(FileSystemListener var1) {
      return false;
   }

   public static String a(FileSystemRegistryImpl var0) {
      return var0.b;
   }

   public static String b(FileSystemRegistryImpl var0) {
      return var0.c;
   }
}
