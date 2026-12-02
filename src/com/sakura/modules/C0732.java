package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0138;
import com.sakura.worldutil.C0705;
import com.sakura.worldutil.C0819;
import com.sakura.internal.C0031;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.events.Events;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_2338;
import net.minecraft.class_2350;

public class C0732 extends C0996 {
   private final C1004 f5219;
   private final C0918 f0813;
   private final C0918 f1746;
   private final C0918 f4252;
   private final C0918 f2418;
   private final C0918 f6515;
   private final C0365 f8142;
   private final C0365 f0112;
   private final C0365 f2234;
   private final C1004 f1134;
   private final C0702 f0785;
   private final C0702 f2425;
   private static final class_2350[] f7665;
   private int[] f8030;
   private int f6645;
   private int f1664;
   private int f5922;
   private int f0936;
   private int f6916;
   private long f0405;
   private final List f5472;
   private final Random f0340;
   // $FF: synthetic field
   private static final String[] f1386;
   // $FF: synthetic field
   private static final String f2998;
   // $FF: synthetic field
   private static final String f4531;
   // $FF: synthetic field
   private static final String scXGCBeTKCMXKo;
   // $FF: synthetic field
   private static final String f5003;
   // $FF: synthetic field
   private static final String f0165;
   // $FF: synthetic field
   private static final String f8156;
   // $FF: synthetic field
   private static final String f4008;
   // $FF: synthetic field
   private static final String f1909;
   // $FF: synthetic field
   private static final String f2949;
   // $FF: synthetic field
   private static final String f6358;
   // $FF: synthetic field
   private static final String f2309;
   // $FF: synthetic field
   private static final String f7394;
   // $FF: synthetic field
   private static final String f5043;
   // $FF: synthetic field
   private static final String f6802;
   // $FF: synthetic field
   private static final String f0219;
   // $FF: synthetic field
   private static final String f0740;
   // $FF: synthetic field
   private static final String f4199;
   // $FF: synthetic field
   private static final String f4144;
   // $FF: synthetic field
   private static final String f2639;
   // $FF: synthetic field
   private static final String f0498;
   // $FF: synthetic field
   private static final String f0626;
   // $FF: synthetic field
   private static final String f2758;
   // $FF: synthetic field
   private static final String f5241;
   // $FF: synthetic field
   private static final String f2000;
   // $FF: synthetic field
   private static final String f5468;
   // $FF: synthetic field
   private static final String f3653;
   // $FF: synthetic field
   private static final String f1353;
   // $FF: synthetic field
   private static final String f6224;
   // $FF: synthetic field
   private static final int f5000 = 347758945;
   // $FF: synthetic field
   private static final int f4285 = 955798088;
   // $FF: synthetic field
   private static final String[] f4712 = new String[]{"Overgrowth", "Vines, moss and flowers grow around you", "Type", "Mixed", "Vines", "Moss", "Spores", "Flowers", "Fungi", "Radius", "Amount", "Size", "x", "Lifetime", "s", "Grow Time", "Sway", "Glow", "Brighter At Night", "Colors", "Jungle", "Enchanted", "Autumn", "Coral", "Theme", "Custom", "Color", "Accent"};
   // $FF: synthetic field
   private static final String f1980;
   // $FF: synthetic field
   private static final String f2806;
   // $FF: synthetic field
   private static final String f7509;
   // $FF: synthetic field
   private static final String f6405;
   // $FF: synthetic field
   private static final String f1735;
   // $FF: synthetic field
   private static final String f0243;
   // $FF: synthetic field
   private static final String f2211;
   // $FF: synthetic field
   private static final String f3635;
   // $FF: synthetic field
   private static final String f5152;
   // $FF: synthetic field
   private static final String f4303;
   // $FF: synthetic field
   private static final String f6827;
   // $FF: synthetic field
   private static final String f4759;
   // $FF: synthetic field
   private static final String f2183;
   // $FF: synthetic field
   private static final String f0526;
   // $FF: synthetic field
   private static final String f5481;
   // $FF: synthetic field
   private static final String f6698;
   // $FF: synthetic field
   private static final String f5307;
   // $FF: synthetic field
   private static final String f0488;
   // $FF: synthetic field
   private static final String f4514;
   // $FF: synthetic field
   private static final String f0604;
   // $FF: synthetic field
   private static final String f1603;
   // $FF: synthetic field
   private static final String f6964;
   // $FF: synthetic field
   private static final String f2003;
   // $FF: synthetic field
   private static final String f6151;
   // $FF: synthetic field
   private static final String f1786;
   // $FF: synthetic field
   private static final String f0519;
   // $FF: synthetic field
   private static final String f7044;
   // $FF: synthetic field
   private static final String f3245;

