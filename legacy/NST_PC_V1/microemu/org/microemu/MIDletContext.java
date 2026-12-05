package org.microemu;

import javax.microedition.midlet.MIDlet;
import org.microemu.app.launcher.Launcher;

public class MIDletContext {
   private MIDletAccess a;

   public MIDletAccess getMIDletAccess() {
      return this.a;
   }

   protected void setMIDletAccess(MIDletAccess var1) {
      this.a = var1;
   }

   public MIDlet getMIDlet() {
      return this.a == null ? null : this.a.midlet;
   }

   public boolean isLauncher() {
      return this.getMIDlet() instanceof Launcher;
   }
}
