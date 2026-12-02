package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0138;
import com.sakura.worldutil.C0705;
import com.sakura.worldutil.C0819;
import com.sakura.internal.C0994;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.render.C0327;
import com.sakura.render.C0354;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1657;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_761;
import org.joml.Quaternionf;

public class C0558 extends C0214 {
   private final C1004 PKjsEKUQWejuRhrcwzQ;
   private final C0918 f6990;
   private final C0918 f6336;
   private final C0918 f7320;
   private final C0918 f6121;
   private final C0918 f4941;
   private final C0918 f7169;
   private final C0365 f1493;
   private final C0365 f7940;
   private final C0365 f2608;
   private final C0365 f5646;
   private final C0702 f3594;
   private final Deque f2987;
   private final Map f3868;
   private final Random f2469;
   private static final class_2248[] f0147;
   // $FF: synthetic field
   private static final String[] f5136;
   // $FF: synthetic field
   private static final String f1222;
   // $FF: synthetic field
   private static final String f2257;
   // $FF: synthetic field
   private static final String f7466;
   // $FF: synthetic field
   private static final String f2682;
   // $FF: synthetic field
   private static final String f7848;
   // $FF: synthetic field
   private static final String f4819;
   // $FF: synthetic field
   private static final String f1741;
   // $FF: synthetic field
   private static final String f7518;
   // $FF: synthetic field
   private static final String f1231;
   // $FF: synthetic field
   private static final String f0861;
   // $FF: synthetic field
   private static final String f7550;
   // $FF: synthetic field
   private static final String f0088;
   // $FF: synthetic field
   private static final String f3685;
   // $FF: synthetic field
   private static final String f4931;
   // $FF: synthetic field
   private static final String f7138;
   // $FF: synthetic field
   private static final String f7056;
   // $FF: synthetic field
   private static final String f7361;
   // $FF: synthetic field
   private static final String f5972;
   // $FF: synthetic field
   private static final String f8435;
   // $FF: synthetic field
   private static final String f7168;
   // $FF: synthetic field
   private static final String f7067;
   // $FF: synthetic field
   private static final String f2173;
   // $FF: synthetic field
   private static final String f5137;
   // $FF: synthetic field
   private static final String f7641;
   // $FF: synthetic field
   private static final int f6944 = -498759463;
   // $FF: synthetic field
   private static final int f3268 = -561081125;
   // $FF: synthetic field
   private static final int f6382 = 172884931;
   // $FF: synthetic field
   private static final String[] f0114 = new String[]{"Bloom", "Flowers bloom in your footsteps", "Plants", "Meadow", "Roses", "Tulips", "Grass", "Mushrooms", "Crystals", "Random", "Spacing", " b", "Spread", "Per Step", "Size", "x", "Lifetime", "s", "Grow Time", "Sway", "Glow", "Bloom Sparkle", "Other Players", "Glow Color"};
   // $FF: synthetic field
   private static final String f7260;
   // $FF: synthetic field
   private static final String hpcZNSmqAsgghsM;
   // $FF: synthetic field
   private static final String f5639;
   // $FF: synthetic field
   private static final String f6950;
   // $FF: synthetic field
   private static final String f5840;
   // $FF: synthetic field
   private static final String f5405;
   // $FF: synthetic field
   private static final String f2946;
   // $FF: synthetic field
   private static final String f5271;
   // $FF: synthetic field
   private static final String f6340;
   // $FF: synthetic field
   private static final String f4395;
   // $FF: synthetic field
   private static final String f3335;
   // $FF: synthetic field
   private static final String kpzeoNprzDGUDm;
   // $FF: synthetic field
   private static final String f6669;
   // $FF: synthetic field
   private static final String f0824;
   // $FF: synthetic field
   private static final String f7395;
   // $FF: synthetic field
   private static final String f5129;
   // $FF: synthetic field
   private static final String f0273;
   // $FF: synthetic field
   private static final String f5250;
   // $FF: synthetic field
   private static final String f0867;
   // $FF: synthetic field
   private static final String f4002;
   // $FF: synthetic field
   private static final String f1212;
   // $FF: synthetic field
   private static final String f6261;
   // $FF: synthetic field
   private static final String f8434;
   // $FF: synthetic field
   private static final String f8166;

