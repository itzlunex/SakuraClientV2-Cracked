package com.sakura.modules;

import com.sakura.worldutil.C0039;
import com.sakura.worldutil.C0138;
import com.sakura.worldutil.C0705;
import com.sakura.internal.C0431;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.events.Events;
import com.sakura.render.C0574;
import com.sakura.shaders.C1039;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_1309;
import net.minecraft.class_332;

public class C0744 extends C0796 {
   private final C0918 f0820;
   private final C0365 f3259;
   private final List f4033;
   // $FF: synthetic field
   private static final String[] f0507;
   // $FF: synthetic field
   private static final String f3110;
   // $FF: synthetic field
   private static final String f2060;
   // $FF: synthetic field
   private static final String f0183;
   // $FF: synthetic field
   private static final String f1964;
   // $FF: synthetic field
   private static final String f2718;
   // $FF: synthetic field
   private static final String f6576;
   // $FF: synthetic field
   private static final String f4160;
   // $FF: synthetic field
   private static final String f7827;
   // $FF: synthetic field
   private static final int f2093 = -694654038;
   // $FF: synthetic field
   private static final int f1952 = 1039820657;
   // $FF: synthetic field
   private static final String[] f4812 = new String[]{"Kill Banner", "A large banner when a target is defeated", "Duration", "s", "Show Name", "Steve", "ELIMINATED", "Target"};
   // $FF: synthetic field
   private static final String f2737;
   // $FF: synthetic field
   private static final String f7780;
   // $FF: synthetic field
   private static final String f7549;
   // $FF: synthetic field
   private static final String f5357;
   // $FF: synthetic field
   private static final String f7655;
   // $FF: synthetic field
   private static final String f3901;
   // $FF: synthetic field
   private static final String f4836;
   // $FF: synthetic field
   private static final String f4384;

   public C0744() {
      super(f3110, f2060, C0574.t, 0.5F, 0.35F);
      this.f0820 = (C0918)this.m1867(new C0918(f0183, (double)1.5F, (double)0.5F, (double)4.0F, 0.1, f1964));
      this.f3259 = (C0365)this.m1867(new C0365(f2718, true));
      this.f4033 = new ArrayList();
      C0039.m3162(this::m1961);
   }

   private void m1961(class_1309 var1) {
      if (this.m1868()) {
         com_sakura_ROOT.modules.C0280 var2 = new com_sakura_ROOT.modules.C0280();
         var2.o9NoWmLrDUydGgHDt2 = var1.method_5477().getString();
         var2.fJFEQ94Zt8osDE = C0705.m1166();
         this.f4033.add(var2);

         while(this.f4033.size() > 3) {
            this.f4033.remove(0);
         }

      }
   }

   protected void m1208(class_332 var1, float var2, boolean var3) {
      double var4 = C0705.m1166();
      float var6 = this.f0820.m2298();
      ArrayList var7 = new ArrayList();
      if (var3) {
         com_sakura_ROOT.modules.C0280 var8 = new com_sakura_ROOT.modules.C0280();
         var8.o9NoWmLrDUydGgHDt2 = f6576;
         var8.fJFEQ94Zt8osDE = var4;
         var7.add(var8);
      } else {
         Iterator var22 = this.f4033.iterator();

         while(var22.hasNext()) {
            com_sakura_ROOT.modules.C0280 var9 = (com_sakura_ROOT.modules.C0280)var22.next();
            if (var4 - var9.fJFEQ94Zt8osDE > (double)var6 + 0.4) {
               var22.remove();
            } else {
               var7.add(var9);
            }
         }
      }

      float var23 = 120.0F;

      for(com_sakura_ROOT.modules.C0280 var10 : var7) {
         String var11 = this.f3259.m0946() ? var10.o9NoWmLrDUydGgHDt2 : f4160;
         var23 = Math.max(var23, C1039.m2190(var11, 16.0F, true) + 48.0F);
      }

      float var25 = 0.0F;

      for(com_sakura_ROOT.modules.C0280 var27 : var7) {
         double var12 = var3 ? (double)var6 * 0.3 : var4 - var27.fJFEQ94Zt8osDE;
         float var14 = C0138.m0834(Math.min(1.0F, (float)(var12 / (double)0.25F)));
         float var15 = var12 > (double)var6 ? Math.max(0.0F, 1.0F - (float)((var12 - (double)var6) / 0.4)) : 1.0F;
         float var16 = Math.min(var14, var15);
         if (!(var16 < 0.02F)) {
            float var17 = 0.7F + 0.3F * var14;
            String var18 = this.f3259.m0946() ? var27.o9NoWmLrDUydGgHDt2 : f7827;
            float var19 = 44.0F;
            var1.method_51448().pushMatrix();
            var1.method_51448().translate(var23 / 2.0F, var25 + var19 / 2.0F);
            var1.method_51448().scale(var17, var17);
            var1.method_51448().translate(-var23 / 2.0F, -(var25 + var19 / 2.0F));
            C1039.m2397(var16 * this.m1293());
            m1758(var1, (var23 - var23 * 0.9F) / 2.0F, var25, var23 * 0.9F, var19);
            int var20 = Events.m1148().m2586(0.0F);
            int var21 = Events.m1148().m2586(0.5F);
            C1039.m0363(var1, var18, var23 / 2.0F, var25 + 16.0F, 16.0F, -1, true);
            C1039.m1211(var1, var23 / 2.0F - 30.0F, var25 + 28.0F, 60.0F, 2.0F, 1.0F, var20, var21);
            C1039.m0363(var1, f4160, var23 / 2.0F, var25 + 37.0F, 7.0F, -5855570, true);
            C1039.m0792();
            var1.method_51448().popMatrix();
            var25 += var19 * var16 + 4.0F;
         }
      }

      this.f4265 = var23;
      this.f2740 = Math.max(48.0F, var25);
   }

   static {
      f2737 = f4812[0];
      f7780 = f4812[1];
      f7549 = f4812[2];
      f5357 = f4812[3];
      f7655 = f4812[4];
      f3901 = f4812[5];
      f4836 = f4812[6];
      f4384 = f4812[7];
      f0507 = new String[]{f2737, f7780, f7549, f5357, f7655, f3901, f4836, f4384};
      f3110 = f0507[0];
      f2060 = f0507[1];
      f0183 = f0507[2];
      f1964 = f0507[3];
      f2718 = f0507[4];
      f6576 = f0507[5];
      f4160 = f0507[6];
      f7827 = f0507[7];
   }

   // $FF: synthetic method
   private static int m1425(int var0) {
      return var0 ^ 157717969;
   }

   // $FF: synthetic method
   private static int m2465(int var0) {
      return var0 ^ 1103353324;
   }
}
