package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.internal.C0169;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.events.Events;
import com.sakura.render.C0574;
import com.sakura.shaders.C1039;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import net.minecraft.class_332;
import net.minecraft.class_640;

public class C0992 extends C1022 {
   private final C1004 f6273;
   private final C0918 f2443;
   private final C0918 f3024;
   private final C0365 f1530;
   private final C0365 f2743;
   private final C0365 f4984;
   private final C0365 f8164;
   private int[] f0404;
   private int f7048;
   private int f0798;
   private double f7735;
   // $FF: synthetic field
   private static final String[] f2668;
   // $FF: synthetic field
   private static final String f4257;
   // $FF: synthetic field
   private static final String f3820;
   // $FF: synthetic field
   private static final String f3564;
   // $FF: synthetic field
   private static final String f4162;
   // $FF: synthetic field
   private static final String f5970;
   // $FF: synthetic field
   private static final String f1261;
   // $FF: synthetic field
   private static final String f1665;
   // $FF: synthetic field
   private static final String f6082;
   // $FF: synthetic field
   private static final String f7406;
   // $FF: synthetic field
   private static final String f1963;
   // $FF: synthetic field
   private static final String f7251;
   // $FF: synthetic field
   private static final String f0159;
   // $FF: synthetic field
   private static final String f3712;
   // $FF: synthetic field
   private static final String f8318;
   // $FF: synthetic field
   private static final String f3713;
   // $FF: synthetic field
   private static final String f4662;
   // $FF: synthetic field
   private static final String f3090;
   // $FF: synthetic field
   private static final String f1400;
   // $FF: synthetic field
   private static final String f0314;
   // $FF: synthetic field
   private static final String f0268;
   // $FF: synthetic field
   private static final int f7514 = -225863709;
   // $FF: synthetic field
   private static final int f5094 = -25711657;
   // $FF: synthetic field
   private static final String[] f0291 = new String[]{"Stats Graph", "Graphs for frame rate, memory usage and latency", "Graph", "Bars", "Line", "Area", "History", "Sample Every", "s", "FPS", "Memory", "Ping", "Min/Avg", "\u0001 fps", "Performance", "min \u0001", "avg \u0001", "RAM", "\u0001 / \u0001M", "\u0001 ms"};
   // $FF: synthetic field
   private static final String f4167;
   // $FF: synthetic field
   private static final String f1086;
   // $FF: synthetic field
   private static final String f7356;
   // $FF: synthetic field
   private static final String f8515;
   // $FF: synthetic field
   private static final String f5666;
   // $FF: synthetic field
   private static final String f5677;
   // $FF: synthetic field
   private static final String f7246;
   // $FF: synthetic field
   private static final String f4482;
   // $FF: synthetic field
   private static final String f7614;
   // $FF: synthetic field
   private static final String f7273;
   // $FF: synthetic field
   private static final String f6869;
   // $FF: synthetic field
   private static final String f8448;
   // $FF: synthetic field
   private static final String f8243;
   // $FF: synthetic field
   private static final String f7840;
   // $FF: synthetic field
   private static final String f2047;
   // $FF: synthetic field
   private static final String f4082;
   // $FF: synthetic field
   private static final String f7533;
   // $FF: synthetic field
   private static final String f6298;
   // $FF: synthetic field
   private static final String f1988;
   // $FF: synthetic field
   private static final String f3016;

   public C0992() {
      super(f4257, f3820, C0574.r, 0.0F, 0.42F);
      this.f6273 = (C1004)this.m1867(new C1004(f3564, f4162, new String[]{f4162, f5970, f1261}));
      this.f2443 = (C0918)this.m1867(new C0918(f1665, (double)60.0F, (double)20.0F, (double)120.0F, (double)5.0F));
      this.f3024 = (C0918)this.m1867(new C0918(f6082, 0.1, 0.05, (double)0.5F, 0.05, f7406));
      this.f1530 = (C0365)this.m1867(new C0365(f1963, true));
      this.f2743 = (C0365)this.m1867(new C0365(f7251, true));
      this.f4984 = (C0365)this.m1867(new C0365(f0159, true));
      this.f8164 = (C0365)this.m1867(new C0365(f3712, true));
      this.f0404 = new int[60];
   }

   public String m1624() {
      return f2862.method_47599().makeConcatWithConstants<invokedynamic>(f2862.method_47599());
   }

   private void m2756() {
      int var1 = this.f2443.m1886();
      if (this.f0404.length != var1) {
         this.f0404 = new int[var1];
         this.f7048 = this.f0798 = 0;
      }

      this.f0404[this.f7048] = f2862.method_47599();
      this.f7048 = (this.f7048 + 1) % var1;
      this.f0798 = Math.min(this.f0798 + 1, var1);
   }

