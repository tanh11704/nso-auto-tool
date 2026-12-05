import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;

public class y {
   // $FF: synthetic field
   private static int $op_v8xdRq;
   // $FF: synthetic field
   private static String $s_gFpYdR;
   // $FF: synthetic field
   private static String $s_OggfJ8;
   // $FF: synthetic field
   private static int[] $np_XAIXIi;
   // $FF: synthetic field
   private static String $s_7fQCLh;
   public static boolean ad;
   // $FF: synthetic field
   private static String $s_pH47qe;

   static {
      $init_IzaBa1();
      $npi_qc5VVQ();
      ad = (boolean)$np_XAIXIi[0];
   }

   public static void b(long var0) {
      if ($op_v8xdRq != $op_v8xdRq) {
         int var10000 = $op_v8xdRq;
      }

      try {
         Thread.sleep(var0);
      } catch (Exception var2) {
      }
   }

   public static void aq() {
      if ($op_v8xdRq != $op_v8xdRq) {
         int var10000 = $op_v8xdRq;
      }

      ByteArrayOutputStream var0 = new ByteArrayOutputStream();
      DataOutputStream var1 = new DataOutputStream(var0);

      try {
         var1.writeBoolean(aL.bs);
         var1.writeInt(aL.dn);
         var1.writeBoolean(aL.bt);
         var1.writeInt(aL.do);
         var1.writeBoolean(aL.bu);
         var1.writeInt(aL.dp);
         var1.writeBoolean(aL.bv);
         var1.writeBoolean(aL.bT);
         var1.writeBoolean(aL.bR);
         var1.writeInt(aL.eC);
         var1.writeBoolean(aL.bS);
         var1.writeInt(aL.eD);
         var1.writeBoolean(aL.bU);
         var1.writeInt(aL.eE);
         var1.writeBoolean(aL.bV);
         var1.writeInt(aL.eF);
         var1.writeBoolean(aL.bW);
         var1.writeBoolean(aL.bX);
         var1.writeBoolean(aL.bY);
         var1.writeBoolean(aL.bQ);
         var1.writeBoolean(aL.bP);
         var1.writeBoolean(aL.bZ);
         var1.writeBoolean(aL.bM);
         var1.writeBoolean(aL.bO);
         var1.writeBoolean(aL.bI);
         var1.writeBoolean(aL.bJ);
         var1.writeBoolean(aL.bK);
         var1.writeBoolean(aL.bL);
         var1.writeBoolean(aL.bN);
         int var2 = $np_XAIXIi[0];

         for(int var3 = $np_XAIXIi[0]; var3 < B.b.length; ++var3) {
            if (B.b[var3] >= 0) {
               ++var2;
            }
         }

         var1.writeInt(var2);

         for(int var6 = $np_XAIXIi[0]; var6 < B.b.length; ++var6) {
            if (B.b[var6] >= 0) {
               var1.writeShort(B.b[var6]);
            }
         }

         var2 = $np_XAIXIi[0];

         for(int var7 = $np_XAIXIi[0]; var7 < B.c.length; ++var7) {
            if (B.c[var7] >= 0) {
               ++var2;
            }
         }

         var1.writeInt(var2);

         for(int var8 = $np_XAIXIi[0]; var8 < B.c.length; ++var8) {
            if (B.c[var8] >= 0) {
               var1.writeShort(B.c[var8]);
            }
         }

         var1.writeBoolean(aL.cd);
         var1.writeBoolean(aL.ce);
         var1.writeBoolean(aL.bH);
         var1.writeBoolean(aL.cf);
         var1.writeBoolean(aL.ca);
         var1.writeBoolean(aL.cb);
         var1.writeBoolean(aL.cc);
         var1.flush();
         var0.flush();
         bF.a($s_OggfJ8, var0.toByteArray());
      } catch (Exception var4) {
      }
   }

   public static void ap() {
      if ($op_v8xdRq != $op_v8xdRq) {
         int var10000 = $op_v8xdRq;
      }

   }

