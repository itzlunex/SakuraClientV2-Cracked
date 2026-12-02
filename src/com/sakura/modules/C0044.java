package com.sakura.modules;

import com.sakura.internal.C0962;
import com.sakura.util.C0365;
import com.sakura.events.Events;
import com.sakura.render.C0574;
import com.sakura.shaders.C1039;
import java.util.Locale;
import net.minecraft.class_332;

public class C0044 extends C0809 {
   private static final String[] f1186;
   private final C0365 f0514;
   // $FF: synthetic field
   private static final String[] f1479;
   // $FF: synthetic field
   private static final String f3972;
   // $FF: synthetic field
   private static final String f1168;
   // $FF: synthetic field
   private static final String f4862;
   // $FF: synthetic field
   private static final String f0773;
   // $FF: synthetic field
   private static final String f6454;
   // $FF: synthetic field
   private static final String f5030;
   // $FF: synthetic field
   private static final String f5090;
   // $FF: synthetic field
   private static final String f1102;
   // $FF: synthetic field
   private static final String f4631;
   // $FF: synthetic field
   private static final String f1561;
   // $FF: synthetic field
   private static final String f0323;
   // $FF: synthetic field
   private static final String f2936;
   // $FF: synthetic field
   private static final int f7252 = 1229614287;
   // $FF: synthetic field
   private static final int f3382 = -1188733817;
   // $FF: synthetic field
   private static final String[] f6956 = new String[]{"Compass", "A compass bar with cardinal directions", "Show Degrees", "%03d", "S", "SW", "W", "NW", "N", "NE", "E", "SE"};
   // $FF: synthetic field
   private static final String f0074;
   // $FF: synthetic field
   private static final String f2380;
   // $FF: synthetic field
   private static final String f5941;
   // $FF: synthetic field
   private static final String f5358;
   // $FF: synthetic field
   private static final String f3840;
   // $FF: synthetic field
   private static final String f0789;
   // $FF: synthetic field
   private static final String f2374;
   // $FF: synthetic field
   private static final String f5890;
   // $FF: synthetic field
   private static final String nkap6evjd825b;
   // $FF: synthetic field
   private static final String f7821;
   // $FF: synthetic field
   private static final String f6665;
   // $FF: synthetic field
   private static final String f8161;

   public C0044() {
      super(f3972, f1168, C0574.o, 0.5F, 0.075F);
      this.f0514 = (C0365)this.m1867(new C0365(f4862, true));
   }

   protected void m1208(class_332 var1, float var2, boolean var3) {
      float var4 = 170.0F;
      float var5 = 30.0F;
      float var6 = f2862.field_1724 != null ? f2862.field_1724.method_36454() : 0.0F;
      float var7 = (var6 % 360.0F + 360.0F) % 360.0F;
      m1758(var1, 0.0F, 0.0F, var4, var5);
      float var8 = var4 / 2.0F;
      float var9 = (var4 - 16.0F) / 120.0F;

      for(int var10 = -75; var10 <= 75; var10 += 5) {
         float var11 = var8 + (float)var10 * var9;
         if (!(var11 < 6.0F) && !(var11 > var4 - 6.0F)) {
            float var12 = var7 + (float)var10;
            float var13 = (var12 % 360.0F + 360.0F) % 360.0F;
            if (var10 % 45 == 0) {
               int var14 = Math.round(var13 / 45.0F) % 8;
               C1039.m0363(var1, f1186[var14], var11, 10.0F, 8.0F, -1, true);
               C1039.m2876(var1, var11 - 0.5F, 15.0F, 1.0F, 5.0F, 0.0F, -5855570);
            } else if (var10 % 15 == 0) {
               C1039.m2876(var1, var11 - 0.5F, 16.0F, 1.0F, 4.0F, 0.0F, -9803150);
            } else {
               C1039.m2876(var1, var11 - 0.5F, 17.0F, 1.0F, 3.0F, 0.0F, -12961214);
            }
         }
      }

      C1039.m2876(var1, var8 - 0.75F, 2.0F, 1.5F, 5.0F, 0.0F, Events.m1148().m0222());
      if (this.f0514.m0946()) {
         C1039.m0363(var1, String.format(Locale.ROOT, f0773, Math.round(var7)), var8, 26.0F, 7.0F, -5855570, false);
      }

      this.f4265 = var4;
      this.f2740 = var5;
   }

   static {
      f0074 = f6956[0];
      f2380 = f6956[1];
      f5941 = f6956[2];
      f5358 = f6956[3];
      f3840 = f6956[4];
      f0789 = f6956[5];
      f2374 = f6956[6];
      f5890 = f6956[7];
      nkap6evjd825b = f6956[8];
      f7821 = f6956[9];
      f6665 = f6956[10];
      f8161 = f6956[11];
      f1479 = new String[]{f0074, f2380, f5941, f5358, f3840, f0789, f2374, f5890, nkap6evjd825b, f7821, f6665, f8161};
      f3972 = f1479[0];
      f1168 = f1479[1];
      f4862 = f1479[2];
      f0773 = f1479[3];
      f6454 = f1479[4];
      f5030 = f1479[5];
      f5090 = f1479[6];
      f1102 = f1479[7];
      f4631 = f1479[8];
      f1561 = f1479[9];
      f0323 = f1479[10];
      f2936 = f1479[11];
      f1186 = new String[]{f6454, f5030, f5090, f1102, f4631, f1561, f0323, f2936};
   }

   // $FF: synthetic method
   private static int m2351(int var0) {
      return var0 ^ 1277327385;
   }

   // $FF: synthetic method
   private static int m2789(int var0) {
      return var0 ^ -395213575;
   }
}
