package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.internal.C0538;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1297;
import net.minecraft.class_243;

public class C0495 extends C0628 {
   private final C0918 f0127;
   private final C0918 f2192;
   private final C0918 f7212;
   private final C0918 f4338;
   private final C0702 f0625;
   private final List f6022;
   // $FF: synthetic field
   private static final String[] f8429;
   // $FF: synthetic field
   private static final String f3495;
   // $FF: synthetic field
   private static final String f4129;
   // $FF: synthetic field
   private static final String f3580;
   // $FF: synthetic field
   private static final String f5406;
   // $FF: synthetic field
   private static final String f1721;
   // $FF: synthetic field
   private static final String f1562;
   // $FF: synthetic field
   private static final String f3817;
   // $FF: synthetic field
   private static final String f1157;
   // $FF: synthetic field
   private static final String f7739;
   // $FF: synthetic field
   private static final int f1966 = -1514991532;
   // $FF: synthetic field
   private static final int f3756 = 359062263;
   // $FF: synthetic field
   private static final int f1978 = -1464671175;
   // $FF: synthetic field
   private static final String[] f6326 = new String[]{"Swing Trail", "Crescent-shaped slash effects on attack", "Arc", "\u00b0", "Size", "Duration", "s", "Width", "Color"};
   // $FF: synthetic field
   private static final String f4855;
   // $FF: synthetic field
   private static final String f4239;
   // $FF: synthetic field
   private static final String f1514;
   // $FF: synthetic field
   private static final String f3234;
   // $FF: synthetic field
   private static final String f3826;
   // $FF: synthetic field
   private static final String f6794;
   // $FF: synthetic field
   private static final String f0391;
   // $FF: synthetic field
   private static final String f1523;
   // $FF: synthetic field
   private static final String f3766;

   public C0495() {
      super(f3495, f4129, C0418.a, C0574.s);
      this.f0127 = (C0918)this.m1867(new C0918(f3580, (double)180.0F, (double)60.0F, (double)270.0F, (double)5.0F, f5406));
      this.f2192 = (C0918)this.m1867(new C0918(f1721, 1.3, (double)0.5F, (double)2.5F, 0.05));
      this.f7212 = (C0918)this.m1867(new C0918(f1562, 0.35, 0.1, (double)1.0F, 0.05, f3817));
      this.f4338 = (C0918)this.m1867(new C0918(f1157, 0.3, 0.05, (double)1.0F, 0.05));
      this.f0625 = (C0702)this.m1867(new C0702(f7739, -1, true));
      this.f6022 = new ArrayList();
   }

   public void m2892(class_1297 var1) {
      if (f2862.field_1724 != null) {
         class_243 var2 = f2862.field_1724.method_5828(1.0F);
         double var3 = var2.field_1352;
         double var5 = var2.field_1351;
         double var7 = var2.field_1350;
         double var9 = Math.max(1.0E-6, Math.sqrt(var3 * var3 + var5 * var5 + var7 * var7));
         var3 /= var9;
         var5 /= var9;
         var7 /= var9;
         double var11 = f2862.field_1724.method_23317();
         double var13 = f2862.field_1724.method_23318() + (double)f2862.field_1724.method_5751() - (double)0.25F;
         double var15 = f2862.field_1724.method_23321();
         double var17 = var11 + var3 * 1.6;
         double var19 = var13 + var5 * 1.6;
         double var21 = var15 + var7 * 1.6;
         double var23 = -var7;
         double var25 = (double)0.0F;
         double var29 = Math.max(1.0E-6, Math.sqrt(var23 * var23 + var3 * var3));
         var23 /= var29;
         double var27 = var3 / var29;
         double var31 = var25 * var7 - var27 * var5;
         double var33 = var27 * var3 - var23 * var7;
         double var35 = var23 * var5 - var25 * var3;
         double var37 = Math.max(1.0E-6, Math.sqrt(var31 * var31 + var33 * var33 + var35 * var35));
         var31 /= var37;
         var33 /= var37;
         var35 /= var37;
         byte var39 = 12;
         double var40 = Math.toRadians((double)this.f0127.m2298());
         double var42 = (double)this.f2192.m2298();
         com_sakura_ROOT.modules.C0931 var44 = new com_sakura_ROOT.modules.C0931();
         var44.VtMAETASvxJtG = new double[var39];
         var44.c9qYqww8Q6Bw5dFhZmCh8ce = new double[var39];
         var44.tkwyKujxPWCZdrmmhj = new double[var39];

         for(int var45 = 0; var45 < var39; ++var45) {
            double var46 = -var40 / (double)2.0F + var40 * (double)var45 / (double)(var39 - 1);
            double var48 = Math.abs(var46) / var40 * 0.9;
            var44.VtMAETASvxJtG[var45] = var17 + (var31 * Math.cos(var46) + var23 * Math.sin(var46)) * var42 + var3 * var48;
            var44.c9qYqww8Q6Bw5dFhZmCh8ce[var45] = var19 + (var33 * Math.cos(var46) + var25 * Math.sin(var46)) * var42 + var5 * var48;
            var44.tkwyKujxPWCZdrmmhj[var45] = var21 + (var35 * Math.cos(var46) + var27 * Math.sin(var46)) * var42 + var7 * var48;
         }

         this.f6022.add(var44);

         while(this.f6022.size() > 8) {
            this.f6022.remove(0);
         }

      }
   }

