final class cy implements cx {
   cy a;
   final co b;
   private int h;
   private final int i;
   private final int j;
   private final String k;
   String c;
   int d;
   int e;
   int f;
   int[] g;
   private ck l;
   private ci m;
   private ci n;
   private ci[] o;
   private ci[] p;
   private int q;
   private cj r;
   private ck s = new ck();
   private int t;
   private int u;
   private int v;
   private ck w;
   private int x;
   private int[] y;
   private int z;
   private int[] A;
   private int B;
   private ct C;
   private ct D;
   private int E;
   private ck F;
   private int G;
   private ck H;
   private int I;
   private ck J;
   private cj K;
   private boolean L;
   private int M;
   private final int N;
   private cv O;
   private cv P;
   private cv Q;
   private int R;
   private int S;

   cy(co var1, int var2, String var3, String var4, String var5, String[] var6, boolean var7, boolean var8) {
      if (var1.i == null) {
         var1.i = this;
      } else {
         var1.j.a = this;
      }

      var1.j = this;
      this.b = var1;
      this.h = var2;
      this.i = var1.a(var3);
      this.j = var1.a(var4);
      this.k = var4;
      this.c = var5;
      if (var6 != null && var6.length > 0) {
         this.f = var6.length;
         this.g = new int[this.f];

         for(int var9 = 0; var9 < this.f; ++var9) {
            this.g[var9] = var1.c(var6[var9]);
         }
      }

      this.N = var8 ? 0 : (var7 ? 1 : 2);
      if (var7 || var8) {
         if (var8 && "<init>".equals(var3)) {
            this.h |= 262144;
         }

         int var10 = a(this.k) >> 2;
         if ((var2 & 8) != 0) {
            --var10;
         }

         this.u = var10;
         this.O = new cv();
         cv var10000 = this.O;
         var10000.a |= 8;
         this.visitLabel(this.O);
      }

   }

   public final ch visitAnnotationDefault() {
      this.l = new ck();
      return new ci(this.b, false, this.l, (ck)null, 0);
   }

   public final ch visitAnnotation(String var1, boolean var2) {
      ck var3;
      (var3 = new ck()).b(this.b.a(var1)).b(0);
      ci var4 = new ci(this.b, true, var3, var3, 2);
      if (var2) {
         var4.a = this.m;
         this.m = var4;
      } else {
         var4.a = this.n;
         this.n = var4;
      }

      return var4;
   }

   public final ch visitParameterAnnotation(int var1, String var2, boolean var3) {
      ck var4 = new ck();
      if ("Ljava/lang/Synthetic;".equals(var2)) {
         this.q = Math.max(this.q, var1 + 1);
         return new ci(this.b, false, var4, (ck)null, 0);
      } else {
         var4.b(this.b.a(var2)).b(0);
         ci var5 = new ci(this.b, true, var4, var4, 2);
         if (var3) {
            if (this.o == null) {
               this.o = new ci[cA.c(this.k).length];
            }

            var5.a = this.o[var1];
            this.o[var1] = var5;
         } else {
            if (this.p == null) {
               this.p = new ci[cA.c(this.k).length];
            }

            var5.a = this.p[var1];
            this.p[var1] = var5;
         }

         return var5;
      }
   }

   public final void visitAttribute(cj var1) {
      var1.b = this.r;
      this.r = var1;
   }

   public final void visitCode() {
   }

   public final void visitFrame(int var1, int var2, Object[] var3, int var4, Object[] var5) {
      if (this.N != 0) {
         if (var1 == -1) {
            this.a(this.s.b, var2, var4);

            for(int var10 = 0; var10 < var2; ++var10) {
               if (var3[var10] instanceof String) {
                  this.A[this.z++] = 24117248 | this.b.d((String)var3[var10]);
               } else if (var3[var10] instanceof Integer) {
                  this.A[this.z++] = (Integer)var3[var10];
               } else {
                  this.A[this.z++] = 25165824 | this.b.a("", ((cv)var3[var10]).c);
               }
            }

            for(int var11 = 0; var11 < var4; ++var11) {
               if (var5[var11] instanceof String) {
                  this.A[this.z++] = 24117248 | this.b.d((String)var5[var11]);
               } else if (var5[var11] instanceof Integer) {
                  this.A[this.z++] = (Integer)var5[var11];
               } else {
                  this.A[this.z++] = 25165824 | this.b.a("", ((cv)var5[var11]).c);
               }
            }

            this.c();
         } else {
            int var6;
            if (this.w == null) {
               this.w = new ck();
               var6 = this.s.b;
            } else {
               var6 = this.s.b - this.x - 1;
            }

            switch (var1) {
               case 0:
                  this.w.a(255).b(var6).b(var2);

                  for(int var8 = 0; var8 < var2; ++var8) {
                     this.a(var3[var8]);
                  }

                  this.w.b(var4);

                  for(int var9 = 0; var9 < var4; ++var9) {
                     this.a(var5[var9]);
                  }
                  break;
               case 1:
                  this.w.a(var2 + 251).b(var6);

                  for(int var7 = 0; var7 < var2; ++var7) {
                     this.a(var3[var7]);
                  }
                  break;
               case 2:
                  this.w.a(251 - var2).b(var6);
                  break;
               case 3:
                  if (var6 < 64) {
                     this.w.a(var6);
                  } else {
                     this.w.a(251).b(var6);
                  }
                  break;
               case 4:
                  if (var6 < 64) {
                     this.w.a(var6 + 64);
                  } else {
                     this.w.a(247).b(var6);
                  }

                  this.a(var5[0]);
            }

            this.x = this.s.b;
            ++this.v;
         }
      }
   }

   public final void visitInsn(int var1) {
      this.s.a(var1);
      if (this.Q != null) {
         if (this.N == 0) {
            this.Q.f.a(var1, 0, (co)null, (cu)null);
         } else {
            int var2;
            if ((var2 = this.R + cs.a[var1]) > this.S) {
               this.S = var2;
            }

            this.R = var2;
         }

         if (var1 >= 172 && var1 <= 177 || var1 == 191) {
            this.b();
         }
      }

   }

