package com.sakura.gui;

public final class C0088 {
   private C0088() {
   }

   public static double m1944(double var0) {
      return Double.isFinite(var0) ? Math.max((double)0.0F, Math.min((double)100.0F, var0)) : (double)100.0F;
   }

   public static double m1531(double var0, double var2, double var4) {
      double var6 = m1944(var4);
      return var6 == (double)0.0F ? var0 : (var6 == (double)100.0F ? var2 : var0 + (var2 - var0) * (var6 / (double)100.0F));
   }

   public static double m0105(double var0, double var2) {
      double var4 = m1944(var2);
      return var4 == (double)100.0F ? var0 : var0 * (var4 / (double)100.0F);
   }

   public static float m2337(float var0, double var1) {
      return !Double.isFinite(var1) ? var0 : (float)((double)var0 * Math.max((double)1.0F, Math.min((double)5.0F, var1)));
   }
}
