package com.sakura.modules;

import com.sakura.worldutil.C0039;
import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0138;
import com.sakura.worldutil.C0705;
import com.sakura.worldutil.C0819;
import com.sakura.internal.C0756;
import com.sakura.util.C0365;
import com.sakura.util.C0560;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.util.C1046;
import com.sakura.events.Events;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_243;
import net.minecraft.class_746;

public class C0329 extends C0282 {
   private final C1004 f0810;
   private final C0560 f6231;
   private final C1004 f7480;
   private final C1046 f0808;
   private final C0918 f3537;
   private final C1004 f8489;
   private final C0365 f2888;
   private final C0918 f2264;
   private final C0365 f6065;
   private final C0365 f4132;
   private final C0365 f6101;
   private final C1046 f4248;
   private final C0918 f6147;
   private final C0365 f7416;
   private final C0365 f4523;
   private final C1004 f0352;
   private final C0918 f7921;
   private final C0365 f7825;
   private final C0365 f7755;
   private final C0918 f0974;
   private final C1046 f1062;
   private final C0918 f6611;
   private final C0918 f0587;
   private final C0918 f5625;
   private final C0918 f5881;
   private final C0918 f4899;
   private final C1004 f1343;
   private final C0702 f5985;
   private final C0702 f2804;
   private final C0138 f5180;
   private double f4493;
   private boolean f1045;
   private double f5269;
   private class_243 f0469;
   private final List f2054;
   private final Random f2617;
   // $FF: synthetic field
   private static final String[] f4533;
   // $FF: synthetic field
   private static final String f6760;
   // $FF: synthetic field
   private static final String f5017;
   // $FF: synthetic field
   private static final String f4266;
   // $FF: synthetic field
   private static final String f7084;
   // $FF: synthetic field
   private static final String f5282;
   // $FF: synthetic field
   private static final String f6949;
   // $FF: synthetic field
   private static final String f5711;
   // $FF: synthetic field
   private static final String f0954;
   // $FF: synthetic field
   private static final String f0383;
   // $FF: synthetic field
   private static final String f7684;
   // $FF: synthetic field
   private static final String f1338;
   // $FF: synthetic field
   private static final String f1766;
   // $FF: synthetic field
   private static final String f0287;
   // $FF: synthetic field
   private static final String f7731;
   // $FF: synthetic field
   private static final String f7784;
   // $FF: synthetic field
   private static final String f3639;
   // $FF: synthetic field
   private static final String f3703;
   // $FF: synthetic field
   private static final String f6175;
   // $FF: synthetic field
   private static final String f0531;
   // $FF: synthetic field
   private static final String f5391;
   // $FF: synthetic field
   private static final String f0985;
   // $FF: synthetic field
   private static final String f3272;
   // $FF: synthetic field
   private static final String f5975;
   // $FF: synthetic field
   private static final String yugYgNGkDjqdyqzqdmFJ;
   // $FF: synthetic field
   private static final String f5361;
   // $FF: synthetic field
   private static final String f5756;
   // $FF: synthetic field
   private static final String f4677;
   // $FF: synthetic field
   private static final String f3210;
   // $FF: synthetic field
   private static final String f4428;
   // $FF: synthetic field
   private static final String f4251;
   // $FF: synthetic field
   private static final String f0711;
   // $FF: synthetic field
   private static final String f6862;
   // $FF: synthetic field
   private static final String f2589;
   // $FF: synthetic field
   private static final String f6531;
   // $FF: synthetic field
   private static final String f1119;
   // $FF: synthetic field
   private static final String f7596;
   // $FF: synthetic field
   private static final String Njqxzpnummaw;
   // $FF: synthetic field
   private static final String f8407;
   // $FF: synthetic field
   private static final String f6738;
   // $FF: synthetic field
   private static final String f7741;
   // $FF: synthetic field
   private static final String f7688;
   // $FF: synthetic field
   private static final String f4406;
   // $FF: synthetic field
   private static final String f6859;
   // $FF: synthetic field
   private static final String f0862;
   // $FF: synthetic field
   private static final String f2323;
   // $FF: synthetic field
   private static final String f5563;
   // $FF: synthetic field
   private static final String f0661;
   // $FF: synthetic field
   private static final String f6451;
   // $FF: synthetic field
   private static final String f3434;
   // $FF: synthetic field
   private static final String f6657;
   // $FF: synthetic field
   private static final String f3577;
   // $FF: synthetic field
   private static final String f1438;
   // $FF: synthetic field
   private static final String f2322;
   // $FF: synthetic field
   private static final String f2203;
   // $FF: synthetic field
   private static final String f4365;
   // $FF: synthetic field
   private static final String f2670;
   // $FF: synthetic field
   private static final String f1729;
   // $FF: synthetic field
   private static final int f2566 = -1719127664;
   // $FF: synthetic field
   private static final int f5420 = -76370931;
   // $FF: synthetic field
   private static final int f5762 = -783042957;
   // $FF: synthetic field
   private static final String[] f2704 = C0756.m2255("Jtxki3z1+d0SFHvJF9XF2e6bc+CWfhG7Y1iqsidL8EufwrRB/O0PxoZ0m/50HvIyovbSDsU0ae+Gt401JnfpCnGJCZipgdhc4vjzNFf3ZooV9fRKInMenUhDASXG6OpDa4nZtozlfuKzh1Q+T4WDdnTgZ8H796b4EavgmNxOKg5imEse57of9Fj7zs9IbuwpxhtPbM9dvlvjrqPhVwdcyLrPNZ9dZpiI5/4Mt80vEEUjsI9QLXiJsv2K4Qau7yCt819lP8+wKxa3np+YRdmzYCbfmLmWQfv8AG3EN6wnRR0KQ4ruyUdhrXo0zEsGHJqbgjo7d6NcyYwq5kUSKhnnvKSIzx1Qdck+/jI1/lSl8yj4AVNPloAqH39JofzTv3ZnHniZdD3B2TGy9uEoUNfMAAVLOd4u6/YcK9a+zgYgSuldQKxE8cUs76Qh5Qx0p6n3UYUYoytH/EVBUEkTZCD085Q6KCRFZyZrlSIb/S+wAEkx3AGnNr/vVDqZrRWn9ps5Je4TygQ9CCV55QqQnd7JwSDbGp5znui8odclrARkM3ocJYAYSJ/YZJZ+ezHrouiSGCv06tMeItnnLIHSueXdNFfToKMDhftoK1f74FFfEuCQMIyigmruNVaueqe+SuUiYQzxcaJm0yNGA//DBnnHqa44lKwgB2MxffBtBcw5eX+pVO8shtkHFpBTEmux64uXJXKuGF2iIgi5b62tP9zCivpTX1dSGhSR0RZWt36UYGPiwbmR8CNyoOFIJxt1WFYcfcfEaXnDbEMC5JOGeAFlJuDUHNCLJleI5Al0E5V3ckqgo9jplLgxJGcOamY5X3Z3QGTaCOz/nq630nsFNm1jKhxNydVDIichkHp41x+di0kvxBvQBGigr2ASPN2Ewyl/7CSdwyJD0T7zcGZGIf0b17RbhIxzVAsugZN7hEHcz2nyY36/XNMi7Y1DxsAL8ghwQb1IxqplTmWfImyOQifpkpufC4TZKs0/1YzPTNOWUvvcyNYQVQ2iPcWNyZgS4jRrNhH1ldpFoF+aCMyUCqgZstEpDx7JSZzY+hDNx5qSP5CofENlTZHeAh+7DzcYwFLe8rs0u0qgHA5YQxXNbePyQyKJM2L7Dvotd944ow6kaLt3sP/PFgWeSsoW0pLsLKXg/jTozbBmKLcaj3OFDQb6Fy7CA4isY3wTmxBfRWHLM84QybZZ5my6XZmrDEJBvrJE5hMR3EV7W33mJD+bhfcIs1IDItamu2qKq2egSBuXICoaDO3URrtXjrOXY5Ng6/ZU6t5k9GDkjEGbt6baNej9gHzllS9jqS29TYG0EYX0RI/1AUqlhvoLm2der/SRJcxObdsYhEp7G7990gLFYrgo0QZD2B67unKRh4kQeHq1tV+Rn501c0PM2NzPwbiamELLwZ8HZ0AvZrdXIViw88nyJkUlPvxU4bH3HV0KR+rLHehkdNVIi9h7b3hLxviNQMto3hOPjMx5aOrivwLbBb4kuX2r1ecJ648YQZQjZeTFJ+ePl7F9ULhHB5KW4xSi7+KLFuSzUQ==");
   // $FF: synthetic field
   private static final String f7957;
   // $FF: synthetic field
   private static final String f6875;
   // $FF: synthetic field
   private static final String f7973;
   // $FF: synthetic field
   private static final String f5767;
   // $FF: synthetic field
   private static final String f0822;
   // $FF: synthetic field
   private static final String f2131;
   // $FF: synthetic field
   private static final String f0234;
   // $FF: synthetic field
   private static final String f2829;
   // $FF: synthetic field
   private static final String f5439;
   // $FF: synthetic field
   private static final String f7082;
   // $FF: synthetic field
   private static final String f1960;
   // $FF: synthetic field
   private static final String f3040;
   // $FF: synthetic field
   private static final String f2017;
   // $FF: synthetic field
   private static final String f3148;
   // $FF: synthetic field
   private static final String f6753;
   // $FF: synthetic field
   private static final String f3744;
   // $FF: synthetic field
   private static final String f3674;
   // $FF: synthetic field
   private static final String f7353;
   // $FF: synthetic field
   private static final String f0478;
   // $FF: synthetic field
   private static final String f0816;
   // $FF: synthetic field
   private static final String f2678;
   // $FF: synthetic field
   private static final String f2542;
   // $FF: synthetic field
   private static final String f7570;
   // $FF: synthetic field
   private static final String f8102;
   // $FF: synthetic field
   private static final String f6747;
   // $FF: synthetic field
   private static final String f4936;
   // $FF: synthetic field
   private static final String f2411;
   // $FF: synthetic field
   private static final String cYSASijraMHL;
   // $FF: synthetic field
   private static final String f4868;
   // $FF: synthetic field
   private static final String f2632;
   // $FF: synthetic field
   private static final String f0233;
   // $FF: synthetic field
   private static final String f8076;
   // $FF: synthetic field
   private static final String f4843;
   // $FF: synthetic field
   private static final String f7944;
   // $FF: synthetic field
   private static final String f3987;
   // $FF: synthetic field
   private static final String f7595;
   // $FF: synthetic field
   private static final String f0293;
   // $FF: synthetic field
   private static final String f2365;
   // $FF: synthetic field
   private static final String f7926;
   // $FF: synthetic field
   private static final String f6644;
   // $FF: synthetic field
   private static final String f6801;
   // $FF: synthetic field
   private static final String f8342;
   // $FF: synthetic field
   private static final String f3313;
   // $FF: synthetic field
   private static final String f3887;
   // $FF: synthetic field
   private static final String f3958;
   // $FF: synthetic field
   private static final String f2319;
   // $FF: synthetic field
   private static final String f5491;
   // $FF: synthetic field
   private static final String f4155;
   // $FF: synthetic field
   private static final String f3243;
   // $FF: synthetic field
   private static final String f6512;
   // $FF: synthetic field
   private static final String f6820;
   // $FF: synthetic field
   private static final String f3373;
   // $FF: synthetic field
   private static final String f3499;
   // $FF: synthetic field
   private static final String f3731;
   // $FF: synthetic field
   private static final String f5913;
   // $FF: synthetic field
   private static final String f8017;
   // $FF: synthetic field
   private static final String f3073;

