package com.sakura.modules;

import com.sakura.worldutil.C0039;
import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.internal.C0822;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.render.C0327;
import com.sakura.render.C0354;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import org.joml.Quaternionf;

public class C0954 extends C0713 {
   private final C1004 f4517;
   private final C1004 f2715;
   private final C0918 f4020;
   private final C0918 f5443;
   private final C0918 f6605;
   private final C0918 f1424;
   private final C0365 f7177;
   private final C0918 f7465;
   private final C0365 f7174;
   private final C0365 f7568;
   private final C0365 f7181;
   private final C0918 f8466;
   private final C0365 f5050;
   private final C0365 f1654;
   private final C0702 f0430;
   private class_243 f8009;
   private double f1060;
   private double f6129;
   private double f8425;
   private double f3257;
   private class_1297 f2607;
   private double f6007;
   private double f2071;
   private boolean f7272;
   private final Deque f7799;
   private final List f0223;
   private final Random f7513;
   // $FF: synthetic field
   private static final String[] f1742;
   // $FF: synthetic field
   private static final String f3774;
   // $FF: synthetic field
   private static final String f2395;
   // $FF: synthetic field
   private static final String f7008;
   // $FF: synthetic field
   private static final String f4993;
   // $FF: synthetic field
   private static final String f5770;
   // $FF: synthetic field
   private static final String f0896;
   // $FF: synthetic field
   private static final String f5389;
   // $FF: synthetic field
   private static final String f1120;
   // $FF: synthetic field
   private static final String f3312;
   // $FF: synthetic field
   private static final String f6168;
   // $FF: synthetic field
   private static final String f7972;
   // $FF: synthetic field
   private static final String f2105;
   // $FF: synthetic field
   private static final String f4053;
   // $FF: synthetic field
   private static final String f8478;
   // $FF: synthetic field
   private static final String f5864;
   // $FF: synthetic field
   private static final String f0657;
   // $FF: synthetic field
   private static final String f4752;
   // $FF: synthetic field
   private static final String f0311;
   // $FF: synthetic field
   private static final String f5619;
   // $FF: synthetic field
   private static final String f0046;
   // $FF: synthetic field
   private static final String f1501;
   // $FF: synthetic field
   private static final String f4085;
   // $FF: synthetic field
   private static final String f2960;
   // $FF: synthetic field
   private static final String f0783;
   // $FF: synthetic field
   private static final String f8315;
   // $FF: synthetic field
   private static final String f2930;
   // $FF: synthetic field
   private static final String f6363;
   // $FF: synthetic field
   private static final String f1147;
   // $FF: synthetic field
   private static final String f0989;
   // $FF: synthetic field
   private static final String f3241;
   // $FF: synthetic field
   private static final int f1839 = 591617526;
   // $FF: synthetic field
   private static final String[] f5095 = C0822.m0883("/Y3uUHCQELX8mz2nsX/MJK7Ds3BUoWKW5bVkk5FYMIXozT7/azniDCVHKRLz8nfgpfVb6+qGfaGsuxB4Q48FHgMcWyNqVlDEpbx6zr5Dvm0X0j7esPKjwm3wf/QrQxm/tegxXGdthhfnsIMtEBZ46VvLMT1Ww145rjvqL/JfikV5vSx9Z0cp9kt3peS6NhpHSlfL4mh/+r6IJPe1MKWGL5IQ9tsKD4NXkNEGzEzKZwsp4nd7Pc3Dp+wyOaNOdnk0PF/78R/SInb1NjuH51MGKEOChd1LPw7jdEWEfIiif72yTT/kENuRLQPSCiG6aGYHNJFp8JMprqK+Qcc4X8aOyC+/hwc5DQUf3uhdgI83uEBZGaLxd8DFpO3Y7cD9w9SFRd1fk8Bi1O3i+PSxToap3fscAiuws42nNhWcN4zfWMHrOQZKmNrT+Y+A/YZE55vtD9SmH3ejDLzvELpQYAmCdtZcZ3tqxW5iC/f2cXbTEoPi9LKLBqjkss6c6GnQLmBK7OLL3rjSve9EHwRQDlkXBSRdwUMI1bHs8eh9NfAN4kFRfdoplfU0VrWluxMYyhyYObyqmF1Xp1zQL95fc3CTlS9G5ulGkjn+ayDj2sxOxlBXxbm91poB7DwkUBmuYwobTDQp3p4+F7C/vd6k3ijkZ700hRZ7A+TLx5UpgD2hrAxSBhlv8KOIu6MimVu+oHy3d8frzLSkdY659Khz3aC23B5zbmGeDfk7tJ1najOhr5/ckMlKDYWZwB3W28D3hYjvb8rWRidQ+lkX7X5av0S2O3Bogbp475+fCEveTPwp5ihWhdHS3tE5WIzj+d6Tvzim6Jygzw4nB8aQIWVlQtwrRUEm+aHpVeAvFluZvjPzFUOBERXw1d1gfpD392hgfJVO8aagXntdamTZj8MSHy/LJFDOBBoSV+5XSPWJFL6TotQMAIwP85ivCpQHRVePLBzoAZQI2JjsfKKAbOq736Q=");
   // $FF: synthetic field
   private static final String f1690;
   // $FF: synthetic field
   private static final String f1031;
   // $FF: synthetic field
   private static final String f2522;
   // $FF: synthetic field
   private static final String f6791;
   // $FF: synthetic field
   private static final String f2481;
   // $FF: synthetic field
   private static final String f0886;
   // $FF: synthetic field
   private static final String f5291;
   // $FF: synthetic field
   private static final String f0193;
   // $FF: synthetic field
   private static final String f3325;
   // $FF: synthetic field
   private static final String f1804;
   // $FF: synthetic field
   private static final String f0063;
   // $FF: synthetic field
   private static final String f3970;
   // $FF: synthetic field
   private static final String f4679;
   // $FF: synthetic field
   private static final String f2278;
   // $FF: synthetic field
   private static final String f0790;
   // $FF: synthetic field
   private static final String f1132;
   // $FF: synthetic field
   private static final String f4471;
   // $FF: synthetic field
   private static final String f5525;
   // $FF: synthetic field
   private static final String FNHWkJTHPASPgHFUgMQRMAPV;
   // $FF: synthetic field
   private static final String f4457;
   // $FF: synthetic field
   private static final String f5007;
   // $FF: synthetic field
   private static final String f5091;
   // $FF: synthetic field
   private static final String f0330;
   // $FF: synthetic field
   private static final String f5856;
   // $FF: synthetic field
   private static final String f0591;
   // $FF: synthetic field
   private static final String f1640;
   // $FF: synthetic field
   private static final String f0996;
   // $FF: synthetic field
   private static final String f5598;
   // $FF: synthetic field
   private static final String f4987;
   // $FF: synthetic field
   private static final String f6061;

