package com.sakura.shaders;

import com.sakura.internal.C0503;
import com.sakura.events.Events;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.image.BufferedImage;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_310;

public final class C0449 {
   private static final String f4490;
   private static final Map f3723;
   private static final Map f7844;
   private static String f1269;
   private static int f0426;
   // $FF: synthetic field
   private static final String[] f5712;
   // $FF: synthetic field
   private static final String f6075;
   // $FF: synthetic field
   private static final String f0254;
   // $FF: synthetic field
   private static final String f4387;
   // $FF: synthetic field
   private static final String f4979;
   // $FF: synthetic field
   private static final String f2061;
   // $FF: synthetic field
   private static final String f0971;
   // $FF: synthetic field
   private static final String f5965;
   // $FF: synthetic field
   private static final String f8244;
   // $FF: synthetic field
   private static final String[] f5101 = C0503.m0739("ab5g7isYDyIdxNl3tlrOst99PJ1um5Qq8kpISXT1MjZGfPYmtTpdAe37wbWTnsoKeknDyoRVo4YKD1SRsE4nEK9dBjXs3lU/jqGEN441Y+pBdlucEd84ybuBmI6Tg3je+TitgDSJU6aRthOQqTQNlTtk7P9yy2rs4+9HgBIh71ZT7ddeU5MrDfw9j5K5TMa6GVLcbTo76oWFIx+0zf3BQrLjfjnYIo2eQCaYVsnglsf+AVaAHgChHr8iB0wzR4UgDhEQy/YyWPfrHKPR6Q8F4R1aPRg0xel/M3W9By13OOQ/ZnAt3bPUHEV5olE6FZcnIQ6ygdmyKnt4jgdqa/WVa3gkB9ad4MT8F5jsSA==");
   // $FF: synthetic field
   private static final String f3038;
   // $FF: synthetic field
   private static final String f3177;
   // $FF: synthetic field
   private static final String f2370;
   // $FF: synthetic field
   private static final String f7775;
   // $FF: synthetic field
   private static final String f6542;
   // $FF: synthetic field
   private static final String f1579;
   // $FF: synthetic field
   private static final String f2016;
   // $FF: synthetic field
   private static final String f2455;

   private C0449() {
   }

   public static void m1265(String var0) {
      if (!var0.equals(f1269)) {
         f1269 = var0;
         m3171();
      }
   }

   public static String m2433() {
      return f1269;
   }

   public static void m3171() {
      class_310 var0 = class_310.method_1551();

      for(com_sakura_ROOT.shaders.C0766 var2 : f3723.values()) {
         var0.method_1531().method_4615(var2.drB3o45aEHr35GLAbdrqXaLQ);
      }

      f3723.clear();
      f7844.clear();
      ++f0426;
   }

   private static Font m1048(int var0, boolean var1) {
      Font var2 = new Font(f1269, var1 ? 1 : 0, var0);
      if (var1 && f1269.equals(f6075)) {
         Font var3 = new Font(f0254, 0, var0);
         if (var3.getFamily().startsWith(f6075)) {
            var2 = var3;
         }
      }

      return var2;
   }

   private static Graphics2D m0930(BufferedImage var0) {
      Graphics2D var1 = var0.createGraphics();
      var1.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
      var1.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
      var1.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
      var1.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
      return var1;
   }

   private static float[] m3024(boolean var0) {
      return (float[])f7844.computeIfAbsent(var0 ? 1 : 0, (var1) -> {
         Font var2 = m1048(64, var0);
         BufferedImage var3 = new BufferedImage(1, 1, 2);
         Graphics2D var4 = m0930(var3);
         FontRenderContext var5 = var4.getFontRenderContext();
         FontMetrics var6 = var4.getFontMetrics(var2);
         float[] var7 = new float[f4490.length() + 2];

         for(int var8 = 0; var8 < f4490.length(); ++var8) {
            var7[var8] = (float)var2.getStringBounds(String.valueOf(f4490.charAt(var8)), var5).getWidth();
         }

         var7[f4490.length()] = (float)var6.getAscent();
         var7[f4490.length() + 1] = (float)var2.createGlyphVector(var5, f4387).getVisualBounds().getHeight();
         var4.dispose();
         return var7;
      });
   }

   public static com_sakura_ROOT.shaders.C0766 m2634(int var0, boolean var1) {
      int var2 = var0 * 2 + (var1 ? 1 : 0);
      com_sakura_ROOT.shaders.C0766 var3 = (com_sakura_ROOT.shaders.C0766)f3723.get(var2);
      if (var3 != null) {
         return var3;
      } else {
         com_sakura_ROOT.shaders.C0766 var4 = m3185(var0, var1);
         f3723.put(var2, var4);
         return var4;
      }
   }

