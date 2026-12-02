package com.sakura.gui;

public final class C0755 {
   private C0755() {
   }

   public static double[] m0777(double var0, double var2, double var4, int var6) {
      double var7 = Math.hypot(var0, var2);
      if (var7 < 1.0E-6) {
         return new double[]{(double)0.0F, (double)0.0F};
      } else {
         double var9 = Math.max(-0.7, Math.min(0.7, (var7 - var4) * 0.8));
         double var11 = var0 / var7 * var9 - var2 / var7 * (double)var6;
         double var13 = var2 / var7 * var9 + var0 / var7 * (double)var6;
         double var15 = Math.hypot(var11, var13);
         return new double[]{var11 / Math.max((double)1.0F, var15), var13 / Math.max((double)1.0F, var15)};
      }
   }

   public static int[] m0138(float var0, float var1) {
      if (Float.isFinite(var0) && Float.isFinite(var1) && !(Math.hypot((double)var0, (double)var1) < 1.0E-4)) {
         int var2 = Math.floorMod((int)Math.round(Math.atan2((double)var0, (double)var1) / (Math.PI / 4D)), 8);
         int[] var10000;
         switch (var2) {
            case 0 -> var10000 = new int[]{0, 1};
            case 1 -> var10000 = new int[]{1, 1};
            case 2 -> var10000 = new int[]{1, 0};
            case 3 -> var10000 = new int[]{1, -1};
            case 4 -> var10000 = new int[]{0, -1};
            case 5 -> var10000 = new int[]{-1, -1};
            case 6 -> var10000 = new int[]{-1, 0};
            default -> var10000 = new int[]{-1, 1};
         }

         return var10000;
      } else {
         return new int[]{0, 0};
      }
   }

   public static float[] m1459(double var0, double var2, float var4) {
      double var5 = Math.toRadians((double)var4);
      return new float[]{(float)(var0 * Math.cos(var5) + var2 * Math.sin(var5)), (float)(-var0 * Math.sin(var5) + var2 * Math.cos(var5))};
   }
}
