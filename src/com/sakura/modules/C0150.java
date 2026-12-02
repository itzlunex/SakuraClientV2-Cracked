package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0138;
import com.sakura.worldutil.C0705;
import com.sakura.worldutil.C0819;
import com.sakura.internal.C0806;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.events.Events;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_243;

public class C0150 extends C0620 {
   private static final double[][][] f6253;
   private static final int[][][] f0686;
   private final C1004 f1179;
   private final C0702 f0002;
   private final C0918 f7716;
   private final C0918 f6080;
   private final C0918 f2190;
   private final C0365 f1193;
   private final C0918 f6420;
   private final C0365 f7207;
   private final C0365 f5585;
   private final C0918 f3810;
   private final C0365 f7546;
   private final C0918 f0978;
   private final C0365 f2072;
   private final C0918 f5858;
   private final C1004 f4748;
   private float[] f4871;
   private float[] f0780;
   private float[] f4835;
   private float[] f5325;
   private float[] f3441;
   private int[] f7645;
   private int f2353;
   private float[] f1751;
   private float[] f0013;
   private int f2329;
   private final List f0812;
   private final Random f0628;
   private double f4672;
   private final C0138 f4038;
   // $FF: synthetic field
   private static final String[] f8386;
   // $FF: synthetic field
   private static final String f6831;
   // $FF: synthetic field
   private static final String f8118;
   // $FF: synthetic field
   private static final String f4052;
   // $FF: synthetic field
   private static final String f0186;
   // $FF: synthetic field
   private static final String f6982;
   // $FF: synthetic field
   private static final String f7622;
   // $FF: synthetic field
   private static final String f0710;
   // $FF: synthetic field
   private static final String f1932;
   // $FF: synthetic field
   private static final String f4601;
   // $FF: synthetic field
   private static final String f0677;
   // $FF: synthetic field
   private static final String f8436;
   // $FF: synthetic field
   private static final String f5187;
   // $FF: synthetic field
   private static final String f5027;
   // $FF: synthetic field
   private static final String f0840;
   // $FF: synthetic field
   private static final String f1852;
   // $FF: synthetic field
   private static final String f4215;
   // $FF: synthetic field
   private static final String f3205;
   // $FF: synthetic field
   private static final String f4369;
   // $FF: synthetic field
   private static final String f5576;
   // $FF: synthetic field
   private static final String f5961;
   // $FF: synthetic field
   private static final String f0730;
   // $FF: synthetic field
   private static final String f7982;
   // $FF: synthetic field
   private static final String f3291;
   // $FF: synthetic field
   private static final int f5141 = -1889457720;
   // $FF: synthetic field
   private static final int f4572 = -1510472305;
   // $FF: synthetic field
   private static final int f3453 = 801606319;
   // $FF: synthetic field
   private static final String[] f6269 = new String[]{"Constellations", "Constellations and shooting stars in the night sky", "Colors", "Starlight", "Theme", "Custom", "Rainbow", "Color", "Size", "x", "Star Size", "Connect Lines", "Line Opacity", "Twinkle", "Background Stars", "Background Count", "Rotate", "Brightness", "Shooting Stars", "Shooting Rate", "Visibility", "Night Only", "Always"};
   // $FF: synthetic field
   private static final String f0513;
   // $FF: synthetic field
   private static final String f0923;
   // $FF: synthetic field
   private static final String f6483;
   // $FF: synthetic field
   private static final String f1210;
   // $FF: synthetic field
   private static final String f3701;
   // $FF: synthetic field
   private static final String f0621;
   // $FF: synthetic field
   private static final String f4778;
   // $FF: synthetic field
   private static final String f0094;
   // $FF: synthetic field
   private static final String f3735;
   // $FF: synthetic field
   private static final String f8440;
   // $FF: synthetic field
   private static final String f2485;
   // $FF: synthetic field
   private static final String f7888;
   // $FF: synthetic field
   private static final String f1672;
   // $FF: synthetic field
   private static final String f3837;
   // $FF: synthetic field
   private static final String f1504;
   // $FF: synthetic field
   private static final String f5640;
   // $FF: synthetic field
   private static final String f3679;
   // $FF: synthetic field
   private static final String f3317;
   // $FF: synthetic field
   private static final String f2101;
   // $FF: synthetic field
   private static final String f4797;
   // $FF: synthetic field
   private static final String f1103;
   // $FF: synthetic field
   private static final String f2315;
   // $FF: synthetic field
   private static final String f8254;