   public C0954() {
      super(f3774, f2395, C0418.a, C0574.y);
      this.f4517 = (C1004)this.m1867(new C1004(f7008, f4993, new String[]{f4993, f5770, f0896, f5389, f1120, f3312, f6168}));
      this.f2715 = (C1004)this.m1867(new C1004(f7972, f2105, new String[]{f2105, f4053, f8478, f5864}));
      this.f4020 = (C0918)this.m1867(new C0918(f0657, 0.35, 0.1, 1.2, 0.01));
      this.f5443 = (C0918)this.m1867(new C0918(f4752, 0.3, (double)-0.5F, (double)1.5F, 0.05));
      this.f6605 = (C0918)this.m1867(new C0918(f0311, (double)0.5F, (double)0.0F, (double)1.0F, 0.05));
      this.f1424 = (C0918)this.m1867(new C0918(f5619, (double)1.0F, 0.3, (double)3.0F, 0.1, f0046));
      this.f7177 = (C0365)this.m1867(new C0365(f1501, true));
      this.f7465 = (C0918)this.m1867(new C0918(f4085, (double)1.0F, 0.2, (double)4.0F, 0.1, f0046));
      this.f7174 = (C0365)this.m1867(new C0365(f2960, true));
      this.f7568 = (C0365)this.m1867(new C0365(f0783, true));
      this.f7181 = (C0365)this.m1867(new C0365(f8315, true));
      this.f8466 = (C0918)this.m1867(new C0918(f2930, 0.6, 0.1, (double)2.0F, 0.05, f6363));
      this.f5050 = (C0365)this.m1867(new C0365(f1147, true));
      this.f1654 = (C0365)this.m1867(new C0365(f0989, true));
      this.f0430 = (C0702)this.m1867(new C0702(f3241, -4608513, true));
      this.f6007 = (double)-1.0F;
      this.f2071 = (double)-1.0F;
      this.f7272 = true;
      this.f7799 = new ArrayDeque();
      this.f0223 = new ArrayList();
      this.f7513 = new Random();
      C0918 var10000 = this.f8466;
      C0365 var10001 = this.f7181;
      Objects.requireNonNull(var10001);
      var10000.m1426(var10001::m0946);
      var10000 = this.f7465;
      var10001 = this.f7177;
      Objects.requireNonNull(var10001);
      var10000.m1426(var10001::m0946);
      C0039.m3162((var1x) -> {
         if (this.m1868() && this.f7568.m0946()) {
            this.f2071 = C0705.m1166() + 1.6;
         }

      });
   }

