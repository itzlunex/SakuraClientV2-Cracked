package com.sakura.modules;

import com.sakura.worldutil.C0039;
import com.sakura.internal.C0512;
import com.sakura.util.C0314;
import com.sakura.util.C1004;
import com.sakura.render.C0574;
import com.sakura.shaders.C1039;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_332;

public class C0491 extends C0659 {
   private static final DateTimeFormatter f6695;
   private static final DateTimeFormatter f3470;
   private final C0314 f5573;
   private final C1004 f1319;
   // $FF: synthetic field
   private static final String[] f1384;
   // $FF: synthetic field
   private static final String f5518;
   // $FF: synthetic field
   private static final String f8218;
   // $FF: synthetic field
   private static final String f5088;
   // $FF: synthetic field
   private static final String f2950;
   // $FF: synthetic field
   private static final String f3824;
   // $FF: synthetic field
   private static final String f6462;
   // $FF: synthetic field
   private static final String f8083;
   // $FF: synthetic field
   private static final String f2427;
   // $FF: synthetic field
   private static final String f2038;
   // $FF: synthetic field
   private static final String f2520;
   // $FF: synthetic field
   private static final String f1882;
   // $FF: synthetic field
   private static final String f8228;
   // $FF: synthetic field
   private static final String f4527;
   // $FF: synthetic field
   private static final String f5016;
   // $FF: synthetic field
   private static final String f0876;
   // $FF: synthetic field
   private static final String f4892;
   // $FF: synthetic field
   private static final int f7586 = 786588961;
   // $FF: synthetic field
   private static final int f1394 = 235182339;
   // $FF: synthetic field
   private static final int f6087 = 648756495;
   // $FF: synthetic field
   private static final String[] f2300 = C0512.m2024("9AcF3DusbuNLdj1dvAb6H05LL5Mx9uYnAEmScE5G3kQVFxkIPdzZhO2WCTswXt/zyQnIIje7NBKUNR9oIIP15qqcPoEi0dW+ixDB+8DJbbOQ0s0sajTNW2oXqQTXaGxkMchSQoNqclXBTYXDbzJ7vbHJYSuGa/+ssRwivEOO2bgGFkIoZMSk3qSraFqElWyy1uwzPTboDszazJblECAKnvNepFzYfBMQqNhe3qLFoG+KDSg+oG3PlCD5SKRyshAcgCdH2t1Fj06AjFeVdXK4xtlcpRy3cXbN9xqku2XwI0Knbaod86KyOzX4rRhJNkWwc+PZWX35feuv0DS0WegNzqLxu+bbEaZaF95Ll9k1dBWOBtX2fHqoe8iLD6Ivu0qimT8NiiJbxt2ELw235X9WnbaSCU/RDhG6IZdXRrN+x+MYvOgEJAq8AQnhHaop9DXDAN86Rj8vcReijRtufZJ/qjcm9E/RLzRPkX5cEHkawupm33cO0yQpZeeFVB79RQ==");
   // $FF: synthetic field
   private static final String f0005;
   // $FF: synthetic field
   private static final String f8169;
   // $FF: synthetic field
   private static final String f4935;
   // $FF: synthetic field
   private static final String f2664;
   // $FF: synthetic field
   private static final String f1815;
   // $FF: synthetic field
   private static final String f7096;
   // $FF: synthetic field
   private static final String f0506;
   // $FF: synthetic field
   private static final String f7849;
   // $FF: synthetic field
   private static final String f8129;
   // $FF: synthetic field
   private static final String f0874;
   // $FF: synthetic field
   private static final String f1252;
   // $FF: synthetic field
   private static final String f6988;
   // $FF: synthetic field
   private static final String f3967;
   // $FF: synthetic field
   private static final String f4099;
   // $FF: synthetic field
   private static final String f2974;
   // $FF: synthetic field
   private static final String f5165;

