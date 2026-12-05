package org.microemu.app.util;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Writer;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.JarInputStream;
import java.util.jar.JarOutputStream;
import java.util.jar.Manifest;
import org.microemu.app.classloader.ClassPreprocessor;
import org.microemu.app.classloader.ExtensionsClassLoader;
import org.microemu.app.classloader.InstrumentationConfig;
import org.microemu.device.impl.DeviceDisplayImpl;
import org.microemu.device.impl.DeviceImpl;
import org.microemu.log.Logger;

public class AppletProducer {
   private static Class a;
   private static Class b;

   public static void createHtml(File var0, DeviceImpl var1, String var2, File var3, File var4, File var5) {
      int var6;
      int var7;
      if (((DeviceDisplayImpl)var1.getDeviceDisplay()).isResizable()) {
         var6 = var1.getDeviceDisplay().getFullWidth();
         var7 = var1.getDeviceDisplay().getFullHeight();
      } else {
         var6 = var1.getNormalImage().getWidth();
         var7 = var1.getNormalImage().getHeight();
      }

      FileWriter var8 = null;

      try {
         (var8 = new FileWriter(var0)).write("");
         var8.write("<!DOCTYPE HTML PUBLIC \"-//W3C//DTD HTML 4.01 Transitional//EN\">\n\n");
         var8.write("<html>\n");
         var8.write("\t<head>\n");
         var8.write("\t\t<title>NST</title>\n");
         var8.write("\t</head>\n");
         var8.write("\t<body>\n");
         var8.write("\t\t<applet code=\"org.microemu.applet.Main\"\n");
         var8.write("\t\t\t\twidth=\"" + var6 + "\" height=\"" + var7 + "\"\n");
         var8.write("\t\t\t\tarchive=\"" + var4.getName() + ",");
         if (var5 != null) {
            var8.write(var5.getName() + ",");
         }

         var8.write(var3.getName() + "\">\n");
         var8.write("\t\t\t<param name=\"midlet\" value=\"" + var2 + "\">\n");
         if (var1.getDescriptorLocation() != null) {
            var8.write("\t\t\t<param name=\"device\" value=\"" + var1.getDescriptorLocation() + "\">\n");
         }

         var8.write("\t\t</applet>\n");
         var8.write("\t</body>\n");
         var8.write("</html>\n");
      } finally {
         IOUtils.closeQuietly((Writer)var8);
      }

   }

   public static void createMidlet(URL var0, File var1) {
      JarInputStream var2 = null;
      JarInputStream var3 = null;
      JarOutputStream var4 = null;
      InstrumentationConfig var5;
      (var5 = new InstrumentationConfig()).setEnhanceThreadCreation(true);

      try {
         Manifest var11;
         if ((var11 = (var2 = new JarInputStream(var0.openStream())).getManifest()) == null) {
            var4 = new JarOutputStream(new FileOutputStream(var1));
         } else {
            var4 = new JarOutputStream(new FileOutputStream(var1), var11);
         }

         byte[] var12 = new byte[1024];

         while((var13 = var2.getNextJarEntry()) != null) {
            if (!var13.isDirectory()) {
               String var14 = var13.getName();
               int var6 = 0;
               int var7 = var12.length;

               while((var7 = var2.read(var12, var6, var7)) > 0) {
                  var6 += var7;
                  var7 = 1024;
                  if (var6 + 1024 > var12.length) {
                     byte[] var8 = new byte[var6 + 1024];
                     System.arraycopy(var12, 0, var8, 0, var12.length);
                     var12 = var8;
                  }
               }

               byte[] var20 = var12;
               var7 = var6;
               if (var14.endsWith(".class")) {
                  var7 = (var20 = ClassPreprocessor.instrument(new ByteArrayInputStream(var12, 0, var6), var5)).length;
               }

               var4.putNextEntry(new JarEntry(var14));
               var4.write(var20, 0, var7);
            }
         }

         URL var15;
         if ((var15 = (a == null ? (a = a("org.microemu.app.util.AppletProducer")) : a).getResource("/microemu-injected.jar")) != null) {
            var3 = new JarInputStream(var15.openStream());

            while((var16 = var3.getNextJarEntry()) != null) {
               if (var16.getName().equals("org/microemu/Injected.class")) {
                  var4.putNextEntry(new JarEntry(var16.getName()));

                  int var17;
                  while((var17 = var3.read(var12)) > 0) {
                     var4.write(var12, 0, var17);
                  }
               }
            }
         } else {
            Logger.error("Cannot find microemu-injected.jar resource in classpath");
         }
      } finally {
         IOUtils.closeQuietly((InputStream)var2);
         IOUtils.closeQuietly((InputStream)var3);
         IOUtils.closeQuietly((OutputStream)var4);
      }

   }

