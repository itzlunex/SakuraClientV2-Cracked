package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0138;
import com.sakura.worldutil.C0705;
import com.sakura.internal.C0040;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.render.C0574;
import com.sakura.shaders.C1039;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import net.minecraft.class_332;

public class C0728 extends C0763 {
   public static C0728 f5596;
   private final C0365 f7438;
   private final C0918 f1614;
   private final C0365 f0815;
   private final C0918 f0814;
   private final C0365 f5345;
   private final C0918 f4540;
   private final C0365 f5125;
   private final C0365 f7478;
   private final C0365 f4644;
   private final C0365 f7213;
   private final C0702 f5967;
   private final C0138 f5863;
   private double f3681;
   private final Random f2600;
   // $FF: synthetic field
   private static final String[] f0394;
   // $FF: synthetic field
   private static final String f6461;
   // $FF: synthetic field
   private static final String f3573;
   // $FF: synthetic field
   private static final String f7285;
   // $FF: synthetic field
   private static final String f3357;
   // $FF: synthetic field
   private static final String f4483;
   // $FF: synthetic field
   private static final String f0060;
   // $FF: synthetic field
   private static final String f0058;
   // $FF: synthetic field
   private static final String f4765;
   // $FF: synthetic field
   private static final String f2654;
   // $FF: synthetic field
   private static final String f8075;
   // $FF: synthetic field
   private static final String f2170;
   // $FF: synthetic field
   private static final String f0826;
   // $FF: synthetic field
   private static final String f2577;
   // $FF: synthetic field
   private static final String f8306;
   // $FF: synthetic field
   private static final String f6846;
   // $FF: synthetic field
   private static final String f0085;
   // $FF: synthetic field
   private static final String f2554;
   // $FF: synthetic field
   private static final int f0343 = 1949616216;
   // $FF: synthetic field
   private static final int f4579 = 2041787291;
   // $FF: synthetic field
   private static final String[] f8333 = C0040.m2335("OXuOoMQNZzLEold1EvTVauntUlQjwYyHqnHzPF2gdfxWaCQtbc8Ly4ptKvU0eMx86UPXSiKL/QLbnYjwphV3qvNThdrXiRKDKPbUJ4oVPNh1Ji5AXVMEsbVjLIdczzCPh1wq/Ixtiw1HTaJykBVdpzNFqlfS9Bi01ZAS5Dxz4HGyjxNHdqNvgdk4ZEnZmkeZX68X+24l6WSotnFgQ+aBiDGNn4+5thRk3mCoc7pmbam/n/13dpdQLr2em41Qq+dre3VbgYR8n5iX5IiYQ7VJeGa8u9xSjkfB+rSRSYbAXgynIeiZAtVTpA3dthyVww3U57lZTXiiy7IDJeLZFn0/zgEYmDPxq8usorZSx4fHMGyTt6frjfZP/o/NJojlc2FTaNlLt4SbXnChFJLW9jdG5jhspQyUr71wKJ3JLQeH3eez6n7KHRV2+ldDO3JQbk2WQqme3bFm2WcQxH7FJ5PVCz0VnAUettWQKlqgTyluOyRdTZXGUZkRB2Oe+stPUFfL3hZH0O3E/A6JszD6x6jrtk9wfGNe+MwCpNV6sjA75j5d5l81Rw1jjQxpgSvnDchpA2ohauUR01MQLX95J5Iqa3DpEXS4EbjvMo2jk5jq6F9gP+O/KfiBAFXMwaZhokAaZ8RMtEpc7Q9BmWBZqGs8BEVM0yPTF2pcZQMcFdzUvAOM9cuMRPn3wEQO13SbHMW4i9hZd56QW6QFaoakWjR1RWvp1/OGjfod32pruLYCqLE9bEY0M356OE6KE2qPcnknP8pvxyRIoev7ZtRB9YkA+BNLZ6VasA==");
   // $FF: synthetic field
   private static final String f0052;
   // $FF: synthetic field
   private static final String f5113;
   // $FF: synthetic field
   private static final String f4807;
   // $FF: synthetic field
   private static final String f3749;
   // $FF: synthetic field
   private static final String f0461;
   // $FF: synthetic field
   private static final String f5728;
   // $FF: synthetic field
   private static final String f1698;
   // $FF: synthetic field
   private static final String f2563;
   // $FF: synthetic field
   private static final String f7794;
   // $FF: synthetic field
   private static final String f1663;
   // $FF: synthetic field
   private static final String f6415;
   // $FF: synthetic field
   private static final String f2139;
   // $FF: synthetic field
   private static final String f2368;
   // $FF: synthetic field
   private static final String f7610;
   // $FF: synthetic field
   private static final String iegfpYBJCcNNSRMFKESb;
   // $FF: synthetic field
   private static final String f8123;
   // $FF: synthetic field
   private static final String f2377;

