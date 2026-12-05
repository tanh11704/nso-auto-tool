package org.microemu.app.classloader;

import java.io.IOException;
import java.io.InputStream;
import org.microemu.log.Logger;

public class ClassPreprocessor {
   public static byte[] instrument(InputStream var0, InstrumentationConfig var1) {
      try {
         .cm var4 = new .cm(var0);
         .co var2 = new .co(0);
         ChangeCallsClassVisitor var5 = new ChangeCallsClassVisitor(var2, var1);
         var4.a(var5, 0);
         return var2.a();
      } catch (IOException var3) {
         Logger.error("Error loading MIDlet class", (Throwable)var3);
         return null;
      }
   }
}
