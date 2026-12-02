package com.sakura.modules;

import com.sakura.worldutil.C0039;
import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.worldutil.C0819;
import com.sakura.internal.C0693;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.util.C1046;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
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
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_3417;
import net.minecraft.class_3419;

public class C0838 extends C0667 {
   private final C1004 f7034;
   private final C1046 f5577;
   private final C0918 f0246;
   private final C0918 f3553;
   private final C0918 f4727;
   private final C0918 f2361;
   private final C0702 f7673;
   private final C0365 f1863;
   private final C0365 f3815;
   private final C1046 f6074;
   private final C0918 f6207;
   private final C0918 f8132;
   private final C0702 f8066;
   private final C0365 f4980;
   private final C0365 f5524;
   private final C0365 f5954;
   private final Map f1439;
   private final List f4127;
   private final List f4515;
   private final Random f4314;
   // $FF: synthetic field
   private static final String[] f3904;
   // $FF: synthetic field
   private static final String f7902;
   // $FF: synthetic field
   private static final String f5943;
   // $FF: synthetic field
   private static final String f3219;
   // $FF: synthetic field
   private static final String skGWYFNLAceETLMBkyCUD;
   // $FF: synthetic field
   private static final String f7276;
   // $FF: synthetic field
   private static final String f0137;
   // $FF: synthetic field
   private static final String f4908;
   // $FF: synthetic field
   private static final String f6341;
   // $FF: synthetic field
   private static final String f2193;
   // $FF: synthetic field
   private static final String f6986;
   // $FF: synthetic field
   private static final String f0429;
   // $FF: synthetic field
   private static final String f3525;
   // $FF: synthetic field
   private static final String f1859;
   // $FF: synthetic field
   private static final String f2958;
   // $FF: synthetic field
   private static final String f4165;
   // $FF: synthetic field
   private static final String f0120;
   // $FF: synthetic field
   private static final String f3937;
   // $FF: synthetic field
   private static final String f2057;
   // $FF: synthetic field
   private static final String f7077;
   // $FF: synthetic field
   private static final String f2570;
   // $FF: synthetic field
   private static final String f6847;
   // $FF: synthetic field
   private static final String f0615;
   // $FF: synthetic field
   private static final String f2836;
   // $FF: synthetic field
   private static final String f5021;
   // $FF: synthetic field
   private static final String f1585;
   // $FF: synthetic field
   private static final String f3769;
   // $FF: synthetic field
   private static final String f0685;
   // $FF: synthetic field
   private static final String f0754;
   // $FF: synthetic field
   private static final String f4440;
   // $FF: synthetic field
   private static final String f7770;
   // $FF: synthetic field
   private static final String f5658;
   // $FF: synthetic field
   private static final int f0581 = 901346190;
   // $FF: synthetic field
   private static final String[] f1926 = C0693.m3107("MYiwt0AXb1GvWzLApfchK67wfs7PEDRv5nKFDvZRSBjywmERzpX7N1V4QEdVACF5FtDqehCO1OGkElQRvHpC6I3YpVeEKObngN9g7ErOFpn2N8Y+pbG2pc0ay809wCZW1ciUa7CtKbjpsuoeAuzx1hP3I4CgRcjMmUBH5ewRW5buUPv8XK3DCRpXJ9NagU1ylMFIQOpdpcQLQPlrBg/Cs80ja9uKWgbE/LWW8za8j281Kz+j14MPL/T4WK5TvYzNxvI92Z8yQot/wKGVxj/B5LjFKK8R8aiweuF5uY11vSYB/k9B0O8X3rCAqNIeVaC+GCz/vlKt+H7ZSeLSV0HjqzEl2G8aFn1E3jxO5ZvSWMsKlHKmIl3z26KMCR2hpKTUDAd2N+6T525a3lY9tIOTi5KAbaEDKTWdVuZfe/aIFGFC1TgjlfTQ1P5iJqcSV0UbfA9Rdc6LkuEWoFq2p7fbFFVEwqovlplV8E8/n9bRdi0dWt2o/t+uBzIw2szyd8csJvDsFrbhBIfOiwu5vGj4NBXpyUmczSDX4XZN8Pg1BXb2W95RuLHuTp2Ep5M/8okyWNq+asbxBFeUirlOj7HdzKiFYj496WprdV6+rRkTF37X8pUXaalcmHNMSI3/GtmiF8+auO7+ZidAhd51x3wzdkoy0tuFRSKiOtz36ukmAJ3ab64rDJG3LOvAqnORcC0WgFTozj8JJfoJcRHS9f5Poj/DK4Rqn1c1K2Xye6VdUcm2exnYODRWWxBGNhipO1WILRFqgtUwxier0dU44hi8Rgb6aJGF41sb53aKfM/4T6WUz9ld2QY42sUk0xa6ufbetwxOybmMSqHu0GnVcW/1Fdy7/pUbzARUrX4NvxdV1o9WNW69ykuBs8kI3PsI2yR4RrS20wAYhO6swlnfuDoOE0L3qPTmzWZtVwKR4RerVV8TiW367IxwVv53hOGe4erDxUoC761t8/B9eztlcf3jm/ffd3JByregeLJl+H5W7TGAajVDkPs=");
   // $FF: synthetic field
   private static final String f5346;
   // $FF: synthetic field
   private static final String f5623;
   // $FF: synthetic field
   private static final String f6792;
   // $FF: synthetic field
   private static final String f6189;
   // $FF: synthetic field
   private static final String f5809;
   // $FF: synthetic field
   private static final String f4139;
   // $FF: synthetic field
   private static final String f0425;
   // $FF: synthetic field
   private static final String f4113;
   // $FF: synthetic field
   private static final String f5295;
   // $FF: synthetic field
   private static final String tyjcddroxdUM;
   // $FF: synthetic field
   private static final String f2864;
   // $FF: synthetic field
   private static final String f7612;
   // $FF: synthetic field
   private static final String f3647;
   // $FF: synthetic field
   private static final String f1629;
   // $FF: synthetic field
   private static final String f1628;
   // $FF: synthetic field
   private static final String f1414;
   // $FF: synthetic field
   private static final String f1977;
   // $FF: synthetic field
   private static final String f1637;
   // $FF: synthetic field
   private static final String f1828;
   // $FF: synthetic field
   private static final String f6572;
   // $FF: synthetic field
   private static final String f5052;
   // $FF: synthetic field
   private static final String f4950;
   // $FF: synthetic field
   private static final String f1068;
   // $FF: synthetic field
   private static final String f7057;
   // $FF: synthetic field
   private static final String f3814;
   // $FF: synthetic field
   private static final String f2799;
   // $FF: synthetic field
   private static final String f3930;
   // $FF: synthetic field
   private static final String f3328;
   // $FF: synthetic field
   private static final String f4307;
   // $FF: synthetic field
   private static final String f5378;
   // $FF: synthetic field
   private static final String f1806;

