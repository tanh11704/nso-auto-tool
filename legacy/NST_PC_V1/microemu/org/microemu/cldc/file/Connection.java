package org.microemu.cldc.file;

import java.io.IOException;
import org.microemu.microedition.io.ConnectionImplementation;

public class Connection implements ConnectionImplementation {
   public static final String PROTOCOL = "file://";
   public static final int CONNECTIONTYPE_SYSTEM_FS = 0;
   private static int a = 0;

   public javax.microedition.io.Connection openConnection(String var1, int var2, boolean var3) {
      if (!var1.startsWith("file://")) {
         throw new IOException("Invalid Protocol " + var1);
      } else {
         return new FileSystemFileConnection((String)null, var1.substring(7), (FileSystemConnectorImpl)null);
      }
   }

   static int a() {
      return 0;
   }
}
