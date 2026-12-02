package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0393;
import com.sakura.worldutil.C0705;
import com.sakura.internal.C0724;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.util.C1046;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_243;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;

public class C0208 extends C0629 {
   private final C1004 f7505;
   private final C0918 f5339;
   private final C1046 f6544;
   private final C0365 f7756;
   private final C0918 f3164;
   private final C0918 f6710;
   private final C0918 f3521;
   private final C1004 f2831;
   private final C0702 f3091;
   private final C1046 f6745;
   private final C0365 f6158;
   private final C0918 f7552;
   private final C0918 f6925;
   private final C0702 f8031;
   private final C1046 f3545;
   private final C0365 f5370;
   private final C0918 f1831;
   private final C0365 f0732;
   private final C0918 f7682;
   private final C1046 f6712;
   private final C0365 f6455;
   private final C0918 f8114;
   private final C1046 f0859;
   private final C0365 f3473;
   private final C0918 f4654;
   private final C0918 f7618;
   private final Deque f3011;
   private final Deque f5987;
   private final List f4071;
   private final List GRtrfgZYCBTBQGXSEoV;
   private final List f5430;
   private final List f1416;
   private final Random f0432;
   private double f1676;
   private boolean f2053;
   private boolean f2424;
   private float f3113;
   private class_243 f1329;
   // $FF: synthetic field
   private static final String[] f5645;
   // $FF: synthetic field
   private static final String f5839;
   // $FF: synthetic field
   private static final String f4869;
   // $FF: synthetic field
   private static final String f2123;
   // $FF: synthetic field
   private static final String f6639;
   // $FF: synthetic field
   private static final String f3560;
   // $FF: synthetic field
   private static final String f4302;
   // $FF: synthetic field
   private static final String f3176;
   // $FF: synthetic field
   private static final String f7517;
   // $FF: synthetic field
   private static final String f0459;
   // $FF: synthetic field
   private static final String f4529;
   // $FF: synthetic field
   private static final String f0250;
   // $FF: synthetic field
   private static final String f6865;
   // $FF: synthetic field
   private static final String f5828;
   // $FF: synthetic field
   private static final String f5248;
   // $FF: synthetic field
   private static final String f4581;
   // $FF: synthetic field
   private static final String f3347;
   // $FF: synthetic field
   private static final String f0188;
   // $FF: synthetic field
   private static final String f5543;
   // $FF: synthetic field
   private static final String f4103;
   // $FF: synthetic field
   private static final String f0327;
   // $FF: synthetic field
   private static final String f1317;
   // $FF: synthetic field
   private static final String f0151;
   // $FF: synthetic field
   private static final String f1245;
   // $FF: synthetic field
   private static final String f2606;
   // $FF: synthetic field
   private static final String f1625;
   // $FF: synthetic field
   private static final String f6607;
   // $FF: synthetic field
   private static final String f5233;
   // $FF: synthetic field
   private static final String f6757;
   // $FF: synthetic field
   private static final String f1035;
   // $FF: synthetic field
   private static final String f2025;
   // $FF: synthetic field
   private static final String f7631;
   // $FF: synthetic field
   private static final String f6652;
   // $FF: synthetic field
   private static final String f5148;
   // $FF: synthetic field
   private static final String f4286;
   // $FF: synthetic field
   private static final int f3468 = 1372262802;
   // $FF: synthetic field
   private static final int f3466 = 1420454106;
   // $FF: synthetic field
   private static final int f7447 = 1832200754;
   // $FF: synthetic field
   private static final String[] f8077 = new String[]{"Flight FX", "Flight trails, speed rings, sonic booms and landing effects", "Active When", "Fast", "Elytra", "Falling", "Min Speed", " b/s", "Contrails", "Enabled", "Length", "s", "Width", "Spread", " b", "Style", "Vapor", "Neon", "Rainbow", "Color", "Speed Rings", "Every", "Size", "Sonic Boom", "At Speed", "Sound", "Camera Shake", "Wind", "Wind Streaks", "Amount", "x", "Landing", "Impact", "Min Fall"};
   // $FF: synthetic field
   private static final String f5822;
   // $FF: synthetic field
   private static final String f4509;
   // $FF: synthetic field
   private static final String f0970;
   // $FF: synthetic field
   private static final String f3086;
   // $FF: synthetic field
   private static final String f4229;
   // $FF: synthetic field
   private static final String f2306;
   // $FF: synthetic field
   private static final String f6381;
   // $FF: synthetic field
   private static final String f2494;
   // $FF: synthetic field
   private static final String f5928;
   // $FF: synthetic field
   private static final String f8173;
   // $FF: synthetic field
   private static final String f2797;
   // $FF: synthetic field
   private static final String f5205;
   // $FF: synthetic field
   private static final String f5296;
   // $FF: synthetic field
   private static final String f4227;
   // $FF: synthetic field
   private static final String f6898;
   // $FF: synthetic field
   private static final String f7496;
   // $FF: synthetic field
   private static final String f2596;
   // $FF: synthetic field
   private static final String f8445;
   // $FF: synthetic field
   private static final String f3522;
   // $FF: synthetic field
   private static final String f2923;
   // $FF: synthetic field
   private static final String f2153;
   // $FF: synthetic field
   private static final String f2195;
   // $FF: synthetic field
   private static final String f7028;
   // $FF: synthetic field
   private static final String f0264;
   // $FF: synthetic field
   private static final String f3918;
   // $FF: synthetic field
   private static final String f6946;
   // $FF: synthetic field
   private static final String f1365;
   // $FF: synthetic field
   private static final String f1728;
   // $FF: synthetic field
   private static final String f5819;
   // $FF: synthetic field
   private static final String f7918;
   // $FF: synthetic field
   private static final String f0242;
   // $FF: synthetic field
   private static final String f4959;
   // $FF: synthetic field
   private static final String f3567;
   // $FF: synthetic field
   private static final String f5938;

