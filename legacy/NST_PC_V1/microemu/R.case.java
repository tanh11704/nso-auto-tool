import java.awt.Desktop;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URI;
import org.microemu.app.Main;

public final class R implements ActionListener {
   private Main a;

   public R(Main var1) {
      this.a = var1;
   }

   public final void actionPerformed(ActionEvent var1) {
      try {
         Desktop.getDesktop().browse(new URI("https://nsotien.com/"));
      } catch (Exception var5) {
         try {
            Runtime.getRuntime().exec("rundll32 url.dll,FileProtocolHandler https://nsotien.com/");
         } catch (Exception var4) {
         }
      }

   }
}
