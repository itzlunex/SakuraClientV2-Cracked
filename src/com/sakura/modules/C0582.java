package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.worldutil.C0819;
import com.sakura.internal.C0944;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.events.Events;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_2338;
import net.minecraft.class_3486;
import net.minecraft.class_3610;

public class C0582 extends C0955 {
   private final C1004 f8208;
   private final C0918 f0857;
   private final C0918 f2953;
   private final C0918 f0563;
   private final C0918 f7338;
   private final C0918 f2626;
   private final C0365 f3813;
   private final C0365 f5683;
   private final C1004 f1923;
   private final C0702 f1837;
   private double[] f8251;
   private int f4013;
   private int f6213;
   private int f2273;
   private int f5242;
   private int f6478;
   private long f8346;
   // $FF: synthetic field
   private static final String[] f3059;
   // $FF: synthetic field
   private static final String f7136;
   // $FF: synthetic field
   private static final String f7534;
   // $FF: synthetic field
   private static final String f6711;
   // $FF: synthetic field
   private static final String f0515;
   // $FF: synthetic field
   private static final String f1597;
   // $FF: synthetic field
   private static final String f3103;
   // $FF: synthetic field
   private static final String f2012;
   // $FF: synthetic field
   private static final String f1235;
   // $FF: synthetic field
   private static final String f5386;
   // $FF: synthetic field
   private static final String f0766;
   // $FF: synthetic field
   private static final String f2140;
   // $FF: synthetic field
   private static final String f1276;
   // $FF: synthetic field
   private static final String f0805;
   // $FF: synthetic field
   private static final String f8406;
   // $FF: synthetic field
   private static final String f5507;
   // $FF: synthetic field
   private static final String f3510;
   // $FF: synthetic field
   private static final String f0652;
   // $FF: synthetic field
   private static final String f4585;
   // $FF: synthetic field
   private static final String f0180;
   // $FF: synthetic field
   private static final String f2099;
   // $FF: synthetic field
   private static final String f5311;
   // $FF: synthetic field
   private static final int f6170 = -371358822;
   // $FF: synthetic field
   private static final int f8264 = -122756356;
   // $FF: synthetic field
   private static final String[] f0359 = C0944.m1551("81jNX0dnuK8mIziaQTNvXFloGvhjz4ENO75PxK+x+kHQwvmi7H9E3Xi52Zcaa/+Ga/VwKNcFW/6dv6dmsPpfwFTjNoE+ibkPDXpHVO9SXbHkVG0kLgZvvdT1xUREUSQgMJ/TqPgr7DBs0q3AyBXHtgeQlUz6leqjwph8qs8cENE/VvU4gZIEWPyfjIu4tl6/yuLbP1STIS4cVXFB4cRTp6gDE5s5QATHegWRBavHA9EN0XCF3emOiVlatK199Xi+80GXZxx37xFbevbWzplc4WVhDz6i1NQNk3zpzIHroDxDRsMM0h5nr+AX8CAo4aAIjT9LLWikxHb9ZY34sn95VCmiUdNzVw6zX5mFnxhgF5+0dDjP5XeYGZEv6pp60lZbrVdzbmRw8fYqgNH/O7/4nYSRKQeAXMS4HpJYci4A1DfpSaPKLVsHsONYAxIz+XjnLM4Lw54RMmZ66vftxqHKQmTxbViBClgaH+5drEi0GVBer6QWr2ACC8RHpxSa3pWw1IwOHwAJRvomhYCMAnqcxA/e1l9zfqJkS8Ppwl4RiJu/R/n3Y0rbN/LfqGquwHL/1uGSwxewfVPTkwHhF5k+N+b/uBKeRrp9W5XI24el7SZ0PFDAp+0=");
   // $FF: synthetic field
   private static final String f4147;
   // $FF: synthetic field
   private static final String f8219;
   // $FF: synthetic field
   private static final String f2858;
   // $FF: synthetic field
   private static final String f0412;
   // $FF: synthetic field
   private static final String f2279;
   // $FF: synthetic field
   private static final String f4351;
   // $FF: synthetic field
   private static final String f0930;
   // $FF: synthetic field
   private static final String f2084;
   // $FF: synthetic field
   private static final String f6552;
   // $FF: synthetic field
   private static final String f5458;
   // $FF: synthetic field
   private static final String f5586;
   // $FF: synthetic field
   private static final String f0712;
   // $FF: synthetic field
   private static final String f7970;
   // $FF: synthetic field
   private static final String f2502;
   // $FF: synthetic field
   private static final String f4632;
   // $FF: synthetic field
   private static final String PpJBHcpxjqaQQYMYfvfHNH;
   // $FF: synthetic field
   private static final String f5629;
   // $FF: synthetic field
   private static final String f2625;
   // $FF: synthetic field
   private static final String f1940;
   // $FF: synthetic field
   private static final String f6054;
   // $FF: synthetic field
   private static final String f6666;