   public C0208() {
      super(f5839, f4869, C0418.a, C0574.z);
      this.f7505 = (C1004)this.m1867(new C1004(f2123, f6639, new String[]{f3560, f4302, f6639}));
      this.f5339 = (C0918)this.m1867(new C0918(f3176, (double)12.0F, (double)4.0F, (double)60.0F, (double)1.0F, f7517));
      this.f6544 = (C1046)this.m1867(new C1046(f0459));
      this.f7756 = (C0365)this.f6544.m1867(new C0365(f4529, true));
      this.f3164 = (C0918)this.f6544.m1867(new C0918(f0250, 1.2, 0.2, (double)4.0F, 0.1, f6865));
      this.f6710 = (C0918)this.f6544.m1867(new C0918(f5828, (double)0.25F, 0.05, (double)1.0F, 0.01));
      this.f3521 = (C0918)this.f6544.m1867(new C0918(f5248, 0.7, 0.2, (double)2.0F, 0.05, f4581));
      this.f2831 = (C1004)this.f6544.m1867(new C1004(f3347, f0188, new String[]{f0188, f5543, f4103}));
      this.f3091 = (C0702)this.f6544.m1867(new C0702(f0327, -1510657, false));
      this.f6745 = (C1046)this.m1867(new C1046(f1317));
      this.f6158 = (C0365)this.f6745.m1867(new C0365(f4529, true));
      this.f7552 = (C0918)this.f6745.m1867(new C0918(f0151, (double)6.0F, (double)2.0F, (double)30.0F, (double)1.0F, f4581));
      this.f6925 = (C0918)this.f6745.m1867(new C0918(f1245, 1.4, (double)0.5F, (double)4.0F, 0.1));
      this.f8031 = (C0702)this.f6745.m1867(new C0702(f0327, -4608513, true));
      this.f3545 = (C1046)this.m1867(new C1046(f2606));
      this.f5370 = (C0365)this.f3545.m1867(new C0365(f4529, true));
      this.f1831 = (C0918)this.f3545.m1867(new C0918(f1625, (double)30.0F, (double)10.0F, (double)80.0F, (double)1.0F, f7517));
      this.f0732 = (C0365)this.f3545.m1867(new C0365(f6607, true));
      this.f7682 = (C0918)this.f3545.m1867(new C0918(f5233, 0.4, (double)0.0F, (double)1.0F, 0.05));
      this.f6712 = (C1046)this.m1867(new C1046(f6757));
      this.f6455 = (C0365)this.f6712.m1867(new C0365(f1035, true));
      this.f8114 = (C0918)this.f6712.m1867(new C0918(f2025, (double)1.0F, 0.1, (double)4.0F, 0.1, f7631));
      this.f0859 = (C1046)this.m1867(new C1046(f6652));
      this.f3473 = (C0365)this.f0859.m1867(new C0365(f5148, true));
      this.f4654 = (C0918)this.f0859.m1867(new C0918(f4286, (double)6.0F, (double)2.0F, (double)40.0F, (double)1.0F, f4581));
      this.f7618 = (C0918)this.f0859.m1867(new C0918(f5233, 0.35, (double)0.0F, (double)1.0F, 0.05));
      this.f3011 = new ArrayDeque();
      this.f5987 = new ArrayDeque();
      this.f4071 = new ArrayList();
      this.GRtrfgZYCBTBQGXSEoV = new ArrayList();
      this.f5430 = new ArrayList();
      this.f1416 = new ArrayList();
      this.f0432 = new Random();
      this.f2424 = true;
      this.f3091.m1426(() -> !this.f2831.m0707(f4103));
   }