   public final void visitIntInsn(int var1, int var2) {
      if (this.Q != null) {
         if (this.N == 0) {
            this.Q.f.a(var1, var2, (co)null, (cu)null);
         } else if (var1 != 188) {
            int var3;
            if ((var3 = this.R + 1) > this.S) {
               this.S = var3;
            }

            this.R = var3;
         }
      }

      if (var1 == 17) {
         this.s.b(var1, var2);
      } else {
         this.s.a(var1, var2);
      }
   }

   public final void visitVarInsn(int var1, int var2) {
      if (this.Q != null) {
         if (this.N == 0) {
            this.Q.f.a(var1, var2, (co)null, (cu)null);
         } else if (var1 == 169) {
            cv var10000 = this.Q;
            var10000.a |= 256;
            this.Q.d = this.R;
            this.b();
         } else {
            int var3;
            if ((var3 = this.R + cs.a[var1]) > this.S) {
               this.S = var3;
            }

            this.R = var3;
         }
      }

      if (this.N != 2) {
         int var4;
         if (var1 != 22 && var1 != 24 && var1 != 55 && var1 != 57) {
            var4 = var2 + 1;
         } else {
            var4 = var2 + 2;
         }

         if (var4 > this.u) {
            this.u = var4;
         }
      }

      if (var2 < 4 && var1 != 169) {
         int var5;
         if (var1 < 54) {
            var5 = 26 + (var1 - 21 << 2) + var2;
         } else {
            var5 = 59 + (var1 - 54 << 2) + var2;
         }

         this.s.a(var5);
      } else if (var2 >= 256) {
         this.s.a(196).b(var1, var2);
      } else {
         this.s.a(var1, var2);
      }

      if (var1 >= 54 && this.N == 0 && this.B > 0) {
         this.visitLabel(new cv());
      }

   }

   public final void visitTypeInsn(int var1, String var2) {
      cu var4 = this.b.b(var2);
      if (this.Q != null) {
         if (this.N == 0) {
            this.Q.f.a(var1, this.s.b, this.b, var4);
         } else if (var1 == 187) {
            int var3;
            if ((var3 = this.R + 1) > this.S) {
               this.S = var3;
            }

            this.R = var3;
         }
      }

      this.s.b(var1, var4.a);
   }

   public final void visitFieldInsn(int var1, String var2, String var3, String var4) {
      co var10000 = this.b;
      String var5 = var3;
      var3 = var2;
      co var8 = var10000;
      var10000.d.a(9, var3, var5, var4);
      cu var7;
      if ((var7 = var8.a(var8.d)) == null) {
         var8.a(9, var8.c(var3), var8.a(var5, var4));
         var7 = new cu(var8.c++, var8.d);
         var8.b(var7);
      }

      if (this.Q != null) {
         if (this.N == 0) {
            this.Q.f.a(var1, 0, this.b, var7);
         } else {
            label78: {
               char var10 = var4.charAt(0);
               switch (var1) {
                  case 178:
                     var11 = this.R + (var10 != 'D' && var10 != 'J' ? 1 : 2);
                     break label78;
                  case 179:
                     var11 = this.R + (var10 != 'D' && var10 != 'J' ? -1 : -2);
                     break label78;
                  case 180:
                     var11 = this.R + (var10 != 'D' && var10 != 'J' ? 0 : 1);
                     break label78;
               }

               var11 = this.R + (var10 != 'D' && var10 != 'J' ? -2 : -3);
            }

            if (var11 > this.S) {
               this.S = var11;
            }

            this.R = var11;
         }
      }

      this.s.b(var1, var7.a);
   }

   public final void visitMethodInsn(int var1, String var2, String var3, String var4) {
      boolean var5 = var1 == 185;
      String var6 = var3;
      var3 = var2;
      co var10 = this.b;
      int var8 = var5 ? 11 : 10;
      var10.d.a(var8, var3, var6, var4);
      cu var9;
      if ((var9 = var10.a(var10.d)) == null) {
         var10.a(var8, var10.c(var3), var10.a(var6, var4));
         var9 = new cu(var10.c++, var10.d);
         var10.b(var9);
      }

      int var12 = var9.c;
      if (this.Q != null) {
         if (this.N == 0) {
            this.Q.f.a(var1, 0, this.b, var9);
         } else {
            if (var12 == 0) {
               var12 = a(var4);
               var9.c = var12;
            }

            int var13;
            if (var1 == 184) {
               var13 = this.R - (var12 >> 2) + (var12 & 3) + 1;
            } else {
               var13 = this.R - (var12 >> 2) + (var12 & 3);
            }

            if (var13 > this.S) {
               this.S = var13;
            }

            this.R = var13;
         }
      }

      if (var5) {
         if (var12 == 0) {
            var12 = a(var4);
            var9.c = var12;
         }

         this.s.b(185, var9.a).a(var12 >> 2, 0);
      } else {
         this.s.b(var1, var9.a);
      }
   }

   public final void visitJumpInsn(int var1, cv var2) {
      cv var3 = null;
      if (this.Q != null) {
         if (this.N == 0) {
            this.Q.f.a(var1, 0, (co)null, (cu)null);
            cv var10000 = var2.a();
            var10000.a |= 16;
            this.a(0, var2);
            if (var1 != 167) {
               var3 = new cv();
            }
         } else if (var1 == 168) {
            if ((var2.a & 512) == 0) {
               var2.a |= 512;
               ++this.M;
            }

            cv var4 = this.Q;
            var4.a |= 128;
            this.a(this.R + 1, var2);
            var3 = new cv();
         } else {
            this.R += cs.a[var1];
            this.a(this.R, var2);
         }
      }

      if ((var2.a & 2) != 0 && var2.c - this.s.b < -32768) {
         if (var1 == 167) {
            this.s.a(200);
         } else if (var1 == 168) {
            this.s.a(201);
         } else {
            if (var3 != null) {
               var3.a |= 16;
            }

            this.s.a(var1 <= 166 ? (var1 + 1 ^ 1) - 1 : var1 ^ 1);
            this.s.b(8);
            this.s.a(200);
         }

         var2.a(this.s, this.s.b - 1, true);
      } else {
         this.s.a(var1);
         var2.a(this.s, this.s.b - 1, false);
      }

      if (this.Q != null) {
         if (var3 != null) {
            this.visitLabel(var3);
         }

         if (var1 == 167) {
            this.b();
         }
      }

   }

