import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.util.Enumeration;
import java.util.Hashtable;
import javax.microedition.lcdui.Image;
import nso.GameMidlet;

public final class aI {
   public short g;
   // $FF: synthetic field
   private static int[] $np_lswDn3;
   // $FF: synthetic field
   private static String $s_ms5IeI;
   public short a;
   // $FF: synthetic field
   private static String $s_QjXp39;
   public static Hashtable c;
   public short h;
   // $FF: synthetic field
   private static String $s_Lk4quf;
   // $FF: synthetic field
   private static String $s_VyyB6c;
   // $FF: synthetic field
   private static String $s_ajPe85;
   public short b;
   public static int[][] a;
   private static Image[] e;
   // $FF: synthetic field
   private static int $op_yTLtTI;
   // $FF: synthetic field
   private static String $s_9eGLwD;
   // $FF: synthetic field
   private static String $s_dibgqf;

   public aI(int var1, int var2, int var3, int var4, int var5) {
      this.g = (short)var2;
      this.b = (short)var3;
      this.a = (short)var4;
      this.h = (short)var5;
   }

   public aI() {
      bU();
   }

   static {
      $init_xMK96S();
      $npi_d0xdaa();
      c = new Hashtable();
   }

   // $FF: synthetic method
   private static String $d_rydmzlIn(byte[] var0) {
      if ($op_yTLtTI != $op_yTLtTI) {
         int var10000 = $op_yTLtTI;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{49, -46, 87, -93, 9, 78, 61, -112, -27, 11, 89, -19, 26, 51, 68, -31};

      for(int var3 = 0; var3 < var1; ++var3) {
         int var4 = var0[var3] & 255;
         var4 ^= var3 * 13 & 255;
         var4 ^= var7[var3 * 7 + 3 & 15] & 255;
         var4 = var4 - (var7[var3 & 15] & 255) & 255;
         var2[var3] = (byte)var4;
      }

      int var5 = 0;

      for(int var9 = 0; var9 < var1; ++var9) {
         var5 = var5 * 31 + (var2[var9] & 255) & '\uffff';
      }

      int var6 = (var0[var1] & 255) << 8 | var0[var1 + 1] & 255;
      if (var5 != var6) {
         return "";
      } else {
         try {
            return new String(var2, 0, var1, "UTF-8");
         } catch (Exception var8) {
            return "";
         }
      }
   }

   public static int h(int var0) {
      if ($op_yTLtTI != $op_yTLtTI) {
         int var10000 = $op_yTLtTI;
      }

      return a[var0][$np_lswDn3[5]];
   }

   public static void a(aK var0, int var1, int var2, int var3, int var4, int var5) {
      if ($op_yTLtTI != $op_yTLtTI) {
         int var10000 = $op_yTLtTI;
      }

      if (var1 < a.length && a[var1][$np_lswDn3[2]] < e[a[var1][$np_lswDn3[1]]].getWidth() && a[var1][$np_lswDn3[4]] < e[a[var1][$np_lswDn3[1]]].getWidth() && a[var1][$np_lswDn3[3]] < e[a[var1][$np_lswDn3[1]]].getHeight() && a[var1][$np_lswDn3[5]] < e[a[var1][$np_lswDn3[1]]].getHeight()) {
         var0.a(e[a[var1][$np_lswDn3[1]]], a[var1][$np_lswDn3[2]], a[var1][$np_lswDn3[3]], a[var1][$np_lswDn3[4]], a[var1][$np_lswDn3[5]], var4, var2, var3, var5);
      } else {
         aD var6;
         if ((var6 = (aD)c.get(String.valueOf(var1))) == null) {
            var6 = new aD();
            c.put(String.valueOf(var1), var6);
            var6.j = bG.a(bF.a(String.valueOf(var1)));
            if (var6.j == null) {
               var6.f = System.currentTimeMillis();
               bJ.a().af(var1);
            }
         } else if (var6.j == null && System.currentTimeMillis() - var6.f > 60000L) {
            var6.f = System.currentTimeMillis();
            bJ.a().af(var1);
         }

         if (var6 != null) {
            if (var6.j != null) {
               var0.a(var6.j, $np_lswDn3[1], $np_lswDn3[1], var6.j.getWidth(), var6.j.getHeight(), var4, var2, var3, var5);
            }

            var6.ar = System.currentTimeMillis();
         }
      }
   }

   // $FF: synthetic method
   private static void $init_xMK96S() {
      if ($op_yTLtTI != $op_yTLtTI) {
         int var10000 = $op_yTLtTI;
      }

      $s_VyyB6c = $d_rydmzlIn(new byte[]{-61, 111, 12, -56, -19, -20, -37, -91, -112, 27, 64, -27, -115, 17, 6});
      $s_QjXp39 = $d_rydmzlIn(new byte[]{-61, 111, 12, -56, -19, -20, -37, -91, -109, 27, 64, -27, -115, 40, -121});
      $s_ms5IeI = $d_rydmzlIn(new byte[]{-61, 111, 12, -56, -19, -20, -37, -91, -110, 27, 64, -27, -115, 64, 8});
      $s_ajPe85 = $d_rydmzlIn(new byte[]{-61, 111, 12, -56, -19, -20, -37, -91, -99, 27, 64, -27, -115, 87, -119});
      $s_Lk4quf = $d_rydmzlIn(new byte[]{-61, 111, 12, -56, -19, -20, -37, -91, -100, 27, 64, -27, -115, 111, 10});
      $s_9eGLwD = $d_rydmzlIn(new byte[]{60, 104, 126, -50, -93, -45, -39, -89, -35, 24});
      $s_dibgqf = $d_rydmzlIn(new byte[]{-110, -122, -97, 106, -36, 50, 64, -62, 96, 41, -48, 80, 22, -34, -68, 58, 66, 86, 111, -76, -20, 98, 16, -74, 114, -127, 0, -125, -26, 14, -116, 104, 87, -17, -82});
   }

   private static void bU() {
      if ($op_yTLtTI != $op_yTLtTI) {
         int var10000 = $op_yTLtTI;
      }

      try {
         DataInputStream var0;
         short var1;
         a = new int[var1 = (var0 = new DataInputStream(new ByteArrayInputStream(bF.a($s_9eGLwD)))).readShort()][$np_lswDn3[0]];

         for(int var2 = $np_lswDn3[1]; var2 < var1; ++var2) {
            a[var2][$np_lswDn3[1]] = var0.readUnsignedByte();
            a[var2][$np_lswDn3[2]] = var0.readShort();
            a[var2][$np_lswDn3[3]] = var0.readShort();
            a[var2][$np_lswDn3[4]] = var0.readShort();
            a[var2][$np_lswDn3[5]] = var0.readShort();
         }

      } catch (Exception var3) {
         var3.printStackTrace();
      }
   }

   public static boolean l(int var0) {
      if ($op_yTLtTI != $op_yTLtTI) {
         int var10000 = $op_yTLtTI;
      }

      if (var0 >= a.length || a[var0][$np_lswDn3[2]] >= e[a[var0][$np_lswDn3[1]]].getWidth() || a[var0][$np_lswDn3[4]] >= e[a[var0][$np_lswDn3[1]]].getWidth() || a[var0][$np_lswDn3[3]] >= e[a[var0][$np_lswDn3[1]]].getHeight() || a[var0][$np_lswDn3[5]] >= e[a[var0][$np_lswDn3[1]]].getHeight()) {
         aD var1;
         if ((var1 = (aD)c.get(String.valueOf(var0))) == null) {
            var1 = new aD();
            c.put(String.valueOf(var0), var1);
            var1.j = bG.a(bF.a(String.valueOf(var0)));
            if (var1.j == null) {
               var1.f = System.currentTimeMillis();
               bJ.a().af(var0);
            }

            return (boolean)$np_lswDn3[1];
         }

         if (var1.j != null) {
            return (boolean)$np_lswDn3[2];
         }

         if (var1.j == null && System.currentTimeMillis() - var1.f > 60000L) {
            var1.f = System.currentTimeMillis();
            bJ.a().af(var0);
            return (boolean)$np_lswDn3[1];
         }
      }

      return (boolean)$np_lswDn3[2];
   }

   public static void a(aK var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      if ($op_yTLtTI != $op_yTLtTI) {
         int var10000 = $op_yTLtTI;
      }

      if (var1 < a.length && a[var1][$np_lswDn3[2]] < e[a[var1][$np_lswDn3[1]]].getWidth() && a[var1][$np_lswDn3[4]] < e[a[var1][$np_lswDn3[1]]].getWidth() && a[var1][$np_lswDn3[3]] < e[a[var1][$np_lswDn3[1]]].getHeight() && a[var1][$np_lswDn3[5]] < e[a[var1][$np_lswDn3[1]]].getHeight()) {
         var0.a(e[a[var1][$np_lswDn3[1]]], a[var1][$np_lswDn3[2]], a[var1][$np_lswDn3[3]], a[var1][$np_lswDn3[4]], a[var1][$np_lswDn3[5]], $np_lswDn3[1], var2, var3, $np_lswDn3[4]);
      } else {
         aD var7;
         if ((var7 = (aD)c.get(String.valueOf(var1))) == null) {
            var7 = new aD();
            c.put(String.valueOf(var1), var7);
            var7.j = bG.a(bF.a(String.valueOf(var1)));
            if (var7.j == null) {
               var7.f = System.currentTimeMillis();
               bJ.a().af(var1);
            }
         } else if (var7.j == null && System.currentTimeMillis() - var7.f > 60000L) {
            var7.f = System.currentTimeMillis();
            bJ.a().af(var1);
         }

         if (var7 != null) {
            if (var7.j != null) {
               if (var7.j.getHeight() > $np_lswDn3[7]) {
                  var1 = var7.j.getWidth();
                  var5 = var7.j.getHeight() / $np_lswDn3[4];
                  var0.a(var7.j, $np_lswDn3[1], var6 * var5, var1, var5, $np_lswDn3[1], var2, var3, $np_lswDn3[4]);
               } else {
                  var0.a(var7.j, $np_lswDn3[1], $np_lswDn3[1], var7.j.getWidth(), var7.j.getHeight(), $np_lswDn3[1], var2, var3, $np_lswDn3[4]);
               }
            }

            var7.ar = System.currentTimeMillis();
         }
      }
   }

   public static void b() {
      if ($op_yTLtTI != $op_yTLtTI) {
         int var10000 = $op_yTLtTI;
      }

      try {
         Enumeration var0 = c.keys();

         while(var0.hasMoreElements()) {
            String var1 = (String)var0.nextElement();
            aD var2 = (aD)c.get(var1);
            if (System.currentTimeMillis() - var2.ar > 180000L) {
               c.remove(var1);
            }
         }

      } catch (Exception var3) {
      }
   }

   // $FF: synthetic method
   private static void $npi_d0xdaa() {
      if ($op_yTLtTI != $op_yTLtTI) {
         int var10000 = $op_yTLtTI;
      }

      String var0 = $s_dibgqf;
      int var1 = var0.length() / 4;
      $np_lswDn3 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_lswDn3[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public static void bS() {
      if ($op_yTLtTI != $op_yTLtTI) {
         int var10000 = $op_yTLtTI;
      }

      e = null;
      System.gc();
      Image[] var0 = new Image[$np_lswDn3[0]];
      var0[$np_lswDn3[1]] = a.a($s_VyyB6c);
      var0[$np_lswDn3[2]] = a.a($s_QjXp39);
      var0[$np_lswDn3[3]] = a.a($s_ms5IeI);
      var0[$np_lswDn3[4]] = a.a($s_ajPe85);
      var0[$np_lswDn3[5]] = a.a($s_Lk4quf);
      e = var0;
      int[] var1 = new int[$np_lswDn3[2]];
      var1[$np_lswDn3[1]] = $np_lswDn3[6];
      Image.createRGBImage(var1, $np_lswDn3[2], $np_lswDn3[2], (boolean)$np_lswDn3[2]);
   }

   public static void bR() {
      if ($op_yTLtTI != $op_yTLtTI) {
         int var10000 = $op_yTLtTI;
      }

      e = null;
      System.gc();
   }

   public static void a(int var0, byte[] var1) {
      if ($op_yTLtTI != $op_yTLtTI) {
         int var10000 = $op_yTLtTI;
      }

      aD var2;
      if ((var2 = (aD)c.get(String.valueOf(var0))) == null) {
         var2 = new aD();
         c.put(String.valueOf(var0), var2);
      }

      var2.j = bG.a(var1);
      if (GameMidlet.a != $np_lswDn3[2]) {
         bF.b(String.valueOf(var0), var1);
      }

   }

   public static void bT() {
      if ($op_yTLtTI != $op_yTLtTI) {
         int var10000 = $op_yTLtTI;
      }

      new aI();
   }
}