   public C0732() {
      super(f2998, f4531, C0418.b, C0574.B);
      this.f5219 = (C1004)this.m1867(new C1004(scXGCBeTKCMXKo, f5003, new String[]{f5003, f0165, f8156, f4008, f1909, f2949}));
      this.f0813 = (C0918)this.m1867(new C0918(f6358, (double)9.0F, (double)4.0F, (double)20.0F, (double)1.0F));
      this.f1746 = (C0918)this.m1867(new C0918(f2309, (double)40.0F, (double)5.0F, (double)160.0F, (double)5.0F));
      this.f4252 = (C0918)this.m1867(new C0918(f7394, (double)1.0F, 0.4, (double)2.5F, 0.05, f5043));
      this.f2418 = (C0918)this.m1867(new C0918(f6802, (double)8.0F, (double)2.0F, (double)30.0F, (double)1.0F, f0219));
      this.f6515 = (C0918)this.m1867(new C0918(f0740, (double)1.0F, 0.2, (double)4.0F, 0.1, f0219));
      this.f8142 = (C0365)this.m1867(new C0365(f4199, true));
      this.f0112 = (C0365)this.m1867(new C0365(f4144, true));
      this.f2234 = (C0365)this.m1867(new C0365(f2639, true));
      this.f1134 = (C1004)this.m1867(new C1004(f0498, f0626, new String[]{f0626, f2758, f5241, f2000, f5468, f3653}));
      this.f0785 = (C0702)this.m1867(new C0702(f1353, -9778354, false));
      this.f2425 = (C0702)this.m1867(new C0702(f6224, -4587654, false));
      this.f8030 = new int[0];
      this.f1664 = Integer.MIN_VALUE;
      this.f0405 = -1L;
      this.f5472 = new ArrayList();
      this.f0340 = new Random();
      this.f0785.m1426(() -> this.f1134.m0707(f3653));
      this.f2425.m1426(() -> this.f1134.m0707(f3653));
   }

   public String m1624() {
      return (String)this.f5219.m1445();
   }

   protected void m0250() {
      this.f1664 = Integer.MIN_VALUE;
      this.f6645 = 0;
      this.f5472.clear();
   }

   private void m1117(int var1) {
      int var2 = f2862.field_1724.method_31477();
      int var3 = f2862.field_1724.method_31478();
      int var4 = f2862.field_1724.method_31479();
      long var5 = f2862.field_1687.method_75260();
      if (var2 != this.f1664 || var3 != this.f5922 || var4 != this.f0936 || var1 != this.f6916 || var5 - this.f0405 >= 20L) {
         this.f1664 = var2;
         this.f5922 = var3;
         this.f0936 = var4;
         this.f6916 = var1;
         this.f0405 = var5;
         short var7 = 4096;
         if (this.f8030.length < var7 * 4) {
            this.f8030 = new int[var7 * 4];
         }

         this.f6645 = 0;
         int var8 = Math.min(var1, 6);
         class_2338.class_2339 var9 = new class_2338.class_2339();
         class_2338.class_2339 var10 = new class_2338.class_2339();

         for(int var11 = -var1; var11 <= var1; ++var11) {
            for(int var12 = -var1; var12 <= var1; ++var12) {
               if (var11 * var11 + var12 * var12 <= var1 * var1) {
                  for(int var13 = -var8; var13 <= var8; ++var13) {
                     var9.method_10103(var2 + var11, var3 + var13, var4 + var12);
                     if (f2862.field_1687.method_8320(var9).method_26216()) {
                        if (f2862.field_1687.method_8320(var10.method_10101(var9).method_10098(class_2350.field_11036)).method_26220(f2862.field_1687, var10).method_1110()) {
                           this.m1097(var11, var13, var12, 0);
                        }

                        if (!f2862.field_1687.method_8320(var10.method_10101(var9).method_10098(class_2350.field_11033)).method_26216()) {
                           this.m1097(var11, var13, var12, 1);
                        }

                        for(int var14 = 0; var14 < 4; ++var14) {
                           class_2350 var15 = f7665[var14];
                           if (!f2862.field_1687.method_8320(var10.method_10101(var9).method_10098(var15)).method_26216()) {
                              this.m1097(var11, var13, var12, 2 + var14);
                           }
                        }

                        if (this.f6645 >= var7 - 6) {
                           return;
                        }
                     }
                  }
               }
            }
         }

      }
   }

