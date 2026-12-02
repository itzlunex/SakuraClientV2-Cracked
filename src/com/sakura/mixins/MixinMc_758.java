package com.sakura.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0819;
import com.sakura.modules.C0709;
import com.sakura.modules.C0773;
import com.sakura.modules.C0844;
import java.nio.ByteBuffer;
import net.minecraft.class_4184;
import net.minecraft.class_5636;
import net.minecraft.class_638;
import net.minecraft.class_758;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_758.class})
public abstract class MixinMc_758 {
   @Inject(
      method = {"method_62185"},
      at = {@At("RETURN")}
   )
   private void m3282(class_4184 var1, float var2, class_638 var3, int var4, float var5, CallbackInfoReturnable<Vector4f> var6) {
      C0709.m1010((Vector4f)var6.getReturnValue(), var1.method_19334());
      if (var1.method_19334() == class_5636.field_27888) {
         C0773.m0681((Vector4f)var6.getReturnValue());
      }

      if (C0844.m1358()) {
         Vector4f var7 = (Vector4f)var6.getReturnValue();
         int var8 = C0819.m0511(0.0F);
         float var9 = C0844.f4035.f6000.m2298() * 0.8F;
         var7.set(var7.x + ((float)C0067.m2001(var8) / 255.0F - var7.x) * var9, var7.y + ((float)C0067.m2588(var8) / 255.0F - var7.y) * var9, var7.z + ((float)C0067.m2938(var8) / 255.0F - var7.z) * var9, var7.w);
      }

   }

   @WrapOperation(
      method = {"method_3211(Lnet/minecraft/class_4184;ILnet/minecraft/class_9779;FLnet/minecraft/class_638;)Lorg/joml/Vector4f;"},
      at = {@At(
   value = "INVOKE",
   target = "Lnet/minecraft/class_758;method_71110(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V"
)}
   )
   private void m2138(class_758 var1, ByteBuffer var2, int var3, Vector4f var4, float var5, float var6, float var7, float var8, float var9, float var10, Operation<Void> var11, @Local(argsOnly = true) class_4184 var12) {
      float[] var13 = new float[]{var5, var6, var7, var8, var9, var10};
      C0709.m1986(var13, var12.method_19334());
      var11.call(new Object[]{var1, var2, var3, var4, var13[0], var13[1], var13[2], var13[3], var13[4], var13[5]});
   }
}
