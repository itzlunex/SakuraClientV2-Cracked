package com.sakura.modules;

import com.sakura.internal.C0682;
import com.sakura.util.C0365;
import com.sakura.render.C0574;
import com.sakura.shaders.C1039;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_10799;
import net.minecraft.class_1291;
import net.minecraft.class_1292;
import net.minecraft.class_1293;
import net.minecraft.class_329;
import net.minecraft.class_332;

public class C0058 extends C0209 {
   private static final String[] f0852;
   private final C0365 f1126;
   private final C0365 f4970;
   // $FF: synthetic field
   private static final String[] f0687;
   // $FF: synthetic field
   private static final String f1725;
   // $FF: synthetic field
   private static final String f6312;
   // $FF: synthetic field
   private static final String f1626;
   // $FF: synthetic field
   private static final String f3464;
   // $FF: synthetic field
   private static final String f5352;
   // $FF: synthetic field
   private static final String f7160;
   // $FF: synthetic field
   private static final String f8293;
   // $FF: synthetic field
   private static final String f7832;
   // $FF: synthetic field
   private static final String f4946;
   // $FF: synthetic field
   private static final String f7923;
   // $FF: synthetic field
   private static final String f5842;
   // $FF: synthetic field
   private static final String f6210;
   // $FF: synthetic field
   private static final String f3111;
   // $FF: synthetic field
   private static final String f1850;
   // $FF: synthetic field
   private static final String f5687;
   // $FF: synthetic field
   private static final String f1842;
   // $FF: synthetic field
   private static final String f4073;
   // $FF: synthetic field
   private static final String f2512;
   // $FF: synthetic field
   private static final int f1304 = -1600379118;
   // $FF: synthetic field
   private static final int f7387 = -433744869;
   // $FF: synthetic field
   private static final int f4775 = 349025341;
   // $FF: synthetic field
   private static final String[] f2821 = C0682.m0184("/FKnzS5TKpMLW6JMCSyHqPsteLlvZTB3E3Z9VNVJVK6vEYalBO2mIZXo0FNFYtbMvlVEzm/6Ija0sz8yDvbj7e3I/uBcYSAzY7rASBTRwAIj3eUtUCBzievmCafsHvWQSOs1w9Yc9DbJv/82mMtU19t41uFhFWMpaUMTPlJMLHL/eETkEN/0y6vLqaos4TyB5NG5WDJZ7yyvdBqyGeHTwp7QD3pB9/3sTXZFAZyZ7tMaCqoiNHvWhVdtlv+aq4jB2X3pzPE4encAQyT1vgLoLe3UBrmBUDj5GYELufsTYFctG0KbNj3CpMK7U1pJ92tiRw+aXC1mYCsR3L38dqoHuoLQRZAeCNNQB+LojI1sOUYBejRxaWXIWQ7Zyxds0vQgXD/90idFYPziGbxjUymwxg==");
   // $FF: synthetic field
   private static final String f4028;
   // $FF: synthetic field
   private static final String f7342;
   // $FF: synthetic field
   private static final String f2420;
   // $FF: synthetic field
   private static final String MPVzebxyiXNF;
   // $FF: synthetic field
   private static final String f7385;
   // $FF: synthetic field
   private static final String f4845;
   // $FF: synthetic field
   private static final String f3289;
   // $FF: synthetic field
   private static final String f4253;
   // $FF: synthetic field
   private static final String f5388;
   // $FF: synthetic field
   private static final String f8107;
   // $FF: synthetic field
   private static final String f5601;
   // $FF: synthetic field
   private static final String f3315;
   // $FF: synthetic field
   private static final String f7532;
   // $FF: synthetic field
   private static final String f1792;
   // $FF: synthetic field
   private static final String f0176;
   // $FF: synthetic field
   private static final String f8476;
   // $FF: synthetic field
   private static final String f6178;
   // $FF: synthetic field
   private static final String f4772;

   public C0058() {
      super(f1725, f6312, C0574.v, 1.0F, 0.075F);
      this.f1126 = (C0365)this.m1867(new C0365(f1626, true));
      this.f4970 = (C0365)this.m1867(new C0365(f3464, true));
   }

