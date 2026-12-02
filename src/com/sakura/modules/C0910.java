package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.internal.C0871;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_243;

public class C0910 extends C0586 {
   private final C1004 f5492;
   private final C0918 f7763;
   private final C0918 f1576;
   private final C0918 f8095;
   private final C0918 f4718;
   private final C0365 f6226;
   private final C0918 f3823;
   private final C0918 f1316;
   private final C0365 f3558;
   private final C0702 f2171;
   private final List f3651;
   private final List f0034;
   private final List f8037;
   private final Random f3116;
   // $FF: synthetic field
   private static final String[] f2366;
   // $FF: synthetic field
   private static final String f1834;
   // $FF: synthetic field
   private static final String f1378;
   // $FF: synthetic field
   private static final String f2280;
   // $FF: synthetic field
   private static final String f6134;
   // $FF: synthetic field
   private static final String h36xc4rcorcad;
   // $FF: synthetic field
   private static final String f3460;
   // $FF: synthetic field
   private static final String f6182;
   // $FF: synthetic field
   private static final String f4293;
   // $FF: synthetic field
   private static final String f2511;
   // $FF: synthetic field
   private static final String f4095;
   // $FF: synthetic field
   private static final String f5081;
   // $FF: synthetic field
   private static final String f5051;
   // $FF: synthetic field
   private static final String knLAKsiTciiej;
   // $FF: synthetic field
   private static final String f5034;
   // $FF: synthetic field
   private static final String f4922;
   // $FF: synthetic field
   private static final String f7198;
   // $FF: synthetic field
   private static final String f2378;
   // $FF: synthetic field
   private static final String f1418;
   // $FF: synthetic field
   private static final int f6346 = -354399545;
   // $FF: synthetic field
   private static final String[] f6425 = C0871.m0043("LQkDKaQzqlXsQbmuSN9+B1OL2yUAoh9YdvL2E4voPY8z/mW3eqkNPF6J3nYdcvAP93UKEOotqp2bUKoP5L7cGvAL3TojUH7+fyKOyzs/OguoZYrRAg7KNFDiHynkV9fobTg1UQTJcUPb8r9NDcrfyav7VfmELibdhUq7WW7y+mvbefCkyWjocsNH80c9L4Q1VC69GY18Q6CtfcTECV8aWqEUArvrI22hqBiOYWxQNgeb1YQu4enGuypiFg+dfMQ8IWZt+CoMOR1qUgFgoUtiEWEk7Sn8dp9QdXGMYyTvNt6Rs1higvmXOJeq05L2T7ool7Sxe85tQU34vfAwksmmJbD1BJIwu3wgZdlUI8oREbu021b1+WMA3tJGBSxWozzg/yF6xUpgn6Od1JFkv0aQl37L4pozZY9O3YhdVE8Acg0KHVRLQO5A89BDRIxPKPKli2lcMMdujsPB7v53iBLQPeDqaB5qepPtiJCdr6hp7J6XkNxttBxqbWRFYtZA9FYX9BzcRDH6CaKofKjRkxYusc/j");
   // $FF: synthetic field
   private static final String f4394;
   // $FF: synthetic field
   private static final String f4282;
   // $FF: synthetic field
   private static final String f3340;
   // $FF: synthetic field
   private static final String f2349;
   // $FF: synthetic field
   private static final String f0623;
   // $FF: synthetic field
   private static final String f3018;
   // $FF: synthetic field
   private static final String f7939;
   // $FF: synthetic field
   private static final String f4098;
   // $FF: synthetic field
   private static final String f5434;
   // $FF: synthetic field
   private static final String f2495;
   // $FF: synthetic field
   private static final String f7093;
   // $FF: synthetic field
   private static final String f2918;
   // $FF: synthetic field
   private static final String f2514;
   // $FF: synthetic field
   private static final String f2222;
   // $FF: synthetic field
   private static final String f0090;
   // $FF: synthetic field
   private static final String f2445;
   // $FF: synthetic field
   private static final String f7900;
   // $FF: synthetic field
   private static final String f1295;