   private static com_sakura_ROOT.shaders.C0766 m3185(int var0, boolean var1) {
      Font var2 = m1048(var0, var1);
      BufferedImage var3 = new BufferedImage(1, 1, 2);
      Graphics2D var4 = m0930(var3);
      FontMetrics var5 = var4.getFontMetrics(var2);
      FontRenderContext var6 = var4.getFontRenderContext();
      int var7 = 2 + var0 / 10;
      int var8 = var5.getAscent() + var5.getDescent() + var7 * 2;
      int var9 = var0 > 48 ? 2048 : 1024;
      int[] var10 = new int[f4490.length()];
      float[] var11 = new float[f4490.length()];
      int[] var12 = new int[f4490.length()];
      int[] var13 = new int[f4490.length()];
      int var14 = 0;
      int var15 = 0;

      for(int var16 = 0; var16 < f4490.length(); ++var16) {
         var11[var16] = (float)var2.getStringBounds(String.valueOf(f4490.charAt(var16)), var6).getWidth();
         var10[var16] = (int)Math.ceil((double)var11[var16]) + var7 * 2 + 2;
         if (var14 + var10[var16] > var9) {
            var14 = 0;
            var15 += var8;
         }

         var12[var16] = var14;
         var13[var16] = var15;
         var14 += var10[var16];
      }

      int var25 = var9;
      int var17 = var15 + var8;
      float var18 = (float)var2.createGlyphVector(var6, f4387).getVisualBounds().getHeight();
      var4.dispose();
      BufferedImage var19 = new BufferedImage(var9, var17, 2);
      Graphics2D var20 = m0930(var19);
      var20.setFont(var2);
      var20.setColor(Color.WHITE);

      for(int var21 = 0; var21 < f4490.length(); ++var21) {
         var20.drawString(String.valueOf(f4490.charAt(var21)), var12[var21] + var7, var13[var21] + var7 + var5.getAscent());
      }

      var20.dispose();
      class_1011 var26 = new class_1011(var9, var17, false);

      for(int var22 = 0; var22 < var17; ++var22) {
         for(int var23 = 0; var23 < var25; ++var23) {
            int var24 = var19.getRGB(var23, var22) >>> 24;
            var26.method_61941(var23, var22, var24 << 24 | 16777215);
         }
      }

      com_sakura_ROOT.shaders.C0766 var27 = new com_sakura_ROOT.shaders.C0766();
      var27.ahsvrYW5Yxc8nym = var0;
      var27.dUVzW8Vqm4mu = var7;
      var27.eNkZsWscyMpX = (float)var5.getAscent();
      var27.YW9ZCPYh7hLm = var18;
      var27.LeSKAozHyCFK = (float)var5.getAscent() - var18;
      var27.drB3o45aEHr35GLAbdrqXaLQ = Events.m2817(f0426 + var0 + (var1 ? f4979 : f2061));
      var27.XWjAJjsMRTEDNMRQ = new class_1043(() -> var0.makeConcatWithConstants<invokedynamic>(var0), var26);
      class_310.method_1551().method_1531().method_4616(var27.drB3o45aEHr35GLAbdrqXaLQ, var27.XWjAJjsMRTEDNMRQ);

      for(int var28 = 0; var28 < f4490.length(); ++var28) {
         com_sakura_ROOT.shaders.C0048 var29 = new com_sakura_ROOT.shaders.C0048();
         var29.WC7WdQieqz78x3oc7UgrQzQP = (float)var12[var28] / (float)var25;
         var29.huVMgkA2BLvX = (float)var13[var28] / (float)var17;
         var29.gxwbCMjUA4KeunCdp3 = (float)(var12[var28] + var10[var28]) / (float)var25;
         var29.Zs4tB5a7QRira7aEJ5 = (float)(var13[var28] + var8) / (float)var17;
         var29.NpxuRTP5UnnNCa7YuhBwhXpc = var10[var28];
         var29.ycEhpZJUPFmQigJDufArNJoj = var8;
         var29.rjp38VnrYgWgfrQn = var11[var28];
         var27.f5057.put(f4490.charAt(var28), var29);
      }

      var27.eVuaXhab6Zz9EP = (com_sakura_ROOT.shaders.C0048)var27.f5057.get(63);
      return var27;
   }

   public static float m2190(String var0, float var1, boolean var2) {
      float[] var3 = m3024(var2);
      float var4 = 0.0F;

      for(int var5 = 0; var5 < var0.length(); ++var5) {
         int var6 = f4490.indexOf(var0.charAt(var5));
         var4 += var6 >= 0 ? var3[var6] : var3[f4490.indexOf(63)];
      }

      return var4 * var1 / 64.0F;
   }

   public static float m2134(float var0, boolean var1) {
      float[] var2 = m3024(var1);
      return (var2[f4490.length()] - var2[f4490.length() + 1]) * var0 / 64.0F;
   }

   public static float m0132(float var0, boolean var1) {
      return m3024(var1)[f4490.length() + 1] * var0 / 64.0F;
   }

   static {
      f3038 = f5101[0];
      f3177 = f5101[1];
      f2370 = f5101[2];
      f7775 = f5101[3];
      f6542 = f5101[4];
      f1579 = f5101[5];
      f2016 = f5101[6];
      f2455 = f5101[7];
      f5712 = new String[]{f3038, f3177, f2370, f7775, f6542, f1579, f2016, f2455};
      f6075 = f5712[0];
      f0254 = f5712[1];
      f4387 = f5712[2];
      f4979 = f5712[3];
      f2061 = f5712[4];
      f0971 = f5712[5];
      f5965 = f5712[6];
      f8244 = f5712[7];
      StringBuilder var0 = new StringBuilder();

      for(char var1 = ' '; var1 < 127; ++var1) {
         var0.append(var1);
      }

      var0.append(f8244);
      f4490 = var0.toString();
      f3723 = new HashMap();
      f7844 = new HashMap();
      f1269 = f6075;
   }

   // $FF: synthetic method
   private static CallSite m0482(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f5712[var3] + var4;
   }
}