   public String m1624() {
      return (String)this.f4517.m1445();
   }

   protected void m0250() {
      this.f8009 = null;
      this.f7799.clear();
      this.f0223.clear();
   }

   public void m2892(class_1297 var1) {
      if (this.f7174.m0946()) {
         this.f2607 = var1;
         this.f6007 = C0705.m1166() + 0.35;
         this.f7272 = false;
      }

   }

   public void m0925(WorldRenderContext var1, float var2) {
      if (f2862.field_1724 != null) {
         double var3 = C0705.m1166();
         float var5 = Math.min(0.05F, C0705.m0619());
         class_243 var6 = f2862.field_1724.method_30950(var2);
         float var7 = f2862.field_1724.method_17682();
         double var8 = Math.toRadians((double)class_3532.method_17821(var2, f2862.field_1724.field_6220, f2862.field_1724.field_6283));
         double var10 = -Math.sin(var8);
         double var12 = Math.cos(var8);
         double var14 = -Math.cos(var8);
         double var16 = -Math.sin(var8);
         class_243 var20 = f2862.field_1724.method_18798();
         if (Math.hypot(var20.field_1352, var20.field_1350) < 0.02) {
            this.f3257 += (double)var5;
         } else {
            this.f3257 = (double)0.0F;
         }

         double var21 = Math.sin(var3 * 2.2) * 0.1;
         String var29 = (String)this.f2715.m1445();
         byte var30 = -1;
         switch (var29.hashCode()) {
            case 2364455:
               if (var29.equals(f4053)) {
                  var30 = 0;
               }
               break;
            case 63058813:
               if (var29.equals(f8478)) {
                  var30 = 1;
               }
               break;
            case 68152841:
               if (var29.equals(f5864)) {
                  var30 = 2;
               }
         }

         double var23;
         double var25;
         double var27;
         switch (var30) {
            case 0:
               var23 = var6.field_1352 - var14 * (double)0.75F - var10 * 0.35;
               var27 = var6.field_1350 - var16 * (double)0.75F - var12 * 0.35;
               var25 = var6.field_1351 + (double)var7 * 0.9 + (double)this.f5443.m2298();
               break;
            case 1:
               var23 = var6.field_1352 - var10 * 0.1;
               var27 = var6.field_1350 - var12 * 0.1;
               var25 = var6.field_1351 + (double)var7 + 0.45 + (double)this.f5443.m2298();
               break;
            case 2:
               var23 = var6.field_1352 + var10 * 1.1 + var14 * 0.4;
               var27 = var6.field_1350 + var12 * 1.1 + var16 * 0.4;
               var25 = var6.field_1351 + (double)var7 * (double)0.75F + (double)this.f5443.m2298();
               break;
            default:
               var23 = var6.field_1352 + var14 * (double)0.75F - var10 * 0.35;
               var27 = var6.field_1350 + var16 * (double)0.75F - var12 * 0.35;
               var25 = var6.field_1351 + (double)var7 * 0.9 + (double)this.f5443.m2298();
         }

         var25 += var21;
         boolean var38 = var3 < this.f2071;
         if (var38 || this.f7177.m0946() && this.f3257 > (double)3.0F) {
            double var39 = var38 ? (double)5.0F : 1.1 * (double)this.f7465.m2298();
            double var32 = var3 * var39;
            double var34 = var38 ? 0.7 : 0.95;
            var23 = var6.field_1352 + Math.cos(var32) * var34;
            var27 = var6.field_1350 + Math.sin(var32) * var34;
            var25 = var6.field_1351 + (double)var7 * 0.85 + (double)0.25F + Math.sin(var3 * 1.4) * 0.18 + (var38 ? Math.sin(var32 * (double)2.0F) * 0.3 : (double)0.0F);
         }

         var30 = var3 < this.f6007 && this.f2607 != null && this.f2607.method_5805();
         if (var30) {
            class_243 var31 = this.f2607.method_30950(var2);
            var23 = var31.field_1352;
            var25 = var31.field_1351 + (double)this.f2607.method_17682() * 0.7;
            var27 = var31.field_1350;
         }

         if (this.f8009 == null || this.f8009.method_1028(var23, var25, var27) > (double)256.0F) {
            this.f8009 = new class_243(var23, var25, var27);
            this.f1060 = this.f6129 = this.f8425 = (double)0.0F;
            this.f7799.clear();
         }

         double var41 = (double)((float)(var30 ? 120 : 34) * this.f1424.m2298());
         double var33 = (double)2.0F * Math.sqrt(var41) * (1.1 - (double)this.f6605.m2298() * (double)0.75F);
         this.f1060 += ((var23 - this.f8009.field_1352) * var41 - this.f1060 * var33) * (double)var5;
         this.f6129 += ((var25 - this.f8009.field_1351) * var41 - this.f6129 * var33) * (double)var5;
         this.f8425 += ((var27 - this.f8009.field_1350) * var41 - this.f8425 * var33) * (double)var5;
         this.f8009 = this.f8009.method_1031(this.f1060 * (double)var5, this.f6129 * (double)var5, this.f8425 * (double)var5);
         if (var30 && !this.f7272 && this.f8009.method_1028(var23, var25, var27) < (double)0.5F) {
            this.f7272 = true;
            this.m1061(12, (double)3.5F);
         }

         if (var38 && this.f7513.nextFloat() < 0.4F) {
            this.m1061(1, (double)1.5F);
         }

         com_sakura_ROOT.modules.C0456 var35 = (com_sakura_ROOT.modules.C0456)this.f7799.peekLast();
         if (var35 == null || Math.abs(var35.m2293() - this.f8009.field_1352) + Math.abs(var35.m2402() - this.f8009.field_1351) + Math.abs(var35.m3112() - this.f8009.field_1350) > 0.03) {
            this.f7799.addLast(new com_sakura_ROOT.modules.C0456(this.f8009.field_1352, this.f8009.field_1351, this.f8009.field_1350, var3));
         }

         while(!this.f7799.isEmpty() && var3 - ((com_sakura_ROOT.modules.C0456)this.f7799.peekFirst()).m1166() > (double)this.f8466.m2298()) {
            this.f7799.pollFirst();
         }

         if (this.f5050.m0946() && this.f7513.nextFloat() < 0.25F) {
            C0241 var36 = new C0241();
            var36.f5660 = C0760.l;
            var36.f2710 = this.f8009.field_1352 + (this.f7513.nextDouble() - (double)0.5F) * (double)this.f4020.m2298();
            var36.f1535 = this.f8009.field_1351 - (double)this.f4020.m2298() * 0.3;
            var36.f4039 = this.f8009.field_1350 + (this.f7513.nextDouble() - (double)0.5F) * (double)this.f4020.m2298();
            var36.f0528 = -0.2;
            var36.f3370 = 0.8F + this.f7513.nextFloat() * 0.5F;
            var36.f8113 = this.f4020.m2298() * (0.15F + this.f7513.nextFloat() * 0.15F);
            var36.f4949 = this.f7513.nextFloat();
            this.f0223.add(var36);
         }

         boolean var42 = this.f1654.m0946() || !f2862.field_1690.method_31044().method_31034();
         if (var42) {
            this.m2397((float)var3);
         }

         this.m1337(var5);
      }
   }

