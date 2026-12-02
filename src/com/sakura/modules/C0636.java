package com.sakura.modules;

import com.sakura.worldutil.C0039;
import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0138;
import com.sakura.worldutil.C0705;
import com.sakura.internal.C0615;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.events.Events;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import com.sakura.shaders.C1039;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Locale;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_332;
import net.minecraft.class_742;

public class C0636 extends C0581 {
   public static C0636 f2656;
   private static final DateTimeFormatter f2172;
   private final C0365 f1446;
   private final C0365 f2820;
   private final C0365 f4918;
   private final C0365 f0395;
   private final C0365 f4706;
   private final C0918 f7322;
   private static final Deque f3770;
   private com_sakura_ROOT.modules.C0883 f3284;
   private double f4366;
   private final C0138 f1944;
   private final C0138 f1422;
   private final C0138 f7879;
   private class_1309 f6638;
   // $FF: synthetic field
   private static final String[] f3019;
   // $FF: synthetic field
   private static final String f7400;
   // $FF: synthetic field
   private static final String f3531;
   // $FF: synthetic field
   private static final String f7904;
   // $FF: synthetic field
   private static final String f0787;
   // $FF: synthetic field
   private static final String f6558;
   // $FF: synthetic field
   private static final String f4930;
   // $FF: synthetic field
   private static final String f2023;
   // $FF: synthetic field
   private static final String f7146;
   // $FF: synthetic field
   private static final String f2080;
   // $FF: synthetic field
   private static final String f4913;
   // $FF: synthetic field
   private static final String f5907;
   // $FF: synthetic field
   private static final String f7537;
   // $FF: synthetic field
   private static final String f5568;
   // $FF: synthetic field
   private static final String f4193;
   // $FF: synthetic field
   private static final String f2335;
   // $FF: synthetic field
   private static final String f7334;
   // $FF: synthetic field
   private static final String f2137;
   // $FF: synthetic field
   private static final int f3377 = -2002251375;
   // $FF: synthetic field
   private static final int f2827 = -2036889878;
   // $FF: synthetic field
   private static final String[] f7221 = C0615.m1896("5hjL90Vx+TXSQOcdZoB7lBNEqNIHfjoXEj6IGIIe0Ktek60UQw/c9iRnX4e5i2BdJD6q9rPPPq2wIh0D+IvHM6D5mSiR1Nhe/X5+dDuT2XtyBlM6h6NkS/NEmeFIpYzXHdQeqnDLjzNrHFjIAWMiQQ0O+yW1Kh0LG+ldnfw6TK60OBR+3HD/YqPnyJdrwV7jiQCSN6KtkuDJPo4YjycWrl5wQusubQRPN2AuBMc6fzrBcRnGv2oVdAsUDAlaoCnKq2GCdPCxnJGHGQGlzWRRs0TP5ppFa5N7DrDx8X2+GZ8w2CHVLVpgAz33rYwCtNb6gSV4dzBWt6Hc8/CP/kckPqTIrrvl/n4eyEQmf91YqGDmlVEiv/oqp+q/pLZm79kaJn+/RU91gaNbzvUxuRWGu78mvQ/B+DK45h1Xb49D0zW9abDx39czYBKH2GlL3pBFKvFne3CVrMcEqIWNnp8KyaHjLnsjA0RMrkjXN2DO+5hkWjSS9KDTilyIzfAiXs/cYS73KFOCT2MgnxThoJ0AoKDrJfK4BgrndD/C9Mt1ZUwh+vLm3N8MuHNCQKjm6BSgRVEeCEhx/ajuMvK/HyHewFwvRXFPMZY5J97pULnq2SwqnXOZAomCh8FDHws6hr1kgNknKRxD");
   // $FF: synthetic field
   private static final String f5816;
   // $FF: synthetic field
   private static final String f5846;
   // $FF: synthetic field
   private static final String f7015;
   // $FF: synthetic field
   private static final String f2698;
   // $FF: synthetic field
   private static final String f3271;
   // $FF: synthetic field
   private static final String f8127;
   // $FF: synthetic field
   private static final String f0801;
   // $FF: synthetic field
   private static final String f7458;
   // $FF: synthetic field
   private static final String f7055;
   // $FF: synthetic field
   private static final String f4999;
   // $FF: synthetic field
   private static final String f6133;
   // $FF: synthetic field
   private static final String f6945;
   // $FF: synthetic field
   private static final String f6775;
   // $FF: synthetic field
   private static final String f5323;
   // $FF: synthetic field
   private static final String f2507;
   // $FF: synthetic field
   private static final String f2324;
   // $FF: synthetic field
   private static final String f5397;

