package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0138;
import com.sakura.worldutil.C0705;
import com.sakura.internal.C0345;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import com.sakura.shaders.C1039;
import java.util.Objects;
import net.minecraft.class_1109;
import net.minecraft.class_1297;
import net.minecraft.class_332;
import net.minecraft.class_3414;
import net.minecraft.class_3417;

public class C0245 extends C0507 {
   private final C1004 f2961;
   private final C0918 f3095;
   private final C0918 f7428;
   private final C0918 f1395;
   private final C0365 f7250;
   private final C0702 f3461;
   private final C0702 f2866;
   private final C1004 f5827;
   private final C0918 f5909;
   private final C0918 f2492;
   private double f7587;
   private boolean f7538;
   // $FF: synthetic field
   private static final String[] f1650;
   // $FF: synthetic field
   private static final String f3886;
   // $FF: synthetic field
   private static final String f0007;
   // $FF: synthetic field
   private static final String f3562;
   // $FF: synthetic field
   private static final String f6186;
   // $FF: synthetic field
   private static final String f1494;
   // $FF: synthetic field
   private static final String f8266;
   // $FF: synthetic field
   private static final String f3927;
   // $FF: synthetic field
   private static final String f0025;
   // $FF: synthetic field
   private static final String f2847;
   // $FF: synthetic field
   private static final String f0256;
   // $FF: synthetic field
   private static final String f0668;
   // $FF: synthetic field
   private static final String f4697;
   // $FF: synthetic field
   private static final String f8257;
   // $FF: synthetic field
   private static final String f1159;
   // $FF: synthetic field
   private static final String f1176;
   // $FF: synthetic field
   private static final String f3528;
   // $FF: synthetic field
   private static final String f5665;
   // $FF: synthetic field
   private static final String f3533;
   // $FF: synthetic field
   private static final String f3892;
   // $FF: synthetic field
   private static final String f0794;
   // $FF: synthetic field
   private static final String f7890;
   // $FF: synthetic field
   private static final String f3433;
   // $FF: synthetic field
   private static final String f2292;
   // $FF: synthetic field
   private static final String f7590;
   // $FF: synthetic field
   private static final int f6935 = 831486546;
   // $FF: synthetic field
   private static final int f1647 = 89420964;
   // $FF: synthetic field
   private static final String[] f7913 = C0345.m0393("In0XEcCY9UbSpnf3c8oPKswqpv+/BW/YkkYoKc6MuHZ4+lmdtq0FsB9xNkCORU/uBKz+4GGS3RIW0amBqYIC7Z4DUxPQqGEKutAXMkyUKqgCfcfYQVjeMtA+ubuwP86B4jOShNsvIslroUKftu2Yy51zqZmoQbNnxERImGKTVKalfMDaghVON4a+GNepnEFWoX5rxReJDbseUGVUMHl/qz6zbsQRJ5+lhEpdYdsOBxMAWzVwLG04DstQH0O2ci4tVa8jraZ6Yqi+OfuzTuvxTdLBRofv/GjSI4KA8gqUc4ds27i2G91lvOkaS8fwOXxNZi32DLpbocqDon1r6iK/cxaqug9GciJQURc4WMs7x2xY14nB8e4iY+FkyIBO0EHaCwTa+o8Z3BqbZAnfCoIJlzDnWA5FD/gFRGnFR9YOzhHT0a7vpRgu1/kDqftGsME2v/ClFZukyPtlvbzEwMf6F4YTXgZfGjVoNNMVET4Yy3Q483BeUK6/bAIO/wC3PUdkGOSwAQAWE7oVXPgsvbo9fPYK/qvDD9rtH0fEuYC0ywKyhAA4e5K2LNscauiD96Snu02bwsSFpyO03dlXsj0peSHxPY2hR9pxPcSM5g==");
   // $FF: synthetic field
   private static final String f2709;
   // $FF: synthetic field
   private static final String f1491;
   // $FF: synthetic field
   private static final String f6921;
   // $FF: synthetic field
   private static final String f3487;
   // $FF: synthetic field
   private static final String f4183;
   // $FF: synthetic field
   private static final String f2230;
   // $FF: synthetic field
   private static final String f3209;
   // $FF: synthetic field
   private static final String f1251;
   // $FF: synthetic field
   private static final String f5267;
   // $FF: synthetic field
   private static final String f5444;
   // $FF: synthetic field
   private static final String f4235;
   // $FF: synthetic field
   private static final String f4462;
   // $FF: synthetic field
   private static final String f7870;
   // $FF: synthetic field
   private static final String f4655;
   // $FF: synthetic field
   private static final String f7515;
   // $FF: synthetic field
   private static final String f3311;
   // $FF: synthetic field
   private static final String f6124;
   // $FF: synthetic field
   private static final String V5LL63MTQGAB4ESTHC;
   // $FF: synthetic field
   private static final String f5283;
   // $FF: synthetic field
   private static final String f0178;
   // $FF: synthetic field
   private static final String f5607;
   // $FF: synthetic field
   private static final String f6005;
   // $FF: synthetic field
   private static final String f2284;
   // $FF: synthetic field
   private static final String f1860;

