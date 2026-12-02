package com.sakura.mixins;

import com.sakura.events.Events;
import net.minecraft.class_11908;
import net.minecraft.class_309;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_309.class})
public abstract class MixinMc_309 {
   @Unique
   private boolean f6466;

   @Inject(
      method = {"method_1466"},
      at = {@At("HEAD")}
   )
   private void m0217(long var1, int var3, class_11908 var4, CallbackInfo var5) {
      this.f6466 = class_310.method_1551().field_1755 != null;
   }

   @Inject(
      method = {"method_1466"},
      at = {@At("TAIL")}
   )
   private void m0487(long var1, int var3, class_11908 var4, CallbackInfo var5) {
      class_310 var6 = class_310.method_1551();
      if (var3 == 1 && var1 == var6.method_22683().method_4490() && !this.f6466) {
         Events.m0908(var4.comp_4795());
      }

   }
}
