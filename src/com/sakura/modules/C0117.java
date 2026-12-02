package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0138;
import com.sakura.worldutil.C0705;
import com.sakura.worldutil.C0819;
import com.sakura.internal.C0224;
import com.sakura.util.C0314;
import com.sakura.util.C0365;
import com.sakura.util.C0450;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.events.Events;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_243;

public class C0117 extends C0328 {
   private static final List f3322;
   private final C0314 f0597;
   private final C0918 f1264;
   private final C0450 f4086;
   private final C0918 f8044;
   private final C0918 f5105;
   private final C1004 f2392;
   private final C0918 f6272;
   private final C1004 f0864;
   private final C1004 f0548;
   private final C0702 f6344;
   private final C0365 f3518;
   private final C1004 f5005;
   private final List f1832;
   private final Random f5859;
   // $FF: synthetic field
   private static final String[] f5832;
   // $FF: synthetic field
   private static final String f1772;
   // $FF: synthetic field
   private static final String f2343;
   // $FF: synthetic field
   private static final String f3802;
   // $FF: synthetic field
   private static final String f3771;
   // $FF: synthetic field
   private static final String f4189;
   // $FF: synthetic field
   private static final String f0733;
   // $FF: synthetic field
   private static final String f4822;
   // $FF: synthetic field
   private static final String f7231;
   // $FF: synthetic field
   private static final String f5753;
   // $FF: synthetic field
   private static final String f5412;
   // $FF: synthetic field
   private static final String f3220;
   // $FF: synthetic field
   private static final String f4563;
   // $FF: synthetic field
   private static final String f4357;
   // $FF: synthetic field
   private static final String f3446;
   // $FF: synthetic field
   private static final String f1847;
   // $FF: synthetic field
   private static final String f3981;
   // $FF: synthetic field
   private static final String f8422;
   // $FF: synthetic field
   private static final String f3686;
   // $FF: synthetic field
   private static final String f0266;
   // $FF: synthetic field
   private static final String f8034;
   // $FF: synthetic field
   private static final String f2024;
   // $FF: synthetic field
   private static final String f4841;
   // $FF: synthetic field
   private static final String f1846;
   // $FF: synthetic field
   private static final String f5044;
   // $FF: synthetic field
   private static final String f6435;
   // $FF: synthetic field
   private static final String f8390;
   // $FF: synthetic field
   private static final String f5347;
   // $FF: synthetic field
   private static final String f0767;
   // $FF: synthetic field
   private static final String f4887;
   // $FF: synthetic field
   private static final String f7019;
   // $FF: synthetic field
   private static final String f8145;
   // $FF: synthetic field
   private static final String f7042;
   // $FF: synthetic field
   private static final String f3795;
   // $FF: synthetic field
   private static final String f4356;
   // $FF: synthetic field
   private static final String f7142;
   // $FF: synthetic field
   private static final String f1039;
   // $FF: synthetic field
   private static final String f6718;
   // $FF: synthetic field
   private static final String f5737;
   // $FF: synthetic field
   private static final String f7187;
   // $FF: synthetic field
   private static final String f5318;
   // $FF: synthetic field
   private static final String f1305;
   // $FF: synthetic field
   private static final String f6664;
   // $FF: synthetic field
   private static final int f0355 = -1936972842;
   // $FF: synthetic field
   private static final int f5086 = 2038800274;
   // $FF: synthetic field
   private static final int f8211 = -1536161828;
   // $FF: synthetic field
   private static final String[] f3285 = new String[]{"Ambience", "Lanterns, wisps, fireflies and ambient particles around you", "Mode", "Lanterns", "Ghosts", "Fireflies", "Stars", "Count", "Lifetime", "s", "Spawn Radius", "Scale", "Motion", "Float", "Rise", "Fall", "Wander", "Speed", "Color Mode", "Theme", "Rainbow", "Custom", "White", "Lantern Style", "Warm", "Colored", "Custom Color", "Glow", "Visibility", "Always", "Night Only", "Day Only", "Hearts", "Moons", "Swirls", "Snowflakes", "Petals", "Butterflies", "Bokeh", "Crystals", "Cubes", "Sparkles"};
   // $FF: synthetic field
   private static final String f8010;
   // $FF: synthetic field
   private static final String f1867;
   // $FF: synthetic field
   private static final String f8096;
   // $FF: synthetic field
   private static final String f4707;
   // $FF: synthetic field
   private static final String f5437;
   // $FF: synthetic field
   private static final String f0279;
   // $FF: synthetic field
   private static final String f7014;
   // $FF: synthetic field
   private static final String f4126;
   // $FF: synthetic field
   private static final String f3383;
   // $FF: synthetic field
   private static final String f4784;
   // $FF: synthetic field
   private static final String f3374;
   // $FF: synthetic field
   private static final String f7947;
   // $FF: synthetic field
   private static final String f7018;
   // $FF: synthetic field
   private static final String f1364;
   // $FF: synthetic field
   private static final String f3482;
   // $FF: synthetic field
   private static final String f5293;
   // $FF: synthetic field
   private static final String f8371;
   // $FF: synthetic field
   private static final String f7893;
   // $FF: synthetic field
   private static final String f2262;
   // $FF: synthetic field
   private static final String f6963;
   // $FF: synthetic field
   private static final String f1780;
   // $FF: synthetic field
   private static final String f5013;
   // $FF: synthetic field
   private static final String f8023;
   // $FF: synthetic field
   private static final String f8216;
   // $FF: synthetic field
   private static final String f8299;
   // $FF: synthetic field
   private static final String f6094;
   // $FF: synthetic field
   private static final String f8454;
   // $FF: synthetic field
   private static final String f7030;
   // $FF: synthetic field
   private static final String f0280;
   // $FF: synthetic field
   private static final String f4149;
   // $FF: synthetic field
   private static final String f1745;
   // $FF: synthetic field
   private static final String f2496;
   // $FF: synthetic field
   private static final String f1482;
   // $FF: synthetic field
   private static final String f2586;
   // $FF: synthetic field
   private static final String f3943;
   // $FF: synthetic field
   private static final String f0825;
   // $FF: synthetic field
   private static final String f5738;
   // $FF: synthetic field
   private static final String f1034;
   // $FF: synthetic field
   private static final String f6353;
   // $FF: synthetic field
   private static final String f7469;
   // $FF: synthetic field
   private static final String f6957;
   // $FF: synthetic field
   private static final String f2302;