   protected void m0250() {
      this.f6022.clear();
   }

   public void m0925(WorldRenderContext var1, float var2) {
      float var3 = C0705.m0619();
      float var4 = Math.max(0.05F, this.f7212.m2298());
      Iterator var5 = this.f6022.iterator();

      while(var5.hasNext()) {
         com_sakura_ROOT.modules.C0931 var6 = (com_sakura_ROOT.modules.C0931)var5.next();
         var6.cvBSz3PHqezqLf8cQc68YD += var3;
         float var7 = var6.cvBSz3PHqezqLf8cQc68YD / var4;
         if (var7 >= 1.0F) {
            var5.remove();
         } else {
            int var8 = var6.VtMAETASvxJtG.length;
            float[] var9 = new float[var8];
            int[] var10 = new int[var8];
            int var11 = this.f0625.m2586(0.0F);
            int var12 = C0067.m0957(var11, -1, 0.65F);
            float var13 = 1.0F - var7 * var7;

            for(int var14 = 0; var14 < var8; ++var14) {
               float var15 = (float)var14 / (float)(var8 - 1);
               float var16 = (float)Math.sin((double)var15 * Math.PI);
               var9[var14] = this.f4338.m2298() * (0.2F + 0.8F * var16);
               var10[var14] = C0067.m0399(var11, var13 * (0.25F + 0.75F * var16));
            }

            C0327.m2274(var6.VtMAETASvxJtG, var6.c9qYqww8Q6Bw5dFhZmCh8ce, var6.tkwyKujxPWCZdrmmhj, var8, var9, var10, C0760.a);
            float[] var19 = new float[var8];
            int[] var20 = new int[var8];

            for(int var21 = 0; var21 < var8; ++var21) {
               float var17 = (float)var21 / (float)(var8 - 1);
               float var18 = (float)Math.sin((double)var17 * Math.PI);
               var19[var21] = var9[var21] * 0.35F;
               var20[var21] = C0067.m0399(var12, var13 * var18);
            }

            C0327.m2274(var6.VtMAETASvxJtG, var6.c9qYqww8Q6Bw5dFhZmCh8ce, var6.tkwyKujxPWCZdrmmhj, var8, var19, var20, C0760.b);
         }
      }

   }

   static {
      f4855 = f6326[0];
      f4239 = f6326[1];
      f1514 = f6326[2];
      f3234 = f6326[3];
      f3826 = f6326[4];
      f6794 = f6326[5];
      f0391 = f6326[6];
      f1523 = f6326[7];
      f3766 = f6326[8];
      f8429 = new String[]{f4855, f4239, f1514, f3234, f3826, f6794, f0391, f1523, f3766};
      f3495 = f8429[0];
      f4129 = f8429[1];
      f3580 = f8429[2];
      f5406 = f8429[3];
      f1721 = f8429[4];
      f1562 = f8429[5];
      f3817 = f8429[6];
      f1157 = f8429[7];
      f7739 = f8429[8];
   }

   // $FF: synthetic method
   private static int m2053(int var0) {
      return var0 ^ -299148203;
   }

   // $FF: synthetic method
   private static int m0356(int var0) {
      return var0 ^ 1039908339;
   }

   // $FF: synthetic method
   private static int m0585(int var0) {
      return var0 ^ -1492661750;
   }
}