   public final void visitLabel(cv var1) {
      this.L |= var1.a(this.s.b, this.s.a);
      if ((var1.a & 1) == 0) {
         if (this.N == 0) {
            if (this.Q != null) {
               if (var1.c == this.Q.c) {
                  cv var2 = this.Q;
                  var2.a |= var1.a & 16;
                  var1.f = this.Q.f;
                  return;
               }

               this.a(0, var1);
            }

            this.Q = var1;
            if (var1.f == null) {
               var1.f = new cs();
               var1.f.b = var1;
            }

            if (this.P != null) {
               if (var1.c == this.P.c) {
                  cv var10000 = this.P;
                  var10000.a |= var1.a & 16;
                  var1.f = this.P.f;
                  this.Q = this.P;
                  return;
               }

               this.P.g = var1;
            }

            this.P = var1;
         } else {
            if (this.N == 1) {
               if (this.Q != null) {
                  this.Q.e = this.S;
                  this.a(this.R, var1);
               }

               this.Q = var1;
               this.R = 0;
               this.S = 0;
               if (this.P != null) {
                  this.P.g = var1;
               }

               this.P = var1;
            }

         }
      }
   }

   public final void visitLdcInsn(Object var1) {
      var1 = this.b.a((Object)var1);
      if (this.Q != null) {
         if (this.N == 0) {
            this.Q.f.a(18, 0, this.b, var1);
         } else {
            int var2;
            if (var1.b != 5 && var1.b != 6) {
               var2 = this.R + 1;
            } else {
               var2 = this.R + 2;
            }

            if (var2 > this.S) {
               this.S = var2;
            }

            this.R = var2;
         }
      }

      int var4 = var1.a;
      if (var1.b != 5 && var1.b != 6) {
         if (var4 >= 256) {
            this.s.b(19, var4);
         } else {
            this.s.a(18, var4);
         }
      } else {
         this.s.b(20, var4);
      }
   }

   public final void visitIincInsn(int var1, int var2) {
      if (this.Q != null && this.N == 0) {
         this.Q.f.a(132, var1, (co)null, (cu)null);
      }

      int var3;
      if (this.N != 2 && (var3 = var1 + 1) > this.u) {
         this.u = var3;
      }

      if (var1 <= 255 && var2 <= 127 && var2 >= -128) {
         this.s.a(132).a(var1, var2);
      } else {
         this.s.a(196).b(132, var1).b(var2);
      }
   }

   public final void visitTableSwitchInsn(int var1, int var2, cv var3, cv[] var4) {
      int var5 = this.s.b;
      this.s.a(170);
      ck var10000 = this.s;
      var10000.b += (4 - this.s.b % 4) % 4;
      var3.a(this.s, var5, true);
      this.s.c(var1).c(var2);

      for(int var6 = 0; var6 < var4.length; ++var6) {
         var4[var6].a(this.s, var5, true);
      }

      this.a(var3, var4);
   }

   public final void visitLookupSwitchInsn(cv var1, int[] var2, cv[] var3) {
      int var4 = this.s.b;
      this.s.a(171);
      ck var10000 = this.s;
      var10000.b += (4 - this.s.b % 4) % 4;
      var1.a(this.s, var4, true);
      this.s.c(var3.length);

      for(int var5 = 0; var5 < var3.length; ++var5) {
         this.s.c(var2[var5]);
         var3[var5].a(this.s, var4, true);
      }

      this.a(var1, var3);
   }

   private void a(cv var1, cv[] var2) {
      if (this.Q != null) {
         if (this.N == 0) {
            this.Q.f.a(171, 0, (co)null, (cu)null);
            this.a(0, var1);
            cv var10000 = var1.a();
            var10000.a |= 16;

            for(int var4 = 0; var4 < var2.length; ++var4) {
               this.a(0, var2[var4]);
               var10000 = var2[var4].a();
               var10000.a |= 16;
            }
         } else {
            --this.R;
            this.a(this.R, var1);

            for(int var3 = 0; var3 < var2.length; ++var3) {
               this.a(this.R, var2[var3]);
            }
         }

         this.b();
      }

   }

   public final void visitMultiANewArrayInsn(String var1, int var2) {
      cu var3 = this.b.b(var1);
      if (this.Q != null) {
         if (this.N == 0) {
            this.Q.f.a(197, var2, this.b, var3);
         } else {
            this.R += 1 - var2;
         }
      }

      this.s.b(197, var3.a).a(var2);
   }

   public final void visitTryCatchBlock(cv var1, cv var2, cv var3, String var4) {
      ++this.B;
      ct var5;
      (var5 = new ct()).a = var1;
      var5.b = var2;
      var5.c = var3;
      var5.d = var4;
      var5.e = var4 != null ? this.b.c(var4) : 0;
      if (this.D == null) {
         this.C = var5;
      } else {
         this.D.f = var5;
      }

      this.D = var5;
   }

   public final void visitLocalVariable(String var1, String var2, String var3, cv var4, cv var5, int var6) {
      if (var3 != null) {
         if (this.H == null) {
            this.H = new ck();
         }

         ++this.G;
         this.H.b(var4.c).b(var5.c - var4.c).b(this.b.a(var1)).b(this.b.a(var3)).b(var6);
      }

      if (this.F == null) {
         this.F = new ck();
      }

      ++this.E;
      this.F.b(var4.c).b(var5.c - var4.c).b(this.b.a(var1)).b(this.b.a(var2)).b(var6);
      if (this.N != 2) {
         int var7 = var2.charAt(0);
         int var10001 = var7 != 74 && var7 != 68 ? 1 : 2;
         int var10000 = var6 + (var7 != 74 && var7 != 68 ? 1 : 2);
         var7 = var6 + var10001;
         if (var10000 > this.u) {
            this.u = var7;
         }
      }

   }

   public final void visitLineNumber(int var1, cv var2) {
      if (this.J == null) {
         this.J = new ck();
      }

      ++this.I;
      this.J.b(var2.c);
      this.J.b(var1);
   }

