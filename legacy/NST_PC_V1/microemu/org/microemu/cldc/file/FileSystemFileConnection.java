package org.microemu.cldc.file;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.Enumeration;
import java.util.Vector;
import javax.microedition.io.file.ConnectionClosedException;
import javax.microedition.io.file.FileConnection;

public class FileSystemFileConnection implements FileConnection {
   private String a;
   private File b;
   private String c;
   private String d;
   private File e;
   private boolean f;
   private boolean g;
   private Throwable h = null;
   private FileSystemConnectorImpl i;
   private InputStream j;
   private OutputStream k;
   private AccessControlContext l;
   private static boolean m = false;

   public FileSystemFileConnection(String var1, String var2, FileSystemConnectorImpl var3) {
      int var4;
      if ((var4 = var2.indexOf(47)) == -1) {
         throw new IOException("Invalid path " + var2);
      } else {
         this.a = var1;
         this.i = var3;
         this.c = var2.substring(0, var4);
         this.d = var2.substring(var4 + 1);
         if (this.d.length() == 0) {
            throw new IOException("Invalid path " + var2);
         } else {
            int var5 = this.d.indexOf(47);
            this.f = var5 == -1 || var5 == this.d.length() - 1;
            if (this.d.charAt(this.d.length() - 1) == '/') {
               this.d = this.d.substring(0, this.d.length() - 1);
            }

            this.l = AccessController.getContext();
            AccessController.doPrivileged(new .bq(this), this.l);
         }
      }
   }

   private Object a(PrivilegedExceptionAction var1) {
      return FileSystemConnectorImpl.a(var1, this.l);
   }

   private static boolean a(.bL var0) {
      return (Boolean)AccessController.doPrivileged(var0);
   }

   public static File getRoot(String var0) {
      try {
         if (var0 == null) {
            File var4;
            if (!(var4 = new File(System.getProperty("user.home") + "/.microemulator/filesystem")).exists()) {
               if (!var4.mkdirs()) {
                  throw new RuntimeException("Can't create filesystem root " + var4.getAbsolutePath());
               }

               File var1;
               if (!(var1 = new File(var4, "c")).exists()) {
                  var1.mkdirs();
               }

               if (!(var1 = new File(var4, "e")).exists()) {
                  var1.mkdirs();
               }
            }

            return var4;
         } else {
            File var3;
            if (!(var3 = new File(var0)).isDirectory()) {
               throw new RuntimeException("Can't find filesystem root " + var3.getAbsolutePath());
            } else {
               return var3;
            }
         }
      } catch (SecurityException var2) {
         System.out.println("Cannot access user.home " + var2);
         return null;
      }
   }

   public static Enumeration a(String var0, String var1) {
      File[] var2;
      if (var1 != null) {
         (var2 = new File[1])[0] = getRoot(var0 + var1);
      } else if ((var2 = getRoot(var0).listFiles()) == null) {
         return (new Vector()).elements();
      }

      Vector var4 = new Vector();

      for(int var5 = 0; var5 < var2.length; ++var5) {
         File var3;
         if (!(var3 = var2[var5]).isHidden() && var3.isDirectory()) {
            var4.add(var3.getName() + '/');
         }
      }

      return var4.elements();
   }

   public long availableSize() {
      this.b();
      return this.b == null ? -1L : this.a("getFreeSpace");
   }

   public long totalSize() {
      this.b();
      return this.b == null ? -1L : this.a("getTotalSpace");
   }

   public boolean canRead() {
      this.b();
      return a((.bL)(new .bD(this)));
   }

   public boolean canWrite() {
      this.b();
      return a((.bL)(new .bE(this)));
   }

   public void create() {
      this.b();
      this.a((PrivilegedExceptionAction)(new .bF(this)));
   }

   public void delete() {
      this.b();
      this.a((PrivilegedExceptionAction)(new .bG(this)));
   }

   public long directorySize(boolean var1) {
      this.b();
      return (Long)this.a((PrivilegedExceptionAction)(new .bH(this, var1)));
   }

   private static long b(File var0, boolean var1) {
      long var2 = 0L;
      if ((var0 = ((File)var0).listFiles()) == null) {
         return 0L;
      } else {
         for(int var4 = 0; var4 < var0.length; ++var4) {
            File var5 = var0[var4];
            if (var1 && var5.isDirectory()) {
               var2 += b(var5, true);
            } else {
               var2 += var5.length();
            }
         }

         return var2;
      }
   }

   public boolean exists() {
      this.b();
      return a((.bL)(new .bI(this)));
   }

   public long fileSize() {
      this.b();
      return (Long)this.a((PrivilegedExceptionAction)(new .bJ(this)));
   }

   public String getName() {
      this.b();
      if (this.f) {
         return "";
      } else {
         return this.g ? this.e.getName() + '/' : this.e.getName();
      }
   }

   public String getPath() {
      this.b();
      if (this.f) {
         return "/" + this.d + '/';
      } else {
         int var1;
         return (var1 = this.d.lastIndexOf(47)) == -1 ? "/" : "/" + this.d.substring(0, var1 + 1);
      }
   }

   public String getURL() {
      this.b();
      return "file://" + this.c + '/' + this.d + (this.g ? "/" : "");
   }

   public boolean isDirectory() {
      this.b();
      return this.g;
   }

   public boolean isHidden() {
      this.b();
      return a((.bL)(new .bK(this)));
   }

   public long lastModified() {
      this.b();
      return (Long)AccessController.doPrivileged(new .br(this), this.l);
   }

   public void mkdir() {
      this.b();
      this.a((PrivilegedExceptionAction)(new .bs(this)));
   }

