package com.sakura.mixins;

import com.sakura.modules.C0749;
import net.minecraft.class_1921;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_918;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_918.class})
public abstract class MixinMc_918 {
   @Inject(
      method = {"method_23181"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private static void m0515(class_4597 var0, class_1921 var1, boolean var2, boolean var3, CallbackInfoReturnable<class_4588> var4) {
      class_4588 var5 = C0749.m1341((class_4588)var4.getReturnValue());
      if (var5 != null) {
         var4.setReturnValue(var5);
      }

   }

   @Inject(
      method = {"method_71138"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private static void m1350(class_4597 var0, class_1921 var1, class_4587.class_4665 var2, CallbackInfoReturnable<class_4588> var3) {
      class_4588 var4 = C0749.m1341((class_4588)var3.getReturnValue());
      if (var4 != null) {
         var3.setReturnValue(var4);
      }

   }
}
