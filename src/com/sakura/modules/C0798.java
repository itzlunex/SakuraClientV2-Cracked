package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0393;
import com.sakura.worldutil.C0705;
import com.sakura.internal.C0363;
import com.sakura.util.C0085;
import com.sakura.util.C0365;
import com.sakura.util.C0560;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.events.Events;
import com.sakura.render.C0327;
import com.sakura.render.C0354;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import com.sakura.shaders.C1039;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_2338;
import net.minecraft.class_2464;
import net.minecraft.class_2680;
import net.minecraft.class_332;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_761;
import org.joml.Quaternionf;

public class C0798 extends C1030 {
   public static C0798 f3054;
   private final C0560 f6500;
   private final C0085 f1618;
   private final C0918 f8375;
   private final C0918 f6575;
   private final C0918 f7873;
   private final C0918 f6523;
   private final C0365 f7347;
   private final C0365 f1052;
   private final C0918 f2528;
   private final C0365 f0421;
   private final C0365 f8457;
   private final C1004 f2699;
   private final C0918 f3185;
   private final C0702 f3737;
   private final List f8410;
   private final List f7110;
   private final List f4790;
   private final List f2330;
   private final Random f2266;
   private double f8437;
   private int f3780;
   private double f2951;
   private double f8160;
   private float f5132;
   // $FF: synthetic field
   private static final String[] f2098;
   // $FF: synthetic field
   private static final String f5208;
   // $FF: synthetic field
   private static final String f3022;
   // $FF: synthetic field
   private static final String f3849;
   // $FF: synthetic field
   private static final String f2360;
   // $FF: synthetic field
   private static final String f7561;
   // $FF: synthetic field
   private static final String f2367;
   // $FF: synthetic field
   private static final String f5710;
   // $FF: synthetic field
   private static final String f2426;
   // $FF: synthetic field
   private static final String f0341;
   // $FF: synthetic field
   private static final String f8283;
   // $FF: synthetic field
   private static final String f7787;
   // $FF: synthetic field
   private static final String f4901;
   // $FF: synthetic field
   private static final String f8225;
   // $FF: synthetic field
   private static final String f2310;
   // $FF: synthetic field
   private static final String f5765;
   // $FF: synthetic field
   private static final String f7116;
   // $FF: synthetic field
   private static final String f6630;
   // $FF: synthetic field
   private static final String f0364;
   // $FF: synthetic field
   private static final String f2030;
   // $FF: synthetic field
   private static final String f3846;
   // $FF: synthetic field
   private static final String f5662;
   // $FF: synthetic field
   private static final String f7881;
   // $FF: synthetic field
   private static final String f0600;
   // $FF: synthetic field
   private static final int f5170 = 565409993;
   // $FF: synthetic field
   private static final int f7698 = -838521581;
   // $FF: synthetic field
   private static final int f6228 = 1506805105;
   // $FF: synthetic field
   private static final String[] f6355 = C0363.m2571("UAarFj90noxBImYr0QXkO8YUWk699uZqPcsomHnNxKkThZdBzNQ6yZ1dWomrmWfO5vZuvMvSpK/eAEAhDvY5G/q7ikfk3OE6STNFPkqN2exHc/bmAoJZpgyIP39GIV0v+3SpNEA5lmTBx4MIg+vWrRaPcNX31Yo300JUAQCm9YNZB2fMSN02KWupCpA6oersz2ELXJdH3VZSBX0sFK1d7E4WdtiUveeqoX3gPaj03cCqT1JX0o314q7XJhXMKY78jaSsXNwrxKVqaaj3458cLZ4IL80XGWnm0Jz669qbGdMOJs1ptkm7R2jrSFBgp9zfbyVeEv83P5NZM1QexCeJAMALMPn/XPbqvJbGrRLtGYBW3rwFXXxZJjRTo90sWNfRIqSn5yB4Mwi2DR9DGUwlfbE6aI+gTOtiz47bNxLBPpk2qIdTazN9715+wLhx3Ut6Dz6NihLnozJOTO83gOHF+K2BpoiexKWD4uqq/7OzAt2iAHjzAf/V4dpkOfMHdtW5Z4BfNCLqqz3NyLiBFzD+Cvh0SNrGMOE6tMWshCQekrEpHB9ZD8fd+uTXSRRXaOfs739o4z4zJopaP6rXP5c/JCmTJuK+13zfUcKMNDN8eJlKHRHyZiiWc0zc/kKyfXWMOtXQvJE4zSLAwkXNYQJhbaCvt+IZ/oioAk3VT/ndSG85POufLgxxKOnidz946AZlRp4nyWk/3/P5lWdxTLymg7oKYRXMqpDH2BYa8EbzPTfoHlErHHFB2u8QrVDRL9etvbchyXjQe/I8P4xPLQWpFLjaTb4FmSjXDpxk6vvVNM7vDJCj3uXlk95S/xbaoUMPKEqb2yUpn3b11wqdFWDcXt1bnAE=");
   // $FF: synthetic field
   private static final String f6618;
   // $FF: synthetic field
   private static final String f1456;
   // $FF: synthetic field
   private static final String f2884;
   // $FF: synthetic field
   private static final String f4430;
   // $FF: synthetic field
   private static final String f5682;
   // $FF: synthetic field
   private static final String f2196;
   // $FF: synthetic field
   private static final String f6362;
   // $FF: synthetic field
   private static final String f4556;
   // $FF: synthetic field
   private static final String f0747;
   // $FF: synthetic field
   private static final String f3711;
   // $FF: synthetic field
   private static final String f6866;
   // $FF: synthetic field
   private static final String f0106;
   // $FF: synthetic field
   private static final String f4506;
   // $FF: synthetic field
   private static final String f5688;
   // $FF: synthetic field
   private static final String f1018;
   // $FF: synthetic field
   private static final String f3530;
   // $FF: synthetic field
   private static final String f3565;
   // $FF: synthetic field
   private static final String f8012;
   // $FF: synthetic field
   private static final String f5336;
   // $FF: synthetic field
   private static final String f6264;
   // $FF: synthetic field
   private static final String f2202;
   // $FF: synthetic field
   private static final String f4826;
   // $FF: synthetic field
   private static final String f3130;

