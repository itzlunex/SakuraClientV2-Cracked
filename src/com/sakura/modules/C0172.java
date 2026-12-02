package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.internal.C0688;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1657;
import net.minecraft.class_243;

public class C0172 extends C0018 {
   private final C1004 f1531;
   private final C0918 f2050;
   private final C0918 f7274;
   private final C0918 f2855;
   private final C0918 f2833;
   private final C0365 f7971;
   private final C0365 f8041;
   private final C0702 f7747;
   private final C1004 f4525;
   private final List f2118;
   private final Map f2580;
   // $FF: synthetic field
   private static final String[] f7153;
   // $FF: synthetic field
   private static final String f0321;
   // $FF: synthetic field
   private static final String f2834;
   // $FF: synthetic field
   private static final String f1677;
   // $FF: synthetic field
   private static final String f1669;
   // $FF: synthetic field
   private static final String f8131;
   // $FF: synthetic field
   private static final String f3589;
   // $FF: synthetic field
   private static final String f4211;
   // $FF: synthetic field
   private static final String f3168;
   // $FF: synthetic field
   private static final String f6685;
   // $FF: synthetic field
   private static final String f7060;
   // $FF: synthetic field
   private static final String f6239;
   // $FF: synthetic field
   private static final String f6907;
   // $FF: synthetic field
   private static final String f5364;
   // $FF: synthetic field
   private static final String f2341;
   // $FF: synthetic field
   private static final String f0675;
   // $FF: synthetic field
   private static final String f1639;
   // $FF: synthetic field
   private static final String f5792;
   // $FF: synthetic field
   private static final String f0848;
   // $FF: synthetic field
   private static final String f1447;
   // $FF: synthetic field
   private static final String f3155;
   // $FF: synthetic field
   private static final String f5934;
   // $FF: synthetic field
   private static final String f3106;
   // $FF: synthetic field
   private static final int f7738 = -605464600;
   // $FF: synthetic field
   private static final int f0799 = -147468442;
   // $FF: synthetic field
   private static final int f3050 = 1905666739;
   // $FF: synthetic field
   private static final String[] f4401 = C0688.m2741("YJg1eKvINJCb38viXUWqMqyjrf/3L8j7EhUkotsIaEREY7TXBdRPc+cB8x1bbHVtPYYl1TwH3doIW1LIGz+n7ECxP7fldWdVnyW4yRWRUASMJVuOqhS6pHvQluasj/TOlJBACVTVR4qdzGA7gb07nMyTWQfFpidb7Eo+2XRVDGrYLdNpDj72MBozRzEur8HPLCruX0Mvf6LB2Pwn1Rw1HEfUbFzr6oEXR4NwY0DR5FADr3GXqsGncqITJWvJqCH92z/GKiKvBxE07hsm059kBixv/V2iNkMZ/j7nswENNmLdtLS4KIUsdaN3/rVetlBjtiEcWZH0sgr0VUp2u6grNYx1e/rFussPJ9lBwCJF00ybOlorPxwYsmYMid3YTiuKyZ37eiFoRmeaqg1uIkk5UfJ3u5xF1iIovBoVqFEZgVNh7uymr4NUHL61jqWgFuX1c13ySCDPa4YkkXaabMO/JXHAHPuGDQrwR0NdUuDfKWvZsn0mlXIng7onEWWE6sXc5+iV6G436bRYqlOe7GjgemexeE7iIDwPzBJmukdptCkPaqlIXJ6iDnWNayNDHf9TO7Rz5B2178lPw9Eq/Zg0mNYzDYhJZABdzpBKItu6OJYXXQ==");
   // $FF: synthetic field
   private static final String f4537;
   // $FF: synthetic field
   private static final String f4260;
   // $FF: synthetic field
   private static final String f4511;
   // $FF: synthetic field
   private static final String f4599;
   // $FF: synthetic field
   private static final String f5304;
   // $FF: synthetic field
   private static final String f4682;
   // $FF: synthetic field
   private static final String f3506;
   // $FF: synthetic field
   private static final String f4362;
   // $FF: synthetic field
   private static final String f8316;
   // $FF: synthetic field
   private static final String f7455;
   // $FF: synthetic field
   private static final String f4863;
   // $FF: synthetic field
   private static final String f6696;
   // $FF: synthetic field
   private static final String f3694;
   // $FF: synthetic field
   private static final String f2132;
   // $FF: synthetic field
   private static final String f2742;
   // $FF: synthetic field
   private static final String f7420;
   // $FF: synthetic field
   private static final String f1933;
   // $FF: synthetic field
   private static final String f8525;
   // $FF: synthetic field
   private static final String f3615;
   // $FF: synthetic field
   private static final String f0995;
   // $FF: synthetic field
   private static final String f6518;
   // $FF: synthetic field
   private static final String f0836;

