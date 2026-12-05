package org.microemu.app;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Vector;
import java.util.jar.Attributes;
import java.util.jar.JarInputStream;
import java.util.zip.ZipException;
import javax.microedition.midlet.MIDlet;
import javax.microedition.midlet.MIDletStateChangeException;
import org.microemu.EmulatorContext;
import org.microemu.Injected;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.MIDletContext;
import org.microemu.MIDletEntry;
import org.microemu.MicroEmulator;
import org.microemu.RecordStoreManager;
import org.microemu.app.classloader.ExtensionsClassLoader;
import org.microemu.app.classloader.MIDletClassLoader;
import org.microemu.app.classloader.MIDletClassLoaderConfig;
import org.microemu.app.launcher.Launcher;
import org.microemu.app.ui.Message;
import org.microemu.app.ui.ResponseInterfaceListener;
import org.microemu.app.ui.StatusBarListener;
import org.microemu.app.util.DeviceEntry;
import org.microemu.app.util.FileRecordStoreManager;
import org.microemu.app.util.IOUtils;
import org.microemu.app.util.MIDletResourceLoader;
import org.microemu.app.util.MIDletSystemProperties;
import org.microemu.app.util.MIDletThread;
import org.microemu.app.util.MIDletTimer;
import org.microemu.app.util.MIDletTimerTask;
import org.microemu.app.util.MidletURLReference;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.DeviceDisplayImpl;
import org.microemu.device.impl.DeviceImpl;
import org.microemu.device.impl.Rectangle;
import org.microemu.log.Logger;
import org.microemu.log.StdOutAppender;
import org.microemu.microedition.ImplFactory;
import org.microemu.microedition.ImplementationInitialization;
import org.microemu.microedition.io.ConnectorImpl;
import org.microemu.util.Base64Coder;
import org.microemu.util.JadMidletEntry;
import org.microemu.util.JadProperties;
import org.microemu.util.MemoryRecordStoreManager;

public class Common implements MicroEmulator, CommonInterface {
   protected EmulatorContext emulatorContext;
   public JadProperties jad = new JadProperties();
   private static Common a;
   private static Launcher b;
   private static StatusBarListener c = null;
   private JadProperties d = new JadProperties();
   private RecordStoreManager e;
   private ResponseInterfaceListener f = null;
   private ExtensionsClassLoader g;
   private Vector h = new Vector();
   private MIDletClassLoaderConfig i;
   private boolean j = false;
   private boolean k = false;
   private String l = null;
   private String m = null;
   private String n = null;
   private Object o = new Object();
   private boolean p = false;
   private boolean q = false;
   private String r = null;

   public Common(EmulatorContext var1) {
      a = this;
      this.emulatorContext = var1;
      ImplFactory.instance();
      MIDletSystemProperties.initContext();
      ImplFactory.registerGCF("org.microemu.default", new ConnectorImpl());
      MIDletBridge.setMicroEmulator(this);
   }

   public RecordStoreManager getRecordStoreManager() {
      return this.e;
   }

   public void setRecordStoreManager(RecordStoreManager var1) {
      this.e = var1;
   }

   public String getAppProperty(String var1) {
      if (var1.equals("microedition.platform")) {
         return "NST";
      } else if (var1.equals("microedition.profiles")) {
         return "MIDP-2.0";
      } else if (var1.equals("microedition.configuration")) {
         return "CLDC-1.0";
      } else if (var1.equals("microedition.locale")) {
         return Locale.getDefault().getLanguage();
      } else if (var1.equals("microedition.encoding")) {
         return System.getProperty("file.encoding");
      } else {
         String var2;
         if ((var2 = this.jad.getProperty(var1)) == null) {
            var2 = this.d.getProperty(var1);
         }

         return var2;
      }
   }

   public InputStream getResourceAsStream(String var1) {
      return this.emulatorContext.getResourceAsStream(var1);
   }

   public void notifyDestroyed(MIDletContext var1) {
      Logger.debug("notifyDestroyed");
      this.notifyImplementationMIDletDestroyed();
      this.startLauncher(var1);
   }