   public C0838() {
      super(f7902, f5943, C0418.a, C0574.C);
      this.f7034 = (C1004)this.m1867(new C1004(f3219, skGWYFNLAceETLMBkyCUD, new String[]{skGWYFNLAceETLMBkyCUD, f7276, f0137, f4908, f6341, f2193, f6986, f0429, f3525}));
      this.f5577 = (C1046)this.m1867(new C1046(f1859));
      this.f0246 = (C0918)this.f5577.m1867(new C0918(f2958, (double)1.0F, 0.4, (double)3.0F, 0.05, f4165));
      this.f3553 = (C0918)this.f5577.m1867(new C0918(f0120, 1.1, 0.4, (double)4.0F, 0.05, f3937));
      this.f4727 = (C0918)this.f5577.m1867(new C0918(f2057, (double)9.0F, (double)4.0F, (double)20.0F, (double)1.0F));
      this.f2361 = (C0918)this.f5577.m1867(new C0918(f7077, (double)1.0F, 0.2, (double)4.0F, 0.1, f4165));
      this.f7673 = (C0702)this.f5577.m1867(new C0702(f2570, -854785, false));
      this.f1863 = (C0365)this.f5577.m1867(new C0365(f6847, true));
      this.f3815 = (C0365)this.f5577.m1867(new C0365(f0615, false));
      this.f6074 = (C1046)this.m1867(new C1046(f2836));
      this.f6207 = (C0918)this.f6074.m1867(new C0918(f5021, (double)1.0F, 0.1, (double)4.0F, 0.1, f4165));
      this.f8132 = (C0918)this.f6074.m1867(new C0918(f1585, (double)1.0F, 0.3, (double)3.0F, 0.05, f4165));
      this.f8066 = (C0702)this.f6074.m1867(new C0702(f3769, -7354113, false));
      this.f4980 = (C0365)this.f6074.m1867(new C0365(f0685, true));
      this.f5524 = (C0365)this.f6074.m1867(new C0365(f0754, false));
      this.f5954 = (C0365)this.m1867(new C0365(f4440, false));
      this.f1439 = new HashMap();
      this.f4127 = new ArrayList();
      this.f4515 = new ArrayList();
      this.f4314 = new Random();
      this.f5524.m1426(() -> this.f7034.m0707(f4908) || this.f7034.m0707(skGWYFNLAceETLMBkyCUD));
   }

