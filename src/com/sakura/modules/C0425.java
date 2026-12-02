package com.sakura.modules;

import com.sakura.worldutil.C0039;
import com.sakura.internal.C0767;
import com.sakura.util.C0365;
import com.sakura.events.Events;
import com.sakura.render.C0574;
import com.sakura.shaders.C1039;
import java.util.Locale;
import net.minecraft.class_332;

public class C0425 extends C0866 {
   private final C0365 f6601;
   // $FF: synthetic field
   private static final String[] f2386;
   // $FF: synthetic field
   private static final String f1930;
   // $FF: synthetic field
   private static final String f6933;
   // $FF: synthetic field
   private static final String f0634;
   // $FF: synthetic field
   private static final String f7078;
   // $FF: synthetic field
   private static final String f3255;
   // $FF: synthetic field
   private static final String f6081;
   // $FF: synthetic field
   private static final String f8121;
   // $FF: synthetic field
   private static final String f1811;
   // $FF: synthetic field
   private static final String f5435;
   // $FF: synthetic field
   private static final String f7650;
   // $FF: synthetic field
   private static final String f2182;
   // $FF: synthetic field
   private static final int qjDRGTXkuDnvb = -1199337452;
   // $FF: synthetic field
   private static final int f3563 = -196785776;
   // $FF: synthetic field
   private static final int f4914 = -1098429646;
   // $FF: synthetic field
   private static final String[] f1229 = C0767.m1087("pclPGWlSSaIKa4I/hrdUT0TcZRtN2O+pnzLicLPM7Z3dvaKpJLjE0kAHpPEazffmxpke0aDq+nwsjgOACBNjW5vV5ZLvgYVYII+R32xfoJJIZmk/2pm/9M5JbWl5xWc5JQTZI8VTFZjelPh7kbbhvIlM1d/5K2Np+wo6BbK5gzoslb4PpqMte5erTwzLogEaHvArWej2VQ4mJTYjqu08m4X0WSkYbL+cp8Tz6D2XWS3aXBodDVhOJGoJeQxabh41aL6vSIxSpUWvcICbMjSRQor7evu79f1ZKE5Yfm/eFsfnodr0aJTz7oH3y12zktsxCjSnodFtlGdYkhZ5lEQl6vH6saQvq0R8KC1TCFX/5pMl/MII9RtKId7Uz787pjg3Q2ovD5FmVzXi1+gg6UoZIH1IHEsAcosChDqg6jqC6TkdTDRS9VAO0GcT/uemDQ==");
   // $FF: synthetic field
   private static final String f4794;
   // $FF: synthetic field
   private static final String f3424;
   // $FF: synthetic field
   private static final String f6453;
   // $FF: synthetic field
   private static final String f4350;
   // $FF: synthetic field
   private static final String f0972;
   // $FF: synthetic field
   private static final String f1489;
   // $FF: synthetic field
   private static final String f3734;
   // $FF: synthetic field
   private static final String f6048;
   // $FF: synthetic field
   private static final String f4814;
   // $FF: synthetic field
   private static final String f6606;
   // $FF: synthetic field
   private static final String f7597;

   public C0425() {
      super(f1930, f6933, C0574.r, 1.0F, 0.42F);
      this.f6601 = (C0365)this.m1867(new C0365(f0634, true));
   }

   protected void m1208(class_332 var1, float var2, boolean var3) {
      float var4 = 150.0F;
      float var5 = this.f6601.m0946() ? 62.0F : 32.0F;
      m1758(var1, 0.0F, 0.0F, var4, var5);
      long var6 = C0039.m1909() / 1000L;
      String var8 = var6 >= 3600L ? String.format(Locale.ROOT, f7078, var6 / 3600L, var6 / 60L % 60L, var6 % 60L) : String.format(Locale.ROOT, f3255, var6 / 60L, var6 % 60L);
      int var9 = C0039.m2937();
      int var10 = C0039.m1352();
      String var11 = String.format(Locale.ROOT, f6081, var10 == 0 ? (float)var9 : (float)var9 / (float)var10);
      String[] var12 = new String[]{f8121, f1811, f5435, f7650};
      String[] var13 = new String[]{var8, String.valueOf(var10), String.valueOf(var9), var11};
      float[] var14 = new float[]{7.0F, 58.0F, 88.0F, 116.0F};

      for(int var15 = 0; var15 < 4; ++var15) {
         C1039.m3188(var1, var12[var15], var14[var15], 5.0F, 5.2F, -9803150, false);
         C1039.m3188(var1, var13[var15], var14[var15], 12.0F, 10.0F, -1, true);
      }

      if (this.f6601.m0946()) {
         float var17 = 30.0F;
         C1039.m2876(var1, 5.0F, var17, var4 - 10.0F, 27.0F, 5.0F, 419430399);
         if (f2862.field_1724 != null) {
            C1039.m0271(var1, f2862.field_1724.method_52814(), 9.0F, var17 + 4.0F, 19.0F);
         }

         C1039.m3188(var1, C0435.m0461(f2862.method_1548().method_1676()), 33.0F, var17 + 5.0F, 7.2F, -1, true);
         String var16 = !f2862.method_1542() && f2862.method_1558() != null ? f2862.method_1558().field_3761 : f2182;
         C1039.m3188(var1, C1039.m2984(var16, var4 - 48.0F, 5.8F, false), 33.0F, var17 + 15.0F, 5.8F, Events.m1148().m0222(), false);
      }

      this.f4265 = var4;
      this.f2740 = var5;
   }

   static {
      f4794 = f1229[0];
      f3424 = f1229[1];
      f6453 = f1229[2];
      f4350 = f1229[3];
      f0972 = f1229[4];
      f1489 = f1229[5];
      f3734 = f1229[6];
      f6048 = f1229[7];
      f4814 = f1229[8];
      f6606 = f1229[9];
      f7597 = f1229[10];
      f2386 = new String[]{f4794, f3424, f6453, f4350, f0972, f1489, f3734, f6048, f4814, f6606, f7597};
      f1930 = f2386[0];
      f6933 = f2386[1];
      f0634 = f2386[2];
      f7078 = f2386[3];
      f3255 = f2386[4];
      f6081 = f2386[5];
      f8121 = f2386[6];
      f1811 = f2386[7];
      f5435 = f2386[8];
      f7650 = f2386[9];
      f2182 = f2386[10];
   }

   // $FF: synthetic method
   private static int m0523(int var0) {
      return var0 ^ -767067577;
   }

   // $FF: synthetic method
   private static int m2383(int var0) {
      return var0 ^ -586671748;
   }

   // $FF: synthetic method
   private static int m3049(int var0) {
      return var0 ^ 83525642;
   }
}
