package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.internal.C0544;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.Iterator;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1657;
import net.minecraft.class_243;

public class C0797 extends C0152 {
   private final C1004 f0921;
   private final C1004 f7898;
   private final C0918 f8378;
   private final C0918 f3320;
   private final C0918 f7887;
   private final C0918 f1705;
   private final C0365 f3403;
   private final C0365 f5040;
   private final C0918 f3716;
   private final C0365 f1812;
   private final C0702 f7404;
   // $FF: synthetic field
   private static final String[] f0598;
   // $FF: synthetic field
   private static final String f3294;
   // $FF: synthetic field
   private static final String f5246;
   // $FF: synthetic field
   private static final String f3605;
   // $FF: synthetic field
   private static final String f6185;
   // $FF: synthetic field
   private static final String f1481;
   // $FF: synthetic field
   private static final String f7218;
   // $FF: synthetic field
   private static final String f4371;
   // $FF: synthetic field
   private static final String f4867;
   // $FF: synthetic field
   private static final String f5837;
   // $FF: synthetic field
   private static final String f3134;
   // $FF: synthetic field
   private static final String f6855;
   // $FF: synthetic field
   private static final String f1778;
   // $FF: synthetic field
   private static final String f7593;
   // $FF: synthetic field
   private static final String f4667;
   // $FF: synthetic field
   private static final String f4948;
   // $FF: synthetic field
   private static final String f2364;
   // $FF: synthetic field
   private static final String f5019;
   // $FF: synthetic field
   private static final String f5273;
   // $FF: synthetic field
   private static final String f6716;
   // $FF: synthetic field
   private static final String f6958;
   // $FF: synthetic field
   private static final String f5995;
   // $FF: synthetic field
   private static final String f5947;
   // $FF: synthetic field
   private static final int f6058 = 1642043190;
   // $FF: synthetic field
   private static final int f1150 = -143406756;
   // $FF: synthetic field
   private static final String[] f3244 = C0544.m1476("JiMeiUJoo6jMbHX7XHKDR4Zq070RsQ5dEaM6kZ/ynQm1IXdBFrAPLYDqbFsA3e6CfP8HDlK9w6RWh2uTXE4aRFeWnXLZEK+uB1X5weM8QsVBbZ7ZfPfaAcIq8jYc1QhG2tZmIulaAKwjA53TP+1GJ9R3zq4lGPTOlNWZtqPAGJcaEd7kEiN7Y2AGBb7DHbRS/6sBexmGXf6GSkHbAoiG61Ti0C+xb/foeddENVAKNLqfAG8pPNpqpFBqGfcvHWZiBIbRNFsCTM6xTiRpa3S9mFEpgVZTJlbXo6F0x+h94Bmymxsv8nnHTqc+cktePV88b/9M8ArCR/g6FSGLrjbWX/szZo8BPX6N5xOazTJ7KuZ3xHN7UeN4bfPikl/st3/7RwSvl5LKSSVsh5+QSkvsxdOVFnsTTUBcWiQ2amajK7JhzNZ8RpGTiT2pEEDGyF86y1fRxGc0mgFSmegtTEJL9mlx5MDndFefXQ5brc61CKB7TnUIv3gw7tSP1/gzAfP+IJ0jjG+FnO1xBFVheNnZXkOIPMyzhZn0DRPcVrEhZxMDMJ0ffdFikDb7xNL5/ixl94AY2UPEGhFlkHCMKZ4p3Ep5uS6p6A==");
   // $FF: synthetic field
   private static final String f6845;
   // $FF: synthetic field
   private static final String f5418;
   // $FF: synthetic field
   private static final String f1571;
   // $FF: synthetic field
   private static final String f3799;
   // $FF: synthetic field
   private static final String f5526;
   // $FF: synthetic field
   private static final String f0988;
   // $FF: synthetic field
   private static final String f2726;
   // $FF: synthetic field
   private static final String f6800;
   // $FF: synthetic field
   private static final String f2013;
   // $FF: synthetic field
   private static final String f5725;
   // $FF: synthetic field
   private static final String f0653;
   // $FF: synthetic field
   private static final String f0368;
   // $FF: synthetic field
   private static final String f3847;
   // $FF: synthetic field
   private static final String f2180;
   // $FF: synthetic field
   private static final String f1187;
   // $FF: synthetic field
   private static final String f0477;
   // $FF: synthetic field
   private static final String f1457;
   // $FF: synthetic field
   private static final String f5408;
   // $FF: synthetic field
   private static final String f4106;
   // $FF: synthetic field
   private static final String f6295;
   // $FF: synthetic field
   private static final String f2177;
   // $FF: synthetic field
   private static final String f0173;

