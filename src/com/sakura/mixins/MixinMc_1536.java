package com.sakura.mixins;

import net.minecraft.class_1536;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_1536.class})
public interface MixinMc_1536 {
   @Accessor("field_7173")
   int sakura$hookCountdown();
}
