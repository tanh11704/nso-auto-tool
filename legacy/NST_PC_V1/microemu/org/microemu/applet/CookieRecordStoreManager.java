package org.microemu.applet;

import java.applet.Applet;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.StringTokenizer;
import javax.microedition.rms.RecordComparator;
import javax.microedition.rms.RecordEnumeration;
import javax.microedition.rms.RecordFilter;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;
import javax.microedition.rms.RecordStoreNotFoundException;
import netscape.javascript.JSObject;
import org.microemu.MicroEmulator;
import org.microemu.RecordStoreManager;
import org.microemu.log.Logger;
import org.microemu.util.Base64Coder;
import org.microemu.util.ExtendedRecordListener;
import org.microemu.util.RecordStoreImpl;

public class CookieRecordStoreManager implements RecordStoreManager {
   private ExtendedRecordListener a = null;
   private Applet b;
   private JSObject c;
   private HashMap d;
   private String e;

   public CookieRecordStoreManager(Applet var1) {
      this.b = var1;
      Calendar.getInstance().add(1, 1);
      new SimpleDateFormat("EEE, dd-MM-yyyy hh:mm:ss z");
      this.e = "; Max-Age=31536000";
      System.out.println("CookieRecordStoreManager: " + this.e);
   }

   public void init(MicroEmulator var1) {
   }

   public String getName() {
      return this.getClass().toString();
   }

   public void deleteRecordStore(String var1) {
      .bk var2;
      if ((var2 = (.bk)this.d.get(var1)) == null) {
         throw new RecordStoreNotFoundException(var1);
      } else {
         this.a(var1, var2);
         this.d.remove(var1);
         this.fireRecordStoreListener(10, var1);
         System.out.println("deleteRecordStore: " + var1);
      }
   }

   public void deleteStores() {
      Iterator var1 = this.d.keySet().iterator();

      while(var1.hasNext()) {
         try {
            this.deleteRecordStore((String)var1.next());
         } catch (RecordStoreException var3) {
            Logger.error((Throwable)var3);
         }
      }

      System.out.println("deleteStores:");
   }

   public void init() {
      JSObject var1 = JSObject.getWindow(this.b);
      this.c = (JSObject)var1.getMember("document");
      this.d = new HashMap();
      String var8;
      if ((var8 = (String)this.c.getMember("cookie")) != null) {
         StringTokenizer var9 = new StringTokenizer(var8, ";");

         while(var9.hasMoreTokens()) {
            String var2;
            int var3;
            if ((var3 = (var2 = var9.nextToken().trim()).indexOf("=")) != -1 && var2.charAt(var3 + 1) == 'a') {
               String var4 = var2.substring(0, 1);
               String var5 = var2.substring(1, var3).trim();
               .bk var6;
               if ((var6 = (.bk)this.d.get(var5)) == null) {
                  var6 = new .bk(this);
                  this.d.put(var5, var6);
               }

               if (var4.equals("x")) {
                  var6.a(0, var2.substring(var3 + 2));
               } else {
                  try {
                     var6.a(Integer.parseInt(var4), var2.substring(var3 + 2));
                  } catch (NumberFormatException var7) {
                  }
               }

               System.out.println("init: " + var2.substring(0, var3) + "(" + var2.substring(var3 + 2) + ")");
            }
         }
      }

      System.out.println("init: " + this.d.size());
   }

   public String[] listRecordStores() {
      System.out.println("listRecordStores:");
      String[] var1;
      if ((var1 = (String[])this.d.keySet().toArray()).length == 0) {
         var1 = null;
      }

      return var1;
   }

   public RecordStore openRecordStore(String var1, boolean var2) {
      .bk var3;
      RecordStoreImpl var11;
      if ((var3 = (.bk)this.d.get(var1)) != null) {
         try {
            .bk var9 = var3;
            int var4 = 0;

            for(int var5 = 0; var5 < var9.a.length; ++var5) {
               var4 += var9.a[var5].length();
            }

            char[] var12 = new char[var4];
            int var6 = 0;

            for(int var7 = 0; var7 < var9.a.length; ++var7) {
               System.out.println("toCharArray: " + var7 + "," + var6 + "," + var4 + "," + var9.a[var7].length());
               System.arraycopy(var9.a[var7].toCharArray(), 0, var12, var6, var9.a[var7].length());
               var6 += var9.a[var7].length();
            }

            byte[] var10 = Base64Coder.decode(var12);
            var11 = new RecordStoreImpl(this, new DataInputStream(new ByteArrayInputStream(var10)));
         } catch (IOException var8) {
            Logger.error((Throwable)var8);
            throw new RecordStoreNotFoundException(var8.getMessage());
         }

         System.out.println("openRecordStore: " + var1 + " (" + var3.a().length + ")");
      } else {
         if (!var2) {
            throw new RecordStoreNotFoundException(var1);
         }

         var11 = new RecordStoreImpl(this, var1);
         System.out.println("openRecordStore: " + var1 + " (" + var3 + ")");
      }

      var11.setOpen(true);
      if (this.a != null) {
         var11.addRecordListener(this.a);
      }

      this.fireRecordStoreListener(8, var1);
      return var11;
   }

   public void saveChanges(RecordStoreImpl var1) {
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();
      DataOutputStream var3 = new DataOutputStream(var2);

      try {
         var1.write(var3);
         .bk var6 = new .bk(this, Base64Coder.encode(var2.toByteArray()));
         .bk var7;
         if ((var7 = (.bk)this.d.get(var1.getName())) != null) {
            this.a(var1.getName(), var7);
         }

         this.d.put(var1.getName(), var6);
         String[] var8;
         if ((var8 = var6.a()).length == 1) {
            this.c.setMember("cookie", "x" + var1.getName() + "=a" + var8[0] + this.e);
         } else {
            for(int var4 = 0; var4 < var8.length; ++var4) {
               this.c.setMember("cookie", var4 + var1.getName() + "=a" + var8[var4] + this.e);
            }
         }

         System.out.println("saveChanges: " + var1.getName() + " (" + var6.a().length + ")");
      } catch (IOException var5) {
         Logger.error((Throwable)var5);
      }
   }

   public int getSizeAvailable(RecordStoreImpl var1) {
      int var2 = 15360 - var1.getHeaderSize();

      try {
         for(RecordEnumeration var3 = var1.enumerateRecords((RecordFilter)null, (RecordComparator)null, false); var3.hasNextElement(); var2 -= var3.nextRecord().length + var1.getRecordHeaderSize()) {
         }
      } catch (RecordStoreException var4) {
         Logger.error((Throwable)var4);
      }

      System.out.println("getSizeAvailable: " + var2);
      return var2;
   }

   private void a(String var1, .bk var2) {
      String[] var4;
      if ((var4 = var2.a()).length == 1) {
         this.c.setMember("cookie", "x" + var1 + "=r");
      } else {
         for(int var3 = 0; var3 < var4.length; ++var3) {
            this.c.setMember("cookie", var3 + var1 + "=r");
         }
      }

      System.out.println("removeCookie: " + var1);
   }

   public void setRecordListener(ExtendedRecordListener var1) {
      this.a = var1;
   }

   public void fireRecordStoreListener(int var1, String var2) {
      if (this.a != null) {
         this.a.recordStoreEvent(var1, System.currentTimeMillis(), var2);
      }

   }
}
