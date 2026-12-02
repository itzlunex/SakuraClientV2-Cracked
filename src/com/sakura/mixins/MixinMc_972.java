package com.sakura.mixins;

import com.sakura.modules.C0171;
import net.minecraft.class_10055;
import net.minecraft.class_11659;
import net.minecraft.class_4587;
import net.minecraft.class_972;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_972.class})
public abstract class MixinMc_972 {
   @Inject(
      method = {"method_4177(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;ILnet/minecraft/class_10055;FF)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void m2727(class_4587 var1, class_11659 var2, int var3, class_10055 var4, float var5, float var6, CallbackInfo var7) {
      if (C0171.m0088(var4.field_53528)) {
         var7.cancel();
      }

   }
}
