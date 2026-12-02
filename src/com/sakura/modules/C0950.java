package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.internal.C0069;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1657;

public class C0950 extends C0646 {
   private final C1004 f0192;
   private final C0918 f4173;
   private final C0918 f0918;
   private final C0918 f3310;
   private final C0365 f6327;
   private final C0365 f5463;
   private final C0702 f5824;
   private final Deque f2486;
   private final Map f3417;
   // $FF: synthetic field
   private static final String[] f0030;
   // $FF: synthetic field
   private static final String f3607;
   // $FF: synthetic field
   private static final String f6057;
   // $FF: synthetic field
   private static final String f4893;
   // $FF: synthetic field
   private static final String f4306;
   // $FF: synthetic field
   private static final String f4708;
   // $FF: synthetic field
   private static final String f4638;
   // $FF: synthetic field
   private static final String f2160;
   // $FF: synthetic field
   private static final String f7885;
   // $FF: synthetic field
   private static final String f2340;
   // $FF: synthetic field
   private static final String f3753;
   // $FF: synthetic field
   private static final String f4426;
   // $FF: synthetic field
   private static final String f0351;
   // $FF: synthetic field
   private static final String f1748;
   // $FF: synthetic field
   private static final String f1466;
   // $FF: synthetic field
   private static final String f4981;
   // $FF: synthetic field
   private static final int f0086 = -107764968;
   // $FF: synthetic field
   private static final String[] f4852 = new String[]{"Footsteps", "Glowing footprints on the ground", "Style", "Prints", "Dots", "Stars", "Hearts", "Petals", "Size", "Spacing", "Lifetime", "s", "Other Players", "Glow", "Color"};
   // $FF: synthetic field
   private static final String f7105;
   // $FF: synthetic field
   private static final String f5392;
   // $FF: synthetic field
   private static final String f5138;
   // $FF: synthetic field
   private static final String f6771;
   // $FF: synthetic field
   private static final String f3162;
   // $FF: synthetic field
   private static final String f3698;
   // $FF: synthetic field
   private static final String f5956;
   // $FF: synthetic field
   private static final String f3938;
   // $FF: synthetic field
   private static final String f3353;
   // $FF: synthetic field
   private static final String f5147;
   // $FF: synthetic field
   private static final String f2285;
   // $FF: synthetic field
   private static final String f0434;
   // $FF: synthetic field
   private static final String f7360;
   // $FF: synthetic field
   private static final String f5817;
   // $FF: synthetic field
   private static final String f0707;

   public C0950() {
      super(f3607, f6057, C0418.a, C0574.z);
      this.f0192 = (C1004)this.m1867(new C1004(f4893, f4306, new String[]{f4306, f4708, f4638, f2160, f7885}));
      this.f4173 = (C0918)this.m1867(new C0918(f2340, 0.4, 0.1, 1.2, 0.01));
      this.f0918 = (C0918)this.m1867(new C0918(f3753, 0.6, (double)0.25F, (double)1.5F, 0.05));
      this.f3310 = (C0918)this.m1867(new C0918(f4426, (double)3.5F, (double)0.5F, (double)10.0F, (double)0.5F, f0351));
      this.f6327 = (C0365)this.m1867(new C0365(f1748, false));
      this.f5463 = (C0365)this.m1867(new C0365(f1466, true));
      this.f5824 = (C0702)this.m1867(new C0702(f4981, -4608513, true));
      this.f2486 = new ArrayDeque();
      this.f3417 = new HashMap();
   }

   public String m1624() {
      return (String)this.f0192.m1445();
   }

   protected void m0250() {
      this.f2486.clear();
      this.f3417.clear();
   }

