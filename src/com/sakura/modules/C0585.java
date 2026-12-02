package com.sakura.modules;

import com.sakura.worldutil.C0039;
import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.worldutil.C0819;
import com.sakura.internal.C0872;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.util.C1046;
import com.sakura.render.C0327;
import com.sakura.render.C0354;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.Objects;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1297;
import net.minecraft.class_2246;
import net.minecraft.class_243;
import org.joml.Quaternionf;

public class C0585 extends C0482 {
   private final C1004 f7908;
   private final C1004 f5611;
   private final C0918 f3961;
   private final C0918 f7726;
   private final C0918 f3792;
   private final C0918 f1148;
   private final C0918 f2817;
   private final C0918 f7261;
   private final C0918 f5284;
   private final C1046 f0344;
   private final C0365 f0110;
   private final C0365 f2540;
   private final C0918 f7695;
   private final C1046 f8292;
   private final C0365 f7623;
   private final C0365 f5402;
   private final C0365 f6938;
   private final C0918 f0583;
   private final C0702 f5861;
   private final C0702 f1761;
   private double f7687;
   private double f7989;
   private class_1297 f7294;
   private final double[] f3309;
   private final double[] ehsiyXUwbzwseVnwzyhX;
   private final double[] f8413;
   // $FF: synthetic field
   private static final String[] f8222;
   // $FF: synthetic field
   private static final String f8286;
   // $FF: synthetic field
   private static final String f3953;
   // $FF: synthetic field
   private static final String f5033;
   // $FF: synthetic field
   private static final String f0592;
   // $FF: synthetic field
   private static final String f0141;
   // $FF: synthetic field
   private static final String f7859;
   // $FF: synthetic field
   private static final String f2773;
   // $FF: synthetic field
   private static final String f1611;
   // $FF: synthetic field
   private static final String f1005;
   // $FF: synthetic field
   private static final String f4850;
   // $FF: synthetic field
   private static final String f0842;
   // $FF: synthetic field
   private static final String f0294;
   // $FF: synthetic field
   private static final String f2886;
   // $FF: synthetic field
   private static final String f6559;
   // $FF: synthetic field
   private static final String f8242;
   // $FF: synthetic field
   private static final String f7325;
   // $FF: synthetic field
   private static final String f4736;
   // $FF: synthetic field
   private static final String f8433;
   // $FF: synthetic field
   private static final String f6821;
   // $FF: synthetic field
   private static final String f4856;
   // $FF: synthetic field
   private static final String f2978;
   // $FF: synthetic field
   private static final String f6553;
   // $FF: synthetic field
   private static final String f1234;
   // $FF: synthetic field
   private static final String f7411;
   // $FF: synthetic field
   private static final String f6748;
   // $FF: synthetic field
   private static final String f4874;
   // $FF: synthetic field
   private static final String f0627;
   // $FF: synthetic field
   private static final String f7405;
   // $FF: synthetic field
   private static final String f7553;
   // $FF: synthetic field
   private static final String f2029;
   // $FF: synthetic field
   private static final String f2218;
   // $FF: synthetic field
   private static final String f3067;
   // $FF: synthetic field
   private static final String f0116;
   // $FF: synthetic field
   private static final String f4130;
   // $FF: synthetic field
   private static final String f2731;
   // $FF: synthetic field
   private static final String f4986;
   // $FF: synthetic field
   private static final int f6324 = 429275901;
   // $FF: synthetic field
   private static final int f2964 = -705649814;
   // $FF: synthetic field
   private static final String[] f4048 = new String[]{"Guardians", "Orbiting guardians that react to combat", "Shape", "Crystals", "Cubes", "Real Blocks", "Orbs", "Blades", "Runes", "Shields", "Formation", "Ring", "Sphere", "Helix", "Tilted", "Pairs", "Count", "Radius", "Height", "Size", "Orbit Speed", "x", "Spin Speed", "Bob", "Combat", "Strike On Hit", "Faster With Combo", "Strike Range", " b", "Look", "Glow", "Trails", "Connect Lines", "Opacity", "Color", "Second Color"};
   // $FF: synthetic field
   private static final String f0714;
   // $FF: synthetic field
   private static final String f2236;
   // $FF: synthetic field
   private static final String f8236;
   // $FF: synthetic field
   private static final String f4768;
   // $FF: synthetic field
   private static final String f6139;
   // $FF: synthetic field
   private static final String f3596;
   // $FF: synthetic field
   private static final String f7997;
   // $FF: synthetic field
   private static final String f6654;
   // $FF: synthetic field
   private static final String f5879;
   // $FF: synthetic field
   private static final String f0646;
   // $FF: synthetic field
   private static final String f6242;
   // $FF: synthetic field
   private static final String f3504;
   // $FF: synthetic field
   private static final String f0099;
   // $FF: synthetic field
   private static final String f2893;
   // $FF: synthetic field
   private static final String f5609;
   // $FF: synthetic field
   private static final String f3084;
   // $FF: synthetic field
   private static final String f4181;
   // $FF: synthetic field
   private static final String f0226;
   // $FF: synthetic field
   private static final String f3784;
   // $FF: synthetic field
   private static final String f6671;
   // $FF: synthetic field
   private static final String f5556;
   // $FF: synthetic field
   private static final String f2681;
   // $FF: synthetic field
   private static final String f7391;
   // $FF: synthetic field
   private static final String f4904;
   // $FF: synthetic field
   private static final String f6212;
   // $FF: synthetic field
   private static final String f1249;
   // $FF: synthetic field
   private static final String f7179;
   // $FF: synthetic field
   private static final String f3273;
   // $FF: synthetic field
   private static final String f5213;
   // $FF: synthetic field
   private static final String f1106;
   // $FF: synthetic field
   private static final String f2922;
   // $FF: synthetic field
   private static final String f8350;
   // $FF: synthetic field
   private static final String f2810;
   // $FF: synthetic field
   private static final String f4804;
   // $FF: synthetic field
   private static final String f3801;
   // $FF: synthetic field
   private static final String f1945;