   public C0558() {
      super(f1222, f2257, C0418.a, C0574.B);
      this.PKjsEKUQWejuRhrcwzQ = (C1004)this.m1867(new C1004(f7466, f2682, new String[]{f2682, f7848, f4819, f1741, f7518, f1231, f0861}));
      this.f6990 = (C0918)this.m1867(new C0918(f7550, 0.7, 0.3, (double)2.0F, 0.05, f0088));
      this.f6336 = (C0918)this.m1867(new C0918(f3685, 0.35, (double)0.0F, (double)1.0F, 0.05));
      this.f7320 = (C0918)this.m1867(new C0918(f4931, (double)1.0F, (double)1.0F, (double)4.0F, (double)1.0F));
      this.f6121 = (C0918)this.m1867(new C0918(f7138, (double)1.0F, 0.4, (double)2.0F, 0.05, f7056));
      this.f4941 = (C0918)this.m1867(new C0918(f7361, (double)3.5F, (double)0.5F, (double)12.0F, (double)0.5F, f5972));
      this.f7169 = (C0918)this.m1867(new C0918(f8435, 0.4, 0.1, (double)2.0F, 0.05, f5972));
      this.f1493 = (C0365)this.m1867(new C0365(f7168, true));
      this.f7940 = (C0365)this.m1867(new C0365(f7067, false));
      this.f2608 = (C0365)this.m1867(new C0365(f2173, true));
      this.f5646 = (C0365)this.m1867(new C0365(f5137, false));
      this.f3594 = (C0702)this.m1867(new C0702(f7641, -4608513, true));
      this.f2987 = new ArrayDeque();
      this.f3868 = new HashMap();
      this.f2469 = new Random();
      C0702 var10000 = this.f3594;
      C0365 var10001 = this.f7940;
      Objects.requireNonNull(var10001);
      var10000.m1426(var10001::m0946);
   }

   public String m1624() {
      return (String)this.PKjsEKUQWejuRhrcwzQ.m1445();
   }

   protected void m0250() {
      this.f2987.clear();
      this.f3868.clear();
   }

   private class_2680 m1415() {
      String var1 = (String)this.PKjsEKUQWejuRhrcwzQ.m1445();
      byte var2 = -1;
      switch (var1.hashCode()) {
         case -1914822917:
            if (var1.equals(f7518)) {
               var2 = 3;
            }
            break;
         case -1854418717:
            if (var1.equals(f0861)) {
               var2 = 5;
            }
            break;
         case -1820702691:
            if (var1.equals(f1231)) {
               var2 = 4;
            }
            break;
         case -1778744735:
            if (var1.equals(f4819)) {
               var2 = 1;
            }
            break;
         case 69063062:
            if (var1.equals(f1741)) {
               var2 = 2;
            }
            break;
         case 79149284:
            if (var1.equals(f7848)) {
               var2 = 0;
            }
      }

      class_2680 var10000;
      switch (var2) {
         case 0:
            switch (this.f2469.nextInt(4)) {
               case 0:
                  var10000 = class_2246.field_10449.method_9564();
                  return var10000;
               case 1:
                  var10000 = class_2246.field_10270.method_9564();
                  return var10000;
               case 2:
                  var10000 = class_2246.field_10315.method_9564();
                  return var10000;
               default:
                  var10000 = class_2246.field_10430.method_9564();
                  return var10000;
            }
         case 1:
            switch (this.f2469.nextInt(4)) {
               case 0:
                  var10000 = class_2246.field_10270.method_9564();
                  return var10000;
               case 1:
                  var10000 = class_2246.field_10048.method_9564();
                  return var10000;
               case 2:
                  var10000 = class_2246.field_10156.method_9564();
                  return var10000;
               default:
                  var10000 = class_2246.field_10315.method_9564();
                  return var10000;
            }
         case 2:
            switch (this.f2469.nextInt(3)) {
               case 0:
                  var10000 = class_2246.field_10479.method_9564();
                  return var10000;
               case 1:
                  var10000 = class_2246.field_10112.method_9564();
                  return var10000;
               default:
                  var10000 = class_2246.field_10479.method_9564();
                  return var10000;
            }
         case 3:
            switch (this.f2469.nextInt(3)) {
               case 0:
                  var10000 = class_2246.field_10559.method_9564();
                  return var10000;
               case 1:
                  var10000 = class_2246.field_10251.method_9564();
                  return var10000;
               default:
                  var10000 = class_2246.field_22114.method_9564();
                  return var10000;
            }
         case 4:
            var10000 = null;
            break;
         case 5:
            var10000 = f0147[this.f2469.nextInt(f0147.length)].method_9564();
            break;
         default:
            switch (this.f2469.nextInt(8)) {
               case 0 -> var10000 = class_2246.field_10182.method_9564();
               case 1 -> var10000 = class_2246.field_10449.method_9564();
               case 2 -> var10000 = class_2246.field_9995.method_9564();
               case 3 -> var10000 = class_2246.field_10554.method_9564();
               case 4 -> var10000 = class_2246.field_10573.method_9564();
               case 5 -> var10000 = class_2246.field_10226.method_9564();
               case 6 -> var10000 = class_2246.field_10086.method_9564();
               default -> var10000 = class_2246.field_10479.method_9564();
            }
      }

      return var10000;
   }

