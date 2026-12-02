package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0138;
import com.sakura.worldutil.C0687;
import com.sakura.worldutil.C0705;
import com.sakura.internal.C0046;
import com.sakura.util.C0314;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import com.sakura.shaders.C1039;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_332;

public class C0785 extends C0566 {
   public static C0785 f4750;
   private final C0314 f3974;
   private final C0365 f4408;
   private final C0365 f3865;
   private final C0918 KvbsokoVYnkmt;
   private final C0918 f3203;
   private final C0365 f4633;
   private final C0702 f8079;
   private final C0702 f5768;
   private final List f4298;
   private final List f3611;
   private final Map f0400;
   private final Random f7649;
   // $FF: synthetic field
   private static final String[] f6620;
   // $FF: synthetic field
   private static final String f3123;
   // $FF: synthetic field
   private static final String f2861;
   // $FF: synthetic field
   private static final String f1836;
   // $FF: synthetic field
   private static final String f5628;
   // $FF: synthetic field
   private static final String f3365;
   // $FF: synthetic field
   private static final String f1570;
   // $FF: synthetic field
   private static final String f5610;
   // $FF: synthetic field
   private static final String f6339;
   // $FF: synthetic field
   private static final String f7511;
   // $FF: synthetic field
   private static final String f3065;
   // $FF: synthetic field
   private static final String f4352;
   // $FF: synthetic field
   private static final String f6547;
   // $FF: synthetic field
   private static final String f0984;
   // $FF: synthetic field
   private static final String f6079;
   // $FF: synthetic field
   private static final String f3443;
   // $FF: synthetic field
   private static final String f6881;
   // $FF: synthetic field
   private static final String f4551;
   // $FF: synthetic field
   private static final String f0228;
   // $FF: synthetic field
   private static final String f2673;
   // $FF: synthetic field
   private static final String f3414;
   // $FF: synthetic field
   private static final String f0329;
   // $FF: synthetic field
   private static final String f1390;
   // $FF: synthetic field
   private static final int f2823 = 377728501;
   // $FF: synthetic field
   private static final String[] f7100 = new String[]{"Totem Effects", "Totem activation effects and counter", "Effects", "Rings", "Shockwave", "Burst", "Counter", "Self", "Others", "Duration", "s", "Scale", "x", "Island Notify", "Color", "Second Color", "Your totem activated!", " (\u0001)", "", "Used a totem\u0001", " x\u0001", "TOTEM\u0001"};
   // $FF: synthetic field
   private static final String f2398;
   // $FF: synthetic field
   private static final String f3600;
   // $FF: synthetic field
   private static final String f7974;
   // $FF: synthetic field
   private static final String f4040;
   // $FF: synthetic field
   private static final String f5012;
   // $FF: synthetic field
   private static final String f6702;
   // $FF: synthetic field
   private static final String f3726;
   // $FF: synthetic field
   private static final String f4288;
   // $FF: synthetic field
   private static final String f1389;
   // $FF: synthetic field
   private static final String f4972;
   // $FF: synthetic field
   private static final String f6929;
   // $FF: synthetic field
   private static final String f2103;
   // $FF: synthetic field
   private static final String f1351;
   // $FF: synthetic field
   private static final String f2471;
   // $FF: synthetic field
   private static final String f2513;
   // $FF: synthetic field
   private static final String f1485;
   // $FF: synthetic field
   private static final String f2189;
   // $FF: synthetic field
   private static final String f2146;
   // $FF: synthetic field
   private static final String f6275;
   // $FF: synthetic field
   private static final String f5521;
   // $FF: synthetic field
   private static final String f1921;
   // $FF: synthetic field
   private static final String f6486;

   public C0785() {
      super(f3123, f2861, C0418.a, C0574.w);
      this.f3974 = (C0314)this.m1867(new C0314(f1836, List.of(f5628, f3365, f1570, f5610), new String[]{f5628, f3365, f1570, f5610}));
      this.f4408 = (C0365)this.m1867(new C0365(f6339, true));
      this.f3865 = (C0365)this.m1867(new C0365(f7511, true));
      this.KvbsokoVYnkmt = (C0918)this.m1867(new C0918(f3065, 1.4, (double)0.5F, (double)3.0F, 0.1, f4352));
      this.f3203 = (C0918)this.m1867(new C0918(f6547, (double)1.0F, 0.4, (double)2.0F, 0.05, f0984));
      this.f4633 = (C0365)this.m1867(new C0365(f6079, true));
      this.f8079 = (C0702)this.m1867(new C0702(f3443, -11430, false));
      this.f5768 = (C0702)this.m1867(new C0702(f6881, -8519768, false));
      this.f4298 = new ArrayList();
      this.f3611 = new ArrayList();
      this.f0400 = new HashMap();
      this.f7649 = new Random();
      f4750 = this;
   }

