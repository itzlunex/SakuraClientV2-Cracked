package com.sakura.worldutil;

import java.awt.Color;

public final class C0067 {
   private C0067() {
   }

   public static int m1130(int var0) {
      return var0 >>> 24;
   }

   public static int m2001(int var0) {
      return var0 >> 16 & 255;
   }

   public static int m2588(int var0) {
      return var0 >> 8 & 255;
   }

   public static int m2938(int var0) {
      return var0 & 255;
   }

   public static int m3195(int var0, int var1, int var2, int var3) {
      return m3029(var0) << 24 | m3029(var1) << 16 | m3029(var2) << 8 | m3029(var3);
   }

   private static int m3029(int var0) {
      return Math.max(0, Math.min(255, var0));
   }

   public static int m2644(int var0, int var1) {
      return m3029(var1) << 24 | var0 & 16777215;
   }

   public static int m0399(int var0, float var1) {
      return m2644(var0, Math.round((float)(var0 >>> 24) * Math.max(0.0F, Math.min(1.0F, var1))));
   }

   public static int m0957(int var0, int var1, float var2) {
      var2 = Math.max(0.0F, Math.min(1.0F, var2));
      return m3195(Math.round((float)(var0 >>> 24) + (float)((var1 >>> 24) - (var0 >>> 24)) * var2), Math.round((float)(var0 >> 16 & 255) + (float)((var1 >> 16 & 255) - (var0 >> 16 & 255)) * var2), Math.round((float)(var0 >> 8 & 255) + (float)((var1 >> 8 & 255) - (var0 >> 8 & 255)) * var2), Math.round((float)(var0 & 255) + (float)((var1 & 255) - (var0 & 255)) * var2));
   }

   public static int m1330(int var0, float var1) {
      return m0957(var0, m2644(16777215, var0 >>> 24), var1);
   }

   public static int m2333(int var0, float var1) {
      return m0957(var0, m2644(0, var0 >>> 24), var1);
   }

   public static int m0449(float var0, float var1, float var2, int var3) {
      int var4 = Color.HSBtoRGB(var0, var1, var2);
      return m2644(var4, var3);
   }

   public static float[] m0801(int var0) {
      return Color.RGBtoHSB(var0 >> 16 & 255, var0 >> 8 & 255, var0 & 255, (float[])null);
   }

   public static int m1802(float var0, float var1) {
      float var2 = (float)(((double)System.currentTimeMillis() / (double)1000.0F * (double)var1 * 0.1 + (double)var0) % (double)1.0F);
      return m0449(var2, 0.55F, 1.0F, 255);
   }

   public static int m2040(int var0, float var1) {
      float[] var2 = m0801(var0);
      if (var2[1] < 0.05F) {
         return var0;
      } else {
         float var3 = (var2[0] + var1) % 1.0F;
         return m0449(var3 < 0.0F ? var3 + 1.0F : var3, var2[1], var2[2], var0 >>> 24);
      }
   }

   public static int m2493(int var0, float var1) {
      return m3195(var0 >>> 24, Math.round((float)(var0 >> 16 & 255) * var1), Math.round((float)(var0 >> 8 & 255) * var1), Math.round((float)(var0 & 255) * var1));
   }
}