   public C0798() {
      super(f5208, f3022, C0418.e, C0574.t);
      this.f6500 = (C0560)this.m1867(new C0560(f3849));
      this.f1618 = (C0085)this.m1867(new C0085(f2360, () -> this.m0425(true)));
      this.f8375 = (C0918)this.m1867(new C0918(f7561, (double)3.0F, (double)0.0F, (double)10.0F, (double)1.0F, f2367));
      this.f6575 = (C0918)this.m1867(new C0918(f5710, 1.4, (double)0.5F, (double)4.0F, 0.1, f2426));
      this.f7873 = (C0918)this.m1867(new C0918(f0341, (double)60.0F, (double)0.0F, (double)200.0F, (double)5.0F));
      this.f6523 = (C0918)this.m1867(new C0918(f8283, (double)120.0F, (double)0.0F, (double)400.0F, (double)10.0F));
      this.f7347 = (C0365)this.m1867(new C0365(f7787, true));
      this.f1052 = (C0365)this.m1867(new C0365(f4901, true));
      this.f2528 = (C0918)this.m1867(new C0918(f8225, 0.9, (double)0.0F, (double)1.5F, 0.05));
      this.f0421 = (C0365)this.m1867(new C0365(f2310, true));
      this.f8457 = (C0365)this.m1867(new C0365(f5765, true));
      this.f2699 = (C1004)this.m1867(new C1004(f7116, f6630, new String[]{f6630, f0364, f2030}));
      this.f3185 = (C0918)this.m1867(new C0918(f3846, (double)4.0F, (double)1.0F, (double)20.0F, (double)1.0F, f2367));
      this.f3737 = (C0702)this.m1867(new C0702(f5662, -38358, false));
      this.f8410 = new ArrayList();
      this.f7110 = new ArrayList();
      this.f4790 = new ArrayList();
      this.f2330 = new ArrayList();
      this.f2266 = new Random();
      this.f8437 = (double)-1.0F;
      this.f2951 = (double)-1.0F;
      this.f8160 = (double)-1.0F;
      f3054 = this;
      this.f3185.m1426(() -> this.f2699.m0707(f2030));
   }

