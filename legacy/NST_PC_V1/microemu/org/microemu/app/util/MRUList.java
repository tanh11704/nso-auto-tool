package org.microemu.app.util;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Stack;

public class MRUList implements XMLItem {
   protected int maxCapacity = 10;
   private Stack a = new Stack();
   private String b;
   private Class c;
   private MRUListListener d;
   private boolean e = true;

   public MRUList(Class var1, String var2) {
      this.c = var1;
      this.b = var2;
   }

   public Object push(Object var1) {
      if (!(var1 instanceof XMLItem)) {
         throw new ClassCastException(var1.getClass().getName());
      } else {
         this.e = true;
         if (this.a.size() > this.maxCapacity) {
            this.a.pop();
         }

         this.a.remove(var1);
         if (this.a.empty()) {
            this.a.add(var1);
         } else {
            this.a.insertElementAt(var1, 0);
         }

         this.a(var1);
         return var1;
      }
   }

   private void a(Object var1) {
      if (this.d != null) {
         this.d.listItemChanged(var1);
      }

   }

   public void setListener(MRUListListener var1) {
      if (this.d != null) {
         throw new IllegalArgumentException();
      } else {
         this.d = var1;
      }
   }

   public int getMaxCapacity() {
      return this.maxCapacity;
   }

   public void setMaxCapacity(int var1) {
      this.maxCapacity = var1;
   }

   public void save(.G var1) {
      if (this.e) {
         var1.b.removeAllElements();
         var1.a((String)"maxCapacity", (Object)String.valueOf(this.maxCapacity));
         Iterator var2 = this.a.iterator();

         while(var2.hasNext()) {
            ((XMLItem)var2.next()).save(var1.a(this.b));
         }

         this.e = false;
      }
   }

   public void read(.G var1) {
      this.e = false;
      this.a.removeAllElements();
      this.maxCapacity = var1.b((String)"maxCapacity", 10);
      Enumeration var6 = var1.b.elements();

      while(var6.hasMoreElements()) {
         .G var2;
         if ((var2 = (.G)var6.nextElement()).c.equals(this.b)) {
            try {
               XMLItem var3;
               (var3 = (XMLItem)this.c.newInstance()).read(var2);
               this.a.add(var3);
            } catch (InstantiationException var4) {
               throw new RuntimeException(var4);
            } catch (IllegalAccessException var5) {
               throw new RuntimeException(var5);
            }
         }
      }

      if (!this.a.empty()) {
         ListIterator var7 = this.a.listIterator(this.a.size());

         while(var7.hasPrevious()) {
            XMLItem var8 = (XMLItem)var7.previous();
            this.a(var8);
         }
      }

   }
}