   protected void m0250() {
      this.f3011.clear();
      this.f5987.clear();
      this.f4071.clear();
      this.GRtrfgZYCBTBQGXSEoV.clear();
      this.f5430.clear();
      this.f1416.clear();
      this.f1329 = null;
   }

   public void m1252() {
      if (f2862.field_1724 != null) {
         boolean var1 = f2862.field_1724.method_24828();
         if (!var1) {
            this.f3113 = (float)f2862.field_1724.field_6017;
         }

         if (!this.f2424 && var1 && this.f3473.m0946() && this.f3113 >= this.f4654.m2298()) {
            this.f1416.add(new double[]{f2862.field_1724.method_23317(), f2862.field_1724.method_23318(), f2862.field_1724.method_23321(), C0705.m1166(), (double)Math.min(3.0F, this.f3113 / 10.0F)});
            C0393.m2397(this.f7618.m2298() * Math.min(1.5F, this.f3113 / 15.0F));
            if (f2862.field_1687 != null) {
               f2862.field_1687.method_8486(f2862.field_1724.method_23317(), f2862.field_1724.method_23318(), f2862.field_1724.method_23321(), class_3417.field_14928, class_3419.field_15248, 0.8F, 0.6F, false);
            }
         }

         if (var1) {
            this.f3113 = 0.0F;
         }

         this.f2424 = var1;
      }
   }