   public String m1624() {
      return this.f7034.m0707(skGWYFNLAceETLMBkyCUD) && f2862.field_1724 != null ? this.m2742(f2862.field_1724).makeConcatWithConstants<invokedynamic>(this.m2742(f2862.field_1724)) : (String)this.f7034.m1445();
   }

   protected void m0250() {
      this.f1439.clear();
      this.f4127.clear();
      this.f4515.clear();
   }

   private String m2742(class_1657 var1) {
      if (!this.f7034.m0707(skGWYFNLAceETLMBkyCUD)) {
         return (String)this.f7034.m1445();
      } else {
         float var2 = var1.method_6032() / Math.max(1.0F, var1.method_6063());
         if (var2 < 0.3F) {
            return f4908;
         } else if (var1 == f2862.field_1724 && C0039.m2908(false, 4000L, false) != null) {
            return f7276;
         } else if (var1 == f2862.field_1724 && C0039.m1886() >= 3) {
            return f2193;
         } else if (var1.method_73183().method_8532() % 24000L > 13000L && var1.method_73183().method_8532() % 24000L < 23000L) {
            return f0137;
         } else {
            return var2 >= 0.99F ? f0429 : f6341;
         }
      }
   }

   public void m0925(WorldRenderContext var1, float var2) {
      if (f2862.field_1724 != null && f2862.field_1687 != null) {
         double var3 = C0705.m1166();
         float var5 = Math.min(0.05F, C0705.m0619());
         if (!this.f3815.m0946() && f2862.field_1690.method_31044().method_31034()) {
            this.m2355(f2862.field_1724, var2, var5, var3);
         } else {
            this.m3063(f2862.field_1724, var2, var5, var3, 0.0F);
         }

         if (this.f5954.m0946()) {
            int var6 = 0;

            for(class_1657 var8 : f2862.field_1687.method_18456()) {
               if (var8 != f2862.field_1724 && !var8.method_5767() && !(var8.method_5858(f2862.field_1724) > (double)1600.0F)) {
                  this.m3063(var8, var2, var5, var3, (float)(var6 + 1) * 0.3F);
                  ++var6;
                  if (var6 >= 8) {
                     break;
                  }
               }
            }
         }

         this.f1439.values().removeIf((var2x) -> var3 - var2x.mLW2Hpa2BzwdjoCWSszKu > (double)3.0F);
         this.m1883(var5, var3);
      }
   }

