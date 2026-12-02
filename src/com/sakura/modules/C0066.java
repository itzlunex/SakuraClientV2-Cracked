package com.sakura.modules;

import com.sakura.internal.C0952;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.util.C1046;
import com.sakura.render.C0574;
import com.sakura.render.C0692;
import com.sakura.shaders.C0449;
import com.sakura.shaders.C1039;

public class C0066 extends C0681 {
   public final C1004 f0809;
   public final C1046 f4414;
   public final C0702 f4926;
   public final C0702 f7321;
   public final C1004 f8262;
   public final C0918 f0585;
   public final C1004 f5848;
   public final C0918 f0979;
   public final C0918 f8185;
   public final C0918 f8360;
   public final C0918 f7672;
   public final C0365 f1116;
   public final C0365 f5654;
   public final C0365 f4649;
   public final C0365 f2346;
   public final C1004 f5529;
   public final C0918 f5773;
   // $FF: synthetic field
   private static final String[] f2447;
   // $FF: synthetic field
   private static final String f2523;
   // $FF: synthetic field
   private static final String f5186;
   // $FF: synthetic field
   private static final String f4589;
   // $FF: synthetic field
   private static final String f6173;
   // $FF: synthetic field
   private static final String f3380;
   // $FF: synthetic field
   private static final String f6303;
   // $FF: synthetic field
   private static final String f6383;
   // $FF: synthetic field
   private static final String f0547;
   // $FF: synthetic field
   private static final String f2744;
   // $FF: synthetic field
   private static final String f4684;
   // $FF: synthetic field
   private static final String f4000;
   // $FF: synthetic field
   private static final String f4476;
   // $FF: synthetic field
   private static final String f2645;
   // $FF: synthetic field
   private static final String f2856;
   // $FF: synthetic field
   private static final String f6959;
   // $FF: synthetic field
   private static final String f3480;
   // $FF: synthetic field
   private static final String f5903;
   // $FF: synthetic field
   private static final String f8287;
   // $FF: synthetic field
   private static final String f0081;
   // $FF: synthetic field
   private static final String f3800;
   // $FF: synthetic field
   private static final String f0889;
   // $FF: synthetic field
   private static final String f3223;
   // $FF: synthetic field
   private static final String SVRbVMAQKzgic;
   // $FF: synthetic field
   private static final String f3806;
   // $FF: synthetic field
   private static final String f3452;
   // $FF: synthetic field
   private static final String f2943;
   // $FF: synthetic field
   private static final String f0916;
   // $FF: synthetic field
   private static final String f2549;
   // $FF: synthetic field
   private static final String f7572;
   // $FF: synthetic field
   private static final String f7875;
   // $FF: synthetic field
   private static final String f4564;
   // $FF: synthetic field
   private static final String f7450;
   // $FF: synthetic field
   private static final String f8516;
   // $FF: synthetic field
   private static final int f3290 = 826837469;
   // $FF: synthetic field
   private static final int f3295 = -225286795;
   // $FF: synthetic field
   private static final int f6019 = 443947020;
   // $FF: synthetic field
   private static final String[] f2752 = new String[]{"Click GUI", "Menu theme, font, scale and appearance. Open with Right Shift", "Theme", "Lavender", "Custom Colors", "Primary", "Secondary", "Accent", "Gradient", "Static", "Gradient Speed", "Font", "Segoe UI", "Arial", "Verdana", "Tahoma", "Minecraft", "Menu Scale", "x", "HUD Scale", "Roundness", "Opacity", "Background Blur", "Animations", "Click Sounds", "Show Hints", "Sort Modules", "Default", "A to Z", "Enabled First", "Auto Save", "s", "Custom"};
   // $FF: synthetic field
   private static final String f6474;
   // $FF: synthetic field
   private static final String f4888;
   // $FF: synthetic field
   private static final String f8461;
   // $FF: synthetic field
   private static final String f0212;
   // $FF: synthetic field
   private static final String f4276;
   // $FF: synthetic field
   private static final String f7130;
   // $FF: synthetic field
   private static final String f3946;
   // $FF: synthetic field
   private static final String f1156;
   // $FF: synthetic field
   private static final String f3253;
   // $FF: synthetic field
   private static final String f5777;
   // $FF: synthetic field
   private static final String f0841;
   // $FF: synthetic field
   private static final String f5603;
   // $FF: synthetic field
   private static final String f3608;
   // $FF: synthetic field
   private static final String f2493;
   // $FF: synthetic field
   private static final String f6118;
   // $FF: synthetic field
   private static final String f4808;
   // $FF: synthetic field
   private static final String f2552;
   // $FF: synthetic field
   private static final String f1209;
   // $FF: synthetic field
   private static final String f2659;
   // $FF: synthetic field
   private static final String f3478;
   // $FF: synthetic field
   private static final String f0051;
   // $FF: synthetic field
   private static final String f4816;
   // $FF: synthetic field
   private static final String f1204;
   // $FF: synthetic field
   private static final String f6951;
   // $FF: synthetic field
   private static final String f2065;
   // $FF: synthetic field
   private static final String f3213;
   // $FF: synthetic field
   private static final String f0679;
   // $FF: synthetic field
   private static final String f4731;
   // $FF: synthetic field
   private static final String f2086;
   // $FF: synthetic field
   private static final String f8393;
   // $FF: synthetic field
   private static final String f8529;
   // $FF: synthetic field
   private static final String f7349;
   // $FF: synthetic field
   private static final String f3074;

