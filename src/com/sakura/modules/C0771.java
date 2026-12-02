package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0138;
import com.sakura.worldutil.C0705;
import com.sakura.internal.C0016;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.events.Events;
import com.sakura.render.C0574;
import com.sakura.shaders.C1039;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_332;
import net.minecraft.class_3414;
import net.minecraft.class_3417;

public class C0771 extends C0725 {
   private final C0918 f2014;
   private final C0365 f4828;
   private final C0365 f1548;
   private final List f6677;
   // $FF: synthetic field
   private static final String[] f4532;
   // $FF: synthetic field
   private static final String f6746;
   // $FF: synthetic field
   private static final String f6378;
   // $FF: synthetic field
   private static final String f5722;
   // $FF: synthetic field
   private static final String f8463;
   // $FF: synthetic field
   private static final String f3660;
   // $FF: synthetic field
   private static final String f3548;
   // $FF: synthetic field
   private static final String f0828;
   // $FF: synthetic field
   private static final String f3144;
   // $FF: synthetic field
   private static final String f8373;
   // $FF: synthetic field
   private static final String f3709;
   // $FF: synthetic field
   private static final int f2063 = 663060542;
   // $FF: synthetic field
   private static final int f0721 = -1666791152;
   // $FF: synthetic field
   private static final String[] f2602 = C0016.m1281("K6xTXOT49RU3tMxQf9pdxBts7sV9UdskWg5jVq61Tz4bZ2GDInm4quLGAazB1gVLsQD0TfBa7Rdz6J9gPBKOqC6xddP4l0wARIg8FNWMRZztNEvAebxSPZCYEmTheajbtlzhjjOiN73ZmFzYsbHQq4eM3b6E4KxjjLV3vbdBqxeOpkqM8kjN6zjsybdp6wc6QhXODD2MvgZeo3qC2N4Rg4En0icdvUBUuZppsqpB4QMV3zBQfWaUN9wVxK2LKojr1W7dOS2Eq0lqm+U0l8PZ8nseUJBfrss6WcOzvHel8QRt6bLIF870BErsQa6OQtOCvdfCiTFY7H75pSeMIS4tnNoW5Um4U5t/NTs5KI2U/savm4uZow16sVdddoUPSw==");
   // $FF: synthetic field
   private static final String f7877;
   // $FF: synthetic field
   private static final String f2297;
   // $FF: synthetic field
   private static final String f0313;
   // $FF: synthetic field
   private static final String f8364;
   // $FF: synthetic field
   private static final String f7567;
   // $FF: synthetic field
   private static final String f4865;
   // $FF: synthetic field
   private static final String f7065;
   // $FF: synthetic field
   private static final String f2733;
   // $FF: synthetic field
   private static final String f6768;
   // $FF: synthetic field
   private static final String f7850;

   public C0771() {
      super(f6746, f6378, C0574.m, 0.5F, 0.3F);
      this.f2014 = (C0918)this.m1867(new C0918(f5722, 2.2, (double)0.5F, (double)6.0F, 0.1, f8463));
      this.f4828 = (C0365)this.m1867(new C0365(f3660, true));
      this.f1548 = (C0365)this.m1867(new C0365(f3548, false));
      this.f6677 = new ArrayList();
   }

   public void m1543(C0985 var1) {
      if (var1 != this) {
         com_sakura_ROOT.modules.C0119 var2 = new com_sakura_ROOT.modules.C0119();
         var2.FUoNAo546V2shzo = var1.m2433();
         var2.dW89FTWdxiAhhiC5ihFGm79 = this.f4828.m0946() ? var1.m1624() : null;
         var2.Frywaj4FTxhMrGi9 = var1.m1868();
         var2.UQMrpmjUCfydTSpF7ui9cAU2 = C0705.m1166();
         this.f6677.add(var2);

         while(this.f6677.size() > 6) {
            this.f6677.remove(0);
         }

         if (this.f1548.m0946() && f2862.field_1724 != null) {
            f2862.field_1724.method_5783((class_3414)class_3417.field_15015.comp_349(), 0.5F, 1.6F);
         }

      }
   }

