package com.sakura.mixins;

import com.sakura.worldutil.C0819;
import com.sakura.modules.C0844;
import net.minecraft.class_12076;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_9975;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_9975.class})
public abstract class MixinMc_9975 {
   @Inject(
      method = {"method_74926"},
      at = {@At("TAIL")}
   )
   private void m1593(class_638 var1, float var2, class_4184 var3, class_12076 var4, CallbackInfo var5) {
      if (C0844.m1358()) {
         float var6 = C0844.f4035.f6000.m2298();
         var4.field_63097 = C0819.m0186(var4.field_63097, 0.0F, var6);
         var4.field_63095 = C0819.m0186(var4.field_63095, 0.5F, var6);
      }
   }
}
