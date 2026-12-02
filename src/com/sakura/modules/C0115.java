package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.worldutil.C0819;
import com.sakura.internal.C0054;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1306;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_243;
import net.minecraft.class_3532;

public class C0115 extends C0253 {
   private final C1004 f5964;
   private final C1004 f0182;
   private final C0918 f4513;
   private final C0918 f7822;
   private final C0918 f5327;
   private final C0918 f1450;
   private final C0365 f1508;
   private final C0365 f6755;
   private final C0702 f6328;
   private final List f6109;
   private final Random f7588;
   // $FF: synthetic field
   private static final String[] f1825;
   // $FF: synthetic field
   private static final String f7508;
   // $FF: synthetic field
   private static final String f4734;
   // $FF: synthetic field
   private static final String f7912;
   // $FF: synthetic field
   private static final String f3979;
   // $FF: synthetic field
   private static final String f2375;
   // $FF: synthetic field
   private static final String f5853;
   // $FF: synthetic field
   private static final String f7348;
   // $FF: synthetic field
   private static final String f3637;
   // $FF: synthetic field
   private static final String f7707;
   // $FF: synthetic field
   private static final String f6068;
   // $FF: synthetic field
   private static final String f7017;
   // $FF: synthetic field
   private static final String f5453;
   // $FF: synthetic field
   private static final String f7303;
   // $FF: synthetic field
   private static final String f3798;
   // $FF: synthetic field
   private static final String f4659;
   // $FF: synthetic field
   private static final String f6190;
   // $FF: synthetic field
   private static final String f7968;
   // $FF: synthetic field
   private static final String f7362;
   // $FF: synthetic field
   private static final String f4802;
   // $FF: synthetic field
   private static final String f5006;
   // $FF: synthetic field
   private static final int f2561 = -1634764090;
   // $FF: synthetic field
   private static final int f6302 = 2029231806;
   // $FF: synthetic field
   private static final int f4270 = -1691374974;
   // $FF: synthetic field
   private static final String[] f3078 = C0054.m1750("zQLAgv8HRDnFRIIizF942bPWoxXToWUnubCG1eYhdWwRX/8yZnLWlJ9oKTzJwoMkny3s7lUbhtYCPcTGbdio+D4x0mIAl9rLRLVWDbd1zAriiBEoAvTqie1HV+yuWUGk60dpikvGJJUn9JHtRW81y4fM/1P0nQrIsWhkmHSPDyjw0qHONAA4Shk3FMn2rDkFRjP0MCGiVCcCMk8Jh4GAFNU7ChcFdOpzbaNUrIVDjvXqhaV88JGsOyyEUrUMZEwvR7FF2t8zuuPlvJQKTVlpn5SqgCopIge4IMi0z362ocU6PrX/vcPsU1cpQo8uQglXO1WNTGOdhH6Q5pmhDRdZkUCz9tqVGNbisfmQrcaPrbQp09EGxAqOwGYunHZwfKM65+N+ou+wSB+iIGLn4oK27nigNFoRBdhspsOUMMxIc6oRsB/s/XORvK9tVq3QIQ7L63dYUnpu96KxCoDaMYgPRtQKD08MVIYsw01QY+zYRGkPttzVXK+hUoABTN7rPD/SENj4VpEk+SLIwCO+8a3j5EQt+aOVug82HAum1KfpZ+h6qax3AaRP1SH0Ry3GCMM6sj+gvHGYbeQ=");
   // $FF: synthetic field
   private static final String f1011;
   // $FF: synthetic field
   private static final String f4844;
   // $FF: synthetic field
   private static final String f5519;
   // $FF: synthetic field
   private static final String f5997;
   // $FF: synthetic field
   private static final String f2107;
   // $FF: synthetic field
   private static final String f4176;
   // $FF: synthetic field
   private static final String f5231;
   // $FF: synthetic field
   private static final String f7804;
   // $FF: synthetic field
   private static final String f7959;
   // $FF: synthetic field
   private static final String f7269;
   // $FF: synthetic field
   private static final String f3624;
   // $FF: synthetic field
   private static final String f1122;
   // $FF: synthetic field
   private static final String f1058;
   // $FF: synthetic field
   private static final String f0225;
   // $FF: synthetic field
   private static final String f2265;
   // $FF: synthetic field
   private static final String f3556;
   // $FF: synthetic field
   private static final String f1635;
   // $FF: synthetic field
   private static final String f6732;
   // $FF: synthetic field
   private static final String f5911;
   // $FF: synthetic field
   private static final String f1040;