   public void destroyMIDletContext(MIDletContext var1) {
      if (var1 != null && MIDletBridge.getMIDletContext() == var1 && !var1.isLauncher()) {
         this.r = null;
         Logger.debug("destroyMIDletContext");
      }

      MIDletThread.contextDestroyed(var1);
      synchronized(this.o) {
         this.o.notifyAll();
      }
   }

   public Launcher getLauncher() {
      return b;
   }

   public static void dispose() {
      try {
         MIDletAccess var0;
         if ((var0 = MIDletBridge.getMIDletAccess()) != null) {
            var0.destroyApp(true);
         }
      } catch (MIDletStateChangeException var1) {
         Logger.error((Throwable)var1);
      }

      DeviceFactory.getDevice().getInputMethod().dispose();
   }

   public static boolean isMIDletUrlExtension(String var0) {
      if (var0 == null) {
         return false;
      } else {
         int var1;
         if ((var0.startsWith("http://") || var0.startsWith("https://")) && (var1 = var0.lastIndexOf(63)) != -1) {
            var0 = var0.substring(0, var1);
         }

         if ((var1 = var0.lastIndexOf(46)) == -1) {
            return false;
         } else {
            return var0.substring(var1 + 1, var0.length()).toLowerCase(Locale.ENGLISH).equals("jad") || var0.substring(var1 + 1, var0.length()).toLowerCase(Locale.ENGLISH).equals("jar");
         }
      }
   }

   public static void openMIDletUrlSafe(String var0) {
      try {
         a.openMIDletUrl(var0);
      } catch (IOException var2) {
         Message.error("Unable to open jad " + var0, (Throwable)var2);
      }
   }

   protected void openMIDletUrl(String var1) {
      this.m = var1;
      if (!this.k) {
         MIDletClassLoader var3 = this.b(true);
         String var2 = var1;
         Common var9 = this;

         try {
            setStatusBar("Loading...");
            var9.jad.clear();
            if (var2.toLowerCase().endsWith(".jad")) {
               Logger.debug("openJad", var2);
               var9.jad = b(var2);
               var9.loadJar(var2, var9.jad.getJarURL(), var3);
            } else {
               var9.jad.setCorrectedJarURL(var2);
               var9.loadJar((String)null, var2, var3);
            }

            Config.getUrlsMRU().push(new MidletURLReference(var9.jad.getSuiteName(), var2));
         } catch (MalformedURLException var4) {
            throw var4;
         } catch (ClassNotFoundException var5) {
            Logger.error((Throwable)var5);
            throw new IOException(var5.getMessage());
         } catch (FileNotFoundException var6) {
            Message.error("File Not found", var2, var6);
         } catch (NullPointerException var7) {
            Logger.error("Cannot open jad", var2, var7);
         } catch (IllegalArgumentException var8) {
            Logger.error("Cannot open jad", var2, var8);
            return;
         }
      } else {
         this.a(var1, false);
      }

   }

   private void a(String var1, boolean var2) {
      Common var3 = a;
      (new .I(this, "AutoTestsThread", var3, var1, var2)).start();
   }

   public String saveJar2TmpFile(String var1, boolean var2) {
      InputStream var3 = null;

      try {
         URL var4;
         URLConnection var5 = (var4 = new URL(this.jad.getJarURL())).openConnection();
         if (var4.getUserInfo() != null) {
            String var10 = new String(Base64Coder.encode(var4.getUserInfo().getBytes("UTF-8")));
            var5.setRequestProperty("Authorization", "Basic " + var10);
         }

         var3 = var5.getInputStream();
         File var11 = null;
         String var14;
         if ((var14 = MIDletSystemProperties.getSystemProperty("java.io.tmpdir")) != null && !(var11 = new File(var14, "microemulator-apps-" + MIDletSystemProperties.getSystemProperty("user.name"))).exists() && !var11.mkdirs()) {
            var11 = null;
         }

         File var12;
         (var12 = File.createTempFile("me2-app-", ".jar", var11)).deleteOnExit();
         IOUtils.copyToFile(var3, var12);
         String var13 = IOUtils.getCanonicalFileClassLoaderURL(var12);
         return var13;
      } catch (IOException var8) {
         if (var2) {
            Message.error("Unable to open jar " + var1, (Throwable)var8);
         }
      } finally {
         IOUtils.closeQuietly(var3);
      }

      return null;
   }

