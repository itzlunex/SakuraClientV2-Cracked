package com.sakura.modules;

import com.sakura.screens.C0647;
import com.sakura.internal.C0490;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.render.C0574;
import net.minecraft.class_437;

public class C0584 extends C0530 {
   public static C0584 f3515;
   public final C0918 f4390;
   public final C0365 f5536;
   // $FF: synthetic field
   private static final String[] f4316;
   // $FF: synthetic field
   private static final String f4005;
   // $FF: synthetic field
   private static final String f0163;
   // $FF: synthetic field
   private static final String f3412;
   // $FF: synthetic field
   private static final String f1406;
   // $FF: synthetic field
   private static final String f3919;
   // $FF: synthetic field
   private static final int f2916 = 102147752;
   // $FF: synthetic field
   private static final String[] f4606 = new String[]{"HUD Editor", "Arrange HUD elements; assign a keybind for quick access", "Snap Size", "px", "Show Names"};
   // $FF: synthetic field
   private static final String f1367;
   // $FF: synthetic field
   private static final String f6751;
   // $FF: synthetic field
   private static final String f1307;
   // $FF: synthetic field
   private static final String f6798;
   // $FF: synthetic field
   private static final String f2240;

   public C0584() {
      super(f4005, f0163, C0418.e, C0574.o);
      this.f4390 = (C0918)this.m1867(new C0918(f3412, (double)4.0F, (double)0.0F, (double)12.0F, (double)1.0F, f1406));
      this.f5536 = (C0365)this.m1867(new C0365(f3919, true));
      f3515 = this;
   }

   public boolean m1649() {
      return false;
   }

   public void m1853() {
      this.m1693(!this.m1868(), false);
   }

   protected void m2067() {
      f2862.method_1507(new C0647((class_437)null));
      this.m1693(false, false);
   }

   public static float m2171() {
      return f3515 != null ? f3515.f4390.m2298() : 4.0F;
   }

   public static boolean m1358() {
      return f3515 == null || f3515.f5536.m0946();
   }

   static {
      f1367 = f4606[0];
      f6751 = f4606[1];
      f1307 = f4606[2];
      f6798 = f4606[3];
      f2240 = f4606[4];
      f4316 = new String[]{f1367, f6751, f1307, f6798, f2240};
      f4005 = f4316[0];
      f0163 = f4316[1];
      f3412 = f4316[2];
      f1406 = f4316[3];
      f3919 = f4316[4];
   }

   // $FF: synthetic method
   private static int m1928(int var0) {
      return var0 ^ 677648540;
   }
}
