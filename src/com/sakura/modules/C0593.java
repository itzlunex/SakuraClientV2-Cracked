package com.sakura.modules;

import com.sakura.worldutil.C0039;
import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0138;
import com.sakura.worldutil.C0705;
import com.sakura.internal.C0736;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.util.C1046;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1309;
import net.minecraft.class_243;

public class C0593 extends C0898 {
   private final C1004 f1537;
   private final C0365 f7114;
   private final C0365 f5935;
   private final C0918 f5109;
   private final C0918 f1770;
   private final C1046 f0028;
   private final C1004 f2480;
   private final C0918 f5937;
   private final C0918 f1895;
   private final C0918 f3586;
   private final C0918 f1720;
   private final C0918 f4848;
   private final C1046 f2914;
   private final C0918 f1426;
   private final C0918 f1153;
   private final C1046 f5106;
   private final C1004 f1764;
   private final C0918 f0765;
   private final C0918 f5583;
   private final C0702 f1335;
   private final C0365 f7388;
   private final C0138 f5366;
   private class_1309 f4107;
   // $FF: synthetic field
   private static final String[] f0036;
   // $FF: synthetic field
   private static final String f7215;
   // $FF: synthetic field
   private static final String f7727;
   // $FF: synthetic field
   private static final String f5932;
   // $FF: synthetic field
   private static final String f3171;
   // $FF: synthetic field
   private static final String f4976;
   // $FF: synthetic field
   private static final String f8523;
   // $FF: synthetic field
   private static final String f2846;
   // $FF: synthetic field
   private static final String f4711;
   // $FF: synthetic field
   private static final String f6204;
   // $FF: synthetic field
   private static final String f3526;
   // $FF: synthetic field
   private static final String f8513;
   // $FF: synthetic field
   private static final String f1486;
   // $FF: synthetic field
   private static final String f8438;
   // $FF: synthetic field
   private static final String f6229;
   // $FF: synthetic field
   private static final String n2qd76sz2zvv4;
   // $FF: synthetic field
   private static final String f4722;
   // $FF: synthetic field
   private static final String f4108;
   // $FF: synthetic field
   private static final String f4449;
   // $FF: synthetic field
   private static final String f6211;
   // $FF: synthetic field
   private static final String f4611;
   // $FF: synthetic field
   private static final String f0569;
   // $FF: synthetic field
   private static final String f3704;
   // $FF: synthetic field
   private static final String f1280;
   // $FF: synthetic field
   private static final String f2294;
   // $FF: synthetic field
   private static final String f6589;
   // $FF: synthetic field
   private static final String f3307;
   // $FF: synthetic field
   private static final String f2186;
   // $FF: synthetic field
   private static final String f8458;
   // $FF: synthetic field
   private static final String f7937;
   // $FF: synthetic field
   private static final String afTZXnywsebWmfQW;
   // $FF: synthetic field
   private static final String f5375;
   // $FF: synthetic field
   private static final String f4336;
   // $FF: synthetic field
   private static final String f8148;
   // $FF: synthetic field
   private static final String f1575;
   // $FF: synthetic field
   private static final String f0599;
   // $FF: synthetic field
   private static final String f2839;
   // $FF: synthetic field
   private static final int f7936 = 714950592;
   // $FF: synthetic field
   private static final int f1188 = -1606125363;
   // $FF: synthetic field
   private static final String[] f0994 = C0736.m0115("OoEqPtJzsqgvDd5d7s+iRIo7uwTMX3qv5dXRo5pnbrASeISv8B6FVqku2A0pr9+09AcqnsMTG/mwVJV+rOnmmBxojY+rj+kCVsuyNZ38AlG2Lct8DqpGDRR3RRBZbrm09IbL8YfBf5VxT1d8sK8gdvKOfbEXZBSfhzRGQlTmqmlJ7K6PDvVOTUqmyOc1xmZHPV02hr/p4gFAqZI4N8s6xwIbruYJrrSYF1F9tBzgSFkYqQhixYGF5P85o76m5QBRU5m91YuhhJ2CGiN1u6WrjBH3juHMvyHU3J/Xtlx7FY1vJm6CQ2zaBLOKpGUGV3MjLUNt2iOdU/KBTwOOpcS6AyPXN8jRzQnPzZoQKup4xIep3Pjg3LGmn5w+cwcFTJykqq/0Qpy0CkhbrQ0AsOe9fFTLwlpNrITKrpi1K7JpJpzajggiwRIsv1LUK4FE9kIAOAhz89BVfJQHgbZPzA9JhiiBxj3KbRxHImqFj8E/vz2M1Ph01iPxeYDzvC/YnDiMxlBr1AUVcxH6DaqCdBUAK28BGIopFpTnnECjtEAgC32Wm7V4KqyQ2E+QU0jY5VMw7k2P/JA2G0Jc9B2kTTCQs4C5od6ZKn/zVoNxt3+nJ7y99W2KqgHtDziXxJehog/DSKJNIR/H1xf2kmcNvwcZdkvcn1C1yYEC5VlgOwbwLNdt/wzadA8DvRESl15Lbf5I2bYATpyt6BxmatuoNQHHszumTLGe6kxDHysBwdffvSrc43bgOG142ZQxvMmQaeV0WXQQd9o/TTckZ/F51x8D9JbPN2UHLcUZbPCSUqsCg9mmjRkn895dEEm/BkdayzHskt5vAEfgwsTnVfzI9xlKq+pxw3pCYAPxX92z2IzPgDywgW1QGWLxX7ycqaqXbjfd70jNN9f94FpOtPcQAtVw0L7gYAO7W4dAwGvStuWL97VCezDog9iWejhieeyjc9hmYi7D8Xp/vDVT3g==");
   // $FF: synthetic field
   private static final String f0244;
   // $FF: synthetic field
   private static final String f7162;
   // $FF: synthetic field
   private static final String f2389;
   // $FF: synthetic field
   private static final String f7616;
   // $FF: synthetic field
   private static final String f6059;
   // $FF: synthetic field
   private static final String f5966;
   // $FF: synthetic field
   private static final String f1079;
   // $FF: synthetic field
   private static final String f2416;
   // $FF: synthetic field
   private static final String f4146;
   // $FF: synthetic field
   private static final String f3935;
   // $FF: synthetic field
   private static final String f1110;
   // $FF: synthetic field
   private static final String f2312;
   // $FF: synthetic field
   private static final String f5384;
   // $FF: synthetic field
   private static final String f4885;
   // $FF: synthetic field
   private static final String f6457;
   // $FF: synthetic field
   private static final String f2106;
   // $FF: synthetic field
   private static final String f6608;
   // $FF: synthetic field
   private static final String f1033;
   // $FF: synthetic field
   private static final String f6030;
   // $FF: synthetic field
   private static final String f0792;
   // $FF: synthetic field
   private static final String f5415;
   // $FF: synthetic field
   private static final String f3700;
   // $FF: synthetic field
   private static final String f6516;
   // $FF: synthetic field
   private static final String f7029;
   // $FF: synthetic field
   private static final String f8524;
   // $FF: synthetic field
   private static final String f6179;
   // $FF: synthetic field
   private static final String f6591;
   // $FF: synthetic field
   private static final String f3592;
   // $FF: synthetic field
   private static final String f1154;
   // $FF: synthetic field
   private static final String f1990;
   // $FF: synthetic field
   private static final String f0588;
   // $FF: synthetic field
   private static final String f8521;
   // $FF: synthetic field
   private static final String f5802;
   // $FF: synthetic field
   private static final String f6035;
   // $FF: synthetic field
   private static final String f4143;
   // $FF: synthetic field
   private static final String f3899;

