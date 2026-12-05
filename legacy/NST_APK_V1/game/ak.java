import java.io.ByteArrayInputStream;
import java.io.DataInputStream;

public final class ak {
   private cu t;
   private cu v;
   public byte[] j;
   private boolean bd;
   // $FF: synthetic field
   private static String $s_vgjfqg;
   private cu u;
   private cu p;
   public byte[] h;
   public long ak;
   private aJ[] a;
   public int cd;
   private cu r;
   public cu o = new cu();
   // $FF: synthetic field
   private static String $s_zfUpoI;
   // $FF: synthetic field
   private static int[] $np_qnW1bB;
   public byte i;
   // $FF: synthetic field
   private static String $s_HWIYKZ;
   public byte h;
   private byte e;
   // $FF: synthetic field
   private static String $s_5XMvu7;
   public long aj;
   // $FF: synthetic field
   private static String $s_7oD5Jj;
   private boolean p;
   private byte f;
   public byte[] l;
   // $FF: synthetic field
   private static String $s_y3hJaM;
   public byte[] k;
   public boolean c;
   // $FF: synthetic field
   private static String $s_4TopYm;
   private byte g;
   private cu s;
   private byte[] f;
   // $FF: synthetic field
   private static String $s_gSL3As;
   public boolean e;
   // $FF: synthetic field
   private static String $s_QbkS0v;
   public byte[] d;
   public byte[] g;
   private long al;
   // $FF: synthetic field
   private static String $s_ayYRLa;
   private byte[][] a;
   // $FF: synthetic field
   private static String $s_X00rRu;
   public byte[] i;
   public boolean bc;
   // $FF: synthetic field
   private static int $op_fvMLNx;
   public byte[] e;
   private cu q;
   public short a;
   public byte j;

   public ak(short var1, boolean var2) {
      new cu();
      this.a = new byte[$np_qnW1bB[0]][];
      new cu();
      this.a = (short)$np_qnW1bB[1];
      this.g = (byte)$np_qnW1bB[1];
      this.f = new byte[$np_qnW1bB[0]];
      this.e = (boolean)$np_qnW1bB[1];
      this.p = new cu();
      this.q = new cu();
      this.r = new cu();
      this.s = new cu();
      this.t = new cu();
      this.u = new cu();
      this.v = new cu();
      new cu();
      this.a = var1;
      this.p = var2;
      this.b((byte[])null);
   }

   public ak(short var1, long var2, int var4, boolean var5) {
      new cu();
      this.a = new byte[$np_qnW1bB[0]][];
      new cu();
      this.a = (short)$np_qnW1bB[1];
      this.g = (byte)$np_qnW1bB[1];
      this.f = new byte[$np_qnW1bB[0]];
      this.e = (boolean)$np_qnW1bB[1];
      this.p = new cu();
      this.q = new cu();
      this.r = new cu();
      this.s = new cu();
      this.t = new cu();
      this.u = new cu();
      this.v = new cu();
      new cu();
      this.a = var1;
      this.ak = var2;
      this.cd = var4;
      this.e = var5;
      this.b((byte[])null);
      if (var2 == -1L) {
         this.g = (byte)$np_qnW1bB[4];
      } else if (var2 == 0L) {
         this.g = (byte)$np_qnW1bB[9];
      } else {
         this.ak += System.currentTimeMillis();
         this.g = (byte)$np_qnW1bB[2];
      }
   }

   static {
      $init_76JPxm();
      $npi_QFpAvA();
      new cx();
   }

