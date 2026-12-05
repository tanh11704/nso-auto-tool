public class bz implements Runnable {
   // $FF: synthetic field
   private static String $s_QKZUUd;
   // $FF: synthetic field
   private static String $s_4Xl3J7;
   // $FF: synthetic field
   private static String $s_8jNH7N;
   // $FF: synthetic field
   private static String $s_giL8sG;
   // $FF: synthetic field
   private static String $s_iD2BFb;
   // $FF: synthetic field
   private static String $s_QW0Pha;
   // $FF: synthetic field
   private static String $s_914UsM;
   // $FF: synthetic field
   private static String $s_zL6FYR;
   // $FF: synthetic field
   private static String $s_yvAUFr;
   // $FF: synthetic field
   private static String $s_EcOvrS;
   // $FF: synthetic field
   private static String $s_IUahbY;
   // $FF: synthetic field
   private static String $s_FWRYr8;
   // $FF: synthetic field
   private static String $s_Zy8g6h;
   // $FF: synthetic field
   private static String $s_WzKQaf;
   // $FF: synthetic field
   private static String $s_u9ZBba;
   // $FF: synthetic field
   private static String $s_agdOzv;
   // $FF: synthetic field
   private static String $s_go3Nw6;
   // $FF: synthetic field
   private static String $s_38uYaB;
   // $FF: synthetic field
   private static int[] $np_dGqDOU;
   // $FF: synthetic field
   private static String $s_ePZJOQ;
   // $FF: synthetic field
   private static String $s_lk3pgs;
   // $FF: synthetic field
   private static String $s_pKzkiA;
   // $FF: synthetic field
   private static String $s_QnqnuK;
   // $FF: synthetic field
   private static String $s_oHObzm;
   // $FF: synthetic field
   private static String $s_yst1vX;
   public static boolean cu;
   // $FF: synthetic field
   private static String $s_gwBFc3;
   // $FF: synthetic field
   private static String $s_Ubbnro;
   // $FF: synthetic field
   private static String $s_4vPlHU;
   // $FF: synthetic field
   private static int $op_lTm7FN;
   // $FF: synthetic field
   private static String $s_f7i7uz;
   // $FF: synthetic field
   private static String $s_h1qotf;
   // $FF: synthetic field
   private static String $s_Hr3JRq;
   // $FF: synthetic field
   private static String $s_Od2GEh;
   // $FF: synthetic field
   private static String $s_azk9if;
   // $FF: synthetic field
   private static String $s_s95jox;
   // $FF: synthetic field
   private static String $s_Ifw1WI;
   // $FF: synthetic field
   private static String $s_aJc4SA;
   public static volatile boolean cw;
   // $FF: synthetic field
   private static String $s_8FjN1U;
   // $FF: synthetic field
   private static String $s_VdXKyS;
   // $FF: synthetic field
   private static String $s_a4y6dc;
   // $FF: synthetic field
   private static String $s_a2T9T1;
   public static volatile boolean cx;
   public static volatile boolean cv;
   // $FF: synthetic field
   private static String $s_SYe02H;
   // $FF: synthetic field
   private static String $s_13BYoU;
   // $FF: synthetic field
   private static String $s_wuFh6E;
   // $FF: synthetic field
   private static String $s_3UVcph;
   // $FF: synthetic field
   private static String $s_eQaWB9;
   // $FF: synthetic field
   private static String $s_xxNy3x;
   // $FF: synthetic field
   private static String $s_stSSUO;
   // $FF: synthetic field
   private static String $s_yCAeSs;
   // $FF: synthetic field
   private static String $s_rJc5v6;
   // $FF: synthetic field
   private static String $s_q7OqdU;

   static {
      $init_HijhIJ();
      $npi_2cJIfD();
      cu = (boolean)$np_dGqDOU[1];
      cv = (boolean)$np_dGqDOU[1];
      cw = (boolean)$np_dGqDOU[1];
      cx = (boolean)$np_dGqDOU[1];
   }

   public static void cO() {
      if ($op_lTm7FN != $op_lTm7FN) {
         int var10000 = $op_lTm7FN;
      }

      cq.ap($s_a2T9T1 + cu);
      bA.az();
      cw = (boolean)$np_dGqDOU[0];
      a.C = $np_dGqDOU[1];
      a.j();
      a.k();
      bA.cR();
      u.al();
   }

   private static boolean a(int var0, int var1, long var2) {
      if ($op_lTm7FN != $op_lTm7FN) {
         int var10000 = $op_lTm7FN;
      }

      long var4 = System.currentTimeMillis() + var2;
      int var6 = $np_dGqDOU[1];

      while(bA.t(var0) == var1) {
         if (Thread.currentThread().isInterrupted()) {
            return (boolean)$np_dGqDOU[1];
         }

         if (!bA.aE() || cw || cx || cv || a.C > 0) {
            return (boolean)$np_dGqDOU[1];
         }

         if (bC.a().aF()) {
            var6 = $np_dGqDOU[0];
         } else if (var6 != 0) {
            return (boolean)$np_dGqDOU[1];
         }

         long var7;
         if ((var7 = var4 - System.currentTimeMillis()) <= 0L) {
            return (boolean)$np_dGqDOU[1];
         }

         bA.e(var7 < 200L ? var7 : 200L);
      }

      return (boolean)$np_dGqDOU[0];
   }

   public static void K() {
      if ($op_lTm7FN != $op_lTm7FN) {
         int var10000 = $op_lTm7FN;
      }

      if (cw) {
         cq.ap($s_giL8sG);
      } else if (cx) {
         cq.ap($s_yst1vX);
      } else {
         if (a.a != a.a) {
            a.a.d();
         }

         if (bA.aD()) {
            cq.ap($s_3UVcph);
         } else {
            cq.ap($s_Zy8g6h);
            X.bF();
            u.al();
         }
      }
   }

   private void cN() {
      if ($op_lTm7FN != $op_lTm7FN) {
         int var10000 = $op_lTm7FN;
      }

      int var1 = $np_dGqDOU[1];

      int var2;
      do {
         int var3 = $np_dGqDOU[1];
         var2 = $np_dGqDOU[1];
         int var4 = bA.t($np_dGqDOU[0]);

         try {
            a.j();
            a.f($s_8FjN1U);
            bC.a().cT();
            int var5 = cu.f($np_dGqDOU[2], $np_dGqDOU[3]) + var1;
            var1 = $np_dGqDOU[1];
            if (a.C > var5) {
               var5 = a.C;
            }

            a.C = $np_dGqDOU[1];
            X.g(var5);
            cq.ap($s_aJc4SA + var5 + $s_eQaWB9);
            y.b((long)var5 * 1000L);
            if (cw || cx || !bA.aE()) {
               continue;
            }

            if (a.C > 0) {
               cq.ap($s_u9ZBba);
               continue;
            }

            if (bA.t($np_dGqDOU[0]) != var4) {
               if (bC.a().aF()) {
                  cq.ap($s_a4y6dc);
                  var2 = $np_dGqDOU[0];
                  continue;
               }

               cq.ap($s_Od2GEh);
               a.a.d();
            }

            cq.ap($s_q7OqdU);
            a.a($np_dGqDOU[4]);
            cq.ap($s_iD2BFb);
            int var6 = bA.t($np_dGqDOU[1]);
            bJ.a().b(bV.L, bV.o, $s_go3Nw6);
            cq.ap($s_FWRYr8);
            long var7 = System.currentTimeMillis();
            boolean var9 = a($np_dGqDOU[1], var6, 25000L);
            cq.ap($s_stSSUO + (var9 ? $s_Ifw1WI : $s_QW0Pha) + (System.currentTimeMillis() - var7) + "ms");
            if (cv) {
               cq.ap($s_lk3pgs);
               return;
            }

            if (a.C <= 0) {
               if (!var9) {
                  cq.ap($s_SYe02H);
               } else if (bC.a().aF()) {
                  int var10 = bA.t($np_dGqDOU[0]);
                  cq.ap($s_38uYaB);
                  bJ.a().J(bU.hz);
                  cq.ap($s_rJc5v6);
                  long var11 = System.currentTimeMillis();
                  var2 = a($np_dGqDOU[0], var10, 5000L) && bC.a().aF() ? $np_dGqDOU[0] : $np_dGqDOU[1];
                  cq.ap($s_oHObzm + var2 + $s_f7i7uz + (System.currentTimeMillis() - var11) + "ms");
               } else {
                  cq.ap($s_IUahbY);
               }
            } else {
               cq.ap($s_h1qotf + a.C + $s_QnqnuK);
            }
         } catch (Exception var13) {
            var3 = $np_dGqDOU[0];
            cq.ap($s_Ubbnro + var13.getMessage());
            var13.printStackTrace();
            if (var13.getMessage() != null) {
               a.b($s_ePZJOQ + var13.getMessage());
            }
         }

         if (cu && a.a != bO.b && (var3 == 0 && a.b != null ? $np_dGqDOU[1] : $np_dGqDOU[0]) != 0) {
            var1 = $np_dGqDOU[4];
            cq.ap($s_zL6FYR);
            X.b($np_dGqDOU[4], (boolean)$np_dGqDOU[0]);
         }

         cq.ap($s_gwBFc3 + cu + $s_xxNy3x + var2);
      } while(bA.a(Thread.currentThread(), (boolean)var2));

   }

   private static String t() {
      if ($op_lTm7FN != $op_lTm7FN) {
         int var10000 = $op_lTm7FN;
      }

      if (cw) {
         return $s_VdXKyS;
      } else if (cv) {
         return $s_agdOzv;
      } else if (a.a == bO.b) {
         return $s_s95jox;
      } else {
         return a.C > 0 ? $s_EcOvrS : $s_4Xl3J7;
      }
   }

   // $FF: synthetic method
   private static void $init_HijhIJ() {
      if ($op_lTm7FN != $op_lTm7FN) {
         int var10000 = $op_lTm7FN;
      }

      $s_giL8sG = $d_6KzXB4Go(new byte[]{-53, 124, 50, 109, 106, 127, 74, -117, -1, -100, 72, -88, 22, -78, 80, -8, 54, -125, 34, -99, -73, 77, 53, -55, -97, -126, -11, -128, -61, 63, 87, 66, -80, -125, 103, -72, 82, -122, -20, 111});
      $s_yst1vX = $d_6KzXB4Go(new byte[]{-53, 124, 50, 109, 106, 127, 74, -117, -1, -100, 74, -72, 19, -63, 113, -28, 52, -127, 35, -66, -83, 78, 113, -38, -128, -84, -62, -125, -52, 62, 92, 105, 67, -2, 118, -90, 101, 49, -73});
      $s_3UVcph = $d_6KzXB4Go(new byte[]{-53, 124, 50, 109, 106, 127, 74, -117, -1, -100, 106, -85, 42, -73, 7, 57, 60, -122, 53, -124, -88, 76, 113, 26, 35, 1, 114, 98, 91, 2});
      $s_Zy8g6h = $d_6KzXB4Go(new byte[]{-53, 124, 50, 109, 106, 127, 74, -117, -1, -100, 105, -77, 25, -63, 114, -11, -64, -125, 66, -64, 107, 75, -108, 95, -48, -84, -102, -22, -80, 125, 55, -94, -80, 57, -87, 121, 101, -121, -43, -58, -24, 23, -111, -37, -112, 4, 48, 101, -74, 7, -121, -6, 27, -23, -120, -5, -126, -45, -108, -112, -16, 117, 11, -109});
      $s_yCAeSs = $d_6KzXB4Go(new byte[]{-53, 124, 50, 109, 106, 127, 74, -117, -1, -100, 118, -75, 55, -59, 0, -10, 55, -120, 41, -124, -82, 124, 107, -55, -33, 125, -87, 110, 62, -3, -69});
      $s_wuFh6E = $d_6KzXB4Go(new byte[]{16, 92, -46, 90, -118, 38, 111, 98, -11, 72, 0, 39, -26});
      $s_914UsM = $d_6KzXB4Go(new byte[]{16, 87, -34, 68, 102, 29, 117, -117, -127, 71, 0, -128, -68});
      $s_pKzkiA = $d_6KzXB4Go(new byte[]{16, 35, -44, 81, -100, 28, 118, 101, -9, 88, 22, -67, 21, -7, 74, -37});
      $s_QKZUUd = $d_6KzXB4Go(new byte[]{-53, 124, 50, 109, 106, 127, 74, -117, -1, -100, 4, -82, 7, -49, -75, -25, 13, -125, 40, -97, -75, 77, 52, 29, -82, -92});
      $s_13BYoU = $d_6KzXB4Go(new byte[]{16, -106, -48, 80, 24, -13, -80, -71, -115, -33, -125, -28, 7, 28, 7, 120, 123, -19, 46, 64, 66, 69});
      $s_azk9if = $d_6KzXB4Go(new byte[]{16, -106, -38, 78, -97, 29, 42, 59, -34});
      $s_yvAUFr = $d_6KzXB4Go(new byte[]{60, 117, 36, 122, 106, 6, 79, -126, -43, -88, 102, 92, 50, -47, 116, 14, -19, -110, -40, -65, 90, 81, -61, 116});
      $s_Hr3JRq = $d_6KzXB4Go(new byte[]{60, 117, 36, 122, 106, 6, 79, -126, -43, -88, 102, 86, 60, -32, 110, 39, 102});
      $s_8jNH7N = $d_6KzXB4Go(new byte[]{-53, 124, 50, 109, 106, 127, 74, -117, -1, -100, 0, 102, -50, 28, 97, 17, 23, -67, -45, 73, 87, 87, 0, -7, -98, -84, -101, 110, -24, 17, 49, 105, 126, -6, 118, -74, -69, -43, -98, 58, 115, -123});
      $s_WzKQaf = $d_6KzXB4Go(new byte[]{-53, 124, 50, 109, 106, 127, 74, -117, -1, -100, 36, 122, -21, -48, 13, -25, 55, -9, 38, -117, -73, 77, 113, 29, -38, 125, 74, 42, -9, -52, 47, -58, 2, -8, 112, 99, -69, 61, 65});
      $s_8FjN1U = $d_6KzXB4Go(new byte[]{-68, 62, -42, 79, -126, 88, -59, 78, 86, 121, 119, -68, -21, -50, 13, 120, 122, -55, 55, -75, -65});
      $s_aJc4SA = $d_6KzXB4Go(new byte[]{-53, 124, 50, 109, 106, 127, 74, -117, -1, -100, 106, -73, 22, -63, 5, 57, 42, -89});
      $s_eQaWB9 = $d_6KzXB4Go(new byte[]{-29, -114, 31, 74, -118, 27, 108, 98, -122, -100, -103, -118, 72, 115, 7, -14, -55, 94, 51, -101, -51, -72, -78, 100, -19, 105, -11, 104, -20, 30, 55, -92, 115, -126, 101, 115});
      $s_u9ZBba = $d_6KzXB4Go(new byte[]{-53, 124, 50, 109, 106, 127, 74, -117, -1, -100, 122, -76, 28, -56, 113, -22, 63, -120, -25, 92, 121, 62, 113, 109, -13, -17, 83, 52, -19, -52, 49, -73, 71, -8, 112, 121, 103, 91, 27, -36, 82, 34, -34, -102, -32, 103, 85, -41, -114, 76, -121, -21, 8, -21, -100, -8, 56, -54, 85, -57, 58, -54, -94, 0, 45, 82});
      $s_a4y6dc = $d_6KzXB4Go(new byte[]{-53, 124, 50, 109, 106, 127, 74, -117, -1, -100, -103, -118, 72, -125, -75, -29, 99, -34, 40, 73, -78, 73, 62, 18, 98, 120, -101, 100, -19, 23, -123, -67, 19, 68, 116, 121, 101, -65, 66, -76, 41, -32, -123, 8, -68, 35, -24, 84, -100, -2, 68, 74, 89, -42, -47, -4, -61, -95, 36, -59, -124, -84, 99, 35, -62, -50, -125, 17, -54, 59, 98, -83, -14, -118, -38, -87, 93, -121, 0, -38});
      $s_Od2GEh = $d_6KzXB4Go(new byte[]{-53, 124, 50, 109, 106, 127, 74, -117, -1, -100, 30, 83, 60, -45, 97, 31, -64, -16, 68, -55, -70, 8, 56, 14, -33, 107, -11, 101, -29, -74, -11, -69, 127, 46, 100, -82, 126, -125, -58, -51, 82, 57, -35, -102, -31, -97, -31, -103, 34, 64, 117, 41, 15, 105, 76, -38, 48, 12, 0, -88, -5, 126, 37, 23, 17, -85, -92, 16, 27, 60, 82, -35, 85, -126, 62, 59, 93, -124, -78, 95, -75, 78, 39, 85, -16, -119, -85, 40, -110, 112, -45});
      $s_q7OqdU = $d_6KzXB4Go(new byte[]{-53, 124, 50, 109, 106, 127, 74, -117, -1, -100, 26, -76, 29, -50, 14, -10, 60, -123, 41, -122, 117, 54, 127, -16, 120});
      $s_iD2BFb = $d_6KzXB4Go(new byte[]{-53, 124, 50, 109, 106, 127, 74, -117, -1, -100, 17, -76, 20, -59, 7, 43, -10, 72, -11, 99});
      $s_go3Nw6 = $d_6KzXB4Go(new byte[]{34, -104, 2, -113, 72, 76, -4});
      $s_FWRYr8 = $d_6KzXB4Go(new byte[]{-53, 124, 50, 109, 106, 127, 74, -117, -1, -100, 110, -70, 18, -80, -75, -10, 8, -99, 53, 73, -73, 113, 36, 29, 98, -66, -40, 120, 45, -34, 119, 26, -29});
      $s_stSSUO = $d_6KzXB4Go(new byte[]{-53, 124, 50, 109, 106, 127, 74, -117, -1, -100, 26, -77, 42, -78, -75, -19, 9, -13, 51, 73, -63, 118});
      $s_Ifw1WI = $d_6KzXB4Go(new byte[]{-18, -51, -116, 56, 91, 43, 98, 82, 50, -68, 72});
      $s_QW0Pha = $d_6KzXB4Go(new byte[]{59, 118, -76, 37, 101, 127, 33, 83, 115, 49, 68, 119, -21, -61, 13, 120, 123, -39, -25, 38, -128});
      $s_lk3pgs = $d_6KzXB4Go(new byte[]{-53, 124, 50, 109, 106, 127, 74, -117, -1, -100, 23, -78, 40, -53, -75, -26, 1, -123, -25, 92, 69, 8, 21, -114, 13, 54, -57, -116, 27, 98, 62, -75, 66, -123, 85, 56});
      $s_SYe02H = $d_6KzXB4Go(new byte[]{-53, 124, 50, 109, 106, 127, 74, -117, -1, -100, 26, 83, -75, -113, 82, 57, 3, 35, 116, 73, -82, 112, 50, 31, -97, 112, -84, 120, -9, -52, 64, 40, 11, -73, 118, 121, 103, 94, 17, 94, 61, 121, -23, -37, -67, -125, -43, 64, 84, -2, 84, -30, 16, -40, -47, -4, 71, -48, 8, -56, -105, -84, -32, 1, -111, 28, -122, 70});
      $s_38uYaB = $d_6KzXB4Go(new byte[]{-53, 124, 50, 109, 106, 127, 74, -117, -1, -100, 106, -66, 31, -63, 112, -27, -64, -125, 47, -120, -71, 54, 127, -37, -116, -78});
      $s_rJc5v6 = $d_6KzXB4Go(new byte[]{-53, 124, 50, 109, 106, 127, 74, -117, -1, -100, 110, -70, 18, -80, -75, -20, 1, -114, -25, 84, -66, 54, 127, -37, 98, -97});
      $s_oHObzm = $d_6KzXB4Go(new byte[]{-53, 124, 50, 109, 106, 127, 74, -117, -1, -100, 111, -40, 107, -49, -75, -14, 1, -119, 34, -84, -60, -123});
      $s_f7i7uz = $d_6KzXB4Go(new byte[]{16, 35, -42, 68, 91, -79, 57});
      $s_IUahbY = $d_6KzXB4Go(new byte[]{-53, 124, 50, 109, 106, 127, 74, -117, -1, -100, 106, -76, 40, -53, 14, -27, -64, -125, 47, 8, -63, -89, 37, -43, 98, 121, -94, 98, -21, -52, 48, -92, 68, -15, 116, -91, -69, -69, -55, -34, -28, -4, 15});
      $s_h1qotf = $d_6KzXB4Go(new byte[]{-53, 124, 50, 109, 106, 127, 74, -117, -1, -100, 17, -76, 20, -59, 7, 57, 50, -127, 45, -124, -82, 124, 54, 13, 98, -76, -82, 98, -38, 101, 57, -70, 127, -11, 121, -100, -20, 105});
      $s_QnqnuK = $d_6KzXB4Go(new byte[]{-29, -107, 27, -103, -114, 35, 106, 105, 50, 73, 120, -73, 22, -61, 1, 57, 3, -122, 38, -101, -24, -29});
      $s_Ubbnro = $d_6KzXB4Go(new byte[]{-53, 124, 50, 109, 106, 127, 74, -117, -1, -100, 24, -93, 40, -63, 5, -27, 9, -113, 41, 83, 107, -33, -9});
      $s_ePZJOQ = $d_6KzXB4Go(new byte[]{-60, -51, -116, 38, -128, 88, 108, -2, 92, 61, 73, 123, 29, 93, -40, -56, 9, -76, -25, 83, 119});
      $s_zL6FYR = $d_6KzXB4Go(new byte[]{-53, 124, 50, 109, 106, 127, 74, -117, -1, -100, 122, -76, 29, -50, 110, -25, 50, 79, 41, -98, 95, 77, 41, 29, 98, -18, -113, 89, 27, 102, -32, -9, 70, -9, -73, -86, 120, -115, -127, 4, -89, 41, -11, 62});
      $s_gwBFc3 = $d_6KzXB4Go(new byte[]{-53, 124, 50, 109, 106, 127, 74, -117, -1, -100, 17, -76, 28, -52, -75, -10, 8, -127, 36, -126, 65, 8, 58, 28, -122, 119, -102, 104, -20, 30, 55, -92, 115, -126, -86, -124, -25});
      $s_xxNy3x = $d_6KzXB4Go(new byte[]{16, 81, -39, 69, -100, 42, 102, 125, -23, 95, 112, -66, -50, 39, 116});
      $s_a2T9T1 = $d_6KzXB4Go(new byte[]{-53, 124, 50, 109, 106, 127, 74, -117, -1, -100, 104, -88, 22, -78, -75, -15, 61, -11, -25, 92, 107, 113, 36, -19, -37, 121, -86, 100, -19, 30, 62, -90, 76, 46, 96, -72, 110, -8, -75, 51});
      $s_VdXKyS = $d_6KzXB4Go(new byte[]{-51, 67, 50, 107, -102, 123, 66, -117, -43, -69, 17, 113, 110});
      $s_agdOzv = $d_6KzXB4Go(new byte[]{49, 115, 52, 110, 108, 6, 85, 120, -28, -69, 19, 94, -56, -48, 110, 21, -98, 112});
      $s_s95jox = $d_6KzXB4Go(new byte[]{57, 120, 40, 118, 120, 5, 70, -30, -52});
      $s_EcOvrS = $d_6KzXB4Go(new byte[]{51, 127, 56, 109, 127, 7, 88, -117, -15, -82, 24, 72, 39, -3, 99, 5, 45, 27});
      $s_4Xl3J7 = $d_6KzXB4Go(new byte[]{-51, 120, 60, 111, 106, 15, 79, 120, -27, -88, 22, 75, 10, -9});
      $s_4vPlHU = $d_6KzXB4Go(new byte[]{112, -82, 119, -72, 59, -72, 1, -39, 18, -4, -59, 19, -117, 60, -107, 74, -96, 126, -121, 100, -74, -99});
   }

   public void run() {
      if ($op_lTm7FN != $op_lTm7FN) {
         int var10000 = $op_lTm7FN;
      }

      try {
         this.cN();
         return;
      } catch (Throwable var5) {
         cq.ap($s_WzKQaf.concat(String.valueOf(var5)));
      } finally {
         X.y(t());
         cq.ap($s_8jNH7N);
         bA.a(Thread.currentThread(), (boolean)$np_dGqDOU[0]);
         cv = (boolean)$np_dGqDOU[1];
         a.k();
         if (a.a == bO.b) {
            a.j();
         }

      }

   }

   // $FF: synthetic method
   private static void $npi_2cJIfD() {
      if ($op_lTm7FN != $op_lTm7FN) {
         int var10000 = $op_lTm7FN;
      }

      String var0 = $s_4vPlHU;
      int var1 = var0.length() / 4;
      $np_dGqDOU = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_dGqDOU[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public static void cM() {
      if ($op_lTm7FN != $op_lTm7FN) {
         int var10000 = $op_lTm7FN;
      }

      cr.s();
      c.y();
      cq.ap($s_yCAeSs + B.c + $s_wuFh6E + aL.bZ + $s_914UsM + B.aE + $s_pKzkiA + cx);
      if (cx) {
         a.a.p();
      } else if ((B.c == null || !aL.bZ) && !B.aE) {
         a.a.p();
      } else {
         cq.ap($s_QKZUUd + (B.aE ? $s_13BYoU : $s_azk9if));
         X.x(B.aE ? $s_yvAUFr : $s_Hr3JRq);
         K();
      }
   }

   // $FF: synthetic method
   private static String $d_6KzXB4Go(byte[] var0) {
      if ($op_lTm7FN != $op_lTm7FN) {
         int var10000 = $op_lTm7FN;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{52, 77, 32, 68, 41, 120, -127, -85, -38, -87, -18, -96, -68, -50, 91, 38};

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
}
