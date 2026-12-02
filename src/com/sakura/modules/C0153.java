package com.sakura.modules;

import com.sakura.internal.C0712;
import com.sakura.util.C0314;
import com.sakura.render.C0574;
import com.sakura.shaders.C1039;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_1937;
import net.minecraft.class_332;

public class C0153 extends C1007 {
   private final C0314 f3617;
   private double f7433;
   private double eHvxhUKtniahxohn;
   private long f1080;
   private double f0731;
   // $FF: synthetic field
   private static final String[] f5369;
   // $FF: synthetic field
   private static final String f7951;
   // $FF: synthetic field
   private static final String f2391;
   // $FF: synthetic field
   private static final String f4036;
   // $FF: synthetic field
   private static final String f5865;
   // $FF: synthetic field
   private static final String f8070;
   // $FF: synthetic field
   private static final String f1763;
   // $FF: synthetic field
   private static final String f8245;
   // $FF: synthetic field
   private static final String f1257;
   // $FF: synthetic field
   private static final String f0858;
   // $FF: synthetic field
   private static final String f5999;
   // $FF: synthetic field
   private static final int f8155 = 451127979;
   // $FF: synthetic field
   private static final String[] f6280 = C0712.m1984("NpwEC2MYhLXp4TzL6VoxBSstQq1fawpd0ctBynuSbLWMqbeku5noRxN5vdiPchKQSg1bdxDHMu00cjvgSe4aMUwnz8SZEnsCZ7cPYY6QbGU7vIv4JJz7QKNHo3KxLpils/EuragzJgfrmcTuvcJo3MfwCI8yvKkAtQFyZYOxu2FAdHo4qgTvwE8Q9fcy7+Vu3hMeZ/LzGlDZ3TvaSKDS/VB5VHQLvQ0Sj9OLoKl6Ac3x9QQHGKnCcWHpmdZJLxMekBUnffHNXub3qs20otpnBFdqW6hXNc1tz5Twp+Zd+94i/xGLOP8NjJb1qqPH5vpWY12x/tXYlesIrtOOKS3ZIv28Mi6/9I6+TEAgN1mNqi61gKeEuGunjUa8NpORe/LropYv6sU+PLkBcgQCxfBalpYg099EOn5bs5W754VYjAi8jw==");
   // $FF: synthetic field
   private static final String f7930;
   // $FF: synthetic field
   private static final String f4857;
   // $FF: synthetic field
   private static final String f7286;
   // $FF: synthetic field
   private static final String f6995;
   // $FF: synthetic field
   private static final String f6773;
   // $FF: synthetic field
   private static final String f2937;
   // $FF: synthetic field
   private static final String f7216;
   // $FF: synthetic field
   private static final String f7121;
   // $FF: synthetic field
   private static final String f0811;
   // $FF: synthetic field
   private static final String f5470;

   public C0153() {
      super(f7951, f2391, C0574.d, 0.0F, 0.97F);
      this.f3617 = (C0314)this.m1867(new C0314(f4036, List.of(f5865, f8070, f1763), new String[]{f5865, f8070, f1763}));
   }

   public void m1252() {
      if (f2862.field_1724 != null) {
         long var1 = System.currentTimeMillis();
         double var3 = f2862.field_1724.method_23317() - this.f7433;
         double var5 = f2862.field_1724.method_23321() - this.eHvxhUKtniahxohn;
         if (this.f1080 > 0L) {
            double var7 = Math.sqrt(var3 * var3 + var5 * var5) * (double)20.0F;
            this.f0731 = this.f0731 * 0.7 + var7 * 0.3;
         }

         this.f7433 = f2862.field_1724.method_23317();
         this.eHvxhUKtniahxohn = f2862.field_1724.method_23321();
         this.f1080 = var1;
      }
   }

   protected void m1208(class_332 var1, float var2, boolean var3) {
      double var4 = f2862.field_1724 != null ? f2862.field_1724.method_23317() : (double)0.0F;
      double var6 = f2862.field_1724 != null ? f2862.field_1724.method_23318() : (double)0.0F;
      double var8 = f2862.field_1724 != null ? f2862.field_1724.method_23321() : (double)0.0F;
      boolean var10 = f2862.field_1687 != null && f2862.field_1687.method_27983() == class_1937.field_25180;
      double var11 = var10 ? (double)8.0F : (double)0.125F;
      ArrayList var13 = new ArrayList();
      if (this.f3617.m0707(f5865)) {
         var13.add(new String[]{f5865, String.format(Locale.ROOT, f8245, var4, var6, var8)});
      }

      if (this.f3617.m0707(f8070)) {
         var13.add(new String[]{var10 ? f1257 : f8070, String.format(Locale.ROOT, f0858, var4 * var11, var8 * var11)});
      }

      if (this.f3617.m0707(f1763)) {
         var13.add(new String[]{f1763, String.format(Locale.ROOT, f5999, this.f0731)});
      }

      if (var13.isEmpty()) {
         var13.add(new String[]{f5865, String.format(Locale.ROOT, f8245, var4, var6, var8)});
      }

      String[][] var14 = (String[][])var13.toArray(new String[0][]);
      float var15 = 110.0F;

      for(String[] var19 : var14) {
         var15 = Math.max(var15, C1039.m2190(var19[0], 6.5F, true) + C1039.m2190(var19[1], 6.5F, false) + 22.0F);
      }

      float var23 = 11.0F;
      float var24 = (float)var14.length * var23 + 6.0F;
      m1758(var1, 0.0F, 0.0F, var15, var24);
      float var25 = 3.0F;

      for(String[] var22 : var14) {
         C1039.m0299(var1, var22[0], 7.0F, var25 + var23 / 2.0F, 6.5F, -5855570, true);
         C1039.ksbgSHwzHREtLRaYAKGYF(var1, var22[1], var15 - 7.0F, var25 + var23 / 2.0F, 6.5F, -1, false);
         var25 += var23;
      }

      this.f4265 = var15;
      this.f2740 = var24;
   }

   static {
      f7930 = f6280[0];
      f4857 = f6280[1];
      f7286 = f6280[2];
      f6995 = f6280[3];
      f6773 = f6280[4];
      f2937 = f6280[5];
      f7216 = f6280[6];
      f7121 = f6280[7];
      f0811 = f6280[8];
      f5470 = f6280[9];
      f5369 = new String[]{f7930, f4857, f7286, f6995, f6773, f2937, f7216, f7121, f0811, f5470};
      f7951 = f5369[0];
      f2391 = f5369[1];
      f4036 = f5369[2];
      f5865 = f5369[3];
      f8070 = f5369[4];
      f1763 = f5369[5];
      f8245 = f5369[6];
      f1257 = f5369[7];
      f0858 = f5369[8];
      f5999 = f5369[9];
   }

   // $FF: synthetic method
   private static int m2943(int var0) {
      return var0 ^ -640801429;
   }
}