   public C0910() {
      super(f1834, f1378, C0418.a, C0574.s);
      this.f5492 = (C1004)this.m1867(new C1004(f2280, f6134, new String[]{f6134, h36xc4rcorcad, f3460}));
      this.f7763 = (C0918)this.m1867(new C0918(f6182, (double)2.0F, (double)0.0F, (double)6.0F, (double)1.0F));
      this.f1576 = (C0918)this.m1867(new C0918(f4293, 0.35, 0.05, (double)1.0F, 0.05));
      this.f8095 = (C0918)this.m1867(new C0918(f2511, (double)1.0F, 0.3, (double)3.0F, 0.05, f4095));
      this.f4718 = (C0918)this.m1867(new C0918(f5081, 0.3, 0.1, 1.2, 0.05, f5051));
      this.f6226 = (C0365)this.m1867(new C0365(knLAKsiTciiej, true));
      this.f3823 = (C0918)this.m1867(new C0918(f5034, (double)2.0F, (double)0.0F, (double)5.0F, (double)1.0F));
      this.f1316 = (C0918)this.m1867(new C0918(f4922, (double)5.0F, (double)2.0F, (double)10.0F, (double)0.5F, f7198));
      this.f3558 = (C0365)this.m1867(new C0365(f2378, true));
      this.f2171 = (C0702)this.m1867(new C0702(f1418, -7350017, false));
      this.f3651 = new ArrayList();
      this.f0034 = new ArrayList();
      this.f8037 = new ArrayList();
      this.f3116 = new Random();
      this.f1316.m1426(() -> this.f3823.m1886() > 0);
   }

   public String m1624() {
      return (String)this.f5492.m1445();
   }

   protected void m0250() {
      this.f3651.clear();
      this.f0034.clear();
      this.f8037.clear();
   }

   public void m2892(class_1297 var1) {
      if (f2862.field_1724 != null && f2862.field_1687 != null) {
         double var2 = C0705.m1166();
         if (!this.f5492.m0707(h36xc4rcorcad)) {
            com_sakura_ROOT.modules.C0915 var4 = new com_sakura_ROOT.modules.C0915();
            var4.Sj2GcaanMCkmYM = f2862.field_1724;
            var4.oPrxa6yi7dUcwq = var1;
            var4.PStGughL8VR9jym = var2;
            var4.VqNA3p33GX4TV = this.f3116.nextLong();
            this.f3651.add(var4);
         }

         if (!this.f5492.m0707(f6134)) {
            com_sakura_ROOT.modules.C0915 var11 = new com_sakura_ROOT.modules.C0915();
            var11.oPrxa6yi7dUcwq = var1;
            var11.tmE9CFx8yWsKdg6L9Vb = true;
            var11.PStGughL8VR9jym = var2;
            var11.VqNA3p33GX4TV = this.f3116.nextLong();
            var11.V6aEE4FiJRiry = new class_243(var1.method_23317() + (this.f3116.nextDouble() - (double)0.5F) * (double)4.0F, var1.method_23318() + (double)16.0F, var1.method_23321() + (this.f3116.nextDouble() - (double)0.5F) * (double)4.0F);
            this.f3651.add(var11);
         }

         int var12 = this.f3823.m1886();
         if (var12 > 0) {
            double var5 = (Double)this.f1316.m1445();
            List var7 = f2862.field_1687.method_8390(class_1309.class, var1.method_5829().method_1014(var5), (var1x) -> var1x != var1 && var1x != f2862.field_1724 && var1x.method_5805());
            var7.sort(Comparator.comparingDouble((var1x) -> var1x.method_5858(var1)));
            class_1297 var8 = var1;

            for(int var9 = 0; var9 < Math.min(var12, var7.size()); ++var9) {
               com_sakura_ROOT.modules.C0915 var10 = new com_sakura_ROOT.modules.C0915();
               var10.Sj2GcaanMCkmYM = var8;
               var10.oPrxa6yi7dUcwq = (class_1297)var7.get(var9);
               var10.PStGughL8VR9jym = var2;
               var10.xfJUdpjEc7Aa = 0.06 * (double)(var9 + 1);
               var10.VqNA3p33GX4TV = this.f3116.nextLong();
               this.f3651.add(var10);
               var8 = (class_1297)var7.get(var9);
            }
         }

         while(this.f3651.size() > 40) {
            this.f3651.remove(0);
         }

      }
   }

   private class_243 m0420(float var1) {
      class_243 var2 = f2862.field_1724.method_5836(var1);
      class_243 var3 = f2862.field_1724.method_5828(var1);
      double var4 = Math.toRadians((double)f2862.field_1724.method_5705(var1));
      double var6 = -Math.cos(var4);
      double var8 = -Math.sin(var4);
      return var2.method_1019(var3.method_1021((double)0.5F)).method_1031(var6 * 0.3, -0.35, var8 * 0.3);
   }

   private static class_243 m0660(class_1297 var0, float var1) {
      class_243 var2 = var0.method_30950(var1);
      return var2.method_1031((double)0.0F, (double)var0.method_17682() * 0.55, (double)0.0F);
   }

