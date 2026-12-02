package com.sakura.modules;

import com.sakura.gui.C0227;
import com.sakura.gui.C0755;
import com.sakura.internal.C1045;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.render.C0574;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_746;

public class C0432 extends C1034 {
   private final C0918 f5156;
   private final C0918 f6643;
   private final C0365 f4954;
   private class_1297 f0726;
   private int f0427;
   private int f7591;
   private class_1937 f6394;
   // $FF: synthetic field
   private static final String[] f7530;
   // $FF: synthetic field
   private static final String f6673;
   // $FF: synthetic field
   private static final String f4383;
   // $FF: synthetic field
   private static final String f0905;
   // $FF: synthetic field
   private static final String f4437;
   // $FF: synthetic field
   private static final String f1000;
   // $FF: synthetic field
   private static final int f2730 = 1707352523;
   // $FF: synthetic field
   private static final int f1505 = 1558161335;
   // $FF: synthetic field
   private static final int f1791 = 195617598;
   // $FF: synthetic field
   private static final String[] f0535 = new String[]{"Target Strafe", "Circles a player with normal movement input and optional independent aim", "Distance", "Range", "Aim Assist"};
   // $FF: synthetic field
   private static final String f1061;
   // $FF: synthetic field
   private static final String f5448;
   // $FF: synthetic field
   private static final String f6649;
   // $FF: synthetic field
   private static final String f0800;
   // $FF: synthetic field
   private static final String f1903;

   public C0432() {
      this(f6673, f4383);
   }

   protected C0432(String var1, String var2) {
      super(var1, var2, C0574.s);
      this.f5156 = (C0918)this.m1867(new C0918(f0905, 2.4, (double)1.0F, (double)4.0F, 0.1));
      this.f6643 = (C0918)this.m1867(new C0918(f4437, (double)6.0F, (double)2.0F, (double)8.0F, 0.1));
      this.f4954 = (C0365)this.m1867(new C0365(f1000, false));
      this.f0427 = 1;
   }

   protected int m2187() {
      return this.f0427;
   }

   public void m1849() {
      if (this.m1868() && f2862.field_1724 != null && f2862.field_1687 != null && f2862.field_1755 == null && f2862.method_1569()) {
         if (this.f6394 != f2862.field_1687) {
            this.f6394 = f2862.field_1687;
            this.f7591 = 0;
            this.f0427 = 1;
         }

         this.f0726 = C0420.m1618((double)this.f6643.m2298(), 360.0F, true, false, false, true, false);
         if (f2862.field_1724.field_5976 && f2862.field_1724.field_6012 - this.f7591 > 5) {
            this.f0427 = -this.f0427;
            this.f7591 = f2862.field_1724.field_6012;
         }

      } else {
         this.f0726 = null;
      }
   }

   public float[] m1973() {
      if (this.m1868() && this.f0726 != null && C0420.m0603(this.f0726, true, false, false, true, (double)this.f6643.m2298())) {
         class_746 var1 = f2862.field_1724;
         if (!var1.method_5799() && !var1.method_6101() && !var1.method_5765()) {
            double[] var2 = C0755.m0777(this.f0726.method_23317() - var1.method_23317(), this.f0726.method_23321() - var1.method_23321(), (double)this.f5156.m2298(), this.m2187());
            return var1.method_24828() && f2862.field_1687.method_8320(class_2338.method_49637(var1.method_23317() + var2[0] * 0.6, var1.method_23318() - (double)0.5F, var1.method_23321() + var2[1] * 0.6)).method_26215() ? new float[]{0.0F, 0.0F} : C0755.m1459(var2[0], var2[1], var1.method_36454());
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public void m2004(double var1) {
      if (this.m1868() && this.f4954.m0946() && this.f0726 != null && f2862.field_1724 != null && f2862.field_1755 == null && f2862.method_1569() && !C0227.m0168()) {
         float[] var3 = C0420.m1240(f2862.field_1724, this.f0726, true);
         C0420.m2064(f2862.field_1724, var3[0], var3[1], (float)Math.min((double)1.0F, var1 * (double)12.0F));
      }

   }

   protected void m0250() {
      this.f0726 = null;
   }

   static {
      f1061 = f0535[0];
      f5448 = f0535[1];
      f6649 = f0535[2];
      f0800 = f0535[3];
      f1903 = f0535[4];
      f7530 = new String[]{f1061, f5448, f6649, f0800, f1903};
      f6673 = f7530[0];
      f4383 = f7530[1];
      f0905 = f7530[2];
      f4437 = f7530[3];
      f1000 = f7530[4];
   }

   // $FF: synthetic method
   private static int m1372(int var0) {
      return var0 ^ 639447821;
   }

   // $FF: synthetic method
   private static int m2137(int var0) {
      return var0 ^ -547658936;
   }

   // $FF: synthetic method
   private static int m3308(int var0) {
      return var0 ^ -24485565;
   }
}
