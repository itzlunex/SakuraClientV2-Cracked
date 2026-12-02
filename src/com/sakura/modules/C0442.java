package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.worldutil.C0819;
import com.sakura.internal.C0500;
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
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3481;
import net.minecraft.class_3486;

public class C0442 extends C0401 {
   private final C1004 f8115;
   private final C0918 f5275;
   private final C0918 f6840;
   private final C0918 f0697;
   private final C0918 f6564;
   private final C0918 NRqkAhyxmqax;
   private final C0918 f2694;
   private final C0365 f5580;
   private final C0365 f1392;
   private final C0365 f5399;
   private final C0365 f1621;
   private final C1004 f5039;
   private final C0702 f5385;
   private double[] f4839;
   private int f4546;
   private int f8294;
   private int f3131;
   private int f2683;
   private int f5497;
   private long f7559;
   private final List f3387;
   private final Random f3279;
   // $FF: synthetic field
   private static final String[] f3122;
   // $FF: synthetic field
   private static final String f4890;
   // $FF: synthetic field
   private static final String f5635;
   // $FF: synthetic field
   private static final String f5978;
   // $FF: synthetic field
   private static final String f1452;
   // $FF: synthetic field
   private static final String f2573;
   // $FF: synthetic field
   private static final String f4084;
   // $FF: synthetic field
   private static final String f1139;
   // $FF: synthetic field
   private static final String f4261;
   // $FF: synthetic field
   private static final String f1283;
   // $FF: synthetic field
   private static final String uaLCCQmmuMCL;
   // $FF: synthetic field
   private static final String f4151;
   // $FF: synthetic field
   private static final String f2233;
   // $FF: synthetic field
   private static final String f5584;
   // $FF: synthetic field
   private static final String f7474;
   // $FF: synthetic field
   private static final String f4627;
   // $FF: synthetic field
   private static final String njhxtftsxuwxPBXBpTGhJf;
   // $FF: synthetic field
   private static final String f7935;
   // $FF: synthetic field
   private static final String f8018;
   // $FF: synthetic field
   private static final String f4312;
   // $FF: synthetic field
   private static final String f6713;
   // $FF: synthetic field
   private static final String f1668;
   // $FF: synthetic field
   private static final String f2761;
   // $FF: synthetic field
   private static final String f1948;
   // $FF: synthetic field
   private static final String f7415;
   // $FF: synthetic field
   private static final String f6549;
   // $FF: synthetic field
   private static final int f3416 = -1516853155;
   // $FF: synthetic field
   private static final String[] f6694 = C0500.m0209("rjpZk2PPAojMalIQ1TGOYUTO4gMzJfCEvyAb+KjxqKKsOy30La8XzfKZJIE+vKG8lvzBA1BFO8DxXqrl4WM3M8c0amHUP+1tqLyfA3uYWSkIL51/9mCqQS3ReCnkinq90pjLLewZbAdjZ08pFBhh3WqEYSb+vT2Y7CehjH2VLOIetkQ4x+Fp4YLr7qwpPZ+GzScYcLbOstO3YVXY8KwOiRH/CLcGn+ROL1VwCUNIrY8GUIbNYtMVERvD6xhhjZbPLP2FB0U41WPM4NTl++oamumSACaJ7tGOKu012PmGaXi4gYWUn02dOSWKwEAHlXMsqBI1j+5DQOEKHe6V2sxqQMatUVKkii6udx0gzcw1BKwC/8orgOIO5eZ8ZeF9b8EAQO63SFA3OZfNn3E9WBPSZj/r/NyT0f5ZlN/x9s+qzFPqNe6bZTo44WBk+17uv85Hv8iv8F33K3vywUPTL+j+H1JfWqteWbo68KYOXDilrZ/+zGIvy3l7vpFL+5XKqJxqeIuZC+5/tusCnvE6vUZR9xgcZzKfAP98dONWWtcO+EkHu2qZj9TVhF4CRIflXzIFhBgPqQTYxN008tikuzAaS0cD0Ycg106kc2IbGJVY7T2K6Ab58R/fFV8s2l5WLICNiZ0u4z3fFECByiVgalkIjHVfTHFtCbw+3t9zRr+lyQKFuA4oZCJyi732snPbfJFQ40Cl5Ao9uQ0a6KT7dRNW2rsM2hlXiA==");
   // $FF: synthetic field
   private static final String f0414;
   // $FF: synthetic field
   private static final String f3481;
   // $FF: synthetic field
   private static final String rCGTJknvfRBRTnjz;
   // $FF: synthetic field
   private static final String f0888;
   // $FF: synthetic field
   private static final String f5155;
   // $FF: synthetic field
   private static final String f2583;
   // $FF: synthetic field
   private static final String f3388;
   // $FF: synthetic field
   private static final String f5990;
   // $FF: synthetic field
   private static final String f4576;
   // $FF: synthetic field
   private static final String f2712;
   // $FF: synthetic field
   private static final String f1790;
   // $FF: synthetic field
   private static final String f5942;
   // $FF: synthetic field
   private static final String f1819;
   // $FF: synthetic field
   private static final String f3514;
   // $FF: synthetic field
   private static final String f2394;
   // $FF: synthetic field
   private static final String f5054;
   // $FF: synthetic field
   private static final String f2334;
   // $FF: synthetic field
   private static final String f3949;
   // $FF: synthetic field
   private static final String f5647;
   // $FF: synthetic field
   private static final String f8120;
   // $FF: synthetic field
   private static final String f3622;
   // $FF: synthetic field
   private static final String f6923;
   // $FF: synthetic field
   private static final String f2148;
   // $FF: synthetic field
   private static final String f8116;
   // $FF: synthetic field
   private static final String f6582;

