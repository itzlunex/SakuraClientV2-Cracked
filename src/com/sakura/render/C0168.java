package com.sakura.render;

import net.minecraft.class_2680;
import org.joml.Quaternionf;

final class C0168 extends Record {
   private final class_2680 f0029;
   private final double f6909;
   private final double f2039;
   private final double f8217;
   private final float f6521;
   private final Quaternionf f4940;
   private final int f5915;

   private C0168(class_2680 var1, double var2, double var4, double var6, float var8, Quaternionf var9, int var10) {
      this.f0029 = var1;
      this.f6909 = var2;
      this.f2039 = var4;
      this.f8217 = var6;
      this.f6521 = var8;
      this.f4940 = var9;
      this.f5915 = var10;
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

   public class_2680 m3298() {
      return this.f0029;
   }

   public double m2402() {
      return this.f6909;
   }

   public double m3112() {
      return this.f2039;
   }

   public double m1166() {
      return this.f8217;
   }

   public float m2298() {
      return this.f6521;
   }

   public Quaternionf m2068() {
      return this.f4940;
   }

   public int m0800() {
      return this.f5915;
   }
}