   public boolean m2510() {
      return true;
   }

   public String m1624() {
      return this.f8437 >= (double)0.0F ? f7881 : null;
   }

   protected void m0250() {
      this.f8437 = (double)-1.0F;
      this.f2951 = (double)-1.0F;
      this.f8160 = (double)-1.0F;
      this.f8410.clear();
      this.f7110.clear();
      this.f4790.clear();
      this.m3152();
   }

   public void m1381(int var1) {
      if (this.f6500.m1791() >= 0 && var1 == this.f6500.m1791()) {
         if (this.f8437 >= (double)0.0F) {
            this.f8437 = (double)-1.0F;
         } else {
            this.m0425(false);
         }
      }

   }

   private void m0425(boolean var1) {
      if (f2862.field_1724 != null) {
         this.f8437 = C0705.m1166();
         this.f3780 = -1;
         if (var1 || this.f8375.m1886() == 0) {
            this.m0099();
         }

      }
   }

   public void m1252() {
      double var1 = C0705.m1166();
      if (this.f8437 >= (double)0.0F) {
         int var3 = (int)Math.ceil((double)this.f8375.m1886() - (var1 - this.f8437));
         if (var3 != this.f3780 && var3 > 0) {
            this.f3780 = var3;
            if (this.f8457.m0946() && f2862.field_1687 != null && f2862.field_1724 != null) {
               f2862.field_1687.method_8486(f2862.field_1724.method_23317(), f2862.field_1724.method_23318(), f2862.field_1724.method_23321(), (class_3414)class_3417.field_15204.comp_349(), class_3419.field_15248, 0.8F, 1.4F, false);
            }
         }

         if (var1 - this.f8437 >= (double)this.f8375.m1886()) {
            this.m0099();
         }
      }

      if (this.f8160 >= (double)0.0F && var1 >= this.f8160) {
         this.f8160 = (double)-1.0F;
         this.m3152();
      }

   }

