package com.sakura.modules;

import com.sakura.worldutil.C0039;
import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.internal.C0917;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1657;
import net.minecraft.class_243;

public class C0276 extends C0652 {
   private final C1004 f1876;
   private final C0918 f7806;
   private final C0918 f1738;
   private final C0918 f5656;
   private final C0918 f4872;
   private final C1004 f3952;
   private final C0365 f7498;
   private final C0365 f6599;
   private final C0365 f4374;
   private final C0702 f0142;
   private final C0702 f0259;
   private final List f6206;
   private final Random f8171;
   private double f6039;
   private final List f1784;
   // $FF: synthetic field
   private static final String[] f6289;
   // $FF: synthetic field
   private static final String f7226;
   // $FF: synthetic field
   private static final String f7489;
   // $FF: synthetic field
   private static final String f8323;
   // $FF: synthetic field
   private static final String f4438;
   // $FF: synthetic field
   private static final String f6902;
   // $FF: synthetic field
   private static final String f8015;
   // $FF: synthetic field
   private static final String f6217;
   // $FF: synthetic field
   private static final String f7306;
   // $FF: synthetic field
   private static final String f7091;
   // $FF: synthetic field
   private static final String f6782;
   // $FF: synthetic field
   private static final String f0952;
   // $FF: synthetic field
   private static final String f0665;
   // $FF: synthetic field
   private static final String f2822;
   // $FF: synthetic field
   private static final String f1848;
   // $FF: synthetic field
   private static final String f0881;
   // $FF: synthetic field
   private static final String f8137;
   // $FF: synthetic field
   private static final String f6188;
   // $FF: synthetic field
   private static final String f3672;
   // $FF: synthetic field
   private static final String f4214;
   // $FF: synthetic field
   private static final String f4937;
   // $FF: synthetic field
   private static final String f4142;
   // $FF: synthetic field
   private static final String f4026;
   // $FF: synthetic field
   private static final String f7963;
   // $FF: synthetic field
   private static final String f6588;
   // $FF: synthetic field
   private static final int f4245 = -1083395316;
   // $FF: synthetic field
   private static final String[] f5734 = new String[]{"Body Aura", "Character auras with orbits, helices, flames, lightning and galaxies", "Mode", "Orbit", "Helix", "Rings", "Flames", "Electric", "Galaxy", "Intensity", "x", "Speed", "Size", "Radius", "Show", "Always", "Moving", "Standing", "Combat", "Combo Boost", "Other Players", "Show In First Person", "Color", "Second Color"};
   // $FF: synthetic field
   private static final String f6887;
   // $FF: synthetic field
   private static final String f3427;
   // $FF: synthetic field
   private static final String f8310;
   // $FF: synthetic field
   private static final String f7410;
   // $FF: synthetic field
   private static final String f3227;
   // $FF: synthetic field
   private static final String f7487;
   // $FF: synthetic field
   private static final String f8356;
   // $FF: synthetic field
   private static final String f2274;
   // $FF: synthetic field
   private static final String f1536;
   // $FF: synthetic field
   private static final String f0378;
   // $FF: synthetic field
   private static final String f2771;
   // $FF: synthetic field
   private static final String f5537;
   // $FF: synthetic field
   private static final String f7003;
   // $FF: synthetic field
   private static final String f1398;
   // $FF: synthetic field
   private static final String f8279;
   // $FF: synthetic field
   private static final String f4811;
   // $FF: synthetic field
   private static final String f2267;
   // $FF: synthetic field
   private static final String f4184;
   // $FF: synthetic field
   private static final String f6723;
   // $FF: synthetic field
   private static final String f2783;
   // $FF: synthetic field
   private static final String f1239;
   // $FF: synthetic field
   private static final String f0270;
   // $FF: synthetic field
   private static final String f3862;
   // $FF: synthetic field
   private static final String f3465;

