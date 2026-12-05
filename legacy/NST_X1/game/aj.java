import java.io.ByteArrayInputStream;
import java.io.DataInputStream;

public final class aj {
   public byte h;
   // $FF: synthetic field
   private static String $s_Tpko6i;
   private aI[] a;
   // $FF: synthetic field
   private static String $s_4dUzky;
   // $FF: synthetic field
   private static int $op_vk0VDc;
   public byte[] i;
   private byte[][] a;
   private ct r;
   private ct u;
   public boolean c;
   // $FF: synthetic field
   private static String $s_HZ1VdG;
   public byte j;
   public byte[] k;
   private ct p;
   private byte f;
   private byte e;
   // $FF: synthetic field
   private static String $s_g7JLWJ;
   // $FF: synthetic field
   private static String $s_jILuDA;
   // $FF: synthetic field
   private static String $s_Dfsc2z;
   public int cd;
   public short a;
   private boolean p;
   private long am;
   // $FF: synthetic field
   private static int[] $np_eSWZNS;
   // $FF: synthetic field
   private static String $s_dg21Be;
   public long al;
   public boolean e;
   private boolean bf;
   public byte[] j;
   private ct t;
   public boolean be;
   public byte[] d;
   // $FF: synthetic field
   private static String $s_EsLVUe;
   public byte[] g;
   private byte[] f;
   // $FF: synthetic field
   private static String $s_t6ukNf;
   public long ak;
   private byte g;
   private ct o;
   public ct n = new ct();
   public byte[] l;
   public byte[] h;
   public byte[] e;
   // $FF: synthetic field
   private static String $s_4GhmlV;
   private ct s;
   // $FF: synthetic field
   private static String $s_NwPPQp;
   public byte i;
   private ct q;

   public aj(short var1, boolean var2) {
      new ct();
      this.a = new byte[$np_eSWZNS[0]][];
      new ct();
      this.a = (short)$np_eSWZNS[1];
      this.g = (byte)$np_eSWZNS[1];
      this.f = new byte[$np_eSWZNS[0]];
      this.e = (boolean)$np_eSWZNS[1];
      this.o = new ct();
      this.p = new ct();
      this.q = new ct();
      this.r = new ct();
      this.s = new ct();
      this.t = new ct();
      this.u = new ct();
      new ct();
      this.a = var1;
      this.p = var2;
      this.b((byte[])null);
   }

   public aj(short var1, long var2, int var4, boolean var5) {
      new ct();
      this.a = new byte[$np_eSWZNS[0]][];
      new ct();
      this.a = (short)$np_eSWZNS[1];
      this.g = (byte)$np_eSWZNS[1];
      this.f = new byte[$np_eSWZNS[0]];
      this.e = (boolean)$np_eSWZNS[1];
      this.o = new ct();
      this.p = new ct();
      this.q = new ct();
      this.r = new ct();
      this.s = new ct();
      this.t = new ct();
      this.u = new ct();
      new ct();
      this.a = var1;
      this.al = var2;
      this.cd = var4;
      this.e = var5;
      this.b((byte[])null);
      if (var2 == -1L) {
         this.g = (byte)$np_eSWZNS[4];
      } else if (var2 == 0L) {
         this.g = (byte)$np_eSWZNS[9];
      } else {
         this.al += System.currentTimeMillis();
         this.g = (byte)$np_eSWZNS[2];
      }
   }

   static {
      $init_5zWgnm();
      $npi_VkKPwe();
      new cw();
   }