   public final void visitMaxs(int var1, int var2) {
      if (this.N == 0) {
         for(ct var18 = this.C; var18 != null; var18 = var18.f) {
            cv var24 = var18.a.a();
            cv var31 = var18.c.a();
            cv var39 = var18.b.a();
            String var42 = var18.d == null ? "java/lang/Throwable" : var18.d;
            int var44 = 24117248 | this.b.d(var42);

            for(var31.a |= 16; var24 != var39; var24 = var24.g) {
               cp var48;
               (var48 = new cp()).a = var44;
               var48.b = var31;
               var48.c = var24.h;
               var24.h = var48;
            }
         }

         cs var25 = this.O.f;
         cA[] var32 = cA.c(this.k);
         var25.a(this.b, this.h, var32, this.u);
         this.a(var25);
         int var40 = 0;
         cv var43 = this.O;

         while(var43 != null) {
            cv var45 = var43;
            var43 = var43.i;
            var45.i = null;
            var25 = var45.f;
            if ((var45.a & 16) != 0) {
               var45.a |= 32;
            }

            var45.a |= 64;
            int var49;
            if ((var49 = var25.d.length + var45.e) > var40) {
               var40 = var49;
            }

            for(cp var19 = var45.h; var19 != null; var19 = var19.c) {
               cv var33 = var19.b.a();
               int var9 = var19.a;
               cs var8 = var33.f;
               co var50 = this.b;
               cs var46 = var25;
               boolean var10 = false;
               int var11 = var25.c.length;
               int var12 = var25.d.length;
               if (var8.c == null) {
                  var8.c = new int[var11];
                  var10 = true;
               }

               for(int var13 = 0; var13 < var11; ++var13) {
                  int var14;
                  if (var46.e != null && var13 < var46.e.length && (var14 = var46.e[var13]) != 0) {
                     int var15 = var14 & -268435456;
                     int var16;
                     if ((var16 = var14 & 251658240) == 33554432) {
                        var14 = var15 + var46.c[var14 & 16777215];
                     } else if (var16 == 50331648) {
                        var14 = var15 + var46.d[var12 - (var14 & 16777215)];
                     } else {
                        var14 = var14;
                     }
                  } else {
                     var14 = var46.c[var13];
                  }

                  if (var46.h != null) {
                     var14 = var46.a(var50, var14);
                  }

                  var10 |= cs.a(var50, var14, var8.c, var13);
               }

               if (var9 > 0) {
                  for(int var56 = 0; var56 < var11; ++var56) {
                     int var61 = var46.c[var56];
                     var10 |= cs.a(var50, var61, var8.c, var56);
                  }

                  if (var8.d == null) {
                     var8.d = new int[1];
                     var10 = true;
                  }

                  var10 |= cs.a(var50, var9, (int[])var8.d, 0);
               } else {
                  var9 = var46.d.length + var46.b.d;
                  if (var8.d == null) {
                     var8.d = new int[var9 + var46.g];
                     var10 = true;
                  }

                  for(int var54 = 0; var54 < var9; ++var54) {
                     int var58 = var46.d[var54];
                     if (var46.h != null) {
                        var58 = var46.a(var50, var58);
                     }

                     var10 |= cs.a(var50, var58, var8.d, var54);
                  }

                  for(int var55 = 0; var55 < var46.g; ++var55) {
                     int var59;
                     int var62 = (var59 = var46.f[var55]) & -268435456;
                     int var63;
                     if ((var63 = var59 & 251658240) == 33554432) {
                        var59 = var62 + var46.c[var59 & 16777215];
                     } else if (var63 == 50331648) {
                        var59 = var62 + var46.d[var12 - (var59 & 16777215)];
                     } else {
                        var59 = var59;
                     }

                     if (var46.h != null) {
                        var59 = var46.a(var50, var59);
                     }

                     var10 |= cs.a(var50, var59, var8.d, var9 + var55);
                  }
               }

               if (var10 && var33.i == null) {
                  var33.i = var43;
                  var43 = var33;
               }
            }
         }

         this.t = var40;

         for(cv var47 = this.O; var47 != null; var47 = var47.g) {
            var25 = var47.f;
            if ((var47.a & 32) != 0) {
               this.a(var25);
            }

            if ((var47.a & 64) == 0) {
               cv var51 = var47.g;
               var1 = var47.c;
               int var34;
               if ((var34 = (var51 == null ? this.s.b : var51.c) - 1) >= var1) {
                  for(int var52 = var1; var52 < var34; ++var52) {
                     this.s.a[var52] = 0;
                  }

                  this.s.a[var34] = -65;
                  this.a(var1, 0, 1);
                  this.A[this.z++] = 24117248 | this.b.d("java/lang/Throwable");
                  this.c();
               }
            }
         }

      } else if (this.N != 1) {
         this.t = var1;
         this.u = var2;
      } else {
         for(ct var17 = this.C; var17 != null; var17 = var17.f) {
            cv var21 = var17.a;
            cv var3 = var17.c;

            for(cv var4 = var17.b; var21 != var4; var21 = var21.g) {
               cp var5;
               (var5 = new cp()).a = Integer.MAX_VALUE;
               var5.b = var3;
               if ((var21.a & 128) == 0) {
                  var5.c = var21.h;
                  var21.h = var5;
               } else {
                  var5.c = var21.h.c.c;
                  var21.h.c.c = var5;
               }
            }
         }

         if (this.M > 0) {
            var2 = 0;
            this.O.a((cv)null, 1L, this.M);

            for(cv var28 = this.O; var28 != null; var28 = var28.g) {
               cv var35;
               if ((var28.a & 128) != 0 && ((var35 = var28.h.c.b).a & 1024) == 0) {
                  ++var2;
                  var35.a((cv)null, (long)var2 / 32L << 32 | 1L << var2 % 32, this.M);
               }
            }

            for(cv var29 = this.O; var29 != null; var29 = var29.g) {
               if ((var29.a & 128) != 0) {
                  for(cv var36 = this.O; var36 != null; var36 = var36.g) {
                     var36.a &= -1025;
                  }

                  var29.h.c.b.a(var29, 0L, this.M);
               }
            }
         }

         var2 = 0;
         cv var30 = this.O;

         while(var30 != null) {
            cv var37 = var30;
            var30 = var30.i;
            int var6;
            int var41;
            if ((var6 = (var41 = var37.d) + var37.e) > var2) {
               var2 = var6;
            }

            cp var7 = var37.h;
            if ((var37.a & 128) != 0) {
               var7 = var7.c;
            }

            for(; var7 != null; var7 = var7.c) {
               if (((var37 = var7.b).a & 8) == 0) {
                  var37.d = var7.a == Integer.MAX_VALUE ? 1 : var41 + var7.a;
                  var37.a |= 8;
                  var37.i = var30;
                  var30 = var37;
               }
            }
         }

         this.t = var2;
      }
   }

