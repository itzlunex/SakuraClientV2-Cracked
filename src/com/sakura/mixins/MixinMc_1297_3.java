package com.sakura.mixins;

import com.sakura.modules.C0232;
import net.minecraft.class_1297;
import net.minecraft.class_238;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1297.class})
public abstract class MixinMc_1297_3 {
   @Inject(
      method = {"method_5829"},
      at = {@At("RETURN")},
      cancellable = true,
      require = 0
   )
   private void m1421(CallbackInfoReturnable<class_238> var1) {
      C0232 var2 = C0232.mpxzkBzAWTQXQhDNFJJAB;
      if (var2 != null && var2.m1868()) {
         class_310 var3 = class_310.method_1551();
         if (var3 != null && var3.field_1724 != null && this != var3.field_1724) {
            if (var2.m0742((class_1297)this)) {
               double var4 = var2.m2748();
               if (!(var4 <= (double)0.0F)) {
                  var1.setReturnValue(((class_238)var1.getReturnValue()).method_1014(var4));
               }
            }
         }
      }
   }
}
