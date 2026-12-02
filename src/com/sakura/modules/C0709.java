package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.internal.C0775;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.util.C1046;
import com.sakura.render.C0574;
import net.minecraft.class_5636;
import org.joml.Vector4f;

public class C0709 extends C0777 {
   public static C0709 f1914;
   private final C1046 f1125;
   private final C0365 f8480;
   private final C0918 f7332;
   private final C1046 f5035;
   private final C1004 f0729;
   private final C1046 f2082;
   private final C0365 f3582;
   private final C1004 f1433;
   private final C0702 f8500;
   private final C0365 f2915;
   private final C0918 f4809;
   private final C0918 f7101;
   private final C1046 f0807;
   private final C0365 f2472;
   private final C0702 f5560;
   private final C0918 f4956;
   private final C0702 f0894;
   private final C0918 f1455;
   // $FF: synthetic field
   private static final String[] f6135;
   // $FF: synthetic field
   private static final String f2307;
   // $FF: synthetic field
   private static final String f0590;
   // $FF: synthetic field
   private static final String f5918;
   // $FF: synthetic field
   private static final String f7434;
   // $FF: synthetic field
   private static final String f5477;
   // $FF: synthetic field
   private static final String f0976;
   // $FF: synthetic field
   private static final String f7776;
   // $FF: synthetic field
   private static final String f0927;
   // $FF: synthetic field
   private static final String f7407;
   // $FF: synthetic field
   private static final String f8175;
   // $FF: synthetic field
   private static final String f2251;
   // $FF: synthetic field
   private static final String f0904;
   // $FF: synthetic field
   private static final String f2510;
   // $FF: synthetic field
   private static final String f7977;
   // $FF: synthetic field
   private static final String f4821;
   // $FF: synthetic field
   private static final String f5096;
   // $FF: synthetic field
   private static final String f1423;
   // $FF: synthetic field
   private static final String f1803;
   // $FF: synthetic field
   private static final String f6551;
   // $FF: synthetic field
   private static final String f6538;
   // $FF: synthetic field
   private static final String f1278;
   // $FF: synthetic field
   private static final String f7607;
   // $FF: synthetic field
   private static final String f3135;
   // $FF: synthetic field
   private static final String f8052;
   // $FF: synthetic field
   private static final String f6584;
   // $FF: synthetic field
   private static final String f6891;
   // $FF: synthetic field
   private static final String f6636;
   // $FF: synthetic field
   private static final String f1089;
   // $FF: synthetic field
   private static final int f2235 = 180905113;
   // $FF: synthetic field
   private static final int f1174 = -286609069;
   // $FF: synthetic field
   private static final String[] f1303 = new String[]{"World", "Client-side time, weather and fog", "Time", "Custom Time", "Time Value", "Weather", "Weather Mode", "Clear", "Server", "Rain", "Thunder", "Fog", "Enable", "Shade", "Color", "Vanilla", "Fog Color", "Rainbow Fog", "Density", "%", "Falloff", "Fluid Fog", "Enable Fluid", "Water Color", "Water Distance", "x", "Lava Color", "Lava Distance"};
   // $FF: synthetic field
   private static final String f0235;
   // $FF: synthetic field
   private static final String f3916;
   // $FF: synthetic field
   private static final String f5719;
   // $FF: synthetic field
   private static final String SbsbftNQNKdG;
   // $FF: synthetic field
   private static final String f8492;
   // $FF: synthetic field
   private static final String f5319;
   // $FF: synthetic field
   private static final String f0388;
   // $FF: synthetic field
   private static final String f3408;
   // $FF: synthetic field
   private static final String f8134;
   // $FF: synthetic field
   private static final String f0218;
   // $FF: synthetic field
   private static final String f7950;
   // $FF: synthetic field
   private static final String f0437;
   // $FF: synthetic field
   private static final String f4785;
   // $FF: synthetic field
   private static final String f4410;
   // $FF: synthetic field
   private static final String f3838;
   // $FF: synthetic field
   private static final String f4029;
   // $FF: synthetic field
   private static final String f2885;
   // $FF: synthetic field
   private static final String f7364;
   // $FF: synthetic field
   private static final String f0153;
   // $FF: synthetic field
   private static final String f1545;
   // $FF: synthetic field
   private static final String f0145;
   // $FF: synthetic field
   private static final String f1906;
   // $FF: synthetic field
   private static final String f2578;
   // $FF: synthetic field
   private static final String f2869;
   // $FF: synthetic field
   private static final String f2559;
   // $FF: synthetic field
   private static final String kNkjudebcrYNZGGgHS;
   // $FF: synthetic field
   private static final String f4274;
   // $FF: synthetic field
   private static final String f0748;

