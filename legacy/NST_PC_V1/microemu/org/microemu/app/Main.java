package org.microemu.app;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentListener;
import java.awt.event.WindowAdapter;
import java.io.File;
import java.io.IOException;
import java.net.Authenticator;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import javax.microedition.lcdui.Displayable;
import javax.swing.JButton;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.UIManager;
import org.microemu.EmulatorContext;
import org.microemu.app.capture.AnimatedGifEncoder;
import org.microemu.app.ui.Message;
import org.microemu.app.ui.ResponseInterfaceListener;
import org.microemu.app.ui.StatusBarListener;
import org.microemu.app.ui.swing.DropTransferHandler;
import org.microemu.app.ui.swing.JMRUMenu;
import org.microemu.app.ui.swing.MIDletUrlPanel;
import org.microemu.app.ui.swing.RecordStoreManagerDialog;
import org.microemu.app.ui.swing.ResizeDeviceDisplayDialog;
import org.microemu.app.ui.swing.SwingDeviceComponent;
import org.microemu.app.ui.swing.SwingErrorMessageDialogPanel;
import org.microemu.app.ui.swing.SwingLogConsoleDialog;
import org.microemu.app.ui.swing.SwingSelectDevicePanel;
import org.microemu.app.util.DeviceEntry;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.DeviceDisplayImpl;
import org.microemu.device.impl.DeviceImpl;
import org.microemu.device.impl.Rectangle;
import org.microemu.device.j2se.J2SEDevice;
import org.microemu.log.Logger;
import org.microemu.log.QueueAppender;

public class Main extends JFrame {
   public Common common;
   public SwingSelectDevicePanel selectDevicePanel;
   private MIDletUrlPanel a;
   private JFileChooser b;
   private JFileChooser c;
   private JFileChooser d;
   private JMenuItem e;
   private JMenuItem f;
   private JMenuItem g;
   private JMenuItem h;
   private JMenuItem i;
   private JMenuItem j;
   private JCheckBoxMenuItem k;
   private JCheckBoxMenuItem l;
   private JCheckBoxMenuItem m;
   private JCheckBoxMenuItem n;
   private JFrame o;
   private JCheckBoxMenuItem[] p;
   private SwingDeviceComponent q;
   private SwingLogConsoleDialog r;
   private RecordStoreManagerDialog s;
   private QueueAppender t;
   private DeviceEntry u;
   private AnimatedGifEncoder v;
   private JLabel w;
   private JButton x;
   private ResizeDeviceDisplayDialog y;
   public static final String TITLE = int2str(new int[]{81, 86, 87, 2});
   public static final String ABOUT = int2str(new int[]{81, 86, 87, 2});
   public EmulatorContext emulatorContext;
   private ActionListener z;
   private ActionListener A;
   private ActionListener B;
   private ActionListener C;
   private ActionListener D;
   private ActionListener E;
   private ActionListener F;
   private ActionListener G;
   private ActionListener H;
   private ActionListener I;
   private ActionListener J;
   private ActionListener K;
   private ActionListener L;
   private ActionListener M;
   private ActionListener N;
   private StatusBarListener O;
   private ResponseInterfaceListener P;
   private ComponentListener Q;
   private WindowAdapter R;

   public Main() {
      this((DeviceEntry)null);
   }