   public C0491() {
      super(f5518, f8218, C0574.r, 0.0F, 0.012F);
      this.f5573 = (C0314)this.m1867(new C0314(f5088, List.of(f2950, f3824, f6462, f8083), new String[]{f2950, f6462}));
      this.f1319 = (C1004)this.m1867(new C1004(f2427, f2038, new String[]{f2038, f2520}));
   }

   protected void m1208(class_332 var1, float var2, boolean var3) {
      ArrayList var4 = new ArrayList();
      if (this.f5573.m0707(f2950)) {
         String var5 = this.f1319.m0707(f2520) ? LocalTime.now().format(f3470) : LocalTime.now().format(f6695);
         var4.add(new String[]{f2950, var5});
      }

      if (this.f5573.m0707(f3824)) {
         var4.add(new String[]{f3824, LocalDate.now().format(DateTimeFormatter.ofPattern(f1882))});
      }

      if (this.f5573.m0707(f6462)) {
         long var11 = C0039.m1909() / 1000L;
         String var7 = var11 >= 3600L ? String.format(Locale.ROOT, f8228, var11 / 3600L, var11 / 60L % 60L, var11 % 60L) : String.format(Locale.ROOT, f4527, var11 / 60L, var11 % 60L);
         var4.add(new String[]{f6462, var7});
      }

      if (this.f5573.m0707(f8083)) {
         var4.add(new String[]{f8083, String.valueOf(f2862.method_47599())});
      }

      if (var4.isEmpty()) {
         var4.add(new String[]{f2950, f5016});
      }

      float var12 = 110.0F;

      for(String[] var14 : var4) {
         var12 = Math.max(var12, C1039.m2190(var14[0], 6.5F, true) + C1039.m2190(var14[1], 6.5F, false) + 22.0F);
      }

      float var13 = 11.0F;
      float var15 = (float)var4.size() * var13 + 6.0F;
      m1758(var1, 0.0F, 0.0F, var12, var15);
      float var8 = 3.0F;

      for(String[] var10 : var4) {
         C1039.m0299(var1, var10[0], 7.0F, var8 + var13 / 2.0F, 6.5F, -5855570, true);
         C1039.ksbgSHwzHREtLRaYAKGYF(var1, var10[1], var12 - 7.0F, var8 + var13 / 2.0F, 6.5F, -1, false);
         var8 += var13;
      }

      this.f4265 = var12;
      this.f2740 = var15;
   }

   static {
      f0005 = f2300[0];
      f8169 = f2300[1];
      f4935 = f2300[2];
      f2664 = f2300[3];
      f1815 = f2300[4];
      f7096 = f2300[5];
      f0506 = f2300[6];
      f7849 = f2300[7];
      f8129 = f2300[8];
      f0874 = f2300[9];
      f1252 = f2300[10];
      f6988 = f2300[11];
      f3967 = f2300[12];
      f4099 = f2300[13];
      f2974 = f2300[14];
      f5165 = f2300[15];
      f1384 = new String[]{f0005, f8169, f4935, f2664, f1815, f7096, f0506, f7849, f8129, f0874, f1252, f6988, f3967, f4099, f2974, f5165};
      f5518 = f1384[0];
      f8218 = f1384[1];
      f5088 = f1384[2];
      f2950 = f1384[3];
      f3824 = f1384[4];
      f6462 = f1384[5];
      f8083 = f1384[6];
      f2427 = f1384[7];
      f2038 = f1384[8];
      f2520 = f1384[9];
      f1882 = f1384[10];
      f8228 = f1384[11];
      f4527 = f1384[12];
      f5016 = f1384[13];
      f0876 = f1384[14];
      f4892 = f1384[15];
      f6695 = DateTimeFormatter.ofPattern(f0876);
      f3470 = DateTimeFormatter.ofPattern(f4892, Locale.ROOT);
   }

   // $FF: synthetic method
   private static int m2247(int var0) {
      return var0 ^ -1493848314;
   }

   // $FF: synthetic method
   private static int m0690(int var0) {
      return var0 ^ -940863828;
   }

   // $FF: synthetic method
   private static int m0642(int var0) {
      return var0 ^ 1653891398;
   }
}