   public void m0925(WorldRenderContext var1, float var2) {
      if (f2862.field_1724 != null) {
         double var3 = C0705.m1166();
         float var5 = Math.min(0.05F, C0705.m0619());
         class_243 var6 = f2862.field_1724.method_30950(var2);
         class_243 var7 = this.f1329 == null ? class_243.field_1353 : var6.method_1020(this.f1329).method_1021((double)1.0F / Math.max(0.001, (double)var5));
         this.f1329 = var6;
         double var8 = var7.method_1033();
         String var11 = (String)this.f7505.m1445();
         byte var12 = -1;
         switch (var11.hashCode()) {
            case 580837991:
               if (var11.equals(f4302)) {
                  var12 = 1;
               }
               break;
            case 2078871505:
               if (var11.equals(f3560)) {
                  var12 = 0;
               }
         }

         boolean var10000;
         label111: {
            label110: {
               switch (var12) {
                  case 0:
                     if (!f2862.field_1724.method_6128()) {
                        break label110;
                     }
                     break;
                  case 1:
                     if (f2862.field_1724.method_24828() || !(var7.field_1351 < (double)(-this.f5339.m2298()) * 0.6)) {
                        break label110;
                     }
                     break;
                  default:
                     if (!(var8 >= (double)this.f5339.m2298()) && !f2862.field_1724.method_6128()) {
                        break label110;
                     }
               }

               if (var8 > (double)2.0F && var8 < (double)400.0F) {
                  var10000 = true;
                  break label111;
               }
            }

            var10000 = false;
         }

         boolean var10 = var10000;
         float var31 = f2862.field_1724.method_17682();
         double var32 = Math.toRadians((double)f2862.field_1724.method_36454());
         double var14 = -Math.cos(var32);
         double var16 = -Math.sin(var32);
         if (this.f7756.m0946()) {
            if (var10) {
               double var18 = (double)this.f3521.m2298();
               double var20 = var6.field_1351 + (double)var31 * 0.55;
               this.f3011.addLast(new double[]{var6.field_1352 + var14 * var18, var20, var6.field_1350 + var16 * var18, var3});
               this.f5987.addLast(new double[]{var6.field_1352 - var14 * var18, var20, var6.field_1350 - var16 * var18, var3});
            }

            this.m1695(this.f3011, var3);
            this.m1695(this.f5987, var3);
            this.m2421(this.f3011, var3, 0.0F);
            this.m2421(this.f5987, var3, 0.5F);
         }

         if (this.f6158.m0946() && var10) {
            this.f1676 += var8 * (double)var5;
            if (this.f1676 >= (double)this.f7552.m2298()) {
               this.f1676 = (double)0.0F;
               class_243 var33 = var7.method_1029();
               this.f4071.add(new double[]{var6.field_1352 + var33.field_1352 * (double)2.0F, var6.field_1351 + (double)var31 * (double)0.5F + var33.field_1351 * (double)2.0F, var6.field_1350 + var33.field_1350 * (double)2.0F, var33.field_1352, var33.field_1351, var33.field_1350, var3});
            }
         }

         this.m2413(var3);
         if (this.f5370.m0946()) {
            if (!this.f2053 && var8 >= (double)this.f1831.m2298()) {
               this.f2053 = true;
               class_243 var34 = var7.method_1029();
               this.GRtrfgZYCBTBQGXSEoV.add(new double[]{var6.field_1352, var6.field_1351 + (double)var31 * (double)0.5F, var6.field_1350, var34.field_1352, var34.field_1351, var34.field_1350, var3});
               C0393.m2397(this.f7682.m2298());
               if (this.f0732.m0946() && f2862.field_1687 != null) {
                  f2862.field_1687.method_8486(var6.field_1352, var6.field_1351, var6.field_1350, (class_3414)class_3417.field_15152.comp_349(), class_3419.field_15248, 0.5F, 1.8F, false);
               }
            } else if (var8 < (double)this.f1831.m2298() * 0.8) {
               this.f2053 = false;
            }
         }

         this.m1763(var3);
         if (this.f6455.m0946() && var10) {
            double var35 = (double)(30.0F * this.f8114.m2298() * var5) * Math.min((double)3.0F, var8 / (double)this.f5339.m2298());
            int var36 = (int)var35 + (this.f0432.nextDouble() < var35 - (double)((int)var35) ? 1 : 0);
            class_243 var21 = var7.method_1029();

            for(int var22 = 0; var22 < var36; ++var22) {
               C0241 var23 = new C0241();
               double var24 = this.f0432.nextDouble() * Math.PI * (double)2.0F;
               double var26 = (double)1.0F + this.f0432.nextDouble() * (double)2.5F;
               class_243 var28 = Math.abs(var21.field_1351) > 0.9 ? new class_243((double)1.0F, (double)0.0F, (double)0.0F) : var21.method_1036(new class_243((double)0.0F, (double)1.0F, (double)0.0F)).method_1029();
               class_243 var29 = var28.method_1036(var21).method_1029();
               class_243 var30 = var6.method_1031((double)0.0F, (double)var31 * (double)0.5F, (double)0.0F).method_1019(var21.method_1021((double)6.0F)).method_1019(var28.method_1021(Math.cos(var24) * var26)).method_1019(var29.method_1021(Math.sin(var24) * var26));
               var23.f2710 = var30.field_1352;
               var23.f1535 = var30.field_1351;
               var23.f4039 = var30.field_1350;
               var23.f3370 = 0.5F;
               var23.f8113 = 0.05F;
               var23.f4949 = (float)var24;
               var23.f5211 = var21.field_1352;
               var23.f0528 = var21.field_1351;
               var23.f4740 = var21.field_1350;
               this.f5430.add(var23);
            }

            while(this.f5430.size() > Math.min(300, C0834.m2285())) {
               this.f5430.remove(0);
            }
         }

         this.m1883(var5, var8);
         this.m1540(var3);
      }
   }