   public C0150() {
      super(f6831, f8118, C0418.b, C0574.h);
      this.f1179 = (C1004)this.m1867(new C1004(f4052, f0186, new String[]{f0186, f6982, f7622, f0710}));
      this.f0002 = (C0702)this.m1867(new C0702(f1932, -4204289, false));
      this.f7716 = (C0918)this.m1867(new C0918(f6831, (double)8.0F, (double)1.0F, (double)20.0F, (double)1.0F));
      this.f6080 = (C0918)this.m1867(new C0918(f4601, 1.3, 0.4, (double)2.5F, 0.05, f0677));
      this.f2190 = (C0918)this.m1867(new C0918(f8436, 1.3, 0.3, (double)3.0F, 0.05, f0677));
      this.f1193 = (C0365)this.m1867(new C0365(f5187, true));
      this.f6420 = (C0918)this.m1867(new C0918(f5027, 0.55, 0.05, (double)1.0F, 0.05));
      this.f7207 = (C0365)this.m1867(new C0365(f0840, true));
      this.f5585 = (C0365)this.m1867(new C0365(f1852, true));
      this.f3810 = (C0918)this.m1867(new C0918(f4215, (double)400.0F, (double)50.0F, (double)1500.0F, (double)50.0F));
      this.f7546 = (C0365)this.m1867(new C0365(f3205, true));
      this.f0978 = (C0918)this.m1867(new C0918(f4369, (double)1.0F, 0.2, (double)1.5F, 0.05));
      this.f2072 = (C0365)this.m1867(new C0365(f5576, true));
      this.f5858 = (C0918)this.m1867(new C0918(f5961, (double)12.0F, (double)1.0F, (double)60.0F, (double)1.0F));
      this.f4748 = (C1004)this.m1867(new C1004(f0730, f7982, new String[]{f3291, f7982}));
      this.f2353 = -1;
      this.f2329 = -1;
      this.f0812 = new ArrayList();
      this.f0628 = new Random();
      this.f4038 = new C0138(0.0F, 1.5F);
      this.f0002.m1426(() -> this.f1179.m0707(f7622));
      C0918 var10000 = this.f3810;
      C0365 var10001 = this.f5585;
      Objects.requireNonNull(var10001);
      var10000.m1426(var10001::m0946);
      var10000 = this.f6420;
      var10001 = this.f1193;
      Objects.requireNonNull(var10001);
      var10000.m1426(var10001::m0946);
      var10000 = this.f5858;
      var10001 = this.f2072;
      Objects.requireNonNull(var10001);
      var10000.m1426(var10001::m0946);
   }

   protected void m0250() {
      this.f0812.clear();
   }

   private void m1117(int var1) {
      Random var2 = new Random(12648430L);
      this.f4871 = new float[var1];
      this.f0780 = new float[var1];
      this.f4835 = new float[var1];
      this.f5325 = new float[var1];
      this.f3441 = new float[var1];
      this.f7645 = new int[var1];

      for(int var3 = 0; var3 < var1; ++var3) {
         double var4 = 0.2 + var2.nextDouble() * (double)0.75F;
         double var6 = Math.sqrt((double)1.0F - var4 * var4);
         double var8 = var2.nextDouble() * Math.PI * (double)2.0F;
         this.f4871[var3] = (float)(Math.cos(var8) * var6);
         this.f0780[var3] = (float)var4;
         this.f4835[var3] = (float)(Math.sin(var8) * var6);
         this.f5325[var3] = var2.nextFloat() * 6.28F;
         this.f3441[var3] = 0.7F + var2.nextFloat() * 0.6F;
         this.f7645[var3] = var2.nextInt(f6253.length);
      }

      this.f2353 = var1;
   }

   private void m0751(int var1) {
      Random var2 = new Random(388818L);
      this.f1751 = new float[var1 * 3];
      this.f0013 = new float[var1];

      for(int var3 = 0; var3 < var1; ++var3) {
         double var4 = var2.nextDouble() * (double)2.0F - (double)1.0F;
         double var6 = Math.sqrt((double)1.0F - var4 * var4);
         double var8 = var2.nextDouble() * Math.PI * (double)2.0F;
         this.f1751[var3 * 3] = (float)(Math.cos(var8) * var6);
         this.f1751[var3 * 3 + 1] = (float)var4;
         this.f1751[var3 * 3 + 2] = (float)(Math.sin(var8) * var6);
         this.f0013[var3] = var2.nextFloat() * 6.28F;
      }

      this.f2329 = var1;
   }

