package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0084;
import com.sakura.internal.C0233;
import com.sakura.util.C0365;
import com.sakura.events.Events;
import com.sakura.render.C0574;
import com.sakura.shaders.C1039;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_332;

public class C0792 extends C0686 {
   private final C0365 f7680;
   // $FF: synthetic field
   private static final String[] f7670;
   // $FF: synthetic field
   private static final String f2944;
   // $FF: synthetic field
   private static final String f6159;
   // $FF: synthetic field
   private static final String f4653;
   // $FF: synthetic field
   private static final String f7117;
   // $FF: synthetic field
   private static final String f3673;
   // $FF: synthetic field
   private static final int f8086 = 1439012789;
   // $FF: synthetic field
   private static final int f0705 = 1517940840;
   // $FF: synthetic field
   private static final String[] f0540 = C0233.m2882("6xo9uBkeEAI5KD13Pns/RYnpu7K8kcyyQ8Uv2JthCopeJMOktA0f4VqitnBfCHthT5p6O5fUjsnJw5zIr2+HtnfVol0+Up9Yg5bgqVzMa/vAR5yIZ9qEdVKHISrnRjBErbDBIJxee2BM/hEhEYogBkVbAciwlzrRTEFj4s4UZn5zKvDe1d/p3mx5OHKqW5HNsGX78/uQ+yrxSnut+4OOLEqRRqZG+b7L6bEuMuU+G0BmnVgj");
   // $FF: synthetic field
   private static final String f8117;
   // $FF: synthetic field
   private static final String f2842;
   // $FF: synthetic field
   private static final String f0961;
   // $FF: synthetic field
   private static final String f0837;
   // $FF: synthetic field
   private static final String f0940;

   public C0792() {
      super(f2944, f6159, C0574.j, 0.5F, 0.075F);
      this.f7680 = (C0365)this.m1867(new C0365(f4653, true));
   }

   protected void m1208(class_332 var1, float var2, boolean var3) {
      ArrayList var4 = new ArrayList();

      for(C0985 var6 : Events.m2115().m1985()) {
         if (var6.m1025() >= 0 && var6.m2510()) {
            var4.add(var6);
         }
      }

      float var15 = 118.0F;
      float var16 = 12.0F;
      float var7 = 6.8F;

      for(C0985 var9 : var4) {
         var15 = Math.max(var15, C1039.m2190(var9.m2433(), var7, false) + C1039.m2190(C0084.m1871(var9.m1025()), 6.0F, false) + 40.0F);
      }

      int var17 = var4.size() + 1;
      float var18 = 23.0F + (float)var17 * var16 + 3.0F;
      m1758(var1, 0.0F, 0.0F, var15, var18);
      m1243(var1, C0574.j, f2944, 0.0F, 0.0F, var15);
      HashMap var10 = new HashMap();

      for(C0985 var12 : var4) {
         var10.put(var12.m1025(), (Integer)var10.getOrDefault(var12.m1025(), 0) + 1);
      }

      int var19 = Events.m1189().m1025() < 0 ? 344 : Events.m1189().m1025();
      var10.put(var19, (Integer)var10.getOrDefault(var19, 0) + 1);
      float var20 = 23.0F;
      this.m3165(var1, f7117, C0084.m1871(var19), false, this.m2903(var10, var19), var20, var15, var16, var7, true);
      var20 += var16;

      for(C0985 var14 : var4) {
         this.m3165(var1, var14.m2433(), C0084.m1871(var14.m1025()), var14.m1868(), this.m2903(var10, var14.m1025()), var20, var15, var16, var7, false);
         var20 += var16;
      }

      this.f4265 = var15;
      this.f2740 = var18;
   }

   private boolean m2903(Map var1, int var2) {
      return this.f7680.m0946() && (Integer)var1.getOrDefault(var2, 0) > 1;
   }

   private void m3165(class_332 var1, String var2, String var3, boolean var4, boolean var5, float var6, float var7, float var8, float var9, boolean var10) {
      float var11 = var6 + var8 / 2.0F;
      int var12 = Events.m1148().m0222();
      int var13 = var5 ? -42406 : (var10 ? -9803150 : (var4 ? var12 : -9803150));
      C1039.m3243(var1, C0574.l, 6.0F, var11 - 3.0F, 6.0F, var13);
      C1039.m0299(var1, var5 ? var2.makeConcatWithConstants<invokedynamic>(var2) : var2, 15.0F, var11, var9, var5 ? -30070 : (!var10 && !var4 ? -5855570 : -1), false);
      float var14 = C1039.m2190(var3, 6.0F, false) + 8.0F;
      int var15 = var5 ? C0067.m2644(-42406, 64) : (var4 ? C0067.m2644(var12, 64) : -14540249);
      C1039.m2876(var1, var7 - 6.0F - var14, var11 - 4.5F, var14, 9.0F, 3.0F, var15);
      C1039.m0363(var1, var3, var7 - 6.0F - var14 / 2.0F, var11, 6.0F, var5 ? -30070 : (var4 ? var12 : -5855570), false);
   }

   static {
      f8117 = f0540[0];
      f2842 = f0540[1];
      f0961 = f0540[2];
      f0837 = f0540[3];
      f0940 = f0540[4];
      f7670 = new String[]{f8117, f2842, f0961, f0837, f0940};
      f2944 = f7670[0];
      f6159 = f7670[1];
      f4653 = f7670[2];
      f7117 = f7670[3];
      f3673 = f7670[4];
   }

   // $FF: synthetic method
   private static CallSite m1740(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f7670[var3] + var4;
   }

   // $FF: synthetic method
   private static int m1465(int var0) {
      return var0 ^ -1361254645;
   }

   // $FF: synthetic method
   private static int m2077(int var0) {
      return var0 ^ 1658545886;
   }
}