   private void m1695(Deque var1, double var2) {
      while(!var1.isEmpty() && var2 - ((double[])var1.peekFirst())[3] > (double)this.f3164.m2298()) {
         var1.pollFirst();
      }

      while(var1.size() > 240) {
         var1.pollFirst();
      }

   }

   private void m2421(Deque var1, double var2, float var4) {
      int var5 = var1.size();
      if (var5 >= 2) {
         double[] var6 = new double[var5];
         double[] var7 = new double[var5];
         double[] var8 = new double[var5];
         float[] var9 = new float[var5];
         int[] var10 = new int[var5];
         int var11 = 0;
         float var12 = this.f3164.m2298();

         for(double[] var14 : var1) {
            float var15 = (float)((var2 - var14[3]) / (double)var12);
            float var16 = 1.0F - var15;
            var6[var11] = var14[0];
            var7[var11] = var14[1];
            var8[var11] = var14[2];
            var9[var11] = this.f6710.m2298() * (0.4F + var15 * 1.6F);
            String var18 = (String)this.f2831.m1445();
            byte var19 = -1;
            switch (var18.hashCode()) {
               case -1656737386:
                  if (var18.equals(f4103)) {
                     var19 = 0;
                  }
                  break;
               case 2424310:
                  if (var18.equals(f5543)) {
                     var19 = 1;
                  }
            }

            int var10000;
            switch (var19) {
               case 0 -> var10000 = C0067.m0449((float)(((double)(var15 + var4) + var2 * 0.2) % (double)1.0F), 0.7F, 1.0F, 255);
               case 1 -> var10000 = this.f3091.m2586(var15);
               default -> var10000 = this.f3091.m2586(var15);
            }

            int var17 = var10000;
            var10[var11] = C0067.m0399(var17, var16 * var16 * (this.f2831.m0707(f0188) ? 0.55F : 0.85F));
            ++var11;
         }

         C0327.m2274(var6, var7, var8, var5, var9, var10, C0760.a);
         if (!this.f2831.m0707(f0188)) {
            float[] var20 = new float[var5];

            for(int var21 = 0; var21 < var5; ++var21) {
               var20[var21] = var9[var21] * 0.25F;
            }

            C0327.m2274(var6, var7, var8, var5, var20, var10, C0760.b);
         }

      }
   }

   private void m1462(double var1, double var3, double var5, double var7, double var9, double var11, float var13, float var14, int var15, int var16) {
      class_243 var17 = new class_243(var7, var9, var11);
      class_243 var18 = Math.abs(var9) > 0.9 ? new class_243((double)1.0F, (double)0.0F, (double)0.0F) : var17.method_1036(new class_243((double)0.0F, (double)1.0F, (double)0.0F)).method_1029();
      class_243 var19 = var18.method_1036(var17).method_1029();
      double[] var20 = new double[var16 + 1];
      double[] var21 = new double[var16 + 1];
      double[] var22 = new double[var16 + 1];
      float[] var23 = new float[var16 + 1];
      int[] var24 = new int[var16 + 1];

      for(int var25 = 0; var25 <= var16; ++var25) {
         double var26 = (double)var25 * Math.PI * (double)2.0F / (double)var16;
         var20[var25] = var1 + (var18.field_1352 * Math.cos(var26) + var19.field_1352 * Math.sin(var26)) * (double)var13;
         var21[var25] = var3 + (var18.field_1351 * Math.cos(var26) + var19.field_1351 * Math.sin(var26)) * (double)var13;
         var22[var25] = var5 + (var18.field_1350 * Math.cos(var26) + var19.field_1350 * Math.sin(var26)) * (double)var13;
         var23[var25] = var14;
         var24[var25] = var15;
      }

      C0327.m2274(var20, var21, var22, var16 + 1, var23, var24, C0760.a);
   }