   private void m1097(int var1, int var2, int var3, int var4) {
      int var5 = this.f6645 * 4;
      this.f8030[var5] = var1;
      this.f8030[var5 + 1] = var2;
      this.f8030[var5 + 2] = var3;
      this.f8030[var5 + 3] = var4;
      ++this.f6645;
   }

   private int[] m3240() {
      if (C0819.m0946()) {
         return new int[]{C0819.m0511(0.0F), C0819.m0511(0.3F)};
      } else {
         String var1 = (String)this.f1134.m1445();
         byte var2 = -1;
         switch (var1.hashCode()) {
            case -985741672:
               if (var1.equals(f2758)) {
                  var2 = 0;
               }
               break;
            case 65295377:
               if (var1.equals(f2000)) {
                  var2 = 2;
               }
               break;
            case 80774569:
               if (var1.equals(f5468)) {
                  var2 = 3;
               }
               break;
            case 1972518454:
               if (var1.equals(f5241)) {
                  var2 = 1;
               }
               break;
            case 2029746065:
               if (var1.equals(f3653)) {
                  var2 = 4;
               }
         }

         int[] var10000;
         switch (var2) {
            case 0 -> var10000 = new int[]{-11613274, -6525953};
            case 1 -> var10000 = new int[]{-3904982, -14006};
            case 2 -> var10000 = new int[]{-36966, -9443329};
            case 3 -> var10000 = new int[]{Events.m1148().m0222(), Events.m1148().m2937()};
            case 4 -> var10000 = new int[]{this.f0785.m0222(), this.f2425.m0222()};
            default -> var10000 = new int[]{-12605362, -4587654};
         }

         return var10000;
      }
   }

   private int m2938(int var1) {
      if (!this.f5219.m0707(f5003)) {
         String var2 = (String)this.f5219.m1445();
         byte var3 = -1;
         switch (var2.hashCode()) {
            case -1811893810:
               if (var2.equals(f4008)) {
                  var3 = 2;
               }
               break;
            case 2404258:
               if (var2.equals(f8156)) {
                  var3 = 1;
               }
               break;
            case 82659817:
               if (var2.equals(f0165)) {
                  var3 = 0;
               }
               break;
            case 898853208:
               if (var2.equals(f1909)) {
                  var3 = 3;
               }
         }

         byte var4;
         switch (var3) {
            case 0 -> var4 = 0;
            case 1 -> var4 = 1;
            case 2 -> var4 = 2;
            case 3 -> var4 = 3;
            default -> var4 = 4;
         }

         return var4;
      } else {
         int var10000;
         switch (var1) {
            case 0 -> var10000 = this.f0340.nextFloat() < 0.5F ? 3 : 1;
            case 1 -> var10000 = 0;
            default -> var10000 = this.f0340.nextFloat() < 0.5F ? 1 : 2;
         }

         return var10000;
      }
   }