   private MIDletContext a(Class var1, MIDletAccess var2) {
      try {
         if (var2 != null) {
            var2.destroyApp(true);
         }
      } catch (Throwable var8) {
         Message.error("Unable to destroy MIDlet, " + Message.getCauseMessage(var8), var8);
      }

      MIDletContext var13;
      MIDletBridge.setThreadMIDletContext(var13 = new MIDletContext());
      MIDletBridge.getRecordStoreManager().init(MIDletBridge.getMicroEmulator());

      try {
         try {
            Object var3;
            if (!((var3 = var1.newInstance()) instanceof MIDlet)) {
               Message.error("Error starting MIDlet", "Class " + var1.getName() + " should extend MIDlet");
               return null;
            }

            var12 = (MIDlet)var3;
         } catch (Throwable var10) {
            Message.error("Error starting MIDlet", "Unable to create MIDlet, " + Message.getCauseMessage(var10), var10);
            MIDletBridge.destroyMIDletContext(var13);
            return null;
         }

         try {
            if (var13.getMIDlet() != var12) {
               throw new Error("MIDlet Context corrupted");
            } else {
               var13.getMIDletAccess().startApp();
               b.setCurrentMIDlet(var12);
               this.notifyImplementationMIDletStart();
               MIDletContext var14 = var13;
               return var14;
            }
         } catch (Throwable var9) {
            Message.error("Error starting MIDlet", "Unable to start MIDlet, " + Message.getCauseMessage(var9), var9);
            MIDletBridge.destroyMIDletContext(var13);
            return null;
         }
      } finally {
         MIDletBridge.setThreadMIDletContext((MIDletContext)null);
      }
   }

   public void startLauncher(MIDletContext var1) {
      if (var1 == null || !var1.isLauncher()) {
         if (var1 != null) {
            try {
               MIDletAccess var8;
               if ((var8 = var1.getMIDletAccess()) != null) {
                  var8.destroyApp(true);
               }
            } catch (Throwable var5) {
               Logger.error("destroyApp error", var5);
            }

            if (this.p) {
               System.exit(0);
            }
         }

         try {
            MIDletBridge.getMIDletAccess(b = new Launcher(this)).startApp();
            Launcher var10000 = b;
            var10000.setCurrentMIDlet(var10000);
            return;
         } catch (Throwable var6) {
            Message.error("Unable to start launcher MIDlet, " + Message.getCauseMessage(var6), var6);
            this.handleStartMidletException(var6);
         } finally {
            MIDletBridge.setThreadMIDletContext((MIDletContext)null);
         }

      }
   }

   public void setStatusBarListener(StatusBarListener var1) {
      c = var1;
   }

   public int checkPermission(String var1) {
      return MIDletSystemProperties.getPermission(var1);
   }

   public boolean platformRequest(String var1) {
      return this.emulatorContext.platformRequest(var1);
   }

   public void setResponseInterfaceListener(ResponseInterfaceListener var1) {
      this.f = var1;
   }

   protected void handleStartMidletException(Throwable var1) {
   }

