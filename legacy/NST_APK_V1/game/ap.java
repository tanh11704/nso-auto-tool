import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.util.Enumeration;
import java.util.Hashtable;
import nso.GameMidlet;

public final class ap extends ao {
   // $FF: synthetic field
   private static String $s_LcdPTg;
   // $FF: synthetic field
   private static String $s_HS5uag;
   private static Hashtable a;
   private int bU;
   private byte k;
   private int bS;
   private int bT;
   // $FF: synthetic field
   private static int $op_i3dj9U;
   // $FF: synthetic field
   private static int[] $np_jBgSKi;
   private static am[] a;
   // $FF: synthetic field
   private static String $s_jsKtkU;
   private long ao;
   private int bZ;
   private static Hashtable b;
   private boolean l;
   private aE a;
   private short a;

   public ap() {
      this.k = (byte)$np_jBgSKi[0];
      this.ao = 0L;
   }

   static {
      $init_CfXfFa();
      $npi_0JJsg6();
      a = new am[$np_jBgSKi[3]];
      a = new Hashtable();
      b = new Hashtable();
   }

   public static void c() {
      if ($op_i3dj9U != $op_i3dj9U) {
         int var10000 = $op_i3dj9U;
      }

      try {
         Enumeration var0 = b.keys();

         while(var0.hasMoreElements()) {
            String var1 = (String)var0.nextElement();
            am var2 = (am)b.get(var1);
            if (System.currentTimeMillis() - var2.an > 600000L) {
               b.remove(var1);
            }
         }

      } catch (Exception var3) {
      }
   }

   public static void b(short var0, byte[] var1) {
      if ($op_i3dj9U != $op_i3dj9U) {
         int var10000 = $op_i3dj9U;
      }

      aE var2;
      if ((var2 = (aE)a.get(String.valueOf(var0))) == null) {
         var2 = new aE();
         a.put(String.valueOf(var0), var2);
      }

      var2.j = bH.a(var1);
      if (GameMidlet.a != $np_jBgSKi[1]) {
         bG.b($s_HS5uag.concat(String.valueOf(var0)), var1);
      }

   }

   public static void a(short var0, byte[] var1) {
      if ($op_i3dj9U != $op_i3dj9U) {
         int var10000 = $op_i3dj9U;
      }

      if (((am)b.get(String.valueOf(var0))).e == null) {
         new am();
         am var2 = a(var0, var1);
         b.put(String.valueOf(var0), var2);
      }

   }

   public static void b() {
      if ($op_i3dj9U != $op_i3dj9U) {
         int var10000 = $op_i3dj9U;
      }

      try {
         Enumeration var0 = a.keys();

         while(var0.hasMoreElements()) {
            String var1 = (String)var0.nextElement();
            aE var2 = (aE)a.get(var1);
            if (System.currentTimeMillis() - var2.aq > 60000L) {
               a.remove(var1);
            }
         }

      } catch (Exception var3) {
      }
   }

