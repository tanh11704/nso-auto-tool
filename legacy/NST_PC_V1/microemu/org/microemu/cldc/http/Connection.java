package org.microemu.cldc.http;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import javax.microedition.io.HttpConnection;
import org.microemu.microedition.io.ConnectionImplementation;

public class Connection implements HttpConnection, ConnectionImplementation {
   protected URLConnection cn;
   protected boolean connected = false;
   protected static boolean allowNetworkConnection = true;

   public javax.microedition.io.Connection openConnection(String var1, int var2, boolean var3) {
      if (!isAllowNetworkConnection()) {
         throw new IOException("No network");
      } else {
         try {
            var5 = new URL(var1);
         } catch (MalformedURLException var4) {
            throw new IOException(var4.toString());
         }

         this.cn = var5.openConnection();
         this.cn.setDoOutput(true);
         if (this.cn instanceof HttpURLConnection) {
            ((HttpURLConnection)this.cn).setInstanceFollowRedirects(false);
         }

         return this;
      }
   }

   public void close() {
      if (this.cn != null) {
         if (this.cn instanceof HttpURLConnection) {
            ((HttpURLConnection)this.cn).disconnect();
         }

         this.cn = null;
      }
   }

   public String getURL() {
      return this.cn == null ? null : this.cn.getURL().toString();
   }

   public String getProtocol() {
      return "http";
   }

   public String getHost() {
      return this.cn == null ? null : this.cn.getURL().getHost();
   }

   public String getFile() {
      return this.cn == null ? null : this.cn.getURL().getFile();
   }

   public String getRef() {
      return this.cn == null ? null : this.cn.getURL().getRef();
   }

   public String getQuery() {
      return this.cn == null ? null : null;
   }

   public int getPort() {
      if (this.cn == null) {
         return -1;
      } else {
         int var1;
         return (var1 = this.cn.getURL().getPort()) == -1 ? 80 : var1;
      }
   }

   public String getRequestMethod() {
      if (this.cn == null) {
         return null;
      } else {
         return this.cn instanceof HttpURLConnection ? ((HttpURLConnection)this.cn).getRequestMethod() : null;
      }
   }

   public void setRequestMethod(String var1) {
      if (this.cn == null) {
         throw new IOException();
      } else {
         if (var1.equals("POST")) {
            this.cn.setDoOutput(true);
         }

         if (this.cn instanceof HttpURLConnection) {
            ((HttpURLConnection)this.cn).setRequestMethod(var1);
         }

      }
   }

   public String getRequestProperty(String var1) {
      return this.cn == null ? null : this.cn.getRequestProperty(var1);
   }

   public void setRequestProperty(String var1, String var2) {
      if (this.cn != null && !this.connected) {
         this.cn.setRequestProperty(var1, var2);
      } else {
         throw new IOException();
      }
   }

   public int getResponseCode() {
      if (this.cn == null) {
         throw new IOException();
      } else {
         if (!this.connected) {
            this.cn.connect();
            this.connected = true;
         }

         return this.cn instanceof HttpURLConnection ? ((HttpURLConnection)this.cn).getResponseCode() : -1;
      }
   }

   public String getResponseMessage() {
      if (this.cn == null) {
         throw new IOException();
      } else {
         if (!this.connected) {
            this.cn.connect();
            this.connected = true;
         }

         return this.cn instanceof HttpURLConnection ? ((HttpURLConnection)this.cn).getResponseMessage() : null;
      }
   }

   public long getExpiration() {
      if (this.cn == null) {
         throw new IOException();
      } else {
         if (!this.connected) {
            this.cn.connect();
            this.connected = true;
         }

         return this.cn.getExpiration();
      }
   }

   public long getDate() {
      if (this.cn == null) {
         throw new IOException();
      } else {
         if (!this.connected) {
            this.cn.connect();
            this.connected = true;
         }

         return this.cn.getDate();
      }
   }

   public long getLastModified() {
      if (this.cn == null) {
         throw new IOException();
      } else {
         if (!this.connected) {
            this.cn.connect();
            this.connected = true;
         }

         return this.cn.getLastModified();
      }
   }

   public String getHeaderField(String var1) {
      if (this.cn == null) {
         throw new IOException();
      } else {
         if (!this.connected) {
            this.cn.connect();
            this.connected = true;
         }

         return this.cn.getHeaderField(var1);
      }
   }

   public int getHeaderFieldInt(String var1, int var2) {
      if (this.cn == null) {
         throw new IOException();
      } else {
         if (!this.connected) {
            this.cn.connect();
            this.connected = true;
         }

         return this.cn.getHeaderFieldInt(var1, var2);
      }
   }

   public long getHeaderFieldDate(String var1, long var2) {
      if (this.cn == null) {
         throw new IOException();
      } else {
         if (!this.connected) {
            this.cn.connect();
            this.connected = true;
         }

         return this.cn.getHeaderFieldDate(var1, var2);
      }
   }

   public String getHeaderField(int var1) {
      if (this.cn == null) {
         throw new IOException();
      } else {
         if (!this.connected) {
            this.cn.connect();
            this.connected = true;
         }

         return this.cn.getHeaderField(this.a(var1));
      }
   }

   public String getHeaderFieldKey(int var1) {
      if (this.cn == null) {
         throw new IOException();
      } else {
         if (!this.connected) {
            this.cn.connect();
            this.connected = true;
         }

         return this.cn.getHeaderFieldKey(this.a(var1));
      }
   }

   private int a(int var1) {
      if (this.cn.getHeaderFieldKey(0) == null && this.cn.getHeaderField(0) != null) {
         ++var1;
      }

      return var1;
   }

   public InputStream openInputStream() {
      if (this.cn == null) {
         throw new IOException();
      } else {
         this.connected = true;
         return this.cn.getInputStream();
      }
   }

   public DataInputStream openDataInputStream() {
      return new DataInputStream(this.openInputStream());
   }

   public OutputStream openOutputStream() {
      if (this.cn == null) {
         throw new IOException();
      } else {
         this.connected = true;
         return this.cn.getOutputStream();
      }
   }

   public DataOutputStream openDataOutputStream() {
      return new DataOutputStream(this.openOutputStream());
   }

   public String getType() {
      try {
         return this.getHeaderField("content-type");
      } catch (IOException var1) {
         return null;
      }
   }

   public String getEncoding() {
      try {
         return this.getHeaderField("content-encoding");
      } catch (IOException var1) {
         return null;
      }
   }

   public long getLength() {
      try {
         return (long)this.getHeaderFieldInt("content-length", -1);
      } catch (IOException var1) {
         return -1L;
      }
   }

   public static boolean isAllowNetworkConnection() {
      return allowNetworkConnection;
   }

   public static void setAllowNetworkConnection(boolean var0) {
      allowNetworkConnection = var0;
   }
}
