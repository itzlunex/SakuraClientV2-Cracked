package com.sakura.modules;

import com.sakura.worldutil.C0039;
import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.worldutil.C0819;
import com.sakura.internal.C0311;
import com.sakura.util.C0085;
import com.sakura.util.C0314;
import com.sakura.util.C0365;
import com.sakura.util.C0560;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.util.C1046;
import com.sakura.events.Events;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;

public class C0759 extends C0202 {
   private static final List f7379;
   private final C0314 f7783;
   private final C0560 f5801;
   private final C0085 f0008;
   private final C1046 f2652;
   private final C0918 f1042;
   private final C0365 f6431;
   private final C0918 f7485;
   private final C0918 f5127;
   private final C1046 f1382;
   private final C0314 f7602;
   private final C1004 f5120;
   private final C0702 LJNttDGNKYjvhngKf;
   private final C0702 f7718;
   private final C0918 f3450;
   private final C0918 f1405;
   private final C0918 f0167;
   private final C0918 f5403;
   private final C0365 f2433;
   private final C0365 f6789;
   private final C0365 f6520;
   private final C1046 f6924;
   private final C0365 f7278;
   private final C0918 f0372;
   private final List f3977;
   private final List f5122;
   private final List f0472;
   private final Random f0943;
   private double f7371;
   private int f1689;
   private boolean f6740;
   // $FF: synthetic field
   private static final String[] f5171;
   // $FF: synthetic field
   private static final String f5510;
   // $FF: synthetic field
   private static final String f1849;
   // $FF: synthetic field
   private static final String f2210;
   // $FF: synthetic field
   private static final String f3915;
   // $FF: synthetic field
   private static final String f3158;
   // $FF: synthetic field
   private static final String f3578;
   // $FF: synthetic field
   private static final String f2803;
   // $FF: synthetic field
   private static final String f2151;
   // $FF: synthetic field
   private static final String f6517;
   // $FF: synthetic field
   private static final String f7468;
   // $FF: synthetic field
   private static final String f1026;
   // $FF: synthetic field
   private static final String f5750;
   // $FF: synthetic field
   private static final String f1470;
   // $FF: synthetic field
   private static final String f2997;
   // $FF: synthetic field
   private static final String f2519;
   // $FF: synthetic field
   private static final String f6864;
   // $FF: synthetic field
   private static final String f5060;
   // $FF: synthetic field
   private static final String f2477;
   // $FF: synthetic field
   private static final String f0333;
   // $FF: synthetic field
   private static final String f6812;
   // $FF: synthetic field
   private static final String f3034;
   // $FF: synthetic field
   private static final String f1899;
   // $FF: synthetic field
   private static final String f6690;
   // $FF: synthetic field
   private static final String f4787;
   // $FF: synthetic field
   private static final String f5263;
   // $FF: synthetic field
   private static final String KCLEBCqrjjvkzAYYNydBF;
   // $FF: synthetic field
   private static final String f5151;
   // $FF: synthetic field
   private static final String f3042;
   // $FF: synthetic field
   private static final String f1199;
   // $FF: synthetic field
   private static final String f7528;
   // $FF: synthetic field
   private static final String f1578;
   // $FF: synthetic field
   private static final String f3044;
   // $FF: synthetic field
   private static final String gkxeZLMjhoyoQGTMjhP;
   // $FF: synthetic field
   private static final String f4066;
   // $FF: synthetic field
   private static final String f6404;
   // $FF: synthetic field
   private static final String f3754;
   // $FF: synthetic field
   private static final String f4925;
   // $FF: synthetic field
   private static final String f7381;
   // $FF: synthetic field
   private static final String f7079;
   // $FF: synthetic field
   private static final String f7124;
   // $FF: synthetic field
   private static final String f4006;
   // $FF: synthetic field
   private static final String f6481;
   // $FF: synthetic field
   private static final String f8472;
   // $FF: synthetic field
   private static final String f2509;
   // $FF: synthetic field
   private static final String f6055;
   // $FF: synthetic field
   private static final String UYFCbHNyayWDabk;
   // $FF: synthetic field
   private static final String f5450;
   // $FF: synthetic field
   private static final int f3364 = -1775655782;
   // $FF: synthetic field
   private static final int f4521 = 950547238;
   // $FF: synthetic field
   private static final int f7522 = 1118601921;
   // $FF: synthetic field
   private static final String[] f1604 = new String[]{"Fireworks", "Firework displays with nine patterns, night shows and event triggers", "Triggers", "Ambient", "Kill", "Level Up", "Join", "Key", "Launch Key", "Launch Show", "Ambient Show", "Per Minute", "Only At Night", "Distance", " b", "Burst Height", "Look", "Patterns", "Sphere", "Ring", "Heart", "Willow", "Palm", "Crossette", "Colors", "Random", "Theme", "Rainbow", "Gold", "Custom", "Color", "Second Color", "Size", "x", "Sparks", "Gravity", "Spark Life", "s", "Glitter", "Trails", "Sky Flash", "Sound", "Enabled", "Volume", "Star", "Double Ring", "Spiral"};
   // $FF: synthetic field
   private static final String f8327;
   // $FF: synthetic field
   private static final String f6774;
   // $FF: synthetic field
   private static final String f6808;
   // $FF: synthetic field
   private static final String f3118;
   // $FF: synthetic field
   private static final String f6251;
   // $FF: synthetic field
   private static final String f0082;
   // $FF: synthetic field
   private static final String f0181;
   // $FF: synthetic field
   private static final String f2891;
   // $FF: synthetic field
   private static final String f0031;
   // $FF: synthetic field
   private static final String f4254;
   // $FF: synthetic field
   private static final String f4305;
   // $FF: synthetic field
   private static final String f0676;
   // $FF: synthetic field
   private static final String f4630;
   // $FF: synthetic field
   private static final String f8317;
   // $FF: synthetic field
   private static final String f6597;
   // $FF: synthetic field
   private static final String f3632;
   // $FF: synthetic field
   private static final String f2529;
   // $FF: synthetic field
   private static final String f5124;
   // $FF: synthetic field
   private static final String f3767;
   // $FF: synthetic field
   private static final String f1218;
   // $FF: synthetic field
   private static final String f7040;
   // $FF: synthetic field
   private static final String f4968;
   // $FF: synthetic field
   private static final String f7279;
   // $FF: synthetic field
   private static final String f6640;
   // $FF: synthetic field
   private static final String f2840;
   // $FF: synthetic field
   private static final String f4081;
   // $FF: synthetic field
   private static final String f6262;
   // $FF: synthetic field
   private static final String f5377;
   // $FF: synthetic field
   private static final String f5736;
   // $FF: synthetic field
   private static final String f1972;
   // $FF: synthetic field
   private static final String f0784;
   // $FF: synthetic field
   private static final String f1288;
   // $FF: synthetic field
   private static final String f1681;
   // $FF: synthetic field
   private static final String nuJJTQXmgnmi;
   // $FF: synthetic field
   private static final String f2059;
   // $FF: synthetic field
   private static final String f3458;
   // $FF: synthetic field
   private static final String f4920;
   // $FF: synthetic field
   private static final String f4969;
   // $FF: synthetic field
   private static final String f2657;
   // $FF: synthetic field
   private static final String f3023;
   // $FF: synthetic field
   private static final String f3085;
   // $FF: synthetic field
   private static final String f6877;
   // $FF: synthetic field
   private static final String f6348;
   // $FF: synthetic field
   private static final String f2518;
   // $FF: synthetic field
   private static final String f3049;
   // $FF: synthetic field
   private static final String f8019;
   // $FF: synthetic field
   private static final String f7115;