   public Main(DeviceEntry var1) {
      this.selectDevicePanel = null;
      this.a = null;
      this.c = null;
      this.d = null;
      this.w = new JLabel("Status");
      this.x = new JButton("Resize");
      this.y = null;
      this.emulatorContext = new .L(this);
      this.z = new .af(this);
      this.A = new .al(this);
      this.B = new .am(this);
      this.C = new .an(this);
      this.D = new .ao(this);
      this.E = new .aq(this);
      this.F = new .ar(this);
      this.G = new .as(this);
      this.H = new .N(this);
      this.I = new .P(this);
      this.J = new .R(this);
      this.K = new .S(this);
      this.L = new .T(this);
      this.M = new .U(this);
      this.N = new .V(this);
      this.O = new .ab(this);
      this.P = new .ac(this);
      this.Q = new .ad(this);
      this.R = new .ag(this);
      this.t = new QueueAppender(1024);
      Logger.addAppender(this.t);
      JMenuBar var2 = new JMenuBar();
      JMenu var3 = new JMenu("File");
      this.e = new JMenuItem("Open MIDlet File...");
      this.e.addActionListener(this.z);
      var3.add(this.e);
      this.f = new JMenuItem("Open MIDlet URL...");
      this.f.addActionListener(this.A);
      var3.add(this.f);
      JMenuItem var4;
      (var4 = new JMenuItem("Close MIDlet")).setAccelerator(KeyStroke.getKeyStroke(87, 2));
      var4.addActionListener(this.B);
      var3.add(var4);
      var3.addSeparator();
      JMRUMenu var12;
      (var12 = new JMRUMenu("Recent MIDlets...")).addActionListener(new .ah(this));
      Config.getUrlsMRU().setListener(var12);
      var3.add(var12);
      var3.addSeparator();
      this.h = new JMenuItem("Save for Web...");
      this.h.addActionListener(this.C);
      var3.add(this.h);
      var3.addSeparator();
      JMenuItem var13;
      (var13 = new JMenuItem("Exit")).setAccelerator(KeyStroke.getKeyStroke(81, 2));
      var13.addActionListener(this.L);
      var3.add(var13);
      JMenu var14 = new JMenu("Options");
      this.g = new JMenuItem("Select device...");
      this.g.addActionListener(this.M);
      var14.add(this.g);
      JMenu var5 = new JMenu("Scaled display");
      var14.add(var5);
      this.p = new JCheckBoxMenuItem[3];

      for(int var6 = 0; var6 < this.p.length; ++var6) {
         this.p[var6] = new JCheckBoxMenuItem("x " + (var6 + 2));
         this.p[var6].setActionCommand("" + (var6 + 2));
         this.p[var6].addActionListener(this.N);
         var5.add(this.p[var6]);
      }

      this.i = new JMenuItem("Start capture to GIF...");
      this.i.addActionListener(this.D);
      var14.add(this.i);
      this.j = new JMenuItem("Stop capture");
      this.j.setEnabled(false);
      this.j.addActionListener(this.E);
      var14.add(this.j);
      this.k = new JCheckBoxMenuItem("MIDlet Network access");
      this.k.setState(true);
      this.k.addActionListener(this.F);
      var14.add(this.k);
      this.m = new JCheckBoxMenuItem("Record Store Manager");
      this.m.setState(false);
      this.m.addActionListener(this.H);
      var14.add(this.m);
      this.l = new JCheckBoxMenuItem("Log console");
      this.l.setState(false);
      this.l.addActionListener(this.I);
      var14.add(this.l);
      var14.addSeparator();
      JCheckBoxMenuItem var16;
      (var16 = new JCheckBoxMenuItem("Mouse coordinates")).setState(false);
      var16.addActionListener(new .ai(this));
      var14.add(var16);
      var5 = new JMenu("NST");
      this.n = new JCheckBoxMenuItem("Tự ngủ");
      this.n.addActionListener(this.G);
      var5.add(this.n);
      JMenuItem var17;
      (var17 = new JMenuItem("Cài đặt Proxy")).addActionListener(this.K);
      var5.add(var17);
      (var17 = new JMenuItem("Mua bản hack")).addActionListener(this.J);
      var5.add(var17);
      var2.add(var3);
      var2.add(var14);
      var2.add(var5);
      this.setJMenuBar(var2);
      this.setTitle(TITLE);
      this.setIconImage(Toolkit.getDefaultToolkit().getImage(Main.class.getResource("/org/microemu/icon.png")));
      this.addWindowListener(this.R);
      Config.loadConfig(var1, this.emulatorContext);
      Logger.setLocationEnabled(Config.isLogConsoleLocationEnabled());
      Rectangle var7;
      if ((var7 = Config.getWindow("main", new Rectangle(0, 0, 240, 320))).x <= 0 && var7.y <= 0) {
         Dimension var9 = Toolkit.getDefaultToolkit().getScreenSize();
         int var11 = Math.max(0, (var9.width - var7.width) / 2);
         int var8 = Math.max(0, (var9.height - var7.height) / 2);
         this.setLocation(var11, var8);
      } else {
         this.setLocation(var7.x, var7.y);
      }

      this.getContentPane().add(this.createContents(this.getContentPane()), "Center");
      this.selectDevicePanel = new SwingSelectDevicePanel(this.emulatorContext);
      this.common = new Common(this.emulatorContext);
      this.common.setStatusBarListener(this.O);
      this.common.setResponseInterfaceListener(this.P);
      this.common.loadImplementationsFromConfig();
      this.x.addActionListener(new .aj(this));
      JPanel var10;
      (var10 = new JPanel()).setLayout(new BorderLayout());
      var10.add(this.w, "West");
      var10.add(this.x, "East");
      this.getContentPane().add(var10, "South");
      Message.addListener(new SwingErrorMessageDialogPanel(this));
      this.q.setTransferHandler(new DropTransferHandler());
   }

