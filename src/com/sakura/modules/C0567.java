package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.worldutil.C0819;
import com.sakura.internal.C0052;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.render.C0327;
import com.sakura.render.C0354;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3620;
import org.joml.Quaternionf;

public class C0567 extends C0394 {
   private final C1004 f2461;
   private final C1004 f0659;
   private final C0918 f7345;
   private final C0918 f4236;
   private final C0918 f2792;
   private final C0918 f5024;
   private final C0365 f1753;
   private final C0365 f8153;
   private final C0702 f7529;
   private final List f6932;
   private final List f0125;
   private final Random f0718;
   // $FF: synthetic field
   private static final String[] f0039;
   // $FF: synthetic field
   private static final String f2601;
   // $FF: synthetic field
   private static final String f5218;
   // $FF: synthetic field
   private static final String f0698;
   // $FF: synthetic field
   private static final String f6490;
   // $FF: synthetic field
   private static final String f4744;
   // $FF: synthetic field
   private static final String f5220;
   // $FF: synthetic field
   private static final String f3688;
   // $FF: synthetic field
   private static final String f6443;
   // $FF: synthetic field
   private static final String f0845;
   // $FF: synthetic field
   private static final String f7384;
   // $FF: synthetic field
   private static final String f2907;
   // $FF: synthetic field
   private static final String f2058;
   // $FF: synthetic field
   private static final String f1025;
   // $FF: synthetic field
   private static final String f7745;
   // $FF: synthetic field
   private static final String f0143;
   // $FF: synthetic field
   private static final String f2074;
   // $FF: synthetic field
   private static final String f0023;
   // $FF: synthetic field
   private static final int f3652 = -1155465338;
   // $FF: synthetic field
   private static final int f3928 = 2012726525;
   // $FF: synthetic field
   private static final String[] f0907 = C0052.m1345("NegvfAjpGGodjOERuylaHyuAdIxWZ6G9xiPw2Nnf084AIvseV/Hpi0zT5xQ9OQmbH8JB5O1WJ6eZoMVL+b2KnC9ngDIavVrjT6Ko3RW+Hlra/w9Qc6lODDO3xZzomgdahvh286x+jkhPmyrDNj5lRHSLoSUIbdqioIL4oTRPDXDhqcr+x4XRfkBx/It8fdEipwIoNQxiKnCgIJVfKUYaAPoUco5chqceTWCC/vLAQL7FciBjQ1tCIIP6fKz6Pug+6zSGxOD0M77nmSGZr0FHd27Va0xW44lUxlSL5HZmuQcjSBPV+bjzEpoydIeWrJgtQBBedGqsBzjng/i3ryHwvCv8yBt+329JC+rmjfoHKcjHvui00sreqxqYdA0oqK+dYZfmyBxEwZSojrHQKjv7Nl4SZvPr/QilZ5720zsYrhnc0Mo3ZsX18kcOLBEayJNz/SNufdzPhFEYBTeufdTyci4nm1DDsjuGqtKH/YOjdYq0kq2cLGVtAdCO4kAIm/Yv");
   // $FF: synthetic field
   private static final String f0909;
   // $FF: synthetic field
   private static final String f6120;
   // $FF: synthetic field
   private static final String f4510;
   // $FF: synthetic field
   private static final String f4903;
   // $FF: synthetic field
   private static final String f0309;
   // $FF: synthetic field
   private static final String f4997;
   // $FF: synthetic field
   private static final String f7083;
   // $FF: synthetic field
   private static final String f2793;
   // $FF: synthetic field
   private static final String f1349;
   // $FF: synthetic field
   private static final String f8065;
   // $FF: synthetic field
   private static final String f6967;
   // $FF: synthetic field
   private static final String f5324;
   // $FF: synthetic field
   private static final String f6540;
   // $FF: synthetic field
   private static final String f6886;
   // $FF: synthetic field
   private static final String f4608;
   // $FF: synthetic field
   private static final String f3505;
   // $FF: synthetic field
   private static final String f3898;

