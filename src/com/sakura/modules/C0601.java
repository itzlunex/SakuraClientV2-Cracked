package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.worldutil.C0819;
import com.sakura.internal.C0774;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.events.Events;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_243;

public class C0601 extends C0494 {
   private final C1004 f2463;
   private final C0918 f8184;
   private final C0918 f6202;
   private final C0918 f8122;
   private final C0918 f1048;
   private final C0918 f1099;
   private final C0918 f1756;
   private final C0918 f2576;
   private final C0365 f1560;
   private final C0365 f6684;
   private final C1004 f6681;
   private final C0702 f0295;
   private final C0702 f8496;
   private final List f2456;
   private final List f1901;
   private final Random f5776;
   // $FF: synthetic field
   private static final String[] f1262;
   // $FF: synthetic field
   private static final String f7510;
   // $FF: synthetic field
   private static final String f4455;
   // $FF: synthetic field
   private static final String f2212;
   // $FF: synthetic field
   private static final String f2191;
   // $FF: synthetic field
   private static final String f3991;
   // $FF: synthetic field
   private static final String f8321;
   // $FF: synthetic field
   private static final String f2326;
   // $FF: synthetic field
   private static final String f1898;
   // $FF: synthetic field
   private static final String f3002;
   // $FF: synthetic field
   private static final String f7051;
   // $FF: synthetic field
   private static final String f0684;
   // $FF: synthetic field
   private static final String f0053;
   // $FF: synthetic field
   private static final String f6763;
   // $FF: synthetic field
   private static final String f8479;
   // $FF: synthetic field
   private static final String f1827;
   // $FF: synthetic field
   private static final String f6752;
   // $FF: synthetic field
   private static final String f1476;
   // $FF: synthetic field
   private static final String f3702;
   // $FF: synthetic field
   private static final String f0691;
   // $FF: synthetic field
   private static final String f7611;
   // $FF: synthetic field
   private static final String f5455;
   // $FF: synthetic field
   private static final String f2753;
   // $FF: synthetic field
   private static final String f3277;
   // $FF: synthetic field
   private static final String f6342;
   // $FF: synthetic field
   private static final String f5637;
   // $FF: synthetic field
   private static final String f5341;
   // $FF: synthetic field
   private static final String f2883;
   // $FF: synthetic field
   private static final int f0401 = 814713457;
   // $FF: synthetic field
   private static final int f1004 = 1669891143;
   // $FF: synthetic field
   private static final String[] f2690 = new String[]{"Rift", "Dimensional rifts floating in the air", "Style", "Portal", "Vortex", "Crack", "Star Gate", "Tear", "Count", "Size", "Spawn Range", " b", "Min Height", "Max Height", "Spin", "x", "Drift", "Particles", "Glow", "Colors", "Void", "Theme", "Ender", "Fire", "Custom", "Color", "Core Color"};
   // $FF: synthetic field
   private static final String f2033;
   // $FF: synthetic field
   private static final String f5404;
   // $FF: synthetic field
   private static final String f6625;
   // $FF: synthetic field
   private static final String f7883;
   // $FF: synthetic field
   private static final String f3431;
   // $FF: synthetic field
   private static final String f8493;
   // $FF: synthetic field
   private static final String f6323;
   // $FF: synthetic field
   private static final String f0866;
   // $FF: synthetic field
   private static final String f6985;
   // $FF: synthetic field
   private static final String f8295;
   // $FF: synthetic field
   private static final String f5367;
   // $FF: synthetic field
   private static final String f1160;
   // $FF: synthetic field
   private static final String f0486;
   // $FF: synthetic field
   private static final String f0119;
   // $FF: synthetic field
   private static final String f4842;
   // $FF: synthetic field
   private static final String f7884;
   // $FF: synthetic field
   private static final String f6783;
   // $FF: synthetic field
   private static final String f5830;
   // $FF: synthetic field
   private static final String f4070;
   // $FF: synthetic field
   private static final String f1666;
   // $FF: synthetic field
   private static final String f2768;
   // $FF: synthetic field
   private static final String f1163;
   // $FF: synthetic field
   private static final String f2931;
   // $FF: synthetic field
   private static final String f0201;
   // $FF: synthetic field
   private static final String f6197;
   // $FF: synthetic field
   private static final String f0757;
   // $FF: synthetic field
   private static final String f7965;

