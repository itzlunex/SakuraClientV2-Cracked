package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.worldutil.C0819;
import com.sakura.internal.C0691;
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
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3481;
import net.minecraft.class_3486;

public class C0249 extends C0845 {
   private final C0918 f6947;
   private final C0918 f8014;
   private final C0918 f6829;
   private final C0918 f6406;
   private final C0365 f5668;
   private final C0365 f3658;
   private final C0365 f3392;
   private final C1004 f8094;
   private final C0702 f8119;
   private double[] f6448;
   private int f0990;
   private int f7924;
   private int f1534;
   private int f7768;
   private int f3339;
   private long f1781;
   private final List f6100;
   private final Random f3536;
   // $FF: synthetic field
   private static final String[] f2697;
   // $FF: synthetic field
   private static final String f2665;
   // $FF: synthetic field
   private static final String f2680;
   // $FF: synthetic field
   private static final String f6880;
   // $FF: synthetic field
   private static final String f0931;
   // $FF: synthetic field
   private static final String f4320;
   // $FF: synthetic field
   private static final String f3891;
   // $FF: synthetic field
   private static final String f1100;
   // $FF: synthetic field
   private static final String f7683;
   // $FF: synthetic field
   private static final String f3584;
   // $FF: synthetic field
   private static final String f7102;
   // $FF: synthetic field
   private static final String f6594;
   // $FF: synthetic field
   private static final String f7380;
   // $FF: synthetic field
   private static final String f1458;
   // $FF: synthetic field
   private static final String f6244;
   // $FF: synthetic field
   private static final String f4012;
   // $FF: synthetic field
   private static final String f3486;
   // $FF: synthetic field
   private static final String f2431;
   // $FF: synthetic field
   private static final int f3948 = -1598196831;
   // $FF: synthetic field
   private static final int f4827 = 330479013;
   // $FF: synthetic field
   private static final int f7039 = -845701192;
   // $FF: synthetic field
   private static final String[] f8210 = C0691.m1114("saUWfnOEbH3O5KamqRC7oOrGYuKrq4p7OqaXKbCPlvD6pLdr4XxEjGHHpuNtJi351Vo93CFdn39z7Hw7Uf2+nyyJKFbbc2kbe/0KEn6+woWpy9kh5QGLm6Ez20BYfSAGrRNmdzo82FQm+W927jHHt1R+5mbO5c2KdxaW2yIAV+0TLPGfvVwkusDTSDDuMyYBlObcbIdhKsrSNZvRku7+Vz8eM802agIrv9W/88aPO5px0iR0cQ9LiO52CLl1y9HfdaTgyPCa7ecpAjWSAYFhYMESQGkHzve0gmOd5aNPoP2A/xATntn5oeznKrzzY+VxPZN6k+m9EF9ECLqg6awOLPQo3TCmGGOMKYVbBLQ63NSTP3/kXUMq7TvQ6VIUayx+XtjeVlRqlVYbvEl+NN3UtmKiHSPslVM/e9QVuGIPTnPUskoajqIdmPrTaUqxdBWvcPJNN7jYKJQ6owknlwAH0eWC/O+QWVaKDb1Wabu6n9M=");
   // $FF: synthetic field
   private static final String f4604;
   // $FF: synthetic field
   private static final String f4083;
   // $FF: synthetic field
   private static final String f0204;
   // $FF: synthetic field
   private static final String f8320;
   // $FF: synthetic field
   private static final String f0133;
   // $FF: synthetic field
   private static final String f6266;
   // $FF: synthetic field
   private static final String f8100;
   // $FF: synthetic field
   private static final String f0846;
   // $FF: synthetic field
   private static final String f3120;
   // $FF: synthetic field
   private static final String SXFFVcNLXpfoGoktXYRtmdGK;
   // $FF: synthetic field
   private static final String f6619;
   // $FF: synthetic field
   private static final String f3058;
   // $FF: synthetic field
   private static final String f6714;
   // $FF: synthetic field
   private static final String f2537;
   // $FF: synthetic field
   private static final String f3601;
   // $FF: synthetic field
   private static final String f3467;
   // $FF: synthetic field
   private static final String f1114;