   private com_sakura_ROOT.modules.C0419 m0554(class_1657 var1, float var2, float var3, double var4) {
      com_sakura_ROOT.modules.C0419 var6 = (com_sakura_ROOT.modules.C0419)this.f1439.computeIfAbsent(var1.method_5628(), (var0) -> new com_sakura_ROOT.modules.C0419());
      var6.mLW2Hpa2BzwdjoCWSszKu = var4;
      class_243 var7 = var1.method_30950(var2).method_1031((double)0.0F, (double)(var1.method_17682() + this.f3553.m2298()), (double)0.0F);
      if (var6.YHGq7Q4yygKRSmkeW != null && !(var6.YHGq7Q4yygKRSmkeW.method_1025(var7) > (double)100.0F)) {
         var6.YHGq7Q4yygKRSmkeW = var6.YHGq7Q4yygKRSmkeW.method_1019(var7.method_1020(var6.YHGq7Q4yygKRSmkeW).method_1021((double)1.0F - Math.exp((double)(-5.0F * this.f2361.m2298() * var3))));
      } else {
         var6.YHGq7Q4yygKRSmkeW = var7;
      }

      return var6;
   }

   private void m2355(class_1657 var1, float var2, float var3, double var4) {
      com_sakura_ROOT.modules.C0419 var6 = this.m0554(var1, var2, var3, var4);
      this.m1742(var1, var6, this.m2742(var1), var3, var4);
   }

   private void m3063(class_1657 var1, float var2, float var3, double var4, float var6) {
      com_sakura_ROOT.modules.C0419 var7 = this.m0554(var1, var2, var3, var4);
      String var8 = this.m2742(var1);
      float var9 = this.f0246.m2298();
      double var10 = var4 + (double)(var6 * 10.0F);
      if (var8.equals(f0429)) {
         this.m1059(var7.YHGq7Q4yygKRSmkeW, var9, (float)var10);
      } else if (var8.equals(f3525)) {
         this.m1518(var7.YHGq7Q4yygKRSmkeW, var9, var1, var2);
         this.m3339(var7.YHGq7Q4yygKRSmkeW.method_1031(-0.9 * (double)var9, -0.15, (double)0.0F), var9 * 0.55F, var10, false, 0.0F);
         this.m3339(var7.YHGq7Q4yygKRSmkeW.method_1031(0.9 * (double)var9, -0.15, (double)0.0F), var9 * 0.55F, var10 + (double)3.0F, false, 0.0F);
      } else {
         boolean var12 = var8.equals(f4908);
         float var13 = var12 ? (float)Math.max((double)0.0F, (double)1.0F - (var4 - var7.hbhjVpzeYQYSRN39) / (double)0.25F) : 0.0F;
         this.m3339(var7.YHGq7Q4yygKRSmkeW, var9, var10, var12 && this.f1863.m0946(), var13);
      }

      this.m1742(var1, var7, var8, var3, var4);
      if (var8.equals(f4908)) {
         this.m0342(var1, var7, var4);
      }

   }

   private void m3339(class_243 var1, float var2, double var3, boolean var5, float var6) {
      int var7 = this.f4727.m1886();
      int var8 = this.f7673.m0222();
      if (var5) {
         var8 = C0067.m0957(var8, -12959918, 0.75F);
      }

      if (var6 > 0.0F) {
         var8 = C0067.m0957(var8, -1, var6);
      }

      Random var9 = new Random(1234L);

      for(int var10 = 0; var10 < var7; ++var10) {
         double var11 = (var9.nextDouble() - (double)0.5F) * (double)1.5F * (double)var2;
         double var13 = (var9.nextDouble() - (double)0.5F) * 0.8 * (double)var2;
         double var15 = (var9.nextDouble() - 0.3) * 0.35 * (double)var2 + Math.sin(var3 * 0.8 + (double)var10) * 0.04;
         float var17 = (float)((0.7 + var9.nextDouble() * 0.6) * (double)var2 * ((double)1.0F + 0.05 * Math.sin(var3 * 1.3 + (double)(var10 * 2))));
         int var18 = C0067.m2493(var8, (float)(0.82 + 0.18 * (var15 / (0.35 * (double)var2) + 0.3)));
         C0327.m1911(C0760.a, var1.field_1352 + var11, var1.field_1351 + var15, var1.field_1350 + var13, var17 * 1.7F, 0.0F, C0067.m0399(var18, 0.9F), false);
      }

      if (var6 > 0.0F) {
         C0327.m1911(C0760.a, var1.field_1352, var1.field_1351, var1.field_1350, 4.0F * var2, 0.0F, C0067.m0399(-1511169, var6 * 0.6F), true);
      }

   }

