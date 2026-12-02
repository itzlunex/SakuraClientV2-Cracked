package com.sakura.mixins;

import com.sakura.worldutil.C0393;
import com.sakura.worldutil.C0687;
import com.sakura.worldutil.C0705;
import com.sakura.events.Events;
import com.sakura.math.C0480;
import com.sakura.modules.C0087;
import com.sakura.modules.C0474;
import com.sakura.modules.C0529;
import com.sakura.modules.C0825;
import com.sakura.modules.C0843;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import net.minecraft.class_9779;
import net.minecraft.class_9920;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_757.class})
public abstract class MixinMc_757_2 {
   @Shadow
   @Final
   private class_310 field_4015;
   @Shadow
   @Final
   private class_9920 field_53066;

   @Inject(
      method = {"method_3192"},
      at = {@At("HEAD")}
   )
   private void m2656(class_9779 var1, boolean var2, CallbackInfo var3) {
      C0705.m0792();
   }

   @Inject(
      method = {"method_3192"},
      at = {@At(
   value = "INVOKE",
   target = "Lnet/minecraft/class_761;method_3254()V",
   shift = Shift.AFTER
)}
   )
   private void m1555(class_9779 var1, boolean var2, CallbackInfo var3) {
      try {
         C0474.m2895(this.field_4015, this.field_53066);
      } catch (Throwable var6) {
         Events.f4280.error(C0480.f3249, var6);
      }

      try {
         C0087.m2895(this.field_4015, this.field_53066);
      } catch (Throwable var5) {
         Events.f4280.error(C0480.chwmCgUBPNqJQgmzvbLTTF, var5);
      }

   }

   @Inject(
      method = {"method_3198"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void m1093(class_4587 var1, float var2, CallbackInfo var3) {
      C0393.m1096(var1);
      if (C0825.m0707(C0480.f1747)) {
         var3.cancel();
      }

   }

   @Inject(
      method = {"method_3186"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void m3202(class_4587 var1, float var2, CallbackInfo var3) {
      if (C0825.m0707(C0480.f5540)) {
         var3.cancel();
      }

   }

   @Inject(
      method = {"method_3196"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void m0107(class_4184 var1, float var2, boolean var3, CallbackInfoReturnable<Float> var4) {
      if (var3) {
         float var5 = C0529.m2171();
         if (var5 != 1.0F) {
            var4.setReturnValue((Float)var4.getReturnValue() / var5);
         }

         C0687.f6482 = (Float)var4.getReturnValue();
      }

   }

   @ModifyArg(
      method = {"method_3199"},
      at = @At(
   value = "INVOKE",
   target = "Lnet/minecraft/class_742;method_3118(ZF)F"
),
      index = 1
   )
   private float m3214(float var1) {
      return C0825.m0707(C0480.f1449) ? 0.0F : var1;
   }

   @ModifyArg(
      method = {"method_22973"},
      at = @At(
   value = "INVOKE",
   target = "Lorg/joml/Matrix4f;perspective(FFFF)Lorg/joml/Matrix4f;"
),
      index = 1
   )
   private float m1980(float var1) {
      return C0843.m0264(var1);
   }
}
