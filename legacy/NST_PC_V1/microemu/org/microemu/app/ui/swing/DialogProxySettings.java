package org.microemu.app.ui.swing;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import javax.swing.BorderFactory;
import javax.swing.DefaultCellEditor;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import org.microemu.app.Config;
import org.microemu.cldc.socket.ProxyAcc;
import org.microemu.cldc.socket.ProxyHolder;
import org.microemu.cldc.socket.ProxyLog;
import org.microemu.cldc.socket.ProxyStore;
import org.microemu.cldc.socket.ProxySupport;

public class DialogProxySettings extends SwingDialogPanel {
   private static final String NONE = "Không dùng";
   private static final String PICK = "Chọn proxy...";
   private static final Color GREEN = new Color(0, 140, 0);
   private static final Color RED = new Color(200, 0, 0);
   private static final Color SELECT_BG = new Color(204, 232, 255);
   private static final Color GRID = new Color(225, 225, 225);
   private static final Color ACCENT = new Color(0, 120, 215);
   private static final int NAME = 0;
   private static final int TYPE = 1;
   private static final int HOST = 2;
   private static final int PORT = 3;
   private static final int USER = 4;
   private static final int PASS = 5;
   private static final int RESULT = 6;
   private final List accs = ProxyAcc.entries();
   private final int accCount;
   private final DefaultTableModel model;
   private final JTable table;
   private final JComboBox[] accBoxes;
   private final JLabel[] accNames;
   private final JLabel[] accResults;
   private JComboBox quickBox;
   private final JLabel statusLabel;
   private final Map results;
   private final Set running;
   private final Map savedMap;
   private final int[] accRow;
   private boolean refreshing;

   public DialogProxySettings() {
      this.accCount = Math.max(this.accs.size(), 1);
      this.model = new DefaultTableModel(new Object[]{"Tên", "Loại", "IP", "Port", "User", "Pass", "Kết quả"}, 0) {
         public boolean isCellEditable(int var1, int var2) {
            return var2 != 6;
         }
      };
      this.table = new JTable(this.model);
      this.accBoxes = new JComboBox[this.accCount + 1];
      this.accNames = new JLabel[this.accCount + 1];
      this.accResults = new JLabel[this.accCount + 1];
      this.statusLabel = new JLabel(" ");
      this.results = new HashMap();
      this.running = new HashSet();
      this.accRow = new int[this.accCount + 1];
      this.setLayout(new BorderLayout(0, 8));
      this.setBorder(BorderFactory.createEmptyBorder(8, 8, 0, 8));
      List var1 = ProxyStore.loadList();
      if (ProxyStore.hasMap()) {
         this.savedMap = ProxyStore.loadMap();
      } else {
         this.savedMap = new TreeMap();

         for(int var2 = 1; var2 <= Math.max(this.accCount, ProxyStore.legacyMaxAcc()); ++var2) {
            ProxyStore.Item var3 = ProxyStore.legacyAcc(var2);
            if (var3.usable()) {
               ProxyStore.Item var4 = null;

               for(ProxyStore.Item var6 : var1) {
                  if (var6.key().equals(var3.key())) {
                     var4 = var6;
                     break;
                  }
               }

               if (var4 == null) {
                  ArrayList var13 = new ArrayList();

                  for(ProxyStore.Item var7 : var1) {
                     var13.add(var7.name);
                  }

                  var4 = new ProxyStore.Item(nextName(var13), var3.type, var3.host, var3.port, var3.user, var3.pass);
                  var1.add(var4);
               }

               this.savedMap.put(var2, var4.name);
            }
         }
      }

      for(ProxyStore.Item var10 : var1) {
         this.model.addRow(new Object[]{var10.name, var10.type, var10.host, var10.port, var10.user, var10.pass, ""});
      }

      this.add(this.buildTablePanel(), "North");
      this.add(this.buildAccPanel(), "Center");
      boolean var9 = ProxyHolder.masterOn();
      JLabel var11 = new JLabel("<html>Proxy đang <b><font color='" + (var9 ? "#008C00" : "#C80000") + "'>" + (var9 ? "BẬT" : "TẮT") + "</font></b>, bật/tắt bằng Menu NST &gt; Bật/Tắt Proxy<br>");
      var11.setForeground(Color.GRAY);
      this.add(var11, "South");

      for(int var12 = 1; var12 <= this.accCount; ++var12) {
         this.accRow[var12] = this.rowOf((String)this.savedMap.get(var12));
      }

      this.refreshCombos();
      this.model.addTableModelListener(new TableModelListener() {
         public void tableChanged(TableModelEvent var1) {
            DialogProxySettings.this.onTableChanged(var1);
         }
      });
   }