   private void m1059(class_243 var1, float var2, float var3) {
      int var4 = C0819.m0946() ? C0819.m0511(0.0F) : -10166;
      C0327.m1911(C0760.a, var1.field_1352, var1.field_1351, var1.field_1350, 2.6F * var2, 0.0F, C0067.m0399(var4, 0.55F), true);
      C0327.m1911(C0760.b, var1.field_1352, var1.field_1351, var1.field_1350, 0.8F * var2, 0.0F, C0067.m0957(var4, -1, 0.4F), true);

      for(int var5 = 0; var5 < 12; ++var5) {
         double var6 = (double)var3 * 0.6 + (double)var5 * Math.PI / (double)6.0F;
         double var8 = (double)0.5F * (double)var2;
         double var10 = (var5 % 2 == 0 ? 0.95 : (double)0.75F) * (double)var2;
         C0327.m2492(var1.field_1352 + Math.cos(var6) * var8, var1.field_1351 + Math.sin(var6) * var8, var1.field_1350, var1.field_1352 + Math.cos(var6) * var10, var1.field_1351 + Math.sin(var6) * var10, var1.field_1350, 0.06F * var2, C0067.m0399(var4, 0.85F));
      }

   }

   private void m1518(class_243 var1, float var2, class_1657 var3, float var4) {
      class_243 var5 = C0327.m2165();
      double var6 = var1.field_1352 - var5.field_1352;
      double var8 = var1.field_1350 - var5.field_1350;
      double var10 = Math.max(1.0E-6, Math.hypot(var6, var8));
      double var12 = -var8 / var10;
      double var14 = var6 / var10;
      int[] var16 = new int[]{-46518, -26052, -7350, -10682518, -11880193, -9806593, -3908353};
      byte var17 = 24;

      for(int var18 = 0; var18 < var16.length; ++var18) {
         double var19 = ((double)1.0F - (double)var18 * 0.07) * (double)var2;
         double[] var21 = new double[var17 + 1];
         double[] var22 = new double[var17 + 1];
         double[] var23 = new double[var17 + 1];
         float[] var24 = new float[var17 + 1];
         int[] var25 = new int[var17 + 1];

         for(int var26 = 0; var26 <= var17; ++var26) {
            double var27 = Math.PI * (double)var26 / (double)var17;
            var21[var26] = var1.field_1352 + var12 * Math.cos(var27) * var19;
            var22[var26] = var1.field_1351 - 0.2 + Math.sin(var27) * var19;
            var23[var26] = var1.field_1350 + var14 * Math.cos(var27) * var19;
            var24[var26] = 0.09F * var2;
            var25[var26] = C0067.m0399(C0819.m0946() ? C0819.m0511((float)var18 / 7.0F) : var16[var18], 0.85F);
         }

         C0327.m2274(var21, var22, var23, var17 + 1, var24, var25, C0760.b);
      }

   }