   public C0245() {
      super(f3886, f0007, C0418.d, C0574.f);
      this.f2961 = (C1004)this.m1867(new C1004(f3562, f6186, new String[]{f6186, f1494, f8266, f3927}));
      this.f3095 = (C0918)this.m1867(new C0918(f0025, (double)5.0F, (double)2.0F, (double)14.0F, (double)0.5F));
      this.f7428 = (C0918)this.m1867(new C0918(f2847, 1.3, (double)0.5F, (double)4.0F, 0.1));
      this.f1395 = (C0918)this.m1867(new C0918(f0256, 0.35, 0.1, (double)1.5F, 0.05, f0668));
      this.f7250 = (C0365)this.m1867(new C0365(f4697, true));
      this.f3461 = (C0702)this.m1867(new C0702(f8257, -1, false));
      this.f2866 = (C0702)this.m1867(new C0702(f1159, -42386, false));
      this.f5827 = (C1004)this.m1867(new C1004(f1176, f3528, new String[]{f3528, f5665, f3533, f3892, f0794, f7890, f3433}));
      this.f5909 = (C0918)this.m1867(new C0918(f2292, 0.6, 0.05, (double)1.0F, 0.05));
      this.f2492 = (C0918)this.m1867(new C0918(f7590, (double)1.0F, (double)0.5F, (double)2.0F, 0.05));
      this.f7587 = (double)-10.0F;
      C0702 var10000 = this.f2866;
      C0365 var10001 = this.f7250;
      Objects.requireNonNull(var10001);
      var10000.m1426(var10001::m0946);
      this.f5909.m1426(() -> !this.f5827.m0707(f3528));
      this.f2492.m1426(() -> !this.f5827.m0707(f3528));
   }

   public boolean m1649() {
      return false;
   }

   public void m2892(class_1297 var1) {
      this.f7587 = C0705.m1166();
      this.f7538 = f2862.field_1724 != null && f2862.field_1724.field_6017 > (double)0.0F && !f2862.field_1724.method_24828() && !f2862.field_1724.method_6101() && !f2862.field_1724.method_5799() && !f2862.field_1724.method_5765();
      String var3 = (String)this.f5827.m1445();
      byte var4 = -1;
      switch (var3.hashCode()) {
         case 2808:
            if (var3.equals(f0794)) {
               var4 = 3;
            }
            break;
         case 72315:
            if (var3.equals(f3433)) {
               var4 = 5;
            }
            break;
         case 80433:
            if (var3.equals(f3892)) {
               var4 = 2;
            }
            break;
         case 2130206:
            if (var3.equals(f3533)) {
               var4 = 1;
            }
            break;
         case 65078556:
            if (var3.equals(f7890)) {
               var4 = 4;
            }
            break;
         case 65197416:
            if (var3.equals(f5665)) {
               var4 = 0;
            }
      }

      class_3414 var10000;
      switch (var4) {
         case 0 -> var10000 = (class_3414)class_3417.field_15015.comp_349();
         case 1 -> var10000 = (class_3414)class_3417.field_14793.comp_349();
         case 2 -> var10000 = class_3417.field_15197;
         case 3 -> var10000 = class_3417.field_14627;
         case 4 -> var10000 = class_3417.field_26980;
         case 5 -> var10000 = (class_3414)class_3417.field_15204.comp_349();
         default -> var10000 = null;
      }

      class_3414 var2 = var10000;
      if (var2 != null) {
         float var5 = this.f2492.m2298() * (this.f7538 ? 1.2F : 1.0F);
         f2862.method_1483().method_4873(class_1109.method_4757(var2, var5, this.f5909.m2298()));
      }

   }

