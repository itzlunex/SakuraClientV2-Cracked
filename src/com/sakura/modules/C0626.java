package com.sakura.modules;

import com.sakura.gui.C0227;
import com.sakura.internal.C0619;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.render.C0574;
import net.minecraft.class_1297;

public final class C0626 extends C0331 {
   private final C0918 f4860;
   private final C0918 f1357;
   private final C0918 f3729;
   private final C1004 f2555;
   private final C0365 f5461;
   private final C0365 f0872;
   private final C0365 f3147;
   private final C0365 f0208;
   private final C0365 f2206;
   // $FF: synthetic field
   private static final String[] f7643;
   // $FF: synthetic field
   private static final String f0247;
   // $FF: synthetic field
   private static final String f1856;
   // $FF: synthetic field
   private static final String f1007;
   // $FF: synthetic field
   private static final String f4958;
   // $FF: synthetic field
   private static final String f0641;
   // $FF: synthetic field
   private static final String f3191;
   // $FF: synthetic field
   private static final String f6658;
   // $FF: synthetic field
   private static final String f7256;
   // $FF: synthetic field
   private static final String f0444;
   // $FF: synthetic field
   private static final String f3738;
   // $FF: synthetic field
   private static final String f4489;
   // $FF: synthetic field
   private static final String f5558;
   // $FF: synthetic field
   private static final String f7830;
   // $FF: synthetic field
   private static final String f0194;
   // $FF: synthetic field
   private static final int f0265 = -1140981783;
   // $FF: synthetic field
   private static final int f0358 = 997051896;
   // $FF: synthetic field
   private static final String[] f1032 = new String[]{"Aim Assist", "Smoothly guides your aim toward the closest target", "Range", "FOV", "\u00b0", "Speed", "Mode", "On Attack", "Always", "Players", "Mobs", "Invisible", "Visible Only", "Vertical"};
   // $FF: synthetic field
   private static final String f6878;
   // $FF: synthetic field
   private static final String f1254;
   // $FF: synthetic field
   private static final String f4974;
   // $FF: synthetic field
   private static final String f2166;
   // $FF: synthetic field
   private static final String f5769;
   // $FF: synthetic field
   private static final String f6913;
   // $FF: synthetic field
   private static final String f6237;
   // $FF: synthetic field
   private static final String f3404;
   // $FF: synthetic field
   private static final String f7492;
   // $FF: synthetic field
   private static final String f1313;
   // $FF: synthetic field
   private static final String f2008;
   // $FF: synthetic field
   private static final String f7609;
   // $FF: synthetic field
   private static final String f4004;
   // $FF: synthetic field
   private static final String f4743;

   public C0626() {
      super(f0247, f1856, C0574.s);
      this.f4860 = (C0918)this.m1867(new C0918(f1007, (double)3.5F, (double)3.0F, (double)6.0F, 0.1));
      this.f1357 = (C0918)this.m1867(new C0918(f4958, (double)90.0F, (double)30.0F, (double)180.0F, (double)5.0F, f0641));
      this.f3729 = (C0918)this.m1867(new C0918(f3191, (double)4.0F, (double)1.0F, (double)10.0F, (double)0.5F));
      this.f2555 = (C1004)this.m1867(new C1004(f6658, f7256, new String[]{f7256, f0444}));
      this.f5461 = (C0365)this.m1867(new C0365(f3738, true));
      this.f0872 = (C0365)this.m1867(new C0365(f4489, true));
      this.f3147 = (C0365)this.m1867(new C0365(f5558, false));
      this.f0208 = (C0365)this.m1867(new C0365(f7830, true));
      this.f2206 = (C0365)this.m1867(new C0365(f0194, true));
   }

   public void m1252() {
      if (!C0227.m0168()) {
         if (C0420.m2327() != null && C0420.m0170() != null) {
            boolean var1 = ((String)this.f2555.m1445()).equals(f0444) || C0420.m1434().field_1690.field_1886.method_1434();
            if (var1) {
               class_1297 var2 = C0420.m1618((double)this.f4860.m2298(), this.f1357.m2298(), this.f5461.m0946(), this.f0872.m0946(), this.f3147.m0946(), this.f0208.m0946(), false);
               if (var2 != null) {
                  float[] var3 = C0420.m1240(C0420.m2327(), var2, true);
                  float var4 = 0.05F + this.f3729.m2298() * 0.04F;
                  C0420.m2064(C0420.m2327(), var3[0], this.f2206.m0946() ? var3[1] : C0420.m2327().method_36455(), var4);
               }
            }
         }

      }
   }

   static {
      f6878 = f1032[0];
      f1254 = f1032[1];
      f4974 = f1032[2];
      f2166 = f1032[3];
      f5769 = f1032[4];
      f6913 = f1032[5];
      f6237 = f1032[6];
      f3404 = f1032[7];
      f7492 = f1032[8];
      f1313 = f1032[9];
      f2008 = f1032[10];
      f7609 = f1032[11];
      f4004 = f1032[12];
      f4743 = f1032[13];
      f7643 = new String[]{f6878, f1254, f4974, f2166, f5769, f6913, f6237, f3404, f7492, f1313, f2008, f7609, f4004, f4743};
      f0247 = f7643[0];
      f1856 = f7643[1];
      f1007 = f7643[2];
      f4958 = f7643[3];
      f0641 = f7643[4];
      f3191 = f7643[5];
      f6658 = f7643[6];
      f7256 = f7643[7];
      f0444 = f7643[8];
      f3738 = f7643[9];
      f4489 = f7643[10];
      f5558 = f7643[11];
      f7830 = f7643[12];
      f0194 = f7643[13];
   }

   // $FF: synthetic method
   private static int m1310(int var0) {
      return var0 ^ -594041163;
   }

   // $FF: synthetic method
   private static int m1539(int var0) {
      return var0 ^ 1297831647;
   }
}
