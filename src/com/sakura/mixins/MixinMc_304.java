package com.sakura.mixins;

import net.minecraft.class_304;
import net.minecraft.class_3675;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(
   value = {class_304.class},
   remap = false
)
public interface MixinMc_304 {
   @Accessor("field_1655")
   class_3675.class_306 sakura$boundKey();
}