   protected boolean describeJarProblem(URL var1, MIDletClassLoader var2) {
      InputStream var21 = null;
      JarInputStream var3 = null;
      boolean var13 = false;

      label138: {
         label137: {
            label136: {
               label135: {
                  label134: {
                     label133: {
                        label132: {
                           try {
                              var13 = true;
                              String var4 = "Unable to open jar " + var1;

                              URLConnection var5;
                              try {
                                 var5 = var1.openConnection();
                              } catch (IOException var14) {
                                 Message.error(var4, (Throwable)var14);
                                 var13 = false;
                                 break label138;
                              }

                              try {
                                 var21 = var5.getInputStream();
                              } catch (FileNotFoundException var15) {
                                 Message.error("The system cannot find the jar file " + var1, (Throwable)var15);
                                 var13 = false;
                                 break label137;
                              } catch (IOException var16) {
                                 Message.error(var4, (Throwable)var16);
                                 var13 = false;
                                 break label136;
                              }

                              try {
                                 var3 = new JarInputStream(var21);
                              } catch (IOException var17) {
                                 Message.error(var4, (Throwable)var17);
                                 var13 = false;
                                 break label135;
                              }

                              try {
                                 if (var3.getNextJarEntry() == null) {
                                    Message.error("Empty jar " + var1);
                                    var13 = false;
                                    break label134;
                                 }

                                 while(var3.getNextJarEntry() != null) {
                                 }

                                 var13 = false;
                              } catch (ZipException var18) {
                                 Message.error("Problem reading jar " + var1, (Throwable)var18);
                                 var13 = false;
                                 break label133;
                              } catch (IOException var19) {
                                 Message.error("Problem reading jar " + var1, (Throwable)var19);
                                 var13 = false;
                                 break label132;
                              }
                           } finally {
                              if (var13) {
                                 IOUtils.closeQuietly((InputStream)var3);
                                 IOUtils.closeQuietly(var21);
                              }
                           }

                           IOUtils.closeQuietly((InputStream)var3);
                           IOUtils.closeQuietly(var21);
                           return false;
                        }

                        IOUtils.closeQuietly((InputStream)var3);
                        IOUtils.closeQuietly(var21);
                        return true;
                     }

                     IOUtils.closeQuietly((InputStream)var3);
                     IOUtils.closeQuietly(var21);
                     return true;
                  }

                  IOUtils.closeQuietly((InputStream)var3);
                  IOUtils.closeQuietly(var21);
                  return true;
               }

               IOUtils.closeQuietly((InputStream)null);
               IOUtils.closeQuietly(var21);
               return true;
            }

            IOUtils.closeQuietly((InputStream)null);
            IOUtils.closeQuietly((InputStream)null);
            return true;
         }

         IOUtils.closeQuietly((InputStream)null);
         IOUtils.closeQuietly((InputStream)null);
         return true;
      }

      IOUtils.closeQuietly((InputStream)null);
      IOUtils.closeQuietly((InputStream)null);
      return true;
   }

   public void loadJar(String var1, String var2, MIDletClassLoader var3) {
      if (var2 == null) {
         throw new ClassNotFoundException("Cannot find MIDlet-Jar-URL property in jad");
      } else {
         Logger.debug("openJar", var2);
         dispose();
         MIDletBridge.clear();
         this.a(false);

         try {
            URL var4;
            try {
               var4 = new URL(var2);
            } catch (MalformedURLException var23) {
               if (var1 == null) {
                  Logger.error("Unable to find jar url", (Throwable)var23);
                  this.a(true);
                  return;
               }

               try {
                  var4 = new URL(var1.substring(0, var1.lastIndexOf(47) + 1) + var2);
                  this.jad.setCorrectedJarURL(var4.toExternalForm());
                  Logger.debug("openJar url", (Object)var4);
               } catch (MalformedURLException var22) {
                  Logger.error("Unable to find jar url", (Throwable)var22);
                  this.a(true);
                  return;
               }
            }

            if (var4.getUserInfo() != null) {
               String var5;
               if ((var5 = this.saveJar2TmpFile(var2, true)) == null) {
                  return;
               }

               try {
                  var4 = new URL(var5);
               } catch (MalformedURLException var19) {
                  Logger.error("Unable to open tmporary jar url", (Throwable)var19);
               }
            }

            var3.addURL(var4);
            Launcher.removeMIDletEntries();
            this.d.clear();
            InputStream var31 = null;

            try {
               if ((var31 = var3.getResourceAsStream("META-INF/MANIFEST.MF")) == null) {
                  if (!this.describeJarProblem(var4, var3)) {
                     Message.error("Unable to find MANIFEST in MIDlet jar");
                  }

                  return;
               }

               this.d.read(var31);

               for(Attributes.Name var29 : (var25 = this.d.getMainAttributes()).keySet()) {
                  String var6 = (String)var25.get(var29);
                  this.jad.getMainAttributes().put(var29, var6);
               }
            } catch (IOException var20) {
               Message.error("Unable to read MANIFEST", (Throwable)var20);
            } finally {
               IOUtils.closeQuietly(var31);
            }

            if (this.r != null) {
               Launcher.setSuiteName(this.r);
            } else {
               Launcher.setSuiteName(this.jad.getSuiteName());
            }

            Enumeration var26 = this.jad.getMidletEntries().elements();

            while(var26.hasMoreElements()) {
               JadMidletEntry var28 = (JadMidletEntry)var26.nextElement();
               Class var30 = var3.loadClass(var28.getClassName());
               Launcher.addMIDletEntry(new MIDletEntry(var28.getName(), var30));
            }

            this.startLauncher(MIDletBridge.getMIDletContext());
            setStatusBar("");
         } finally {
            this.a(true);
         }
      }
   }