   private int m2588(int var1) {
      int var2 = this.f0404.length;
      return this.f0404[(this.f7048 - this.f0798 + var1 + var2 * 2) % var2];
   }

   protected void m1208(class_332 var1, float var2, boolean var3) {
      double var4 = C0705.m1166();
      if (!var3 && var4 - this.f7735 >= (double)this.f3024.m2298()) {
         this.f7735 = var4;
         this.m2756();
      }

      if (var3 && this.f0798 == 0) {
         for(int var6 = 0; var6 < this.f0404.length; ++var6) {
            this.f0404[var6] = 60 + (int)(Math.sin((double)var6 * 0.4) * (double)25.0F);
         }

         this.f0798 = this.f0404.length;
      }

      int var30 = var3 ? 71 : f2862.method_47599();
      int var7 = 9999;
      int var8 = 1;
      int var9 = 0;

      for(int var10 = 0; var10 < this.f0798; ++var10) {
         int var11 = this.m2588(var10);
         var7 = Math.min(var7, var11);
         var8 = Math.max(var8, var11);
         var9 += var11;
      }

      if (this.f0798 == 0) {
         var7 = 0;
         var8 = 60;
      }

      int var31 = this.f0798 > 0 ? var9 / this.f0798 : 0;
      float var32 = Math.max(60.0F, (float)var8 * 1.1F);
      int var12 = Events.m1148().m0222();
      float var13 = 116.0F;
      float var14 = (float)(20 + (this.f1530.m0946() ? 34 : 0) + (this.f2743.m0946() ? 10 : 0) + (this.f4984.m0946() ? 0 : 0));
      m1758(var1, 0.0F, 0.0F, var13, var14);
      C1039.m2876(var1, 5.0F, 4.0F, 12.0F, 12.0F, 3.5F, C0067.m2644(var12, 48));
      C1039.m3243(var1, C0574.r, 7.5F, 6.5F, 7.0F, var12);
      C1039.m0299(var1, f3713, 21.0F, 10.0F, 7.0F, -1, true);
      C1039.ksbgSHwzHREtLRaYAKGYF(var1, var30.makeConcatWithConstants<invokedynamic>(var30), var13 - 7.0F, 10.0F, 7.5F, m2938(var30), true);
      float var15 = 20.0F;
      if (this.f1530.m0946()) {
         float var16 = 6.0F;
         float var17 = var13 - 12.0F;
         float var18 = var15;
         float var19 = 26.0F;
         C1039.m2876(var1, var16, var15, var17, var19, 3.0F, 805306368);

         for(int var23 : new int[]{30, 60}) {
            if ((float)var23 < var32) {
               float var24 = var18 + var19 - var19 * (float)var23 / var32;
               C1039.m2876(var1, var16, var24, var17, 0.5F, 0.0F, 419430399);
            }
         }

         int var38 = this.f0798;
         if (var38 > 1) {
            float var39 = var17 / (float)(var38 - 1);

            for(int var41 = 0; var41 < var38; ++var41) {
               int var43 = this.m2588(var41);
               float var45 = var19 * Math.min(1.0F, (float)var43 / var32);
               float var25 = var16 + (float)var41 * var39;
               int var26 = m2938(var43);
               String var27 = (String)this.f6273.m1445();
               byte var28 = -1;
               switch (var27.hashCode()) {
                  case 2049197:
                     if (var27.equals(f1261)) {
                        var28 = 1;
                     }
                     break;
                  case 2368532:
                     if (var27.equals(f5970)) {
                        var28 = 0;
                     }
               }

               switch (var28) {
                  case 0:
                     if (var41 > 0) {
                        float var29 = var19 * Math.min(1.0F, (float)this.m2588(var41 - 1) / var32);
                        this.m2729(var1, var16 + (float)(var41 - 1) * var39, var18 + var19 - var29, var25, var18 + var19 - var45, var26);
                     }
                     break;
                  case 1:
                     C1039.m2916(var1, var25 - var39 / 2.0F, var18 + var19 - var45, Math.max(0.6F, var39), var45, 0.0F, C0067.m0399(var26, 0.6F), C0067.m0399(var26, 0.05F));
                     break;
                  default:
                     C1039.m2876(var1, var25 - var39 / 2.6F, var18 + var19 - var45, Math.max(0.8F, var39 * 0.7F), var45, 0.4F, C0067.m0399(var26, 0.9F));
               }
            }
         }

         if (this.f8164.m0946()) {
            C1039.m3188(var1, (var7 == 9999 ? 0 : var7).makeConcatWithConstants<invokedynamic>(var7 == 9999 ? 0 : var7), var16 + 1.0F, var18 + 1.0F, 4.8F, -9803150, false);
            C1039.ksbgSHwzHREtLRaYAKGYF(var1, var31.makeConcatWithConstants<invokedynamic>(var31), var16 + var17 - 1.0F, var18 + 3.5F, 4.8F, -9803150, false);
         }

         var15 += var19 + 4.0F;
      }

      if (this.f2743.m0946()) {
         Runtime var34 = Runtime.getRuntime();
         long var36 = (var34.totalMemory() - var34.freeMemory()) / 1048576L;
         long var37 = var34.maxMemory() / 1048576L;
         float var40 = var37 > 0L ? Math.min(1.0F, (float)var36 / (float)var37) : 0.0F;
         C1039.m0299(var1, f1400, 6.0F, var15 + 4.0F, 5.4F, -5855570, false);
         float var42 = 26.0F;
         float var44 = var13 - 26.0F - 44.0F;
         float var46 = var15 + 1.5F;
         float var47 = 4.5F;
         C1039.m2876(var1, var42, var46, var44, var47, var47 / 2.0F, -14540249);
         int var48 = var40 > 0.85F ? -42406 : (var40 > 0.6F ? -8090 : -8519768);
         C1039.m2876(var1, var42, var46, Math.max(var47, var44 * var40), var47, var47 / 2.0F, var48);
         C1039.ksbgSHwzHREtLRaYAKGYF(var1, var36 + var37, var13 - 7.0F, var15 + 4.0F, 5.0F, -9803150, false);
         var15 += 10.0F;
      }

      this.f4265 = var13;
      this.f2740 = var14;
      if (this.f4984.m0946()) {
         int var35 = this.m2839();
         if (var35 >= 0) {
            C1039.ksbgSHwzHREtLRaYAKGYF(var1, var35.makeConcatWithConstants<invokedynamic>(var35), var13 - 7.0F, 10.0F, 7.5F, m2938(var30), false);
         }
      }

   }