   private void m0099() {
      this.f8437 = (double)-1.0F;
      this.f2951 = C0705.m1166();
      this.f5132 = 1.0F;
      if (f2862.field_1724 != null && f2862.field_1687 != null) {
         double var1 = f2862.field_1724.method_23317();
         double var3 = f2862.field_1724.method_23318() + (double)f2862.field_1724.method_17682() * 0.4;
         double var5 = f2862.field_1724.method_23321();
         float var7 = this.f6575.m2298();
         C0393.m2397(this.f2528.m2298() * var7);
         if (this.f8457.m0946()) {
            f2862.field_1687.method_8486(var1, var3, var5, (class_3414)class_3417.field_15152.comp_349(), class_3419.field_15248, 1.2F, 0.7F, false);
         }

         if (this.f1052.m0946()) {
            this.f4790.add(new double[]{var1, f2862.field_1724.method_23318() + 0.1, var5, this.f2951});
         }

         int var8 = this.f7873.m1886();
         class_2338.class_2339 var9 = new class_2338.class_2339();
         int var10 = 0;

         for(int var11 = 0; var10 < var8 && var11 < var8 * 6; ++var10) {
            ++var11;
            double var12 = this.f2266.nextDouble() * Math.PI * (double)2.0F;
            double var14 = this.f2266.nextDouble() * (double)4.0F + (double)0.5F;
            int var16 = (int)Math.floor(var1 + Math.cos(var12) * var14);
            int var17 = (int)Math.floor(var5 + Math.sin(var12) * var14);
            int var18 = (int)Math.floor(f2862.field_1724.method_23318());
            class_2680 var19 = null;
            int var20 = 15728880;

            for(int var21 = 1; var21 >= -3; --var21) {
               var9.method_10103(var16, var18 + var21 - 1, var17);
               class_2680 var22 = f2862.field_1687.method_8320(var9);
               if (var22.method_26216() && f2862.field_1687.method_8320(var9.method_10084()).method_26215()) {
                  var19 = var22;
                  var20 = class_761.method_23794(f2862.field_1687, var9.method_10084());
                  break;
               }
            }

            com_sakura_ROOT.modules.C0548 var33 = new com_sakura_ROOT.modules.C0548();
            var33.f2710 = (double)var16 + (double)0.5F;
            var33.f4039 = (double)var17 + (double)0.5F;
            var33.f1535 = f2862.field_1724.method_23318() + 0.2;
            double var34 = var33.f2710 - var1;
            double var24 = var33.f4039 - var5;
            double var26 = Math.max(0.4, Math.hypot(var34, var24));
            double var28 = ((double)5.0F + this.f2266.nextDouble() * (double)6.0F) * (double)var7;
            var33.f5211 = var34 / var26 * var28;
            var33.f4740 = var24 / var26 * var28;
            var33.f0528 = (double)4.0F + this.f2266.nextDouble() * (double)7.0F;
            var33.f3370 = 1.6F + this.f2266.nextFloat() * 1.2F;
            var33.f8113 = 0.45F + this.f2266.nextFloat() * 0.4F;
            var33.f0231 = (this.f2266.nextFloat() - 0.5F) * 12.0F;
            var33.yGb7ezsxfvcM = this.f7347.m0946() && var19 != null && var19.method_26217() == class_2464.field_11458 ? var19 : null;
            var33.Qz8QirEJKQQSo6 = var20;
            var33.o8XXzBgjoaR7VY = C0067.m0957(this.f3737.m0222(), -1, this.f2266.nextFloat() * 0.4F);
            var33.f5735.set(this.f2266.nextFloat() - 0.5F, this.f2266.nextFloat() - 0.5F, this.f2266.nextFloat() - 0.5F).normalize();
            this.f8410.add(var33);
         }

         int var30 = this.f6523.m1886();

         for(int var13 = 0; var13 < var30; ++var13) {
            C0241 var31 = new C0241();
            var31.f5660 = var13 % 4 == 0 ? C0760.c : C0760.l;
            var31.f2710 = var1;
            var31.f1535 = var3;
            var31.f4039 = var5;
            double[] var15 = this.m2025(var13, var30);
            double var32 = this.m1151((double)6.0F, (double)10.0F) * (double)var7;
            var31.f5211 = var15[0] * var32;
            var31.f0528 = var15[1] * var32 + (double)2.0F;
            var31.f4740 = var15[2] * var32;
            var31.f3370 = 0.7F + this.f2266.nextFloat() * 1.1F;
            var31.f8113 = 0.18F + this.f2266.nextFloat() * 0.22F;
            var31.f0231 = (this.f2266.nextFloat() - 0.5F) * 12.0F;
            var31.f4949 = this.f2266.nextFloat();
            this.f7110.add(var31);
         }

         while(this.f8410.size() > C0834.m2285()) {
            this.f8410.remove(0);
         }

         if (!this.f2699.m0707(f6630)) {
            this.m3299();
            if (this.f2699.m0707(f2030)) {
               this.f8160 = C0705.m1166() + (double)this.f3185.m1886();
            }
         }

      }
   }

   private double[] m2025(int var1, int var2) {
      double var3 = (double)1.0F - (double)2.0F * ((double)var1 + (double)0.5F) / (double)var2;
      double var5 = Math.sqrt(Math.max((double)0.0F, (double)1.0F - var3 * var3));
      double var7 = (double)var1 * 2.399963;
      return new double[]{Math.cos(var7) * var5, var3 * 0.6 + 0.3, Math.sin(var7) * var5};
   }

   private double m1151(double var1, double var3) {
      return var1 + this.f2266.nextDouble() * (var3 - var1);
   }

   private void m3299() {
      this.f2330.clear();

      for(C0985 var2 : Events.m2115().m1985()) {
         if (var2 != this && var2.m2510() && var2.m1868()) {
            this.f2330.add(var2);
            var2.m1693(false, false);
         }
      }

   }

   private void m3152() {
      for(C0985 var2 : this.f2330) {
         var2.m1693(true, false);
      }

      this.f2330.clear();
   }

