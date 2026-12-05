package org.microemu.util;

import java.util.Enumeration;
import java.util.Hashtable;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;
import javax.microedition.rms.RecordStoreNotFoundException;
import org.microemu.MicroEmulator;
import org.microemu.RecordStoreManager;

public class MemoryRecordStoreManager implements RecordStoreManager {
   private Hashtable a = new Hashtable();
   private ExtendedRecordListener b = null;

   public void init(MicroEmulator var1) {
   }

   public String getName() {
      return "Memory record store";
   }

   public void deleteRecordStore(String var1) {
      RecordStoreImpl var2;
      if ((var2 = (RecordStoreImpl)this.a.get(var1)) == null) {
         throw new RecordStoreNotFoundException(var1);
      } else if (var2.isOpen()) {
         throw new RecordStoreException();
      } else {
         this.a.remove(var1);
         this.fireRecordStoreListener(10, var1);
      }
   }

   public RecordStore openRecordStore(String var1, boolean var2) {
      RecordStoreImpl var3;
      if ((var3 = (RecordStoreImpl)this.a.get(var1)) == null) {
         if (!var2) {
            throw new RecordStoreNotFoundException(var1);
         }

         var3 = new RecordStoreImpl(this, var1);
         this.a.put(var1, var3);
      }

      var3.setOpen(true);
      if (this.b != null) {
         var3.addRecordListener(this.b);
      }

      this.fireRecordStoreListener(8, var1);
      return var3;
   }

   public String[] listRecordStores() {
      String[] var1 = null;
      int var2 = 0;

      for(Enumeration var3 = this.a.keys(); var3.hasMoreElements(); ++var2) {
         if (var1 == null) {
            var1 = new String[this.a.size()];
         }

         var1[var2] = (String)var3.nextElement();
      }

      return var1;
   }

   public void saveChanges(RecordStoreImpl var1) {
   }

   public void init() {
      this.deleteStores();
   }

   public void deleteStores() {
      if (this.a != null) {
         this.a.clear();
      }

   }

   public int getSizeAvailable(RecordStoreImpl var1) {
      return (int)Runtime.getRuntime().freeMemory();
   }

   public void setRecordListener(ExtendedRecordListener var1) {
      this.b = var1;
   }

   public void fireRecordStoreListener(int var1, String var2) {
      if (this.b != null) {
         this.b.recordStoreEvent(var1, System.currentTimeMillis(), var2);
      }

   }
}
