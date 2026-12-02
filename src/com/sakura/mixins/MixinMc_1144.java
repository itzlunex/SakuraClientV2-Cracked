package com.sakura.mixins;

import com.sakura.modules.C0185;
import net.minecraft.class_1113;
import net.minecraft.class_1140;
import net.minecraft.class_1144;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1144.class})
public abstract class MixinMc_1144 {
   @Inject(
      method = {"method_4873(Lnet/minecraft/class_1113;)Lnet/minecraft/class_1140$class_11518;"},
      at = {@At("HEAD")}
   )
   private void m2826(class_1113 var1, CallbackInfoReturnable<class_1140.class_11518> var2) {
      C0185.m2610(var1.method_4775());
   }

   @Inject(
      method = {"method_4872(Lnet/minecraft/class_1113;I)V"},
      at = {@At("HEAD")}
   )
   private void m1580(class_1113 var1, int var2, CallbackInfo var3) {
      C0185.m2610(var1.method_4775());
   }
}