   public C0329() {
      super(f6760, f5017, C0418.a, C0574.A);
      this.f0810 = (C1004)this.m1867(new C1004(f4266, f7084, new String[]{f5282, f7084, f6949, f5711, f0954, f0383}));
      this.f6231 = (C0560)this.m1867(new C0560(f7684));
      this.f7480 = (C1004)this.m1867(new C1004(f1338, f1766, new String[]{f1766, f0287, f7731, f7784, f3639, f3703}));
      this.f0808 = (C1046)this.m1867(new C1046(f6175));
      this.f3537 = (C0918)this.f0808.m1867(new C0918(f0531, (double)3.0F, (double)1.0F, (double)5.0F, (double)1.0F));
      this.f8489 = (C1004)this.f0808.m1867(new C1004(f5391, f0985, new String[]{f0985, f3272, f5975, yugYgNGkDjqdyqzqdmFJ, f5361, f5756, f4677}));
      this.f2888 = (C0365)this.f0808.m1867(new C0365(f3210, true));
      this.f2264 = (C0918)this.f0808.m1867(new C0918(f4428, (double)12.0F, (double)4.0F, (double)32.0F, (double)1.0F));
      this.f6065 = (C0365)this.f0808.m1867(new C0365(f4251, true));
      this.f4132 = (C0365)this.f0808.m1867(new C0365(f0711, true));
      this.f6101 = (C0365)this.f0808.m1867(new C0365(f6862, false));
      this.f4248 = (C1046)this.m1867(new C1046(f2589));
      this.f6147 = (C0918)this.f4248.m1867(new C0918(f6531, (double)1.0F, (double)0.0F, (double)5.0F, 0.1, f1119));
      this.f7416 = (C0365)this.f4248.m1867(new C0365(f7596, true));
      this.f4523 = (C0365)this.f4248.m1867(new C0365(Njqxzpnummaw, true));
      this.f0352 = (C1004)this.f4248.m1867(new C1004(f8407, f6738, new String[]{f6738, f7741, f7688}));
      this.f7921 = (C0918)this.f4248.m1867(new C0918(f4406, 0.8, 0.1, (double)3.0F, 0.05, f6859));
      this.f7825 = (C0365)this.f4248.m1867(new C0365(f0862, false));
      this.f7755 = (C0365)this.f4248.m1867(new C0365(f2323, true));
      this.f0974 = (C0918)this.f4248.m1867(new C0918(f5563, (double)1.0F, 0.1, (double)4.0F, 0.1, f1119));
      this.f1062 = (C1046)this.m1867(new C1046(f0661));
      this.f6611 = (C0918)this.f1062.m1867(new C0918(f6451, 1.6, (double)0.5F, (double)5.0F, 0.05));
      this.f0587 = (C0918)this.f1062.m1867(new C0918(f3434, 0.03, (double)0.0F, (double)1.5F, 0.01));
      this.f5625 = (C0918)this.f1062.m1867(new C0918(f6657, (double)1.0F, 0.3, (double)3.0F, 0.05, f1119));
      this.f5881 = (C0918)this.f1062.m1867(new C0918(f3577, 0.6, (double)0.0F, (double)1.0F, 0.05));
      this.f4899 = (C0918)this.f1062.m1867(new C0918(f1438, (double)1.0F, 0.1, (double)1.0F, 0.05));
      this.f1343 = (C1004)this.f1062.m1867(new C1004(f2322, f1338, new String[]{f1338, f2203, f4365}));
      this.f5985 = (C0702)this.f1062.m1867(new C0702(f2670, -4608513, true));
      this.f2804 = (C0702)this.f1062.m1867(new C0702(f1729, -9447681, false));
      this.f5180 = new C0138(0.0F, 6.0F);
      this.f4493 = (double)-10.0F;
      this.f2054 = new ArrayList();
      this.f2617 = new Random();
      this.f6231.m1426(() -> this.f0810.m0707(f0383));
      C0918 var10000 = this.f2264;
      C0365 var10001 = this.f2888;
      Objects.requireNonNull(var10001);
      var10000.m1426(var10001::m0946);
      this.f7921.m1426(() -> !this.f0352.m0707(f7688));
      var10000 = this.f0974;
      var10001 = this.f7755;
      Objects.requireNonNull(var10001);
      var10000.m1426(var10001::m0946);
      this.f5985.m1426(() -> this.f1343.m0707(f4365));
      this.f2804.m1426(() -> this.f1343.m0707(f4365));
   }

