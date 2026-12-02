package com.sakura.render;

import com.sakura.worldutil.C0737;
import com.sakura.internal.C0114;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class C0327 {
   private static final class_310 f7041;
   private static final com_sakura_ROOT.render.C0878 f8361;
   private static final com_sakura_ROOT.render.C0878 f2785;
   private static final com_sakura_ROOT.render.C0878 f2113;
   private static final com_sakura_ROOT.render.C0878 f5047;
   private static final com_sakura_ROOT.render.C0878 f3359;
   private static final com_sakura_ROOT.render.C0878 BDkwrkwhjqema;
   private static class_4597.class_4598 f1862;
   private static Matrix4f f2475;
   private static double f7390;
   private static double f2034;
   private static double f4983;
   private static final Vector3f f5274;
   private static final Vector3f f7925;
   private static final Vector3f f2660;
   private static class_4184 f0595;
   private static class_4587 f3308;
   private static final List f4416;
   private static final float[][] f5431;
   private static final int[][] f5698;
   private static final int[][] f5020;
   private static final float[][] f0166;
   private static final int[][] f5548;
   private static final int[][] f5029;
   private static final float[][] f1046;
   private static final int[][] f1107;
   private static final int[][] f5192;
   // $FF: synthetic field
   private static final String[] f2470;
   // $FF: synthetic field
   private static final String f5380;
   // $FF: synthetic field
   private static final String f5733;
   // $FF: synthetic field
   private static final String f2406;
   // $FF: synthetic field
   private static final String f5189;
   // $FF: synthetic field
   private static final String f2544;
   // $FF: synthetic field
   private static final String f2801;
   // $FF: synthetic field
   private static final String f1602;
   // $FF: synthetic field
   private static final String f6102;
   // $FF: synthetic field
   private static final String[] f2046 = C0114.m0686("9noXxJS30w5NFNBuyY5SEgY0roV8qTqXYaQKUpf2biU47QjnMRdS5V5DRJ7Xy621IRDW8lEYQhuqLKj36paUU72NRpQhMOgbQzjqCpO/WudDyjgi4y15FhRdjRfYvPNSH5eRijRPOqG9f7mzxeqZorlnx2QAz45TVrNloY1EWlCJNbQw0z2IegVNHFHb3em6mkyOGVXipThmFTW5diA344kZSqmbpsJ198nTcwZ6GVLKd5aQXr73s4X9EUKpBu/Re3xlu7wT5cj4HXJvKkp2hF8x92qRHvP5GOsbnHJb0qvXKXGuOfOx+RBHiVl6XFAm5/3ZvSrT1i2CbmGBWCIPsAILPQLF7MZOyISDYq9sZoVOGYdwr0ee2KsbWf1GBbgdjNpv7QchGKTMPObZ4YaekBzSGO94uHbkBhaquZpA6MbCTVNo+CtM7qRTVNyWMMlsK0tRvpbGJO3PJbo83d9g/jCmTLDDU9Eb4DtVq2aKo170U35H/w6N1zSe+yMqQbabX6qbA9c/QNfM+LoUGbVLYhHBsdocrdcdjpq0ZhCqOdCGe8s9ERNmcIj/YAbYjfpm3PLQ45He7ixouAh2cnG6H2HI8qmNxT9hSsFDju033QGU1EVc36Ls5WhSd6H+5KZMDvnP9QkB6eFefaYONmU7WP8y33mmQxHYAVLHOQYSS2HJu53azAbb88/8Qg/1w/yLnBgDwqk9Z6unn18M3QzgQkX+DMmThtKhNCkS6x12+QSlDDKLcffxHZ6pahx3c22YnjNsqJ1fNScDDtKVj+68bREXfmzZ2/0SfWPcSuiUpeH7Yr4cldllyUFZnrEENQcln8PTpLVUuFFih8IHlSjl3g==");
   // $FF: synthetic field
   private static final String f6494;
   // $FF: synthetic field
   private static final String f4571;
   // $FF: synthetic field
   private static final String f4177;
   // $FF: synthetic field
   private static final String f6464;
   // $FF: synthetic field
   private static final String f6996;
   // $FF: synthetic field
   private static final String f0276;
   // $FF: synthetic field
   private static final String f3587;
   // $FF: synthetic field
   private static final String f5649;

   private C0327() {
   }

   public static void m1285(WorldRenderContext var0) {
      f8361.m0792();
      f2785.m0792();
      f2113.m0792();
      f5047.m0792();
      f3359.m0792();
      BDkwrkwhjqema.m0792();
      f4416.clear();
      f1862 = null;
      if (var0 != null && var0.matrices() != null) {
         try {
            f0595 = f7041.field_1773 != null ? f7041.field_1773.method_19418() : null;
            if (f0595 == null) {
               return;
            }

            class_243 var1 = f0595.method_71156();
            f7390 = var1.field_1352;
            f2034 = var1.field_1351;
            f4983 = var1.field_1350;
            Quaternionf var2 = new Quaternionf(f0595.method_23767());
            var2.transform(f5274.set(1.0F, 0.0F, 0.0F));
            var2.transform(f7925.set(0.0F, 1.0F, 0.0F));
            var2.transform(f2660.set(0.0F, 0.0F, -1.0F));
            f2475 = new Matrix4f(var0.matrices().method_23760().method_23761());
            f3308 = var0.matrices();
            class_4597 var4 = var0.consumers();
            class_4597.class_4598 var10000;
            if (var4 instanceof class_4597.class_4598) {
               class_4597.class_4598 var3 = (class_4597.class_4598)var4;
               var10000 = var3;
            } else {
               var10000 = null;
            }

            f1862 = var10000;
         } catch (Throwable var5) {
            C0737.m0665(f5380, String.valueOf(var5).makeConcatWithConstants<invokedynamic>(String.valueOf(var5)));
            f1862 = null;
         }

      }
   }

   public static void m0792() {
      if (f1862 == null) {
         f4416.clear();
      } else {
         try {
            if (!f4416.isEmpty() && f3308 != null) {
               for(com_sakura_ROOT.render.C0168 var1 : f4416) {
                  f3308.method_22903();
                  f3308.method_22904(var1.m2402() - f7390, var1.m3112() - f2034, var1.m1166() - f4983);
                  if (var1.m2068() != null) {
                     f3308.method_22907(var1.m2068());
                  }

                  f3308.method_22905(var1.m2298(), var1.m2298(), var1.m2298());
                  f3308.method_46416(-0.5F, -0.5F, -0.5F);

                  try {
                     f7041.method_1541().method_3353(var1.m3298(), f3308, f1862, var1.m0800(), class_4608.field_21444);
                  } catch (RuntimeException var9) {
                  }

                  f3308.method_22909();
               }

               try {
                  f1862.method_22993();
               } catch (Throwable var8) {
                  C0737.m0665(f2406, String.valueOf(var8).makeConcatWithConstants<invokedynamic>(String.valueOf(var8)));
               }
            }

            m1307(f8361);
            m1307(f2785);
            m1307(BDkwrkwhjqema);
            m1307(f5047);
            m1307(f3359);
            m1307(f2113);
         } catch (Throwable var10) {
            C0737.m0665(f2544, String.valueOf(var10).makeConcatWithConstants<invokedynamic>(String.valueOf(var10)));
         } finally {
            f4416.clear();
         }

      }
   }

   private static void m1307(com_sakura_ROOT.render.C0878 var0) {
      try {
         var0.m3171();
      } catch (Throwable var4) {
         try {
            var0.m0792();
         } catch (Throwable var3) {
         }

         C0737.m0665(f1602, String.valueOf(var4).makeConcatWithConstants<invokedynamic>(String.valueOf(var4)));
      }

   }

   public static class_4184 m1262() {
      return f0595;
   }

   public static class_243 m2165() {
      return new class_243(f7390, f2034, f4983);
   }

   public static double m1797(double var0, double var2, double var4) {
      double var6 = var0 - f7390;
      double var8 = var2 - f2034;
      double var10 = var4 - f4983;
      return var6 * var6 + var8 * var8 + var10 * var10;
   }

   public static void m1911(C0760 var0, double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      if (var9 >>> 24 != 0 && !(var7 <= 0.0F)) {
         float var11 = (float)(var1 - f7390);
         float var12 = (float)(var3 - f2034);
         float var13 = (float)(var5 - f4983);
         float var14 = var7 * 0.5F;
         float var15 = (float)Math.cos((double)var8) * var14;
         float var16 = (float)Math.sin((double)var8) * var14;
         float var17 = f5274.x * var15 + f7925.x * var16;
         float var18 = f5274.y * var15 + f7925.y * var16;
         float var19 = f5274.z * var15 + f7925.z * var16;
         float var20 = -f5274.x * var16 + f7925.x * var15;
         float var21 = -f5274.y * var16 + f7925.y * var15;
         float var22 = -f5274.z * var16 + f7925.z * var15;
         com_sakura_ROOT.render.C0878 var23 = var10 ? f2113 : f5047;
         var23.m0266(var11 - var17 - var20, var12 - var18 - var21, var13 - var19 - var22, var0.m2568(), var0.m0385(), var9);
         var23.m0266(var11 + var17 - var20, var12 + var18 - var21, var13 + var19 - var22, var0.m0619(), var0.m0385(), var9);
         var23.m0266(var11 + var17 + var20, var12 + var18 + var21, var13 + var19 + var22, var0.m0619(), var0.m2654(), var9);
         var23.m0266(var11 - var17 + var20, var12 - var18 + var21, var13 - var19 + var22, var0.m2568(), var0.m2654(), var9);
      }
   }

   public static void m2879(C0760 var0, double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      if (var9 >>> 24 != 0 && !(var7 <= 0.0F)) {
         float var11 = (float)(var1 - f7390);
         float var12 = (float)(var3 - f2034);
         float var13 = (float)(var5 - f4983);
         float var14 = var7 * 0.5F;
         float var15 = (float)Math.cos((double)var8) * var14;
         float var16 = (float)Math.sin((double)var8) * var14;
         com_sakura_ROOT.render.C0878 var17 = var10 ? f2113 : f5047;
         var17.m0266(var11 - var15 + var16, var12, var13 - var16 - var15, var0.m2568(), var0.m2654(), var9);
         var17.m0266(var11 + var15 + var16, var12, var13 + var16 - var15, var0.m0619(), var0.m2654(), var9);
         var17.m0266(var11 + var15 - var16, var12, var13 + var16 + var15, var0.m0619(), var0.m0385(), var9);
         var17.m0266(var11 - var15 - var16, var12, var13 - var16 + var15, var0.m2568(), var0.m0385(), var9);
      }
   }

   public static void m0949(C0760 var0, double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15, double var17, double var19, double var21, double var23, int var25, boolean var26) {
      if (var25 >>> 24 != 0) {
         com_sakura_ROOT.render.C0878 var27 = var26 ? f2113 : f5047;
         var27.m0266((float)(var1 - f7390), (float)(var3 - f2034), (float)(var5 - f4983), var0.m2568(), var0.m2654(), var25);
         var27.m0266((float)(var7 - f7390), (float)(var9 - f2034), (float)(var11 - f4983), var0.m0619(), var0.m2654(), var25);
         var27.m0266((float)(var13 - f7390), (float)(var15 - f2034), (float)(var17 - f4983), var0.m0619(), var0.m0385(), var25);
         var27.m0266((float)(var19 - f7390), (float)(var21 - f2034), (float)(var23 - f4983), var0.m2568(), var0.m0385(), var25);
      }
   }

   public static void m2274(double[] var0, double[] var1, double[] var2, int var3, float[] var4, int[] var5, C0760 var6) {
      if (var3 >= 2) {
         float var7 = (var6.m2654() + var6.m0385()) * 0.5F;
         float var8 = var6.m2568();
         float var9 = var6.m0619();
         float[] var10 = new float[var3];
         float[] var11 = new float[var3];
         float[] var12 = new float[var3];

         for(int var13 = 0; var13 < var3; ++var13) {
            int var14 = Math.max(0, var13 - 1);
            int var15 = Math.min(var3 - 1, var13 + 1);
            double var16 = var0[var15] - var0[var14];
            double var18 = var1[var15] - var1[var14];
            double var20 = var2[var15] - var2[var14];
            double var22 = var0[var13] - f7390;
            double var24 = var1[var13] - f2034;
            double var26 = var2[var13] - f4983;
            double var28 = var18 * var26 - var20 * var24;
            double var30 = var20 * var22 - var16 * var26;
            double var32 = var16 * var24 - var18 * var22;
            double var34 = Math.sqrt(var28 * var28 + var30 * var30 + var32 * var32);
            if (var34 < 1.0E-7) {
               var28 = (double)f5274.x;
               var30 = (double)f5274.y;
               var32 = (double)f5274.z;
               var34 = (double)1.0F;
            }

            double var36 = (double)var4[var13] * (double)0.5F / var34;
            var10[var13] = (float)(var28 * var36);
            var11[var13] = (float)(var30 * var36);
            var12[var13] = (float)(var32 * var36);
         }

         for(int var38 = 0; var38 < var3 - 1; ++var38) {
            int var39 = var5[var38];
            int var40 = var5[var38 + 1];
            if ((var39 | var40) >>> 24 != 0) {
               float var41 = (float)(var0[var38] - f7390);
               float var17 = (float)(var1[var38] - f2034);
               float var42 = (float)(var2[var38] - f4983);
               float var19 = (float)(var0[var38 + 1] - f7390);
               float var43 = (float)(var1[var38 + 1] - f2034);
               float var21 = (float)(var2[var38 + 1] - f4983);
               f2113.m0266(var41 - var10[var38], var17 - var11[var38], var42 - var12[var38], var8, var7, var39);
               f2113.m0266(var41 + var10[var38], var17 + var11[var38], var42 + var12[var38], var9, var7, var39);
               f2113.m0266(var19 + var10[var38 + 1], var43 + var11[var38 + 1], var21 + var12[var38 + 1], var9, var7, var40);
               f2113.m0266(var19 - var10[var38 + 1], var43 - var11[var38 + 1], var21 - var12[var38 + 1], var8, var7, var40);
            }
         }

      }
   }

   public static void m2492(double var0, double var2, double var4, double var6, double var8, double var10, float var12, int var13) {
      if (var13 >>> 24 != 0) {
         double var14 = var6 - var0;
         double var16 = var8 - var2;
         double var18 = var10 - var4;
         double var20 = (var0 + var6) * (double)0.5F - f7390;
         double var22 = (var2 + var8) * (double)0.5F - f2034;
         double var24 = (var4 + var10) * (double)0.5F - f4983;
         double var26 = var16 * var24 - var18 * var22;
         double var28 = var18 * var20 - var14 * var24;
         double var30 = var14 * var22 - var16 * var20;
         double var32 = Math.sqrt(var26 * var26 + var28 * var28 + var30 * var30);
         if (!(var32 < 1.0E-7)) {
            double var34 = (double)var12 * (double)0.5F / var32;
            float var36 = (float)(var26 * var34);
            float var37 = (float)(var28 * var34);
            float var38 = (float)(var30 * var34);
            C0760 var39 = C0760.b;
            float var40 = (var39.m2654() + var39.m0385()) * 0.5F;
            float var41 = (float)(var0 - f7390);
            float var42 = (float)(var2 - f2034);
            float var43 = (float)(var4 - f4983);
            float var44 = (float)(var6 - f7390);
            float var45 = (float)(var8 - f2034);
            float var46 = (float)(var10 - f4983);
            f2113.m0266(var41 - var36, var42 - var37, var43 - var38, var39.m2568(), var40, var13);
            f2113.m0266(var41 + var36, var42 + var37, var43 + var38, var39.m0619(), var40, var13);
            f2113.m0266(var44 + var36, var45 + var37, var46 + var38, var39.m0619(), var40, var13);
            f2113.m0266(var44 - var36, var45 - var37, var46 - var38, var39.m2568(), var40, var13);
         }
      }
   }

   public static void m0090(double var0, double var2, double var4, float var6, float var7, int var8, C0760 var9, float var10) {
      if (var8 >>> 24 != 0 && !(var6 <= 0.0F)) {
         byte var11 = 72;
         float var12 = (var9.m2654() + var9.m0385()) * 0.5F;
         float var13 = Math.max(0.001F, var6 - var7 * 0.5F);
         float var14 = var6 + var7 * 0.5F;
         float var15 = (float)(var2 - f2034);

         for(int var16 = 0; var16 < var11; ++var16) {
            double var17 = (double)var10 + (double)var16 * Math.PI * (double)2.0F / (double)var11;
            double var19 = (double)var10 + (double)(var16 + 1) * Math.PI * (double)2.0F / (double)var11;
            float var21 = (float)Math.cos(var17);
            float var22 = (float)Math.sin(var17);
            float var23 = (float)Math.cos(var19);
            float var24 = (float)Math.sin(var19);
            float var25 = (float)(var0 - f7390);
            float var26 = (float)(var4 - f4983);
            f2113.m0266(var25 + var21 * var13, var15, var26 + var22 * var13, var9.m2568(), var12, var8);
            f2113.m0266(var25 + var21 * var14, var15, var26 + var22 * var14, var9.m0619(), var12, var8);
            f2113.m0266(var25 + var23 * var14, var15, var26 + var24 * var14, var9.m0619(), var12, var8);
            f2113.m0266(var25 + var23 * var13, var15, var26 + var24 * var13, var9.m2568(), var12, var8);
         }

      }
   }

   public static void m2820(double var0, double var2, double var4, double var6, double var8, double var10, int var12, int var13, int var14, float var15) {
      int var16 = com_sakura_ROOT.render.C0649.m0399(var13, 0.35F);
      m0029(var0, var8, var4, var12, var6, var8, var4, var12, var6, var8, var10, var12, var0, var8, var10, var12, false);
      m0029(var0, var2, var4, var16, var6, var2, var4, var16, var6, var8, var4, var13, var0, var8, var4, var13, false);
      m0029(var0, var2, var10, var16, var6, var2, var10, var16, var6, var8, var10, var13, var0, var8, var10, var13, false);
      m0029(var0, var2, var4, var16, var0, var2, var10, var16, var0, var8, var10, var13, var0, var8, var4, var13, false);
      m0029(var6, var2, var4, var16, var6, var2, var10, var16, var6, var8, var10, var13, var6, var8, var4, var13, false);
      if (var14 >>> 24 != 0) {
         int var17 = com_sakura_ROOT.render.C0649.m0399(var14, 0.4F);
         m2492(var0, var8, var4, var6, var8, var4, var15, var14);
         m2492(var6, var8, var4, var6, var8, var10, var15, var14);
         m2492(var6, var8, var10, var0, var8, var10, var15, var14);
         m2492(var0, var8, var10, var0, var8, var4, var15, var14);
         m2492(var0, var2, var4, var0, var8, var4, var15, var17);
         m2492(var6, var2, var4, var6, var8, var4, var15, var17);
         m2492(var6, var2, var10, var6, var8, var10, var15, var17);
         m2492(var0, var2, var10, var0, var8, var10, var15, var17);
      }
   }

   public static void BNTrkfYYJnCJ(com_sakura_ROOT.render.C0354 var0, double var1, double var3, double var5, float var7, Quaternionf var8, int var9, int var10, float var11) {
      float[][] var10000;
      switch (var0.ordinal()) {
         case 0 -> var10000 = f5431;
         case 1 -> var10000 = f0166;
         case 2 -> var10000 = f1046;
         default -> throw new MatchException((String)null, (Throwable)null);
      }

      float[][] var12 = var10000;
      int[][] var29;
      switch (var0.ordinal()) {
         case 0 -> var29 = f5698;
         case 1 -> var29 = f5548;
         case 2 -> var29 = f1107;
         default -> throw new MatchException((String)null, (Throwable)null);
      }

      int[][] var13 = var29;
      switch (var0.ordinal()) {
         case 0 -> var29 = f5020;
         case 1 -> var29 = f5029;
         case 2 -> var29 = f5192;
         default -> throw new MatchException((String)null, (Throwable)null);
      }

      int[][] var14 = var29;
      float var15 = var7 * (var0 == com_sakura_ROOT.render.C0354.a ? 0.5F : 0.45F);
      double[] var16 = new double[var12.length];
      double[] var17 = new double[var12.length];
      double[] var18 = new double[var12.length];
      Vector3f var19 = new Vector3f();

      for(int var20 = 0; var20 < var12.length; ++var20) {
         var8.transform(var19.set(var12[var20][0] * var15, var12[var20][1] * var15, var12[var20][2] * var15));
         var16[var20] = var1 + (double)var19.x;
         var17[var20] = var3 + (double)var19.y;
         var18[var20] = var5 + (double)var19.z;
      }

      if (var9 >>> 24 != 0) {
         for(int[] var23 : var13) {
            m0029(var16[var23[0]], var17[var23[0]], var18[var23[0]], var9, var16[var23[1]], var17[var23[1]], var18[var23[1]], var9, var16[var23[2]], var17[var23[2]], var18[var23[2]], var9, var16[var23[3]], var17[var23[3]], var18[var23[3]], var9, false);
         }
      }

      for(int[] var28 : var14) {
         m2492(var16[var28[0]], var17[var28[0]], var18[var28[0]], var16[var28[1]], var17[var28[1]], var18[var28[1]], var11, var10);
      }

   }

   public static void m2833(class_2680 var0, double var1, double var3, double var5, float var7, Quaternionf var8, int var9) {
      if (var0 != null && !(var7 <= 0.01F)) {
         f4416.add(new com_sakura_ROOT.render.C0168(var0, var1, var3, var5, var7, var8 == null ? null : new Quaternionf(var8), var9));
      }
   }

   public static void m0029(double var0, double var2, double var4, int var6, double var7, double var9, double var11, int var13, double var14, double var16, double var18, int var20, double var21, double var23, double var25, int var27, boolean var28) {
      if ((var6 | var13 | var20 | var27) >>> 24 != 0) {
         com_sakura_ROOT.render.C0878 var29 = var28 ? f3359 : BDkwrkwhjqema;
         var29.m2869((float)(var0 - f7390), (float)(var2 - f2034), (float)(var4 - f4983), var6);
         var29.m2869((float)(var7 - f7390), (float)(var9 - f2034), (float)(var11 - f4983), var13);
         var29.m2869((float)(var14 - f7390), (float)(var16 - f2034), (float)(var18 - f4983), var20);
         var29.m2869((float)(var21 - f7390), (float)(var23 - f2034), (float)(var25 - f4983), var27);
      }
   }

   public static void m2116(float var0, float var1, float var2, int var3, int var4) {
      byte var5 = 48;

      for(int var6 = 0; var6 < var5; ++var6) {
         double var7 = (double)var6 * Math.PI * (double)2.0F / (double)var5;
         double var9 = (double)(var6 + 1) * Math.PI * (double)2.0F / (double)var5;
         float var11 = (float)Math.cos(var7) * var0;
         float var12 = (float)Math.sin(var7) * var0;
         float var13 = (float)Math.cos(var9) * var0;
         float var14 = (float)Math.sin(var9) * var0;
         f8361.m2869(var11, var1, var12, var3);
         f8361.m2869(var13, var1, var14, var3);
         f8361.m2869(var13, var2, var14, var4);
         f8361.m2869(var11, var2, var12, var4);
         f8361.m2869(var11, var2, var12, var4);
         f8361.m2869(var13, var2, var14, var4);
         f8361.m2869(0.0F, var2 + var0 * 0.2F, 0.0F, var4);
         f8361.m2869(0.0F, var2 + var0 * 0.2F, 0.0F, var4);
      }

   }

   public static void m0650(float var0, float[] var1, int[] var2) {
      byte var3 = 48;
      int var4 = var1.length - 1;

      for(int var5 = 0; var5 < var3; ++var5) {
         double var6 = (double)var5 * Math.PI * (double)2.0F / (double)var3;
         double var8 = (double)(var5 + 1) * Math.PI * (double)2.0F / (double)var3;
         float var10 = (float)Math.cos(var6) * var0;
         float var11 = (float)Math.sin(var6) * var0;
         float var12 = (float)Math.cos(var8) * var0;
         float var13 = (float)Math.sin(var8) * var0;

         for(int var14 = 0; var14 < var4; ++var14) {
            f8361.m2869(var10, var1[var14], var11, var2[var14]);
            f8361.m2869(var12, var1[var14], var13, var2[var14]);
            f8361.m2869(var12, var1[var14 + 1], var13, var2[var14 + 1]);
            f8361.m2869(var10, var1[var14 + 1], var11, var2[var14 + 1]);
         }

         f8361.m2869(var10, var1[var4], var11, var2[var4]);
         f8361.m2869(var12, var1[var4], var13, var2[var4]);
         f8361.m2869(0.0F, var1[var4] + var0 * 0.25F, 0.0F, var2[var4]);
         f8361.m2869(0.0F, var1[var4] + var0 * 0.25F, 0.0F, var2[var4]);
      }

   }

   public static void m1625(float var0, float var1, float var2, int var3, float var4, float var5, float var6, int[] var7, int[] var8, float var9) {
      for(int var10 = 0; var10 < var3; ++var10) {
         double var11 = (double)var10 * Math.PI * (double)2.0F / (double)var3;
         double var13 = (double)(var10 + 1) * Math.PI * (double)2.0F / (double)var3;
         float var15 = (float)Math.cos(var11) * var0;
         float var16 = (float)Math.sin(var11) * var0;
         float var17 = (float)Math.cos(var13) * var0;
         float var18 = (float)Math.sin(var13) * var0;
         float var19 = (float)var10 / (float)var3 * var4 + var5;
         float var20 = (float)(var10 + 1) / (float)var3 * var4 + var5;
         float var21 = (float)Math.sin(var11 * (double)3.0F + (double)var9 * 0.35) * var6;
         float var22 = (float)Math.sin(var13 * (double)3.0F + (double)var9 * 0.35) * var6;
         f2785.m0266(var15, var1, var16, var19, 1.0F, var7[var10]);
         f2785.m0266(var17, var1, var18, var20, 1.0F, var7[var10 + 1]);
         f2785.m0266(var17, var2, var18, var20 + var22, 0.0F, var8[var10 + 1]);
         f2785.m0266(var15, var2, var16, var19 + var21, 0.0F, var8[var10]);
      }

   }

   static {
      f6494 = f2046[0];
      f4571 = f2046[1];
      f4177 = f2046[2];
      f6464 = f2046[3];
      f6996 = f2046[4];
      f0276 = f2046[5];
      f3587 = f2046[6];
      f5649 = f2046[7];
      f2470 = new String[]{f6494, f4571, f4177, f6464, f6996, f0276, f3587, f5649};
      f5380 = f2470[0];
      f5733 = f2470[1];
      f2406 = f2470[2];
      f5189 = f2470[3];
      f2544 = f2470[4];
      f2801 = f2470[5];
      f1602 = f2470[6];
      f6102 = f2470[7];
      f7041 = class_310.method_1551();
      f8361 = new com_sakura_ROOT.render.C0878(C0193.f6496, false);
      f2785 = new com_sakura_ROOT.render.C0878(C0193.f5158, true);
      f2113 = new com_sakura_ROOT.render.C0878(C0193.f2899, true);
      f5047 = new com_sakura_ROOT.render.C0878(C0193.f0690, true);
      f3359 = new com_sakura_ROOT.render.C0878(C0193.f2261, false);
      BDkwrkwhjqema = new com_sakura_ROOT.render.C0878(C0193.f6496, false);
      f2475 = new Matrix4f();
      f5274 = new Vector3f();
      f7925 = new Vector3f();
      f2660 = new Vector3f();
      f4416 = new ArrayList();
      f5431 = new float[][]{{-1.0F, -1.0F, -1.0F}, {1.0F, -1.0F, -1.0F}, {1.0F, 1.0F, -1.0F}, {-1.0F, 1.0F, -1.0F}, {-1.0F, -1.0F, 1.0F}, {1.0F, -1.0F, 1.0F}, {1.0F, 1.0F, 1.0F}, {-1.0F, 1.0F, 1.0F}};
      f5698 = new int[][]{{0, 1, 2, 3}, {4, 5, 6, 7}, {0, 1, 5, 4}, {2, 3, 7, 6}, {1, 2, 6, 5}, {0, 3, 7, 4}};
      f5020 = new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 0}, {4, 5}, {5, 6}, {6, 7}, {7, 4}, {0, 4}, {1, 5}, {2, 6}, {3, 7}};
      f0166 = new float[][]{{1.0F, 1.0F, 1.0F}, {1.0F, -1.0F, -1.0F}, {-1.0F, 1.0F, -1.0F}, {-1.0F, -1.0F, 1.0F}};
      f5548 = new int[][]{{0, 1, 2, 2}, {0, 1, 3, 3}, {0, 2, 3, 3}, {1, 2, 3, 3}};
      f5029 = new int[][]{{0, 1}, {0, 2}, {0, 3}, {1, 2}, {1, 3}, {2, 3}};
      f1046 = new float[][]{{1.0F, 0.0F, 0.0F}, {-1.0F, 0.0F, 0.0F}, {0.0F, 1.3F, 0.0F}, {0.0F, -1.3F, 0.0F}, {0.0F, 0.0F, 1.0F}, {0.0F, 0.0F, -1.0F}};
      f1107 = new int[][]{{2, 0, 4, 4}, {2, 4, 1, 1}, {2, 1, 5, 5}, {2, 5, 0, 0}, {3, 0, 4, 4}, {3, 4, 1, 1}, {3, 1, 5, 5}, {3, 5, 0, 0}};
      f5192 = new int[][]{{2, 0}, {2, 1}, {2, 4}, {2, 5}, {3, 0}, {3, 1}, {3, 4}, {3, 5}, {0, 4}, {4, 1}, {1, 5}, {5, 0}};
   }

   // $FF: synthetic method
   private static CallSite m0293(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f2470[var3] + var4;
   }
}
