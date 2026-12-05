package org.microemu.cldc.socket;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class SocketConnection implements javax.microedition.io.SocketConnection {
   protected Socket socket;

   public SocketConnection() {
   }

   public SocketConnection(String var1, int var2) {
      this.socket = new Socket(var1, var2);
   }

   public SocketConnection(Socket var1) {
      this.socket = var1;
   }

   public String getAddress() {
      if (this.socket != null && !this.socket.isClosed()) {
         return this.socket.getInetAddress().toString();
      } else {
         throw new IOException();
      }
   }

   public String getLocalAddress() {
      if (this.socket != null && !this.socket.isClosed()) {
         return this.socket.getLocalAddress().toString();
      } else {
         throw new IOException();
      }
   }

   public int getLocalPort() {
      if (this.socket != null && !this.socket.isClosed()) {
         return this.socket.getLocalPort();
      } else {
         throw new IOException();
      }
   }

   public int getPort() {
      if (this.socket != null && !this.socket.isClosed()) {
         return this.socket.getPort();
      } else {
         throw new IOException();
      }
   }

   public int getSocketOption(byte var1) {
      if (this.socket != null && this.socket.isClosed()) {
         throw new IOException();
      } else {
         switch (var1) {
            case 0:
               if (this.socket.getTcpNoDelay()) {
                  return 1;
               }

               return 0;
            case 1:
               if ((var1 = this.socket.getSoLinger()) == -1) {
                  return 0;
               }

               return var1;
            case 2:
               if (this.socket.getKeepAlive()) {
                  return 1;
               }

               return 0;
            case 3:
               return this.socket.getReceiveBufferSize();
            case 4:
               return this.socket.getSendBufferSize();
            default:
               throw new IllegalArgumentException();
         }
      }
   }

   public void setSocketOption(byte var1, int var2) {
      if (this.socket.isClosed()) {
         throw new IOException();
      } else {
         switch (var1) {
            case 0:
               if (var2 == 0) {
                  var1 = 0;
               } else {
                  var1 = 1;
               }

               this.socket.setTcpNoDelay((boolean)var1);
               return;
            case 1:
               if (var2 < 0) {
                  throw new IllegalArgumentException();
               }

               this.socket.setSoLinger(var2 != 0, var2);
               return;
            case 2:
               if (var2 == 0) {
                  var1 = 0;
               } else {
                  var1 = 1;
               }

               this.socket.setKeepAlive((boolean)var1);
               return;
            case 3:
               if (var2 <= 0) {
                  throw new IllegalArgumentException();
               }

               this.socket.setReceiveBufferSize(var2);
               return;
            case 4:
               if (var2 <= 0) {
                  throw new IllegalArgumentException();
               }

               this.socket.setSendBufferSize(var2);
               return;
            default:
               throw new IllegalArgumentException();
         }
      }
   }

   public void close() {
      this.socket.close();
   }

   public InputStream openInputStream() {
      return this.socket.getInputStream();
   }

   public DataInputStream openDataInputStream() {
      return new DataInputStream(this.openInputStream());
   }

   public OutputStream openOutputStream() {
      return this.socket.getOutputStream();
   }

   public DataOutputStream openDataOutputStream() {
      return new DataOutputStream(this.openOutputStream());
   }
}
