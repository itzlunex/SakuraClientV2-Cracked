package com.sakura.mixins;

import com.sakura.internal.C0319;
import com.sakura.events.Events;
import com.sakura.modules.C0043;
import com.sakura.modules.C0899;
import com.sakura.modules.C0985;
import net.minecraft.class_310;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(
   value = {class_746.class},
   remap = false
)
public abstract class MixinMc_746_2 {
   @Unique
   private boolean f0584;
   @Unique
   private float f6709;
   @Unique
   private float f4044;

   @Unique
   private boolean m2130() {
      class_310 var1 = class_310.method_1551();
      C0899 var2 = C0899.m3355();
      if (var2 != null && var2.m1868() && var1.field_1724 == this && var1.field_1687 != null && var1.field_1755 == null && !var1.field_1690.field_1886.method_1434() && !var1.field_1690.field_1904.method_1434() && !var1.field_1724.method_6115()) {
         C0043 var3 = Events.m2115();
         if (var3 != null) {
            for(Object var5 : var3.m1985()) {
               C0985 var6 = (C0985)var5;
               if (var6.m1868() && (var6.m2433().equals(C0319.f7978) || var6.m2433().equals(C0319.f0487))) {
                  return false;
               }
            }
         }

         return true;
      } else {
         return false;
      }
   }

   @Inject(
      method = {"method_3136"},
      at = {@At("HEAD")}
   )
   private void m2687(CallbackInfo var1) {
      this.f0584 = this.m2130();
      if (this.f0584) {
         class_746 var2 = (class_746)this;
         C0899 var3 = C0899.m3355();
         this.f6709 = var3.m1190(var2.method_36454());
         this.f4044 = var3.m3126(var2.method_36455());
      }
   }

   @Redirect(
      method = {"method_3136"},
      at = {@At(
   value = "INVOKE",
   target = "Lnet/minecraft/class_746;method_36454()F"
)}
   )
   private float m0798(class_746 var1) {
      return this.f0584 ? this.f6709 : var1.method_36454();
   }

   @Redirect(
      method = {"method_3136"},
      at = {@At(
   value = "INVOKE",
   target = "Lnet/minecraft/class_746;method_36455()F"
)}
   )
   private float m0842(class_746 var1) {
      return this.f0584 ? this.f4044 : var1.method_36455();
   }

   @Inject(
      method = {"method_3136"},
      at = {@At("RETURN")}
   )
   private void m1674(CallbackInfo var1) {
      this.f0584 = false;
   }

   @ModifyArgs(
      method = {"method_5773"},
      at = {@At(
   value = "INVOKE",
   target = "Lnet/minecraft/class_2828$class_2831;<init>(FFZZ)V"
)}
   )
   private void m2867(Args var1) {
      if (this.m2130()) {
         C0899 var2 = C0899.m3355();
         var1.set(0, var2.m1190((Float)var1.get(0)));
         var1.set(1, var2.m3126((Float)var1.get(1)));
      }
   }
}