   public C0759() {
      super(f5510, f1849, C0418.b, C0574.y);
      this.f7783 = (C0314)this.m1867(new C0314(f2210, List.of(f3915, f3158, f3578, f2803, f2151), new String[]{f3915, f3158}));
      this.f5801 = (C0560)this.m1867(new C0560(f6517));
      this.f0008 = (C0085)this.m1867(new C0085(f7468, () -> this.m1117(4)));
      this.f2652 = (C1046)this.m1867(new C1046(f1026));
      this.f1042 = (C0918)this.f2652.m1867(new C0918(f5750, (double)12.0F, (double)1.0F, (double)60.0F, (double)1.0F));
      this.f6431 = (C0365)this.f2652.m1867(new C0365(f1470, true));
      this.f7485 = (C0918)this.f2652.m1867(new C0918(f2997, (double)28.0F, (double)10.0F, (double)120.0F, (double)5.0F, f2519));
      this.f5127 = (C0918)this.f2652.m1867(new C0918(f6864, (double)24.0F, (double)10.0F, (double)80.0F, (double)2.0F, f2519));
      this.f1382 = (C1046)this.m1867(new C1046(f5060));
      this.f7602 = (C0314)this.f1382.m1867(new C0314(f2477, f7379, new String[]{f0333, f6812, f3034, f1899, f6690, f4787}));
      this.f5120 = (C1004)this.f1382.m1867(new C1004(f5263, KCLEBCqrjjvkzAYYNydBF, new String[]{KCLEBCqrjjvkzAYYNydBF, f5151, f3042, f1199, f7528}));
      this.LJNttDGNKYjvhngKf = (C0702)this.f1382.m1867(new C0702(f1578, -42358, false));
      this.f7718 = (C0702)this.f1382.m1867(new C0702(f3044, -9447681, false));
      this.f3450 = (C0918)this.f1382.m1867(new C0918(gkxeZLMjhoyoQGTMjhP, (double)1.0F, 0.3, (double)3.0F, 0.05, f4066));
      this.f1405 = (C0918)this.f1382.m1867(new C0918(f6404, (double)60.0F, (double)20.0F, (double)200.0F, (double)5.0F));
      this.f0167 = (C0918)this.f1382.m1867(new C0918(f3754, (double)1.0F, (double)0.0F, (double)3.0F, 0.05, f4066));
      this.f5403 = (C0918)this.f1382.m1867(new C0918(f4925, 1.6, (double)0.5F, (double)4.0F, 0.1, f7381));
      this.f2433 = (C0365)this.f1382.m1867(new C0365(f7079, true));
      this.f6789 = (C0365)this.f1382.m1867(new C0365(f7124, true));
      this.f6520 = (C0365)this.f1382.m1867(new C0365(f4006, true));
      this.f6924 = (C1046)this.m1867(new C1046(f6481));
      this.f7278 = (C0365)this.f6924.m1867(new C0365(f8472, true));
      this.f0372 = (C0918)this.f6924.m1867(new C0918(f2509, 0.6, 0.05, (double)1.0F, 0.05));
      this.f3977 = new ArrayList();
      this.f5122 = new ArrayList();
      this.f0472 = new ArrayList();
      this.f0943 = new Random();
      this.f1689 = -1;
      this.f5801.m1426(() -> this.f7783.m0707(f2151));
      this.LJNttDGNKYjvhngKf.m1426(() -> this.f5120.m0707(f7528));
      this.f7718.m1426(() -> this.f5120.m0707(f7528));
      C0918 var10000 = this.f0372;
      C0365 var10001 = this.f7278;
      Objects.requireNonNull(var10001);
      var10000.m1426(var10001::m0946);
      C0039.m3162((var1) -> {
         if (this.m1868() && this.f7783.m0707(f3158)) {
            this.m0653(var1.method_23317(), var1.method_23318() + (double)1.0F, var1.method_23321(), (float)(14 + this.f0943.nextInt(6)), (String)null);
         }

      });
   }

