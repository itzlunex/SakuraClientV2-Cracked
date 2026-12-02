package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.internal.C0008;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.render.C0574;
import com.sakura.shaders.C1039;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Locale;
import net.minecraft.class_1304;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_332;
import net.minecraft.class_1304.class_1305;

public class C0217 extends C0782 {
   private final C0918 f3151;
   private final C0918 f3885;
   private final C0365 f1468;
   // $FF: synthetic field
   private static final String[] f4360;
   // $FF: synthetic field
   private static final String f0649;
   // $FF: synthetic field
   private static final String f4902;
   // $FF: synthetic field
   private static final String f8432;
   // $FF: synthetic field
   private static final String f7141;
   // $FF: synthetic field
   private static final String f3725;
   // $FF: synthetic field
   private static final String f6091;
   // $FF: synthetic field
   private static final String f3909;
   // $FF: synthetic field
   private static final int f5681 = -1202383438;
   // $FF: synthetic field
   private static final int f1871 = 1457573898;
   // $FF: synthetic field
   private static final String[] f4122 = C0008.m0914("MLTd5/yblLZmzZWRGout6VKLxt6ScV0AcW4fjfB72bhpkpqBFU+y/92ZBQLPQq0O8N20INmNxpVGdz2VmfvkL1301O2FvYCfr1mbwvQf+e51FnZ/AJYFg35BSQSqcqh6i/FIDYEfzrLcmx6LABSQAdGaHrersr+otsHRthw9K5QMYXp4wOXlHsK2RAV6LjCrbiZ7Yx7rGnQoD4Zs2nG6PAqRbFv8NXdrKFYxi/d7WEjiZYbvg7PFG1g0LCQ1J0TSX/Qfep8cjayB2Pugcv7APcwnX0exAnZ3/gF54WEVZh6Vv+hgnwnC2Q==");
   // $FF: synthetic field
   private static final String f7005;
   // $FF: synthetic field
   private static final String f3604;
   // $FF: synthetic field
   private static final String f3897;
   // $FF: synthetic field
   private static final String f4824;
   // $FF: synthetic field
   private static final String f5396;
   // $FF: synthetic field
   private static final String f0160;
   // $FF: synthetic field
   private static final String f4720;

   public C0217() {
      super(f0649, f4902, C0574.w, 1.0F, 0.68F);
      this.f3151 = (C0918)this.m1867(new C0918(f8432, (double)30.0F, (double)5.0F, (double)100.0F, (double)5.0F, f7141));
      this.f3885 = (C0918)this.m1867(new C0918(f3725, (double)5.0F, (double)1.0F, (double)9.0F, (double)1.0F));
      this.f1468 = (C0365)this.m1867(new C0365(f6091, true));
   }

   protected void m1208(class_332 var1, float var2, boolean var3) {
      ArrayList var4 = new ArrayList();
      if (f2862.field_1724 != null && !var3) {
         float var5 = this.f3151.m2298() / 100.0F;
         ArrayList var6 = new ArrayList();
         var6.addAll(f2862.field_1724.method_31548().method_67533());

         for(class_1304 var10 : class_1304.values()) {
            if (var10.method_5925() == class_1305.field_6178) {
               var6.add(f2862.field_1724.method_6118(var10));
            }
         }

         var6.add(f2862.field_1724.method_6079());

         for(class_1799 var21 : var6) {
            if (!var21.method_7960() && var21.method_7963() && var21.method_7936() > 1) {
               float var24 = 1.0F - (float)var21.method_7919() / (float)var21.method_7936();
               if (var24 < var5) {
                  var4.add(new com_sakura_ROOT.modules.C0527(var21, var24));
               }
            }
         }

         var4.sort(Comparator.comparingDouble(com_sakura_ROOT.modules.C0527::m2654));

         while(var4.size() > this.f3885.m1886()) {
            var4.remove(var4.size() - 1);
         }
      }

      if (var3 && var4.isEmpty()) {
         class_1799 var14 = new class_1799(class_1802.field_8377);
         var14.method_7974((int)((double)var14.method_7936() * 0.88));
         class_1799 var16 = new class_1799(class_1802.field_22028);
         var16.method_7974((int)((double)var16.method_7936() * 0.55));
         var4.add(new com_sakura_ROOT.modules.C0527(var14, 0.12F));
         var4.add(new com_sakura_ROOT.modules.C0527(var16, 0.45F));
      }

      if (var4.isEmpty()) {
         this.f4265 = 90.0F;
         this.f2740 = 20.0F;
      } else {
         float var15 = 15.0F;
         float var17 = 132.0F;

         for(com_sakura_ROOT.modules.C0527 var22 : var4) {
            String var25 = var22.EFjjwcNbigeyPW().method_7964().getString();
            String var27 = String.format(Locale.ROOT, f3909, Math.round(var22.m2654() * 100.0F));
            var17 = Math.max(var17, C1039.m2190(var25, 6.5F, false) + C1039.m2190(var27, 6.5F, true) + 48.0F);
         }

         float var20 = 23.0F + (float)var4.size() * var15 + 3.0F;
         m1758(var1, 0.0F, 0.0F, var17, var20);
         m1243(var1, C0574.w, f0649, 0.0F, 0.0F, var17);
         float var23 = 23.0F;

         for(com_sakura_ROOT.modules.C0527 var28 : var4) {
            float var11 = var23 + var15 / 2.0F;
            C1039.m0331(var1, var28.EFjjwcNbigeyPW(), 5.0F, var11 - 5.0F, 10.0F, false);
            C1039.m0299(var1, C1039.m2984(var28.EFjjwcNbigeyPW().method_7964().getString(), var17 - 62.0F, 6.5F, false), 18.0F, var11 - (float)(this.f1468.m0946() ? 2 : 0), 6.5F, -1, false);
            String var12 = String.format(Locale.ROOT, f3909, Math.round(var28.m2654() * 100.0F));
            C1039.ksbgSHwzHREtLRaYAKGYF(var1, var12, var17 - 7.0F, var11 - (float)(this.f1468.m0946() ? 2 : 0), 6.5F, var28.m2654() < 0.12F ? -42406 : -5855570, true);
            if (this.f1468.m0946()) {
               float var13 = var17 - 25.0F;
               C1039.m2876(var1, 18.0F, var11 + 3.5F, var13, 2.0F, 1.0F, -14540249);
               C1039.m2876(var1, 18.0F, var11 + 3.5F, Math.max(2.0F, var13 * var28.m2654()), 2.0F, 1.0F, C0067.m0957(-42406, -8519768, var28.m2654()));
            }

            var23 += var15;
         }

         this.f4265 = var17;
         this.f2740 = var20;
      }
   }

   static {
      f7005 = f4122[0];
      f3604 = f4122[1];
      f3897 = f4122[2];
      f4824 = f4122[3];
      f5396 = f4122[4];
      f0160 = f4122[5];
      f4720 = f4122[6];
      f4360 = new String[]{f7005, f3604, f3897, f4824, f5396, f0160, f4720};
      f0649 = f4360[0];
      f4902 = f4360[1];
      f8432 = f4360[2];
      f7141 = f4360[3];
      f3725 = f4360[4];
      f6091 = f4360[5];
      f3909 = f4360[6];
   }

   // $FF: synthetic method
   private static int m2874(int var0) {
      return var0 ^ -1499723603;
   }

   // $FF: synthetic method
   private static int m2623(int var0) {
      return var0 ^ 1500912977;
   }
}
