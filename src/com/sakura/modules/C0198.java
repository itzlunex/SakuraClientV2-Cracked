package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.internal.C1027;
import com.sakura.util.C0314;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.render.C0327;
import com.sakura.render.C0354;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1297;
import org.joml.Quaternionf;

public class C0198 extends C0916 {
   static final List f6991;
   private final C0314 f1444;
   private final C0918 f2967;
   private final C0918 f5041;
   private final C0918 f4373;
   private final C0918 f0195;
   private final C0918 f1286;
   private final C0365 f7880;
   private final C0365 f6892;
   private final C0918 f1223;
   private final C0702 f0744;
   private final List f7230;
   private final Random f4382;
   // $FF: synthetic field
   private static final String[] f7439;
   // $FF: synthetic field
   private static final String f0762;
   // $FF: synthetic field
   private static final String f6258;
   // $FF: synthetic field
   private static final String f1321;
   // $FF: synthetic field
   private static final String f8035;
   // $FF: synthetic field
   private static final String f1533;
   // $FF: synthetic field
   private static final String f7995;
   // $FF: synthetic field
   private static final String f0745;
   // $FF: synthetic field
   private static final String f1293;
   // $FF: synthetic field
   private static final String f1463;
   // $FF: synthetic field
   private static final String f7291;
   // $FF: synthetic field
   private static final String f4045;
   // $FF: synthetic field
   private static final String f3281;
   // $FF: synthetic field
   private static final String f6463;
   // $FF: synthetic field
   private static final String f7329;
   // $FF: synthetic field
   private static final String f6160;
   // $FF: synthetic field
   private static final String f1521;
   // $FF: synthetic field
   private static final String f8270;
   // $FF: synthetic field
   private static final String f7165;
   // $FF: synthetic field
   private static final String f6586;
   // $FF: synthetic field
   private static final String f4575;
   // $FF: synthetic field
   private static final String f4481;
   // $FF: synthetic field
   private static final String f2194;
   // $FF: synthetic field
   private static final String f5260;
   // $FF: synthetic field
   private static final String f6912;
   // $FF: synthetic field
   private static final int f4358 = -2013603341;
   // $FF: synthetic field
   private static final int f3358 = 895654501;
   // $FF: synthetic field
   private static final int f2727 = 1015675506;
   // $FF: synthetic field
   private static final String[] f4786 = new String[]{"Hit Particles", "3D cubes and stars on impact", "Shapes", "Cubes 3D", "Pyramids 3D", "Sparkles", "Count", "Size", "Lifetime", "s", "Velocity", "Gravity", "Collide", "Glow", "Opacity", "Color", "Hearts", "Moons", "Orbs", "Snowflakes", "Petals", "Butterflies", "Diamonds 3D", "Stars"};
   // $FF: synthetic field
   private static final String f1410;
   // $FF: synthetic field
   private static final String f0460;
   // $FF: synthetic field
   private static final String f3237;
   // $FF: synthetic field
   private static final String f4746;
   // $FF: synthetic field
   private static final String f4217;
   // $FF: synthetic field
   private static final String f2695;
   // $FF: synthetic field
   private static final String f7204;
   // $FF: synthetic field
   private static final String f1667;
   // $FF: synthetic field
   private static final String f6754;
   // $FF: synthetic field
   private static final String f7354;
   // $FF: synthetic field
   private static final String f3218;
   // $FF: synthetic field
   private static final String f1361;
   // $FF: synthetic field
   private static final String f3012;
   // $FF: synthetic field
   private static final String f6235;
   // $FF: synthetic field
   private static final String f1238;
   // $FF: synthetic field
   private static final String f0410;
   // $FF: synthetic field
   private static final String f3165;
   // $FF: synthetic field
   private static final String f4647;
   // $FF: synthetic field
   private static final String f1443;
   // $FF: synthetic field
   private static final String f4782;
   // $FF: synthetic field
   private static final String f6678;
   // $FF: synthetic field
   private static final String f6707;
   // $FF: synthetic field
   private static final String f5882;
   // $FF: synthetic field
   private static final String f0015;

