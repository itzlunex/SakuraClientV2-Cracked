package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.internal.C0204;
import com.sakura.util.C0365;
import com.sakura.render.C0574;
import com.sakura.shaders.C1039;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import net.minecraft.class_1304;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_332;

public class C0184 extends C0563 {
   private static final class_1304[] f1587;
   private final C0365 f6693;
   private final C0365 f5427;
   // $FF: synthetic field
   private static final String[] f0042;
   // $FF: synthetic field
   private static final String f1354;
   // $FF: synthetic field
   private static final String f6337;
   // $FF: synthetic field
   private static final String f1312;
   // $FF: synthetic field
   private static final String f4198;
   // $FF: synthetic field
   private static final String f8154;
   // $FF: synthetic field
   private static final String f4783;
   // $FF: synthetic field
   private static final int f1956 = -1713181817;
   // $FF: synthetic field
   private static final int f4123 = -1027328849;
   // $FF: synthetic field
   private static final String[] f1497 = C0204.m2377("og+DOV58gU6zCrQHIDl587yNT7QsUNR7nxQxbv2rx6t0BqJvevYqfiDBClmKCHHPu9Ct+Ig5uZ82xQfOwCTHjV8R82Vxks+FUKpKQaxaAgosOubVft9+pYcqvCUsPOToNKFlD5y8nCak6a0WNxIEB10tg+nyHNAOIPgTfcwaqRmjLEGp8QuB/fMB4xyD4Aks/ix4DOeMS7WdQNI34rqZCxF9rD9AVw==");
   // $FF: synthetic field
   private static final String f6978;
   // $FF: synthetic field
   private static final String f3839;
   // $FF: synthetic field
   private static final String f0708;
   // $FF: synthetic field
   private static final String f8335;
   // $FF: synthetic field
   private static final String f1496;
   // $FF: synthetic field
   private static final String f8498;

   public C0184() {
      super(f1354, f6337, C0574.w, 1.0F, 0.9F);
      this.f6693 = (C0365)this.m1867(new C0365(f1312, true));
      this.f5427 = (C0365)this.m1867(new C0365(f4198, true));
   }

   protected void m1208(class_332 var1, float var2, boolean var3) {
      float var4 = 17.0F;
      float var5 = 64.0F;
      float var6 = 0.0F;
      boolean var7 = this.m3118();

      for(class_1304 var11 : f1587) {
         class_1799 var12 = f2862.field_1724 != null ? f2862.field_1724.method_6118(var11) : class_1799.field_8037;
         if (var12.method_7960()) {
            if (var3) {
               var12 = new class_1799(var11 == class_1304.field_6169 ? class_1802.field_8805 : (var11 == class_1304.field_6174 ? class_1802.field_8058 : (var11 == class_1304.field_6172 ? class_1802.field_8348 : class_1802.field_8285)));
            } else if (this.f5427.m0946()) {
               continue;
            }
         }

         float var14 = 1.0F;
         String var13;
         if (var12.method_7963()) {
            int var15 = var12.method_7936();
            int var16 = var15 - var12.method_7919();
            var13 = var16 + var15;
            var14 = (float)var16 / (float)Math.max(1, var15);
         } else {
            var13 = f4783;
         }

         float var19 = C1039.m2190(var13, 6.5F, false);
         float var20 = var19 + 30.0F;
         float var17 = var7 ? var5 - var20 : 0.0F;
         m1758(var1, var17, var6, var20, var4 - 2.0F);
         C1039.m0331(var1, var12, var17 + 3.0F, var6 + 1.5F, 12.0F, false);
         C1039.m0299(var1, var13, var17 + 18.0F, var6 + 5.5F, 6.5F, -1, false);
         int var18 = C0067.m0957(-42406, -8519768, var14);
         if (this.f6693.m0946()) {
            C1039.m2876(var1, var17 + 18.0F, var6 + 10.0F, var19, 2.0F, 1.0F, -14540249);
            C1039.m2876(var1, var17 + 18.0F, var6 + 10.0F, Math.max(2.0F, var19 * var14), 2.0F, 1.0F, var18);
         }

         var6 += var4;
      }

      this.f4265 = var5;
      this.f2740 = Math.max(var4, var6);
   }

   static {
      f6978 = f1497[0];
      f3839 = f1497[1];
      f0708 = f1497[2];
      f8335 = f1497[3];
      f1496 = f1497[4];
      f8498 = f1497[5];
      f0042 = new String[]{f6978, f3839, f0708, f8335, f1496, f8498};
      f1354 = f0042[0];
      f6337 = f0042[1];
      f1312 = f0042[2];
      f4198 = f0042[3];
      f8154 = f0042[4];
      f4783 = f0042[5];
      f1587 = new class_1304[]{class_1304.field_6169, class_1304.field_6174, class_1304.field_6172, class_1304.field_6166};
   }

   // $FF: synthetic method
   private static CallSite m2706(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f0042[var3] + var4;
   }

   // $FF: synthetic method
   private static int m2213(int var0) {
      return var0 ^ 1432673488;
   }

   // $FF: synthetic method
   private static int m3146(int var0) {
      return var0 ^ 671486486;
   }
}
