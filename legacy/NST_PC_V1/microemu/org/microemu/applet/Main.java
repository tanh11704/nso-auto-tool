package org.microemu.applet;

import java.applet.Applet;
import java.awt.BorderLayout;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Locale;
import java.util.Vector;
import javax.microedition.midlet.MIDlet;
import javax.microedition.midlet.MIDletStateChangeException;
import javax.swing.Timer;
import org.microemu.EmulatorContext;
import org.microemu.MIDletBridge;
import org.microemu.MIDletContext;
import org.microemu.MicroEmulator;
import org.microemu.RecordStoreManager;
import org.microemu.app.launcher.Launcher;
import org.microemu.app.ui.swing.SwingDeviceComponent;
import org.microemu.app.util.MIDletResourceLoader;
import org.microemu.app.util.MIDletSystemProperties;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.DeviceDisplayImpl;
import org.microemu.device.impl.DeviceImpl;
import org.microemu.device.j2se.J2SEDevice;
import org.microemu.device.ui.EventDispatcher;
import org.microemu.log.Logger;
import org.microemu.util.JadMidletEntry;
import org.microemu.util.JadProperties;
import org.microemu.util.MemoryRecordStoreManager;

public class Main extends Applet implements MicroEmulator {
   private MIDlet a = null;
   private RecordStoreManager b;
   private JadProperties c = new JadProperties();
   private SwingDeviceComponent d = new SwingDeviceComponent();
   private String e;
   private EmulatorContext f = new .bl(this);
   private static Class g;
   private static Class h;

   public Main() {
      this.d.addKeyListener(this.d);
   }

   public void init() {
      if (this.a == null) {
         MIDletSystemProperties.applyToJavaSystemProperties = false;
         MIDletBridge.setMicroEmulator(this);
         URL var1;
         if ((var1 = this.getCodeBase()) != null) {
            this.e = var1.getHost();
         }

         this.b = new MemoryRecordStoreManager();
         this.setLayout(new BorderLayout());
         this.add(this.d, "Center");
         String var2;
         Object var30;
         if ((var2 = this.getParameter("device")) == null) {
            DeviceFactory.setDevice((Device)(var30 = new J2SEDevice()));
            ((DeviceImpl)var30).init(this.f);
         } else {
            try {
               DeviceFactory.setDevice((Device)(var30 = (DeviceImpl)Class.forName(var2).newInstance()));
               ((DeviceImpl)var30).init(this.f);
            } catch (ClassNotFoundException var26) {
               try {
                  DeviceFactory.setDevice((Device)(var30 = DeviceImpl.create(this.f, (g == null ? (g = a("org.microemu.applet.Main")) : g).getClassLoader(), var2, h == null ? (h = a("org.microemu.device.j2se.J2SEDevice")) : h)));
               } catch (IOException var25) {
                  Logger.error((Throwable)var26);
                  return;
               }
            } catch (IllegalAccessException var27) {
               Logger.error((Throwable)var27);
               return;
            } catch (InstantiationException var28) {
               Logger.error((Throwable)var28);
               return;
            }
         }

         this.d.init();
         this.c.clear();

         try {
            URL var3;
            if ((var3 = this.getClass().getClassLoader().getResource("META-INF/MANIFEST.MF")) != null) {
               this.c.read(var3.openStream());
               if (this.c.getProperty("MIDlet-Name") == null) {
                  this.c.clear();
               }
            }
         } catch (IOException var24) {
            Logger.error((Throwable)var24);
         }

         String var33 = null;
         if ((var2 = this.getParameter("jad")) != null) {
            InputStream var4 = null;

            try {
               var4 = (new URL(this.getCodeBase(), var2)).openStream();
               this.c.read(var4);
               Vector var5;
               if ((var5 = this.c.getMidletEntries()).size() > 0) {
                  var33 = ((JadMidletEntry)var5.elementAt(0)).getClassName();
               }
            } catch (IOException var23) {
            } finally {
               if (var4 != null) {
                  try {
                     var4.close();
                  } catch (IOException var19) {
                  }
               }

            }
         }

         if (var33 == null && (var33 = this.getParameter("midlet")) == null) {
            Logger.debug("There is no midlet parameter");
         } else {
            String var34;
            if ((var34 = this.getParameter("maxfps")) != null) {
               try {
                  EventDispatcher.maxFps = Integer.parseInt(var34);
               } catch (NumberFormatException var22) {
               }
            }

            MIDletResourceLoader.classLoader = this.getClass().getClassLoader();

            try {
               var32 = Class.forName(var33);
            } catch (ClassNotFoundException var21) {
               Logger.error("Cannot find " + var33 + " MIDlet class");
               return;
            }

            try {
               this.a = (MIDlet)var32.newInstance();
            } catch (Exception var20) {
               Logger.error("Cannot initialize " + var32 + " MIDlet class", (Throwable)var20);
               return;
            }

            if (((DeviceDisplayImpl)((DeviceImpl)var30).getDeviceDisplay()).isResizable()) {
               this.resize(((DeviceImpl)var30).getDeviceDisplay().getFullWidth(), ((DeviceImpl)var30).getDeviceDisplay().getFullHeight());
            } else {
               this.resize(((DeviceImpl)var30).getNormalImage().getWidth(), ((DeviceImpl)var30).getNormalImage().getHeight());
            }
         }
      }
   }

