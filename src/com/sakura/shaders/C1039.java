package com.sakura.shaders;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.sakura.worldutil.C0067;
import com.sakura.internal.C0801;
import com.sakura.modules.C0596;
import com.sakura.render.C0193;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import net.minecraft.class_10799;
import net.minecraft.class_11231;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_7532;
import net.minecraft.class_8685;
import org.joml.Matrix3x2f;
import org.joml.Vector2f;

public final class C1039 {
   private static final class_310 f8309;
   public static float f0049;
   public static boolean f3251;
   private static final float[] f6659;
   private static int f2430;
   // $FF: synthetic field
   private static final String[] f0934;
   // $FF: synthetic field
   private static final String f0454;
   // $FF: synthetic field
   private static final String f1904;
   // $FF: synthetic field
   private static final String[] f5344 = C0801.m2045("1gLBXkHRCIKXEJgoFX91Oi7V0luyahrWose/mgFvPsk/0FzHAbMrnaoPVnwungZrIM8=");
   // $FF: synthetic field
   private static final String f5277;
   // $FF: synthetic field
   private static final String f7277;

   private C1039() {
   }

   public static void m2397(float var0) {
      f6659[f2430++] = f0049;
      f0049 *= var0;
   }

   public static void m0792() {
      f0049 = f6659[--f2430];
   }

   private static int m1130(int var0) {
      return f0049 >= 0.999F ? var0 : C0067.m0399(var0, f0049);
   }

   public static void m2876(class_332 var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      int var7 = m1130(var6);
      m0617(var0, C0193.f8482, var1, var2, var3, var4, var5, 0.0F, var7, var7, var7, var7);
   }

   public static void m1211(class_332 var0, float var1, float var2, float var3, float var4, float var5, int var6, int var7) {
      int var8 = m1130(var6);
      int var9 = m1130(var7);
      m0617(var0, C0193.f8482, var1, var2, var3, var4, var5, 0.0F, var8, var9, var9, var8);
   }

   public static void m2916(class_332 var0, float var1, float var2, float var3, float var4, float var5, int var6, int var7) {
      int var8 = m1130(var6);
      int var9 = m1130(var7);
      m0617(var0, C0193.f8482, var1, var2, var3, var4, var5, 0.0F, var8, var8, var9, var9);
   }

   public static void m3055(class_332 var0, float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      int var8 = m1130(var7);
      m0617(var0, C0193.f2382, var1, var2, var3, var4, var5, var6, var8, var8, var8, var8);
   }

   public static void m3296(class_332 var0, float var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8) {
      int var9 = m1130(var7);
      int var10 = m1130(var8);
      m0617(var0, C0193.f2382, var1, var2, var3, var4, var5, var6, var9, var10, var10, var9);
   }

   public static void m0323(class_332 var0, float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      int var8 = m1130(var7);
      m0617(var0, C0193.f1891, var1, var2, var3, var4, var5, var6, var8, var8, var8, var8);
   }

   public static void m1461(class_332 var0, float var1, float var2, float var3, int var4) {
      m2876(var0, var1 - var3, var2 - var3, var3 * 2.0F, var3 * 2.0F, var3, var4);
   }

   private static void m0617(class_332 var0, RenderPipeline var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, int var10, int var11) {
      if (!(var4 <= 0.0F) && !(var5 <= 0.0F) && (var8 | var9 | var10 | var11) >>> 24 != 0) {
         var0.field_59826.method_70919(C0111.m0512(var1, new Matrix3x2f(var0.method_51448()), var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var0.field_44659.method_70863()));
      }
   }

   public static void m3243(class_332 var0, C0574 var1, float var2, float var3, float var4, int var5) {
      if (var1 == C0574.DONUT) {
         C0596.m1091(var0, var2, var3, var4, var5);
      } else {
         class_11231 var6 = class_11231.method_70900(f8309.method_1531().method_4619(C0193.f1910).method_71659(), C0193.m1296());
         m1600(var0, class_10799.field_56883, var6, var2, var3, var2 + var4, var3 + var4, var1.m2568(), var1.m2654(), var1.m0619(), var1.m0385(), m1130(var5));
      }
   }