   public C0593() {
      super(f7215, f7727, C0418.a, C0574.f);
      this.f1537 = (C1004)this.m1867(new C1004(f5932, f3171, new String[]{f3171, f4976, f8523, f2846}));
      this.f7114 = (C0365)this.m1867(new C0365(f4711, true));
      this.f5935 = (C0365)this.m1867(new C0365(f6204, false));
      this.f5109 = (C0918)this.m1867(new C0918(f3526, (double)3.5F, (double)1.0F, (double)10.0F, (double)0.5F, f8513));
      this.f1770 = (C0918)this.m1867(new C0918(f1486, (double)48.0F, (double)8.0F, (double)96.0F, (double)1.0F));
      this.f0028 = (C1046)this.m1867(new C1046(f3171));
      this.f2480 = (C1004)this.f0028.m1867(new C1004(f8438, f6229, new String[]{n2qd76sz2zvv4, f4722, f6229, f4108, f4449}));
      this.f5937 = (C0918)this.f0028.m1867(new C0918(f6211, (double)3.0F, (double)1.0F, (double)8.0F, (double)1.0F));
      this.f1895 = (C0918)this.f0028.m1867(new C0918(f4611, (double)22.0F, (double)4.0F, (double)48.0F, (double)1.0F));
      this.f3586 = (C0918)this.f0028.m1867(new C0918(f0569, (double)22.0F, (double)2.0F, (double)60.0F, (double)1.0F));
      this.f1720 = (C0918)this.f0028.m1867(new C0918(f3704, 0.3, 0.1, 1.2, 0.05));
      this.f4848 = (C0918)this.f0028.m1867(new C0918(f1280, 0.9, 0.3, (double)2.0F, 0.05));
      this.f2914 = (C1046)this.m1867(new C1046(f8523));
      this.f1426 = (C0918)this.f2914.m1867(new C0918(f2294, (double)1.0F, 0.2, (double)3.0F, 0.1));
      this.f1153 = (C0918)this.f2914.m1867(new C0918(f6589, 0.45, 0.1, 1.2, 0.05));
      this.f5106 = (C1046)this.m1867(new C1046(f2846));
      this.f1764 = (C1004)this.f5106.m1867(new C1004(f3307, f2186, new String[]{f2186, f8458, f7937, afTZXnywsebWmfQW, f5375, f4336}));
      this.f0765 = (C0918)this.f5106.m1867(new C0918(f8148, 0.8, 0.2, (double)2.0F, 0.05));
      this.f5583 = (C0918)this.f5106.m1867(new C0918(f1575, (double)1.0F, (double)0.0F, (double)5.0F, 0.1));
      this.f1335 = (C0702)this.m1867(new C0702(f0599, -4608513, true));
      this.f7388 = (C0365)this.m1867(new C0365(f2839, true));
      this.f5366 = new C0138(0.0F, 8.0F);
      this.f0028.m1426(() -> this.f1537.m0707(f3171) || this.f1537.m0707(f4976));
      this.f2914.m1426(() -> this.f1537.m0707(f8523));
      this.f5106.m1426(() -> this.f1537.m0707(f2846));
   }

