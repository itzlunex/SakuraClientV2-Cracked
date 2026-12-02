package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.internal.C0258;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_2338;
import net.minecraft.class_239;
import net.minecraft.class_3965;
import net.minecraft.class_239.class_240;

public class C0961 extends C0812 {
   private final C1004 f6485;
   private final C0918 f2991;
   private final C0918 f1430;
   private final C0702 f7495;
   // $FF: synthetic field
   private static final String[] f4392;
   // $FF: synthetic field
   private static final String f4916;
   // $FF: synthetic field
   private static final String f0146;
   // $FF: synthetic field
   private static final String f0084;
   // $FF: synthetic field
   private static final String f2581;
   // $FF: synthetic field
   private static final String f8007;
   // $FF: synthetic field
   private static final String jfiXZHYfphqz;
   // $FF: synthetic field
   private static final String f1651;
   // $FF: synthetic field
   private static final String f8387;
   // $FF: synthetic field
   private static final String f0129;
   // $FF: synthetic field
   private static final int f2738 = 376141550;
   // $FF: synthetic field
   private static final String[] f4992 = new String[]{"Block Highlight", "Highlight the block under your crosshair", "Mode", "Both", "Box", "Outline", "Opacity", "Edge Width", "Color"};
   // $FF: synthetic field
   private static final String f0305;
   // $FF: synthetic field
   private static final String f5641;
   // $FF: synthetic field
   private static final String f4526;
   // $FF: synthetic field
   private static final String f1184;
   // $FF: synthetic field
   private static final String f4642;
   // $FF: synthetic field
   private static final String f2572;
   // $FF: synthetic field
   private static final String f0912;
   // $FF: synthetic field
   private static final String f5479;
   // $FF: synthetic field
   private static final String f5905;

   public C0961() {
      super(f4916, f0146, C0418.a, C0574.x);
      this.f6485 = (C1004)this.m1867(new C1004(f0084, f2581, new String[]{f2581, f8007, jfiXZHYfphqz}));
      this.f2991 = (C0918)this.m1867(new C0918(f1651, (double)0.5F, 0.05, (double)1.0F, 0.05));
      this.f1430 = (C0918)this.m1867(new C0918(f8387, 0.03, 0.01, 0.15, 0.005));
      this.f7495 = (C0702)this.m1867(new C0702(f0129, -4608513, true));
   }

   public String m1624() {
      return (String)this.f6485.m1445();
   }

   public void m0925(WorldRenderContext var1, float var2) {
      class_239 var4 = f2862.field_1765;
      if (var4 instanceof class_3965 var3) {
         if (var3.method_17783() != class_240.field_1333) {
            class_2338 var11 = var3.method_17777();
            if (f2862.field_1687 != null && !f2862.field_1687.method_8320(var11).method_26215()) {
               boolean var5 = this.f6485.m0707(f2581) || this.f6485.m0707(f8007);
               int var6 = this.f7495.m2586(0.0F);
               float var7 = this.f2991.m2298();
               int var8 = var5 ? C0067.m0399(C0067.m1330(var6, 0.25F), var7 * 0.6F) : 0;
               int var9 = var5 ? C0067.m0399(var6, var7 * 0.45F) : 0;
               int var10 = C0067.m0399(C0067.m0957(var6, -1, 0.45F), var7);
               C0327.m2820((double)var11.method_10263(), (double)var11.method_10264(), (double)var11.method_10260(), (double)(var11.method_10263() + 1), (double)(var11.method_10264() + 1), (double)(var11.method_10260() + 1), var8, var9, var10, this.f1430.m2298());
               return;
            }

            return;
         }
      }

   }

   static {
      f0305 = f4992[0];
      f5641 = f4992[1];
      f4526 = f4992[2];
      f1184 = f4992[3];
      f4642 = f4992[4];
      f2572 = f4992[5];
      f0912 = f4992[6];
      f5479 = f4992[7];
      f5905 = f4992[8];
      f4392 = new String[]{f0305, f5641, f4526, f1184, f4642, f2572, f0912, f5479, f5905};
      f4916 = f4392[0];
      f0146 = f4392[1];
      f0084 = f4392[2];
      f2581 = f4392[3];
      f8007 = f4392[4];
      jfiXZHYfphqz = f4392[5];
      f1651 = f4392[6];
      f8387 = f4392[7];
      f0129 = f4392[8];
   }

   // $FF: synthetic method
   private static int m0935(int var0) {
      return var0 ^ 461137755;
   }
}