   public void m1252() {
      if (f2862.field_1687 != null && f2862.field_1724 != null) {
         for(class_1657 var2 : f2862.field_1687.method_18456()) {
            if (var2 == f2862.field_1724 || this.f5646.m0946() && !(var2.method_5858(f2862.field_1724) > (double)2304.0F)) {
               double[] var3 = (double[])this.f3868.get(var2.method_5628());
               if (var3 == null) {
                  this.f3868.put(var2.method_5628(), new double[]{var2.method_23317(), var2.method_23321()});
               } else {
                  double var4 = var2.method_23317() - var3[0];
                  double var6 = var2.method_23321() - var3[1];
                  double var8 = Math.hypot(var4, var6);
                  if (var2.method_24828() && !var2.method_7325() && !(var8 > (double)4.0F)) {
                     if (var8 >= (double)this.f6990.m2298()) {
                        var3[0] = var2.method_23317();
                        var3[1] = var2.method_23321();

                        for(int var10 = 0; var10 < this.f7320.m1886(); ++var10) {
                           this.m1481(var2.method_23317() + (this.f2469.nextDouble() - (double)0.5F) * (double)this.f6336.m2298(), var2.method_23318(), var2.method_23321() + (this.f2469.nextDouble() - (double)0.5F) * (double)this.f6336.m2298());
                        }
                     }
                  } else {
                     var3[0] = var2.method_23317();
                     var3[1] = var2.method_23321();
                  }
               }
            }
         }

         if (this.f3868.size() > 64) {
            this.f3868.clear();
         }

         int var11 = Math.min(400, C0834.m2285());

         while(this.f2987.size() > var11) {
            this.f2987.pollFirst();
         }

      }
   }