   public C0117() {
      super(f1772, f2343, C0418.b, C0574.y);
      this.f0597 = (C0314)this.m1867(new C0314(f3802, f3322, new String[]{f3771, f4189, f0733, f4822}));
      this.f1264 = (C0918)this.m1867(new C0918(f7231, (double)160.0F, (double)10.0F, (double)800.0F, (double)10.0F));
      this.f4086 = (C0450)this.m1867(new C0450(f5753, (double)5.0F, (double)11.0F, (double)1.0F, (double)25.0F, (double)0.5F, f5412));
      this.f8044 = (C0918)this.m1867(new C0918(f3220, (double)24.0F, (double)6.0F, (double)64.0F, (double)1.0F));
      this.f5105 = (C0918)this.m1867(new C0918(f4563, 0.35, 0.05, (double)1.5F, 0.01));
      this.f2392 = (C1004)this.m1867(new C1004(f4357, f3446, new String[]{f3446, f1847, f3981, f8422}));
      this.f6272 = (C0918)this.m1867(new C0918(f3686, (double)1.0F, 0.1, (double)4.0F, 0.1));
      this.f0864 = (C1004)this.m1867(new C1004(f0266, f8034, new String[]{f8034, f2024, f4841, f1846}));
      this.f0548 = (C1004)this.m1867(new C1004(f5044, f6435, new String[]{f6435, f8390}));
      this.f6344 = (C0702)this.m1867(new C0702(f5347, -11654, false));
      this.f3518 = (C0365)this.m1867(new C0365(f0767, true));
      this.f5005 = (C1004)this.m1867(new C1004(f4887, f7019, new String[]{f7019, f8145, f7042}));
      this.f1832 = new ArrayList();
      this.f5859 = new Random();
      this.f6344.m1426(() -> this.f0864.m0707(f4841));
      this.f0548.m1426(() -> this.f0597.m0707(f3771));
   }

