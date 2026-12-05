final class cs {
   static final int[] a;
   cv b;
   int[] c;
   int[] d;
   int[] e;
   int[] f;
   int g;
   private int i;
   int[] h;

   private int a(int var1) {
      if (this.e != null && var1 < this.e.length) {
         int var2;
         if ((var2 = this.e[var1]) == 0) {
            var2 = this.e[var1] = 33554432 | var1;
         }

         return var2;
      } else {
         return 33554432 | var1;
      }
   }

   private void a(int var1, int var2) {
      if (this.e == null) {
         this.e = new int[10];
      }

      int var3 = this.e.length;
      if (var1 >= var3) {
         int[] var4 = new int[Math.max(var1 + 1, 2 * var3)];
         System.arraycopy(this.e, 0, var4, 0, var3);
         this.e = var4;
      }

      this.e[var1] = var2;
   }

   private void b(int var1) {
      if (this.f == null) {
         this.f = new int[10];
      }

      int var2 = this.f.length;
      if (this.g >= var2) {
         int[] var3 = new int[Math.max(this.g + 1, 2 * var2)];
         System.arraycopy(this.f, 0, var3, 0, var2);
         this.f = var3;
      }

      this.f[this.g++] = var1;
      int var4;
      if ((var4 = this.b.d + this.g) > this.b.e) {
         this.b.e = var4;
      }

   }

   private void a(co var1, String var2) {
      int var3;
      if ((var3 = b(var1, var2)) != 0) {
         this.b(var3);
         if (var3 == 16777220 || var3 == 16777219) {
            this.b(16777216);
         }
      }

   }

   private static int b(co var0, String var1) {
      int var2 = var1.charAt(0) == '(' ? var1.indexOf(41) + 1 : 0;
      switch (var1.charAt(var2)) {
         case 'B':
         case 'C':
         case 'I':
         case 'S':
         case 'Z':
            return 16777217;
         case 'D':
            return 16777219;
         case 'E':
         case 'G':
         case 'H':
         case 'K':
         case 'M':
         case 'N':
         case 'O':
         case 'P':
         case 'Q':
         case 'R':
         case 'T':
         case 'U':
         case 'W':
         case 'X':
         case 'Y':
         default:
            int var3;
            for(var3 = var2 + 1; var1.charAt(var3) == '['; ++var3) {
            }

            int var4;
            switch (var1.charAt(var3)) {
               case 'B':
                  var4 = 16777226;
                  break;
               case 'C':
                  var4 = 16777227;
                  break;
               case 'D':
                  var4 = 16777219;
                  break;
               case 'E':
               case 'G':
               case 'H':
               case 'K':
               case 'L':
               case 'M':
               case 'N':
               case 'O':
               case 'P':
               case 'Q':
               case 'R':
               case 'T':
               case 'U':
               case 'V':
               case 'W':
               case 'X':
               case 'Y':
               default:
                  var1 = var1.substring(var3 + 1, var1.length() - 1);
                  var4 = 24117248 | var0.d(var1);
                  break;
               case 'F':
                  var4 = 16777218;
                  break;
               case 'I':
                  var4 = 16777217;
                  break;
               case 'J':
                  var4 = 16777220;
                  break;
               case 'S':
                  var4 = 16777228;
                  break;
               case 'Z':
                  var4 = 16777225;
            }

            return var3 - var2 << 28 | var4;
         case 'F':
            return 16777218;
         case 'J':
            return 16777220;
         case 'L':
            var1 = var1.substring(var2 + 1, var1.length() - 1);
            return 24117248 | var0.d(var1);
         case 'V':
            return 0;
      }
   }

   private int a() {
      return this.g > 0 ? this.f[--this.g] : 50331648 | -(--this.b.d);
   }

   private void c(int var1) {
      if (this.g >= var1) {
         this.g -= var1;
      } else {
         cv var10000 = this.b;
         var10000.d -= var1 - this.g;
         this.g = 0;
      }
   }

   private void a(String var1) {
      char var2;
      if ((var2 = var1.charAt(0)) == '(') {
         this.c((cy.a(var1) >> 2) - 1);
      } else if (var2 != 'J' && var2 != 'D') {
         this.c(1);
      } else {
         this.c(2);
      }
   }

   int a(co var1, int var2) {
      int var7;
      if (var2 == 16777222) {
         var7 = 24117248 | var1.d(var1.f);
      } else {
         if ((var2 & -1048576) != 25165824) {
            return var2;
         }

         String var3 = var1.e[var2 & 1048575].e;
         var7 = 24117248 | var1.d(var3);
      }

      for(int var8 = 0; var8 < this.i; ++var8) {
         int var4;
         int var5 = (var4 = this.h[var8]) & -268435456;
         int var6;
         if ((var6 = var4 & 251658240) == 33554432) {
            var4 = var5 + this.c[var4 & 16777215];
         } else if (var6 == 50331648) {
            var4 = var5 + this.d[this.d.length - (var4 & 16777215)];
         }

         if (var2 == var4) {
            return var7;
         }
      }

      return var2;
   }

   final void a(co var1, int var2, cA[] var3, int var4) {
      this.c = new int[var4];
      this.d = new int[0];
      int var5 = 0;
      if ((var2 & 8) == 0) {
         if ((var2 & 262144) == 0) {
            ++var5;
            this.c[0] = 24117248 | var1.d(var1.f);
         } else {
            ++var5;
            this.c[0] = 16777222;
         }
      }

      for(int var7 = 0; var7 < var3.length; ++var7) {
         int var6 = b(var1, var3[var7].b());
         this.c[var5++] = var6;
         if (var6 == 16777220 || var6 == 16777219) {
            this.c[var5++] = 16777216;
         }
      }

      while(var5 < var4) {
         this.c[var5++] = 16777216;
      }

   }

   final void a(int var1, int var2, co var3, cu var4) {
      switch (var1) {
         case 0:
         case 116:
         case 117:
         case 118:
         case 119:
         case 145:
         case 146:
         case 147:
         case 167:
         case 177:
            return;
         case 1:
            this.b(16777221);
            return;
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 16:
         case 17:
         case 21:
            this.b(16777217);
            return;
         case 9:
         case 10:
         case 22:
            this.b(16777220);
            this.b(16777216);
            return;
         case 11:
         case 12:
         case 13:
         case 23:
            this.b(16777218);
            return;
         case 14:
         case 15:
         case 24:
            this.b(16777219);
            this.b(16777216);
            return;
         case 18:
            switch (var4.b) {
               case 3:
                  this.b(16777217);
                  return;
               case 4:
                  this.b(16777218);
                  return;
               case 5:
                  this.b(16777220);
                  this.b(16777216);
                  return;
               case 6:
                  this.b(16777219);
                  this.b(16777216);
                  return;
               case 7:
                  this.b(24117248 | var3.d("java/lang/Class"));
                  return;
               default:
                  this.b(24117248 | var3.d("java/lang/String"));
                  return;
            }
         case 19:
         case 20:
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         case 31:
         case 32:
         case 33:
         case 34:
         case 35:
         case 36:
         case 37:
         case 38:
         case 39:
         case 40:
         case 41:
         case 42:
         case 43:
         case 44:
         case 45:
         case 59:
         case 60:
         case 61:
         case 62:
         case 63:
         case 64:
         case 65:
         case 66:
         case 67:
         case 68:
         case 69:
         case 70:
         case 71:
         case 72:
         case 73:
         case 74:
         case 75:
         case 76:
         case 77:
         case 78:
         case 186:
         case 196:
         case 197:
         default:
            this.c(var2);
            this.a(var3, var4.e);
            break;
         case 25:
            this.b(this.a(var2));
            return;
         case 46:
         case 51:
         case 52:
         case 53:
            this.c(2);
            this.b(16777217);
            return;
         case 47:
         case 143:
            this.c(2);
            this.b(16777220);
            this.b(16777216);
            return;
         case 48:
            this.c(2);
            this.b(16777218);
            return;
         case 49:
         case 138:
            this.c(2);
            this.b(16777219);
            this.b(16777216);
            return;
         case 50:
            this.c(1);
            int var32 = this.a();
            this.b(var32 + -268435456);
            return;
         case 54:
         case 56:
         case 58:
            int var31 = this.a();
            this.a(var2, var31);
            if (var2 > 0 && ((var1 = this.a(var2 - 1)) == 16777220 || var1 == 16777219)) {
               this.a(var2 - 1, 16777216);
               return;
            }
            break;
         case 55:
         case 57:
            this.c(1);
            int var30 = this.a();
            this.a(var2, var30);
            this.a(var2 + 1, 16777216);
            if (var2 > 0 && ((var1 = this.a(var2 - 1)) == 16777220 || var1 == 16777219)) {
               this.a(var2 - 1, 16777216);
               return;
            }
            break;
         case 79:
         case 81:
         case 83:
         case 84:
         case 85:
         case 86:
            this.c(3);
            return;
         case 80:
         case 82:
            this.c(4);
            return;
         case 87:
         case 153:
         case 154:
         case 155:
         case 156:
         case 157:
         case 158:
         case 170:
         case 171:
         case 172:
         case 174:
         case 176:
         case 191:
         case 194:
         case 195:
         case 198:
         case 199:
            this.c(1);
            return;
         case 88:
         case 159:
         case 160:
         case 161:
         case 162:
         case 163:
         case 164:
         case 165:
         case 166:
         case 173:
         case 175:
            this.c(2);
            return;
         case 89:
            int var29 = this.a();
            this.b(var29);
            this.b(var29);
            return;
         case 90:
            int var28 = this.a();
            var1 = this.a();
            this.b(var28);
            this.b(var1);
            this.b(var28);
            return;
         case 91:
            int var27 = this.a();
            var1 = this.a();
            var2 = this.a();
            this.b(var27);
            this.b(var2);
            this.b(var1);
            this.b(var27);
            return;
         case 92:
            int var26 = this.a();
            var1 = this.a();
            this.b(var1);
            this.b(var26);
            this.b(var1);
            this.b(var26);
            return;
         case 93:
            int var25 = this.a();
            var1 = this.a();
            var2 = this.a();
            this.b(var1);
            this.b(var25);
            this.b(var2);
            this.b(var1);
            this.b(var25);
            return;
         case 94:
            int var24 = this.a();
            var1 = this.a();
            var2 = this.a();
            int var21 = this.a();
            this.b(var1);
            this.b(var24);
            this.b(var21);
            this.b(var2);
            this.b(var1);
            this.b(var24);
            return;
         case 95:
            int var23 = this.a();
            var1 = this.a();
            this.b(var23);
            this.b(var1);
            return;
         case 96:
         case 100:
         case 104:
         case 108:
         case 112:
         case 120:
         case 122:
         case 124:
         case 126:
         case 128:
         case 130:
         case 136:
         case 142:
         case 149:
         case 150:
            this.c(2);
            this.b(16777217);
            return;
         case 97:
         case 101:
         case 105:
         case 109:
         case 113:
         case 127:
         case 129:
         case 131:
            this.c(4);
            this.b(16777220);
            this.b(16777216);
            return;
         case 98:
         case 102:
         case 106:
         case 110:
         case 114:
         case 137:
         case 144:
            this.c(2);
            this.b(16777218);
            return;
         case 99:
         case 103:
         case 107:
         case 111:
         case 115:
            this.c(4);
            this.b(16777219);
            this.b(16777216);
            return;
         case 121:
         case 123:
         case 125:
            this.c(3);
            this.b(16777220);
            this.b(16777216);
            return;
         case 132:
            this.a(var2, 16777217);
            return;
         case 133:
         case 140:
            this.c(1);
            this.b(16777220);
            this.b(16777216);
            return;
         case 134:
            this.c(1);
            this.b(16777218);
            return;
         case 135:
         case 141:
            this.c(1);
            this.b(16777219);
            this.b(16777216);
            return;
         case 139:
         case 190:
         case 193:
            this.c(1);
            this.b(16777217);
            return;
         case 148:
         case 151:
         case 152:
            this.c(4);
            this.b(16777217);
            return;
         case 168:
         case 169:
            throw new RuntimeException("JSR/RET are not supported with computeFrames option");
         case 178:
            this.a(var3, var4.g);
            return;
         case 179:
            this.a(var4.g);
            return;
         case 180:
            this.c(1);
            this.a(var3, var4.g);
            return;
         case 181:
            this.a(var4.g);
            this.a();
            return;
         case 182:
         case 183:
         case 184:
         case 185:
            this.a(var4.g);
            if (var1 != 184) {
               int var5 = this.a();
               if (var1 == 183 && var4.f.charAt(0) == '<') {
                  var2 = var5;
                  if (this.h == null) {
                     this.h = new int[2];
                  }

                  var5 = this.h.length;
                  if (this.i >= var5) {
                     int[] var6 = new int[Math.max(this.i + 1, 2 * var5)];
                     System.arraycopy(this.h, 0, var6, 0, var5);
                     this.h = var6;
                  }

                  this.h[this.i++] = var2;
               }
            }

            this.a(var3, var4.g);
            return;
         case 187:
            this.b(25165824 | var3.a(var4.e, var2));
            return;
         case 188:
            this.a();
            switch (var2) {
               case 4:
                  this.b(285212681);
                  return;
               case 5:
                  this.b(285212683);
                  return;
               case 6:
                  this.b(285212674);
                  return;
               case 7:
                  this.b(285212675);
                  return;
               case 8:
                  this.b(285212682);
                  return;
               case 9:
                  this.b(285212684);
                  return;
               case 10:
                  this.b(285212673);
                  return;
               default:
                  this.b(285212676);
                  return;
            }
         case 189:
            String var8 = var4.e;
            this.a();
            if (var8.charAt(0) == '[') {
               this.a(var3, "[" + var8);
               return;
            }

            this.b(292552704 | var3.d(var8));
            return;
         case 192:
            String var7 = var4.e;
            this.a();
            if (var7.charAt(0) == '[') {
               this.a(var3, var7);
               return;
            }

            this.b(24117248 | var3.d(var7));
            return;
      }

   }

   static boolean a(co var0, int var1, int[] var2, int var3) {
      int var4;
      if ((var4 = var2[var3]) == var1) {
         return false;
      } else {
         if ((var1 & 268435455) == 16777221) {
            if (var4 == 16777221) {
               return false;
            }

            var1 = 16777221;
         }

         if (var4 == 0) {
            var2[var3] = var1;
            return true;
         } else {
            int var5;
            if ((var4 & 267386880) != 24117248 && (var4 & -268435456) == 0) {
               if (var4 == 16777221) {
                  var5 = (var1 & 267386880) != 24117248 && (var1 & -268435456) == 0 ? 16777216 : var1;
               } else {
                  var5 = 16777216;
               }
            } else {
               if (var1 == 16777221) {
                  return false;
               }

               if ((var1 & -1048576) == (var4 & -1048576)) {
                  if ((var4 & 267386880) == 24117248) {
                     var5 = var1 & -268435456 | 24117248 | var0.a(var1 & 1048575, var4 & 1048575);
                  } else {
                     var5 = 24117248 | var0.d("java/lang/Object");
                  }
               } else if ((var1 & 267386880) != 24117248 && (var1 & -268435456) == 0) {
                  var5 = 16777216;
               } else {
                  var5 = 24117248 | var0.d("java/lang/Object");
               }
            }

            if (var4 != var5) {
               var2[var3] = var5;
               return true;
            } else {
               return false;
            }
         }
      }
   }

   static {
      int[] var0 = new int[202];
      String var1 = "EFFFFFFFFGGFFFGGFFFEEFGFGFEEEEEEEEEEEEEEEEEEEEDEDEDDDDDCDCDEEEEEEEEEEEEEEEEEEEEBABABBBBDCFFFGGGEDCDCDCDCDCDCDCDCDCDCEEEEDDDDDDDCDCDCEFEFDDEEFFDEDEEEBDDBBDDDDDDCCCCCCCCEFEDDDCDCDEEEEEEEEEEFEEEEEEDDEEDDEE";

      for(int var2 = 0; var2 < 202; ++var2) {
         var0[var2] = var1.charAt(var2) - 69;
      }

      a = var0;
   }
}
