package org.microemu.app.ui.swing;

import java.awt.BorderLayout;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import org.microemu.app.Common;

public class RecordStoreManagerDialog extends JFrame {
   private Common a;
   private SimpleDateFormat b = new SimpleDateFormat("HH:mm:ss.S");
   private JLabel c = new JLabel();
   private JLabel d = new JLabel();
   private RecordStoreChangePanel e = null;
   private DefaultTableModel f = new DefaultTableModel();
   private JTable g;
   private JScrollPane h;
   private ActionListener i;
   private static Class j;

   public RecordStoreManagerDialog(Frame var1, Common var2) {
      super("Record Store Manager");
      this.g = new JTable(this.f);
      this.h = new JScrollPane(this.g);
      this.i = new .aC(this);
      this.a = var2;
      this.setIconImage(var1.getIconImage());
      this.setFocusableWindowState(false);
      this.setLayout(new BorderLayout());
      this.refresh();
      JButton var4;
      (var4 = new JButton("Change...")).addActionListener(this.i);
      JPanel var6;
      (var6 = new JPanel()).setLayout(new GridBagLayout());
      GridBagConstraints var3;
      (var3 = new GridBagConstraints()).insets = new Insets(3, 3, 3, 3);
      var3.gridx = 0;
      var3.gridy = 0;
      var3.gridwidth = 1;
      var3.gridheight = 1;
      var3.fill = 0;
      var3.weightx = (double)0.0F;
      var3.weighty = (double)0.0F;
      var6.add(new JLabel("Record store type:"), var3);
      var3.gridx = 1;
      var3.gridy = 0;
      var3.gridwidth = 1;
      var3.gridheight = 1;
      var3.fill = 2;
      var3.weightx = (double)1.0F;
      var3.weighty = (double)0.0F;
      var6.add(this.c, var3);
      var3.gridx = 2;
      var3.gridy = 0;
      var3.gridwidth = 1;
      var3.gridheight = 1;
      var3.fill = 0;
      var3.weightx = (double)0.0F;
      var3.weighty = (double)0.0F;
      var6.add(var4, var3);
      var3.gridx = 0;
      var3.gridy = 1;
      var3.gridwidth = 1;
      var3.gridheight = 1;
      var3.fill = 0;
      var3.weightx = (double)0.0F;
      var3.weighty = (double)0.0F;
      var6.add(new JLabel("Suite name:"), var3);
      var3.gridx = 1;
      var3.gridy = 1;
      var3.gridwidth = 1;
      var3.gridheight = 1;
      var3.fill = 2;
      var3.weightx = (double)1.0F;
      var3.weighty = (double)0.0F;
      var6.add(this.d, var3);
      this.f.addColumn("Timestamp");
      this.f.addColumn("Action type");
      this.f.addColumn("Record store name");
      this.f.addColumn("Details");
      this.g.setDefaultRenderer(j == null ? (j = a("java.lang.Object")) : j, new .aD(this));
      this.g.setShowGrid(false);
      this.h.setAutoscrolls(true);
      JTabbedPane var5;
      (var5 = new JTabbedPane()).addTab("Log view", this.h);
      this.getContentPane().add(var6, "North");
      this.getContentPane().add(var5, "Center");
   }

   public void refresh() {
      this.c.setText(this.a.getRecordStoreManager().getName());
      this.d.setText(this.a.getLauncher().getSuiteName());
      this.a.getRecordStoreManager().setRecordListener(new .aE(this));
   }

   public static RecordStoreChangePanel a(RecordStoreManagerDialog var0) {
      return var0.e;
   }

   public static RecordStoreChangePanel a(RecordStoreManagerDialog var0, RecordStoreChangePanel var1) {
      return var0.e = var1;
   }

   public static Common b(RecordStoreManagerDialog var0) {
      return var0.a;
   }

   public static DefaultTableModel c(RecordStoreManagerDialog var0) {
      return var0.f;
   }

   private static Class a(String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var1) {
         throw (new NoClassDefFoundError()).initCause(var1);
      }
   }

   public static SimpleDateFormat d(RecordStoreManagerDialog var0) {
      return var0.b;
   }

   public static JTable e(RecordStoreManagerDialog var0) {
      return var0.g;
   }
}
