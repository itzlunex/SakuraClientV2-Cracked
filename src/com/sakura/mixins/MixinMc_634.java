package com.sakura.mixins;

import com.sakura.modules.C0175;
import com.sakura.modules.C0973;
import net.minecraft.class_2777;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class MixinMc_634 implements C0175 {
   @Inject(
      method = {"method_11086"},
      at = {@At("HEAD")},
      cancellable = true,
      require = 0
   )
   private void m2076(class_2777 var1, CallbackInfo var2) {
      C0973 var3 = C0973.f1588;
      if (var3 != null && var3.m2505(var1, (class_634)this)) {
         var2.cancel();
      }

   }

   @Invoker("method_11086")
   public abstract void sakura$onEntityPosition(class_2777 var1);
}