   public C0442() {
      super(f4890, f5635, C0418.b, C0574.y);
      this.f8115 = (C1004)this.m1867(new C1004(f5978, f1452, new String[]{f2573, f1452, f4084}));
      this.f5275 = (C0918)this.m1867(new C0918(f1139, (double)12.0F, (double)4.0F, (double)24.0F, (double)1.0F));
      this.f6840 = (C0918)this.m1867(new C0918(f4261, (double)8.0F, (double)1.0F, (double)15.0F, (double)1.0F));
      this.f0697 = (C0918)this.m1867(new C0918(f1283, (double)1.0F, 0.1, (double)4.0F, 0.1, uaLCCQmmuMCL));
      this.f6564 = (C0918)this.m1867(new C0918(f4151, (double)1.0F, 0.2, (double)3.0F, 0.1, uaLCCQmmuMCL));
      this.NRqkAhyxmqax = (C0918)this.m1867(new C0918(f2233, (double)2.0F, (double)0.5F, (double)5.0F, 0.1, f5584));
      this.f2694 = (C0918)this.m1867(new C0918(f7474, (double)1.0F, 0.3, (double)3.0F, 0.05, uaLCCQmmuMCL));
      this.f5580 = (C0365)this.m1867(new C0365(f4627, true));
      this.f1392 = (C0365)this.m1867(new C0365(njhxtftsxuwxPBXBpTGhJf, true));
      this.f5399 = (C0365)this.m1867(new C0365(f7935, false));
      this.f1621 = (C0365)this.m1867(new C0365(f8018, true));
      this.f5039 = (C1004)this.m1867(new C1004(f4312, f6713, new String[]{f6713, f1668, f2761, f1948}));
      this.f5385 = (C0702)this.m1867(new C0702(f7415, -34262, false));
      this.f4839 = new double[0];
      this.f8294 = Integer.MIN_VALUE;
      this.f7559 = -1L;
      this.f3387 = new ArrayList();
      this.f3279 = new Random();
      this.f5385.m1426(() -> this.f5039.m0707(f1948));
      this.f6840.m1426(() -> !this.f8115.m0707(f4084));
   }

   protected void m0250() {
      this.f8294 = Integer.MIN_VALUE;
      this.f4546 = 0;
      this.f3387.clear();
   }

