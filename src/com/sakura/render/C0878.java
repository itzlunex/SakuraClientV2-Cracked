package com.sakura.render;

import java.util.Arrays;
import net.minecraft.class_1921;
import net.minecraft.class_4588;

final class C0878 {
   private final class_1921 f6660;
   private final boolean f0610;
   private float[] f5173 = new float[12288];
   private float[] f0527 = new float[8192];
   private int[] f7765 = new int[4096];
   private int f2085;

   C0878(class_1921 var1, boolean var2) {
      this.f6660 = var1;
      this.f0610 = var2;
   }

   void m0792() {
      this.f2085 = 0;
   }

   private void m1753() {
      if (this.f2085 >= this.f7765.length) {
         int var1 = this.f7765.length * 2;
         this.f5173 = Arrays.copyOf(this.f5173, var1 * 3);
         this.f0527 = Arrays.copyOf(this.f0527, var1 * 2);
         this.f7765 = Arrays.copyOf(this.f7765, var1);
      }

   }

   void m0266(float var1, float var2, float var3, float var4, float var5, int var6) {
      this.m1753();
      this.f5173[this.f2085 * 3] = var1;
      this.f5173[this.f2085 * 3 + 1] = var2;
      this.f5173[this.f2085 * 3 + 2] = var3;
      this.f0527[this.f2085 * 2] = var4;
      this.f0527[this.f2085 * 2 + 1] = var5;
      this.f7765[this.f2085] = var6;
      ++this.f2085;
   }

   void m2869(float var1, float var2, float var3, int var4) {
      this.m1753();
      this.f5173[this.f2085 * 3] = var1;
      this.f5173[this.f2085 * 3 + 1] = var2;
      this.f5173[this.f2085 * 3 + 2] = var3;
      this.f7765[this.f2085] = var4;
      ++this.f2085;
   }

   void m3171() {
      if (this.f2085 < 4) {
         this.f2085 = 0;
      } else {
         class_4588 var1 = C0327.f1862.method_73477(this.f6660);
         int var2 = this.f2085 - this.f2085 % 4;

         for(int var3 = 0; var3 < var2; ++var3) {
            var1.method_22918(C0327.f2475, this.f5173[var3 * 3], this.f5173[var3 * 3 + 1], this.f5173[var3 * 3 + 2]);
            if (this.f0610) {
               var1.method_22913(this.f0527[var3 * 2], this.f0527[var3 * 2 + 1]);
            }

            var1.method_39415(this.f7765[var3]);
         }

         C0327.f1862.method_22994(this.f6660);
         this.f2085 = 0;
      }
   }
}
