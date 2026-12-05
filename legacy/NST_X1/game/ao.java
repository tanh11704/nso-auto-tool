import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.util.Enumeration;
import java.util.Hashtable;
import nso.GameMidlet;

public final class ao extends an {
   private boolean l;
   private long ap;
   // $FF: synthetic field
   private static String $s_bQRZiz;
   private static Hashtable b;
   private aD a;
   // $FF: synthetic field
   private static int[] $np_4WgBnH;
   private short a;
   private int bT;
   private byte k;
   private int bU;
   private int bZ;
   private int bS;
   private static al[] a;
   // $FF: synthetic field
   private static String $s_8iuMU1;
   // $FF: synthetic field
   private static String $s_XRO3D3;
   private static Hashtable a;
   // $FF: synthetic field
   private static int $op_acKhK4;

   public ao() {
      this.k = (byte)$np_4WgBnH[0];
      this.ap = 0L;
   }

   static {
      $init_YQyJNb();
      $npi_hfPuGz();
      a = new al[$np_4WgBnH[3]];
      a = new Hashtable();
      b = new Hashtable();
   }

   public static void b(short var0, byte[] var1) {
      if ($op_acKhK4 != $op_acKhK4) {
         int var10000 = $op_acKhK4;
      }

      aD var2;
      if ((var2 = (aD)a.get(String.valueOf(var0))) == null) {
         var2 = new aD();
         a.put(String.valueOf(var0), var2);
      }

      var2.j = bG.a(var1);
      if (GameMidlet.a != $np_4WgBnH[1]) {
         bF.b($s_bQRZiz.concat(String.valueOf(var0)), var1);
      }

   }

   private static al a(short var0, byte[] var1) {
      if ($op_acKhK4 != $op_acKhK4) {
         int var10000 = $op_acKhK4;
      }

      try {
         al var2 = new al();
         ByteArrayInputStream var3 = new ByteArrayInputStream(var1);
         DataInputStream var4 = new DataInputStream(var3);
         var2.a = new aC[var4.readByte()];

         for(int var5 = $np_4WgBnH[0]; var5 < var2.a.length; ++var5) {
            var2.a[var5] = new aC();
            var4.readByte();
            var2.a[var5].E = var4.readUnsignedByte();
            var2.a[var5].bR = var4.readUnsignedByte();
            var2.a[var5].a = var4.readUnsignedByte();
            var2.a[var5].ca = var4.readUnsignedByte();
         }

         var2.a = new az[var4.readShort()];

         for(int var9 = $np_4WgBnH[0]; var9 < var2.a.length; ++var9) {
            var2.a[var9] = new az();
            byte var6 = var4.readByte();
            var2.a[var9].f = new short[var6];
            var2.a[var9].g = new short[var6];
            var2.a[var9].e = new byte[var6];

            for(int var7 = $np_4WgBnH[0]; var7 < var6; ++var7) {
               var2.a[var9].f[var7] = var4.readShort();
               var2.a[var9].g[var7] = var4.readShort();
               var2.a[var9].e[var7] = var4.readByte();
            }
         }

         short var11 = var4.readShort();
         var2.e = new short[var11];

         for(int var10 = $np_4WgBnH[0]; var10 < var11; ++var10) {
            var2.e[var10] = var4.readShort();
         }

         return var2;
      } catch (Exception var8) {
         return null;
      }
   }