   public final void visitEnd() {
   }

   static int a(String var0) {
      int var1 = 1;
      int var2 = 1;

      char var3;
      while((var3 = var0.charAt(var2++)) != ')') {
         if (var3 == 'L') {
            while(var0.charAt(var2++) != ';') {
            }

            ++var1;
         } else if (var3 != '[') {
            if (var3 != 'D' && var3 != 'J') {
               ++var1;
            } else {
               var1 += 2;
            }
         } else {
            while((var3 = var0.charAt(var2)) == '[') {
               ++var2;
            }

            if (var3 == 'D' || var3 == 'J') {
               --var1;
            }
         }
      }

      var3 = var0.charAt(var2);
      return var1 << 2 | (var3 == 'V' ? 0 : (var3 != 'D' && var3 != 'J' ? 1 : 2));
   }

   private void a(int var1, cv var2) {
      cp var3;
      (var3 = new cp()).a = var1;
      var3.b = var2;
      var3.c = this.Q.h;
      this.Q.h = var3;
   }

   private void b() {
      if (this.N == 0) {
         cv var1;
         (var1 = new cv()).f = new cs();
         var1.f.b = var1;
         var1.a(this.s.b, this.s.a);
         this.P.g = var1;
         this.P = var1;
      } else {
         this.Q.e = this.S;
      }

      this.Q = null;
   }

   private void a(cs var1) {
      int var2 = 0;
      int var3 = 0;
      int var4 = 0;
      int[] var5 = var1.c;
      int[] var6 = var1.d;

      for(int var7 = 0; var7 < var5.length; ++var7) {
         int var8;
         if ((var8 = var5[var7]) == 16777216) {
            ++var2;
         } else {
            var3 += var2 + 1;
            var2 = 0;
         }

         if (var8 == 16777220 || var8 == 16777219) {
            ++var7;
         }
      }

      for(int var9 = 0; var9 < var6.length; ++var9) {
         int var12 = var6[var9];
         ++var4;
         if (var12 == 16777220 || var12 == 16777219) {
            ++var9;
         }
      }

      this.a(var1.b.c, var3, var4);

      for(int var10 = 0; var3 > 0; --var3) {
         int var13 = var5[var10];
         this.A[this.z++] = var13;
         if (var13 == 16777220 || var13 == 16777219) {
            ++var10;
         }

         ++var10;
      }

      for(int var11 = 0; var11 < var6.length; ++var11) {
         int var14 = var6[var11];
         this.A[this.z++] = var14;
         if (var14 == 16777220 || var14 == 16777219) {
            ++var11;
         }
      }

      this.c();
   }

   private void a(int var1, int var2, int var3) {
      int var4 = var2 + 3 + var3;
      if (this.A == null || this.A.length < var4) {
         this.A = new int[var4];
      }

      this.A[0] = var1;
      this.A[1] = var2;
      this.A[2] = var3;
      this.z = 3;
   }

   private void c() {
      if (this.y != null) {
         if (this.w == null) {
            this.w = new ck();
         }

         this.d();
         ++this.v;
      }

      this.y = this.A;
      this.A = null;
   }

   private void d() {
      int var1 = this.A[1];
      int var2 = this.A[2];
      if ((this.b.b & '\uffff') < 50) {
         this.w.b(this.A[0]).b(var1);
         this.a(3, var1 + 3);
         this.w.b(var2);
         this.a(var1 + 3, var1 + 3 + var2);
      } else {
         int var3 = this.y[1];
         int var4 = 255;
         int var5 = 0;
         int var6;
         if (this.v == 0) {
            var6 = this.A[0];
         } else {
            var6 = this.A[0] - this.y[0] - 1;
         }

         if (var2 == 0) {
            switch (var5 = var1 - var3) {
               case -3:
               case -2:
               case -1:
                  var4 = 248;
                  var3 = var1;
                  break;
               case 0:
                  var4 = var6 < 64 ? 0 : 251;
                  break;
               case 1:
               case 2:
               case 3:
                  var4 = 252;
            }
         } else if (var1 == var3 && var2 == 1) {
            var4 = var6 < 63 ? 64 : 247;
         }

         if (var4 != 255) {
            int var7 = 3;

            for(int var8 = 0; var8 < var3; ++var8) {
               if (this.A[var7] != this.y[var7]) {
                  var4 = 255;
                  break;
               }

               ++var7;
            }
         }

         switch (var4) {
            case 0:
               this.w.a(var6);
               return;
            case 64:
               this.w.a(var6 + 64);
               this.a(var1 + 3, var1 + 4);
               return;
            case 247:
               this.w.a(247).b(var6);
               this.a(var1 + 3, var1 + 4);
               return;
            case 248:
               this.w.a(var5 + 251).b(var6);
               return;
            case 251:
               this.w.a(251).b(var6);
               return;
            case 252:
               this.w.a(var5 + 251).b(var6);
               this.a(var3 + 3, var1 + 3);
               return;
            default:
               this.w.a(255).b(var6).b(var1);
               this.a(3, var1 + 3);
               this.w.b(var2);
               this.a(var1 + 3, var1 + 3 + var2);
         }
      }
   }