   public void m1252() {
      if (f2862.field_1724 != null && f2862.field_1687 != null) {
         this.m1117(this.f0813.m1886());
         int var1 = Math.min(this.f1746.m1886(), Math.min(200, C0834.m2285() / 2));
         int var2 = 0;

         while(this.f5472.size() < var1 && this.f6645 > 0 && var2 < 20) {
            ++var2;
            int var3 = this.f0340.nextInt(this.f6645) * 4;
            int var4 = this.f8030[var3 + 3];
            int var5 = this.m2938(var4);
            if ((var4 != 1 || var5 == 0) && (var4 != 0 || var5 != 0)) {
               com_sakura_ROOT.modules.C0424 var6 = new com_sakura_ROOT.modules.C0424();
               int[] var7 = this.m3240();
               var6.ruuJ5Ym8hMjG = (double)(this.f1664 + this.f8030[var3]) + (double)0.5F + (this.f0340.nextDouble() - (double)0.5F) * (double)0.5F;
               var6.aRhzmHXXdQ3LmWt99Pz5Gp = (double)(this.f5922 + this.f8030[var3 + 1]) + (var4 == 0 ? (double)1.0F : (var4 == 1 ? (double)0.0F : 0.2 + this.f0340.nextDouble() * 0.6));
               var6.mbiJhHG8mhryAqEMWz = (double)(this.f0936 + this.f8030[var3 + 2]) + (double)0.5F + (this.f0340.nextDouble() - (double)0.5F) * (double)0.5F;
               if (var4 >= 2) {
                  class_2350 var8 = f7665[var4 - 2];
                  var6.ruuJ5Ym8hMjG = (double)(this.f1664 + this.f8030[var3]) + (double)0.5F + (double)var8.method_10148() * 0.55;
                  var6.mbiJhHG8mhryAqEMWz = (double)(this.f0936 + this.f8030[var3 + 2]) + (double)0.5F + (double)var8.method_10165() * 0.55;
               }

               var6.Lsqxdb2owTKSNBECATt = var4;
               var6.woR2efxZJWXqJjMvx7gN3ZA = var5;
               var6.FpY7Tmgt23wRQooWVQyxT = C0705.m1166();
               var6.F5SYCLf5jfydiEev9JDoc = this.f0340.nextFloat() * 6.28F;
               var6.jJWwymwEBrSwacH = 0.7F + this.f0340.nextFloat() * 0.6F;
               var6.C5BzdswSxctL6yViUQ = C0067.m0957(var7[0], var7[1], this.f0340.nextFloat());
               this.f5472.add(var6);
            }
         }

      }
   }

   public void m0925(WorldRenderContext var1, float var2) {
      if (f2862.field_1724 != null) {
         double var3 = C0705.m1166();
         float var5 = this.f2418.m2298();
         float var6 = this.f6515.m2298();
         float var7 = this.f4252.m2298();
         float var8 = 1.0F;
         if (this.f2234.m0946() && f2862.field_1687 != null) {
            long var9 = Math.floorMod(f2862.field_1687.method_8532(), 24000L);
            var8 = var9 > 12600L && var9 < 23400L ? 1.6F : 1.0F;
         }

         Iterator var16 = this.f5472.iterator();

         while(var16.hasNext()) {
            com_sakura_ROOT.modules.C0424 var10 = (com_sakura_ROOT.modules.C0424)var16.next();
            float var11 = (float)(var3 - var10.FpY7Tmgt23wRQooWVQyxT);
            if (var11 > var5) {
               var16.remove();
            } else {
               float var12 = Math.min(1.0F, var11 / var6);
               float var13 = var11 > var5 - 1.0F ? var5 - var11 : 1.0F;
               float var14 = C0138.m0834(var12) * var13 * var7 * var10.jJWwymwEBrSwacH;
               if (!(var14 <= 0.02F)) {
                  float var15 = this.f8142.m0946() ? (float)Math.sin(var3 * 1.4 + (double)var10.F5SYCLf5jfydiEev9JDoc) * 0.12F : 0.0F;
                  this.m0995(var10, var14, var15, var3, var8);
               }
            }
         }

      }
   }