   private void m1061(int var1, double var2) {
      for(int var4 = 0; var4 < var1; ++var4) {
         C0241 var5 = new C0241();
         var5.f5660 = var4 % 3 == 0 ? C0760.c : C0760.l;
         var5.f2710 = this.f8009.field_1352;
         var5.f1535 = this.f8009.field_1351;
         var5.f4039 = this.f8009.field_1350;
         double var6 = this.f7513.nextDouble() * Math.PI * (double)2.0F;
         double var8 = (this.f7513.nextDouble() - (double)0.5F) * Math.PI;
         var5.f5211 = Math.cos(var6) * Math.cos(var8) * var2;
         var5.f0528 = Math.sin(var8) * var2 + (double)1.0F;
         var5.f4740 = Math.sin(var6) * Math.cos(var8) * var2;
         var5.f3370 = 0.6F + this.f7513.nextFloat() * 0.5F;
         var5.f8113 = this.f4020.m2298() * (0.3F + this.f7513.nextFloat() * 0.3F);
         var5.f0231 = (this.f7513.nextFloat() - 0.5F) * 8.0F;
         var5.f4949 = this.f7513.nextFloat();
         this.f0223.add(var5);
      }

      while(this.f0223.size() > 300) {
         this.f0223.remove(0);
      }

   }

