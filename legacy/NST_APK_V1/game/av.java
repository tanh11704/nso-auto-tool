public final class av extends ao {
   private int cf;
   private aR a;
   private int[] J;
   // $FF: synthetic field
   private static int $op_9D9nmp;
   private boolean be;
   private boolean j;
   private cu[] c;
   private cu x;
   // $FF: synthetic field
   private static String $s_6dg2yg;
   private int bX;
   // $FF: synthetic field
   private static int[] $np_5dFZk0;
   private long ap;
   private int ce;
   private int bW;

   public av() {
      int[] var10001 = new int[$np_5dFZk0[0]];
      var10001[$np_5dFZk0[1]] = $np_5dFZk0[2];
      var10001[$np_5dFZk0[3]] = $np_5dFZk0[4];
      this.J = var10001;
      this.x = new cu();
      this.ap = 0L;
      this.j = (boolean)$np_5dFZk0[1];
      this.be = (boolean)$np_5dFZk0[3];
      this.bW = $np_5dFZk0[1];
      this.bX = $np_5dFZk0[1];
      this.ce = $np_5dFZk0[1];
      this.cf = $np_5dFZk0[5];
   }

   static {
      $init_PCphNV();
      $npi_viRrds();
   }

   public final void bN() {
      if ($op_9D9nmp != $op_9D9nmp) {
         int var10000 = $op_9D9nmp;
      }

      if (this.a == null) {
         ao.o.addElement(this);
      } else {
         try {
            if (a.f % $np_5dFZk0[0] == $np_5dFZk0[3]) {
               this.a.o = (byte)$np_5dFZk0[8];
               this.a.a = (short)$np_5dFZk0[8];

               for(int var1 = $np_5dFZk0[1]; var1 < this.x.size(); ++var1) {
                  aR var2;
                  (var2 = (aR)this.x.elementAt(var1)).a = (short)$np_5dFZk0[8];
                  var2.o = (byte)$np_5dFZk0[8];
               }

               if (this.j && this.be && this.x.size() > $np_5dFZk0[3] && System.currentTimeMillis() / 10L - this.ap > 30L) {
                  this.ap = System.currentTimeMillis() / 10L;
                  this.a = (aR)this.x.elementAt($np_5dFZk0[1]);
                  this.x.removeElementAt($np_5dFZk0[1]);
               }

               this.a(this.x, this.a, this.j);
               if (this.bW > $np_5dFZk0[14]) {
                  this.cf = $np_5dFZk0[5];
                  ao.k.removeElement(this);
               }

               this.bW += $np_5dFZk0[3];
            }
         } catch (Exception var3) {
            var3.printStackTrace();
         }
      }
   }

   public static void a(cu var0, aR var1, boolean var2, int var3) {
      if ($op_9D9nmp != $op_9D9nmp) {
         int var10000 = $op_9D9nmp;
      }

      av var4;
      (var4 = new av()).J[$np_5dFZk0[3]] = var3;

      for(int var6 = $np_5dFZk0[1]; var6 < var0.size(); ++var6) {
         aR var5;
         if ((var5 = (aR)var0.elementAt(var6)) != null && (cw.k(var5.E - var1.E) >= $np_5dFZk0[6] || cw.k(var5.bR - var1.bR) >= $np_5dFZk0[7])) {
            var0.removeElementAt(var6);
         }
      }

      var4.a(var0, var1, (boolean)$np_5dFZk0[3]);
      ao.k.addElement(var4);
   }

   private void a(cu var1, aR var2, boolean var3) {
      if ($op_9D9nmp != $op_9D9nmp) {
         int var10000 = $op_9D9nmp;
      }

      if (var1.size() != 0) {
         this.j = var3;
         if (!var3) {
            cu var4 = var1;
            int var5 = var1.size();

            for(int var6 = $np_5dFZk0[1]; var6 < var5 - $np_5dFZk0[3]; ++var6) {
               aR var7 = (aR)var4.elementAt(var6);

               for(int var8 = var6 + $np_5dFZk0[3]; var8 < var5; ++var8) {
                  aR var9 = (aR)var4.elementAt(var8);
                  if (var7.E > var9.E) {
                     var4.setElementAt(var7, var8);
                     var4.setElementAt(var9, var6);
                     var7 = var9;
                  }
               }
            }
         }

         this.x = var1;
         this.a = var2;
         this.c = new cu[var1.size()];

         for(int var33 = $np_5dFZk0[1]; var33 < this.c.length; ++var33) {
            this.c[var33] = new cu();
         }

         var2.o = (byte)$np_5dFZk0[8];
         this.c[$np_5dFZk0[1]].addElement(var2);
         int var34 = $np_5dFZk0[8];

         for(int var10 = $np_5dFZk0[1]; var10 < var1.size(); ++var10) {
            int var11 = var2.E;
            int var17 = var2.bR;
            if (var3 && var34 != $np_5dFZk0[8]) {
               aR var15;
               var11 = (var15 = (aR)var1.elementAt(var34)).E;
               var17 = var15.bR;
            }

            if (var3) {
               ++var34;
            } else {
               cu var23 = var1;
               int var24 = $np_5dFZk0[1];

               for(int var27 = $np_5dFZk0[1]; var27 < var23.size(); ++var27) {
                  if (((aR)var23.elementAt(var27)).a == $np_5dFZk0[8]) {
                     ++var24;
                  }
               }

               int var19;
               if (var24 != 0) {
                  var24 = cw.A(var24);
                  int var28 = $np_5dFZk0[1];
                  int var18 = $np_5dFZk0[1];

                  while(true) {
                     if (var18 >= var23.size()) {
                        var19 = $np_5dFZk0[8];
                        break;
                     }

                     aR var20;
                     if ((var20 = (aR)var23.elementAt(var18)).a == $np_5dFZk0[8]) {
                        if (var24 == var28) {
                           var20.a = (short)$np_5dFZk0[1];
                           var19 = var18;
                           break;
                        }

                        ++var28;
                     }

                     ++var18;
                  }
               } else {
                  var19 = $np_5dFZk0[8];
               }

               var34 = var19;
            }

            int var26 = this.c[var34].size() - $np_5dFZk0[3];
            aR var46;
            int var45 = cw.g((var46 = (aR)var1.elementAt(var34)).E - var11, -(var46.bR - var17));
            int var31 = cw.A($np_5dFZk0[9]) + $np_5dFZk0[10];
            int var12 = $np_5dFZk0[1];

            while(true) {
               int var16 = $np_5dFZk0[1];
               if (var12 != 0) {
                  var16 = var45 - $np_5dFZk0[11] + cw.A($np_5dFZk0[10]);
               }

               var16 = cw.z(var16);
               int var13 = var31 * var12 * cw.y(var16) >> $np_5dFZk0[10];
               int var14 = -(var31 * var12 * cw.x(var16)) >> $np_5dFZk0[10];
               aR var21 = new aR(var11 + var13, var17 + var14, var26++);
               this.c[var34].addElement(var21);
               if (cw.a(var11, var17, var11 + var13, var17 + var14) >= cw.a(var11, var17, var46.E, var46.bR) - $np_5dFZk0[12]) {
                  break;
               }

               ++var12;
            }
         }

         for(int var35 = $np_5dFZk0[1]; var35 < this.c.length; ++var35) {
            int var36 = this.c[var35].size();
            aR var44;
            (var44 = (aR)var1.elementAt(var35)).o = (byte)(this.c[var35].size() - $np_5dFZk0[3]);
            var44.a = (short)$np_5dFZk0[8];
            aR var40;
            (var40 = new aR(var44.E, var44.bR, var44.o)).a = (short)$np_5dFZk0[8];
            this.c[var35].addElement(var40);

            for(int var29 = $np_5dFZk0[3]; var29 < var36; ++var29) {
               aR var30 = (aR)this.c[var35].elementAt(var29);
               int var32 = cw.A($np_5dFZk0[0]);

               for(int var37 = $np_5dFZk0[1]; var37 < var32; ++var37) {
                  int var42 = $np_5dFZk0[13] + cw.A($np_5dFZk0[13]);
                  int var38;
                  int var39 = (var38 = $np_5dFZk0[11] + cw.A($np_5dFZk0[10])) * cw.y(cw.z(var42)) >> $np_5dFZk0[10];
                  var42 = -(var38 * cw.x(cw.z(var42))) >> $np_5dFZk0[10];
                  (var2 = new aR(var30.E + var39, var30.bR + var42, var29)).a = (short)$np_5dFZk0[1];
                  this.c[var35].addElement(var2);
               }
            }
         }
      }

   }

   // $FF: synthetic method
   private static String $d_kLN2rO58(byte[] var0) {
      if ($op_9D9nmp != $op_9D9nmp) {
         int var10000 = $op_9D9nmp;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-59, -116, 73, -119, -86, 17, -2, -24, -74, 117, -99, -79, 60, 56, 39, -52};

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
   private static void $npi_viRrds() {
      if ($op_9D9nmp != $op_9D9nmp) {
         int var10000 = $op_9D9nmp;
      }

      String var0 = $s_6dg2yg;
      int var1 = var0.length() / 4;
      $np_5dFZk0 = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_5dFZk0[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   // $FF: synthetic method
   private static void $init_PCphNV() {
      if ($op_9D9nmp != $op_9D9nmp) {
         int var10000 = $op_9D9nmp;
      }

      $s_6dg2yg = $d_kLN2rO58(new byte[]{76, 28, -33, 26, 82, -82, -120, 25, 111, 4, -82, 62, -116, 117, 67, 51, -100, -52, 44, -56, -92, 84, -26, 30, -16, 61, -70, 43, -72, 97, -80, 99, -20, -64, 127, -8, -78, 92, 23, -10, -64, 104, 55, -102, 43, -103, 96, -109, 60, 123, 79, -88, -62, 84, 120, -119, -33, -42, 26, -117, -40, 114, 16, -61, 12, -98, 43, 88, 18, 110, -73, -39, -81, -119, 30, -88, 55});
   }

   public final void a(aL var1) {
      if ($op_9D9nmp != $op_9D9nmp) {
         int var10000 = $op_9D9nmp;
      }

      this.ce = $np_5dFZk0[1];
      this.bX += $np_5dFZk0[3];
      if (this.bX >= $np_5dFZk0[15]) {
         this.bX = $np_5dFZk0[1];
      }

      if (this.c != null) {
         for(int var2 = $np_5dFZk0[1]; var2 < this.c.length; ++var2) {
            for(int var3 = $np_5dFZk0[1]; var3 < this.c[var2].size(); ++var3) {
               aR var4;
               if ((var4 = (aR)this.c[var2].elementAt(var3)).o >= 0 && var4.o < this.c[var2].size()) {
                  aR var5 = (aR)this.c[var2].elementAt(var4.o);
                  if (a.b(var4.E, var4.bR) && a.b(var5.E, var5.bR)) {
                     var1.u(this.J[$np_5dFZk0[1]]);
                     var1.d(var4.E, var4.bR, var5.E, var5.bR);
                     if (var4.a == $np_5dFZk0[8]) {
                        var1.u(this.J[$np_5dFZk0[3]]);
                        var1.d(var4.E - $np_5dFZk0[3], var4.bR, var5.E - $np_5dFZk0[3], var5.bR);
                        if (this.j && this.be) {
                           var1.d(var4.E + $np_5dFZk0[3], var4.bR, var5.E + $np_5dFZk0[3], var5.bR);
                        }
                     }
                  }

                  if (this.j && this.be) {
                     this.ce += $np_5dFZk0[3];
                     if (this.ce >= this.cf) {
                        this.cf += $np_5dFZk0[5];
                        return;
                     }
                  }
               }
            }

            aR var6;
            aR var7 = var6 = (aR)this.x.elementAt(var2);
            var7.l = (byte)(var7.l + $np_5dFZk0[3]);
            if (var6.l >= $np_5dFZk0[15]) {
               var6.l = (byte)$np_5dFZk0[1];
            }
         }
      }

   }
}
