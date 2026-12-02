package com.sakura.mixins;

import com.sakura.modules.C0709;
import net.minecraft.class_1937;
import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1937.class})
public abstract class MixinMc_1937 {
   @Inject(
      method = {"method_8430"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void m0644(float var1, CallbackInfoReturnable<Float> var2) {
      if (this instanceof class_638) {
         Float var3 = C0709.m3040();
         if (var3 != null) {
            var2.setReturnValue(var3);
         }
      }

   }

   @Inject(
      method = {"method_8478"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void m1772(float var1, CallbackInfoReturnable<Float> var2) {
      if (this instanceof class_638) {
         Float var3 = C0709.m1641();
         if (var3 != null) {
            var2.setReturnValue(var3);
         }
      }

   }
}
