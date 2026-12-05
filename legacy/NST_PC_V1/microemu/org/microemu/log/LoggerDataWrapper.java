package org.microemu.log;

public class LoggerDataWrapper {
   private String a;

   public LoggerDataWrapper(boolean var1) {
      this.a = String.valueOf(var1);
   }

   public LoggerDataWrapper(long var1) {
      this.a = String.valueOf(var1);
   }

   public LoggerDataWrapper(Object var1) {
      this.a = String.valueOf(var1);
   }

   public LoggerDataWrapper(long var1, long var3) {
      this.a = var1 + " " + var3;
   }

   public LoggerDataWrapper(String var1, String var2) {
      this.a = var1 + " " + var2;
   }

   public String toString() {
      return this.a;
   }
}