   private void m1481(double var1, double var3, double var5) {
      if (f2862.field_1687 != null) {
         class_2338.class_2339 var7 = new class_2338.class_2339();
         int var8 = (int)Math.floor(var1);
         int var9 = (int)Math.floor(var5);
         int var10 = (int)Math.floor(var3 + 0.01);
         double var11 = Double.NaN;
         int var13 = 15728880;

         for(int var14 = 1; var14 >= -3; --var14) {
            var7.method_10103(var8, var10 + var14 - 1, var9);
            class_2680 var15 = f2862.field_1687.method_8320(var7);
            if (var15.method_26216() && f2862.field_1687.method_8320(var7.method_10084()).method_26220(f2862.field_1687, var7.method_10084()).method_1110()) {
               var11 = (double)(var10 + var14);
               var13 = class_761.method_23794(f2862.field_1687, var7.method_10084());
               break;
            }
         }

         if (!Double.isNaN(var11)) {
            com_sakura_ROOT.modules.C0147 var16 = new com_sakura_ROOT.modules.C0147();
            var16.ftDzG6DGf554MCeRnSGKJr = var1;
            var16.CiUDPuUhZX8etSPxBygAvo = var11;
            var16.ijZ4oc8cZ5rE = var5;
            var16.XwFX8EduzLDVJtMeqiBY = this.PKjsEKUQWejuRhrcwzQ.m0707(f1231);
            var16.V3ECPdRTqpDmbezeqNTyv = var16.XwFX8EduzLDVJtMeqiBY ? null : this.m1415();
            var16.yut77H3upuxLR3tkABe = var13;
            var16.esc2tPEpCBUQTqk5 = (float)C0705.m1166();
            var16.itW9g9vSETHPCk = this.f2469.nextFloat() * 6.28F;
            var16.vqGVZE8o3WBC3u9M9gnqKr = C0819.m0946() ? C0819.m0511(this.f2469.nextFloat()) : this.f3594.m2586(this.f2469.nextFloat());
            this.f2987.addLast(var16);
            if (this.f2608.m0946()) {
               for(int var17 = 0; var17 < 3; ++var17) {
               }
            }

         }
      }
   }

   public void m0925(WorldRenderContext var1, float var2) {
      double var3 = C0705.m1166();
      float var5 = this.f4941.m2298();
      float var6 = this.f7169.m2298();
      float var7 = this.f6121.m2298();
      Quaternionf var8 = new Quaternionf();
      Iterator var9 = this.f2987.iterator();

      while(var9.hasNext()) {
         com_sakura_ROOT.modules.C0147 var10 = (com_sakura_ROOT.modules.C0147)var9.next();
         float var11 = (float)(var3 - (double)var10.esc2tPEpCBUQTqk5);
         if (var11 > var5) {
            var9.remove();
         } else {
            float var12 = Math.min(1.0F, var11 / var6);
            float var13 = var11 > var5 - 0.6F ? (var5 - var11) / 0.6F : 1.0F;
            float var14 = C0138.m0834(var12) * var13 * var7;
            if (!(var14 <= 0.02F)) {
               float var15 = this.f1493.m0946() ? (float)Math.sin(var3 * 1.6 + (double)var10.itW9g9vSETHPCk) * 0.12F : 0.0F;
               if (var10.XwFX8EduzLDVJtMeqiBY) {
                  var8.identity().rotateY((float)var3 * 0.6F + var10.itW9g9vSETHPCk).rotateX(0.3F);
                  C0327.BNTrkfYYJnCJ(C0354.c, var10.ftDzG6DGf554MCeRnSGKJr, var10.CiUDPuUhZX8etSPxBygAvo + (double)var14 * 0.4, var10.ijZ4oc8cZ5rE, var14 * 0.5F, var8, C0067.m0399(var10.vqGVZE8o3WBC3u9M9gnqKr, 0.4F), C0067.m0957(var10.vqGVZE8o3WBC3u9M9gnqKr, -1, 0.5F), 0.02F);
                  C0327.m1911(C0760.a, var10.ftDzG6DGf554MCeRnSGKJr, var10.CiUDPuUhZX8etSPxBygAvo + (double)var14 * 0.4, var10.ijZ4oc8cZ5rE, var14, 0.0F, C0067.m0399(var10.vqGVZE8o3WBC3u9M9gnqKr, 0.4F), true);
               } else {
                  var8.identity().rotateZ(var15);
                  C0327.m2833(var10.V3ECPdRTqpDmbezeqNTyv, var10.ftDzG6DGf554MCeRnSGKJr, var10.CiUDPuUhZX8etSPxBygAvo + (double)var14 * (double)0.5F, var10.ijZ4oc8cZ5rE, var14, var15 != 0.0F ? var8 : null, var10.yut77H3upuxLR3tkABe);
                  if (this.f7940.m0946()) {
                     C0327.m2879(C0760.a, var10.ftDzG6DGf554MCeRnSGKJr, var10.CiUDPuUhZX8etSPxBygAvo + 0.02, var10.ijZ4oc8cZ5rE, var14 * 1.4F, 0.0F, C0067.m0399(var10.vqGVZE8o3WBC3u9M9gnqKr, 0.3F * var13), true);
                  }

                  if (this.f2608.m0946() && var12 < 1.0F) {
                     float var16 = 1.0F - var12;

                     for(int var17 = 0; var17 < 3; ++var17) {
                        double var18 = (double)var10.itW9g9vSETHPCk + (double)var17 * 2.09 + (double)(var11 * 6.0F);
                        C0327.m1911(C0760.l, var10.ftDzG6DGf554MCeRnSGKJr + Math.cos(var18) * (double)var14 * (double)0.5F, var10.CiUDPuUhZX8etSPxBygAvo + (double)var14 * ((double)0.5F + (double)var12 * (double)0.5F), var10.ijZ4oc8cZ5rE + Math.sin(var18) * (double)var14 * (double)0.5F, 0.12F * var16, (float)var18, C0067.m0399(C0067.m0957(var10.vqGVZE8o3WBC3u9M9gnqKr, -1, 0.4F), var16), true);
                     }
                  }
               }
            }
         }
      }

   }

