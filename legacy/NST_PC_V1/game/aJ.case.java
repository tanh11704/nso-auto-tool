import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.util.Enumeration;
import java.util.Hashtable;
import javax.microedition.lcdui.Image;
import nso.GameMidlet;

public final class aJ {
   private static Image[] e;
   // $FF: synthetic field
   private static String $s_gevEup;
   // $FF: synthetic field
   private static String $s_X0iZ48;
   // $FF: synthetic field
   private static String $s_cMFhRp;
   // $FF: synthetic field
   private static String $s_j8oXLk;
   // $FF: synthetic field
   private static String $s_RMKxd8;
   // $FF: synthetic field
   private static int[] $np_rbnm6b;
   public short a;
   public static int[][] a;
   public short b;
   public static Hashtable c;
   // $FF: synthetic field
   private static String $s_OveVeX;
   public short h;
   // $FF: synthetic field
   private static int $op_SzriQs;
   public short g;
   // $FF: synthetic field
   private static String $s_vAqu8q;

   public aJ(int var1, int var2, int var3, int var4, int var5) {
      this.g = (short)var2;
      this.b = (short)var3;
      this.a = (short)var4;
      this.h = (short)var5;
   }

   public aJ() {
      bV();
   }

   static {
      $init_CclOro();
      $npi_Pm2JmE();
      c = new Hashtable();
   }

   public static void bT() {
      if ($op_SzriQs != $op_SzriQs) {
         int var10000 = $op_SzriQs;
      }

      e = null;
      System.gc();
      Image[] var0 = new Image[$np_rbnm6b[0]];
      var0[$np_rbnm6b[1]] = a.a($s_OveVeX);
      var0[$np_rbnm6b[2]] = a.a($s_vAqu8q);
      var0[$np_rbnm6b[3]] = a.a($s_gevEup);
      var0[$np_rbnm6b[4]] = a.a($s_X0iZ48);
      var0[$np_rbnm6b[5]] = a.a($s_j8oXLk);
      e = var0;
      int[] var1 = new int[$np_rbnm6b[2]];
      var1[$np_rbnm6b[1]] = $np_rbnm6b[6];
      Image.createRGBImage(var1, $np_rbnm6b[2], $np_rbnm6b[2], (boolean)$np_rbnm6b[2]);
   }

   public static void a(aL var0, int var1, int var2, int var3, int var4, int var5) {
      if ($op_SzriQs != $op_SzriQs) {
         int var10000 = $op_SzriQs;
      }

      if (var1 < a.length && a[var1][$np_rbnm6b[2]] < e[a[var1][$np_rbnm6b[1]]].getWidth() && a[var1][$np_rbnm6b[4]] < e[a[var1][$np_rbnm6b[1]]].getWidth() && a[var1][$np_rbnm6b[3]] < e[a[var1][$np_rbnm6b[1]]].getHeight() && a[var1][$np_rbnm6b[5]] < e[a[var1][$np_rbnm6b[1]]].getHeight()) {
         var0.a(e[a[var1][$np_rbnm6b[1]]], a[var1][$np_rbnm6b[2]], a[var1][$np_rbnm6b[3]], a[var1][$np_rbnm6b[4]], a[var1][$np_rbnm6b[5]], var4, var2, var3, var5);
      } else {
         aE var6;
         if ((var6 = (aE)c.get(String.valueOf(var1))) == null) {
            var6 = new aE();
            c.put(String.valueOf(var1), var6);
            var6.j = bH.a(bG.a(String.valueOf(var1)));
            if (var6.j == null) {
               var6.f = System.currentTimeMillis();
               bK.a().ae(var1);
            }
         } else if (var6.j == null && System.currentTimeMillis() - var6.f > 60000L) {
            var6.f = System.currentTimeMillis();
            bK.a().ae(var1);
         }

         if (var6 != null) {
            if (var6.j != null) {
               var0.a(var6.j, $np_rbnm6b[1], $np_rbnm6b[1], var6.j.getWidth(), var6.j.getHeight(), var4, var2, var3, var5);
            }

            var6.aq = System.currentTimeMillis();
         }
      }
   }