   public Device getDevice() {
      return DeviceFactory.getDevice();
   }

   public void setDevice(Device var1) {
      MIDletSystemProperties.setDevice(var1);
      DeviceFactory.setDevice(var1);
   }

   public static void setStatusBar(String var0) {
      if (c != null) {
         c.statusBarChanged(var0);
      }

   }

   private void a(boolean var1) {
      if (this.f != null) {
         this.f.stateChanged(var1);
      }

   }

   public void registerImplementation(String var1, Map var2, boolean var3) {
      try {
         Class var4 = a().loadClass(var1);
         if (ImplementationInitialization.class.isAssignableFrom(var4)) {
            Object var14 = var4.newInstance();
            HashMap var15;
            (var15 = new HashMap()).put("emulatorID", Config.getEmulatorID());
            if (var2 != null) {
               var15.putAll(var2);
            } else if ((var2 = (Map)Config.a().get(var1)) != null) {
               var15.putAll(var2);
            }

            ((ImplementationInitialization)var14).registerImplementation(var15);
            Logger.debug("implementation registered", var1);
            this.h.add(var14);
         } else {
            Logger.debug("initialize implementation", var1);
            boolean var5 = true;

            try {
               if (Modifier.isPublic(var4.getConstructor(null).getModifiers())) {
                  var5 = false;
                  var4.newInstance();
               }
            } catch (NoSuchMethodException var7) {
            }

            if (var5) {
               try {
                  Method var6;
                  if (!Modifier.isStatic((var6 = var4.getMethod("instance", null)).getModifiers())) {
                     Logger.debug("No known way to initialize implementation class");
                     return;
                  }

                  var6.invoke(var4, null);
               } catch (NoSuchMethodException var8) {
                  Logger.debug("No known way to initialize implementation class");
                  return;
               } catch (InvocationTargetException var9) {
                  Logger.debug("Unable to initialize Implementation", var9.getCause());
               }
            }

            return;
         }
      } catch (ClassNotFoundException var10) {
         if (!var3) {
            Logger.warn("Implementation initialization " + var10);
            return;
         }

         Logger.error("Implementation initialization", (Throwable)var10);
      } catch (InstantiationException var11) {
         Logger.error("Implementation initialization", (Throwable)var11);
         return;
      } catch (IllegalAccessException var12) {
         Logger.error("Implementation initialization", (Throwable)var12);
      }

   }

   public void loadImplementationsFromConfig() {
      for(Map.Entry var2 : Config.a().entrySet()) {
         this.registerImplementation((String)var2.getKey(), (Map)var2.getValue(), false);
      }

   }

   public void notifyImplementationMIDletStart() {
      Iterator var1 = this.h.iterator();

      while(var1.hasNext()) {
         ((ImplementationInitialization)var1.next()).notifyMIDletStart();
      }

   }

   public void notifyImplementationMIDletDestroyed() {
      Iterator var1 = this.h.iterator();

      while(var1.hasNext()) {
         ((ImplementationInitialization)var1.next()).notifyMIDletDestroyed();
      }

   }

