package com.sakura.hud;

import com.sakura.shaders.C1039;
import net.minecraft.class_332;

public final class C1023 {
   public static void m3127(class_332 var0, float var1, float var2, float var3, int var4) {
      if (!(var3 <= 0.0F) && var4 >>> 24 != 0) {
         float var5 = var3 / 128.0F;
         int var6 = var4 & -16777216 | 16777215;
         C1039.m3055(var0, var1 + 10.0F * var5, var2 + 10.0F * var5, 108.0F * var5, 108.0F * var5, 54.0F * var5, 5.0F * var5, var6);
         C1039.m3055(var0, var1 + 41.0F * var5, var2 + 41.0F * var5, 46.0F * var5, 46.0F * var5, 23.0F * var5, 5.0F * var5, var6);

         for(int[] var10 : new int[][]{{36, 28, 12, 4}, {82, 30, 4, 11}, {21, 69, 10, 4}, {94, 78, 4, 10}, {53, 99, 12, 4}}) {
            C1039.m2876(var0, var1 + (float)var10[0] * var5, var2 + (float)var10[1] * var5, (float)var10[2] * var5, (float)var10[3] * var5, 2.0F * var5, var6);
         }

      }
   }
}
