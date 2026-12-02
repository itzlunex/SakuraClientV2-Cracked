package com.sakura.mixins;

import com.sakura.modules.C0991;
import net.minecraft.class_4184;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin({class_4184.class})
public abstract class MixinMc_4184 {
   @ModifyArg(
      method = {"method_19321"},
      at = @At(
   value = "INVOKE",
   target = "Lnet/minecraft/class_4184;method_19318(F)F"
)
   )
   private float m1270(float var1) {
      return C0991.m0264(var1);
   }
}