   private void m0342(class_1657 var1, com_sakura_ROOT.modules.C0419 var2, double var3) {
      if (var3 - var2.hbhjVpzeYQYSRN39 > 1.2 && this.f4314.nextFloat() < 0.012F) {
         var2.hbhjVpzeYQYSRN39 = var3;
         var2.HFJUhwmscV9Z6VbM = this.f4314.nextLong();
         if (this.f5524.m0946() && f2862.field_1687 != null) {
            f2862.field_1687.method_8486(var2.YHGq7Q4yygKRSmkeW.field_1352, var2.YHGq7Q4yygKRSmkeW.field_1351, var2.YHGq7Q4yygKRSmkeW.field_1350, class_3417.field_14865, class_3419.field_15252, 0.25F, 1.6F, false);
         }
      }

      double var5 = var3 - var2.hbhjVpzeYQYSRN39;
      if (var5 < 0.18) {
         Random var7 = new Random(var2.HFJUhwmscV9Z6VbM + (long)(var3 * (double)25.0F));
         double var8 = var2.YHGq7Q4yygKRSmkeW.field_1352 + (var7.nextDouble() - (double)0.5F) * (double)this.f0246.m2298();
         double var10 = var2.YHGq7Q4yygKRSmkeW.field_1350 + (var7.nextDouble() - (double)0.5F) * (double)this.f0246.m2298();
         double var12 = var1.method_23318();
         C0276.m2632(var2.YHGq7Q4yygKRSmkeW.field_1352, var2.YHGq7Q4yygKRSmkeW.field_1351 - 0.2, var2.YHGq7Q4yygKRSmkeW.field_1350, var8, var12, var10, -4204289, 0.8F * this.f0246.m2298(), true);
         C0327.m2879(C0760.a, var8, var12 + 0.03, var10, 1.5F, 0.0F, C0067.m0399(-4204289, 0.6F), true);
      }

   }

   private void m1742(class_1657 var1, com_sakura_ROOT.modules.C0419 var2, String var3, float var4, double var5) {
      if (!var3.equals(f0429) && !var3.equals(f3525)) {
         byte var10 = -1;
         switch (var3.hashCode()) {
            case -515601240:
               if (var3.equals(f6986)) {
                  var10 = 3;
               }
               break;
            case 2539444:
               if (var3.equals(f7276)) {
                  var10 = 0;
               }
               break;
            case 2581923:
               if (var3.equals(f0137)) {
                  var10 = 2;
               }
               break;
            case 80218313:
               if (var3.equals(f4908)) {
                  var10 = 1;
               }
         }

         byte var10000;
         switch (var10) {
            case 0:
            case 1:
               var10000 = 45;
               break;
            case 2:
               var10000 = 14;
               break;
            case 3:
               var10000 = 20;
               break;
            default:
               var10000 = 6;
         }

         double var7 = (double)((float)var10000 * this.f6207.m2298() * this.f0246.m2298());
         double var9 = var7 * (double)var4;
         int var11 = (int)var9 + (this.f4314.nextDouble() < var9 - (double)((int)var9) ? 1 : 0);

         for(int var12 = 0; var12 < var11; ++var12) {
            this.m1195(var1, var2, var3);
         }

         while(this.f4127.size() > Math.min(700, C0834.m2285() + 200)) {
            this.f4127.remove(0);
         }

      } else {
         if (var3.equals(f0429) && this.f4314.nextFloat() < var4 * 3.0F * this.f6207.m2298()) {
            this.m1195(var1, var2, f5658);
         }

      }
   }