   protected void m0250() {
      this.f4298.clear();
      this.f3611.clear();
   }

   public static void m0163(class_1297 var0) {
      if (f4750 != null && f4750.m1868()) {
         f4750.m3292(var0);
      }

   }

   private void m3292(class_1297 var1) {
      boolean var2 = var1 == f2862.field_1724;
      if ((!var2 || this.f4408.m0946()) && (var2 || this.f3865.m0946())) {
         int var3 = (Integer)this.f0400.merge(var1.method_5667(), 1, Integer::sum);
         if (this.f0400.size() > 256) {
            this.f0400.clear();
         }

         com_sakura_ROOT.modules.C0434 var4 = new com_sakura_ROOT.modules.C0434();
         var4.iy7RYSjqGmv8nZ9qacp = var1;
         var4.V4Wj3QgNeVuHbrvj7Be = var1.method_23317();
         var4.STi37hiqE6wa5 = var1.method_23318();
         var4.cErUi78dZZyHimNjDp6T = var1.method_23321();
         var4.CRTSnD44oMnxcfoHZztUSAhh = var1.method_17682();
         var4.spPzSRTnefSgJ = var3;
         this.f4298.add(var4);
         if (this.f3974.m0707(f1570)) {
            for(int var5 = 0; var5 < 36; ++var5) {
               C0241 var6 = new C0241();
               var6.f5660 = var5 % 2 == 0 ? C0760.l : C0760.c;
               var6.f2710 = var4.V4Wj3QgNeVuHbrvj7Be;
               var6.f1535 = var4.STi37hiqE6wa5 + (double)var4.CRTSnD44oMnxcfoHZztUSAhh * 0.55;
               var6.f4039 = var4.cErUi78dZZyHimNjDp6T;
               double var7 = this.f7649.nextDouble() * Math.PI * (double)2.0F;
               double var9 = (this.f7649.nextDouble() - 0.2) * Math.PI * 0.7;
               double var11 = ((double)3.0F + this.f7649.nextDouble() * (double)3.0F) * (double)this.f3203.m2298();
               var6.f5211 = Math.cos(var7) * Math.cos(var9) * var11;
               var6.f0528 = Math.sin(var9) * var11 + (double)2.0F;
               var6.f4740 = Math.sin(var7) * Math.cos(var9) * var11;
               var6.f3370 = 0.9F + this.f7649.nextFloat() * 0.7F;
               var6.f8113 = (0.16F + this.f7649.nextFloat() * 0.18F) * this.f3203.m2298();
               var6.f0231 = (this.f7649.nextFloat() - 0.5F) * 10.0F;
               var6.f4949 = this.f7649.nextFloat();
               this.f3611.add(var6);
            }

            while(this.f3611.size() > C0834.m2285()) {
               this.f3611.remove(0);
            }
         }

         if (this.f4633.m0946()) {
            String var10000;
            if (var1 instanceof class_1657) {
               class_1657 var14 = (class_1657)var1;
               var10000 = C0435.m0461(var14.method_5477().getString());
            } else {
               var10000 = var1.method_5477().getString();
            }

            String var13 = var10000;
            String var10001 = var2 ? f4551 : var13;
            String var10002 = var3 > 1 ? var3.makeConcatWithConstants<invokedynamic>(var3) : f2673;
            C0636.m1564(C0574.w, var10001, var10002.makeConcatWithConstants<invokedynamic>(var10002));
         }

      }
   }

   private int m2586(float var1) {
      float var2 = (float)((double)0.5F + (double)0.5F * Math.sin((double)var1 * Math.PI * (double)2.0F));
      return C0067.m0957(this.f8079.m2586(var1), this.f5768.m2586(var1 + 0.5F), var2);
   }