   public C0567() {
      super(f2601, f5218, C0418.a, C0574.x);
      this.f2461 = (C1004)this.m1867(new C1004(f0698, f6490, new String[]{f6490, f4744, f5220}));
      this.f0659 = (C1004)this.m1867(new C1004(f3688, f6443, new String[]{f6443, f0845}));
      this.f7345 = (C0918)this.m1867(new C0918(f7384, (double)12.0F, (double)2.0F, (double)40.0F, (double)1.0F));
      this.f4236 = (C0918)this.m1867(new C0918(f2907, 0.2, 0.05, 0.6, 0.01));
      this.f2792 = (C0918)this.m1867(new C0918(f2058, (double)1.0F, 0.3, (double)3.0F, 0.1, f1025));
      this.f5024 = (C0918)this.m1867(new C0918(f7745, 0.6, (double)0.0F, (double)3.0F, 0.05));
      this.f1753 = (C0365)this.m1867(new C0365(f0143, true));
      this.f8153 = (C0365)this.m1867(new C0365(f2074, true));
      this.f7529 = (C0702)this.m1867(new C0702(f0023, -4608513, true));
      this.f6932 = new ArrayList();
      this.f0125 = new ArrayList();
      this.f0718 = new Random();
   }

   protected void m0250() {
      this.f6932.clear();
      this.f0125.clear();
   }

   public void m0208(class_2338 var1, class_2680 var2) {
      if (this.m1868() && f2862.field_1687 != null) {
         int var3 = this.f7529.m2586(this.f0718.nextFloat());
         if (this.f0659.m0707(f6443) && !C0819.m0946()) {
            class_3620 var4 = var2.method_26205(f2862.field_1687, var1);
            if (var4 != null && var4.field_16011 != 0) {
               var3 = C0067.m1330(-16777216 | var4.field_16011, 0.15F);
            }
         }

         if (this.f1753.m0946()) {
            this.f0125.add(new com_sakura_ROOT.modules.C0200(var1.method_10062(), var3, C0705.m1166()));
         }

         for(int var12 = 0; var12 < this.f7345.m1886(); ++var12) {
            com_sakura_ROOT.modules.C0196 var5 = new com_sakura_ROOT.modules.C0196();
            var5.Tn5jtN4g3jYPAnRhEeSP = this.f2461.m0707(f6490) || this.f2461.m0707(f5220) && var12 % 2 == 0;
            var5.f5660 = var12 % 3 == 0 ? C0760.c : C0760.l;
            var5.f2710 = (double)var1.method_10263() + (double)0.5F + (this.f0718.nextDouble() - (double)0.5F) * 0.7;
            var5.f1535 = (double)var1.method_10264() + (double)0.5F + (this.f0718.nextDouble() - (double)0.5F) * 0.7;
            var5.f4039 = (double)var1.method_10260() + (double)0.5F + (this.f0718.nextDouble() - (double)0.5F) * 0.7;
            double var6 = var5.f2710 - ((double)var1.method_10263() + (double)0.5F);
            double var8 = var5.f4039 - ((double)var1.method_10260() + (double)0.5F);
            double var10 = (double)1.5F + this.f0718.nextDouble() * (double)2.5F;
            var5.f5211 = var6 * var10 * 2.2 + (this.f0718.nextDouble() - (double)0.5F);
            var5.f4740 = var8 * var10 * 2.2 + (this.f0718.nextDouble() - (double)0.5F);
            var5.f0528 = (double)1.5F + this.f0718.nextDouble() * (double)2.5F;
            var5.f3370 = this.f2792.m2298() * (0.7F + this.f0718.nextFloat() * 0.6F);
            var5.f8113 = this.f4236.m2298() * (0.5F + this.f0718.nextFloat() * 0.9F);
            var5.f6615 = this.f0718.nextFloat() * 6.28F;
            var5.f0231 = (this.f0718.nextFloat() - 0.5F) * 12.0F;
            var5.f4949 = this.f0718.nextFloat();
            var5.WCyRGuZyxz8yuUds = this.f0659.m0707(f6443) && !C0819.m0946() ? C0067.m0957(var3, -1, this.f0718.nextFloat() * 0.3F) : 0;
            var5.f4399.set(this.f0718.nextFloat() - 0.5F, this.f0718.nextFloat() - 0.5F, this.f0718.nextFloat() - 0.5F).normalize();
            this.f6932.add(var5);
         }

         while(this.f6932.size() > C0834.m2285()) {
            this.f6932.remove(0);
         }

      }
   }

