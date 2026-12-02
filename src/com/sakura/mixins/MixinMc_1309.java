package com.sakura.mixins;

import com.sakura.modules.C0933;
import net.minecraft.class_1309;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1309.class})
public abstract class MixinMc_1309 {
   @Inject(
      method = {"method_6028"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void m2315(CallbackInfoReturnable<Integer> var1) {
      if (C0933.m1451() && this == class_310.method_1551().field_1724) {
         var1.setReturnValue(Math.max(1, Math.round((float)(Integer)var1.getReturnValue() * C0933.f7843.f4091.m2298())));
      }

   }
}