   public void m0925(WorldRenderContext var1, float var2) {
      double var3 = C0705.m1166();
      float var5 = this.f4718.m2298();
      int var6 = this.f2171.m2586(0.0F);
      Iterator var7 = this.f3651.iterator();

      while(var7.hasNext()) {
         com_sakura_ROOT.modules.C0915 var8 = (com_sakura_ROOT.modules.C0915)var7.next();
         double var9 = var3 - var8.PStGughL8VR9jym - var8.xfJUdpjEc7Aa;
         if (!(var9 < (double)0.0F)) {
            float var11 = (float)(var9 / (double)var5);
            if (var11 >= 1.0F) {
               var7.remove();
            } else {
               class_243 var12;
               class_243 var13;
               if (var8.tmE9CFx8yWsKdg6L9Vb) {
                  var12 = var8.V6aEE4FiJRiry;
                  var13 = var8.oPrxa6yi7dUcwq.method_30950(var2).method_1031((double)0.0F, (double)var8.oPrxa6yi7dUcwq.method_17682(), (double)0.0F);
               } else {
                  var12 = var8.Sj2GcaanMCkmYM == f2862.field_1724 ? this.m0420(var2) : m0660(var8.Sj2GcaanMCkmYM, var2);
                  var13 = m0660(var8.oPrxa6yi7dUcwq, var2);
               }

               if (!var8.CpAWXyCcLVBTZ7H3sCzMk) {
                  var8.CpAWXyCcLVBTZ7H3sCzMk = true;
                  if (this.f3558.m0946()) {
                     this.m2310(var13);
                     class_243 var14 = var8.oPrxa6yi7dUcwq.method_30950(var2);
                     this.f8037.add(new double[]{var14.field_1352, var14.field_1351, var14.field_1350, var3});
                  }
               }

               long var22 = this.f6226.m0946() ? var8.VqNA3p33GX4TV + (long)(var3 * (double)20.0F) : var8.VqNA3p33GX4TV;
               float var16 = (1.0F - var11) * (this.f6226.m0946() ? 0.65F + 0.35F * (new Random(var22)).nextFloat() : 1.0F);
               this.m3306(var12, var13, var22, var16, var6, var8.tmE9CFx8yWsKdg6L9Vb ? 1.6F : 1.0F);
            }
         }
      }

      Iterator var17 = this.f8037.iterator();

      while(var17.hasNext()) {
         double[] var18 = (double[])var17.next();
         float var10 = (float)((var3 - var18[3]) / 0.6);
         if (var10 >= 1.0F) {
            var17.remove();
         } else {
            C0327.m0090(var18[0], var18[1] + 0.04, var18[2], 0.3F + var10 * 1.6F, 0.3F, C0067.m0399(var6, (1.0F - var10) * 0.8F), C0760.a, 0.0F);
            C0327.m2879(C0760.a, var18[0], var18[1] + 0.03, var18[2], 1.8F, 0.0F, C0067.m0399(var6, (1.0F - var10) * 0.5F), true);
         }
      }

      float var19 = C0705.m0619();
      Iterator var20 = this.f0034.iterator();

      while(var20.hasNext()) {
         C0241 var21 = (C0241)var20.next();
         if (!var21.m0657(var19, 6.0F, true)) {
            var20.remove();
         } else {
            C0327.m1911(C0760.l, var21.f2710, var21.f1535, var21.f4039, var21.f8113, var21.f6615, C0067.m0399(C0067.m0957(var6, -1, 0.5F), var21.m2568()), true);
         }
      }

   }

   private void m2310(class_243 var1) {
      for(int var2 = 0; var2 < 14; ++var2) {
         C0241 var3 = new C0241();
         var3.f2710 = var1.field_1352;
         var3.f1535 = var1.field_1351;
         var3.f4039 = var1.field_1350;
         double var4 = this.f3116.nextDouble() * Math.PI * (double)2.0F;
         double var6 = (this.f3116.nextDouble() - 0.3) * Math.PI * 0.8;
         double var8 = (double)3.0F + this.f3116.nextDouble() * (double)4.0F;
         var3.f5211 = Math.cos(var4) * Math.cos(var6) * var8;
         var3.f0528 = Math.sin(var6) * var8 + (double)1.5F;
         var3.f4740 = Math.sin(var4) * Math.cos(var6) * var8;
         var3.f3370 = 0.3F + this.f3116.nextFloat() * 0.4F;
         var3.f8113 = 0.12F + this.f3116.nextFloat() * 0.1F;
         var3.f0231 = (this.f3116.nextFloat() - 0.5F) * 12.0F;
         this.f0034.add(var3);
      }

      while(this.f0034.size() > 300) {
         this.f0034.remove(0);
      }

   }

