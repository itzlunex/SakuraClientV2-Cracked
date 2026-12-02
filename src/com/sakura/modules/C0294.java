package com.sakura.modules;

import com.sakura.worldutil.C0039;
import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0138;
import com.sakura.worldutil.C0705;
import com.sakura.internal.C0367;
import com.sakura.util.C0314;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1538;
import net.minecraft.class_1657;

public class C0294 extends C0177 {
   private final C0314 f4422;
   private final C0918 f5069;
   private final C0918 f1358;
   private final C0365 f4643;
   private final C0918 f6078;
   private final C0918 f4301;
   private final C0918 f2487;
   private final C0702 f5280;
   private final List f4675;
   private final List f1824;
   private final List f2464;
   private final Random f4491;
   // $FF: synthetic field
   private static final String[] f6727;
   // $FF: synthetic field
   private static final String f8486;
   // $FF: synthetic field
   private static final String f0795;
   // $FF: synthetic field
   private static final String f5398;
   // $FF: synthetic field
   private static final String f0481;
   // $FF: synthetic field
   private static final String f3549;
   // $FF: synthetic field
   private static final String f5475;
   // $FF: synthetic field
   private static final String f0494;
   // $FF: synthetic field
   private static final String f7265;
   // $FF: synthetic field
   private static final String f1890;
   // $FF: synthetic field
   private static final String f2412;
   // $FF: synthetic field
   private static final String f4928;
   // $FF: synthetic field
   private static final String f1380;
   // $FF: synthetic field
   private static final String f1221;
   // $FF: synthetic field
   private static final String f4010;
   // $FF: synthetic field
   private static final String f1636;
   // $FF: synthetic field
   private static final String f7506;
   // $FF: synthetic field
   private static final int f4617 = -932379513;
   // $FF: synthetic field
   private static final String[] f7054 = C0367.m2448("v5nfYLhIpfZwtXu5UjhXfQKCzJo1SpEJq4tyBvFRvfWrMzwW0o5Q6AMO/AdPI7R2ba2cUuRegHugLEwvCDBiXJ8SDcE9AxMSpZTqQHXxshrkJK64allPGedS7PjQsSj9yzjbG2ZWQ4dyeJYt+2pa+Ufbphm4e2/9Ax0YT4mPgLBEuZwUTZymf/wV0vZC6Rsl9YdQMJgXVRQ22auMgelnpraWs8fxqe6vjMlIxnS1DV1p+72DG3t7X/mxcqautmkCdw0BCcDdwoqQpBkQw2q/I15Z322jedWmQrpJlPP+a5RxwUXUR4G0UKPyVFD1Y+zOAIWAgOIIldCVz3fafuElSzMtI9Qy19hlClEEdtAr+hZZfrRUBFfyrXRRtzmU4tRFyGd67fcHH44IR7bPtnILgFFaJljh+iGYVTImSdsTro3RpF9km14buBU1u29bUWi5Tn6qJ2r7GdQQlUOvbkV0EByFwKGdAbiiNV3438SEFrG3yQx/ne2puryTthZ/chFrVbv/yiGF3mlseT66WYaY9s3eR1vALw==");
   // $FF: synthetic field
   private static final String f0393;
   // $FF: synthetic field
   private static final String f4136;
   // $FF: synthetic field
   private static final String f0933;
   // $FF: synthetic field
   private static final String f5704;
   // $FF: synthetic field
   private static final String f7576;
   // $FF: synthetic field
   private static final String f4042;
   // $FF: synthetic field
   private static final String f0483;
   // $FF: synthetic field
   private static final String f0819;
   // $FF: synthetic field
   private static final String f4615;
   // $FF: synthetic field
   private static final String f6728;
   // $FF: synthetic field
   private static final String f0318;
   // $FF: synthetic field
   private static final String f7201;
   // $FF: synthetic field
   private static final String f7298;
   // $FF: synthetic field
   private static final String f1714;
   // $FF: synthetic field
   private static final String f5363;
   // $FF: synthetic field
   private static final String f3283;

