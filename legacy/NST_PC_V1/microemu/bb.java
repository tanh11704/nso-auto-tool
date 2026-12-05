import org.microemu.app.ui.Message;

final class bb implements Runnable {
   private final String a;

   bb(ba var1, String var2) {
      this.a = var2;
   }

   public final void run() {
      Message.info("MIDlet requests that the device handle the following URL: " + this.a);
   }
}