   public C0601() {
      super(f7510, f4455, C0418.b, C0574.y);
      this.f2463 = (C1004)this.m1867(new C1004(f2212, f2191, new String[]{f2191, f3991, f8321, f2326, f1898}));
      this.f8184 = (C0918)this.m1867(new C0918(f3002, (double)4.0F, (double)1.0F, (double)12.0F, (double)1.0F));
      this.f6202 = (C0918)this.m1867(new C0918(f7051, 1.6, (double)0.5F, (double)5.0F, 0.1));
      this.f8122 = (C0918)this.m1867(new C0918(f0684, (double)20.0F, (double)8.0F, (double)60.0F, (double)2.0F, f0053));
      this.f1048 = (C0918)this.m1867(new C0918(f6763, (double)2.0F, (double)-4.0F, (double)20.0F, (double)1.0F, f0053));
      this.f1099 = (C0918)this.m1867(new C0918(f8479, (double)10.0F, (double)0.0F, (double)40.0F, (double)1.0F, f0053));
      this.f1756 = (C0918)this.m1867(new C0918(f1827, (double)1.0F, (double)0.0F, (double)4.0F, 0.1, f6752));
      this.f2576 = (C0918)this.m1867(new C0918(f1476, 0.3, (double)0.0F, (double)2.0F, 0.05));
      this.f1560 = (C0365)this.m1867(new C0365(f3702, true));
      this.f6684 = (C0365)this.m1867(new C0365(f0691, true));
      this.f6681 = (C1004)this.m1867(new C1004(f7611, f5455, new String[]{f5455, f2753, f3277, f6342, f5637}));
      this.f0295 = (C0702)this.m1867(new C0702(f5341, -5215233, false));
      this.f8496 = (C0702)this.m1867(new C0702(f2883, -14020785, false));
      this.f2456 = new ArrayList();
      this.f1901 = new ArrayList();
      this.f5776 = new Random();
      this.f0295.m1426(() -> this.f6681.m0707(f5637));
      this.f8496.m1426(() -> this.f6681.m0707(f5637));
   }

   public String m1624() {
      return (String)this.f2463.m1445();
   }

   protected void m0250() {
      this.f2456.clear();
      this.f1901.clear();
   }

   private int[] m3240() {
      if (C0819.m0946()) {
         return new int[]{C0819.m0511(0.0F), C0819.m0511(0.5F)};
      } else {
         String var1 = (String)this.f6681.m1445();
         byte var2 = -1;
         switch (var1.hashCode()) {
            case 2189910:
               if (var1.equals(f6342)) {
                  var2 = 2;
               }
               break;
            case 67099304:
               if (var1.equals(f3277)) {
                  var2 = 1;
               }
               break;
            case 80774569:
               if (var1.equals(f2753)) {
                  var2 = 0;
               }
               break;
            case 2029746065:
               if (var1.equals(f5637)) {
                  var2 = 3;
               }
         }

         int[] var10000;
         switch (var2) {
            case 0 -> var10000 = new int[]{Events.m1148().m0222(), C0067.m2333(Events.m1148().m2937(), 0.6F)};
            case 1 -> var10000 = new int[]{-12714040, -15848924};
            case 2 -> var10000 = new int[]{-20422, -10873856};
            case 3 -> var10000 = new int[]{this.f0295.m0222(), this.f8496.m0222()};
            default -> var10000 = new int[]{-5215233, -14020785};
         }

         return var10000;
      }
   }

   private com_sakura_ROOT.modules.C0929 m1592(class_243 var1) {
      com_sakura_ROOT.modules.C0929 var2 = new com_sakura_ROOT.modules.C0929();
      double var3 = this.f5776.nextDouble() * Math.PI * (double)2.0F;
      double var5 = (double)this.f8122.m2298() * (0.4 + this.f5776.nextDouble() * 0.6);
      double var7 = var1.field_1351 + (double)this.f1048.m2298() + this.f5776.nextDouble() * Math.max(0.1, (double)(this.f1099.m2298() - this.f1048.m2298()));
      var2.xcnRF85T55DvW = new class_243(var1.field_1352 + Math.cos(var3) * var5, var7, var1.field_1350 + Math.sin(var3) * var5);
      double var9 = this.f5776.nextDouble() * Math.PI * (double)2.0F;
      var2.qm4xfvv2MRfb = (new class_243(Math.cos(var9), (this.f5776.nextDouble() - (double)0.5F) * 0.3, Math.sin(var9))).method_1021((double)this.f2576.m2298() * 0.3);
      var2.PQGGSZuxCPcGc8mgc = this.f5776.nextFloat() * 6.28F;
      var2.CH4M6yTqdZgX8aiqus = this.f5776.nextBoolean() ? 1.0F : -1.0F;
      var2.H4nV88zGH7qCYiYpHgQ67 = this.f5776.nextInt(3);
      var2.f6aFLms4tr7FnfGQPtJ6j = C0705.m1166();
      return var2;
   }