   public Enumeration list() {
      return this.list((String)null, false);
   }

   public Enumeration list(String var1, boolean var2) {
      this.b();
      return (Enumeration)this.a((PrivilegedExceptionAction)(new .bt(this, var1, var2)));
   }

   public boolean isOpen() {
      return this.e != null;
   }

   private void a() {
      if (this.g) {
         throw new IOException("Unable to open Stream on directory");
      }
   }

   public InputStream openInputStream() {
      this.b();
      this.a();
      if (this.j != null) {
         throw new IOException("InputStream already opened");
      } else {
         this.j = (InputStream)this.a((PrivilegedExceptionAction)(new .bu(this)));
         return this.j;
      }
   }

   public DataInputStream openDataInputStream() {
      return new DataInputStream(this.openInputStream());
   }

   public OutputStream openOutputStream() {
      return this.a(false);
   }

   private OutputStream a(boolean var1) {
      this.b();
      this.a();
      if (this.k != null) {
         throw new IOException("OutputStream already opened");
      } else {
         this.k = (OutputStream)this.a((PrivilegedExceptionAction)(new .bw(this, var1)));
         return this.k;
      }
   }

   public DataOutputStream openDataOutputStream() {
      return new DataOutputStream(this.openOutputStream());
   }

   public OutputStream openOutputStream(long var1) {
      this.b();
      this.a();
      if (this.k != null) {
         throw new IOException("OutputStream already opened");
      } else {
         this.truncate(var1);
         return this.a(true);
      }
   }

   public void rename(String var1) {
      this.b();
      if (var1.indexOf(47) != -1) {
         throw new IllegalArgumentException("Name contains path specification " + var1);
      } else {
         this.a((PrivilegedExceptionAction)(new .by(this, var1)));
         this.d = this.getPath() + var1;
      }
   }

   public void setFileConnection(String var1) {
      this.b();
   }

   public void setHidden(boolean var1) {
      this.b();
   }

   private void a(String var1, Boolean var2) {
      if (m) {
         throw new IOException("Not supported on Java version < 6");
      } else {
         try {
            Method var4 = this.e.getClass().getMethod(var1, Boolean.TYPE);
            this.a((PrivilegedExceptionAction)(new .bz(this, var4, var2)));
         } catch (NoSuchMethodException var3) {
            m = true;
            throw new IOException("Not supported on Java version < 6");
         }
      }
   }

   private long a(String var1) {
      if (m) {
         throw new SecurityException("Not supported on Java version < 6");
      } else {
         try {
            Method var4 = this.e.getClass().getMethod(var1);
            return (Long)this.a((PrivilegedExceptionAction)(new .bA(this, var4)));
         } catch (IOException var2) {
            throw new SecurityException(var2.getMessage());
         } catch (NoSuchMethodException var3) {
            m = true;
            throw new SecurityException("Not supported on Java version < 6");
         }
      }
   }

   public void setReadable(boolean var1) {
      this.b();
      this.a("setReadable", var1);
   }

   public void setWritable(boolean var1) {
      this.b();
      if (!var1) {
         this.a((PrivilegedExceptionAction)(new .bB(this)));
      } else {
         this.a("setWritable", var1);
      }
   }

   public void truncate(long var1) {
      this.b();
      this.a((PrivilegedExceptionAction)(new .bC(this, var1)));
   }

   public long usedSize() {
      try {
         return this.fileSize();
      } catch (IOException var1) {
         return -1L;
      }
   }

   public void close() {
      if (this.e != null) {
         if (this.i != null) {
            this.i.a.remove(this);
         }

         this.h = new Throwable();
         this.h.fillInStackTrace();
         this.e = null;
      }

   }

   private void b() {
      if (this.e == null) {
         if (this.h != null) {
            this.h.printStackTrace();
         }

         throw new ConnectionClosedException("Connection already closed");
      }
   }

   public static File a(FileSystemFileConnection var0, File var1) {
      return var0.b = var1;
   }

   public static String a(FileSystemFileConnection var0) {
      return var0.a;
   }

   public static File b(FileSystemFileConnection var0, File var1) {
      return var0.e = var1;
   }

   public static File b(FileSystemFileConnection var0) {
      return var0.b;
   }

   public static String c(FileSystemFileConnection var0) {
      return var0.d;
   }

   public static boolean a(FileSystemFileConnection var0, boolean var1) {
      return var0.g = var1;
   }

   public static File d(FileSystemFileConnection var0) {
      return var0.e;
   }

   public static long a(File var0, boolean var1) {
      return b(var0, var1);
   }

   public static Enumeration a(FileSystemFileConnection var0, String var1, boolean var2) {
      boolean var6 = var2;
      if (!var0.e.isDirectory()) {
         throw new IOException("Not a directory " + var0.e.getAbsolutePath());
      } else {
         File[] var5;
         if ((var5 = var0.e.listFiles((FilenameFilter)null)) == null) {
            return (new Vector()).elements();
         } else {
            Vector var7 = new Vector();

            for(int var3 = 0; var3 < var5.length; ++var3) {
               File var4 = var5[var3];
               if (var6 || !var4.isHidden()) {
                  if (var4.isDirectory()) {
                     var7.add(var4.getName() + '/');
                  } else {
                     var7.add(var4.getName());
                  }
               }
            }

            return var7.elements();
         }
      }
   }

   public static InputStream a(FileSystemFileConnection var0, InputStream var1) {
      return var0.j = null;
   }

   public static OutputStream a(FileSystemFileConnection var0, OutputStream var1) {
      return var0.k = null;
   }
}
