package org.microemu.app.ui.swing;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Frame;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;

public class SwingDialogWindow {
   public static boolean show(Frame var0, String var1, SwingDialogPanel var2, boolean var3) {
      JDialog var8;
      (var8 = new JDialog(var0, var1, true)).getContentPane().setLayout(new BorderLayout());
      var8.getContentPane().add(var2, "Center");
      JPanel var4;
      (var4 = new JPanel()).add(var2.btOk);
      if (var3) {
         var4.add(var2.btCancel);
      }

      JButton var9;
      if ((var9 = var2.getExtraButton()) != null) {
         var4.add(var9);
      }

      var8.getContentPane().add(var4, "South");
      var8.pack();
      Dimension var10 = var8.getSize();
      int var5;
      if ((var5 = var0.getLocation().x + (var0.getWidth() - var10.width) / 2) < 0) {
         var5 = 0;
      }

      int var6;
      if ((var6 = var0.getLocation().y + (var0.getHeight() - var10.height) / 2) < 0) {
         var6 = 0;
      }

      var8.setLocation(var5, var6);
      .aL var7 = new .aL(var2, var9, var8);
      .aM var11 = new .aM(var2);
      var8.addWindowListener(var11);
      var2.btOk.addActionListener(var7);
      var2.btCancel.addActionListener(var7);
      if (var9 != null) {
         var9.addActionListener(var7);
      }

      var2.showNotify();
      var8.setVisible(true);
      var2.btOk.removeActionListener(var7);
      var2.btCancel.removeActionListener(var7);
      if (var9 != null) {
         var9.removeActionListener(var7);
      }

      return var2.a;
   }
}
