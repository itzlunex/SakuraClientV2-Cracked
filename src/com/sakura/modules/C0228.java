package com.sakura.modules;

import com.sakura.internal.C0199;
import com.sakura.render.C0574;
import com.sakura.shaders.C1039;
import net.minecraft.class_1799;
import net.minecraft.class_332;

public class C0228 extends C0281 {
   // $FF: synthetic field
   private static final String[] f2627;
   // $FF: synthetic field
   private static final String f8382;
   // $FF: synthetic field
   private static final String f7482;
   // $FF: synthetic field
   private static final int crLPiZNndykhuto = -485441785;
   // $FF: synthetic field
   private static final int f4213 = 583825973;
   // $FF: synthetic field
   private static final String[] f3828 = C0199.m0214("7bvzZVF27AvytA80B48apyrjJidcovDdzKMERDrOuv/1pFA9jYs/lg2G9bdqpKFC+vTt48kd7jN3tGVHuUv9La3sqyQtB7tZrcFVje4NtUitxASzi33lesoEWkM=");
   // $FF: synthetic field
   private static final String f6126;
   // $FF: synthetic field
   private static final String f0196;

   public C0228() {
      super(f8382, f7482, C0574.x, 0.0F, 0.55F);
   }

   protected void m1208(class_332 var1, float var2, boolean var3) {
      float var4 = 15.0F;
      float var5 = 1.5F;
      float var6 = 9.0F * var4 + 8.0F * var5 + 12.0F;
      float var7 = 23.0F + 3.0F * var4 + 2.0F * var5 + 6.0F;
      m1758(var1, 0.0F, 0.0F, var6, var7);
      m1243(var1, C0574.x, f8382, 0.0F, 0.0F, var6);

      for(int var8 = 0; var8 < 3; ++var8) {
         for(int var9 = 0; var9 < 9; ++var9) {
            float var10 = 6.0F + (float)var9 * (var4 + var5);
            float var11 = 23.0F + (float)var8 * (var4 + var5);
            C1039.m2876(var1, var10, var11, var4, var4, 3.0F, 385875967);
            if (f2862.field_1724 != null) {
               class_1799 var12 = f2862.field_1724.method_31548().method_5438(9 + var8 * 9 + var9);
               if (!var12.method_7960()) {
                  C1039.m0331(var1, var12, var10 + 1.5F, var11 + 1.5F, 12.0F, true);
               }
            }
         }
      }

      this.f4265 = var6;
      this.f2740 = var7;
   }

   static {
      f6126 = f3828[0];
      f0196 = f3828[1];
      f2627 = new String[]{f6126, f0196};
      f8382 = f2627[0];
      f7482 = f2627[1];
   }

   // $FF: synthetic method
   private static int m0550(int var0) {
      return var0 ^ 2085062948;
   }

   // $FF: synthetic method
   private static int m2022(int var0) {
      return var0 ^ -1775298736;
   }
}