   protected Component createContents(Container var1) {
      this.q = new SwingDeviceComponent();
      this.q.addKeyListener(this.q);
      this.addKeyListener(this.q);
      return this.q;
   }

   public static String int2str(int[] var0) {
      int var1 = var0.length - 1;
      int var2 = 0;
      StringBuilder var3 = new StringBuilder();

      for(int var4 = 0; var4 < var1; ++var4) {
         var2 += var0[var4];
         var3.append((char)(var0[var4] - var1));
      }

      return (var2 - var0[var1]) % var1 == 0 ? var3.toString() : null;
   }

   public boolean setDevice(DeviceEntry var1) {
      DeviceFactory.getDevice();

      try {
         ClassLoader var2 = this.getClass().getClassLoader();
         if (var1.getFileName() != null) {
            URL[] var8;
            (var8 = new URL[1])[0] = (new File(Config.getConfigPath(), var1.getFileName())).toURI().toURL();
            var2 = Common.createExtensionsClassLoader(var8);
         }

         this.emulatorContext.getDeviceFontManager().init();
         DeviceImpl var9 = DeviceImpl.create(this.emulatorContext, var2, var1.getDescriptorLocation(), J2SEDevice.class);
         this.u = var1;
         DeviceDisplayImpl var3;
         Rectangle var7;
         if ((var3 = (DeviceDisplayImpl)var9.getDeviceDisplay()).isResizable() && (var7 = Config.getDeviceEntryDisplaySize(var1)) != null) {
            var3.setDisplayRectangle(var7);
         }

         this.common.setDevice(var9);
         this.updateDevice();
         return true;
      } catch (MalformedURLException var4) {
         Message.error("Error creating device", "Error creating device, " + Message.getCauseMessage(var4), var4);
      } catch (IOException var5) {
         Message.error("Error creating device", "Error creating device, " + Message.getCauseMessage(var5), var5);
      } catch (Throwable var6) {
         Message.error("Error creating device", "Error creating device, " + Message.getCauseMessage(var6), var6);
      }

      return false;
   }