   private void a(int var1, int var2) {
      for(int var6 = var1; var6 < var2; ++var6) {
         int var3;
         int var4;
         if ((var4 = (var3 = this.A[var6]) & -268435456) == 0) {
            int var8 = var3 & 1048575;
            switch (var3 & 267386880) {
               case 24117248:
                  this.w.a(7).b(this.b.c(this.b.e[var8].e));
                  break;
               case 25165824:
                  this.w.a(8).b(this.b.e[var8].c);
                  break;
               default:
                  this.w.a(var8);
            }
         } else {
            StringBuffer var5 = new StringBuffer();
            var4 >>= 28;

            while(var4-- > 0) {
               var5.append('[');
            }

            if ((var3 & 267386880) == 24117248) {
               var5.append('L');
               var5.append(this.b.e[var3 & 1048575].e);
               var5.append(';');
            } else {
               switch (var3 & 15) {
                  case 1:
                     var5.append('I');
                     break;
                  case 2:
                     var5.append('F');
                     break;
                  case 3:
                     var5.append('D');
                     break;
                  case 4:
                  case 5:
                  case 6:
                  case 7:
                  case 8:
                  default:
                     var5.append('J');
                     break;
                  case 9:
                     var5.append('Z');
                     break;
                  case 10:
                     var5.append('B');
                     break;
                  case 11:
                     var5.append('C');
                     break;
                  case 12:
                     var5.append('S');
               }
            }

            this.w.a(7).b(this.b.c(var5.toString()));
         }
      }

   }

   private void a(Object var1) {
      if (var1 instanceof String) {
         this.w.a(7).b(this.b.c((String)var1));
      } else if (var1 instanceof Integer) {
         this.w.a((Integer)var1);
      } else {
         this.w.a(8).b(((cv)var1).c);
      }
   }

   final int a() {
      if (this.d != 0) {
         return 6 + this.e;
      } else {
         if (this.L) {
            this.e();
         }

         int var1 = 8;
         if (this.s.b > 0) {
            this.b.a("Code");
            var1 = 8 + 18 + this.s.b + 8 * this.B;
            if (this.F != null) {
               this.b.a("LocalVariableTable");
               var1 += 8 + this.F.b;
            }

            if (this.H != null) {
               this.b.a("LocalVariableTypeTable");
               var1 += 8 + this.H.b;
            }

            if (this.J != null) {
               this.b.a("LineNumberTable");
               var1 += 8 + this.J.b;
            }

            if (this.w != null) {
               boolean var2 = (this.b.b & '\uffff') >= 50;
               this.b.a(var2 ? "StackMapTable" : "StackMap");
               var1 += 8 + this.w.b;
            }

            if (this.K != null) {
               var1 += this.K.a(this.b, this.s.a, this.s.b, this.t, this.u);
            }
         }

         if (this.f > 0) {
            this.b.a("Exceptions");
            var1 += 8 + 2 * this.f;
         }

         if ((this.h & 4096) != 0 && (this.b.b & '\uffff') < 49) {
            this.b.a("Synthetic");
            var1 += 6;
         }

         if ((this.h & 131072) != 0) {
            this.b.a("Deprecated");
            var1 += 6;
         }

         if (this.c != null) {
            this.b.a("Signature");
            this.b.a(this.c);
            var1 += 8;
         }

         if (this.l != null) {
            this.b.a("AnnotationDefault");
            var1 += 6 + this.l.b;
         }

         if (this.m != null) {
            this.b.a("RuntimeVisibleAnnotations");
            var1 += 8 + this.m.b();
         }

         if (this.n != null) {
            this.b.a("RuntimeInvisibleAnnotations");
            var1 += 8 + this.n.b();
         }

         if (this.o != null) {
            this.b.a("RuntimeVisibleParameterAnnotations");
            var1 += 7 + 2 * (this.o.length - this.q);

            for(int var3 = this.o.length - 1; var3 >= this.q; --var3) {
               var1 += this.o[var3] == null ? 0 : this.o[var3].b();
            }
         }

         if (this.p != null) {
            this.b.a("RuntimeInvisibleParameterAnnotations");
            var1 += 7 + 2 * (this.p.length - this.q);

            for(int var4 = this.p.length - 1; var4 >= this.q; --var4) {
               var1 += this.p[var4] == null ? 0 : this.p[var4].b();
            }
         }

         if (this.r != null) {
            var1 += this.r.a(this.b, (byte[])null, 0, -1, -1);
         }

         return var1;
      }
   }

