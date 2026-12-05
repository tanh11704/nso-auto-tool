package org.microemu.cldc.socket;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Base64;

public final class ProxySupport {
   private static final int CONNECT_TIMEOUT_MS = 20000;
   private static final String TEST_HOST = "api.ipify.org";
   private static final int TEST_READ_TIMEOUT_MS = 12000;

   private ProxySupport() {
   }

   private static String wire(Socket var0) {
      return " | socket thật: cổng máy " + var0.getLocalPort() + " nối tới " + var0.getInetAddress().getHostAddress() + ":" + var0.getPort();
   }

   static String reason(IOException var0) {
      if (var0 instanceof UnknownHostException) {
         return "không tìm thấy địa chỉ " + var0.getMessage();
      } else if (var0 instanceof SocketTimeoutException) {
         return "quá thời gian chờ";
      } else {
         return var0 instanceof ConnectException ? "bị từ chối kết nối (máy bên kia tắt hoặc sai IP/port)" : var0.getMessage();
      }
   }

   public static TestResult test(ProxyHolder.Info var0) {
      long var1 = System.currentTimeMillis();
      Socket var3 = null;

      TestResult var4;
      try {
         var3 = var0.type == 2 ? connectViaHttp(var0, "api.ipify.org", 80) : connectViaSocks(var0, "api.ipify.org", 80);
         var3.setSoTimeout(12000);
         OutputStream var5 = var3.getOutputStream();
         var5.write("GET / HTTP/1.1\r\nHost: api.ipify.org\r\nConnection: close\r\nUser-Agent: nst-proxy-test\r\n\r\n".getBytes("ISO-8859-1"));
         var5.flush();
         String var6 = readAll(var3.getInputStream());
         int var7 = var6.indexOf(10);
         String var8 = (var7 < 0 ? var6 : var6.substring(0, var7)).trim();
         if (!var8.startsWith("HTTP/") || var8.indexOf(" 200") < 0) {
            throw new IOException("không nhận được phản hồi đúng qua proxy: \"" + var8 + "\"");
         }

         var4 = new TestResult(true, "IP ra " + lastLine(var6) + ", " + (System.currentTimeMillis() - var1) + "ms");
      } catch (IOException var12) {
         var4 = new TestResult(false, reason(var12));
      } finally {
         safeClose(var3);
      }

      ProxyLog.write("Test " + ProxyLog.describe(var0) + " | " + (var4.ok ? "OK " : "FAIL ") + var4.detail);
      return var4;
   }

   private static String readAll(InputStream var0) throws IOException {
      StringBuilder var1 = new StringBuilder();
      byte[] var2 = new byte[4096];

      int var3;
      try {
         while(var1.length() < 65536 && (var3 = var0.read(var2)) > 0) {
            var1.append(new String(var2, 0, var3, "ISO-8859-1"));
         }
      } catch (SocketTimeoutException var4) {
         if (var1.length() == 0) {
            throw var4;
         }
      }

      return var1.toString();
   }

   private static String lastLine(String var0) {
      String[] var1 = var0.replace("\r", "").split("\n");

      for(int var2 = var1.length - 1; var2 >= 0; --var2) {
         if (var1[var2].trim().length() > 0) {
            return var1[var2].trim();
         }
      }

      return "";
   }

   public static Socket connect(String var0, int var1) throws IOException {
      ProxyAcc.Entry var2 = ProxyAcc.detect();
      ProxyHolder.Info var3 = ProxyHolder.current(var2.acc);
      String var4 = var2.label() + " | " + ProxyLog.describe(var3) + " -> " + var0 + ":" + var1;
      if (var3 == null) {
         Socket var9 = new Socket(Proxy.NO_PROXY);

         try {
            var9.connect(new InetSocketAddress(var0, var1));
            ProxyLog.write(var4 + " | OK" + wire(var9));
            return var9;
         } catch (IOException var7) {
            safeClose(var9);
            ProxyLog.write(var4 + " | LỖI " + reason(var7));
            throw var7;
         }
      } else {
         try {
            Socket var5 = var3.type == 2 ? connectViaHttp(var3, var0, var1) : connectViaSocks(var3, var0, var1);
            logStatus(var3.typeName() + " " + var3.host + ":" + var3.port + (var3.hasAuth() ? " (auth)" : "") + " -> " + var0 + ":" + var1 + " OK");
            ProxyLog.write(var4 + " | OK" + wire(var5));
            return var5;
         } catch (IOException var8) {
            logStatus("FAIL " + var8.getMessage());
            ProxyLog.write(var4 + " | LỖI " + var8.getMessage());
            throw var8;
         }
      }
   }