   private int m2586(float var1) {
      if (!C0819.m0946() && !this.f1179.m0707(f0710)) {
         String var2 = (String)this.f1179.m1445();
         byte var3 = -1;
         switch (var2.hashCode()) {
            case 80774569:
               if (var2.equals(f6982)) {
                  var3 = 0;
               }
               break;
            case 2029746065:
               if (var2.equals(f7622)) {
                  var3 = 1;
               }
         }

         int var10000;
         switch (var3) {
            case 0 -> var10000 = C0067.m0957(Events.m1148().m0222(), Events.m1148().m2937(), var1);
            case 1 -> var10000 = this.f0002.m0222();
            default -> var10000 = C0067.m0957(-1379585, -6504193, var1);
         }

         return var10000;
      } else {
         return C0819.m0946() ? C0819.m0511(var1) : C0067.m0449((var1 + C0705.m2298() * 0.05F) % 1.0F, 0.6F, 1.0F, 255);
      }
   }

   public void m0925(WorldRenderContext var1, float var2) {
      if (f2862.field_1687 != null) {
         long var3 = Math.floorMod(f2862.field_1687.method_8532(), 24000L);
         boolean var5 = var3 > 12600L && var3 < 23400L;
         float var6 = this.f4038.m0264(!this.f4748.m0707(f3291) && !var5 ? 0.0F : 1.0F);
         if (!(var6 < 0.01F)) {
            float var7 = f2862.field_1773.method_32796();
            double var8 = Math.min((double)var7 * 0.9, (double)240.0F);
            class_243 var10 = C0327.m2165();
            float var11 = C0705.m2298();
            double var12 = this.f7546.m0946() ? (double)var3 / (double)24000.0F * Math.PI * (double)2.0F : (double)0.5F;
            float var14 = (float)Math.cos(var12);
            float var15 = (float)Math.sin(var12);
            float var16 = this.f0978.m2298() * var6;
            if (this.f5585.m0946()) {
               int var17 = this.f3810.m1886();
               if (var17 != this.f2329) {
                  this.m0751(var17);
               }

               float var18 = (float)var8 * 0.009F * this.f2190.m2298();

               for(int var19 = 0; var19 < var17; ++var19) {
                  float var20 = this.f1751[var19 * 3];
                  float var21 = this.f1751[var19 * 3 + 1];
                  float var22 = this.f1751[var19 * 3 + 2];
                  float var23 = var21 * var14 - var22 * var15;
                  float var24 = var21 * var15 + var22 * var14;
                  if (!(var23 < 0.0F)) {
                     float var25 = this.f7207.m0946() ? 0.5F + 0.5F * (float)Math.sin((double)(var11 * 2.0F + this.f0013[var19])) : 1.0F;
                     C0327.m1911(C0760.b, var10.field_1352 + (double)var20 * var8, var10.field_1351 + (double)var23 * var8, var10.field_1350 + (double)var24 * var8, var18, 0.0F, C0067.m0399(-1379585, var16 * var25 * 0.85F), true);
                  }
               }
            }

            int var26 = this.f7716.m1886();
            if (var26 != this.f2353) {
               this.m1117(var26);
            }

            for(int var27 = 0; var27 < var26; ++var27) {
               float var29 = this.f4871[var27];
               float var30 = this.f0780[var27];
               float var31 = this.f4835[var27];
               float var32 = var30 * var14 - var31 * var15;
               float var33 = var30 * var15 + var31 * var14;
               if (!(var32 < 0.02F)) {
                  this.m1995(var10, var8, var29, var32, var33, this.f7645[var27], this.f5325[var27], this.f3441[var27], var11, var16, var27);
               }
            }

            if (this.f2072.m0946()) {
               double var28 = C0705.m1166();
               if (var28 >= this.f4672) {
                  this.f4672 = var28 + (double)60.0F / (double)this.f5858.m2298() * (0.4 + this.f0628.nextDouble());
                  this.m0099();
               }

               this.m0629(var10, var8, var16);
            }

         }
      }
   }

