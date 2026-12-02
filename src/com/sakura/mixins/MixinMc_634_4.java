package com.sakura.mixins;

import com.sakura.modules.C0897;
import net.minecraft.class_2626;
import net.minecraft.class_2637;
import net.minecraft.class_2672;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   value = {class_634.class},
   remap = false
)
public class MixinMc_634_4 {
   @Inject(
      method = {"method_11128"},
      at = {@At("RETURN")}
   )
   private void m2795(class_2672 var1, CallbackInfo var2) {
      C0897.m1466(var1.method_11523(), var1.method_11524());
   }

   @Inject(
      method = {"method_11136"},
      at = {@At("RETURN")}
   )
   private void m1128(class_2626 var1, CallbackInfo var2) {
      C0897.m0549(var1.method_11309(), var1.method_11308());
   }

   @Inject(
      method = {"method_11100"},
      at = {@At("RETURN")}
   )
   private void m2668(class_2637 var1, CallbackInfo var2) {
      var1.method_30621(C0897::m0549);
   }
}