   private int m2839() {
      if (f2862.method_1562() != null && f2862.field_1724 != null) {
         class_640 var1 = f2862.method_1562().method_2871(f2862.field_1724.method_5667());
         return var1 != null ? var1.method_2959() : -1;
      } else {
         return -1;
      }
   }

   private static int m2938(int var0) {
      if (var0 >= 55) {
         return -8519768;
      } else {
         return var0 >= 30 ? -8090 : -42406;
      }
   }

   private void m2729(class_332 var1, float var2, float var3, float var4, float var5, int var6) {
      byte var7 = 6;

      for(int var8 = 0; var8 <= var7; ++var8) {
         float var9 = (float)var8 / (float)var7;
         C1039.m1461(var1, var2 + (var4 - var2) * var9, var3 + (var5 - var3) * var9, 0.8F, var6);
      }

   }

   static {
      f4167 = f0291[0];
      f1086 = f0291[1];
      f7356 = f0291[2];
      f8515 = f0291[3];
      f5666 = f0291[4];
      f5677 = f0291[5];
      f7246 = f0291[6];
      f4482 = f0291[7];
      f7614 = f0291[8];
      f7273 = f0291[9];
      f6869 = f0291[10];
      f8448 = f0291[11];
      f8243 = f0291[12];
      f7840 = f0291[13];
      f2047 = f0291[14];
      f4082 = f0291[15];
      f7533 = f0291[16];
      f6298 = f0291[17];
      f1988 = f0291[18];
      f3016 = f0291[19];
      f2668 = new String[]{f4167, f1086, f7356, f8515, f5666, f5677, f7246, f4482, f7614, f7273, f6869, f8448, f8243, f7840, f2047, f4082, f7533, f6298, f1988, f3016};
      f4257 = f2668[0];
      f3820 = f2668[1];
      f3564 = f2668[2];
      f4162 = f2668[3];
      f5970 = f2668[4];
      f1261 = f2668[5];
      f1665 = f2668[6];
      f6082 = f2668[7];
      f7406 = f2668[8];
      f1963 = f2668[9];
      f7251 = f2668[10];
      f0159 = f2668[11];
      f3712 = f2668[12];
      f8318 = f2668[13];
      f3713 = f2668[14];
      f4662 = f2668[15];
      f3090 = f2668[16];
      f1400 = f2668[17];
      f0314 = f2668[18];
      f0268 = f2668[19];
   }

   // $FF: synthetic method
   private static CallSite m0877(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f2668[var3] + var4;
   }

   // $FF: synthetic method
   private static int m0224(int var0) {
      return var0 ^ -581284788;
   }

   // $FF: synthetic method
   private static int m2321(int var0) {
      return var0 ^ -1226571574;
   }
}