   private void m1195(class_1657 var1, com_sakura_ROOT.modules.C0419 var2, String var3) {
      com_sakura_ROOT.modules.C0517 var4 = new com_sakura_ROOT.modules.C0517();
      var4.M8oVW4g6p9WE8r = var3;
      float var5 = this.f0246.m2298();
      var4.f2710 = var2.YHGq7Q4yygKRSmkeW.field_1352 + (this.f4314.nextDouble() - (double)0.5F) * 1.3 * (double)var5;
      var4.f1535 = var2.YHGq7Q4yygKRSmkeW.field_1351 - 0.2;
      var4.f4039 = var2.YHGq7Q4yygKRSmkeW.field_1350 + (this.f4314.nextDouble() - (double)0.5F) * 0.7 * (double)var5;
      var4.RWowZyNQZ277EmQA8E9 = var1.method_23318();
      float var6 = this.f8132.m2298();
      byte var8 = -1;
      switch (var3.hashCode()) {
         case -2137389811:
            if (var3.equals(f6341)) {
               var8 = 1;
            }
            break;
         case -515601240:
            if (var3.equals(f6986)) {
               var8 = 3;
            }
            break;
         case -347056906:
            if (var3.equals(f5658)) {
               var8 = 4;
            }
            break;
         case 2581923:
            if (var3.equals(f0137)) {
               var8 = 0;
            }
            break;
         case 80204865:
            if (var3.equals(f2193)) {
               var8 = 2;
            }
      }

      switch (var8) {
         case 0:
            var4.f5660 = C0760.g;
            var4.f0528 = -0.8;
            var4.f8113 = 0.1F * var6;
            var4.Xr9UTVaRtGCtfy = -1;
            var4.f0231 = (this.f4314.nextFloat() - 0.5F) * 3.0F;
            break;
         case 1:
            var4.f5660 = C0760.d;
            var4.f0528 = (double)-0.5F;
            var4.f8113 = 0.14F * var6;
            var4.Xr9UTVaRtGCtfy = C0819.m0946() ? C0819.m0511(this.f4314.nextFloat()) : -36946;
            break;
         case 2:
            var4.f5660 = C0760.c;
            var4.f0528 = -0.7;
            var4.f8113 = 0.13F * var6;
            var4.Xr9UTVaRtGCtfy = C0819.m0946() ? C0819.m0511(this.f4314.nextFloat()) : -8090;
            var4.f0231 = (this.f4314.nextFloat() - 0.5F) * 5.0F;
            break;
         case 3:
            var4.f5660 = C0760.h;
            var4.f0528 = -0.9;
            var4.f5211 = (this.f4314.nextDouble() - (double)0.5F) * 0.8;
            var4.f4740 = (this.f4314.nextDouble() - (double)0.5F) * 0.8;
            var4.f8113 = 0.1F * var6;
            var4.Xr9UTVaRtGCtfy = C0067.m0449(this.f4314.nextFloat(), 0.7F, 1.0F, 255);
            var4.f0231 = (this.f4314.nextFloat() - 0.5F) * 14.0F;
            break;
         case 4:
            var4.f5660 = C0760.l;
            var4.f0528 = -0.4;
            var4.f8113 = 0.09F * var6;
            var4.Xr9UTVaRtGCtfy = -5720;
            break;
         default:
            var4.f5660 = C0760.b;
            var4.f0528 = (double)-7.0F;
            var4.f8113 = 0.07F * var6;
            var4.Xr9UTVaRtGCtfy = this.f8066.m0222();
      }

      var4.f3370 = 6.0F;
      var4.f4949 = this.f4314.nextFloat();
      this.f4127.add(var4);
   }

   private void m1883(float var1, double var2) {
      Iterator var4 = this.f4127.iterator();

      while(var4.hasNext()) {
         com_sakura_ROOT.modules.C0517 var5 = (com_sakura_ROOT.modules.C0517)var4.next();
         var5.f1581 += var1;
         if (var5.M8oVW4g6p9WE8r.equals(f0137) || var5.M8oVW4g6p9WE8r.equals(f6341) || var5.M8oVW4g6p9WE8r.equals(f6986)) {
            var5.f5211 += Math.sin((double)var5.f1581 * (double)2.5F + (double)(var5.f4949 * 6.0F)) * (double)var1 * 0.8;
         }

         var5.f2710 += var5.f5211 * (double)var1;
         var5.f1535 += var5.f0528 * (double)var1;
         var5.f4039 += var5.f4740 * (double)var1;
         var5.f6615 += var5.f0231 * var1;
         if (!(var5.f1535 <= var5.RWowZyNQZ277EmQA8E9 + 0.02) && !(var5.f1581 > var5.f3370)) {
            float var6 = Math.min(1.0F, var5.f1581 * 4.0F);
            if (!var5.M8oVW4g6p9WE8r.equals(f7276) && !var5.M8oVW4g6p9WE8r.equals(f4908)) {
               C0327.m1911(var5.f5660, var5.f2710, var5.f1535, var5.f4039, var5.f8113, var5.f6615, C0067.m0399(var5.Xr9UTVaRtGCtfy, var6), !var5.M8oVW4g6p9WE8r.equals(f6986));
            } else {
               double[] var7 = new double[]{var5.f2710, var5.f2710};
               double[] var8 = new double[]{var5.f1535 + 0.28 * (double)this.f8132.m2298(), var5.f1535};
               double[] var9 = new double[]{var5.f4039, var5.f4039};
               C0327.m2274(var7, var8, var9, 2, new float[]{0.01F, var5.f8113}, new int[]{C0067.m2644(var5.Xr9UTVaRtGCtfy, 0), C0067.m0399(var5.Xr9UTVaRtGCtfy, 0.8F * var6)}, C0760.b);
            }
         } else {
            if (this.f4980.m0946() && (var5.M8oVW4g6p9WE8r.equals(f7276) || var5.M8oVW4g6p9WE8r.equals(f4908)) && this.f4314.nextFloat() < 0.6F) {
               this.f4515.add(new double[]{var5.f2710, var5.RWowZyNQZ277EmQA8E9 + 0.02, var5.f4039, var2});
            }

            var4.remove();
         }
      }

      while(this.f4515.size() > 120) {
         this.f4515.remove(0);
      }

      Iterator var10 = this.f4515.iterator();

      while(var10.hasNext()) {
         double[] var11 = (double[])var10.next();
         float var12 = (float)((var2 - var11[3]) / 0.35);
         if (var12 >= 1.0F) {
            var10.remove();
         } else {
            C0327.m0090(var11[0], var11[1], var11[2], 0.05F + var12 * 0.22F, 0.03F, C0067.m0399(this.f8066.m0222(), (1.0F - var12) * 0.7F), C0760.b, 0.0F);
         }
      }

   }