   public C0585() {
      super(f8286, f3953, C0418.a, C0574.w);
      this.f7908 = (C1004)this.m1867(new C1004(f5033, f0592, new String[]{f0592, f0141, f7859, f2773, f1611, f1005, f4850}));
      this.f5611 = (C1004)this.m1867(new C1004(f0842, f0294, new String[]{f0294, f2886, f6559, f8242, f7325}));
      this.f3961 = (C0918)this.m1867(new C0918(f4736, (double)5.0F, (double)1.0F, (double)12.0F, (double)1.0F));
      this.f7726 = (C0918)this.m1867(new C0918(f8433, 1.3, 0.6, (double)4.0F, 0.1));
      this.f3792 = (C0918)this.m1867(new C0918(f6821, (double)1.0F, (double)0.0F, (double)2.5F, 0.05));
      this.f1148 = (C0918)this.m1867(new C0918(f4856, 0.35, 0.1, 1.2, 0.01));
      this.f2817 = (C0918)this.m1867(new C0918(f2978, (double)1.0F, (double)0.0F, (double)5.0F, 0.1, f6553));
      this.f7261 = (C0918)this.m1867(new C0918(f1234, (double)1.5F, (double)0.0F, (double)6.0F, 0.1, f6553));
      this.f5284 = (C0918)this.m1867(new C0918(f7411, 0.12, (double)0.0F, 0.6, 0.02));
      this.f0344 = (C1046)this.m1867(new C1046(f6748));
      this.f0110 = (C0365)this.f0344.m1867(new C0365(f4874, true));
      this.f2540 = (C0365)this.f0344.m1867(new C0365(f0627, true));
      this.f7695 = (C0918)this.f0344.m1867(new C0918(f7405, (double)5.0F, (double)2.0F, (double)12.0F, (double)0.5F, f7553));
      this.f8292 = (C1046)this.m1867(new C1046(f2029));
      this.f7623 = (C0365)this.f8292.m1867(new C0365(f2218, true));
      this.f5402 = (C0365)this.f8292.m1867(new C0365(f3067, false));
      this.f6938 = (C0365)this.f8292.m1867(new C0365(f0116, false));
      this.f0583 = (C0918)this.f8292.m1867(new C0918(f4130, (double)1.0F, 0.1, (double)1.0F, 0.05));
      this.f5861 = (C0702)this.f8292.m1867(new C0702(f2731, -4608513, true));
      this.f1761 = (C0702)this.f8292.m1867(new C0702(f4986, -9447681, false));
      this.f7989 = (double)-10.0F;
      this.f3309 = new double[16];
      this.ehsiyXUwbzwseVnwzyhX = new double[16];
      this.f8413 = new double[16];
      C0918 var10000 = this.f7695;
      C0365 var10001 = this.f0110;
      Objects.requireNonNull(var10001);
      var10000.m1426(var10001::m0946);
      this.f1761.m1426(() -> !this.f5861.m0946());
   }