   public static void m1718(class_332 var0, C0760 var1, float var2, float var3, float var4, int var5, boolean var6) {
      class_11231 var7 = class_11231.method_70900(f8309.method_1531().method_4619(C0193.f0103).method_71659(), C0193.m1296());
      m1600(var0, var6 ? C0193.f3630 : class_10799.field_56883, var7, var2, var3, var2 + var4, var3 + var4, var1.m2568(), var1.m2654(), var1.m0619(), var1.m0385(), m1130(var5));
   }

   private static void m1600(class_332 var0, RenderPipeline var1, class_11231 var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, int var11) {
      if (var11 >>> 24 != 0) {
         float[] var12 = new float[]{var3, var4, var5, var6, var7, var8, var9, var10};
         C0738 var13 = C0738.w4CkmwKJVkquv7e2RZnPpt(var1, var2, new Matrix3x2f(var0.method_51448()), var12, new int[]{var11}, 1, var0.field_44659.method_70863());
         if (var13 != null) {
            var0.field_59826.method_70919(var13);
         }

      }
   }

   public static void m0271(class_332 var0, class_8685 var1, float var2, float var3, float var4) {
      var0.method_51448().pushMatrix();
      var0.method_51448().translate(var2, var3);
      float var5 = var4 / 16.0F;
      var0.method_51448().scale(var5, var5);
      class_7532.method_44443(var0, var1, 0, 0, 16, m1130(-1));
      var0.method_51448().popMatrix();
   }

   public static void m0331(class_332 var0, class_1799 var1, float var2, float var3, float var4, boolean var5) {
      var0.method_51448().pushMatrix();
      var0.method_51448().translate(var2, var3);
      float var6 = var4 / 16.0F;
      var0.method_51448().scale(var6, var6);
      var0.method_51427(var1, 0, 0);
      if (var5) {
         var0.method_51431(f8309.field_1772, var1, 0, 0);
      }

      var0.method_51448().popMatrix();
   }

   public static float m2020(class_332 var0, String var1, float var2, float var3, float var4, int var5) {
      return m3188(var0, var1, var2, var3, var4, var5, false);
   }

   public static float m2631(class_332 var0, String var1, float var2, float var3, float var4, int var5) {
      return m3188(var0, var1, var2, var3, var4, var5, true);
   }

   public static float m3188(class_332 var0, String var1, float var2, float var3, float var4, int var5, boolean var6) {
      if (var1 != null && !var1.isEmpty()) {
         var5 = m1130(var5);
         if (var5 >>> 24 == 0) {
            return m2190(var1, var4, var6);
         } else if (f3251) {
            float var31 = var4 / 8.5F;
            var0.method_51448().pushMatrix();
            var0.method_51448().translate(var2, var3 + var4 * 0.12F);
            var0.method_51448().scale(var31, var31);
            var0.method_51433(f8309.field_1772, var1, 0, 0, var5, false);
            var0.method_51448().popMatrix();
            return m2190(var1, var4, var6);
         } else {
            Matrix3x2f var7 = new Matrix3x2f(var0.method_51448());
            float var8 = (float)Math.sqrt((double)(var7.m00() * var7.m00() + var7.m01() * var7.m01()));
            float var9 = (float)f8309.method_22683().method_4495();
            float var10 = var9 * var8;
            int var11 = Math.max(5, Math.round(var4 * var10));
            C0766 var12 = C0449.m2634(var11, var6);
            float var13 = 1.0F / var10;
            Vector2f var14 = var7.transformPosition(var2, var3, new Vector2f());
            float var15 = ((float)Math.round(var14.x * var9) - var14.x * var9) / var10;
            float var16 = ((float)Math.round(var14.y * var9) - var14.y * var9) / var10;
            float var17 = var2 + var15;
            float var18 = var3 + var16;
            int var19 = var1.length();
            float[] var20 = new float[var19 * 8];
            int[] var21 = new int[var19];
            int var22 = 0;
            float var23 = 0.0F;

            for(int var24 = 0; var24 < var19; ++var24) {
               char var25 = var1.charAt(var24);
               C0048 var26 = var12.m2345(var25);
               if (var26 != null) {
                  if (var25 != ' ') {
                     float var27 = var17 + (float)(Math.round(var23) - var12.dUVzW8Vqm4mu) * var13;
                     float var28 = var18 - (float)var12.dUVzW8Vqm4mu * var13;
                     int var29 = var22 * 8;
                     var20[var29] = var27;
                     var20[var29 + 1] = var28;
                     var20[var29 + 2] = var27 + (float)var26.NpxuRTP5UnnNCa7YuhBwhXpc * var13;
                     var20[var29 + 3] = var28 + (float)var26.ycEhpZJUPFmQigJDufArNJoj * var13;
                     var20[var29 + 4] = var26.WC7WdQieqz78x3oc7UgrQzQP;
                     var20[var29 + 5] = var26.huVMgkA2BLvX;
                     var20[var29 + 6] = var26.gxwbCMjUA4KeunCdp3;
                     var20[var29 + 7] = var26.Zs4tB5a7QRira7aEJ5;
                     var21[var22] = var5;
                     ++var22;
                  }

                  var23 += var26.rjp38VnrYgWgfrQn;
               }
            }

            class_11231 var32 = class_11231.method_70900(var12.XWjAJjsMRTEDNMRQ.method_71659(), C0193.m1296());
            C0738 var33 = C0738.w4CkmwKJVkquv7e2RZnPpt(class_10799.field_56883, var32, var7, var20, var21, var22, var0.field_44659.method_70863());
            if (var33 != null) {
               var0.field_59826.method_70919(var33);
            }

            return var23 * var13;
         }
      } else {
         return 0.0F;
      }
   }

