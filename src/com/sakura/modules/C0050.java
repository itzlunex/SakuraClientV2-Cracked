package com.sakura.modules;

import java.util.function.BooleanSupplier;

public final class C0050 {
   public static final BooleanSupplier f1613 = () -> false;
   // $FF: synthetic field
   private static final int f0946 = 383334054;

   private C0050() {
   }

   // $FF: synthetic method
   private static float m0577(float var0) {
      if ((730492228 * 730492229 & 1) != 0) {
         int var10000 = -707838586;
      }

      if (Float.isFinite(var0)) {
         float var1 = var0 % 360.0F;
         if (var1 >= 180.0F) {
            var1 -= 360.0F;
         }

         if (var1 < -180.0F) {
            var1 += 360.0F;
         }

         return var1;
      } else {
         return 0.0F;
      }
   }

   public static float m3220(float var0) {
      return Float.isFinite(var0) ? Math.max(-90.0F, Math.min(90.0F, var0)) : 0.0F;
   }

   // $FF: synthetic method
   private static int m0368(int var0) {
      return var0 ^ 614564393 ^ 1864423856;
   }

   public static float m1824(float var0) {
      float var2 = 0.0F;
      int var1 = 53913;

      while(true) {
         switch (var1) {
            case 53913:
               var2 = m0012(var0);
               var1 = 126072;
               break;
            case 126072:
               return var2;
            default:
               throw new AssertionError();
         }
      }
   }

   // $FF: synthetic method
   private static float m0012(float var0) {
      return m0577(var0);
   }
}