   private void m2397(float var1) {
      float var2 = this.f4020.m2298();
      int var3 = this.f0430.m2586(0.0F);
      int var4 = C0067.m0957(var3, -1, 0.55F);
      if (this.f7181.m0946() && this.f7799.size() > 1) {
         int var5 = this.f7799.size();
         double[] var6 = new double[var5];
         double[] var7 = new double[var5];
         double[] var8 = new double[var5];
         float[] var9 = new float[var5];
         int[] var10 = new int[var5];
         int var11 = 0;

         for(com_sakura_ROOT.modules.C0456 var13 : this.f7799) {
            float var14 = (float)var11 / (float)(var5 - 1);
            var6[var11] = var13.m2293();
            var7[var11] = var13.m2402();
            var8[var11] = var13.m3112();
            var9[var11] = var2 * (0.15F + 0.85F * var14);
            var10[var11] = C0067.m0399(this.f0430.m2586(var14 * 0.5F), var14 * var14 * 0.8F);
            ++var11;
         }

         C0327.m2274(var6, var7, var8, var5, var9, var10, C0760.a);
      }

      double var16 = this.f8009.field_1352;
      double var17 = this.f8009.field_1351;
      double var18 = this.f8009.field_1350;
      String var19 = (String)this.f4517.m1445();
      byte var20 = -1;
      switch (var19.hashCode()) {
         case -1582753002:
            if (var19.equals(f5389)) {
               var20 = 2;
            }
            break;
         case 2404129:
            if (var19.equals(f3312)) {
               var20 = 4;
            }
            break;
         case 2587250:
            if (var19.equals(f6168)) {
               var20 = 5;
            }
            break;
         case 67640757:
            if (var19.equals(f0896)) {
               var20 = 1;
            }
            break;
         case 68778607:
            if (var19.equals(f5770)) {
               var20 = 0;
            }
            break;
         case 69599270:
            if (var19.equals(f1120)) {
               var20 = 3;
            }
      }

      switch (var20) {
         case 0:
            C0327.m1911(C0760.a, var16, var17, var18, var2 * 2.6F, 0.0F, C0067.m0399(var3, 0.4F), true);
            C0327.m1911(C0760.k, var16, var17, var18, var2 * 1.6F, (float)Math.sin((double)var1 * (double)2.5F) * 0.15F, C0067.m0399(var4, 0.95F), true);
            break;
         case 1:
            float var23 = 0.6F + 0.4F * Math.abs((float)Math.sin((double)(var1 * 16.0F)));
            C0327.m1911(C0760.a, var16, var17, var18, var2 * 3.0F, 0.0F, C0067.m0399(var3, 0.45F), true);
            C0327.m1911(C0760.o, var16, var17, var18, var2 * 2.2F * var23, (float)Math.sin((double)var1 * (double)1.5F) * 0.2F, C0067.m0399(var3, 0.9F), true);
            C0327.m1911(C0760.b, var16, var17, var18, var2 * 0.6F, 0.0F, -1, true);
            break;
         case 2:
            Quaternionf var22 = (new Quaternionf()).rotateY(var1 * 1.8F).rotateX(0.35F);
            C0327.m1911(C0760.a, var16, var17, var18, var2 * 3.0F, 0.0F, C0067.m0399(var3, 0.4F), true);
            C0327.BNTrkfYYJnCJ(C0354.c, var16, var17, var18, var2 * 1.3F, var22, C0067.m0399(var3, 0.45F), var4, var2 * 0.08F);
            C0327.m0090(var16, var17 - (double)var2 * 0.9, var18, var2 * 1.1F, var2 * 0.25F, C0067.m0399(var3, 0.6F), C0760.a, var1);
            break;
         case 3:
            float var21 = 1.0F + 0.18F * (float)Math.pow(Math.max((double)0.0F, Math.sin((double)(var1 * 5.0F))), (double)8.0F);
            C0327.m1911(C0760.a, var16, var17, var18, var2 * 2.8F * var21, 0.0F, C0067.m0399(var3, 0.45F), true);
            C0327.m1911(C0760.d, var16, var17, var18, var2 * 1.4F * var21, 0.0F, var4, true);
            break;
         case 4:
            C0327.m1911(C0760.a, var16, var17, var18, var2 * 3.0F, 0.0F, C0067.m0399(var3, 0.4F), true);
            C0327.m1911(C0760.e, var16, var17, var18, var2 * 1.5F, (float)Math.sin((double)var1) * 0.2F, var4, true);
            break;
         case 5:
            C0327.m1911(C0760.a, var16, var17, var18, var2 * 3.0F, 0.0F, C0067.m0399(var3, 0.45F), true);
            C0327.m1911(C0760.c, var16, var17, var18, var2 * 1.5F, var1 * 0.8F, var4, true);
            break;
         default:
            C0327.m1911(C0760.a, var16, var17, var18, var2 * 3.2F, 0.0F, C0067.m0399(var3, 0.5F), true);
            C0327.m1911(C0760.b, var16, var17, var18, var2 * 1.1F, 0.0F, var4, true);

            for(int var24 = 0; var24 < 3; ++var24) {
               double var25 = (double)(var1 * 4.0F) + (double)var24 * 2.094;
               C0327.m1911(C0760.b, var16 + Math.cos(var25) * (double)var2 * 0.9, var17 + Math.sin(var25 * 1.3) * (double)var2 * 0.3, var18 + Math.sin(var25) * (double)var2 * 0.9, var2 * 0.25F, 0.0F, C0067.m0399(var4, 0.9F), true);
            }
      }

   }

