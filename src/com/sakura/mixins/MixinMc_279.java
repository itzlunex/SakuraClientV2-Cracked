package com.sakura.mixins;

import java.util.List;
import net.minecraft.class_279;
import net.minecraft.class_283;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_279.class})
public interface MixinMc_279 {
   @Accessor("field_1497")
   List<class_283> sakura$passes();
}
