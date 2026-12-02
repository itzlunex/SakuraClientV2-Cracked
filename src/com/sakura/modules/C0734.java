package com.sakura.modules;

import com.sakura.internal.C0033;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import com.sakura.shaders.C1039;
import net.minecraft.class_332;

public class C0734 extends C0634 {
   private final C1004 f4464;
   private final C0918 f4648;
   private final C0918 f7500;
   private final C0918 f8417;
   private final C0365 f7786;
   private final C0365 f7878;
   private final C0702 f3420;
   // $FF: synthetic field
   private static final String[] f5214;
   // $FF: synthetic field
   private static final String f7013;
   // $FF: synthetic field
   private static final String f8268;
   // $FF: synthetic field
   private static final String f1015;
   // $FF: synthetic field
   private static final String f7723;
   // $FF: synthetic field
   private static final String f1142;
   // $FF: synthetic field
   private static final String f4709;
   // $FF: synthetic field
   private static final String iqcMZZGGUeUm;
   // $FF: synthetic field
   private static final String f8305;
   // $FF: synthetic field
   private static final String f5221;
   // $FF: synthetic field
   private static final String f0910;
   // $FF: synthetic field
   private static final String f7010;
   // $FF: synthetic field
   private static final String f1137;
   // $FF: synthetic field
   private static final int f6442 = -829835788;
   // $FF: synthetic field
   private static final String[] f3378 = new String[]{"Crosshair", "A custom crosshair at the center of the screen", "Style", "Cross", "Dot", "Circle", "Size", "Gap", "Thickness", "Center Dot", "Outline", "Color"};
   // $FF: synthetic field
   private static final String f7337;
   // $FF: synthetic field
   private static final String f8395;
   // $FF: synthetic field
   private static final String f6876;
   // $FF: synthetic field
   private static final String f6578;
   // $FF: synthetic field
   private static final String f0261;
   // $FF: synthetic field
   private static final String f0397;
   // $FF: synthetic field
   private static final String f7792;
   // $FF: synthetic field
   private static final String f0512;
   // $FF: synthetic field
   private static final String f6430;
   // $FF: synthetic field
   private static final String f8033;
   // $FF: synthetic field
   private static final String f0386;
   // $FF: synthetic field
   private static final String f4370;

   public C0734() {
      super(f7013, f8268, C0418.d, C0574.f);
      this.f4464 = (C1004)this.m1867(new C1004(f1015, f7723, new String[]{f7723, f1142, f4709}));
      this.f4648 = (C0918)this.m1867(new C0918(iqcMZZGGUeUm, (double)6.0F, (double)2.0F, (double)16.0F, (double)0.5F));
      this.f7500 = (C0918)this.m1867(new C0918(f8305, (double)3.0F, (double)0.0F, (double)10.0F, (double)0.5F));
      this.f8417 = (C0918)this.m1867(new C0918(f5221, (double)2.0F, (double)1.0F, (double)5.0F, (double)0.5F));
      this.f7786 = (C0365)this.m1867(new C0365(f0910, true));
      this.f7878 = (C0365)this.m1867(new C0365(f7010, true));
      this.f3420 = (C0702)this.m1867(new C0702(f1137, -1, false));
   }

   public boolean m1451() {
      return this.m1868() && !C0302.m1451();
   }

   public boolean m1649() {
      return false;
   }

   public String m1624() {
      return (String)this.f4464.m1445();
   }

   public void m1804(class_332 var1, float var2) {
      if (f2862.field_1724 != null && !f2862.field_1724.method_7325() && f2862.field_1690.method_31044().method_31034()) {
         if (!f2862.field_1705.method_53531().method_53536()) {
            float var3 = (float)f2862.method_22683().method_4486() / 2.0F;
            float var4 = (float)f2862.method_22683().method_4502() / 2.0F;
            int var5 = this.f3420.m0222();
            String var6 = (String)this.f4464.m1445();
            byte var7 = -1;
            switch (var6.hashCode()) {
               case 68905:
                  if (var6.equals(f1142)) {
                     var7 = 0;
                  }
                  break;
               case 2018617584:
                  if (var6.equals(f4709)) {
                     var7 = 1;
                  }
            }

            switch (var7) {
               case 0:
                  float var12 = Math.max(2.0F, this.f8417.m2298());
                  this.m2729(var1, var3 - var12 / 2.0F, var4 - var12 / 2.0F, var12, var12, var5);
                  break;
               case 1:
                  float var8 = (this.f7500.m2298() + this.f4648.m2298()) * 2.0F;
                  C1039.m1718(var1, C0760.j, var3 - var8 / 2.0F, var4 - var8 / 2.0F, var8, var5, false);
                  if (this.f7786.m0946()) {
                     float var9 = Math.max(1.5F, this.f8417.m2298() * 0.75F);
                     this.m2729(var1, var3 - var9 / 2.0F, var4 - var9 / 2.0F, var9, var9, var5);
                  }
                  break;
               default:
                  float var13 = this.f4648.m2298();
                  float var14 = this.f7500.m2298();
                  float var10 = this.f8417.m2298();
                  this.m2729(var1, var3 - var14 - var13, var4 - var10 / 2.0F, var13, var10, var5);
                  this.m2729(var1, var3 + var14, var4 - var10 / 2.0F, var13, var10, var5);
                  this.m2729(var1, var3 - var10 / 2.0F, var4 - var14 - var13, var10, var13, var5);
                  this.m2729(var1, var3 - var10 / 2.0F, var4 + var14, var10, var13, var5);
                  if (this.f7786.m0946()) {
                     float var11 = Math.max(1.5F, var10 * 0.75F);
                     this.m2729(var1, var3 - var11 / 2.0F, var4 - var11 / 2.0F, var11, var11, var5);
                  }
            }

         }
      }
   }

   private void m2729(class_332 var1, float var2, float var3, float var4, float var5, int var6) {
      if (this.f7878.m0946()) {
         C1039.m2876(var1, var2 - 0.7F, var3 - 0.7F, var4 + 1.4F, var5 + 1.4F, 0.0F, -1157627904);
      }

      C1039.m2876(var1, var2, var3, var4, var5, 0.0F, var6);
   }

   static {
      f7337 = f3378[0];
      f8395 = f3378[1];
      f6876 = f3378[2];
      f6578 = f3378[3];
      f0261 = f3378[4];
      f0397 = f3378[5];
      f7792 = f3378[6];
      f0512 = f3378[7];
      f6430 = f3378[8];
      f8033 = f3378[9];
      f0386 = f3378[10];
      f4370 = f3378[11];
      f5214 = new String[]{f7337, f8395, f6876, f6578, f0261, f0397, f7792, f0512, f6430, f8033, f0386, f4370};
      f7013 = f5214[0];
      f8268 = f5214[1];
      f1015 = f5214[2];
      f7723 = f5214[3];
      f1142 = f5214[4];
      f4709 = f5214[5];
      iqcMZZGGUeUm = f5214[6];
      f8305 = f5214[7];
      f5221 = f5214[8];
      f0910 = f5214[9];
      f7010 = f5214[10];
      f1137 = f5214[11];
   }

   // $FF: synthetic method
   private static int m0135(int var0) {
      return var0 ^ 902512060;
   }
}