   protected void m2067() {
      this.f6740 = false;
   }

   protected void m0250() {
      this.f3977.clear();
      this.f5122.clear();
      this.f0472.clear();
      this.f1689 = -1;
   }

   public void m1381(int var1) {
      if (this.f7783.m0707(f2151) && this.f5801.m1791() >= 0 && var1 == this.f5801.m1791()) {
         this.m1117(3);
      }

   }

   private void m1117(int var1) {
      if (f2862.field_1724 != null) {
         for(int var2 = 0; var2 < var1; ++var2) {
            double var3 = this.f0943.nextDouble() * Math.PI * (double)2.0F;
            double var5 = (double)this.f7485.m2298() * (0.4 + this.f0943.nextDouble() * 0.6);
            this.m0653(f2862.field_1724.method_23317() + Math.cos(var3) * var5, f2862.field_1724.method_23318(), f2862.field_1724.method_23321() + Math.sin(var3) * var5, this.f5127.m2298() * (0.7F + this.f0943.nextFloat() * 0.5F), (String)null);
         }

      }
   }

   public void m1252() {
      if (f2862.field_1724 != null && f2862.field_1687 != null) {
         double var1 = C0705.m1166();
         if (this.f7783.m0707(f2803) && !this.f6740) {
            this.f6740 = true;
            this.m1117(5);
         }

         int var3 = f2862.field_1724.field_7520;
         if (this.f1689 >= 0 && var3 > this.f1689 && this.f7783.m0707(f3578)) {
            this.m0653(f2862.field_1724.method_23317(), f2862.field_1724.method_23318() + (double)1.0F, f2862.field_1724.method_23321(), 12.0F, f6055);
         }

         this.f1689 = var3;
         if (this.f7783.m0707(f3915)) {
            long var4 = Math.floorMod(f2862.field_1687.method_8532(), 24000L);
            boolean var6 = var4 > 12600L && var4 < 23400L;
            if ((!this.f6431.m0946() || var6) && var1 >= this.f7371) {
               this.f7371 = var1 + (double)60.0F / (double)this.f1042.m2298() * ((double)0.5F + this.f0943.nextDouble());
               this.m1117(1 + (this.f0943.nextFloat() < 0.25F ? 2 : 0));
            }
         }

      }
   }

   private int[] m3240() {
      if (C0819.m0946()) {
         float var4 = this.f0943.nextFloat();
         return new int[]{C0819.m0511(var4), C0819.m0511(var4 + 0.3F)};
      } else {
         String var1 = (String)this.f5120.m1445();
         byte var2 = -1;
         switch (var1.hashCode()) {
            case -1656737386:
               if (var1.equals(f3042)) {
                  var2 = 1;
               }
               break;
            case 2225280:
               if (var1.equals(f1199)) {
                  var2 = 2;
               }
               break;
            case 80774569:
               if (var1.equals(f5151)) {
                  var2 = 0;
               }
               break;
            case 2029746065:
               if (var1.equals(f7528)) {
                  var2 = 3;
               }
         }

         int[] var10000;
         switch (var2) {
            case 0:
               var10000 = new int[]{Events.m1148().m0222(), Events.m1148().m2937()};
               break;
            case 1:
               float var3 = this.f0943.nextFloat();
               var10000 = new int[]{C0067.m0449(var3, 0.75F, 1.0F, 255), C0067.m0449((var3 + 0.33F) % 1.0F, 0.75F, 1.0F, 255)};
               break;
            case 2:
               var10000 = new int[]{-11430, -3656};
               break;
            case 3:
               var10000 = new int[]{this.LJNttDGNKYjvhngKf.m2586(0.0F), this.f7718.m2586(0.5F)};
               break;
            default:
               float var5 = this.f0943.nextFloat();
               var10000 = new int[]{C0067.m0449(var5, 0.7F, 1.0F, 255), C0067.m0449((var5 + 0.08F + this.f0943.nextFloat() * 0.5F) % 1.0F, 0.65F, 1.0F, 255)};
         }

         return var10000;
      }
   }