   public static void a(int var0, byte[] var1) {
      if ($op_SzriQs != $op_SzriQs) {
         int var10000 = $op_SzriQs;
      }

      aE var2;
      if ((var2 = (aE)c.get(String.valueOf(var0))) == null) {
         var2 = new aE();
         c.put(String.valueOf(var0), var2);
      }

      var2.j = bH.a(var1);
      if (GameMidlet.a != $np_rbnm6b[2]) {
         bG.b(String.valueOf(var0), var1);
      }

   }

   public static void bS() {
      if ($op_SzriQs != $op_SzriQs) {
         int var10000 = $op_SzriQs;
      }

      e = null;
      System.gc();
   }

   public static void bU() {
      if ($op_SzriQs != $op_SzriQs) {
         int var10000 = $op_SzriQs;
      }

      new aJ();
   }

   private static void bV() {
      if ($op_SzriQs != $op_SzriQs) {
         int var10000 = $op_SzriQs;
      }

      try {
         DataInputStream var0;
         short var1;
         a = new int[var1 = (var0 = new DataInputStream(new ByteArrayInputStream(bG.a($s_RMKxd8)))).readShort()][$np_rbnm6b[0]];

         for(int var2 = $np_rbnm6b[1]; var2 < var1; ++var2) {
            a[var2][$np_rbnm6b[1]] = var0.readUnsignedByte();
            a[var2][$np_rbnm6b[2]] = var0.readShort();
            a[var2][$np_rbnm6b[3]] = var0.readShort();
            a[var2][$np_rbnm6b[4]] = var0.readShort();
            a[var2][$np_rbnm6b[5]] = var0.readShort();
         }

      } catch (Exception var3) {
         var3.printStackTrace();
      }
   }

   public static boolean j(int var0) {
      if ($op_SzriQs != $op_SzriQs) {
         int var10000 = $op_SzriQs;
      }

      if (var0 >= a.length || a[var0][$np_rbnm6b[2]] >= e[a[var0][$np_rbnm6b[1]]].getWidth() || a[var0][$np_rbnm6b[4]] >= e[a[var0][$np_rbnm6b[1]]].getWidth() || a[var0][$np_rbnm6b[3]] >= e[a[var0][$np_rbnm6b[1]]].getHeight() || a[var0][$np_rbnm6b[5]] >= e[a[var0][$np_rbnm6b[1]]].getHeight()) {
         aE var1;
         if ((var1 = (aE)c.get(String.valueOf(var0))) == null) {
            var1 = new aE();
            c.put(String.valueOf(var0), var1);
            var1.j = bH.a(bG.a(String.valueOf(var0)));
            if (var1.j == null) {
               var1.f = System.currentTimeMillis();
               bK.a().ae(var0);
            }

            return (boolean)$np_rbnm6b[1];
         }

         if (var1.j != null) {
            return (boolean)$np_rbnm6b[2];
         }

         if (var1.j == null && System.currentTimeMillis() - var1.f > 60000L) {
            var1.f = System.currentTimeMillis();
            bK.a().ae(var0);
            return (boolean)$np_rbnm6b[1];
         }
      }

      return (boolean)$np_rbnm6b[2];
   }

