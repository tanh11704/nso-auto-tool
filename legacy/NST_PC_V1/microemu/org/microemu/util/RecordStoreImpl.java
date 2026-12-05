package org.microemu.util;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.rms.InvalidRecordIDException;
import javax.microedition.rms.RecordComparator;
import javax.microedition.rms.RecordEnumeration;
import javax.microedition.rms.RecordFilter;
import javax.microedition.rms.RecordListener;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreFullException;
import javax.microedition.rms.RecordStoreNotOpenException;
import org.microemu.RecordStoreManager;

public class RecordStoreImpl extends RecordStore {
   protected Hashtable records = new Hashtable();
   private String a;
   private int b = 0;
   private long c = 0L;
   private int d = 1;
   private transient boolean e;
   private transient RecordStoreManager f;
   private transient Vector g = new Vector();

   public RecordStoreImpl(RecordStoreManager var1, String var2) {
      this.f = var1;
      if (var2.length() <= 32) {
         this.a = var2;
      } else {
         this.a = var2.substring(0, 32);
      }

      this.e = false;
   }

   public RecordStoreImpl(RecordStoreManager var1, DataInputStream var2) {
      this.f = var1;
      this.a = var2.readUTF();
      this.b = var2.readInt();
      this.c = var2.readLong();
      this.d = var2.readInt();

      try {
         while(true) {
            int var5 = var2.readInt();
            byte[] var3 = new byte[var2.readInt()];
            var2.read(var3, 0, var3.length);
            this.records.put(var5, var3);
         }
      } catch (EOFException var4) {
      }
   }

   public void write(DataOutputStream var1) {
      var1.writeUTF(this.a);
      var1.writeInt(this.b);
      var1.writeLong(this.c);
      var1.writeInt(this.d);
      Enumeration var2 = this.records.keys();

      while(var2.hasMoreElements()) {
         Integer var3 = (Integer)var2.nextElement();
         var1.writeInt(var3);
         byte[] var4 = (byte[])this.records.get(var3);
         var1.writeInt(var4.length);
         var1.write(var4);
      }

   }

   public boolean isOpen() {
      return this.e;
   }

   public void setOpen(boolean var1) {
      this.e = var1;
   }

   public void closeRecordStore() {
      if (!this.e) {
         throw new RecordStoreNotOpenException();
      } else {
         if (this.g != null) {
            this.g.removeAllElements();
         }

         this.f.fireRecordStoreListener(9, this.getName());
         this.e = false;
      }
   }

   public String getName() {
      if (!this.e) {
         throw new RecordStoreNotOpenException();
      } else {
         return this.a;
      }
   }

   public int getVersion() {
      if (!this.e) {
         throw new RecordStoreNotOpenException();
      } else {
         synchronized(this) {
            return this.b;
         }
      }
   }

   public int getNumRecords() {
      if (!this.e) {
         throw new RecordStoreNotOpenException();
      } else {
         synchronized(this) {
            return this.records.size();
         }
      }
   }

   public int getSize() {
      if (!this.e) {
         throw new RecordStoreNotOpenException();
      } else {
         int var1 = 0;

         for(Enumeration var2 = this.records.keys(); var2.hasMoreElements(); var1 += ((byte[])this.records.get(var2.nextElement())).length) {
         }

         return var1;
      }
   }

   public int getSizeAvailable() {
      if (!this.e) {
         throw new RecordStoreNotOpenException();
      } else {
         return this.f.getSizeAvailable(this);
      }
   }

   public long getLastModified() {
      if (!this.e) {
         throw new RecordStoreNotOpenException();
      } else {
         synchronized(this) {
            return this.c;
         }
      }
   }

   public void addRecordListener(RecordListener var1) {
      if (!this.g.contains(var1)) {
         this.g.addElement(var1);
      }

   }

   public void removeRecordListener(RecordListener var1) {
      this.g.removeElement(var1);
   }

