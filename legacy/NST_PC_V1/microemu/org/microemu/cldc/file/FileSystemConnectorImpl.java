package org.microemu.cldc.file;

import java.io.IOException;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.List;
import java.util.Vector;
import org.microemu.microedition.ImplementationUnloadable;
import org.microemu.microedition.io.ConnectorAdapter;

public class FileSystemConnectorImpl extends ConnectorAdapter implements ImplementationUnloadable {
   public static final String PROTOCOL = "file://";
   private AccessControlContext b = AccessController.getContext();
   private String c;
   List a = new Vector();

   FileSystemConnectorImpl(String var1) {
      this.c = var1;
   }

   public javax.microedition.io.Connection open(String var1, int var2, boolean var3) {
      if (!var1.startsWith("file://")) {
         throw new IOException("Invalid Protocol " + var1);
      } else {
         javax.microedition.io.Connection var4 = (javax.microedition.io.Connection)a(new .bp(this, var1), this.b);
         this.a.add(var4);
         return var4;
      }
   }

   static Object a(PrivilegedExceptionAction var0, AccessControlContext var1) {
      try {
         return AccessController.doPrivileged(var0, var1);
      } catch (PrivilegedActionException var2) {
         if (var2.getCause() instanceof IOException) {
            throw (IOException)var2.getCause();
         } else {
            throw new IOException(var2.toString());
         }
      }
   }

   public void unregisterImplementation() {
      FileSystem.unregisterImplementation(this);
   }

   public static String a(FileSystemConnectorImpl var0) {
      return var0.c;
   }
}