   public C0276() {
      super(f7226, f7489, C0418.a, C0574.y);
      this.f1876 = (C1004)this.m1867(new C1004(f8323, f4438, new String[]{f4438, f6902, f8015, f6217, f7306, f7091}));
      this.f7806 = (C0918)this.m1867(new C0918(f6782, (double)1.0F, 0.2, (double)3.0F, 0.1, f0952));
      this.f1738 = (C0918)this.m1867(new C0918(f0665, (double)1.0F, 0.1, (double)4.0F, 0.1, f0952));
      this.f5656 = (C0918)this.m1867(new C0918(f2822, (double)1.0F, 0.3, (double)3.0F, 0.05, f0952));
      this.f4872 = (C0918)this.m1867(new C0918(f1848, 0.8, 0.3, (double)2.0F, 0.05));
      this.f3952 = (C1004)this.m1867(new C1004(f0881, f8137, new String[]{f8137, f6188, f3672, f4214}));
      this.f7498 = (C0365)this.m1867(new C0365(f4937, true));
      this.f6599 = (C0365)this.m1867(new C0365(f4142, false));
      this.f4374 = (C0365)this.m1867(new C0365(f4026, false));
      this.f0142 = (C0702)this.m1867(new C0702(f7963, -4608513, true));
      this.f0259 = (C0702)this.m1867(new C0702(f6588, -9447681, false));
      this.f6206 = new ArrayList();
      this.f8171 = new Random();
      this.f1784 = new ArrayList();
   }

   public String m1624() {
      return (String)this.f1876.m1445();
   }

   protected void m0250() {
      this.f6206.clear();
      this.f1784.clear();
   }

   private boolean m2653(class_1657 var1) {
      double var2 = Math.hypot(var1.method_18798().field_1352, var1.method_18798().field_1350);
      String var4 = (String)this.f3952.m1445();
      byte var5 = -1;
      switch (var4.hashCode()) {
         case -1984392082:
            if (var4.equals(f6188)) {
               var5 = 0;
            }
            break;
         case 1377280108:
            if (var4.equals(f3672)) {
               var5 = 1;
            }
            break;
         case 2024008468:
            if (var4.equals(f4214)) {
               var5 = 2;
            }
      }

      boolean var10000;
      switch (var5) {
         case 0 -> var10000 = var2 > 0.03;
         case 1 -> var10000 = var2 <= 0.03;
         case 2 -> var10000 = var1 == f2862.field_1724 && C0039.m2908(false, 4000L, false) != null;
         default -> var10000 = true;
      }

      return var10000;
   }

   private int m2586(float var1) {
      return C0067.m0957(this.f0142.m2586(var1), this.f0259.m2586(var1 + 0.5F), 0.5F + 0.5F * (float)Math.sin((double)var1 * Math.PI * (double)2.0F));
   }

   public void m0925(WorldRenderContext var1, float var2) {
      if (f2862.field_1724 != null && f2862.field_1687 != null) {
         float var3 = this.f7498.m0946() ? 1.0F + (float)Math.min(8, C0039.m1886()) * 0.18F : 1.0F;
         if ((this.f4374.m0946() || !f2862.field_1690.method_31044().method_31034()) && this.m2653(f2862.field_1724)) {
            this.m1966(f2862.field_1724, var2, var3, 0.0F);
         }

         if (this.f6599.m0946()) {
            int var4 = 0;

            for(class_1657 var6 : f2862.field_1687.method_18456()) {
               if (var6 != f2862.field_1724 && !var6.method_5767() && !(var6.method_5858(f2862.field_1724) > (double)1600.0F) && this.m2653(var6)) {
                  this.m1966(var6, var2, 1.0F, (float)(var4 + 1) * 0.31F);
                  ++var4;
                  if (var4 >= 8) {
                     break;
                  }
               }
            }
         }

         this.m0099();
      }
   }