   // $FF: synthetic method
   private static String $d_ZZfnJ8c9(byte[] var0) {
      if ($op_SzriQs != $op_SzriQs) {
         int var10000 = $op_SzriQs;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-32, -121, -75, 21, 81, 99, -13, 5, 97, 17, 31, -126, -76, 8, -122, 40};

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

   // $FF: synthetic method
   private static void $init_CclOro() {
      if ($op_SzriQs != $op_SzriQs) {
         int var10000 = $op_SzriQs;
      }

      $s_OveVeX = $d_ZZfnJ8c9(new byte[]{26, -30, -65, 58, -100, 23, 26, 102, 123, -1, 28, -97, -126, 17, 6});
      $s_vAqu8q = $d_ZZfnJ8c9(new byte[]{26, -30, -65, 58, -100, 23, 26, 102, 120, -1, 28, -97, -126, 40, -121});
      $s_gevEup = $d_ZZfnJ8c9(new byte[]{26, -30, -65, 58, -100, 23, 26, 102, 121, -1, 28, -97, -126, 64, 8});
      $s_X0iZ48 = $d_ZZfnJ8c9(new byte[]{26, -30, -65, 58, -100, 23, 26, 102, 126, -1, 28, -97, -126, 87, -119});
      $s_j8oXLk = $d_ZZfnJ8c9(new byte[]{26, -30, -65, 58, -100, 23, 26, 102, 127, -1, 28, -97, -126, 111, 10});
      $s_RMKxd8 = $d_ZZfnJ8c9(new byte[]{91, -29, -119, 56, -94, 118, 28, 96, -35, 24});
      $s_cMFhRp = $d_ZZfnJ8c9(new byte[]{-11, -107, 40, 92, 77, -47, -75, 15, -117, -47, -116, -20, 45, 39, 83, 93, 37, 69, -40, -114, 125, -127, -27, 115, -103, 105, 92, 61, -35, -9, 99, 15, -74, -17, -82});
   }

   public static int h(int var0) {
      if ($op_SzriQs != $op_SzriQs) {
         int var10000 = $op_SzriQs;
      }

      return a[var0][$np_rbnm6b[5]];
   }

   public static void b() {
      if ($op_SzriQs != $op_SzriQs) {
         int var10000 = $op_SzriQs;
      }

      try {
         Enumeration var0 = c.keys();

         while(var0.hasMoreElements()) {
            String var1 = (String)var0.nextElement();
            aE var2 = (aE)c.get(var1);
            if (System.currentTimeMillis() - var2.aq > 180000L) {
               c.remove(var1);
            }
         }

      } catch (Exception var3) {
      }
   }

   // $FF: synthetic method
   private static void $npi_Pm2JmE() {
      if ($op_SzriQs != $op_SzriQs) {
         int var10000 = $op_SzriQs;
      }

      String var0 = $s_cMFhRp;
      int var1 = var0.length() / 4;
      $np_rbnm6b = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_rbnm6b[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public static void a(aL var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      if ($op_SzriQs != $op_SzriQs) {
         int var10000 = $op_SzriQs;
      }

      if (var1 < a.length && a[var1][$np_rbnm6b[2]] < e[a[var1][$np_rbnm6b[1]]].getWidth() && a[var1][$np_rbnm6b[4]] < e[a[var1][$np_rbnm6b[1]]].getWidth() && a[var1][$np_rbnm6b[3]] < e[a[var1][$np_rbnm6b[1]]].getHeight() && a[var1][$np_rbnm6b[5]] < e[a[var1][$np_rbnm6b[1]]].getHeight()) {
         var0.a(e[a[var1][$np_rbnm6b[1]]], a[var1][$np_rbnm6b[2]], a[var1][$np_rbnm6b[3]], a[var1][$np_rbnm6b[4]], a[var1][$np_rbnm6b[5]], $np_rbnm6b[1], var2, var3, $np_rbnm6b[4]);
      } else {
         aE var7;
         if ((var7 = (aE)c.get(String.valueOf(var1))) == null) {
            var7 = new aE();
            c.put(String.valueOf(var1), var7);
            var7.j = bH.a(bG.a(String.valueOf(var1)));
            if (var7.j == null) {
               var7.f = System.currentTimeMillis();
               bK.a().ae(var1);
            }
         } else if (var7.j == null && System.currentTimeMillis() - var7.f > 60000L) {
            var7.f = System.currentTimeMillis();
            bK.a().ae(var1);
         }

         if (var7 != null) {
            if (var7.j != null) {
               if (var7.j.getHeight() > $np_rbnm6b[7]) {
                  var1 = var7.j.getWidth();
                  var5 = var7.j.getHeight() / $np_rbnm6b[4];
                  var0.a(var7.j, $np_rbnm6b[1], var6 * var5, var1, var5, $np_rbnm6b[1], var2, var3, $np_rbnm6b[4]);
               } else {
                  var0.a(var7.j, $np_rbnm6b[1], $np_rbnm6b[1], var7.j.getWidth(), var7.j.getHeight(), $np_rbnm6b[1], var2, var3, $np_rbnm6b[4]);
               }
            }

            var7.aq = System.currentTimeMillis();
         }
      }
   }
}
