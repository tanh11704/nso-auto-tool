package org.microemu.util;

public class Base64Coder {
   private static char[] a = new char[64];
   private static byte[] b;

   public static String encode(String var0) {
      return new String(encode(var0.getBytes()));
   }

   public static char[] encode(byte[] var0) {
      int var1;
      int var2 = (((var1 = var0.length) << 2) + 2) / 3;
      char[] var3 = new char[(var1 + 2) / 3 << 2];
      int var4 = 0;

      for(int var5 = 0; var4 < var1; ++var5) {
         int var6 = var0[var4++] & 255;
         int var7 = var4 < var1 ? var0[var4++] & 255 : 0;
         int var8 = var4 < var1 ? var0[var4++] & 255 : 0;
         int var9 = var6 >>> 2;
         var6 = (var6 & 3) << 4 | var7 >>> 4;
         var7 = (var7 & 15) << 2 | var8 >>> 6;
         var8 &= 63;
         var3[var5++] = a[var9];
         var3[var5++] = a[var6];
         var3[var5] = var5 < var2 ? a[var7] : 61;
         ++var5;
         var3[var5] = var5 < var2 ? a[var8] : 61;
      }

      return var3;
   }

   public static String decode(String var0) {
      return new String(decode(var0.toCharArray()));
   }

   public static byte[] decode(char[] var0) {
      int var1;
      if ((var1 = var0.length) % 4 != 0) {
         throw new IllegalArgumentException("Length of Base64 encoded input string is not a multiple of 4.");
      } else {
         while(var1 > 0 && var0[var1 - 1] == '=') {
            --var1;
         }

         int var2;
         byte[] var3 = new byte[var2 = var1 * 3 / 4];
         int var4 = 0;
         int var5 = 0;

         while(var4 < var1) {
            int var6 = var0[var4++];
            int var7 = var0[var4++];
            int var8 = var4 < var1 ? var0[var4++] : 65;
            int var9 = var4 < var1 ? var0[var4++] : 65;
            if (var6 <= 127 && var7 <= 127 && var8 <= 127 && var9 <= 127) {
               var6 = b[var6];
               var7 = b[var7];
               var8 = b[var8];
               var9 = b[var9];
               if (var6 >= 0 && var7 >= 0 && var8 >= 0 && var9 >= 0) {
                  var6 = var6 << 2 | var7 >>> 4;
                  var7 = (var7 & 15) << 4 | var8 >>> 2;
                  var8 = (var8 & 3) << 6 | var9;
                  var3[var5++] = (byte)var6;
                  if (var5 < var2) {
                     var3[var5++] = (byte)var7;
                  }

                  if (var5 < var2) {
                     var3[var5++] = (byte)var8;
                  }
                  continue;
               }

               throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
            }

            throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
         }

         return var3;
      }
   }

   static {
      int var0 = 0;

      for(char var1 = 'A'; var1 <= 'Z'; a[var0++] = var1++) {
      }

      for(char var5 = 'a'; var5 <= 'z'; a[var0++] = var5++) {
      }

      for(char var6 = '0'; var6 <= '9'; a[var0++] = var6++) {
      }

      a[var0++] = '+';
      a[var0] = '/';
      b = new byte[128];

      for(int var3 = 0; var3 < b.length; ++var3) {
         b[var3] = -1;
      }

      for(int var4 = 0; var4 < 64; ++var4) {
         b[a[var4]] = (byte)var4;
      }

   }
}
