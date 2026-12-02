package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.worldutil.C0819;
import com.sakura.internal.C0874;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.events.Events;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.Objects;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;

public class C0650 extends C0700 {
   private final C1004 f0505;
   private final C0918 f3015;
   private final C0918 f8103;
   private final C0918 f1230;
   private final C0918 f7685;
   private final C1004 f0473;
   private final C0702 f0001;
   private final C0702 f2400;
   private final C0365 f6762;
   private final C0365 f6911;
   private final C0918 f0601;
   private final C0365 f5886;
   private final C0918 f4234;
   private float[] f5509;
   private int f2290;
   private float[] f0113;
   private int f8144;
   private int f3876;
   private int f6446;
   private int f1707;
   private int f6157;
   private long f4135;
   private int f7244;
   private int XHXAFBkUPibogRUqGJ;
   // $FF: synthetic field
   private static final String[] f6533;
   // $FF: synthetic field
   private static final String f2288;
   // $FF: synthetic field
   private static final String f1809;
   // $FF: synthetic field
   private static final String f7802;
   // $FF: synthetic field
   private static final String f0450;
   // $FF: synthetic field
   private static final String f6003;
   // $FF: synthetic field
   private static final String f0737;
   // $FF: synthetic field
   private static final String f2924;
   // $FF: synthetic field
   private static final String f4043;
   // $FF: synthetic field
   private static final String PKVDzoMefidnYTzb;
   // $FF: synthetic field
   private static final String f5672;
   // $FF: synthetic field
   private static final String f4060;
   // $FF: synthetic field
   private static final String f6787;
   // $FF: synthetic field
   private static final String f4473;
   // $FF: synthetic field
   private static final String f4465;
   // $FF: synthetic field
   private static final String f6051;
   // $FF: synthetic field
   private static final String f0782;
   // $FF: synthetic field
   private static final String f4068;
   // $FF: synthetic field
   private static final String f8452;
   // $FF: synthetic field
   private static final String f2062;
   // $FF: synthetic field
   private static final String f2422;
   // $FF: synthetic field
   private static final String f6248;
   // $FF: synthetic field
   private static final String f5794;
   // $FF: synthetic field
   private static final String f6834;
   // $FF: synthetic field
   private static final String f4027;
   // $FF: synthetic field
   private static final String f2838;
   // $FF: synthetic field
   private static final int f0365 = -1568974065;
   // $FF: synthetic field
   private static final String[] f6040 = C0874.m2101("BjPFJVpicmwI+/d8349opbO7lAU4NC+Au5LSISTYT8+bx7q4rhJKkUuRiNnepBEO0qoh5GrN6OpnVWJ6UujQCb6wkDC+d42as+U5aHpYm/UgZvFHvAq2YYv4/ENXa4irykRjUy/4Ch4So60T2x4E6yATyRUMeGVwTrp/uw63aUZmomHXgKN+k+j1W9YCiGS59x92RBxDZ0RPNiBf2p5/OfgOAID5tu1EkSk0LH4GUJiapdAME7TLg+dbjJP42KWGmG6qGc27ZyDji8NgjntAgUus2Uop4QuqmDyiV1n50U0wkUFSHjBeCwpNycZsNIjEjy4046cg/6FCZOxwNXB2urHYFwEl/ysGHb9k7HU9n0rEYkhbczwKoQD4F13jHgNctwJXzimDaJMRIjMN80cqmvTy60773LKrMizsxMnUn/2em03511H5yR7otnRnPejAWoVkqw7LLzwEqBUqchs3GwGe7R2wdk0Ye6nBlShUaaZ4eXpWntMc8TV0xNk4PoNd/Xo4x1DI8m5/mTx2BexHY8ioR9suWwT4gfIsnANgxb5IaHQV3dddL/GLmFK6jv8EHLZ2gGn93UbxwqijU5paXXKOIJIu4N6LBF3r9d/LFjF2/z+lySw0Rb6PNngGzb76U4235J0bSAPjmd5hRR9vXupp68qJY475P+OreiYup8FM/GGBka3zrJ3XKO5o5axilpnwwYCZgOnuUTQX10ajibcehE7Rpc86");
   // $FF: synthetic field
   private static final String f8291;
   // $FF: synthetic field
   private static final String f3677;
   // $FF: synthetic field
   private static final String f3964;
   // $FF: synthetic field
   private static final String f5592;
   // $FF: synthetic field
   private static final String f1435;
   // $FF: synthetic field
   private static final String f0833;
   // $FF: synthetic field
   private static final String f4847;
   // $FF: synthetic field
   private static final String f0445;
   // $FF: synthetic field
   private static final String f7725;
   // $FF: synthetic field
   private static final String f6238;
   // $FF: synthetic field
   private static final String f0770;
   // $FF: synthetic field
   private static final String f3224;
   // $FF: synthetic field
   private static final String f0164;
   // $FF: synthetic field
   private static final String f6347;
   // $FF: synthetic field
   private static final String f1474;
   // $FF: synthetic field
   private static final String f3489;
   // $FF: synthetic field
   private static final String f3648;
   // $FF: synthetic field
   private static final String f3844;
   // $FF: synthetic field
   private static final String f0184;
   // $FF: synthetic field
   private static final String f2022;
   // $FF: synthetic field
   private static final String f8473;
   // $FF: synthetic field
   private static final String f8340;
   // $FF: synthetic field
   private static final String f0929;
   // $FF: synthetic field
   private static final String f4133;
   // $FF: synthetic field
   private static final String f7205;

