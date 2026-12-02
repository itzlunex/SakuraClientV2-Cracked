package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.worldutil.C0819;
import com.sakura.internal.C0300;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_3486;
import net.minecraft.class_3610;

public class C0334 extends C1012 {
   private final C1004 f1325;
   private final C0918 f1556;
   private final C0918 f3940;
   private final C0918 f6703;
   private final C0365 f7728;
   private final C0918 f5860;
   private final C0365 f7635;
   private final C0365 f2945;
   private final C0365 f8497;
   private final C0365 f5465;
   private final C0702 f4269;
   private final List f5790;
   private final List f7089;
   private final Map f4942;
   private final Map f1330;
   private final Random f4774;
   private double f2784;
   // $FF: synthetic field
   private static final String[] f4283;
   // $FF: synthetic field
   private static final String f4578;
   // $FF: synthetic field
   private static final String f5904;
   // $FF: synthetic field
   private static final String f1938;
   // $FF: synthetic field
   private static final String f8322;
   // $FF: synthetic field
   private static final String f1634;
   // $FF: synthetic field
   private static final String f4346;
   // $FF: synthetic field
   private static final String f5278;
   // $FF: synthetic field
   private static final String f3733;
   // $FF: synthetic field
   private static final String f7817;
   // $FF: synthetic field
   private static final String f3882;
   // $FF: synthetic field
   private static final String f0102;
   // $FF: synthetic field
   private static final String f0566;
   // $FF: synthetic field
   private static final String f5238;
   // $FF: synthetic field
   private static final String f6020;
   // $FF: synthetic field
   private static final String f8152;
   // $FF: synthetic field
   private static final String f5974;
   // $FF: synthetic field
   private static final String f3045;
   // $FF: synthetic field
   private static final String f5622;
   // $FF: synthetic field
   private static final int f4367 = -724966388;
   // $FF: synthetic field
   private static final int f5618 = 371306766;
   // $FF: synthetic field
   private static final int f7357 = 1910232446;
   // $FF: synthetic field
   private static final String[] f1785 = new String[]{"Water FX", "Water ripples, splashes and swimming wakes", "Ripple Style", "Rings", "Glow", "Both", "Ripple Rate", "x", "Ripple Size", "Ripple Life", "s", "Splash On Enter", "Splash Drops", "Swim Wake", "Drips", "Rain Ripples", "Other Players", "Color"};
   // $FF: synthetic field
   private static final String f5247;
   // $FF: synthetic field
   private static final String f7945;
   // $FF: synthetic field
   private static final String f5678;
   // $FF: synthetic field
   private static final String f4156;
   // $FF: synthetic field
   private static final String f1674;
   // $FF: synthetic field
   private static final String f8202;
   // $FF: synthetic field
   private static final String f8289;
   // $FF: synthetic field
   private static final String f6837;
   // $FF: synthetic field
   private static final String f4291;
   // $FF: synthetic field
   private static final String f4613;
   // $FF: synthetic field
   private static final String f7864;
   // $FF: synthetic field
   private static final String f5527;
   // $FF: synthetic field
   private static final String f7359;
   // $FF: synthetic field
   private static final String f4580;
   // $FF: synthetic field
   private static final String f1500;
   // $FF: synthetic field
   private static final String f2837;
   // $FF: synthetic field
   private static final String f8272;
   // $FF: synthetic field
   private static final String f4909;

