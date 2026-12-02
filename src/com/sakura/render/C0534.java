package com.sakura.render;

import net.minecraft.class_4588;

public final class C0534 implements class_4588 {
   private final class_4588 f4210;
   private final float f2100;
   private final float f3246;
   private final float f0356;
   private final boolean f0891;

   public C0534(class_4588 var1, int var2, float var3, boolean var4) {
      this.f4210 = var1;
      float var5 = Math.max(0.0F, Math.min(1.0F, var3));
      this.f2100 = 1.0F - var5 + var5 * ((float)(var2 >> 16 & 255) / 255.0F);
      this.f3246 = 1.0F - var5 + var5 * ((float)(var2 >> 8 & 255) / 255.0F);
      this.f0356 = 1.0F - var5 + var5 * ((float)(var2 & 255) / 255.0F);
      this.f0891 = var4;
   }

   public class_4588 method_22912(float var1, float var2, float var3) {
      this.f4210.method_22912(var1, var2, var3);
      return this;
   }

   public class_4588 method_1336(int var1, int var2, int var3, int var4) {
      this.f4210.method_1336(Math.min(255, (int)((float)var1 * this.f2100)), Math.min(255, (int)((float)var2 * this.f3246)), Math.min(255, (int)((float)var3 * this.f0356)), var4);
      return this;
   }

   public class_4588 method_39415(int var1) {
      int var2 = var1 >>> 24 & 255;
      int var3 = Math.min(255, (int)((float)(var1 >> 16 & 255) * this.f2100));
      int var4 = Math.min(255, (int)((float)(var1 >> 8 & 255) * this.f3246));
      int var5 = Math.min(255, (int)((float)(var1 & 255) * this.f0356));
      this.f4210.method_39415(var2 << 24 | var3 << 16 | var4 << 8 | var5);
      return this;
   }

   public class_4588 method_22913(float var1, float var2) {
      this.f4210.method_22913(var1, var2);
      return this;
   }

   public class_4588 method_60796(int var1, int var2) {
      this.f4210.method_60796(var1, var2);
      return this;
   }

   public class_4588 method_22921(int var1, int var2) {
      if (this.f0891) {
         this.f4210.method_22921(Math.max(var1, 240), Math.max(var2, 240));
      } else {
         this.f4210.method_22921(var1, var2);
      }

      return this;
   }

   public class_4588 method_22914(float var1, float var2, float var3) {
      this.f4210.method_22914(var1, var2, var3);
      return this;
   }

   public class_4588 method_75298(float var1) {
      this.f4210.method_75298(var1);
      return this;
   }
}