   private void m0653(double var1, double var3, double var5, float var7, String var8) {
      List var9 = this.f7602.m1670();
      com_sakura_ROOT.modules.C0417 var10 = new com_sakura_ROOT.modules.C0417();
      var10.iWLpdo7jTYHtWN = var1;
      var10.hJeqeiE4gcqzJXkc7p7 = var3;
      var10.xmhNvKgaWemp = var5;
      var10.NvLjcVuqEy7KurmUjdiQG5fH = Math.sqrt((double)(18.0F * var7)) * 0.9;
      var10.EWpb2kHgTzM8K = (this.f0943.nextDouble() - (double)0.5F) * (double)1.5F;
      var10.xy7aqktGu4DrRvZXCdU = (this.f0943.nextDouble() - (double)0.5F) * (double)1.5F;
      var10.QtL86HWkjdNWdNeic = (float)(var10.NvLjcVuqEy7KurmUjdiQG5fH / (double)9.0F) * 0.95F;
      var10.VXbjsndFCN78eYtvkN = var8 != null ? var8 : (var9.isEmpty() ? f0333 : (String)var9.get(this.f0943.nextInt(var9.size())));
      int[] var11 = this.m3240();
      var10.wTiNRQR7ScZMwC = var11[0];
      var10.eiJyNyKGRaWGRnaAuhUtJ = var11[1];
      this.f3977.add(var10);
      this.m1056(class_3417.field_14702, var1, var3, var5, 1.0F);

      while(this.f3977.size() > 30) {
         this.f3977.remove(0);
      }

   }

   private void m1056(class_3414 var1, double var2, double var4, double var6, float var8) {
      if (this.f7278.m0946() && f2862.field_1687 != null) {
         f2862.field_1687.method_8486(var2, var4, var6, var1, class_3419.field_15256, this.f0372.m2298() * 2.5F, var8 * (0.9F + this.f0943.nextFloat() * 0.2F), false);
      }

   }