   final void a(ck var1) {
      var1.b(this.h).b(this.i).b(this.j);
      if (this.d != 0) {
         var1.a(((cm)null).a, this.d, this.e);
      } else {
         int var2 = 0;
         if (this.s.b > 0) {
            ++var2;
         }

         if (this.f > 0) {
            ++var2;
         }

         if ((this.h & 4096) != 0 && (this.b.b & '\uffff') < 49) {
            ++var2;
         }

         if ((this.h & 131072) != 0) {
            ++var2;
         }

         if (this.c != null) {
            ++var2;
         }

         if (this.l != null) {
            ++var2;
         }

         if (this.m != null) {
            ++var2;
         }

         if (this.n != null) {
            ++var2;
         }

         if (this.o != null) {
            ++var2;
         }

         if (this.p != null) {
            ++var2;
         }

         if (this.r != null) {
            var2 += this.r.a();
         }

         var1.b(var2);
         if (this.s.b > 0) {
            var2 = 12 + this.s.b + 8 * this.B;
            if (this.F != null) {
               var2 += 8 + this.F.b;
            }

            if (this.H != null) {
               var2 += 8 + this.H.b;
            }

            if (this.J != null) {
               var2 += 8 + this.J.b;
            }

            if (this.w != null) {
               var2 += 8 + this.w.b;
            }

            if (this.K != null) {
               var2 += this.K.a(this.b, this.s.a, this.s.b, this.t, this.u);
            }

            var1.b(this.b.a("Code")).c(var2);
            var1.b(this.t).b(this.u);
            var1.c(this.s.b).a(this.s.a, 0, this.s.b);
            var1.b(this.B);
            if (this.B > 0) {
               for(ct var4 = this.C; var4 != null; var4 = var4.f) {
                  var1.b(var4.a.c).b(var4.b.c).b(var4.c.c).b(var4.e);
               }
            }

            var2 = 0;
            if (this.F != null) {
               ++var2;
            }

            if (this.H != null) {
               ++var2;
            }

            if (this.J != null) {
               ++var2;
            }

            if (this.w != null) {
               ++var2;
            }

            if (this.K != null) {
               var2 += this.K.a();
            }

            var1.b(var2);
            if (this.F != null) {
               var1.b(this.b.a("LocalVariableTable"));
               var1.c(this.F.b + 2).b(this.E);
               var1.a(this.F.a, 0, this.F.b);
            }

            if (this.H != null) {
               var1.b(this.b.a("LocalVariableTypeTable"));
               var1.c(this.H.b + 2).b(this.G);
               var1.a(this.H.a, 0, this.H.b);
            }

            if (this.J != null) {
               var1.b(this.b.a("LineNumberTable"));
               var1.c(this.J.b + 2).b(this.I);
               var1.a(this.J.a, 0, this.J.b);
            }

            if (this.w != null) {
               var2 = (this.b.b & '\uffff') >= 50;
               var1.b(this.b.a(var2 ? "StackMapTable" : "StackMap"));
               var1.c(this.w.b + 2).b(this.v);
               var1.a(this.w.a, 0, this.w.b);
            }

            if (this.K != null) {
               this.K.a(this.b, this.s.a, this.s.b, this.u, this.t, var1);
            }
         }

         if (this.f > 0) {
            var1.b(this.b.a("Exceptions")).c(2 * this.f + 2);
            var1.b(this.f);

            for(int var7 = 0; var7 < this.f; ++var7) {
               var1.b(this.g[var7]);
            }
         }

         if ((this.h & 4096) != 0 && (this.b.b & '\uffff') < 49) {
            var1.b(this.b.a("Synthetic")).c(0);
         }

         if ((this.h & 131072) != 0) {
            var1.b(this.b.a("Deprecated")).c(0);
         }

         if (this.c != null) {
            var1.b(this.b.a("Signature")).c(2).b(this.b.a(this.c));
         }

         if (this.l != null) {
            var1.b(this.b.a("AnnotationDefault"));
            var1.c(this.l.b);
            var1.a(this.l.a, 0, this.l.b);
         }

         if (this.m != null) {
            var1.b(this.b.a("RuntimeVisibleAnnotations"));
            this.m.a(var1);
         }

         if (this.n != null) {
            var1.b(this.b.a("RuntimeInvisibleAnnotations"));
            this.n.a(var1);
         }

         if (this.o != null) {
            var1.b(this.b.a("RuntimeVisibleParameterAnnotations"));
            ci.a(this.o, this.q, var1);
         }

         if (this.p != null) {
            var1.b(this.b.a("RuntimeInvisibleParameterAnnotations"));
            ci.a(this.p, this.q, var1);
         }

         if (this.r != null) {
            this.r.a(this.b, (byte[])null, 0, -1, -1, var1);
         }

      }
   }