   public C0294() {
      super(f8486, f0795, C0418.a, C0574.t);
      this.f4422 = (C0314)this.m1867(new C0314(f5398, List.of(f0481, f3549, f5475, f0494, f7265, f1890), new String[]{f0481, f3549, f5475}));
      this.f5069 = (C0918)this.m1867(new C0918(f2412, 1.6, (double)0.5F, (double)4.0F, 0.1, f4928));
      this.f1358 = (C0918)this.m1867(new C0918(f1380, 0.45, 0.1, (double)1.5F, 0.05));
      this.f4643 = (C0365)this.m1867(new C0365(f1221, false));
      this.f6078 = (C0918)this.m1867(new C0918(f3549, (double)4.0F, (double)0.0F, (double)8.0F, (double)1.0F));
      this.f4301 = (C0918)this.m1867(new C0918(f4010, (double)28.0F, (double)0.0F, (double)60.0F, (double)2.0F));
      this.f2487 = (C0918)this.m1867(new C0918(f1636, (double)64.0F, (double)16.0F, (double)128.0F, (double)4.0F));
      this.f5280 = (C0702)this.m1867(new C0702(f7506, -4608513, true));
      this.f4675 = new ArrayList();
      this.f1824 = new ArrayList();
      this.f2464 = new ArrayList();
      this.f4491 = new Random();
      C0039.m3162(this::m1961);
   }

   private void m1961(class_1309 var1) {
      if (this.m1868() && (!this.f4643.m0946() || var1 instanceof class_1657)) {
         if (f2862.field_1724 == null || !(var1.method_5858(f2862.field_1724) > (double)(this.f2487.m2298() * this.f2487.m2298()))) {
            com_sakura_ROOT.modules.C0149 var2 = new com_sakura_ROOT.modules.C0149();
            var2.C8ZuPyzyj8ZETCS = var1.method_23317();
            var2.pufJynJpKfcYvQwZ = var1.method_23318();
            var2.obcsSECi8bcMc = var1.method_23321();
            var2.Xv6bzb9nKeiBCtCgGFC75 = var1.method_17682();
            if (this.f4422.m0707(f3549)) {
               for(int var3 = 0; var3 < this.f6078.m1886(); ++var3) {
                  var2.adnFrA9qgQVr.add(new com_sakura_ROOT.modules.C0571((this.f4491.nextDouble() - (double)0.5F) * 0.9, (this.f4491.nextDouble() - (double)0.5F) * 0.9, (float)var3 * 0.12F, this.f4491.nextFloat() * 6.0F));
               }
            }

            this.f4675.add(var2);
            if (this.f4422.m0707(f5475)) {
               for(int var11 = 0; var11 < this.f4301.m1886(); ++var11) {
                  C0241 var4 = new C0241();
                  var4.f5660 = var11 % 3 == 0 ? C0760.c : C0760.l;
                  var4.f2710 = var2.C8ZuPyzyj8ZETCS;
                  var4.f1535 = var2.pufJynJpKfcYvQwZ + (double)var2.Xv6bzb9nKeiBCtCgGFC75 * (double)0.5F;
                  var4.f4039 = var2.obcsSECi8bcMc;
                  double var5 = this.f4491.nextDouble() * Math.PI * (double)2.0F;
                  double var7 = (this.f4491.nextDouble() - 0.3) * Math.PI * 0.6;
                  double var9 = (double)2.5F + this.f4491.nextDouble() * (double)3.5F;
                  var4.f5211 = Math.cos(var5) * Math.cos(var7) * var9;
                  var4.f0528 = Math.sin(var7) * var9 + (double)1.5F;
                  var4.f4740 = Math.sin(var5) * Math.cos(var7) * var9;
                  var4.f3370 = 0.8F + this.f4491.nextFloat() * 0.7F;
                  var4.f8113 = 0.18F + this.f4491.nextFloat() * 0.2F;
                  var4.f0231 = (this.f4491.nextFloat() - 0.5F) * 10.0F;
                  var4.f4949 = this.f4491.nextFloat();
                  this.f1824.add(var4);
               }
            }

            if (this.f4422.m0707(f7265)) {
               for(int var12 = 0; var12 < 3; ++var12) {
                  com_sakura_ROOT.modules.C0502 var14 = new com_sakura_ROOT.modules.C0502();
                  var14.H5oyFWmCeRRQZY3TQaEFV = var2.C8ZuPyzyj8ZETCS;
                  var14.ixTfbqiD4WyWdcfo = var2.pufJynJpKfcYvQwZ + (double)var2.Xv6bzb9nKeiBCtCgGFC75 * (double)0.5F;
                  var14.dwNeQZy8oFdQmywN9oy4Gqb3 = var2.obcsSECi8bcMc;
                  double var15 = this.f4491.nextDouble() * Math.PI * (double)2.0F;
                  var14.BGZwSoXNyyKMVD7qEP = Math.cos(var15) * 1.2;
                  var14.fB9WiPWSkwZQt = Math.sin(var15) * 1.2;
                  var14.vFqr9PgGGRvGtrfP = 0.45F + (float)var12 * 0.18F + this.f4491.nextFloat() * 0.1F;
                  var14.ecWNvyNAYNKTZy = (float)var12 * 0.33F;
                  this.f2464.add(var14);
               }
            }

            if (this.f4422.m0707(f1890) && f2862.field_1687 != null) {
               class_1538 var13 = new class_1538(class_1299.field_6112, f2862.field_1687);
               var13.method_29498(true);
               var13.method_24203(var2.C8ZuPyzyj8ZETCS, var2.pufJynJpKfcYvQwZ, var2.obcsSECi8bcMc);
               f2862.field_1687.method_53875(var13);
            }

         }
      }
   }