   protected void updateDevice() {
      this.q.init();
      DeviceDisplayImpl var1;
      if ((var1 = (DeviceDisplayImpl)DeviceFactory.getDevice().getDeviceDisplay()).isResizable()) {
         this.setResizable(true);
         this.x.setVisible(true);
      } else {
         this.setResizable(false);
         this.x.setVisible(false);
      }

      if (Config.tabId > 0) {
         int var10001 = var1.getFullWidth();
         int var3 = var1.getFullHeight();
         int var2 = var10001;
         Dimension var4 = Toolkit.getDefaultToolkit().getScreenSize();
         Rectangle var5;
         int var6 = (var5 = Config.getWindow("main", new Rectangle(0, 0, var2, var3))).x + var5.width;
         int var7;
         if (Config.tabId > 1) {
            if (var6 > var4.width - var5.width) {
               var6 = 0;
               var7 = var5.y + var5.height;
            } else {
               var7 = var5.y;
            }

            if (var7 > var4.height - var5.height - 35) {
               var7 = var4.height - var5.height - 35;
            }
         } else {
            var6 = 0;
            var7 = 0;
         }

         this.setLocation(var6, var7);
         Config.setWindow("main", new Rectangle(var6, var7, var2, var3), true);
      }

      this.pack();
      this.q.requestFocus();
   }

