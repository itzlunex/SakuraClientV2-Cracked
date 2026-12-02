package com.sakura.shaders;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.sakura.render.C0193;
import net.minecraft.class_11231;
import net.minecraft.class_11244;
import net.minecraft.class_4588;
import net.minecraft.class_8030;
import org.joml.Matrix3x2f;
import org.joml.Vector2f;
import org.jspecify.annotations.Nullable;

public final class C0111 extends Record implements class_11244 {
   private final RenderPipeline f6612;
   private final Matrix3x2f f6901;
   private final float f0079;
   private final float f5285;
   private final float f5723;
   private final float f4467;
   private final float f6984;
   private final float f7175;
   private final int f3041;
   private final int f5533;
   private final int f5984;
   private final int f6692;
   private final @Nullable class_8030 m823PPFxX5Gp5G;
   private final @Nullable class_8030 UmVRPHahCLh8WzmpafsRb;

   public C0111(RenderPipeline var1, Matrix3x2f var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10, int var11, int var12, @Nullable class_8030 var13, @Nullable class_8030 var14) {
      this.f6612 = var1;
      this.f6901 = var2;
      this.f0079 = var3;
      this.f5285 = var4;
      this.f5723 = var5;
      this.f4467 = var6;
      this.f6984 = var7;
      this.f7175 = var8;
      this.f3041 = var9;
      this.f5533 = var10;
      this.f5984 = var11;
      this.f6692 = var12;
      this.m823PPFxX5Gp5G = var13;
      this.UmVRPHahCLh8WzmpafsRb = var14;
   }

   public static C0111 m0512(RenderPipeline var0, Matrix3x2f var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, int var10, int var11, @Nullable class_8030 var12) {
      float var13 = m0129(var0, var7);
      class_8030 var14 = (new class_8030((int)Math.floor((double)(var2 - var13)), (int)Math.floor((double)(var3 - var13)), (int)Math.ceil((double)(var4 + var13 * 2.0F)) + 1, (int)Math.ceil((double)(var5 + var13 * 2.0F)) + 1)).method_71523(var1);
      class_8030 var15 = var12 != null ? var12.method_49701(var14) : var14;
      return new C0111(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var15);
   }

   private static float m0129(RenderPipeline var0, float var1) {
      return (var0 == C0193.f1891 ? var1 : 0.0F) + 1.5F;
   }

   public void method_70917(class_4588 var1) {
      float var2 = m0129(this.f6612, this.f7175);
      float var3 = this.f5723 / 2.0F;
      float var4 = this.f4467 / 2.0F;
      float var5 = this.f0079 + var3;
      float var6 = this.f5285 + var4;
      float var7 = Math.max(0.0F, Math.min(this.f6984, Math.min(var3, var4)));
      float var8 = var7 + 4096.0F * (float)Math.round(Math.max(0.0F, this.f7175) * 2.0F);
      int var9 = Math.min(32767, Math.round(var3 * 4.0F));
      int var10 = Math.min(32767, Math.round(var4 * 4.0F));
      this.m0110(var1, this.f0079 - var2, this.f5285 - var2, var5, var6, var8, var9, var10, this.f3041);
      this.m0110(var1, this.f0079 - var2, this.f5285 + this.f4467 + var2, var5, var6, var8, var9, var10, this.f6692);
      this.m0110(var1, this.f0079 + this.f5723 + var2, this.f5285 + this.f4467 + var2, var5, var6, var8, var9, var10, this.f5984);
      this.m0110(var1, this.f0079 + this.f5723 + var2, this.f5285 - var2, var5, var6, var8, var9, var10, this.f5533);
   }

   private void m0110(class_4588 var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8, int var9) {
      Vector2f var10 = this.f6901.transformPosition(var2, var3, new Vector2f());
      var1.method_22912(var10.x, var10.y, var6).method_39415(var9).method_22913(var2 - var4, var3 - var5).method_22921(var7, var8);
   }

   public class_11231 comp_4056() {
      return class_11231.method_70899();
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
      return this.f6612;
   }

   public Matrix3x2f m2222() {
      return this.f6901;
   }

   public float m2654() {
      return this.f0079;
   }

   public float m0619() {
      return this.f5285;
   }

   public float m0385() {
      return this.f5723;
   }

   public float m2298() {
      return this.f4467;
   }

   public float m0638() {
      return this.f6984;
   }

   public float m2660() {
      return this.f7175;
   }

   public int h() {
      return this.f3041;
   }

   public int m0302() {
      return this.f5533;
   }

   public int m1025() {
      return this.f5984;
   }

   public int m2997() {
      return this.f6692;
   }

   public @Nullable class_8030 comp_4069() {
      return this.m823PPFxX5Gp5G;
   }

   public @Nullable class_8030 comp_4274() {
      return this.UmVRPHahCLh8WzmpafsRb;
   }
}