   protected void m0250() {
      this.f4675.clear();
      this.f1824.clear();
      this.f2464.clear();
   }

   public void m0925(WorldRenderContext var1, float var2) {
      float var3 = C0705.m0619();
      float var4 = this.f5069.m2298();
      Iterator var5 = this.f4675.iterator();

      while(var5.hasNext()) {
         com_sakura_ROOT.modules.C0149 var6 = (com_sakura_ROOT.modules.C0149)var5.next();
         var6.s3DGcpAAtqqSjAdtwKAKq8fn += var3;
         float var7 = var6.s3DGcpAAtqqSjAdtwKAKq8fn / var4;
         if (var7 >= 1.0F) {
            var5.remove();
         } else {
            if (this.f4422.m0707(f0481)) {
               this.m0607(var6, var7);
            }

            if (this.f4422.m0707(f0494)) {
               this.m3031(var6, var7);
            }

            for(com_sakura_ROOT.modules.C0571 var9 : var6.adnFrA9qgQVr) {
               this.m3086(var6, var9, var7);
            }
         }
      }

      Iterator var10 = this.f2464.iterator();

      while(var10.hasNext()) {
         com_sakura_ROOT.modules.C0502 var11 = (com_sakura_ROOT.modules.C0502)var10.next();
         var11.hp4grY2Y6RkDXoJ3 += var3;
         var11.H5oyFWmCeRRQZY3TQaEFV += var11.BGZwSoXNyyKMVD7qEP * (double)var3;
         var11.dwNeQZy8oFdQmywN9oy4Gqb3 += var11.fB9WiPWSkwZQt * (double)var3;
         var11.ixTfbqiD4WyWdcfo += (double)((11.0F - var11.hp4grY2Y6RkDXoJ3 * 6.0F) * var3);
         int var13 = this.f5280.m2586(var11.ecWNvyNAYNKTZy);
         if (var11.hp4grY2Y6RkDXoJ3 >= var11.vFqr9PgGGRvGtrfP) {
            this.m3139(var11);
            var10.remove();
         } else {
            C0327.m1911(C0760.a, var11.H5oyFWmCeRRQZY3TQaEFV, var11.ixTfbqiD4WyWdcfo, var11.dwNeQZy8oFdQmywN9oy4Gqb3, 0.7F, 0.0F, C0067.m0399(var13, 0.6F), true);
            C0327.m1911(C0760.b, var11.H5oyFWmCeRRQZY3TQaEFV, var11.ixTfbqiD4WyWdcfo, var11.dwNeQZy8oFdQmywN9oy4Gqb3, 0.22F, 0.0F, C0067.m0957(var13, -1, 0.6F), true);
         }
      }

      Iterator var12 = this.f1824.iterator();

      while(var12.hasNext()) {
         C0241 var14 = (C0241)var12.next();
         if (!var14.m0657(var3, 4.0F, false)) {
            var12.remove();
         } else {
            int var15 = C0067.m0399(C0067.m0957(this.f5280.m2586(var14.f4949), -1, 0.3F), var14.m2568());
            C0327.m1911(var14.f5660, var14.f2710, var14.f1535, var14.f4039, var14.f8113, var14.f6615, var15, true);
         }
      }

   }