   protected void m1208(class_332 var1, float var2, boolean var3) {
      double var4 = C0705.m1166();
      float var6 = 17.0F;
      float var7 = 90.0F;
      float var8 = 0.0F;
      Iterator var9 = this.f6677.iterator();
      ArrayList var10 = new ArrayList();

      while(var9.hasNext()) {
         com_sakura_ROOT.modules.C0119 var11 = (com_sakura_ROOT.modules.C0119)var9.next();
         boolean var12 = var4 - var11.UQMrpmjUCfydTSpF7ui9cAU2 < (Double)this.f2014.m1445();
         float var13 = var11.f7750.m0264(var12 ? 1.0F : 0.0F);
         if (!var12 && var13 < 0.02F) {
            var9.remove();
         } else {
            var10.add(var11);
         }
      }

      if (var10.isEmpty() && var3) {
         this.m0016(var1, f0828, f3144, true, 1.0F, 0.0F, 0.0F);
         this.f4265 = Math.max(var7, this.m0906(f0828, f3144, true));
         this.f2740 = var6;
      } else {
         for(com_sakura_ROOT.modules.C0119 var18 : var10) {
            var7 = Math.max(var7, this.m0906(var18.FUoNAo546V2shzo, var18.dW89FTWdxiAhhiC5ihFGm79, var18.Frywaj4FTxhMrGi9));
         }

         for(com_sakura_ROOT.modules.C0119 var19 : var10) {
            float var20 = var19.f7750.m2568();
            float var14 = var19.f5989.m0264(var8);
            float var15 = this.m0906(var19.FUoNAo546V2shzo, var19.dW89FTWdxiAhhiC5ihFGm79, var19.Frywaj4FTxhMrGi9);
            this.m0016(var1, var19.FUoNAo546V2shzo, var19.dW89FTWdxiAhhiC5ihFGm79, var19.Frywaj4FTxhMrGi9, var20, (var7 - var15) / 2.0F, var14);
            var8 += var6 * var20;
         }

         this.f4265 = var7;
         this.f2740 = Math.max(var6, var8);
      }
   }

   private float m0906(String var1, String var2, boolean var3) {
      float var4 = C1039.m2190(var3 ? f8373 : f3709, 7.0F, true) + C1039.m2190(var1, 7.0F, false) + 30.0F;
      if (var2 != null) {
         var4 += C1039.m2190(var2, 7.0F, false) + 3.0F;
      }

      return var4;
   }

   private void m0016(class_332 var1, String var2, String var3, boolean var4, float var5, float var6, float var7) {
      C1039.f0049 = var5 * this.m1293();
      float var8 = this.m0906(var2, var3, var4);
      float var9 = (1.0F - C0138.m0862(var5)) * 8.0F;
      float var10 = 15.0F;
      m1758(var1, var6, var7 - var9, var8, var10);
      int var11 = var4 ? Events.m1148().m0222() : -38022;
      C1039.m1461(var1, var6 + 9.0F, var7 - var9 + var10 / 2.0F, 4.5F, C0067.m2644(var11, 56));
      C1039.m3243(var1, var4 ? C0574.m : C0574.n, var6 + 6.0F, var7 - var9 + var10 / 2.0F - 3.0F, 6.0F, var11);
      String var12 = var4 ? f8373 : f3709;
      float var13 = C1039.m0299(var1, var12, var6 + 17.0F, var7 - var9 + var10 / 2.0F, 7.0F, var11, true);
      float var14 = C1039.m0299(var1, var2, var6 + 20.0F + var13, var7 - var9 + var10 / 2.0F, 7.0F, -1, false);
      if (var3 != null) {
         C1039.m0299(var1, var3, var6 + 23.0F + var13 + var14, var7 - var9 + var10 / 2.0F, 7.0F, -9803150, false);
      }

      C1039.f0049 = 1.0F;
   }

   static {
      f7877 = f2602[0];
      f2297 = f2602[1];
      f0313 = f2602[2];
      f8364 = f2602[3];
      f7567 = f2602[4];
      f4865 = f2602[5];
      f7065 = f2602[6];
      f2733 = f2602[7];
      f6768 = f2602[8];
      f7850 = f2602[9];
      f4532 = new String[]{f7877, f2297, f0313, f8364, f7567, f4865, f7065, f2733, f6768, f7850};
      f6746 = f4532[0];
      f6378 = f4532[1];
      f5722 = f4532[2];
      f8463 = f4532[3];
      f3660 = f4532[4];
      f3548 = f4532[5];
      f0828 = f4532[6];
      f3144 = f4532[7];
      f8373 = f4532[8];
      f3709 = f4532[9];
   }

   // $FF: synthetic method
   private static int m1183(int var0) {
      return var0 ^ 2062413258;
   }

   // $FF: synthetic method
   private static int m0325(int var0) {
      return var0 ^ 1877964670;
   }
}
