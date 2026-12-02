package com.sakura.mixins;

import com.sakura.internal.C0377;
import com.sakura.modules.C0284;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   targets = {"net.minecraft.class_408"},
   remap = false
)
public abstract class Mixinminecraft_2 {
   @Inject(
      method = {"method_44056"},
      at = @At("HEAD"),
      cancellable = true,
      remap = false
   )
   private void m1112(String var1, boolean var2, CallbackInfo var3) {
      String var4 = C0377.f5164;
      if (var1 != null && var1.startsWith(var4)) {
         C0284.m1429(var1.substring(var4.length()));
         var3.cancel();
      }

   }
}