   private void m0995(com_sakura_ROOT.modules.C0424 var1, float var2, float var3, double var4, float var6) {
      int var7 = var1.C5BzdswSxctL6yViUQ;
      int var8 = C0067.m0957(var7, -1, 0.4F);
      switch (var1.woR2efxZJWXqJjMvx7gN3ZA) {
         case 0:
            byte var22 = 8;
            double var26 = 1.2 * (double)var2;
            double[] var30 = new double[var22];
            double[] var13 = new double[var22];
            double[] var34 = new double[var22];
            float[] var15 = new float[var22];
            int[] var36 = new int[var22];

            for(int var17 = 0; var17 < var22; ++var17) {
               double var38 = (double)var17 / (double)(var22 - 1);
               var30[var17] = var1.ruuJ5Ym8hMjG + Math.sin(var4 * 1.2 + (double)var1.F5SYCLf5jfydiEev9JDoc + var38 * (double)3.0F) * 0.08 * var38 * (double)var2;
               var13[var17] = var1.aRhzmHXXdQ3LmWt99Pz5Gp - var38 * var26;
               var34[var17] = var1.mbiJhHG8mhryAqEMWz + Math.cos(var4 * (double)1.0F + (double)var1.F5SYCLf5jfydiEev9JDoc + var38 * (double)3.0F) * 0.08 * var38 * (double)var2;
               var15[var17] = (float)(0.04 * (double)var2 * ((double)1.0F - var38 * 0.4));
               var36[var17] = C0067.m0399(C0067.m0957(var7, -13739484, (float)var38), 0.9F);
            }

            C0327.m2274(var30, var13, var34, var22, var15, var36, C0760.b);

            for(int var37 = 1; var37 < var22; var37 += 2) {
               C0327.m1911(C0760.h, var30[var37], var13[var37], var34[var37], 0.14F * var2, var1.F5SYCLf5jfydiEev9JDoc + (float)var37, C0067.m0399(var8, 0.85F), false);
            }
            break;
         case 1:
         default:
            for(int var23 = 0; var23 < 5; ++var23) {
               double var27 = var1.ruuJ5Ym8hMjG + ((double)m1879(var23, var1) - (double)0.5F) * (double)0.5F * (double)var2;
               double var31 = var1.aRhzmHXXdQ3LmWt99Pz5Gp + ((double)m1879(var23 + 3, var1) - (double)0.5F) * 0.3 * (double)var2;
               double var35 = var1.mbiJhHG8mhryAqEMWz + ((double)m1879(var23 + 7, var1) - (double)0.5F) * (double)0.5F * (double)var2;
               C0327.m1911(var1.Lsqxdb2owTKSNBECATt == 0 ? C0760.h : C0760.a, var27, var31, var35, 0.14F * var2, var1.F5SYCLf5jfydiEev9JDoc + (float)var23, C0067.m0399(C0067.m0957(var7, var8, (float)(var23 % 2)), 0.7F), var1.Lsqxdb2owTKSNBECATt != 0);
            }
            break;
         case 2:
            for(int var21 = 0; var21 < 4; ++var21) {
               double var25 = (double)var1.F5SYCLf5jfydiEev9JDoc + (double)var21 * 1.57 + var4 * 0.6;
               double var29 = 0.15 * (double)var2;
               double var33 = var1.ruuJ5Ym8hMjG + Math.cos(var25) * var29;
               double var16 = var1.aRhzmHXXdQ3LmWt99Pz5Gp + 0.15 * (double)var2 + Math.sin(var4 * (double)1.5F + (double)var21) * 0.1 * (double)var2;
               double var18 = var1.mbiJhHG8mhryAqEMWz + Math.sin(var25) * var29;
               C0327.m1911(C0760.a, var33, var16, var18, 0.16F * var2 * var6, 0.0F, C0067.m0399(var7, 0.5F), true);
               C0327.m1911(C0760.b, var33, var16, var18, 0.06F * var2, 0.0F, C0067.m0399(var8, 0.9F), true);
            }
            break;
         case 3:
            for(int var20 = 0; var20 < 5; ++var20) {
               double var24 = (double)var20 * Math.PI * (double)2.0F / (double)5.0F + (double)var3;
               double var28 = var1.ruuJ5Ym8hMjG + Math.cos(var24) * 0.12 * (double)var2;
               double var32 = var1.mbiJhHG8mhryAqEMWz + Math.sin(var24) * 0.12 * (double)var2;
               C0327.m2879(C0760.h, var28, var1.aRhzmHXXdQ3LmWt99Pz5Gp + 0.02, var32, 0.2F * var2, (float)var24, C0067.m0399(var7, 0.95F), false);
            }

            C0327.m2879(C0760.b, var1.ruuJ5Ym8hMjG, var1.aRhzmHXXdQ3LmWt99Pz5Gp + 0.03, var1.mbiJhHG8mhryAqEMWz, 0.12F * var2, 0.0F, C0067.m0399(var8, 1.0F), true);
            if (this.f0112.m0946()) {
               C0327.m2879(C0760.a, var1.ruuJ5Ym8hMjG, var1.aRhzmHXXdQ3LmWt99Pz5Gp + 0.01, var1.mbiJhHG8mhryAqEMWz, 0.5F * var2 * var6, 0.0F, C0067.m0399(var7, 0.25F * var6), true);
            }
            break;
         case 4:
            for(int var9 = 0; var9 < 3; ++var9) {
               double var10 = var1.ruuJ5Ym8hMjG + ((double)m1879(var9, var1) - (double)0.5F) * 0.3 * (double)var2;
               double var12 = var1.mbiJhHG8mhryAqEMWz + ((double)m1879(var9 + 5, var1) - (double)0.5F) * 0.3 * (double)var2;
               double var14 = (0.2 + (double)m1879(var9 + 9, var1) * 0.2) * (double)var2;
               C0327.m2492(var10, var1.aRhzmHXXdQ3LmWt99Pz5Gp, var12, var10, var1.aRhzmHXXdQ3LmWt99Pz5Gp + var14, var12, (float)(0.03 * (double)var2), C0067.m0399(-1516352, 0.9F));
               C0327.m1911(C0760.e, var10, var1.aRhzmHXXdQ3LmWt99Pz5Gp + var14, var12, 0.18F * var2, 0.0F, C0067.m0399(var7, 0.95F), false);
               if (this.f0112.m0946()) {
                  C0327.m1911(C0760.a, var10, var1.aRhzmHXXdQ3LmWt99Pz5Gp + var14, var12, 0.3F * var2 * var6, 0.0F, C0067.m0399(var7, 0.3F * var6), true);
               }
            }
      }

   }

