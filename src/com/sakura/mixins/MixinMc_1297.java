package com.sakura.mixins;

import com.sakura.gui.C0227;
import com.sakura.math.C0231;
import com.sakura.modules.C0459;
import com.sakura.modules.C0985;
import net.minecraft.class_1297;
import net.minecraft.class_2246;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   value = {class_1297.class},
   remap = false
)
public abstract class MixinMc_1297 {
   @Inject(
      method = {"method_5844"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void m0695(class_2680 var1, class_243 var2, CallbackInfo var3) {
      if (this == class_310.method_1551().field_1724 && var1.method_27852(class_2246.field_10343)) {
         C0985 var4 = C0227.m2961(C0231.f3881);
         if (var4 instanceof C0459) {
            C0459 var5 = (C0459)var4;
            if (var5.m0206()) {
               var3.cancel();
            }
         }
      }

   }

   @ModifyVariable(
      method = {"method_5844"},
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0
   )
   private class_243 m0593(class_243 var1, class_2680 var2, class_243 var3) {
      if (this == class_310.method_1551().field_1724 && var2.method_27852(class_2246.field_10343)) {
         C0985 var4 = C0227.m2961(C0231.f3881);
         if (var4 instanceof C0459) {
            C0459 var5 = (C0459)var4;
            return var5.m0651(var1);
         }
      }

      return var1;
   }
}