   private static Socket connectViaSocks(ProxyHolder.Info var0, String var1, int var2) throws IOException {
      Socket var3 = new Socket(Proxy.NO_PROXY);

      try {
         var3.connect(new InetSocketAddress(var0.host, var0.port), 20000);
         var3.setSoTimeout(20000);
         OutputStream var4 = var3.getOutputStream();
         InputStream var5 = var3.getInputStream();
         boolean var6 = var0.hasAuth();
         var4.write(var6 ? new byte[]{5, 1, 2} : new byte[]{5, 1, 0});
         var4.flush();
         byte[] var7 = readFully(var5, 2);
         if ((var7[0] & 255) != 5) {
            throw new IOException("phản hồi không phải SOCKS5 (ver=" + (var7[0] & 255) + ")");
         } else {
            int var8 = var7[1] & 255;
            if (var8 == 255) {
               throw new IOException("proxy từ chối phương thức xác thực");
            } else {
               if (var8 == 2) {
                  byte[] var9 = (var0.user == null ? "" : var0.user).getBytes("ISO-8859-1");
                  byte[] var10 = (var0.pass == null ? "" : var0.pass).getBytes("ISO-8859-1");
                  byte[] var11 = new byte[3 + var9.length + var10.length];
                  int var12 = 0;
                  var11[var12++] = 1;
                  var11[var12++] = (byte)var9.length;
                  System.arraycopy(var9, 0, var11, var12, var9.length);
                  var12 += var9.length;
                  var11[var12++] = (byte)var10.length;
                  System.arraycopy(var10, 0, var11, var12, var10.length);
                  var4.write(var11);
                  var4.flush();
                  byte[] var13 = readFully(var5, 2);
                  if ((var13[1] & 255) != 0) {
                     throw new IOException("sai user/pass (status=" + (var13[1] & 255) + ")");
                  }
               } else if (var8 != 0) {
                  throw new IOException("phương thức không hỗ trợ (" + var8 + ")");
               }

               byte[] var17 = var1.getBytes("ISO-8859-1");
               byte[] var18 = new byte[7 + var17.length];
               int var19 = 0;
               var18[var19++] = 5;
               var18[var19++] = 1;
               var18[var19++] = 0;
               var18[var19++] = 3;
               var18[var19++] = (byte)var17.length;
               System.arraycopy(var17, 0, var18, var19, var17.length);
               var19 += var17.length;
               var18[var19++] = (byte)(var2 >> 8 & 255);
               var18[var19] = (byte)(var2 & 255);
               var4.write(var18);
               var4.flush();
               byte[] var31 = readFully(var5, 4);
               int var32 = var31[1] & 255;
               if (var32 != 0) {
                  throw new IOException("proxy từ chối kết nối (REP=" + var32 + ")");
               } else {
                  int var14 = var31[3] & 255;
                  int var15 = var14 == 1 ? 4 : (var14 == 4 ? 16 : (var14 == 3 ? readFully(var5, 1)[0] & 255 : 0));
                  readFully(var5, var15 + 2);
                  var3.setSoTimeout(0);
                  return var3;
               }
            }
         }
      } catch (IOException var16) {
         safeClose(var3);
         throw new IOException("SOCKS5 proxy " + var0.host + ":" + var0.port + " -> " + var1 + ":" + var2 + " FAILED: " + reason(var16));
      }
   }

   private static byte[] readFully(InputStream var0, int var1) throws IOException {
      byte[] var2 = new byte[var1];

      int var4;
      for(int var3 = 0; var3 < var1; var3 += var4) {
         var4 = var0.read(var2, var3, var1 - var3);
         if (var4 < 0) {
            throw new IOException("proxy đóng kết nối giữa chừng");
         }
      }

      return var2;
   }

   private static Socket connectViaHttp(ProxyHolder.Info var0, String var1, int var2) throws IOException {
      Socket var3 = new Socket(Proxy.NO_PROXY);

      try {
         var3.connect(new InetSocketAddress(var0.host, var0.port), 20000);
         StringBuilder var4 = new StringBuilder();
         var4.append("CONNECT ").append(var1).append(':').append(var2).append(" HTTP/1.1\r\n");
         var4.append("Host: ").append(var1).append(':').append(var2).append("\r\n");
         if (var0.hasAuth()) {
            String var5 = base64(var0.user + ":" + (var0.pass == null ? "" : var0.pass));
            var4.append("Proxy-Authorization: Basic ").append(var5).append("\r\n");
         }

         var4.append("Proxy-Connection: Keep-Alive\r\n");
         var4.append("\r\n");
         OutputStream var8 = var3.getOutputStream();
         var8.write(var4.toString().getBytes("ISO-8859-1"));
         var8.flush();
         var3.setSoTimeout(20000);
         String var6 = readConnectResponse(var3.getInputStream());
         var3.setSoTimeout(0);
         if (var6 != null && var6.indexOf(" 200") >= 0) {
            return var3;
         } else {
            throw new IOException("proxy từ chối CONNECT: \"" + var6 + "\"");
         }
      } catch (IOException var7) {
         safeClose(var3);
         throw new IOException("HTTP proxy " + var0.host + ":" + var0.port + " CONNECT " + var1 + ":" + var2 + " FAILED: " + reason(var7));
      }
   }

   private static String readConnectResponse(InputStream var0) throws IOException {
      String var1 = null;
      StringBuilder var2 = new StringBuilder(128);

      int var3;
      while((var3 = var0.read()) != -1) {
         if (var3 != 13) {
            if (var3 == 10) {
               if (var1 == null) {
                  var1 = var2.toString();
               }

               if (var2.length() == 0) {
                  break;
               }

               var2.setLength(0);
            } else {
               var2.append((char)var3);
            }
         }
      }

      return var1;
   }

   public static RuntimeException sneaky(Throwable var0) throws Throwable {
      throw var0;
   }

   private static String base64(String var0) {
      try {
         return Base64.getEncoder().encodeToString(var0.getBytes("ISO-8859-1"));
      } catch (UnsupportedEncodingException var2) {
         return Base64.getEncoder().encodeToString(var0.getBytes());
      }
   }

   private static void logStatus(String var0) {
      try {
         File var1 = new File(System.getProperty("user.home"), ".microemulator");
         var1.mkdirs();
         FileWriter var2 = new FileWriter(new File(var1, "nst_proxy.log"), false);

         try {
            var2.write(var0);
            var2.write("\n");
         } finally {
            var2.close();
         }
      } catch (Exception var7) {
      }

   }

   private static void safeClose(Socket var0) {
      try {
         if (var0 != null) {
            var0.close();
         }
      } catch (IOException var2) {
      }

   }

   public static final class TestResult {
      public final boolean ok;
      public final String detail;

      public TestResult(boolean var1, String var2) {
         this.ok = var1;
         this.detail = var2;
      }
   }
}