   public String m1624() {
      return (String)this.f1537.m1445();
   }

   public void m0925(WorldRenderContext var1, float var2) {
      class_1309 var3 = C0039.m0145(this.f7114.m0946(), (long)(this.f5109.m2298() * 1000.0F), this.f5935.m0946(), (double)this.f1770.m2298());
      if (var3 != null) {
         this.f4107 = var3;
      }

      float var4 = this.f5366.m0264(var3 != null ? 1.0F : 0.0F);
      if (this.f4107 != null && !(var4 < 0.01F) && !this.f4107.method_31481()) {
         class_243 var5 = this.f4107.method_30950(var2);
         float var6 = this.f4107.method_17681();
         float var7 = this.f4107.method_17682();
         float var8 = this.f7388.m0946() && this.f4107.field_6235 > 0 ? (float)this.f4107.field_6235 / 10.0F : 0.0F;
         float var9 = C0705.m2298();
         String var10 = (String)this.f1537.m1445();
         byte var11 = -1;
         switch (var10.hashCode()) {
            case -1997438886:
               if (var10.equals(f2846)) {
                  var11 = 2;
               }
               break;
            case 80074944:
               if (var10.equals(f4976)) {
                  var11 = 0;
               }
               break;
            case 2018617584:
               if (var10.equals(f8523)) {
                  var11 = 1;
               }
         }

         switch (var11) {
            case 0 -> this.m2472(var5, var6, var7, var4, var8, var9);
            case 1 -> this.m2638(var5, var6, var7, var4, var8, var9);
            case 2 -> this.m1103(var5, var7, var4, var8, var9);
            default -> this.m0702(var5, var6, var7, var4, var8, var9);
         }

      }
   }

   private int m0238(float var1, float var2, float var3) {
      int var4 = this.f1335.m2586(var1);
      if (var3 > 0.0F) {
         var4 = C0067.m0957(var4, -46502, var3 * 0.8F);
      }

      return C0067.m0399(var4, var2);
   }