   public C0172() {
      super(f0321, f2834, C0418.a, C0574.z);
      this.f1531 = (C1004)this.m1867(new C1004(f1677, f1669, new String[]{f1669, f8131, f3589, f4211, f3168}));
      this.f2050 = (C0918)this.m1867(new C0918(f6685, 0.8, 0.2, (double)4.0F, 0.1, f7060));
      this.f7274 = (C0918)this.m1867(new C0918(f6239, 0.45, 0.1, (double)1.5F, 0.05));
      this.f2855 = (C0918)this.m1867(new C0918(f6907, (double)0.25F, (double)0.0F, (double)2.0F, 0.05));
      this.f2833 = (C0918)this.m1867(new C0918(f5364, 0.9, 0.1, (double)1.0F, 0.05));
      this.f7971 = (C0365)this.m1867(new C0365(f2341, false));
      this.f8041 = (C0365)this.m1867(new C0365(f0675, false));
      this.f7747 = (C0702)this.m1867(new C0702(f1639, -4608513, true));
      this.f4525 = (C1004)this.m1867(new C1004(f5792, f0848, new String[]{f0848, f1447, f3155, f5934, f3106}));
      this.f2118 = new ArrayList();
      this.f2580 = new HashMap();
   }

   public String m1624() {
      return (String)this.f1531.m1445();
   }

   protected void m0250() {
      this.f2580.clear();
   }

   public void m0925(WorldRenderContext var1, float var2) {
      if (f2862.field_1687 != null) {
         double var3 = C0705.m1166();
         double var5 = (Double)this.f2050.m1445();

         for(class_1657 var8 : f2862.field_1687.method_18456()) {
            boolean var9 = var8 == f2862.field_1724;
            if (var9 || this.f7971.m0946() && !var8.method_5767() && !(var8.method_5858(f2862.field_1724) > (double)9216.0F)) {
               ArrayDeque var10 = (ArrayDeque)this.f2580.computeIfAbsent(var8.method_5667(), (var0) -> new ArrayDeque());
               class_243 var11 = var8.method_30950(var2);
               com_sakura_ROOT.modules.C0747 var12 = (com_sakura_ROOT.modules.C0747)var10.peekLast();
               if (var12 != null && !(m0772(var12, var11) > 4.0E-4)) {
                  if (var3 - var12.m1166() > 0.03) {
                     var10.addLast(new com_sakura_ROOT.modules.C0747(var11.field_1352, var11.field_1351, var11.field_1350, var3));
                  }
               } else {
                  var10.addLast(new com_sakura_ROOT.modules.C0747(var11.field_1352, var11.field_1351, var11.field_1350, var3));
               }

               while(!var10.isEmpty() && var3 - ((com_sakura_ROOT.modules.C0747)var10.peekFirst()).m1166() > var5) {
                  var10.removeFirst();
               }

               while(var10.size() > 300) {
                  var10.removeFirst();
               }

               if (!var9 || !f2862.field_1690.method_31044().method_31034() || this.f8041.m0946()) {
                  String var13 = (String)this.f1531.m1445();
                  byte var14 = -1;
                  switch (var13.hashCode()) {
                     case -1847389962:
                        if (var13.equals(f8131)) {
                           var14 = 0;
                        }
                        break;
                     case -347056906:
                        if (var13.equals(f4211)) {
                           var14 = 2;
                        }
                        break;
                     case 2141340:
                        if (var13.equals(f3168)) {
                           var14 = 3;
                        }
                        break;
                     case 2368532:
                        if (var13.equals(f3589)) {
                           var14 = 1;
                        }
                  }

                  switch (var14) {
                     case 0:
                        this.m0830(var10, var3, var5, var8.method_17682());
                        break;
                     case 1:
                        this.m0039(var10, var3, var5, var8.method_17682());
                        break;
                     case 2:
                        this.m2786(var10, var11, var3, var5);
                        break;
                     case 3:
                        this.m2837(var10, var11, var3, var5);
                        this.m1615(var10, var11, var3, var5);
                        break;
                     default:
                        this.m2837(var10, var11, var3, var5);
                  }
               }
            }
         }

         this.f2580.entrySet().removeIf((var0) -> ((ArrayDeque)var0.getValue()).isEmpty());
         this.m0099();
      }
   }

