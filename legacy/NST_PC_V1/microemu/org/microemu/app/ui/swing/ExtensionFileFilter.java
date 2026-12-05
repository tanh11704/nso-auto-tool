package org.microemu.app.ui.swing;

import java.io.File;
import java.util.Hashtable;
import javax.swing.filechooser.FileFilter;

public class ExtensionFileFilter extends FileFilter {
   private String a;
   private Hashtable b = new Hashtable();

   public ExtensionFileFilter(String var1) {
      this.a = var1;
   }

   public boolean accept(File var1) {
      if (var1 != null) {
         if (var1.isDirectory()) {
            return true;
         }

         int var2;
         String var3;
         String var10000 = var1 != null && (var2 = (var3 = var1.getName()).lastIndexOf(46)) > 0 && var2 < var3.length() - 1 ? var3.substring(var2 + 1).toLowerCase() : null;
         String var4 = var10000;
         if (var10000 != null && this.b.get(var4) != null) {
            return true;
         }
      }

      return false;
   }

   public void addExtension(String var1) {
      this.b.put(var1.toLowerCase(), this);
   }

   public String getDescription() {
      return this.a;
   }
}
