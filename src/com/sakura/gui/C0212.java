package com.sakura.gui;

public final class C0212 {
   private final double f1001;
   private final double f4318;
   private final boolean f1801;
   private final long f6163;

   public C0212(double var1, double var3, boolean var5, long var6) {
      this.f1001 = m2527(var1);
      this.f4318 = m2527(var3);
      this.f1801 = var5;
      this.f6163 = var6;
   }

   private static double m2527(double var0) {
      return Double.isFinite(var0) ? Math.max((double)0.0F, var0) : (double)0.0F;
   }

   public double m1370(long var1) {
      double var3 = this.f1001 + (this.f1801 ? Math.max((double)0.0F, (double)(var1 - this.f6163) / (double)1.0E9F) : (double)0.0F);
      return this.f4318 > (double)0.0F ? Math.min(this.f4318, var3) : var3;
   }

   public float m1052(long var1) {
      return this.f4318 > (double)0.0F ? (float)Math.min((double)1.0F, this.m1370(var1) / this.f4318) : -1.0F;
   }

   public long m3153() {
      return (long)this.f4318;
   }
}
