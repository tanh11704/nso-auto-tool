import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import javax.microedition.io.SocketConnection;
import nso.GameMidlet;

public final class bC {
   public Thread d;
   boolean co;
   public Thread e;
   public boolean e;
   public bG a;
   public SocketConnection a;
   private ct F;
   // $FF: synthetic field
   private static String $s_svM5nm;
   // $FF: synthetic field
   private static int[] $np_HgEsd1;
   private final bB a = new bB(this);
   public DataInputStream c;
   private int bZ;
   protected static bC b;
   private DataOutputStream b;
   public byte[] l = null;
   public int bV;
   public Thread f;
   long aJ;
   private byte E;
   public static boolean cz;
   // $FF: synthetic field
   private static String $s_ckyoyk;
   public Thread g;
   // $FF: synthetic field
   private static String $s_wDPxx7;
   public boolean f;
   private byte D;
   // $FF: synthetic field
   private static int $op_hUfvrs;

   static {
      $init_ZkOZBQ();
      $npi_vQi8b9();
      b = new bC();
   }

   static byte a(bC var0, byte var1) {
      if ($op_hUfvrs != $op_hUfvrs) {
         int var10000 = $op_hUfvrs;
      }

      byte[] var2 = var0.l;
      byte var3 = var0.D;
      var0.D = (byte)(var3 + $np_HgEsd1[4]);
      var1 = (byte)(var2[var3] & $np_HgEsd1[5] ^ var1 & $np_HgEsd1[5]);
      if (var0.D >= var0.l.length) {
         var0.D = (byte)(var0.D % var0.l.length);
      }

      return var1;
   }

   public static bC a() {
      if ($op_hUfvrs != $op_hUfvrs) {
         int var10000 = $op_hUfvrs;
      }

      return b;
   }

