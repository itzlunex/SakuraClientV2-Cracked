package com.sakura.worldutil;

import net.minecraft.class_2338;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_2350.class_2351;

public final class C1043 {
   public final int wCDVvgXEtdzjhoZxcSMR;
   public final int f5239;
   public final double[] f0442;
   public final double[] f7582;
   public final double[] f1701;
   private final double[] f7501;
   private final double[] f2301;
   private final double[] f6701;
   private final double[] f7036;
   private final double[] f5099;
   private final int[] f7182;
   private final int[] f7358;
   private final double[] f7151;
   private final boolean[] f1843;
   private int f8446;
   private double f7648;
   private boolean f5500;
   public double f5008 = 9.8;
   public double f7630 = 0.02;
   public double f5438 = 0.8;
   public int f1568 = 5;
   public double f3206;
   public double f7757;
   public double f4161;
   public double f1928;
   public boolean f7656 = true;
   public boolean f0326 = true;
   public double f4549;
   public double f2035;
   public double f6555;
   public double f2052;
   public double f7075;
   public double f3076;
   public double f3942;
   public double f0382;
   public double f0899 = 0.16;
   public double f6314 = 0.45;

   public C1043(int var1, int var2, double var3, double var5, double[] var7) {
      this.wCDVvgXEtdzjhoZxcSMR = var1;
      this.f5239 = var2;
      int var8 = var1 * var2;
      this.f0442 = new double[var8];
      this.f7582 = new double[var8];
      this.f1701 = new double[var8];
      this.f7501 = new double[var8];
      this.f2301 = new double[var8];
      this.f6701 = new double[var8];
      this.f7036 = new double[var8];
      this.f5099 = new double[var8];

      for(int var9 = 0; var9 < var1; ++var9) {
         for(int var10 = 0; var10 < var2; ++var10) {
            int var11 = this.m2644(var9, var10);
            this.f7036[var11] = ((double)var9 / (double)(var1 - 1) - (double)0.5F) * var3 * ((double)1.0F + var5 * (double)var10 / (double)(var2 - 1));
            this.f5099[var11] = (double)var10 / (double)(var2 - 1) * var7[var9];
         }
      }

      int var12 = var8 * 8;
      this.f7182 = new int[var12];
      this.f7358 = new int[var12];
      this.f7151 = new double[var12];
      this.f1843 = new boolean[var12];

      for(int var13 = 0; var13 < var1; ++var13) {
         for(int var14 = 0; var14 < var2; ++var14) {
            if (var13 + 1 < var1) {
               this.m0057(this.m2644(var13, var14), this.m2644(var13 + 1, var14), false);
            }

            if (var14 + 1 < var2) {
               this.m0057(this.m2644(var13, var14), this.m2644(var13, var14 + 1), false);
            }

            if (var13 + 1 < var1 && var14 + 1 < var2) {
               this.m0057(this.m2644(var13, var14), this.m2644(var13 + 1, var14 + 1), false);
               this.m0057(this.m2644(var13 + 1, var14), this.m2644(var13, var14 + 1), false);
            }

            if (var13 + 2 < var1) {
               this.m0057(this.m2644(var13, var14), this.m2644(var13 + 2, var14), true);
            }

            if (var14 + 2 < var2) {
               this.m0057(this.m2644(var13, var14), this.m2644(var13, var14 + 2), true);
            }
         }
      }

   }

   public int m2644(int var1, int var2) {
      return var2 * this.wCDVvgXEtdzjhoZxcSMR + var1;
   }

   private void m0057(int var1, int var2, boolean var3) {
      this.f7182[this.f8446] = var1;
      this.f7358[this.f8446] = var2;
      double var4 = this.f7036[var1] - this.f7036[var2];
      double var6 = this.f5099[var1] - this.f5099[var2];
      this.f7151[this.f8446] = Math.sqrt(var4 * var4 + var6 * var6);
      this.f1843[this.f8446] = var3;
      ++this.f8446;
   }