   public C0198() {
      super(f0762, f6258, C0418.a, C0574.y);
      this.f1444 = (C0314)this.m1867(new C0314(f1321, f6991, new String[]{f8035, f1533, f7995}));
      this.f2967 = (C0918)this.m1867(new C0918(f0745, (double)14.0F, (double)1.0F, (double)40.0F, (double)1.0F));
      this.f5041 = (C0918)this.m1867(new C0918(f1293, 0.26, 0.05, (double)1.0F, 0.01));
      this.f4373 = (C0918)this.m1867(new C0918(f1463, 1.4, 0.3, (double)4.0F, 0.1, f7291));
      this.f0195 = (C0918)this.m1867(new C0918(f4045, (double)1.0F, 0.1, (double)3.0F, 0.1));
      this.f1286 = (C0918)this.m1867(new C0918(f3281, 0.35, (double)0.0F, (double)3.0F, 0.05));
      this.f7880 = (C0365)this.m1867(new C0365(f6463, true));
      this.f6892 = (C0365)this.m1867(new C0365(f7329, true));
      this.f1223 = (C0918)this.m1867(new C0918(f6160, (double)1.0F, 0.1, (double)1.0F, 0.05));
      this.f0744 = (C0702)this.m1867(new C0702(f1521, -1, true));
      this.f7230 = new ArrayList();
      this.f4382 = new Random();
   }

   static C0760 m2469(String var0) {
      byte var2 = -1;
      switch (var0.hashCode()) {
         case -2137389811:
            if (var0.equals(f8270)) {
               var2 = 0;
            }
            break;
         case -1907807159:
            if (var0.equals(f4481)) {
               var2 = 5;
            }
            break;
         case -255898063:
            if (var0.equals(f2194)) {
               var2 = 6;
            }
            break;
         case 2466196:
            if (var0.equals(f6586)) {
               var2 = 3;
            }
            break;
         case 74528114:
            if (var0.equals(f7165)) {
               var2 = 2;
            }
            break;
         case 1057836929:
            if (var0.equals(f4575)) {
               var2 = 4;
            }
            break;
         case 2126137917:
            if (var0.equals(f7995)) {
               var2 = 1;
            }
      }

      C0760 var10000;
      switch (var2) {
         case 0 -> var10000 = C0760.d;
         case 1 -> var10000 = C0760.l;
         case 2 -> var10000 = C0760.e;
         case 3 -> var10000 = C0760.b;
         case 4 -> var10000 = C0760.g;
         case 5 -> var10000 = C0760.h;
         case 6 -> var10000 = C0760.o;
         default -> var10000 = C0760.c;
      }

      return var10000;
   }

   public void m2892(class_1297 var1) {
      List var2 = this.f1444.m1670();
      if (!var2.isEmpty()) {
         float var3 = var1.method_17681();
         float var4 = var1.method_17682();

         for(int var5 = 0; var5 < this.f2967.m1886(); ++var5) {
            com_sakura_ROOT.modules.C0965 var6 = new com_sakura_ROOT.modules.C0965();
            String var7 = (String)var2.get(this.f4382.nextInt(var2.size()));
            byte var9 = -1;
            switch (var7.hashCode()) {
               case -1612461458:
                  if (var7.equals(f1533)) {
                     var9 = 1;
                  }
                  break;
               case -655637390:
                  if (var7.equals(f5260)) {
                     var9 = 2;
                  }
                  break;
               case 170314515:
                  if (var7.equals(f8035)) {
                     var9 = 0;
                  }
            }

            C0354 var10001;
            switch (var9) {
               case 0 -> var10001 = C0354.a;
               case 1 -> var10001 = C0354.b;
               case 2 -> var10001 = C0354.c;
               default -> var10001 = null;
            }

            var6.xEjvwH8dKusQ = var10001;
            var6.f5660 = var6.xEjvwH8dKusQ == null ? m2469(var7) : C0760.a;
            var6.f2710 = var1.method_23317() + (this.f4382.nextDouble() - (double)0.5F) * (double)var3;
            var6.f1535 = var1.method_23318() + (double)var4 * (0.3 + this.f4382.nextDouble() * 0.6);
            var6.f4039 = var1.method_23321() + (this.f4382.nextDouble() - (double)0.5F) * (double)var3;
            double var8 = (Double)this.f0195.m1445() * (1.2 + this.f4382.nextDouble() * 2.4);
            double var10 = this.f4382.nextDouble() * Math.PI * (double)2.0F;
            var6.f5211 = Math.cos(var10) * var8;
            var6.f4740 = Math.sin(var10) * var8;
            var6.f0528 = (0.8 + this.f4382.nextDouble() * 1.8) * (Double)this.f0195.m1445();
            var6.f3370 = this.f4373.m2298() * (0.7F + this.f4382.nextFloat() * 0.6F);
            var6.f8113 = this.f5041.m2298() * (0.6F + this.f4382.nextFloat() * 0.8F);
            var6.f6615 = this.f4382.nextFloat() * 6.28F;
            var6.f0231 = (this.f4382.nextFloat() - 0.5F) * 9.0F;
            var6.f4949 = this.f4382.nextFloat();
            var6.f0222.set(this.f4382.nextFloat() - 0.5F, this.f4382.nextFloat() - 0.5F, this.f4382.nextFloat() - 0.5F).normalize();
            this.f7230.add(var6);
         }

         while(this.f7230.size() > C0834.m2285()) {
            this.f7230.remove(0);
         }

      }
   }