   public void m0925(WorldRenderContext var1, float var2) {
      if (f2862.field_1724 != null) {
         class_243 var3 = f2862.field_1724.method_30950(var2);
         float var4 = Math.min(0.05F, C0705.m0619());
         int var5 = this.f8184.m1886();

         while(this.f2456.size() < var5) {
            this.f2456.add(this.m1592(var3));
         }

         while(this.f2456.size() > var5) {
            this.f2456.remove(this.f2456.size() - 1);
         }

         float var6 = C0705.m2298();
         int[] var7 = this.m3240();
         double var8 = (double)this.f8122.m2298() * 1.8;

         for(com_sakura_ROOT.modules.C0929 var11 : this.f2456) {
            var11.xcnRF85T55DvW = var11.xcnRF85T55DvW.method_1019(var11.qm4xfvv2MRfb.method_1021((double)var4));
            var11.PQGGSZuxCPcGc8mgc += var4 * this.f1756.m2298() * var11.CH4M6yTqdZgX8aiqus;
            double var12 = var11.xcnRF85T55DvW.method_1022(var3);
            if (var12 > var8) {
               com_sakura_ROOT.modules.C0929 var14 = this.m1592(var3);
               var11.xcnRF85T55DvW = var14.xcnRF85T55DvW;
               var11.qm4xfvv2MRfb = var14.qm4xfvv2MRfb;
               var11.f7862.m1337(0.0F);
               var11.f6aFLms4tr7FnfGQPtJ6j = C0705.m1166();
            }

            float var18 = var11.f7862.m0264(1.0F);
            this.m2506(var11, var18, var6, var7, var4, var3);
         }

         float var15 = C0705.m0619();
         Iterator var16 = this.f1901.iterator();

         while(var16.hasNext()) {
            C0241 var17 = (C0241)var16.next();
            if (!var17.m0657(var15, 0.0F, false)) {
               var16.remove();
            } else {
               int var13 = C0067.m0399(C0067.m0957(var7[0], -1, 0.4F), var17.m2568());
               C0327.m1911(C0760.l, var17.f2710, var17.f1535, var17.f4039, var17.f8113, var17.f6615, var13, true);
            }
         }

      }
   }

   private void m2289(double var1, double var3, double var5, double var7, double var9, float var11, int var12, int var13, float var14, float var15) {
      byte var16 = 28;
      int var17 = C0067.m0399(var12, var14 * var15);
      int var18 = C0067.m0399(var13, 0.5F * var15);

      for(int var19 = 0; var19 < var16; ++var19) {
         double var20 = (double)var19 * Math.PI * (double)2.0F / (double)var16;
         double var22 = (double)(var19 + 1) * Math.PI * (double)2.0F / (double)var16;
         double var24 = var7 * Math.cos(var20) * (double)var11;
         double var26 = Math.sin(var20) * (double)var11;
         double var28 = var9 * Math.cos(var20) * (double)var11;
         double var30 = var7 * Math.cos(var22) * (double)var11;
         double var32 = Math.sin(var22) * (double)var11;
         double var34 = var9 * Math.cos(var22) * (double)var11;
         C0327.m0029(var1, var3, var5, var17, var1 + var24, var3 + var26, var5 + var28, var18, var1 + var30, var3 + var32, var5 + var34, var18, var1, var3, var5, var17, true);
      }

   }

