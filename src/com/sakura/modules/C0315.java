package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0138;
import com.sakura.worldutil.C0705;
import com.sakura.internal.C0971;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1657;
import net.minecraft.class_243;

public class C0315 extends C0077 {
   private final C1004 f1687;
   private final C0918 f8207;
   private final C0918 f7519;
   private final C0918 f1375;
   private final C0365 f2763;
   private final C0365 f1810;
   private final C0702 f5976;
   private final C0702 f7476;
   private final List f3180;
   private final Map f6998;
   // $FF: synthetic field
   private static final String[] f4218;
   // $FF: synthetic field
   private static final String f1590;
   // $FF: synthetic field
   private static final String f3089;
   // $FF: synthetic field
   private static final String f4290;
   // $FF: synthetic field
   private static final String f0207;
   // $FF: synthetic field
   private static final String f6421;
   // $FF: synthetic field
   private static final String f6441;
   // $FF: synthetic field
   private static final String f3640;
   // $FF: synthetic field
   private static final String f3697;
   // $FF: synthetic field
   private static final String f5763;
   // $FF: synthetic field
   private static final String f2316;
   // $FF: synthetic field
   private static final String bnvuCJrkdywFweA;
   // $FF: synthetic field
   private static final String f4096;
   // $FF: synthetic field
   private static final String f6849;
   // $FF: synthetic field
   private static final String f8282;
   // $FF: synthetic field
   private static final String f0199;
   // $FF: synthetic field
   private static final String f7541;
   // $FF: synthetic field
   private static final int f7697 = 1126378610;
   // $FF: synthetic field
   private static final int f4378 = -1869772487;
   // $FF: synthetic field
   private static final String[] f7865 = new String[]{"Teleport FX", "Portal effects when teleporting with an ender pearl or command", "Style", "Swirl", "Beam", "Both", "Duration", "s", "Size", "x", "Min Distance", " b", "Self", "Others", "Color", "Second Color"};
   // $FF: synthetic field
   private static final String f4325;
   // $FF: synthetic field
   private static final String f4619;
   // $FF: synthetic field
   private static final String f1205;
   // $FF: synthetic field
   private static final String f6062;
   // $FF: synthetic field
   private static final String f7368;
   // $FF: synthetic field
   private static final String f7227;
   // $FF: synthetic field
   private static final String f0717;
   // $FF: synthetic field
   private static final String f4194;
   // $FF: synthetic field
   private static final String f0338;
   // $FF: synthetic field
   private static final String f4732;
   // $FF: synthetic field
   private static final String f1085;
   // $FF: synthetic field
   private static final String f2044;
   // $FF: synthetic field
   private static final String f1789;
   // $FF: synthetic field
   private static final String f6380;
   // $FF: synthetic field
   private static final String f4138;
   // $FF: synthetic field
   private static final String f6590;

   public C0315() {
      super(f1590, f3089, C0418.a, C0574.y);
      this.f1687 = (C1004)this.m1867(new C1004(f4290, f0207, new String[]{f0207, f6421, f6441}));
      this.f8207 = (C0918)this.m1867(new C0918(f3640, 1.3, 0.4, (double)3.0F, 0.1, f3697));
      this.f7519 = (C0918)this.m1867(new C0918(f5763, (double)1.0F, 0.4, (double)2.5F, 0.05, f2316));
      this.f1375 = (C0918)this.m1867(new C0918(bnvuCJrkdywFweA, (double)4.5F, (double)2.0F, (double)30.0F, (double)0.5F, f4096));
      this.f2763 = (C0365)this.m1867(new C0365(f6849, true));
      this.f1810 = (C0365)this.m1867(new C0365(f8282, true));
      this.f5976 = (C0702)this.m1867(new C0702(f0199, -4608513, true));
      this.f7476 = (C0702)this.m1867(new C0702(f7541, -9447681, false));
      this.f3180 = new ArrayList();
      this.f6998 = new HashMap();
   }

   protected void m0250() {
      this.f3180.clear();
      this.f6998.clear();
   }

   public void m1252() {
      if (f2862.field_1687 != null && f2862.field_1724 != null) {
         HashMap var1 = new HashMap();
         double var2 = (double)this.f1375.m2298();

         for(class_1657 var5 : f2862.field_1687.method_18456()) {
            boolean var6 = var5 == f2862.field_1724;
            if ((!var6 || this.f2763.m0946()) && (var6 || this.f1810.m0946() && !(var5.method_5858(f2862.field_1724) > (double)9216.0F))) {
               class_243 var7 = new class_243(var5.method_23317(), var5.method_23318(), var5.method_23321());
               class_243 var8 = (class_243)this.f6998.get(var5.method_5628());
               var1.put(var5.method_5628(), var7);
               if (var8 != null && !var5.method_5765() && var8.method_1025(var7) > var2 * var2 && var8.method_1025(var7) < (double)262144.0F) {
                  double var9 = C0705.m1166();
                  this.f3180.add(new com_sakura_ROOT.modules.C0047(var8.field_1352, var8.field_1351, var8.field_1350, var5.method_17682(), false, var9));
                  this.f3180.add(new com_sakura_ROOT.modules.C0047(var7.field_1352, var7.field_1351, var7.field_1350, var5.method_17682(), true, var9 + 0.08));
               }
            }
         }

         this.f6998.clear();
         this.f6998.putAll(var1);

         while(this.f3180.size() > 20) {
            this.f3180.remove(0);
         }

      }
   }