   public C0650() {
      super(f2288, f1809, C0418.b, C0574.L);
      this.f0505 = (C1004)this.m1867(new C1004(f7802, f0450, new String[]{f0450, f6003, f0737, f2924}));
      this.f3015 = (C0918)this.m1867(new C0918(f4043, (double)7.0F, (double)3.0F, (double)16.0F, (double)1.0F));
      this.f8103 = (C0918)this.m1867(new C0918(PKVDzoMefidnYTzb, (double)6.0F, (double)2.0F, (double)16.0F, (double)1.0F, f5672));
      this.f1230 = (C0918)this.m1867(new C0918(f4060, 0.02, 0.005, 0.08, 0.005));
      this.f7685 = (C0918)this.m1867(new C0918(f6787, 0.8, 0.1, (double)1.0F, 0.05));
      this.f0473 = (C1004)this.m1867(new C1004(f4473, f4465, new String[]{f6051, f4465, f0782, f4068}));
      this.f0001 = (C0702)this.m1867(new C0702(f8452, -12716545, false));
      this.f2400 = (C0702)this.m1867(new C0702(f2062, -49680, false));
      this.f6762 = (C0365)this.m1867(new C0365(f2422, true));
      this.f6911 = (C0365)this.m1867(new C0365(f6248, true));
      this.f0601 = (C0918)this.m1867(new C0918(f5794, (double)7.0F, (double)2.0F, (double)20.0F, (double)1.0F, f6834));
      this.f5886 = (C0365)this.m1867(new C0365(f4027, true));
      this.f4234 = (C0918)this.m1867(new C0918(f2838, (double)4000.0F, (double)500.0F, (double)12000.0F, (double)500.0F));
      this.f5509 = new float[0];
      this.f0113 = new float[0];
      this.f3876 = Integer.MIN_VALUE;
      this.f4135 = -1L;
      this.f0001.m1426(() -> this.f0473.m0707(f6051));
      this.f2400.m1426(() -> !this.f0473.m0707(f4068));
      C0918 var10000 = this.f0601;
      C0365 var10001 = this.f6911;
      Objects.requireNonNull(var10001);
      var10000.m1426(var10001::m0946);
   }

   public String m1624() {
      return (String)this.f0505.m1445();
   }

   protected void m0250() {
      this.f3876 = Integer.MIN_VALUE;
      this.f2290 = 0;
      this.f8144 = 0;
   }