   private void m1966(class_1657 var1, float var2, float var3, float var4) {
      class_243 var5 = var1.method_30950(var2);
      float var6 = var1.method_17682();
      float var7 = C0705.m2298() * this.f1738.m2298() + var4 * 10.0F;
      float var8 = this.f5656.m2298();
      float var9 = this.f4872.m2298();
      float var10 = this.f7806.m2298() * var3;
      boolean var11 = C0834.m1358();
      String var12 = (String)this.f1876.m1445();
      byte var13 = -1;
      switch (var12.hashCode()) {
         case 47520061:
            if (var12.equals(f7306)) {
               var13 = 3;
            }
            break;
         case 69609566:
            if (var12.equals(f6902)) {
               var13 = 0;
            }
            break;
         case 78965795:
            if (var12.equals(f8015)) {
               var13 = 1;
            }
            break;
         case 2106778560:
            if (var12.equals(f6217)) {
               var13 = 2;
            }
            break;
         case 2125565744:
            if (var12.equals(f7091)) {
               var13 = 4;
            }
      }

      switch (var13) {
         case 0:
            int var38 = Math.round(22.0F * Math.min(2.0F, var10));

            for(int var42 = 0; var42 < 2; ++var42) {
               double[] var47 = new double[var38];
               double[] var53 = new double[var38];
               double[] var57 = new double[var38];
               float[] var60 = new float[var38];
               int[] var63 = new int[var38];

               for(int var64 = 0; var64 < var38; ++var64) {
                  float var67 = (float)var64 / (float)(var38 - 1);
                  double var68 = (double)(var7 * 3.0F + var67 * 9.0F) + (double)var42 * Math.PI;
                  var47[var64] = var5.field_1352 + Math.cos(var68) * (double)var9 * (double)0.75F;
                  var53[var64] = var5.field_1351 + (double)(var67 * var6) * 1.1;
                  var57[var64] = var5.field_1350 + Math.sin(var68) * (double)var9 * (double)0.75F;
                  var60[var64] = 0.12F * var8;
                  var63[var64] = C0067.m0399(this.m2586(var67 + (float)var42 * 0.5F), 0.85F * (float)Math.sin((double)var67 * Math.PI));
               }

               C0327.m2274(var47, var53, var57, var38, var60, var63, C0760.b);
               if (var11) {
                  for(int var65 = 0; var65 < var38; var65 += 3) {
                     C0327.m1911(C0760.a, var47[var65], var53[var65], var57[var65], 0.35F * var8, 0.0F, C0067.m0399(var63[var65], 0.4F), true);
                  }
               }
            }
            break;
         case 1:
            int var37 = Math.max(1, Math.round(3.0F * var10));

            for(int var41 = 0; var41 < var37; ++var41) {
               float var46 = (float)(((double)var7 * 0.45 + (double)var41 / (double)var37) % (double)1.0F);
               float var52 = (float)Math.sin((double)var46 * Math.PI);
               float var56 = var9 * (0.8F + 0.25F * (float)Math.sin((double)var46 * Math.PI));
               int var59 = this.m2586(var46);
               double var62 = var5.field_1351 + (double)(var46 * var6) * 1.15;
               C0327.m0090(var5.field_1352, var62, var5.field_1350, var56, 0.35F * var8, C0067.m0399(var59, var52 * 0.55F), C0760.a, var7);
               C0327.m0090(var5.field_1352, var62 + 0.001, var5.field_1350, var56, 0.1F * var8, C0067.m0399(C0067.m0957(var59, -1, 0.5F), var52), C0760.b, var7);
            }
            break;
         case 2:
            int var36 = Math.round(var10 * 6.0F);

            for(int var40 = 0; var40 < var36; ++var40) {
               if (!(this.f8171.nextFloat() > 0.6F)) {
                  com_sakura_ROOT.modules.C0238 var45 = new com_sakura_ROOT.modules.C0238();
                  double var51 = this.f8171.nextDouble() * Math.PI * (double)2.0F;
                  double var58 = (double)var9 * (0.3 + this.f8171.nextDouble() * (double)0.5F);
                  var45.f2710 = var5.field_1352 + Math.cos(var51) * var58;
                  var45.f1535 = var5.field_1351 + this.f8171.nextDouble() * 0.2;
                  var45.f4039 = var5.field_1350 + Math.sin(var51) * var58;
                  var45.f5211 = -Math.cos(var51) * 0.2;
                  var45.f4740 = -Math.sin(var51) * 0.2;
                  var45.f0528 = 1.6 + this.f8171.nextDouble() * 1.6 * (double)this.f1738.m2298();
                  var45.f3370 = 0.5F + this.f8171.nextFloat() * 0.5F;
                  var45.f8113 = (0.5F + this.f8171.nextFloat() * 0.45F) * var8;
                  var45.f4949 = this.f8171.nextFloat();
                  this.f6206.add(var45);
               }
            }
            break;
         case 3:
            double var35 = C0705.m1166();
            if (var35 - this.f6039 > 0.06 || this.f1784.isEmpty()) {
               this.f6039 = var35;
               this.f1784.clear();
               int var16 = Math.max(1, Math.round(7.0F * var10));

               for(int var49 = 0; var49 < var16; ++var49) {
                  double var55 = this.f8171.nextDouble() * Math.PI * (double)2.0F;
                  double var20 = this.f8171.nextDouble() * (double)var6;
                  double var22 = var55 + (this.f8171.nextDouble() - (double)0.5F) * 1.6;
                  double var24 = var20 + (this.f8171.nextDouble() - (double)0.5F) * 0.9;
                  double var26 = (double)var9 * (0.55 + this.f8171.nextDouble() * 0.3);
                  this.f1784.add(new double[]{Math.cos(var55) * var26, var20, Math.sin(var55) * var26, Math.cos(var22) * var26, var24, Math.sin(var22) * var26, this.f8171.nextDouble()});
               }
            }

            for(double[] var50 : this.f1784) {
               m2632(var5.field_1352 + var50[0], var5.field_1351 + var50[1], var5.field_1350 + var50[2], var5.field_1352 + var50[3], var5.field_1351 + var50[4], var5.field_1350 + var50[5], this.m2586((float)var50[6]), var8, var11);
            }
            break;
         case 4:
            int var14 = Math.round(60.0F * Math.min(2.5F, var10));
            double var15 = var5.field_1351 + (double)var6 * (double)0.5F;
            if (var11) {
               C0327.m1911(C0760.a, var5.field_1352, var15, var5.field_1350, 1.2F * var8, 0.0F, C0067.m0399(this.m2586(0.0F), 0.35F), true);
               C0327.m0090(var5.field_1352, var15, var5.field_1350, var9 * 0.9F, var9 * 0.9F, C0067.m0399(this.m2586(0.3F), 0.22F), C0760.a, var7 * 0.3F);
               C0327.m0090(var5.field_1352, var15 + 0.001, var5.field_1350, var9 * 1.05F, 0.05F * var8, C0067.m0399(this.m2586(0.6F), 0.5F), C0760.b, var7 * 0.3F);
            }

            Random var17 = new Random(1234L);

            for(int var18 = 0; var18 < var14; ++var18) {
               double var19 = (double)var9 * (0.45 + var17.nextDouble() * 0.9);
               double var21 = 1.6 / Math.sqrt(var19);
               double var23 = var17.nextDouble() * Math.PI * (double)2.0F + (double)var7 * var21;
               double var25 = Math.sin(var23) * var19 * 0.18;
               float var27 = (float)((var19 / (double)var9 - 0.45) / 0.9);
               int var28 = this.m2586(var27);
               C0327.m1911(var18 % 7 == 0 ? C0760.l : C0760.b, var5.field_1352 + Math.cos(var23) * var19, var15 + var25 + (var17.nextDouble() - (double)0.5F) * 0.06, var5.field_1350 + Math.sin(var23) * var19, (0.1F + var17.nextFloat() * 0.09F) * var8 * (var18 % 7 == 0 ? 2.0F : 1.0F), (float)var23, C0067.m0399(C0067.m0957(var28, -1, 0.3F), 0.9F), true);
            }
            break;
         default:
            int var39 = Math.max(2, Math.round(6.0F * var10));

            for(int var43 = 0; var43 < var39; ++var43) {
               float var48 = (float)var43 / (float)var39;
               double var54 = (double)(var7 * 2.0F) + (double)var48 * Math.PI * (double)2.0F;
               double var61 = var5.field_1351 + (double)var6 * (0.15 + 0.7 * ((double)var43 * 0.37 % (double)1.0F)) + Math.sin((double)var7 * (double)1.5F + (double)var43) * 0.08;
               double var66 = var5.field_1352 + Math.cos(var54) * (double)var9;
               double var69 = var5.field_1350 + Math.sin(var54) * (double)var9;
               int var70 = this.m2586(var48);
               if (var11) {
                  C0327.m1911(C0760.a, var66, var61, var69, 0.45F * var8, 0.0F, C0067.m0399(var70, 0.45F), true);
               }

               C0327.m1911(C0760.b, var66, var61, var69, 0.16F * var8, 0.0F, C0067.m0957(var70, -1, 0.5F), true);
               byte var71 = 6;
               double[] var72 = new double[var71];
               double[] var73 = new double[var71];
               double[] var29 = new double[var71];
               float[] var30 = new float[var71];
               int[] var31 = new int[var71];

               for(int var32 = 0; var32 < var71; ++var32) {
                  double var33 = var54 - (double)var32 * 0.09;
                  var72[var32] = var5.field_1352 + Math.cos(var33) * (double)var9;
                  var73[var32] = var61;
                  var29[var32] = var5.field_1350 + Math.sin(var33) * (double)var9;
                  var30[var32] = 0.1F * var8 * (1.0F - (float)var32 / (float)var71);
                  var31[var32] = C0067.m0399(var70, 0.6F * (1.0F - (float)var32 / (float)var71));
               }

               C0327.m2274(var72, var73, var29, var71, var30, var31, C0760.a);
            }
      }

   }