   private void m1337(float var1) {
      Iterator var2 = this.f0223.iterator();

      while(var2.hasNext()) {
         C0241 var3 = (C0241)var2.next();
         if (!var3.m0657(var1, 1.2F, false)) {
            var2.remove();
         } else {
            int var4 = C0067.m0399(C0067.m0957(this.f0430.m2586(var3.f4949), -1, 0.35F), var3.m2568());
            C0327.m1911(var3.f5660, var3.f2710, var3.f1535, var3.f4039, var3.f8113, var3.f6615, var4, true);
         }
      }

   }

   static {
      f1690 = f5095[0];
      f1031 = f5095[1];
      f2522 = f5095[2];
      f6791 = f5095[3];
      f2481 = f5095[4];
      f0886 = f5095[5];
      f5291 = f5095[6];
      f0193 = f5095[7];
      f3325 = f5095[8];
      f1804 = f5095[9];
      f0063 = f5095[10];
      f3970 = f5095[11];
      f4679 = f5095[12];
      f2278 = f5095[13];
      f0790 = f5095[14];
      f1132 = f5095[15];
      f4471 = f5095[16];
      f5525 = f5095[17];
      FNHWkJTHPASPgHFUgMQRMAPV = f5095[18];
      f4457 = f5095[19];
      f5007 = f5095[20];
      f5091 = f5095[21];
      f0330 = f5095[22];
      f5856 = f5095[23];
      f0591 = f5095[24];
      f1640 = f5095[25];
      f0996 = f5095[26];
      f5598 = f5095[27];
      f4987 = f5095[28];
      f6061 = f5095[29];
      f1742 = new String[]{f1690, f1031, f2522, f6791, f2481, f0886, f5291, f0193, f3325, f1804, f0063, f3970, f4679, f2278, f0790, f1132, f4471, f5525, FNHWkJTHPASPgHFUgMQRMAPV, f4457, f5007, f5091, f0330, f5856, f0591, f1640, f0996, f5598, f4987, f6061};
      f3774 = f1742[0];
      f2395 = f1742[1];
      f7008 = f1742[2];
      f4993 = f1742[3];
      f5770 = f1742[4];
      f0896 = f1742[5];
      f5389 = f1742[6];
      f1120 = f1742[7];
      f3312 = f1742[8];
      f6168 = f1742[9];
      f7972 = f1742[10];
      f2105 = f1742[11];
      f4053 = f1742[12];
      f8478 = f1742[13];
      f5864 = f1742[14];
      f0657 = f1742[15];
      f4752 = f1742[16];
      f0311 = f1742[17];
      f5619 = f1742[18];
      f0046 = f1742[19];
      f1501 = f1742[20];
      f4085 = f1742[21];
      f2960 = f1742[22];
      f0783 = f1742[23];
      f8315 = f1742[24];
      f2930 = f1742[25];
      f6363 = f1742[26];
      f1147 = f1742[27];
      f0989 = f1742[28];
      f3241 = f1742[29];
   }

   // $FF: synthetic method
   private static int m1845(int var0) {
      return var0 ^ 51069516;
   }
}
