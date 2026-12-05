import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.app.capture.AnimatedGifEncoder;
import org.microemu.app.ui.swing.ExtensionFileFilter;

public final class ao implements ActionListener {
   // $FF: synthetic field
   final Main a;

   public ao(Main var1) {
      this.a = var1;
   }

   public final void actionPerformed(ActionEvent var1) {
      if (Main.f(this.a) == null) {
         ExtensionFileFilter var4;
         (var4 = new ExtensionFileFilter("GIF files")).addExtension("gif");
         Main.c(this.a, new JFileChooser());
         Main.f(this.a).setFileFilter(var4);
         Main.f(this.a).setDialogTitle("Capture to GIF File...");
         Main.f(this.a).setCurrentDirectory(new File(Config.getRecentDirectory("recentCaptureDirectory")));
      }

      if (Main.f(this.a).showSaveDialog(this.a) == 0) {
         Config.setRecentDirectory("recentCaptureDirectory", Main.f(this.a).getCurrentDirectory().getAbsolutePath());
         String var5;
         if (!(var5 = Main.f(this.a).getSelectedFile().getName()).toLowerCase().endsWith(".gif") && var5.indexOf(46) == -1) {
            var5 = var5 + ".gif";
         }

         File var6 = new File(Main.f(this.a).getSelectedFile().getParentFile(), var5);
         if (var6.exists() && JOptionPane.showConfirmDialog(this.a, "Override the file:" + var6 + "?", "Question?", 0, 3) == 1) {
            return;
         }

         Main.a(this.a, new AnimatedGifEncoder());
         Main.g(this.a).start(var6.getAbsolutePath());
         Main.h(this.a).setEnabled(false);
         Main.i(this.a).setEnabled(true);
         this.a.emulatorContext.getDisplayComponent().addDisplayRepaintListener(new ap(this));
      }

   }
}
