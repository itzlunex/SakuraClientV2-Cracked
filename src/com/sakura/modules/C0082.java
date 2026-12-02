package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.internal.C0609;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.events.Events;
import com.sakura.render.C0574;
import com.sakura.shaders.C1039;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import java.util.ArrayList;
import java.util.Comparator;
import net.minecraft.class_332;

public class C0082 extends C0322 {
   private final C0365 f5721;
   private final C0365 f7676;
   private final C0365 f8337;
   private final C1004 f8510;
   private final C0918 f4754;
   // $FF: synthetic field
   private static final String[] f2237;
   // $FF: synthetic field
   private static final String f2814;
   // $FF: synthetic field
   private static final String f7746;
   // $FF: synthetic field
   private static final String f6241;
   // $FF: synthetic field
   private static final String f5992;
   // $FF: synthetic field
   private static final String f4702;
   // $FF: synthetic field
   private static final String f5772;
   // $FF: synthetic field
   private static final String f0239;
   // $FF: synthetic field
   private static final String f2675;
   // $FF: synthetic field
   private static final String f0539;
   // $FF: synthetic field
   private static final String f0189;
   // $FF: synthetic field
   private static final int f5562 = 813520249;
   // $FF: synthetic field
   private static final int f3286 = -300442593;
   // $FF: synthetic field
   private static final int f1719 = 466686299;
   // $FF: synthetic field
   private static final String[] f8198 = C0609.m1365("lS77nXK1NwIa1oSuRimbzjPMl6k8aB8BeJ4152zyZKNtHjt0jzfNqb/8THDS2wAtzcfLUZOyfJzgbhHYL1c+C0eeghx1j7RCjyPbXEepKmf3ke8nQKVOUfNEygpbpiarDlsrC1w9c0w8tuQ/zDGoHIOw1byMqUmpKAjBnKzLtaYv6PVQ8ff4x34hpJ1G8qb0z5/BsOshdmL2ZxFhj5Hs+lQcEq7BN4L65twp9uM/hukpx7bEqHoeyRHiQNyqzCSaIYFSRUYsRU6wsXj/ULbTMymCjZa2cvRhMGp3PB8jLHewaDTKqq5Ab1M/bmsveAXYWaZfjIuMx6oXbywXvyX4j/NZlDs=");
   // $FF: synthetic field
   private static final String f4175;
   // $FF: synthetic field
   private static final String ysACNtVgsjjzdsXV;
   // $FF: synthetic field
   private static final String f2163;
   // $FF: synthetic field
   private static final String f4332;
   // $FF: synthetic field
   private static final String f4019;
   // $FF: synthetic field
   private static final String f0605;
   // $FF: synthetic field
   private static final String dfWGChRUAeamf;
   // $FF: synthetic field
   private static final String f3305;
   // $FF: synthetic field
   private static final String f3614;
   // $FF: synthetic field
   private static final String f7820;

   public C0082() {
      super(f2814, f7746, C0574.e, 0.0F, 0.075F);
      this.f5721 = (C0365)this.m1867(new C0365(f6241, true));
      this.f7676 = (C0365)this.m1867(new C0365(f5992, true));
      this.f8337 = (C0365)this.m1867(new C0365(f4702, false));
      this.f8510 = (C1004)this.m1867(new C1004(f5772, f0239, new String[]{f0239, f2675}));
      this.f4754 = (C0918)this.m1867(new C0918(f0539, (double)0.0F, (double)0.0F, (double)40.0F, (double)1.0F));
   }

   private String m2991(C0985 var1) {
      String var2 = this.f5721.m0946() ? var1.m1624() : null;
      return var2 == null ? var1.m2433() : var1.m2433() + var2;
   }