   public String m1624() {
      return (String)this.f7480.m1445();
   }

   protected void m0250() {
      this.f2054.clear();
      this.f0469 = null;
      this.f5180.m1337(0.0F);
   }

   public void m1381(int var1) {
      if (this.f0810.m0707(f0383) && this.f6231.m1791() >= 0 && var1 == this.f6231.m1791()) {
         this.f1045 = !this.f1045;
      }

   }

   private boolean m1451() {
      class_746 var1 = f2862.field_1724;
      String var2 = (String)this.f0810.m1445();
      byte var3 = -1;
      switch (var2.hashCode()) {
         case 75327:
            if (var2.equals(f0383)) {
               var3 = 4;
            }
            break;
         case 2274292:
            if (var2.equals(f6949)) {
               var3 = 1;
            }
            break;
         case 80029428:
            if (var2.equals(f7084)) {
               var3 = 0;
            }
            break;
         case 1500759697:
            if (var2.equals(f0954)) {
               var3 = 3;
            }
            break;
         case 2024008468:
            if (var2.equals(f5711)) {
               var3 = 2;
            }
      }

      boolean var10000;
      switch (var3) {
         case 0 -> var10000 = var1.method_5715();
         case 1 -> var10000 = this.f5269 > (double)1.5F;
         case 2 -> var10000 = C0039.m2908(false, 4000L, false) != null;
         case 3 -> var10000 = var1.method_6115();
         case 4 -> var10000 = this.f1045;
         default -> var10000 = true;
      }

      return var10000;
   }