   protected void m0250() {
      this.f7230.clear();
   }

   public void m0925(WorldRenderContext var1, float var2) {
      float var3 = C0705.m0619();
      boolean var4 = this.f6892.m0946() && C0834.m1358();
      float var5 = this.f1223.m2298();
      Quaternionf var6 = new Quaternionf();
      Iterator var7 = this.f7230.iterator();

      while(var7.hasNext()) {
         com_sakura_ROOT.modules.C0965 var8 = (com_sakura_ROOT.modules.C0965)var7.next();
         if (!var8.m0657(var3, this.f1286.m2298() * 9.8F * 0.35F, this.f7880.m0946())) {
            var7.remove();
         } else {
            float var9 = var8.m2568() * var5;
            float var10 = Math.min(1.0F, var8.f1581 / 0.1F);
            int var11 = this.f0744.m2586(var8.f4949);
            if (var8.xEjvwH8dKusQ != null) {
               var6.identity().rotateAxis(var8.f6615, var8.f0222);
               float var12 = var8.f8113 * var10;
               if (var4) {
                  C0327.m1911(C0760.a, var8.f2710, var8.f1535, var8.f4039, var12 * 2.6F, 0.0F, C0067.m0399(var11, var9 * 0.3F), true);
               }

               C0327.BNTrkfYYJnCJ(var8.xEjvwH8dKusQ, var8.f2710, var8.f1535, var8.f4039, var12, var6, C0067.m0399(var11, var9 * 0.22F), C0067.m0399(C0067.m0957(var11, -1, 0.5F), var9), Math.max(0.025F, var12 * 0.14F));
            } else {
               int var13 = C0067.m0399(var11, var9);
               if (var4) {
                  C0327.m1911(C0760.a, var8.f2710, var8.f1535, var8.f4039, var8.f8113 * 2.2F * var10, 0.0F, C0067.m0399(var13, 0.35F), true);
               }

               C0327.m1911(var8.f5660, var8.f2710, var8.f1535, var8.f4039, var8.f8113 * var10, var8.f6615, var13, true);
            }
         }
      }

   }

   static {
      f1410 = f4786[0];
      f0460 = f4786[1];
      f3237 = f4786[2];
      f4746 = f4786[3];
      f4217 = f4786[4];
      f2695 = f4786[5];
      f7204 = f4786[6];
      f1667 = f4786[7];
      f6754 = f4786[8];
      f7354 = f4786[9];
      f3218 = f4786[10];
      f1361 = f4786[11];
      f3012 = f4786[12];
      f6235 = f4786[13];
      f1238 = f4786[14];
      f0410 = f4786[15];
      f3165 = f4786[16];
      f4647 = f4786[17];
      f1443 = f4786[18];
      f4782 = f4786[19];
      f6678 = f4786[20];
      f6707 = f4786[21];
      f5882 = f4786[22];
      f0015 = f4786[23];
      f7439 = new String[]{f1410, f0460, f3237, f4746, f4217, f2695, f7204, f1667, f6754, f7354, f3218, f1361, f3012, f6235, f1238, f0410, f3165, f4647, f1443, f4782, f6678, f6707, f5882, f0015};
      f0762 = f7439[0];
      f6258 = f7439[1];
      f1321 = f7439[2];
      f8035 = f7439[3];
      f1533 = f7439[4];
      f7995 = f7439[5];
      f0745 = f7439[6];
      f1293 = f7439[7];
      f1463 = f7439[8];
      f7291 = f7439[9];
      f4045 = f7439[10];
      f3281 = f7439[11];
      f6463 = f7439[12];
      f7329 = f7439[13];
      f6160 = f7439[14];
      f1521 = f7439[15];
      f8270 = f7439[16];
      f7165 = f7439[17];
      f6586 = f7439[18];
      f4575 = f7439[19];
      f4481 = f7439[20];
      f2194 = f7439[21];
      f5260 = f7439[22];
      f6912 = f7439[23];
      f6991 = List.of(f8035, f1533, f5260, f6912, f8270, f7995, f7165, f6586, f4575, f4481, f2194);
   }

   // $FF: synthetic method
   private static int m0722(int var0) {
      return var0 ^ -1909888249;
   }

   // $FF: synthetic method
   private static int m1069(int var0) {
      return var0 ^ 640352801;
   }

   // $FF: synthetic method
   private static int m1526(int var0) {
      return var0 ^ -738674179;
   }
}
