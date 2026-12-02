package com.sakura.mixins;

import com.sakura.math.C0203;
import com.sakura.modules.C0185;
import com.sakura.modules.C0825;
import net.minecraft.class_1297;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_329;
import net.minecraft.class_332;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_329.class})
public abstract class MixinMc_329 {
   @Inject(
      method = {"method_1735"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void m1251(class_332 var1, class_1297 var2, CallbackInfo var3) {
      if (C0825.m0707(C0203.f0963)) {
         var3.cancel();
      }

   }

   @Inject(
      method = {"method_1746"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void m2368(class_332 var1, float var2, CallbackInfo var3) {
      if (C0825.m0707(C0203.f8267)) {
         var3.cancel();
      }

   }

   @Inject(
      method = {"method_61980"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void m2103(class_332 var1, float var2, CallbackInfo var3) {
      if (C0825.m0707(C0203.f2777)) {
         var3.cancel();
      }

   }

   @Inject(
      method = {"method_31977"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void m2460(class_332 var1, class_2960 var2, float var3, CallbackInfo var4) {
      boolean var5 = var2.method_12832().contains(C0203.f5670);
      if (C0825.m0707(var5 ? C0203.f7988 : C0203.f3366)) {
         var4.cancel();
      }

   }

   @Inject(
      method = {"method_1732"},
      at = {@At("HEAD")}
   )
   private void m1570(class_2561 var1, CallbackInfo var2) {
      C0185.m0584(var1);
   }
}