   public C0797() {
      super(f3294, f5246, C0418.a, C0574.B);
      this.f0921 = (C1004)this.m1867(new C1004(f3605, f6185, new String[]{f6185, f1481, f7218, f4371, f4867, f5837}));
      this.f7898 = (C1004)this.m1867(new C1004(f3134, f6855, new String[]{f6855, f1778}));
      this.f8378 = (C0918)this.m1867(new C0918(f7593, 0.72, 0.3, (double)1.5F, 0.02));
      this.f3320 = (C0918)this.m1867(new C0918(f4667, 0.3, 0.05, 0.8, 0.05));
      this.f7887 = (C0918)this.m1867(new C0918(f4948, 0.35, (double)0.0F, 1.2, 0.02));
      this.f1705 = (C0918)this.m1867(new C0918(f2364, 0.3, (double)0.0F, (double)4.0F, 0.05, f5019));
      this.f3403 = (C0365)this.m1867(new C0365(f5273, true));
      this.f5040 = (C0365)this.m1867(new C0365(f6716, true));
      this.f3716 = (C0918)this.m1867(new C0918(f6958, 0.9, 0.1, (double)1.0F, 0.05));
      this.f1812 = (C0365)this.m1867(new C0365(f5995, true));
      this.f7404 = (C0702)this.m1867(new C0702(f5947, -4608513, true));
      this.f3320.m1426(() -> this.f0921.m0707(f6185) || this.f0921.m0707(f7218));
      this.f7887.m1426(() -> !this.f0921.m0707(f6185));
   }

   public String m1624() {
      return (String)this.f0921.m1445();
   }

   public void m0925(WorldRenderContext var1, float var2) {
      if (f2862.field_1687 != null) {
         Iterator var3 = f2862.field_1687.method_18456().iterator();

         while(true) {
            class_1657 var4;
            while(true) {
               if (!var3.hasNext()) {
                  return;
               }

               var4 = (class_1657)var3.next();
               if (var4 == f2862.field_1724) {
                  if (f2862.field_1690.method_31044().method_31034()) {
                     continue;
                  }
                  break;
               } else if (this.f1812.m0946() && !var4.method_5767() && !(var4.method_5858(f2862.field_1724) > (double)4096.0F)) {
                  break;
               }
            }

            class_243 var5 = var4.method_30950(var2);
            double var6 = var5.field_1351 + (double)var4.method_17682() + (var4.method_18276() ? (double)0.0F : 0.02);
            double var8 = var6 + (double)this.f7887.m2298() + (this.f3403.m0946() ? Math.sin(C0705.m1166() * 2.2) * 0.04 : (double)0.0F);
            String var10 = (String)this.f0921.m1445();
            byte var11 = -1;
            switch (var10.hashCode()) {
               case 2076577:
                  if (var10.equals(f7218)) {
                     var11 = 1;
                  }
                  break;
               case 2241628:
                  if (var10.equals(f1481)) {
                     var11 = 0;
                  }
                  break;
               case 65382551:
                  if (var10.equals(f4371)) {
                     var11 = 2;
                  }
                  break;
               case 76451882:
                  if (var10.equals(f5837)) {
                     var11 = 4;
                  }
                  break;
               case 912115864:
                  if (var10.equals(f4867)) {
                     var11 = 3;
                  }
            }

            switch (var11) {
               case 0:
                  this.m0559(var5.field_1352, var8, var5.field_1350);
                  break;
               case 1:
                  this.m1481(var5.field_1352, var6, var5.field_1350);
                  this.m0559(var5.field_1352, var8, var5.field_1350);
                  break;
               case 2:
                  this.m2932(var5.field_1352, var6 + 0.02, var5.field_1350);
                  break;
               case 3:
                  for(int var12 = 0; var12 < 3; ++var12) {
                     this.m0559(var5.field_1352, var6 + (double)this.f7887.m2298() * 0.4 + (double)var12 * 0.14, var5.field_1350);
                  }
                  break;
               case 4:
                  this.m3364(var5.field_1352, var6 + (double)this.f7887.m2298() * (double)0.5F, var5.field_1350);
                  break;
               default:
                  this.m1481(var5.field_1352, var6, var5.field_1350);
            }
         }
      }
   }