   public C0249() {
      super(f2665, f2680, C0418.b, C0574.y);
      this.f6947 = (C0918)this.m1867(new C0918(f6880, (double)14.0F, (double)4.0F, (double)24.0F, (double)1.0F));
      this.f8014 = (C0918)this.m1867(new C0918(f0931, (double)1.0F, 0.1, (double)4.0F, 0.1, f4320));
      this.f6829 = (C0918)this.m1867(new C0918(f3891, (double)1.0F, 0.3, (double)3.0F, 0.05, f4320));
      this.f6406 = (C0918)this.m1867(new C0918(f1100, (double)5.0F, (double)2.0F, (double)10.0F, (double)0.5F, f7683));
      this.f5668 = (C0365)this.m1867(new C0365(f3584, true));
      this.f3658 = (C0365)this.m1867(new C0365(f7102, true));
      this.f3392 = (C0365)this.m1867(new C0365(f6594, true));
      this.f8094 = (C1004)this.m1867(new C1004(f7380, f1458, new String[]{f1458, f6244, f4012, f3486}));
      this.f8119 = (C0702)this.m1867(new C0702(f2431, -2687110, false));
      this.f6448 = new double[0];
      this.f7924 = Integer.MIN_VALUE;
      this.f1781 = -1L;
      this.f6100 = new ArrayList();
      this.f3536 = new Random();
      this.f8119.m1426(() -> this.f8094.m0707(f3486));
   }

   protected void m0250() {
      this.f7924 = Integer.MIN_VALUE;
      this.f0990 = 0;
      this.f6100.clear();
   }

   private static boolean m1451() {
      if (f2862.field_1687 == null) {
         return false;
      } else {
         long var0 = f2862.field_1687.method_8532() % 24000L;
         return var0 >= 13000L && var0 <= 23000L;
      }
   }

   private void m1117(int var1) {
      int var2 = f2862.field_1724.method_31477();
      int var3 = f2862.field_1724.method_31478();
      int var4 = f2862.field_1724.method_31479();
      long var5 = f2862.field_1687.method_75260();
      if (var2 != this.f7924 || var3 != this.f1534 || var4 != this.f7768 || var1 != this.f3339 || var5 - this.f1781 >= 20L) {
         this.f7924 = var2;
         this.f1534 = var3;
         this.f7768 = var4;
         this.f3339 = var1;
         this.f1781 = var5;
         short var7 = 320;
         if (this.f6448.length < var7 * 3) {
            this.f6448 = new double[var7 * 3];
         }

         this.f0990 = 0;
         int var8 = Math.min(var1, 7);
         class_2338.class_2339 var9 = new class_2338.class_2339();

         for(int var10 = -var1; var10 <= var1; ++var10) {
            for(int var11 = -var1; var11 <= var1; ++var11) {
               if (var10 * var10 + var11 * var11 <= var1 * var1) {
                  for(int var12 = -var8; var12 <= var8; ++var12) {
                     var9.method_10103(var2 + var10, var3 + var12, var4 + var11);
                     class_2680 var13 = f2862.field_1687.method_8320(var9);
                     boolean var14;
                     if (var13.method_26164(class_3481.field_15503)) {
                        var14 = !f2862.field_1687.method_8320(var9.method_10084()).method_26216() || !f2862.field_1687.method_8320(var9.method_10074()).method_26216();
                     } else if (f2862.field_1687.method_8316(var9).method_15767(class_3486.field_15517) && f2862.field_1687.method_8320(var9.method_10084()).method_26215()) {
                        var14 = true;
                     } else {
                        if (!var13.method_27852(class_2246.field_10479) && !var13.method_27852(class_2246.field_10214) && !var13.method_27852(class_2246.field_10112) || !f2862.field_1687.method_8320(var9.method_10084()).method_26215()) {
                           continue;
                        }

                        var14 = true;
                     }

                     if (var14) {
                        int var15 = this.f0990 * 3;
                        if (var15 + 3 > this.f6448.length) {
                           return;
                        }

                        this.f6448[var15] = (double)(var2 + var10) + (double)0.5F;
                        this.f6448[var15 + 1] = (double)(var3 + var12) + 0.7;
                        this.f6448[var15 + 2] = (double)(var4 + var11) + (double)0.5F;
                        ++this.f0990;
                     }
                  }
               }
            }
         }

      }
   }