   public C0115() {
      super(f7508, f4734, C0418.a, C0574.s);
      this.f5964 = (C1004)this.m1867(new C1004(f7912, f3979, new String[]{f3979, f2375, f5853, f7348, f3637}));
      this.f0182 = (C1004)this.m1867(new C1004(f7707, f6068, new String[]{f7017, f5453, f6068}));
      this.f4513 = (C0918)this.m1867(new C0918(f7303, 0.35, 0.1, (double)1.0F, 0.01));
      this.f7822 = (C0918)this.m1867(new C0918(f3798, 0.32, 0.1, (double)1.0F, 0.02));
      this.f5327 = (C0918)this.m1867(new C0918(f4659, (double)1.0F, 0.1, (double)4.0F, 0.1, f6190));
      this.f1450 = (C0918)this.m1867(new C0918(f7968, (double)1.0F, 0.1, (double)4.0F, 0.1, f6190));
      this.f1508 = (C0365)this.m1867(new C0365(f7362, false));
      this.f6755 = (C0365)this.m1867(new C0365(f4802, true));
      this.f6328 = (C0702)this.m1867(new C0702(f5006, -4608513, true));
      this.f6109 = new ArrayList();
      this.f7588 = new Random();
   }

   public String m1624() {
      return (String)this.f5964.m1445();
   }

   protected void m0250() {
      this.f6109.clear();
   }

   private boolean m1656(class_1799 var1) {
      if (var1.method_7960()) {
         return false;
      } else {
         String var2 = (String)this.f0182.m1445();
         byte var3 = -1;
         switch (var2.hashCode()) {
            case -1538552157:
               if (var2.equals(f5453)) {
                  var3 = 1;
               }
               break;
            case 1964277295:
               if (var2.equals(f7017)) {
                  var3 = 0;
               }
         }

         boolean var10000;
         switch (var3) {
            case 0:
            case 1:
               var10000 = true;
               break;
            default:
               var10000 = var1.method_7963();
         }

         return var10000;
      }
   }

   private class_243 m0122(class_1657 var1, float var2, boolean var3, boolean var4) {
      boolean var5 = var1.method_6068() == class_1306.field_6183;
      boolean var6 = var3 ? !var5 : var5;
      if (var4 && var1 == f2862.field_1724) {
         class_243 var21 = var1.method_5836(var2);
         class_243 var22 = var1.method_5828(var2);
         double var9 = Math.toRadians((double)var1.method_5705(var2));
         double var11 = -Math.cos(var9);
         double var13 = -Math.sin(var9);
         double var15 = var6 ? (double)1.0F : (double)-1.0F;
         return var21.method_1019(var22.method_1021(0.55)).method_1031(var11 * 0.32 * var15, -0.3, var13 * 0.32 * var15);
      } else {
         float var7 = class_3532.method_17821(var2, var1.field_6220, var1.field_6283);
         double var8 = Math.toRadians((double)var7);
         double var10 = -Math.sin(var8);
         double var12 = Math.cos(var8);
         double var14 = -Math.cos(var8);
         double var16 = -Math.sin(var8);
         double var18 = var6 ? (double)1.0F : (double)-1.0F;
         class_243 var20 = var1.method_30950(var2);
         return new class_243(var20.field_1352 + var10 * 0.2 + var14 * 0.32 * var18, var20.field_1351 + (double)var1.method_17682() * 0.62, var20.field_1350 + var12 * 0.2 + var16 * 0.32 * var18);
      }
   }

   public void m0925(WorldRenderContext var1, float var2) {
      if (f2862.field_1724 != null && f2862.field_1687 != null) {
         boolean var3 = f2862.field_1690.method_31044().method_31034();
         float var4 = C0705.m0619();
         this.m1167(f2862.field_1724, var2, var3, 0.0F);
         if (this.f6755.m0946()) {
            int var5 = 0;

            for(class_1657 var7 : f2862.field_1687.method_18456()) {
               if (var7 != f2862.field_1724 && !var7.method_5767() && !(var7.method_5858(f2862.field_1724) > (double)1600.0F)) {
                  this.m1167(var7, var2, false, (float)(var5 + 1) * 0.3F);
                  ++var5;
                  if (var5 >= 8) {
                     break;
                  }
               }
            }
         }

         Iterator var8 = this.f6109.iterator();

         while(var8.hasNext()) {
            C0241 var9 = (C0241)var8.next();
            if (!var9.m0657(var4, this.f5964.m0707(f7348) ? -1.2F : -0.3F, false)) {
               var8.remove();
            } else {
               int var10 = C0067.m0399(C0067.m0957(this.f6328.m2586(var9.f4949), -1, 0.4F), var9.m2568());
               C0327.m1911(var9.f5660, var9.f2710, var9.f1535, var9.f4039, var9.f8113, var9.f6615, var10, true);
            }
         }

      }
   }

