package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0138;
import com.sakura.worldutil.C0705;
import com.sakura.worldutil.C0819;
import com.sakura.internal.C0778;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.events.Events;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;

public class C0361 extends C0830 {
   private final C1004 f7661;
   private final C0702 f5348;
   private final C0702 f8233;
   private final C0365 f3903;
   private final C0918 f7560;
   private final C0918 f1833;
   private final C0918 f8442;
   private final C0918 f2018;
   private final C0365 f4375;
   private final C0138 f5664;
   // $FF: synthetic field
   private static final String[] f1301;
   // $FF: synthetic field
   private static final String f2871;
   // $FF: synthetic field
   private static final String f3201;
   // $FF: synthetic field
   private static final String f0534;
   // $FF: synthetic field
   private static final String CPvfeZCyxzKEY;
   // $FF: synthetic field
   private static final String f0055;
   // $FF: synthetic field
   private static final String f5829;
   // $FF: synthetic field
   private static final String f3010;
   // $FF: synthetic field
   private static final String f1583;
   // $FF: synthetic field
   private static final String f7317;
   // $FF: synthetic field
   private static final String f3696;
   // $FF: synthetic field
   private static final String f4538;
   // $FF: synthetic field
   private static final String f7524;
   // $FF: synthetic field
   private static final String f5650;
   // $FF: synthetic field
   private static final String f5014;
   // $FF: synthetic field
   private static final int f6354 = -1291492237;
   // $FF: synthetic field
   private static final int f0073 = 125227013;
   // $FF: synthetic field
   private static final int f5553 = -1421456058;
   // $FF: synthetic field
   private static final String[] f0779 = new String[]{"Aurora", "Aurora across the sky using the theme color or rainbow colors", "Colors", "Theme", "Classic", "Custom", "Primary", "Secondary", "Replace Sky", "Intensity", "Height", "Density", "Speed", "Night Only"};
   // $FF: synthetic field
   private static final String f4258;
   // $FF: synthetic field
   private static final String f6890;
   // $FF: synthetic field
   private static final String f5303;
   // $FF: synthetic field
   private static final String f5011;
   // $FF: synthetic field
   private static final String f0158;
   // $FF: synthetic field
   private static final String f1950;
   // $FF: synthetic field
   private static final String f7045;
   // $FF: synthetic field
   private static final String f8398;
   // $FF: synthetic field
   private static final String f7062;
   // $FF: synthetic field
   private static final String f4247;
   // $FF: synthetic field
   private static final String f3546;
   // $FF: synthetic field
   private static final String f1900;
   // $FF: synthetic field
   private static final String f8188;
   // $FF: synthetic field
   private static final String f3240;

   public C0361() {
      super(f2871, f3201, C0418.b, C0574.D);
      this.f7661 = (C1004)this.m1867(new C1004(f0534, CPvfeZCyxzKEY, new String[]{CPvfeZCyxzKEY, f0055, f5829}));
      this.f5348 = (C0702)this.m1867(new C0702(f3010, -5157377, false));
      this.f8233 = (C0702)this.m1867(new C0702(f1583, -9748993, false));
      this.f3903 = (C0365)this.m1867(new C0365(f7317, true));
      this.f7560 = (C0918)this.m1867(new C0918(f3696, (double)1.0F, 0.1, (double)2.0F, 0.05));
      this.f1833 = (C0918)this.m1867(new C0918(f4538, 0.9, 0.3, 1.6, 0.05));
      this.f8442 = (C0918)this.m1867(new C0918(f7524, (double)3.0F, (double)1.0F, (double)8.0F, (double)1.0F));
      this.f2018 = (C0918)this.m1867(new C0918(f5650, (double)1.0F, (double)0.0F, (double)4.0F, 0.1));
      this.f4375 = (C0365)this.m1867(new C0365(f5014, false));
      this.f5664 = new C0138(1.0F, 1.5F);
      this.f5348.m1426(() -> this.f7661.m0707(f5829));
      this.f8233.m1426(() -> this.f7661.m0707(f5829));
   }

