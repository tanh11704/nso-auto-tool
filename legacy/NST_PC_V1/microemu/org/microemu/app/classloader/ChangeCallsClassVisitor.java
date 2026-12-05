package org.microemu.app.classloader;

import java.util.HashMap;
import java.util.Map;
import org.microemu.log.Logger;

public class ChangeCallsClassVisitor extends .cl {
   private InstrumentationConfig a;
   private static Map b;
   private static Class c;
   private static Class d;
   private static Class e;

   public ChangeCallsClassVisitor(.cn var1, InstrumentationConfig var2) {
      super(var1);
      this.a = var2;
   }

   public void visit(int var1, int var2, String var3, String var4, String var5, String[] var6) {
      if ((255 & var1) >= 49) {
         String var7 = (String)b.get(var1);
         Logger.warn("Loading MIDlet class " + var3 + " of version " + var1 + (var7 == null ? "" : " " + var7));
      }

      if (this.a.isEnhanceThreadCreation()) {
         if (var5.equals("java/lang/Thread")) {
            var5 = ChangeCallsMethodVisitor.codeName(c == null ? (c = a("org.microemu.app.util.MIDletThread")) : c);
         } else if (var5.equals("java/util/Timer")) {
            var5 = ChangeCallsMethodVisitor.codeName(d == null ? (d = a("org.microemu.app.util.MIDletTimer")) : d);
         } else if (var5.equals("java/util/TimerTask")) {
            var5 = ChangeCallsMethodVisitor.codeName(e == null ? (e = a("org.microemu.app.util.MIDletTimerTask")) : e);
         }
      }

      super.visit(var1, var2, var3, var4, var5, var6);
   }

   public .cx visitMethod(int var1, String var2, String var3, String var4, String[] var5) {
      return new ChangeCallsMethodVisitor(super.visitMethod(var1, var2, var3, var4, var5), this.a);
   }

   private static Class a(String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var1) {
         throw (new NoClassDefFoundError()).initCause(var1);
      }
   }

   static {
      (b = new HashMap()).put(196653, "1.1");
      b.put(196654, "1.2");
      b.put(47, "1.3");
      b.put(48, "1.4");
      b.put(49, "1.5");
      b.put(50, "1.6");
   }
}
