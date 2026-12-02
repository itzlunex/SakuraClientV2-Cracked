package com.sakura.mixins;

import com.sakura.modules.C0709;
import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_638.class_5271.class})
public abstract class MixinMc_5271 {
   @Inject(
      method = {"method_217"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void m1111(CallbackInfoReturnable<Long> var1) {
      Long var2 = C0709.m2254();
      if (var2 != null) {
         var1.setReturnValue(var2);
      }

   }
}
