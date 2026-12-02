package com.sakura.modules;

import com.sakura.worldutil.C0138;
import com.sakura.internal.C0706;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.render.C0574;

public class C0896 extends C0800 {
   public static C0896 f3081;
   public final C1004 f0202;
   public final C0918 f6154;
   public final C0365 f8405;
   private final C0138 f2947;
   // $FF: synthetic field
   private static final String[] f7729;
   // $FF: synthetic field
   private static final String f4673;
   // $FF: synthetic field
   private static final String f3124;
   // $FF: synthetic field
   private static final String f1660;
   // $FF: synthetic field
   private static final String f6882;
   // $FF: synthetic field
   private static final String f1091;
   // $FF: synthetic field
   private static final String f3440;
   // $FF: synthetic field
   private static final String f6548;
   // $FF: synthetic field
   private static final int f8022 = 459153694;
   // $FF: synthetic field
   private static final int f4832 = -1204776204;
   // $FF: synthetic field
   private static final int f5190 = -975200033;
   // $FF: synthetic field
   private static final String[] f2543 = new String[]{"Full Bright", "Bright visibility without torches", "Mode", "Gamma", "Night Vision", "Strength", "Smooth Fade"};
   // $FF: synthetic field
   private static final String f4359;
   // $FF: synthetic field
   private static final String f4753;
   // $FF: synthetic field
   private static final String f2342;
   // $FF: synthetic field
   private static final String f1641;
   // $FF: synthetic field
   private static final String f4112;
   // $FF: synthetic field
   private static final String f8141;
   // $FF: synthetic field
   private static final String f1117;

   public C0896() {
      super(f4673, f3124, C0418.b, C0574.B);
      this.f0202 = (C1004)this.m1867(new C1004(f1660, f6882, new String[]{f6882, f1091}));
      this.f6154 = (C0918)this.m1867(new C0918(f3440, (double)1.0F, 0.1, (double)1.0F, 0.05));
      this.f8405 = (C0365)this.m1867(new C0365(f6548, true));
      this.f2947 = new C0138(0.0F, 5.0F);
      f3081 = this;
   }

   public String m1624() {
      return (String)this.f0202.m1445();
   }

   public static boolean m1451() {
      return f3081 != null && f3081.f0202.m0707(f6882) && m0403() > 0.001F;
   }

   public static boolean m1358() {
      return f3081 != null && f3081.f0202.m0707(f1091) && m0403() > 0.001F;
   }

   public static float m0403() {
      if (f3081 == null) {
         return 0.0F;
      } else {
         float var0 = f3081.m1868() ? 1.0F : 0.0F;
         float var1;
         if (!f3081.f8405.m0946()) {
            f3081.f2947.m1337(var0);
            var1 = var0;
         } else {
            var1 = f3081.f2947.m0264(var0);
         }

         return f3081.f6154.m2298() * var1;
      }
   }

   static {
      f4359 = f2543[0];
      f4753 = f2543[1];
      f2342 = f2543[2];
      f1641 = f2543[3];
      f4112 = f2543[4];
      f8141 = f2543[5];
      f1117 = f2543[6];
      f7729 = new String[]{f4359, f4753, f2342, f1641, f4112, f8141, f1117};
      f4673 = f7729[0];
      f3124 = f7729[1];
      f1660 = f7729[2];
      f6882 = f7729[3];
      f1091 = f7729[4];
      f3440 = f7729[5];
      f6548 = f7729[6];
   }

   // $FF: synthetic method
   private static int m0352(int var0) {
      return var0 ^ 690264326;
   }

   // $FF: synthetic method
   private static int m1529(int var0) {
      return var0 ^ -1526340368;
   }

   // $FF: synthetic method
   private static int m1356(int var0) {
      return var0 ^ 682996457;
   }
}
