package org.microemu.app.ui.swing;

import java.awt.Font;
import java.awt.Frame;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;
import org.microemu.app.ui.swing.logconsole.LogTextArea;
import org.microemu.app.util.RuntimeDetect;
import org.microemu.log.Logger;
import org.microemu.log.LoggerAppender;
import org.microemu.log.LoggingEvent;
import org.microemu.log.QueueAppender;
import org.microemu.log.StdOutAppender;

public class SwingLogConsoleDialog extends JFrame implements LoggerAppender {
   private boolean a;
   private LogTextArea b;
   private Vector c = new Vector();

   public SwingLogConsoleDialog(Frame var1, QueueAppender var2) {
      super("Log console");
      this.setIconImage(var1.getIconImage());
      JMenuBar var5 = new JMenuBar();
      JMenu var3 = new JMenu("Log");
      JMenuItem var4;
      (var4 = new JMenuItem("Clear")).addActionListener(new .aQ(this));
      var3.add(var4);
      var3.addSeparator();
      JCheckBoxMenuItem var8;
      (var8 = new JCheckBoxMenuItem("Show record location")).setState(Logger.isLocationEnabled());
      var8.addActionListener(new .aR(this, var8));
      var3.add(var8);
      (var8 = new JCheckBoxMenuItem("Write to standard output")).setState(StdOutAppender.enabled);
      var8.addActionListener(new .aS(this, var8));
      var3.add(var8);
      var5.add(var3);
      if (RuntimeDetect.isJava15()) {
         var3 = new JMenu("Threads");
         JMenuItem var10;
         (var10 = new JMenuItem("ThreadDump to console")).addActionListener(new .aT(this));
         var3.add(var10);
         (var10 = new JMenuItem("ThreadDump to file")).addActionListener(new .aU(this));
         var3.add(var10);
         var5.add(var3);
      }

      this.setJMenuBar(var5);
      this.b = new LogTextArea(20, 40, 1000);
      Font var7 = new Font("Monospaced", 0, 12);
      this.b.setFont(var7);
      JScrollPane var12;
      (var12 = new JScrollPane(this.b)).setAutoscrolls(false);
      this.getContentPane().add(var12);
      Logger.addAppender(this);
      Logger.removeAppender(var2);

      while((var13 = var2.poll()) != null) {
         this.append(var13);
      }

   }

   public void setVisible(boolean var1) {
      super.setVisible(var1);
      this.a = true;
      if (this.a) {
         SwingUtilities.invokeLater(new .aV(this, (byte)0));
      }

   }

   public void append(LoggingEvent var1) {
      long var6 = var1.getEventTime();
      StringBuffer var2 = new StringBuffer((new SimpleDateFormat("HH:mm:ss.SSS ")).format(new Date(var6)));
      if (var1.getLevel() == 4) {
         var2.append("Error:");
      }

      var2.append(var1.getMessage());
      if (var1.hasData()) {
         var2.append(" [").append(var1.getFormatedData()).append("]");
      }

      String var3;
      StackTraceElement var11;
      if ((var3 = (var11 = var1.getLocation()) == null ? "" : var11.getClassName() + "." + var11.getMethodName() + "(" + var11.getFileName() + ":" + var11.getLineNumber() + ")").length() > 0) {
         var2.append("\n\t  ");
      }

      var2.append(var3);
      if (var1.getThrowable() != null) {
         ByteArrayOutputStream var10 = new ByteArrayOutputStream();
         PrintStream var4 = new PrintStream(var10);
         var1.getThrowable().printStackTrace(var4);
         var4.flush();
         var2.append(var10.toString());
      }

      var2.append("\n");
      String var7 = var2.toString();
      SwingLogConsoleDialog var12 = this;
      boolean var9 = false;
      synchronized(this.c) {
         if (var12.c.isEmpty()) {
            var9 = true;
         }

         var12.c.addElement(var7);
      }

      if (var9 && this.a) {
         SwingUtilities.invokeLater(new .aV(this, (byte)0));
      }

   }

   public static Vector a(SwingLogConsoleDialog var0) {
      return var0.c;
   }

   public static LogTextArea b(SwingLogConsoleDialog var0) {
      return var0.b;
   }
}