   private int[] m3341() {
      if (this.f1343.m0707(f2203)) {
         return new int[]{Events.m1148().m0222(), Events.m1148().m2937()};
      } else if (!this.f1343.m0707(f4365) && !C0819.m0946()) {
         String var1 = (String)this.f7480.m1445();
         byte var2 = -1;
         switch (var1.hashCode()) {
            case -1968740153:
               if (var1.equals(f3703)) {
                  var2 = 4;
               }
               break;
            case -842721352:
               if (var1.equals(f7731)) {
                  var2 = 1;
               }
               break;
            case 72443:
               if (var1.equals(f0287)) {
                  var2 = 0;
               }
               break;
            case 2602678:
               if (var1.equals(f7784)) {
                  var2 = 2;
               }
               break;
            case 2672052:
               if (var1.equals(f3639)) {
                  var2 = 3;
               }
         }

         int[] var10000;
         switch (var2) {
            case 0 -> var10000 = new int[]{-42358, -19620};
            case 1 -> var10000 = new int[]{-5720, -7358209};
            case 2 -> var10000 = new int[]{-12716545, -12747777};
            case 3 -> var10000 = new int[]{-5222913, -12972186};
            case 4 -> var10000 = new int[]{-7536774, -8090};
            default -> var10000 = new int[]{-4608513, -9447681};
         }

         return var10000;
      } else {
         return new int[]{this.f5985.m2586(0.0F), this.f2804.m2586(0.5F)};
      }
   }