   // $FF: synthetic method
   private static void $npi_0JJsg6() {
      if ($op_i3dj9U != $op_i3dj9U) {
         int var10000 = $op_i3dj9U;
      }

      String var0 = $s_LcdPTg;
      int var1 = var0.length() / 4;
      $np_jBgSKi = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_jBgSKi[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void bN() {
      if ($op_i3dj9U != $op_i3dj9U) {
         int var10000 = $op_i3dj9U;
      }

      try {
         a[this.a] = (am)b.get(String.valueOf(this.a));
         if (a[this.a] == null) {
            a[this.a] = new am();
            b.put(String.valueOf(this.a), a[this.a]);
            this.a().am = System.currentTimeMillis();
            bK.a().a((byte)$np_jBgSKi[1], this.a);
         } else if (this.a().e == null && System.currentTimeMillis() - this.a().am > 3000L) {
            this.a().am = System.currentTimeMillis();
            bK.a().a((byte)$np_jBgSKi[1], this.a);
         }

         if (this.a().e != null) {
            this.a = (aE)a.get(String.valueOf(this.a));
            if (this.a == null) {
               this.a = new aE();
               a.put(String.valueOf(this.a), this.a);
               this.a.j = bH.a(bG.a($s_HS5uag + this.a));
               if (this.a.j == null) {
                  this.a.f = System.currentTimeMillis();
                  bK.a().a((byte)$np_jBgSKi[0], this.a);
               }
            } else if (this.a.j == null && System.currentTimeMillis() - this.a.f > 6000L) {
               this.a.f = System.currentTimeMillis();
               bK.a().a((byte)$np_jBgSKi[0], this.a);
            }
         }

         if (this.a != null && this.a.j != null && this.a().e != null) {
            this.bU += $np_jBgSKi[1];
            if (this.bU >= this.a().e.length) {
               if (this.ao != -1L) {
                  if (this.ao - System.currentTimeMillis() <= 0L) {
                     ao.k.removeElement(this);
                  } else {
                     this.bU = $np_jBgSKi[0];
                  }
               } else {
                  label49: {
                     if (!this.l) {
                        this.k = (byte)(this.k - $np_jBgSKi[1]);
                        if (this.k <= 0) {
                           ao.k.removeElement(this);
                           break label49;
                        }
                     }

                     this.bU = $np_jBgSKi[0];
                  }
               }
            }

            this.a.aq = System.currentTimeMillis();
         }
      } catch (Exception var2) {
         System.out.println($s_jsKtkU + var2.toString());
      }
   }

   public final void a(aL var1) {
      if ($op_i3dj9U != $op_i3dj9U) {
         int var10000 = $op_i3dj9U;
      }

      if (this.a != null && this.a.j != null && this.a().e != null) {
         aA var2 = this.a().a[this.a().e[this.bU]];

         for(int var3 = $np_jBgSKi[0]; var3 < var2.f.length; ++var3) {
            am var4 = this.a();
            byte var5 = var2.e[var3];
            aD var6 = var4.a[var5];
            if (this.bZ > 0) {
               var1.a(this.a.j, var6.E, var6.bR, var6.a, var6.ca, $np_jBgSKi[0], this.bS + var2.f[var3], this.bT + var2.g[var3] - $np_jBgSKi[1], $np_jBgSKi[3]);
            } else {
               var1.a(this.a.j, var6.E, var6.bR, var6.a, var6.ca, $np_jBgSKi[4], this.bS - var2.f[var3], this.bT + var2.g[var3] - $np_jBgSKi[1], $np_jBgSKi[5]);
            }
         }
      }

   }

   // $FF: synthetic method
   private static String $d_hPN5J2Qj(byte[] var0) {
      if ($op_i3dj9U != $op_i3dj9U) {
         int var10000 = $op_i3dj9U;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-32, -110, -14, -110, -82, -33, 5, 115, 59, -93, -99, -97, 88, -10, 7, -56};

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
   private static void $init_CfXfFa() {
      if ($op_i3dj9U != $op_i3dj9U) {
         int var10000 = $op_i3dj9U;
      }

      $s_HS5uag = $d_hPN5J2Qj(new byte[]{-41, 104, -48, -17, -33, 23, -52, 102, 119, -116});
      $s_jsKtkU = $d_hPN5J2Qj(new byte[]{-73, -108, -20, -82, -33, 11, -47, 33, 88, -113, -100, 107, 81, -14, 1, -90, 22, 65, 84, -108, 66});
      $s_LcdPTg = $d_hPN5J2Qj(new byte[]{114, 2, 122, -114, 82, -101, -67, -127, -52, 36, -127, 13, -17, 88, 110, 83, -74, -46, -118, 94, 124, -53, -19, -10, -12, -44, -43});
   }

   private am a() {
      if ($op_i3dj9U != $op_i3dj9U) {
         int var10000 = $op_i3dj9U;
      }

      return a[this.a];
   }

   private static am a(short var0, byte[] var1) {
      if ($op_i3dj9U != $op_i3dj9U) {
         int var10000 = $op_i3dj9U;
      }

      try {
         am var2 = new am();
         ByteArrayInputStream var3 = new ByteArrayInputStream(var1);
         DataInputStream var4 = new DataInputStream(var3);
         var2.a = new aD[var4.readByte()];

         for(int var5 = $np_jBgSKi[0]; var5 < var2.a.length; ++var5) {
            var2.a[var5] = new aD();
            var4.readByte();
            var2.a[var5].E = var4.readUnsignedByte();
            var2.a[var5].bR = var4.readUnsignedByte();
            var2.a[var5].a = var4.readUnsignedByte();
            var2.a[var5].ca = var4.readUnsignedByte();
         }

         var2.a = new aA[var4.readShort()];

         for(int var9 = $np_jBgSKi[0]; var9 < var2.a.length; ++var9) {
            var2.a[var9] = new aA();
            byte var6 = var4.readByte();
            var2.a[var9].f = new short[var6];
            var2.a[var9].g = new short[var6];
            var2.a[var9].e = new byte[var6];

            for(int var7 = $np_jBgSKi[0]; var7 < var6; ++var7) {
               var2.a[var9].f[var7] = var4.readShort();
               var2.a[var9].g[var7] = var4.readShort();
               var2.a[var9].e[var7] = var4.readByte();
            }
         }

         short var11 = var4.readShort();
         var2.e = new short[var11];

         for(int var10 = $np_jBgSKi[0]; var10 < var11; ++var10) {
            var2.e[var10] = var4.readShort();
         }

         return var2;
      } catch (Exception var8) {
         return null;
      }
   }

   public static void a(short var0, int var1, int var2, byte var3, short var4, int var5) {
      if ($op_i3dj9U != $op_i3dj9U) {
         int var10000 = $op_i3dj9U;
      }

      ap var6;
      (var6 = new ap()).a = var0;
      var6.bS = var1;
      var6.bT = var2;
      var6.k = var3;
      if (var6.k < 0) {
         var6.l = (boolean)$np_jBgSKi[1];
      } else {
         var6.l = (boolean)$np_jBgSKi[0];
      }

      if (var4 > 0) {
         var6.ao = System.currentTimeMillis() + (long)(var4 * $np_jBgSKi[2]);
      } else {
         var6.ao = -1L;
      }

      var6.bZ = var5;
      ao.k.addElement(var6);
   }
}
