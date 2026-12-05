package org.microemu.app.ui.swing;

import java.awt.BorderLayout;
import java.awt.event.ActionListener;
import java.util.Enumeration;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EtchedBorder;
import javax.swing.border.TitledBorder;
import javax.swing.event.ListSelectionListener;
import org.microemu.EmulatorContext;
import org.microemu.app.Config;
import org.microemu.app.util.DeviceEntry;

public class SwingSelectDevicePanel extends SwingDialogPanel {
   private EmulatorContext d;
   private JScrollPane e;
   private JButton f;
   private JButton g;
   private JButton h;
   private DefaultListModel i;
   private JList j;
   private ActionListener k = new .aW(this);
   private ActionListener l = new .aX(this);
   private ActionListener m = new .aY(this);
   private ListSelectionListener n = new .aZ(this);
   public static Class c;

   public SwingSelectDevicePanel(EmulatorContext var1) {
      this.d = var1;
      this.setLayout(new BorderLayout());
      this.setBorder(new TitledBorder(new EtchedBorder(), "Installed devices"));
      this.i = new DefaultListModel();
      this.j = new JList(this.i);
      this.j.setSelectionMode(0);
      this.j.addListSelectionListener(this.n);
      this.e = new JScrollPane(this.j);
      this.add(this.e, "Center");
      JPanel var3 = new JPanel();
      this.f = new JButton("Add...");
      this.f.addActionListener(this.k);
      this.g = new JButton("Remove");
      this.g.addActionListener(this.l);
      this.h = new JButton("Set as default");
      this.h.addActionListener(this.m);
      var3.add(this.f);
      var3.add(this.g);
      var3.add(this.h);
      this.add(var3, "South");
      Enumeration var4 = Config.getDeviceEntries().elements();

      while(var4.hasMoreElements()) {
         DeviceEntry var2 = (DeviceEntry)var4.nextElement();
         this.i.addElement(var2);
         if (var2.isDefaultDevice()) {
            this.j.setSelectedValue(var2, true);
         }
      }

   }

   public DeviceEntry getSelectedDeviceEntry() {
      return (DeviceEntry)this.j.getSelectedValue();
   }

   public static EmulatorContext a(SwingSelectDevicePanel var0) {
      return var0.d;
   }

   public static Class a(String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var1) {
         throw (new NoClassDefFoundError()).initCause(var1);
      }
   }

   public static DefaultListModel b(SwingSelectDevicePanel var0) {
      return var0.i;
   }

   public static JList c(SwingSelectDevicePanel var0) {
      return var0.j;
   }

   public static JButton d(SwingSelectDevicePanel var0) {
      return var0.h;
   }

   public static JButton e(SwingSelectDevicePanel var0) {
      return var0.g;
   }
}