   private void m2786(ArrayDeque var1, class_243 var2, double var3, double var5) {
      com_sakura_ROOT.modules.C0747 var7 = (com_sakura_ROOT.modules.C0747)var1.peekLast();
      double var8 = var7 == null ? (double)1.0F : Math.hypot(var2.field_1352 - var7.m2293(), var2.field_1350 - var7.m3112());
      if (!(var8 < 0.02)) {
         String var11 = (String)this.f4525.m1445();
         byte var12 = -1;
         switch (var11.hashCode()) {
            case -2137389811:
               if (var11.equals(f3155)) {
                  var12 = 1;
               }
               break;
            case -1907807159:
               if (var11.equals(f5934)) {
                  var12 = 2;
               }
               break;
            case 75456161:
               if (var11.equals(f3106)) {
                  var12 = 3;
               }
               break;
            case 80204865:
               if (var11.equals(f1447)) {
                  var12 = 0;
               }
         }

         C0760 var10000;
         switch (var12) {
            case 0 -> var10000 = C0760.c;
            case 1 -> var10000 = C0760.d;
            case 2 -> var10000 = C0760.h;
            case 3 -> var10000 = C0760.e;
            default -> var10000 = C0760.l;
         }

         C0760 var10 = var10000;
         C0241 var13 = new C0241();
         var13.f5660 = var10;
         var13.f2710 = var2.field_1352 + (Math.random() - (double)0.5F) * 0.2;
         var13.f1535 = var2.field_1351 + (Double)this.f2855.m1445() + (Math.random() - (double)0.5F) * 0.2;
         var13.f4039 = var2.field_1350 + (Math.random() - (double)0.5F) * 0.2;
         var13.f0528 = 0.3 + Math.random() * 0.4;
         var13.f5211 = (Math.random() - (double)0.5F) * 0.3;
         var13.f4740 = (Math.random() - (double)0.5F) * 0.3;
         var13.f3370 = (float)Math.min((double)2.0F, var5);
         var13.f8113 = this.f7274.m2298() * (0.3F + (float)Math.random() * 0.3F);
         var13.f0231 = (float)(Math.random() - (double)0.5F) * 6.0F;
         var13.f4949 = (float)Math.random();
         this.f2118.add(var13);

         while(this.f2118.size() > 400) {
            this.f2118.remove(0);
         }

      }
   }

   private void m0099() {
      float var1 = C0705.m0619();
      Iterator var2 = this.f2118.iterator();

      while(var2.hasNext()) {
         C0241 var3 = (C0241)var2.next();
         if (!var3.m0657(var1, -0.4F, false)) {
            var2.remove();
         } else {
            int var4 = C0067.m0399(C0067.m0957(this.f7747.m2586(var3.f4949), -1, 0.35F), var3.m2568() * this.f2833.m2298());
            C0327.m1911(var3.f5660, var3.f2710, var3.f1535, var3.f4039, var3.f8113, var3.f6615, var4, true);
         }
      }

   }

   private static double m0772(com_sakura_ROOT.modules.C0747 var0, class_243 var1) {
      double var2 = var0.m2293() - var1.field_1352;
      double var4 = var0.m2402() - var1.field_1351;
      double var6 = var0.m3112() - var1.field_1350;
      return var2 * var2 + var4 * var4 + var6 * var6;
   }

