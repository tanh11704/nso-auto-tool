package org.microemu.app.classloader;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.StringTokenizer;
import org.microemu.app.util.IOUtils;
import org.microemu.log.Logger;

public class MIDletClassLoader extends URLClassLoader {
   public static boolean instrumentMIDletClasses = true;
   public static boolean traceClassLoading = false;
   public static boolean traceSystemClassLoading = false;
   public static boolean enhanceCatchBlock = false;
   public static final boolean debug = false;
   private boolean a = false;
   private boolean b = false;
   private InstrumentationConfig c = new InstrumentationConfig();
   private Set d = new HashSet();
   private AccessControlContext e = AccessController.getContext();

   public MIDletClassLoader(ClassLoader var1) {
      super(new URL[0], var1);
      this.c.setEnhanceCatchBlock(enhanceCatchBlock);
      this.c.setEnhanceThreadCreation(true);
   }

   public void configure(MIDletClassLoaderConfig var1, boolean var2) {
      for(String var4 : var1.b) {
         StringTokenizer var7 = new StringTokenizer(var4, File.pathSeparator);

         while(var7.hasMoreTokens()) {
            this.addURL(new URL(IOUtils.getCanonicalFileClassLoaderURL(new File(var7.nextToken()))));
         }
      }

      Iterator var5 = var1.a.iterator();

      while(var5.hasNext()) {
         this.addClassURL((String)var5.next());
      }

      int var6 = var1.getDelegationType(var2);
      this.a = var6 == 2;
      this.b = var6 == 1;
   }

   public void addClassURL(String var1) {
      String var2 = getClassResourceName(var1);
      URL var3;
      if ((var3 = this.getParent().getResource(var2)) == null) {
         var3 = this.getResource(var2);
      }

      if (var3 == null) {
         throw new MalformedURLException("Unable to find class " + var1 + " URL");
      } else {
         var1 = var3.toExternalForm();
         this.addURL(new URL(var1.substring(0, var1.length() - var2.length())));
      }
   }

   public void addURL(URL var1) {
      super.addURL(var1);
   }

   protected synchronized Class loadClass(String var1, boolean var2) {
      Class var3;
      if ((var3 = this.findLoadedClass(var1)) == null) {
         try {
            var3 = this.findClass(var1);
         } catch (ClassNotFoundException var5) {
            if (var5 instanceof .aA || this.a) {
               if (traceSystemClassLoading) {
                  Logger.info("Load system class", var1);
               }

               if ((var3 = super.loadClass(var1, false)) == null) {
                  throw new ClassNotFoundException(var1);
               }
            }
         }
      }

      if (var2) {
         this.resolveClass(var3);
      }

      return var3;
   }

   public URL getResource(String var1) {
      try {
         return (URL)AccessController.doPrivileged(new .aw(this, var1), this.e);
      } catch (PrivilegedActionException var2) {
         return null;
      }
   }

   public InputStream getResourceAsStream(String var1) {
      URL var3;
      if ((var3 = this.getResource(var1)) == null) {
         return null;
      } else {
         try {
            return (InputStream)AccessController.doPrivileged(new .ax(this, var3), this.e);
         } catch (PrivilegedActionException var2) {
            return null;
         }
      }
   }

   public boolean classLoadByParent(String var1) {
      if (var1.startsWith("java.")) {
         return true;
      } else if (var1.startsWith("sun.reflect.")) {
         return true;
      } else if (var1.startsWith("javax.microedition.")) {
         return true;
      } else if (var1.startsWith("javax.")) {
         return true;
      } else {
         return this.d.contains(var1);
      }
   }

   public void disableClassPreporcessing(Class var1) {
      this.disableClassPreporcessing(var1.getName());
   }

   public void disableClassPreporcessing(String var1) {
      this.d.add(var1);
   }

   public static String getClassResourceName(String var0) {
      return var0.replace('.', '/').concat(".class");
   }

   protected Class findClass(String var1) {
      if (this.classLoadByParent(var1)) {
         throw new .aA(var1);
      } else {
         InputStream var2;
         try {
            if ((var2 = (InputStream)AccessController.doPrivileged(new .ay(this, var1), this.e)) == null && this.b) {
               boolean var3;
               try {
                  this.addClassURL(var1);
                  var3 = true;
               } catch (MalformedURLException var14) {
                  var3 = false;
               }

               if (var3) {
                  var2 = (InputStream)AccessController.doPrivileged(new .az(this, var1), this.e);
               }
            }
         } catch (PrivilegedActionException var15) {
            throw new ClassNotFoundException(var1, var15.getCause());
         }

         if (var2 == null) {
            throw new ClassNotFoundException(var1);
         } else {
            int var4;
            byte[] var17;
            try {
               if (traceClassLoading) {
                  Logger.info("Load MIDlet class", var1);
               }

               if (instrumentMIDletClasses) {
                  var4 = (var17 = ClassPreprocessor.instrument(var2, this.c)).length;
               } else {
                  var17 = new byte[2048];
                  var4 = 0;

                  while(true) {
                     int var5;
                     try {
                        var5 = var2.read(var17, var4, var17.length - var4);
                     } catch (IOException var13) {
                        throw new ClassNotFoundException(var1, var13);
                     }

                     if (var5 == -1) {
                        break;
                     }

                     if (var17.length + 2048 > 16384) {
                        throw new ClassNotFoundException(var1, new ClassFormatError("Class object is bigger than 16 Kilobyte"));
                     }

                     var4 += var5;
                     if (var17.length == var4) {
                        byte[] var18 = new byte[var17.length + 2048];
                        System.arraycopy(var17, 0, var18, 0, var17.length);
                        var17 = var18;
                     } else if (var17.length < var4) {
                        throw new ClassNotFoundException(var1, new ClassFormatError("Internal read error"));
                     }
                  }
               }
            } finally {
               try {
                  var2.close();
               } catch (IOException var12) {
               }

            }

            return this.defineClass(var1, var17, 0, var4);
         }
      }
   }

   public static boolean a(MIDletClassLoader var0) {
      return var0.a;
   }
}
