package com.sakura.mixins;

import com.sakura.gui.C0227;
import com.sakura.math.C0498;
import com.sakura.modules.C0784;
import com.sakura.modules.C0985;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(
   value = {class_1657.class},
   remap = false
)
public class MixinMc_1657 {
   @Inject(
      method = {"method_6029()F", "method_49484()F"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void m0114(CallbackInfoReturnable<Float> var1) {
      if (this == class_310.method_1551().field_1724) {
         C0985 var2 = C0227.m2961(C0498.f0128);
         if (var2 instanceof C0784) {
            C0784 var3 = (C0784)var2;
            float var4 = (Float)var1.getReturnValue();
            float var5 = var3.m2507(var4);
            if (Float.floatToIntBits(var5) != Float.floatToIntBits(var4)) {
               var1.setReturnValue(var5);
            }
         }
      }

   }
}