   public int getNextRecordID() {
      if (!this.e) {
         throw new RecordStoreNotOpenException();
      } else {
         synchronized(this) {
            return this.d;
         }
      }
   }

   public int addRecord(byte[] var1, int var2, int var3) {
      if (!this.e) {
         throw new RecordStoreNotOpenException();
      } else if (var1 == null && var3 > 0) {
         throw new NullPointerException();
      } else if (var3 > this.f.getSizeAvailable(this)) {
         throw new RecordStoreFullException();
      } else {
         byte[] var4 = new byte[var3];
         if (var1 != null) {
            System.arraycopy(var1, var2, var4, 0, var3);
         }

         int var6;
         synchronized(this) {
            this.records.put(this.d, var4);
            ++this.b;
            var6 = this.d++;
            this.c = System.currentTimeMillis();
         }

         this.f.saveChanges(this);
         this.a(1, var6);
         return var6;
      }
   }

   public void deleteRecord(int var1) {
      if (!this.e) {
         throw new RecordStoreNotOpenException();
      } else {
         synchronized(this) {
            if (this.records.remove(var1) == null) {
               throw new InvalidRecordIDException();
            }

            ++this.b;
            this.c = System.currentTimeMillis();
         }

         this.f.saveChanges(this);
         this.a(4, var1);
      }
   }

   public int getRecordSize(int var1) {
      if (!this.e) {
         throw new RecordStoreNotOpenException();
      } else {
         synchronized(this) {
            byte[] var4;
            if ((var4 = (byte[])this.records.get(var1)) == null) {
               throw new InvalidRecordIDException();
            } else {
               return var4.length;
            }
         }
      }
   }

   public int getRecord(int var1, byte[] var2, int var3) {
      int var4;
      synchronized(this) {
         var4 = this.getRecordSize(var1);
         System.arraycopy(this.records.get(var1), 0, var2, var3, var4);
      }

      this.a(2, var1);
      return var4;
   }

   public byte[] getRecord(int var1) {
      byte[] var2;
      synchronized(this) {
         var2 = new byte[this.getRecordSize(var1)];
         this.getRecord(var1, var2, 0);
      }

      return var2.length <= 0 ? null : var2;
   }

   public void setRecord(int var1, byte[] var2, int var3, int var4) {
      if (!this.e) {
         throw new RecordStoreNotOpenException();
      } else if (var4 > this.f.getSizeAvailable(this)) {
         throw new RecordStoreFullException();
      } else {
         byte[] var5 = new byte[var4];
         System.arraycopy(var2, var3, var5, 0, var4);
         synchronized(this) {
            Integer var7 = var1;
            if (this.records.remove(var7) == null) {
               throw new InvalidRecordIDException();
            }

            this.records.put(var7, var5);
            ++this.b;
            this.c = System.currentTimeMillis();
         }

         this.f.saveChanges(this);
         this.a(3, var1);
      }
   }

   public RecordEnumeration enumerateRecords(RecordFilter var1, RecordComparator var2, boolean var3) {
      if (!this.e) {
         throw new RecordStoreNotOpenException();
      } else {
         return new RecordEnumerationImpl(this, var1, var2, var3);
      }
   }

   public int getHeaderSize() {
      return this.a.length() + 4 + 8 + 4;
   }

   public int getRecordHeaderSize() {
      return 8;
   }

   private void a(int var1, int var2) {
      long var3 = System.currentTimeMillis();
      if (this.g != null) {
         Enumeration var5 = this.g.elements();

         while(var5.hasMoreElements()) {
            RecordListener var6;
            if ((var6 = (RecordListener)var5.nextElement()) instanceof ExtendedRecordListener) {
               ((ExtendedRecordListener)var6).recordEvent(var1, var3, this, var2);
            } else {
               switch (var1) {
                  case 1:
                     var6.recordAdded(this, var2);
                  case 2:
                  default:
                     break;
                  case 3:
                     var6.recordChanged(this, var2);
                     break;
                  case 4:
                     var6.recordDeleted(this, var2);
               }
            }
         }
      }

   }
}
