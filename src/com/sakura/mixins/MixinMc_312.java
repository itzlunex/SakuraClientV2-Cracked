package com.sakura.mixins;

import com.sakura.modules.C0529;
import net.minecraft.class_310;
import net.minecraft.class_312;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_312.class})
public abstract class MixinMc_312 {
   @Shadow
   @Final
   private class_310 field_1779;

   @Inject(
      method = {"method_1598"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void m1305(long var1, double var3, double var5, CallbackInfo var7) {
      if (var1 == this.field_1779.method_22683().method_4490() && this.field_1779.field_1755 == null && this.field_1779.field_1724 != null && this.field_1779.method_18506() == null && C0529.m3297(var5)) {
         var7.cancel();
      }

   }
}