   private void m3316(com_sakura_ROOT.modules.C0417 var1) {
      int var2 = this.f1405.m1886();
      float var3 = this.f3450.m2298();
      double var4 = (double)(9.0F * var3);
      double var6 = var1.iWLpdo7jTYHtWN - f2862.field_1724.method_23317();
      double var8 = var1.xmhNvKgaWemp - f2862.field_1724.method_23321();
      double var10 = Math.max(1.0E-6, Math.hypot(var6, var8));
      double var12 = -var8 / var10;
      double var14 = var6 / var10;
      String var16 = var1.VXbjsndFCN78eYtvkN;
      byte var17 = -1;
      switch (var16.hashCode()) {
         case -1812072687:
            if (var16.equals(f5450)) {
               var17 = 7;
            }
            break;
         case -1703936678:
            if (var16.equals(f1899)) {
               var17 = 4;
            }
            break;
         case -893107328:
            if (var16.equals(f4787)) {
               var17 = 6;
            }
            break;
         case -9063137:
            if (var16.equals(UYFCbHNyayWDabk)) {
               var17 = 1;
            }
            break;
         case 2479954:
            if (var16.equals(f6690)) {
               var17 = 5;
            }
            break;
         case 2547280:
            if (var16.equals(f6812)) {
               var17 = 0;
            }
            break;
         case 2587250:
            if (var16.equals(f6055)) {
               var17 = 3;
            }
            break;
         case 69599270:
            if (var16.equals(f3034)) {
               var17 = 2;
            }
      }

      switch (var17) {
         case 0:
         case 1:
            int var42 = var1.VXbjsndFCN78eYtvkN.equals(UYFCbHNyayWDabk) ? 2 : 1;

            for(int var49 = 0; var49 < var42; ++var49) {
               double var55 = this.f0943.nextDouble() * Math.PI;
               double var60 = this.f0943.nextDouble() * Math.PI;

               for(int var63 = 0; var63 < var2; ++var63) {
                  double var65 = (double)var63 * Math.PI * (double)2.0F / (double)var2;
                  double var66 = Math.cos(var65);
                  double var67 = Math.sin(var65) * Math.cos(var55);
                  double var68 = Math.sin(var65) * Math.sin(var55);
                  double var33 = var66 * Math.cos(var60) - var68 * Math.sin(var60);
                  double var35 = var66 * Math.sin(var60) + var68 * Math.cos(var60);
                  this.m3034(var1, var33 * var4, var67 * var4, var35 * var4, var49 == 0 ? var1.wTiNRQR7ScZMwC : var1.eiJyNyKGRaWGRnaAuhUtJ, 1.0F, false);
               }
            }
            break;
         case 2:
            for(int var41 = 0; var41 < var2; ++var41) {
               double var48 = (double)var41 * Math.PI * (double)2.0F / (double)var2;
               double var57 = (double)16.0F * Math.pow(Math.sin(var48), (double)3.0F) / (double)16.0F;
               double var61 = ((double)13.0F * Math.cos(var48) - (double)5.0F * Math.cos((double)2.0F * var48) - (double)2.0F * Math.cos((double)3.0F * var48) - Math.cos((double)4.0F * var48)) / (double)16.0F;
               this.m3034(var1, var12 * var57 * var4, var61 * var4 + (double)1.0F, var14 * var57 * var4, var1.wTiNRQR7ScZMwC, 1.1F, false);
            }
            break;
         case 3:
            byte var40 = 5;

            for(int var47 = 0; var47 < var2; ++var47) {
               double var54 = (double)var47 / (double)var2 * (double)var40;
               int var59 = (int)var54;
               double var23 = var54 - (double)var59;
               double var64 = (double)var59 * Math.PI * (double)2.0F / (double)var40 * (double)2.0F + (Math.PI / 2D);
               double var27 = (double)(var59 + 1) * Math.PI * (double)2.0F / (double)var40 * (double)2.0F + (Math.PI / 2D);
               double var29 = Math.cos(var64) + (Math.cos(var27) - Math.cos(var64)) * var23;
               double var31 = Math.sin(var64) + (Math.sin(var27) - Math.sin(var64)) * var23;
               this.m3034(var1, var12 * var29 * var4, var31 * var4, var14 * var29 * var4, var47 % 2 == 0 ? var1.wTiNRQR7ScZMwC : var1.eiJyNyKGRaWGRnaAuhUtJ, 1.0F, false);
            }
            break;
         case 4:
            for(int var39 = 0; var39 < var2; ++var39) {
               double[] var46 = m2025(var39, var2);
               com_sakura_ROOT.modules.C0256 var53 = this.m3034(var1, var46[0] * var4 * 0.6, var46[1] * var4 * 0.6, var46[2] * var4 * 0.6, -11430, 2.2F, false);
               var53.S3oNn5JmRLLQ27aRdN68MYHF = 0.6F;
               var53.eST7YV62aPNdvJ = 1.8F;
            }
            break;
         case 5:
            byte var38 = 7;

            for(int var45 = 0; var45 < var38; ++var45) {
               double var52 = (double)var45 * Math.PI * (double)2.0F / (double)var38;
               double var58 = 0.35 + this.f0943.nextDouble() * 0.4;

               for(int var62 = 0; var62 < var2 / var38; ++var62) {
                  double var25 = var4 * (0.55 + (double)var62 / (double)(var2 / var38) * 0.6);
                  this.m3034(var1, Math.cos(var52) * Math.cos(var58) * var25, Math.sin(var58) * var25, Math.sin(var52) * Math.cos(var58) * var25, var62 % 3 == 0 ? var1.eiJyNyKGRaWGRnaAuhUtJ : var1.wTiNRQR7ScZMwC, 1.3F, false);
               }
            }
            break;
         case 6:
            int var37 = Math.max(8, var2 / 6);

            for(int var44 = 0; var44 < var37; ++var44) {
               double[] var51 = m2025(var44, var37);
               com_sakura_ROOT.modules.C0256 var21 = this.m3034(var1, var51[0] * var4 * 0.8, var51[1] * var4 * 0.8, var51[2] * var4 * 0.8, var1.wTiNRQR7ScZMwC, 0.45F, true);
               var21.tTSEn7v9GZ94Mpr49gJGs *= 1.4F;
            }
            break;
         case 7:
            byte var18 = 4;

            for(int var19 = 0; var19 < var2; ++var19) {
               double var20 = (double)var19 / (double)var2;
               double var22 = var20 * Math.PI * (double)2.0F * (double)2.0F + (double)(var19 % var18) * Math.PI * (double)2.0F / (double)var18;
               double var24 = var4 * (0.3 + var20 * 0.8);
               this.m3034(var1, Math.cos(var22) * var24, (var20 - (double)0.5F) * var4 * 0.6, Math.sin(var22) * var24, C0067.m0957(var1.wTiNRQR7ScZMwC, var1.eiJyNyKGRaWGRnaAuhUtJ, (float)var20), 1.0F, false);
            }
            break;
         default:
            for(int var43 = 0; var43 < var2; ++var43) {
               double[] var50 = m2025(var43, var2);
               double var56 = var4 * (0.9 + this.f0943.nextDouble() * 0.2);
               this.m3034(var1, var50[0] * var56, var50[1] * var56, var50[2] * var56, var43 % 3 == 0 ? var1.eiJyNyKGRaWGRnaAuhUtJ : var1.wTiNRQR7ScZMwC, 1.0F, false);
            }
      }

      if (this.f6520.m0946()) {
         this.f0472.add(new double[]{var1.iWLpdo7jTYHtWN, var1.hJeqeiE4gcqzJXkc7p7, var1.xmhNvKgaWemp, C0705.m1166(), (double)var1.wTiNRQR7ScZMwC});
      }

      this.m1056(!var1.VXbjsndFCN78eYtvkN.equals(f1899) && !var1.VXbjsndFCN78eYtvkN.equals(f6690) ? class_3417.field_14917 : class_3417.field_15188, var1.iWLpdo7jTYHtWN, var1.hJeqeiE4gcqzJXkc7p7, var1.xmhNvKgaWemp, 1.0F);
      if (this.f2433.m0946()) {
         this.m1056(class_3417.field_14800, var1.iWLpdo7jTYHtWN, var1.hJeqeiE4gcqzJXkc7p7, var1.xmhNvKgaWemp, 1.0F);
      }

      while(this.f5122.size() > Math.max(600, C0834.m2285() * 2)) {
         this.f5122.remove(0);
      }

   }