   private void m1167(class_1657 var1, float var2, boolean var3, float var4) {
      int var5 = this.f1508.m0946() ? 2 : 1;

      for(int var6 = 0; var6 < var5; ++var6) {
         boolean var7 = var6 == 1;
         class_1799 var8 = var7 ? var1.method_6079() : var1.method_6047();
         if (this.m1656(var8)) {
            class_243 var9 = this.m0122(var1, var2, var7, var3);
            this.m1440(var9, var4 + (float)var6 * 0.2F);
            this.m2782(var9, var2);
         }
      }

   }

   private void m1440(class_243 var1, float var2) {
      float var3 = C0705.m2298() * this.f5327.m2298() + var2 * 10.0F;
      float var4 = this.f7822.m2298();
      float var5 = this.f4513.m2298();
      int var6 = C0819.m0946() ? C0819.m0511(var2) : this.f6328.m2586(var2);
      int var7 = C0067.m0957(var6, -1, 0.5F);
      String var8 = (String)this.f5964.m1445();
      byte var9 = -1;
      switch (var8.hashCode()) {
         case 2241628:
            if (var8.equals(f5853)) {
               var9 = 0;
            }
            break;
         case 57074745:
            if (var8.equals(f3637)) {
               var9 = 1;
            }
            break;
         case 79323225:
            if (var8.equals(f3979)) {
               var9 = 2;
            }
            break;
         case 2106778560:
            if (var8.equals(f7348)) {
               var9 = 3;
            }
      }

      switch (var9) {
         case 0:
            C0327.m0090(var1.field_1352, var1.field_1351, var1.field_1350, var4, 0.05F, C0067.m0399(var7, 0.9F), C0760.a, var3);
            C0327.m0090(var1.field_1352, var1.field_1351, var1.field_1350, var4 * 1.3F, 0.02F, C0067.m0399(var6, 0.6F), C0760.b, -var3 * 0.7F);
            C0327.m1911(C0760.a, var1.field_1352, var1.field_1351, var1.field_1350, var5 * 2.2F, 0.0F, C0067.m0399(var6, 0.35F), true);
            break;
         case 1:
         case 2:
            byte var10 = 5;
            C0760[] var11 = new C0760[]{C0760.n, C0760.c, C0760.f, C0760.l, C0760.e};

            for(int var12 = 0; var12 < var10; ++var12) {
               double var13 = (double)var3 + (double)var12 * Math.PI * (double)2.0F / (double)var10;
               double var15 = var1.field_1351 + Math.sin((double)var3 * 1.3 + (double)var12) * (double)var4 * 0.4;
               double var17 = var1.field_1352 + Math.cos(var13) * (double)var4;
               double var19 = var1.field_1350 + Math.sin(var13) * (double)var4;
               float var21 = 0.6F + 0.4F * (float)Math.sin((double)(var3 * 3.0F + (float)var12));
               int var22 = this.f5964.m0707(f3637) ? C0067.m0957(-4887553, var6, 0.4F) : var6;
               C0327.m1911(var11[var12 % var11.length], var17, var15, var19, var5, (float)(-var13), C0067.m0399(C0067.m0957(var22, -1, 0.3F), var21), true);
            }

            C0327.m1911(C0760.a, var1.field_1352, var1.field_1351, var1.field_1350, var5 * 1.6F, 0.0F, C0067.m0399(var6, 0.3F), true);
            break;
         case 3:
            C0327.m1911(C0760.a, var1.field_1352, var1.field_1351, var1.field_1350, var5 * 2.0F, 0.0F, C0067.m0399(var6, 0.4F), true);
            break;
         default:
            C0327.m1911(C0760.a, var1.field_1352, var1.field_1351, var1.field_1350, var5 * 1.8F, 0.0F, C0067.m0399(var6, 0.4F), true);
      }

   }