   public void m0925(WorldRenderContext var1, float var2) {
      float var3 = C0705.m0619();
      double var4 = C0705.m1166();
      Quaternionf var6 = new Quaternionf();
      Iterator var7 = this.f8410.iterator();

      while(var7.hasNext()) {
         com_sakura_ROOT.modules.C0548 var8 = (com_sakura_ROOT.modules.C0548)var7.next();
         if (!var8.m0657(var3, 16.0F, true)) {
            var7.remove();
         } else {
            float var9 = var8.m2568();
            if (var8.yGb7ezsxfvcM != null) {
               var6.identity().rotateAxis(var8.f6615, var8.f5735);
               C0327.m2833(var8.yGb7ezsxfvcM, var8.f2710, var8.f1535, var8.f4039, var8.f8113, var6, var8.Qz8QirEJKQQSo6);
               if (var9 < 0.6F) {
                  C0327.m1911(C0760.a, var8.f2710, var8.f1535, var8.f4039, var8.f8113 * 2.5F, 0.0F, C0067.m0399(var8.o8XXzBgjoaR7VY, (0.6F - var9) * 0.5F), true);
               }
            } else {
               var6.identity().rotateAxis(var8.f6615, var8.f5735);
               C0327.BNTrkfYYJnCJ(C0354.a, var8.f2710, var8.f1535, var8.f4039, var8.f8113, var6, C0067.m0399(var8.o8XXzBgjoaR7VY, var9 * 0.5F), C0067.m0399(C0067.m0957(var8.o8XXzBgjoaR7VY, -1, 0.4F), var9), Math.max(0.03F, var8.f8113 * 0.1F));
            }
         }
      }

      Iterator var16 = this.f7110.iterator();

      while(var16.hasNext()) {
         C0241 var17 = (C0241)var16.next();
         if (!var17.m0657(var3, 9.0F, true)) {
            var16.remove();
         } else {
            int var10 = C0067.m0957(this.f3737.m0222(), -8090, var17.f4949);
            C0327.m1911(C0760.a, var17.f2710, var17.f1535, var17.f4039, var17.f8113 * 2.4F, 0.0F, C0067.m0399(var10, var17.m2568() * 0.5F), true);
            C0327.m1911(var17.f5660, var17.f2710, var17.f1535, var17.f4039, var17.f8113, var17.f6615, C0067.m0399(C0067.m0957(var10, -1, 0.4F), var17.m2568()), true);
         }
      }

      Iterator var18 = this.f4790.iterator();

      while(var18.hasNext()) {
         double[] var19 = (double[])var18.next();
         float var11 = (float)((var4 - var19[3]) / 0.8);
         if (var11 >= 1.0F) {
            var18.remove();
         } else {
            float var12 = 1.0F - var11;
            float var13 = (0.5F + var11 * 9.0F) * this.f6575.m2298();
            int var14 = this.f3737.m0222();
            C0327.m0090(var19[0], var19[1] + 0.06, var19[2], var13, 0.6F, C0067.m0399(var14, var12 * 0.7F), C0760.a, 0.0F);
            C0327.m0090(var19[0], var19[1] + 0.061, var19[2], var13, 0.15F, C0067.m0399(C0067.m0957(var14, -1, 0.5F), var12), C0760.b, 0.0F);
            if (var11 < 0.35F) {
               float var15 = 1.0F - var11 / 0.35F;
               C0327.m1911(C0760.a, var19[0], var19[1] + (double)1.0F, var19[2], (2.0F + var11 * 10.0F) * this.f6575.m2298(), 0.0F, C0067.m0399(C0067.m0957(-3904, var14, var11), var15 * 0.8F), true);
            }
         }
      }

   }

