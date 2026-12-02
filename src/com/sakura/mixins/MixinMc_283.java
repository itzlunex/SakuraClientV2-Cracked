package com.sakura.mixins;

import com.mojang.blaze3d.buffers.GpuBuffer;
import java.util.Map;
import net.minecraft.class_283;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_283.class})
public interface MixinMc_283 {
   @Accessor("field_60123")
   Map<String, GpuBuffer> sakura$uniformBuffers();
}
