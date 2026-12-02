package com.sakura.mixins;

import com.sakura.gui.C0227;
import com.sakura.gui.C0755;
import com.sakura.math.C0791;
import com.sakura.modules.C0297;
import com.sakura.modules.C0432;
import com.sakura.modules.C0459;
import com.sakura.modules.C0985;
import net.minecraft.class_10185;
import net.minecraft.class_241;
import net.minecraft.class_310;
import net.minecraft.class_743;
import net.minecraft.class_744;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   value = {class_743.class},
   remap = false
)
public abstract class MixinMc_743 extends class_744 {
   @Inject(
      method = {"method_3129"},
      at = {@At("TAIL")}
   )
   private void m1971(CallbackInfo var1) {
      class_310 var2 = class_310.method_1551();
      if (C0297.m3199()) {
         C0297.m2863(this.field_54155);
         this.field_54155 = new class_10185(false, false, false, false, false, false, false);
         this.field_55868 = new class_241(0.0F, 0.0F);
      } else if (var2.field_1724 != null && var2.field_1687 != null && var2.field_1755 == null && var2.method_1569()) {
         boolean var3 = this.field_54155.comp_3163() || C0227.m1830(C0791.f3303) || C0227.m1258();
         C0985 var4 = C0227.m2961(C0791.f5793);
         if (var4 instanceof C0459) {
            C0459 var5 = (C0459)var4;
            var3 |= var5.m2594();
         }

         float[] var12 = null;

         for(String var9 : new String[]{C0791.f2603, C0791.f5795}) {
            C0985 var10 = C0227.m2961(var9);
            if (var10 instanceof C0432) {
               C0432 var11 = (C0432)var10;
               var12 = var11.m1973();
               if (var12 != null) {
                  break;
               }
            }
         }

         boolean var13 = this.field_54155.comp_3159();
         boolean var14 = this.field_54155.comp_3160();
         boolean var15 = this.field_54155.comp_3161();
         boolean var16 = this.field_54155.comp_3162();
         if (var12 != null) {
            int[] var17 = C0755.m0138(var12[0], var12[1]);
            var13 = var17[1] > 0;
            var14 = var17[1] < 0;
            var15 = var17[0] > 0;
            var16 = var17[0] < 0;
            this.field_55868 = (new class_241((var15 ? 1.0F : 0.0F) - (var16 ? 1.0F : 0.0F), (var13 ? 1.0F : 0.0F) - (var14 ? 1.0F : 0.0F))).method_35581();
         }

         boolean var18 = !C0227.m2603() && this.field_54155.comp_3165();
         if (C0227.m2603()) {
            var2.field_1724.method_5728(false);
         }

         this.field_54155 = new class_10185(var13, var14, var15, var16, var3, this.field_54155.comp_3164(), var18);
      }
   }
}
