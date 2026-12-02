package com.sakura.mixins;

import com.sakura.gui.C0227;
import com.sakura.math.C0921;
import com.sakura.modules.C0433;
import com.sakura.modules.C0985;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(
   value = {class_1297.class},
   remap = false
)
public abstract class MixinMc_1297_2 {
   @ModifyVariable(
      method = {"method_5750"},
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0
   )
   private class_243 m3226(class_243 var1) {
      class_746 var2 = class_310.method_1551().field_1724;
      if (this == var2 && var2 != null) {
         C0985 var3 = C0227.m2961(C0921.f6873);
         if (var3 instanceof C0433) {
            C0433 var4 = (C0433)var3;
            return var4.m1603(var2.method_18798(), var1);
         }
      }

      return var1;
   }
}
