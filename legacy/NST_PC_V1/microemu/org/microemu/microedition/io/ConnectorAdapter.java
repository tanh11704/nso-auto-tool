package org.microemu.microedition.io;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import javax.microedition.io.Connection;
import javax.microedition.io.InputConnection;
import javax.microedition.io.OutputConnection;

public abstract class ConnectorAdapter implements ConnectorDelegate {
   public abstract Connection open(String var1, int var2, boolean var3);

   public Connection open(String var1) {
      return this.open(var1, 3, false);
   }

   public Connection open(String var1, int var2) {
      return this.open(var1, var2, false);
   }

   public DataInputStream openDataInputStream(String var1) {
      return ((InputConnection)this.open(var1)).openDataInputStream();
   }

   public DataOutputStream openDataOutputStream(String var1) {
      return ((OutputConnection)this.open(var1)).openDataOutputStream();
   }

   public InputStream openInputStream(String var1) {
      return ((InputConnection)this.open(var1)).openInputStream();
   }

   public OutputStream openOutputStream(String var1) {
      return ((OutputConnection)this.open(var1)).openOutputStream();
   }
}
