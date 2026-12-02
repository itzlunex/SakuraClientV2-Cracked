package com.sakura.mixins;

import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(
   value = {class_310.class},
   remap = false
)
public interface MixinMc_310 {
   @Invoker("method_1536")
   boolean sakura$attack();
}