   public void m1804(class_332 var1, float var2) {
      float var3 = (float)((C0705.m1166() - this.f7587) / (double)this.f1395.m2298());
      if (!(var3 < 0.0F) && !(var3 >= 1.0F) && !f2862.field_1690.method_31044().method_31035()) {
         float var4 = 1.0F - C0138.m3083(var3);
         float var5 = 1.0F + 0.5F * C0138.m0862(var3);
         float var6 = (float)f2862.method_22683().method_4486() / 2.0F;
         float var7 = (float)f2862.method_22683().method_4502() / 2.0F;
         int var8 = C0067.m0399(this.f7538 && this.f7250.m0946() ? this.f2866.m0222() : this.f3461.m0222(), var4);
         float var9 = this.f3095.m2298() * (this.f7538 ? 1.25F : 1.0F);
         float var10 = this.f7428.m2298();
         String var11 = (String)this.f2961.m1445();
         byte var12 = -1;
         switch (var11.hashCode()) {
            case 68905:
               if (var11.equals(f3927)) {
                  var12 = 2;
               }
               break;
            case 29314283:
               if (var11.equals(f8266)) {
                  var12 = 1;
               }
               break;
            case 2018617584:
               if (var11.equals(f1494)) {
                  var12 = 0;
               }
         }

         switch (var12) {
            case 0:
               float var20 = var9 * 3.2F * var5;
               C1039.m1718(var1, C0760.j, var6 - var20 / 2.0F, var7 - var20 / 2.0F, var20, var8, false);
               break;
            case 1:
               float var19 = var9 * 0.9F * var5;
               float var14 = var9 * 0.8F;

               for(int var15 = -1; var15 <= 1; var15 += 2) {
                  for(int var16 = -1; var16 <= 1; var16 += 2) {
                     float var17 = var6 + (float)var15 * var19;
                     float var18 = var7 + (float)var16 * var19;
                     C1039.m2876(var1, var15 > 0 ? var17 - var14 : var17, var18 - var10 / 2.0F, var14, var10, var10 / 2.0F, var8);
                     C1039.m2876(var1, var17 - var10 / 2.0F, var16 > 0 ? var18 - var14 : var18, var10, var14, var10 / 2.0F, var8);
                  }
               }
               break;
            case 2:
               float var13 = var9 * 0.45F * (2.0F - var5);
               C1039.m1461(var1, var6, var7, var13 + 1.0F, C0067.m0399(-16777216, var4 * 0.5F));
               C1039.m1461(var1, var6, var7, var13, var8);
               break;
            default:
               float var21 = var9 * 0.55F * var5;
               float var22 = var9;

               for(int var23 = 0; var23 < 4; ++var23) {
                  var1.method_51448().pushMatrix();
                  var1.method_51448().translate(var6, var7);
                  var1.method_51448().rotate((float)((Math.PI / 4D) + (double)var23 * Math.PI / (double)2.0F));
                  C1039.m2876(var1, var21 - 0.5F, -var10 / 2.0F - 0.5F, var22 + 1.0F, var10 + 1.0F, (var10 + 1.0F) / 2.0F, C0067.m0399(-16777216, var4 * 0.45F));
                  C1039.m2876(var1, var21, -var10 / 2.0F, var22, var10, var10 / 2.0F, var8);
                  var1.method_51448().popMatrix();
               }
         }

      }
   }

   static {
      f2709 = f7913[0];
      f1491 = f7913[1];
      f6921 = f7913[2];
      f3487 = f7913[3];
      f4183 = f7913[4];
      f2230 = f7913[5];
      f3209 = f7913[6];
      f1251 = f7913[7];
      f5267 = f7913[8];
      f5444 = f7913[9];
      f4235 = f7913[10];
      f4462 = f7913[11];
      f7870 = f7913[12];
      f4655 = f7913[13];
      f7515 = f7913[14];
      f3311 = f7913[15];
      f6124 = f7913[16];
      V5LL63MTQGAB4ESTHC = f7913[17];
      f5283 = f7913[18];
      f0178 = f7913[19];
      f5607 = f7913[20];
      f6005 = f7913[21];
      f2284 = f7913[22];
      f1860 = f7913[23];
      f1650 = new String[]{f2709, f1491, f6921, f3487, f4183, f2230, f3209, f1251, f5267, f5444, f4235, f4462, f7870, f4655, f7515, f3311, f6124, V5LL63MTQGAB4ESTHC, f5283, f0178, f5607, f6005, f2284, f1860};
      f3886 = f1650[0];
      f0007 = f1650[1];
      f3562 = f1650[2];
      f6186 = f1650[3];
      f1494 = f1650[4];
      f8266 = f1650[5];
      f3927 = f1650[6];
      f0025 = f1650[7];
      f2847 = f1650[8];
      f0256 = f1650[9];
      f0668 = f1650[10];
      f4697 = f1650[11];
      f8257 = f1650[12];
      f1159 = f1650[13];
      f1176 = f1650[14];
      f3528 = f1650[15];
      f5665 = f1650[16];
      f3533 = f1650[17];
      f3892 = f1650[18];
      f0794 = f1650[19];
      f7890 = f1650[20];
      f3433 = f1650[21];
      f2292 = f1650[22];
      f7590 = f1650[23];
   }

   // $FF: synthetic method
   private static int m1650(int var0) {
      return var0 ^ 1723820806;
   }

   // $FF: synthetic method
   private static int m1812(int var0) {
      return var0 ^ -440016740;
   }
}
