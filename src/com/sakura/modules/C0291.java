package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0138;
import com.sakura.internal.C0267;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.events.Events;
import com.sakura.render.C0574;
import com.sakura.shaders.C1039;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import java.util.Locale;
import net.minecraft.class_332;

public class C0291 extends C0379 {
   private final C1004 f6863;
   private final C0918 f3488;
   private final C0365 f6225;
   private final C0365 f5702;
   private final C0365 f5758;
   private final C0918 f1937;
   private final C0138 f4049;
   private double f3208;
   private double f4681;
   private double f4334;
   private float f1878;
   private float f5835;
   private float f0504;
   private double f7717;
   // $FF: synthetic field
   private static final String[] f6888;
   // $FF: synthetic field
   private static final String f2501;
   // $FF: synthetic field
   private static final String f1359;
   // $FF: synthetic field
   private static final String f4196;
   // $FF: synthetic field
   private static final String f1693;
   // $FF: synthetic field
   private static final String f3743;
   // $FF: synthetic field
   private static final String f5118;
   // $FF: synthetic field
   private static final String f4757;
   // $FF: synthetic field
   private static final String f1855;
   // $FF: synthetic field
   private static final String f4700;
   // $FF: synthetic field
   private static final String f7991;
   // $FF: synthetic field
   private static final String f5116;
   // $FF: synthetic field
   private static final String f0232;
   // $FF: synthetic field
   private static final String f4840;
   // $FF: synthetic field
   private static final String f6331;
   // $FF: synthetic field
   private static final String f4717;
   // $FF: synthetic field
   private static final String MbAFNprkBMXUZVi;
   // $FF: synthetic field
   private static final String f1437;
   // $FF: synthetic field
   private static final String f0763;
   // $FF: synthetic field
   private static final int f3645 = -2024823686;
   // $FF: synthetic field
   private static final int f2383 = 1911654160;
   // $FF: synthetic field
   private static final int f7872 = -819228345;
   // $FF: synthetic field
   private static final String[] f4057 = new String[]{"Speedometer", "A speedometer with dial and bar styles", "Style", "Dial", "Bar", "Minimal", "Max Scale", " b/s", "Show Vertical", "Peak Marker", "Color By Speed", "Smoothing", "%.1f b/s", "%.1f", "b/s", "SPEED", "\u0001 b/s", "%+.1f"};
   // $FF: synthetic field
   private static final String f3811;
   // $FF: synthetic field
   private static final String f7638;
   // $FF: synthetic field
   private static final String f4536;
   // $FF: synthetic field
   private static final String f2816;
   // $FF: synthetic field
   private static final String f8177;
   // $FF: synthetic field
   private static final String f6595;
   // $FF: synthetic field
   private static final String f5897;
   // $FF: synthetic field
   private static final String f1550;
   // $FF: synthetic field
   private static final String f8470;
   // $FF: synthetic field
   private static final String f1181;
   // $FF: synthetic field
   private static final String f3225;
   // $FF: synthetic field
   private static final String f6635;
   // $FF: synthetic field
   private static final String f3346;
   // $FF: synthetic field
   private static final String f5028;
   // $FF: synthetic field
   private static final String f4046;
   // $FF: synthetic field
   private static final String f4330;
   // $FF: synthetic field
   private static final String f3114;
   // $FF: synthetic field
   private static final String f7448;

   public C0291() {
      super(f2501, f1359, C0574.r, 0.85F, 0.62F);
      this.f6863 = (C1004)this.m1867(new C1004(f4196, f1693, new String[]{f1693, f3743, f5118}));
      this.f3488 = (C0918)this.m1867(new C0918(f4757, (double)20.0F, (double)5.0F, (double)60.0F, (double)1.0F, f1855));
      this.f6225 = (C0365)this.m1867(new C0365(f4700, false));
      this.f5702 = (C0365)this.m1867(new C0365(f7991, true));
      this.f5758 = (C0365)this.m1867(new C0365(f5116, true));
      this.f1937 = (C0918)this.m1867(new C0918(f0232, (double)0.5F, (double)0.0F, 0.95, 0.05));
      this.f4049 = new C0138(0.0F, 12.0F);
      this.f3208 = Double.NaN;
   }

   public String m1624() {
      return String.format(Locale.ROOT, f4840, this.f1878);
   }

