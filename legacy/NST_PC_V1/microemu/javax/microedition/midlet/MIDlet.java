package javax.microedition.midlet;

import org.microemu.MIDletBridge;

public abstract class MIDlet {
   private boolean destroyed;

   public MIDlet() {
      MIDletBridge.registerMIDletAccess(new .F(this));
   }

   public abstract void startApp();

   public abstract void pauseApp();

   public abstract void destroyApp(boolean var1);

   public final int checkPermission(String var1) {
      return MIDletBridge.checkPermission(var1);
   }

   public final String getAppProperty(String var1) {
      return MIDletBridge.getAppProperty(var1);
   }

   public final void notifyDestroyed() {
      this.destroyed = true;
      MIDletBridge.notifyDestroyed();
   }

   public final void notifyPaused() {
   }

   public final boolean platformRequest(String var1) {
      return MIDletBridge.platformRequest(var1);
   }

   public final void resumeRequest() {
   }

   public static boolean access$002(MIDlet var0, boolean var1) {
      return var0.destroyed = var1;
   }

   public static boolean access$000(MIDlet var0) {
      return var0.destroyed;
   }
}