   public C0582() {
      super(f7136, f7534, C0418.b, C0574.C);
      this.f8208 = (C1004)this.m1867(new C1004(f6711, f0515, new String[]{f0515, f1597, f3103, f2012}));
      this.f0857 = (C0918)this.m1867(new C0918(f1235, (double)10.0F, (double)4.0F, (double)24.0F, (double)1.0F));
      this.f2953 = (C0918)this.m1867(new C0918(f5386, (double)1.0F, 0.4, (double)3.0F, 0.05, f0766));
      this.f0563 = (C0918)this.m1867(new C0918(f2140, (double)1.0F, (double)0.0F, (double)4.0F, 0.1, f0766));
      this.f7338 = (C0918)this.m1867(new C0918(f1276, 0.7, 0.1, (double)1.5F, 0.05));
      this.f2626 = (C0918)this.m1867(new C0918(f0805, (double)0.5F, 0.1, (double)1.0F, 0.05));
      this.f3813 = (C0365)this.m1867(new C0365(f8406, true));
      this.f5683 = (C0365)this.m1867(new C0365(f5507, false));
      this.f1923 = (C1004)this.m1867(new C1004(f3510, f0652, new String[]{f0652, f4585, f0180, f2099}));
      this.f1837 = (C0702)this.m1867(new C0702(f5311, -6295297, false));
      this.f8251 = new double[0];
      this.f6213 = Integer.MIN_VALUE;
      this.f8346 = -1L;
      this.f1837.m1426(() -> this.f1923.m0707(f2099));
   }

   public String m1624() {
      return (String)this.f8208.m1445();
   }

   protected void m0250() {
      this.f6213 = Integer.MIN_VALUE;
      this.f4013 = 0;
   }