   private void m1615(ArrayDeque var1, class_243 var2, double var3, double var5) {
      int var7 = var1.size() + 1;
      if (var7 >= 3) {
         double[] var8 = new double[var7];
         double[] var9 = new double[var7];
         double[] var10 = new double[var7];
         float[] var11 = new float[var7];
         int[] var12 = new int[var7];
         int var13 = 0;
         float var14 = this.f7274.m2298() * 0.4F;
         double var15 = (Double)this.f2855.m1445() + 0.35;

         for(com_sakura_ROOT.modules.C0747 var18 : var1) {
            float var19 = Math.max(0.0F, 1.0F - (float)((var3 - var18.m1166()) / var5));
            var8[var13] = var18.m2293();
            var9[var13] = var18.m2402() + var15;
            var10[var13] = var18.m3112();
            var11[var13] = var14 * (0.2F + 0.8F * var19);
            var12[var13] = C0067.m0399(this.f7747.m2586(0.5F + (1.0F - var19) * 0.3F), this.f2833.m2298() * var19);
            ++var13;
         }

         var8[var13] = var2.field_1352;
         var9[var13] = var2.field_1351 + var15;
         var10[var13] = var2.field_1350;
         var11[var13] = var14;
         var12[var13] = C0067.m0399(this.f7747.m2586(0.5F), this.f2833.m2298());
         C0327.m2274(var8, var9, var10, var7, var11, var12, C0760.b);
      }
   }

   private void m2837(ArrayDeque var1, class_243 var2, double var3, double var5) {
      int var7 = var1.size() + 1;
      if (var7 >= 3) {
         double[] var8 = new double[var7];
         double[] var9 = new double[var7];
         double[] var10 = new double[var7];
         float[] var11 = new float[var7];
         float[] var12 = new float[var7];
         int[] var13 = new int[var7];
         int[] var14 = new int[var7];
         int var15 = 0;
         float var16 = this.f7274.m2298();
         float var17 = this.f2833.m2298();
         double var18 = (Double)this.f2855.m1445();

         for(com_sakura_ROOT.modules.C0747 var21 : var1) {
            float var22 = Math.max(0.0F, 1.0F - (float)((var3 - var21.m1166()) / var5));
            this.m0863(var15, var21.m2293(), var21.m2402() + var18, var21.m3112(), var22, var16, var17, var8, var9, var10, var11, var12, var13, var14);
            ++var15;
         }

         this.m0863(var15, var2.field_1352, var2.field_1351 + var18, var2.field_1350, 1.0F, var16, var17, var8, var9, var10, var11, var12, var13, var14);
         C0327.m2274(var8, var9, var10, var7, var11, var13, C0760.a);
         C0327.m2274(var8, var9, var10, var7, var12, var14, C0760.b);
         C0327.m1911(C0760.a, var2.field_1352, var2.field_1351 + var18, var2.field_1350, var16 * 2.4F, 0.0F, C0067.m0399(this.f7747.m2586(0.0F), 0.55F * var17), true);
      }
   }

   private void m0863(int var1, double var2, double var4, double var6, float var8, float var9, float var10, double[] var11, double[] var12, double[] var13, float[] var14, float[] var15, int[] var16, int[] var17) {
      var11[var1] = var2;
      var12[var1] = var4;
      var13[var1] = var6;
      float var18 = (float)Math.pow((double)var8, 0.7);
      int var19 = this.f7747.m2586((1.0F - var8) * 0.5F);
      var14[var1] = var9 * 2.2F * (0.25F + 0.75F * var18);
      var15[var1] = var9 * (0.2F + 0.8F * var18);
      var16[var1] = C0067.m0399(var19, var10 * 0.75F * var8);
      var17[var1] = C0067.m0399(C0067.m0957(var19, -1, 0.55F), var10 * var8);
   }