   private int m0003() {
      String var1 = (String)this.f8489.m1445();
      byte var2 = -1;
      switch (var1.hashCode()) {
         case -1810807491:
            if (var1.equals(yugYgNGkDjqdyqzqdmFJ)) {
               var2 = 2;
            }
            break;
         case -677350275:
            if (var1.equals(f5361)) {
               var2 = 3;
            }
            break;
         case -394855395:
            if (var1.equals(f5756)) {
               var2 = 4;
            }
            break;
         case 2433880:
            if (var1.equals(f3272)) {
               var2 = 0;
            }
            break;
         case 1325358392:
            if (var1.equals(f4677)) {
               var2 = 5;
            }
            break;
         case 1562406440:
            if (var1.equals(f5975)) {
               var2 = 1;
            }
      }

      byte var10000;
      switch (var2) {
         case 0:
            var10000 = 0;
            break;
         case 1:
            var10000 = 3;
            break;
         case 2:
            var10000 = 4;
            break;
         case 3:
            var10000 = 5;
            break;
         case 4:
            var10000 = 6;
            break;
         case 5:
            var10000 = 8;
            break;
         default:
            String var3 = (String)this.f7480.m1445();
            byte var4 = -1;
            switch (var3.hashCode()) {
               case -1968740153:
                  if (var3.equals(f3703)) {
                     var4 = 4;
                  }
                  break;
               case -842721352:
                  if (var3.equals(f7731)) {
                     var4 = 1;
                  }
                  break;
               case 72443:
                  if (var3.equals(f0287)) {
                     var4 = 0;
                  }
                  break;
               case 2602678:
                  if (var3.equals(f7784)) {
                     var4 = 2;
                  }
                  break;
               case 2672052:
                  if (var3.equals(f3639)) {
                     var4 = 3;
                  }
            }

            switch (var4) {
               case 0 -> var10000 = 6;
               case 1 -> var10000 = 8;
               case 2 -> var10000 = 4;
               case 3 -> var10000 = 3;
               case 4 -> var10000 = 6;
               default -> var10000 = 5;
            }
      }

      return var10000;
   }

   public void m0925(WorldRenderContext var1, float var2) {
      if (f2862.field_1724 != null) {
         float var3 = Math.min(0.05F, C0705.m0619());
         class_243 var4 = f2862.field_1724.method_18798();
         this.f5269 = Math.hypot(var4.field_1352, var4.field_1350) < 0.02 && f2862.field_1724.method_24828() ? this.f5269 + (double)var3 : (double)0.0F;
         boolean var5 = this.m1451();
         double var6 = C0705.m1166();
         if (var5 && this.f5180.m2568() < 0.02F) {
            this.f4493 = var6;
         }

         float var8 = this.f5180.m0264(var5 ? 1.0F : 0.0F);
         class_243 var9 = f2862.field_1724.method_30950(var2);
         if (this.f0469 != null && !(this.f0469.method_1025(var9) > (double)36.0F)) {
            double var10 = (double)1.0F - Math.exp((double)(-14.0F * var3));
            this.f0469 = this.f0469.method_1019(var9.method_1020(this.f0469).method_1021(var10));
         } else {
            this.f0469 = var9;
         }

         if (var8 > 0.01F) {
            float var14 = this.f0352.m0707(f7688) ? 1.0F : (float)Math.min((double)1.0F, (var6 - this.f4493) / (double)this.f7921.m2298());
            float var11 = this.f0352.m0707(f6738) ? C0138.m0862(var14) : 1.0F;
            float var12 = this.f0352.m0707(f7741) ? C0138.m0834(var14) : 1.0F;
            if (!var5) {
               var11 = 1.0F;
               var12 = this.f0352.m0707(f7741) ? var8 : 1.0F;
            }

            float var13 = var8 * this.f4899.m2298();
            this.m1595(this.f0469.field_1352, this.f0469.field_1351 + (double)this.f0587.m2298(), this.f0469.field_1350, this.f6611.m2298() * var12, var13, var11, (float)var6, false);
            if (this.f6101.m0946()) {
               this.m1595(this.f0469.field_1352, this.f0469.field_1351 + (double)f2862.field_1724.method_17682() + 0.6, this.f0469.field_1350, this.f6611.m2298() * 0.55F * var12, var13 * 0.85F, var11, (float)var6 * 1.4F, true);
            }

            if (this.f7825.m0946()) {
               this.m1440(this.f0469, var13);
            }

            if (this.f7755.m0946()) {
               this.m1059(this.f0469, var3, var8);
            }
         }

         this.m2397(var3);
      }
   }