   public C0709() {
      super(f2307, f0590, C0418.b, C0574.C);
      this.f1125 = (C1046)this.m1867(new C1046(f5918));
      this.f8480 = (C0365)this.f1125.m1867(new C0365(f7434, true));
      this.f7332 = (C0918)this.f1125.m1867(new C0918(f5477, (double)13800.0F, (double)0.0F, (double)24000.0F, (double)100.0F));
      this.f5035 = (C1046)this.m1867(new C1046(f0976));
      this.f0729 = (C1004)this.f5035.m1867(new C1004(f7776, f0927, new String[]{f7407, f0927, f8175, f2251}));
      this.f2082 = (C1046)this.m1867(new C1046(f0904));
      this.f3582 = (C0365)this.f2082.m1867(new C0365(f2510, true));
      this.f1433 = (C1004)this.f2082.m1867(new C1004(f7977, f4821, new String[]{f4821, f5096}));
      this.f8500 = (C0702)this.f2082.m1867(new C0702(f1423, -7570471, true));
      this.f2915 = (C0365)this.f2082.m1867(new C0365(f1803, false));
      this.f4809 = (C0918)this.f2082.m1867(new C0918(f6551, (double)35.0F, (double)0.0F, (double)100.0F, (double)1.0F, f6538));
      this.f7101 = (C0918)this.f2082.m1867(new C0918(f1278, (double)10.0F, (double)0.0F, (double)100.0F, (double)1.0F, f6538));
      this.f0807 = (C1046)this.m1867(new C1046(f7607));
      this.f2472 = (C0365)this.f0807.m1867(new C0365(f3135, false));
      this.f5560 = (C0702)this.f0807.m1867(new C0702(f8052, -12743681, false));
      this.f4956 = (C0918)this.f0807.m1867(new C0918(f6584, (double)1.5F, 0.3, (double)4.0F, 0.1, f6891));
      this.f0894 = (C0702)this.f0807.m1867(new C0702(f6636, -38400, false));
      this.f1455 = (C0918)this.f0807.m1867(new C0918(f1089, (double)1.0F, 0.3, (double)4.0F, 0.1, f6891));
      f1914 = this;
   }

   public static boolean m1451() {
      return f1914 != null && f1914.m1868();
   }

   public static Long m2254() {
      return m1451() && f1914.f8480.m0946() ? (long)f1914.f7332.m1886() : null;
   }

   public static Float m3040() {
      if (!m1451()) {
         return null;
      } else {
         String var0 = (String)f1914.f0729.m1445();
         byte var1 = -1;
         switch (var0.hashCode()) {
            case 2539444:
               if (var0.equals(f8175)) {
                  var1 = 1;
               }
               break;
            case 65193517:
               if (var0.equals(f0927)) {
                  var1 = 0;
               }
               break;
            case 329757892:
               if (var0.equals(f2251)) {
                  var1 = 2;
               }
         }

         Float var10000;
         switch (var1) {
            case 0:
               var10000 = 0.0F;
               break;
            case 1:
            case 2:
               var10000 = 1.0F;
               break;
            default:
               var10000 = null;
         }

         return var10000;
      }
   }

   public static Float m1641() {
      if (!m1451()) {
         return null;
      } else {
         String var0 = (String)f1914.f0729.m1445();
         byte var1 = -1;
         switch (var0.hashCode()) {
            case 2539444:
               if (var0.equals(f8175)) {
                  var1 = 1;
               }
               break;
            case 65193517:
               if (var0.equals(f0927)) {
                  var1 = 0;
               }
               break;
            case 329757892:
               if (var0.equals(f2251)) {
                  var1 = 2;
               }
         }

         Float var10000;
         switch (var1) {
            case 0:
            case 1:
               var10000 = 0.0F;
               break;
            case 2:
               var10000 = 1.0F;
               break;
            default:
               var10000 = null;
         }

         return var10000;
      }
   }

