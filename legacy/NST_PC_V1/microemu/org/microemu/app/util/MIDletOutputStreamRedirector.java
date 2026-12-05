package org.microemu.app.util;

import java.io.PrintStream;
import org.microemu.log.Logger;

public class MIDletOutputStreamRedirector extends PrintStream {
   public static final PrintStream out = new MIDletOutputStreamRedirector(false);
   public static final PrintStream err = new MIDletOutputStreamRedirector(true);
   private boolean a;
   private static Class b;
   private static Class c;

   private MIDletOutputStreamRedirector(boolean var1) {
      super(new .bh(var1));
      this.a = var1;
   }

   public void print(boolean var1) {
      super.print(var1);
   }

   public void print(char var1) {
      super.print(var1);
   }

   public void print(char[] var1) {
      super.print(var1);
   }

   public void print(double var1) {
      super.print(var1);
   }

   public void print(float var1) {
      super.print(var1);
   }

   public void print(int var1) {
      super.print(var1);
   }

   public void print(long var1) {
      super.print(var1);
   }

   public void print(Object var1) {
      super.print(var1);
   }

   public void print(String var1) {
      super.print(var1);
   }

   public void println() {
      super.println();
   }

   public void println(boolean var1) {
      super.println(var1);
   }

   public void println(char var1) {
      super.println(var1);
   }

   public void println(char[] var1) {
      super.println(var1);
   }

   public void println(double var1) {
      super.println(var1);
   }

   public void println(float var1) {
      super.println(var1);
   }

   public void println(int var1) {
      super.println(var1);
   }

   public void println(long var1) {
      super.println(var1);
   }

   public void println(Object var1) {
      super.flush();
      if (this.a) {
         Logger.error(var1);
      } else {
         Logger.info(var1);
      }
   }

   public void println(String var1) {
      super.flush();
      if (this.a) {
         Logger.error(var1);
      } else {
         Logger.info(var1);
      }
   }

   public void write(byte[] var1, int var2, int var3) {
      super.write(var1, var2, var3);
   }

   public void write(int var1) {
      super.write(var1);
   }

   private static Class a(String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var1) {
         throw (new NoClassDefFoundError()).initCause(var1);
      }
   }

   static {
      Logger.addLogOrigin(b == null ? (b = a("org.microemu.app.util.MIDletOutputStreamRedirector")) : b);
      Logger.addLogOrigin(c == null ? (c = a("bh")) : c);
   }
}