   private void m2506(com_sakura_ROOT.modules.C0929 var1, float var2, float var3, int[] var4, float var5, class_243 var6) {
      double var7 = var1.xcnRF85T55DvW.field_1352;
      double var9 = var1.xcnRF85T55DvW.field_1351;
      double var11 = var1.xcnRF85T55DvW.field_1350;
      float var13 = this.f6202.m2298() * var2;
      class_243 var14 = C0327.m2165();
      double var15 = var7 - var14.field_1352;
      double var17 = var11 - var14.field_1350;
      double var19 = Math.max(1.0E-6, Math.hypot(var15, var17));
      double var21 = -var17 / var19;
      double var23 = var15 / var19;
      int var25 = var4[0];
      int var26 = var4[1];
      int var27 = C0067.m0957(var25, -1, 0.5F);
      String var28 = (String)this.f2463.m1445();
      if (this.f6684.m0946()) {
         C0327.m1911(C0760.a, var7, var9, var11, var13 * 3.2F, 0.0F, C0067.m0399(var25, 0.35F * var2), true);
      }

      byte var30 = -1;
      switch (var28.hashCode()) {
         case -1726838578:
            if (var28.equals(f3991)) {
               var30 = 0;
            }
            break;
         case -203297319:
            if (var28.equals(f2326)) {
               var30 = 3;
            }
            break;
         case 2602626:
            if (var28.equals(f1898)) {
               var30 = 2;
            }
            break;
         case 65368474:
            if (var28.equals(f8321)) {
               var30 = 1;
            }
      }

      switch (var30) {
         case 0:
            for(int var47 = 0; var47 < 3; ++var47) {
               byte var49 = 30;
               double[] var51 = new double[var49];
               double[] var53 = new double[var49];
               double[] var54 = new double[var49];
               float[] var56 = new float[var49];
               int[] var57 = new int[var49];

               for(int var60 = 0; var60 < var49; ++var60) {
                  double var62 = (double)var60 / (double)(var49 - 1);
                  double var63 = (double)var1.PQGGSZuxCPcGc8mgc + var62 * Math.PI * (double)5.0F + (double)var47 * Math.PI * (double)2.0F / (double)3.0F;
                  double var43 = (double)var13 * ((double)1.0F - var62);
                  var51[var60] = var7 + Math.cos(var63) * var21 * var43;
                  var53[var60] = var9 + Math.sin(var63) * var43;
                  var54[var60] = var11 + Math.cos(var63) * var23 * var43;
                  var56[var60] = 0.06F * (1.0F - (float)var62);
                  var57[var60] = C0067.m0399(C0067.m0957(var25, var27, (float)var62), var2);
               }

               C0327.m2274(var51, var53, var54, var49, var56, var57, C0760.a);
            }
            break;
         case 1:
         case 2:
            byte var46 = 14;
            double[] var48 = new double[var46];
            double[] var33 = new double[var46];
            double[] var52 = new double[var46];
            float[] var35 = new float[var46];
            int[] var55 = new int[var46];
            Random var37 = new Random((long)var1.hashCode());

            for(int var58 = 0; var58 < var46; ++var58) {
               double var39 = (double)var58 / (double)(var46 - 1);
               double var41 = (var37.nextDouble() - (double)0.5F) * (double)var13 * 0.3;
               var48[var58] = var7 + var21 * var41;
               var33[var58] = var9 + (var39 - (double)0.5F) * (double)var13 * 2.4;
               var52[var58] = var11 + var23 * var41;
               var35[var58] = (float)(0.14 * (double)var13 * Math.sin(var39 * Math.PI));
               var55[var58] = C0067.m0399(var27, var2);
            }

            C0327.m2274(var48, var33, var52, var46, var35, var55, C0760.a);
            float[] var59 = new float[var46];

            for(int var61 = 0; var61 < var46; ++var61) {
               var59[var61] = var35[var61] * 0.3F;
            }

            C0327.m2274(var48, var33, var52, var46, var59, var55, C0760.b);
            break;
         case 3:
            this.m2289(var7, var9, var11, var21, var23, var13, var26, var25, 0.8F, var2);

            for(int var31 = 0; var31 < 12; ++var31) {
               double var32 = (double)var1.PQGGSZuxCPcGc8mgc + (double)var31 * Math.PI / (double)6.0F;
               double var34 = (double)var13 * 1.05;
               double var36 = var7 + Math.cos(var32) * var21 * var34;
               double var38 = var9 + Math.sin(var32) * var34;
               double var40 = var11 + Math.cos(var32) * var23 * var34;
               C0327.m1911(var31 % 3 == 0 ? C0760.n : C0760.b, var36, var38, var40, 0.18F * this.f6202.m2298(), (float)var32, C0067.m0399(var27, var2), true);
            }

            C0327.m1911(C0760.f, var7, var9, var11, var13 * 1.6F, var1.PQGGSZuxCPcGc8mgc, C0067.m0399(var25, 0.6F * var2), true);
            break;
         default:
            this.m2289(var7, var9, var11, var21, var23, var13, var26, var25, 0.6F, var2);
            C0327.m1911(C0760.f, var7, var9, var11, var13 * 2.0F, var1.PQGGSZuxCPcGc8mgc, C0067.m0399(var25, 0.7F * var2), true);
            C0327.m1911(C0760.a, var7, var9, var11, var13 * 0.8F, 0.0F, C0067.m0399(var27, 0.5F * var2), true);
      }

      if (this.f1560.m0946() && this.f5776.nextFloat() < 6.0F * var5) {
         C0241 var29 = new C0241();
         double var45 = this.f5776.nextDouble() * Math.PI * (double)2.0F;
         double var50 = (double)var13 * (1.4 + this.f5776.nextDouble());
         var29.f2710 = var7 + Math.cos(var45) * var21 * var50;
         var29.f1535 = var9 + Math.sin(var45) * var50;
         var29.f4039 = var11 + Math.cos(var45) * var23 * var50;
         var29.f5211 = (var7 - var29.f2710) * (double)1.5F;
         var29.f0528 = (var9 - var29.f1535) * (double)1.5F;
         var29.f4740 = (var11 - var29.f4039) * (double)1.5F;
         var29.f3370 = 0.8F;
         var29.f8113 = 0.12F * this.f6202.m2298();
         var29.f4949 = this.f5776.nextFloat();
         this.f1901.add(var29);

         while(this.f1901.size() > 300) {
            this.f1901.remove(0);
         }
      }

   }

