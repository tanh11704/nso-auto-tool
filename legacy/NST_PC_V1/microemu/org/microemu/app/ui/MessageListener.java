package org.microemu.app.ui;

public interface MessageListener {
   int ERROR = 0;
   int INFO = 1;
   int WARN = 2;

   void showMessage(int var1, String var2, String var3, Throwable var4);
}
