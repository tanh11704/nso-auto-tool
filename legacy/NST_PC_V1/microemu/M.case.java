import org.microemu.app.ui.Message;

final class M implements Runnable {
   // $FF: synthetic field
   private String a;

   M(L var1, String var2) {
      this.a = var2;
      super();
   }

   public final void run() {
      Message.info("MIDlet requests that the device handle the following URL: " + this.a);
   }
}