   private void c(byte[] var1) {
      if ($op_fvMLNx != $op_fvMLNx) {
         int var10000 = $op_fvMLNx;
      }

      if (var1 != null) {
         DataInputStream var2 = null;

         try {
            this.o.removeAllElements();
            this.a = null;
            short var3 = (short)(var2 = new DataInputStream(new ByteArrayInputStream(var1))).readByte();
            this.a = new aJ[var3];

            for(int var4 = $np_qnW1bB[1]; var4 < var3; ++var4) {
               this.a[var4] = new aJ(var2.readUnsignedByte(), var2.readUnsignedByte(), var2.readUnsignedByte(), var2.readUnsignedByte(), var2.readUnsignedByte());
            }

            var3 = var2.readShort();

            for(int var22 = $np_qnW1bB[1]; var22 < var3; ++var22) {
               byte var5 = var2.readByte();
               cu var6 = new cu();
               cu var7 = new cu();

               for(int var8 = $np_qnW1bB[1]; var8 < var5; ++var8) {
                  aH var9;
                  (var9 = new aH(var2.readShort(), var2.readShort(), var2.readByte())).l = var2.readByte();
                  var9.m = var2.readByte();
                  if (var9.m == 0) {
                     var6.addElement(var9);
                  } else {
                     var7.addElement(var9);
                  }
               }

               this.o.addElement(new au(var6, var7));
            }

            short var24 = (short)var2.readUnsignedByte();
            this.e = new byte[var24];
            int var23 = $np_qnW1bB[1];

            for(int var25 = $np_qnW1bB[1]; var25 < var24; ++var25) {
               this.e[var25] = (byte)var2.readShort();
               if (this.p) {
                  if (var23 == $np_qnW1bB[2] && this.e[var25] != $np_qnW1bB[3]) {
                     this.p.addElement(String.valueOf(this.e[var25]));
                  }

                  if (var23 == $np_qnW1bB[4] && this.e[var25] != $np_qnW1bB[3]) {
                     this.q.addElement(String.valueOf(this.e[var25]));
                  }

                  if (var23 == $np_qnW1bB[0] && this.e[var25] != $np_qnW1bB[3]) {
                     this.r.addElement(String.valueOf(this.e[var25]));
                  }

                  if (var23 == $np_qnW1bB[5] && this.e[var25] != $np_qnW1bB[3]) {
                     this.s.addElement(String.valueOf(this.e[var25]));
                  }

                  if (var23 == $np_qnW1bB[6] && this.e[var25] != $np_qnW1bB[3]) {
                     this.t.addElement(String.valueOf(this.e[var25]));
                  }

                  if (var23 == $np_qnW1bB[7] && this.e[var25] != $np_qnW1bB[3]) {
                     this.u.addElement(String.valueOf(this.e[var25]));
                  }

                  if (var23 == $np_qnW1bB[8] && this.e[var25] != $np_qnW1bB[3]) {
                     this.v.addElement(String.valueOf(this.e[var25]));
                  }

                  if (this.e[var25] == $np_qnW1bB[3]) {
                     ++var23;
                  }
               }
            }

            if (this.p) {
               this.h = this.e[$np_qnW1bB[1]];
               this.i = this.e[$np_qnW1bB[2]];
               this.j = this.e[$np_qnW1bB[4]];
               this.k = a(this.p);
               this.g = a(this.q);
               this.h = a(this.r);
               this.i = a(this.s);
               this.j = a(this.t);
               this.d = a(this.u);
               if (this.d == null || this.d.length == 0) {
                  this.d = new byte[this.h];
               }

               this.l = a(this.v);
               if (this.l == null || this.l.length == 0) {
                  this.l = new byte[this.h];
               }

               this.p.removeAllElements();
               this.q.removeAllElements();
               this.r.removeAllElements();
               this.s.removeAllElements();
               this.t.removeAllElements();
               this.u.removeAllElements();
               this.v.removeAllElements();
            }

            var2.readByte();
            byte var29 = var2.readByte();
            this.a[$np_qnW1bB[1]] = new byte[var29];

            for(int var26 = $np_qnW1bB[1]; var26 < var29; ++var26) {
               this.a[$np_qnW1bB[1]][var26] = var2.readByte();
            }

            var29 = var2.readByte();
            this.a[$np_qnW1bB[9]] = new byte[var29];

            for(int var27 = $np_qnW1bB[1]; var27 < var29; ++var27) {
               this.a[$np_qnW1bB[9]][var27] = var2.readByte();
            }

            var29 = var2.readByte();
            this.a[$np_qnW1bB[4]] = new byte[var29];

            for(int var28 = $np_qnW1bB[1]; var28 < var29; ++var28) {
               this.a[$np_qnW1bB[4]][var28] = var2.readByte();
            }

            this.c = (boolean)$np_qnW1bB[9];

            try {
               this.f[$np_qnW1bB[1]] = (byte)(this.a[$np_qnW1bB[1]].length - $np_qnW1bB[7]);
               this.f[$np_qnW1bB[9]] = (byte)(this.a[$np_qnW1bB[9]].length - $np_qnW1bB[7]);
               this.f[$np_qnW1bB[2]] = (byte)(this.a[$np_qnW1bB[4]].length - $np_qnW1bB[7]);
               this.f[$np_qnW1bB[4]] = (byte)(this.a[$np_qnW1bB[4]].length - $np_qnW1bB[7]);
            } catch (Exception var18) {
            }

            this.f[$np_qnW1bB[1]] = var2.readByte();
            this.f[$np_qnW1bB[9]] = var2.readByte();
            this.f[$np_qnW1bB[2]] = var2.readByte();
            this.f[$np_qnW1bB[4]] = this.f[$np_qnW1bB[2]];
            if (cr.eb) {
               cr.ao($s_gSL3As + this.a + $s_vgjfqg + this.o.size() + $s_zfUpoI + (this.a == null ? $np_qnW1bB[1] : this.a.length));
            }

            return;
         } catch (Exception var19) {
            if (cr.eb) {
               cr.ao($s_4TopYm + (this.c ? $s_QbkS0v : $s_HWIYKZ) + $s_ayYRLa + this.a + $s_5XMvu7 + var1.length + $s_7oD5Jj);
            }
         } finally {
            try {
               var2.close();
            } catch (Exception var17) {
            }

         }

      }
   }