   protected void m1208(class_332 var1, float var2, boolean var3) {
      Object var4 = f2862.field_1724 == null ? List.of() : new ArrayList(f2862.field_1724.method_6026());
      if (((List)var4).isEmpty() && !var3) {
         this.f4265 = 118.0F;
         this.f2740 = 23.0F;
      } else {
         float var5 = 13.0F;
         float var6 = 6.8F;
         float var7 = 118.0F;
         ArrayList var8 = new ArrayList();
         float var9 = f2862.field_1687 != null ? f2862.field_1687.method_54719().method_54748() : 20.0F;

         for(class_1293 var11 : var4) {
            String var10000 = ((class_1291)var11.method_5579().comp_349()).method_5560().getString();
            String var12 = var10000 + (this.f4970.m0946() ? m1335(var11.method_5578() + 1) : f5352);
            String var13 = this.f1126.m0946() ? class_1292.method_5577(var11, 1.0F, var9).getString() : f5352;
            var8.add(new String[]{var12, var13});
            var7 = Math.max(var7, C1039.m2190(var12, var6, false) + C1039.m2190(var13, var6, false) + 42.0F);
         }

         if (((List)var4).isEmpty()) {
            var8.add(new String[]{f8293, f7832});
         }

         float var14 = 23.0F + (float)var8.size() * var5 + 3.0F;
         m1758(var1, 0.0F, 0.0F, var7, var14);
         m1243(var1, C0574.v, f1725, 0.0F, 0.0F, var7);
         float var15 = 23.0F;

         for(int var16 = 0; var16 < var8.size(); ++var16) {
            float var17 = var15 + var5 / 2.0F;
            if (var16 < ((List)var4).size()) {
               var1.method_51448().pushMatrix();
               var1.method_51448().translate(6.0F, var17 - 4.5F);
               var1.method_52706(class_10799.field_56883, class_329.method_71644(((class_1293)((List)var4).get(var16)).method_5579()), 0, 0, 9, 9);
               var1.method_51448().popMatrix();
            } else {
               C1039.m3243(var1, C0574.v, 6.0F, var17 - 4.5F, 9.0F, -5855570);
            }

            C1039.m0299(var1, ((String[])var8.get(var16))[0], 19.0F, var17, var6, -1, false);
            C1039.ksbgSHwzHREtLRaYAKGYF(var1, ((String[])var8.get(var16))[1], var7 - 7.0F, var17, var6, -5855570, false);
            var15 += var5;
         }

         this.f4265 = var7;
         this.f2740 = var14;
      }
   }

   private static String m1335(int var0) {
      return var0 >= 0 && var0 < f0852.length ? f0852[var0] : var0.makeConcatWithConstants<invokedynamic>(var0);
   }

   static {
      f4028 = f2821[0];
      f7342 = f2821[1];
      f2420 = f2821[2];
      MPVzebxyiXNF = f2821[3];
      f7385 = f2821[4];
      f4845 = f2821[5];
      f3289 = f2821[6];
      f4253 = f2821[7];
      f5388 = f2821[8];
      f8107 = f2821[9];
      f5601 = f2821[10];
      f3315 = f2821[11];
      f7532 = f2821[12];
      f1792 = f2821[13];
      f0176 = f2821[14];
      f8476 = f2821[15];
      f6178 = f2821[16];
      f4772 = f2821[17];
      f0687 = new String[]{f4028, f7342, f2420, MPVzebxyiXNF, f7385, f4845, f3289, f4253, f5388, f8107, f5601, f3315, f7532, f1792, f0176, f8476, f6178, f4772};
      f1725 = f0687[0];
      f6312 = f0687[1];
      f1626 = f0687[2];
      f3464 = f0687[3];
      f5352 = f0687[4];
      f7160 = f0687[5];
      f8293 = f0687[6];
      f7832 = f0687[7];
      f4946 = f0687[8];
      f7923 = f0687[9];
      f5842 = f0687[10];
      f6210 = f0687[11];
      f3111 = f0687[12];
      f1850 = f0687[13];
      f5687 = f0687[14];
      f1842 = f0687[15];
      f4073 = f0687[16];
      f2512 = f0687[17];
      f0852 = new String[]{f5352, f5352, f7923, f5842, f6210, f3111, f1850, f5687, f1842, f4073, f2512};
   }

   // $FF: synthetic method
   private static CallSite m3180(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f0687[var3] + var4;
   }

   // $FF: synthetic method
   private static int kxxCJVADpeYYwyaLxtmS(int var0) {
      return var0 ^ 947724126;
   }

   // $FF: synthetic method
   private static int m0018(int var0) {
      return var0 ^ 1613089324;
   }

   // $FF: synthetic method
   private static int m0197(int var0) {
      return var0 ^ -1524057155;
   }
}