   private int m2586(float var1) {
      if (C0819.m0946()) {
         return C0819.m0511(var1);
      } else {
         String var2 = (String)this.f8094.m1445();
         byte var3 = -1;
         switch (var2.hashCode()) {
            case 2404129:
               if (var2.equals(f4012)) {
                  var3 = 1;
               }
               break;
            case 2688677:
               if (var2.equals(f6244)) {
                  var3 = 0;
               }
               break;
            case 2029746065:
               if (var2.equals(f3486)) {
                  var3 = 2;
               }
         }

         int var10000;
         switch (var3) {
            case 0 -> var10000 = C0067.m0957(-11654, -25267, var1);
            case 1 -> var10000 = C0067.m0957(-2689793, -7352065, var1);
            case 2 -> var10000 = this.f8119.m0222();
            default -> var10000 = C0067.m0957(-852048, -4657075, var1);
         }

         return var10000;
      }
   }

   public void m0925(WorldRenderContext var1, float var2) {
      if (f2862.field_1724 != null && f2862.field_1687 != null) {
         if (this.f3392.m0946() && !m1451()) {
            if (!this.f6100.isEmpty()) {
               this.f6100.clear();
            }

         } else {
            this.m1117(this.f6947.m1886());
            double var3 = C0705.m1166();
            float var5 = Math.min(0.1F, C0705.m0619());
            double var6 = 0.9 * (double)this.f8014.m2298() * (double)var5;

            for(int var8 = 0; var8 < this.f0990; ++var8) {
               if (this.f3536.nextDouble() < var6 && this.f6100.size() < Math.min(400, C0834.m2285())) {
                  this.m1481(this.f6448[var8 * 3], this.f6448[var8 * 3 + 1], this.f6448[var8 * 3 + 2]);
               }
            }

            Iterator var14 = this.f6100.iterator();

            while(var14.hasNext()) {
               com_sakura_ROOT.modules.C0283 var9 = (com_sakura_ROOT.modules.C0283)var14.next();
               if (!var9.m0657(var5, -0.05F, false)) {
                  var14.remove();
               } else {
                  var9.f5211 += Math.sin(var3 * 0.9 + (double)var9.Xh7Zp9QvhjFfArG9 * (double)7.0F) * (double)var5 * 0.35;
                  var9.f4740 += Math.cos(var3 * 0.7 + (double)var9.Xh7Zp9QvhjFfArG9 * (double)9.0F) * (double)var5 * 0.35;
                  var9.f0528 += Math.sin(var3 * 1.3 + (double)var9.Xh7Zp9QvhjFfArG9 * (double)5.0F) * (double)var5 * 0.15;
                  float var10 = (float)Math.hypot(var9.f5211, var9.f4740);
                  if (var10 > 0.6F) {
                     var9.f5211 *= (double)(0.6F / var10);
                     var9.f4740 *= (double)(0.6F / var10);
                  }

                  float var11 = var9.m2568() * 0.9F;
                  float var12 = 1.0F;
                  if (this.f5668.m0946()) {
                     float var13 = (float)Math.sin((double)(var9.f1581 * var9.i8HTNGPCkJzNtBYx92shm + var9.Xh7Zp9QvhjFfArG9 * 6.28F));
                     var12 = 0.15F + 0.85F * var13 * var13;
                  }

                  float var15 = 0.8F + 0.2F * (float)Math.sin((double)var9.f1581 * (double)17.0F + (double)var9.Xh7Zp9QvhjFfArG9 * (double)40.0F);
                  if (this.f3658.m0946()) {
                     C0327.m1911(C0760.a, var9.f2710, var9.f1535, var9.f4039, var9.f8113 * 1.6F, 0.0F, C0067.m0399(var9.H9xDJVqxomAZTvQs, var11 * 0.45F * var12 * var15), true);
                  }

                  C0327.m1911(C0760.b, var9.f2710, var9.f1535, var9.f4039, var9.f8113 * 0.45F, 0.0F, C0067.m0399(C0067.m0957(var9.H9xDJVqxomAZTvQs, -1, 0.35F), var11 * var12 * var15), true);
               }
            }

         }
      }
   }