   public void m1481(double var1, double var3, double var5) {
      for(int var7 = 0; var7 < this.f0442.length; ++var7) {
         this.f0442[var7] = this.f7501[var7] = var1 + this.f3942 * this.f7036[var7] + this.f7075 * (this.f0899 + 0.05);
         this.f7582[var7] = this.f2301[var7] = var3 - this.f5099[var7];
         this.f1701[var7] = this.f6701[var7] = var5 + this.f0382 * this.f7036[var7] + this.f3076 * (this.f0899 + 0.05);
      }

      this.f5500 = true;
   }

   public boolean m0946() {
      return this.f5500;
   }

   public void m1379(double var1, double var3, double var5, double var7, double var9) {
      if (!this.f5500) {
         this.m1481(var3, var5, var7);
      }

      double var11 = this.f0442[this.m2644(this.wCDVvgXEtdzjhoZxcSMR / 2, 0)] - var3;
      double var13 = this.f1701[this.m2644(this.wCDVvgXEtdzjhoZxcSMR / 2, 0)] - var7;
      double var15 = this.f7582[this.m2644(this.wCDVvgXEtdzjhoZxcSMR / 2, 0)] - var5;
      if (var11 * var11 + var15 * var15 + var13 * var13 > (double)25.0F) {
         this.m1481(var3, var5, var7);
      }

      this.f7648 = Math.min(this.f7648 + var1, 0.1);
      double var17 = 0.011111111111111112;

      while(this.f7648 >= var17) {
         this.f7648 -= var17;
         this.m1009(var17, var9);
         this.m0559(var3, var5, var7);

         for(int var19 = 0; var19 < this.f1568; ++var19) {
            this.m3171();
            if (this.f0326) {
               this.m1753();
            }

            this.m0559(var3, var5, var7);
         }

         if (this.f7656) {
            this.m2384();
         }
      }

   }

   private void m1009(double var1, double var3) {
      double var5 = (double)1.0F - this.f7630;
      double var7 = var1 * var1;

      for(int var9 = this.wCDVvgXEtdzjhoZxcSMR; var9 < this.f0442.length; ++var9) {
         double var10 = (this.f0442[var9] - this.f7501[var9]) * var5;
         double var12 = (this.f7582[var9] - this.f2301[var9]) * var5;
         double var14 = (this.f1701[var9] - this.f6701[var9]) * var5;
         this.f7501[var9] = this.f0442[var9];
         this.f2301[var9] = this.f7582[var9];
         this.f6701[var9] = this.f1701[var9];
         double var16 = this.f1928 == (double)0.0F ? (double)0.0F : this.f1928 * (Math.sin(var3 * 2.1 + this.f0442[var9] * 1.7 + this.f7582[var9] * 0.9) + 0.6 * Math.sin(var3 * 3.7 + this.f1701[var9] * 2.3 - this.f7582[var9] * 1.3));
         double var18 = this.f1928 == (double)0.0F ? (double)0.0F : this.f1928 * 0.6 * Math.sin(var3 * 2.9 + this.f1701[var9] * 1.1 + this.f0442[var9] * 0.7);
         double[] var10000 = this.f0442;
         var10000[var9] += var10 + (this.f3206 + var16) * var7;
         var10000 = this.f7582;
         var10000[var9] += var12 + (this.f7757 - this.f5008 + var18) * var7;
         var10000 = this.f1701;
         var10000[var9] += var14 + (this.f4161 + var16 * 0.7) * var7;
      }

   }

   private void m0559(double var1, double var3, double var5) {
      for(int var7 = 0; var7 < this.wCDVvgXEtdzjhoZxcSMR; ++var7) {
         int var8 = this.m2644(var7, 0);
         this.f0442[var8] = this.f7501[var8] = var1 + this.f3942 * this.f7036[var8];
         this.f7582[var8] = this.f2301[var8] = var3;
         this.f1701[var8] = this.f6701[var8] = var5 + this.f0382 * this.f7036[var8];
      }

   }