   public C0636() {
      super(f7400, f3531, C0574.e, 0.5F, 0.14F);
      this.f1446 = (C0365)this.m1867(new C0365(f7904, true));
      this.f2820 = (C0365)this.m1867(new C0365(f0787, true));
      this.f4918 = (C0365)this.m1867(new C0365(f6558, true));
      this.f0395 = (C0365)this.m1867(new C0365(f4930, true));
      this.f4706 = (C0365)this.m1867(new C0365(f2023, true));
      this.f7322 = (C0918)this.m1867(new C0918(f7146, (double)2.5F, (double)1.0F, (double)6.0F, (double)0.5F, f2080));
      this.f1944 = new C0138(80.0F, 13.0F);
      this.f1422 = new C0138(18.0F, 13.0F);
      this.f7879 = new C0138(1.0F, 10.0F);
      f2656 = this;
      C0039.m3162((var1) -> {
         if (this.f4706.m0946()) {
            String var10000;
            if (var1 instanceof class_1657) {
               class_1657 var3 = (class_1657)var1;
               var10000 = C0435.m0461(var3.method_5477().getString());
            } else {
               var10000 = var1.method_5477().getString();
            }

            String var2 = var10000;
            m1564(C0574.t, f7334, var2);
         }

      });
   }

   public static void m1564(C0574 var0, String var1, String var2) {
      if (f2656 != null && f2656.m1868()) {
         f3770.addLast(new com_sakura_ROOT.modules.C0883(var0, var1, var2));

         while(f3770.size() > 5) {
            f3770.pollFirst();
         }

      }
   }

   public static void m1543(C0985 var0) {
      if (f2656 != null && f2656.m1868() && f2656.f0395.m0946() && var0 != f2656) {
         m1564(var0.m0260(), var0.m2433(), var0.m1868() ? f4913 : f5907);
      }

   }

   protected void m0250() {
      f3770.clear();
      this.f3284 = null;
   }

   protected void m1208(class_332 var1, float var2, boolean var3) {
      double var4 = C0705.m1166();
      if (this.f3284 != null && var4 - this.f4366 > (double)this.f7322.m2298()) {
         this.f3284 = null;
      }

      if (this.f3284 == null && !f3770.isEmpty()) {
         this.f3284 = (com_sakura_ROOT.modules.C0883)f3770.pollFirst();
         this.f4366 = var4;
      }

      class_1309 var6 = this.f4918.m0946() && !var3 ? C0039.m2908(false, 3000L, false) : null;
      if (var6 != this.f6638 && var6 != null) {
         this.f7879.m1337(var6.method_6032() / Math.max(1.0F, var6.method_6063()));
      }

      this.f6638 = var6;
      String var9 = this.m3008();
      float var7;
      float var8;
      if (this.f3284 != null) {
         float var10 = Math.max(C1039.m2190(this.f3284.m1155(), 7.2F, true), C1039.m2190(this.f3284.m0637(), 6.0F, false));
         var7 = Math.max(120.0F, 40.0F + var10 + 14.0F);
         var8 = 30.0F;
      } else if (var6 != null) {
         var7 = Math.max(136.0F, 40.0F + C1039.m2190(var6.method_5477().getString(), 7.2F, true) + 40.0F);
         var8 = 30.0F;
      } else {
         var7 = C1039.m2190(var9, 6.6F, true) + 28.0F;
         var8 = 18.0F;
      }

      float var23 = this.f1944.m0264(var7);
      float var11 = this.f1422.m0264(var8);
      this.f4265 = Math.max(var7, var23);
      this.f2740 = Math.max(var8, var11);
      float var12 = (this.f4265 - var23) / 2.0F;
      float var13 = 0.0F;
      int var14 = Events.m1148().m0222();
      C1039.m0323(var1, var12, var13 + 2.0F, var23, var11, var11 / 2.0F, 10.0F, 1879048192);
      C1039.m2876(var1, var12, var13, var23, var11, var11 / 2.0F, -200997625);
      C1039.m3055(var1, var12, var13, var23, var11, var11 / 2.0F, 0.8F, C0067.m2644(var14, 56));
      float var15 = C0138.m3138(1.0F - (Math.abs(var23 - var7) + Math.abs(var11 - var8)) / 18.0F);
      if (!(var15 < 0.05F)) {
         C1039.m2397(var15);
         if (this.f3284 != null) {
            float var16 = var12 + 6.0F;
            float var17 = var13 + var11 / 2.0F;
            float var18 = (float)Math.min((double)1.0F, (var4 - this.f4366) / (double)0.25F);
            C1039.m1718(var1, C0760.a, var16 - 4.0F, var17 - 13.0F, 26.0F, C0067.m2644(var14, Math.round(110.0F * var18)), true);
            C1039.m1461(var1, var16 + 9.0F, var17, 9.0F, C0067.m2644(var14, 64));
            C1039.m3243(var1, this.f3284.m0074(), var16 + 4.5F, var17 - 4.5F, 9.0F, var14);
            C1039.m3188(var1, C1039.m2984(this.f3284.m1155(), var23 - 44.0F, 7.2F, true), var16 + 24.0F, var17 - 9.0F, 7.2F, -1, true);
            C1039.m3188(var1, C1039.m2984(this.f3284.m0637(), var23 - 44.0F, 6.0F, false), var16 + 24.0F, var17 + 1.5F, 6.0F, -5855570, false);
            float var19 = 1.0F - (float)((var4 - this.f4366) / (double)this.f7322.m2298());
            C1039.m2876(var1, var12 + var11 / 2.0F, var13 + var11 - 2.2F, (var23 - var11) * Math.max(0.0F, var19), 1.2F, 0.6F, C0067.m2644(var14, 144));
         } else if (var6 != null) {
            float var24 = var13 + var11 / 2.0F;
            if (var6 instanceof class_742) {
               class_742 var26 = (class_742)var6;
               C1039.m0271(var1, var26.method_52814(), var12 + 6.0F, var24 - 9.0F, 18.0F);
            } else {
               C1039.m1461(var1, var12 + 15.0F, var24, 9.0F, -14540249);
               C1039.m3243(var1, C0574.t, var12 + 10.5F, var24 - 4.5F, 9.0F, -5855570);
            }

            String var10000;
            if (var6 instanceof class_1657) {
               class_1657 var29 = (class_1657)var6;
               var10000 = C0435.m0461(var29.method_5477().getString());
            } else {
               var10000 = var6.method_5477().getString();
            }

            String var27 = var10000;
            float var30 = Math.max(0.0F, Math.min(1.0F, var6.method_6032() / Math.max(1.0F, var6.method_6063())));
            float var31 = this.f7879.m0264(var30);
            C1039.m3188(var1, C1039.m2984(var27, var23 - 80.0F, 7.2F, true), var12 + 30.0F, var24 - 9.0F, 7.2F, -1, true);
            String var20 = String.format(Locale.ROOT, f7537, var6.method_6032() + var6.method_6067());
            C1039.ksbgSHwzHREtLRaYAKGYF(var1, var20, var12 + var23 - 12.0F, var24 - 4.5F, 6.6F, -1, true);
            float var21 = var12 + 30.0F;
            float var22 = var23 - 42.0F;
            C1039.m2876(var1, var21, var24 + 3.0F, var22, 3.0F, 1.5F, 822083583);
            C1039.m1211(var1, var21, var24 + 3.0F, Math.max(3.0F, var22 * var31), 3.0F, 1.5F, Events.m1148().m2586(0.0F), Events.m1148().m2586(0.5F));
         } else {
            float var25 = var13 + var11 / 2.0F;
            float var28 = 0.6F + 0.4F * (float)Math.sin(var4 * (double)3.0F);
            C1039.m1461(var1, var12 + 10.0F, var25, 4.5F, C0067.m2644(var14, Math.round(60.0F * var28)));
            C1039.m1461(var1, var12 + 10.0F, var25, 2.4F, var14);
            C1039.m0299(var1, var9, var12 + 18.0F, var25, 6.6F, -1, true);
         }

         C1039.m0792();
      }
   }