   protected void m1208(class_332 var1, float var2, boolean var3) {
      ArrayList var4 = new ArrayList();

      for(C0985 var6 : Events.m2115().m1985()) {
         if (var6.m1649()) {
            float var7 = var6.f4851.m0264(var6.m1868() ? 1.0F : 0.0F);
            if (var7 > 0.01F) {
               var4.add(var6);
            }
         }
      }

      float var22 = 7.0F;
      if (this.f8510.m0707(f2675)) {
         var4.sort(Comparator.comparing((var1x) -> this.m2991(var1x)));
      } else {
         var4.sort(Comparator.comparingDouble((var2x) -> (double)(-C1039.m2190(this.m2991(var2x), var22, false))));
      }

      int var23 = this.f4754.m1886();
      if (var23 > 0 && var4.size() > var23) {
         var4 = new ArrayList(var4.subList(0, var23));
      }

      boolean var24 = this.m3118();
      float var8 = 14.0F;
      float var9 = 0.0F;

      for(C0985 var11 : var4) {
         var9 = Math.max(var9, this.m2662(var11, var22));
      }

      if (var4.isEmpty()) {
         var9 = var3 ? 70.0F : 0.0F;
      }

      float var25 = 0.0F;
      int var26 = 0;

      for(C0985 var13 : var4) {
         float var14 = var13.f4851.m2568();
         float var15 = this.m2662(var13, var22);
         float var16 = (1.0F - var14) * (var15 + 10.0F);
         float var17 = var24 ? var9 - var15 + var16 : -var16;
         C1039.f0049 = var14 * this.m1293();
         C1039.m2876(var1, var17, var25, var15, var8 - 2.0F, 4.0F, -401403114);
         int var18 = Events.m1148().m2586((float)var26 * 0.08F);
         float var19 = var17 + 5.0F;
         if (this.f7676.m0946()) {
            C1039.m3243(var1, var13.m0260(), var17 + 4.5F, var25 + 2.5F, 7.0F, var18);
            var19 += 10.0F;
         }

         float var20 = C1039.m0299(var1, var13.m2433(), var19, var25 + (var8 - 2.0F) / 2.0F, var22, -1, false);
         String var21 = this.f5721.m0946() ? var13.m1624() : null;
         if (var21 != null) {
            C1039.m0299(var1, var21, var19 + var20 + 3.0F, var25 + (var8 - 2.0F) / 2.0F, var22, -9803150, false);
         }

         if (this.f8337.m0946()) {
            C1039.m2876(var1, var24 ? var17 + var15 - 2.0F : var17, var25 + 2.0F, 2.0F, var8 - 6.0F, 1.0F, var18);
         }

         C1039.f0049 = 1.0F;
         var25 += var8 * Math.min(1.0F, var14 * 1.3F);
         ++var26;
      }

      if (var4.isEmpty() && var3) {
         C1039.m2876(var1, 0.0F, 0.0F, var9, var8 - 2.0F, 4.0F, -401403114);
         C1039.m0299(var1, f2814, 5.0F, (var8 - 2.0F) / 2.0F, var22, C0067.m2644(-1, 153), false);
         var25 = var8;
      }

      this.f4265 = Math.max(20.0F, var9);
      this.f2740 = Math.max(var8, var25);
   }

   private float m2662(C0985 var1, float var2) {
      String var3 = this.f5721.m0946() ? var1.m1624() : null;
      float var4 = C1039.m2190(var1.m2433(), var2, false) + 10.0F + (float)(this.f7676.m0946() ? 10 : 0);
      if (var3 != null) {
         var4 += C1039.m2190(var3, var2, false) + 3.0F;
      }

      return var4;
   }

   static {
      f4175 = f8198[0];
      ysACNtVgsjjzdsXV = f8198[1];
      f2163 = f8198[2];
      f4332 = f8198[3];
      f4019 = f8198[4];
      f0605 = f8198[5];
      dfWGChRUAeamf = f8198[6];
      f3305 = f8198[7];
      f3614 = f8198[8];
      f7820 = f8198[9];
      f2237 = new String[]{f4175, ysACNtVgsjjzdsXV, f2163, f4332, f4019, f0605, dfWGChRUAeamf, f3305, f3614, f7820};
      f2814 = f2237[0];
      f7746 = f2237[1];
      f6241 = f2237[2];
      f5992 = f2237[3];
      f4702 = f2237[4];
      f5772 = f2237[5];
      f0239 = f2237[6];
      f2675 = f2237[7];
      f0539 = f2237[8];
      f0189 = f2237[9];
   }

   // $FF: synthetic method
   private static CallSite m3007(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f2237[var3] + var4;
   }

   // $FF: synthetic method
   private static int m1106(int var0) {
      return var0 ^ 1166438580;
   }

   // $FF: synthetic method
   private static int m0724(int var0) {
      return var0 ^ 1610280587;
   }

   // $FF: synthetic method
   private static int m1177(int var0) {
      return var0 ^ -1049580894;
   }
}
