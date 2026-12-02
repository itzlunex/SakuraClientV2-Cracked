package com.sakura.modules;

import com.sakura.worldutil.C0039;
import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0138;
import com.sakura.internal.C0930;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.events.Events;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import com.sakura.shaders.C1039;
import java.util.Locale;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_332;
import net.minecraft.class_640;
import net.minecraft.class_742;

public class C0260 extends C0745 {
   private final C0365 f2619;
   private final C0365 f7059;
   private final C0365 f7742;
   private final C0365 f2762;
   private final C0918 f3585;
   private final C0918 f6063;
   private final C0138 f5466;
   private final C0138 f1959;
   private final C0138 f5590;
   private class_1309 f1965;
   // $FF: synthetic field
   private static final String[] f3944;
   // $FF: synthetic field
   private static final String f2298;
   // $FF: synthetic field
   private static final String f2532;
   // $FF: synthetic field
   private static final String f0174;
   // $FF: synthetic field
   private static final String f1012;
   // $FF: synthetic field
   private static final String f4923;
   // $FF: synthetic field
   private static final String f5873;
   // $FF: synthetic field
   private static final String f2630;
   // $FF: synthetic field
   private static final String f7158;
   // $FF: synthetic field
   private static final String f4796;
   // $FF: synthetic field
   private static final String f8191;
   // $FF: synthetic field
   private static final String f3260;
   // $FF: synthetic field
   private static final String f3471;
   // $FF: synthetic field
   private static final int f0080 = 1643833670;
   // $FF: synthetic field
   private static final String[] f1794 = C0930.m1968("OYDRNPvQZy8Qw1y/EJapeaiz+RR/ed7q1FXf4QCVcF+UqKxoASxzbVw6nPCi1tcpMrCFx9LJawR7zp0eUESr5nb5UCzI+WOj9A5JyOoeqkffbxBJhJLPAuMunduxsEhDfTVpdYwztW42wEph969ggGhWaFCIbE3eLnYn/+7EvQ8QgVXHQQSJE1jaBq1OoQXbUTsWaOsg6cA0K/STUDVOruYxpSiohwAaGrMKtnIbb+ebqidnJK6okGD0f2iuNouCXwSuUM6MhWkbbacLZKoBm9StBDMPxSzsFt4veugOqpiJG/ASMVQWg6VelvBoqIH2S323MJfgP63OXuCnd4ZK0ppIK3l9YotFc2IlgsSb8Yozyz/SMgKMgDXFgk9KjN5mvVufQmPg7fEaMuhsR27yp4X+wnAaxxQZiucFxVetbIisSaDf52edrG/f8Z5TN37vqB5YY8RFD6LaQA==");
   // $FF: synthetic field
   private static final String f6165;
   // $FF: synthetic field
   private static final String f5582;
   // $FF: synthetic field
   private static final String DHUBNmvCEkof;
   // $FF: synthetic field
   private static final String f0728;
   // $FF: synthetic field
   private static final String f2567;
   // $FF: synthetic field
   private static final String f7961;
   // $FF: synthetic field
   private static final String f2006;
   // $FF: synthetic field
   private static final String f7108;
   // $FF: synthetic field
   private static final String f5797;
   // $FF: synthetic field
   private static final String f7451;
   // $FF: synthetic field
   private static final String f7330;
   // $FF: synthetic field
   private static final String f6440;

   public C0260() {
      super(f2298, f2532, C0574.q, 0.5F, 0.68F);
      this.f2619 = (C0365)this.m1867(new C0365(f0174, true));
      this.f7059 = (C0365)this.m1867(new C0365(f1012, true));
      this.f7742 = (C0365)this.m1867(new C0365(f4923, true));
      this.f2762 = (C0365)this.m1867(new C0365(f5873, false));
      this.f3585 = (C0918)this.m1867(new C0918(f2630, (double)3.5F, (double)1.0F, (double)10.0F, (double)0.5F, f7158));
      this.f6063 = (C0918)this.m1867(new C0918(f4796, (double)48.0F, (double)8.0F, (double)96.0F, (double)1.0F));
      this.f5466 = new C0138(0.0F, 10.0F);
      this.f1959 = new C0138(1.0F, 8.0F);
      this.f5590 = new C0138(1.0F, 2.5F);
   }

