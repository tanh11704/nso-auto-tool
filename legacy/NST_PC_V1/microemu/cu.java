final class cu {
   int a;
   int b;
   int c;
   long d;
   String e;
   String f;
   String g;
   int h;
   cu i;

   cu() {
   }

   cu(int var1, cu var2) {
      this.a = var1;
      this.b = var2.b;
      this.c = var2.c;
      this.d = var2.d;
      this.e = var2.e;
      this.f = var2.f;
      this.g = var2.g;
      this.h = var2.h;
   }

   final void a(int var1) {
      this.b = 3;
      this.c = var1;
      this.h = Integer.MAX_VALUE & this.b + var1;
   }

   final void a(long var1) {
      this.b = 5;
      this.d = var1;
      this.h = Integer.MAX_VALUE & this.b + (int)var1;
   }

   final void a(float var1) {
      this.b = 4;
      this.c = Float.floatToRawIntBits(var1);
      this.h = Integer.MAX_VALUE & this.b + (int)var1;
   }

   final void a(double var1) {
      this.b = 6;
      this.d = Double.doubleToRawLongBits(var1);
      this.h = Integer.MAX_VALUE & this.b + (int)var1;
   }

   final void a(int var1, String var2, String var3, String var4) {
      this.b = var1;
      this.e = var2;
      this.f = var3;
      this.g = var4;
      switch (var1) {
         case 1:
         case 7:
         case 8:
         case 13:
            this.h = Integer.MAX_VALUE & var1 + var2.hashCode();
            return;
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 9:
         case 10:
         case 11:
         default:
            this.h = Integer.MAX_VALUE & var1 + var2.hashCode() * var3.hashCode() * var4.hashCode();
            return;
         case 12:
            this.h = Integer.MAX_VALUE & var1 + var2.hashCode() * var3.hashCode();
      }
   }

   final boolean a(cu var1) {
      if (var1.b == this.b) {
         switch (this.b) {
            case 1:
            case 7:
            case 8:
            case 13:
               return var1.e.equals(this.e);
            case 2:
            case 9:
            case 10:
            case 11:
            default:
               if (var1.e.equals(this.e) && var1.f.equals(this.f) && var1.g.equals(this.g)) {
                  return true;
               }

               return false;
            case 3:
            case 4:
               if (var1.c == this.c) {
                  return true;
               }

               return false;
            case 5:
            case 6:
            case 15:
               if (var1.d == this.d) {
                  return true;
               }

               return false;
            case 12:
               if (var1.e.equals(this.e) && var1.f.equals(this.f)) {
                  return true;
               }

               return false;
            case 14:
               return var1.c == this.c && var1.e.equals(this.e);
         }
      } else {
         return false;
      }
   }
}