   protected void m0250() {
      this.f1832.clear();
   }

   private C0760 m2469(String var1) {
      byte var3 = -1;
      switch (var1.hashCode()) {
         case -2137389811:
            if (var1.equals(f3795)) {
               var3 = 3;
            }
            break;
         case -1907807159:
            if (var1.equals(f6718)) {
               var3 = 7;
            }
            break;
         case -1820702691:
            if (var1.equals(f5318)) {
               var3 = 10;
            }
            break;
         case -1805607692:
            if (var1.equals(f7142)) {
               var3 = 5;
            }
            break;
         case -1537399859:
            if (var1.equals(f3771)) {
               var3 = 0;
            }
            break;
         case -255898063:
            if (var1.equals(f5737)) {
               var3 = 8;
            }
            break;
         case 64365249:
            if (var1.equals(f7187)) {
               var3 = 9;
            }
            break;
         case 65458878:
            if (var1.equals(f1305)) {
               var3 = 11;
            }
            break;
         case 74528114:
            if (var1.equals(f4356)) {
               var3 = 4;
            }
            break;
         case 1057836929:
            if (var1.equals(f1039)) {
               var3 = 6;
            }
            break;
         case 1723967419:
            if (var1.equals(f0733)) {
               var3 = 2;
            }
            break;
         case 2126137917:
            if (var1.equals(f6664)) {
               var3 = 12;
            }
            break;
         case 2132136932:
            if (var1.equals(f4189)) {
               var3 = 1;
            }
      }

      C0760 var10000;
      switch (var3) {
         case 0 -> var10000 = C0760.i;
         case 1 -> var10000 = C0760.k;
         case 2 -> var10000 = C0760.b;
         case 3 -> var10000 = C0760.d;
         case 4 -> var10000 = C0760.e;
         case 5 -> var10000 = C0760.f;
         case 6 -> var10000 = C0760.g;
         case 7 -> var10000 = C0760.h;
         case 8 -> var10000 = C0760.o;
         case 9 -> var10000 = C0760.m;
         case 10 -> var10000 = C0760.n;
         case 11 -> var10000 = C0760.p;
         case 12 -> var10000 = C0760.l;
         default -> var10000 = C0760.c;
      }

      return var10000;
   }