   private void m0607(com_sakura_ROOT.modules.C0149 var1, float var2) {
      float var3 = C0138.m0862(Math.min(1.0F, var2 / 0.12F));
      float var4 = 1.0F - Math.max(0.0F, (var2 - 0.25F) / 0.75F);
      float var5 = var3 * var4;
      double var6 = (Double)this.f1358.m1445() * (0.35 + 0.65 * (double)var4);
      double var8 = var1.pufJynJpKfcYvQwZ + (double)60.0F;
      int var10 = this.f5280.m2586(0.0F);
      int var11 = C0067.m0957(var10, -1, 0.6F);

      for(int var12 = 0; var12 < 2; ++var12) {
         double var13 = (double)var12 * Math.PI / (double)2.0F + (double)C0705.m2298() * (double)0.5F;
         double var15 = Math.cos(var13) * var6;
         double var17 = Math.sin(var13) * var6;
         int var19 = C0067.m0399(var10, var5 * 0.9F);
         int var20 = C0067.m2644(var10, 0);
         C0327.m0029(var1.C8ZuPyzyj8ZETCS - var15, var1.pufJynJpKfcYvQwZ, var1.obcsSECi8bcMc - var17, var19, var1.C8ZuPyzyj8ZETCS + var15, var1.pufJynJpKfcYvQwZ, var1.obcsSECi8bcMc + var17, var19, var1.C8ZuPyzyj8ZETCS + var15, var8, var1.obcsSECi8bcMc + var17, var20, var1.C8ZuPyzyj8ZETCS - var15, var8, var1.obcsSECi8bcMc - var17, var20, true);
         double var21 = var15 * 0.3;
         double var23 = var17 * 0.3;
         int var25 = C0067.m0399(var11, var5);
         C0327.m0029(var1.C8ZuPyzyj8ZETCS - var21, var1.pufJynJpKfcYvQwZ, var1.obcsSECi8bcMc - var23, var25, var1.C8ZuPyzyj8ZETCS + var21, var1.pufJynJpKfcYvQwZ, var1.obcsSECi8bcMc + var23, var25, var1.C8ZuPyzyj8ZETCS + var21, var8, var1.obcsSECi8bcMc + var23, C0067.m2644(var11, 0), var1.C8ZuPyzyj8ZETCS - var21, var8, var1.obcsSECi8bcMc - var23, C0067.m2644(var11, 0), true);
      }

      float var26 = C0138.m0862(var2 * 1.4F);
      C0327.m2879(C0760.j, var1.C8ZuPyzyj8ZETCS, var1.pufJynJpKfcYvQwZ + 0.03, var1.obcsSECi8bcMc, 0.5F + var26 * 4.5F, var2 * 3.0F, C0067.m0399(var10, (1.0F - var2) * 0.9F), true);
      C0327.m2879(C0760.a, var1.C8ZuPyzyj8ZETCS, var1.pufJynJpKfcYvQwZ + 0.02, var1.obcsSECi8bcMc, 2.5F, 0.0F, C0067.m0399(var10, var5 * 0.5F), true);
   }

   private void m3139(com_sakura_ROOT.modules.C0502 var1) {
      byte var2 = 34;

      for(int var3 = 0; var3 < var2; ++var3) {
         C0241 var4 = new C0241();
         var4.f5660 = var3 % 4 == 0 ? C0760.c : C0760.l;
         var4.f2710 = var1.H5oyFWmCeRRQZY3TQaEFV;
         var4.f1535 = var1.ixTfbqiD4WyWdcfo;
         var4.f4039 = var1.dwNeQZy8oFdQmywN9oy4Gqb3;
         double var5 = (double)1.0F - (double)2.0F * ((double)var3 + (double)0.5F) / (double)var2;
         double var7 = Math.sqrt((double)1.0F - var5 * var5);
         double var9 = (double)var3 * 2.399963;
         double var11 = (double)5.0F + this.f4491.nextDouble() * (double)1.5F;
         var4.f5211 = Math.cos(var9) * var7 * var11;
         var4.f0528 = var5 * var11 + (double)1.0F;
         var4.f4740 = Math.sin(var9) * var7 * var11;
         var4.f3370 = 1.0F + this.f4491.nextFloat() * 0.6F;
         var4.f8113 = 0.2F + this.f4491.nextFloat() * 0.15F;
         var4.f0231 = (this.f4491.nextFloat() - 0.5F) * 8.0F;
         var4.f4949 = var1.ecWNvyNAYNKTZy + this.f4491.nextFloat() * 0.15F;
         this.f1824.add(var4);
      }

      while(this.f1824.size() > C0834.m2285()) {
         this.f1824.remove(0);
      }

   }

