package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.internal.C0140;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_243;

public class C0823 extends C0123 {
   private final C0918 f0501;
   private final C0918 f7886;
   private final C0918 f1549;
   private final C0918 f8430;
   private final C1004 f2188;
   private final C0702 f3557;
   private final List f0538;
   private final Random f1123;
   // $FF: synthetic field
   private static final String[] f7531;
   // $FF: synthetic field
   private static final String f5693;
   // $FF: synthetic field
   private static final String f2001;
   // $FF: synthetic field
   private static final String f6296;
   // $FF: synthetic field
   private static final String f3003;
   // $FF: synthetic field
   private static final String f7025;
   // $FF: synthetic field
   private static final String f3479;
   // $FF: synthetic field
   private static final String f0485;
   // $FF: synthetic field
   private static final String f0348;
   // $FF: synthetic field
   private static final String f4376;
   // $FF: synthetic field
   private static final String f1155;
   // $FF: synthetic field
   private static final String f0510;
   // $FF: synthetic field
   private static final int f6731 = 1056118140;
   // $FF: synthetic field
   private static final String[] f2689 = new String[]{"Meteors", "Meteors streaking across the sky", "Count", "Speed", "Tail", "Size", "Visibility", "Night Only", "Always", "Day Only", "Color"};
   // $FF: synthetic field
   private static final String f3821;
   // $FF: synthetic field
   private static final String f5429;
   // $FF: synthetic field
   private static final String f6203;
   // $FF: synthetic field
   private static final String f5163;
   // $FF: synthetic field
   private static final String f3028;
   // $FF: synthetic field
   private static final String f6287;
   // $FF: synthetic field
   private static final String f4967;
   // $FF: synthetic field
   private static final String f5810;
   // $FF: synthetic field
   private static final String f2403;
   // $FF: synthetic field
   private static final String f1532;
   // $FF: synthetic field
   private static final String f4446;

   public C0823() {
      super(f5693, f2001, C0418.b, C0574.y);
      this.f0501 = (C0918)this.m1867(new C0918(f6296, (double)12.0F, (double)2.0F, (double)60.0F, (double)1.0F));
      this.f7886 = (C0918)this.m1867(new C0918(f3003, (double)1.0F, 0.2, (double)3.0F, 0.1));
      this.f1549 = (C0918)this.m1867(new C0918(f7025, (double)3.0F, (double)0.5F, (double)8.0F, (double)0.5F));
      this.f8430 = (C0918)this.m1867(new C0918(f3479, 0.35, 0.1, (double)1.0F, 0.05));
      this.f2188 = (C1004)this.m1867(new C1004(f0485, f0348, new String[]{f4376, f0348, f1155}));
      this.f3557 = (C0702)this.m1867(new C0702(f0510, -4608513, true));
      this.f0538 = new ArrayList();
      this.f1123 = new Random();
   }

   protected void m0250() {
      this.f0538.clear();
   }

   private boolean m1451() {
      String var1 = (String)this.f2188.m1445();
      if (!var1.equalsIgnoreCase(f4376) && f2862.field_1687 != null) {
         long var2 = f2862.field_1687.method_8532() % 24000L;
         boolean var4 = var2 >= 12600L && var2 <= 23400L;
         return var1.equalsIgnoreCase(f0348) ? var4 : !var4;
      } else {
         return true;
      }
   }

   private void m1943(com_sakura_ROOT.modules.C0166 var1, class_243 var2) {
      double var3 = this.f1123.nextDouble() * Math.PI * (double)2.0F;
      double var5 = (double)18.0F + this.f1123.nextDouble() * (double)20.0F;
      var1.dtXYqeqj9Bh4mMiedi4u49c4 = var2.field_1352 + Math.cos(var3) * var5;
      var1.n4fcM6siMjWqM7d7VDV = var2.field_1350 + Math.sin(var3) * var5;
      var1.T227aMnPkmfhuKW52HRhHmY = var2.field_1351 + (double)14.0F + this.f1123.nextDouble() * (double)14.0F;
      double var7 = this.f1123.nextDouble() * Math.PI * (double)2.0F;
      double var9 = (double)2.0F + this.f1123.nextDouble() * (double)2.5F;
      var1.G4fPy2VL5NWs = Math.cos(var7) * var9;
      var1.utymNWnkVx5Zw6KU = Math.sin(var7) * var9;
      var1.saxuKK4JKPzqfrKoJw = -((double)5.0F + this.f1123.nextDouble() * (double)3.0F);
      var1.gkNVzqwvqhtsBFghFMsm = 0.0F;
      var1.SnZwvWJV7iwETJy = 2.5F + this.f1123.nextFloat() * 2.0F;
      var1.VhjvRpBNhtBDK9cjKEgz = this.f1123.nextFloat();
   }