   public static void main(String[] var0) {
      ArrayList var1 = new ArrayList();
      StringBuffer var2 = new StringBuffer();

      for(int var3 = 0; var3 < var0.length; ++var3) {
         var1.add(var0[var3]);
         if (var2.length() != 0) {
            var2.append(", ");
         }

         var2.append("[").append(var0[var3]).append("]");
      }

      if (var1.contains("--headless")) {
         Headless.main(var0);
      } else {
         try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
         } catch (Exception var5) {
            Logger.error((Throwable)var5);
         }

         Main var9 = new Main();
         if (var0.length > 0) {
            Logger.debug("arguments", var2.toString());
         }

         if (var9.common.initParams(var1, var9.selectDevicePanel.getSelectedDeviceEntry(), J2SEDevice.class)) {
            var9.u = var9.selectDevicePanel.getSelectedDeviceEntry();
            DeviceDisplayImpl var6;
            Rectangle var8;
            if ((var6 = (DeviceDisplayImpl)DeviceFactory.getDevice().getDeviceDisplay()).isResizable() && (var8 = Config.getDeviceEntryDisplaySize(var9.u)) != null) {
               var6.setDisplayRectangle(var8);
            }
         }

         var9.updateDevice();
         var9.validate();
         var9.setVisible(true);
         if (Config.isWindowOnStart("logConsole")) {
            var9.I.actionPerformed((ActionEvent)null);
            var9.l.setSelected(true);
         }

         if (Config.isWindowOnStart("recordStoreManager")) {
            var9.H.actionPerformed((ActionEvent)null);
            var9.m.setSelected(true);
         }

         Displayable.enableAutoSleep = Config.isAutoSleepEnabled();
         var9.n.setSelected(Displayable.enableAutoSleep);
         if ((var0 = Config.getProxy()) != null && var0[5].equals("true") && !var0[0].equals("") && !var0[1].equals("")) {
            System.setProperty("java.net.useSystemProxies", "true");
            if (!var0[4].equals("")) {
               System.setProperty("http.nonProxyHosts", var0[4]);
               System.setProperty("https.nonProxyHosts", var0[4]);
            }

            System.setProperty("socksProxyHost", var0[0]);
            System.setProperty("socksProxyPort", var0[1]);
            if (!var0[2].equals("") && !var0[3].equals("")) {
               System.setProperty("java.net.socks.username", var0[2]);
               System.setProperty("java.net.socks.password", var0[3]);
               Authenticator.setDefault(new .ak(var0));
            }
         }

         try {
            var1.iterator().next();
         } catch (NoSuchElementException var4) {
         }

         var9.common.initMIDlet(false);
         var9.addComponentListener(var9.Q);
         var9.P.stateChanged(true);
      }
   }

   // $FF: synthetic method
   public static SwingDeviceComponent a(Main var0) {
      return var0.q;
   }

   // $FF: synthetic method
   public static JFileChooser b(Main var0) {
      return var0.c;
   }

   // $FF: synthetic method
   public static JFileChooser a(Main var0, JFileChooser var1) {
      return var0.c = var1;
   }

   // $FF: synthetic method
   public static RecordStoreManagerDialog c(Main var0) {
      return var0.s;
   }

   // $FF: synthetic method
   public static MIDletUrlPanel d(Main var0) {
      return var0.a;
   }

   // $FF: synthetic method
   public static MIDletUrlPanel a(Main var0, MIDletUrlPanel var1) {
      return var0.a = var1;
   }

   // $FF: synthetic method
   public static JFileChooser e(Main var0) {
      return var0.b;
   }

   // $FF: synthetic method
   public static JFileChooser b(Main var0, JFileChooser var1) {
      return var0.b = var1;
   }

   // $FF: synthetic method
   public static JFileChooser f(Main var0) {
      return var0.d;
   }

   // $FF: synthetic method
   public static JFileChooser c(Main var0, JFileChooser var1) {
      return var0.d = var1;
   }

   // $FF: synthetic method
   public static AnimatedGifEncoder a(Main var0, AnimatedGifEncoder var1) {
      return var0.v = var1;
   }

   // $FF: synthetic method
   public static AnimatedGifEncoder g(Main var0) {
      return var0.v;
   }

   // $FF: synthetic method
   public static JMenuItem h(Main var0) {
      return var0.i;
   }

   // $FF: synthetic method
   public static JMenuItem i(Main var0) {
      return var0.j;
   }

   // $FF: synthetic method
   public static JCheckBoxMenuItem j(Main var0) {
      return var0.k;
   }

   // $FF: synthetic method
   public static JCheckBoxMenuItem k(Main var0) {
      return var0.n;
   }

   // $FF: synthetic method
   public static RecordStoreManagerDialog a(Main var0, RecordStoreManagerDialog var1) {
      return var0.s = var1;
   }

   // $FF: synthetic method
   public static JCheckBoxMenuItem l(Main var0) {
      return var0.m;
   }

   // $FF: synthetic method
   public static SwingLogConsoleDialog m(Main var0) {
      return var0.r;
   }

   // $FF: synthetic method
   public static SwingLogConsoleDialog a(Main var0, SwingLogConsoleDialog var1) {
      return var0.r = var1;
   }

   // $FF: synthetic method
   public static QueueAppender n(Main var0) {
      return var0.t;
   }

   // $FF: synthetic method
   public static JCheckBoxMenuItem o(Main var0) {
      return var0.l;
   }

   // $FF: synthetic method
   public static JFrame p(Main var0) {
      return var0.o;
   }

   // $FF: synthetic method
   public static DeviceEntry q(Main var0) {
      return var0.u;
   }

   // $FF: synthetic method
   public static JCheckBoxMenuItem[] r(Main var0) {
      return var0.p;
   }

   // $FF: synthetic method
   public static JFrame a(Main var0, JFrame var1) {
      return var0.o = var1;
   }

   // $FF: synthetic method
   public static JLabel s(Main var0) {
      return var0.w;
   }

   // $FF: synthetic method
   public static JMenuItem t(Main var0) {
      return var0.e;
   }

   // $FF: synthetic method
   public static JMenuItem u(Main var0) {
      return var0.f;
   }

   // $FF: synthetic method
   public static JMenuItem v(Main var0) {
      return var0.g;
   }

   // $FF: synthetic method
   public static JMenuItem w(Main var0) {
      return var0.h;
   }

   // $FF: synthetic method
   public static StatusBarListener x(Main var0) {
      return var0.O;
   }

   // $FF: synthetic method
   public static ActionListener y(Main var0) {
      return var0.L;
   }

   // $FF: synthetic method
   public static ResizeDeviceDisplayDialog z(Main var0) {
      return var0.y;
   }

   // $FF: synthetic method
   public static ResizeDeviceDisplayDialog a(Main var0, ResizeDeviceDisplayDialog var1) {
      return var0.y = var1;
   }
}
