package org.microemu;

import javax.microedition.midlet.MIDlet;

public abstract class MIDletAccess {
   public MIDlet midlet;
   private DisplayAccess a;

   public MIDletAccess(MIDlet var1) {
      this.midlet = var1;
   }

   public DisplayAccess getDisplayAccess() {
      return this.a;
   }

   public void setDisplayAccess(DisplayAccess var1) {
      this.a = var1;
   }

   public abstract void startApp();

   public abstract void pauseApp();

   public abstract void destroyApp(boolean var1);
}