   private JPanel buildTablePanel() {
      this.table.setRowHeight(24);
      this.table.setSelectionMode(2);
      this.table.setSelectionBackground(SELECT_BG);
      this.table.setSelectionForeground(Color.BLACK);
      this.table.setGridColor(GRID);
      this.table.setDefaultRenderer(Object.class, new Cell());
      JTextField var1 = new JTextField();
      var1.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(ACCENT), BorderFactory.createEmptyBorder(0, 4, 0, 4)));
      this.table.setDefaultEditor(Object.class, new DefaultCellEditor(var1));
      this.table.putClientProperty("terminateEditOnFocusLost", Boolean.TRUE);
      this.table.getTableHeader().setReorderingAllowed(false);
      this.table.getColumnModel().getColumn(1).setCellEditor(new DefaultCellEditor(new JComboBox(new String[]{"socks5", "http"})));
      int[] var2 = new int[]{70, 60, 115, 50, 85, 85, 70};

      for(int var3 = 0; var3 < var2.length; ++var3) {
         this.table.getColumnModel().getColumn(var3).setPreferredWidth(var2[var3]);
      }

      this.table.getColumnModel().getColumn(6).setCellRenderer(new Cell() {
         public Component getTableCellRendererComponent(JTable var1, Object var2, boolean var3, boolean var4, int var5, int var6) {
            super.getTableCellRendererComponent(var1, "", var3, var4, var5, var6);
            DialogProxySettings.this.paintResult(this, DialogProxySettings.this.rowItem(var5));
            return this;
         }
      });
      JScrollPane var6 = new JScrollPane(this.table);
      var6.setPreferredSize(new Dimension(580, 140));
      JPanel var4 = new JPanel(new FlowLayout(0, 4, 0));
      var4.add(this.button("Thêm", new ActionListener() {
         public void actionPerformed(ActionEvent var1) {
            DialogProxySettings.this.addRow();
         }
      }));
      var4.add(this.button("Xoá", new ActionListener() {
         public void actionPerformed(ActionEvent var1) {
            DialogProxySettings.this.deleteRows();
         }
      }));
      var4.add(this.button("Import nhiều", new ActionListener() {
         public void actionPerformed(ActionEvent var1) {
            DialogProxySettings.this.importMany();
         }
      }));
      var4.add(this.button("Test", new ActionListener() {
         public void actionPerformed(ActionEvent var1) {
            DialogProxySettings.this.testAll();
         }
      }));
      var4.add(this.statusLabel);
      JPanel var5 = new JPanel(new BorderLayout(0, 4));
      var5.add(new JLabel("Danh sách proxy "), "North");
      var5.add(var6, "Center");
      var5.add(var4, "South");
      return var5;
   }

   private JPanel buildAccPanel() {
      JPanel var1 = new JPanel(new GridBagLayout());
      var1.setBorder(BorderFactory.createTitledBorder("Gán proxy cho từng Tab"));
      GridBagConstraints var2 = new GridBagConstraints();
      var2.insets = new Insets(2, 6, 2, 6);
      var2.anchor = 17;
      int var3 = 0;
      if (this.accCount > 1) {
         this.quickBox = new JComboBox();
         this.quickBox.setPreferredSize(new Dimension(130, 24));
         this.quickBox.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent var1) {
               DialogProxySettings.this.applyQuick();
            }
         });
         var2.gridy = var3++;
         var2.gridx = 0;
         var1.add(new JLabel("Tất cả tab"), var2);
         var2.gridx = 1;
         var1.add(this.quickBox, var2);
      }

      for(final int var4 = 1; var4 <= this.accCount; ++var4) {
         var2.gridy = var3++;
         var2.gridx = 0;
         var2.weightx = (double)0.0F;
         var1.add(new JLabel(this.accLabel(var4)), var2);
         this.accBoxes[var4] = new JComboBox();
         this.accBoxes[var4].setPreferredSize(new Dimension(130, 24));
         var2.gridx = 1;
         var1.add(this.accBoxes[var4], var2);
         this.accNames[var4] = new JLabel();
         this.accNames[var4].setForeground(Color.GRAY);
         this.accNames[var4].setPreferredSize(new Dimension(120, 20));
         var2.gridx = 2;
         var1.add(this.accNames[var4], var2);
         this.accResults[var4] = new JLabel();
         var2.gridx = 3;
         var2.weightx = (double)1.0F;
         var1.add(this.accResults[var4], var2);
         this.accBoxes[var4].addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent var1) {
               if (!DialogProxySettings.this.refreshing) {
                  DialogProxySettings.this.accRow[var4] = DialogProxySettings.this.accBoxes[var4].getSelectedIndex() - 1;
                  DialogProxySettings.this.updateAccStatus(var4);
               }

            }
         });
      }

      return var1;
   }

   private JButton button(String var1, ActionListener var2) {
      JButton var3 = new JButton(var1);
      var3.addActionListener(var2);
      return var3;
   }

   private String accLabel(int var1) {
      return this.accs.size() > 1 ? ((ProxyAcc.Entry)this.accs.get(var1 - 1)).label() : "acc 1";
   }

   private String cell(int var1, int var2) {
      Object var3 = this.model.getValueAt(var1, var2);
      return var3 == null ? "" : var3.toString();
   }

   private ProxyStore.Item rowItem(int var1) {
      return var1 >= 0 && var1 < this.model.getRowCount() ? new ProxyStore.Item(this.cell(var1, 0), this.cell(var1, 1), this.cell(var1, 2), this.cell(var1, 3), this.cell(var1, 4), this.cell(var1, 5)) : null;
   }

   private int rowOf(String var1) {
      for(int var2 = 0; var1 != null && var1.length() > 0 && var2 < this.model.getRowCount(); ++var2) {
         if (this.cell(var2, 0).trim().equals(var1)) {
            return var2;
         }
      }

      return -1;
   }

   private String rowLabel(int var1) {
      String var2 = this.cell(var1, 0).trim();
      return var2.length() > 0 ? var2 : "(dòng " + (var1 + 1) + " chưa có tên)";
   }

   private List rowNames() {
      ArrayList var1 = new ArrayList();

      for(int var2 = 0; var2 < this.model.getRowCount(); ++var2) {
         var1.add(this.cell(var2, 0).trim());
      }

      return var1;
   }

   private static String nextName(List var0) {
      int var1;
      for(var1 = 1; var0.contains("Proxy " + var1); ++var1) {
      }

      return "Proxy " + var1;
   }

   private void paintResult(JLabel var1, ProxyStore.Item var2) {
      var1.setToolTipText((String)null);
      var1.setFont(var1.getFont().deriveFont(1));
      if (var2 == null) {
         var1.setText("");
      } else {
         ProxySupport.TestResult var3 = (ProxySupport.TestResult)this.results.get(var2.key());
         if (var3 == null) {
            var1.setText(this.running.contains(var2.key()) ? "Đang test..." : "");
            var1.setForeground(Color.GRAY);
         } else {
            var1.setText(var3.ok ? "OK" : "Fail");
            var1.setForeground(var3.ok ? GREEN : RED);
            var1.setToolTipText(var3.detail);
         }
      }
   }

   private void updateAccStatus(int var1) {
      ProxyStore.Item var2 = this.rowItem(this.accRow[var1]);
      if (var2 == null) {
         this.accNames[var1].setText("Dùng mạng mặc định");
         this.accResults[var1].setText("");
         this.accResults[var1].setToolTipText((String)null);
      } else {
         this.accNames[var1].setText(this.rowLabel(this.accRow[var1]));
         this.paintResult(this.accResults[var1], var2);
      }
   }

   private void updateAllAccStatus() {
      for(int var1 = 1; var1 <= this.accCount; ++var1) {
         this.updateAccStatus(var1);
      }

   }

   private void refreshCombos() {
      this.refreshing = true;

      for(int var1 = 1; var1 <= this.accCount; ++var1) {
         this.accBoxes[var1].removeAllItems();
         this.accBoxes[var1].addItem("Không dùng");

         for(int var2 = 0; var2 < this.model.getRowCount(); ++var2) {
            this.accBoxes[var1].addItem(this.rowLabel(var2));
         }

         if (this.accRow[var1] >= this.model.getRowCount()) {
            this.accRow[var1] = -1;
         }

         this.accBoxes[var1].setSelectedIndex(this.accRow[var1] + 1);
      }

      if (this.quickBox != null) {
         this.quickBox.removeAllItems();
         this.quickBox.addItem("Chọn proxy...");
         this.quickBox.addItem("Không dùng");

         for(int var3 = 0; var3 < this.model.getRowCount(); ++var3) {
            this.quickBox.addItem(this.rowLabel(var3));
         }

         this.quickBox.setSelectedIndex(0);
      }

      this.refreshing = false;
      this.updateAllAccStatus();
   }

   private void applyQuick() {
      if (!this.refreshing && this.quickBox.getSelectedIndex() > 0) {
         int var1 = this.quickBox.getSelectedIndex() - 2;

         for(int var2 = 1; var2 <= this.accCount; ++var2) {
            this.accRow[var2] = var1;
         }

         this.refreshCombos();
      }
   }

   private void onTableChanged(TableModelEvent var1) {
      if (!this.refreshing) {
         if (var1.getType() == -1) {
            int var2 = var1.getLastRow() - var1.getFirstRow() + 1;

            for(int var3 = 1; var3 <= this.accCount; ++var3) {
               if (this.accRow[var3] >= var1.getFirstRow() && this.accRow[var3] <= var1.getLastRow()) {
                  this.accRow[var3] = -1;
               } else if (this.accRow[var3] > var1.getLastRow()) {
                  int[] var10000 = this.accRow;
                  var10000[var3] -= var2;
               }
            }
         }

         this.refreshCombos();
         this.table.repaint();
      }
   }

   private void testAll() {
      this.stopEditing();
      this.results.clear();

      for(int var1 = 0; var1 < this.model.getRowCount(); ++var1) {
         ProxyStore.Item var2 = this.rowItem(var1);
         if (var2.host.length() != 0 || var2.port.length() != 0) {
            if (!var2.usable()) {
               this.results.put(var2.key(), new ProxySupport.TestResult(false, "thiếu IP hoặc Port hợp lệ"));
            } else if (!this.running.contains(var2.key())) {
               this.startTest(var2);
            }
         }
      }

      this.table.repaint();
      this.updateAllAccStatus();
   }

   private void startTest(ProxyStore.Item var1) {
      final String var2 = var1.key();
      final ProxyHolder.Info var3 = var1.toInfo();
      this.running.add(var2);
      Thread var4 = new Thread(new Runnable() {
         public void run() {
            final ProxySupport.TestResult var1 = ProxySupport.test(var3);
            SwingUtilities.invokeLater(new Runnable() {
               public void run() {
                  DialogProxySettings.this.running.remove(var2);
                  DialogProxySettings.this.results.put(var2, var1);
                  DialogProxySettings.this.table.repaint();
                  DialogProxySettings.this.updateAllAccStatus();
               }
            });
         }
      }, "NST-proxy-test");
      var4.setDaemon(true);
      var4.start();
   }

   private void stopEditing() {
      if (this.table.isEditing()) {
         this.table.getCellEditor().stopCellEditing();
      }

   }

   private void addRow() {
      this.stopEditing();
      this.model.addRow(new Object[]{nextName(this.rowNames()), "socks5", "", "", "", "", ""});
      int var1 = this.model.getRowCount() - 1;
      this.table.changeSelection(var1, 2, false, false);
      if (this.table.editCellAt(var1, 2) && this.table.getEditorComponent() != null) {
         this.table.getEditorComponent().requestFocusInWindow();
      }

   }

   private void deleteRows() {
      this.stopEditing();
      int[] var1 = this.table.getSelectedRows();
      if (var1.length == 0) {
         this.statusLabel.setText("Chọn dòng cần xoá trước.");
      } else {
         for(int var2 = var1.length - 1; var2 >= 0; --var2) {
            this.model.removeRow(var1[var2]);
         }

         this.statusLabel.setText("Đã xoá " + var1.length + " proxy.");
      }
   }

   private void importMany() {
      JTextArea var1 = new JTextArea(8, 38);
      JComboBox var2 = new JComboBox(new String[]{"socks5", "http"});
      JPanel var3 = new JPanel(new FlowLayout(0, 4, 0));
      var3.add(new JLabel("Mỗi dòng 1 proxy dạng ip:port:user:pass, loại:"));
      var3.add(var2);
      JPanel var4 = new JPanel(new BorderLayout(0, 6));
      var4.add(var3, "North");
      var4.add(new JScrollPane(var1), "Center");
      if (JOptionPane.showConfirmDialog(this, var4, "Import nhiều proxy", 2, -1) == 0) {
         this.stopEditing();
         List var5 = this.rowNames();
         HashSet var6 = new HashSet();

         for(int var7 = 0; var7 < this.model.getRowCount(); ++var7) {
            var6.add(this.rowItem(var7).key());
         }

         int var18 = 0;
         int var8 = 0;
         int var9 = 0;

         for(String var13 : var1.getText().split("\n")) {
            String var14 = var13.trim();
            if (var14.length() != 0) {
               ProxyStore.Item var15;
               if (var14.indexOf(124) >= 0) {
                  String[] var16 = var14.split("\\|", -1);
                  if (var16.length < 4) {
                     ++var9;
                     continue;
                  }

                  String var17 = var16[0].trim();
                  if (var17.length() == 0 || var5.contains(var17)) {
                     var17 = nextName(var5);
                  }

                  var15 = new ProxyStore.Item(var17, var16[1], var16[2], var16[3], var16.length > 4 ? var16[4] : "", var16.length > 5 ? var16[5] : "");
               } else {
                  String[] var19 = var14.split(":");
                  if (var19.length < 2) {
                     ++var9;
                     continue;
                  }

                  var15 = new ProxyStore.Item(nextName(var5), var2.getSelectedItem().toString(), var19[0], var19[1], var19.length > 2 ? var19[2] : "", var19.length > 3 ? var19[3] : "");
               }

               if (!var15.usable()) {
                  ++var9;
               } else if (!var6.add(var15.key())) {
                  ++var8;
               } else {
                  var5.add(var15.name);
                  this.model.addRow(new Object[]{var15.name, var15.type, var15.host, var15.port, var15.user, var15.pass, ""});
                  ++var18;
               }
            }
         }

         this.statusLabel.setText("Đã thêm " + var18 + " proxy" + (var8 > 0 ? ", bỏ " + var8 + " trùng" : "") + (var9 > 0 ? ", " + var9 + " dòng sai" : "") + ".");
      }
   }

   public boolean check(boolean var1) {
      this.stopEditing();
      ArrayList var2 = new ArrayList();

      for(int var3 = 0; var3 < this.model.getRowCount(); ++var3) {
         ProxyStore.Item var4 = this.rowItem(var3);
         if (var4.host.length() != 0 || var4.port.length() != 0) {
            if (var4.name.length() == 0) {
               return this.warn("Proxy ở dòng " + (var3 + 1) + " chưa có tên.");
            }

            if (!var4.usable()) {
               return this.warn("Proxy \"" + var4.name + "\" thiếu IP hoặc Port hợp lệ.");
            }

            if (var2.contains(var4.name)) {
               return this.warn("Trùng tên proxy \"" + var4.name + "\", mỗi proxy một tên riêng.");
            }

            var2.add(var4.name);
         }
      }

      for(int var5 = 1; var5 <= this.accCount; ++var5) {
         ProxyStore.Item var6 = this.rowItem(this.accRow[var5]);
         if (var6 != null && !var6.usable()) {
            return this.warn(this.accLabel(var5) + " đang gán \"" + this.rowLabel(this.accRow[var5]) + "\" nhưng proxy này chưa có IP/Port.");
         }
      }

      return true;
   }

   private boolean warn(String var1) {
      JOptionPane.showMessageDialog(this, var1, "Proxy", 2);
      return false;
   }

   public boolean updateProxy() {
      this.stopEditing();
      ArrayList var1 = new ArrayList();

      for(int var2 = 0; var2 < this.model.getRowCount(); ++var2) {
         ProxyStore.Item var3 = this.rowItem(var2);
         if (var3.usable() && var3.name.length() > 0 && ProxyStore.find(var1, var3.name) == null) {
            var1.add(var3);
         }
      }

      TreeMap var7 = new TreeMap(this.savedMap);

      for(Map.Entry var4 : var7.entrySet()) {
         if (ProxyStore.find(var1, (String)var4.getValue()) == null) {
            var4.setValue("");
         }
      }

      StringBuilder var9 = new StringBuilder();

      for(int var10 = 1; var10 <= this.accCount; ++var10) {
         ProxyStore.Item var5 = this.rowItem(this.accRow[var10]);
         ProxyStore.Item var6 = var5 == null ? null : ProxyStore.find(var1, var5.name);
         var7.put(var10, var6 == null ? "" : var6.name);
         var9.append(var10 == 1 ? "" : " ; ").append(this.accLabel(var10)).append(" = ").append(var6 == null ? "đi thẳng" : var6.name + " " + var6.host + ":" + var6.port);
      }

      ProxyStore.save(var1, var7);
      boolean var11 = ProxyHolder.masterOn();
      ProxyStore.Item var12 = ProxyStore.find(var1, (String)var7.get(1));
      Config.setProxy(var11, var12 == null ? "" : var12.host, var12 == null ? -1 : var12.portNumber(), var12 == null ? "" : var12.user, var12 == null ? "" : var12.pass, "");
      ProxyHolder.writeSavedType(var12 == null ? "socks5" : var12.type);
      ProxyLog.write("Lưu cài đặt proxy (công tắc đang " + (var11 ? "BẬT" : "TẮT") + "): " + var9);
      return true;
   }

   private static class Cell extends DefaultTableCellRenderer {
      private Cell() {
      }

      public Component getTableCellRendererComponent(JTable var1, Object var2, boolean var3, boolean var4, int var5, int var6) {
         super.getTableCellRendererComponent(var1, var2, var3, false, var5, var6);
         this.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
         return this;
      }
   }
}