   // $FF: synthetic method
   private static void $init_IzaBa1() {
      if ($op_v8xdRq != $op_v8xdRq) {
         int var10000 = $op_v8xdRq;
      }

      $s_gFpYdR = $d_jx0M79hh(new byte[]{0, -39, 73, -113, 37, 52, -24, -82});
      $s_7fQCLh = $d_jx0M79hh(new byte[]{50, -39, 73, -115, 37, 52, -91, -2});
      $s_OggfJ8 = $d_jx0M79hh(new byte[]{4, 94, 4, -52, 40, 7, -84, -7, 85, -60, -70, 106, -66, -32});
      $s_pH47qe = $d_jx0M79hh(new byte[]{-12, -26, -9, 126, 81, 84, 11, 106, -26, 126, 15, -46, 29, 55, -30, 27, 36, 54, 7, -72, 97, 4, 91, 115, -119, -115, -99, 30, -58, 96, -109});
   }

   public static void c(aL var0) {
      if ($op_v8xdRq != $op_v8xdRq) {
         int var10000 = $op_v8xdRq;
      }

      aL.f().b = null;
      aL.f().cu();
      aL.f().a = null;
      aL.f();
      aL.bG = (boolean)$np_XAIXIi[1];
      aL.f().f = var0;
   }

   public static int a(String var0) {
      if ($op_v8xdRq != $op_v8xdRq) {
         int var10000 = $op_v8xdRq;
      }

      try {
         return Integer.parseInt(var0);
      } catch (Exception var1) {
         return $np_XAIXIi[2];
      }
   }

   public static aL a(String var0) {
      if ($op_v8xdRq != $op_v8xdRq) {
         int var10000 = $op_v8xdRq;
      }

      for(int var1 = $np_XAIXIi[0]; var1 < bO.Q.size(); ++var1) {
         aL var2;
         if ((var2 = (aL)bO.Q.elementAt(var1)).s.equals(var0)) {
            return var2;
         }
      }

      return null;
   }