   private void m1117(int var1) {
      int var2 = f2862.field_1724.method_31477();
      int var3 = f2862.field_1724.method_31478();
      int var4 = f2862.field_1724.method_31479();
      long var5 = f2862.field_1687.method_75260();
      if (var2 != this.f6213 || var3 != this.f2273 || var4 != this.f5242 || var1 != this.f6478 || var5 - this.f8346 >= 15L) {
         this.f6213 = var2;
         this.f2273 = var3;
         this.f5242 = var4;
         this.f6478 = var1;
         this.f8346 = var5;
         int var7 = (2 * var1 + 1) * (2 * var1 + 1);
         if (this.f8251.length < var7 * 4) {
            this.f8251 = new double[var7 * 4];
         }

         this.f4013 = 0;
         class_2338.class_2339 var8 = new class_2338.class_2339();

         for(int var9 = -var1; var9 <= var1; ++var9) {
            for(int var10 = -var1; var10 <= var1; ++var10) {
               if (var9 * var9 + var10 * var10 <= var1 * var1) {
                  double var11 = Double.NaN;
                  double var13 = Double.NaN;

                  for(int var15 = var3 + 3; var15 >= var3 - 8; --var15) {
                     var8.method_10103(var2 + var9, var15, var4 + var10);
                     class_3610 var16 = f2862.field_1687.method_8316(var8);
                     if (var16.method_15767(class_3486.field_15517)) {
                        if (Double.isNaN(var11) && !f2862.field_1687.method_8316(var8.method_10084()).method_15767(class_3486.field_15517)) {
                           var11 = (double)((float)var15 + var16.method_15763(f2862.field_1687, var8));
                        }
                     } else if (!Double.isNaN(var11) && f2862.field_1687.method_8320(var8).method_26216()) {
                        var13 = (double)var15 + 1.02;
                        break;
                     }
                  }

                  if (!Double.isNaN(var11)) {
                     int var17 = this.f4013 * 4;
                     this.f8251[var17] = (double)(var2 + var9) + (double)0.5F;
                     this.f8251[var17 + 1] = var11 + 0.02;
                     this.f8251[var17 + 2] = (double)(var4 + var10) + (double)0.5F;
                     this.f8251[var17 + 3] = Double.isNaN(var13) ? var11 - (double)2.0F : var13;
                     ++this.f4013;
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
         String var2 = (String)this.f1923.m1445();
         byte var3 = -1;
         switch (var2.hashCode()) {
            case 80774569:
               if (var2.equals(f4585)) {
                  var3 = 0;
               }
               break;
            case 1747881028:
               if (var2.equals(f0180)) {
                  var3 = 1;
               }
               break;
            case 2029746065:
               if (var2.equals(f2099)) {
                  var3 = 2;
               }
         }

         int var10000;
         switch (var3) {
            case 0 -> var10000 = C0067.m0957(Events.m1148().m0222(), Events.m1148().m2937(), var1);
            case 1 -> var10000 = C0067.m0957(-12714032, -12743681, var1);
            case 2 -> var10000 = this.f1837.m0222();
            default -> var10000 = C0067.m0957(-3146753, -9449217, var1);
         }

         return var10000;
      }
   }

   private float m3224(double var1, double var3, double var5) {
      double var7 = (double)this.f2953.m2298();
      double var9 = var1 / var7;
      double var11 = var3 / var7;
      String var13 = (String)this.f8208.m1445();
      byte var14 = -1;
      switch (var13.hashCode()) {
         case -1421170653:
            if (var13.equals(f1597)) {
               var14 = 0;
            }
            break;
         case -347056906:
            if (var13.equals(f2012)) {
               var14 = 2;
            }
            break;
         case 64992049:
            if (var13.equals(f3103)) {
               var14 = 1;
            }
      }

      switch (var14) {
         case 0:
            double var24 = Math.hypot(var1 - (double)this.f6213, var3 - (double)this.f5242);
            return (float)((double)0.5F + (double)0.5F * Math.sin(var24 * (double)1.5F / var7 - var5 * (double)3.0F));
         case 1:
            double var23 = Math.sin(var9 * 1.3 + var5) * Math.cos(var11 * 1.3 - var5 * 0.8);
            return (float)Math.pow(Math.max((double)0.0F, var23), (double)2.0F);
         case 2:
            double var15 = Math.sin(var9 * 3.1 + var5 * (double)2.0F) + Math.sin(var11 * 2.7 - var5 * 1.6) + Math.sin((var9 + var11) * 2.3 + var5);
            return (float)Math.pow(Math.max((double)0.0F, var15 / (double)3.0F + 0.3), (double)4.0F);
         default:
            double var25 = Math.sin(var9 * 1.1 + var5 * 1.3) + Math.sin(var11 * 1.1 - var5);
            double var17 = Math.sin((var9 + var11) * 0.8 + var5 * 0.7) + Math.sin((var9 - var11) * 0.9 - var5 * 0.9);
            double var19 = !(Math.abs(var25) < 0.35) && !(Math.abs(var17) < 0.35) ? (double)0.0F : (double)1.0F;
            double var21 = 0.3 * ((double)0.5F + (double)0.5F * Math.sin(var9 * (double)2.0F + var11 * (double)2.0F + var5 * (double)2.0F));
            return (float)Math.min((double)1.0F, var19 * (0.6 + var21) + var21 * 0.3);
      }
   }

   public void m0925(WorldRenderContext var1, float var2) {
      if (f2862.field_1724 != null && f2862.field_1687 != null) {
         int var3 = this.f0857.m1886();
         this.m1117(var3);
         double var4 = f2862.field_1724.method_23317();
         double var6 = f2862.field_1724.method_23321();
         double var8 = C0705.m1166() * (double)this.f0563.m2298();
         float var10 = this.f7338.m2298();
         float var11 = 1.0F - this.f2626.m2298();
         float var12 = 0.9F * this.f2953.m2298();

         for(int var13 = 0; var13 < this.f4013; ++var13) {
            int var14 = var13 * 4;
            double var15 = this.f8251[var14];
            double var17 = this.f8251[var14 + 1];
            double var19 = this.f8251[var14 + 2];
            double var21 = Math.hypot(var15 - var4, var19 - var6);
            float var23 = (float)Math.max((double)0.0F, (double)1.0F - var21 / (double)(var3 + 1));
            if (!(var23 < 0.03F)) {
               float var24 = this.m3224(var15, var19, var8);
               if (var24 <= var11) {
                  var24 = 0.0F;
               }

               float var25 = var24 * var10 * var23;
               int var26 = this.m2586((float)((var17 - f2862.field_1724.method_23318() + (double)4.0F) / (double)8.0F));
               if (this.f3813.m0946() && var25 > 0.02F) {
                  C0327.m2879(this.f8208.m0707(f2012) ? C0760.l : C0760.a, var15, var17, var19, var12 * (0.6F + var24), (float)var8, C0067.m0399(C0067.m0957(var26, -1, var24 * 0.4F), var25), true);
               }

               if (this.f5683.m0946() && !Double.isNaN(this.f8251[var14 + 3])) {
                  float var27 = this.m3224(var15 + (double)0.5F, var19 + (double)0.5F, var8 * 0.7) * var10 * var23 * 0.5F;
                  if (var27 > 0.02F) {
                     C0327.m2879(C0760.a, var15, this.f8251[var14 + 3], var19, var12 * 1.4F, 0.0F, C0067.m0399(var26, var27), true);
                  }
               }
            }
         }

      }
   }

   static {
      f4147 = f0359[0];
      f8219 = f0359[1];
      f2858 = f0359[2];
      f0412 = f0359[3];
      f2279 = f0359[4];
      f4351 = f0359[5];
      f0930 = f0359[6];
      f2084 = f0359[7];
      f6552 = f0359[8];
      f5458 = f0359[9];
      f5586 = f0359[10];
      f0712 = f0359[11];
      f7970 = f0359[12];
      f2502 = f0359[13];
      f4632 = f0359[14];
      PpJBHcpxjqaQQYMYfvfHNH = f0359[15];
      f5629 = f0359[16];
      f2625 = f0359[17];
      f1940 = f0359[18];
      f6054 = f0359[19];
      f6666 = f0359[20];
      f3059 = new String[]{f4147, f8219, f2858, f0412, f2279, f4351, f0930, f2084, f6552, f5458, f5586, f0712, f7970, f2502, f4632, PpJBHcpxjqaQQYMYfvfHNH, f5629, f2625, f1940, f6054, f6666};
      f7136 = f3059[0];
      f7534 = f3059[1];
      f6711 = f3059[2];
      f0515 = f3059[3];
      f1597 = f3059[4];
      f3103 = f3059[5];
      f2012 = f3059[6];
      f1235 = f3059[7];
      f5386 = f3059[8];
      f0766 = f3059[9];
      f2140 = f3059[10];
      f1276 = f3059[11];
      f0805 = f3059[12];
      f8406 = f3059[13];
      f5507 = f3059[14];
      f3510 = f3059[15];
      f0652 = f3059[16];
      f4585 = f3059[17];
      f0180 = f3059[18];
      f2099 = f3059[19];
      f5311 = f3059[20];
   }

   // $FF: synthetic method
   private static int m1816(int var0) {
      return var0 ^ -862526904;
   }

   // $FF: synthetic method
   private static int m0699(int var0) {
      return var0 ^ -1111018583;
   }
}
