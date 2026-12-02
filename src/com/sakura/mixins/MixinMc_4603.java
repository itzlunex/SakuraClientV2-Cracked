package com.sakura.mixins;

import com.sakura.math.C0554;
import com.sakura.modules.C0825;
import net.minecraft.class_1058;
import net.minecraft.class_11659;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_4603;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_4603.class})
public abstract class MixinMc_4603 {
   @Unique
   private static boolean f5317;

   @Inject(
      method = {"method_23070"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void m1614(class_4587 var0, class_4597 var1, class_1058 var2, CallbackInfo var3) {
      if (C0825.m0707(C0554.f6781)) {
         var3.cancel();
      } else {
         f5317 = C0825.m0707(C0554.f8449);
         if (f5317) {
            var0.method_22903();
            var0.method_46416(0.0F, -0.32F, 0.0F);
         }

      }
   }

   @Inject(
      method = {"method_23070"},
      at = {@At("RETURN")}
   )
   private static void m2056(class_4587 var0, class_4597 var1, class_1058 var2, CallbackInfo var3) {
      if (f5317) {
         f5317 = false;
         var0.method_22909();
      }

   }

   @Inject(
      method = {"method_23069"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void m0743(class_310 var0, class_4587 var1, class_4597 var2, CallbackInfo var3) {
      if (C0825.m0707(C0554.f4694)) {
         var3.cancel();
      }

   }

   @Inject(
      method = {"method_70939"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void m0694(class_4587 var1, float var2, class_11659 var3, CallbackInfo var4) {
      if (C0825.m0707(C0554.f6428)) {
         var4.cancel();
      }

   }
}
