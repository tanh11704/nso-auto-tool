import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.Manifest;
import javax.swing.JFileChooser;
import org.microemu.app.Common;
import org.microemu.app.Config;
import org.microemu.app.ui.Message;
import org.microemu.app.ui.swing.ExtensionFileFilter;
import org.microemu.app.ui.swing.SwingSelectDevicePanel;
import org.microemu.app.util.DeviceEntry;
import org.microemu.app.util.IOUtils;
import org.microemu.device.Device;
import org.microemu.device.impl.DeviceImpl;

public final class aW implements ActionListener {
   private JFileChooser a;
   private final SwingSelectDevicePanel b;

   public aW(SwingSelectDevicePanel var1) {
      this.b = var1;
      this.a = null;
   }

   public final void actionPerformed(ActionEvent var1) {
      if (this.a == null) {
         this.a = new JFileChooser();
         ExtensionFileFilter var23;
         (var23 = new ExtensionFileFilter("Device profile (*.jar, *.zip)")).addExtension("jar");
         var23.addExtension("zip");
         this.a.setFileFilter(var23);
      }

      if (this.a.showOpenDialog(this.b) == 0) {
         String var24 = null;
         URL[] var2 = new URL[1];
         ArrayList var3 = new ArrayList();
         JarFile var4 = null;
         boolean var15 = false;

         label271: {
            try {
               var15 = true;
               Manifest var5;
               if ((var5 = (var4 = new JarFile(this.a.getSelectedFile())).getManifest()) != null) {
                  var24 = var5.getMainAttributes().getValue("Device-Name");
               }

               Enumeration var6 = var4.entries();

               while(var6.hasMoreElements()) {
                  String var7;
                  if (((var7 = ((JarEntry)var6.nextElement()).getName()).toLowerCase().endsWith(".xml") || var7.toLowerCase().endsWith("device.txt")) && !var7.toLowerCase().startsWith("meta-inf")) {
                     var3.add(var7);
                  }
               }

               var2[0] = this.a.getSelectedFile().toURL();
               var15 = false;
               break label271;
            } catch (IOException var21) {
               Message.error("Error reading file: " + this.a.getSelectedFile().getName() + ", " + Message.getCauseMessage(var21), (Throwable)var21);
               var15 = false;
            } finally {
               if (var15) {
                  if (var4 != null) {
                     try {
                        var4.close();
                     } catch (IOException var16) {
                     }
                  }

               }
            }

            if (var4 != null) {
               try {
                  var4.close();
                  return;
               } catch (IOException var20) {
               }
            }

            return;
         }

         try {
            var4.close();
         } catch (IOException var19) {
         }

         if (var3.size() == 0) {
            Message.error("Cannot find any device profile in file: " + this.a.getSelectedFile().getName());
         } else {
            if (var3.size() > 1) {
               var24 = null;
            }

            ClassLoader var31 = Common.createExtensionsClassLoader(var2);
            HashMap var32 = new HashMap();

            for(String var25 : var3) {
               try {
                  var32.put(var25, DeviceImpl.create(SwingSelectDevicePanel.a(this.b), var31, var25, SwingSelectDevicePanel.c == null ? (SwingSelectDevicePanel.c = SwingSelectDevicePanel.a("org.microemu.device.j2se.J2SEDevice")) : SwingSelectDevicePanel.c));
               } catch (IOException var18) {
                  Message.error("Error parsing device profile, " + Message.getCauseMessage(var18), (Throwable)var18);
                  return;
               }
            }

            Enumeration var34 = SwingSelectDevicePanel.b(this.b).elements();

            while(var34.hasMoreElements()) {
               DeviceEntry var26 = (DeviceEntry)var34.nextElement();
               if (var32.containsKey(var26.getDescriptorLocation())) {
                  var32.remove(var26.getDescriptorLocation());
               }
            }

            if (var32.size() == 0) {
               Message.info("Device profile already added");
            } else {
               try {
                  File var35;
                  if ((var35 = new File(Config.getConfigPath(), this.a.getSelectedFile().getName())).exists()) {
                     var35 = File.createTempFile("device", ".jar", Config.getConfigPath());
                  }

                  IOUtils.copyFile(this.a.getSelectedFile(), var35);
                  DeviceEntry var27 = null;

                  for(String var28 : var32.keySet()) {
                     Device var30 = (Device)var32.get(var28);
                     if (var24 != null) {
                        var27 = new DeviceEntry(var24, var35.getName(), var28, false);
                     } else {
                        var27 = new DeviceEntry(var30.getName(), var35.getName(), var28, false);
                     }

                     SwingSelectDevicePanel.b(this.b).addElement(var27);
                     Config.addDeviceEntry(var27);
                  }

                  SwingSelectDevicePanel.c(this.b).setSelectedValue(var27, true);
               } catch (IOException var17) {
                  Message.error("Error adding device profile, " + Message.getCauseMessage(var17), (Throwable)var17);
               }
            }
         }
      }
   }
}