   public boolean initParams(List var1, DeviceEntry var2, Class var3) {
      boolean var4 = false;
      MIDletClassLoaderConfig var5 = new MIDletClassLoaderConfig();
      Class var6 = null;
      String var7 = null;
      int var8 = -1;
      int var9 = -1;
      Object var10 = null;
      Iterator var35 = var1.iterator();

      try {
         while(var35.hasNext()) {
            String var11 = (String)var35.next();
            var35.remove();
            if (!var11.equals("--help") && !var11.equals("-help")) {
               if (!var11.equals("--openjar") && !var11.equals("--loadjar")) {
                  if (var11.equals("--appid")) {
                     this.r = (String)var35.next();
                     var35.remove();
                  } else if (var11.equals("--tabid")) {
                     try {
                        Config.tabId = Integer.parseInt((String)var35.next());
                     } catch (NumberFormatException var33) {
                        Config.tabId = 0;
                     }

                     var35.remove();
                  } else if (var11.equals("--autosleep")) {
                     Config.setAutoSleepEnabled(Boolean.valueOf((String)var35.next()));
                     var35.remove();
                  } else if (var11.equals("--id")) {
                     Config.setEmulatorID((String)var35.next());
                     var35.remove();
                  } else if (!var11.equals("--appclasspath") && !var11.equals("-appclasspath") && !var11.equals("--appcp")) {
                     if (var11.equals("--appclass")) {
                        var5.addAppClass((String)var35.next());
                        var35.remove();
                     } else if (var11.startsWith("-Xautotest:")) {
                        this.k = true;
                        this.n = var11.substring(11);
                     } else if (var11.equals("-Xautotest")) {
                        this.k = true;
                     } else if (var11.equals("--propertiesjad")) {
                        File var39 = new File((String)var35.next());
                        var35.remove();
                        this.l = var39.exists() ? IOUtils.getCanonicalFileURL(var39) : var11;
                     } else if (var11.equals("--appclassloader")) {
                        var5.setDelegationType((String)var35.next());
                        var35.remove();
                     } else if (var11.equals("--usesystemclassloader")) {
                        this.j = true;
                        var5.setDelegationType("system");
                     } else if (!var11.equals("-d") && !var11.equals("--device")) {
                        if (var11.equals("--resizableDevice")) {
                           var8 = Integer.parseInt((String)var35.next());
                           var35.remove();
                           var9 = Integer.parseInt((String)var35.next());
                           var35.remove();
                           var7 = "org/microemu/device/resizable/device.xml";
                        } else if (var11.equals("--rms")) {
                           if (var35.hasNext()) {
                              String var38 = (String)var35.next();
                              var35.remove();
                              if (var38.equals("file")) {
                                 var10 = new FileRecordStoreManager();
                              } else if (var38.equals("memory")) {
                                 var10 = new MemoryRecordStoreManager();
                              }
                           }
                        } else if (!var11.equals("--classpath") && !var11.equals("-classpath") && !var11.equals("-cp")) {
                           if (var11.equals("--impl")) {
                              this.registerImplementation((String)var35.next(), (Map)null, true);
                              var35.remove();
                           } else if (var11.equals("--quit")) {
                              this.p = true;
                           } else if (var11.equals("--logCallLocation")) {
                              Logger.setLocationEnabled(Boolean.valueOf((String)var35.next()));
                           } else if (var11.equals("--traceClassLoading")) {
                              MIDletClassLoader.traceClassLoading = true;
                           } else if (var11.equals("--traceSystemClassLoading")) {
                              MIDletClassLoader.traceSystemClassLoading = true;
                           } else if (var11.equals("--enhanceCatchBlock")) {
                              MIDletClassLoader.enhanceCatchBlock = true;
                           } else if (var11.equals("--quiet")) {
                              StdOutAppender.enabled = false;
                           } else if (!var11.equals("--headless")) {
                              if (var11.startsWith("--")) {
                                 Logger.warn("Unknown argument " + var11);
                              } else {
                                 this.m = var11;
                              }
                           }
                        } else {
                           a().addClasspath((String)var35.next());
                           var35.remove();
                        }
                     } else if (var35.hasNext()) {
                        String var12 = (String)var35.next();
                        var35.remove();
                        if (!var12.toLowerCase().endsWith(".xml")) {
                           try {
                              var6 = Class.forName(var12);
                           } catch (ClassNotFoundException var32) {
                           }
                        }

                        if (var6 == null) {
                           var7 = var12;
                        }
                     }
                  } else {
                     var5.addAppClassPath((String)var35.next());
                     var35.remove();
                  }
               } else {
                  this.q = true;
                  this.m = (String)var35.next();
                  var35.remove();
               }
            } else {
               System.out.println(usage());
               System.exit(0);
            }
         }
      } catch (ConfigurationException var34) {
         Message.error("Error", var34.getMessage(), var34);
         return false;
      }

      this.i = var5;
      Object var37 = a();
      if (var7 != null) {
         try {
            this.setDevice(DeviceImpl.create(this.emulatorContext, (ClassLoader)var37, var7, var3));
            DeviceDisplayImpl var40 = (DeviceDisplayImpl)DeviceFactory.getDevice().getDeviceDisplay();
            if (var8 != -1 && var9 != -1) {
               var40.setDisplayRectangle(new Rectangle(0, 0, var8, var9));
            }
         } catch (IOException var31) {
            Logger.error((Throwable)var31);
         }
      }

      if (DeviceFactory.getDevice() == null) {
         try {
            if (var6 == null) {
               if (var2.getFileName() != null) {
                  URL[] var41;
                  (var41 = new URL[1])[0] = (new File(Config.getConfigPath(), var2.getFileName())).toURI().toURL();
                  var37 = createExtensionsClassLoader(var41);
               }

               this.setDevice(DeviceImpl.create(this.emulatorContext, (ClassLoader)var37, var2.getDescriptorLocation(), var3));
               var4 = true;
            } else {
               DeviceImpl var42;
               (var42 = (DeviceImpl)var6.newInstance()).init(this.emulatorContext);
               this.setDevice(var42);
            }
         } catch (InstantiationException var28) {
            Logger.error((Throwable)var28);
         } catch (IllegalAccessException var29) {
            Logger.error((Throwable)var29);
         } catch (IOException var30) {
            Logger.error((Throwable)var30);
         }
      }

      try {
         (b = new Launcher(this)).setCurrentMIDlet(b);
      } finally {
         MIDletBridge.setThreadMIDletContext((MIDletContext)null);
      }

      if (this.getRecordStoreManager() == null) {
         if (var10 == null) {
            String var43;
            if ((var43 = Config.getRecordStoreManagerClassName()) != null) {
               try {
                  Class var36 = Class.forName(var43);
                  this.setRecordStoreManager((RecordStoreManager)var36.newInstance());
               } catch (ClassNotFoundException var24) {
                  Logger.error((Throwable)var24);
               } catch (InstantiationException var25) {
                  Logger.error((Throwable)var25);
               } catch (IllegalAccessException var26) {
                  Logger.error((Throwable)var26);
               }
            }

            if (this.getRecordStoreManager() == null) {
               this.setRecordStoreManager(new FileRecordStoreManager());
            }
         } else {
            this.setRecordStoreManager((RecordStoreManager)var10);
         }
      }

      return var4;
   }

