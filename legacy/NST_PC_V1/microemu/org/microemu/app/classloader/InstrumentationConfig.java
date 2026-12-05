package org.microemu.app.classloader;

public class InstrumentationConfig {
   private boolean a = false;
   private boolean b = false;

   public boolean isEnhanceCatchBlock() {
      return this.b;
   }

   public void setEnhanceCatchBlock(boolean var1) {
      this.b = var1;
   }

   public boolean isEnhanceThreadCreation() {
      return this.a;
   }

   public void setEnhanceThreadCreation(boolean var1) {
      this.a = var1;
   }
}