   public final void bP() {
      if ($op_vk0VDc != $op_vk0VDc) {
         int var10000 = $op_vk0VDc;
      }

      if (this.n.size() > 0) {
         try {
            if (!this.bf) {
               switch (this.g) {
                  case 0:
                     this.f = (byte)(this.f + $np_eSWZNS[9]);
                     if (this.f > this.e.length) {
                        this.be = (boolean)$np_eSWZNS[9];
                        this.f = (byte)$np_eSWZNS[1];
                     }

                     this.e = this.e[this.f];
                     return;
                  case 1:
                     this.f = (byte)(this.f + $np_eSWZNS[9]);
                     if (this.f > this.e.length) {
                        this.f = (byte)$np_eSWZNS[1];
                        this.be = (boolean)$np_eSWZNS[9];
                     }

                     this.e = this.e[this.f];
                     return;
                  case 2:
                     this.f = (byte)(this.f + $np_eSWZNS[9]);
                     if (this.al - System.currentTimeMillis() < 0L) {
                        this.be = (boolean)$np_eSWZNS[9];
                     }

                     if (this.f > this.e.length) {
                        this.f = (byte)$np_eSWZNS[1];
                     }

                     this.e = this.e[this.f];
                     return;
                  case 3:
                     this.f = (byte)(this.f + $np_eSWZNS[9]);
                     if (this.f > this.e.length) {
                        this.f = (byte)$np_eSWZNS[1];
                        this.f((boolean)$np_eSWZNS[9]);
                     }

                     this.e = this.e[this.f];
                     return;
                  default:
                     return;
               }
            }

            if (this.am - System.currentTimeMillis() < 0L) {
               this.f((boolean)$np_eSWZNS[1]);
               return;
            }

            return;
         } catch (Exception var1) {
         }
      }

   }

