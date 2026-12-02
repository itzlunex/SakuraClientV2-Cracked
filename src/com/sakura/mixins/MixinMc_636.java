package com.sakura.mixins;

import com.sakura.gui.C0227;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_310;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(
   value = {class_636.class},
   remap = false
)
public class MixinMc_636 {
   @Inject(
      method = {"method_2918"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void m2432(class_1657 var1, class_1297 var2, CallbackInfo var3) {
      if (!C0227.m0191(var1, var2)) {
         var3.cancel();
      }

   }

   @Inject(
      method = {"method_2918"},
      at = {@At("RETURN")}
   )
   private void m0140(class_1657 var1, class_1297 var2, CallbackInfo var3) {
      if (var1 == class_310.method_1551().field_1724) {
         C0227.m1721(var2);
      }

   }

   @Inject(
      method = {"method_2910", "method_2902"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void m0149(class_2338 var1, class_2350 var2, CallbackInfoReturnable<Boolean> var3) {
      if (C0227.m2265()) {
         var3.setReturnValue(false);
      }

   }

   @Inject(
      method = {"method_2899"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void m0524(class_2338 var1, CallbackInfoReturnable<Boolean> var2) {
      if (C0227.m2265()) {
         var2.setReturnValue(false);
      }

   }
}