   protected void m1208(class_332 var1, float var2, boolean var3) {
      Object var4 = C0039.m0145(true, (long)(this.f3585.m2298() * 1000.0F), this.f2762.m0946(), (double)this.f6063.m2298());
      if (var4 == null && var3) {
         var4 = f2862.field_1724;
      }

      if (var4 != null) {
         if (var4 != this.f1965) {
            this.f1959.m1337(((class_1309)var4).method_6032() / Math.max(1.0F, ((class_1309)var4).method_6063()));
            this.f5590.m1337(this.f1959.m2568());
         }

         this.f1965 = (class_1309)var4;
      }

      float var5 = this.f5466.m0264(var4 != null ? 1.0F : 0.0F);
      this.f4265 = 132.0F;
      this.f2740 = 48.0F;
      if (this.f1965 != null && !(var5 < 0.01F)) {
         class_1309 var6 = this.f1965;
         float var7 = this.f4265;
         float var8 = this.f2740;
         var1.method_51448().pushMatrix();
         float var9 = 0.85F + 0.15F * C0138.m0834(var5);
         var1.method_51448().translate(var7 / 2.0F, var8 / 2.0F);
         var1.method_51448().scale(var9, var9);
         var1.method_51448().translate(-var7 / 2.0F, -var8 / 2.0F);
         C1039.f0049 = var5 * this.m1293();
         m1758(var1, 0.0F, 0.0F, var7, var8);
         float var10 = var6.field_6235 > 0 ? (float)var6.field_6235 / 10.0F : 0.0F;
         float var11 = var6.method_6032();
         float var12 = Math.max(1.0F, var6.method_6063());
         float var13 = Math.max(0.0F, Math.min(1.0F, var11 / var12));
         float var14 = this.f1959.m0264(var13);
         float var15 = this.f5590.m0264(var13);
         float var16 = 30.0F;
         float var17 = 7.0F;
         float var18 = 7.0F;
         float var19 = var10 > 0.0F ? (float)Math.sin((double)(var10 * 30.0F)) * var10 * 1.2F : 0.0F;
         if (var6 instanceof class_742) {
            class_742 var20 = (class_742)var6;
            C1039.m0271(var1, var20.method_52814(), var17 + var19, var18, var16);
         } else {
            C1039.m2876(var1, var17, var18, var16, var16, 6.0F, -14540249);
            C1039.m3243(var1, C0574.t, var17 + 7.0F, var18 + 7.0F, 16.0F, -5855570);
         }

         if (var10 > 0.0F) {
            C1039.m2876(var1, var17 + var19, var18, var16, var16, 3.0F, C0067.m2644(16724032, (int)(120.0F * var10)));
            if (this.f7059.m0946()) {
               C1039.m1718(var1, C0760.a, var17 - 8.0F, var18 - 8.0F, var16 + 16.0F, C0067.m2644(16724821, (int)(150.0F * var10)), true);
            }
         }

         float var37 = var17 + var16 + 7.0F;
         C1039.m3188(var1, C1039.m2984(var6.method_5477().getString(), var7 - var37 - 32.0F, 8.0F, true), var37, 6.5F, 8.0F, -1, true);
         String var21 = String.format(Locale.ROOT, f8191, var11 + var6.method_6067());
         float var22 = C1039.m2190(var21, 7.0F, true);
         C1039.m3243(var1, C0574.q, var7 - 9.0F - var22 - 9.0F, 8.0F, 7.0F, -42386);
         C1039.m3188(var1, var21, var7 - 7.0F - var22, 7.0F, 7.0F, -1, true);
         float var24 = 20.0F;
         float var25 = var7 - var37 - 7.0F;
         float var26 = 5.0F;
         C1039.m2876(var1, var37, var24, var25, var26, 2.5F, -14540249);
         C1039.m2876(var1, var37, var24, var25 * Math.max(var15, var14), var26, 2.5F, C0067.m2644(-1, 64));
         int var27 = Events.m1148().m2586(0.0F);
         int var28 = Events.m1148().m2586(0.5F);
         C1039.m1211(var1, var37, var24, Math.max(var26, var25 * var14), var26, 2.5F, var27, var28);
         float var29 = Math.min(1.0F, var6.method_6067() / var12);
         if (var29 > 0.0F) {
            C1039.m2876(var1, var37, var24, Math.max(var26, var25 * var29), var26, 2.5F, -855652022);
         }

         if (this.f7742.m0946() && f2862.field_1724 != null) {
            String var30;
            if (var6 instanceof class_1657 && var6 != f2862.field_1724 && f2862.method_1562() != null) {
               class_640 var31 = f2862.method_1562().method_2871(var6.method_5667());
               int var32 = var31 != null ? var31.method_2959() : 0;
               var30 = String.format(Locale.ROOT, f3260, f2862.field_1724.method_5739(var6), var32);
            } else {
               var30 = String.format(Locale.ROOT, f3471, f2862.field_1724.method_5739(var6));
            }

            C1039.m3188(var1, var30, var37, 25.5F, 6.0F, -5855570, false);
         }

         if (this.f2619.m0946()) {
            float var38 = var37;
            float var39 = 32.0F;

            for(class_1304 var35 : new class_1304[]{class_1304.field_6173, class_1304.field_6171, class_1304.field_6169, class_1304.field_6174, class_1304.field_6172, class_1304.field_6166}) {
               class_1799 var36 = var6.method_6118(var35);
               C1039.m2876(var1, var38, var39, 13.0F, 13.0F, 3.0F, 352321535);
               if (!var36.method_7960()) {
                  C1039.m0331(var1, var36, var38 + 1.0F, var39 + 1.0F, 11.0F, false);
               }

               var38 += 15.0F;
            }
         }

         C1039.f0049 = 1.0F;
         var1.method_51448().popMatrix();
      }
   }

   static {
      f6165 = f1794[0];
      f5582 = f1794[1];
      DHUBNmvCEkof = f1794[2];
      f0728 = f1794[3];
      f2567 = f1794[4];
      f7961 = f1794[5];
      f2006 = f1794[6];
      f7108 = f1794[7];
      f5797 = f1794[8];
      f7451 = f1794[9];
      f7330 = f1794[10];
      f6440 = f1794[11];
      f3944 = new String[]{f6165, f5582, DHUBNmvCEkof, f0728, f2567, f7961, f2006, f7108, f5797, f7451, f7330, f6440};
      f2298 = f3944[0];
      f2532 = f3944[1];
      f0174 = f3944[2];
      f1012 = f3944[3];
      f4923 = f3944[4];
      f5873 = f3944[5];
      f2630 = f3944[6];
      f7158 = f3944[7];
      f4796 = f3944[8];
      f8191 = f3944[9];
      f3260 = f3944[10];
      f3471 = f3944[11];
   }

   // $FF: synthetic method
   private static int m1407(int var0) {
      return var0 ^ 1816541247;
   }
}
