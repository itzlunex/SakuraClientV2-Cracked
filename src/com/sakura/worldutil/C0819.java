package com.sakura.worldutil;

import com.sakura.modules.C0844;

public final class C0819 {
   private C0819() {
   }

   public static boolean m0946() {
      return C0844.m1451();
   }

   public static float m0264(float var0) {
      C0844 var1 = C0844.f4035;
      double var2 = var1 != null ? (double)var1.f5895.m2298() : (double)1.0F;
      double var4 = var1 != null ? (double)var1.f4347.m2298() : 0.35;
      double var6 = (C0705.m1166() * var2 * 0.1 + (double)var0 * var4) % (double)1.0F;
      return (float)(var6 < (double)0.0F ? var6 + (double)1.0F : var6);
   }

   public static int m0511(float var0) {
      return m2547(var0, 255);
   }

   public static int m2547(float var0, int var1) {
      C0844 var2 = C0844.f4035;
      float var3 = var2 != null ? var2.f0371.m2298() : 0.7F;
      float var4 = var2 != null ? var2.ZFSDNWgzdqZp.m2298() : 1.0F;
      return C0067.m0449(m0264(var0), var3, var4, var1);
   }

   public static int m1759(float var0, int var1) {
      C0844 var2 = C0844.f4035;
      float var3 = var2 != null ? var2.f0371.m2298() : 0.7F;
      float var4 = var2 != null ? var2.ZFSDNWgzdqZp.m2298() : 1.0F;
      float var5 = (m0264(0.0F) + var0) % 1.0F;
      return C0067.m0449(var5 < 0.0F ? var5 + 1.0F : var5, var3, var4, var1);
   }

   public static int m0399(int var0, float var1) {
      if (!m0946()) {
         return var0;
      } else {
         float[] var2 = C0067.m0801(var0);
         if (var2[1] < 0.08F) {
            return var0;
         } else {
            C0844 var3 = C0844.f4035;
            float var4 = Math.max(var2[1], var3 != null ? var3.f0371.m2298() : 0.7F);
            return C0067.m0449(m0264(var1), var4, var2[2], C0067.m1130(var0));
         }
      }
   }

   public static int m0186(int var0, float var1, float var2) {
      return !m0946() ? var0 : C0067.m0957(var0, m2547(var1, C0067.m1130(var0)), var2);
   }
}