   private void m1595(double var1, double var3, double var5, float var7, float var8, float var9, float var10, boolean var11) {
      int[] var12 = this.m3341();
      float var13 = 0.045F * this.f5625.m2298() * Math.max(0.6F, var7 / 1.6F);
      float var14 = this.f6147.m2298();
      float var15 = this.f4523.m0946() ? 1.0F + 0.035F * (float)Math.sin((double)var10 * 2.2) : 1.0F;
      var7 *= var15;
      String var16 = (String)this.f7480.m1445();
      if (this.f5881.m2298() > 0.0F) {
         C0327.m2879(C0760.a, var1, var3 - 0.002, var5, var7 * 2.6F, 0.0F, C0067.m0399(var12[0], var8 * 0.35F * this.f5881.m2298()), true);
      }

      int var17 = this.f3537.m1886();

      for(int var18 = 0; var18 < var17; ++var18) {
         float var19 = var7 * (1.0F - (float)var18 * 0.17F);
         float var20 = this.f7416.m0946() && var18 % 2 == 1 ? -1.0F : 1.0F;
         float var21 = var10 * 0.4F * var14 * var20 * (1.0F + (float)var18 * 0.25F);
         int var22 = C0067.m0957(var12[0], var12[1], var17 == 1 ? 0.0F : (float)var18 / (float)(var17 - 1));
         boolean var23 = var16.equals(f7784) && var18 % 2 == 1;
         this.m2270(var1, var3, var5, var19, var21, var9, var13 * (var18 == 0 ? 1.4F : 1.0F), C0067.m0399(var22, var8), var23);
         if (var18 == 0 && this.f5881.m2298() > 0.0F) {
            C0327.m0090(var1, var3 + 0.001, var5, var19, var13 * 6.0F, C0067.m0399(var22, var8 * 0.25F * this.f5881.m2298()), C0760.a, var21);
         }
      }

      int var35 = this.m0003();
      if (var35 >= 3) {
         float var36 = var7 * (1.0F - (float)(var17 - 1) * 0.17F) * 0.98F;
         float var40 = -var10 * 0.3F * var14;
         int var43 = var35 == 5 ? 2 : (var35 == 6 ? 2 : (var35 == 8 ? 3 : 1));
         int var46 = C0067.m0399(C0067.m0957(var12[0], -1, 0.2F), var8);
         int var49 = var35 == 6 ? 6 : var35;
         int var24 = (int)Math.ceil((double)((float)var49 * var9));

         for(int var25 = 0; var25 < var24; ++var25) {
            double var28;
            double var30;
            if (var35 == 6) {
               int var32 = var25 / 3;
               int var33 = var25 % 3;
               var28 = (double)var40 + (double)var32 * Math.PI / (double)3.0F + (double)var33 * Math.PI * (double)2.0F / (double)3.0F;
               var30 = (double)var40 + (double)var32 * Math.PI / (double)3.0F + (double)(var33 + 1) * Math.PI * (double)2.0F / (double)3.0F;
            } else {
               int var27 = (var25 + var43) % var35;
               var28 = (double)var40 + (double)var25 * Math.PI * (double)2.0F / (double)var35;
               var30 = (double)var40 + (double)var27 * Math.PI * (double)2.0F / (double)var35;
            }

            C0327.m2492(var1 + Math.cos(var28) * (double)var36, var3 + 0.002, var5 + Math.sin(var28) * (double)var36, var1 + Math.cos(var30) * (double)var36, var3 + 0.002, var5 + Math.sin(var30) * (double)var36, var13, var46);
         }
      }

      if (this.f2888.m0946() && var17 >= 1) {
         int var37 = this.f2264.m1886();
         float var41 = var7 * (var17 >= 2 ? 0.915F : 0.9F);
         float var44 = var10 * 0.4F * var14;
         byte var52 = -1;
         switch (var16.hashCode()) {
            case -1968740153:
               if (var16.equals(f3703)) {
                  var52 = 1;
               }
               break;
            case -842721352:
               if (var16.equals(f7731)) {
                  var52 = 0;
               }
               break;
            case 2602678:
               if (var16.equals(f7784)) {
                  var52 = 3;
               }
               break;
            case 2672052:
               if (var16.equals(f3639)) {
                  var52 = 2;
               }
         }

         C0760[] var10000;
         switch (var52) {
            case 0 -> var10000 = new C0760[]{C0760.c, C0760.e, C0760.l};
            case 1 -> var10000 = new C0760[]{C0760.h, C0760.o, C0760.l};
            case 2 -> var10000 = new C0760[]{C0760.f, C0760.k, C0760.n};
            case 3 -> var10000 = new C0760[]{C0760.p, C0760.j, C0760.b};
            default -> var10000 = new C0760[]{C0760.n, C0760.l, C0760.c, C0760.f};
         }

         C0760[] var47 = var10000;
         int var50 = (int)Math.ceil((double)((float)var37 * var9));

         for(int var53 = 0; var53 < var50; ++var53) {
            double var55 = (double)var44 + (double)var53 * Math.PI * (double)2.0F / (double)var37;
            float var56 = 0.75F + 0.25F * (float)Math.sin((double)(var10 * 3.0F + (float)var53));
            C0327.m2879(var47[var53 % var47.length], var1 + Math.cos(var55) * (double)var41, var3 + 0.003, var5 + Math.sin(var55) * (double)var41, var7 * 0.1F, (float)(-var55), C0067.m0399(C0067.m0957(var12[1], -1, 0.35F), var8 * var56), true);
         }
      }

      if (this.f6065.m0946()) {
         byte var38 = 48;
         float var42 = -var10 * 0.2F * var14;
         int var45 = C0067.m0399(var12[1], var8 * 0.8F);
         int var48 = (int)Math.ceil((double)((float)var38 * var9));

         for(int var51 = 0; var51 < var48; ++var51) {
            double var54 = (double)var42 + (double)var51 * Math.PI * (double)2.0F / (double)var38;
            float var26 = (var51 % 4 == 0 ? 0.09F : 0.045F) * var7;
            double var57 = (double)var7 * 1.04;
            double var29 = var57 + (double)var26;
            C0327.m2492(var1 + Math.cos(var54) * var57, var3 + 0.002, var5 + Math.sin(var54) * var57, var1 + Math.cos(var54) * var29, var3 + 0.002, var5 + Math.sin(var54) * var29, var13 * 0.7F, var45);
         }
      }

      if (this.f4132.m0946()) {
         float var39 = var7 * 0.2F;
         this.m2270(var1, var3, var5, var39, var10 * var14, var9, var13, C0067.m0399(var12[1], var8), false);
         C0327.m2879(this.f7480.m0707(f7731) ? C0760.e : (this.f7480.m0707(f3639) ? C0760.f : C0760.l), var1, var3 + 0.004, var5, var39 * 1.4F, var10 * var14 * (float)(var11 ? -1 : 1), C0067.m0399(C0067.m0957(var12[0], -1, 0.4F), var8), true);
      }

   }

