package org.microemu.app.ui.swing;

import javax.swing.JButton;
import javax.swing.JLabel;

public class ResizeDeviceDisplayDialog extends SwingDialogPanel {
   private .aG c = new .aG(this, 5, 1, 9999);
   private .aG d = new .aG(this, 5, 1, 9999);

   public ResizeDeviceDisplayDialog() {
      this.add(new JLabel("Width:"));
      this.add(this.c);
      this.add(new JLabel("Height:"));
      this.add(this.d);
      JButton var1;
      (var1 = new JButton("Swap")).addActionListener(new .aF(this));
      this.add(var1);
   }

   public void setDeviceDisplaySize(int var1, int var2) {
      this.c.setText("" + var1);
      this.d.setText("" + var2);
   }

   public int getDeviceDisplayWidth() {
      return Integer.parseInt(this.c.getText());
   }

   public int getDeviceDisplayHeight() {
      return Integer.parseInt(this.d.getText());
   }

   public static .aG a(ResizeDeviceDisplayDialog var0) {
      return var0.c;
   }

   public static .aG b(ResizeDeviceDisplayDialog var0) {
      return var0.d;
   }
}
