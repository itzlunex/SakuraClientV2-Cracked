package com.sakura.modules;

import com.sakura.render.C0327;
import net.minecraft.class_238;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class C0953 {
   private C0953() {
   }

   public static void m2754(class_238 var0, int var1, int var2, boolean var3, boolean var4) {
      int var5 = var1 & 16777215;
      int var6 = Math.min(255, var2) << 24 | var5;
      C0327.m2820(var0.field_1323, var0.field_1322, var0.field_1321, var0.field_1320, var0.field_1325, var0.field_1324, var3 ? var6 : 0, var3 ? var6 : 0, var4 ? -16777216 | var5 : 0, 0.025F);
   }

   public static void m2141(double var0, double var2, double var4, double var6, double var8, double var10, int var12) {
      class_4184 var13 = C0327.m1262();
      if (var13 != null) {
         Quaternionf var14 = var13.method_23767();
         Vector3f var15 = (new Vector3f(1.0F, 0.0F, 0.0F)).rotate(var14);
         Vector3f var16 = (new Vector3f(0.0F, 1.0F, 0.0F)).rotate(var14);
         Vector3f var17 = (new Vector3f(0.0F, 0.0F, -1.0F)).rotate(var14);
         double var18 = var6 - var0;
         double var20 = var8 - var2;
         double var22 = var10 - var4;
         class_310 var24 = class_310.method_1551();
         double[] var25 = C0964.m0736(var18 * (double)var15.x + var20 * (double)var15.y + var22 * (double)var15.z, var18 * (double)var16.x + var20 * (double)var16.y + var22 * (double)var16.z, var18 * (double)var17.x + var20 * (double)var17.y + var22 * (double)var17.z, (double)(Integer)var24.field_1690.method_41808().method_41753(), var24.method_22683().method_4506(), (double)1.5F);
         if (var25 != null) {
            double[] var26 = new double[12];

            for(int var27 = 0; var27 < 12; var27 += 3) {
               var26[var27] = var0 + (double)var15.x * var25[var27] + (double)var16.x * var25[var27 + 1] + (double)var17.x * var25[var27 + 2];
               var26[var27 + 1] = var2 + (double)var15.y * var25[var27] + (double)var16.y * var25[var27 + 1] + (double)var17.y * var25[var27 + 2];
               var26[var27 + 2] = var4 + (double)var15.z * var25[var27] + (double)var16.z * var25[var27 + 1] + (double)var17.z * var25[var27 + 2];
            }

            int var28 = -16777216 | var12 & 16777215;
            C0327.m0029(var26[0], var26[1], var26[2], var28, var26[3], var26[4], var26[5], var28, var26[6], var26[7], var26[8], var28, var26[9], var26[10], var26[11], var28, false);
         }
      }
   }
}
