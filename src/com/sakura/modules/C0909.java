package com.sakura.modules;

import com.sakura.internal.C0109;
import com.sakura.render.C0574;
import com.sakura.shaders.C1039;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_332;
import net.minecraft.class_634;
import net.minecraft.class_640;

public final class C0909 extends C0576 {
   private static final List f8020;
   // $FF: synthetic field
   private static final String[] f2584;
   // $FF: synthetic field
   private static final String f6367;
   // $FF: synthetic field
   private static final String f0011;
   // $FF: synthetic field
   private static final String f7831;
   // $FF: synthetic field
   private static final String f6717;
   // $FF: synthetic field
   private static final String f5076;
   // $FF: synthetic field
   private static final String f6069;
   // $FF: synthetic field
   private static final String f5061;
   // $FF: synthetic field
   private static final String f2119;
   // $FF: synthetic field
   private static final String f3451;
   // $FF: synthetic field
   private static final String f3543;
   // $FF: synthetic field
   private static final String f0556;
   // $FF: synthetic field
   private static final String f3379;
   // $FF: synthetic field
   private static final String f0384;
   // $FF: synthetic field
   private static final int f8128 = 2132061233;
   // $FF: synthetic field
   private static final int f3976 = 1042302058;
   // $FF: synthetic field
   private static final String[] f1487 = new String[]{"Stafflist", "Shows online players from your watchlist", "Sus perms:", "No watched players online", "ArchivePedro", "Owen1212055", "W1zox_", "ItsZDeath", "FluffyMaster07", "Bautiedgar", "Pastagamer08", "Munkerlich", "LzouZMp5"};
   // $FF: synthetic field
   private static final String f6905;
   // $FF: synthetic field
   private static final String f3036;
   // $FF: synthetic field
   private static final String f1957;
   // $FF: synthetic field
   private static final String f5417;
   // $FF: synthetic field
   private static final String f3060;
   // $FF: synthetic field
   private static final String f7425;
   // $FF: synthetic field
   private static final String f8426;
   // $FF: synthetic field
   private static final String f7423;
   // $FF: synthetic field
   private static final String f1299;
   // $FF: synthetic field
   private static final String f1076;
   // $FF: synthetic field
   private static final String f2741;
   // $FF: synthetic field
   private static final String f6662;
   // $FF: synthetic field
   private static final String f6914;

   public C0909() {
      super(f6367, f0011, C0574.DONUT, 0.8F, 0.2F);
      this.f4265 = 130.0F;
      this.f2740 = 38.0F;
   }

   public C0418 m1316() {
      return C0418.donutsmp;
   }

   protected void m1208(class_332 var1, float var2, boolean var3) {
      class_634 var4 = f2862.method_1562();
      ArrayList var5 = new ArrayList();
      if (var4 != null) {
         for(String var7 : f8020) {
            class_640 var8 = var4.method_73471(var7);
            if (var8 != null) {
               var5.add(var8);
            }
         }
      }

      this.f4265 = 130.0F;
      this.f2740 = (float)(24 + Math.max(1, var5.size()) * 14);
      m1758(var1, 0.0F, 0.0F, this.f4265, this.f2740);
      m1243(var1, C0574.DONUT, f7831, 0.0F, 0.0F, this.f4265);
      if (var5.isEmpty()) {
         C1039.m0299(var1, f6717, 7.0F, 30.0F, 6.5F, -4342339, false);
      } else {
         float var9 = 24.0F;

         for(class_640 var11 : var5) {
            C1039.m0271(var1, var11.method_52810(), 7.0F, var9, 10.0F);
            C1039.m0299(var1, var11.method_2966().name(), 22.0F, var9 + 5.0F, 7.2F, -1, false);
            var9 += 14.0F;
         }

      }
   }

   static {
      f6905 = f1487[0];
      f3036 = f1487[1];
      f1957 = f1487[2];
      f5417 = f1487[3];
      f3060 = f1487[4];
      f7425 = f1487[5];
      f8426 = f1487[6];
      f7423 = f1487[7];
      f1299 = f1487[8];
      f1076 = f1487[9];
      f2741 = f1487[10];
      f6662 = f1487[11];
      f6914 = f1487[12];
      f2584 = new String[]{f6905, f3036, f1957, f5417, f3060, f7425, f8426, f7423, f1299, f1076, f2741, f6662, f6914};
      f6367 = f2584[0];
      f0011 = f2584[1];
      f7831 = f2584[2];
      f6717 = f2584[3];
      f5076 = f2584[4];
      f6069 = f2584[5];
      f5061 = f2584[6];
      f2119 = f2584[7];
      f3451 = f2584[8];
      f3543 = f2584[9];
      f0556 = f2584[10];
      f3379 = f2584[11];
      f0384 = f2584[12];
      f8020 = List.of(f5076, f6069, f5061, f2119, f3451, f3543, f0556, f3379, f0384);
   }

   // $FF: synthetic method
   private static int m0633(int var0) {
      return var0 ^ 1826918755;
   }

   // $FF: synthetic method
   private static int m2363(int var0) {
      return var0 ^ -313720488;
   }
}