   static {
      f7260 = f0114[0];
      hpcZNSmqAsgghsM = f0114[1];
      f5639 = f0114[2];
      f6950 = f0114[3];
      f5840 = f0114[4];
      f5405 = f0114[5];
      f2946 = f0114[6];
      f5271 = f0114[7];
      f6340 = f0114[8];
      f4395 = f0114[9];
      f3335 = f0114[10];
      kpzeoNprzDGUDm = f0114[11];
      f6669 = f0114[12];
      f0824 = f0114[13];
      f7395 = f0114[14];
      f5129 = f0114[15];
      f0273 = f0114[16];
      f5250 = f0114[17];
      f0867 = f0114[18];
      f4002 = f0114[19];
      f1212 = f0114[20];
      f6261 = f0114[21];
      f8434 = f0114[22];
      f8166 = f0114[23];
      f5136 = new String[]{f7260, hpcZNSmqAsgghsM, f5639, f6950, f5840, f5405, f2946, f5271, f6340, f4395, f3335, kpzeoNprzDGUDm, f6669, f0824, f7395, f5129, f0273, f5250, f0867, f4002, f1212, f6261, f8434, f8166};
      f1222 = f5136[0];
      f2257 = f5136[1];
      f7466 = f5136[2];
      f2682 = f5136[3];
      f7848 = f5136[4];
      f4819 = f5136[5];
      f1741 = f5136[6];
      f7518 = f5136[7];
      f1231 = f5136[8];
      f0861 = f5136[9];
      f7550 = f5136[10];
      f0088 = f5136[11];
      f3685 = f5136[12];
      f4931 = f5136[13];
      f7138 = f5136[14];
      f7056 = f5136[15];
      f7361 = f5136[16];
      f5972 = f5136[17];
      f8435 = f5136[18];
      f7168 = f5136[19];
      f7067 = f5136[20];
      f2173 = f5136[21];
      f5137 = f5136[22];
      f7641 = f5136[23];
      f0147 = new class_2248[]{class_2246.field_10182, class_2246.field_10449, class_2246.field_10086, class_2246.field_10226, class_2246.field_10573, class_2246.field_10270, class_2246.field_10048, class_2246.field_10156, class_2246.field_10315, class_2246.field_10554, class_2246.field_9995, class_2246.field_10548, class_2246.field_10479, class_2246.field_10559};
   }

   // $FF: synthetic method
   private static int m1138(int var0) {
      return var0 ^ -687531094;
   }

   // $FF: synthetic method
   private static int m3286(int var0) {
      return var0 ^ 2109096856;
   }

   // $FF: synthetic method
   private static int m0880(int var0) {
      return var0 ^ -335845246;
   }
}