   public void m0925(WorldRenderContext var1, float var2) {
      if (f2862.field_1687 != null) {
         long var3 = Math.floorMod(f2862.field_1687.method_8532(), 24000L);
         boolean var5 = var3 > 12600L && var3 < 23400L;
         float var6 = this.f5664.m0264(this.f4375.m0946() && !var5 ? 0.0F : 1.0F);
         if (!(var6 < 0.01F)) {
            boolean var7 = C0819.m0946();
            String var10 = (String)this.f7661.m1445();
            byte var11 = -1;
            switch (var10.hashCode()) {
               case -1776693134:
                  if (var10.equals(f0055)) {
                     var11 = 0;
                  }
                  break;
               case 2029746065:
                  if (var10.equals(f5829)) {
                     var11 = 1;
                  }
            }

            int var8;
            int var9;
            switch (var11) {
               case 0:
                  var8 = -11665504;
                  var9 = -5216513;
                  break;
               case 1:
                  var8 = this.f5348.m0222();
                  var9 = this.f8233.m0222();
                  break;
               default:
                  var8 = Events.m1148().m0222();
                  var9 = Events.m1148().m2937();
            }

            if (var7) {
               var8 = C0819.m0511(0.0F);
               var9 = C0819.m0511(0.5F);
            }

            var8 = m2588(var8);
            var9 = m2588(var9);
            float var28 = f2862.field_1773.method_32796();
            float var29 = Math.min(260.0F, var28 * 0.75F);
            float var12 = C0705.m2298() * this.f2018.m2298();
            float var13 = var29 * 0.035F;
            float var14 = var29 * this.f1833.m2298();
            if (this.f3903.m0946()) {
               int var15 = C0067.m2644(C0067.m0957(-16579830, C0067.m2333(var8, 0.85F), 0.25F), Math.round(245.0F * var6));
               int var16 = C0067.m2644(328716, Math.round(250.0F * var6));
               C0327.m2116(var29 + 8.0F, -var29 * 0.25F, var14 + 10.0F, var15, var16);
            }

            byte var30 = 96;
            int[] var31 = new int[var30 + 1];
            int[] var17 = new int[var30 + 1];
            float var18 = Math.min(1.0F, this.f7560.m2298()) * var6;

            for(int var19 = 0; var19 <= var30; ++var19) {
               double var20 = (double)var19 / (double)var30 * Math.PI * (double)2.0F;
               float var22 = 0.8F + 0.2F * (float)Math.sin(var20 * (double)5.0F - (double)var12 * 0.6);
               int var23;
               int var24;
               if (var7) {
                  float var25 = (float)var19 / (float)var30 * 2.0F;
                  var23 = m2588(C0819.m1759(var25, 255));
                  var24 = m2588(C0819.m1759(var25 + 0.28F, 255));
               } else {
                  float var34 = (float)((double)0.5F + (double)0.5F * Math.sin(var20 * (double)2.0F + (double)var12 * 0.15));
                  var23 = C0067.m0957(var8, var9, var34 * 0.6F);
                  var24 = C0067.m0957(var23, var9, 0.5F);
               }

               var31[var19] = C0067.m2644(C0067.m1330(var23, 0.12F), Math.round(255.0F * var18 * var22));
               var17[var19] = C0067.m2644(var24, Math.round(235.0F * var18 * var22));
            }

            float var32 = this.f8442.m2298();
            C0327.m1625(var29, var13, var14, var30, var32, var12 * 0.004F, 0.02F, var31, var17, var12);
            if (this.f7560.m2298() > 1.0F) {
               float var33 = this.f7560.m2298() - 1.0F;

               for(int var21 = 0; var21 <= var30; ++var21) {
                  var31[var21] = C0067.m0399(var31[var21], var33);
                  var17[var21] = C0067.m0399(var17[var21], var33);
               }

               C0327.m1625(var29 - 2.0F, var13, var14, var30, var32 * 1.37F, 0.37F - var12 * 0.003F, 0.03F, var31, var17, var12 * 1.3F);
            }

         }
      }
   }

   private static int m2588(int var0) {
      float[] var1 = C0067.m0801(var0);
      float var2 = var1[1] < 0.08F ? var1[1] : Math.max(0.78F, Math.min(1.0F, var1[1] * 1.6F));
      return C0067.m0449(var1[0], var2, 1.0F, 255);
   }

   static {
      f4258 = f0779[0];
      f6890 = f0779[1];
      f5303 = f0779[2];
      f5011 = f0779[3];
      f0158 = f0779[4];
      f1950 = f0779[5];
      f7045 = f0779[6];
      f8398 = f0779[7];
      f7062 = f0779[8];
      f4247 = f0779[9];
      f3546 = f0779[10];
      f1900 = f0779[11];
      f8188 = f0779[12];
      f3240 = f0779[13];
      f1301 = new String[]{f4258, f6890, f5303, f5011, f0158, f1950, f7045, f8398, f7062, f4247, f3546, f1900, f8188, f3240};
      f2871 = f1301[0];
      f3201 = f1301[1];
      f0534 = f1301[2];
      CPvfeZCyxzKEY = f1301[3];
      f0055 = f1301[4];
      f5829 = f1301[5];
      f3010 = f1301[6];
      f1583 = f1301[7];
      f7317 = f1301[8];
      f3696 = f1301[9];
      f4538 = f1301[10];
      f7524 = f1301[11];
      f5650 = f1301[12];
      f5014 = f1301[13];
   }

   // $FF: synthetic method
   private static int m2589(int var0) {
      return var0 ^ 903935252;
   }

   // $FF: synthetic method
   private static int m0471(int var0) {
      return var0 ^ -2143718923;
   }

   // $FF: synthetic method
   private static int m3331(int var0) {
      return var0 ^ -747469159;
   }
}