   public C0066() {
      super(f2523, f5186, C0418.e, C0574.k);
      this.f0809 = (C1004)this.m1867(new C1004(f4589, f6173, C0692.m1410()));
      this.f4414 = (C1046)this.m1867(new C1046(f3380));
      this.f4926 = (C0702)this.f4414.m1867(new C0702(f6303, -4608513, false));
      this.f7321 = (C0702)this.f4414.m1867(new C0702(f6383, -9447681, false));
      this.f8262 = (C1004)this.m1867(new C1004(f0547, f2744, new String[]{f2744, f4684}));
      this.f0585 = (C0918)this.m1867(new C0918(f4000, (double)1.0F, (double)0.0F, (double)5.0F, 0.1));
      this.f5848 = (C1004)this.m1867(new C1004(f4476, f2645, new String[]{f2645, f2856, f6959, f3480, f5903}));
      this.f0979 = (C0918)this.m1867(new C0918(f8287, (double)1.0F, 0.6, 1.6, 0.05, f0081));
      this.f8185 = (C0918)this.m1867(new C0918(f3800, (double)1.0F, 0.6, 1.6, 0.05, f0081));
      this.f8360 = (C0918)this.m1867(new C0918(f0889, (double)1.0F, (double)0.0F, (double)2.0F, 0.05, f0081));
      this.f7672 = (C0918)this.m1867(new C0918(f3223, 0.96, 0.6, (double)1.0F, 0.01));
      this.f1116 = (C0365)this.m1867(new C0365(SVRbVMAQKzgic, true));
      this.f5654 = (C0365)this.m1867(new C0365(f3806, true));
      this.f4649 = (C0365)this.m1867(new C0365(f3452, false));
      this.f2346 = (C0365)this.m1867(new C0365(f2943, true));
      this.f5529 = (C1004)this.m1867(new C1004(f0916, f2549, new String[]{f2549, f7572, f7875}));
      this.f5773 = (C0918)this.m1867(new C0918(f4564, (double)2.0F, (double)0.5F, (double)10.0F, (double)0.5F, f7450));
      this.f4414.m1426(() -> this.f0809.m0707(f8516));
      this.f0585.m1426(() -> this.f8262.m0707(f2744));
   }

   public boolean m2510() {
      return false;
   }

   public void m0099() {
      C1039.f3251 = this.f5848.m0707(f5903);
      if (!C1039.f3251) {
         C0449.m1265((String)this.f5848.m1445());
      }

   }

   static {
      f6474 = f2752[0];
      f4888 = f2752[1];
      f8461 = f2752[2];
      f0212 = f2752[3];
      f4276 = f2752[4];
      f7130 = f2752[5];
      f3946 = f2752[6];
      f1156 = f2752[7];
      f3253 = f2752[8];
      f5777 = f2752[9];
      f0841 = f2752[10];
      f5603 = f2752[11];
      f3608 = f2752[12];
      f2493 = f2752[13];
      f6118 = f2752[14];
      f4808 = f2752[15];
      f2552 = f2752[16];
      f1209 = f2752[17];
      f2659 = f2752[18];
      f3478 = f2752[19];
      f0051 = f2752[20];
      f4816 = f2752[21];
      f1204 = f2752[22];
      f6951 = f2752[23];
      f2065 = f2752[24];
      f3213 = f2752[25];
      f0679 = f2752[26];
      f4731 = f2752[27];
      f2086 = f2752[28];
      f8393 = f2752[29];
      f8529 = f2752[30];
      f7349 = f2752[31];
      f3074 = f2752[32];
      f2447 = new String[]{f6474, f4888, f8461, f0212, f4276, f7130, f3946, f1156, f3253, f5777, f0841, f5603, f3608, f2493, f6118, f4808, f2552, f1209, f2659, f3478, f0051, f4816, f1204, f6951, f2065, f3213, f0679, f4731, f2086, f8393, f8529, f7349, f3074};
      f2523 = f2447[0];
      f5186 = f2447[1];
      f4589 = f2447[2];
      f6173 = f2447[3];
      f3380 = f2447[4];
      f6303 = f2447[5];
      f6383 = f2447[6];
      f0547 = f2447[7];
      f2744 = f2447[8];
      f4684 = f2447[9];
      f4000 = f2447[10];
      f4476 = f2447[11];
      f2645 = f2447[12];
      f2856 = f2447[13];
      f6959 = f2447[14];
      f3480 = f2447[15];
      f5903 = f2447[16];
      f8287 = f2447[17];
      f0081 = f2447[18];
      f3800 = f2447[19];
      f0889 = f2447[20];
      f3223 = f2447[21];
      SVRbVMAQKzgic = f2447[22];
      f3806 = f2447[23];
      f3452 = f2447[24];
      f2943 = f2447[25];
      f0916 = f2447[26];
      f2549 = f2447[27];
      f7572 = f2447[28];
      f7875 = f2447[29];
      f4564 = f2447[30];
      f7450 = f2447[31];
      f8516 = f2447[32];
   }

   // $FF: synthetic method
   private static int m1153(int var0) {
      return var0 ^ 904105024;
   }

   // $FF: synthetic method
   private static int m0849(int var0) {
      return var0 ^ -953942929;
   }

   // $FF: synthetic method
   private static int m1100(int var0) {
      return var0 ^ 715179362;
   }
}
