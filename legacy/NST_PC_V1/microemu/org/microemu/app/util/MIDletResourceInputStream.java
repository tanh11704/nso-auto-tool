package org.microemu.app.util;

import java.io.InputStream;

public class MIDletResourceInputStream extends InputStream {
   private InputStream a;

   public MIDletResourceInputStream(InputStream var1) {
      this.a = var1;
   }

   public int available() {
      return this.a.available();
   }

   public int read() {
      return this.a.read();
   }

   public int read(byte[] var1) {
      int var2 = 0;

      int var3;
      do {
         if ((var3 = this.a.read(var1, var2, var1.length - var2)) != -1) {
            if ((var2 += var3) == var1.length) {
               return var2;
            }
         } else if (var2 != 0) {
            return var2;
         }
      } while(var3 != -1);

      return -1;
   }
}