   public String m1624() {
      return (String)this.f7908.m1445();
   }

   protected void m0250() {
      this.f7989 = (double)-10.0F;
      this.f7294 = null;
   }

   public void m2892(class_1297 var1) {
      if (this.f0110.m0946() && f2862.field_1724 != null && var1.method_5858(f2862.field_1724) < (double)(this.f7695.m2298() * this.f7695.m2298())) {
         this.f7294 = var1;
         this.f7989 = C0705.m1166();
      }

   }

   public void m0925(WorldRenderContext var1, float var2) {
      if (f2862.field_1724 != null) {
         float var3 = Math.min(0.05F, C0705.m0619());
         float var4 = this.f2540.m0946() ? 1.0F + (float)Math.min(8, C0039.m1886()) * 0.2F : 1.0F;
         this.f7687 += (double)(var3 * this.f2817.m2298() * var4);
         double var5 = C0705.m1166();
         class_243 var7 = f2862.field_1724.method_30950(var2).method_1031((double)0.0F, (double)this.f3792.m2298(), (double)0.0F);
         int var8 = this.f3961.m1886();
         float var9 = this.f0583.m2298();
         boolean var10 = this.f7294 != null && this.f7294.method_5805() && var5 - this.f7989 < (double)0.5F;
         class_243 var11 = var10 ? this.f7294.method_30950(var2).method_1031((double)0.0F, (double)this.f7294.method_17682() * 0.6, (double)0.0F) : null;
         float var12 = var10 ? (float)((var5 - this.f7989) / (double)0.5F) : 0.0F;
         float var13 = var10 ? (float)Math.sin((double)var12 * Math.PI) : 0.0F;
         new Quaternionf();
         int var15 = -1;

         for(int var16 = 0; var16 < var8; var15 = var16++) {
            double var17 = this.f7687 + (double)var16 * Math.PI * (double)2.0F / (double)var8;
            double var19 = (double)this.f7726.m2298();
            String var27 = (String)this.f5611.m1445();
            byte var28 = -1;
            switch (var27.hashCode()) {
               case -1812114451:
                  if (var27.equals(f2886)) {
                     var28 = 0;
                  }
                  break;
               case -1789816772:
                  if (var27.equals(f8242)) {
                     var28 = 2;
                  }
                  break;
               case 69609566:
                  if (var27.equals(f6559)) {
                     var28 = 1;
                  }
                  break;
               case 76875961:
                  if (var27.equals(f7325)) {
                     var28 = 3;
                  }
            }

            double var21;
            double var23;
            double var25;
            switch (var28) {
               case 0:
                  double var41 = (double)1.0F - (double)2.0F * ((double)var16 + (double)0.5F) / (double)var8;
                  double var43 = Math.sqrt(Math.max((double)0.0F, (double)1.0F - var41 * var41));
                  double var33 = var17 * 1.3 + (double)var16;
                  var21 = Math.cos(var33) * var43 * var19;
                  var25 = Math.sin(var33) * var43 * var19;
                  var23 = var41 * var19;
                  break;
               case 1:
                  double var40 = (double)var16 / (double)var8;
                  var21 = Math.cos(var17) * var19;
                  var25 = Math.sin(var17) * var19;
                  var23 = (var40 - (double)0.5F) * var19 * 2.2;
                  break;
               case 2:
                  var21 = Math.cos(var17) * var19;
                  var25 = Math.sin(var17) * var19 * (double)0.5F;
                  var23 = Math.sin(var17) * var19 * 0.7;
                  break;
               case 3:
                  double var29 = var16 % 2 == 0 ? (double)1.0F : (double)-1.0F;
                  double var31 = this.f7687 + (double)(var16 / 2) * Math.PI * (double)2.0F / (double)Math.max(1, var8 / 2);
                  var21 = Math.cos(var31) * var19;
                  var25 = Math.sin(var31) * var19;
                  var23 = var29 * (double)0.25F * var19;
                  break;
               default:
                  var21 = Math.cos(var17) * var19;
                  var25 = Math.sin(var17) * var19;
                  var23 = Math.sin(var5 * (double)2.0F + (double)var16) * (double)this.f5284.m2298();
            }

            double var39 = var7.field_1352 + var21;
            double var42 = var7.field_1351 + var23;
            double var44 = var7.field_1350 + var25;
            if (var10 && var11 != null) {
               double var45 = var11.field_1352 - var39;
               double var35 = var11.field_1351 - var42;
               double var37 = var11.field_1350 - var44;
               var39 += var45 * (double)var13 * 0.9;
               var42 += var35 * (double)var13 * 0.9;
               var44 += var37 * (double)var13 * 0.9;
            }

            int var46 = !this.f5861.m0946() && this.f5861.m2586(0.0F) != this.f1761.m2586(0.0F) ? C0067.m0957(this.f5861.m2586(0.0F), this.f1761.m2586(0.5F), 0.5F + 0.5F * (float)Math.sin(var17)) : this.f5861.m2586((float)var16 / (float)var8 * 0.5F);
            if (C0819.m0946()) {
               var46 = C0819.m0511((float)var16 / (float)var8);
            }

            float var34 = this.f1148.m2298() * (1.0F + var13 * 0.3F);
            this.m2240(var39, var42, var44, var34, var46, var9, var5, var16);
            if (this.f6938.m0946() && var15 >= 0) {
               C0327.m2492(this.f3309[var15], this.ehsiyXUwbzwseVnwzyhX[var15], this.f8413[var15], var39, var42, var44, 0.02F, C0067.m0399(var46, var9 * 0.4F));
            }

            this.f3309[var16] = var39;
            this.ehsiyXUwbzwseVnwzyhX[var16] = var42;
            this.f8413[var16] = var44;
         }

         if (this.f6938.m0946() && var8 > 2) {
            C0327.m2492(this.f3309[var8 - 1], this.ehsiyXUwbzwseVnwzyhX[var8 - 1], this.f8413[var8 - 1], this.f3309[0], this.ehsiyXUwbzwseVnwzyhX[0], this.f8413[0], 0.02F, C0067.m0399(this.f5861.m2586(0.0F), var9 * 0.4F));
         }

      }
   }