   public C0728() {
      super(f6461, f3573, C0418.d, C0574.F);
      this.f7438 = (C0365)this.m1867(new C0365(f7285, true));
      this.f1614 = (C0918)this.m1867(new C0918(f3357, 0.11, 0.03, (double)0.25F, 0.01));
      this.f0815 = (C0365)this.m1867(new C0365(f4483, true));
      this.f0814 = (C0918)this.m1867(new C0918(f0060, (double)0.5F, 0.1, (double)1.0F, 0.05));
      this.f5345 = (C0365)this.m1867(new C0365(f0058, true));
      this.f4540 = (C0918)this.m1867(new C0918(f4765, 0.35, 0.05, (double)1.0F, 0.05));
      this.f5125 = (C0365)this.m1867(new C0365(f2654, false));
      this.f7478 = (C0365)this.m1867(new C0365(f8075, false));
      this.f4644 = (C0365)this.m1867(new C0365(f2170, true));
      this.f7213 = (C0365)this.m1867(new C0365(f0826, false));
      this.f5967 = (C0702)this.m1867(new C0702(f2577, 587176540, false));
      this.f5863 = new C0138(0.0F, 5.0F);
      this.f2600 = new Random();
      f5596 = this;
      C0918 var10000 = this.f1614;
      C0365 var10001 = this.f7438;
      Objects.requireNonNull(var10001);
      var10000.m1426(var10001::m0946);
      var10000 = this.f0814;
      var10001 = this.f0815;
      Objects.requireNonNull(var10001);
      var10000.m1426(var10001::m0946);
      var10000 = this.f4540;
      var10001 = this.f5345;
      Objects.requireNonNull(var10001);
      var10000.m1426(var10001::m0946);
      C0702 var3 = this.f5967;
      var10001 = this.f7213;
      Objects.requireNonNull(var10001);
      var3.m1426(var10001::m0946);
   }

   public boolean m1649() {
      return false;
   }

   protected void m2067() {
      this.f3681 = C0705.m1166();
      this.f5863.m1337(0.0F);
   }

   public static void m3120(class_332 var0, boolean var1) {
      if (f5596 != null && f5596.m1868() && f2862.field_1724 != null && f2862.field_1690.field_1842 == var1) {
         f5596.m1906(var0);
      }

   }

   public static boolean m1451() {
      return f5596 != null && f5596.m1868() && f5596.f4644.m0946();
   }