   private void m3306(class_243 var1, class_243 var2, long var3, float var5, int var6, float var7) {
      Random var8 = new Random(var3);
      List var9 = m1685(var1, var2, var8, (Double)this.f1576.m1445());
      this.m2781(var9, var5, var6, var7);
      int var10 = this.f7763.m1886();

      for(int var11 = 0; var11 < var10; ++var11) {
         int var12 = 2 + var8.nextInt(Math.max(1, var9.size() - 5));
         class_243 var13 = (class_243)var9.get(var12);
         class_243 var14 = var2.method_1020(var1);
         double var15 = var14.method_1033() * (0.2 + var8.nextDouble() * (double)0.25F);
         class_243 var17 = (new class_243(var8.nextDouble() - (double)0.5F, var8.nextDouble() - (double)0.5F, var8.nextDouble() - (double)0.5F)).method_1029();
         class_243 var18 = var13.method_1019(var14.method_1029().method_1021(var15 * 0.6).method_1019(var17.method_1021(var15)));
         this.m2781(m1685(var13, var18, var8, (Double)this.f1576.m1445() * 1.2), var5 * 0.7F, var6, var7 * 0.55F);
      }

   }

   private static List m1685(class_243 var0, class_243 var1, Random var2, double var3) {
      byte var5 = 17;
      class_243[] var6 = new class_243[var5];
      var6[0] = var0;
      var6[var5 - 1] = var1;
      double var7 = var0.method_1022(var1);

      for(int var9 = var5 - 1; var9 > 1; var9 /= 2) {
         double var10 = var7 * var3 * (double)0.5F * (double)var9 / (double)(var5 - 1);

         for(int var12 = var9 / 2; var12 < var5 - 1; var12 += var9) {
            class_243 var13 = var6[var12 - var9 / 2].method_1019(var6[var12 + var9 / 2]).method_1021((double)0.5F);
            var6[var12] = var13.method_1031((var2.nextDouble() - (double)0.5F) * var10 * (double)2.0F, (var2.nextDouble() - (double)0.5F) * var10 * (double)2.0F, (var2.nextDouble() - (double)0.5F) * var10 * (double)2.0F);
         }
      }

      return List.of(var6);
   }

   private void m2781(List var1, float var2, int var3, float var4) {
      int var5 = var1.size();
      double[] var6 = new double[var5];
      double[] var7 = new double[var5];
      double[] var8 = new double[var5];
      float[] var9 = new float[var5];
      float[] var10 = new float[var5];
      int[] var11 = new int[var5];
      int[] var12 = new int[var5];
      float var13 = this.f8095.m2298() * var4;

      for(int var14 = 0; var14 < var5; ++var14) {
         class_243 var15 = (class_243)var1.get(var14);
         var6[var14] = var15.field_1352;
         var7[var14] = var15.field_1351;
         var8[var14] = var15.field_1350;
         var9[var14] = 0.35F * var13;
         var10[var14] = 0.07F * var13;
         var11[var14] = C0067.m0399(var3, var2 * 0.6F);
         var12[var14] = C0067.m0399(C0067.m0957(var3, -1, 0.8F), var2);
      }

      C0327.m2274(var6, var7, var8, var5, var9, var11, C0760.a);
      C0327.m2274(var6, var7, var8, var5, var10, var12, C0760.b);
   }

   static {
      f4394 = f6425[0];
      f4282 = f6425[1];
      f3340 = f6425[2];
      f2349 = f6425[3];
      f0623 = f6425[4];
      f3018 = f6425[5];
      f7939 = f6425[6];
      f4098 = f6425[7];
      f5434 = f6425[8];
      f2495 = f6425[9];
      f7093 = f6425[10];
      f2918 = f6425[11];
      f2514 = f6425[12];
      f2222 = f6425[13];
      f0090 = f6425[14];
      f2445 = f6425[15];
      f7900 = f6425[16];
      f1295 = f6425[17];
      f2366 = new String[]{f4394, f4282, f3340, f2349, f0623, f3018, f7939, f4098, f5434, f2495, f7093, f2918, f2514, f2222, f0090, f2445, f7900, f1295};
      f1834 = f2366[0];
      f1378 = f2366[1];
      f2280 = f2366[2];
      f6134 = f2366[3];
      h36xc4rcorcad = f2366[4];
      f3460 = f2366[5];
      f6182 = f2366[6];
      f4293 = f2366[7];
      f2511 = f2366[8];
      f4095 = f2366[9];
      f5081 = f2366[10];
      f5051 = f2366[11];
      knLAKsiTciiej = f2366[12];
      f5034 = f2366[13];
      f4922 = f2366[14];
      f7198 = f2366[15];
      f2378 = f2366[16];
      f1418 = f2366[17];
   }

   // $FF: synthetic method
   private static int m0578(int var0) {
      return var0 ^ 1560159048;
   }
}