   private static double[] m2025(int var0, int var1) {
      double var2 = (double)1.0F - (double)2.0F * ((double)var0 + (double)0.5F) / (double)var1;
      double var4 = Math.sqrt((double)1.0F - var2 * var2);
      double var6 = (double)var0 * 2.399963;
      return new double[]{Math.cos(var6) * var4, var2, Math.sin(var6) * var4};
   }

   private com_sakura_ROOT.modules.C0256 m3034(com_sakura_ROOT.modules.C0417 var1, double var2, double var4, double var6, int var8, float var9, boolean var10) {
      com_sakura_ROOT.modules.C0256 var11 = new com_sakura_ROOT.modules.C0256();
      var11.vKKb2PhK6MMu = var11.FbDodHa3FsaUM = var1.iWLpdo7jTYHtWN;
      var11.GAySBZS7qPBVyMk = var11.i5h2oo3URYd8PJ6F8 = var1.hJeqeiE4gcqzJXkc7p7;
      var11.WW35g2TkqQTmbiaSFPn4Vjx8 = var11.hgfzcEpaBLbEvbtfgS = var1.xmhNvKgaWemp;
      var11.BpQUXdBzVPbe8tfucfJYzA8 = var2;
      var11.RtxEq3jyCRu7TLGyWJfh = var4;
      var11.nw6zLqfpH9hTQquMS = var6;
      var11.KFGMm5ZaNYbuyRrN = this.f5403.m2298() * var9 * (0.8F + this.f0943.nextFloat() * 0.4F);
      var11.tTSEn7v9GZ94Mpr49gJGs = 0.75F * this.f3450.m2298();
      var11.S3oNn5JmRLLQ27aRdN68MYHF = 1.4F;
      var11.eST7YV62aPNdvJ = 1.0F;
      var11.Jqg4JLwULPXABkaYjM3C = var8;
      var11.qrWkFw6uDVUaa = var10;
      var11.iKfR4vLBrzETREhddRUC = this.f2433.m0946() && this.f0943.nextFloat() < 0.5F;
      this.f5122.add(var11);
      return var11;
   }