   // $FF: synthetic method
   private static String $d_Fh2gKLGg(byte[] var0) {
      if ($op_fvMLNx != $op_fvMLNx) {
         int var10000 = $op_fvMLNx;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{-29, -11, 103, 90, 73, 69, 96, 6, 108, 5, -38, 5, -65, 53, -75, -124};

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

   public final void b(aL var1, int var2, int var3, int var4, int var5) {
      if ($op_fvMLNx != $op_fvMLNx) {
         int var10000 = $op_fvMLNx;
      }

      if (this.U() && var4 < this.o.size()) {
         au var6 = (au)this.o.elementAt(var4);

         try {
            cu var7 = var6.k;

            for(int var8 = $np_qnW1bB[1]; var8 < var7.size(); ++var8) {
               aH var9 = (aH)var7.elementAt(var8);
               aJ var10 = this.a[var9.e];
               aC var11;
               if ((var11 = bL.a(this.a)) != null && var11.j != null) {
                  int var12 = var9.f;
                  int var13 = var10.a;
                  int var14 = var10.h;
                  int var15 = var10.g;
                  int var16 = var10.b;
                  int var17 = var11.j.getWidth();
                  int var18 = var11.j.getHeight();
                  if (var15 > var17) {
                     var15 = $np_qnW1bB[1];
                  }

                  if (var16 > var18) {
                     var16 = $np_qnW1bB[1];
                  }

                  if (var15 + var13 > var17) {
                     var13 = var17 - var15;
                  }

                  if (var16 + var14 > var18) {
                     var14 = var18 - var16;
                  }

                  var17 = var9.l == $np_qnW1bB[9] ? $np_qnW1bB[2] : $np_qnW1bB[1];
                  if (var5 == $np_qnW1bB[2] || var5 == $np_qnW1bB[6]) {
                     if (var17 == $np_qnW1bB[2]) {
                        var17 = $np_qnW1bB[1];
                     } else {
                        var17 = $np_qnW1bB[2];
                     }

                     var12 = -(var12 + var13);
                  }

                  var1.a(var11.j, var15, var16, var13, var14, var17, var2 + var12, var3 + var9.g, $np_qnW1bB[1]);
               }
            }

            return;
         } catch (Exception var19) {
            var19.printStackTrace();
         }
      }

   }

   private static byte[] a(cu var0) {
      if ($op_fvMLNx != $op_fvMLNx) {
         int var10000 = $op_fvMLNx;
      }

      byte[] var1 = new byte[var0.size()];

      for(int var2 = $np_qnW1bB[1]; var2 < var1.length; ++var2) {
         var1[var2] = Byte.parseByte((String)var0.elementAt(var2));
      }

      return var1;
   }

   public final void bQ() {
      if ($op_fvMLNx != $op_fvMLNx) {
         int var10000 = $op_fvMLNx;
      }

      if (this.o.size() > 0) {
         try {
            if (!this.bd) {
               switch (this.g) {
                  case 0:
                     this.f = (byte)(this.f + $np_qnW1bB[9]);
                     if (this.f > this.e.length) {
                        this.bc = (boolean)$np_qnW1bB[9];
                        this.f = (byte)$np_qnW1bB[1];
                     }

                     this.e = this.e[this.f];
                     return;
                  case 1:
                     this.f = (byte)(this.f + $np_qnW1bB[9]);
                     if (this.f > this.e.length) {
                        this.f = (byte)$np_qnW1bB[1];
                        this.bc = (boolean)$np_qnW1bB[9];
                     }

                     this.e = this.e[this.f];
                     return;
                  case 2:
                     this.f = (byte)(this.f + $np_qnW1bB[9]);
                     if (this.ak - System.currentTimeMillis() < 0L) {
                        this.bc = (boolean)$np_qnW1bB[9];
                     }

                     if (this.f > this.e.length) {
                        this.f = (byte)$np_qnW1bB[1];
                     }

                     this.e = this.e[this.f];
                     return;
                  case 3:
                     this.f = (byte)(this.f + $np_qnW1bB[9]);
                     if (this.f > this.e.length) {
                        this.f = (byte)$np_qnW1bB[1];
                        this.f((boolean)$np_qnW1bB[9]);
                     }

                     this.e = this.e[this.f];
                     return;
                  default:
                     return;
               }
            }

            if (this.al - System.currentTimeMillis() < 0L) {
               this.f((boolean)$np_qnW1bB[1]);
               return;
            }

            return;
         } catch (Exception var1) {
         }
      }

   }

   private boolean U() {
      if ($op_fvMLNx != $op_fvMLNx) {
         int var10000 = $op_fvMLNx;
      }

      if (this.c) {
         return (boolean)$np_qnW1bB[9];
      } else {
         this.b((byte[])null);
         return (boolean)$np_qnW1bB[1];
      }
   }

   public final void b(aL var1, int var2, int var3) {
      if ($op_fvMLNx != $op_fvMLNx) {
         int var10000 = $op_fvMLNx;
      }

      try {
         if (this.U()) {
            if (!this.bd) {
               if (this.e < this.o.size()) {
                  cu var4 = ((au)this.o.elementAt(this.e)).o;

                  for(int var5 = $np_qnW1bB[1]; var5 < var4.size(); ++var5) {
                     aH var6 = (aH)var4.elementAt(var5);
                     aJ var7 = this.a[var6.e];
                     aC var8;
                     if ((var8 = bL.a(this.a)) != null && var8.j != null) {
                        short var9 = var6.f;
                        int var10 = var7.a;
                        int var11 = var7.h;
                        int var12 = var7.g;
                        int var13 = var7.b;
                        if (var12 > var8.j.getWidth()) {
                           var12 = $np_qnW1bB[1];
                        }

                        if (var13 > var8.j.getHeight()) {
                           var13 = $np_qnW1bB[1];
                        }

                        if (var12 + var10 > var8.j.getWidth()) {
                           var10 = var8.j.getWidth() - var12;
                        }

                        if (var13 + var11 > var8.j.getHeight()) {
                           var11 = var8.j.getHeight() - var13;
                        }

                        var1.a(var8.j, var12, var13, var10, var11, var6.l == $np_qnW1bB[9] ? $np_qnW1bB[2] : $np_qnW1bB[1], var2 + var9, var3 + var6.g, $np_qnW1bB[1]);
                     }
                  }

               }
            }
         }
      } catch (Exception var14) {
         var14.printStackTrace();
         System.err.println($s_y3hJaM + this.a);
      }
   }

   private void f(boolean var1) {
      if ($op_fvMLNx != $op_fvMLNx) {
         int var10000 = $op_fvMLNx;
      }

      if (this.cd > 0) {
         this.bd = var1;
         if (this.bd) {
            this.al = System.currentTimeMillis() + (long)this.cd;
            return;
         }
      } else {
         this.bd = (boolean)$np_qnW1bB[1];
      }

   }

   public final void a(aL var1, int var2, int var3, int var4, int var5) {
      if ($op_fvMLNx != $op_fvMLNx) {
         int var10000 = $op_fvMLNx;
      }

      if (this.U() && var4 < this.o.size()) {
         au var6 = (au)this.o.elementAt(var4);

         try {
            cu var7 = var6.o;

            for(int var8 = $np_qnW1bB[1]; var8 < var7.size(); ++var8) {
               aH var9 = (aH)var7.elementAt(var8);
               aJ var10 = this.a[var9.e];
               aC var11;
               if ((var11 = bL.a(this.a)) != null && var11.j != null) {
                  int var12 = var9.f;
                  int var13 = var10.a;
                  int var14 = var10.h;
                  int var15 = var10.g;
                  int var16 = var10.b;
                  int var17 = var11.j.getWidth();
                  int var18 = var11.j.getHeight();
                  if (var15 > var17) {
                     var15 = $np_qnW1bB[1];
                  }

                  if (var16 > var18) {
                     var16 = $np_qnW1bB[1];
                  }

                  if (var15 + var13 > var17) {
                     var13 = var17 - var15;
                  }

                  if (var16 + var14 > var18) {
                     var14 = var18 - var16;
                  }

                  var17 = var9.l == $np_qnW1bB[9] ? $np_qnW1bB[2] : $np_qnW1bB[1];
                  if (var5 == $np_qnW1bB[2] || var5 == $np_qnW1bB[6]) {
                     if (var17 == $np_qnW1bB[2]) {
                        var17 = $np_qnW1bB[1];
                     } else {
                        var17 = $np_qnW1bB[2];
                     }

                     var12 = -(var12 + var13);
                  }

                  var1.a(var11.j, var15, var16, var13, var14, var17, var2 + var12, var3 + var9.g, $np_qnW1bB[1]);
               }
            }

            return;
         } catch (Exception var19) {
            var19.printStackTrace();
         }
      }

   }

   // $FF: synthetic method
   private static void $init_76JPxm() {
      if ($op_fvMLNx != $op_fvMLNx) {
         int var10000 = $op_fvMLNx;
      }

      $s_gSL3As = $d_Fh2gKLGg(new byte[]{125, -127, 52, -16, 44, -111, -78, 96, -75, 88, -57, 7, 69, -67, -41, -103, -51, 18, -87, 62, -23, -33, -17, 33, -121, 86});
      $s_vgjfqg = $d_Fh2gKLGg(new byte[]{89, -116, 54, -16, 6, -117, -26, -20, -112});
      $s_zfUpoI = $d_Fh2gKLGg(new byte[]{89, -119, 59, -118, 54, 80, -6});
      $s_4TopYm = $d_Fh2gKLGg(new byte[]{125, -127, 52, -16, 44, -111, -78, 96, -75, 88, -57, 7, 69, -67, -41, -103, -51, 18, 91, 24});
      $s_QbkS0v = $d_Fh2gKLGg(new byte[]{104, -105, 104, -55, 9, -121, -94, 96, -74, 116, -71, 73, -72, -74, 18, -40, -35, 90, -49, 36, 62, 20, -17, 25, -26, 76, -83, -62, -75, -82, 22, -60, -94, 20, -127, -47, -26, 39, 24, -108, -35, 28, 111, -95, -46, -24, 59});
      $s_HWIYKZ = $d_Fh2gKLGg(new byte[]{115, -31, 95, -19, -49, 30});
      $s_ayYRLa = $d_Fh2gKLGg(new byte[]{89, -119, 36, -36, 34, 98});
      $s_5XMvu7 = $d_Fh2gKLGg(new byte[]{89, -78, 39, -104, 5, -107, -70, 120, -60, 48, -113});
      $s_7oD5Jj = $d_Fh2gKLGg(new byte[]{89, -128, 15, -123, 30, 81, 40});
      $s_y3hJaM = $d_Fh2gKLGg(new byte[]{114, -80, 54, 49, 61, -121, -81, 117, -46, 98, -60, 29, -79, 102, -24, -106, -119, 18, -56, 32, 50, -62, -1, 42, -26, 91, 25, -56, 70, -74, -40, -58, -25, 101, 37});
      $s_X00rRu = $d_Fh2gKLGg(new byte[]{-71, 34, -120, 21, -7, 100, 27, 20, 1, 23, 93, 107, 24, -24, -117, 63, 44, -77, 53, -126, -55, 52, 75, 107, 81, 39, -115, -74, -43, -7, 118, -90, 25, -126, 40, -54, 25, -60, -69, -68, 97, 119, -3, -54, 110, 20});
   }

   // $FF: synthetic method
   private static void $npi_QFpAvA() {
      if ($op_fvMLNx != $op_fvMLNx) {
         int var10000 = $op_fvMLNx;
      }

      String var0 = $s_X00rRu;
      int var1 = var0.length() / 4;
      $np_qnW1bB = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_qnW1bB[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   public final void a(aL var1, int var2, int var3) {
      if ($op_fvMLNx != $op_fvMLNx) {
         int var10000 = $op_fvMLNx;
      }

      try {
         if (this.U()) {
            if (!this.bd) {
               if (this.e < this.o.size()) {
                  cu var4 = ((au)this.o.elementAt(this.e)).k;

                  for(int var5 = $np_qnW1bB[1]; var5 < var4.size(); ++var5) {
                     aH var6 = (aH)var4.elementAt(var5);
                     aJ var7 = this.a[var6.e];
                     aC var8;
                     if ((var8 = bL.a(this.a)) != null && var8.j != null) {
                        short var9 = var6.f;
                        int var10 = var7.a;
                        int var11 = var7.h;
                        int var12 = var7.g;
                        int var13 = var7.b;
                        if (var12 > var8.j.getWidth()) {
                           var12 = $np_qnW1bB[1];
                        }

                        if (var13 > var8.j.getHeight()) {
                           var13 = $np_qnW1bB[1];
                        }

                        if (var12 + var10 > var8.j.getWidth()) {
                           var10 = var8.j.getWidth() - var12;
                        }

                        if (var13 + var11 > var8.j.getHeight()) {
                           var11 = var8.j.getHeight() - var13;
                        }

                        var1.a(var8.j, var12, var13, var10, var11, var6.l == $np_qnW1bB[9] ? $np_qnW1bB[2] : $np_qnW1bB[1], var2 + var9, var3 + var6.g, $np_qnW1bB[1]);
                     }
                  }

               }
            }
         }
      } catch (Exception var14) {
         var14.printStackTrace();
         System.err.println($s_y3hJaM + this.a);
      }
   }

   public final void d(long var1) {
      if ($op_fvMLNx != $op_fvMLNx) {
         int var10000 = $op_fvMLNx;
      }

      if (var1 == -1L) {
         this.g = (byte)$np_qnW1bB[4];
      } else if (var1 == 0L) {
         this.g = (byte)$np_qnW1bB[9];
      } else {
         this.g = (byte)$np_qnW1bB[2];
      }
   }

   private void b(byte[] var1) {
      if ($op_fvMLNx != $op_fvMLNx) {
         int var10000 = $op_fvMLNx;
      }

      try {
         ar var2;
         if ((var2 = (ar)bL.d.a("" + this.a)) != null && var2.m != null) {
            var1 = var2.m;
         }

         if (var2 == null) {
            var2 = new ar();
            bL.d.a("" + this.a, var2);
            bK.a().ar(this.a);
            System.currentTimeMillis();
         }

         if (var1 != null && var1.length > 0) {
            this.c(var1);
         }
      } catch (Exception var3) {
      }
   }
}