   private void m1995(class_243 var1, double var2, float var4, float var5, float var6, int var7, float var8, float var9, float var10, float var11, int var12) {
      float[] var13 = m2911(var4, var5, var6);
      float[] var14 = new float[]{0.0F, 1.0F, 0.0F};
      float[] var15 = m2911(m1669(var13, var14));
      float[] var16 = m1669(var15, var13);
      double var17 = 0.16 * (double)this.f6080.m2298() * (double)var9;
      double var19 = Math.cos((double)var8);
      double var21 = Math.sin((double)var8);
      double[][] var23 = f6253[var7];
      double[][] var24 = new double[var23.length][3];

      for(int var25 = 0; var25 < var23.length; ++var25) {
         double var26 = var23[var25][0] * var19 - var23[var25][1] * var21;
         double var28 = var23[var25][0] * var21 + var23[var25][1] * var19;
         double var30 = (double)var13[0] + ((double)var15[0] * var26 + (double)var16[0] * var28) * var17;
         double var32 = (double)var13[1] + ((double)var15[1] * var26 + (double)var16[1] * var28) * var17;
         double var34 = (double)var13[2] + ((double)var15[2] * var26 + (double)var16[2] * var28) * var17;
         double var36 = Math.sqrt(var30 * var30 + var32 * var32 + var34 * var34);
         var24[var25][0] = var1.field_1352 + var30 / var36 * var2;
         var24[var25][1] = var1.field_1351 + var32 / var36 * var2;
         var24[var25][2] = var1.field_1350 + var34 / var36 * var2;
      }

      if (this.f1193.m0946()) {
         float var38 = this.f6420.m2298() * var11;

         for(int[] var29 : f0686[var7]) {
            int var45 = C0067.m0399(this.m2586(0.3F), var38 * 0.7F);
            C0327.m2274(new double[]{var24[var29[0]][0], var24[var29[1]][0]}, new double[]{var24[var29[0]][1], var24[var29[1]][1]}, new double[]{var24[var29[0]][2], var24[var29[1]][2]}, 2, new float[]{(float)(var2 * 0.0045), (float)(var2 * 0.0045)}, new int[]{var45, var45}, C0760.a);
         }
      }

      float var39 = (float)var2 * 0.017F * this.f2190.m2298();

      for(int var41 = 0; var41 < var24.length; ++var41) {
         float var42 = this.f7207.m0946() ? 0.6F + 0.4F * (float)Math.sin((double)var10 * (double)2.5F + (double)var12 + (double)var41) : 1.0F;
         int var44 = this.m2586((float)var41 / (float)var24.length);
         C0327.m1911(C0760.a, var24[var41][0], var24[var41][1], var24[var41][2], var39 * 2.4F, 0.0F, C0067.m0399(var44, var11 * var42 * 0.7F), true);
         C0327.m1911(C0760.l, var24[var41][0], var24[var41][1], var24[var41][2], var39, var10 * 0.3F, C0067.m0399(C0067.m0957(var44, -1, 0.5F), var11 * var42), true);
      }

   }

   private void m0099() {
      com_sakura_ROOT.modules.C0392 var1 = new com_sakura_ROOT.modules.C0392();
      double var2 = (double)0.25F + this.f0628.nextDouble() * 0.6;
      double var4 = Math.sqrt((double)1.0F - var2 * var2);
      double var6 = this.f0628.nextDouble() * Math.PI * (double)2.0F;
      var1.gYKvn39SP9UH = Math.cos(var6) * var4;
      var1.ixnFxTEEC7B7Lb29zTTvi5 = var2;
      var1.bjcr6YbGM3q7wbWumpWiY6 = Math.sin(var6) * var4;
      double var8 = this.f0628.nextDouble() * Math.PI * (double)2.0F;
      double[] var10 = m0094(m2374(new double[]{var1.gYKvn39SP9UH, var1.ixnFxTEEC7B7Lb29zTTvi5, var1.bjcr6YbGM3q7wbWumpWiY6}, new double[]{(double)0.0F, (double)1.0F, (double)0.0F}));
      double[] var11 = m2374(new double[]{var10[0], var10[1], var10[2]}, new double[]{var1.gYKvn39SP9UH, var1.ixnFxTEEC7B7Lb29zTTvi5, var1.bjcr6YbGM3q7wbWumpWiY6});
      double var12 = 1.6 + this.f0628.nextDouble();
      var1.mWzTC2hifBpUPyu6o6fS4JUQ = (var10[0] * Math.cos(var8) + var11[0] * Math.sin(var8)) * var12;
      var1.m2DQo8ZG5XF2r5DiBaBgXz = (var10[1] * Math.cos(var8) + var11[1] * Math.sin(var8)) * var12;
      var1.vGy63LmraFKGrA = (var10[2] * Math.cos(var8) + var11[2] * Math.sin(var8)) * var12;
      var1.fxYEWvJEEyLbvkfJHvqF = C0705.m1166();
      var1.gwJaRCrKYBrWj9YXYx8Rqs7d = 0.6 + this.f0628.nextDouble() * (double)0.5F;
      var1.NgQZA9R44tc3k3GeFoqN8XB = this.m2586(this.f0628.nextFloat());
      this.f0812.add(var1);

      while(this.f0812.size() > 20) {
         this.f0812.remove(0);
      }

   }