   public void m1252() {
      if (f2862.field_1724 != null) {
         double var1 = f2862.field_1724.method_23317();
         double var3 = f2862.field_1724.method_23318();
         double var5 = f2862.field_1724.method_23321();
         if (!Double.isNaN(this.f3208)) {
            float var7 = (float)(Math.hypot(var1 - this.f3208, var5 - this.f4334) * (double)20.0F);
            float var8 = (float)((var3 - this.f4681) * (double)20.0F);
            float var9 = this.f1937.m2298();
            this.f1878 = this.f1878 * var9 + var7 * (1.0F - var9);
            this.f5835 = this.f5835 * var9 + var8 * (1.0F - var9);
            if (this.f1878 > this.f0504) {
               this.f0504 = this.f1878;
               this.f7717 = (double)System.currentTimeMillis();
            }
         }

         this.f3208 = var1;
         this.f4681 = var3;
         this.f4334 = var5;
         if ((double)System.currentTimeMillis() - this.f7717 > (double)4000.0F) {
            this.f0504 = this.f1878;
         }

      }
   }

   private int m2586(float var1) {
      if (!this.f5758.m0946()) {
         return Events.m1148().m0222();
      } else {
         return var1 < 0.5F ? C0067.m0957(-8519768, -8090, var1 * 2.0F) : C0067.m0957(-8090, -42406, (var1 - 0.5F) * 2.0F);
      }
   }

   protected void m1208(class_332 var1, float var2, boolean var3) {
      float var4 = this.f4049.m0264(var3 ? this.f3488.m2298() * 0.4F : this.f1878);
      float var5 = this.f3488.m2298();
      float var6 = Math.min(1.0F, var4 / var5);
      int var7 = this.m2586(var6);
      String var8 = String.format(Locale.ROOT, f6331, var4);
      String var9 = (String)this.f6863.m1445();
      byte var10 = -1;
      switch (var9.hashCode()) {
         case -1565776511:
            if (var9.equals(f5118)) {
               var10 = 0;
            }
            break;
         case 66547:
            if (var9.equals(f3743)) {
               var10 = 1;
            }
      }

      switch (var10) {
         case 0:
            float var28 = C1039.m2190(var8, 11.0F, true) + C1039.m2190(f1855, 6.0F, false) + 16.0F;
            m1758(var1, 0.0F, 0.0F, var28, 18.0F);
            C1039.m1461(var1, 9.0F, 9.0F, 3.0F, var7);
            float var30 = C1039.m0299(var1, var8, 15.0F, 9.0F, 11.0F, -1, true);
            C1039.m0299(var1, f4717, 15.0F + var30 + 2.0F, 9.0F, 6.0F, -5855570, false);
            this.f4265 = var28;
            this.f2740 = 18.0F;
            break;
         case 1:
            float var11 = 96.0F;
            float var12 = 30.0F;
            m1758(var1, 0.0F, 0.0F, var11, var12);
            C1039.m3243(var1, C0574.r, 6.0F, 6.0F, 8.0F, var7);
            C1039.m3188(var1, MbAFNprkBMXUZVi, 18.0F, 6.5F, 5.6F, -5855570, true);
            C1039.ksbgSHwzHREtLRaYAKGYF(var1, var8.makeConcatWithConstants<invokedynamic>(var8), var11 - 7.0F, 9.5F, 7.0F, -1, true);
            float var13 = 7.0F;
            float var14 = 19.0F;
            float var15 = var11 - 14.0F;
            float var16 = 5.0F;
            C1039.m2876(var1, var13, var14, var15, var16, var16 / 2.0F, -14540249);
            C1039.m1211(var1, var13, var14, Math.max(var16, var15 * var6), var16, var16 / 2.0F, var7, C0067.m0957(var7, -1, 0.4F));
            if (this.f5702.m0946() && this.f0504 > 0.1F) {
               float var17 = Math.min(1.0F, this.f0504 / var5);
               C1039.m2876(var1, var13 + var15 * var17 - 0.7F, var14 - 1.0F, 1.4F, var16 + 2.0F, 0.0F, -1);
            }

            this.f4265 = var11;
            this.f2740 = var12;
            break;
         default:
            float var29 = 62.0F;
            float var31 = 52.0F;
            m1758(var1, 0.0F, 0.0F, var29, var31);
            float var32 = var29 / 2.0F;
            float var33 = 34.0F;
            float var34 = 22.0F;
            double var35 = Math.toRadians((double)210.0F);
            double var18 = Math.toRadians((double)-30.0F);
            byte var20 = 40;

            for(int var21 = 0; var21 <= var20; ++var21) {
               float var22 = (float)var21 / (float)var20;
               double var23 = var35 + (var18 - var35) * (double)var22;
               float var25 = var21 % 5 == 0 ? var34 : var34 - 1.5F;
               boolean var26 = var22 <= var6;
               int var27 = var26 ? this.m2586(var22) : -14013904;
               C1039.m1461(var1, var32 + (float)Math.cos(var23) * var25, var33 - (float)Math.sin(var23) * var25, var26 ? 1.3F : 0.9F, var27);
            }

            double var36 = var35 + (var18 - var35) * (double)var6;
            float var37 = var32 + (float)Math.cos(var36) * (var34 - 4.0F);
            float var24 = var33 - (float)Math.sin(var36) * (var34 - 4.0F);
            C1039.m2876(var1, var32 - 1.4F, var33 - 1.4F, 2.8F, 2.8F, 1.4F, var7);
            this.m2729(var1, var32, var33, var37, var24, var7);
            if (this.f5702.m0946() && this.f0504 > 0.1F) {
               double var38 = var35 + (var18 - var35) * (double)Math.min(1.0F, this.f0504 / var5);
               C1039.m1461(var1, var32 + (float)Math.cos(var38) * var34, var33 - (float)Math.sin(var38) * var34, 1.4F, -1);
            }

            C1039.m0363(var1, var8, var32, var33 - 6.0F, 8.5F, -1, true);
            C1039.m0363(var1, f4717, var32, var33 + 3.0F, 5.0F, -9803150, false);
            if (this.f6225.m0946()) {
               String var39 = String.format(Locale.ROOT, f0763, this.f5835);
               C1039.m0363(var1, var39, var32, 11.0F, 5.4F, this.f5835 >= 0.0F ? -8519768 : -30070, false);
            }

            this.f4265 = var29;
            this.f2740 = var31;
      }

   }

