import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import javax.swing.JFileChooser;
import org.microemu.app.Common;
import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.app.ui.swing.ExtensionFileFilter;
import org.microemu.app.util.IOUtils;

public final class af implements ActionListener {
   // $FF: synthetic field
   private Main a;

   public af(Main var1) {
      this.a = var1;
      super();
   }

   public final void actionPerformed(ActionEvent var1) {
      if (Main.b(this.a) == null) {
         ExtensionFileFilter var2;
         (var2 = new ExtensionFileFilter("MIDlet files")).addExtension("jad");
         var2.addExtension("jar");
         Main.a(this.a, new JFileChooser());
         Main.b(this.a).setFileFilter(var2);
         Main.b(this.a).setDialogTitle("Open MIDlet File...");
         Main.b(this.a).setCurrentDirectory(new File(Config.getRecentDirectory("recentJadDirectory")));
      }

      if (Main.b(this.a).showOpenDialog(this.a) == 0) {
         Config.setRecentDirectory("recentJadDirectory", Main.b(this.a).getCurrentDirectory().getAbsolutePath());
         Common.openMIDletUrlSafe(IOUtils.getCanonicalFileURL(Main.b(this.a).getSelectedFile()));
         if (Main.c(this.a) != null) {
            Main.c(this.a).refresh();
         }
      }

   }
}