   public C0334() {
      super(f4578, f5904, C0418.a, C0574.C);
      this.f1325 = (C1004)this.m1867(new C1004(f1938, f8322, new String[]{f8322, f1634, f4346}));
      this.f1556 = (C0918)this.m1867(new C0918(f5278, (double)1.0F, 0.2, (double)4.0F, 0.1, f3733));
      this.f3940 = (C0918)this.m1867(new C0918(f7817, 1.4, (double)0.5F, (double)4.0F, 0.1));
      this.f6703 = (C0918)this.m1867(new C0918(f3882, 1.2, 0.4, (double)3.0F, 0.1, f0102));
      this.f7728 = (C0365)this.m1867(new C0365(f0566, true));
      this.f5860 = (C0918)this.m1867(new C0918(f5238, (double)24.0F, (double)4.0F, (double)80.0F, (double)2.0F));
      this.f7635 = (C0365)this.m1867(new C0365(f6020, true));
      this.f2945 = (C0365)this.m1867(new C0365(f8152, true));
      this.f8497 = (C0365)this.m1867(new C0365(f5974, true));
      this.f5465 = (C0365)this.m1867(new C0365(f3045, true));
      this.f4269 = (C0702)this.m1867(new C0702(f5622, -6301441, false));
      this.f5790 = new ArrayList();
      this.f7089 = new ArrayList();
      this.f4942 = new HashMap();
      this.f1330 = new HashMap();
      this.f4774 = new Random();
      C0918 var10000 = this.f5860;
      C0365 var10001 = this.f7728;
      Objects.requireNonNull(var10001);
      var10000.m1426(var10001::m0946);
   }

   protected void m0250() {
      this.f5790.clear();
      this.f7089.clear();
      this.f4942.clear();
      this.f1330.clear();
   }

   private double m1797(double var1, double var3, double var5) {
      if (f2862.field_1687 == null) {
         return Double.NaN;
      } else {
         class_2338.class_2339 var7 = new class_2338.class_2339();
         int var8 = (int)Math.ceil(var3) + 1;

         for(int var9 = var8; var9 >= (int)Math.floor(var3) - 2; --var9) {
            var7.method_10103((int)Math.floor(var1), var9, (int)Math.floor(var5));
            class_3610 var10 = f2862.field_1687.method_8316(var7);
            if (var10.method_15767(class_3486.field_15517)) {
               return (double)((float)var9 + var10.method_15763(f2862.field_1687, var7));
            }
         }

         return Double.NaN;
      }
   }

   public void m1252() {
      if (f2862.field_1687 != null && f2862.field_1724 != null) {
         for(class_1657 var2 : f2862.field_1687.method_18456()) {
            if (var2 == f2862.field_1724 || this.f5465.m0946() && !(var2.method_5858(f2862.field_1724) > (double)2304.0F)) {
               boolean var3 = (Boolean)this.f1330.getOrDefault(var2.method_5628(), false);
               boolean var4 = var2.method_5799();
               this.f1330.put(var2.method_5628(), var4);
               double var5 = this.m1797(var2.method_23317(), var2.method_23318() + 0.2, var2.method_23321());
               if (Double.isNaN(var5)) {
                  var5 = var2.method_23318();
               }

               if (var4 != var3 && this.f7728.m0946() && Math.abs(var2.method_18798().field_1351) > 0.05) {
                  this.m3211(var2.method_23317(), var5, var2.method_23321(), (float)Math.min((double)2.0F, Math.abs(var2.method_18798().field_1351) * (double)4.0F + (double)0.5F));
                  this.m2291(var2.method_23317(), var5, var2.method_23321(), 1.5F);
               }

               if (var4) {
                  double[] var7 = (double[])this.f4942.computeIfAbsent(var2.method_5628(), (var1) -> new double[]{var2.method_23317(), var2.method_23321(), (double)0.0F});
                  double var8 = Math.hypot(var2.method_23317() - var7[0], var2.method_23321() - var7[1]);
                  var7[2] += var8;
                  var7[0] = var2.method_23317();
                  var7[1] = var2.method_23321();
                  double var10 = (double)0.5F / (double)this.f1556.m2298();
                  if (var7[2] >= var10) {
                     var7[2] = (double)0.0F;
                     this.m2291(var2.method_23317(), var5, var2.method_23321(), 0.7F + (float)Math.min((double)1.5F, var8 * (double)4.0F));
                     if (this.f7635.m0946() && var8 > 0.02) {
                        double var12 = Math.atan2(var2.method_23321() - var7[1] + 1.0E-9, var2.method_23317() - var7[0] + 1.0E-9);
                        this.m2291(var2.method_23317() - Math.cos(var12) * 0.4, var5, var2.method_23321() - Math.sin(var12) * 0.4, 0.5F);
                     }
                  }

                  if (this.f2945.m0946() && this.f4774.nextFloat() < 0.15F) {
                     this.m0559(var2.method_23317() + (this.f4774.nextDouble() - (double)0.5F), var5 + 0.6, var2.method_23321() + (this.f4774.nextDouble() - (double)0.5F));
                  }
               }
            }
         }

         if (this.f8497.m0946() && f2862.field_1687.method_8430(1.0F) > 0.1F) {
            this.f2784 += 0.05;
            int var14 = (int)(f2862.field_1687.method_8430(1.0F) * 3.0F);

            for(int var15 = 0; var15 < var14; ++var15) {
               double var16 = f2862.field_1724.method_23317() + (this.f4774.nextDouble() - (double)0.5F) * (double)12.0F;
               double var17 = f2862.field_1724.method_23321() + (this.f4774.nextDouble() - (double)0.5F) * (double)12.0F;
               double var18 = this.m1797(var16, f2862.field_1724.method_23318() + (double)3.0F, var17);
               if (!Double.isNaN(var18)) {
                  this.m2291(var16, var18, var17, 0.4F);
               }
            }
         }

         if (this.f4942.size() > 64) {
            this.f4942.clear();
         }

      }
   }

