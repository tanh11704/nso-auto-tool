import org.microemu.app.ui.Message;

final class K implements Runnable {
   private final String a;

   K(J var1, String var2) {
      this.a = var2;
   }

   public final void run() {
      Message.info("MIDlet requests that the device handle the following URL: " + this.a);
   }
}
