package com.sakura.mixins;

import com.sakura.gui.C0227;
import com.sakura.math.C0726;
import com.sakura.modules.C0433;
import com.sakura.modules.C0985;
import java.util.Objects;
import java.util.Optional;
import net.minecraft.class_243;
import net.minecraft.class_2664;
import net.minecraft.class_310;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(
   value = {class_634.class},
   remap = false
)
public class MixinMc_634_2 {
   @Redirect(
      method = {"method_11124"},
      at = @At(
   value = "INVOKE",
   target = "Lnet/minecraft/class_2664;comp_2884()Ljava/util/Optional;"
)
   )
   private Optional<class_243> m0334(class_2664 var1) {
      Optional var2 = var1.comp_2884();
      C0985 var3 = C0227.m2961(C0726.f6568);
      Optional var10000;
      if (class_310.method_1551().field_1724 != null && var3 instanceof C0433 var4) {
         Objects.requireNonNull(var4);
         var10000 = var2.map(var4::m0703);
      } else {
         var10000 = var2;
      }

      return var10000;
   }
}