   private void m1117(int var1) {
      int var2 = f2862.field_1724.method_31477();
      int var3 = f2862.field_1724.method_31478();
      int var4 = f2862.field_1724.method_31479();
      long var5 = f2862.field_1687.method_75260();
      if (var2 != this.f8294 || var3 != this.f3131 || var4 != this.f2683 || var1 != this.f5497 || var5 - this.f7559 >= 15L) {
         this.f8294 = var2;
         this.f3131 = var3;
         this.f2683 = var4;
         this.f5497 = var1;
         this.f7559 = var5;
         short var7 = 400;
         if (this.f4839.length < var7 * 4) {
            this.f4839 = new double[var7 * 4];
         }

         this.f4546 = 0;
         int var8 = Math.min(var1, 8);
         int var9 = this.f6840.m1886();
         boolean var10 = this.f8115.m0707(f2573);
         boolean var11 = this.f8115.m0707(f4084);
         class_2338.class_2339 var12 = new class_2338.class_2339();

         for(int var13 = -var1; var13 <= var1; ++var13) {
            for(int var14 = -var1; var14 <= var1; ++var14) {
               if (var13 * var13 + var14 * var14 <= var1 * var1) {
                  for(int var15 = -var8; var15 <= var8; ++var15) {
                     var12.method_10103(var2 + var13, var3 + var15, var4 + var14);
                     class_2680 var16 = f2862.field_1687.method_8320(var12);
                     boolean var17 = f2862.field_1687.method_8316(var12).method_15767(class_3486.field_15518);
                     float var18;
                     if (var17) {
                        var18 = 1.0F;
                     } else {
                        if (var11) {
                           continue;
                        }

                        int var19 = var16.method_26213();
                        String var20 = var10 ? null : f6549;
                        if (var10) {
                           boolean var21 = var16.method_26164(class_3481.field_21952) || var16.method_27852(class_2246.field_17350) || var16.method_27852(class_2246.field_23860) || var16.method_27852(class_2246.field_10092);
                           if (!var21) {
                              continue;
                           }

                           var18 = 1.0F;
                        } else {
                           if (var19 < var9) {
                              continue;
                           }

                           var18 = (float)var19 / 15.0F;
                        }
                     }

                     if (!f2862.field_1687.method_8320(var12.method_10084()).method_26216()) {
                        int var22 = this.f4546 * 4;
                        if (var22 + 4 > this.f4839.length) {
                           return;
                        }

                        this.f4839[var22] = (double)(var2 + var13) + (double)0.5F;
                        this.f4839[var22 + 1] = (double)(var3 + var15) + (var17 ? 0.9 : (double)1.0F);
                        this.f4839[var22 + 2] = (double)(var4 + var14) + (double)0.5F;
                        this.f4839[var22 + 3] = (double)var18;
                        ++this.f4546;
                     }
                  }
               }
            }
         }

      }
   }

   private int m2586(float var1) {
      if (C0819.m0946()) {
         return C0819.m0511(var1);
      } else {
         String var2 = (String)this.f5039.m1445();
         byte var3 = -1;
         switch (var2.hashCode()) {
            case 2583059:
               if (var2.equals(f1668)) {
                  var3 = 0;
               }
               break;
            case 80774569:
               if (var2.equals(f2761)) {
                  var3 = 1;
               }
               break;
            case 2029746065:
               if (var2.equals(f1948)) {
                  var3 = 2;
               }
         }

         int var10000;
         switch (var3) {
            case 0 -> var10000 = C0067.m0957(-9441025, -13722113, var1);
            case 1 -> var10000 = Events.m1148().m0222();
            case 2 -> var10000 = this.f5385.m0222();
            default -> var10000 = C0067.m0957(-8090, -50670, var1);
         }

         return var10000;
      }
   }

