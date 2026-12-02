package com.sakura.shaders;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.class_11231;
import net.minecraft.class_11244;
import net.minecraft.class_4588;
import net.minecraft.class_8030;
import org.joml.Matrix3x2f;
import org.jspecify.annotations.Nullable;

public final class C0738 extends Record implements class_11244 {
   private final RenderPipeline f7646;
   private final class_11231 FDqHRBCCDuFqrbwgtd;
   private final Matrix3x2f f4278;
   private final float[] f7701;
   private final int[] f7666;
   private final int f7636;
   private final @Nullable class_8030 wJFEfaW8YK8BXNcb;
   private final @Nullable class_8030 DMQYAvoKgvdpr5eSqBPAuv;
   public static final int f3267 = 8;

   public C0738(RenderPipeline var1, class_11231 var2, Matrix3x2f var3, float[] var4, int[] var5, int var6, @Nullable class_8030 var7, @Nullable class_8030 var8) {
      this.f7646 = var1;
      this.FDqHRBCCDuFqrbwgtd = var2;
      this.f4278 = var3;
      this.f7701 = var4;
      this.f7666 = var5;
      this.f7636 = var6;
      this.wJFEfaW8YK8BXNcb = var7;
      this.DMQYAvoKgvdpr5eSqBPAuv = var8;
   }

   public static @Nullable C0738 w4CkmwKJVkquv7e2RZnPpt(RenderPipeline var0, class_11231 var1, Matrix3x2f var2, float[] var3, int[] var4, int var5, @Nullable class_8030 var6) {
      if (var5 <= 0) {
         return null;
      } else {
         float var7 = Float.MAX_VALUE;
         float var8 = Float.MAX_VALUE;
         float var9 = -Float.MAX_VALUE;
         float var10 = -Float.MAX_VALUE;

         for(int var11 = 0; var11 < var5; ++var11) {
            int var12 = var11 * 8;
            var7 = Math.min(var7, var3[var12]);
            var8 = Math.min(var8, var3[var12 + 1]);
            var9 = Math.max(var9, var3[var12 + 2]);
            var10 = Math.max(var10, var3[var12 + 3]);
         }

         class_8030 var13 = (new class_8030((int)Math.floor((double)var7), (int)Math.floor((double)var8), (int)Math.ceil((double)(var9 - var7)) + 1, (int)Math.ceil((double)(var10 - var8)) + 1)).method_71523(var2);
         class_8030 var14 = var6 != null ? var6.method_49701(var13) : var13;
         return new C0738(var0, var1, var2, var3, var4, var5, var6, var14);
      }
   }

   public void method_70917(class_4588 var1) {
      for(int var2 = 0; var2 < this.f7636; ++var2) {
         int var3 = var2 * 8;
         float var4 = this.f7701[var3];
         float var5 = this.f7701[var3 + 1];
         float var6 = this.f7701[var3 + 2];
         float var7 = this.f7701[var3 + 3];
         float var8 = this.f7701[var3 + 4];
         float var9 = this.f7701[var3 + 5];
         float var10 = this.f7701[var3 + 6];
         float var11 = this.f7701[var3 + 7];
         int var12 = this.f7666[var2];
         var1.method_70815(this.f4278, var4, var5).method_22913(var8, var9).method_39415(var12);
         var1.method_70815(this.f4278, var4, var7).method_22913(var8, var11).method_39415(var12);
         var1.method_70815(this.f4278, var6, var7).method_22913(var10, var11).method_39415(var12);
         var1.method_70815(this.f4278, var6, var5).method_22913(var10, var9).method_39415(var12);
      }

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

   public RenderPipeline comp_4055() {
      return this.f7646;
   }

   public class_11231 comp_4056() {
      return this.FDqHRBCCDuFqrbwgtd;
   }

   public Matrix3x2f m2222() {
      return this.f4278;
   }

   public float[] m3016() {
      return this.f7701;
   }

   public int[] m0678() {
      return this.f7666;
   }

   public int m1352() {
      return this.f7636;
   }

   public @Nullable class_8030 comp_4069() {
      return this.wJFEfaW8YK8BXNcb;
   }

   public @Nullable class_8030 comp_4274() {
      return this.DMQYAvoKgvdpr5eSqBPAuv;
   }
}
