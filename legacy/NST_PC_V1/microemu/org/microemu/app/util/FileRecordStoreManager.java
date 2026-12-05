package org.microemu.app.util;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;
import javax.microedition.rms.RecordStoreNotFoundException;
import org.microemu.MicroEmulator;
import org.microemu.RecordStoreManager;
import org.microemu.app.Config;
import org.microemu.log.Logger;
import org.microemu.util.ExtendedRecordListener;
import org.microemu.util.RecordStoreImpl;

public class FileRecordStoreManager implements RecordStoreManager {
   private static final List a;
   private MicroEmulator b;
   private Hashtable c = new Hashtable();
   private ExtendedRecordListener d = null;
   private AccessControlContext e;
   private FilenameFilter f = new .bc(this);

   public void init(MicroEmulator var1) {
      this.b = var1;
      this.e = AccessController.getContext();
   }

   public String getName() {
      return "File record store";
   }

   public File getSuiteFolder() {
      return new File(Config.getConfigPath(), "suite-" + this.b.getLauncher().getSuiteName());
   }

   private static String a(String var0) {
      return "_%%" + var0.charAt(0) + "%%_";
   }

   private static String b(String var0) {
      String var3;
      String var4;
      for(Iterator var1 = a.iterator(); var1.hasNext(); var0 = var0.replaceAll(var4, var3)) {
         var3 = a(var4 = (String)var1.next());
         if (var4.equals("\\")) {
            var4 = "\\\\";
         }

         var4 = "[" + var4 + "]";
      }

      return var0 + ".rs";
   }

   public void deleteRecordStore(String var1) {
      File var2 = new File(this.getSuiteFolder(), b(var1));
      RecordStoreImpl var3;
      if ((var3 = (RecordStoreImpl)this.c.get(var2.getName())) != null && var3.isOpen()) {
         throw new RecordStoreException();
      } else {
         try {
            this.a(var2);
         } catch (FileNotFoundException var5) {
            throw new RecordStoreNotFoundException(var1);
         }

         try {
            AccessController.doPrivileged(new .bd(this, var2, var1), this.e);
         } catch (PrivilegedActionException var4) {
            Logger.error("Unable remove file " + var2, (Throwable)var4);
            throw new RecordStoreException();
         }
      }
   }

   public RecordStore openRecordStore(String var1, boolean var2) {
      File var3 = new File(this.getSuiteFolder(), b(var1));

      RecordStoreImpl var4;
      try {
         var4 = this.a(var3);
      } catch (FileNotFoundException var5) {
         if (!var2) {
            throw new RecordStoreNotFoundException(var1);
         }

         var4 = new RecordStoreImpl(this, var1);
         this.a(var3, var4);
      }

      var4.setOpen(true);
      if (this.d != null) {
         var4.addRecordListener(this.d);
      }

      this.c.put(var3.getName(), var4);
      this.fireRecordStoreListener(8, var1);
      return var4;
   }

   public String[] listRecordStores() {
      String[] var1;
      try {
         var1 = (String[])AccessController.doPrivileged(new .be(this), this.e);
      } catch (PrivilegedActionException var7) {
         Logger.error("Unable to access storeFiles", (Throwable)var7);
         return null;
      }

      if (var1 != null) {
         if (var1.length == 0) {
            var1 = null;
         } else {
            for(int var2 = 0; var2 < var1.length; ++var2) {
               String var3 = var1[var2];

               String var5;
               String var6;
               for(Iterator var4 = a.iterator(); var4.hasNext(); var3 = var3.replaceAll(var6, var5)) {
                  var6 = a(var5 = (String)var4.next());
                  if (var5.equals("\\")) {
                     var5 = "\\\\";
                  }
               }

               var1[var2] = var3.substring(0, var3.length() - 3);
            }
         }
      }

      return var1;
   }

   public void saveChanges(RecordStoreImpl var1) {
      File var2 = new File(this.getSuiteFolder(), b(var1.getName()));
      this.a(var2, var1);
   }

   public void init() {
   }

   public void deleteStores() {
      String[] var1 = this.listRecordStores();

      for(int var2 = 0; var2 < var1.length; ++var2) {
         String var3 = var1[var2];

         try {
            this.deleteRecordStore(var3);
         } catch (RecordStoreException var4) {
            Logger.debug("deleteRecordStore", (Throwable)var4);
         }
      }

   }

   private RecordStoreImpl a(File var1) {
      try {
         return (RecordStoreImpl)AccessController.doPrivileged(new .bf(this, var1), this.e);
      } catch (PrivilegedActionException var3) {
         if (var3.getCause() instanceof FileNotFoundException) {
            throw (FileNotFoundException)var3.getCause();
         } else {
            Logger.error("Unable access file " + var1, (Throwable)var3);
            throw new FileNotFoundException();
         }
      }
   }

   private RecordStoreImpl b(File var1) {
      RecordStoreImpl var2 = null;

      try {
         DataInputStream var3 = new DataInputStream(new BufferedInputStream(new FileInputStream(var1)));
         var2 = new RecordStoreImpl(this, var3);
         var3.close();
      } catch (FileNotFoundException var4) {
         throw var4;
      } catch (IOException var5) {
         Logger.error("RecordStore.loadFromDisk: ERROR reading " + var1.getName(), (Throwable)var5);
      }

      return var2;
   }

   private void a(File var1, RecordStoreImpl var2) {
      try {
         AccessController.doPrivileged(new .bg(this, var1, var2), this.e);
      } catch (PrivilegedActionException var3) {
         if (var3.getCause() instanceof RecordStoreException) {
            throw (RecordStoreException)var3.getCause();
         } else {
            Logger.error("Unable access file " + var1, (Throwable)var3);
            throw new RecordStoreException();
         }
      }
   }

   public int getSizeAvailable(RecordStoreImpl var1) {
      return 1048576;
   }

   public void setRecordListener(ExtendedRecordListener var1) {
      this.d = var1;
   }

   public void fireRecordStoreListener(int var1, String var2) {
      if (this.d != null) {
         this.d.recordStoreEvent(var1, System.currentTimeMillis(), var2);
      }

   }

   public static FilenameFilter a(FileRecordStoreManager var0) {
      return var0.f;
   }

   public static RecordStoreImpl a(FileRecordStoreManager var0, File var1) {
      return var0.b(var1);
   }

   public static void a(FileRecordStoreManager var0, File var1, RecordStoreImpl var2) {
      File var10000 = var1;
      RecordStoreImpl var5 = var2;
      File var4 = var10000;
      if (!var10000.getParentFile().exists() && !var4.getParentFile().mkdirs()) {
         throw new RecordStoreException("Unable to create recordStore directory");
      } else {
         try {
            DataOutputStream var6 = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(var4)));
            var5.write(var6);
            var6.close();
         } catch (IOException var3) {
            Logger.error("RecordStore.saveToDisk: ERROR writting object to " + var4.getName(), (Throwable)var3);
            throw new RecordStoreException(var3.getMessage());
         }
      }
   }

   static {
      (a = new Vector()).add(":");
      a.add("*");
      a.add("?");
      a.add("=");
      a.add("|");
      a.add("/");
      a.add("\\");
      a.add("\"");
   }
}
