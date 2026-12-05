import org.microemu.app.ui.Message;

final class c implements Runnable {
   private final String a;

   c(b var1, String var2) {
      this.a = var2;
   }

   public final void run() {
      Message.info("MIDlet requests that the device handle the following URL: " + this.a);
   }
}
