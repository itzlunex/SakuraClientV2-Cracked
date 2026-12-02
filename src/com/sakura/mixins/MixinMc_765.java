package com.sakura.mixins;

import com.sakura.modules.C0896;
import net.minecraft.class_765;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin({class_765.class})
public abstract class MixinMc_765 {
   @ModifyArg(
      method = {"method_3313"},
      at = @At(
   value = "INVOKE",
   target = "Lcom/mojang/blaze3d/buffers/Std140Builder;putFloat(F)Lcom/mojang/blaze3d/buffers/Std140Builder;",
   ordinal = 3
)
   )
   private float m1013(float var1) {
      return C0896.m1358() ? Math.max(var1, C0896.m0403()) : var1;
   }

   @ModifyArg(
      method = {"method_3313"},
      at = @At(
   value = "INVOKE",
   target = "Lcom/mojang/blaze3d/buffers/Std140Builder;putFloat(F)Lcom/mojang/blaze3d/buffers/Std140Builder;",
   ordinal = 6
)
   )
   private float m2041(float var1) {
      return C0896.m1451() ? Math.max(var1, 12.0F * C0896.m0403()) : var1;
   }
}