   public void m0925(WorldRenderContext var1, float var2) {
      if (f2862.field_1724 != null && this.m1451()) {
         class_243 var3 = f2862.field_1724.method_30950(var2);
         int var4 = Math.min(this.f0501.m1886(), 60);

         while(this.f0538.size() < var4) {
            com_sakura_ROOT.modules.C0166 var5 = new com_sakura_ROOT.modules.C0166();
            this.m1943(var5, var3);
            var5.gkNVzqwvqhtsBFghFMsm = this.f1123.nextFloat() * var5.SnZwvWJV7iwETJy;
            var5.dtXYqeqj9Bh4mMiedi4u49c4 += var5.G4fPy2VL5NWs * (double)var5.gkNVzqwvqhtsBFghFMsm * (double)0.5F;
            var5.T227aMnPkmfhuKW52HRhHmY += var5.saxuKK4JKPzqfrKoJw * (double)var5.gkNVzqwvqhtsBFghFMsm * (double)0.5F;
            var5.n4fcM6siMjWqM7d7VDV += var5.utymNWnkVx5Zw6KU * (double)var5.gkNVzqwvqhtsBFghFMsm * (double)0.5F;
            this.f0538.add(var5);
         }

         while(this.f0538.size() > var4) {
            this.f0538.remove(this.f0538.size() - 1);
         }

         float var18 = C0705.m0619();
         double var6 = (Double)this.f7886.m1445();
         double var8 = (double)2500.0F;

         for(com_sakura_ROOT.modules.C0166 var11 : this.f0538) {
            var11.gkNVzqwvqhtsBFghFMsm += var18;
            var11.dtXYqeqj9Bh4mMiedi4u49c4 += var11.G4fPy2VL5NWs * var6 * (double)var18;
            var11.T227aMnPkmfhuKW52HRhHmY += var11.saxuKK4JKPzqfrKoJw * var6 * (double)var18;
            var11.n4fcM6siMjWqM7d7VDV += var11.utymNWnkVx5Zw6KU * var6 * (double)var18;
            double var12 = var11.dtXYqeqj9Bh4mMiedi4u49c4 - var3.field_1352;
            double var14 = var11.T227aMnPkmfhuKW52HRhHmY - var3.field_1351;
            double var16 = var11.n4fcM6siMjWqM7d7VDV - var3.field_1350;
            if (!(var11.gkNVzqwvqhtsBFghFMsm >= var11.SnZwvWJV7iwETJy) && !(var14 < (double)-8.0F) && !(var12 * var12 + var14 * var14 + var16 * var16 > var8)) {
               this.m2832(var11);
            } else {
               this.m1943(var11, var3);
            }
         }

      } else {
         if (!this.m1451()) {
            this.f0538.clear();
         }

      }
   }

   private void m2832(com_sakura_ROOT.modules.C0166 var1) {
      byte var2 = 7;
      double var3 = 0.09 * (double)this.f1549.m2298();
      double[] var5 = new double[var2];
      double[] var6 = new double[var2];
      double[] var7 = new double[var2];
      float[] var8 = new float[var2];
      int[] var9 = new int[var2];
      int var10 = this.f3557.m2586(var1.VhjvRpBNhtBDK9cjKEgz);
      int var11 = C0067.m0957(var10, -1, 0.65F);
      float var12 = this.f8430.m2298();

      for(int var13 = 0; var13 < var2; ++var13) {
         int var14 = var2 - 1 - var13;
         var5[var13] = var1.dtXYqeqj9Bh4mMiedi4u49c4 - var1.G4fPy2VL5NWs * (double)var14 * var3;
         var6[var13] = var1.T227aMnPkmfhuKW52HRhHmY - var1.saxuKK4JKPzqfrKoJw * (double)var14 * var3;
         var7[var13] = var1.n4fcM6siMjWqM7d7VDV - var1.utymNWnkVx5Zw6KU * (double)var14 * var3;
         float var15 = 1.0F - (float)var14 / (float)var2;
         float var16 = (float)Math.pow((double)var15, 0.8);
         var8[var13] = var12 * 2.2F * (0.15F + 0.85F * var16);
         var9[var13] = C0067.m0399(var10, 0.75F * var15);
      }

      C0327.m2274(var5, var6, var7, var2, var8, var9, C0760.a);
      C0327.m1911(C0760.a, var1.dtXYqeqj9Bh4mMiedi4u49c4, var1.T227aMnPkmfhuKW52HRhHmY, var1.n4fcM6siMjWqM7d7VDV, var12 * 3.0F, 0.0F, C0067.m0399(var10, 0.6F), true);
      C0327.m1911(C0760.b, var1.dtXYqeqj9Bh4mMiedi4u49c4, var1.T227aMnPkmfhuKW52HRhHmY, var1.n4fcM6siMjWqM7d7VDV, var12 * 1.1F, 0.0F, var11, true);
   }

   static {
      f3821 = f2689[0];
      f5429 = f2689[1];
      f6203 = f2689[2];
      f5163 = f2689[3];
      f3028 = f2689[4];
      f6287 = f2689[5];
      f4967 = f2689[6];
      f5810 = f2689[7];
      f2403 = f2689[8];
      f1532 = f2689[9];
      f4446 = f2689[10];
      f7531 = new String[]{f3821, f5429, f6203, f5163, f3028, f6287, f4967, f5810, f2403, f1532, f4446};
      f5693 = f7531[0];
      f2001 = f7531[1];
      f6296 = f7531[2];
      f3003 = f7531[3];
      f7025 = f7531[4];
      f3479 = f7531[5];
      f0485 = f7531[6];
      f0348 = f7531[7];
      f4376 = f7531[8];
      f1155 = f7531[9];
      f0510 = f7531[10];
   }

   // $FF: synthetic method
   private static int m3215(int var0) {
      return var0 ^ 393017141;
   }
}
