public final class cA {
   private static cA b = new cA(0);
   private static cA c = new cA(1);
   private static cA d = new cA(2);
   private static cA e = new cA(3);
   private static cA f = new cA(4);
   private static cA g = new cA(5);
   private static cA h = new cA(6);
   private static cA i = new cA(7);
   private static cA j = new cA(8);
   final int a;
   private final char[] k;
   private final int l;
   private final int m;

   private cA(int var1) {
      this(var1, (char[])null, 0, 1);
   }

   private cA(int var1, char[] var2, int var3, int var4) {
      this.a = var1;
      this.k = var2;
      this.l = var3;
      this.m = var4;
   }

   public static cA a(String var0) {
      return a(var0.toCharArray(), 0);
   }

   public static cA b(String var0) {
      char[] var1 = var0.toCharArray();
      return new cA(var1[0] == '[' ? 9 : 10, var1, 0, var1.length);
   }

   public static cA[] c(String var0) {
      char[] var4 = var0.toCharArray();
      int var1 = 1;
      int var2 = 0;

      char var3;
      while((var3 = var4[var1++]) != ')') {
         if (var3 == 'L') {
            while(var4[var1++] != ';') {
            }

            ++var2;
         } else if (var3 != '[') {
            ++var2;
         }
      }

      cA[] var7 = new cA[var2];
      var1 = 1;

      for(int var6 = 0; var4[var1] != ')'; ++var6) {
         var7[var6] = a(var4, var1);
         var1 += var7[var6].m + (var7[var6].a == 10 ? 2 : 0);
      }

      return var7;
   }

   private static cA a(char[] var0, int var1) {
      switch (var0[var1]) {
         case 'B':
            return e;
         case 'C':
            return d;
         case 'D':
            return j;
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
         case 'W':
         case 'X':
         case 'Y':
         default:
            int var3;
            for(var3 = 1; var0[var1 + var3] != ';'; ++var3) {
            }

            return new cA(10, var0, var1 + 1, var3 - 1);
         case 'F':
            return h;
         case 'I':
            return g;
         case 'J':
            return i;
         case 'S':
            return f;
         case 'V':
            return b;
         case 'Z':
            return c;
         case '[':
            int var2;
            for(var2 = 1; var0[var1 + var2] == '['; ++var2) {
            }

            if (var0[var1 + var2] == 'L') {
               ++var2;

               while(var0[var1 + var2] != ';') {
                  ++var2;
               }
            }

            return new cA(9, var0, var1, var2 + 1);
      }
   }

   public final String a() {
      return new String(this.k, this.l, this.m);
   }

   public final String b() {
      StringBuffer var1 = new StringBuffer();
      this.a(var1);
      return var1.toString();
   }

   private void a(StringBuffer var1) {
      switch (this.a) {
         case 0:
            var1.append('V');
            return;
         case 1:
            var1.append('Z');
            return;
         case 2:
            var1.append('C');
            return;
         case 3:
            var1.append('B');
            return;
         case 4:
            var1.append('S');
            return;
         case 5:
            var1.append('I');
            return;
         case 6:
            var1.append('F');
            return;
         case 7:
            var1.append('J');
            return;
         case 8:
            var1.append('D');
            return;
         case 9:
            var1.append(this.k, this.l, this.m);
            return;
         default:
            var1.append('L');
            var1.append(this.k, this.l, this.m);
            var1.append(';');
      }
   }

   public final boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof cA)) {
         return false;
      } else {
         var1 = var1;
         if (this.a != var1.a) {
            return false;
         } else {
            if (this.a == 10 || this.a == 9) {
               if (this.m != var1.m) {
                  return false;
               }

               int var2 = this.l;
               int var3 = var1.l;

               for(int var4 = var2 + this.m; var2 < var4; ++var3) {
                  if (this.k[var2] != var1.k[var3]) {
                     return false;
                  }

                  ++var2;
               }
            }

            return true;
         }
      }
   }

   public final int hashCode() {
      int var1 = 13 * this.a;
      int var2;
      if (this.a == 10 || this.a == 9) {
         for(int var3 = (var2 = this.l) + this.m; var2 < var3; ++var2) {
            var1 = 17 * (var1 + this.k[var2]);
         }
      }

      return var1;
   }

   public final String toString() {
      return this.b();
   }
}