   private void m2240(double var1, double var3, double var5, float var7, int var8, float var9, double var10, int var12) {
      int var13 = C0067.m0957(var8, -1, 0.5F);
      float var14 = (float)var10 * this.f7261.m2298();
      if (this.f7623.m0946()) {
         C0327.m1911(C0760.a, var1, var3, var5, var7 * 2.6F, 0.0F, C0067.m0399(var8, var9 * 0.4F), true);
      }

      Quaternionf var15 = new Quaternionf();
      String var16 = (String)this.f7908.m1445();
      byte var17 = -1;
      switch (var16.hashCode()) {
         case -569088502:
            if (var16.equals(f4850)) {
               var17 = 5;
            }
            break;
         case 2466196:
            if (var16.equals(f2773)) {
               var17 = 2;
            }
            break;
         case 65458878:
            if (var16.equals(f0141)) {
               var17 = 0;
            }
            break;
         case 79323225:
            if (var16.equals(f1005)) {
               var17 = 4;
            }
            break;
         case 649396808:
            if (var16.equals(f7859)) {
               var17 = 1;
            }
            break;
         case 1992253307:
            if (var16.equals(f1611)) {
               var17 = 3;
            }
      }

      switch (var17) {
         case 0:
            var15.rotateY(var14 + (float)var12).rotateX(var14 * 0.6F);
            C0327.BNTrkfYYJnCJ(C0354.a, var1, var3, var5, var7 * 1.3F, var15, C0067.m0399(var8, var9 * 0.35F), C0067.m0399(var13, var9), Math.max(0.02F, var7 * 0.1F));
            break;
         case 1:
            var15.rotateY(var14 + (float)var12).rotateX(var14 * 0.5F);
            C0327.m2833(class_2246.field_27159.method_9564(), var1, var3, var5, var7 * 1.2F, var15, 15728880);
            break;
         case 2:
            C0327.m1911(C0760.b, var1, var3, var5, var7 * 1.3F, 0.0F, C0067.m0399(var13, var9), true);
            break;
         case 3:
            var15.rotateY(var14 * 2.0F + (float)var12);
            C0327.BNTrkfYYJnCJ(C0354.c, var1, var3, var5, var7 * 1.6F, var15, C0067.m0399(var8, var9 * 0.3F), C0067.m0399(var13, var9), Math.max(0.02F, var7 * 0.08F));
            break;
         case 4:
            C0760[] var18 = new C0760[]{C0760.c, C0760.n, C0760.f, C0760.e, C0760.l};
            C0327.m1911(var18[var12 % var18.length], var1, var3, var5, var7 * 1.6F, var14 * 0.4F, C0067.m0399(var13, var9), true);
            break;
         case 5:
            C0327.m1911(C0760.j, var1, var3, var5, var7 * 2.0F, var14 * 0.3F, C0067.m0399(var8, var9 * 0.8F), true);
            C0327.m1911(C0760.b, var1, var3, var5, var7 * 0.5F, 0.0F, C0067.m0399(var13, var9), true);
            break;
         default:
            var15.rotateY(var14 + (float)var12 * 0.7F).rotateZ(0.4F);
            C0327.BNTrkfYYJnCJ(C0354.c, var1, var3, var5, var7 * 1.4F, var15, C0067.m0399(var8, var9 * 0.4F), C0067.m0399(var13, var9), Math.max(0.02F, var7 * 0.09F));
      }

   }