   private double[] m3359(int var1, int var2, double var3, float var5, float var6, float var7) {
      double var8 = (Double)this.f4848.m1445() * Math.max(0.6, (double)var5 * 1.1);
      double var10 = (double)var1 / (double)var2 * Math.PI * (double)2.0F;
      String var12 = (String)this.f2480.m1445();
      byte var13 = -1;
      switch (var12.hashCode()) {
         case -1812072687:
            if (var12.equals(f4108)) {
               var13 = 2;
            }
            break;
         case -290313361:
            if (var12.equals(f4722)) {
               var13 = 1;
            }
            break;
         case 65070944:
            if (var12.equals(f4449)) {
               var13 = 3;
            }
            break;
         case 76451882:
            if (var12.equals(n2qd76sz2zvv4)) {
               var13 = 0;
            }
      }

      double[] var10000;
      switch (var13) {
         case 0:
            var10000 = new double[]{Math.cos(var3 + var10) * var8, Math.sin(var3 * 0.7 + (double)var1 * 1.3) * (double)var6 * 0.3, Math.sin(var3 + var10) * var8};
            break;
         case 1:
            double var28 = ((double)0.5F + (double)0.5F * Math.sin(var3 * 0.35 + (double)var1 * Math.PI)) * (double)var6 - (double)var6 * (double)0.5F;
            var10000 = new double[]{Math.cos(var3 + var10) * var8, var28, Math.sin(var3 + var10) * var8};
            break;
         case 2:
            double var14 = ((var3 * 0.08 + (double)var1 / (double)var2) % (double)1.0F + (double)1.0F) % (double)1.0F;
            var10000 = new double[]{Math.cos(var3 * 1.4 + var10) * var8, var14 * (double)var6 * 1.15 - (double)var6 * 0.55, Math.sin(var3 * 1.4 + var10) * var8};
            break;
         case 3:
            var10000 = new double[]{Math.sin(var3 * 1.3 + (double)var1 * 2.1) * var8, Math.sin(var3 * 0.9 + (double)var1 * 1.7) * (double)var6 * 0.45, Math.cos(var3 * 1.1 + (double)var1 * 1.3) * var8};
            break;
         default:
            double var29 = var10 + (double)var7 * 0.15;
            double var16 = Math.toRadians((double)55.0F);
            double var18 = Math.cos(var3) * var8;
            double var20 = Math.sin(var3) * var8;
            double var22 = var20 * Math.sin(var16);
            var20 *= Math.cos(var16);
            double var24 = var18 * Math.cos(var29) - var20 * Math.sin(var29);
            double var26 = var18 * Math.sin(var29) + var20 * Math.cos(var29);
            var10000 = new double[]{var24, var22 * ((double)var6 / 1.8), var26};
      }

      return var10000;
   }

   private void m0702(class_243 var1, float var2, float var3, float var4, float var5, float var6) {
      int var7 = this.f5937.m1886();
      int var8 = Math.max(4, this.f1895.m1886() * 2);
      double var9 = (Double)this.f3586.m1445() * 0.2;
      double var11 = 0.03;
      float var13 = this.f1720.m2298();
      double var14 = var1.field_1351 + (double)var3 * 0.55;
      double[] var16 = new double[var8];
      double[] var17 = new double[var8];
      double[] var18 = new double[var8];
      float[] var19 = new float[var8];
      float[] var20 = new float[var8];
      int[] var21 = new int[var8];
      int[] var22 = new int[var8];

      for(int var23 = 0; var23 < var7; ++var23) {
         double var24 = (double)var6 * var9 + (this.f2480.m0707(f6229) ? (double)var23 * 1.9 : (double)0.0F);

         for(int var26 = 0; var26 < var8; ++var26) {
            int var27 = var8 - 1 - var26;
            float var28 = 1.0F - (float)var27 / (float)var8;
            double[] var29 = this.m3359(var23, var7, var24 - (double)var27 * var11, var2, var3, var6);
            var16[var26] = var1.field_1352 + var29[0];
            var17[var26] = var14 + var29[1];
            var18[var26] = var1.field_1350 + var29[2];
            float var30 = (float)Math.pow((double)var28, 0.85);
            int var31 = this.m0238((float)var23 * 0.25F + (float)var27 * 0.01F, 1.0F, var5);
            var19[var26] = var13 * 2.4F * (0.15F + 0.85F * var30);
            var20[var26] = var13 * 0.9F * (0.1F + 0.9F * var30);
            var21[var26] = C0067.m0399(var31, var4 * 0.8F * var28);
            var22[var26] = C0067.m0399(C0067.m0957(var31, -1, 0.6F), var4 * var28);
         }

         C0327.m2274(var16, var17, var18, var8, var19, var21, C0760.a);
         C0327.m2274(var16, var17, var18, var8, var20, var22, C0760.b);
         int var32 = this.m0238((float)var23 * 0.25F, 1.0F, var5);
         C0327.m1911(C0760.a, var16[var8 - 1], var17[var8 - 1], var18[var8 - 1], var13 * 3.2F, 0.0F, C0067.m0399(var32, var4 * 0.75F), true);
         C0327.m1911(C0760.b, var16[var8 - 1], var17[var8 - 1], var18[var8 - 1], var13 * 1.3F, 0.0F, C0067.m0399(C0067.m0957(var32, -1, 0.7F), var4), true);
      }

   }

