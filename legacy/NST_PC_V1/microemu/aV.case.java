import org.microemu.app.ui.swing.SwingLogConsoleDialog;

public final class aV implements Runnable {
   private final SwingLogConsoleDialog a;

   private aV(SwingLogConsoleDialog var1) {
      this.a = var1;
   }

   private String a() {
      synchronized(SwingLogConsoleDialog.a(this.a)) {
         if (SwingLogConsoleDialog.a(this.a).isEmpty()) {
            return null;
         } else {
            String var2 = (String)SwingLogConsoleDialog.a(this.a).firstElement();
            SwingLogConsoleDialog.a(this.a).removeElementAt(0);
            return var2;
         }
      }
   }

   public final void run() {
      String var1;
      while((var1 = this.a()) != null) {
         SwingLogConsoleDialog.b(this.a).append(var1);
      }

   }

   public aV(SwingLogConsoleDialog var1, byte var2) {
      this(var1);
   }
}