   private void m0347(com_sakura_ROOT.modules.C1044 var1, class_243 var2, boolean var3) {
      List var4 = this.f0597.m1670();
      var1.BQWv3ExtrXLxF = (String)var4.get(this.f5859.nextInt(var4.size()));
      var1.WtBpSqZF4WwB9c4xBDET = this.m2469(var1.BQWv3ExtrXLxF);
      double var5 = (Double)this.f8044.m1445();
      double var7 = this.f5859.nextDouble() * Math.PI * (double)2.0F;
      double var9 = Math.sqrt(this.f5859.nextDouble()) * var5;
      var1.ikdEte7TVrmzYyawonKTK = var2.field_1352 + Math.cos(var7) * var9;
      var1.Dnoj9A5qQaUbThaWV = var2.field_1350 + Math.sin(var7) * var9;
      var1.j5GkkBbU9kpc = var2.field_1351 + (this.f5859.nextDouble() * 1.1 - 0.35) * var5 * 0.55;
      var1.Asg3UUS6JLDDTeGcJFYPm = (float)this.f4086.m0744();
      var1.gP3aQjNaRFru63Ksmrf = var3 ? this.f5859.nextFloat() * var1.Asg3UUS6JLDDTeGcJFYPm : 0.0F;
      var1.CvyKR9FvsBcWMZDR6DcM = this.f5105.m2298() * (0.6F + this.f5859.nextFloat() * 0.8F);
      var1.AAWGsybs9s3NqTRziPwA = this.f5859.nextFloat() * 6.28F;
      var1.aFKpkJvCKeA8Pha = (this.f5859.nextFloat() - 0.5F) * 1.5F;
      var1.U3XjBNUwRvGzB7BiZwZGR = this.f5859.nextFloat() * 100.0F;
      var1.CxiJK2nHd5BAJ = this.f5859.nextFloat();
      double var11 = (Double)this.f6272.m1445();
      double var13 = (double)0.25F * var11;
      var1.xgmhLrTRTWeCp = (this.f5859.nextDouble() - (double)0.5F) * var13;
      var1.xcyoc2JzHjdL64mJWv = (this.f5859.nextDouble() - (double)0.5F) * var13;
      String var15 = (String)this.f2392.m1445();
      byte var16 = -1;
      switch (var15.hashCode()) {
         case -1711273267:
            if (var15.equals(f8422)) {
               var16 = 2;
            }
            break;
         case 2182043:
            if (var15.equals(f3981)) {
               var16 = 1;
            }
            break;
         case 2547433:
            if (var15.equals(f1847)) {
               var16 = 0;
            }
      }

      double var10001;
      switch (var16) {
         case 0 -> var10001 = 0.35 * var11;
         case 1 -> var10001 = -0.45 * var11;
         case 2 -> var10001 = (this.f5859.nextDouble() - (double)0.5F) * var13;
         default -> var10001 = (this.f5859.nextDouble() - (double)0.5F) * 0.08 * var11;
      }

      var1.HCc9BJPd5mH2WPh = var10001;
      var15 = var1.BQWv3ExtrXLxF;
      var16 = -1;
      switch (var15.hashCode()) {
         case -1907807159:
            if (var15.equals(f6718)) {
               var16 = 2;
            }
            break;
         case -1537399859:
            if (var15.equals(f3771)) {
               var16 = 0;
            }
            break;
         case -255898063:
            if (var15.equals(f5737)) {
               var16 = 5;
            }
            break;
         case 1057836929:
            if (var15.equals(f1039)) {
               var16 = 1;
            }
            break;
         case 1723967419:
            if (var15.equals(f0733)) {
               var16 = 4;
            }
            break;
         case 2132136932:
            if (var15.equals(f4189)) {
               var16 = 3;
            }
      }

      switch (var16) {
         case 0:
            var1.j5GkkBbU9kpc = var2.field_1351 + (this.f5859.nextDouble() * 0.7 - 0.45) * var5 * (double)0.5F;
            var1.HCc9BJPd5mH2WPh = (0.35 + this.f5859.nextDouble() * 0.35) * var11;
            var1.xgmhLrTRTWeCp *= 0.4;
            var1.xcyoc2JzHjdL64mJWv *= 0.4;
            var1.CvyKR9FvsBcWMZDR6DcM *= 1.5F;
            var1.aFKpkJvCKeA8Pha = 0.0F;
            var1.AAWGsybs9s3NqTRziPwA = 0.0F;
            break;
         case 1:
         case 2:
            var1.HCc9BJPd5mH2WPh = -(0.35 + this.f5859.nextDouble() * 0.3) * var11;
            var1.aFKpkJvCKeA8Pha = (this.f5859.nextFloat() - 0.5F) * 2.5F;
            var1.j5GkkBbU9kpc = var2.field_1351 + this.f5859.nextDouble() * var5 * 0.6;
            break;
         case 3:
            var1.CvyKR9FvsBcWMZDR6DcM *= 1.3F;
            var1.aFKpkJvCKeA8Pha = 0.0F;
            var1.AAWGsybs9s3NqTRziPwA = 0.0F;
            var1.xgmhLrTRTWeCp = (this.f5859.nextDouble() - (double)0.5F) * 0.8 * var11;
            var1.xcyoc2JzHjdL64mJWv = (this.f5859.nextDouble() - (double)0.5F) * 0.8 * var11;
            break;
         case 4:
            var1.CvyKR9FvsBcWMZDR6DcM *= 0.45F;
            var1.aFKpkJvCKeA8Pha = 0.0F;
            break;
         case 5:
            var1.aFKpkJvCKeA8Pha = 0.0F;
            var1.AAWGsybs9s3NqTRziPwA = 0.0F;
      }

   }

