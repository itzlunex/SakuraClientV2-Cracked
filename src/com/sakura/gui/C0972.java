package com.sakura.gui;

import com.sakura.modules.C0297;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_746;

public final class C0972 {
   private static class_746 f2748;
   private static boolean f2216;
   private static boolean f3064;
   private static final C0605 f4502 = new C0605();
   private static float f8201;
   private static float f6910;

   public static void m3023() {
      if (f2216 && f2748 == class_310.method_1551().field_1724) {
         f2748.method_36456(f8201);
         f2748.method_36457(f6910);
      }

      f3064 = false;
      f2216 = false;
      f2748 = null;
   }

   public static void m3130() {
      class_746 var0 = class_310.method_1551().field_1724;
      if (f2216 && f2748 == var0) {
         f3064 = false;
      } else {
         if (var0 != null) {
            f2748 = var0;
            f8201 = var0.method_36454();
            f6910 = var0.method_36455();
            f2216 = true;
            f3064 = false;
            f4502.m2987();
         }

      }
   }

   public static void m0527() {
      if (f2216 && f2748 == class_310.method_1551().field_1724) {
         f3064 = true;
      } else {
         f2216 = false;
         f3064 = false;
         f2748 = null;
      }

   }

   public static void m2004(double var0) {
      if (f2216) {
         if (f2748 != class_310.method_1551().field_1724) {
            f2216 = false;
            f3064 = false;
            f2748 = null;
         } else {
            if (f3064) {
               double[] var2 = f4502.m0688((double)f2748.method_36454(), (double)f2748.method_36455(), (double)f8201, (double)f6910, (double)360.0F, (double)50.0F, var0);
               f2748.method_36456((float)var2[0]);
               f2748.method_36457((float)var2[1]);
               if (Math.abs(C0605.m1823((double)(f8201 - f2748.method_36454()))) < 0.03 && (double)Math.abs(f6910 - f2748.method_36455()) < 0.03) {
                  f2748.method_36456(f2748.method_36454() + class_3532.method_15393(f8201 - f2748.method_36454()));
                  f2748.method_36457(f6910);
                  f2216 = false;
                  f3064 = false;
                  f2748 = null;
               }
            }

         }
      }
   }

   public static boolean m3267() {
      return f2216 && f2748 == class_310.method_1551().field_1724;
   }

   public static void m2369(class_746 var0, double var1, double var3) {
      if (!C0297.m1887(var1, var3)) {
         if (f2216 && f2748 == var0) {
            f8201 += (float)var1 * 0.15F;
            f6910 = class_3532.method_15363(f6910 + (float)var3 * 0.15F, -90.0F, 90.0F);
         } else {
            var0.method_5872(var1, var3);
         }

      }
   }

   public static float m2300(class_1297 var0, float var1) {
      return C0297.m1720(f2216 && f2748 == var0 ? f8201 : var0.method_5705(var1));
   }

   public static float m0388(class_1297 var0, float var1) {
      return C0297.m1523(f2216 && f2748 == var0 ? f6910 : var0.method_5695(var1));
   }

   public static boolean m1329(class_1297 var0, float var1) {
      class_746 var2 = class_310.method_1551().field_1724;
      if (var2 == null) {
         return false;
      } else {
         class_243 var3 = var0.method_5829().method_1005().method_1020(var2.method_33571()).method_1029();
         float var4 = f2216 ? f8201 : var2.method_36454();
         float var5 = f2216 ? f6910 : var2.method_36455();
         double var6 = Math.toRadians((double)var4);
         double var8 = Math.toRadians((double)var5);
         class_243 var10 = new class_243(-Math.sin(var6) * Math.cos(var8), -Math.sin(var8), Math.cos(var6) * Math.cos(var8));
         return Math.toDegrees(Math.acos(Math.max((double)-1.0F, Math.min((double)1.0F, var10.method_1026(var3))))) <= (double)(var1 / 2.0F);
      }
   }
}