   private void m3171() {
      double var1 = Math.max(0.05, Math.min((double)1.0F, this.f5438));

      for(int var3 = 0; var3 < this.f8446; ++var3) {
         int var4 = this.f7182[var3];
         int var5 = this.f7358[var3];
         double var6 = this.f0442[var5] - this.f0442[var4];
         double var8 = this.f7582[var5] - this.f7582[var4];
         double var10 = this.f1701[var5] - this.f1701[var4];
         double var12 = Math.sqrt(var6 * var6 + var8 * var8 + var10 * var10);
         if (!(var12 < 1.0E-9)) {
            double var14 = this.f1843[var3] ? var1 * (double)0.5F : (double)1.0F;
            double var16 = (var12 - this.f7151[var3]) / var12 * (double)0.5F * var14;
            boolean var18 = var4 < this.wCDVvgXEtdzjhoZxcSMR;
            boolean var19 = var5 < this.wCDVvgXEtdzjhoZxcSMR;
            if (!var18 || !var19) {
               if (var18) {
                  var16 *= (double)2.0F;
                  double[] var10000 = this.f0442;
                  var10000[var5] -= var6 * var16;
                  var10000 = this.f7582;
                  var10000[var5] -= var8 * var16;
                  var10000 = this.f1701;
                  var10000[var5] -= var10 * var16;
               } else if (var19) {
                  var16 *= (double)2.0F;
                  double[] var24 = this.f0442;
                  var24[var4] += var6 * var16;
                  var24 = this.f7582;
                  var24[var4] += var8 * var16;
                  var24 = this.f1701;
                  var24[var4] += var10 * var16;
               } else {
                  double[] var27 = this.f0442;
                  var27[var4] += var6 * var16;
                  var27 = this.f7582;
                  var27[var4] += var8 * var16;
                  var27 = this.f1701;
                  var27[var4] += var10 * var16;
                  var27 = this.f0442;
                  var27[var5] -= var6 * var16;
                  var27 = this.f7582;
                  var27[var5] -= var8 * var16;
                  var27 = this.f1701;
                  var27[var5] -= var10 * var16;
               }
            }
         }
      }

   }

   private void m1753() {
      for(int var1 = this.wCDVvgXEtdzjhoZxcSMR; var1 < this.f0442.length; ++var1) {
         double var2 = this.f0442[var1] - this.f4549;
         double var4 = this.f1701[var1] - this.f6555;
         double var6 = this.f7582[var1] - this.f2035;
         if (!(var6 < -0.05)) {
            double var8 = var2 * this.f3942 + var4 * this.f0382;
            if (!(Math.abs(var8) > this.f6314)) {
               double var10 = var2 * this.f7075 + var4 * this.f3076;
               if (var10 < this.f0899) {
                  double var12 = this.f0899 - var10;
                  double[] var10000 = this.f0442;
                  var10000[var1] += this.f7075 * var12;
                  var10000 = this.f1701;
                  var10000[var1] += this.f3076 * var12;
               }
            }
         }
      }

   }

   private void m2384() {
      class_310 var1 = class_310.method_1551();
      if (var1.field_1687 != null) {
         class_2338.class_2339 var2 = new class_2338.class_2339();

         for(int var3 = this.wCDVvgXEtdzjhoZxcSMR; var3 < this.f0442.length; ++var3) {
            var2.method_10102(Math.floor(this.f0442[var3]), Math.floor(this.f7582[var3]), Math.floor(this.f1701[var3]));
            class_2680 var4 = var1.field_1687.method_8320(var2);
            if (!var4.method_26215()) {
               class_265 var5 = var4.method_26220(var1.field_1687, var2);
               if (!var5.method_1110()) {
                  double var6 = (double)var2.method_10264() + var5.method_1105(class_2351.field_11052) + 0.02;
                  if (this.f7582[var3] < var6 && var6 - this.f7582[var3] < 0.6) {
                     this.f7582[var3] = var6;
                     this.f7501[var3] = this.f0442[var3] + (this.f7501[var3] - this.f0442[var3]) * (double)0.5F;
                     this.f6701[var3] = this.f1701[var3] + (this.f6701[var3] - this.f1701[var3]) * (double)0.5F;
                     this.f2301[var3] = this.f7582[var3];
                  }
               }
            }
         }

      }
   }
}
