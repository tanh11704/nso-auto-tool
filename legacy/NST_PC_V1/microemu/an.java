import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.Iterator;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.app.classloader.MIDletClassLoader;
import org.microemu.app.ui.Message;
import org.microemu.app.ui.swing.ExtensionFileFilter;
import org.microemu.app.util.AppletProducer;
import org.microemu.app.util.DeviceEntry;
import org.microemu.app.util.IOUtils;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.DeviceImpl;
import org.microemu.log.Logger;
import org.microemu.util.JadMidletEntry;

public final class an implements ActionListener {
   // $FF: synthetic field
   private Main a;

   public an(Main var1) {
      this.a = var1;
      super();
   }

   public final void actionPerformed(ActionEvent var1) {
      if (Main.e(this.a) == null) {
         ExtensionFileFilter var11;
         (var11 = new ExtensionFileFilter("HTML files")).addExtension("html");
         Main.b(this.a, new JFileChooser());
         Main.e(this.a).setFileFilter(var11);
         Main.e(this.a).setDialogTitle("Save for Web...");
         Main.e(this.a).setCurrentDirectory(new File(Config.getRecentDirectory("recentSaveForWebDirectory")));
      }

      if (Main.e(this.a).showSaveDialog(this.a) == 0) {
         Config.setRecentDirectory("recentSaveForWebDirectory", Main.e(this.a).getCurrentDirectory().getAbsolutePath());
         File var12 = Main.e(this.a).getSelectedFile().getParentFile();
         String var2;
         if (!(var2 = Main.e(this.a).getSelectedFile().getName()).toLowerCase().endsWith(".html") && var2.indexOf(46) == -1) {
            var2 = var2 + ".html";
         }

         String var3 = MIDletClassLoader.getClassResourceName(this.getClass().getName());
         String var4;
         int var5 = (var4 = this.getClass().getClassLoader().getResource(var3).getPath()).indexOf(58);
         var3 = var4.substring(var5 + 1, var4.length() - var3.length());
         File var15 = new File((new File(var3)).getParent(), "lib");
         if (!(var15 = new File(var15, "microemu-javase-applet.jar")).exists()) {
            var15 = null;
         }

         if (var15 == null) {
            ExtensionFileFilter var17;
            (var17 = new ExtensionFileFilter("JAR packages")).addExtension("jar");
            JFileChooser var19;
            (var19 = new JFileChooser()).setFileFilter(var17);
            var19.setDialogTitle("Select NST applet jar package...");
            var19.setCurrentDirectory(new File(Config.getRecentDirectory("recentAppletJarDirectory")));
            if (var19.showOpenDialog(this.a) != 0) {
               return;
            }

            Config.setRecentDirectory("recentAppletJarDirectory", var19.getCurrentDirectory().getAbsolutePath());
            var15 = var19.getSelectedFile();
         }

         Iterator var20;
         if (!(var20 = this.a.common.jad.getMidletEntries().iterator()).hasNext()) {
            Message.error("MIDlet Suite has no entries");
            return;
         }

         JadMidletEntry var18 = (JadMidletEntry)var20.next();
         String var21 = this.a.common.jad.getJarURL();
         DeviceEntry var6;
         if ((var6 = this.a.selectDevicePanel.getSelectedDeviceEntry()) != null && var6.getDescriptorLocation().equals("org/microemu/device/default/device.xml")) {
            var6 = null;
         }

         File var13 = new File(var12, var2);
         if (!this.a(var13)) {
            return;
         }

         File var7 = new File(var12, "microemu-javase-applet.jar");
         if (!this.a(var7)) {
            return;
         }

         File var8 = new File(var12, var21.substring(var21.lastIndexOf("/") + 1));
         if (!this.a(var8)) {
            return;
         }

         File var9 = null;
         if (var6 != null && var6.getFileName() != null) {
            var9 = new File(var12, var6.getFileName());
            if (!this.a(var9)) {
               return;
            }
         }

         try {
            AppletProducer.createHtml(var13, (DeviceImpl)DeviceFactory.getDevice(), var18.getClassName(), var8, var7, var9);
            AppletProducer.createMidlet(new URL(var21), var8);
            IOUtils.copyFile(var15, var7);
            if (var6 != null && var6.getFileName() != null) {
               IOUtils.copyFile(new File(Config.getConfigPath(), var6.getFileName()), var9);
            }

            return;
         } catch (IOException var10) {
            Logger.error((Throwable)var10);
         }
      }

   }

   private boolean a(File var1) {
      return !var1.exists() || JOptionPane.showConfirmDialog(this.a, "Override the file:" + var1 + "?", "Question?", 0, 3) != 1;
   }
}
