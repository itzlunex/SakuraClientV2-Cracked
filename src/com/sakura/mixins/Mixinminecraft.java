package com.sakura.mixins;

import com.sakura.modules.C0284;
import com.sakura.modules.C0854;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   targets = {"net.minecraft.class_636"},
   remap = false
)
public abstract class Mixinminecraft {
   private static long f2895;

   @Inject(
      method = {"method_2918"},
      at = @At("HEAD"),
      remap = false
   )
   private void m1431(class_1657 var1, class_1297 var2, CallbackInfo var3) {
      if (var1 instanceof class_746 && var2 instanceof class_1657 && !(var2 instanceof class_746)) {
         C0284 var4 = C0284.m2312();
         if (var4 != null && var4.m1174() && var4.m0717()) {
            long var5 = System.currentTimeMillis();
            if (var5 - f2895 >= var4.m2963()) {
               String var7 = var4.m2906();
               if (var7 != null && !var7.trim().isEmpty()) {
                  C0854.m2666(var7);
                  f2895 = var5;
               }
            }
         }
      }
   }
}
