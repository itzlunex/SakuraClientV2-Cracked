package com.sakura.worldutil;

import net.minecraft.class_4587;
import net.minecraft.class_7833;

public final class C0393 {
   private static float f6423;
   private static long f2357 = -1L;

   private C0393() {
   }

   public static void m2397(float var0) {
      f6423 = Math.min(1.5F, f6423 + var0);
   }

   public static void m1096(class_4587 var0) {
      if (f2357 != C0705.m0538()) {
         f2357 = C0705.m0538();
         f6423 *= (float)Math.exp((double)-5.5F * (double)C0705.m0619());
      }

      if (f6423 < 0.002F) {
         f6423 = 0.0F;
      } else {
         double var1 = C0705.m1166();
         float var3 = f6423;
         var0.method_46416((float)Math.sin(var1 * (double)47.0F) * 0.035F * var3, (float)Math.sin(var1 * (double)53.0F + (double)1.0F) * 0.035F * var3, 0.0F);
         var0.method_22907(class_7833.field_40718.rotationDegrees((float)Math.sin(var1 * (double)41.0F) * 1.4F * var3));
      }
   }
}
