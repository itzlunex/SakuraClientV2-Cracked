package com.sakura.gui;

public final class C0605 {
   private double f7058;
   private double f5944;

   public void m2987() {
      this.f7058 = this.f5944 = (double)0.0F;
   }

   public static double m1823(double var0) {
      return var0 - (double)360.0F * Math.floor((var0 + (double)180.0F) / (double)360.0F);
   }

   public double[] m0688(double var1, double var3, double var5, double var7, double var9, double var11, double var13) {
      var13 = Math.max((double)0.0F, Math.min(0.05, var13));
      double var15 = Math.max((double)1.0F, var9);
      double var17 = var15 / (0.012 + Math.max((double)0.0F, Math.min((double)100.0F, var11)) * 0.0035);
      double var19 = m1823(var5 - var1);
      double var21 = Math.max((double)-90.0F, Math.min((double)90.0F, var7)) - var3;
      this.f7058 = m1897(this.f7058, var19, var15, var17, var13);
      this.f5944 = m1897(this.f5944, var21, var15, var17, var13);
      double var23 = this.f7058 * var13;
      double var25 = this.f5944 * var13;
      if (Math.abs(var23) > Math.abs(var19) && Math.signum(var23) == Math.signum(var19)) {
         var23 = var19;
         this.f7058 = (double)0.0F;
      }

      if (Math.abs(var25) > Math.abs(var21) && Math.signum(var25) == Math.signum(var21)) {
         var25 = var21;
         this.f5944 = (double)0.0F;
      }

      if (Math.abs(var19) < 0.025) {
         var23 = (double)0.0F;
         this.f7058 = (double)0.0F;
      }

      if (Math.abs(var21) < 0.025) {
         var25 = (double)0.0F;
         this.f5944 = (double)0.0F;
      }

      return new double[]{var1 + var23, Math.max((double)-90.0F, Math.min((double)90.0F, var3 + var25))};
   }

   private static double m1897(double var0, double var2, double var4, double var6, double var8) {
      double var10 = Math.copySign(Math.min(var4, Math.sqrt((double)2.0F * var6 * Math.abs(var2))), var2);
      return var0 + Math.max(-var6 * var8, Math.min(var6 * var8, var10 - var0));
   }
}