   public static float m0299(class_332 var0, String var1, float var2, float var3, float var4, int var5, boolean var6) {
      return m3188(var0, var1, var2, var3 - m2134(var4, var6) - m0132(var4, var6) / 2.0F, var4, var5, var6);
   }

   public static float m0363(class_332 var0, String var1, float var2, float var3, float var4, int var5, boolean var6) {
      float var7 = m2190(var1, var4, var6);
      return m0299(var0, var1, var2 - var7 / 2.0F, var3, var4, var5, var6);
   }

   public static float ksbgSHwzHREtLRaYAKGYF(class_332 var0, String var1, float var2, float var3, float var4, int var5, boolean var6) {
      float var7 = m2190(var1, var4, var6);
      return m0299(var0, var1, var2 - var7, var3, var4, var5, var6);
   }

   public static float m2190(String var0, float var1, boolean var2) {
      if (var0 != null && !var0.isEmpty()) {
         return f3251 ? (float)f8309.field_1772.method_1727(var0) * var1 / 8.5F : C0449.m2190(var0, var1, var2);
      } else {
         return 0.0F;
      }
   }

   public static float m2134(float var0, boolean var1) {
      return f3251 ? var0 * 0.12F : C0449.m2134(var0, var1);
   }

   public static float m0132(float var0, boolean var1) {
      return f3251 ? var0 * 7.0F / 8.5F : C0449.m0132(var0, var1);
   }

   public static String m2984(String var0, float var1, float var2, boolean var3) {
      if (m2190(var0, var2, var3) <= var1) {
         return var0;
      } else {
         String var4 = f0454;

         for(int var5 = var0.length() - 1; var5 > 0; --var5) {
            String var10000 = var0.substring(0, var5);
            String var6 = var10000 + var4;
            if (m2190(var6, var2, var3) <= var1) {
               return var6;
            }
         }

         return var4;
      }
   }

   public static void m1758(class_332 var0, float var1, float var2, float var3, float var4) {
      var0.method_44379((int)Math.floor((double)var1), (int)Math.floor((double)var2), (int)Math.ceil((double)(var1 + var3)), (int)Math.ceil((double)(var2 + var4)));
   }

   public static void m1906(class_332 var0) {
      var0.method_44380();
   }

   public static boolean m1681(double var0, double var2, float var4, float var5, float var6, float var7) {
      return var0 >= (double)var4 && var0 < (double)(var4 + var6) && var2 >= (double)var5 && var2 < (double)(var5 + var7);
   }

   static {
      f5277 = f5344[0];
      f7277 = f5344[1];
      f0934 = new String[]{f5277, f7277};
      f0454 = f0934[0];
      f1904 = f0934[1];
      f8309 = class_310.method_1551();
      f0049 = 1.0F;
      f3251 = false;
      f6659 = new float[32];
   }

   // $FF: synthetic method
   private static CallSite m0924(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f0934[var3] + var4;
   }
}