   // $FF: synthetic method
   private static void $npi_vQi8b9() {
      if ($op_hUfvrs != $op_hUfvrs) {
         int var10000 = $op_hUfvrs;
      }

      String var0 = $s_wDPxx7;
      int var1 = var0.length() / 4;
      $np_HgEsd1 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_HgEsd1[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   static ct a(bC var0) {
      if ($op_hUfvrs != $op_hUfvrs) {
         int var10000 = $op_hUfvrs;
      }

      return var0.F;
   }

   static bB a(bC var0) {
      if ($op_hUfvrs != $op_hUfvrs) {
         int var10000 = $op_hUfvrs;
      }

      return var0.a;
   }

   public final void a(bG var1) {
      if ($op_hUfvrs != $op_hUfvrs) {
         int var10000 = $op_hUfvrs;
      }

      this.a = var1;
   }

   // $FF: synthetic method
   private static String $d_3rssmd5j(byte[] var0) {
      if ($op_hUfvrs != $op_hUfvrs) {
         int var10000 = $op_hUfvrs;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-125, -104, -102, 84, -113, -57, -115, -121, 0, 26, 73, 50, 11, -27, -108, -36};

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

   private byte a(byte var1) {
      if ($op_hUfvrs != $op_hUfvrs) {
         int var10000 = $op_hUfvrs;
      }

      byte[] var2 = this.l;
      byte var3 = this.E;
      this.E = (byte)(var3 + $np_HgEsd1[4]);
      var1 = (byte)(var2[var3] & $np_HgEsd1[5] ^ var1 & $np_HgEsd1[5]);
      if (this.E >= this.l.length) {
         this.E = (byte)(this.E % this.l.length);
      }

      return var1;
   }

   private synchronized void i(bx var1) {
      if ($op_hUfvrs != $op_hUfvrs) {
         int var10000 = $op_hUfvrs;
      }

      byte[] var2 = var1.a();

      try {
         if (this.co) {
            byte var3 = this.a(var1.C);
            this.b.writeByte(var3);
         } else {
            this.b.writeByte(var1.C);
         }

         (new StringBuffer($s_ckyoyk)).append(var1.C);
         if (var2 == null) {
            this.b.writeShort($np_HgEsd1[0]);
            this.bZ += $np_HgEsd1[1];
         } else {
            int var6 = var2.length;
            if (var1.C != $np_HgEsd1[2] && this.co) {
               byte var4 = this.a((byte)(var6 >> $np_HgEsd1[3]));
               this.b.writeByte(var4);
               var4 = this.a((byte)var6);
               this.b.writeByte(var4);
            } else {
               this.b.writeShort(var6);
            }

            if (this.co) {
               for(int var8 = $np_HgEsd1[0]; var8 < var2.length; ++var8) {
                  var2[var8] = this.a(var2[var8]);
               }
            }

            this.b.write(var2);
            this.bZ += $np_HgEsd1[1] + var2.length;
         }

         this.b.flush();
      } catch (IOException var5) {
         var5.printStackTrace();
      }
   }

   public final void G(String var1) {
      if ($op_hUfvrs != $op_hUfvrs) {
         int var10000 = $op_hUfvrs;
      }

      System.out.println($s_svM5nm + var1 + ":" + GameMidlet.b);
      if (!this.e && !this.f) {
         this.co = (boolean)$np_HgEsd1[0];
         this.a = null;
         this.d = new Thread(new bv(this, var1));
         bE.cV();
      }

   }

   public final void h(bx var1) {
      if ($op_hUfvrs != $op_hUfvrs) {
         int var10000 = $op_hUfvrs;
      }

      this.a.c.F.addElement(var1);
   }

   private void cU() {
      if ($op_hUfvrs != $op_hUfvrs) {
         int var10000 = $op_hUfvrs;
      }

      this.l = null;
      this.D = (byte)$np_HgEsd1[0];
      this.E = (byte)$np_HgEsd1[0];
      this.co = (boolean)$np_HgEsd1[0];
      this.e = (boolean)$np_HgEsd1[0];
      this.f = (boolean)$np_HgEsd1[0];
      this.F.removeAllElements();

      try {
         if (this.a != null) {
            this.a.close();
            this.a = null;
         }

         if (this.b != null) {
            this.b.close();
            this.b = null;
         }

         if (this.c != null) {
            this.c.close();
            this.c = null;
         }

         if (this.f != null) {
            if (this.f.isAlive()) {
               this.f.interrupt();
            }

            this.f = null;
         }

         if (this.g != null) {
            if (this.g.isAlive()) {
               this.g.interrupt();
            }

            this.g = null;
         }

         if (this.d != null) {
            if (this.d.isAlive()) {
               this.d.interrupt();
            }

            this.d = null;
         }

         if (this.e != null) {
            if (this.e.isAlive()) {
               this.e.interrupt();
            }

            this.e = null;
         }

         System.gc();
      } catch (Exception var1) {
         var1.printStackTrace();
      }
   }

   public final boolean aF() {
      if ($op_hUfvrs != $op_hUfvrs) {
         int var10000 = $op_hUfvrs;
      }

      return this.e;
   }

   // $FF: synthetic method
   private static void $init_ZkOZBQ() {
      if ($op_hUfvrs != $op_hUfvrs) {
         int var10000 = $op_hUfvrs;
      }

      $s_svM5nm = $d_3rssmd5j(new byte[]{-78, 67, -118, -27, 28, -26, -86, 115, 46, 102, -15, 64, -49});
      $s_ckyoyk = $d_3rssmd5j(new byte[]{-78, 65, 124, 83, -22, -32, 80, 63, 122, -88, -18, 83, 82, 56, 18, -3});
      $s_wDPxx7 = $d_3rssmd5j(new byte[]{-41, -36, 24, 115, 103, 11, 38, 88, -103, 54, -108, -3, -43, -103, 38, -75, 7, 12, -24, -85, 87, 91, 118, 44, 10, -59, 1, 41, 33, -100, -4});
   }

   static void a(bC var0, ct var1) {
      if ($op_hUfvrs != $op_hUfvrs) {
         int var10000 = $op_hUfvrs;
      }

      var0.F = var1;
   }

   public final void cT() {
      if ($op_hUfvrs != $op_hUfvrs) {
         int var10000 = $op_hUfvrs;
      }

      B.a.az();
      this.cU();
   }

   static void cS() {
      if ($op_hUfvrs != $op_hUfvrs) {
         int var10000 = $op_hUfvrs;
      }

      cz = (boolean)$np_HgEsd1[0];
   }

   static void a(bC var0, DataOutputStream var1) {
      if ($op_hUfvrs != $op_hUfvrs) {
         int var10000 = $op_hUfvrs;
      }

      var0.b = var1;
   }

   static void a(bC var0) {
      if ($op_hUfvrs != $op_hUfvrs) {
         int var10000 = $op_hUfvrs;
      }

      var0.cU();
   }

   static void a(bC var0, bx var1) {
      if ($op_hUfvrs != $op_hUfvrs) {
         int var10000 = $op_hUfvrs;
      }

      var0.i(var1);
   }
}
