package org.microemu.util;

public class JadMidletEntry {
   private String a;
   private String b;
   private String c;

   JadMidletEntry(String var1, String var2, String var3) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
   }

   public String getClassName() {
      return this.c;
   }

   public String getName() {
      return this.a;
   }

   public String toString() {
      return this.a + "+" + this.b + "+" + this.c;
   }
}
