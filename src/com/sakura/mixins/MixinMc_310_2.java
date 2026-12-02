package com.sakura.mixins;

import com.sakura.gui.C0227;
import com.sakura.gui.ClientEvents;
import com.sakura.modules.C0297;
import net.minecraft.class_239;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(
   value = {class_310.class},
   remap = false
)
public class MixinMc_310_2 {
   private boolean f3597;

   @Inject(
      method = {"method_1574"},
      at = {@At("HEAD")}
   )
   private void m0307(CallbackInfo var1) {
      ClientEvents.m1849();
   }

   @Inject(
      method = {"method_1508"},
      at = {@At("HEAD")}
   )
   private void m0892(CallbackInfo var1) {
      C0227.m0444();
   }

   @Inject(
      method = {"method_1536"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void m0895(CallbackInfoReturnable<Boolean> var1) {
      class_310 var2 = class_310.method_1551();
      if (C0227.m0143() && (!C0227.m2265() || !(var2.field_1765 instanceof class_3965)) && !C0227.m2155()) {
         if (var2.field_1724 != null) {
            class_239 var4 = var2.field_1765;
            if (var4 instanceof class_3966) {
               class_3966 var3 = (class_3966)var4;
               if (!C0227.m0191(var2.field_1724, var3.method_17782())) {
                  var1.setReturnValue(false);
               }
            }
         }
      } else {
         var1.setReturnValue(false);
      }

   }

   @Inject(
      method = {"method_1583"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void m0160(CallbackInfo var1) {
      if (C0297.m3199()) {
         var1.cancel();
      }

   }

   @Inject(
      method = {"method_1590"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void m1584(boolean var1, CallbackInfo var2) {
      boolean var3 = C0227.m2265();
      if (var3) {
         class_636 var4 = class_310.method_1551().field_1761;
         if (!this.f3597 && var4 != null) {
            var4.method_2925();
         }

         var2.cancel();
      }

      this.f3597 = var3;
   }
}