   private static float m1879(int var0, com_sakura_ROOT.modules.C0424 var1) {
      int var2 = (int)(var1.F5SYCLf5jfydiEev9JDoc * 1000.0F) * 73856093 ^ var0 * 19349663;
      var2 ^= var2 >>> 13;
      var2 *= 1540483477;
      return (float)((var2 ^ var2 >>> 15) & '\uffff') / 65535.0F;
   }

   static {
      f1980 = f4712[0];
      f2806 = f4712[1];
      f7509 = f4712[2];
      f6405 = f4712[3];
      f1735 = f4712[4];
      f0243 = f4712[5];
      f2211 = f4712[6];
      f3635 = f4712[7];
      f5152 = f4712[8];
      f4303 = f4712[9];
      f6827 = f4712[10];
      f4759 = f4712[11];
      f2183 = f4712[12];
      f0526 = f4712[13];
      f5481 = f4712[14];
      f6698 = f4712[15];
      f5307 = f4712[16];
      f0488 = f4712[17];
      f4514 = f4712[18];
      f0604 = f4712[19];
      f1603 = f4712[20];
      f6964 = f4712[21];
      f2003 = f4712[22];
      f6151 = f4712[23];
      f1786 = f4712[24];
      f0519 = f4712[25];
      f7044 = f4712[26];
      f3245 = f4712[27];
      f1386 = new String[]{f1980, f2806, f7509, f6405, f1735, f0243, f2211, f3635, f5152, f4303, f6827, f4759, f2183, f0526, f5481, f6698, f5307, f0488, f4514, f0604, f1603, f6964, f2003, f6151, f1786, f0519, f7044, f3245};
      f2998 = f1386[0];
      f4531 = f1386[1];
      scXGCBeTKCMXKo = f1386[2];
      f5003 = f1386[3];
      f0165 = f1386[4];
      f8156 = f1386[5];
      f4008 = f1386[6];
      f1909 = f1386[7];
      f2949 = f1386[8];
      f6358 = f1386[9];
      f2309 = f1386[10];
      f7394 = f1386[11];
      f5043 = f1386[12];
      f6802 = f1386[13];
      f0219 = f1386[14];
      f0740 = f1386[15];
      f4199 = f1386[16];
      f4144 = f1386[17];
      f2639 = f1386[18];
      f0498 = f1386[19];
      f0626 = f1386[20];
      f2758 = f1386[21];
      f5241 = f1386[22];
      f2000 = f1386[23];
      f5468 = f1386[24];
      f3653 = f1386[25];
      f1353 = f1386[26];
      f6224 = f1386[27];
      f7665 = new class_2350[]{class_2350.field_11043, class_2350.field_11034, class_2350.field_11035, class_2350.field_11039};
   }

   // $FF: synthetic method
   private static int m0532(int var0) {
      return var0 ^ -680344725;
   }

   // $FF: synthetic method
   private static int m2941(int var0) {
      return var0 ^ -449534920;
   }
}
