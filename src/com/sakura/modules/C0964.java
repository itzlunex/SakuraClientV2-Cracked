package com.sakura.modules;

public final class C0964 {
   private C0964() {
   }

   public static double[] m0736(double var0, double var2, double var4, double var6, int var8, double var9) {
      if (Double.isFinite(var0) && Double.isFinite(var2) && Double.isFinite(var4) && !(var4 <= 0.05) && var8 >= 1) {
         double var11 = Math.hypot(var0, var2);
         if (var11 < 1.0E-8) {
            return null;
         } else {
            double var13 = Math.tan(Math.toRadians(Math.max((double)30.0F, Math.min((double)150.0F, var6))) * (double)0.5F) * Math.max((double)0.5F, Math.min((double)4.0F, var9)) / (double)var8;
            double var15 = -var2 / var11;
            double var17 = var0 / var11;
            double var19 = 0.1;
            return new double[]{var15 * var19 * var13, var17 * var19 * var13, var19, -var15 * var19 * var13, -var17 * var19 * var13, var19, var0 - var15 * var4 * var13, var2 - var17 * var4 * var13, var4, var0 + var15 * var4 * var13, var2 + var17 * var4 * var13, var4};
         }
      } else {
         return null;
      }
   }
}
