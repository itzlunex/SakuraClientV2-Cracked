package com.sakura.modules;

public final class C0840 {
   public static boolean m2098(int var0, int var1, int var2) {
      return Math.abs(var0) <= var2 && Math.abs(var1) <= var2;
   }

   public static int m1033(int var0, int var1, int var2, int var3) {
      int var4 = 0;
      if (var1 - var2 <= var3 && var1 + var2 >= 1 && Math.abs(var0) <= var3 + var2) {
         var4 |= 1;
      }

      if (var1 + var2 >= -var3 && var1 - var2 <= -1 && Math.abs(var0) <= var3 + var2) {
         var4 |= 2;
      }

      if (var0 - var2 <= var3 && var0 + var2 >= 1 && Math.abs(var1) <= var3 + var2) {
         var4 |= 4;
      }

      if (var0 + var2 >= -var3 && var0 - var2 <= -1 && Math.abs(var1) <= var3 + var2) {
         var4 |= 8;
      }

      return var4;
   }

   public static boolean m0974(boolean var0, boolean var1, int var2, int var3, int var4) {
      return !var0 && !var1 && var2 >= var3 && Integer.bitCount(var4) >= 3;
   }
}