   private int m0952(com_sakura_ROOT.modules.C1044 var1) {
      if (C0819.m0946()) {
         return C0819.m0511(var1.CxiJK2nHd5BAJ);
      } else {
         String var2 = (String)this.f0864.m1445();
         byte var3 = -1;
         switch (var2.hashCode()) {
            case -1656737386:
               if (var2.equals(f2024)) {
                  var3 = 0;
               }
               break;
            case 83549193:
               if (var2.equals(f1846)) {
                  var3 = 2;
               }
               break;
            case 2029746065:
               if (var2.equals(f4841)) {
                  var3 = 1;
               }
         }

         int var10000;
         switch (var3) {
            case 0 -> var10000 = C0067.m1802(var1.CxiJK2nHd5BAJ, 1.0F);
            case 1 -> var10000 = this.f6344.m0222();
            case 2 -> var10000 = -1;
            default -> var10000 = Events.m1148().m2586(var1.CxiJK2nHd5BAJ);
         }

         return var10000;
      }
   }

   private boolean m1451() {
      String var1 = (String)this.f5005.m1445();
      if (!var1.equalsIgnoreCase(f7019) && f2862.field_1687 != null) {
         long var2 = f2862.field_1687.method_8532() % 24000L;
         boolean var4 = var2 >= 12600L && var2 <= 23400L;
         return var1.equalsIgnoreCase(f8145) ? var4 : !var4;
      } else {
         return true;
      }
   }

   public void m0925(WorldRenderContext var1, float var2) {
      if (!this.f0597.m1670().isEmpty() && f2862.field_1724 != null && this.m1451()) {
         class_243 var3 = f2862.field_1724.method_30950(var2);
         int var4 = Math.min(this.f1264.m1886(), C0834.m2285());

         while(this.f1832.size() < var4) {
            com_sakura_ROOT.modules.C1044 var5 = new com_sakura_ROOT.modules.C1044();
            this.m0347(var5, var3, true);
            this.f1832.add(var5);
         }

         while(this.f1832.size() > var4) {
            this.f1832.remove(this.f1832.size() - 1);
         }

         float var31 = C0705.m0619();
         float var6 = C0705.m2298();
         double var7 = (Double)this.f8044.m1445();
         double var9 = var7 * 1.35;

         for(com_sakura_ROOT.modules.C1044 var12 : this.f1832) {
            var12.gP3aQjNaRFru63Ksmrf += var31;
            double var13 = var12.ikdEte7TVrmzYyawonKTK - var3.field_1352;
            double var15 = var12.Dnoj9A5qQaUbThaWV - var3.field_1350;
            double var17 = var12.j5GkkBbU9kpc - var3.field_1351;
            if (!(var12.gP3aQjNaRFru63Ksmrf >= var12.Asg3UUS6JLDDTeGcJFYPm) && !(var13 * var13 + var15 * var15 > var9 * var9) && !(Math.abs(var17) > var7 * 1.2) && this.f0597.m0707(var12.BQWv3ExtrXLxF)) {
               double var19 = Math.sin((double)var6 * 0.9 + (double)var12.U3XjBNUwRvGzB7BiZwZGR) * 0.18 * (Double)this.f6272.m1445();
               double var21 = Math.cos((double)var6 * 0.7 + (double)var12.U3XjBNUwRvGzB7BiZwZGR * 1.3) * 0.18 * (Double)this.f6272.m1445();
               double var23 = (double)0.0F;
               if (var12.BQWv3ExtrXLxF.equals(f4189)) {
                  var23 = Math.sin((double)var6 * 2.2 + (double)var12.U3XjBNUwRvGzB7BiZwZGR) * 0.35;
               } else if (var12.BQWv3ExtrXLxF.equals(f5737)) {
                  var23 = Math.sin((double)(var6 * 5.0F + var12.U3XjBNUwRvGzB7BiZwZGR)) * 0.6;
               } else if (var12.BQWv3ExtrXLxF.equals(f0733)) {
                  var19 *= (double)2.5F;
                  var21 *= (double)2.5F;
                  var23 = Math.sin((double)var6 * 1.7 + (double)var12.U3XjBNUwRvGzB7BiZwZGR) * (double)0.25F;
               }

               var12.ikdEte7TVrmzYyawonKTK += (var12.xgmhLrTRTWeCp + var19) * (double)var31;
               var12.j5GkkBbU9kpc += (var12.HCc9BJPd5mH2WPh + var23) * (double)var31;
               var12.Dnoj9A5qQaUbThaWV += (var12.xcyoc2JzHjdL64mJWv + var21) * (double)var31;
               var12.AAWGsybs9s3NqTRziPwA += var12.aFKpkJvCKeA8Pha * var31;
               float var25 = var12.gP3aQjNaRFru63Ksmrf / var12.Asg3UUS6JLDDTeGcJFYPm;
               float var26 = Math.min(1.0F, var25 / 0.15F) * Math.min(1.0F, (1.0F - var25) / 0.25F);
               double var27 = Math.sqrt(var13 * var13 + var15 * var15);
               if (var27 > var7) {
                  var26 *= (float)Math.max((double)0.0F, (double)1.0F - (var27 - var7) / (var9 - var7));
               }

               double var29 = Math.sqrt(C0327.m1797(var12.ikdEte7TVrmzYyawonKTK, var12.j5GkkBbU9kpc, var12.Dnoj9A5qQaUbThaWV));
               var26 *= C0138.m3138((float)((var29 - 1.2) / (double)2.5F));
               if (!(var26 <= 0.01F)) {
                  this.m0938(var12, var26, var6);
               }
            } else {
               this.m0347(var12, var3, false);
            }
         }

      }
   }