   private void m2782(class_243 var1, float var2) {
      String var5 = (String)this.f5964.m1445();
      byte var6 = -1;
      switch (var5.hashCode()) {
         case -347056906:
            if (var5.equals(f2375)) {
               var6 = 0;
            }
            break;
         case 57074745:
            if (var5.equals(f3637)) {
               var6 = 2;
            }
            break;
         case 2106778560:
            if (var5.equals(f7348)) {
               var6 = 1;
            }
      }

      byte var10000;
      switch (var6) {
         case 0 -> var10000 = 20;
         case 1 -> var10000 = 25;
         case 2 -> var10000 = 12;
         default -> var10000 = 6;
      }

      double var3 = (double)((float)var10000 * this.f1450.m2298());
      double var14 = var3 * (double)Math.min(0.05F, C0705.m0619());
      int var7 = (int)var14 + (this.f7588.nextDouble() < var14 - (double)((int)var14) ? 1 : 0);

      for(int var8 = 0; var8 < var7; ++var8) {
         C0241 var9 = new C0241();
         String var10 = (String)this.f5964.m1445();
         byte var11 = -1;
         switch (var10.hashCode()) {
            case 57074745:
               if (var10.equals(f3637)) {
                  var11 = 1;
               }
               break;
            case 2106778560:
               if (var10.equals(f7348)) {
                  var11 = 0;
               }
         }

         C0760 var10001;
         switch (var11) {
            case 0 -> var10001 = C0760.b;
            case 1 -> var10001 = C0760.n;
            default -> var10001 = C0760.l;
         }

         var9.f5660 = var10001;
         double var15 = this.f7588.nextDouble() * Math.PI * (double)2.0F;
         double var12 = (double)this.f7822.m2298() * (0.3 + this.f7588.nextDouble() * 0.9);
         var9.f2710 = var1.field_1352 + Math.cos(var15) * var12;
         var9.f1535 = var1.field_1351 + (this.f7588.nextDouble() - (double)0.5F) * (double)this.f7822.m2298();
         var9.f4039 = var1.field_1350 + Math.sin(var15) * var12;
         if (this.f5964.m0707(f3637)) {
            var9.f5211 = (var1.field_1352 - var9.f2710) * (double)2.0F;
            var9.f0528 = (var1.field_1351 - var9.f1535) * (double)2.0F;
            var9.f4740 = (var1.field_1350 - var9.f4039) * (double)2.0F;
         } else if (this.f5964.m0707(f7348)) {
            var9.f0528 = 0.8 + this.f7588.nextDouble();
         } else {
            var9.f0528 = 0.2 + this.f7588.nextDouble() * 0.3;
         }

         var9.f3370 = 0.5F + this.f7588.nextFloat() * 0.5F;
         var9.f8113 = this.f4513.m2298() * (0.35F + this.f7588.nextFloat() * 0.3F);
         var9.f0231 = (this.f7588.nextFloat() - 0.5F) * 8.0F;
         var9.f4949 = this.f7588.nextFloat();
         this.f6109.add(var9);
      }

      while(this.f6109.size() > Math.min(300, C0834.m2285())) {
         this.f6109.remove(0);
      }

   }

   static {
      f1011 = f3078[0];
      f4844 = f3078[1];
      f5519 = f3078[2];
      f5997 = f3078[3];
      f2107 = f3078[4];
      f4176 = f3078[5];
      f5231 = f3078[6];
      f7804 = f3078[7];
      f7959 = f3078[8];
      f7269 = f3078[9];
      f3624 = f3078[10];
      f1122 = f3078[11];
      f1058 = f3078[12];
      f0225 = f3078[13];
      f2265 = f3078[14];
      f3556 = f3078[15];
      f1635 = f3078[16];
      f6732 = f3078[17];
      f5911 = f3078[18];
      f1040 = f3078[19];
      f1825 = new String[]{f1011, f4844, f5519, f5997, f2107, f4176, f5231, f7804, f7959, f7269, f3624, f1122, f1058, f0225, f2265, f3556, f1635, f6732, f5911, f1040};
      f7508 = f1825[0];
      f4734 = f1825[1];
      f7912 = f1825[2];
      f3979 = f1825[3];
      f2375 = f1825[4];
      f5853 = f1825[5];
      f7348 = f1825[6];
      f3637 = f1825[7];
      f7707 = f1825[8];
      f6068 = f1825[9];
      f7017 = f1825[10];
      f5453 = f1825[11];
      f7303 = f1825[12];
      f3798 = f1825[13];
      f4659 = f1825[14];
      f6190 = f1825[15];
      f7968 = f1825[16];
      f7362 = f1825[17];
      f4802 = f1825[18];
      f5006 = f1825[19];
   }

   // $FF: synthetic method
   private static int m1560(int var0) {
      return var0 ^ 958083758;
   }

   // $FF: synthetic method
   private static int m2049(int var0) {
      return var0 ^ 890837065;
   }

   // $FF: synthetic method
   private static int m0596(int var0) {
      return var0 ^ 1160662417;
   }
}