   private void m2270(double var1, double var3, double var5, float var7, float var8, float var9, float var10, int var11, boolean var12) {
      int var13 = Math.max(32, (int)(var7 * 28.0F));
      int var14 = (int)Math.ceil((double)((float)var13 * var9));

      for(int var15 = 0; var15 < var14; ++var15) {
         if (!var12 || var15 % 4 != 3) {
            double var16 = (double)var8 + (double)var15 * Math.PI * (double)2.0F / (double)var13;
            double var18 = (double)var8 + (double)(var15 + 1) * Math.PI * (double)2.0F / (double)var13;
            C0327.m2492(var1 + Math.cos(var16) * (double)var7, var3 + 0.001, var5 + Math.sin(var16) * (double)var7, var1 + Math.cos(var18) * (double)var7, var3 + 0.001, var5 + Math.sin(var18) * (double)var7, var10, var11);
         }
      }

   }

   private void m1440(class_243 var1, float var2) {
      int[] var3 = this.m3341();
      double var4 = (double)this.f6611.m2298() * 0.55;
      double var6 = var1.field_1351 + (double)7.0F;
      double var8 = C0705.m1166();

      for(int var10 = 0; var10 < 2; ++var10) {
         double var11 = var8 + (double)var10 * Math.PI / (double)2.0F;
         double var13 = Math.cos(var11) * var4;
         double var15 = Math.sin(var11) * var4;
         int var17 = C0067.m0399(var3[0], var2 * 0.45F);
         C0327.m0029(var1.field_1352 - var13, var1.field_1351, var1.field_1350 - var15, var17, var1.field_1352 + var13, var1.field_1351, var1.field_1350 + var15, var17, var1.field_1352 + var13, var6, var1.field_1350 + var15, C0067.m2644(var3[1], 0), var1.field_1352 - var13, var6, var1.field_1350 - var15, C0067.m2644(var3[1], 0), true);
      }

   }

   private void m1059(class_243 var1, float var2, float var3) {
      double var4 = (double)(14.0F * this.f0974.m2298() * var2 * var3 * this.f6611.m2298()) / 1.6;
      int var6 = (int)var4 + (this.f2617.nextDouble() < var4 - (double)((int)var4) ? 1 : 0);

      for(int var7 = 0; var7 < var6; ++var7) {
         C0241 var8 = new C0241();
         double var9 = this.f2617.nextDouble() * Math.PI * (double)2.0F;
         double var11 = (double)this.f6611.m2298() * (0.2 + this.f2617.nextDouble() * 0.8);
         var8.f5660 = this.f2617.nextFloat() < 0.3F ? C0760.c : C0760.l;
         var8.f2710 = var1.field_1352 + Math.cos(var9) * var11;
         var8.f1535 = var1.field_1351 + (double)this.f0587.m2298() + 0.05;
         var8.f4039 = var1.field_1350 + Math.sin(var9) * var11;
         var8.f0528 = 0.8 + this.f2617.nextDouble() * 1.2;
         var8.f3370 = 0.8F + this.f2617.nextFloat() * 0.8F;
         var8.f8113 = 0.08F + this.f2617.nextFloat() * 0.08F;
         var8.f0231 = (this.f2617.nextFloat() - 0.5F) * 5.0F;
         var8.f4949 = this.f2617.nextFloat();
         this.f2054.add(var8);
      }

      while(this.f2054.size() > Math.min(300, C0834.m2285())) {
         this.f2054.remove(0);
      }

   }

   private void m2397(float var1) {
      int[] var2 = this.m3341();
      Iterator var3 = this.f2054.iterator();

      while(var3.hasNext()) {
         C0241 var4 = (C0241)var3.next();
         if (!var4.m0657(var1, -0.3F, false)) {
            var3.remove();
         } else {
            int var5 = C0067.m0399(C0067.m0957(C0067.m0957(var2[0], var2[1], var4.f4949), -1, 0.3F), var4.m2568());
            C0327.m1911(var4.f5660, var4.f2710, var4.f1535, var4.f4039, var4.f8113, var4.f6615, var5, true);
         }
      }

   }

