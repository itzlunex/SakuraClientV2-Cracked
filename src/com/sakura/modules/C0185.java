package com.sakura.modules;

import com.sakura.config.ConfigPaths;
import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0683;
import com.sakura.worldutil.C0705;
import com.sakura.worldutil.C0824;
import com.sakura.internal.C1021;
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
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Locale;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_2561;
import net.minecraft.class_2586;
import net.minecraft.class_2619;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_9793;

public class C0185 extends C0222 {
   private static volatile String f1987;
   private static volatile long f1146;
   private static volatile String f2980;
   private static volatile long f7599;
   private final C1004 f0870;
   private final C0365 f1591;
   private final C0365 f6304;
   private final C0365 f5110;
   private final C0918 f2209;
   private final C0365 f6084;
   private final C0365 f7785;
   private String f1954;
   private String f1289;
   private float f3008;
   private boolean f1970;
   private String f1371;
   private long f3719;
   private int f6169;
   // $FF: synthetic field
   private static final String[] f7307;
   // $FF: synthetic field
   private static final String f0292;
   // $FF: synthetic field
   private static final String f6426;
   // $FF: synthetic field
   private static final String f3087;
   // $FF: synthetic field
   private static final String f5115;
   // $FF: synthetic field
   private static final String f4566;
   // $FF: synthetic field
   private static final String f2115;
   // $FF: synthetic field
   private static final String f2232;
   // $FF: synthetic field
   private static final String f0317;
   // $FF: synthetic field
   private static final String f0464;
   // $FF: synthetic field
   private static final String f1595;
   // $FF: synthetic field
   private static final String f1178;
   // $FF: synthetic field
   private static final String f4645;
   // $FF: synthetic field
   private static final String f8163;
   // $FF: synthetic field
   private static final String f2587;
   // $FF: synthetic field
   private static final String f4915;
   // $FF: synthetic field
   private static final String f5200;
   // $FF: synthetic field
   private static final String f0376;
   // $FF: synthetic field
   private static final String f3139;
   // $FF: synthetic field
   private static final String f6145;
   // $FF: synthetic field
   private static final String f4448;
   // $FF: synthetic field
   private static final String f0409;
   // $FF: synthetic field
   private static final String f3960;
   // $FF: synthetic field
   private static final String f1113;
   // $FF: synthetic field
   private static final String f1081;
   // $FF: synthetic field
   private static final String f7132;
   // $FF: synthetic field
   private static final String f6456;
   // $FF: synthetic field
   private static final String f1969;
   // $FF: synthetic field
   private static final String f1180;
   // $FF: synthetic field
   private static final String DZdwqvtmecfNoMAuRQMCyvC;
   // $FF: synthetic field
   private static final String f1706;
   // $FF: synthetic field
   private static final String f4361;
   // $FF: synthetic field
   private static final String f2295;
   // $FF: synthetic field
   private static final String f1172;
   // $FF: synthetic field
   private static final String f1300;
   // $FF: synthetic field
   private static final String f4273;
   // $FF: synthetic field
   private static final String f7292;
   // $FF: synthetic field
   private static final String f5945;
   // $FF: synthetic field
   private static final String f3502;
   // $FF: synthetic field
   private static final String f6393;
   // $FF: synthetic field
   private static final String f3906;
   // $FF: synthetic field
   private static final String f6333;
   // $FF: synthetic field
   private static final String f7049;
   // $FF: synthetic field
   private static final String f1374;
   // $FF: synthetic field
   private static final String f3993;
   // $FF: synthetic field
   private static final String f5786;
   // $FF: synthetic field
   private static final String f0636;
   // $FF: synthetic field
   private static final String f4315;
   // $FF: synthetic field
   private static final String f0760;
   // $FF: synthetic field
   private static final String f4955;
   // $FF: synthetic field
   private static final String f3061;
   // $FF: synthetic field
   private static final String f2479;
   // $FF: synthetic field
   private static final String f3069;
   // $FF: synthetic field
   private static final String f0417;
   // $FF: synthetic field
   private static final String f4723;
   // $FF: synthetic field
   private static final String f3361;
   // $FF: synthetic field
   private static final String f5292;
   // $FF: synthetic field
   private static final String f7314;
   // $FF: synthetic field
   private static final String f3957;
   // $FF: synthetic field
   private static final String f5751;
   // $FF: synthetic field
   private static final String f3864;
   // $FF: synthetic field
   private static final String f6335;
   // $FF: synthetic field
   private static final String f3080;
   // $FF: synthetic field
   private static final String f2466;
   // $FF: synthetic field
   private static final String f2909;
   // $FF: synthetic field
   private static final String f2028;
   // $FF: synthetic field
   private static final String f8464;
   // $FF: synthetic field
   private static final String f6770;
   // $FF: synthetic field
   private static final String f7634;
   // $FF: synthetic field
   private static final String f6904;
   // $FF: synthetic field
   private static final String f2147;
   // $FF: synthetic field
   private static final String f4157;
   // $FF: synthetic field
   private static final String f6884;
   // $FF: synthetic field
   private static final String f8259;
   // $FF: synthetic field
   private static final String f2969;
   // $FF: synthetic field
   private static final String f1345;
   // $FF: synthetic field
   private static final String f1363;
   // $FF: synthetic field
   private static final String f7031;
   // $FF: synthetic field
   private static final String f1884;
   // $FF: synthetic field
   private static final String f0689;
   // $FF: synthetic field
   private static final String FHGkaRSXBLGH;
   // $FF: synthetic field
   private static final String f0554;
   // $FF: synthetic field
   private static final int f1136 = -1128747705;
   // $FF: synthetic field
   private static final String[] f5749 = C1021.m1609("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");
   // $FF: synthetic field
   private static final String f0211;
   // $FF: synthetic field
   private static final String f1451;
   // $FF: synthetic field
   private static final String f4434;
   // $FF: synthetic field
   private static final String f0616;
   // $FF: synthetic field
   private static final String f5807;
   // $FF: synthetic field
   private static final String f6072;
   // $FF: synthetic field
   private static final String f0322;
   // $FF: synthetic field
   private static final String WnhkqsenPRSNoVU;
   // $FF: synthetic field
   private static final String f4150;
   // $FF: synthetic field
   private static final String f4080;
   // $FF: synthetic field
   private static final String f3736;
   // $FF: synthetic field
   private static final String f6974;
   // $FF: synthetic field
   private static final String f4788;
   // $FF: synthetic field
   private static final String f3445;
   // $FF: synthetic field
   private static final String f6122;
   // $FF: synthetic field
   private static final String f6183;
   // $FF: synthetic field
   private static final String f0520;
   // $FF: synthetic field
   private static final String f5071;
   // $FF: synthetic field
   private static final String f5940;
   // $FF: synthetic field
   private static final String f5193;
   // $FF: synthetic field
   private static final String f8514;
   // $FF: synthetic field
   private static final String f3857;
   // $FF: synthetic field
   private static final String f0484;
   // $FF: synthetic field
   private static final String f0227;
   // $FF: synthetic field
   private static final String f6796;
   // $FF: synthetic field
   private static final String f7562;
   // $FF: synthetic field
   private static final String f5588;
   // $FF: synthetic field
   private static final String f7147;
   // $FF: synthetic field
   private static final String f2184;
   // $FF: synthetic field
   private static final String f4758;
   // $FF: synthetic field
   private static final String f3693;
   // $FF: synthetic field
   private static final String f7699;
   // $FF: synthetic field
   private static final String f6299;
   // $FF: synthetic field
   private static final String f3599;
   // $FF: synthetic field
   private static final String f8002;
   // $FF: synthetic field
   private static final String f3669;
   // $FF: synthetic field
   private static final String f1274;
   // $FF: synthetic field
   private static final String f2545;
   // $FF: synthetic field
   private static final String f1857;
   // $FF: synthetic field
   private static final String f3787;
   // $FF: synthetic field
   private static final String f3861;
   // $FF: synthetic field
   private static final String f1323;
   // $FF: synthetic field
   private static final String f2826;
   // $FF: synthetic field
   private static final String f2910;
   // $FF: synthetic field
   private static final String f3126;
   // $FF: synthetic field
   private static final String f4152;
   // $FF: synthetic field
   private static final String f0054;
   // $FF: synthetic field
   private static final String f5314;
   // $FF: synthetic field
   private static final String f3539;
   // $FF: synthetic field
   private static final String f3768;
   // $FF: synthetic field
   private static final String f5694;
   // $FF: synthetic field
   private static final String f6285;
   // $FF: synthetic field
   private static final String f7050;
   // $FF: synthetic field
   private static final String f3867;
   // $FF: synthetic field
   private static final String f4951;
   // $FF: synthetic field
   private static final String f1758;
   // $FF: synthetic field
   private static final String f6408;
   // $FF: synthetic field
   private static final String f1021;
   // $FF: synthetic field
   private static final String f5701;
   // $FF: synthetic field
   private static final String f5175;
   // $FF: synthetic field
   private static final String f6136;
   // $FF: synthetic field
   private static final String f0703;
   // $FF: synthetic field
   private static final String f7137;
   // $FF: synthetic field
   private static final String f4607;
   // $FF: synthetic field
   private static final String f3999;
   // $FF: synthetic field
   private static final String f6861;
   // $FF: synthetic field
   private static final String f7790;
   // $FF: synthetic field
   private static final String f5423;
   // $FF: synthetic field
   private static final String f4297;
   // $FF: synthetic field
   private static final String f6103;
   // $FF: synthetic field
   private static final String f2305;
   // $FF: synthetic field
   private static final String f4016;
   // $FF: synthetic field
   private static final String f6499;
   // $FF: synthetic field
   private static final String f5638;
   // $FF: synthetic field
   private static final String f6708;
   // $FF: synthetic field
   private static final String f7696;
   // $FF: synthetic field
   private static final String f4960;
   // $FF: synthetic field
   private static final String f3878;
   // $FF: synthetic field
   private static final String f1658;
   // $FF: synthetic field
   private static final String f2890;
   // $FF: synthetic field
   private static final String f6153;