   private void m2472(class_243 var1, float var2, float var3, float var4, float var5, float var6) {
      int var7 = this.f5937.m1886();
      double var8 = (Double)this.f4848.m1445() * Math.max(0.7, (double)var2 * 1.2);
      float var10 = this.f1720.m2298() * 1.1F;
      double var11 = (Double)this.f3586.m1445() * 0.05;

      for(int var13 = 0; var13 < var7; ++var13) {
         double var14 = (double)var6 * var11 + (double)var13 / (double)var7 * Math.PI * (double)2.0F;

         for(int var16 = 6; var16 >= 1; --var16) {
            double var17 = var14 - (double)var16 * 0.09;
            double var19 = var1.field_1351 + (double)var3 * 0.6 + Math.sin(var17 * 2.3 + (double)var13) * (double)var3 * (double)0.25F;
            C0327.m1911(C0760.a, var1.field_1352 + Math.cos(var17) * var8, var19, var1.field_1350 + Math.sin(var17) * var8, var10 * (1.0F - (float)var16 / 8.0F) * 0.8F, 0.0F, this.m0238((float)var13 * 0.3F, var4 * (1.0F - (float)var16 / 7.0F) * 0.45F, var5), true);
         }

         double var21 = var1.field_1351 + (double)var3 * 0.6 + Math.sin(var14 * 2.3 + (double)var13) * (double)var3 * (double)0.25F;
         float var18 = (float)Math.sin((double)(var6 * 3.0F + (float)var13)) * 0.15F;
         int var22 = C0067.m0957(this.m0238((float)var13 * 0.3F, var4, var5), C0067.m0399(-1, var4), 0.45F);
         C0327.m1911(C0760.k, var1.field_1352 + Math.cos(var14) * var8, var21, var1.field_1350 + Math.sin(var14) * var8, var10, var18, var22, true);
      }

   }

   private void m2638(class_243 var1, float var2, float var3, float var4, float var5, float var6) {
      double var7 = Math.max(0.45, (double)var2 * 0.85);
      double var9 = (double)var6 * (Double)this.f1426.m1445() * (double)2.0F;
      double var11 = (double)0.5F - (double)0.5F * Math.cos(var9);
      double var13 = var1.field_1351 + var11 * (double)var3;
      double var15 = Math.sin(var9) >= (double)0.0F ? (double)-1.0F : (double)1.0F;
      double var17 = (Double)this.f1153.m1445() * (0.35 + 0.65 * Math.abs(Math.sin(var9)));
      byte var19 = 64;

      for(int var20 = 0; var20 < var19; ++var20) {
         double var21 = (double)var20 / (double)var19 * Math.PI * (double)2.0F;
         double var23 = (double)(var20 + 1) / (double)var19 * Math.PI * (double)2.0F;
         double var25 = var1.field_1352 + Math.cos(var21) * var7;
         double var27 = var1.field_1350 + Math.sin(var21) * var7;
         double var29 = var1.field_1352 + Math.cos(var23) * var7;
         double var31 = var1.field_1350 + Math.sin(var23) * var7;
         int var33 = this.m0238((float)var20 / (float)var19, var4 * 0.85F, var5);
         int var34 = this.m0238((float)(var20 + 1) / (float)var19, var4 * 0.85F, var5);
         int var35 = C0067.m2644(var33, 0);
         int var36 = C0067.m2644(var34, 0);
         C0327.m0029(var25, var13, var27, var33, var29, var13, var31, var34, var29, var13 + var17 * var15, var31, var36, var25, var13 + var17 * var15, var27, var35, true);
      }

      int var37 = this.m0238(0.0F, var4, var5);
      C0327.m0090(var1.field_1352, var13, var1.field_1350, (float)var7, 0.5F, C0067.m0399(var37, 0.7F), C0760.a, 0.0F);
      C0327.m0090(var1.field_1352, var13, var1.field_1350, (float)var7, 0.16F, C0067.m0957(var37, C0067.m0399(-1, var4), 0.6F), C0760.b, 0.0F);
   }

