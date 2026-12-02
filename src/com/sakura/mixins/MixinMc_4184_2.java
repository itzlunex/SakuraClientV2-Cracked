package com.sakura.mixins;

import com.sakura.gui.C0972;
import com.sakura.modules.C0297;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_4184;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(
   value = {class_4184.class},
   remap = false
)
public abstract class MixinMc_4184_2 {
   @Shadow
   protected abstract void method_19325(float var1, float var2);

   @Shadow
   protected abstract void method_19327(double var1, double var3, double var5);

   @Inject(
      method = {"method_19321"},
      at = {@At("RETURN")}
   )
   private void m2476(class_1937 var1, class_1297 var2, boolean var3, boolean var4, float var5, CallbackInfo var6) {
      if (C0297.m3199()) {
         class_243 var7 = C0297.m1605(var5);
         this.method_19327(var7.field_1352, var7.field_1351, var7.field_1350);
         this.method_19325(C0297.m1720(0.0F), C0297.m1523(0.0F));
      }

   }

   @Inject(
      method = {"method_19333"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void m1290(CallbackInfoReturnable<Boolean> var1) {
      if (C0297.m3199()) {
         var1.setReturnValue(true);
      }

   }

   @Redirect(
      method = {"method_19321"},
      at = @At(
   value = "INVOKE",
   target = "Lnet/minecraft/class_1297;method_5705(F)F"
)
   )
   private float m2300(class_1297 var1, float var2) {
      return C0972.m2300(var1, var2);
   }

   @Redirect(
      method = {"method_19321"},
      at = @At(
   value = "INVOKE",
   target = "Lnet/minecraft/class_1297;method_5695(F)F"
)
   )
   private float m0388(class_1297 var1, float var2) {
      return C0972.m0388(var1, var2);
   }
}
