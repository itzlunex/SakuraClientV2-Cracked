package com.sakura.modules;

import com.sakura.internal.C0180;
import com.sakura.util.C0365;
import com.sakura.events.Events;
import com.sakura.render.C0574;
import com.sakura.shaders.C1039;
import net.minecraft.class_332;
import org.lwjgl.glfw.GLFW;

public class C0951 extends C0928 {
   private final C0365 f5850;
   private final C0365 f6201;
   // $FF: synthetic field
   private static final String[] f4220;
   // $FF: synthetic field
   private static final String f1227;
   // $FF: synthetic field
   private static final String f4907;
   // $FF: synthetic field
   private static final String f0635;
   // $FF: synthetic field
   private static final String f3238;
   // $FF: synthetic field
   private static final String f7145;
   // $FF: synthetic field
   private static final String f0117;
   // $FF: synthetic field
   private static final String f1265;
   // $FF: synthetic field
   private static final String f8050;
   // $FF: synthetic field
   private static final String f1369;
   // $FF: synthetic field
   private static final String f2259;
   // $FF: synthetic field
   private static final String f1409;
   // $FF: synthetic field
   private static final int f0296 = -578263884;
   // $FF: synthetic field
   private static final String[] f5812 = C0180.m3349("0ziHb0zJQxJTxV5CTdOwZD5NR6wBAMz/xWBwUv+BxXInbODq/3kR70Xe/3XprpOhnN9ZErpZE7bbUnT4JWIK5rINm5Aa7PZpOVBQ0FBU2i8+qYokYdzTmieE3BHFOXrloAMRplcV4bpys5A21EO+8pDRPCVOsNf7aGjtESnLY/Mq4w5F1cv+VtL0jYst7m6Cfl1dOVjCIW7XfMwdZHP2saeyiinG23yWJqBzYzTHsFp2W5AK7tc1dQB7Emd16ZgxSykIwFeBoYggES2/+gjFDipWZTH//4TppkcOLWdxRNXvzMD1nng06Dfmt1d0iUn/730PQarnC5pVoYjT0Ws=");
   // $FF: synthetic field
   private static final String f7620;
   // $FF: synthetic field
   private static final String f7711;
   // $FF: synthetic field
   private static final String f2935;
   // $FF: synthetic field
   private static final String f0203;
   // $FF: synthetic field
   private static final String f3834;
   // $FF: synthetic field
   private static final String f3633;
   // $FF: synthetic field
   private static final String f4762;
   // $FF: synthetic field
   private static final String f4331;
   // $FF: synthetic field
   private static final String f6465;
   // $FF: synthetic field
   private static final String f2788;
   // $FF: synthetic field
   private static final String f5055;

   public C0951() {
      super(f1227, f4907, C0574.j, 0.0F, 0.35F);
      this.f5850 = (C0365)this.m1867(new C0365(f0635, true));
      this.f6201 = (C0365)this.m1867(new C0365(f3238, true));
   }

   protected void m1208(class_332 var1, float var2, boolean var3) {
      float var4 = 24.0F;
      float var5 = 3.0F;
      float var6 = var4 * 3.0F + var5 * 2.0F;
      float var7 = 0.0F;
      boolean var8 = this.m1786(f2862.field_1690.field_1894.method_1434());
      boolean var9 = this.m1786(f2862.field_1690.field_1881.method_1434());
      boolean var10 = this.m1786(f2862.field_1690.field_1913.method_1434());
      boolean var11 = this.m1786(f2862.field_1690.field_1849.method_1434());
      boolean var12 = this.m1786(f2862.field_1690.field_1903.method_1434());
      this.m0274(var1, var4 + var5, var7, var4, var4, f7145, var8);
      var7 += var4 + var5;
      this.m0274(var1, 0.0F, var7, var4, var4, f0117, var10);
      this.m0274(var1, var4 + var5, var7, var4, var4, f1265, var9);
      this.m0274(var1, (var4 + var5) * 2.0F, var7, var4, var4, f8050, var11);
      var7 += var4 + var5;
      if (this.f6201.m0946()) {
         this.m0274(var1, 0.0F, var7, var6, 15.0F, f1369, var12);
         var7 += 15.0F + var5;
      }

      if (this.f5850.m0946()) {
         long var13 = f2862.method_22683().method_4490();
         boolean var15 = var3 || GLFW.glfwGetMouseButton(var13, 0) == 1;
         boolean var16 = GLFW.glfwGetMouseButton(var13, 1) == 1;
         float var17 = (var6 - var5) / 2.0F;
         this.m0274(var1, 0.0F, var7, var17, 14.0F, f2259, var15);
         this.m0274(var1, var17 + var5, var7, var17, 14.0F, f1409, var16);
         var7 += 14.0F;
      }

      this.f4265 = var6;
      this.f2740 = var7;
   }

   private boolean m1786(boolean var1) {
      return var1;
   }

   private void m0274(class_332 var1, float var2, float var3, float var4, float var5, String var6, boolean var7) {
      if (var7) {
         int var8 = Events.m1148().m2586(var2 * 0.01F);
         int var9 = Events.m1148().m2586(var2 * 0.01F + 0.5F);
         C1039.m1211(var1, var2, var3, var4, var5, 5.0F, var8, var9);
         C1039.m0363(var1, var6, var2 + var4 / 2.0F, var3 + var5 / 2.0F, 7.0F, -15461353, true);
      } else {
         C1039.m2876(var1, var2, var3, var4, var5, 5.0F, -14540249);
         C1039.m3055(var1, var2, var3, var4, var5, 5.0F, 0.8F, -14277076);
         C1039.m0363(var1, var6, var2 + var4 / 2.0F, var3 + var5 / 2.0F, 7.0F, -5855570, false);
      }

   }

   static {
      f7620 = f5812[0];
      f7711 = f5812[1];
      f2935 = f5812[2];
      f0203 = f5812[3];
      f3834 = f5812[4];
      f3633 = f5812[5];
      f4762 = f5812[6];
      f4331 = f5812[7];
      f6465 = f5812[8];
      f2788 = f5812[9];
      f5055 = f5812[10];
      f4220 = new String[]{f7620, f7711, f2935, f0203, f3834, f3633, f4762, f4331, f6465, f2788, f5055};
      f1227 = f4220[0];
      f4907 = f4220[1];
      f0635 = f4220[2];
      f3238 = f4220[3];
      f7145 = f4220[4];
      f0117 = f4220[5];
      f1265 = f4220[6];
      f8050 = f4220[7];
      f1369 = f4220[8];
      f2259 = f4220[9];
      f1409 = f4220[10];
   }

   // $FF: synthetic method
   private static int m2700(int var0) {
      return var0 ^ 1423791041;
   }
}
