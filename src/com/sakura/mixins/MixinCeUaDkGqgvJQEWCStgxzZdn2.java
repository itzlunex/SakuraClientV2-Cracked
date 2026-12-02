package com.sakura.mixins;

import com.sakura.modules.C0043;
import com.sakura.modules.C0899;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   value = {C0043.class},
   remap = false
)
public abstract class MixinCeUaDkGqgvJQEWCStgxzZdn2 {
   @Inject(
      method = {"<init>"},
      at = {@At("RETURN")}
   )
   private void m0179(CallbackInfo var1) {
      C0043 var2 = (C0043)this;
      var2.m1543(new C0899());
   }
}