   public void m1804(class_332 var1, float var2) {
      float var3 = (float)var1.method_51421();
      float var4 = (float)var1.method_51443();
      double var5 = C0705.m1166();
      if (this.f8437 >= (double)0.0F) {
         float var7 = (float)((double)this.f8375.m1886() - (var5 - this.f8437));
         float var8 = var7 - (float)Math.floor((double)var7);
         float var9 = 1.0F - var8;
         int var10 = -53216;
         float var11 = var4 * (0.12F + 0.08F * var9);
         C1039.m2916(var1, 0.0F, 0.0F, var3, var11, 0.0F, C0067.m0399(var10, 0.5F * var9), 0);
         C1039.m2916(var1, 0.0F, var4 - var11, var3, var11, 0.0F, 0, C0067.m0399(var10, 0.5F * var9));
         C1039.m1211(var1, 0.0F, 0.0F, var3 * 0.2F, var4, 0.0F, C0067.m0399(var10, 0.5F * var9), 0);
         C1039.m1211(var1, var3 * 0.8F, 0.0F, var3 * 0.2F, var4, 0.0F, 0, C0067.m0399(var10, 0.5F * var9));
         int var12 = (int)Math.ceil((double)var7);
         if (var12 > 0) {
            float var13 = 3.0F + var9 * 1.5F;
            String var14 = String.valueOf(var12);
            var1.method_51448().pushMatrix();
            var1.method_51448().translate(var3 / 2.0F, var4 * 0.32F);
            var1.method_51448().scale(var13, var13);
            C1039.m0363(var1, var14, 0.6F, 0.6F, 12.0F, -1073741824, true);
            C1039.m0363(var1, var14, 0.0F, 0.0F, 12.0F, C0067.m0957(-1, var10, var9), true);
            var1.method_51448().popMatrix();
            C1039.m0363(var1, f0600, var3 / 2.0F, var4 * 0.44F, 9.0F, var10, true);
         }
      }

      if (this.f0421.m0946() && this.f5132 > 0.01F) {
         this.f5132 *= (float)Math.exp((double)-4.5F * (double)C0705.m0619());
         C1039.m2876(var1, 0.0F, 0.0F, var3, var4, 0.0F, C0067.m0399(-2848, Math.min(1.0F, this.f5132)));
      }

   }

   static {
      f6618 = f6355[0];
      f1456 = f6355[1];
      f2884 = f6355[2];
      f4430 = f6355[3];
      f5682 = f6355[4];
      f2196 = f6355[5];
      f6362 = f6355[6];
      f4556 = f6355[7];
      f0747 = f6355[8];
      f3711 = f6355[9];
      f6866 = f6355[10];
      f0106 = f6355[11];
      f4506 = f6355[12];
      f5688 = f6355[13];
      f1018 = f6355[14];
      f3530 = f6355[15];
      f3565 = f6355[16];
      f8012 = f6355[17];
      f5336 = f6355[18];
      f6264 = f6355[19];
      f2202 = f6355[20];
      f4826 = f6355[21];
      f3130 = f6355[22];
      f2098 = new String[]{f6618, f1456, f2884, f4430, f5682, f2196, f6362, f4556, f0747, f3711, f6866, f0106, f4506, f5688, f1018, f3530, f3565, f8012, f5336, f6264, f2202, f4826, f3130};
      f5208 = f2098[0];
      f3022 = f2098[1];
      f3849 = f2098[2];
      f2360 = f2098[3];
      f7561 = f2098[4];
      f2367 = f2098[5];
      f5710 = f2098[6];
      f2426 = f2098[7];
      f0341 = f2098[8];
      f8283 = f2098[9];
      f7787 = f2098[10];
      f4901 = f2098[11];
      f8225 = f2098[12];
      f2310 = f2098[13];
      f5765 = f2098[14];
      f7116 = f2098[15];
      f6630 = f2098[16];
      f0364 = f2098[17];
      f2030 = f2098[18];
      f3846 = f2098[19];
      f5662 = f2098[20];
      f7881 = f2098[21];
      f0600 = f2098[22];
   }

   // $FF: synthetic method
   private static int m1012(int var0) {
      return var0 ^ -1125126854;
   }

   // $FF: synthetic method
   private static int m0243(int var0) {
      return var0 ^ -1284922766;
   }

   // $FF: synthetic method
   private static int m2595(int var0) {
      return var0 ^ 1410463430;
   }
}