   private void m1481(double var1, double var3, double var5) {
      byte var7 = 48;
      double var8 = (Double)this.f8378.m1445();
      double var10 = var3 + (Double)this.f3320.m1445();
      float var12 = this.f3716.m2298();
      boolean var13 = this.f7898.m0707(f6855);
      float var14 = C0705.m2298() * this.f1705.m2298();
      int var15 = this.f7404.m2586(0.0F);

      for(int var16 = 0; var16 < var7; ++var16) {
         double var17 = (double)var16 / (double)var7 * Math.PI * (double)2.0F + (double)var14;
         double var19 = (double)(var16 + 1) / (double)var7 * Math.PI * (double)2.0F + (double)var14;
         int var21 = var13 ? var15 : this.f7404.m2586((float)var16 / (float)var7);
         int var22 = var13 ? var15 : this.f7404.m2586((float)(var16 + 1) / (float)var7);
         double var23 = var1 + Math.cos(var17) * var8;
         double var25 = var5 + Math.sin(var17) * var8;
         double var27 = var1 + Math.cos(var19) * var8;
         double var29 = var5 + Math.sin(var19) * var8;
         float var31 = 0.85F + 0.15F * (float)Math.cos(var17 - 0.8);
         int var32 = C0067.m0399(C0067.m1330(var21, 0.18F), var12);
         int var33 = C0067.m0399(C0067.m2333(var21, 0.22F * (1.0F - var31) + 0.08F), var12);
         int var34 = C0067.m0399(C0067.m2333(var22, 0.22F * (1.0F - var31) + 0.08F), var12);
         C0327.m0029(var1, var10, var5, var32, var23, var3, var25, var33, var27, var3, var29, var34, var1, var10, var5, var32, false);
      }

   }

   private void m0559(double var1, double var3, double var5) {
      float var7 = this.f8378.m2298() * 0.55F;
      int var8 = this.f7404.m2586(0.0F);
      if (this.f5040.m0946()) {
         C0327.m0090(var1, var3, var5, var7, 0.45F, C0067.m0399(var8, 0.6F * this.f3716.m2298()), C0760.a, C0705.m2298() * this.f1705.m2298());
      }

      C0327.m0090(var1, var3, var5, var7, 0.14F, C0067.m0399(C0067.m0957(var8, -1, 0.55F), this.f3716.m2298()), C0760.b, C0705.m2298() * this.f1705.m2298());
   }

   private void m2932(double var1, double var3, double var5) {
      float var7 = this.f8378.m2298() * 0.5F;
      float var8 = this.f3716.m2298();
      int var9 = this.f7404.m2586(0.0F);
      int var10 = C0067.m0957(var9, -1, 0.5F);
      byte var11 = 8;
      float var12 = C0705.m2298() * this.f1705.m2298();
      C0327.m0090(var1, var3, var5, var7, 0.1F, C0067.m0399(var9, var8), C0760.b, 0.0F);

      for(int var13 = 0; var13 < var11; ++var13) {
         double var14 = (double)var12 + (double)var13 * Math.PI * (double)2.0F / (double)var11;
         double var16 = var1 + Math.cos(var14) * (double)var7;
         double var18 = var5 + Math.sin(var14) * (double)var7;
         double var20 = (var13 % 2 == 0 ? 0.28 : 0.16) * (double)this.f8378.m2298();
         double var22 = var1 + Math.cos(var14 - 0.18) * (double)var7;
         double var24 = var5 + Math.sin(var14 - 0.18) * (double)var7;
         double var26 = var1 + Math.cos(var14 + 0.18) * (double)var7;
         double var28 = var5 + Math.sin(var14 + 0.18) * (double)var7;
         int var30 = C0067.m0399(var9, var8);
         C0327.m0029(var22, var3, var24, var30, var26, var3, var28, var30, var16, var3 + var20, var18, C0067.m0399(var10, var8), var16, var3 + var20, var18, C0067.m0399(var10, var8), false);
         if (var13 % 2 == 0 && this.f5040.m0946()) {
            C0327.m1911(C0760.l, var16, var3 + var20, var18, 0.14F * this.f8378.m2298(), 0.0F, C0067.m0399(var10, var8), true);
         }
      }

   }