   // $FF: synthetic method
   private static void $npi_hfPuGz() {
      if ($op_acKhK4 != $op_acKhK4) {
         int var10000 = $op_acKhK4;
      }

      String var0 = $s_XRO3D3;
      int var1 = var0.length() / 4;
      $np_4WgBnH = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_4WgBnH[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_YQyJNb() {
      if ($op_acKhK4 != $op_acKhK4) {
         int var10000 = $op_acKhK4;
      }

      $s_bQRZiz = $d_WHE4K0iD(new byte[]{35, 49, -110, -103, 38, -51, -22, 29, 119, -116});
      $s_8iuMU1 = $d_WHE4K0iD(new byte[]{3, 37, -122, -58, 38, -63, -9, 92, 92, -8, 12, -109, 106, 5, -40, 61, -28, -6, 78, -108, 66});
      $s_XRO3D3 = $d_WHE4K0iD(new byte[]{-56, -101, -12, -26, -85, 81, 27, -4, -48, 99, -23, 113, 40, 99, 57, -90, 4, 75, 4, 54, -103, 1, 75, -115, -88, -44, -43});
   }

   private al a() {
      if ($op_acKhK4 != $op_acKhK4) {
         int var10000 = $op_acKhK4;
      }

      return a[this.a];
   }

   public final void bM() {
      if ($op_acKhK4 != $op_acKhK4) {
         int var10000 = $op_acKhK4;
      }

      try {
         a[this.a] = (al)b.get(String.valueOf(this.a));
         if (a[this.a] == null) {
            a[this.a] = new al();
            b.put(String.valueOf(this.a), a[this.a]);
            this.a().an = System.currentTimeMillis();
            bJ.a().a((byte)$np_4WgBnH[1], this.a);
         } else if (this.a().e == null && System.currentTimeMillis() - this.a().an > 3000L) {
            this.a().an = System.currentTimeMillis();
            bJ.a().a((byte)$np_4WgBnH[1], this.a);
         }

         if (this.a().e != null) {
            this.a = (aD)a.get(String.valueOf(this.a));
            if (this.a == null) {
               this.a = new aD();
               a.put(String.valueOf(this.a), this.a);
               this.a.j = bG.a(bF.a($s_bQRZiz + this.a));
               if (this.a.j == null) {
                  this.a.f = System.currentTimeMillis();
                  bJ.a().a((byte)$np_4WgBnH[0], this.a);
               }
            } else if (this.a.j == null && System.currentTimeMillis() - this.a.f > 6000L) {
               this.a.f = System.currentTimeMillis();
               bJ.a().a((byte)$np_4WgBnH[0], this.a);
            }
         }

         if (this.a != null && this.a.j != null && this.a().e != null) {
            this.bU += $np_4WgBnH[1];
            if (this.bU >= this.a().e.length) {
               if (this.ap != -1L) {
                  if (this.ap - System.currentTimeMillis() <= 0L) {
                     an.j.removeElement(this);
                  } else {
                     this.bU = $np_4WgBnH[0];
                  }
               } else {
                  label49: {
                     if (!this.l) {
                        this.k = (byte)(this.k - $np_4WgBnH[1]);
                        if (this.k <= 0) {
                           an.j.removeElement(this);
                           break label49;
                        }
                     }

                     this.bU = $np_4WgBnH[0];
                  }
               }
            }

            this.a.ar = System.currentTimeMillis();
         }
      } catch (Exception var2) {
         System.out.println($s_8iuMU1 + var2.toString());
      }
   }

   public static void a(short var0, byte[] var1) {
      if ($op_acKhK4 != $op_acKhK4) {
         int var10000 = $op_acKhK4;
      }

      if (((al)b.get(String.valueOf(var0))).e == null) {
         new al();
         al var2 = a(var0, var1);
         b.put(String.valueOf(var0), var2);
      }

   }

   public static void a(short var0, int var1, int var2, byte var3, short var4, int var5) {
      if ($op_acKhK4 != $op_acKhK4) {
         int var10000 = $op_acKhK4;
      }

      ao var6;
      (var6 = new ao()).a = var0;
      var6.bS = var1;
      var6.bT = var2;
      var6.k = var3;
      if (var6.k < 0) {
         var6.l = (boolean)$np_4WgBnH[1];
      } else {
         var6.l = (boolean)$np_4WgBnH[0];
      }

      if (var4 > 0) {
         var6.ap = System.currentTimeMillis() + (long)(var4 * $np_4WgBnH[2]);
      } else {
         var6.ap = -1L;
      }

      var6.bZ = var5;
      an.j.addElement(var6);
   }

   public final void a(aK var1) {
      if ($op_acKhK4 != $op_acKhK4) {
         int var10000 = $op_acKhK4;
      }

      if (this.a != null && this.a.j != null && this.a().e != null) {
         az var2 = this.a().a[this.a().e[this.bU]];

         for(int var3 = $np_4WgBnH[0]; var3 < var2.f.length; ++var3) {
            al var4 = this.a();
            byte var5 = var2.e[var3];
            aC var6 = var4.a[var5];
            if (this.bZ > 0) {
               var1.a(this.a.j, var6.E, var6.bR, var6.a, var6.ca, $np_4WgBnH[0], this.bS + var2.f[var3], this.bT + var2.g[var3] - $np_4WgBnH[1], $np_4WgBnH[3]);
            } else {
               var1.a(this.a.j, var6.E, var6.bR, var6.a, var6.ca, $np_4WgBnH[4], this.bS - var2.f[var3], this.bT + var2.g[var3] - $np_4WgBnH[1], $np_4WgBnH[5]);
            }
         }
      }

   }

   // $FF: synthetic method
   private static String $d_WHE4K0iD(byte[] var0) {
      if ($op_acKhK4 != $op_acKhK4) {
         int var10000 = $op_acKhK4;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{71, -25, 9, -113, -52, -43, -59, 106, 78, 31, 113, -10, 54, -112, 90, 83};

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

   public static void b() {
      if ($op_acKhK4 != $op_acKhK4) {
         int var10000 = $op_acKhK4;
      }

      try {
         Enumeration var0 = a.keys();

         while(var0.hasMoreElements()) {
            String var1 = (String)var0.nextElement();
            aD var2 = (aD)a.get(var1);
            if (System.currentTimeMillis() - var2.ar > 60000L) {
               a.remove(var1);
            }
         }

      } catch (Exception var3) {
      }
   }

   public static void c() {
      if ($op_acKhK4 != $op_acKhK4) {
         int var10000 = $op_acKhK4;
      }

      try {
         Enumeration var0 = b.keys();

         while(var0.hasMoreElements()) {
            String var1 = (String)var0.nextElement();
            al var2 = (al)b.get(var1);
            if (System.currentTimeMillis() - var2.ao > 600000L) {
               b.remove(var1);
            }
         }

      } catch (Exception var3) {
      }
   }
}