   private static ExtensionsClassLoader a() {
      if (a.g == null) {
         a.g = new ExtensionsClassLoader(new URL[0], a.getClass().getClassLoader());
      }

      return a.g;
   }

   private MIDletClassLoader b(boolean var1) {
      MIDletClassLoader var2 = new MIDletClassLoader(a());
      if (!Serializable.class.isAssignableFrom(Injected.class)) {
         Logger.error("classpath configuration error, Wrong Injected class detected. microemu-injected module should be after microemu-javase in eclipse");
      }

      if (this.i != null) {
         try {
            var2.configure(this.i, var1);
         } catch (MalformedURLException var3) {
            Message.error("Error", "Unable to find MIDlet classes, " + Message.getCauseMessage(var3), var3);
         }
      }

      var2.disableClassPreporcessing(Injected.class);
      var2.disableClassPreporcessing(MIDletThread.class);
      var2.disableClassPreporcessing(MIDletTimer.class);
      var2.disableClassPreporcessing(MIDletTimerTask.class);
      MIDletResourceLoader.classLoader = var2;
      return var2;
   }

   public static ClassLoader createExtensionsClassLoader(URL[] var0) {
      return new ExtensionsClassLoader(var0, a());
   }

   private static JadProperties b(String var0) {
      JadProperties var1 = new JadProperties();
      URL var3;
      if ((var3 = new URL(var0)).getUserInfo() == null) {
         var1.read(var3.openStream());
      } else {
         URLConnection var2 = var3.openConnection();
         String var4 = new String(Base64Coder.encode(var3.getUserInfo().getBytes("UTF-8")));
         var2.setRequestProperty("Authorization", "Basic " + var4);
         var1.read(var2.getInputStream());
      }

      return var1;
   }

