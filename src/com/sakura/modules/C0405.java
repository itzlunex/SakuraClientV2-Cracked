package com.sakura.modules;

import net.minecraft.class_2777;
import net.minecraft.class_634;

record C0405(class_2777 packet, long time, class_634 handler) {
   private C0405(class_2777 var1, long var2, class_634 var4) {
      this.packet = var1;
      this.time = var2;
      this.handler = var4;
   }
}
