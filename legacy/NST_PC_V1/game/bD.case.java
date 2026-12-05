import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import javax.microedition.io.SocketConnection;
import nso.GameMidlet;

public final class bD {
   public Thread d;
   public static boolean cx;
   private cu G;
   // $FF: synthetic field
   private static String $s_u4u9gW;
   private DataOutputStream b;
   public boolean f;
   // $FF: synthetic field
   private static int[] $np_2hJSCu;
   private byte D;
   private final bC a = new bC(this);
   boolean cm;
   // $FF: synthetic field
   private static String $s_7CUbxS;
   public SocketConnection a;
   public Thread e;
   public int bV;
   // $FF: synthetic field
   private static int $op_KaoZU7;
   protected static bD b;
   public byte[] l = null;
   public Thread g;
   long aI;
   private byte E;
   // $FF: synthetic field
   private static String $s_3kNXWh;
   private int bZ;
   public DataInputStream c;
   public Thread f;
   public boolean e;
   public bH a;

   static {
      $init_2Fi2dA();
      $npi_SBzISB();
      b = new bD();
   }

   // $FF: synthetic method
   private static void $npi_SBzISB() {
      if ($op_KaoZU7 != $op_KaoZU7) {
         int var10000 = $op_KaoZU7;
      }

      String var0 = $s_7CUbxS;
      int var1 = var0.length() / 4;
      $np_2hJSCu = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_2hJSCu[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void h(by var1) {
      if ($op_KaoZU7 != $op_KaoZU7) {
         int var10000 = $op_KaoZU7;
      }

      this.a.c.G.addElement(var1);
   }

   static cu a(bD var0) {
      if ($op_KaoZU7 != $op_KaoZU7) {
         int var10000 = $op_KaoZU7;
      }

      return var0.G;
   }

   static void a(bD var0) {
      if ($op_KaoZU7 != $op_KaoZU7) {
         int var10000 = $op_KaoZU7;
      }

      var0.cV();
   }

   public final void cU() {
      if ($op_KaoZU7 != $op_KaoZU7) {
         int var10000 = $op_KaoZU7;
      }

      B.a.ay();
      this.cV();
   }

   // $FF: synthetic method
   private static void $init_2Fi2dA() {
      if ($op_KaoZU7 != $op_KaoZU7) {
         int var10000 = $op_KaoZU7;
      }

      $s_3kNXWh = $d_m5YQNk26(new byte[]{-82, 100, -29, 50, -65, 83, -40, -24, 83, 104, -109, 64, -49});
      $s_u4u9gW = $d_m5YQNk26(new byte[]{-82, 102, -7, 96, -115, 93, -46, -84, 15, -82, -32, -55, -44, 62, 18, -3});
      $s_7CUbxS = $d_m5YQNk26(new byte[]{75, 21, -99, 64, 26, -10, 68, 15, -94, 24, 126, 103, 83, -35, 121, -107, -101, -59, 109, -104, 42, -90, 20, 123, -65, -21, 99, -77, -89, -100, -4});
   }

   public final void G(String var1) {
      if ($op_KaoZU7 != $op_KaoZU7) {
         int var10000 = $op_KaoZU7;
      }

      System.out.println($s_3kNXWh + var1 + ":" + GameMidlet.b);
      if (!this.e && !this.f) {
         this.cm = (boolean)$np_2hJSCu[0];
         this.a = null;
         this.d = new Thread(new bw(this, var1));
         bF.cW();
      }

   }

   static void a(bD var0, cu var1) {
      if ($op_KaoZU7 != $op_KaoZU7) {
         int var10000 = $op_KaoZU7;
      }

      var0.G = var1;
   }

   private void cV() {
      if ($op_KaoZU7 != $op_KaoZU7) {
         int var10000 = $op_KaoZU7;
      }

      this.l = null;
      this.D = (byte)$np_2hJSCu[0];
      this.E = (byte)$np_2hJSCu[0];
      this.cm = (boolean)$np_2hJSCu[0];
      this.e = (boolean)$np_2hJSCu[0];
      this.f = (boolean)$np_2hJSCu[0];
      this.G.removeAllElements();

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

   private byte a(byte var1) {
      if ($op_KaoZU7 != $op_KaoZU7) {
         int var10000 = $op_KaoZU7;
      }

      byte[] var2 = this.l;
      byte var3 = this.E;
      this.E = (byte)(var3 + $np_2hJSCu[4]);
      var1 = (byte)(var2[var3] & $np_2hJSCu[5] ^ var1 & $np_2hJSCu[5]);
      if (this.E >= this.l.length) {
         this.E = (byte)(this.E % this.l.length);
      }

      return var1;
   }

   private synchronized void i(by var1) {
      if ($op_KaoZU7 != $op_KaoZU7) {
         int var10000 = $op_KaoZU7;
      }

      byte[] var2 = var1.a();

      try {
         if (this.cm) {
            byte var3 = this.a(var1.C);
            this.b.writeByte(var3);
         } else {
            this.b.writeByte(var1.C);
         }

         (new StringBuffer($s_u4u9gW)).append(var1.C);
         if (var2 == null) {
            this.b.writeShort($np_2hJSCu[0]);
            this.bZ += $np_2hJSCu[1];
         } else {
            int var6 = var2.length;
            if (var1.C != $np_2hJSCu[2] && this.cm) {
               byte var4 = this.a((byte)(var6 >> $np_2hJSCu[3]));
               this.b.writeByte(var4);
               var4 = this.a((byte)var6);
               this.b.writeByte(var4);
            } else {
               this.b.writeShort(var6);
            }

            if (this.cm) {
               for(int var8 = $np_2hJSCu[0]; var8 < var2.length; ++var8) {
                  var2[var8] = this.a(var2[var8]);
               }
            }

            this.b.write(var2);
            this.bZ += $np_2hJSCu[1] + var2.length;
         }

         this.b.flush();
      } catch (IOException var5) {
         var5.printStackTrace();
      }
   }

   public final void a(bH var1) {
      if ($op_KaoZU7 != $op_KaoZU7) {
         int var10000 = $op_KaoZU7;
      }

      this.a = var1;
   }

   // $FF: synthetic method
   private static String $d_m5YQNk26(byte[] var0) {
      if ($op_KaoZU7 != $op_KaoZU7) {
         int var10000 = $op_KaoZU7;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-55, -113, 8, -126, 58, -93, 20, 105, -27, -90, -105, 98, -29, 30, -87, 20};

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

   public final boolean aE() {
      if ($op_KaoZU7 != $op_KaoZU7) {
         int var10000 = $op_KaoZU7;
      }

      return this.e;
   }

   static byte a(bD var0, byte var1) {
      if ($op_KaoZU7 != $op_KaoZU7) {
         int var10000 = $op_KaoZU7;
      }

      byte[] var2 = var0.l;
      byte var3 = var0.D;
      var0.D = (byte)(var3 + $np_2hJSCu[4]);
      var1 = (byte)(var2[var3] & $np_2hJSCu[5] ^ var1 & $np_2hJSCu[5]);
      if (var0.D >= var0.l.length) {
         var0.D = (byte)(var0.D % var0.l.length);
      }

      return var1;
   }

   static void a(bD var0, DataOutputStream var1) {
      if ($op_KaoZU7 != $op_KaoZU7) {
         int var10000 = $op_KaoZU7;
      }

      var0.b = var1;
   }

   static bC a(bD var0) {
      if ($op_KaoZU7 != $op_KaoZU7) {
         int var10000 = $op_KaoZU7;
      }

      return var0.a;
   }

   static void a(bD var0, by var1) {
      if ($op_KaoZU7 != $op_KaoZU7) {
         int var10000 = $op_KaoZU7;
      }

      var0.i(var1);
   }

   static void cT() {
      if ($op_KaoZU7 != $op_KaoZU7) {
         int var10000 = $op_KaoZU7;
      }

      cx = (boolean)$np_2hJSCu[0];
   }

   public static bD a() {
      if ($op_KaoZU7 != $op_KaoZU7) {
         int var10000 = $op_KaoZU7;
      }

      return b;
   }
}
