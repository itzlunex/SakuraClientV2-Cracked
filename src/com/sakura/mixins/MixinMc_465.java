package com.sakura.mixins;

import net.minecraft.class_1735;
import net.minecraft.class_465;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(
   value = {class_465.class},
   remap = false
)
public interface MixinMc_465 {
   @Accessor("field_2787")
   void sakura$focusedSlot(class_1735 var1);

   @Accessor("field_2776")
   int sakura$x();

   @Accessor("field_2800")
   int sakura$y();
}
