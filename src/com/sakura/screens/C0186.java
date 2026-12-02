package com.sakura.screens;

final class C0186 extends Record {
   private final float f1483;
   private final float f2441;
   private final float f5836;
   private final float f1612;
   private final float f0003;
   private final float f2865;
   private final C0251 f7512;

   private C0186(float var1, float var2, float var3, float var4, float var5, float var6, C0251 var7) {
      this.f1483 = var1;
      this.f2441 = var2;
      this.f5836 = var3;
      this.f1612 = var4;
      this.f0003 = var5;
      this.f2865 = var6;
      this.f7512 = var7;
   }

   boolean m2180(float var1, float var2) {
      return var1 >= this.f1483 && var1 < this.f1483 + this.f5836 && var2 >= this.f2441 && var2 < this.f2441 + this.f1612 && var2 >= this.f0003 && var2 < this.f2865;
   }

   public final String toString() {
      return this.toString<invokedynamic>(this);
   }

   public final int hashCode() {
      return this.hashCode<invokedynamic>(this);
   }

   public final boolean equals(Object var1) {
      return this.equals<invokedynamic>(this, var1);
   }

   public float m2568() {
      return this.f1483;
   }

   public float m2654() {
      return this.f2441;
   }

   public float m0619() {
      return this.f5836;
   }

   public float m0385() {
      return this.f1612;
   }

   public float m2298() {
      return this.f0003;
   }

   public float m0638() {
      return this.f2865;
   }

   public C0251 m2815() {
      return this.f7512;
   }
}