   public void m0925(WorldRenderContext var1, float var2) {
      if (f2862.field_1724 != null && f2862.field_1687 != null) {
         this.m1117(this.f5275.m1886());
         double var3 = C0705.m1166();
         float var5 = C0705.m0619();
         double var6 = f2862.field_1724.method_23317();
         double var8 = f2862.field_1724.method_23321();
         double var10 = (double)3.0F * (double)this.f0697.m2298() * (double)var5;

         for(int var12 = 0; var12 < this.f4546; ++var12) {
            int var13 = var12 * 4;
            double var14 = this.f4839[var13];
            double var16 = this.f4839[var13 + 1];
            double var18 = this.f4839[var13 + 2];
            float var20 = (float)this.f4839[var13 + 3];
            float var21 = (float)Math.hypot(var14 - var6, var18 - var8);
            float var22 = Math.max(0.0F, 1.0F - var21 / (this.f5275.m2298() + 1.0F));
            if (this.f5580.m0946() && var22 > 0.05F) {
               float var23 = this.f1392.m0946() ? 0.75F + 0.25F * (float)Math.sin(var3 * (double)12.0F + (double)var12) : 1.0F;
               C0327.m1911(C0760.a, var14, var16 + 0.05, var18, 1.1F * this.f2694.m2298() * var20, 0.0F, C0067.m0399(this.m2586(0.2F), 0.35F * var22 * var23), true);
            }

            double var30 = var10 * (double)var20 * (double)var22;
            if (this.f3279.nextDouble() < var30) {
               this.m2291(var14, var16, var18, var20);
            }
         }

         if (this.f5399.m0946() && this.f3279.nextFloat() < var5 * 6.0F * this.f0697.m2298()) {
            com_sakura_ROOT.modules.C0110 var25 = new com_sakura_ROOT.modules.C0110();
            var25.iGdET4L5wC8RX56GFggRxSno = true;
            var25.f2710 = var6 + (this.f3279.nextDouble() - (double)0.5F) * (double)this.f5275.m2298();
            var25.f1535 = f2862.field_1724.method_23318() + (double)5.0F + this.f3279.nextDouble() * (double)3.0F;
            var25.f4039 = var8 + (this.f3279.nextDouble() - (double)0.5F) * (double)this.f5275.m2298();
            var25.f0528 = (double)-0.5F - this.f3279.nextDouble() * (double)0.5F;
            var25.f3370 = 4.0F;
            var25.f8113 = 0.05F + this.f3279.nextFloat() * 0.05F;
            var25.PYqrH5wMb4FxL = -10858424;
            this.f3387.add(var25);
         }

         Iterator var26 = this.f3387.iterator();

         while(var26.hasNext()) {
            com_sakura_ROOT.modules.C0110 var27 = (com_sakura_ROOT.modules.C0110)var26.next();
            if (!var27.m0657(var5, var27.iGdET4L5wC8RX56GFggRxSno ? -0.2F : -0.4F, false)) {
               var26.remove();
            } else {
               if (!var27.iGdET4L5wC8RX56GFggRxSno && this.f1621.m0946()) {
                  var27.f5211 += Math.sin((double)(var27.f1581 * 4.0F + var27.f4949 * 6.0F)) * (double)var5 * (double)0.5F;
                  var27.f4740 += Math.cos((double)var27.f1581 * (double)3.5F + (double)(var27.f4949 * 6.0F)) * (double)var5 * (double)0.5F;
               }

               float var28 = var27.m2568();
               if (var27.iGdET4L5wC8RX56GFggRxSno) {
                  C0327.m1911(C0760.h, var27.f2710, var27.f1535, var27.f4039, var27.f8113, var27.f1581 * 3.0F, C0067.m0399(var27.PYqrH5wMb4FxL, var28 * 0.8F), false);
               } else {
                  int var15 = C0067.m0957(var27.PYqrH5wMb4FxL, -12969462, var27.f1581 / var27.f3370);
                  float var29 = this.f1392.m0946() ? 0.6F + 0.4F * (float)Math.sin((double)(var27.f1581 * 20.0F + var27.f4949 * 30.0F)) : 1.0F;
                  C0327.m1911(C0760.a, var27.f2710, var27.f1535, var27.f4039, var27.f8113 * 2.4F, 0.0F, C0067.m0399(var15, var28 * 0.5F * var29), true);
                  C0327.m1911(C0760.b, var27.f2710, var27.f1535, var27.f4039, var27.f8113 * 0.7F, 0.0F, C0067.m0399(C0067.m0957(var15, -1, 0.4F), var28 * var29), true);
               }
            }
         }

         while(this.f3387.size() > Math.min(500, C0834.m2285())) {
            this.f3387.remove(0);
         }

      }
   }