   public void m1252() {
      if (f2862.field_1687 != null && f2862.field_1724 != null) {
         for(class_1657 var2 : f2862.field_1687.method_18456()) {
            if (var2 == f2862.field_1724 || this.f6327.m0946() && !(var2.method_5858(f2862.field_1724) > (double)2304.0F)) {
               com_sakura_ROOT.modules.C0460 var3 = (com_sakura_ROOT.modules.C0460)this.f3417.computeIfAbsent(var2.method_5628(), (var1) -> {
                  com_sakura_ROOT.modules.C0460 var2x = new com_sakura_ROOT.modules.C0460();
                  var2x.TwBe9sT9Jp82fh5nktGHj = var2.method_23317();
                  var2x.YoCL9v6XUeaHQ47btFWKyrm = var2.method_23321();
                  return var2x;
               });
               if (var2.method_24828() && !var2.method_7325() && !var2.method_5767() && !var2.method_5799()) {
                  double var4 = var2.method_23317() - var3.TwBe9sT9Jp82fh5nktGHj;
                  double var6 = var2.method_23321() - var3.YoCL9v6XUeaHQ47btFWKyrm;
                  double var8 = Math.sqrt(var4 * var4 + var6 * var6);
                  if (!(var8 < (double)this.f0918.m2298())) {
                     if (var8 > (double)4.0F) {
                        var3.TwBe9sT9Jp82fh5nktGHj = var2.method_23317();
                        var3.YoCL9v6XUeaHQ47btFWKyrm = var2.method_23321();
                     } else {
                        double var10 = var4 / var8;
                        double var12 = var6 / var8;
                        float var14 = (float)Math.atan2(var10, -var12);
                        double var15 = (double)(var3.SiSs5BcWVV8ApJ ? 1 : -1) * 0.14 * (double)this.f4173.m2298() / 0.4;
                        var3.SiSs5BcWVV8ApJ = !var3.SiSs5BcWVV8ApJ;
                        this.f2486.addLast(new com_sakura_ROOT.modules.C0765(var2.method_23317() - var12 * var15, var2.method_23318() + 0.015, var2.method_23321() + var10 * var15, var14, C0705.m1166(), (float)(C0705.m1166() * 0.15 % (double)1.0F)));
                        var3.TwBe9sT9Jp82fh5nktGHj = var2.method_23317();
                        var3.YoCL9v6XUeaHQ47btFWKyrm = var2.method_23321();
                     }
                  }
               } else {
                  var3.TwBe9sT9Jp82fh5nktGHj = var2.method_23317();
                  var3.YoCL9v6XUeaHQ47btFWKyrm = var2.method_23321();
               }
            }
         }

         int var17 = Math.min(600, C0834.m2285());

         while(this.f2486.size() > var17) {
            this.f2486.pollFirst();
         }

         if (this.f3417.size() > 128) {
            this.f3417.clear();
         }

      }
   }

   private C0760 m0932() {
      String var1 = (String)this.f0192.m1445();
      byte var2 = -1;
      switch (var1.hashCode()) {
         case -2137389811:
            if (var1.equals(f2160)) {
               var2 = 2;
            }
            break;
         case -1907807159:
            if (var1.equals(f7885)) {
               var2 = 3;
            }
            break;
         case 2136170:
            if (var1.equals(f4708)) {
               var2 = 0;
            }
            break;
         case 80204865:
            if (var1.equals(f4638)) {
               var2 = 1;
            }
      }

      C0760 var10000;
      switch (var2) {
         case 0 -> var10000 = C0760.b;
         case 1 -> var10000 = C0760.c;
         case 2 -> var10000 = C0760.d;
         case 3 -> var10000 = C0760.h;
         default -> var10000 = C0760.r;
      }

      return var10000;
   }

   public void m0925(WorldRenderContext var1, float var2) {
      double var3 = C0705.m1166();
      float var5 = this.f3310.m2298();
      C0760 var6 = this.m0932();
      boolean var7 = var6 == C0760.r;
      float var8 = this.f4173.m2298() * (var7 ? 1.0F : 0.6F);
      boolean var9 = this.f5463.m0946() && C0834.m1358();
      Iterator var10 = this.f2486.iterator();

      while(var10.hasNext()) {
         com_sakura_ROOT.modules.C0765 var11 = (com_sakura_ROOT.modules.C0765)var10.next();
         float var12 = (float)((var3 - var11.m0797()) / (double)var5);
         if (var12 >= 1.0F) {
            var10.remove();
         } else {
            float var13 = Math.min(1.0F, var12 / 0.05F) * (1.0F - var12 * var12);
            int var14 = this.f5824.m2586(var11.m0638());
            if (var9) {
               C0327.m2879(C0760.a, var11.m2293(), var11.m2402() - 0.002, var11.m3112(), var8 * 1.8F, 0.0F, C0067.m0399(var14, var13 * 0.3F), true);
            }

            C0327.m2879(var6, var11.m2293(), var11.m2402(), var11.m3112(), var8, var11.m0385(), C0067.m0399(C0067.m0957(var14, -1, 0.25F), var13 * 0.85F), true);
         }
      }

   }

   static {
      f7105 = f4852[0];
      f5392 = f4852[1];
      f5138 = f4852[2];
      f6771 = f4852[3];
      f3162 = f4852[4];
      f3698 = f4852[5];
      f5956 = f4852[6];
      f3938 = f4852[7];
      f3353 = f4852[8];
      f5147 = f4852[9];
      f2285 = f4852[10];
      f0434 = f4852[11];
      f7360 = f4852[12];
      f5817 = f4852[13];
      f0707 = f4852[14];
      f0030 = new String[]{f7105, f5392, f5138, f6771, f3162, f3698, f5956, f3938, f3353, f5147, f2285, f0434, f7360, f5817, f0707};
      f3607 = f0030[0];
      f6057 = f0030[1];
      f4893 = f0030[2];
      f4306 = f0030[3];
      f4708 = f0030[4];
      f4638 = f0030[5];
      f2160 = f0030[6];
      f7885 = f0030[7];
      f2340 = f0030[8];
      f3753 = f0030[9];
      f4426 = f0030[10];
      f0351 = f0030[11];
      f1748 = f0030[12];
      f1466 = f0030[13];
      f4981 = f0030[14];
   }

   // $FF: synthetic method
   private static int m0655(int var0) {
      return var0 ^ -991755530;
   }
}