   private void m2291(double var1, double var3, double var5, float var7) {
      com_sakura_ROOT.modules.C0934 var8 = new com_sakura_ROOT.modules.C0934();
      var8.csxiiYZpB57ixefgxT = var1;
      var8.AcH9zPdVzM3iD = var3 + 0.02;
      var8.pvHddAbCBbHZteGXMdLMECq5 = var5;
      var8.ccAK7eGvupK7LBUiv = C0705.m1166();
      var8.UR2j7gTgDkMbEXQ = this.f3940.m2298() * var7;
      var8.bbAHHi7eEuxgB8XXu = var7;
      this.f5790.add(var8);

      while(this.f5790.size() > Math.min(200, C0834.m2285())) {
         this.f5790.remove(0);
      }

   }

   private void m3211(double var1, double var3, double var5, float var7) {
      int var8 = (int)((float)this.f5860.m1886() * Math.min(2.0F, var7));

      for(int var9 = 0; var9 < var8; ++var9) {
         C0241 var10 = new C0241();
         var10.f5660 = C0760.b;
         var10.f2710 = var1 + (this.f4774.nextDouble() - (double)0.5F) * 0.4;
         var10.f1535 = var3;
         var10.f4039 = var5 + (this.f4774.nextDouble() - (double)0.5F) * 0.4;
         double var11 = this.f4774.nextDouble() * Math.PI * (double)2.0F;
         double var13 = ((double)1.0F + this.f4774.nextDouble() * (double)2.5F) * (double)var7;
         var10.f5211 = Math.cos(var11) * var13;
         var10.f4740 = Math.sin(var11) * var13;
         var10.f0528 = (double)2.5F + this.f4774.nextDouble() * (double)3.0F * (double)var7;
         var10.f3370 = 0.5F + this.f4774.nextFloat() * 0.5F;
         var10.f8113 = 0.06F + this.f4774.nextFloat() * 0.08F;
         var10.f4949 = (float)var3;
         this.f7089.add(var10);
      }

      while(this.f7089.size() > Math.min(400, C0834.m2285())) {
         this.f7089.remove(0);
      }

   }

   private void m0559(double var1, double var3, double var5) {
      C0241 var7 = new C0241();
      var7.f5660 = C0760.b;
      var7.f2710 = var1;
      var7.f1535 = var3;
      var7.f4039 = var5;
      var7.f0528 = (double)1.0F + this.f4774.nextDouble();
      var7.f3370 = 0.7F;
      var7.f8113 = 0.05F + this.f4774.nextFloat() * 0.05F;
      var7.f4949 = 0.0F;
      this.f7089.add(var7);
   }