   static void m2632(double var0, double var2, double var4, double var6, double var8, double var10, int var12, float var13, boolean var14) {
      byte var15 = 4;
      int var16 = (1 << var15) + 1;
      double[] var17 = new double[var16];
      double[] var18 = new double[var16];
      double[] var19 = new double[var16];
      var17[0] = var0;
      var18[0] = var2;
      var19[0] = var4;
      var17[var16 - 1] = var6;
      var18[var16 - 1] = var8;
      var19[var16 - 1] = var10;
      Random var20 = new Random();
      double var21 = Math.sqrt((var6 - var0) * (var6 - var0) + (var8 - var2) * (var8 - var2) + (var10 - var4) * (var10 - var4));

      for(int var23 = var16 - 1; var23 > 1; var23 /= 2) {
         double var24 = var21 * 0.18 * (double)var23 / (double)(var16 - 1);

         for(int var26 = var23 / 2; var26 < var16 - 1; var26 += var23) {
            int var27 = var26 - var23 / 2;
            int var28 = var26 + var23 / 2;
            var17[var26] = (var17[var27] + var17[var28]) / (double)2.0F + (var20.nextDouble() - (double)0.5F) * var24 * (double)2.0F;
            var18[var26] = (var18[var27] + var18[var28]) / (double)2.0F + (var20.nextDouble() - (double)0.5F) * var24 * (double)2.0F;
            var19[var26] = (var19[var27] + var19[var28]) / (double)2.0F + (var20.nextDouble() - (double)0.5F) * var24 * (double)2.0F;
         }
      }

      float[] var29 = new float[var16];
      float[] var30 = new float[var16];
      int[] var25 = new int[var16];
      int[] var31 = new int[var16];

      for(int var32 = 0; var32 < var16; ++var32) {
         var29[var32] = 0.24F * var13;
         var30[var32] = 0.055F * var13;
         var25[var32] = C0067.m0399(var12, 0.55F);
         var31[var32] = C0067.m0957(var12, -1, 0.75F);
      }

      if (var14) {
         C0327.m2274(var17, var18, var19, var16, var29, var25, C0760.a);
      }

      C0327.m2274(var17, var18, var19, var16, var30, var31, C0760.b);
   }