   private void m3364(double var1, double var3, double var5) {
      float var7 = this.f8378.m2298() * 0.6F;
      float var8 = this.f3716.m2298();
      int var9 = this.f7404.m2586(0.0F);
      float var10 = C0705.m2298() * this.f1705.m2298();
      byte var11 = 5;

      for(int var12 = 0; var12 < var11; ++var12) {
         double var13 = (double)var10 + (double)var12 * Math.PI * (double)2.0F / (double)var11;
         double var15 = var1 + Math.cos(var13) * (double)var7;
         double var17 = var5 + Math.sin(var13) * (double)var7 * 0.4;
         double var19 = var3 + Math.sin(var13) * (double)var7 * 0.35;
         int var21 = this.f7404.m2586((float)var12 / (float)var11 * 0.5F);
         if (this.f5040.m0946()) {
            C0327.m1911(C0760.a, var15, var19, var17, 0.3F * this.f8378.m2298(), 0.0F, C0067.m0399(var21, var8 * 0.5F), true);
         }

         C0327.m1911(C0760.b, var15, var19, var17, 0.13F * this.f8378.m2298(), 0.0F, C0067.m0399(C0067.m0957(var21, -1, 0.4F), var8), true);
      }

   }

   static {
      f6845 = f3244[0];
      f5418 = f3244[1];
      f1571 = f3244[2];
      f3799 = f3244[3];
      f5526 = f3244[4];
      f0988 = f3244[5];
      f2726 = f3244[6];
      f6800 = f3244[7];
      f2013 = f3244[8];
      f5725 = f3244[9];
      f0653 = f3244[10];
      f0368 = f3244[11];
      f3847 = f3244[12];
      f2180 = f3244[13];
      f1187 = f3244[14];
      f0477 = f3244[15];
      f1457 = f3244[16];
      f5408 = f3244[17];
      f4106 = f3244[18];
      f6295 = f3244[19];
      f2177 = f3244[20];
      f0173 = f3244[21];
      f0598 = new String[]{f6845, f5418, f1571, f3799, f5526, f0988, f2726, f6800, f2013, f5725, f0653, f0368, f3847, f2180, f1187, f0477, f1457, f5408, f4106, f6295, f2177, f0173};
      f3294 = f0598[0];
      f5246 = f0598[1];
      f3605 = f0598[2];
      f6185 = f0598[3];
      f1481 = f0598[4];
      f7218 = f0598[5];
      f4371 = f0598[6];
      f4867 = f0598[7];
      f5837 = f0598[8];
      f3134 = f0598[9];
      f6855 = f0598[10];
      f1778 = f0598[11];
      f7593 = f0598[12];
      f4667 = f0598[13];
      f4948 = f0598[14];
      f2364 = f0598[15];
      f5019 = f0598[16];
      f5273 = f0598[17];
      f6716 = f0598[18];
      f6958 = f0598[19];
      f5995 = f0598[20];
      f5947 = f0598[21];
   }

   // $FF: synthetic method
   private static int m0701(int var0) {
      return var0 ^ 1285212501;
   }

   // $FF: synthetic method
   private static int m0398(int var0) {
      return var0 ^ 1276269900;
   }
}