   public void m0925(WorldRenderContext var1, float var2) {
      float var3 = C0705.m0619();
      boolean var4 = this.f8153.m0946() && C0834.m1358();
      double var5 = C0705.m1166();
      Iterator var7 = this.f0125.iterator();

      while(var7.hasNext()) {
         com_sakura_ROOT.modules.C0200 var8 = (com_sakura_ROOT.modules.C0200)var7.next();
         float var9 = (float)((var5 - var8.m3112()) / (double)0.5F);
         if (var9 >= 1.0F) {
            var7.remove();
         } else {
            float var10 = 1.0F - var9;
            double var11 = 0.02 + (double)var9 * 0.12;
            class_2338 var13 = var8.m1663();
            int var14 = var8.m0222();
            C0327.m2820((double)var13.method_10263() - var11, (double)var13.method_10264() - var11, (double)var13.method_10260() - var11, (double)(var13.method_10263() + 1) + var11, (double)(var13.method_10264() + 1) + var11, (double)(var13.method_10260() + 1) + var11, C0067.m0399(var14, var10 * 0.18F), C0067.m0399(var14, var10 * 0.12F), C0067.m0399(C0067.m0957(var14, -1, 0.4F), var10), 0.03F);
         }
      }

      Quaternionf var15 = new Quaternionf();
      Iterator var16 = this.f6932.iterator();

      while(var16.hasNext()) {
         com_sakura_ROOT.modules.C0196 var17 = (com_sakura_ROOT.modules.C0196)var16.next();
         if (!var17.m0657(var3, this.f5024.m2298() * 9.8F * 0.5F, true)) {
            var16.remove();
         } else {
            float var18 = var17.m2568();
            int var12 = var17.WCyRGuZyxz8yuUds != 0 ? var17.WCyRGuZyxz8yuUds : this.f7529.m2586(var17.f4949);
            if (var17.Tn5jtN4g3jYPAnRhEeSP) {
               var15.identity().rotateAxis(var17.f6615, var17.f4399);
               if (var4) {
                  C0327.m1911(C0760.a, var17.f2710, var17.f1535, var17.f4039, var17.f8113 * 2.4F, 0.0F, C0067.m0399(var12, var18 * 0.28F), true);
               }

               C0327.BNTrkfYYJnCJ(C0354.a, var17.f2710, var17.f1535, var17.f4039, var17.f8113, var15, C0067.m0399(var12, var18 * 0.35F), C0067.m0399(C0067.m0957(var12, -1, 0.45F), var18), Math.max(0.02F, var17.f8113 * 0.12F));
            } else {
               if (var4) {
                  C0327.m1911(C0760.a, var17.f2710, var17.f1535, var17.f4039, var17.f8113 * 2.2F, 0.0F, C0067.m0399(var12, var18 * 0.35F), true);
               }

               C0327.m1911(var17.f5660, var17.f2710, var17.f1535, var17.f4039, var17.f8113, var17.f6615, C0067.m0399(var12, var18), true);
            }
         }
      }

   }

   static {
      f0909 = f0907[0];
      f6120 = f0907[1];
      f4510 = f0907[2];
      f4903 = f0907[3];
      f0309 = f0907[4];
      f4997 = f0907[5];
      f7083 = f0907[6];
      f2793 = f0907[7];
      f1349 = f0907[8];
      f8065 = f0907[9];
      f6967 = f0907[10];
      f5324 = f0907[11];
      f6540 = f0907[12];
      f6886 = f0907[13];
      f4608 = f0907[14];
      f3505 = f0907[15];
      f3898 = f0907[16];
      f0039 = new String[]{f0909, f6120, f4510, f4903, f0309, f4997, f7083, f2793, f1349, f8065, f6967, f5324, f6540, f6886, f4608, f3505, f3898};
      f2601 = f0039[0];
      f5218 = f0039[1];
      f0698 = f0039[2];
      f6490 = f0039[3];
      f4744 = f0039[4];
      f5220 = f0039[5];
      f3688 = f0039[6];
      f6443 = f0039[7];
      f0845 = f0039[8];
      f7384 = f0039[9];
      f2907 = f0039[10];
      f2058 = f0039[11];
      f1025 = f0039[12];
      f7745 = f0039[13];
      f0143 = f0039[14];
      f2074 = f0039[15];
      f0023 = f0039[16];
   }

   // $FF: synthetic method
   private static int m1225(int var0) {
      return var0 ^ 1007763648;
   }

   // $FF: synthetic method
   private static int m2599(int var0) {
      return var0 ^ 565924006;
   }
}
