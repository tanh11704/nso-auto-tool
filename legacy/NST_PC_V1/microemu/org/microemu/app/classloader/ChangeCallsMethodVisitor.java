package org.microemu.app.classloader;

import java.util.HashMap;

public class ChangeCallsMethodVisitor extends .cw implements .cz {
   private static final String h;
   private static String i;
   private static String j;
   private static String k;
   private HashMap l;
   private InstrumentationConfig m;
   private static Class n;
   private static Class o;
   private static Class p;
   private static Class q;

   public ChangeCallsMethodVisitor(.cx var1, InstrumentationConfig var2) {
      super(var1);
      this.m = var2;
   }

   public static String codeName(Class var0) {
      return var0.getName().replace('.', '/');
   }

   public void visitFieldInsn(int var1, String var2, String var3, String var4) {
      switch (var1) {
         case 178:
            if (var3.equals("out") && var2.equals("java/lang/System")) {
               this.mv.visitFieldInsn(var1, i, var3, var4);
               return;
            } else if (var3.equals("err") && var2.equals("java/lang/System")) {
               this.mv.visitFieldInsn(var1, i, var3, var4);
               return;
            }
         default:
            this.mv.visitFieldInsn(var1, var2, var3, var4);
      }
   }

   public void visitMethodInsn(int var1, String var2, String var3, String var4) {
      switch (var1) {
         case 182:
            if (var3.equals("getResourceAsStream") && var2.equals("java/lang/Class")) {
               this.mv.visitMethodInsn(184, k, var3, "(Ljava/lang/Class;Ljava/lang/String;)Ljava/io/InputStream;");
               return;
            }

            if (var3.equals("printStackTrace") && var2.equals("java/lang/Throwable")) {
               this.mv.visitMethodInsn(184, h, var3, "(Ljava/lang/Throwable;)V");
               return;
            }
            break;
         case 183:
            if (this.m.isEnhanceThreadCreation() && var3.equals("<init>")) {
               if (var2.equals("java/util/Timer")) {
                  var2 = codeName(o == null ? (o = a("org.microemu.app.util.MIDletTimer")) : o);
               } else if (var2.equals("java/util/TimerTask")) {
                  var2 = codeName(p == null ? (p = a("org.microemu.app.util.MIDletTimerTask")) : p);
               } else if (var2.equals("java/lang/Thread")) {
                  var2 = codeName(q == null ? (q = a("org.microemu.app.util.MIDletThread")) : q);
               }
            }
            break;
         case 184:
            if (var3.equals("getProperty") && var2.equals("java/lang/System")) {
               this.mv.visitMethodInsn(var1, j, var3, var4);
               return;
            }
      }

      this.mv.visitMethodInsn(var1, var2, var3, var4);
   }

   public void visitTypeInsn(int var1, String var2) {
      if (var1 == 187 && this.m.isEnhanceThreadCreation()) {
         if ("java/util/Timer".equals(var2)) {
            var2 = codeName(o == null ? (o = a("org.microemu.app.util.MIDletTimer")) : o);
         } else if ("java/util/TimerTask".equals(var2)) {
            var2 = codeName(p == null ? (p = a("org.microemu.app.util.MIDletTimerTask")) : p);
         } else if ("java/lang/Thread".equals(var2)) {
            var2 = codeName(q == null ? (q = a("org.microemu.app.util.MIDletThread")) : q);
         }
      }

      this.mv.visitTypeInsn(var1, var2);
   }

   public void visitTryCatchBlock(.cv var1, .cv var2, .cv var3, String var4) {
      if (this.m.isEnhanceCatchBlock() && var4 != null) {
         if (this.l == null) {
            this.l = new HashMap();
         }

         .au var5;
         if ((var5 = (.au)this.l.get(var3)) == null) {
            var5 = new .au(var4);
            this.l.put(var3, var5);
         }

         this.mv.visitTryCatchBlock(var1, var2, var5.a, var4);
      } else {
         this.mv.visitTryCatchBlock(var1, var2, var3, var4);
      }
   }

   public void visitLabel(.cv var1) {
      .au var2;
      if (this.m.isEnhanceCatchBlock() && this.l != null && (var2 = (.au)this.l.get(var1)) != null) {
         this.mv.visitLabel(var2.a);
         this.mv.visitMethodInsn(184, h, "handleCatchThrowable", "(Ljava/lang/Throwable;)Ljava/lang/Throwable;");
         this.mv.visitTypeInsn(192, var2.b);
      }

      this.mv.visitLabel(var1);
   }

   private static Class a(String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var1) {
         throw (new NoClassDefFoundError()).initCause(var1);
      }
   }

   static {
      i = h = codeName(n == null ? (n = a("org.microemu.Injected")) : n);
      j = h;
      k = h;
   }
}