   public void m1252() {
      if (f2862.field_1724 != null && f2862.field_1724.method_29504()) {
         this.f0400.remove(f2862.field_1724.method_5667());
      }

   }

   public void m0925(WorldRenderContext var1, float var2) {
      float var3 = C0705.m0619();
      float var4 = this.KvbsokoVYnkmt.m2298();
      float var5 = this.f3203.m2298();
      Iterator var6 = this.f4298.iterator();

      while(var6.hasNext()) {
         com_sakura_ROOT.modules.C0434 var7 = (com_sakura_ROOT.modules.C0434)var6.next();
         var7.xYun8za4pK8xnfEh += var3;
         float var8 = var7.xYun8za4pK8xnfEh / var4;
         if (var8 >= 1.0F) {
            var6.remove();
         } else {
            if (var7.iy7RYSjqGmv8nZ9qacp != null && !var7.iy7RYSjqGmv8nZ9qacp.method_31481()) {
               var7.V4Wj3QgNeVuHbrvj7Be = var7.iy7RYSjqGmv8nZ9qacp.method_30950(var2).field_1352;
               var7.STi37hiqE6wa5 = var7.iy7RYSjqGmv8nZ9qacp.method_30950(var2).field_1351;
               var7.cErUi78dZZyHimNjDp6T = var7.iy7RYSjqGmv8nZ9qacp.method_30950(var2).field_1350;
            }

            if (this.f3974.m0707(f5628)) {
               for(int var9 = 0; var9 < 3; ++var9) {
                  float var10 = Math.min(1.0F, Math.max(0.0F, var8 * 1.4F - (float)var9 * 0.18F));
                  if (!(var10 <= 0.0F) && !(var10 >= 1.0F)) {
                     float var11 = Math.min(1.0F, var10 / 0.15F) * (1.0F - var10);
                     double var12 = var7.STi37hiqE6wa5 + 0.1 + (double)(C0138.m0862(var10) * var7.CRTSnD44oMnxcfoHZztUSAhh) * 1.3;
                     float var14 = (0.45F + 0.35F * (float)Math.sin((double)var10 * Math.PI)) * var5;
                     int var15 = this.m2586((float)var9 * 0.33F + var8);
                     C0327.m0090(var7.V4Wj3QgNeVuHbrvj7Be, var12, var7.cErUi78dZZyHimNjDp6T, var14, 0.4F * var5, C0067.m0399(var15, var11 * 0.6F), C0760.a, 0.0F);
                     C0327.m0090(var7.V4Wj3QgNeVuHbrvj7Be, var12 + 0.001, var7.cErUi78dZZyHimNjDp6T, var14, 0.14F * var5, C0067.m0399(C0067.m0957(var15, -1, 0.5F), var11), C0760.b, 0.0F);
                  }
               }
            }

            if (this.f3974.m0707(f3365)) {
               float var18 = Math.min(1.0F, var8 * 1.8F);
               if (var18 < 1.0F) {
                  float var20 = 1.0F - var18;
                  int var21 = this.m2586(0.2F);
                  C0327.m0090(var7.V4Wj3QgNeVuHbrvj7Be, var7.STi37hiqE6wa5 + 0.03, var7.cErUi78dZZyHimNjDp6T, (0.3F + C0138.m0862(var18) * 3.2F) * var5, 0.5F * var5, C0067.m0399(var21, var20 * 0.7F), C0760.a, 0.0F);
                  C0327.m2879(C0760.a, var7.V4Wj3QgNeVuHbrvj7Be, var7.STi37hiqE6wa5 + 0.02, var7.cErUi78dZZyHimNjDp6T, 3.0F * var5, 0.0F, C0067.m0399(var21, var20 * 0.35F), true);
               }
            }
         }
      }

      Iterator var16 = this.f3611.iterator();

      while(var16.hasNext()) {
         C0241 var17 = (C0241)var16.next();
         if (!var17.m0657(var3, 3.5F, false)) {
            var16.remove();
         } else {
            int var19 = C0067.m0399(C0067.m0957(this.m2586(var17.f4949), -1, 0.25F), var17.m2568());
            C0327.m1911(var17.f5660, var17.f2710, var17.f1535, var17.f4039, var17.f8113, var17.f6615, var19, true);
         }
      }

   }