   private void m1117(int var1) {
      int var2 = f2862.field_1724.method_31477();
      int var3 = f2862.field_1724.method_31478();
      int var4 = f2862.field_1724.method_31479();
      long var5 = f2862.field_1687.method_75260();
      if (var2 != this.f3876 || var3 != this.f6446 || var4 != this.f1707 || var1 != this.f6157 || var5 - this.f4135 >= 8L) {
         this.f3876 = var2;
         this.f6446 = var3;
         this.f1707 = var4;
         this.f6157 = var1;
         this.f4135 = var5;
         int var7 = this.f8103.m1886();
         this.f7244 = var3 - var7;
         this.XHXAFBkUPibogRUqGJ = var3 + var7;
         int var8 = this.f4234.m1886();
         if (this.f5509.length < var8 * 7) {
            this.f5509 = new float[var8 * 7];
         }

         if (this.f0113.length < var8 * 4) {
            this.f0113 = new float[var8 * 4];
         }

         this.f2290 = 0;
         this.f8144 = 0;
         boolean var9 = !this.f0505.m0707(f6003) && !this.f0505.m0707(f2924);
         boolean var10 = this.f0505.m0707(f6003) || this.f0505.m0707(f0737);
         boolean var11 = this.f0505.m0707(f2924);
         class_2338.class_2339 var12 = new class_2338.class_2339();
         class_2338.class_2339 var13 = new class_2338.class_2339();

         for(int var14 = -var1; var14 <= var1; ++var14) {
            for(int var15 = -var1; var15 <= var1; ++var15) {
               if (var14 * var14 + var15 * var15 <= (var1 + 1) * (var1 + 1)) {
                  for(int var16 = this.f7244; var16 <= this.XHXAFBkUPibogRUqGJ; ++var16) {
                     var12.method_10103(var2 + var14, var16, var4 + var15);
                     class_2680 var17 = f2862.field_1687.method_8320(var12);
                     if (var17.method_26216()) {
                        boolean var18 = false;

                        for(class_2350 var22 : class_2350.values()) {
                           var13.method_10101(var12).method_10098(var22);
                           if (!f2862.field_1687.method_8320(var13).method_26216()) {
                              var18 = true;
                              break;
                           }
                        }

                        if (!this.f6762.m0946() || var18) {
                           int var26 = var2 + var14;
                           int var27 = var4 + var15;
                           if (var11) {
                              this.m2611((float)var26 + 0.5F, (float)var16 + 1.0F, (float)var27 + 0.5F);
                           } else {
                              boolean var28 = !f2862.field_1687.method_8320(var13.method_10101(var12).method_10098(class_2350.field_11036)).method_26216();
                              boolean var29 = !f2862.field_1687.method_8320(var13.method_10101(var12).method_10098(class_2350.field_11043)).method_26216();
                              boolean var23 = !f2862.field_1687.method_8320(var13.method_10101(var12).method_10098(class_2350.field_11035)).method_26216();
                              boolean var24 = !f2862.field_1687.method_8320(var13.method_10101(var12).method_10098(class_2350.field_11034)).method_26216();
                              boolean var25 = !f2862.field_1687.method_8320(var13.method_10101(var12).method_10098(class_2350.field_11039)).method_26216();
                              if (var9) {
                                 if (var28) {
                                    this.m1948((float)var26, (float)(var16 + 1), (float)var27, (float)(var26 + 1), (float)(var16 + 1), (float)var27);
                                    this.m1948((float)(var26 + 1), (float)(var16 + 1), (float)var27, (float)(var26 + 1), (float)(var16 + 1), (float)(var27 + 1));
                                    this.m1948((float)(var26 + 1), (float)(var16 + 1), (float)(var27 + 1), (float)var26, (float)(var16 + 1), (float)(var27 + 1));
                                    this.m1948((float)var26, (float)(var16 + 1), (float)(var27 + 1), (float)var26, (float)(var16 + 1), (float)var27);
                                 }

                                 if (var29 || var25) {
                                    this.m1948((float)var26, (float)var16, (float)var27, (float)var26, (float)(var16 + 1), (float)var27);
                                 }

                                 if (var29 || var24) {
                                    this.m1948((float)(var26 + 1), (float)var16, (float)var27, (float)(var26 + 1), (float)(var16 + 1), (float)var27);
                                 }

                                 if (var23 || var24) {
                                    this.m1948((float)(var26 + 1), (float)var16, (float)(var27 + 1), (float)(var26 + 1), (float)(var16 + 1), (float)(var27 + 1));
                                 }

                                 if (var23 || var25) {
                                    this.m1948((float)var26, (float)var16, (float)(var27 + 1), (float)var26, (float)(var16 + 1), (float)(var27 + 1));
                                 }
                              }

                              if (var10 && var28) {
                                 this.m2611((float)var26 + 0.5F, (float)var16 + 1.01F, (float)var27 + 0.5F);
                              }

                              if (this.f2290 >= var8 - 8) {
                                 return;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

      }
   }

   private void m1948(float var1, float var2, float var3, float var4, float var5, float var6) {
      int var7 = this.f2290 * 7;
      if (var7 + 7 <= this.f5509.length) {
         this.f5509[var7] = var1;
         this.f5509[var7 + 1] = var2;
         this.f5509[var7 + 2] = var3;
         this.f5509[var7 + 3] = var4;
         this.f5509[var7 + 4] = var5;
         this.f5509[var7 + 5] = var6;
         this.f5509[var7 + 6] = (var2 + var5) * 0.5F;
         ++this.f2290;
      }
   }

   private void m2611(float var1, float var2, float var3) {
      int var4 = this.f8144 * 4;
      if (var4 + 4 <= this.f0113.length) {
         this.f0113[var4] = var1;
         this.f0113[var4 + 1] = var2;
         this.f0113[var4 + 2] = var3;
         this.f0113[var4 + 3] = var2;
         ++this.f8144;
      }
   }

   private int m1199(float var1, double var2, float var4, double var5, double var7) {
      int var10;
      if (C0819.m0946()) {
         var10 = C0819.m0511((var1 - (float)this.f7244) / (float)Math.max(1, this.XHXAFBkUPibogRUqGJ - this.f7244));
      } else {
         String var11 = (String)this.f0473.m1445();
         byte var12 = -1;
         switch (var11.hashCode()) {
            case -2137162425:
               if (var11.equals(f4465)) {
                  var12 = 0;
               }
               break;
            case 65919651:
               if (var11.equals(f0782)) {
                  var12 = 1;
               }
         }

         float var10000;
         switch (var12) {
            case 0 -> var10000 = (var1 - (float)this.f7244) / (float)Math.max(1, this.XHXAFBkUPibogRUqGJ - this.f7244);
            case 1 -> var10000 = (float)Math.min((double)1.0F, var2 / (double)var4);
            default -> var10000 = 0.5F;
         }

         float var9 = var10000;
         var11 = (String)this.f0473.m1445();
         var12 = -1;
         switch (var11.hashCode()) {
            case 80066187:
               if (var11.equals(f6051)) {
                  var12 = 0;
               }
               break;
            case 80774569:
               if (var11.equals(f4068)) {
                  var12 = 1;
               }
         }

         int var19;
         switch (var12) {
            case 0 -> var19 = this.f0001.m0222();
            case 1 -> var19 = C0067.m0957(Events.m1148().m0222(), Events.m1148().m2937(), (var1 - (float)this.f7244) / (float)Math.max(1, this.XHXAFBkUPibogRUqGJ - this.f7244));
            default -> var19 = C0067.m0957(this.f0001.m2586(0.0F), this.f2400.m2586(0.5F), var9);
         }

         var10 = var19;
      }

      float var15 = this.f5886.m0946() ? (float)Math.pow(Math.max((double)0.0F, (double)1.0F - var2 / (double)(var4 + 1.0F)), 1.2) : 1.0F;
      var15 *= this.f7685.m2298();
      if (this.f6911.m0946()) {
         double var18 = Math.abs(var2 - var5);
         var15 *= 0.4F + (float)Math.max((double)0.0F, (double)1.0F - var18 / (double)1.5F) * 1.6F;
         if (var18 < (double)1.5F) {
            var10 = C0067.m0957(var10, -1, (float)Math.max((double)0.0F, (double)1.0F - var18 / (double)1.5F) * 0.5F);
         }
      }

      return C0067.m0399(var10, Math.min(1.0F, var15));
   }

   public void m0925(WorldRenderContext var1, float var2) {
      if (f2862.field_1724 != null && f2862.field_1687 != null) {
         int var3 = this.f3015.m1886();
         this.m1117(var3);
         double var4 = f2862.field_1724.method_23317();
         double var6 = f2862.field_1724.method_23318();
         double var8 = f2862.field_1724.method_23321();
         double var10 = C0705.m1166();
         float var12 = this.f1230.m2298();
         double var13 = this.f6911.m0946() ? var10 * (double)this.f0601.m2298() % (double)(var3 + 3) : (double)-999.0F;

         for(int var15 = 0; var15 < this.f2290; ++var15) {
            int var16 = var15 * 7;
            double var17 = (double)(this.f5509[var16] + this.f5509[var16 + 3]) * (double)0.5F - var4;
            double var19 = (double)(this.f5509[var16 + 2] + this.f5509[var16 + 5]) * (double)0.5F - var8;
            double var21 = Math.sqrt(var17 * var17 + var19 * var19);
            int var23 = this.m1199(this.f5509[var16 + 6], var21, (float)var3, var13, var10);
            if (var23 >>> 24 >= 6) {
               C0327.m2492((double)this.f5509[var16], (double)this.f5509[var16 + 1], (double)this.f5509[var16 + 2], (double)this.f5509[var16 + 3], (double)this.f5509[var16 + 4], (double)this.f5509[var16 + 5], var12, var23);
            }
         }

         for(int var24 = 0; var24 < this.f8144; ++var24) {
            int var25 = var24 * 4;
            double var26 = (double)this.f0113[var25] - var4;
            double var27 = (double)this.f0113[var25 + 2] - var8;
            double var28 = Math.sqrt(var26 * var26 + var27 * var27);
            int var29 = this.m1199(this.f0113[var25 + 3], var28, (float)var3, var13, var10);
            if (var29 >>> 24 >= 6) {
               C0327.m1911(this.f0505.m0707(f2924) ? C0760.b : C0760.a, (double)this.f0113[var25], (double)this.f0113[var25 + 1], (double)this.f0113[var25 + 2], this.f0505.m0707(f2924) ? 0.14F : 0.5F, 0.0F, var29, true);
            }
         }

      }
   }

   static {
      f8291 = f6040[0];
      f3677 = f6040[1];
      f3964 = f6040[2];
      f5592 = f6040[3];
      f1435 = f6040[4];
      f0833 = f6040[5];
      f4847 = f6040[6];
      f0445 = f6040[7];
      f7725 = f6040[8];
      f6238 = f6040[9];
      f0770 = f6040[10];
      f3224 = f6040[11];
      f0164 = f6040[12];
      f6347 = f6040[13];
      f1474 = f6040[14];
      f3489 = f6040[15];
      f3648 = f6040[16];
      f3844 = f6040[17];
      f0184 = f6040[18];
      f2022 = f6040[19];
      f8473 = f6040[20];
      f8340 = f6040[21];
      f0929 = f6040[22];
      f4133 = f6040[23];
      f7205 = f6040[24];
      f6533 = new String[]{f8291, f3677, f3964, f5592, f1435, f0833, f4847, f0445, f7725, f6238, f0770, f3224, f0164, f6347, f1474, f3489, f3648, f3844, f0184, f2022, f8473, f8340, f0929, f4133, f7205};
      f2288 = f6533[0];
      f1809 = f6533[1];
      f7802 = f6533[2];
      f0450 = f6533[3];
      f6003 = f6533[4];
      f0737 = f6533[5];
      f2924 = f6533[6];
      f4043 = f6533[7];
      PKVDzoMefidnYTzb = f6533[8];
      f5672 = f6533[9];
      f4060 = f6533[10];
      f6787 = f6533[11];
      f4473 = f6533[12];
      f4465 = f6533[13];
      f6051 = f6533[14];
      f0782 = f6533[15];
      f4068 = f6533[16];
      f8452 = f6533[17];
      f2062 = f6533[18];
      f2422 = f6533[19];
      f6248 = f6533[20];
      f5794 = f6533[21];
      f6834 = f6533[22];
      f4027 = f6533[23];
      f2838 = f6533[24];
   }

   // $FF: synthetic method
   private static int m1503(int var0) {
      return var0 ^ 1420970388;
   }
}