   public static void m0584(class_2561 var0) {
      f1987 = var0 == null ? null : var0.getString();
      f1146 = System.currentTimeMillis();
   }

   public static void m2610(class_2960 var0) {
      if (var0 != null) {
         String var1 = var0.method_12832();
         if (var1.equals(f0292) || var1.startsWith(f6426)) {
            f2980 = m0461(var1);
            f7599 = System.currentTimeMillis();
         }
      }

   }

   private static String m0461(String var0) {
      String var1 = var0.startsWith(f6426) ? var0.substring(6) : var0;
      String[] var2 = var1.replace('_', ' ').split(f3087);
      StringBuilder var3 = new StringBuilder();

      for(String var7 : var2) {
         if (!var7.isEmpty()) {
            if (!var3.isEmpty()) {
               var3.append(f5115);
            }

            var3.append(Character.toUpperCase(var7.charAt(0)));
            if (var7.length() > 1) {
               var3.append(var7.substring(1));
            }
         }
      }

      return var3.isEmpty() ? f4566 : var3.toString();
   }

   private static String m1108(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = var0.toLowerCase(Locale.ROOT);
         if (var1.contains(f2115)) {
            return f2232;
         } else if (var1.contains(f0317)) {
            return f0464;
         } else if (!var1.contains(f1595) && (!var1.contains(f1178) || var1.contains(f4645))) {
            if (var1.contains(f8163)) {
               return f2587;
            } else if (var1.contains(f4915)) {
               return f5200;
            } else if (var1.contains(f0376)) {
               return f3139;
            } else if (var1.contains(f6145)) {
               return f4448;
            } else if (var1.contains(f0409)) {
               return f3960;
            } else if (var1.contains(f1113)) {
               return f1081;
            } else if (var1.contains(f7132)) {
               return f6456;
            } else if (!var1.contains(f1969) && !var1.contains(f1180)) {
               if (var1.contains(f1706)) {
                  return f4361;
               } else if (var1.contains(f2295)) {
                  return f1172;
               } else if (var1.contains(f1300)) {
                  return f4273;
               } else if (!var1.contains(f7292) && !var1.contains(f5945)) {
                  if (var1.contains(f6393)) {
                     return f3906;
                  } else if (!var1.contains(f6333) && !var1.contains(f7049) && !var1.contains(f1374)) {
                     if (!var1.contains(f5786) && !var1.contains(f0636)) {
                        if (var1.contains(f0760)) {
                           return f4955;
                        } else if (var1.contains(f3061)) {
                           return f2479;
                        } else {
                           int var2 = var0.indexOf(95);
                           String var3 = var2 >= 0 ? var0.substring(0, var2) : var0;
                           int var4 = var3.lastIndexOf(46);
                           String var5 = (var4 >= 0 ? var3.substring(var4 + 1) : var3).replaceAll(f3069, f0417).replace('-', ' ').replace('.', ' ').trim();
                           return var5.isEmpty() ? f4723 : var5;
                        }
                     } else {
                        return f4315;
                     }
                  } else {
                     return f3993;
                  }
               } else {
                  return f3502;
               }
            } else {
               return DZdwqvtmecfNoMAuRQMCyvC;
            }
         } else {
            return f3361;
         }
      } else {
         return f4723;
      }
   }

   public C0185() {
      super(f5292, f7314, C0574.u, 0.0F, 0.3F);
      this.f0870 = (C1004)this.m1867(new C1004(f3957, f5751, new String[]{f5751, f4723, f3864, f6335}));
      this.f1591 = (C0365)this.m1867(new C0365(f3080, true));
      this.f6304 = (C0365)this.m1867(new C0365(f2466, true));
      this.f5110 = (C0365)this.m1867(new C0365(f2909, true));
      this.f2209 = (C0918)this.m1867(new C0918(f2028, (double)30.0F, (double)0.0F, (double)120.0F, (double)1.0F, f8464));
      this.f6084 = (C0365)this.m1867(new C0365(f6770, false));
      this.f7785 = (C0365)this.m1867(new C0365(f7634, false));
      this.f1289 = f6904;
      this.f3008 = -1.0F;
   }

   protected void m2067() {
      this.m1821();
      C0683.m3171();
   }

   protected void m0250() {
      C0683.m1753();
   }

   public void m1252() {
      this.m1821();
      C0683.m2384();
      if (f2862.field_1687 != null && f2862.field_1724 != null) {
         if (++this.f6169 % 10 == 0) {
            this.m2756();
         }

         long var1 = System.currentTimeMillis();
         if (var1 - this.f3719 > 2000L) {
            this.f3719 = var1;
            this.f1371 = m1596();
         }
      } else {
         this.f1970 = false;
      }

   }

   private void m1821() {
      C0683.m1682(this.f7785.m0946());
      C0683.m1247(this.f6084.m0946() && !this.f0870.m0707(f3864) && !this.f0870.m0707(f6335));
   }

   private void m2756() {
      class_2619 var1 = null;
      double var2 = Double.MAX_VALUE;

      try {
         for(class_2586 var5 : f2862.field_1687.method_72019()) {
            if (var5 instanceof class_2619 var6) {
               if (var6.method_60784().method_60754() && !var6.method_54079().method_7960()) {
                  double var7 = var5.method_11016().method_10262(f2862.field_1724.method_24515());
                  if (var7 < var2) {
                     var2 = var7;
                     var1 = var6;
                  }
               }
            }
         }
      } catch (RuntimeException var9) {
         var1 = null;
      }

      if (var1 == null) {
         this.f1970 = false;
      } else {
         class_9793 var10 = var1.method_60784().method_60759();
         this.f1954 = var10 == null ? var1.method_54079().method_7964().getString() : var10.comp_2836().getString();
         long var11 = var1.method_60784().method_60761();
         int var12 = var10 == null ? 0 : var10.method_60750();
         if (var12 > 0) {
            this.f3008 = Math.max(0.0F, Math.min(1.0F, (float)var11 / (float)var12));
            String var10001 = m3357(var11 / 20L);
            this.f1289 = var10001 + m3357((long)var12 / 20L);
         } else {
            this.f3008 = -1.0F;
            this.f1289 = m3357(var11 / 20L);
         }

         this.f1970 = true;
      }

   }

   private static String m3357(long var0) {
      return String.format(Locale.ROOT, f4157, var0 / 60L, var0 % 60L);
   }

   private static String m1596() {
      try {
         Path var0 = FabricLoader.getInstance().getConfigDir().resolve(f6884);
         if (!Files.isRegularFile(var0, new LinkOption[0])) {
            return null;
         } else {
            String var1 = (new String(ConfigPaths.f7443.m0369(var0, 8192), StandardCharsets.UTF_8)).trim();
            if (var1.isEmpty()) {
               return null;
            } else {
               int var2 = var1.indexOf(10);
               if (var2 >= 0) {
                  var1 = var1.substring(0, var2).trim();
               }

               return var1.length() > 120 ? var1.substring(0, 120).trim() : var1;
            }
         }
      } catch (Exception var3) {
         return null;
      }
   }

   protected void m1208(class_332 var1, float var2, boolean var3) {
      String var4 = null;
      String var5 = null;
      float var6 = -1.0F;
      boolean var7 = false;
      long var8 = System.currentTimeMillis();
      long var10 = this.f2209.m1886() <= 0 ? Long.MAX_VALUE : (long)this.f2209.m1886() * 1000L;
      boolean var12 = !this.f0870.m0707(f3864) && !this.f0870.m0707(f6335);
      boolean var13 = !this.f0870.m0707(f4723) && !this.f0870.m0707(f6335);
      boolean var14 = !this.f0870.m0707(f4723) && !this.f0870.m0707(f3864);
      if (var3) {
         var4 = f8259;
         var5 = f2969;
         var6 = 0.4F;
         var7 = true;
      } else {
         C0824 var15 = C0683.m1856();
         if (var12 && var15.m0946()) {
            var4 = var15.m1155();
            String var16 = m1108(var15.m1172());
            if (var15.m2510()) {
               var7 = true;
               var5 = var15.m1741() > 0L ? var16 + m3357(var15.m1180()) + m3357(var15.m1741()) : var16;
               var6 = var15.m0619();
            } else if (var15.m1649()) {
               var5 = var16.makeConcatWithConstants<invokedynamic>(var16);
               var6 = var15.m0619();
            } else {
               var5 = var16;
            }
         } else if (var12) {
            var5 = C0683.m0836();
         }

         if (var4 == null && var13 && this.f1970 && this.f1954 != null) {
            var4 = this.f1954;
            var5 = this.f1289.isEmpty() ? f7031 : this.f1289.makeConcatWithConstants<invokedynamic>(this.f1289);
            var6 = this.f3008;
            var7 = true;
         }

         if (var4 == null && var13 && f1987 != null && !f1987.isEmpty() && var8 - f1146 < var10) {
            var4 = f1987;
            var5 = f7031;
            var7 = true;
         }

         if (var4 == null && var14 && this.f1371 != null && !this.f1371.isEmpty()) {
            var4 = this.f1371;
            var5 = f6335;
         }

         if (var4 == null && var13 && f2980 != null && var8 - f7599 < var10) {
            var4 = f2980;
            var5 = f0689;
            var7 = true;
         }
      }

      boolean var20 = var4 != null;
      if (!var20) {
         if (!this.f5110.m0946() && !var3) {
            this.f4265 = 120.0F;
            this.f2740 = 20.0F;
            return;
         }

         var4 = FHGkaRSXBLGH;
         if (var5 == null) {
            var5 = f0554;
         }
      }

      float var21 = 172.0F;
      boolean var17 = var20 && this.f6304.m0946() && var6 >= 0.0F;
      float var18 = (float)(44 + (var17 ? 8 : 4));
      m1758(var1, 0.0F, 0.0F, var21, var18);
      m1243(var1, C0574.u, f5292, 0.0F, 0.0F, var21);
      if (this.f1591.m0946()) {
         m2763(var1, var21 - 34.0F, 10.5F, var7);
      }

      C1039.m3188(var1, C1039.m2984(var4, var21 - 12.0F, 7.5F, true), 6.0F, 23.0F, 7.5F, var20 ? -1 : -5855570, true);
      C1039.m3188(var1, C1039.m2984(var5, var21 - 12.0F, 6.0F, false), 6.0F, 33.0F, 6.0F, var20 ? Events.m1148().m0222() : -9803150, false);
      if (var17) {
         float var19 = var21 - 12.0F;
         C1039.m2876(var1, 6.0F, var18 - 6.0F, var19, 2.0F, 1.0F, 822083583);
         C1039.m1211(var1, 6.0F, var18 - 6.0F, Math.max(2.0F, var19 * var6), 2.0F, 1.0F, Events.m1148().m2586(0.0F), Events.m1148().m2586(0.5F));
      }

      this.f4265 = var21;
      this.f2740 = var18;
   }

   private static void m2763(class_332 var0, float var1, float var2, boolean var3) {
      double var4 = C0705.m1166();
      int var6 = Events.m1148().m0222();

      for(int var7 = 0; var7 < 4; ++var7) {
         float var8 = !var3 ? 2.0F : 2.5F + 5.5F * (float)Math.abs(Math.sin(var4 * 4.2 + (double)var7 * 1.1));
         int var9 = var3 ? C0067.m2644(var6, 224) : -11184802;
         C1039.m2876(var0, var1 + (float)var7 * 4.0F, var2 - var8 / 2.0F, 2.2F, var8, 1.0F, var9);
      }

   }

   static {
      f0211 = f5749[0];
      f1451 = f5749[1];
      f4434 = f5749[2];
      f0616 = f5749[3];
      f5807 = f5749[4];
      f6072 = f5749[5];
      f0322 = f5749[6];
      WnhkqsenPRSNoVU = f5749[7];
      f4150 = f5749[8];
      f4080 = f5749[9];
      f3736 = f5749[10];
      f6974 = f5749[11];
      f4788 = f5749[12];
      f3445 = f5749[13];
      f6122 = f5749[14];
      f6183 = f5749[15];
      f0520 = f5749[16];
      f5071 = f5749[17];
      f5940 = f5749[18];
      f5193 = f5749[19];
      f8514 = f5749[20];
      f3857 = f5749[21];
      f0484 = f5749[22];
      f0227 = f5749[23];
      f6796 = f5749[24];
      f7562 = f5749[25];
      f5588 = f5749[26];
      f7147 = f5749[27];
      f2184 = f5749[28];
      f4758 = f5749[29];
      f3693 = f5749[30];
      f7699 = f5749[31];
      f6299 = f5749[32];
      f3599 = f5749[33];
      f8002 = f5749[34];
      f3669 = f5749[35];
      f1274 = f5749[36];
      f2545 = f5749[37];
      f1857 = f5749[38];
      f3787 = f5749[39];
      f3861 = f5749[40];
      f1323 = f5749[41];
      f2826 = f5749[42];
      f2910 = f5749[43];
      f3126 = f5749[44];
      f4152 = f5749[45];
      f0054 = f5749[46];
      f5314 = f5749[47];
      f3539 = f5749[48];
      f3768 = f5749[49];
      f5694 = f5749[50];
      f6285 = f5749[51];
      f7050 = f5749[52];
      f3867 = f5749[53];
      f4951 = f5749[54];
      f1758 = f5749[55];
      f6408 = f5749[56];
      f1021 = f5749[57];
      f5701 = f5749[58];
      f5175 = f5749[59];
      f6136 = f5749[60];
      f0703 = f5749[61];
      f7137 = f5749[62];
      f4607 = f5749[63];
      f3999 = f5749[64];
      f6861 = f5749[65];
      f7790 = f5749[66];
      f5423 = f5749[67];
      f4297 = f5749[68];
      f6103 = f5749[69];
      f2305 = f5749[70];
      f4016 = f5749[71];
      f6499 = f5749[72];
      f5638 = f5749[73];
      f6708 = f5749[74];
      f7696 = f5749[75];
      f4960 = f5749[76];
      f3878 = f5749[77];
      f1658 = f5749[78];
      f2890 = f5749[79];
      f6153 = f5749[80];
      f7307 = new String[]{f0211, f1451, f4434, f0616, f5807, f6072, f0322, WnhkqsenPRSNoVU, f4150, f4080, f3736, f6974, f4788, f3445, f6122, f6183, f0520, f5071, f5940, f5193, f8514, f3857, f0484, f0227, f6796, f7562, f5588, f7147, f2184, f4758, f3693, f7699, f6299, f3599, f8002, f3669, f1274, f2545, f1857, f3787, f3861, f1323, f2826, f2910, f3126, f4152, f0054, f5314, f3539, f3768, f5694, f6285, f7050, f3867, f4951, f1758, f6408, f1021, f5701, f5175, f6136, f0703, f7137, f4607, f3999, f6861, f7790, f5423, f4297, f6103, f2305, f4016, f6499, f5638, f6708, f7696, f4960, f3878, f1658, f2890, f6153};
      f0292 = f7307[0];
      f6426 = f7307[1];
      f3087 = f7307[2];
      f5115 = f7307[3];
      f4566 = f7307[4];
      f2115 = f7307[5];
      f2232 = f7307[6];
      f0317 = f7307[7];
      f0464 = f7307[8];
      f1595 = f7307[9];
      f1178 = f7307[10];
      f4645 = f7307[11];
      f8163 = f7307[12];
      f2587 = f7307[13];
      f4915 = f7307[14];
      f5200 = f7307[15];
      f0376 = f7307[16];
      f3139 = f7307[17];
      f6145 = f7307[18];
      f4448 = f7307[19];
      f0409 = f7307[20];
      f3960 = f7307[21];
      f1113 = f7307[22];
      f1081 = f7307[23];
      f7132 = f7307[24];
      f6456 = f7307[25];
      f1969 = f7307[26];
      f1180 = f7307[27];
      DZdwqvtmecfNoMAuRQMCyvC = f7307[28];
      f1706 = f7307[29];
      f4361 = f7307[30];
      f2295 = f7307[31];
      f1172 = f7307[32];
      f1300 = f7307[33];
      f4273 = f7307[34];
      f7292 = f7307[35];
      f5945 = f7307[36];
      f3502 = f7307[37];
      f6393 = f7307[38];
      f3906 = f7307[39];
      f6333 = f7307[40];
      f7049 = f7307[41];
      f1374 = f7307[42];
      f3993 = f7307[43];
      f5786 = f7307[44];
      f0636 = f7307[45];
      f4315 = f7307[46];
      f0760 = f7307[47];
      f4955 = f7307[48];
      f3061 = f7307[49];
      f2479 = f7307[50];
      f3069 = f7307[51];
      f0417 = f7307[52];
      f4723 = f7307[53];
      f3361 = f7307[54];
      f5292 = f7307[55];
      f7314 = f7307[56];
      f3957 = f7307[57];
      f5751 = f7307[58];
      f3864 = f7307[59];
      f6335 = f7307[60];
      f3080 = f7307[61];
      f2466 = f7307[62];
      f2909 = f7307[63];
      f2028 = f7307[64];
      f8464 = f7307[65];
      f6770 = f7307[66];
      f7634 = f7307[67];
      f6904 = f7307[68];
      f2147 = f7307[69];
      f4157 = f7307[70];
      f6884 = f7307[71];
      f8259 = f7307[72];
      f2969 = f7307[73];
      f1345 = f7307[74];
      f1363 = f7307[75];
      f7031 = f7307[76];
      f1884 = f7307[77];
      f0689 = f7307[78];
      FHGkaRSXBLGH = f7307[79];
      f0554 = f7307[80];
   }

   // $FF: synthetic method
   private static CallSite m0649(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f7307[var3] + var4;
   }

   // $FF: synthetic method
   private static int m1563(int var0) {
      return var0 ^ 1946395807;
   }
}