   public void m0925(WorldRenderContext var1, float var2) {
      if (f2862.field_1724 != null) {
         float var3 = Math.min(0.05F, C0705.m0619());
         double var4 = C0705.m1166();
         Iterator var6 = this.f3977.iterator();

         while(var6.hasNext()) {
            com_sakura_ROOT.modules.C0417 var7 = (com_sakura_ROOT.modules.C0417)var6.next();
            var7.V9tFm9Pcq3DQoF += var3;
            var7.NvLjcVuqEy7KurmUjdiQG5fH -= (double)(9.0F * var3);
            var7.iWLpdo7jTYHtWN += var7.EWpb2kHgTzM8K * (double)var3;
            var7.hJeqeiE4gcqzJXkc7p7 += var7.NvLjcVuqEy7KurmUjdiQG5fH * (double)var3;
            var7.xmhNvKgaWemp += var7.xy7aqktGu4DrRvZXCdU * (double)var3;
            if (var7.V9tFm9Pcq3DQoF >= var7.QtL86HWkjdNWdNeic) {
               this.m3316(var7);
               var6.remove();
            } else {
               C0327.m1911(C0760.a, var7.iWLpdo7jTYHtWN, var7.hJeqeiE4gcqzJXkc7p7, var7.xmhNvKgaWemp, 1.4F * this.f3450.m2298(), 0.0F, C0067.m0399(-14224, 0.7F), true);
               C0327.m1911(C0760.b, var7.iWLpdo7jTYHtWN, var7.hJeqeiE4gcqzJXkc7p7, var7.xmhNvKgaWemp, 0.4F * this.f3450.m2298(), 0.0F, -1, true);
               if (this.f6789.m0946()) {
                  double[] var8 = new double[]{var7.iWLpdo7jTYHtWN - var7.EWpb2kHgTzM8K * 0.12, var7.iWLpdo7jTYHtWN};
                  double[] var9 = new double[]{var7.hJeqeiE4gcqzJXkc7p7 - var7.NvLjcVuqEy7KurmUjdiQG5fH * 0.12, var7.hJeqeiE4gcqzJXkc7p7};
                  double[] var10 = new double[]{var7.xmhNvKgaWemp - var7.xy7aqktGu4DrRvZXCdU * 0.12, var7.xmhNvKgaWemp};
                  C0327.m2274(var8, var9, var10, 2, new float[]{0.05F, 0.25F * this.f3450.m2298()}, new int[]{16762992, -1325414288}, C0760.a);
               }
            }
         }

         Iterator var22 = this.f0472.iterator();

         while(var22.hasNext()) {
            double[] var23 = (double[])var22.next();
            float var25 = (float)((var4 - var23[3]) / (double)0.5F);
            if (var25 >= 1.0F) {
               var22.remove();
            } else {
               C0327.m1911(C0760.a, var23[0], var23[1], var23[2], 30.0F * this.f3450.m2298(), 0.0F, C0067.m0399((int)var23[4], (1.0F - var25) * 0.5F), true);
            }
         }

         ArrayList var24 = new ArrayList();
         Iterator var26 = this.f5122.iterator();
         float var27 = 3.1499999F * this.f0167.m2298();

         while(var26.hasNext()) {
            com_sakura_ROOT.modules.C0256 var11 = (com_sakura_ROOT.modules.C0256)var26.next();
            var11.C7g6zxJD3w6hqoXgKEMwyV += var3;
            if (var11.C7g6zxJD3w6hqoXgKEMwyV >= var11.KFGMm5ZaNYbuyRrN) {
               if (var11.qrWkFw6uDVUaa) {
                  for(int var28 = 0; var28 < 4; ++var28) {
                     double var13 = (double)var28 * Math.PI / (double)2.0F + this.f0943.nextDouble() * 0.4;
                     com_sakura_ROOT.modules.C0256 var29 = new com_sakura_ROOT.modules.C0256();
                     var29.vKKb2PhK6MMu = var29.FbDodHa3FsaUM = var11.vKKb2PhK6MMu;
                     var29.GAySBZS7qPBVyMk = var29.i5h2oo3URYd8PJ6F8 = var11.GAySBZS7qPBVyMk;
                     var29.WW35g2TkqQTmbiaSFPn4Vjx8 = var29.hgfzcEpaBLbEvbtfgS = var11.WW35g2TkqQTmbiaSFPn4Vjx8;
                     var29.BpQUXdBzVPbe8tfucfJYzA8 = Math.cos(var13) * (double)4.0F * (double)this.f3450.m2298();
                     var29.RtxEq3jyCRu7TLGyWJfh = (this.f0943.nextDouble() - 0.3) * (double)3.0F;
                     var29.nw6zLqfpH9hTQquMS = Math.sin(var13) * (double)4.0F * (double)this.f3450.m2298();
                     var29.KFGMm5ZaNYbuyRrN = this.f5403.m2298() * 0.6F;
                     var29.tTSEn7v9GZ94Mpr49gJGs = var11.tTSEn7v9GZ94Mpr49gJGs * 0.8F;
                     var29.S3oNn5JmRLLQ27aRdN68MYHF = 1.4F;
                     var29.eST7YV62aPNdvJ = 1.0F;
                     var29.Jqg4JLwULPXABkaYjM3C = C0067.m0957(var11.Jqg4JLwULPXABkaYjM3C, -1, 0.3F);
                     var24.add(var29);
                  }
               }

               var26.remove();
            } else {
               var11.FbDodHa3FsaUM = var11.vKKb2PhK6MMu;
               var11.i5h2oo3URYd8PJ6F8 = var11.GAySBZS7qPBVyMk;
               var11.hgfzcEpaBLbEvbtfgS = var11.WW35g2TkqQTmbiaSFPn4Vjx8;
               double var12 = Math.exp((double)(-var11.S3oNn5JmRLLQ27aRdN68MYHF * var3));
               var11.BpQUXdBzVPbe8tfucfJYzA8 *= var12;
               var11.RtxEq3jyCRu7TLGyWJfh = var11.RtxEq3jyCRu7TLGyWJfh * var12 - (double)(var27 * var11.eST7YV62aPNdvJ * var3);
               var11.nw6zLqfpH9hTQquMS *= var12;
               var11.vKKb2PhK6MMu += var11.BpQUXdBzVPbe8tfucfJYzA8 * (double)var3;
               var11.GAySBZS7qPBVyMk += var11.RtxEq3jyCRu7TLGyWJfh * (double)var3;
               var11.WW35g2TkqQTmbiaSFPn4Vjx8 += var11.nw6zLqfpH9hTQquMS * (double)var3;
               float var14 = var11.C7g6zxJD3w6hqoXgKEMwyV / var11.KFGMm5ZaNYbuyRrN;
               float var15 = var14 < 0.7F ? 1.0F : 1.0F - (var14 - 0.7F) / 0.3F;
               if (var11.iKfR4vLBrzETREhddRUC && var14 > 0.5F && this.f0943.nextFloat() < 0.5F) {
                  var15 *= 0.15F;
               }

               int var16 = C0067.m0399(var11.Jqg4JLwULPXABkaYjM3C, var15);
               C0327.m1911(C0760.a, var11.vKKb2PhK6MMu, var11.GAySBZS7qPBVyMk, var11.WW35g2TkqQTmbiaSFPn4Vjx8, var11.tTSEn7v9GZ94Mpr49gJGs * 3.0F, 0.0F, C0067.m0399(var16, 0.55F), true);
               C0327.m1911(var11.iKfR4vLBrzETREhddRUC && var14 > 0.5F ? C0760.l : C0760.b, var11.vKKb2PhK6MMu, var11.GAySBZS7qPBVyMk, var11.WW35g2TkqQTmbiaSFPn4Vjx8, var11.tTSEn7v9GZ94Mpr49gJGs * 0.6F, var11.C7g6zxJD3w6hqoXgKEMwyV * 3.0F, C0067.m0399(C0067.m0957(var11.Jqg4JLwULPXABkaYjM3C, -1, 0.5F), var15), true);
               if (this.f6789.m0946()) {
                  double var17 = 0.07;
                  double[] var19 = new double[]{var11.vKKb2PhK6MMu - var11.BpQUXdBzVPbe8tfucfJYzA8 * var17, var11.vKKb2PhK6MMu};
                  double[] var20 = new double[]{var11.GAySBZS7qPBVyMk - var11.RtxEq3jyCRu7TLGyWJfh * var17, var11.GAySBZS7qPBVyMk};
                  double[] var21 = new double[]{var11.WW35g2TkqQTmbiaSFPn4Vjx8 - var11.nw6zLqfpH9hTQquMS * var17, var11.WW35g2TkqQTmbiaSFPn4Vjx8};
                  C0327.m2274(var19, var20, var21, 2, new float[]{var11.tTSEn7v9GZ94Mpr49gJGs * 0.1F, var11.tTSEn7v9GZ94Mpr49gJGs * 0.5F}, new int[]{C0067.m2644(var11.Jqg4JLwULPXABkaYjM3C, 0), C0067.m0399(var16, 0.7F)}, C0760.a);
               }
            }
         }

         this.f5122.addAll(var24);
      }
   }

