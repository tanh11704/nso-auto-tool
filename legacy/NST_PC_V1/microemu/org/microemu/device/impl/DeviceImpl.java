package org.microemu.device.impl;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.io.Reader;
import java.net.URL;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Locale;
import java.util.Map;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.microedition.lcdui.Image;
import org.microemu.EmulatorContext;
import org.microemu.app.util.IOUtils;
import org.microemu.device.Device;
import org.microemu.device.DeviceDisplay;
import org.microemu.device.FontManager;
import org.microemu.device.InputMethod;

public abstract class DeviceImpl implements Device {
   private String a;
   private static EmulatorContext b;
   private Image c;
   private Image d;
   private Image e;
   private Vector f = new Vector();
   private Vector g = new Vector();
   private boolean h;
   private boolean i;
   private boolean j;
   private Map k = new HashMap();
   private int l;
   public static final String DEFAULT_LOCATION = "org/microemu/device/default/device.xml";
   public static final String RESIZABLE_LOCATION = "org/microemu/device/resizable/device.xml";
   private String m;
   private static Map n;

   public static DeviceImpl create(EmulatorContext var0, ClassLoader var1, String var2, Class var3) {
      .G var4 = a(var1, var2);
      DeviceImpl var5 = null;
      Enumeration var6 = var4.b.elements();

      while(var6.hasMoreElements()) {
         .G var7;
         if ((var7 = (.G)var6.nextElement()).c.equals("class-name")) {
            try {
               var5 = (DeviceImpl)Class.forName(var7.d, true, var1).newInstance();
               break;
            } catch (ClassNotFoundException var11) {
               throw new IOException(var11.getMessage());
            } catch (InstantiationException var12) {
               throw new IOException(var12.getMessage());
            } catch (IllegalAccessException var13) {
               throw new IOException(var13.getMessage());
            }
         }
      }

      if (var5 == null) {
         try {
            var5 = (DeviceImpl)var3.newInstance();
         } catch (InstantiationException var9) {
            throw new IOException(var9.getMessage());
         } catch (IllegalAccessException var10) {
            throw new IOException(var10.getMessage());
         }
      }

      b = var0;
      var5.m = var2;
      var5.loadConfig(var1, b(var2), var4);
      return var5;
   }

   public void init() {
   }

   public void init(EmulatorContext var1) {
      this.init(var1, "org/microemu/device/default/device.xml");
   }

   public void init(EmulatorContext var1, String var2) {
      b = var1;
      if (var2.startsWith("/")) {
         this.m = var2.substring(1);
      } else {
         this.m = var2;
      }

      try {
         String var4 = var2.substring(0, var2.lastIndexOf("/"));
         .G var5 = a(this.getClass().getClassLoader(), var2);
         this.loadConfig(this.getClass().getClassLoader(), var4, var5);
      } catch (IOException var3) {
         System.out.println("Cannot load config: " + var3);
      }
   }

   public String getDescriptorLocation() {
      return this.m;
   }

   public void destroy() {
   }

   public String getName() {
      return this.a;
   }

   public static EmulatorContext getEmulatorContext() {
      return b;
   }

   public InputMethod getInputMethod() {
      return b.getDeviceInputMethod();
   }

   public FontManager getFontManager() {
      return b.getDeviceFontManager();
   }

   public DeviceDisplay getDeviceDisplay() {
      return b.getDeviceDisplay();
   }

   public Image getNormalImage() {
      return this.c;
   }

   public Image getOverImage() {
      return this.d;
   }

   public Image getPressedImage() {
      return this.e;
   }

   public Vector getSoftButtons() {
      return this.g;
   }

   public Vector getButtons() {
      return this.f;
   }

