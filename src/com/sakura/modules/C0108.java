package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.worldutil.C0819;
import com.sakura.internal.C0788;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1297;
import net.minecraft.class_1542;
import net.minecraft.class_238;

public class C0108 extends C0943 {
   private final C0365 f8252;
   private final C0365 f1879;
   private final C0365 f1071;
   private final C0918 f0831;
   private final C0918 f7440;
   private final C0702 f5785;
   private int f4590;
   // $FF: synthetic field
   private static final String[] f5783;
   // $FF: synthetic field
   private static final String f8341;
   // $FF: synthetic field
   private static final String f6199;
   // $FF: synthetic field
   private static final String f1967;
   // $FF: synthetic field
   private static final String f1680;
   // $FF: synthetic field
   private static final String f7340;
   // $FF: synthetic field
   private static final String f4022;
   // $FF: synthetic field
   private static final String f4724;
   // $FF: synthetic field
   private static final String f7037;
   // $FF: synthetic field
   private static final String f2541;
   // $FF: synthetic field
   private static final int f1787 = -386478269;
   // $FF: synthetic field
   private static final int f4924 = -581186693;
   // $FF: synthetic field
   private static final String[] f1516 = C0788.m1135("+zIy6aydHvcImLOPqUmdETesocvLtRA8+F7dKS0nmMLvAzjaUcUKyGLGq0U4GJU/1tMs2EQa97EQR+0ucsm5+Zdiw2SgcZ9rNvYHgB42CGq+xV081mCuaAbNJmHnv9BY+DVEP6tCHBCQhhDftxo3MDIP8GnFO3+JKvYQl8XUvkzauCRcugrwrSKyWit2wLIWfVozZRKF3sVwKeEM4w0vGNQxOIh2c5wRPAlz2UpTGLJOnbn1HZrreCZE/bz9bMnOjpqr8YLHvuXBgxPBj7/fGwPMN1irhwARUjEeLGD0uIZP3yftENVUoa5UeVOhxg==");
   // $FF: synthetic field
   private static final String f7766;
   // $FF: synthetic field
   private static final String f7180;
   // $FF: synthetic field
   private static final String f7759;
   // $FF: synthetic field
   private static final String f7305;
   // $FF: synthetic field
   private static final String f7603;
   // $FF: synthetic field
   private static final String f7324;
   // $FF: synthetic field
   private static final String f5732;
   // $FF: synthetic field
   private static final String f8087;
   // $FF: synthetic field
   private static final String f4389;

   public C0108() {
      super(f8341, f6199, C0418.a, C0574.x);
      this.f8252 = (C0365)this.m1867(new C0365(f1967, true));
      this.f1879 = (C0365)this.m1867(new C0365(f1680, true));
      this.f1071 = (C0365)this.m1867(new C0365(f7340, true));
      this.f0831 = (C0918)this.m1867(new C0918(f4022, (double)48.0F, (double)8.0F, (double)96.0F, (double)2.0F));
      this.f7440 = (C0918)this.m1867(new C0918(f4724, 0.7, 0.05, (double)1.0F, 0.05));
      this.f5785 = (C0702)this.m1867(new C0702(f7037, -4608513, true));
   }

   public String m1624() {
      return this.f4590 > 0 ? this.f4590.makeConcatWithConstants<invokedynamic>(this.f4590) : null;
   }

   protected void m0250() {
      this.f4590 = 0;
   }

   public void m0925(WorldRenderContext var1, float var2) {
      if (f2862.field_1687 != null && f2862.field_1724 != null) {
         double var3 = (double)(this.f0831.m2298() * this.f0831.m2298());
         double var5 = f2862.field_1724.method_23317();
         double var7 = f2862.field_1724.method_23318();
         double var9 = f2862.field_1724.method_23321();
         double var11 = (double)this.f0831.m2298();
         List var13 = f2862.field_1687.method_8390(class_1542.class, new class_238(var5 - var11, var7 - var11, var9 - var11, var5 + var11, var7 + var11, var9 + var11), (var0) -> !var0.method_31481());
         float var14 = C0705.m2298();
         float var15 = this.f7440.m2298();
         int var16 = 0;

         for(class_1542 var18 : var13) {
            if (!(((class_1297)var18).method_5858(f2862.field_1724) > var3)) {
               double var20 = ((class_1297)var18).method_23317();
               double var22 = ((class_1297)var18).method_23318();
               double var24 = ((class_1297)var18).method_23321();
               double var26 = var22 + (double)0.25F + Math.sin((double)var14 * (double)2.5F + (double)var16) * 0.05;
               int var28 = this.m0199(var18, (float)var16 * 0.2F);
               if (this.f1879.m0946()) {
                  float var29 = 0.8F + 0.2F * (float)Math.sin((double)(var14 * 3.0F) + (double)var16 * 1.7);
                  C0327.m1911(C0760.a, var20, var26, var24, 0.9F * var29, 0.0F, C0067.m0399(var28, var15 * 0.55F), true);
               }

               if (this.f8252.m0946()) {
                  C0327.m2820(var20 - 0.2, var22, var24 - 0.2, var20 + 0.2, var22 + 0.45, var24 + 0.2, C0067.m0399(var28, var15 * 0.4F), C0067.m0399(var28, var15 * 0.3F), C0067.m0399(C0067.m0957(var28, -1, 0.4F), var15), 0.02F);
               }

               ++var16;
            }
         }

         this.f4590 = var16;
      }
   }

   private int m0199(class_1542 var1, float var2) {
      if (this.f1071.m0946() && !C0819.m0946()) {
         try {
            Integer var3 = var1.method_6983().method_7932().method_58413().method_532();
            if (var3 != null) {
               return -16777216 | var3;
            }
         } catch (RuntimeException var4) {
         }
      }

      return this.f5785.m2586(var2);
   }

   static {
      f7766 = f1516[0];
      f7180 = f1516[1];
      f7759 = f1516[2];
      f7305 = f1516[3];
      f7603 = f1516[4];
      f7324 = f1516[5];
      f5732 = f1516[6];
      f8087 = f1516[7];
      f4389 = f1516[8];
      f5783 = new String[]{f7766, f7180, f7759, f7305, f7603, f7324, f5732, f8087, f4389};
      f8341 = f5783[0];
      f6199 = f5783[1];
      f1967 = f5783[2];
      f1680 = f5783[3];
      f7340 = f5783[4];
      f4022 = f5783[5];
      f4724 = f5783[6];
      f7037 = f5783[7];
      f2541 = f5783[8];
   }

   // $FF: synthetic method
   private static CallSite m0984(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f5783[var3] + var4;
   }

   // $FF: synthetic method
   private static int m2694(int var0) {
      return var0 ^ -155701134;
   }

   // $FF: synthetic method
   private static int m1368(int var0) {
      return var0 ^ -1783463016;
   }
}
