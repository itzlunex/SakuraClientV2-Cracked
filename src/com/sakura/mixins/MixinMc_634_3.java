package com.sakura.mixins;

import com.sakura.modules.C0785;
import net.minecraft.class_1297;
import net.minecraft.class_2663;
import net.minecraft.class_310;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class MixinMc_634_3 {
   @Inject(
      method = {"method_11148"},
      at = {@At("TAIL")}
   )
   private void m0204(class_2663 var1, CallbackInfo var2) {
      class_310 var3 = class_310.method_1551();
      if (var1.method_11470() == 35 && var3.field_1687 != null) {
         class_1297 var4 = var1.method_11469(var3.field_1687);
         if (var4 != null) {
            C0785.m0163(var4);
         }
      }

   }
}