   public void initMIDlet(boolean var1) {
      Class var2 = null;
      if (this.m != null && isMIDletUrlExtension(this.m)) {
         try {
            File var11;
            String var4 = (var11 = new File(this.m)).exists() ? IOUtils.getCanonicalFileURL(var11) : this.m;
            this.openMIDletUrl(var4);
         } catch (IOException var10) {
            this.q = false;
            Logger.error("Cannot load " + this.m + " URL", (Throwable)var10);
         }
      } else if (this.m != null) {
         this.j = this.i.isClassLoaderDisabled();
         if (!this.j) {
            MIDletClassLoader var3 = this.b(false);

            try {
               var3.addClassURL(this.m);
               var2 = var3.loadClass(this.m);
            } catch (MalformedURLException var7) {
               Message.error("Error", "Unable to find MIDlet class, " + Message.getCauseMessage(var7), var7);
               return;
            } catch (NoClassDefFoundError var8) {
               Message.error("Error", "Unable to find MIDlet class, " + Message.getCauseMessage(var8), var8);
               return;
            } catch (ClassNotFoundException var9) {
               Message.error("Error", "Unable to find MIDlet class, " + Message.getCauseMessage(var9), var9);
               return;
            }
         } else {
            try {
               var2 = a.getClass().getClassLoader().loadClass(this.m);
            } catch (ClassNotFoundException var6) {
               Message.error("Error", "Unable to find MIDlet class, " + Message.getCauseMessage(var6), var6);
               return;
            }
         }
      }

      if (this.k) {
         if (this.n != null) {
            this.a(this.n, true);
            return;
         }
      } else {
         if (var2 != null && this.l != null) {
            try {
               this.jad = b(this.l);
            } catch (IOException var5) {
               Logger.error("Cannot load " + this.l + " URL", (Throwable)var5);
            }
         }

         boolean var12 = false;
         if (var2 == null) {
            MIDletEntry var13 = b.getSelectedMidletEntry();
            if (var1 && var13 != null) {
               var12 = null != this.a(var13.getMIDletClass(), MIDletBridge.getMIDletAccess());
            }
         } else {
            var12 = null != this.a(var2, MIDletBridge.getMIDletAccess());
         }

         if (!var12) {
            this.startLauncher(MIDletBridge.getMIDletContext());
            if (this.m != null && this.q) {
               this.q = false;
               this.initMIDlet(true);
            }
         }
      }

   }

   public static String usage() {
      return "[(-d | --device) ({device descriptor} | {device class name}) ] \n[--rms (file | memory)] \n[--id EmulatorID ] \n[--impl {JSR implementation class name}]\n[(--classpath|-cp) <JSR CLASSPATH>]\n[(--appclasspath|--appcp) <MIDlet CLASSPATH>]\n[--appclass <library class name>]\n[--appclassloader strict|relaxed|delegating|system] \n[-Xautotest:<JAD file url>\n[--quit]\n[--logCallLocation true|false]\n[--traceClassLoading\n[--traceSystemClassLoading]\n[--enhanceCatchBlock]\n][--resizableDevice {width} {height}]\n[(--openjar|--loadjar) <JAR file url>]\n[--appid <String rms store>]\n[--tabid <Number of tab>]\n[--autosleep true|false]\n(({MIDlet class name} [--propertiesjad {jad file location}]) | {jad file location} | {jar file location})";
   }

   // $FF: synthetic method
   public static JadProperties a(String var0) {
      return b(var0);
   }

   // $FF: synthetic method
   public static MIDletClassLoader a(Common var0, boolean var1) {
      return var0.b(true);
   }

   // $FF: synthetic method
   public static MIDletContext a(Common var0, Class var1, MIDletAccess var2) {
      return var0.a(var1, var2);
   }

   // $FF: synthetic method
   public static Object a(Common var0) {
      return var0.o;
   }
}