   static {
      f0714 = f4048[0];
      f2236 = f4048[1];
      f8236 = f4048[2];
      f4768 = f4048[3];
      f6139 = f4048[4];
      f3596 = f4048[5];
      f7997 = f4048[6];
      f6654 = f4048[7];
      f5879 = f4048[8];
      f0646 = f4048[9];
      f6242 = f4048[10];
      f3504 = f4048[11];
      f0099 = f4048[12];
      f2893 = f4048[13];
      f5609 = f4048[14];
      f3084 = f4048[15];
      f4181 = f4048[16];
      f0226 = f4048[17];
      f3784 = f4048[18];
      f6671 = f4048[19];
      f5556 = f4048[20];
      f2681 = f4048[21];
      f7391 = f4048[22];
      f4904 = f4048[23];
      f6212 = f4048[24];
      f1249 = f4048[25];
      f7179 = f4048[26];
      f3273 = f4048[27];
      f5213 = f4048[28];
      f1106 = f4048[29];
      f2922 = f4048[30];
      f8350 = f4048[31];
      f2810 = f4048[32];
      f4804 = f4048[33];
      f3801 = f4048[34];
      f1945 = f4048[35];
      f8222 = new String[]{f0714, f2236, f8236, f4768, f6139, f3596, f7997, f6654, f5879, f0646, f6242, f3504, f0099, f2893, f5609, f3084, f4181, f0226, f3784, f6671, f5556, f2681, f7391, f4904, f6212, f1249, f7179, f3273, f5213, f1106, f2922, f8350, f2810, f4804, f3801, f1945};
      f8286 = f8222[0];
      f3953 = f8222[1];
      f5033 = f8222[2];
      f0592 = f8222[3];
      f0141 = f8222[4];
      f7859 = f8222[5];
      f2773 = f8222[6];
      f1611 = f8222[7];
      f1005 = f8222[8];
      f4850 = f8222[9];
      f0842 = f8222[10];
      f0294 = f8222[11];
      f2886 = f8222[12];
      f6559 = f8222[13];
      f8242 = f8222[14];
      f7325 = f8222[15];
      f4736 = f8222[16];
      f8433 = f8222[17];
      f6821 = f8222[18];
      f4856 = f8222[19];
      f2978 = f8222[20];
      f6553 = f8222[21];
      f1234 = f8222[22];
      f7411 = f8222[23];
      f6748 = f8222[24];
      f4874 = f8222[25];
      f0627 = f8222[26];
      f7405 = f8222[27];
      f7553 = f8222[28];
      f2029 = f8222[29];
      f2218 = f8222[30];
      f3067 = f8222[31];
      f0116 = f8222[32];
      f4130 = f8222[33];
      f2731 = f8222[34];
      f4986 = f8222[35];
   }

   // $FF: synthetic method
   private static int m1165(int var0) {
      return var0 ^ -1322927595;
   }

   // $FF: synthetic method
   private static int m2281(int var0) {
      return var0 ^ 1250141680;
   }
}
