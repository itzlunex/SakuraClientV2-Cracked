package com.sakura.mixins;

import com.sakura.gui.C0227;
import com.sakura.math.C0580;
import com.sakura.modules.C0487;
import com.sakura.modules.C0985;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_465;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(
   value = {class_465.class},
   remap = false
)
public class MixinMc_465_2 {
   private static void m2712() {
      C0985 var0 = C0227.m2961(C0580.f2384);
      if (var0 instanceof C0487 var1) {
         var1.m0272();
      }

   }

   @Inject(
      method = {"method_25404"},
      at = {@At("HEAD")}
   )
   private void m0367(class_11908 var1, CallbackInfoReturnable<Boolean> var2) {
      m2712();
   }

   @Inject(
      method = {"method_25402"},
      at = {@At("HEAD")}
   )
   private void m2731(class_11909 var1, boolean var2, CallbackInfoReturnable<Boolean> var3) {
      m2712();
   }
}