   public static void main(String[] var0) {
      String var1 = null;
      File var2 = null;
      File var3 = null;
      File var4 = null;
      File var5 = null;
      File var6 = null;
      File var7 = null;
      File var8 = null;
      ArrayList var9 = new ArrayList();

      for(int var10 = 0; var10 < var0.length; ++var10) {
         var9.add(((Object[])var0)[var10]);
      }

      Iterator var17 = var9.iterator();

      while(var17.hasNext()) {
         var0 = (String)var17.next();
         var17.remove();
         if (!var0.equals("--help") && !var0.equals("-help")) {
            if (var0.equals("--midletClass")) {
               var1 = (String)var17.next();
               var17.remove();
            } else if (var0.equals("--appletInput")) {
               var2 = new File((String)var17.next());
               var17.remove();
            } else if (var0.equals("--deviceInput")) {
               var3 = new File((String)var17.next());
               var17.remove();
            } else if (var0.equals("--midletInput")) {
               var4 = new File((String)var17.next());
               var17.remove();
            } else if (var0.equals("--htmlOutput")) {
               var5 = new File((String)var17.next());
               var17.remove();
            } else if (var0.equals("--appletOutput")) {
               var6 = new File((String)var17.next());
               var17.remove();
            } else if (var0.equals("--deviceOutput")) {
               var7 = new File((String)var17.next());
               var17.remove();
            } else if (var0.equals("--midletOutput")) {
               var8 = new File((String)var17.next());
               var17.remove();
            }
         } else {
            System.out.println("--midletClass {midlet class name} \n--appletInput {emulator applet jar input file} \n--deviceInput {device jar input file} \n--midletInput {midlet jar input file} \n--htmlOutput {html output file} \n--appletOutput {emulator applet jar output file} \n--deviceOutput {device jar output file} \n--midletOutput {midlet jar output file}");
            System.exit(0);
         }
      }

      if (var1 == null || var2 == null || var3 == null || var4 == null || var5 == null || var6 == null || var7 == null || var8 == null) {
         System.out.println("--midletClass {midlet class name} \n--appletInput {emulator applet jar input file} \n--deviceInput {device jar input file} \n--midletInput {midlet jar input file} \n--htmlOutput {html output file} \n--appletOutput {emulator applet jar output file} \n--deviceOutput {device jar output file} \n--midletOutput {midlet jar output file}");
         System.exit(0);
      }

      try {
         DeviceImpl var14 = null;
         String var16 = null;
         Enumeration var18 = (new JarFile(var3)).entries();

         while(var18.hasMoreElements()) {
            String var11;
            if (((var11 = ((JarEntry)var18.nextElement()).getName()).toLowerCase().endsWith(".xml") || var11.toLowerCase().endsWith("device.txt")) && !var11.toLowerCase().startsWith("meta-inf")) {
               var16 = var11;
               break;
            }
         }

         if (var16 != null) {
            .ba var19 = new .ba();
            URL[] var20;
            (var20 = new URL[1])[0] = var3.toURI().toURL();
            ExtensionsClassLoader var15 = new ExtensionsClassLoader(var20, var20.getClass().getClassLoader());
            var14 = DeviceImpl.create(var19, var15, var16, b == null ? (b = a("org.microemu.device.j2se.J2SEDevice")) : b);
         }

         if (var14 == null) {
            System.out.println("Error parsing device package: " + var16);
            System.exit(0);
         }

         createHtml(var5, var14, var1, var8, var6, var7);
         createMidlet(var4.toURI().toURL(), var8);
         IOUtils.copyFile(var2, var6);
         IOUtils.copyFile(var3, var7);
      } catch (IOException var12) {
         var12.printStackTrace();
      }

      System.exit(0);
   }

   private static Class a(String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var1) {
         throw (new NoClassDefFoundError()).initCause(var1);
      }
   }
}