   private void e() {
      byte[] var1 = this.s.a;
      int[] var2 = new int[0];
      int[] var3 = new int[0];
      boolean[] var4 = new boolean[this.s.b];
      int var5 = 3;

      do {
         if (var5 == 3) {
            var5 = 2;
         }

         int var6 = 0;

         while(var6 < var1.length) {
            int var7 = var1[var6] & 255;
            int var8 = 0;
            switch (co.a[var7]) {
               case 0:
               case 4:
                  ++var6;
                  break;
               case 1:
               case 3:
               case 10:
                  var6 += 2;
                  break;
               case 2:
               case 5:
               case 6:
               case 11:
               case 12:
                  var6 += 3;
                  break;
               case 7:
                  var6 += 5;
                  break;
               case 8:
                  int var9;
                  if (var7 > 201) {
                     var7 = var7 < 218 ? var7 - 49 : var7 - 20;
                     var9 = var6 + a(var1, var6 + 1);
                  } else {
                     var9 = var6 + b(var1, var6 + 1);
                  }

                  int var10;
                  if (((var10 = a(var2, var3, var6, var9)) < -32768 || var10 > 32767) && !var4[var6]) {
                     if (var7 != 167 && var7 != 168) {
                        var8 = 5;
                     } else {
                        var8 = 2;
                     }

                     var4[var6] = true;
                  }

                  var6 += 3;
                  break;
               case 9:
                  var6 += 5;
                  break;
               case 13:
                  if (var5 == 1) {
                     var8 = -(a(var2, var3, 0, var6) & 3);
                  } else if (!var4[var6]) {
                     var8 = var6 & 3;
                     var4[var6] = true;
                  }

                  int var18;
                  var6 = (var18 = var6 + 4 - (var6 & 3)) + 4 * (c(var1, var18 + 8) - c(var1, var18 + 4) + 1) + 12;
                  break;
               case 14:
                  if (var5 == 1) {
                     var8 = -(a(var2, var3, 0, var6) & 3);
                  } else if (!var4[var6]) {
                     var8 = var6 & 3;
                     var4[var6] = true;
                  }

                  int var17;
                  var6 = (var17 = var6 + 4 - (var6 & 3)) + 8 * c(var1, var17 + 4) + 8;
                  break;
               case 15:
               default:
                  var6 += 4;
                  break;
               case 16:
                  if ((var1[var6 + 1] & 255) == 132) {
                     var6 += 6;
                  } else {
                     var6 += 4;
                  }
            }

            if (var8 != 0) {
               int[] var11 = new int[var2.length + 1];
               int[] var36 = new int[var3.length + 1];
               System.arraycopy(var2, 0, var11, 0, var2.length);
               System.arraycopy(var3, 0, var36, 0, var3.length);
               var11[var2.length] = var6;
               var36[var3.length] = var8;
               var2 = var11;
               var3 = var36;
               if (var8 > 0) {
                  var5 = 3;
               }
            }
         }

         if (var5 < 3) {
            --var5;
         }
      } while(var5 != 0);

      ck var29 = new ck(this.s.b);
      int var19 = 0;

      label204:
      while(var19 < this.s.b) {
         int var30 = var1[var19] & 255;
         switch (co.a[var30]) {
            case 0:
            case 4:
               var29.a(var30);
               ++var19;
               continue;
            case 1:
            case 3:
            case 10:
               var29.a(var1, var19, 2);
               var19 += 2;
               continue;
            case 2:
            case 5:
            case 6:
            case 11:
            case 12:
               var29.a(var1, var19, 3);
               var19 += 3;
               continue;
            case 7:
               var29.a(var1, var19, 5);
               var19 += 5;
               continue;
            case 8:
               int var42;
               if (var30 > 201) {
                  var30 = var30 < 218 ? var30 - 49 : var30 - 20;
                  var42 = var19 + a(var1, var19 + 1);
               } else {
                  var42 = var19 + b(var1, var19 + 1);
               }

               int var51 = a(var2, var3, var19, var42);
               if (var4[var19]) {
                  if (var30 == 167) {
                     var29.a(200);
                  } else if (var30 == 168) {
                     var29.a(201);
                  } else {
                     var29.a(var30 <= 166 ? (var30 + 1 ^ 1) - 1 : var30 ^ 1);
                     var29.b(8);
                     var29.a(200);
                     var51 -= 3;
                  }

                  var29.c(var51);
               } else {
                  var29.a(var30);
                  var29.b(var51);
               }

               var19 += 3;
               continue;
            case 9:
               int var41 = var19 + c(var1, var19 + 1);
               int var50 = a(var2, var3, var19, var41);
               var29.a(var30);
               var29.c(var50);
               var19 += 5;
               continue;
            case 13:
               var5 = var19;
               int var23 = var19 + 4 - (var19 & 3);
               var29.a(170);
               var29.b += (4 - var29.b % 4) % 4;
               int var39 = var19 + c(var1, var23);
               int var24 = var23 + 4;
               int var48 = a(var2, var3, var19, var39);
               var29.c(var48);
               var30 = c(var1, var24);
               int var25 = var24 + 4;
               var29.c(var30);
               var30 = c(var1, var25) - var30 + 1;
               var19 = var25 + 4;
               var29.c(c(var1, var19 - 4));

               while(true) {
                  if (var30 <= 0) {
                     continue label204;
                  }

                  var39 = var5 + c(var1, var19);
                  var19 += 4;
                  var48 = a(var2, var3, var5, var39);
                  var29.c(var48);
                  --var30;
               }
            case 14:
               var5 = var19;
               int var20 = var19 + 4 - (var19 & 3);
               var29.a(171);
               var29.b += (4 - var29.b % 4) % 4;
               int var37 = var19 + c(var1, var20);
               int var21 = var20 + 4;
               int var46 = a(var2, var3, var19, var37);
               var29.c(var46);
               var30 = c(var1, var21);
               var19 = var21 + 4;
               var29.c(var30);

               while(true) {
                  if (var30 <= 0) {
                     continue label204;
                  }

                  var29.c(c(var1, var19));
                  var19 += 4;
                  var37 = var5 + c(var1, var19);
                  var19 += 4;
                  var46 = a(var2, var3, var5, var37);
                  var29.c(var46);
                  --var30;
               }
            case 15:
            default:
               var29.a(var1, var19, 4);
               var19 += 4;
               continue;
            case 16:
         }

         if ((var1[var19 + 1] & 255) == 132) {
            var29.a(var1, var19, 6);
            var19 += 6;
         } else {
            var29.a(var1, var19, 4);
            var19 += 4;
         }
      }

      if (this.v > 0) {
         if (this.N == 0) {
            this.v = 0;
            this.w = null;
            this.y = null;
            this.A = null;
            cs var34;
            (var34 = new cs()).b = this.O;
            cA[] var54 = cA.c(this.k);
            var34.a(this.b, this.h, var54, this.u);
            this.a(var34);

            for(cv var43 = this.O; var43 != null; var43 = var43.g) {
               var19 = var43.c - 3;
               if ((var43.a & 32) != 0 || var19 >= 0 && var4[var19]) {
                  a(var2, var3, var43);
                  this.a(var43.f);
               }
            }
         } else {
            this.b.k = true;
         }
      }

      for(ct var35 = this.C; var35 != null; var35 = var35.f) {
         a(var2, var3, var35.a);
         a(var2, var3, var35.b);
         a(var2, var3, var35.c);
      }

      for(int var14 = 0; var14 < 2; ++var14) {
         ck var55;
         if ((var55 = var14 == 0 ? this.F : this.H) != null) {
            var1 = var55.a;

            for(int var27 = 0; var27 < var55.b; var27 += 10) {
               int var44 = a(var1, var27);
               int var52 = a(var2, var3, 0, var44);
               a(var1, var27, var52);
               var44 += a(var1, var27 + 2);
               var52 = a(var2, var3, 0, var44) - var52;
               a(var1, var27 + 2, var52);
            }
         }
      }

      if (this.J != null) {
         var1 = this.J.a;

         for(int var28 = 0; var28 < this.J.b; var28 += 4) {
            a(var1, var28, a(var2, var3, 0, a(var1, var28)));
         }
      }

      this.s = var29;
   }

   private static int a(byte[] var0, int var1) {
      return (var0[var1] & 255) << 8 | var0[var1 + 1] & 255;
   }

   private static short b(byte[] var0, int var1) {
      return (short)((var0[var1] & 255) << 8 | var0[var1 + 1] & 255);
   }

   private static int c(byte[] var0, int var1) {
      return (var0[var1] & 255) << 24 | (var0[var1 + 1] & 255) << 16 | (var0[var1 + 2] & 255) << 8 | var0[var1 + 3] & 255;
   }

   private static void a(byte[] var0, int var1, int var2) {
      var0[var1] = (byte)(var2 >>> 8);
      var0[var1 + 1] = (byte)var2;
   }

   private static int a(int[] var0, int[] var1, int var2, int var3) {
      int var4 = var3 - var2;

      for(int var5 = 0; var5 < var0.length; ++var5) {
         if (var2 < var0[var5] && var0[var5] <= var3) {
            var4 += var1[var5];
         } else if (var3 < var0[var5] && var0[var5] <= var2) {
            var4 -= var1[var5];
         }
      }

      return var4;
   }

   private static void a(int[] var0, int[] var1, cv var2) {
      if ((var2.a & 4) == 0) {
         var2.c = a(var0, var1, 0, var2.c);
         var2.a |= 4;
      }

   }
}