   private void m0099() {
      float var1 = C0705.m0619();
      Iterator var2 = this.f6206.iterator();

      while(var2.hasNext()) {
         com_sakura_ROOT.modules.C0238 var3 = (com_sakura_ROOT.modules.C0238)var2.next();
         if (!var3.m0657(var1, -1.5F, false)) {
            var2.remove();
         } else {
            float var4 = var3.f1581 / var3.f3370;
            float var5 = (1.0F - var4) * Math.min(1.0F, var4 * 6.0F);
            int var6 = C0067.m0957(this.f0259.m2586(var3.f4949), this.f0142.m2586(var3.f4949), var4);
            float var7 = var3.f8113 * (1.0F - var4 * 0.6F);
            C0327.m1911(C0760.a, var3.f2710, var3.f1535, var3.f4039, var7, 0.0F, C0067.m0399(var6, var5 * 0.8F), true);
            C0327.m1911(C0760.b, var3.f2710, var3.f1535, var3.f4039, var7 * 0.35F, 0.0F, C0067.m0399(C0067.m0957(var6, -1, 0.6F), var5), true);
         }
      }

      while(this.f6206.size() > Math.min(500, C0834.m2285())) {
         this.f6206.remove(0);
      }

   }

   static {
      f6887 = f5734[0];
      f3427 = f5734[1];
      f8310 = f5734[2];
      f7410 = f5734[3];
      f3227 = f5734[4];
      f7487 = f5734[5];
      f8356 = f5734[6];
      f2274 = f5734[7];
      f1536 = f5734[8];
      f0378 = f5734[9];
      f2771 = f5734[10];
      f5537 = f5734[11];
      f7003 = f5734[12];
      f1398 = f5734[13];
      f8279 = f5734[14];
      f4811 = f5734[15];
      f2267 = f5734[16];
      f4184 = f5734[17];
      f6723 = f5734[18];
      f2783 = f5734[19];
      f1239 = f5734[20];
      f0270 = f5734[21];
      f3862 = f5734[22];
      f3465 = f5734[23];
      f6289 = new String[]{f6887, f3427, f8310, f7410, f3227, f7487, f8356, f2274, f1536, f0378, f2771, f5537, f7003, f1398, f8279, f4811, f2267, f4184, f6723, f2783, f1239, f0270, f3862, f3465};
      f7226 = f6289[0];
      f7489 = f6289[1];
      f8323 = f6289[2];
      f4438 = f6289[3];
      f6902 = f6289[4];
      f8015 = f6289[5];
      f6217 = f6289[6];
      f7306 = f6289[7];
      f7091 = f6289[8];
      f6782 = f6289[9];
      f0952 = f6289[10];
      f0665 = f6289[11];
      f2822 = f6289[12];
      f1848 = f6289[13];
      f0881 = f6289[14];
      f8137 = f6289[15];
      f6188 = f6289[16];
      f3672 = f6289[17];
      f4214 = f6289[18];
      f4937 = f6289[19];
      f4142 = f6289[20];
      f4026 = f6289[21];
      f7963 = f6289[22];
      f6588 = f6289[23];
   }

   // $FF: synthetic method
   private static int m2184(int var0) {
      return var0 ^ -1471305806;
   }
}