   protected void loadConfig(ClassLoader var1, String var2, .G var3) {
      String var15 = "name";
      String var4;
      if ((var4 = var3.d(var15, (String)null)) != null) {
         this.a = var4;
      } else {
         this.a = var2;
      }

      var15 = "xmlns";
      String var6;
      if ((var6 = var3.d(var15, (String)null)) != null && var6.endsWith("/2.0.2/")) {
         this.l = 20002;
      } else {
         this.l = 20000;
      }

      this.h = false;
      this.i = false;
      this.j = false;
      ((FontManagerImpl)this.getFontManager()).setAntialiasing(false);
      .G var7 = var3.b("display");
      var6 = var2;
      ClassLoader var5 = var1;
      DeviceImpl var18 = this;
      DeviceDisplayImpl var8 = (DeviceDisplayImpl)this.getDeviceDisplay();
      if (var7.d("resizable", "false").equalsIgnoreCase("true")) {
         var8.setResizable(true);
      } else {
         var8.setResizable(false);
      }

      Enumeration var9 = var7.b.elements();

      while(var9.hasMoreElements()) {
         .G var10;
         if ((var10 = (.G)var9.nextElement()).c.equals("numcolors")) {
            var8.setNumColors(Integer.parseInt(var10.d));
         } else if (var10.c.equals("iscolor")) {
            var8.setIsColor(a(var10.d));
         } else if (var10.c.equals("numalphalevels")) {
            var8.setNumAlphaLevels(Integer.parseInt(var10.d));
         } else if (var10.c.equals("background")) {
            var8.setBackgroundColor(new Color(Integer.parseInt(var10.d, 16)));
         } else if (var10.c.equals("foreground")) {
            var8.setForegroundColor(new Color(Integer.parseInt(var10.d, 16)));
         } else if (var10.c.equals("rectangle")) {
            Rectangle var11 = b(var10);
            if (var8.isResizable()) {
               var11.x = 0;
               var11.y = 0;
            }

            var8.setDisplayRectangle(var11);
         } else if (var10.c.equals("paintable")) {
            var8.setDisplayPaintable(b(var10));
         }
      }

      var9 = var7.b.elements();

      while(var9.hasMoreElements()) {
         .G var28;
         if ((var28 = (.G)var9.nextElement()).c.equals("img")) {
            var15 = "name";
            if (!var28.d(var15, (String)null).equals("up")) {
               var15 = "name";
               if (!var28.d(var15, (String)null).equals("down")) {
                  var15 = "name";
                  if (var28.d(var15, (String)null).equals("mode")) {
                     var15 = "type";
                     if (var28.d(var15, (String)null).equals("123")) {
                        var15 = "src";
                        var8.setMode123Image(new PositionedImage(var18.b(var5, var6, var28.d(var15, (String)null)), b(var28.b("paintable"))));
                     } else {
                        var15 = "type";
                        if (var28.d(var15, (String)null).equals("abc")) {
                           var15 = "src";
                           var8.setModeAbcLowerImage(new PositionedImage(var18.b(var5, var6, var28.d(var15, (String)null)), b(var28.b("paintable"))));
                        } else {
                           var15 = "type";
                           if (var28.d(var15, (String)null).equals("ABC")) {
                              var15 = "src";
                              var8.setModeAbcUpperImage(new PositionedImage(var18.b(var5, var6, var28.d(var15, (String)null)), b(var28.b("paintable"))));
                           }
                        }
                     }
                  }
                  continue;
               }
            }

            int var10001 = var18.l;
            var15 = "name";
            String var10002 = var28.d(var15, (String)null);
            Rectangle var10003 = b(var28.b("paintable"));
            var15 = "src";
            Image var10004 = var18.b(var5, var6, var28.d(var15, (String)null));
            var15 = "src";
            SoftButton var31 = var8.createSoftButton(var10001, var10002, var10003, var10004, var18.b(var5, var6, var28.d(var15, (String)null)));
            var18.getSoftButtons().addElement(var31);
         } else if (!var28.c.equals("icon")) {
            if (var28.c.equals("status")) {
               var15 = "name";
               if (var28.d(var15, (String)null).equals("input")) {
                  Rectangle var30 = b(var28.b("paintable"));
                  Enumeration var25 = var28.b.elements();

                  while(var25.hasMoreElements()) {
                     .G var33;
                     if ((var33 = (.G)var25.nextElement()).c.equals("img")) {
                        var15 = "name";
                        if (var33.d(var15, (String)null).equals("123")) {
                           var15 = "src";
                           var8.setMode123Image(new PositionedImage(var18.b(var5, var6, var33.d(var15, (String)null)), var30));
                        } else {
                           var15 = "name";
                           if (var33.d(var15, (String)null).equals("abc")) {
                              var15 = "src";
                              var8.setModeAbcLowerImage(new PositionedImage(var18.b(var5, var6, var33.d(var15, (String)null)), var30));
                           } else {
                              var15 = "name";
                              if (var33.d(var15, (String)null).equals("ABC")) {
                                 var15 = "src";
                                 var8.setModeAbcUpperImage(new PositionedImage(var18.b(var5, var6, var33.d(var15, (String)null)), var30));
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            Image var29 = null;
            Image var24 = null;
            Enumeration var12 = var28.b.elements();

            while(var12.hasMoreElements()) {
               .G var13;
               if ((var13 = (.G)var12.nextElement()).c.equals("img")) {
                  var15 = "name";
                  if (var13.d(var15, (String)null).equals("normal")) {
                     var15 = "src";
                     var29 = var18.b(var5, var6, var13.d(var15, (String)null));
                  } else {
                     var15 = "name";
                     if (var13.d(var15, (String)null).equals("pressed")) {
                        var15 = "src";
                        var24 = var18.b(var5, var6, var13.d(var15, (String)null));
                     }
                  }
               }
            }

            var15 = "name";
            SoftButton var32 = var8.createSoftButton(var18.l, var28.d(var15, (String)null), b(var28.b("paintable")), var29, var24);
            var18.getSoftButtons().addElement(var32);
         }
      }

      Enumeration var17 = var3.b.elements();

      while(var17.hasMoreElements()) {
         .G var19;
         if ((var19 = (.G)var17.nextElement()).c.equals("system-properties")) {
            .G var21 = var19;
            DeviceImpl var20 = this;
            Enumeration var23 = var21.b.elements();

            while(var23.hasMoreElements()) {
               if ((var7 = (.G)var23.nextElement()).c.equals("system-property")) {
                  Map var68 = var20.k;
                  var15 = "name";
                  String var70 = var7.d(var15, (String)null);
                  var15 = "value";
                  var68.put(var70, var7.d(var15, (String)null));
               }
            }
         } else if (var19.c.equals("img") && !((DeviceDisplayImpl)this.getDeviceDisplay()).isResizable()) {
            try {
               var15 = "name";
               if (var19.d(var15, (String)null).equals("normal")) {
                  var15 = "src";
                  this.c = this.b(var1, var2, var19.d(var15, (String)null));
               } else {
                  var15 = "name";
                  if (var19.d(var15, (String)null).equals("over")) {
                     var15 = "src";
                     this.d = this.b(var1, var2, var19.d(var15, (String)null));
                  } else {
                     var15 = "name";
                     if (var19.d(var15, (String)null).equals("pressed")) {
                        var15 = "src";
                        this.e = this.b(var1, var2, var19.d(var15, (String)null));
                     }
                  }
               }
            } catch (IOException var16) {
               PrintStream var10000 = System.out;
               StringBuffer var69 = new StringBuffer("Cannot load ");
               var15 = "src";
               var10000.println(var69.append(var19.d(var15, (String)null)).toString());
               return;
            }
         } else if (var19.c.equals("fonts")) {
            this.a(var1, var2, var19);
         } else if (var19.c.equals("input") || var19.c.equals("keyboard")) {
            this.a(var19);
         }
      }

   }

   private void a(ClassLoader var1, String var2, .G var3) {
      FontManagerImpl var4 = (FontManagerImpl)this.getFontManager();
      String var14 = "hint";
      String var5 = var3.d(var14, (String)null);
      boolean var6 = false;
      if (var5 != null && var5.equals("antialiasing")) {
         var6 = true;
      }

      var4.setAntialiasing(var6);
      Enumeration var15 = var3.b.elements();

      while(var15.hasMoreElements()) {
         .G var16;
         if ((var16 = (.G)var15.nextElement()).c.equals("font")) {
            var14 = "face";
            String var7 = var16.d(var14, (String)null).toLowerCase();
            var14 = "style";
            String var8 = var16.d(var14, (String)null).toLowerCase();
            var14 = "size";
            String var9 = var16.d(var14, (String)null).toLowerCase();
            if (var7.startsWith("face_")) {
               var7 = var7.substring(5);
            }

            if (var8.startsWith("style_")) {
               var8 = var8.substring(6);
            }

            if (var9.startsWith("size_")) {
               var9 = var9.substring(5);
            }

            Enumeration var17 = var16.b.elements();

            while(var17.hasMoreElements()) {
               .G var10;
               if ((var10 = (.G)var17.nextElement()).c.equals("system")) {
                  var14 = "name";
                  String var11 = var10.d(var14, (String)null);
                  var14 = "style";
                  String var12 = var10.d(var14, (String)null);
                  var14 = "size";
                  int var18 = Integer.parseInt(var10.d(var14, (String)null));
                  var4.setFont(var7, var8, var9, var4.createSystemFont(var11, var12, var18, var6));
               } else if (var10.c.equals("ttf")) {
                  var14 = "src";
                  String var20 = var10.d(var14, (String)null);
                  var14 = "style";
                  String var21 = var10.d(var14, (String)null);
                  var14 = "size";
                  int var19 = Integer.parseInt(var10.d(var14, (String)null));
                  var4.setFont(var7, var8, var9, var4.createTrueTypeFont(a(var1, var2, var20), var21, var19, var6));
               }
            }
         }
      }

   }

   private void a(.G var1) {
      DeviceDisplayImpl var2;
      boolean var3 = (var2 = (DeviceDisplayImpl)this.getDeviceDisplay()).isResizable();
      Enumeration var13 = var1.b.elements();

      while(var13.hasMoreElements()) {
         .G var4;
         if ((var4 = (.G)var13.nextElement()).c.equals("haspointerevents")) {
            this.h = a(var4.d);
         } else if (var4.c.equals("haspointermotionevents")) {
            this.i = a(var4.d);
         } else if (var4.c.equals("hasrepeatevents")) {
            this.j = a(var4.d);
         } else if (var4.c.equals("button")) {
            Object var14 = null;
            Hashtable var15 = new Hashtable();
            Enumeration var16 = var4.b.elements();

            while(var16.hasMoreElements()) {
               .G var20;
               if ((var20 = (.G)var16.nextElement()).c.equals("chars")) {
                  String var24 = var20.d("input", "common");
                  Vector var29 = new Vector();
                  Enumeration var21 = var20.b.elements();

                  while(var21.hasMoreElements()) {
                     .G var36;
                     if ((var36 = (.G)var21.nextElement()).c.equals("char")) {
                        var29.addElement(var36.d);
                     }
                  }

                  char[] var22 = new char[var29.size()];

                  for(int var37 = 0; var37 < var29.size(); ++var37) {
                     String var41;
                     if ((var41 = (String)var29.elementAt(var37)).length() > 0) {
                        var22[var37] = var41.charAt(0);
                     } else {
                        var22[var37] = ' ';
                     }
                  }

                  var15.put(var24, var22);
               } else if (var20.c.equals("rectangle") && !var3) {
                  var14 = b(var20);
               } else if (var20.c.equals("polygon") && !var3) {
                  var14 = c(var20);
               }
            }

            int var17 = var4.b("keyCode", Integer.MIN_VALUE);
            Vector var42 = this.getButtons();
            int var44 = this.l;
            String var38 = "name";
            String var10003 = var4.d(var38, (String)null);
            var38 = "key";
            String var10006 = var4.d(var38, (String)null);
            var38 = "keyboardChars";
            var42.addElement(var2.createButton(var44, var10003, (Shape)var14, var17, var10006, var4.d(var38, (String)null), var15, var4.a("modeChange", false)));
         } else if (var4.c.equals("softbutton")) {
            Vector var5 = new Vector();
            Object var6 = null;
            Rectangle var7 = null;
            javax.microedition.lcdui.Font var8 = null;
            Enumeration var9 = var4.b.elements();

            while(var9.hasMoreElements()) {
               .G var10;
               if ((var10 = (.G)var9.nextElement()).c.equals("rectangle") && !var3) {
                  var6 = b(var10);
               } else if (var10.c.equals("polygon") && !var3) {
                  var6 = c(var10);
               } else if (var10.c.equals("paintable")) {
                  var7 = b(var10);
               } else if (var10.c.equals("command")) {
                  var5.addElement(var10.d);
               } else if (var10.c.equals("font")) {
                  String var11 = "face";
                  String var10000 = var10.d(var11, (String)null);
                  var11 = "style";
                  String var10001 = var10.d(var11, (String)null);
                  var11 = "size";
                  var11 = var10.d(var11, (String)null);
                  String var25 = var10001;
                  String var18 = var10000;
                  byte var12 = 0;
                  if (var18.equalsIgnoreCase("system")) {
                     var12 = 0;
                  } else if (var18.equalsIgnoreCase("monospace")) {
                     var12 = 32;
                  } else if (var18.equalsIgnoreCase("proportional")) {
                     var12 = 64;
                  }

                  int var19 = 0;
                  if ((var25 = var25.toLowerCase()).indexOf("plain") != -1) {
                     var19 = 0;
                  }

                  if (var25.indexOf("bold") != -1) {
                     var19 = 1;
                  }

                  if (var25.indexOf("italic") != -1) {
                     var19 |= 2;
                  }

                  if (var25.indexOf("underlined") != -1) {
                     var19 |= 4;
                  }

                  byte var27 = 0;
                  if (var11.equalsIgnoreCase("small")) {
                     var27 = 8;
                  } else if (var11.equalsIgnoreCase("medium")) {
                     var27 = 0;
                  } else if (var11.equalsIgnoreCase("large")) {
                     var27 = 16;
                  }

                  var8 = javax.microedition.lcdui.Font.getFont(var12, var19, var27);
               }
            }

            int var23 = var4.b("keyCode", Integer.MIN_VALUE);
            int var43 = this.l;
            String var33 = "name";
            String var10002 = var4.d(var33, (String)null);
            var33 = "key";
            String var10005 = var4.d(var33, (String)null);
            var33 = "alignment";
            SoftButton var28 = var2.createSoftButton(var43, var10002, (Shape)var6, var23, var10005, var7, var4.d(var33, (String)null), var5, var8);
            this.getButtons().addElement(var28);
            this.getSoftButtons().addElement(var28);
         }
      }

   }

   private static Rectangle b(.G var0) {
      Rectangle var1 = new Rectangle();
      Enumeration var4 = var0.b.elements();

      while(var4.hasMoreElements()) {
         .G var2;
         if ((var2 = (.G)var4.nextElement()).c.equals("x")) {
            var1.x = Integer.parseInt(var2.d);
         } else if (var2.c.equals("y")) {
            var1.y = Integer.parseInt(var2.d);
         } else if (var2.c.equals("width")) {
            var1.width = Integer.parseInt(var2.d);
         } else if (var2.c.equals("height")) {
            var1.height = Integer.parseInt(var2.d);
         }
      }

      return var1;
   }

   private static Polygon c(.G var0) {
      Polygon var1 = new Polygon();
      Enumeration var5 = var0.b.elements();

      while(var5.hasMoreElements()) {
         .G var2;
         if ((var2 = (.G)var5.nextElement()).c.equals("point")) {
            String var4 = "x";
            int var10001 = Integer.parseInt(var2.d(var4, (String)null));
            var4 = "y";
            var1.addPoint(var10001, Integer.parseInt(var2.d(var4, (String)null)));
         }
      }

      return var1;
   }

   private static boolean a(String var0) {
      return var0.toLowerCase().equals((new String("true")).toLowerCase());
   }

   public boolean hasPointerEvents() {
      return this.h;
   }

   public boolean hasPointerMotionEvents() {
      return this.i;
   }

   public boolean hasRepeatEvents() {
      return this.j;
   }

   public boolean vibrate(int var1) {
      return false;
   }

   public Map getSystemProperties() {
      return this.k;
   }

   private static .G a(ClassLoader var0, String var1) {
      InputStream var2;
      if ((var2 = var0.getResourceAsStream(var1)) == null) {
         throw new IOException("Cannot find descriptor at: " + var1);
      } else {
         .G var3;
         try {
            var3 = a(var2);
         } finally {
            IOUtils.closeQuietly(var2);
         }

         String var4 = "extends";
         String var7;
         return (var7 = var3.d(var4, (String)null)) != null ? a(a(var0, a(b(var1), var7)), var3, "/") : var3;
      }
   }

   private static .G a(.G var0, .G var1, String var2) {
      if (n == null) {
         (n = new Hashtable()).put("//FONTS/FONT", new String[]{"face", "style", "size"});
      }

      if (var0 == null) {
         return var1;
      } else {
         String var7 = var1.d;
         var0.d = var7;
         Enumeration var3 = var1.a.keys();

         while(var3.hasMoreElements()) {
            String var4 = (String)var3.nextElement();
            String var5;
            var0.a(var5 = var4, var1.b(var5, (Object)null));
         }

         var3 = var1.b.elements();

         while(var3.hasMoreElements()) {
            .G var9 = (.G)var3.nextElement();
            String var10 = (var2 + "/" + var9.c).toUpperCase(Locale.ENGLISH);
            var7 = "name";
            .G var6;
            if (var9.d(var7, (String)null) != null ? true : var1.d(var9.c) > 1 || var0.d(var9.c) > 1) {
               if ((var7 = (String[])n.get(var10)) != null) {
                  var6 = var0.a(var9.c, var9.a((String[])var7));
               } else {
                  var7 = "name";
                  var6 = var0.b(var9.c, var9.d(var7, (String)null));
               }
            } else {
               var6 = var0.b(var9.c);
            }

            if (var9.a("override", false)) {
               var9.e("override");
               if (var6 != null) {
                  var0.b(var6);
                  var6 = null;
               }
            }

            if (var6 == null) {
               var0.a(var9);
            } else {
               a(var6, var9, var10);
            }
         }

         return var0;
      }
   }

   private static .G a(InputStream var0) {
      .G var1 = new .G();

      try {
         InputStream var2 = var0;
         .G var10 = var1;
         BufferedInputStream var11;
         (var11 = new BufferedInputStream(var2)).mark(100);
         StringBuffer var3 = new StringBuffer();

         int var4;
         while((var4 = var11.read()) != -1 && var3.length() < 100) {
            var3.append((char)var4);
            if (var4 == 62) {
               break;
            }
         }

         var11.reset();
         String var14 = null;
         Matcher var12;
         if ((var12 = Pattern.compile("(encoding=\")([\\p{Alnum}-]+)\"").matcher(var3.toString())).find()) {
            var14 = var12.group(2);
         }

         BufferedReader var13;
         if (var14 == null) {
            var13 = new BufferedReader(new InputStreamReader(var11));
         } else {
            var13 = new BufferedReader(new InputStreamReader(var11, var14));
         }

         try {
            var10.a((Reader)var13, 1);
         } finally {
            var13.close();
            var11.close();
         }

         return var1;
      } catch (.H var9) {
         throw new IOException(var9.toString());
      }
   }

   private static String b(String var0) {
      return var0.substring(0, var0.lastIndexOf("/"));
   }

   private static String a(String var0, String var1) {
      if (var1.startsWith("/")) {
         var0 = var1;
      } else {
         var0 = var0 + "/" + var1;
      }

      if (var0.startsWith("/")) {
         var0 = var0.substring(1);
      }

      return var0;
   }

   private static URL a(ClassLoader var0, String var1, String var2) {
      var1 = a(var1, var2);
      URL var3;
      if ((var3 = var0.getResource(var1)) == null) {
         throw new IOException("Cannot find resource: " + var1);
      } else {
         return var3;
      }
   }

   private Image b(ClassLoader var1, String var2, String var3) {
      URL var4 = a(var1, var2, var3);
      return ((DeviceDisplayImpl)this.getDeviceDisplay()).createSystemImage(var4);
   }
}