   static {
      f5346 = f1926[0];
      f5623 = f1926[1];
      f6792 = f1926[2];
      f6189 = f1926[3];
      f5809 = f1926[4];
      f4139 = f1926[5];
      f0425 = f1926[6];
      f4113 = f1926[7];
      f5295 = f1926[8];
      tyjcddroxdUM = f1926[9];
      f2864 = f1926[10];
      f7612 = f1926[11];
      f3647 = f1926[12];
      f1629 = f1926[13];
      f1628 = f1926[14];
      f1414 = f1926[15];
      f1977 = f1926[16];
      f1637 = f1926[17];
      f1828 = f1926[18];
      f6572 = f1926[19];
      f5052 = f1926[20];
      f4950 = f1926[21];
      f1068 = f1926[22];
      f7057 = f1926[23];
      f3814 = f1926[24];
      f2799 = f1926[25];
      f3930 = f1926[26];
      f3328 = f1926[27];
      f4307 = f1926[28];
      f5378 = f1926[29];
      f1806 = f1926[30];
      f3904 = new String[]{f5346, f5623, f6792, f6189, f5809, f4139, f0425, f4113, f5295, tyjcddroxdUM, f2864, f7612, f3647, f1629, f1628, f1414, f1977, f1637, f1828, f6572, f5052, f4950, f1068, f7057, f3814, f2799, f3930, f3328, f4307, f5378, f1806};
      f7902 = f3904[0];
      f5943 = f3904[1];
      f3219 = f3904[2];
      skGWYFNLAceETLMBkyCUD = f3904[3];
      f7276 = f3904[4];
      f0137 = f3904[5];
      f4908 = f3904[6];
      f6341 = f3904[7];
      f2193 = f3904[8];
      f6986 = f3904[9];
      f0429 = f3904[10];
      f3525 = f3904[11];
      f1859 = f3904[12];
      f2958 = f3904[13];
      f4165 = f3904[14];
      f0120 = f3904[15];
      f3937 = f3904[16];
      f2057 = f3904[17];
      f7077 = f3904[18];
      f2570 = f3904[19];
      f6847 = f3904[20];
      f0615 = f3904[21];
      f2836 = f3904[22];
      f5021 = f3904[23];
      f1585 = f3904[24];
      f3769 = f3904[25];
      f0685 = f3904[26];
      f0754 = f3904[27];
      f4440 = f3904[28];
      f7770 = f3904[29];
      f5658 = f3904[30];
   }

   // $FF: synthetic method
   private static CallSite m1947(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f3904[var3] + var4;
   }

   // $FF: synthetic method
   private static int m1416(int var0) {
      return var0 ^ 1685341004;
   }
}
