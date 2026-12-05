public final class au extends an {
   private ct[] c;
   private aQ a;
   private int ce;
   private ct w;
   private long aq;
   private boolean bg;
   private boolean j;
   private int cf;
   private int bX;
   private int bW;
   // $FF: synthetic field
   private static String $s_bifrYU;
   // $FF: synthetic field
   private static int[] $np_VMVIKN;
   private int[] O;
   // $FF: synthetic field
   private static int $op_EyHHf3;

   public au() {
      int[] var10001 = new int[$np_VMVIKN[0]];
      var10001[$np_VMVIKN[1]] = $np_VMVIKN[2];
      var10001[$np_VMVIKN[3]] = $np_VMVIKN[4];
      this.O = var10001;
      this.w = new ct();
      this.aq = 0L;
      this.j = (boolean)$np_VMVIKN[1];
      this.bg = (boolean)$np_VMVIKN[3];
      this.bW = $np_VMVIKN[1];
      this.bX = $np_VMVIKN[1];
      this.ce = $np_VMVIKN[1];
      this.cf = $np_VMVIKN[5];
   }

   static {
      $init_K6Qq30();
      $npi_z4HMNe();
   }

   private void a(ct var1, aQ var2, boolean var3) {
      if ($op_EyHHf3 != $op_EyHHf3) {
         int var10000 = $op_EyHHf3;
      }

      if (var1.size() != 0) {
         this.j = var3;
         if (!var3) {
            ct var4 = var1;
            int var5 = var1.size();

            for(int var6 = $np_VMVIKN[1]; var6 < var5 - $np_VMVIKN[3]; ++var6) {
               aQ var7 = (aQ)var4.elementAt(var6);

               for(int var8 = var6 + $np_VMVIKN[3]; var8 < var5; ++var8) {
                  aQ var9 = (aQ)var4.elementAt(var8);
                  if (var7.E > var9.E) {
                     var4.setElementAt(var7, var8);
                     var4.setElementAt(var9, var6);
                     var7 = var9;
                  }
               }
            }
         }

         this.w = var1;
         this.a = var2;
         this.c = new ct[var1.size()];

         for(int var33 = $np_VMVIKN[1]; var33 < this.c.length; ++var33) {
            this.c[var33] = new ct();
         }

         var2.o = (byte)$np_VMVIKN[8];
         this.c[$np_VMVIKN[1]].addElement(var2);
         int var34 = $np_VMVIKN[8];

         for(int var10 = $np_VMVIKN[1]; var10 < var1.size(); ++var10) {
            int var11 = var2.E;
            int var17 = var2.bR;
            if (var3 && var34 != $np_VMVIKN[8]) {
               aQ var15;
               var11 = (var15 = (aQ)var1.elementAt(var34)).E;
               var17 = var15.bR;
            }

            if (var3) {
               ++var34;
            } else {
               ct var23 = var1;
               int var24 = $np_VMVIKN[1];

               for(int var27 = $np_VMVIKN[1]; var27 < var23.size(); ++var27) {
                  if (((aQ)var23.elementAt(var27)).a == $np_VMVIKN[8]) {
                     ++var24;
                  }
               }

               int var19;
               if (var24 != 0) {
                  var24 = cv.A(var24);
                  int var28 = $np_VMVIKN[1];
                  int var18 = $np_VMVIKN[1];

                  while(true) {
                     if (var18 >= var23.size()) {
                        var19 = $np_VMVIKN[8];
                        break;
                     }

                     aQ var20;
                     if ((var20 = (aQ)var23.elementAt(var18)).a == $np_VMVIKN[8]) {
                        if (var24 == var28) {
                           var20.a = (short)$np_VMVIKN[1];
                           var19 = var18;
                           break;
                        }

                        ++var28;
                     }

                     ++var18;
                  }
               } else {
                  var19 = $np_VMVIKN[8];
               }

               var34 = var19;
            }

            int var26 = this.c[var34].size() - $np_VMVIKN[3];
            aQ var46;
            int var45 = cv.g((var46 = (aQ)var1.elementAt(var34)).E - var11, -(var46.bR - var17));
            int var31 = cv.A($np_VMVIKN[9]) + $np_VMVIKN[10];
            int var12 = $np_VMVIKN[1];

            while(true) {
               int var16 = $np_VMVIKN[1];
               if (var12 != 0) {
                  var16 = var45 - $np_VMVIKN[11] + cv.A($np_VMVIKN[10]);
               }

               var16 = cv.z(var16);
               int var13 = var31 * var12 * cv.y(var16) >> $np_VMVIKN[10];
               int var14 = -(var31 * var12 * cv.x(var16)) >> $np_VMVIKN[10];
               aQ var21 = new aQ(var11 + var13, var17 + var14, var26++);
               this.c[var34].addElement(var21);
               if (cv.a(var11, var17, var11 + var13, var17 + var14) >= cv.a(var11, var17, var46.E, var46.bR) - $np_VMVIKN[12]) {
                  break;
               }

               ++var12;
            }
         }

         for(int var35 = $np_VMVIKN[1]; var35 < this.c.length; ++var35) {
            int var36 = this.c[var35].size();
            aQ var44;
            (var44 = (aQ)var1.elementAt(var35)).o = (byte)(this.c[var35].size() - $np_VMVIKN[3]);
            var44.a = (short)$np_VMVIKN[8];
            aQ var40;
            (var40 = new aQ(var44.E, var44.bR, var44.o)).a = (short)$np_VMVIKN[8];
            this.c[var35].addElement(var40);

            for(int var29 = $np_VMVIKN[3]; var29 < var36; ++var29) {
               aQ var30 = (aQ)this.c[var35].elementAt(var29);
               int var32 = cv.A($np_VMVIKN[0]);

               for(int var37 = $np_VMVIKN[1]; var37 < var32; ++var37) {
                  int var42 = $np_VMVIKN[13] + cv.A($np_VMVIKN[13]);
                  int var38;
                  int var39 = (var38 = $np_VMVIKN[11] + cv.A($np_VMVIKN[10])) * cv.y(cv.z(var42)) >> $np_VMVIKN[10];
                  var42 = -(var38 * cv.x(cv.z(var42))) >> $np_VMVIKN[10];
                  (var2 = new aQ(var30.E + var39, var30.bR + var42, var29)).a = (short)$np_VMVIKN[1];
                  this.c[var35].addElement(var2);
               }
            }
         }
      }

   }

   // $FF: synthetic method
   private static void $init_K6Qq30() {
      if ($op_EyHHf3 != $op_EyHHf3) {
         int var10000 = $op_EyHHf3;
      }

      $s_bifrYU = $d_rxt3XfDG(new byte[]{15, 37, -10, -35, -42, -53, 53, -39, -128, -123, 63, -37, 93, -4, 44, -34, -33, -11, 7, 3, -40, 109, -89, -32, 23, -68, 35, 76, 17, 104, 95, -114, -81, -31, 86, 51, 54, 37, 86, 56, 39, -31, -112, 127, -126, 32, -113, 126, 127, 90, 102, 99, 70, 45, -59, 73, 48, 87, -125, -20, 113, 29, -1, 46, 79, -89, -6, -109, -106, 11, -10, 25, 64, 0, -49, -88, 55});
   }

   // $FF: synthetic method
   private static void $npi_z4HMNe() {
      if ($op_EyHHf3 != $op_EyHHf3) {
         int var10000 = $op_EyHHf3;
      }

      String var0 = $s_bifrYU;
      int var1 = var0.length() / 4;
      $np_VMVIKN = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_VMVIKN[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void bM() {
      if ($op_EyHHf3 != $op_EyHHf3) {
         int var10000 = $op_EyHHf3;
      }

      if (this.a == null) {
         an.n.addElement(this);
      } else {
         try {
            if (a.f % $np_VMVIKN[0] == $np_VMVIKN[3]) {
               this.a.o = (byte)$np_VMVIKN[8];
               this.a.a = (short)$np_VMVIKN[8];

               for(int var1 = $np_VMVIKN[1]; var1 < this.w.size(); ++var1) {
                  aQ var2;
                  (var2 = (aQ)this.w.elementAt(var1)).a = (short)$np_VMVIKN[8];
                  var2.o = (byte)$np_VMVIKN[8];
               }

               if (this.j && this.bg && this.w.size() > $np_VMVIKN[3] && System.currentTimeMillis() / 10L - this.aq > 30L) {
                  this.aq = System.currentTimeMillis() / 10L;
                  this.a = (aQ)this.w.elementAt($np_VMVIKN[1]);
                  this.w.removeElementAt($np_VMVIKN[1]);
               }

               this.a(this.w, this.a, this.j);
               if (this.bW > $np_VMVIKN[14]) {
                  this.cf = $np_VMVIKN[5];
                  an.j.removeElement(this);
               }

               this.bW += $np_VMVIKN[3];
            }
         } catch (Exception var3) {
            var3.printStackTrace();
         }
      }
   }

   public static void a(ct var0, aQ var1, boolean var2, int var3) {
      if ($op_EyHHf3 != $op_EyHHf3) {
         int var10000 = $op_EyHHf3;
      }

      au var4;
      (var4 = new au()).O[$np_VMVIKN[3]] = var3;

      for(int var6 = $np_VMVIKN[1]; var6 < var0.size(); ++var6) {
         aQ var5;
         if ((var5 = (aQ)var0.elementAt(var6)) != null && (cv.k(var5.E - var1.E) >= $np_VMVIKN[6] || cv.k(var5.bR - var1.bR) >= $np_VMVIKN[7])) {
            var0.removeElementAt(var6);
         }
      }

      var4.a(var0, var1, (boolean)$np_VMVIKN[3]);
      an.j.addElement(var4);
   }

   // $FF: synthetic method
   private static String $d_rxt3XfDG(byte[] var0) {
      if ($op_EyHHf3 != $op_EyHHf3) {
         int var10000 = $op_EyHHf3;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-39, -112, 124, -42, -1, -82, 36, 125, 34, -55, -72, -54, 0, 95, 119, 29};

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

   public final void a(aK var1) {
      if ($op_EyHHf3 != $op_EyHHf3) {
         int var10000 = $op_EyHHf3;
      }

      this.ce = $np_VMVIKN[1];
      this.bX += $np_VMVIKN[3];
      if (this.bX >= $np_VMVIKN[15]) {
         this.bX = $np_VMVIKN[1];
      }

      if (this.c != null) {
         for(int var2 = $np_VMVIKN[1]; var2 < this.c.length; ++var2) {
            for(int var3 = $np_VMVIKN[1]; var3 < this.c[var2].size(); ++var3) {
               aQ var4;
               if ((var4 = (aQ)this.c[var2].elementAt(var3)).o >= 0 && var4.o < this.c[var2].size()) {
                  aQ var5 = (aQ)this.c[var2].elementAt(var4.o);
                  if (a.b(var4.E, var4.bR) && a.b(var5.E, var5.bR)) {
                     var1.v(this.O[$np_VMVIKN[1]]);
                     var1.d(var4.E, var4.bR, var5.E, var5.bR);
                     if (var4.a == $np_VMVIKN[8]) {
                        var1.v(this.O[$np_VMVIKN[3]]);
                        var1.d(var4.E - $np_VMVIKN[3], var4.bR, var5.E - $np_VMVIKN[3], var5.bR);
                        if (this.j && this.bg) {
                           var1.d(var4.E + $np_VMVIKN[3], var4.bR, var5.E + $np_VMVIKN[3], var5.bR);
                        }
                     }
                  }

                  if (this.j && this.bg) {
                     this.ce += $np_VMVIKN[3];
                     if (this.ce >= this.cf) {
                        this.cf += $np_VMVIKN[5];
                        return;
                     }
                  }
               }
            }

            aQ var6;
            aQ var7 = var6 = (aQ)this.w.elementAt(var2);
            var7.l = (byte)(var7.l + $np_VMVIKN[3]);
            if (var6.l >= $np_VMVIKN[15]) {
               var6.l = (byte)$np_VMVIKN[1];
            }
         }
      }

   }
}