   private void m3031(com_sakura_ROOT.modules.C0149 var1, float var2) {
      for(int var3 = 0; var3 < 4; ++var3) {
         float var4 = Math.min(1.0F, Math.max(0.0F, var2 * 1.3F - (float)var3 * 0.12F));
         if (!(var4 <= 0.0F) && !(var4 >= 1.0F)) {
            float var5 = Math.min(1.0F, var4 / 0.12F) * (1.0F - var4);
            double var6 = var1.pufJynJpKfcYvQwZ + 0.05 + (double)C0138.m0862(var4) * ((double)var1.Xv6bzb9nKeiBCtCgGFC75 + 1.6);
            float var8 = 0.35F + var4 * 1.1F;
            int var9 = this.f5280.m2586((float)var3 * 0.25F);
            C0327.m0090(var1.C8ZuPyzyj8ZETCS, var6, var1.obcsSECi8bcMc, var8, 0.35F, C0067.m0399(var9, var5 * 0.6F), C0760.a, 0.0F);
            C0327.m0090(var1.C8ZuPyzyj8ZETCS, var6 + 0.001, var1.obcsSECi8bcMc, var8, 0.12F, C0067.m0399(C0067.m0957(var9, -1, 0.5F), var5), C0760.b, 0.0F);
         }
      }

   }

   private void m3086(com_sakura_ROOT.modules.C0149 var1, com_sakura_ROOT.modules.C0571 var2, float var3) {
      float var4 = Math.max(0.0F, (var3 * this.f5069.m2298() - var2.m0619()) / (this.f5069.m2298() * 0.9F));
      if (!(var4 <= 0.0F) && !(var4 >= 1.0F)) {
         float var5 = C0138.m0862(var4) * 3.2F;
         float var6 = Math.min(1.0F, var4 / 0.15F) * (1.0F - var4);
         double var7 = Math.sin((double)(var4 * 9.0F + var2.m0385())) * (double)0.25F;
         double var9 = var1.C8ZuPyzyj8ZETCS + var2.m2293() + var7;
         double var11 = var1.pufJynJpKfcYvQwZ + (double)var1.Xv6bzb9nKeiBCtCgGFC75 * 0.4 + (double)var5;
         double var13 = var1.obcsSECi8bcMc + var2.m2402();
         int var15 = C0067.m0957(this.f5280.m2586(var2.m0385()), -1, 0.5F);
         C0327.m1911(C0760.a, var9, var11, var13, 0.9F, 0.0F, C0067.m0399(this.f5280.m2586(var2.m0385()), var6 * 0.5F), true);
         C0327.m1911(C0760.k, var9, var11, var13, 0.55F, (float)var7 * 0.6F, C0067.m0399(var15, var6), true);
      }
   }

   static {
      f0393 = f7054[0];
      f4136 = f7054[1];
      f0933 = f7054[2];
      f5704 = f7054[3];
      f7576 = f7054[4];
      f4042 = f7054[5];
      f0483 = f7054[6];
      f0819 = f7054[7];
      f4615 = f7054[8];
      f6728 = f7054[9];
      f0318 = f7054[10];
      f7201 = f7054[11];
      f7298 = f7054[12];
      f1714 = f7054[13];
      f5363 = f7054[14];
      f3283 = f7054[15];
      f6727 = new String[]{f0393, f4136, f0933, f5704, f7576, f4042, f0483, f0819, f4615, f6728, f0318, f7201, f7298, f1714, f5363, f3283};
      f8486 = f6727[0];
      f0795 = f6727[1];
      f5398 = f6727[2];
      f0481 = f6727[3];
      f3549 = f6727[4];
      f5475 = f6727[5];
      f0494 = f6727[6];
      f7265 = f6727[7];
      f1890 = f6727[8];
      f2412 = f6727[9];
      f4928 = f6727[10];
      f1380 = f6727[11];
      f1221 = f6727[12];
      f4010 = f6727[13];
      f1636 = f6727[14];
      f7506 = f6727[15];
   }

   // $FF: synthetic method
   private static int m0111(int var0) {
      return var0 ^ 2123534294;
   }
}