   private void m1906(class_332 var1) {
      float var2 = (float)var1.method_51421();
      float var3 = (float)var1.method_51443();
      float var4 = C1039.f0049;
      C1039.f0049 = 1.0F;
      if (this.f7213.m0946()) {
         C1039.m2876(var1, 0.0F, 0.0F, var2, var3, 0.0F, this.f5967.m0222());
      }

      if (this.f0815.m0946()) {
         float var5 = this.f0814.m2298();
         float var6 = var3 * 0.35F;
         float var7 = var2 * 0.28F;
         int var8 = -16777216;
         C1039.m2916(var1, 0.0F, 0.0F, var2, var6, 0.0F, C0067.m0399(var8, var5 * 0.75F), 0);
         C1039.m2916(var1, 0.0F, var3 - var6, var2, var6, 0.0F, 0, C0067.m0399(var8, var5 * 0.75F));
         C1039.m1211(var1, 0.0F, 0.0F, var7, var3, 0.0F, C0067.m0399(var8, var5 * 0.85F), 0);
         C1039.m1211(var1, var2 - var7, 0.0F, var7, var3, 0.0F, 0, C0067.m0399(var8, var5 * 0.85F));
      }

      if (this.f5345.m0946()) {
         this.f2600.setSeed(C0705.m0538() * 31L);
         int var19 = Math.round(700.0F * this.f4540.m2298());

         for(int var21 = 0; var21 < var19; ++var21) {
            float var24 = this.f2600.nextFloat() * var2;
            float var26 = this.f2600.nextFloat() * var3;
            float var9 = 0.5F + this.f2600.nextFloat() * 0.8F;
            int var10 = this.f2600.nextBoolean() ? -1 : -16777216;
            C1039.m2876(var1, var24, var26, var9, var9, 0.0F, C0067.m2644(var10, 18 + this.f2600.nextInt(40)));
         }
      }

      float var20 = 0.0F;
      if (this.f7438.m0946()) {
         var20 = var3 * this.f1614.m2298() * C0138.m0862(this.f5863.m0264(1.0F));
         C1039.m2876(var1, 0.0F, 0.0F, var2, var20, 0.0F, -16777216);
         C1039.m2876(var1, 0.0F, var3 - var20, var2, var20, 0.0F, -16777216);
      }

      if (this.f5125.m0946()) {
         int var22 = 1090519039;
         float var27 = var3 - var20 * 2.0F;
         C1039.m2876(var1, var2 / 3.0F, var20, 0.6F, var27, 0.0F, var22);
         C1039.m2876(var1, var2 * 2.0F / 3.0F, var20, 0.6F, var27, 0.0F, var22);
         C1039.m2876(var1, 0.0F, var20 + var27 / 3.0F, var2, 0.6F, 0.0F, var22);
         C1039.m2876(var1, 0.0F, var20 + var27 * 2.0F / 3.0F, var2, 0.6F, 0.0F, var22);
      }

      if (this.f7478.m0946()) {
         float var23 = 14.0F;
         float var25 = var20 + var23;
         float var28 = var3 - var20 - var23;
         int var29 = -419430401;
         float var30 = 18.0F;
         float var11 = 1.2F;
         C1039.m2876(var1, var23, var25, var30, var11, 0.0F, var29);
         C1039.m2876(var1, var23, var25, var11, var30, 0.0F, var29);
         C1039.m2876(var1, var2 - var23 - var30, var25, var30, var11, 0.0F, var29);
         C1039.m2876(var1, var2 - var23 - var11, var25, var11, var30, 0.0F, var29);
         C1039.m2876(var1, var23, var28 - var11, var30, var11, 0.0F, var29);
         C1039.m2876(var1, var23, var28 - var30, var11, var30, 0.0F, var29);
         C1039.m2876(var1, var2 - var23 - var30, var28 - var11, var30, var11, 0.0F, var29);
         C1039.m2876(var1, var2 - var23 - var11, var28 - var30, var11, var30, 0.0F, var29);
         double var12 = C0705.m1166() - this.f3681;
         if (var12 % (double)1.0F < 0.6) {
            C1039.m1461(var1, var23 + 12.0F, var25 + 14.0F, 3.2F, -53184);
         }

         C1039.m0299(var1, f8306, var23 + 19.0F, var25 + 14.0F, 7.5F, var29, true);
         long var14 = (long)var12;
         String var16 = String.format(Locale.ROOT, f6846, var14 / 3600L, var14 / 60L % 60L, var14 % 60L);
         C1039.ksbgSHwzHREtLRaYAKGYF(var1, var16, var2 - var23 - 8.0F, var25 + 14.0F, 7.5F, var29, true);
         C1039.m0299(var1, f0085, var23 + 8.0F, var28 - 12.0F, 6.0F, -1325400065, false);
         C1039.ksbgSHwzHREtLRaYAKGYF(var1, LocalDate.now().format(DateTimeFormatter.ofPattern(f2554)), var2 - var23 - 8.0F, var28 - 12.0F, 6.0F, -1325400065, false);
         float var17 = var2 - var23 - 26.0F;
         float var18 = var25 + 24.0F;
         C1039.m3055(var1, var17, var18, 18.0F, 8.0F, 1.5F, 0.8F, var29);
         C1039.m2876(var1, var17 + 18.5F, var18 + 2.5F, 1.5F, 3.0F, 0.5F, var29);
         C1039.m2876(var1, var17 + 1.5F, var18 + 1.5F, 12.0F, 5.0F, 1.0F, -427950168);
      }

      C1039.f0049 = var4;
   }

   static {
      f0052 = f8333[0];
      f5113 = f8333[1];
      f4807 = f8333[2];
      f3749 = f8333[3];
      f0461 = f8333[4];
      f5728 = f8333[5];
      f1698 = f8333[6];
      f2563 = f8333[7];
      f7794 = f8333[8];
      f1663 = f8333[9];
      f6415 = f8333[10];
      f2139 = f8333[11];
      f2368 = f8333[12];
      f7610 = f8333[13];
      iegfpYBJCcNNSRMFKESb = f8333[14];
      f8123 = f8333[15];
      f2377 = f8333[16];
      f0394 = new String[]{f0052, f5113, f4807, f3749, f0461, f5728, f1698, f2563, f7794, f1663, f6415, f2139, f2368, f7610, iegfpYBJCcNNSRMFKESb, f8123, f2377};
      f6461 = f0394[0];
      f3573 = f0394[1];
      f7285 = f0394[2];
      f3357 = f0394[3];
      f4483 = f0394[4];
      f0060 = f0394[5];
      f0058 = f0394[6];
      f4765 = f0394[7];
      f2654 = f0394[8];
      f8075 = f0394[9];
      f2170 = f0394[10];
      f0826 = f0394[11];
      f2577 = f0394[12];
      f8306 = f0394[13];
      f6846 = f0394[14];
      f0085 = f0394[15];
      f2554 = f0394[16];
   }

   // $FF: synthetic method
   private static int m2168(int var0) {
      return var0 ^ 1521550801;
   }

   // $FF: synthetic method
   private static int m0486(int var0) {
      return var0 ^ -1979504906;
   }
}