   private void m0629(class_243 var1, double var2, float var4) {
      double var5 = C0705.m1166();
      Iterator var7 = this.f0812.iterator();

      while(var7.hasNext()) {
         com_sakura_ROOT.modules.C0392 var8 = (com_sakura_ROOT.modules.C0392)var7.next();
         double var9 = var5 - var8.fxYEWvJEEyLbvkfJHvqF;
         float var11 = (float)(var9 / var8.gwJaRCrKYBrWj9YXYx8Rqs7d);
         if (var11 >= 1.0F) {
            var7.remove();
         } else {
            float var12 = (float)Math.sin((double)var11 * Math.PI);
            byte var13 = 8;
            double[] var14 = new double[var13];
            double[] var15 = new double[var13];
            double[] var16 = new double[var13];
            float[] var17 = new float[var13];
            int[] var18 = new int[var13];

            for(int var19 = 0; var19 < var13; ++var19) {
               double var20 = var9 - (double)var19 * 0.03;
               double var22 = var8.gYKvn39SP9UH + var8.mWzTC2hifBpUPyu6o6fS4JUQ * var20;
               double var24 = var8.ixnFxTEEC7B7Lb29zTTvi5 + var8.m2DQo8ZG5XF2r5DiBaBgXz * var20;
               double var26 = var8.bjcr6YbGM3q7wbWumpWiY6 + var8.vGy63LmraFKGrA * var20;
               double var28 = Math.sqrt(var22 * var22 + var24 * var24 + var26 * var26);
               var14[var19] = var1.field_1352 + var22 / var28 * var2;
               var15[var19] = var1.field_1351 + var24 / var28 * var2;
               var16[var19] = var1.field_1350 + var26 / var28 * var2;
               float var30 = 1.0F - (float)var19 / (float)var13;
               var17[var19] = (float)(var2 * 0.004 * (double)var30);
               var18[var19] = C0067.m0399(C0067.m0957(var8.NgQZA9R44tc3k3GeFoqN8XB, -1, var30 * 0.5F), var12 * var30 * var4);
            }

            C0327.m2274(var14, var15, var16, var13, var17, var18, C0760.a);
            double var31 = var1.field_1352 + var8.gYKvn39SP9UH * var2;
            double var21 = var1.field_1351 + var8.ixnFxTEEC7B7Lb29zTTvi5 * var2;
            double var23 = var1.field_1350 + var8.bjcr6YbGM3q7wbWumpWiY6 * var2;
            C0327.m1911(C0760.l, var31 + var8.mWzTC2hifBpUPyu6o6fS4JUQ * var9 / Math.sqrt(var8.gYKvn39SP9UH * var8.gYKvn39SP9UH + var8.ixnFxTEEC7B7Lb29zTTvi5 * var8.ixnFxTEEC7B7Lb29zTTvi5 + var8.bjcr6YbGM3q7wbWumpWiY6 * var8.bjcr6YbGM3q7wbWumpWiY6) * var2, var21, var23, (float)(var2 * 0.008), 0.0F, C0067.m0399(-1, var12 * var4), true);
         }
      }

   }

   private static float[] m2911(float... var0) {
      float var1 = (float)Math.sqrt((double)(var0[0] * var0[0] + var0[1] * var0[1] + var0[2] * var0[2]));
      return var1 < 1.0E-6F ? new float[]{0.0F, 1.0F, 0.0F} : new float[]{var0[0] / var1, var0[1] / var1, var0[2] / var1};
   }

   private static double[] m0094(double[] var0) {
      double var1 = Math.sqrt(var0[0] * var0[0] + var0[1] * var0[1] + var0[2] * var0[2]);
      return var1 < 1.0E-9 ? new double[]{(double)0.0F, (double)1.0F, (double)0.0F} : new double[]{var0[0] / var1, var0[1] / var1, var0[2] / var1};
   }

