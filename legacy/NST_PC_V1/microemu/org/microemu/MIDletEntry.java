package org.microemu;

public class MIDletEntry {
   private String a;
   private Class b;

   public MIDletEntry(String var1, Class var2) {
      this.a = var1;
      this.b = var2;
   }

   public String getName() {
      return this.a;
   }

   public Class getMIDletClass() {
      return this.b;
   }
}