   private void m0830(ArrayDeque var1, double var2, double var4, float var6) {
      if (var1.size() >= 2) {
         float var7 = this.f2833.m2298() * 0.6F;
         double var8 = Math.min(Math.max(0.3, (Double)this.f2855.m1445() * (double)4.0F), (double)var6);
         Iterator var10 = var1.iterator();

         com_sakura_ROOT.modules.C0747 var12;
         for(com_sakura_ROOT.modules.C0747 var11 = (com_sakura_ROOT.modules.C0747)var10.next(); var10.hasNext(); var11 = var12) {
            var12 = (com_sakura_ROOT.modules.C0747)var10.next();
            float var13 = Math.max(0.0F, 1.0F - (float)((var2 - var11.m1166()) / var4));
            float var14 = Math.max(0.0F, 1.0F - (float)((var2 - var12.m1166()) / var4));
            int var15 = this.f7747.m2586(var13 * 0.6F);
            int var16 = this.f7747.m2586(var14 * 0.6F);
            C0327.m0029(var11.m2293(), var11.m2402() + 0.02, var11.m3112(), C0067.m0399(var15, var13 * var7), var12.m2293(), var12.m2402() + 0.02, var12.m3112(), C0067.m0399(var16, var14 * var7), var12.m2293(), var12.m2402() + var8, var12.m3112(), C0067.m0399(var16, var14 * var7 * 0.1F), var11.m2293(), var11.m2402() + var8, var11.m3112(), C0067.m0399(var15, var13 * var7 * 0.1F), true);
         }

      }
   }

   private void m0039(ArrayDeque var1, double var2, double var4, float var6) {
      int var7 = var1.size();
      if (var7 >= 2) {
         double[] var8 = new double[var7];
         double[] var9 = new double[var7];
         double[] var10 = new double[var7];
         float[] var11 = new float[var7];
         int[] var12 = new int[var7];
         int var13 = 0;

         for(com_sakura_ROOT.modules.C0747 var15 : var1) {
            float var16 = Math.max(0.0F, 1.0F - (float)((var2 - var15.m1166()) / var4));
            var8[var13] = var15.m2293();
            var9[var13] = var15.m2402() + (double)var6 * (double)0.5F;
            var10[var13] = var15.m3112();
            var11[var13] = this.f7274.m2298() * 0.35F;
            var12[var13] = C0067.m0399(this.f7747.m2586(var16 * 0.5F), var16 * this.f2833.m2298());
            ++var13;
         }

         C0327.m2274(var8, var9, var10, var7, var11, var12, C0760.b);
      }
   }

   static {
      f4537 = f4401[0];
      f4260 = f4401[1];
      f4511 = f4401[2];
      f4599 = f4401[3];
      f5304 = f4401[4];
      f4682 = f4401[5];
      f3506 = f4401[6];
      f4362 = f4401[7];
      f8316 = f4401[8];
      f7455 = f4401[9];
      f4863 = f4401[10];
      f6696 = f4401[11];
      f3694 = f4401[12];
      f2132 = f4401[13];
      f2742 = f4401[14];
      f7420 = f4401[15];
      f1933 = f4401[16];
      f8525 = f4401[17];
      f3615 = f4401[18];
      f0995 = f4401[19];
      f6518 = f4401[20];
      f0836 = f4401[21];
      f7153 = new String[]{f4537, f4260, f4511, f4599, f5304, f4682, f3506, f4362, f8316, f7455, f4863, f6696, f3694, f2132, f2742, f7420, f1933, f8525, f3615, f0995, f6518, f0836};
      f0321 = f7153[0];
      f2834 = f7153[1];
      f1677 = f7153[2];
      f1669 = f7153[3];
      f8131 = f7153[4];
      f3589 = f7153[5];
      f4211 = f7153[6];
      f3168 = f7153[7];
      f6685 = f7153[8];
      f7060 = f7153[9];
      f6239 = f7153[10];
      f6907 = f7153[11];
      f5364 = f7153[12];
      f2341 = f7153[13];
      f0675 = f7153[14];
      f1639 = f7153[15];
      f5792 = f7153[16];
      f0848 = f7153[17];
      f1447 = f7153[18];
      f3155 = f7153[19];
      f5934 = f7153[20];
      f3106 = f7153[21];
   }

   // $FF: synthetic method
   private static int m1226(int var0) {
      return var0 ^ 926966282;
   }

   // $FF: synthetic method
   private static int m1442(int var0) {
      return var0 ^ -1332279172;
   }

   // $FF: synthetic method
   private static int m0063(int var0) {
      return var0 ^ -1678298384;
   }
}
