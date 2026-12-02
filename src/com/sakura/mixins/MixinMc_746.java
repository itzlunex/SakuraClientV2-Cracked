package com.sakura.mixins;

import com.sakura.gui.C0227;
import net.minecraft.class_310;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   value = {class_746.class},
   remap = false
)
public class MixinMc_746 {
   @Inject(
      method = {"method_3136"},
      at = {@At("HEAD")}
   )
   private void m2524(CallbackInfo var1) {
      class_746 var2 = class_310.method_1551().field_1724;
      if (var2 != null && C0227.m2603()) {
         var2.method_5728(false);
      }

   }

   @Inject(
      method = {"method_3136"},
      at = {@At("RETURN")}
   )
   private void m2950(CallbackInfo var1) {
      C0227.m0948();
   }
}
