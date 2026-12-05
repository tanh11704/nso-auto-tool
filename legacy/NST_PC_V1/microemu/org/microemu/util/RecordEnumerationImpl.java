package org.microemu.util;

import java.util.Collections;
import java.util.Enumeration;
import java.util.Vector;
import javax.microedition.rms.InvalidRecordIDException;
import javax.microedition.rms.RecordComparator;
import javax.microedition.rms.RecordEnumeration;
import javax.microedition.rms.RecordFilter;
import javax.microedition.rms.RecordListener;
import javax.microedition.rms.RecordStoreNotOpenException;

public class RecordEnumerationImpl implements RecordEnumeration {
   private RecordStoreImpl a;
   private RecordFilter b;
   private RecordComparator c;
   private boolean d;
   private Vector e = new Vector();
   private int f;
   private RecordListener g = new .ce(this);

   public RecordEnumerationImpl(RecordStoreImpl var1, RecordFilter var2, RecordComparator var3, boolean var4) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = var4;
      this.rebuild();
      if (var4) {
         var1.addRecordListener(this.g);
      }

   }

   public int numRecords() {
      return this.e.size();
   }

   public byte[] nextRecord() {
      if (!this.a.isOpen()) {
         throw new RecordStoreNotOpenException();
      } else if (this.f >= this.numRecords()) {
         throw new InvalidRecordIDException();
      } else {
         byte[] var1 = ((.cg)this.e.elementAt(this.f)).b;
         ++this.f;
         return var1;
      }
   }

   public int nextRecordId() {
      if (this.f >= this.numRecords()) {
         throw new InvalidRecordIDException();
      } else {
         int var1 = ((.cg)this.e.elementAt(this.f)).a;
         ++this.f;
         return var1;
      }
   }

   public byte[] previousRecord() {
      if (!this.a.isOpen()) {
         throw new RecordStoreNotOpenException();
      } else if (this.f < 0) {
         throw new InvalidRecordIDException();
      } else {
         byte[] var1 = ((.cg)this.e.elementAt(this.f)).b;
         --this.f;
         return var1;
      }
   }

   public int previousRecordId() {
      if (this.f < 0) {
         throw new InvalidRecordIDException();
      } else {
         int var1 = ((.cg)this.e.elementAt(this.f)).a;
         --this.f;
         return var1;
      }
   }

   public boolean hasNextElement() {
      return this.f != this.numRecords();
   }

   public boolean hasPreviousElement() {
      return this.f != 0;
   }

   public void reset() {
      this.f = 0;
   }

   public void rebuild() {
      this.e.removeAllElements();
      Enumeration var1 = this.a.records.keys();

      while(var1.hasMoreElements()) {
         Object var2 = var1.nextElement();
         byte[] var3 = (byte[])this.a.records.get(var2);
         if (this.b == null || this.b.matches(var3)) {
            this.e.add(new .cg(this, (Integer)var2, var3));
         }
      }

      if (this.c != null) {
         Collections.sort(this.e, new .cf(this));
      }

   }

   public void keepUpdated(boolean var1) {
      if (var1) {
         if (!this.d) {
            this.rebuild();
            this.a.addRecordListener(this.g);
         }
      } else {
         this.a.removeRecordListener(this.g);
      }

      this.d = var1;
   }

   public boolean isKeptUpdated() {
      return this.d;
   }

   public void destroy() {
   }

   public static RecordComparator a(RecordEnumerationImpl var0) {
      return var0.c;
   }
}