   public void m0925(WorldRenderContext var1, float var2) {
      double var3 = C0705.m1166();
      float var5 = this.f6703.m2298();
      int var6 = C0819.m0946() ? C0819.m0511(0.0F) : this.f4269.m0222();
      boolean var7 = this.f1325.m0707(f1634) || this.f1325.m0707(f4346);
      boolean var8 = this.f1325.m0707(f8322) || this.f1325.m0707(f4346);
      Iterator var9 = this.f5790.iterator();

      while(var9.hasNext()) {
         com_sakura_ROOT.modules.C0934 var10 = (com_sakura_ROOT.modules.C0934)var9.next();
         float var11 = (float)((var3 - var10.ccAK7eGvupK7LBUiv) / (double)var5);
         if (var11 >= 1.0F) {
            var9.remove();
         } else {
            float var12 = 0.1F + var11 * var10.UR2j7gTgDkMbEXQ;
            float var13 = (1.0F - var11) * (1.0F - var11);
            if (var8) {
               C0327.m0090(var10.csxiiYZpB57ixefgxT, var10.AcH9zPdVzM3iD, var10.pvHddAbCBbHZteGXMdLMECq5, var12, 0.06F + 0.02F * var10.bbAHHi7eEuxgB8XXu, C0067.m0399(C0067.m0957(var6, -1, 0.4F), var13 * 0.8F), C0760.b, 0.0F);
               if (var11 < 0.6F) {
                  C0327.m0090(var10.csxiiYZpB57ixefgxT, var10.AcH9zPdVzM3iD, var10.pvHddAbCBbHZteGXMdLMECq5, var12 * 0.6F, 0.04F, C0067.m0399(var6, var13 * 0.5F), C0760.b, 0.0F);
               }
            }

            if (var7) {
               C0327.m2879(C0760.j, var10.csxiiYZpB57ixefgxT, var10.AcH9zPdVzM3iD, var10.pvHddAbCBbHZteGXMdLMECq5, var12 * 2.2F, 0.0F, C0067.m0399(var6, var13 * 0.4F), true);
            }
         }
      }

      float var15 = C0705.m0619();
      Iterator var16 = this.f7089.iterator();

      while(var16.hasNext()) {
         C0241 var17 = (C0241)var16.next();
         if (!var17.m0657(var15, 9.0F, false)) {
            var16.remove();
         } else {
            double var18 = var17.f0528 < (double)0.0F ? this.m1797(var17.f2710, var17.f1535 + (double)1.0F, var17.f4039) : Double.NaN;
            if (!Double.isNaN(var18) && var17.f1535 <= var18 + 0.05) {
               this.m2291(var17.f2710, var18, var17.f4039, 0.3F);
               var16.remove();
            } else {
               C0327.m1911(C0760.b, var17.f2710, var17.f1535, var17.f4039, var17.f8113, 0.0F, C0067.m0399(C0067.m0957(var6, -1, 0.5F), var17.m2568()), true);
            }
         }
      }

   }

   static {
      f5247 = f1785[0];
      f7945 = f1785[1];
      f5678 = f1785[2];
      f4156 = f1785[3];
      f1674 = f1785[4];
      f8202 = f1785[5];
      f8289 = f1785[6];
      f6837 = f1785[7];
      f4291 = f1785[8];
      f4613 = f1785[9];
      f7864 = f1785[10];
      f5527 = f1785[11];
      f7359 = f1785[12];
      f4580 = f1785[13];
      f1500 = f1785[14];
      f2837 = f1785[15];
      f8272 = f1785[16];
      f4909 = f1785[17];
      f4283 = new String[]{f5247, f7945, f5678, f4156, f1674, f8202, f8289, f6837, f4291, f4613, f7864, f5527, f7359, f4580, f1500, f2837, f8272, f4909};
      f4578 = f4283[0];
      f5904 = f4283[1];
      f1938 = f4283[2];
      f8322 = f4283[3];
      f1634 = f4283[4];
      f4346 = f4283[5];
      f5278 = f4283[6];
      f3733 = f4283[7];
      f7817 = f4283[8];
      f3882 = f4283[9];
      f0102 = f4283[10];
      f0566 = f4283[11];
      f5238 = f4283[12];
      f6020 = f4283[13];
      f8152 = f4283[14];
      f5974 = f4283[15];
      f3045 = f4283[16];
      f5622 = f4283[17];
   }

   // $FF: synthetic method
   private static int m3205(int var0) {
      return var0 ^ -956829588;
   }

   // $FF: synthetic method
   private static int m0476(int var0) {
      return var0 ^ 1788559744;
   }

   // $FF: synthetic method
   private static int m2764(int var0) {
      return var0 ^ 878310757;
   }
}
