package com.sakura.worldutil;

public class C0138 {
   private float f6992;
   private float f5631;
   private final float f8178;

   public C0138(float var1, float var2) {
      this.f6992 = var1;
      this.f5631 = var1;
      this.f8178 = var2;
   }

   public float m0264(float var1) {
      this.f5631 = var1;
      float var2 = C0705.m0619();
      this.f6992 += (var1 - this.f6992) * (1.0F - (float)Math.exp((double)(-this.f8178 * var2)));
      if (Math.abs(var1 - this.f6992) < 5.0E-4F) {
         this.f6992 = var1;
      }

      return this.f6992;
   }

   public float m2568() {
      return this.f6992;
   }

   public void m1337(float var1) {
      this.f6992 = var1;
      this.f5631 = var1;
   }

   public static float m0862(float var0) {
      var0 = m3138(var0);
      float var1 = 1.0F - var0;
      return 1.0F - var1 * var1 * var1;
   }

   public static float m3083(float var0) {
      var0 = m3138(var0);
      return (float)(-(Math.cos(Math.PI * (double)var0) - (double)1.0F) / (double)2.0F);
   }

   public static float m0834(float var0) {
      var0 = m3138(var0);
      float var1 = 1.70158F;
      float var2 = var1 + 1.0F;
      float var3 = var0 - 1.0F;
      return 1.0F + var2 * var3 * var3 * var3 + var1 * var3 * var3;
   }

   public static float m3138(float var0) {
      return Math.max(0.0F, Math.min(1.0F, var0));
   }
}