   public void m1804(class_332 var1, float var2) {
      if (this.f3974.m0707(f5610)) {
         for(com_sakura_ROOT.modules.C0434 var4 : this.f4298) {
            if (var4.iy7RYSjqGmv8nZ9qacp != f2862.field_1724 || !f2862.field_1690.method_31044().method_31034()) {
               float var5 = var4.xYun8za4pK8xnfEh / this.KvbsokoVYnkmt.m2298();
               float[] var6 = C0687.m0659(var4.V4Wj3QgNeVuHbrvj7Be, var4.STi37hiqE6wa5 + (double)var4.CRTSnD44oMnxcfoHZztUSAhh + (double)0.5F + (double)C0138.m0862(var5) * 0.4, var4.cErUi78dZZyHimNjDp6T);
               if (var6 != null) {
                  float var7 = Math.max(0.5F, Math.min(1.4F, 8.0F / Math.max(0.5F, var6[2]))) * (1.0F + 0.4F * (1.0F - C0138.m0862(Math.min(1.0F, var5 / 0.15F))));
                  float var8 = var5 > 0.65F ? 1.0F - (var5 - 0.65F) / 0.35F : 1.0F;
                  String var10000 = var4.spPzSRTnefSgJ > 1 ? var4.spPzSRTnefSgJ.makeConcatWithConstants<invokedynamic>(var4.spPzSRTnefSgJ) : f2673;
                  String var9 = var10000.makeConcatWithConstants<invokedynamic>(var10000);
                  var1.method_51448().pushMatrix();
                  var1.method_51448().translate(var6[0], var6[1]);
                  var1.method_51448().scale(var7, var7);
                  C1039.m2397(var8);
                  float var10 = C1039.m2190(var9, 8.0F, true) + 14.0F;
                  int var11 = this.m2586(var5);
                  C1039.m2876(var1, -var10 / 2.0F, -7.5F, var10, 15.0F, 7.5F, -1072689132);
                  C1039.m3055(var1, -var10 / 2.0F, -7.5F, var10, 15.0F, 7.5F, 0.8F, C0067.m2644(var11, 160));
                  C1039.m0363(var1, var9, 0.0F, 0.0F, 8.0F, var11, true);
                  C1039.m0792();
                  var1.method_51448().popMatrix();
               }
            }
         }

      }
   }

   static {
      f2398 = f7100[0];
      f3600 = f7100[1];
      f7974 = f7100[2];
      f4040 = f7100[3];
      f5012 = f7100[4];
      f6702 = f7100[5];
      f3726 = f7100[6];
      f4288 = f7100[7];
      f1389 = f7100[8];
      f4972 = f7100[9];
      f6929 = f7100[10];
      f2103 = f7100[11];
      f1351 = f7100[12];
      f2471 = f7100[13];
      f2513 = f7100[14];
      f1485 = f7100[15];
      f2189 = f7100[16];
      f2146 = f7100[17];
      f6275 = f7100[18];
      f5521 = f7100[19];
      f1921 = f7100[20];
      f6486 = f7100[21];
      f6620 = new String[]{f2398, f3600, f7974, f4040, f5012, f6702, f3726, f4288, f1389, f4972, f6929, f2103, f1351, f2471, f2513, f1485, f2189, f2146, f6275, f5521, f1921, f6486};
      f3123 = f6620[0];
      f2861 = f6620[1];
      f1836 = f6620[2];
      f5628 = f6620[3];
      f3365 = f6620[4];
      f1570 = f6620[5];
      f5610 = f6620[6];
      f6339 = f6620[7];
      f7511 = f6620[8];
      f3065 = f6620[9];
      f4352 = f6620[10];
      f6547 = f6620[11];
      f0984 = f6620[12];
      f6079 = f6620[13];
      f3443 = f6620[14];
      f6881 = f6620[15];
      f4551 = f6620[16];
      f0228 = f6620[17];
      f2673 = f6620[18];
      f3414 = f6620[19];
      f0329 = f6620[20];
      f1390 = f6620[21];
   }

   // $FF: synthetic method
   private static CallSite m1411(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f6620[var3] + var4;
   }

   // $FF: synthetic method
   private static int m1241(int var0) {
      return var0 ^ -198497848;
   }
}
