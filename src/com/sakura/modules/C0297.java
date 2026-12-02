package com.sakura.modules;

import com.sakura.gui.C0227;
import com.sakura.gui.C0972;
import com.sakura.internal.C0807;
import com.sakura.util.C0918;
import com.sakura.render.C0574;
import net.minecraft.class_10185;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_5498;
import net.minecraft.class_746;

public final class C0297 extends C0476 {
   private static C0297 f1596;
   private final C0918 f5748;
   private class_746 f3773;
   private class_1937 f5373;
   private class_5498 f4310;
   private double f7139;
   private double f7417;
   private double f5015;
   private double f1441;
   private double f2700;
   private double f2007;
   private float f2591;
   private float f8385;
   // $FF: synthetic field
   private static final String[] f1495;
   // $FF: synthetic field
   private static final String f7264;
   // $FF: synthetic field
   private static final String f2238;
   // $FF: synthetic field
   private static final String f4889;
   // $FF: synthetic field
   private static final int f0607 = 607852110;
   // $FF: synthetic field
   private static final int f2769 = 644451284;
   // $FF: synthetic field
   private static final String[] f0072 = new String[]{"Freecam", "Move the camera freely while your player stays in place", "Speed"};
   // $FF: synthetic field
   private static final String f5025;
   // $FF: synthetic field
   private static final String f4403;
   // $FF: synthetic field
   private static final String f0957;

   public C0297() {
      super(f7264, f2238, C0418.a, C0574.b);
      this.f5748 = (C0918)this.m1867(new C0918(f4889, (double)1.0F, 0.1, (double)10.0F, 0.1));
      f1596 = this;
   }

   public static boolean m3199() {
      return f1596 != null && f1596.m1868() && f1596.f3773 != null && f1596.f3773 == f2862.field_1724 && f1596.f5373 == f2862.field_1687;
   }

   protected void m2067() {
      if (f2862.field_1724 != null && f2862.field_1687 != null) {
         C0972.m3023();
         C0227.m2987();
         this.f3773 = f2862.field_1724;
         this.f5373 = f2862.field_1687;
         class_243 var1 = this.f3773.method_33571();
         this.f7139 = this.f1441 = var1.field_1352;
         this.f7417 = this.f2700 = var1.field_1351;
         this.f5015 = this.f2007 = var1.field_1350;
         this.f2591 = this.f3773.method_36454();
         this.f8385 = this.f3773.method_36455();
         this.f4310 = f2862.field_1690.method_31044();
         f2862.field_1690.method_31043(class_5498.field_26664);
      }
   }

   protected void m0250() {
      if (this.f4310 != null) {
         f2862.field_1690.method_31043(this.f4310);
      }

      this.f3773 = null;
      this.f5373 = null;
      this.f4310 = null;
   }

   public void m1849() {
      if (this.m1868() && (this.f3773 == null || this.f3773 != f2862.field_1724 || this.f5373 != f2862.field_1687)) {
         this.m1693(false, false);
      }

   }

   public static void m2863(class_10185 var0) {
      if (m3199()) {
         f1596.f1441 = f1596.f7139;
         f1596.f2700 = f1596.f7417;
         f1596.f2007 = f1596.f5015;
         if (f2862.field_1755 == null && f2862.method_1569()) {
            double var1 = (double)((var0.comp_3159() ? 1 : 0) - (var0.comp_3160() ? 1 : 0));
            double var3 = (double)((var0.comp_3161() ? 1 : 0) - (var0.comp_3162() ? 1 : 0));
            double var5 = (double)((var0.comp_3163() ? 1 : 0) - (var0.comp_3164() ? 1 : 0));
            double var7 = Math.sqrt(var1 * var1 + var3 * var3 + var5 * var5);
            double var9 = (double)(f1596.f5748.m2298() * (float)(var0.comp_3165() ? 2 : 1));
            if (var7 > (double)0.0F) {
               double var11 = Math.toRadians((double)f1596.f2591);
               C0297 var10000 = f1596;
               var10000.f7139 += (-Math.sin(var11) * var1 + Math.cos(var11) * var3) * var9 / var7;
               var10000 = f1596;
               var10000.f5015 += (Math.cos(var11) * var1 + Math.sin(var11) * var3) * var9 / var7;
               var10000 = f1596;
               var10000.f7417 += var5 * var9 / var7;
            }

         }
      }
   }

   public static boolean m1887(double var0, double var2) {
      if (!m3199()) {
         return false;
      } else {
         C0297 var10000 = f1596;
         var10000.f2591 = (float)((double)var10000.f2591 + var0 * 0.15);
         f1596.f8385 = class_3532.method_15363((float)((double)f1596.f8385 + var2 * 0.15), -90.0F, 90.0F);
         return true;
      }
   }

   public static float m1720(float var0) {
      return m3199() ? f1596.f2591 : var0;
   }

   public static float m1523(float var0) {
      return m3199() ? f1596.f8385 : var0;
   }

   public static class_243 m1605(float var0) {
      double var1 = (double)Math.max(0.0F, Math.min(1.0F, var0));
      return new class_243(f1596.f1441 + (f1596.f7139 - f1596.f1441) * var1, f1596.f2700 + (f1596.f7417 - f1596.f2700) * var1, f1596.f2007 + (f1596.f5015 - f1596.f2007) * var1);
   }

   static {
      f5025 = f0072[0];
      f4403 = f0072[1];
      f0957 = f0072[2];
      f1495 = new String[]{f5025, f4403, f0957};
      f7264 = f1495[0];
      f2238 = f1495[1];
      f4889 = f1495[2];
   }

   // $FF: synthetic method
   private static int m2569(int var0) {
      return var0 ^ -613714835;
   }

   // $FF: synthetic method
   private static int m1766(int var0) {
      return var0 ^ -709238025;
   }
}