   private static float[] m1669(float[] var0, float[] var1) {
      return new float[]{var0[1] * var1[2] - var0[2] * var1[1], var0[2] * var1[0] - var0[0] * var1[2], var0[0] * var1[1] - var0[1] * var1[0]};
   }

   private static double[] m2374(double[] var0, double[] var1) {
      return new double[]{var0[1] * var1[2] - var0[2] * var1[1], var0[2] * var1[0] - var0[0] * var1[2], var0[0] * var1[1] - var0[1] * var1[0]};
   }

   static {
      f0513 = f6269[0];
      f0923 = f6269[1];
      f6483 = f6269[2];
      f1210 = f6269[3];
      f3701 = f6269[4];
      f0621 = f6269[5];
      f4778 = f6269[6];
      f0094 = f6269[7];
      f3735 = f6269[8];
      f8440 = f6269[9];
      f2485 = f6269[10];
      f7888 = f6269[11];
      f1672 = f6269[12];
      f3837 = f6269[13];
      f1504 = f6269[14];
      f5640 = f6269[15];
      f3679 = f6269[16];
      f3317 = f6269[17];
      f2101 = f6269[18];
      f4797 = f6269[19];
      f1103 = f6269[20];
      f2315 = f6269[21];
      f8254 = f6269[22];
      f8386 = new String[]{f0513, f0923, f6483, f1210, f3701, f0621, f4778, f0094, f3735, f8440, f2485, f7888, f1672, f3837, f1504, f5640, f3679, f3317, f2101, f4797, f1103, f2315, f8254};
      f6831 = f8386[0];
      f8118 = f8386[1];
      f4052 = f8386[2];
      f0186 = f8386[3];
      f6982 = f8386[4];
      f7622 = f8386[5];
      f0710 = f8386[6];
      f1932 = f8386[7];
      f4601 = f8386[8];
      f0677 = f8386[9];
      f8436 = f8386[10];
      f5187 = f8386[11];
      f5027 = f8386[12];
      f0840 = f8386[13];
      f1852 = f8386[14];
      f4215 = f8386[15];
      f3205 = f8386[16];
      f4369 = f8386[17];
      f5576 = f8386[18];
      f5961 = f8386[19];
      f0730 = f8386[20];
      f7982 = f8386[21];
      f3291 = f8386[22];
      f6253 = new double[][][]{{{-0.9, -0.3}, {-0.3, 0.4}, {0.3, -0.2}, {0.9, (double)0.5F}}, {{-0.8, (double)-0.5F}, {-0.4, 0.3}, {(double)0.0F, -0.4}, {0.4, 0.3}, {0.8, (double)-0.5F}}, {{(double)0.0F, 0.8}, {-0.7, 0.2}, {-0.4, -0.7}, {0.4, -0.7}, {0.7, 0.2}}, {{-0.6, 0.1}, {(double)0.0F, 0.7}, {0.6, 0.1}, {0.35, -0.6}, {-0.35, -0.6}}, {{-0.8, (double)0.0F}, {-0.2, (double)0.5F}, {0.2, -0.1}, {0.6, 0.6}, {0.9, -0.4}}, {{-0.7, -0.6}, {-0.7, 0.6}, {0.1, 0.2}, {0.7, 0.6}, {0.7, -0.6}}, {{(double)-0.5F, 0.7}, {(double)0.0F, (double)0.0F}, {(double)0.5F, 0.7}, {(double)0.0F, -0.8}}};
      f0686 = new int[][][]{{{0, 1}, {1, 2}, {2, 3}}, {{0, 1}, {1, 2}, {2, 3}, {3, 4}}, {{0, 1}, {1, 2}, {2, 3}, {3, 4}, {4, 0}}, {{0, 1}, {1, 2}, {2, 3}, {3, 4}, {4, 0}}, {{0, 1}, {1, 2}, {2, 3}, {3, 4}}, {{0, 1}, {1, 2}, {2, 3}, {3, 4}}, {{0, 1}, {2, 1}, {1, 3}}};
   }

   // $FF: synthetic method
   private static int m1684(int var0) {
      return var0 ^ -114923322;
   }

   // $FF: synthetic method
   private static int m2999(int var0) {
      return var0 ^ 1329174215;
   }

   // $FF: synthetic method
   private static int m0280(int var0) {
      return var0 ^ -1424009078;
   }
}