   static {
      f8327 = f1604[0];
      f6774 = f1604[1];
      f6808 = f1604[2];
      f3118 = f1604[3];
      f6251 = f1604[4];
      f0082 = f1604[5];
      f0181 = f1604[6];
      f2891 = f1604[7];
      f0031 = f1604[8];
      f4254 = f1604[9];
      f4305 = f1604[10];
      f0676 = f1604[11];
      f4630 = f1604[12];
      f8317 = f1604[13];
      f6597 = f1604[14];
      f3632 = f1604[15];
      f2529 = f1604[16];
      f5124 = f1604[17];
      f3767 = f1604[18];
      f1218 = f1604[19];
      f7040 = f1604[20];
      f4968 = f1604[21];
      f7279 = f1604[22];
      f6640 = f1604[23];
      f2840 = f1604[24];
      f4081 = f1604[25];
      f6262 = f1604[26];
      f5377 = f1604[27];
      f5736 = f1604[28];
      f1972 = f1604[29];
      f0784 = f1604[30];
      f1288 = f1604[31];
      f1681 = f1604[32];
      nuJJTQXmgnmi = f1604[33];
      f2059 = f1604[34];
      f3458 = f1604[35];
      f4920 = f1604[36];
      f4969 = f1604[37];
      f2657 = f1604[38];
      f3023 = f1604[39];
      f3085 = f1604[40];
      f6877 = f1604[41];
      f6348 = f1604[42];
      f2518 = f1604[43];
      f3049 = f1604[44];
      f8019 = f1604[45];
      f7115 = f1604[46];
      f5171 = new String[]{f8327, f6774, f6808, f3118, f6251, f0082, f0181, f2891, f0031, f4254, f4305, f0676, f4630, f8317, f6597, f3632, f2529, f5124, f3767, f1218, f7040, f4968, f7279, f6640, f2840, f4081, f6262, f5377, f5736, f1972, f0784, f1288, f1681, nuJJTQXmgnmi, f2059, f3458, f4920, f4969, f2657, f3023, f3085, f6877, f6348, f2518, f3049, f8019, f7115};
      f5510 = f5171[0];
      f1849 = f5171[1];
      f2210 = f5171[2];
      f3915 = f5171[3];
      f3158 = f5171[4];
      f3578 = f5171[5];
      f2803 = f5171[6];
      f2151 = f5171[7];
      f6517 = f5171[8];
      f7468 = f5171[9];
      f1026 = f5171[10];
      f5750 = f5171[11];
      f1470 = f5171[12];
      f2997 = f5171[13];
      f2519 = f5171[14];
      f6864 = f5171[15];
      f5060 = f5171[16];
      f2477 = f5171[17];
      f0333 = f5171[18];
      f6812 = f5171[19];
      f3034 = f5171[20];
      f1899 = f5171[21];
      f6690 = f5171[22];
      f4787 = f5171[23];
      f5263 = f5171[24];
      KCLEBCqrjjvkzAYYNydBF = f5171[25];
      f5151 = f5171[26];
      f3042 = f5171[27];
      f1199 = f5171[28];
      f7528 = f5171[29];
      f1578 = f5171[30];
      f3044 = f5171[31];
      gkxeZLMjhoyoQGTMjhP = f5171[32];
      f4066 = f5171[33];
      f6404 = f5171[34];
      f3754 = f5171[35];
      f4925 = f5171[36];
      f7381 = f5171[37];
      f7079 = f5171[38];
      f7124 = f5171[39];
      f4006 = f5171[40];
      f6481 = f5171[41];
      f8472 = f5171[42];
      f2509 = f5171[43];
      f6055 = f5171[44];
      UYFCbHNyayWDabk = f5171[45];
      f5450 = f5171[46];
      f7379 = List.of(f0333, f6812, f3034, f6055, f1899, f6690, f4787, f5450, UYFCbHNyayWDabk);
   }

   // $FF: synthetic method
   private static int m3285(int var0) {
      return var0 ^ -1095249023;
   }

   // $FF: synthetic method
   private static int m0339(int var0) {
      return var0 ^ -222650577;
   }

   // $FF: synthetic method
   private static int m1719(int var0) {
      return var0 ^ 1537881466;
   }
}
