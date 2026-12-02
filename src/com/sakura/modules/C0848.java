package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.internal.C0447;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_243;

public class C0848 extends C0698 {
   private final C0918 f4341;
   private final C0918 f0415;
   private final C0918 f6510;
   private final C0918 f8460;
   private final C0918 f6277;
   private final C0702 f4111;
   private final List f5306;
   private final Random QkbhxJBLTZaAQYECQdZ;
   // $FF: synthetic field
   private static final String[] f7681;
   // $FF: synthetic field
   private static final String f1799;
   // $FF: synthetic field
   private static final String f7566;
   // $FF: synthetic field
   private static final String f2032;
   // $FF: synthetic field
   private static final String f8263;
   // $FF: synthetic field
   private static final String f6889;
   // $FF: synthetic field
   private static final String f3000;
   // $FF: synthetic field
   private static final String f3188;
   // $FF: synthetic field
   private static final String f5333;
   // $FF: synthetic field
   private static final int f5579 = 1485904531;
   // $FF: synthetic field
   private static final int f2116 = -140940025;
   // $FF: synthetic field
   private static final int f0408 = -866536040;
   // $FF: synthetic field
   private static final String[] f2056 = new String[]{"Clouds", "Soft drifting clouds above you", "Count", "Height", "Size", "Speed", "Opacity", "Color"};
   // $FF: synthetic field
   private static final String f4182;
   // $FF: synthetic field
   private static final String f4459;
   // $FF: synthetic field
   private static final String f5441;
   // $FF: synthetic field
   private static final String f5578;
   // $FF: synthetic field
   private static final String f2860;
   // $FF: synthetic field
   private static final String f6563;
   // $FF: synthetic field
   private static final String f4996;
   // $FF: synthetic field
   private static final String f1453;

   public C0848() {
      super(f1799, f7566, C0418.b, C0574.C);
      this.f4341 = (C0918)this.m1867(new C0918(f2032, (double)40.0F, (double)5.0F, (double)150.0F, (double)5.0F));
      this.f0415 = (C0918)this.m1867(new C0918(f8263, (double)130.0F, (double)100.0F, (double)220.0F, (double)5.0F));
      this.f6510 = (C0918)this.m1867(new C0918(f6889, (double)18.0F, (double)6.0F, (double)40.0F, (double)1.0F));
      this.f8460 = (C0918)this.m1867(new C0918(f3000, (double)1.0F, 0.1, (double)4.0F, 0.1));
      this.f6277 = (C0918)this.m1867(new C0918(f3188, (double)0.5F, 0.05, (double)1.0F, 0.05));
      this.f4111 = (C0702)this.m1867(new C0702(f5333, -1, false));
      this.f5306 = new ArrayList();
      this.QkbhxJBLTZaAQYECQdZ = new Random();
   }

   protected void m0250() {
      this.f5306.clear();
   }

   public void m0925(WorldRenderContext var1, float var2) {
      if (f2862.field_1724 != null) {
         class_243 var3 = new class_243(f2862.field_1724.method_23317(), (double)0.0F, f2862.field_1724.method_23321());
         int var4 = Math.min(this.f4341.m1886(), 150);

         while(this.f5306.size() < var4) {
            com_sakura_ROOT.modules.C0324 var5 = new com_sakura_ROOT.modules.C0324();
            double var6 = this.QkbhxJBLTZaAQYECQdZ.nextDouble() * Math.PI * (double)2.0F;
            double var8 = Math.sqrt(this.QkbhxJBLTZaAQYECQdZ.nextDouble()) * (double)90.0F;
            var5.HbS5HYvLj7BuG = var3.field_1352 + Math.cos(var6) * var8;
            var5.iL76NmCvLwNPbwkuZV9NS = var3.field_1350 + Math.sin(var6) * var8;
            var5.UyuoZiKWMn5acefZT6D = this.QkbhxJBLTZaAQYECQdZ.nextFloat();
            var5.eV3aS4bCHqWshFhvbnzbFPY = 0.6F + this.QkbhxJBLTZaAQYECQdZ.nextFloat() * 0.8F;
            this.f5306.add(var5);
         }

         while(this.f5306.size() > var4) {
            this.f5306.remove(this.f5306.size() - 1);
         }

         float var24 = C0705.m0619();
         float var25 = C0705.m2298();
         double var7 = (Double)this.f8460.m1445() * 1.4;
         double var9 = (double)this.f0415.m2298();
         float var11 = this.f6277.m2298();
         int var12 = this.f4111.m2586(0.0F);

         for(com_sakura_ROOT.modules.C0324 var14 : this.f5306) {
            var14.HbS5HYvLj7BuG += (var7 + Math.sin((double)var25 * 0.2 + (double)(var14.UyuoZiKWMn5acefZT6D * 9.0F)) * (double)0.5F) * (double)var24;
            var14.iL76NmCvLwNPbwkuZV9NS += Math.cos((double)var25 * 0.15 + (double)(var14.UyuoZiKWMn5acefZT6D * 7.0F)) * 0.4 * (double)var24;
            double var15 = var14.HbS5HYvLj7BuG - var3.field_1352;
            double var17 = var14.iL76NmCvLwNPbwkuZV9NS - var3.field_1350;
            double var19 = Math.sqrt(var15 * var15 + var17 * var17);
            if (var19 > (double)110.0F) {
               var14.HbS5HYvLj7BuG = var3.field_1352 - var15 / var19 * (double)100.0F;
               var14.iL76NmCvLwNPbwkuZV9NS = var3.field_1350 - var17 / var19 * (double)100.0F;
            } else {
               float var21 = (float)Math.max((double)0.0F, (double)1.0F - Math.max((double)0.0F, var19 - (double)70.0F) / (double)40.0F);
               float var22 = this.f6510.m2298() * var14.eV3aS4bCHqWshFhvbnzbFPY;
               int var23 = C0067.m0399(var12, var11 * var21);
               C0327.m1911(C0760.m, var14.HbS5HYvLj7BuG, var9 + Math.sin((double)var25 * 0.3 + (double)(var14.UyuoZiKWMn5acefZT6D * 12.0F)) * 0.8, var14.iL76NmCvLwNPbwkuZV9NS, var22, 0.0F, var23, false);
               C0327.m1911(C0760.m, var14.HbS5HYvLj7BuG + (double)var22 * 0.3, var9 + (double)var22 * 0.08, var14.iL76NmCvLwNPbwkuZV9NS + (double)var22 * 0.12, var22 * 0.65F, 0.0F, C0067.m0399(var12, var11 * var21 * 0.8F), false);
            }
         }

      }
   }

   static {
      f4182 = f2056[0];
      f4459 = f2056[1];
      f5441 = f2056[2];
      f5578 = f2056[3];
      f2860 = f2056[4];
      f6563 = f2056[5];
      f4996 = f2056[6];
      f1453 = f2056[7];
      f7681 = new String[]{f4182, f4459, f5441, f5578, f2860, f6563, f4996, f1453};
      f1799 = f7681[0];
      f7566 = f7681[1];
      f2032 = f7681[2];
      f8263 = f7681[3];
      f6889 = f7681[4];
      f3000 = f7681[5];
      f3188 = f7681[6];
      f5333 = f7681[7];
   }

   // $FF: synthetic method
   private static int m0380(int var0) {
      return var0 ^ 1829741647;
   }

   // $FF: synthetic method
   private static int m0297(int var0) {
      return var0 ^ -1420195261;
   }

   // $FF: synthetic method
   private static int m0953(int var0) {
      return var0 ^ 1367702952;
   }
}
