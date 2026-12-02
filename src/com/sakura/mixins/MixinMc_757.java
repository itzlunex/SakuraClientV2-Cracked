package com.sakura.mixins;

import com.sakura.gui.ClientEvents;
import net.minecraft.class_757;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   value = {class_757.class},
   remap = false
)
public class MixinMc_757 {
   @Inject(
      method = {"method_3192"},
      at = {@At("HEAD")}
   )
   private void m0530(class_9779 var1, boolean var2, CallbackInfo var3) {
      ClientEvents.m1611();
   }
}
