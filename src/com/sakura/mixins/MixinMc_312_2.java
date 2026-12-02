package com.sakura.mixins;

import com.sakura.gui.C0972;
import net.minecraft.class_312;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(
   value = {class_312.class},
   remap = false
)
public class MixinMc_312_2 {
   @Redirect(
      method = {"method_1606"},
      at = @At(
   value = "INVOKE",
   target = "Lnet/minecraft/class_746;method_5872(DD)V"
)
   )
   private void m0839(class_746 var1, double var2, double var4) {
      C0972.m2369(var1, var2, var4);
   }
}