   public void start() {
      this.d.requestFocus();
      (new .bm(this, "midlet_starter")).start();
      Timer var1;
      (var1 = new Timer(1000, new .bn(this))).setRepeats(false);
      var1.start();
   }

   public void stop() {
      MIDletBridge.getMIDletAccess(this.a).pauseApp();
   }

   public void destroy() {
      try {
         MIDletBridge.getMIDletAccess(this.a).destroyApp(true);
      } catch (MIDletStateChangeException var2) {
         System.err.println(var2);
      }
   }

   public RecordStoreManager getRecordStoreManager() {
      return this.b;
   }

   public String getAppProperty(String var1) {
      if (var1.equals("applet")) {
         return "yes";
      } else {
         if (var1.equals("microedition.platform")) {
            var1 = "NST";
         } else if (var1.equals("microedition.profiles")) {
            var1 = "MIDP-2.0";
         } else if (var1.equals("microedition.configuration")) {
            var1 = "CLDC-1.0";
         } else if (var1.equals("microedition.locale")) {
            var1 = Locale.getDefault().getLanguage();
         } else if (var1.equals("microedition.encoding")) {
            var1 = System.getProperty("file.encoding");
         } else if (var1.equals("microemu.applet")) {
            var1 = "true";
         } else if (var1.equals("microemu.accessible.host")) {
            var1 = this.e;
         } else if (this.getParameter(var1) != null) {
            var1 = this.getParameter(var1);
         } else {
            var1 = this.c.getProperty(var1);
         }

         return var1;
      }
   }

   public InputStream getResourceAsStream(String var1) {
      return this.f.getResourceAsStream(var1);
   }

   public int checkPermission(String var1) {
      return 0;
   }

   public boolean platformRequest(String var1) {
      return this.f.platformRequest(var1);
   }

   public void notifyDestroyed(MIDletContext var1) {
   }

   public void destroyMIDletContext(MIDletContext var1) {
   }

   public Launcher getLauncher() {
      return null;
   }

   public String getAppletInfo() {
      return "Title: NST \nAuthor: Bartek Teodorczyk, 2001";
   }

   public String[][] getParameterInfo() {
      return new String[][]{{"midlet", "MIDlet class name", "The MIDlet class name. This field is mandatory."}};
   }

   public static SwingDeviceComponent a(Main var0) {
      return var0.d;
   }

   private static Class a(String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var1) {
         throw (new NoClassDefFoundError()).initCause(var1);
      }
   }

   public static MIDlet b(Main var0) {
      return var0.a;
   }
}