   static {
      f2033 = f2690[0];
      f5404 = f2690[1];
      f6625 = f2690[2];
      f7883 = f2690[3];
      f3431 = f2690[4];
      f8493 = f2690[5];
      f6323 = f2690[6];
      f0866 = f2690[7];
      f6985 = f2690[8];
      f8295 = f2690[9];
      f5367 = f2690[10];
      f1160 = f2690[11];
      f0486 = f2690[12];
      f0119 = f2690[13];
      f4842 = f2690[14];
      f7884 = f2690[15];
      f6783 = f2690[16];
      f5830 = f2690[17];
      f4070 = f2690[18];
      f1666 = f2690[19];
      f2768 = f2690[20];
      f1163 = f2690[21];
      f2931 = f2690[22];
      f0201 = f2690[23];
      f6197 = f2690[24];
      f0757 = f2690[25];
      f7965 = f2690[26];
      f1262 = new String[]{f2033, f5404, f6625, f7883, f3431, f8493, f6323, f0866, f6985, f8295, f5367, f1160, f0486, f0119, f4842, f7884, f6783, f5830, f4070, f1666, f2768, f1163, f2931, f0201, f6197, f0757, f7965};
      f7510 = f1262[0];
      f4455 = f1262[1];
      f2212 = f1262[2];
      f2191 = f1262[3];
      f3991 = f1262[4];
      f8321 = f1262[5];
      f2326 = f1262[6];
      f1898 = f1262[7];
      f3002 = f1262[8];
      f7051 = f1262[9];
      f0684 = f1262[10];
      f0053 = f1262[11];
      f6763 = f1262[12];
      f8479 = f1262[13];
      f1827 = f1262[14];
      f6752 = f1262[15];
      f1476 = f1262[16];
      f3702 = f1262[17];
      f0691 = f1262[18];
      f7611 = f1262[19];
      f5455 = f1262[20];
      f2753 = f1262[21];
      f3277 = f1262[22];
      f6342 = f1262[23];
      f5637 = f1262[24];
      f5341 = f1262[25];
      f2883 = f1262[26];
   }

   // $FF: synthetic method
   private static int m2381(int var0) {
      return var0 ^ -1563204345;
   }

   // $FF: synthetic method
   private static int m0437(int var0) {
      return var0 ^ 1348586341;
   }
}
