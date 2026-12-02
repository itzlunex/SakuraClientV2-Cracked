package com.sakura.modules;

import com.sakura.worldutil.C0039;
import com.sakura.worldutil.C0138;
import com.sakura.internal.C0817;
import com.sakura.util.C0365;
import com.sakura.events.Events;
import com.sakura.render.C0574;
import com.sakura.shaders.C1039;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import java.util.Locale;
import net.minecraft.class_332;

public class C1016 extends C0415 {
   private final C0365 f3971;
   private final C0138 f1145;
   private final C0138 f0377;
   private int f1396;
   // $FF: synthetic field
   private static final String[] f1333;
   // $FF: synthetic field
   private static final String f7076;
   // $FF: synthetic field
   private static final String f6458;
   // $FF: synthetic field
   private static final String f2356;
   // $FF: synthetic field
   private static final String f6076;
   // $FF: synthetic field
   private static final String f6467;
   // $FF: synthetic field
   private static final String f1929;
   // $FF: synthetic field
   private static final int f1059 = -1115456644;
   // $FF: synthetic field
   private static final int f2684 = -1670836935;
   // $FF: synthetic field
   private static final int f0793 = -1136928676;
   // $FF: synthetic field
   private static final String[] f7454 = new String[]{"Combo", "Hit combos and attack distance", "Show Distance", "\u0001x", "COMBO", "%.1f blocks"};
   // $FF: synthetic field
   private static final String f3217;
   // $FF: synthetic field
   private static final String f3631;
   // $FF: synthetic field
   private static final String f1454;
   // $FF: synthetic field
   private static final String f3805;
   // $FF: synthetic field
   private static final String kHDHckuicLFJQEFW;
   // $FF: synthetic field
   private static final String f3825;

   public C1016() {
      super(f7076, f6458, C0574.s, 1.0F, 0.55F);
      this.f3971 = (C0365)this.m1867(new C0365(f2356, true));
      this.f1145 = new C0138(0.0F, 10.0F);
      this.f0377 = new C0138(0.0F, 8.0F);
   }

   protected void m1208(class_332 var1, float var2, boolean var3) {
      int var4 = var3 ? 7 : C0039.m1886();
      if (var4 != this.f1396) {
         this.f1396 = var4;
         this.f1145.m1337(0.0F);
      }

      this.f1145.m0264(1.0F);
      float var5 = var3 ? 1.0F : this.f0377.m0264(var4 > 0 ? 1.0F : 0.0F);
      if (!var3 && var5 < 0.02F) {
         this.f4265 = 60.0F;
         this.f2740 = 20.0F;
      } else {
         float var6 = 1.0F + 0.25F * (1.0F - C0138.m0862(this.f1145.m2568()));
         String var7 = var4.makeConcatWithConstants<invokedynamic>(var4);
         float var8 = C1039.m2190(var7, 20.0F, true);
         String var9 = f6467;
         String var10 = this.f3971.m0946() ? String.format(Locale.ROOT, f1929, var3 ? 3.2 : C0039.m0744()) : null;
         float var11 = Math.max(var8 + 24.0F, Math.max(C1039.m2190(var9, 6.5F, true), var10 == null ? 0.0F : C1039.m2190(var10, 6.5F, false)) + 24.0F);
         float var12 = var10 == null ? 52.0F : 64.0F;
         this.f4265 = var11;
         this.f2740 = var12;
         var1.method_51448().pushMatrix();
         var1.method_51448().translate(var11 / 2.0F, var12 / 2.0F);
         var1.method_51448().scale(var6, var6);
         var1.method_51448().translate(-var11 / 2.0F, -var12 / 2.0F);
         C1039.m2397(var5);
         m1758(var1, 0.0F, 0.0F, var11, var12);
         int var13 = Events.m1148().m2586(0.0F);
         int var14 = Events.m1148().m2586(0.5F);
         C1039.m0363(var1, var7, var11 / 2.0F, 20.0F, 20.0F, -1, true);
         C1039.m1211(var1, 12.0F, 32.0F, var11 - 24.0F, 2.0F, 1.0F, var13, var14);
         C1039.m0363(var1, var9, var11 / 2.0F, 41.0F, 6.5F, -5855570, true);
         if (var10 != null) {
            C1039.m0363(var1, var10, var11 / 2.0F, 53.0F, 6.5F, -1, false);
         }

         C1039.m0792();
         var1.method_51448().popMatrix();
      }
   }

   static {
      f3217 = f7454[0];
      f3631 = f7454[1];
      f1454 = f7454[2];
      f3805 = f7454[3];
      kHDHckuicLFJQEFW = f7454[4];
      f3825 = f7454[5];
      f1333 = new String[]{f3217, f3631, f1454, f3805, kHDHckuicLFJQEFW, f3825};
      f7076 = f1333[0];
      f6458 = f1333[1];
      f2356 = f1333[2];
      f6076 = f1333[3];
      f6467 = f1333[4];
      f1929 = f1333[5];
   }

   // $FF: synthetic method
   private static CallSite m0023(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f1333[var3] + var4;
   }

   // $FF: synthetic method
   private static int m0566(int var0) {
      return var0 ^ -1341850939;
   }

   // $FF: synthetic method
   private static int m1354(int var0) {
      return var0 ^ -886297386;
   }

   // $FF: synthetic method
   private static int m1983(int var0) {
      return var0 ^ 176803925;
   }
}
