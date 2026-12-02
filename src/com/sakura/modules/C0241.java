package com.sakura.modules;

import com.sakura.render.C0760;
import net.minecraft.class_2338;
import net.minecraft.class_310;
import net.minecraft.class_638;

public class C0241 {
   public C0760 f5660;
   public double f2710;
   public double f1535;
   public double f4039;
   public double f5211;
   public double f0528;
   public double f4740;
   public float f1581;
   public float f3370;
   public float f8113;
   public float f6615;
   public float f0231;
   public float f4949;

   public boolean m0657(float var1, float var2, boolean var3) {
      this.f1581 += var1;
      if (this.f1581 >= this.f3370) {
         return false;
      } else {
         this.f0528 -= (double)(var2 * var1);
         double var4 = Math.pow(0.35, (double)var1);
         this.f5211 *= var4;
         this.f4740 *= var4;
         this.f0528 *= Math.pow(0.8, (double)var1);
         double var6 = this.f2710 + this.f5211 * (double)var1;
         double var8 = this.f1535 + this.f0528 * (double)var1;
         double var10 = this.f4039 + this.f4740 * (double)var1;
         if (var3 && class_310.method_1551().field_1687 != null) {
            class_638 var12 = class_310.method_1551().field_1687;
            class_2338 var13 = class_2338.method_49637(var6, var8, var10);
            if (!var12.method_8320(var13).method_26220(var12, var13).method_1110()) {
               if (this.f0528 < (double)0.0F) {
                  var8 = this.f1535;
                  this.f0528 = -this.f0528 * 0.35;
                  this.f5211 *= 0.7;
                  this.f4740 *= 0.7;
                  this.f0231 *= 0.6F;
               } else {
                  var6 = this.f2710;
                  var10 = this.f4039;
                  this.f5211 = -this.f5211 * 0.3;
                  this.f4740 = -this.f4740 * 0.3;
               }
            }
         }

         this.f2710 = var6;
         this.f1535 = var8;
         this.f4039 = var10;
         this.f6615 += this.f0231 * var1;
         return true;
      }
   }

   public float m2568() {
      float var1 = this.f1581 / this.f3370;
      float var2 = Math.min(1.0F, var1 / 0.08F);
      float var3 = var1 > 0.55F ? 1.0F - (var1 - 0.55F) / 0.45F : 1.0F;
      return Math.max(0.0F, var2 * var3);
   }
}