   private void m1103(class_243 var1, float var2, float var3, float var4, float var5) {
      String var7 = (String)this.f1764.m1445();
      byte var8 = -1;
      switch (var7.hashCode()) {
         case -347056906:
            if (var7.equals(afTZXnywsebWmfQW)) {
               var8 = 2;
            }
            break;
         case 2404129:
            if (var7.equals(f5375)) {
               var8 = 3;
            }
            break;
         case 2587250:
            if (var7.equals(f8458)) {
               var8 = 0;
            }
            break;
         case 68778607:
            if (var7.equals(f4336)) {
               var8 = 4;
            }
            break;
         case 69599270:
            if (var7.equals(f7937)) {
               var8 = 1;
            }
      }

      C0760 var10000;
      switch (var8) {
         case 0 -> var10000 = C0760.c;
         case 1 -> var10000 = C0760.d;
         case 2 -> var10000 = C0760.l;
         case 3 -> var10000 = C0760.e;
         case 4 -> var10000 = C0760.k;
         default -> var10000 = C0760.n;
      }

      C0760 var6 = var10000;
      float var11 = this.f0765.m2298() * (1.0F + var4 * 0.35F);
      double var12 = var1.field_1351 + (double)var2 * (double)0.5F;
      float var10 = var5 * this.f5583.m2298() * 1.5F;
      C0327.m1911(C0760.a, var1.field_1352, var12, var1.field_1350, var11 * 2.2F, 0.0F, this.m0238(0.5F, var3 * 0.45F, var4), true);
      C0327.m1911(var6, var1.field_1352, var12, var1.field_1350, var11, var10, this.m0238(0.0F, var3, var4), true);
   }

   static {
      f0244 = f0994[0];
      f7162 = f0994[1];
      f2389 = f0994[2];
      f7616 = f0994[3];
      f6059 = f0994[4];
      f5966 = f0994[5];
      f1079 = f0994[6];
      f2416 = f0994[7];
      f4146 = f0994[8];
      f3935 = f0994[9];
      f1110 = f0994[10];
      f2312 = f0994[11];
      f5384 = f0994[12];
      f4885 = f0994[13];
      f6457 = f0994[14];
      f2106 = f0994[15];
      f6608 = f0994[16];
      f1033 = f0994[17];
      f6030 = f0994[18];
      f0792 = f0994[19];
      f5415 = f0994[20];
      f3700 = f0994[21];
      f6516 = f0994[22];
      f7029 = f0994[23];
      f8524 = f0994[24];
      f6179 = f0994[25];
      f6591 = f0994[26];
      f3592 = f0994[27];
      f1154 = f0994[28];
      f1990 = f0994[29];
      f0588 = f0994[30];
      f8521 = f0994[31];
      f5802 = f0994[32];
      f6035 = f0994[33];
      f4143 = f0994[34];
      f3899 = f0994[35];
      f0036 = new String[]{f0244, f7162, f2389, f7616, f6059, f5966, f1079, f2416, f4146, f3935, f1110, f2312, f5384, f4885, f6457, f2106, f6608, f1033, f6030, f0792, f5415, f3700, f6516, f7029, f8524, f6179, f6591, f3592, f1154, f1990, f0588, f8521, f5802, f6035, f4143, f3899};
      f7215 = f0036[0];
      f7727 = f0036[1];
      f5932 = f0036[2];
      f3171 = f0036[3];
      f4976 = f0036[4];
      f8523 = f0036[5];
      f2846 = f0036[6];
      f4711 = f0036[7];
      f6204 = f0036[8];
      f3526 = f0036[9];
      f8513 = f0036[10];
      f1486 = f0036[11];
      f8438 = f0036[12];
      f6229 = f0036[13];
      n2qd76sz2zvv4 = f0036[14];
      f4722 = f0036[15];
      f4108 = f0036[16];
      f4449 = f0036[17];
      f6211 = f0036[18];
      f4611 = f0036[19];
      f0569 = f0036[20];
      f3704 = f0036[21];
      f1280 = f0036[22];
      f2294 = f0036[23];
      f6589 = f0036[24];
      f3307 = f0036[25];
      f2186 = f0036[26];
      f8458 = f0036[27];
      f7937 = f0036[28];
      afTZXnywsebWmfQW = f0036[29];
      f5375 = f0036[30];
      f4336 = f0036[31];
      f8148 = f0036[32];
      f1575 = f0036[33];
      f0599 = f0036[34];
      f2839 = f0036[35];
   }

   // $FF: synthetic method
   private static int m2379(int var0) {
      return var0 ^ -1801629256;
   }

   // $FF: synthetic method
   private static int m2467(int var0) {
      return var0 ^ -532561374;
   }
}
