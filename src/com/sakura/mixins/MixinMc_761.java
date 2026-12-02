package com.sakura.mixins;

import com.sakura.worldutil.C0819;
import com.sakura.modules.C0844;
import net.minecraft.class_761;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin({class_761.class})
public abstract class MixinMc_761 {
   @ModifyArg(
      method = {"method_22710"},
      at = @At(
   value = "INVOKE",
   target = "Lnet/minecraft/class_761;method_62204(Lnet/minecraft/class_9909;Lnet/minecraft/class_4063;Lnet/minecraft/class_243;JFIF)V"
),
      index = 5
   )
   private int m0889(int var1) {
      return !C0844.m2244() ? var1 : C0819.m0186(var1, 0.25F, 0.55F);
   }
}
