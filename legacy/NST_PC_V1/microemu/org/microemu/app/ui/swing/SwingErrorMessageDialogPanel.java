package org.microemu.app.ui.swing;

import java.awt.Dimension;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.io.PrintWriter;
import java.io.StringWriter;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.UIManager;
import org.microemu.app.ui.MessageListener;

public class SwingErrorMessageDialogPanel extends SwingDialogPanel implements MessageListener {
   private Frame c;
   private JLabel d;
   private JLabel e;
   private JTextArea f;
   private JScrollPane g;

   public SwingErrorMessageDialogPanel(Frame var1) {
      this.c = var1;
      this.setLayout(new GridBagLayout());
      GridBagConstraints var2;
      (var2 = new GridBagConstraints()).ipadx = 10;
      var2.ipady = 10;
      var2.gridx = 0;
      var2.gridy = 0;
      this.d = new JLabel();
      this.add(this.d, var2);
      var2.gridx = 1;
      var2.gridy = 0;
      var2.weightx = (double)1.0F;
      this.e = new JLabel();
      this.add(this.e, var2);
      this.f = new JTextArea();
      this.f.setEditable(false);
      this.g = new JScrollPane(this.f);
      this.g.setPreferredSize(new Dimension(250, 250));
   }

   public void showMessage(int var1, String var2, String var3, Throwable var4) {
      switch (var1) {
         case 0:
            this.d.setIcon(UIManager.getIcon("OptionPane.errorIcon"));
            break;
         case 2:
            this.d.setIcon(UIManager.getIcon("OptionPane.warningIcon"));
            break;
         default:
            this.d.setIcon(UIManager.getIcon("OptionPane.informationIcon"));
      }

      this.e.setText(var3);
      if (var4 != null) {
         StringWriter var5 = new StringWriter();
         var4.printStackTrace(new PrintWriter(var5));
         this.f.setText(var5.toString());
         this.f.setCaretPosition(0);
         GridBagConstraints var6;
         (var6 = new GridBagConstraints()).fill = 1;
         var6.gridx = 0;
         var6.gridy = 1;
         var6.gridwidth = 2;
         var6.weightx = (double)1.0F;
         var6.weighty = (double)1.0F;
         this.add(this.g, var6);
      }

      SwingDialogWindow.show(this.c, var2, this, false);
      if (var4 != null) {
         this.remove(this.g);
      }

   }
}