   private void m0938(com_sakura_ROOT.modules.C1044 var1, float var2, float var3) {
      boolean var4 = this.f3518.m0946() && C0834.m1358();
      int var5 = this.m0952(var1);
      String var6 = var1.BQWv3ExtrXLxF;
      byte var7 = -1;
      switch (var6.hashCode()) {
         case -1537399859:
            if (var6.equals(f3771)) {
               var7 = 0;
            }
            break;
         case -255898063:
            if (var6.equals(f5737)) {
               var7 = 3;
            }
            break;
         case 1723967419:
            if (var6.equals(f0733)) {
               var7 = 2;
            }
            break;
         case 2132136932:
            if (var6.equals(f4189)) {
               var7 = 1;
            }
      }

      switch (var7) {
         case 0:
            float var15 = 0.85F + 0.15F * (float)Math.sin((double)(var3 * 9.0F + var1.U3XjBNUwRvGzB7BiZwZGR)) * (float)Math.sin((double)var3 * 5.3 + (double)(var1.U3XjBNUwRvGzB7BiZwZGR * 2.0F));
            float var17 = (float)Math.sin((double)var3 * 0.8 + (double)var1.U3XjBNUwRvGzB7BiZwZGR) * 0.08F;
            boolean var10 = C0819.m0946() || this.f0548.m0707(f8390);
            int var11 = var10 ? var5 : -26052;
            int var12 = var10 ? C0067.m0957(var11, -1, 0.45F) : -11654;
            if (var4) {
               C0327.m1911(C0760.a, var1.ikdEte7TVrmzYyawonKTK, var1.j5GkkBbU9kpc - (double)var1.CvyKR9FvsBcWMZDR6DcM * 0.12, var1.Dnoj9A5qQaUbThaWV, var1.CvyKR9FvsBcWMZDR6DcM * 2.6F, 0.0F, C0067.m0399(var11, var2 * 0.45F * var15), true);
            }

            C0327.m1911(var10 ? C0760.q : C0760.i, var1.ikdEte7TVrmzYyawonKTK, var1.j5GkkBbU9kpc, var1.Dnoj9A5qQaUbThaWV, var1.CvyKR9FvsBcWMZDR6DcM, var17, C0067.m0399(var10 ? C0067.m0957(var11, -1, 0.2F) : -1, var2), false);
            C0327.m1911(C0760.a, var1.ikdEte7TVrmzYyawonKTK, var1.j5GkkBbU9kpc - (double)var1.CvyKR9FvsBcWMZDR6DcM * 0.2, var1.Dnoj9A5qQaUbThaWV, var1.CvyKR9FvsBcWMZDR6DcM * 0.7F, 0.0F, C0067.m0399(var12, var2 * 0.8F * var15), true);
            break;
         case 1:
            int var14 = C0067.m0957(var5, -1, 0.55F);
            float var16 = (float)Math.sin((double)var3 * 1.8 + (double)var1.U3XjBNUwRvGzB7BiZwZGR) * 0.12F;
            if (var4) {
               C0327.m1911(C0760.a, var1.ikdEte7TVrmzYyawonKTK, var1.j5GkkBbU9kpc, var1.Dnoj9A5qQaUbThaWV, var1.CvyKR9FvsBcWMZDR6DcM * 2.0F, 0.0F, C0067.m0399(var5, var2 * 0.35F), true);
            }

            C0327.m1911(C0760.k, var1.ikdEte7TVrmzYyawonKTK, var1.j5GkkBbU9kpc, var1.Dnoj9A5qQaUbThaWV, var1.CvyKR9FvsBcWMZDR6DcM, var16, C0067.m0399(var14, var2 * 0.9F), true);
            break;
         case 2:
            float var13 = 0.35F + 0.65F * (float)Math.max((double)0.0F, Math.sin((double)var3 * (double)2.5F + (double)var1.U3XjBNUwRvGzB7BiZwZGR));
            int var9 = C0819.m0946() ? C0067.m0957(var5, -1, 0.2F) : C0067.m0957(var5, -3168, 0.5F);
            C0327.m1911(C0760.a, var1.ikdEte7TVrmzYyawonKTK, var1.j5GkkBbU9kpc, var1.Dnoj9A5qQaUbThaWV, var1.CvyKR9FvsBcWMZDR6DcM * 4.0F, 0.0F, C0067.m0399(var9, var2 * var13 * 0.5F), true);
            C0327.m1911(C0760.b, var1.ikdEte7TVrmzYyawonKTK, var1.j5GkkBbU9kpc, var1.Dnoj9A5qQaUbThaWV, var1.CvyKR9FvsBcWMZDR6DcM, 0.0F, C0067.m0399(var9, var2 * var13), true);
            break;
         case 3:
            float var8 = 0.55F + 0.45F * Math.abs((float)Math.sin((double)(var3 * 14.0F + var1.U3XjBNUwRvGzB7BiZwZGR)));
            C0327.m1911(C0760.o, var1.ikdEte7TVrmzYyawonKTK, var1.j5GkkBbU9kpc, var1.Dnoj9A5qQaUbThaWV, var1.CvyKR9FvsBcWMZDR6DcM * var8, (float)Math.sin((double)(var3 + var1.U3XjBNUwRvGzB7BiZwZGR)) * 0.3F, C0067.m0399(var5, var2), var4);
            break;
         default:
            if (var4 && var1.WtBpSqZF4WwB9c4xBDET != C0760.m) {
               C0327.m1911(C0760.a, var1.ikdEte7TVrmzYyawonKTK, var1.j5GkkBbU9kpc, var1.Dnoj9A5qQaUbThaWV, var1.CvyKR9FvsBcWMZDR6DcM * 1.8F, 0.0F, C0067.m0399(var5, var2 * 0.3F), true);
            }

            C0327.m1911(var1.WtBpSqZF4WwB9c4xBDET, var1.ikdEte7TVrmzYyawonKTK, var1.j5GkkBbU9kpc, var1.Dnoj9A5qQaUbThaWV, var1.CvyKR9FvsBcWMZDR6DcM, var1.AAWGsybs9s3NqTRziPwA, C0067.m0399(var5, var2 * (var1.WtBpSqZF4WwB9c4xBDET == C0760.m ? 0.6F : 1.0F)), var4);
      }

   }

