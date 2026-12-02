package com.sakura.gui;

import com.sakura.worldutil.C0067;
import com.sakura.events.Events;
import com.sakura.shaders.C1039;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_342;

public final class C0095 extends class_342 {
   private final String f3419;
   private int f2344;

   public C0095(class_327 var1, int var2, int var3, int var4, int var5, class_2561 var6) {
      super(var1, var2, var3, var4, var5, var6);
      this.f3419 = var6.getString();
      this.method_1858(false);
   }

   public void method_48579(class_332 var1, int var2, int var3, float var4) {
      var1.method_71048();
      int var5 = this.method_46426();
      int var6 = this.method_46427();
      int var7 = this.method_25368();
      int var8 = this.method_25364();
      boolean var9 = this.method_25370();
      int var10 = Events.m1148().m0222();
      C1039.m2876(var1, (float)var5, (float)var6, (float)var7, (float)var8, 6.0F * Events.m1189().f8360.m2298(), var9 ? -14013904 : -14540249);
      if (var9) {
         C1039.m3055(var1, (float)var5, (float)var6, (float)var7, (float)var8, 6.0F * Events.m1189().f8360.m2298(), 0.8F, C0067.m2644(var10, 160));
      }

      String var11 = this.method_1882();
      int var12 = this.method_1881();

      for(this.f2344 = Math.max(0, var12 - 120); this.f2344 < var12 && C1039.m2190(var11.substring(this.f2344, var12), 6.6F, false) > (float)(var7 - 16); ++this.f2344) {
      }

      String var13 = var11.substring(this.f2344, Math.min(var11.length(), this.f2344 + 200));
      var13 = C1039.m2984(var13, (float)(var7 - 14), 6.6F, false);
      C1039.m0299(var1, var11.isEmpty() && !var9 ? this.f3419 : var13, (float)(var5 + 7), (float)var6 + (float)var8 / 2.0F, 6.6F, var11.isEmpty() && !var9 ? -9803150 : -1, false);
      String var14 = this.method_1866();
      if (!var14.isEmpty()) {
         int var15 = var11.lastIndexOf(var14, Math.max(0, var12));
         int var16 = var15 + var14.length();
         var15 = Math.max(this.f2344, var15);
         var16 = Math.min(this.f2344 + var13.length(), var16);
         if (var16 > var15) {
            float var17 = C1039.m2190(var11.substring(this.f2344, var15), 6.6F, false);
            float var18 = C1039.m2190(var11.substring(this.f2344, var16), 6.6F, false);
            C1039.m2876(var1, (float)(var5 + 7) + var17, (float)(var6 + 4), var18 - var17, (float)(var8 - 8), 1.0F, C0067.m2644(var10, 70));
         }
      }

      if (var9 && System.nanoTime() / 500000000L % 2L == 0L) {
         float var21 = C1039.m2190(var11.substring(this.f2344, var12), 6.6F, false);
         C1039.m2876(var1, (float)(var5 + 7) + var21, (float)(var6 + 5), 0.8F, (float)(var8 - 10), 0.0F, var10);
      }

   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      if (!this.method_25405(var1.comp_4798(), var1.comp_4799())) {
         return false;
      } else {
         this.method_25365(true);
         String var3 = this.method_1882();
         double var4 = var1.comp_4798() - (double)this.method_46426() - (double)7.0F;

         int var6;
         for(var6 = this.f2344; var6 < Math.min(var3.length(), this.f2344 + 200) && (double)C1039.m2190(var3.substring(this.f2344, var6 + 1), 6.6F, false) < var4; ++var6) {
         }

         this.method_1883(var6, false);
         return true;
      }
   }
}