   static {
      f7957 = f2704[0];
      f6875 = f2704[1];
      f7973 = f2704[2];
      f5767 = f2704[3];
      f0822 = f2704[4];
      f2131 = f2704[5];
      f0234 = f2704[6];
      f2829 = f2704[7];
      f5439 = f2704[8];
      f7082 = f2704[9];
      f1960 = f2704[10];
      f3040 = f2704[11];
      f2017 = f2704[12];
      f3148 = f2704[13];
      f6753 = f2704[14];
      f3744 = f2704[15];
      f3674 = f2704[16];
      f7353 = f2704[17];
      f0478 = f2704[18];
      f0816 = f2704[19];
      f2678 = f2704[20];
      f2542 = f2704[21];
      f7570 = f2704[22];
      f8102 = f2704[23];
      f6747 = f2704[24];
      f4936 = f2704[25];
      f2411 = f2704[26];
      cYSASijraMHL = f2704[27];
      f4868 = f2704[28];
      f2632 = f2704[29];
      f0233 = f2704[30];
      f8076 = f2704[31];
      f4843 = f2704[32];
      f7944 = f2704[33];
      f3987 = f2704[34];
      f7595 = f2704[35];
      f0293 = f2704[36];
      f2365 = f2704[37];
      f7926 = f2704[38];
      f6644 = f2704[39];
      f6801 = f2704[40];
      f8342 = f2704[41];
      f3313 = f2704[42];
      f3887 = f2704[43];
      f3958 = f2704[44];
      f2319 = f2704[45];
      f5491 = f2704[46];
      f4155 = f2704[47];
      f3243 = f2704[48];
      f6512 = f2704[49];
      f6820 = f2704[50];
      f3373 = f2704[51];
      f3499 = f2704[52];
      f3731 = f2704[53];
      f5913 = f2704[54];
      f8017 = f2704[55];
      f3073 = f2704[56];
      f4533 = new String[]{f7957, f6875, f7973, f5767, f0822, f2131, f0234, f2829, f5439, f7082, f1960, f3040, f2017, f3148, f6753, f3744, f3674, f7353, f0478, f0816, f2678, f2542, f7570, f8102, f6747, f4936, f2411, cYSASijraMHL, f4868, f2632, f0233, f8076, f4843, f7944, f3987, f7595, f0293, f2365, f7926, f6644, f6801, f8342, f3313, f3887, f3958, f2319, f5491, f4155, f3243, f6512, f6820, f3373, f3499, f3731, f5913, f8017, f3073};
      f6760 = f4533[0];
      f5017 = f4533[1];
      f4266 = f4533[2];
      f7084 = f4533[3];
      f5282 = f4533[4];
      f6949 = f4533[5];
      f5711 = f4533[6];
      f0954 = f4533[7];
      f0383 = f4533[8];
      f7684 = f4533[9];
      f1338 = f4533[10];
      f1766 = f4533[11];
      f0287 = f4533[12];
      f7731 = f4533[13];
      f7784 = f4533[14];
      f3639 = f4533[15];
      f3703 = f4533[16];
      f6175 = f4533[17];
      f0531 = f4533[18];
      f5391 = f4533[19];
      f0985 = f4533[20];
      f3272 = f4533[21];
      f5975 = f4533[22];
      yugYgNGkDjqdyqzqdmFJ = f4533[23];
      f5361 = f4533[24];
      f5756 = f4533[25];
      f4677 = f4533[26];
      f3210 = f4533[27];
      f4428 = f4533[28];
      f4251 = f4533[29];
      f0711 = f4533[30];
      f6862 = f4533[31];
      f2589 = f4533[32];
      f6531 = f4533[33];
      f1119 = f4533[34];
      f7596 = f4533[35];
      Njqxzpnummaw = f4533[36];
      f8407 = f4533[37];
      f6738 = f4533[38];
      f7741 = f4533[39];
      f7688 = f4533[40];
      f4406 = f4533[41];
      f6859 = f4533[42];
      f0862 = f4533[43];
      f2323 = f4533[44];
      f5563 = f4533[45];
      f0661 = f4533[46];
      f6451 = f4533[47];
      f3434 = f4533[48];
      f6657 = f4533[49];
      f3577 = f4533[50];
      f1438 = f4533[51];
      f2322 = f4533[52];
      f2203 = f4533[53];
      f4365 = f4533[54];
      f2670 = f4533[55];
      f1729 = f4533[56];
   }

   // $FF: synthetic method
   private static int m2910(int var0) {
      return var0 ^ -1161477029;
   }

   // $FF: synthetic method
   private static int m2562(int var0) {
      return var0 ^ 799684524;
   }

   // $FF: synthetic method
   private static int m0113(int var0) {
      return var0 ^ -790900067;
   }
}