   public void m0925(WorldRenderContext var1, float var2) {
      double var3 = C0705.m1166();
      float var5 = this.f8207.m2298();
      float var6 = this.f7519.m2298();
      boolean var7 = !this.f1687.m0707(f6421);
      boolean var8 = !this.f1687.m0707(f0207);
      Iterator var9 = this.f3180.iterator();

      while(var9.hasNext()) {
         com_sakura_ROOT.modules.C0047 var10 = (com_sakura_ROOT.modules.C0047)var9.next();
         float var11 = (float)((var3 - var10.PVMmkXdyhAAK()) / (double)var5);
         if (!(var11 < 0.0F)) {
            if (var11 >= 1.0F) {
               var9.remove();
            } else {
               float var12 = var10.m3208() ? C0138.m0862(Math.min(1.0F, var11 * 2.5F)) : 1.0F - C0138.m3083(var11);
               float var13 = var10.m3208() ? 1.0F - var11 * var11 : 1.0F - var11;
               int var14 = this.f5976.m2586(0.0F);
               int var15 = this.f7476.m2586(0.5F);
               float var16 = (float)var3 * 5.0F * (float)(var10.m3208() ? -1 : 1);
               if (var7) {
                  C0327.m2879(C0760.f, var10.m2293(), var10.m2402() + 0.04, var10.m3112(), 2.6F * var6 * (0.3F + 0.7F * var12), var16, C0067.m0399(var14, var13 * 0.9F), true);
                  C0327.m2879(C0760.a, var10.m2293(), var10.m2402() + 0.03, var10.m3112(), 3.2F * var6 * var12, 0.0F, C0067.m0399(var15, var13 * 0.5F), true);

                  for(int var17 = 0; var17 < 4; ++var17) {
                     float var18 = (float)var17 / 3.0F;
                     double var19 = var10.m2402() + 0.1 + (double)(var18 * var10.m0385()) * 1.1;
                     float var21 = var6 * (0.9F - 0.35F * var18) * (0.25F + 0.75F * var12);
                     int var22 = C0067.m0957(var14, var15, var18);
                     C0327.m0090(var10.m2293(), var19, var10.m3112(), var21, 0.3F * var6, C0067.m0399(var22, var13 * 0.55F), C0760.a, var16 + (float)var17);
                     C0327.m0090(var10.m2293(), var19 + 0.001, var10.m3112(), var21, 0.09F * var6, C0067.m0399(C0067.m0957(var22, -1, 0.5F), var13), C0760.b, var16 + (float)var17);
                  }

                  for(int var29 = 0; var29 < 24; ++var29) {
                     float var31 = (float)var29 / 24.0F;
                     double var32 = (double)var31 * Math.PI * (double)6.0F + (double)var16 * 0.6;
                     float var34 = var6 * 1.3F * (var10.m3208() ? C0138.m0862(var11) : 1.0F - C0138.m0862(var11)) * (0.4F + 0.6F * var31);
                     double var36 = var10.m2402() + (double)(var31 * var10.m0385()) * 1.2;
                     C0327.m1911(C0760.l, var10.m2293() + Math.cos(var32) * (double)var34, var36, var10.m3112() + Math.sin(var32) * (double)var34, 0.16F * var6, (float)var32, C0067.m0399(C0067.m0957(var14, -1, 0.3F), var13 * 0.9F), true);
                  }
               }

               if (var8) {
                  double var30 = 0.45 * (double)var6 * (double)(var10.m3208() ? 1.0F - var11 : var12);
                  double var33 = var10.m2402() + (double)(6.0F * var6);

                  for(int var35 = 0; var35 < 2; ++var35) {
                     double var37 = (double)var35 * Math.PI / (double)2.0F + var3;
                     double var24 = Math.cos(var37) * var30;
                     double var26 = Math.sin(var37) * var30;
                     int var28 = C0067.m0399(var14, var13 * 0.9F);
                     C0327.m0029(var10.m2293() - var24, var10.m2402(), var10.m3112() - var26, var28, var10.m2293() + var24, var10.m2402(), var10.m3112() + var26, var28, var10.m2293() + var24, var33, var10.m3112() + var26, C0067.m2644(var15, 0), var10.m2293() - var24, var33, var10.m3112() - var26, C0067.m2644(var15, 0), true);
                  }
               }
            }
         }
      }

   }

   static {
      f4325 = f7865[0];
      f4619 = f7865[1];
      f1205 = f7865[2];
      f6062 = f7865[3];
      f7368 = f7865[4];
      f7227 = f7865[5];
      f0717 = f7865[6];
      f4194 = f7865[7];
      f0338 = f7865[8];
      f4732 = f7865[9];
      f1085 = f7865[10];
      f2044 = f7865[11];
      f1789 = f7865[12];
      f6380 = f7865[13];
      f4138 = f7865[14];
      f6590 = f7865[15];
      f4218 = new String[]{f4325, f4619, f1205, f6062, f7368, f7227, f0717, f4194, f0338, f4732, f1085, f2044, f1789, f6380, f4138, f6590};
      f1590 = f4218[0];
      f3089 = f4218[1];
      f4290 = f4218[2];
      f0207 = f4218[3];
      f6421 = f4218[4];
      f6441 = f4218[5];
      f3640 = f4218[6];
      f3697 = f4218[7];
      f5763 = f4218[8];
      f2316 = f4218[9];
      bnvuCJrkdywFweA = f4218[10];
      f4096 = f4218[11];
      f6849 = f4218[12];
      f8282 = f4218[13];
      f0199 = f4218[14];
      f7541 = f4218[15];
   }

   // $FF: synthetic method
   private static int m1280(int var0) {
      return var0 ^ -1235396270;
   }

   // $FF: synthetic method
   private static int m2015(int var0) {
      return var0 ^ 530485965;
   }
}