   static {
      f8010 = f3285[0];
      f1867 = f3285[1];
      f8096 = f3285[2];
      f4707 = f3285[3];
      f5437 = f3285[4];
      f0279 = f3285[5];
      f7014 = f3285[6];
      f4126 = f3285[7];
      f3383 = f3285[8];
      f4784 = f3285[9];
      f3374 = f3285[10];
      f7947 = f3285[11];
      f7018 = f3285[12];
      f1364 = f3285[13];
      f3482 = f3285[14];
      f5293 = f3285[15];
      f8371 = f3285[16];
      f7893 = f3285[17];
      f2262 = f3285[18];
      f6963 = f3285[19];
      f1780 = f3285[20];
      f5013 = f3285[21];
      f8023 = f3285[22];
      f8216 = f3285[23];
      f8299 = f3285[24];
      f6094 = f3285[25];
      f8454 = f3285[26];
      f7030 = f3285[27];
      f0280 = f3285[28];
      f4149 = f3285[29];
      f1745 = f3285[30];
      f2496 = f3285[31];
      f1482 = f3285[32];
      f2586 = f3285[33];
      f3943 = f3285[34];
      f0825 = f3285[35];
      f5738 = f3285[36];
      f1034 = f3285[37];
      f6353 = f3285[38];
      f7469 = f3285[39];
      f6957 = f3285[40];
      f2302 = f3285[41];
      f5832 = new String[]{f8010, f1867, f8096, f4707, f5437, f0279, f7014, f4126, f3383, f4784, f3374, f7947, f7018, f1364, f3482, f5293, f8371, f7893, f2262, f6963, f1780, f5013, f8023, f8216, f8299, f6094, f8454, f7030, f0280, f4149, f1745, f2496, f1482, f2586, f3943, f0825, f5738, f1034, f6353, f7469, f6957, f2302};
      f1772 = f5832[0];
      f2343 = f5832[1];
      f3802 = f5832[2];
      f3771 = f5832[3];
      f4189 = f5832[4];
      f0733 = f5832[5];
      f4822 = f5832[6];
      f7231 = f5832[7];
      f5753 = f5832[8];
      f5412 = f5832[9];
      f3220 = f5832[10];
      f4563 = f5832[11];
      f4357 = f5832[12];
      f3446 = f5832[13];
      f1847 = f5832[14];
      f3981 = f5832[15];
      f8422 = f5832[16];
      f3686 = f5832[17];
      f0266 = f5832[18];
      f8034 = f5832[19];
      f2024 = f5832[20];
      f4841 = f5832[21];
      f1846 = f5832[22];
      f5044 = f5832[23];
      f6435 = f5832[24];
      f8390 = f5832[25];
      f5347 = f5832[26];
      f0767 = f5832[27];
      f4887 = f5832[28];
      f7019 = f5832[29];
      f8145 = f5832[30];
      f7042 = f5832[31];
      f3795 = f5832[32];
      f4356 = f5832[33];
      f7142 = f5832[34];
      f1039 = f5832[35];
      f6718 = f5832[36];
      f5737 = f5832[37];
      f7187 = f5832[38];
      f5318 = f5832[39];
      f1305 = f5832[40];
      f6664 = f5832[41];
      f3322 = List.of(f3771, f4189, f0733, f4822, f3795, f4356, f7142, f1039, f6718, f5737, f7187, f5318, f1305, f6664);
   }

   // $FF: synthetic method
   private static int m2159(int var0) {
      return var0 ^ 1477488342;
   }

   // $FF: synthetic method
   private static int m1450(int var0) {
      return var0 ^ 1266118848;
   }

   // $FF: synthetic method
   private static int m0300(int var0) {
      return var0 ^ 1932370633;
   }
}
