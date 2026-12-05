package org.microemu.app.ui.swing;

import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Toolkit;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import org.microemu.app.Main;
import org.microemu.app.util.BuildVersion;

public class SwingMua bản hackDialog extends SwingDialogPanel {
   private JLabel c;
   private JLabel d;

   public SwingMua_bản_hackDialog/* $FF was: SwingMua bản hackDialog*/() {
      this.setLayout(new GridBagLayout());
      GridBagConstraints var1;
      (var1 = new GridBagConstraints()).ipadx = 10;
      var1.ipady = 10;
      var1.gridx = 0;
      var1.gridy = 0;
      this.c = new JLabel();
      this.add(this.c, var1);
      this.c.setIcon(new ImageIcon(Toolkit.getDefaultToolkit().getImage(Main.class.getResource("/org/microemu/icon.png"))));
      var1.gridx = 1;
      var1.gridy = 0;
      var1.weightx = (double)1.0F;
      var1.gridwidth = 0;
      this.d = new JLabel(Main.TITLE);
      this.d.setFont(new Font("Default", 1, 18));
      this.add(this.d, var1);
      var1.gridy = 1;
      var1.weightx = (double)0.0F;
      var1.gridwidth = 0;
      var1.anchor = 17;
      this.add(new JLabel("Version: " + BuildVersion.getVersion()), var1);
      var1.gridy = 2;
      var1.weightx = (double)0.0F;
      var1.gridwidth = 0;
      var1.anchor = 17;
      this.add(new JLabel(Main.ABOUT), var1);
      var1.gridy = 3;
      var1.weightx = (double)0.0F;
      var1.gridwidth = 0;
      this.add(new JLabel("Copyright (C) 2001-2008 Bartek Teodorczyk & co"), var1);
   }
}
