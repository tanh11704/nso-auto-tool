import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.app.ui.swing.DialogProxySettings;
import org.microemu.app.ui.swing.SwingDialogWindow;
import org.microemu.cldc.socket.JdkProxyBridge;
import org.microemu.cldc.socket.ProxyLog;
import org.microemu.cldc.socket.ProxyStore;

public final class S implements ActionListener {
   private Main a;
   private JCheckBoxMenuItem proxyToggle;
   private boolean initialized = false;

   public S(Main var1) {
      this.a = var1;
      JdkProxyBridge.install();
      SleepConfig.load();
      final Timer var2 = new Timer(500, (ActionListener)null);
      var2.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent var1) {
            if (S.this.initMenu()) {
               var2.stop();
            }

         }
      });
      var2.start();
   }

   private boolean initMenu() {
      if (this.initialized) {
         return true;
      } else {
         JMenuBar var1 = this.a.getJMenuBar();
         if (var1 != null && var1.getMenuCount() >= 3) {
            JMenu var2 = var1.getMenu(2);
            if (var2 != null && var2.getItemCount() >= 1) {
               var2.setText("Menu NST");
               String[] var3 = Config.getProxy();
               boolean var4 = var3 != null && "true".equals(var3[5]);
               this.proxyToggle = new JCheckBoxMenuItem("Bật/Tắt Proxy");
               this.proxyToggle.setSelected(var4);
               var2.insert(this.proxyToggle, 1);
               this.proxyToggle.addActionListener(new ActionListener() {
                  public void actionPerformed(ActionEvent var1) {
                     S.this.toggleProxy(S.this.proxyToggle.isSelected());
                  }
               });
               final JMenuItem var5 = new JMenuItem("Thời gian ngủ (" + SleepConfig.timeoutMinutes + " phút)");
               var2.insert(var5, 4);
               JMenuItem var6 = var2.getItem(3);
               if (var6 != null) {
                  var2.remove(var6);
                  var2.add(var6);
               }

               var5.addActionListener(new ActionListener() {
                  public void actionPerformed(ActionEvent var1) {
                     S.this.showSleepTimeDialog(var5);
                  }
               });
               this.startSleepTimer();
               this.initialized = true;
               return true;
            } else {
               return false;
            }
         } else {
            return false;
         }
      }
   }

   private void startSleepTimer() {
      Timer var1 = new Timer(5000, (ActionListener)null);
      var1.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent var1) {
            if (Displayable.enableAutoSleep) {
               long var2 = System.currentTimeMillis() - Displayable.timeClick;
               if (var2 >= SleepConfig.getTimeoutMs()) {
                  try {
                     MIDletAccess var4 = MIDletBridge.getMIDletAccess();
                     if (var4 == null) {
                        return;
                     }

                     Display var5 = Display.getDisplay(MIDletBridge.getCurrentMIDlet());
                     if (var5 == null) {
                        return;
                     }

                     Displayable var6 = var5.getCurrent();
                     if (var6 == null) {
                        return;
                     }

                     String var7 = var6.getClass().getSimpleName();
                     if (var7.equals("a") || var7.startsWith("C0000")) {
                        return;
                     }

                     ClassLoader var8 = S.class.getClassLoader();
                     Object var9 = Class.forName("a", true, var8).getConstructor(Displayable.class).newInstance(var6);
                     var9.getClass().getMethod("a").invoke(var9);
                  } catch (Exception var10) {
                  }

               }
            }
         }
      });
      var1.start();
   }

   private void showSleepTimeDialog(JMenuItem var1) {
      String var2 = JOptionPane.showInputDialog(this.a, "Nhập số phút (số nguyên):", "Thời gian ngủ", -1);
      if (var2 != null) {
         var2 = var2.trim();

         try {
            int var3 = Integer.parseInt(var2);
            if (var3 < 1) {
               JOptionPane.showMessageDialog(this.a, "Phải lớn hơn 0!", "NST", 2);
               return;
            }

            SleepConfig.timeoutMinutes = var3;
            SleepConfig.save();
            var1.setText("Thời gian ngủ (" + var3 + " phút)");
            JOptionPane.showMessageDialog(this.a, "Đã đặt: " + var3 + " phút.\nÁp dụng ngay, không cần mở lại.", "NST", 1);
         } catch (NumberFormatException var4) {
            JOptionPane.showMessageDialog(this.a, "Chỉ được nhập số nguyên!", "NST", 2);
         }

      }
   }

   public final void actionPerformed(ActionEvent var1) {
      DialogProxySettings var2 = new DialogProxySettings();
      if (SwingDialogWindow.show(this.a, "Cài đặt Proxy", var2, true)) {
         var2.updateProxy();
         if (this.proxyToggle != null) {
            String[] var3 = Config.getProxy();
            this.proxyToggle.setSelected(var3 != null && "true".equals(var3[5]));
         }

         applyProxy();
         this.notifyQltkTab();
      }

   }

   private static boolean isQltkTab() {
      return System.getProperty("mer.user") != null || System.getProperty("mer.proxy.enabled") != null;
   }

   private void notifyQltkTab() {
      if (isQltkTab()) {
         JOptionPane.showMessageDialog(this.a, "Đã lưu. Tab QLTK đổi proxy bằng tool QLTK.", "NST", 1);
      }

   }

   private void toggleProxy(boolean var1) {
      String[] var2 = Config.getProxy();
      if (!ProxyStore.anyUsable()) {
         this.proxyToggle.setSelected(false);
         JOptionPane.showMessageDialog(this.a, "Chưa cài đặt proxy!\nVào: NST > Cài đặt Proxy để nhập.", "NST", 2);
      } else {
         if (var2 == null) {
            var2 = new String[]{"", "", "", "", "", "false"};
         }

         int var3 = -1;

         try {
            var3 = Integer.parseInt(var2[1]);
         } catch (Exception var5) {
         }

         Config.setProxy(var1, var2[0], var3, var2[2], var2[3], var2[4]);
         ProxyLog.write("Bật/Tắt Proxy: " + (var1 ? "BẬT" : "TẮT"));
         applyProxy();
         this.notifyQltkTab();
      }
   }

   public static void applyProxy() {
      String[] var0 = Config.getProxy();
      if (var0 != null) {
         boolean var1 = "true".equals(var0[5]);
         if (var1 && var0[0].length() > 0 && var0[1].length() > 0) {
            System.setProperty("socksProxyHost", var0[0]);
            System.setProperty("socksProxyPort", var0[1]);
            if (var0[2].length() > 0 && var0[3].length() > 0) {
               System.setProperty("java.net.socks.username", var0[2]);
               System.setProperty("java.net.socks.password", var0[3]);
            } else {
               System.clearProperty("java.net.socks.username");
               System.clearProperty("java.net.socks.password");
            }
         } else {
            System.clearProperty("socksProxyHost");
            System.clearProperty("socksProxyPort");
            System.clearProperty("java.net.socks.username");
            System.clearProperty("java.net.socks.password");
         }

      }
   }
}