   private String m3008() {
      StringBuilder var1 = new StringBuilder();
      if (this.f1446.m0946()) {
         var1.append(LocalTime.now().format(f2172));
      }

      if (this.f2820.m0946()) {
         if (!var1.isEmpty()) {
            var1.append(f5568);
         }

         var1.append(f2862.method_47599()).append(f4193);
      }

      return var1.isEmpty() ? f2335 : var1.toString();
   }

   static {
      f5816 = f7221[0];
      f5846 = f7221[1];
      f7015 = f7221[2];
      f2698 = f7221[3];
      f3271 = f7221[4];
      f8127 = f7221[5];
      f0801 = f7221[6];
      f7458 = f7221[7];
      f7055 = f7221[8];
      f4999 = f7221[9];
      f6133 = f7221[10];
      f6945 = f7221[11];
      f6775 = f7221[12];
      f5323 = f7221[13];
      f2507 = f7221[14];
      f2324 = f7221[15];
      f5397 = f7221[16];
      f3019 = new String[]{f5816, f5846, f7015, f2698, f3271, f8127, f0801, f7458, f7055, f4999, f6133, f6945, f6775, f5323, f2507, f2324, f5397};
      f7400 = f3019[0];
      f3531 = f3019[1];
      f7904 = f3019[2];
      f0787 = f3019[3];
      f6558 = f3019[4];
      f4930 = f3019[5];
      f2023 = f3019[6];
      f7146 = f3019[7];
      f2080 = f3019[8];
      f4913 = f3019[9];
      f5907 = f3019[10];
      f7537 = f3019[11];
      f5568 = f3019[12];
      f4193 = f3019[13];
      f2335 = f3019[14];
      f7334 = f3019[15];
      f2137 = f3019[16];
      f2172 = DateTimeFormatter.ofPattern(f2137);
      f3770 = new ArrayDeque();
   }

   // $FF: synthetic method
   private static int m1348(int var0) {
      return var0 ^ 90359741;
   }

   // $FF: synthetic method
   private static int m3042(int var0) {
      return var0 ^ -1887368820;
   }
}