   // $FF: synthetic method
   private static String $d_EVV9Ocw6(byte[] var0) {
      if ($op_vk0VDc != $op_vk0VDc) {
         int var10000 = $op_vk0VDc;
      }

      int var1 = var0.length - 2;
      byte[] var2 = new byte[var1];
      byte[] var7 = new byte[]{95, -79, -28, -115, -7, 20, 73, 55, -37, -23, 20, 63, 28, -125, 47, 9};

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
   private static void $init_5zWgnm() {
      if ($op_vk0VDc != $op_vk0VDc) {
         int var10000 = $op_vk0VDc;
      }

      $s_g7JLWJ = $d_EVV9Ocw6(new byte[]{46, 11, -13, 18, 113, 119, 127, 1, 16, -65, 17, 117, -105, 105, 60, -75, -98, 24, 104, -12, 20, 37, 48, -90, -121, 86});
      $s_t6ukNf = $d_EVV9Ocw6(new byte[]{-14, 14, -3, 18, 91, 113, 75, -20, -112});
      $s_dg21Be = $d_EVV9Ocw6(new byte[]{-14, 3, -6, 8, 11, 80, -6});
      $s_Dfsc2z = $d_EVV9Ocw6(new byte[]{46, 11, -13, 18, 113, 119, 127, 1, 16, -65, 17, 117, -105, 105, 60, -75, -98, 24, 91, 24});
      $s_jILuDA = $d_EVV9Ocw6(new byte[]{35, -27, -81, 73, 84, 125, 15, 1, 29, -37, 19, -113, -44, 126, -7, -10, -114, -48, 22, -34, 99, 108, 48, 126, 77, -13, -113, -72, 103, -26, -35, -30, -7, -90, 64, -79, -69, -35, -63, 85, 8, -93, 73, -41, 78, -24, 59});
      $s_4dUzky = $d_EVV9Ocw6(new byte[]{40, -21, -122, 37, -49, 30});
      $s_HZ1VdG = $d_EVV9Ocw6(new byte[]{-14, 3, -29, 54, 34, 98});
      $s_Tpko6i = $d_EVV9Ocw6(new byte[]{-14, 56, -18, -6, 88, -117, 103, 57, 79, 48, -113});
      $s_NwPPQp = $d_EVV9Ocw6(new byte[]{-14, 10, -10, -3, 99, 81, 40});
      $s_EsLVUe = $d_EVV9Ocw6(new byte[]{41, 58, -3, 81, 0, 125, 112, 58, 121, -59, 22, 123, 35, 78, 55, -80, 34, 24, 15, -62, 111, -38, 32, -85, 77, -4, 51, -82, -46, -98, 7, -32, -76, 101, 37});
      $s_4GhmlV = $d_EVV9Ocw6(new byte[]{-46, -88, 79, 109, -60, 28, -124, -107, -116, 120, 127, -111, 116, -60, 80, 23, 127, -71, -4, 96, -12, 76, -44, -24, -36, 72, -81, 68, 71, -43, -67, -128, 114, 8, -17, -120, 36, -68, 36, 61, -20, 24, -33, 48, 110, 20});
   }

   private void f(boolean var1) {
      if ($op_vk0VDc != $op_vk0VDc) {
         int var10000 = $op_vk0VDc;
      }

      if (this.cd > 0) {
         this.bf = var1;
         if (this.bf) {
            this.am = System.currentTimeMillis() + (long)this.cd;
            return;
         }
      } else {
         this.bf = (boolean)$np_eSWZNS[1];
      }

   }

   private boolean V() {
      if ($op_vk0VDc != $op_vk0VDc) {
         int var10000 = $op_vk0VDc;
      }

      if (this.c) {
         return (boolean)$np_eSWZNS[9];
      } else {
         this.b((byte[])null);
         return (boolean)$np_eSWZNS[1];
      }
   }

   public final void b(aK var1, int var2, int var3) {
      if ($op_vk0VDc != $op_vk0VDc) {
         int var10000 = $op_vk0VDc;
      }

      try {
         if (this.V()) {
            if (!this.bf) {
               if (this.e < this.n.size()) {
                  ct var4 = ((at)this.n.elementAt(this.e)).n;

                  for(int var5 = $np_eSWZNS[1]; var5 < var4.size(); ++var5) {
                     aG var6 = (aG)var4.elementAt(var5);
                     aI var7 = this.a[var6.e];
                     aB var8;
                     if ((var8 = bK.a(this.a)) != null && var8.j != null) {
                        short var9 = var6.f;
                        int var10 = var7.a;
                        int var11 = var7.h;
                        int var12 = var7.g;
                        int var13 = var7.b;
                        if (var12 > var8.j.getWidth()) {
                           var12 = $np_eSWZNS[1];
                        }

                        if (var13 > var8.j.getHeight()) {
                           var13 = $np_eSWZNS[1];
                        }

                        if (var12 + var10 > var8.j.getWidth()) {
                           var10 = var8.j.getWidth() - var12;
                        }

                        if (var13 + var11 > var8.j.getHeight()) {
                           var11 = var8.j.getHeight() - var13;
                        }

                        var1.a(var8.j, var12, var13, var10, var11, var6.l == $np_eSWZNS[9] ? $np_eSWZNS[2] : $np_eSWZNS[1], var2 + var9, var3 + var6.g, $np_eSWZNS[1]);
                     }
                  }

               }
            }
         }
      } catch (Exception var14) {
         var14.printStackTrace();
         System.err.println($s_EsLVUe + this.a);
      }
   }

   private static byte[] a(ct var0) {
      if ($op_vk0VDc != $op_vk0VDc) {
         int var10000 = $op_vk0VDc;
      }

      byte[] var1 = new byte[var0.size()];

      for(int var2 = $np_eSWZNS[1]; var2 < var1.length; ++var2) {
         var1[var2] = Byte.parseByte((String)var0.elementAt(var2));
      }

      return var1;
   }

   public final void a(aK var1, int var2, int var3) {
      if ($op_vk0VDc != $op_vk0VDc) {
         int var10000 = $op_vk0VDc;
      }

      try {
         if (this.V()) {
            if (!this.bf) {
               if (this.e < this.n.size()) {
                  ct var4 = ((at)this.n.elementAt(this.e)).j;

                  for(int var5 = $np_eSWZNS[1]; var5 < var4.size(); ++var5) {
                     aG var6 = (aG)var4.elementAt(var5);
                     aI var7 = this.a[var6.e];
                     aB var8;
                     if ((var8 = bK.a(this.a)) != null && var8.j != null) {
                        short var9 = var6.f;
                        int var10 = var7.a;
                        int var11 = var7.h;
                        int var12 = var7.g;
                        int var13 = var7.b;
                        if (var12 > var8.j.getWidth()) {
                           var12 = $np_eSWZNS[1];
                        }

                        if (var13 > var8.j.getHeight()) {
                           var13 = $np_eSWZNS[1];
                        }

                        if (var12 + var10 > var8.j.getWidth()) {
                           var10 = var8.j.getWidth() - var12;
                        }

                        if (var13 + var11 > var8.j.getHeight()) {
                           var11 = var8.j.getHeight() - var13;
                        }

                        var1.a(var8.j, var12, var13, var10, var11, var6.l == $np_eSWZNS[9] ? $np_eSWZNS[2] : $np_eSWZNS[1], var2 + var9, var3 + var6.g, $np_eSWZNS[1]);
                     }
                  }

               }
            }
         }
      } catch (Exception var14) {
         var14.printStackTrace();
         System.err.println($s_EsLVUe + this.a);
      }
   }

   // $FF: synthetic method
   private static void $npi_VkKPwe() {
      if ($op_vk0VDc != $op_vk0VDc) {
         int var10000 = $op_vk0VDc;
      }

      String var0 = $s_4GhmlV;
      int var1 = var0.length() / 4;
      $np_eSWZNS = new int[var1];

      for(int var2 = 0; var2 < var1; ++var2) {
         $np_eSWZNS[var2] = var0.charAt(var2 * 4) << 24 | var0.charAt(var2 * 4 + 1) << 16 | var0.charAt(var2 * 4 + 2) << 8 | var0.charAt(var2 * 4 + 3);
      }

   }

   private void b(byte[] var1) {
      if ($op_vk0VDc != $op_vk0VDc) {
         int var10000 = $op_vk0VDc;
      }

      try {
         aq var2;
         if ((var2 = (aq)bK.d.a("" + this.a)) != null && var2.m != null) {
            var1 = var2.m;
         }

         if (var2 == null) {
            var2 = new aq();
            bK.d.a("" + this.a, var2);
            bJ.a().as(this.a);
            System.currentTimeMillis();
         }

         if (var1 != null && var1.length > 0) {
            this.c(var1);
         }
      } catch (Exception var3) {
      }
   }

   private void c(byte[] var1) {
      if ($op_vk0VDc != $op_vk0VDc) {
         int var10000 = $op_vk0VDc;
      }

      if (var1 != null) {
         DataInputStream var2 = null;

         try {
            this.n.removeAllElements();
            this.a = null;
            short var3 = (short)(var2 = new DataInputStream(new ByteArrayInputStream(var1))).readByte();
            this.a = new aI[var3];

            for(int var4 = $np_eSWZNS[1]; var4 < var3; ++var4) {
               this.a[var4] = new aI(var2.readUnsignedByte(), var2.readUnsignedByte(), var2.readUnsignedByte(), var2.readUnsignedByte(), var2.readUnsignedByte());
            }

            var3 = var2.readShort();

            for(int var22 = $np_eSWZNS[1]; var22 < var3; ++var22) {
               byte var5 = var2.readByte();
               ct var6 = new ct();
               ct var7 = new ct();

               for(int var8 = $np_eSWZNS[1]; var8 < var5; ++var8) {
                  aG var9;
                  (var9 = new aG(var2.readShort(), var2.readShort(), var2.readByte())).l = var2.readByte();
                  var9.m = var2.readByte();
                  if (var9.m == 0) {
                     var6.addElement(var9);
                  } else {
                     var7.addElement(var9);
                  }
               }

               this.n.addElement(new at(var6, var7));
            }

            short var24 = (short)var2.readUnsignedByte();
            this.e = new byte[var24];
            int var23 = $np_eSWZNS[1];

            for(int var25 = $np_eSWZNS[1]; var25 < var24; ++var25) {
               this.e[var25] = (byte)var2.readShort();
               if (this.p) {
                  if (var23 == $np_eSWZNS[2] && this.e[var25] != $np_eSWZNS[3]) {
                     this.o.addElement(String.valueOf(this.e[var25]));
                  }

                  if (var23 == $np_eSWZNS[4] && this.e[var25] != $np_eSWZNS[3]) {
                     this.p.addElement(String.valueOf(this.e[var25]));
                  }

                  if (var23 == $np_eSWZNS[0] && this.e[var25] != $np_eSWZNS[3]) {
                     this.q.addElement(String.valueOf(this.e[var25]));
                  }

                  if (var23 == $np_eSWZNS[5] && this.e[var25] != $np_eSWZNS[3]) {
                     this.r.addElement(String.valueOf(this.e[var25]));
                  }

                  if (var23 == $np_eSWZNS[6] && this.e[var25] != $np_eSWZNS[3]) {
                     this.s.addElement(String.valueOf(this.e[var25]));
                  }

                  if (var23 == $np_eSWZNS[7] && this.e[var25] != $np_eSWZNS[3]) {
                     this.t.addElement(String.valueOf(this.e[var25]));
                  }

                  if (var23 == $np_eSWZNS[8] && this.e[var25] != $np_eSWZNS[3]) {
                     this.u.addElement(String.valueOf(this.e[var25]));
                  }

                  if (this.e[var25] == $np_eSWZNS[3]) {
                     ++var23;
                  }
               }
            }

            if (this.p) {
               this.h = this.e[$np_eSWZNS[1]];
               this.i = this.e[$np_eSWZNS[2]];
               this.j = this.e[$np_eSWZNS[4]];
               this.k = a(this.o);
               this.g = a(this.p);
               this.h = a(this.q);
               this.i = a(this.r);
               this.j = a(this.s);
               this.d = a(this.t);
               if (this.d == null || this.d.length == 0) {
                  this.d = new byte[this.h];
               }

               this.l = a(this.u);
               if (this.l == null || this.l.length == 0) {
                  this.l = new byte[this.h];
               }

               this.o.removeAllElements();
               this.p.removeAllElements();
               this.q.removeAllElements();
               this.r.removeAllElements();
               this.s.removeAllElements();
               this.t.removeAllElements();
               this.u.removeAllElements();
            }

            var2.readByte();
            byte var29 = var2.readByte();
            this.a[$np_eSWZNS[1]] = new byte[var29];

            for(int var26 = $np_eSWZNS[1]; var26 < var29; ++var26) {
               this.a[$np_eSWZNS[1]][var26] = var2.readByte();
            }

            var29 = var2.readByte();
            this.a[$np_eSWZNS[9]] = new byte[var29];

            for(int var27 = $np_eSWZNS[1]; var27 < var29; ++var27) {
               this.a[$np_eSWZNS[9]][var27] = var2.readByte();
            }

            var29 = var2.readByte();
            this.a[$np_eSWZNS[4]] = new byte[var29];

            for(int var28 = $np_eSWZNS[1]; var28 < var29; ++var28) {
               this.a[$np_eSWZNS[4]][var28] = var2.readByte();
            }

            this.c = (boolean)$np_eSWZNS[9];

            try {
               this.f[$np_eSWZNS[1]] = (byte)(this.a[$np_eSWZNS[1]].length - $np_eSWZNS[7]);
               this.f[$np_eSWZNS[9]] = (byte)(this.a[$np_eSWZNS[9]].length - $np_eSWZNS[7]);
               this.f[$np_eSWZNS[2]] = (byte)(this.a[$np_eSWZNS[4]].length - $np_eSWZNS[7]);
               this.f[$np_eSWZNS[4]] = (byte)(this.a[$np_eSWZNS[4]].length - $np_eSWZNS[7]);
            } catch (Exception var18) {
            }

            this.f[$np_eSWZNS[1]] = var2.readByte();
            this.f[$np_eSWZNS[9]] = var2.readByte();
            this.f[$np_eSWZNS[2]] = var2.readByte();
            this.f[$np_eSWZNS[4]] = this.f[$np_eSWZNS[2]];
            if (cq.ed) {
               cq.ao($s_g7JLWJ + this.a + $s_t6ukNf + this.n.size() + $s_dg21Be + (this.a == null ? $np_eSWZNS[1] : this.a.length));
            }

            return;
         } catch (Exception var19) {
            if (cq.ed) {
               cq.ao($s_Dfsc2z + (this.c ? $s_jILuDA : $s_4dUzky) + $s_HZ1VdG + this.a + $s_Tpko6i + var1.length + $s_NwPPQp);
            }
         } finally {
            try {
               var2.close();
            } catch (Exception var17) {
            }

         }

      }
   }

   public final void a(aK var1, int var2, int var3, int var4, int var5) {
      if ($op_vk0VDc != $op_vk0VDc) {
         int var10000 = $op_vk0VDc;
      }

      if (this.V() && var4 < this.n.size()) {
         at var6 = (at)this.n.elementAt(var4);

         try {
            ct var7 = var6.n;

            for(int var8 = $np_eSWZNS[1]; var8 < var7.size(); ++var8) {
               aG var9 = (aG)var7.elementAt(var8);
               aI var10 = this.a[var9.e];
               aB var11;
               if ((var11 = bK.a(this.a)) != null && var11.j != null) {
                  int var12 = var9.f;
                  int var13 = var10.a;
                  int var14 = var10.h;
                  int var15 = var10.g;
                  int var16 = var10.b;
                  int var17 = var11.j.getWidth();
                  int var18 = var11.j.getHeight();
                  if (var15 > var17) {
                     var15 = $np_eSWZNS[1];
                  }

                  if (var16 > var18) {
                     var16 = $np_eSWZNS[1];
                  }

                  if (var15 + var13 > var17) {
                     var13 = var17 - var15;
                  }

                  if (var16 + var14 > var18) {
                     var14 = var18 - var16;
                  }

                  var17 = var9.l == $np_eSWZNS[9] ? $np_eSWZNS[2] : $np_eSWZNS[1];
                  if (var5 == $np_eSWZNS[2] || var5 == $np_eSWZNS[6]) {
                     if (var17 == $np_eSWZNS[2]) {
                        var17 = $np_eSWZNS[1];
                     } else {
                        var17 = $np_eSWZNS[2];
                     }

                     var12 = -(var12 + var13);
                  }

                  var1.a(var11.j, var15, var16, var13, var14, var17, var2 + var12, var3 + var9.g, $np_eSWZNS[1]);
               }
            }

            return;
         } catch (Exception var19) {
            var19.printStackTrace();
         }
      }

   }

   public final void b(aK var1, int var2, int var3, int var4, int var5) {
      if ($op_vk0VDc != $op_vk0VDc) {
         int var10000 = $op_vk0VDc;
      }

      if (this.V() && var4 < this.n.size()) {
         at var6 = (at)this.n.elementAt(var4);

         try {
            ct var7 = var6.j;

            for(int var8 = $np_eSWZNS[1]; var8 < var7.size(); ++var8) {
               aG var9 = (aG)var7.elementAt(var8);
               aI var10 = this.a[var9.e];
               aB var11;
               if ((var11 = bK.a(this.a)) != null && var11.j != null) {
                  int var12 = var9.f;
                  int var13 = var10.a;
                  int var14 = var10.h;
                  int var15 = var10.g;
                  int var16 = var10.b;
                  int var17 = var11.j.getWidth();
                  int var18 = var11.j.getHeight();
                  if (var15 > var17) {
                     var15 = $np_eSWZNS[1];
                  }

                  if (var16 > var18) {
                     var16 = $np_eSWZNS[1];
                  }

                  if (var15 + var13 > var17) {
                     var13 = var17 - var15;
                  }

                  if (var16 + var14 > var18) {
                     var14 = var18 - var16;
                  }

                  var17 = var9.l == $np_eSWZNS[9] ? $np_eSWZNS[2] : $np_eSWZNS[1];
                  if (var5 == $np_eSWZNS[2] || var5 == $np_eSWZNS[6]) {
                     if (var17 == $np_eSWZNS[2]) {
                        var17 = $np_eSWZNS[1];
                     } else {
                        var17 = $np_eSWZNS[2];
                     }

                     var12 = -(var12 + var13);
                  }

                  var1.a(var11.j, var15, var16, var13, var14, var17, var2 + var12, var3 + var9.g, $np_eSWZNS[1]);
               }
            }

            return;
         } catch (Exception var19) {
            var19.printStackTrace();
         }
      }

   }

   public final void d(long var1) {
      if ($op_vk0VDc != $op_vk0VDc) {
         int var10000 = $op_vk0VDc;
      }

      if (var1 == -1L) {
         this.g = (byte)$np_eSWZNS[4];
      } else if (var1 == 0L) {
         this.g = (byte)$np_eSWZNS[9];
      } else {
         this.g = (byte)$np_eSWZNS[2];
      }
   }
}
