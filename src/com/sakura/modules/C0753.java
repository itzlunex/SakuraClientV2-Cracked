package com.sakura.modules;

import com.sakura.internal.C1024;
import com.sakura.util.C1004;
import com.sakura.render.C0574;
import net.minecraft.class_5498;

public class C0753 extends C1017 {
   private final C1004 f1526;
   private class_5498 f7613;
   // $FF: synthetic field
   private static final String[] f1502;
   // $FF: synthetic field
   private static final String f2154;
   // $FF: synthetic field
   private static final String f0875;
   // $FF: synthetic field
   private static final String f2225;
   // $FF: synthetic field
   private static final String f1994;
   // $FF: synthetic field
   private static final String f8329;
   // $FF: synthetic field
   private static final int f5692 = 394203547;
   // $FF: synthetic field
   private static final int f3181 = 646805565;
   // $FF: synthetic field
   private static final int f2143 = -689526145;
   // $FF: synthetic field
   private static final String[] f0300 = new String[]{"Perspective", "A keybind for third-person perspective", "Mode", "Back", "Front"};
   // $FF: synthetic field
   private static final String f2415;
   // $FF: synthetic field
   private static final String f0829;
   // $FF: synthetic field
   private static final String f3670;
   // $FF: synthetic field
   private static final String f7536;
   // $FF: synthetic field
   private static final String f5177;

   public C0753() {
      super(f2154, f0875, C0418.c, C0574.F);
      this.f1526 = (C1004)this.m1867(new C1004(f2225, f1994, new String[]{f1994, f8329}));
   }

   public String m1624() {
      return (String)this.f1526.m1445();
   }

   protected void m2067() {
      this.f7613 = f2862.field_1690.method_31044();
      f2862.field_1690.method_31043(this.f1526.m0707(f8329) ? class_5498.field_26666 : class_5498.field_26665);
   }

   protected void m0250() {
      f2862.field_1690.method_31043(this.f7613 != null ? this.f7613 : class_5498.field_26664);
      this.f7613 = null;
   }

   static {
      f2415 = f0300[0];
      f0829 = f0300[1];
      f3670 = f0300[2];
      f7536 = f0300[3];
      f5177 = f0300[4];
      f1502 = new String[]{f2415, f0829, f3670, f7536, f5177};
      f2154 = f1502[0];
      f0875 = f1502[1];
      f2225 = f1502[2];
      f1994 = f1502[3];
      f8329 = f1502[4];
   }

   // $FF: synthetic method
   private static int m3182(int var0) {
      return var0 ^ 957162428;
   }

   // $FF: synthetic method
   private static int m2989(int var0) {
      return var0 ^ -2135013625;
   }

   // $FF: synthetic method
   private static int m0790(int var0) {
      return var0 ^ -390643590;
   }
}