   // $FF: synthetic method
   private static void $npi_qc5VVQ() {
      if ($op_v8xdRq != $op_v8xdRq) {
         int var10000 = $op_v8xdRq;
      }

      String var0 = $s_pH47qe;
      int var1 = var0.length() / 4;
      $np_XAIXIi = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_XAIXIi[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public static boolean a(boolean var0, String var1, String var2) {
      if ($op_v8xdRq != $op_v8xdRq) {
         int var10000 = $op_v8xdRq;
      }

      if (var0) {
         bF.b(var2, $np_XAIXIi[2]);
         B.o($s_gFpYdR.concat(String.valueOf(var1)));
      } else {
         bF.b(var2, $np_XAIXIi[1]);
         B.o($s_7fQCLh.concat(String.valueOf(var1)));
      }

      return (boolean)(!var0 ? $np_XAIXIi[1] : $np_XAIXIi[0]);
   }

   // $FF: synthetic method
   private static String $d_jx0M79hh(byte[] var0) {
      if ($op_v8xdRq != $op_v8xdRq) {
         int var10000 = $op_v8xdRq;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-45, -81, 66, 39, 9, 36, 49, 55, 126, -118, 68, -49, -13, 116, -83, 108};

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

   public static void as() {
      if ($op_v8xdRq != $op_v8xdRq) {
         int var10000 = $op_v8xdRq;
      }

      bO.e($np_XAIXIi[4], $np_XAIXIi[0], $np_XAIXIi[0]);
      b(2000L);
      if (bO.A != null) {
         for(int var0 = $np_XAIXIi[0]; var0 < bO.A.length; ++var0) {
            if (bO.A[var0].a.L == $np_XAIXIi[5]) {
               bJ.a().b(bO.A[var0].eZ, bO.A[var0].eQ, $np_XAIXIi[1]);
               b(2000L);
               bO.a().ex();
            }
         }
      }

   }

   public static boolean t() {
      if ($op_v8xdRq != $op_v8xdRq) {
         int var10000 = $op_v8xdRq;
      }

      label27:
      for(int var0 = $np_XAIXIi[0]; var0 < B.g.size(); ++var0) {
         String var1 = (String)B.g.elementAt(var0);

         for(int var2 = $np_XAIXIi[0]; var2 < bO.K.size(); ++var2) {
            if (((bf)bO.K.elementAt(var2)).a.equals(var1)) {
               continue label27;
            }
         }

         return (boolean)$np_XAIXIi[0];
      }

      return (boolean)$np_XAIXIi[1];
   }

   public static void ar() {
      if ($op_v8xdRq != $op_v8xdRq) {
         int var10000 = $op_v8xdRq;
      }

      if (bF.a($s_OggfJ8) != null) {
         ByteArrayInputStream var0 = new ByteArrayInputStream(bF.a($s_OggfJ8));
         DataInputStream var1 = new DataInputStream(var0);

         try {
            aL.bs = var1.readBoolean();
            aL.dn = var1.readInt();
            aL.bt = var1.readBoolean();
            aL.do = var1.readInt();
            aL.bu = var1.readBoolean();
            aL.dp = var1.readInt();
            aL.bv = var1.readBoolean();
            aL.bT = var1.readBoolean();
            aL.bR = var1.readBoolean();
            aL.eC = var1.readInt();
            aL.bS = var1.readBoolean();
            aL.eD = var1.readInt();
            aL.bU = var1.readBoolean();
            aL.eE = var1.readInt();
            aL.bV = var1.readBoolean();
            aL.eF = var1.readInt();
            aL.bW = var1.readBoolean();
            aL.bX = var1.readBoolean();
            aL.bY = var1.readBoolean();
            aL.bQ = var1.readBoolean();
            aL.bP = var1.readBoolean();
            aL.bZ = var1.readBoolean();
            aL.bM = var1.readBoolean();
            aL.bO = var1.readBoolean();
            aL.bI = var1.readBoolean();
            aL.bJ = var1.readBoolean();
            aL.bK = var1.readBoolean();
            aL.bL = var1.readBoolean();
            aL.bN = var1.readBoolean();
            int var2 = var1.readInt();
            if (B.b.length < var2) {
               B.b = new short[$np_XAIXIi[3] * (var2 / $np_XAIXIi[3] + $np_XAIXIi[1])];
            }

            for(int var3 = $np_XAIXIi[0]; var3 < var2; ++var3) {
               B.b[var3] = var1.readShort();
            }

            var2 = var1.readInt();
            if (B.c.length < var2) {
               B.c = new short[$np_XAIXIi[3] * (var2 / $np_XAIXIi[3] + $np_XAIXIi[1])];
            }

            for(int var7 = $np_XAIXIi[0]; var7 < var2; ++var7) {
               B.c[var7] = var1.readShort();
            }

            aL.cd = var1.readBoolean();
            aL.ce = var1.readBoolean();
            aL.bH = var1.readBoolean();
            aL.cf = var1.readBoolean();
            aL.ca = var1.readBoolean();

            try {
               aL.cb = var1.readBoolean();
               aL.cc = var1.readBoolean();
            } catch (EOFException var4) {
               aL.cb = (boolean)$np_XAIXIi[0];
               aL.cc = (boolean)$np_XAIXIi[0];
            }

            var0.close();
            var1.close();
            return;
         } catch (Exception var5) {
         }
      }

   }

   public static boolean d(int var0) {
      if ($op_v8xdRq != $op_v8xdRq) {
         int var10000 = $op_v8xdRq;
      }

      for(int var1 = $np_XAIXIi[0]; var1 < bO.R.size(); ++var1) {
         cz var2;
         if ((var2 = (cz)bO.R.elementAt(var1)) != null && var2.a.L == var0) {
            return (boolean)$np_XAIXIi[1];
         }
      }

      return (boolean)$np_XAIXIi[0];
   }
}
