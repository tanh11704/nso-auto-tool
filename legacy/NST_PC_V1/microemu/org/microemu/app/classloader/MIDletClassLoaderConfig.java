package org.microemu.app.classloader;

import java.util.List;
import java.util.Vector;
import org.microemu.app.ConfigurationException;

public class MIDletClassLoaderConfig {
   public static final int DELEGATION_STRICT = 0;
   public static final int DELEGATION_RELAXED = 1;
   public static final int DELEGATION_DELEGATING = 2;
   public static final int DELEGATION_SYSTEM = 3;
   private int c = 0;
   private boolean d = false;
   List a = new Vector();
   List b = new Vector();

   public void setDelegationType(String var1) {
      if ("strict".equalsIgnoreCase(var1)) {
         this.c = 0;
      } else if ("relaxed".equalsIgnoreCase(var1)) {
         this.c = 1;
      } else if ("delegating".equalsIgnoreCase(var1)) {
         this.c = 2;
      } else {
         if (!"system".equalsIgnoreCase(var1)) {
            throw new ConfigurationException("Unknown delegationType [" + var1 + "]");
         }

         if (this.a.size() != 0 || this.b.size() != 0) {
            throw new ConfigurationException("Can't extend system CLASSPATH");
         }

         this.c = 3;
      }

      this.d = true;
   }

   public int getDelegationType(boolean var1) {
      return !this.d && !var1 ? 1 : this.c;
   }

   public boolean isClassLoaderDisabled() {
      return this.c == 3;
   }

   public void addAppClassPath(String var1) {
      if (this.c == 3) {
         throw new ConfigurationException("Can't extend system CLASSPATH");
      } else {
         this.b.add(var1);
      }
   }

   public void addAppClass(String var1) {
      if (this.c == 3) {
         throw new ConfigurationException("Can't extend system CLASSPATH");
      } else {
         this.a.add(var1);
      }
   }
}