   private void m2291(double var1, double var3, double var5, float var7) {
      com_sakura_ROOT.modules.C0110 var8 = new com_sakura_ROOT.modules.C0110();
      var8.f2710 = var1 + (this.f3279.nextDouble() - (double)0.5F) * 0.6;
      var8.f1535 = var3;
      var8.f4039 = var5 + (this.f3279.nextDouble() - (double)0.5F) * 0.6;
      var8.f5211 = (this.f3279.nextDouble() - (double)0.5F) * 0.4;
      var8.f4740 = (this.f3279.nextDouble() - (double)0.5F) * 0.4;
      var8.f0528 = (1.2 + this.f3279.nextDouble() * 1.6) * (double)this.f6564.m2298() * (double)var7;
      var8.f3370 = this.NRqkAhyxmqax.m2298() * (0.7F + this.f3279.nextFloat() * 0.6F);
      var8.f8113 = (0.07F + this.f3279.nextFloat() * 0.07F) * this.f2694.m2298();
      var8.f4949 = this.f3279.nextFloat();
      var8.PYqrH5wMb4FxL = this.m2586(this.f3279.nextFloat() * 0.5F);
      this.f3387.add(var8);
   }

   static {
      f0414 = f6694[0];
      f3481 = f6694[1];
      rCGTJknvfRBRTnjz = f6694[2];
      f0888 = f6694[3];
      f5155 = f6694[4];
      f2583 = f6694[5];
      f3388 = f6694[6];
      f5990 = f6694[7];
      f4576 = f6694[8];
      f2712 = f6694[9];
      f1790 = f6694[10];
      f5942 = f6694[11];
      f1819 = f6694[12];
      f3514 = f6694[13];
      f2394 = f6694[14];
      f5054 = f6694[15];
      f2334 = f6694[16];
      f3949 = f6694[17];
      f5647 = f6694[18];
      f8120 = f6694[19];
      f3622 = f6694[20];
      f6923 = f6694[21];
      f2148 = f6694[22];
      f8116 = f6694[23];
      f6582 = f6694[24];
      f3122 = new String[]{f0414, f3481, rCGTJknvfRBRTnjz, f0888, f5155, f2583, f3388, f5990, f4576, f2712, f1790, f5942, f1819, f3514, f2394, f5054, f2334, f3949, f5647, f8120, f3622, f6923, f2148, f8116, f6582};
      f4890 = f3122[0];
      f5635 = f3122[1];
      f5978 = f3122[2];
      f1452 = f3122[3];
      f2573 = f3122[4];
      f4084 = f3122[5];
      f1139 = f3122[6];
      f4261 = f3122[7];
      f1283 = f3122[8];
      uaLCCQmmuMCL = f3122[9];
      f4151 = f3122[10];
      f2233 = f3122[11];
      f5584 = f3122[12];
      f7474 = f3122[13];
      f4627 = f3122[14];
      njhxtftsxuwxPBXBpTGhJf = f3122[15];
      f7935 = f3122[16];
      f8018 = f3122[17];
      f4312 = f3122[18];
      f6713 = f3122[19];
      f1668 = f3122[20];
      f2761 = f3122[21];
      f1948 = f3122[22];
      f7415 = f3122[23];
      f6549 = f3122[24];
   }

   // $FF: synthetic method
   private static int m2206(int var0) {
      return var0 ^ 952963275;
   }
}