   private void m2413(double var1) {
      Iterator var3 = this.f4071.iterator();

      while(var3.hasNext()) {
         double[] var4 = (double[])var3.next();
         float var5 = (float)((var1 - var4[6]) / 0.9);
         if (var5 >= 1.0F) {
            var3.remove();
         } else {
            float var6 = var5 < 0.15F ? var5 / 0.15F : 1.0F - (var5 - 0.15F) / 0.85F;
            int var7 = this.f8031.m2586(var5);
            float var8 = this.f6925.m2298() * (1.0F + var5 * 0.5F);
            this.m1462(var4[0], var4[1], var4[2], var4[3], var4[4], var4[5], var8, 0.35F, C0067.m0399(var7, var6 * 0.6F), 40);
            this.m1462(var4[0], var4[1], var4[2], var4[3], var4[4], var4[5], var8, 0.08F, C0067.m0399(C0067.m0957(var7, -1, 0.5F), var6), 40);
         }
      }

   }

   private void m1763(double var1) {
      Iterator var3 = this.GRtrfgZYCBTBQGXSEoV.iterator();

      while(var3.hasNext()) {
         double[] var4 = (double[])var3.next();
         float var5 = (float)((var1 - var4[6]) / 0.7);
         if (var5 >= 1.0F) {
            var3.remove();
         } else {
            float var6 = 1.0F - var5;

            for(int var7 = 0; var7 < 3; ++var7) {
               float var8 = Math.max(0.0F, var5 - (float)var7 * 0.08F);
               float var9 = 0.5F + var8 * 6.0F;
               double var10 = (double)(-var8 * 3.0F * (float)(var7 + 1)) * (double)0.5F;
               this.m1462(var4[0] + var4[3] * var10, var4[1] + var4[4] * var10, var4[2] + var4[5] * var10, var4[3], var4[4], var4[5], var9, 0.6F - (float)var7 * 0.15F, C0067.m0399(-1379073, var6 * (0.7F - (float)var7 * 0.2F)), 48);
            }

            C0327.m1911(C0760.a, var4[0], var4[1], var4[2], 6.0F * (1.0F - var5) + 1.0F, 0.0F, C0067.m0399(-1, var6 * 0.6F), true);
         }
      }

   }

   private void m1883(float var1, double var2) {
      Iterator var4 = this.f5430.iterator();
      double var5 = Math.min((double)3.0F, var2 * 0.06);

      while(var4.hasNext()) {
         C0241 var7 = (C0241)var4.next();
         var7.f1581 += var1;
         if (var7.f1581 >= var7.f3370) {
            var4.remove();
         } else {
            float var8 = (float)Math.sin((double)(var7.f1581 / var7.f3370) * Math.PI) * 0.6F;
            double[] var9 = new double[]{var7.f2710 - var7.f5211 * var5, var7.f2710};
            double[] var10 = new double[]{var7.f1535 - var7.f0528 * var5, var7.f1535};
            double[] var11 = new double[]{var7.f4039 - var7.f4740 * var5, var7.f4039};
            C0327.m2274(var9, var10, var11, 2, new float[]{0.005F, 0.04F}, new int[]{16777215, C0067.m0399(-1, var8)}, C0760.b);
         }
      }

   }

