package org.microemu.app.classloader;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.util.StringTokenizer;
import org.microemu.app.util.IOUtils;

public class ExtensionsClassLoader extends URLClassLoader {
   private AccessControlContext a = AccessController.getContext();

   public ExtensionsClassLoader(URL[] var1, ClassLoader var2) {
      super(var1, var2);
   }

   public void addURL(URL var1) {
      super.addURL(var1);
   }

   public void addClasspath(String var1) {
      StringTokenizer var4 = new StringTokenizer(var1, ";");

      while(var4.hasMoreTokens()) {
         try {
            String var2;
            if ((var2 = var4.nextToken()).startsWith("file:")) {
               this.addURL(new URL(var2));
            } else {
               this.addURL(new URL(IOUtils.getCanonicalFileURL(new File(var2))));
            }
         } catch (MalformedURLException var3) {
            throw new Error(var3);
         }
      }

   }

   public URL getResource(String var1) {
      try {
         URL var2;
         if ((var2 = (URL)AccessController.doPrivileged(new .av(this, var1), this.a)) != null) {
            return var2;
         }
      } catch (PrivilegedActionException var3) {
      }

      return super.getResource(var1);
   }
}
