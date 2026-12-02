package com.sakura.worldutil;

import com.sakura.modules.C0843;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class C0687 {
   private static final class_310 f1036 = class_310.method_1551();
   public static float f6482 = 70.0F;

   private C0687() {
   }

   public static float[] m0659(double var0, double var2, double var4) {
      class_4184 var6 = f1036.field_1773.method_19418();
      if (var6 == null) {
         return null;
      } else {
         class_243 var7 = var6.method_71156();
         Vector3f var8 = new Vector3f((float)(var0 - var7.field_1352), (float)(var2 - var7.field_1351), (float)(var4 - var7.field_1350));
         float var9 = var8.length();
         (new Quaternionf(var6.method_23767())).conjugate().transform(var8);
         if (var8.z > -0.05F) {
            return null;
         } else {
            float var10 = (float)f1036.method_22683().method_4486();
            float var11 = (float)f1036.method_22683().method_4502();
            float var12 = C0843.m0264((float)f1036.method_22683().method_4489() / (float)Math.max(1, f1036.method_22683().method_4506()));
            float var13 = (float)((double)1.0F / Math.tan(Math.toRadians((double)f6482) / (double)2.0F));
            float var14 = var8.x * var13 / var12 / -var8.z;
            float var15 = var8.y * var13 / -var8.z;
            return new float[]{(var14 + 1.0F) * 0.5F * var10, (1.0F - var15) * 0.5F * var11, var9};
         }
      }
   }
}