   private void m1540(double var1) {
      Iterator var3 = this.f1416.iterator();

      while(var3.hasNext()) {
         double[] var4 = (double[])var3.next();
         float var5 = (float)((var1 - var4[3]) / 0.8);
         if (var5 >= 1.0F) {
            var3.remove();
         } else {
            float var6 = (float)var4[4];
            float var7 = 1.0F - var5;
            int var8 = this.f8031.m2586(var5);
            C0327.m0090(var4[0], var4[1] + 0.05, var4[2], (0.5F + var5 * 4.0F) * (0.7F + var6 * 0.4F), 0.5F, C0067.m0399(var8, var7 * 0.7F), C0760.a, 0.0F);
            C0327.m0090(var4[0], var4[1] + 0.051, var4[2], (0.5F + var5 * 4.0F) * (0.7F + var6 * 0.4F), 0.12F, C0067.m0399(C0067.m0957(var8, -1, 0.5F), var7), C0760.b, 0.0F);

            for(int var9 = 0; var9 < 10; ++var9) {
               double var10 = (double)var9 * Math.PI / (double)5.0F;
               double var12 = 0.4 + (double)var5 * (double)2.5F * (0.7 + (double)var6 * 0.3);
               C0327.m1911(C0760.a, var4[0] + Math.cos(var10) * var12, var4[1] + 0.2 + (double)var5 * 0.4, var4[2] + Math.sin(var10) * var12, 0.8F + var5, 0.0F, C0067.m0399(-4673376, var7 * 0.4F), false);
            }
         }
      }

   }

   static {
      f5822 = f8077[0];
      f4509 = f8077[1];
      f0970 = f8077[2];
      f3086 = f8077[3];
      f4229 = f8077[4];
      f2306 = f8077[5];
      f6381 = f8077[6];
      f2494 = f8077[7];
      f5928 = f8077[8];
      f8173 = f8077[9];
      f2797 = f8077[10];
      f5205 = f8077[11];
      f5296 = f8077[12];
      f4227 = f8077[13];
      f6898 = f8077[14];
      f7496 = f8077[15];
      f2596 = f8077[16];
      f8445 = f8077[17];
      f3522 = f8077[18];
      f2923 = f8077[19];
      f2153 = f8077[20];
      f2195 = f8077[21];
      f7028 = f8077[22];
      f0264 = f8077[23];
      f3918 = f8077[24];
      f6946 = f8077[25];
      f1365 = f8077[26];
      f1728 = f8077[27];
      f5819 = f8077[28];
      f7918 = f8077[29];
      f0242 = f8077[30];
      f4959 = f8077[31];
      f3567 = f8077[32];
      f5938 = f8077[33];
      f5645 = new String[]{f5822, f4509, f0970, f3086, f4229, f2306, f6381, f2494, f5928, f8173, f2797, f5205, f5296, f4227, f6898, f7496, f2596, f8445, f3522, f2923, f2153, f2195, f7028, f0264, f3918, f6946, f1365, f1728, f5819, f7918, f0242, f4959, f3567, f5938};
      f5839 = f5645[0];
      f4869 = f5645[1];
      f2123 = f5645[2];
      f6639 = f5645[3];
      f3560 = f5645[4];
      f4302 = f5645[5];
      f3176 = f5645[6];
      f7517 = f5645[7];
      f0459 = f5645[8];
      f4529 = f5645[9];
      f0250 = f5645[10];
      f6865 = f5645[11];
      f5828 = f5645[12];
      f5248 = f5645[13];
      f4581 = f5645[14];
      f3347 = f5645[15];
      f0188 = f5645[16];
      f5543 = f5645[17];
      f4103 = f5645[18];
      f0327 = f5645[19];
      f1317 = f5645[20];
      f0151 = f5645[21];
      f1245 = f5645[22];
      f2606 = f5645[23];
      f1625 = f5645[24];
      f6607 = f5645[25];
      f5233 = f5645[26];
      f6757 = f5645[27];
      f1035 = f5645[28];
      f2025 = f5645[29];
      f7631 = f5645[30];
      f6652 = f5645[31];
      f5148 = f5645[32];
      f4286 = f5645[33];
   }

   // $FF: synthetic method
   private static int m2542(int var0) {
      return var0 ^ -136518432;
   }

   // $FF: synthetic method
   private static int m1315(int var0) {
      return var0 ^ -1414585835;
   }

   // $FF: synthetic method
   private static int m1217(int var0) {
      return var0 ^ -168277362;
   }
}