   private void m1481(double var1, double var3, double var5) {
      com_sakura_ROOT.modules.C0283 var7 = new com_sakura_ROOT.modules.C0283();
      var7.f2710 = var1 + (this.f3536.nextDouble() - (double)0.5F) * (double)2.0F;
      var7.f1535 = var3 + this.f3536.nextDouble() * 1.6;
      var7.f4039 = var5 + (this.f3536.nextDouble() - (double)0.5F) * (double)2.0F;
      var7.f5211 = (this.f3536.nextDouble() - (double)0.5F) * 0.3;
      var7.f0528 = (this.f3536.nextDouble() - (double)0.5F) * 0.15;
      var7.f4740 = (this.f3536.nextDouble() - (double)0.5F) * 0.3;
      var7.f3370 = this.f6406.m2298() * (0.7F + this.f3536.nextFloat() * 0.6F);
      var7.f8113 = (0.05F + this.f3536.nextFloat() * 0.05F) * this.f6829.m2298();
      var7.Xh7Zp9QvhjFfArG9 = this.f3536.nextFloat();
      var7.i8HTNGPCkJzNtBYx92shm = 1.5F + this.f3536.nextFloat() * 2.5F;
      var7.f4949 = this.f3536.nextFloat();
      var7.H9xDJVqxomAZTvQs = this.m2586(this.f3536.nextFloat());
      this.f6100.add(var7);
   }

   static {
      f4604 = f8210[0];
      f4083 = f8210[1];
      f0204 = f8210[2];
      f8320 = f8210[3];
      f0133 = f8210[4];
      f6266 = f8210[5];
      f8100 = f8210[6];
      f0846 = f8210[7];
      f3120 = f8210[8];
      SXFFVcNLXpfoGoktXYRtmdGK = f8210[9];
      f6619 = f8210[10];
      f3058 = f8210[11];
      f6714 = f8210[12];
      f2537 = f8210[13];
      f3601 = f8210[14];
      f3467 = f8210[15];
      f1114 = f8210[16];
      f2697 = new String[]{f4604, f4083, f0204, f8320, f0133, f6266, f8100, f0846, f3120, SXFFVcNLXpfoGoktXYRtmdGK, f6619, f3058, f6714, f2537, f3601, f3467, f1114};
      f2665 = f2697[0];
      f2680 = f2697[1];
      f6880 = f2697[2];
      f0931 = f2697[3];
      f4320 = f2697[4];
      f3891 = f2697[5];
      f1100 = f2697[6];
      f7683 = f2697[7];
      f3584 = f2697[8];
      f7102 = f2697[9];
      f6594 = f2697[10];
      f7380 = f2697[11];
      f1458 = f2697[12];
      f6244 = f2697[13];
      f4012 = f2697[14];
      f3486 = f2697[15];
      f2431 = f2697[16];
   }

   // $FF: synthetic method
   private static int m1873(int var0) {
      return var0 ^ -998433340;
   }

   // $FF: synthetic method
   private static int m0613(int var0) {
      return var0 ^ -1887173526;
   }

   // $FF: synthetic method
   private static int m0560(int var0) {
      return var0 ^ -1372550737;
   }
}