   private void m2729(class_332 var1, float var2, float var3, float var4, float var5, int var6) {
      byte var7 = 10;

      for(int var8 = 0; var8 <= var7; ++var8) {
         float var9 = (float)var8 / (float)var7;
         C1039.m1461(var1, var2 + (var4 - var2) * var9, var3 + (var5 - var3) * var9, 1.5F - var9 * 0.6F, var6);
      }

   }

   static {
      f3811 = f4057[0];
      f7638 = f4057[1];
      f4536 = f4057[2];
      f2816 = f4057[3];
      f8177 = f4057[4];
      f6595 = f4057[5];
      f5897 = f4057[6];
      f1550 = f4057[7];
      f8470 = f4057[8];
      f1181 = f4057[9];
      f3225 = f4057[10];
      f6635 = f4057[11];
      f3346 = f4057[12];
      f5028 = f4057[13];
      f4046 = f4057[14];
      f4330 = f4057[15];
      f3114 = f4057[16];
      f7448 = f4057[17];
      f6888 = new String[]{f3811, f7638, f4536, f2816, f8177, f6595, f5897, f1550, f8470, f1181, f3225, f6635, f3346, f5028, f4046, f4330, f3114, f7448};
      f2501 = f6888[0];
      f1359 = f6888[1];
      f4196 = f6888[2];
      f1693 = f6888[3];
      f3743 = f6888[4];
      f5118 = f6888[5];
      f4757 = f6888[6];
      f1855 = f6888[7];
      f4700 = f6888[8];
      f7991 = f6888[9];
      f5116 = f6888[10];
      f0232 = f6888[11];
      f4840 = f6888[12];
      f6331 = f6888[13];
      f4717 = f6888[14];
      MbAFNprkBMXUZVi = f6888[15];
      f1437 = f6888[16];
      f0763 = f6888[17];
   }

   // $FF: synthetic method
   private static CallSite m0728(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f6888[var3] + var4;
   }

   // $FF: synthetic method
   private static int m3080(int var0) {
      return var0 ^ 1733917415;
   }

   // $FF: synthetic method
   private static int m1306(int var0) {
      return var0 ^ 837559106;
   }

   // $FF: synthetic method
   private static int m1901(int var0) {
      return var0 ^ 146396379;
   }
}