   public static void m1010(Vector4f var0, class_5636 var1) {
      if (m1451()) {
         C0709 var2 = f1914;
         if (var1 == class_5636.field_27886 && var2.f2472.m0946()) {
            int var6 = var2.f5560.m0222();
            var0.set((float)C0067.m2001(var6) / 255.0F, (float)C0067.m2588(var6) / 255.0F, (float)C0067.m2938(var6) / 255.0F, var0.w);
         } else if (var1 == class_5636.field_27885 && var2.f2472.m0946()) {
            int var5 = var2.f0894.m0222();
            var0.set((float)C0067.m2001(var5) / 255.0F, (float)C0067.m2588(var5) / 255.0F, (float)C0067.m2938(var5) / 255.0F, var0.w);
         } else if (var1 == class_5636.field_27888 || var1 == class_5636.field_60563) {
            if (var2.f3582.m0946() && var2.f1433.m0707(f4821)) {
               int var3 = var2.f2915.m0946() ? C0067.m0449((float)(C0705.m1166() * 0.05 % (double)1.0F), 0.55F, 1.0F, 255) : var2.f8500.m0222();
               float var4 = 0.45F + var2.f4809.m2298() / 100.0F * 0.55F;
               var0.set(var0.x + ((float)C0067.m2001(var3) / 255.0F - var0.x) * var4, var0.y + ((float)C0067.m2588(var3) / 255.0F - var0.y) * var4, var0.z + ((float)C0067.m2938(var3) / 255.0F - var0.z) * var4, var0.w);
            }

         }
      }
   }

   public static boolean m1986(float[] var0, class_5636 var1) {
      if (!m1451()) {
         return false;
      } else {
         C0709 var2 = f1914;
         if (var1 == class_5636.field_27886 && var2.f2472.m0946()) {
            var0[0] *= var2.f4956.m2298();
            var0[1] *= var2.f4956.m2298();
            return true;
         } else if (var1 == class_5636.field_27885 && var2.f2472.m0946()) {
            var0[0] *= var2.f1455.m2298();
            var0[1] *= var2.f1455.m2298();
            return true;
         } else if (var1 != class_5636.field_27888 && var1 != class_5636.field_60563) {
            return false;
         } else if (!var2.f3582.m0946()) {
            return false;
         } else {
            float var3 = var2.f4809.m2298() / 100.0F;
            float var4 = var0[3] * (1.0F - var3 * 0.82F);
            float var5 = var4 * (var2.f7101.m2298() / 100.0F) * (1.0F - var3 * 0.5F);
            var0[0] = Math.min(var0[0], var5);
            var0[1] = Math.min(var0[1], var4);
            return true;
         }
      }
   }

   static {
      f0235 = f1303[0];
      f3916 = f1303[1];
      f5719 = f1303[2];
      SbsbftNQNKdG = f1303[3];
      f8492 = f1303[4];
      f5319 = f1303[5];
      f0388 = f1303[6];
      f3408 = f1303[7];
      f8134 = f1303[8];
      f0218 = f1303[9];
      f7950 = f1303[10];
      f0437 = f1303[11];
      f4785 = f1303[12];
      f4410 = f1303[13];
      f3838 = f1303[14];
      f4029 = f1303[15];
      f2885 = f1303[16];
      f7364 = f1303[17];
      f0153 = f1303[18];
      f1545 = f1303[19];
      f0145 = f1303[20];
      f1906 = f1303[21];
      f2578 = f1303[22];
      f2869 = f1303[23];
      f2559 = f1303[24];
      kNkjudebcrYNZGGgHS = f1303[25];
      f4274 = f1303[26];
      f0748 = f1303[27];
      f6135 = new String[]{f0235, f3916, f5719, SbsbftNQNKdG, f8492, f5319, f0388, f3408, f8134, f0218, f7950, f0437, f4785, f4410, f3838, f4029, f2885, f7364, f0153, f1545, f0145, f1906, f2578, f2869, f2559, kNkjudebcrYNZGGgHS, f4274, f0748};
      f2307 = f6135[0];
      f0590 = f6135[1];
      f5918 = f6135[2];
      f7434 = f6135[3];
      f5477 = f6135[4];
      f0976 = f6135[5];
      f7776 = f6135[6];
      f0927 = f6135[7];
      f7407 = f6135[8];
      f8175 = f6135[9];
      f2251 = f6135[10];
      f0904 = f6135[11];
      f2510 = f6135[12];
      f7977 = f6135[13];
      f4821 = f6135[14];
      f5096 = f6135[15];
      f1423 = f6135[16];
      f1803 = f6135[17];
      f6551 = f6135[18];
      f6538 = f6135[19];
      f1278 = f6135[20];
      f7607 = f6135[21];
      f3135 = f6135[22];
      f8052 = f6135[23];
      f6584 = f6135[24];
      f6891 = f6135[25];
      f6636 = f6135[26];
      f1089 = f6135[27];
   }

   // $FF: synthetic method
   private static int m0146(int var0) {
      return var0 ^ -702065723;
   }

   // $FF: synthetic method
   private static int m3172(int var0) {
      return var0 ^ 1165759024;
   }
}
