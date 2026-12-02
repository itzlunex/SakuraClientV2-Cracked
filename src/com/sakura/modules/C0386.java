package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0138;
import com.sakura.worldutil.C0705;
import com.sakura.worldutil.C0819;
import com.sakura.internal.C0751;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.render.C0327;
import com.sakura.render.C0354;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import org.joml.Quaternionf;

public class C0386 extends C0307 {
   public static C0386 f4435;
   private final C1004 f5183;
   private final C0918 f2231;
   private final C0918 f5587;
   private final C0918 f4877;
   private final C0365 f5796;
   private final C0365 f8227;
   private final C0702 f4693;
   private final C0702 f2484;
   private final List f6603;
   private final List f2736;
   private final Random f6161;
   // $FF: synthetic field
   private static final String[] f1175;
   // $FF: synthetic field
   private static final String f6687;
   // $FF: synthetic field
   private static final String f4319;
   // $FF: synthetic field
   private static final String f2031;
   // $FF: synthetic field
   private static final String f5410;
   // $FF: synthetic field
   private static final String f6294;
   // $FF: synthetic field
   private static final String f6899;
   // $FF: synthetic field
   private static final String f3250;
   // $FF: synthetic field
   private static final String f7427;
   // $FF: synthetic field
   private static final String f3775;
   // $FF: synthetic field
   private static final String f7994;
   // $FF: synthetic field
   private static final String f5760;
   // $FF: synthetic field
   private static final String f7660;
   // $FF: synthetic field
   private static final String f4328;
   // $FF: synthetic field
   private static final String f5717;
   // $FF: synthetic field
   private static final String f8495;
   // $FF: synthetic field
   private static final String f1194;
   // $FF: synthetic field
   private static final String f3588;
   // $FF: synthetic field
   private static final int f5925 = 591685420;
   // $FF: synthetic field
   private static final int f6705 = 504330507;
   // $FF: synthetic field
   private static final String[] f5206 = new String[]{"Interact FX", "Flashes and rings when interacting with blocks and containers", "Style", "Ring", "Burst", "Rune", "Ripple", "Cube", "Size", "x", "Duration", "s", "Sparks", "Highlight Containers", "On Block Place", "Color", "Container Color"};
   // $FF: synthetic field
   private static final String f7761;
   // $FF: synthetic field
   private static final String f6015;
   // $FF: synthetic field
   private static final String f2125;
   // $FF: synthetic field
   private static final String f5310;
   // $FF: synthetic field
   private static final String f6931;
   // $FF: synthetic field
   private static final String f5532;
   // $FF: synthetic field
   private static final String f7188;
   // $FF: synthetic field
   private static final String f2408;
   // $FF: synthetic field
   private static final String f1292;
   // $FF: synthetic field
   private static final String f1765;
   // $FF: synthetic field
   private static final String f4522;
   // $FF: synthetic field
   private static final String f8304;
   // $FF: synthetic field
   private static final String f2706;
   // $FF: synthetic field
   private static final String f6010;
   // $FF: synthetic field
   private static final String f4186;
   // $FF: synthetic field
   private static final String f6691;
   // $FF: synthetic field
   private static final String f4849;

   public C0386() {
      super(f6687, f4319, C0418.a, C0574.E);
      this.f5183 = (C1004)this.m1867(new C1004(f2031, f5410, new String[]{f5410, f6294, f6899, f3250, f7427}));
      this.f2231 = (C0918)this.m1867(new C0918(f3775, (double)1.0F, 0.3, (double)3.0F, 0.05, f7994));
      this.f5587 = (C0918)this.m1867(new C0918(f5760, 0.6, 0.2, (double)2.0F, 0.05, f7660));
      this.f4877 = (C0918)this.m1867(new C0918(f4328, (double)10.0F, (double)0.0F, (double)40.0F, (double)1.0F));
      this.f5796 = (C0365)this.m1867(new C0365(f5717, true));
      this.f8227 = (C0365)this.m1867(new C0365(f8495, true));
      this.f4693 = (C0702)this.m1867(new C0702(f1194, -4608513, true));
      this.f2484 = (C0702)this.m1867(new C0702(f3588, -11430, false));
      this.f6603 = new ArrayList();
      this.f2736 = new ArrayList();
      this.f6161 = new Random();
      f4435 = this;
      C0702 var10000 = this.f2484;
      C0365 var10001 = this.f5796;
      Objects.requireNonNull(var10001);
      var10000.m1426(var10001::m0946);
   }

   public String m1624() {
      return (String)this.f5183.m1445();
   }

   protected void m0250() {
      this.f6603.clear();
      this.f2736.clear();
   }

   public static void m3218(class_2338 var0, class_2350 var1, boolean var2, boolean var3) {
      if (f4435 != null && f4435.m1868() && (!var3 || f4435.f8227.m0946())) {
         f4435.m2642(var0, var1, var2);
      }

   }

   private void m2642(class_2338 var1, class_2350 var2, boolean var3) {
      if (f2862.field_1687 != null && f2862.field_1724 != null && !(f2862.field_1724.method_5649((double)var1.method_10263() + (double)0.5F, (double)var1.method_10264() + (double)0.5F, (double)var1.method_10260() + (double)0.5F) > (double)1600.0F)) {
         com_sakura_ROOT.modules.C0743 var4 = new com_sakura_ROOT.modules.C0743();
         class_2350 var5 = var2 == null ? class_2350.field_11036 : var2;
         var4.huNWcL2vaqVzDkAHANuV6b = (double)var5.method_10148();
         var4.B62SwMSs3By9pP4z = (double)var5.method_10164();
         var4.S9k799qa2vDFyv9ni = (double)var5.method_10165();
         var4.xXKT8rpVMyGAZe5CXEg = (double)var1.method_10263() + (double)0.5F + var4.huNWcL2vaqVzDkAHANuV6b * 0.52;
         var4.KENm7vPZ3S8TC = (double)var1.method_10264() + (double)0.5F + var4.B62SwMSs3By9pP4z * 0.52;
         var4.CYPuoNeWXUigc6t = (double)var1.method_10260() + (double)0.5F + var4.S9k799qa2vDFyv9ni * 0.52;
         var4.iZDRnKSkymsTFiA = C0705.m1166();
         var4.fS4WbzUMuQvjGoMpViAHHmi6 = var3 && this.f5796.m0946();
         var4.mQMAV3ecFg7WjabCfsvZB = this.f6161.nextInt(1000);
         this.f6603.add(var4);

         while(this.f6603.size() > 30) {
            this.f6603.remove(0);
         }

         if (var4.fS4WbzUMuQvjGoMpViAHHmi6) {
            this.f2484.m0222();
         } else {
            this.f4693.m0222();
         }

         int var7 = this.f4877.m1886();
         double[] var8 = m0698(var4.huNWcL2vaqVzDkAHANuV6b, var4.B62SwMSs3By9pP4z, var4.S9k799qa2vDFyv9ni);
         double[] var9 = m1282(var4.huNWcL2vaqVzDkAHANuV6b, var4.B62SwMSs3By9pP4z, var4.S9k799qa2vDFyv9ni, var8[0], var8[1], var8[2]);

         for(int var10 = 0; var10 < var7; ++var10) {
            C0241 var11 = new C0241();
            var11.f5660 = C0760.l;
            var11.f2710 = var4.xXKT8rpVMyGAZe5CXEg;
            var11.f1535 = var4.KENm7vPZ3S8TC;
            var11.f4039 = var4.CYPuoNeWXUigc6t;
            double var12 = this.f6161.nextDouble() * Math.PI * (double)2.0F;
            double var14 = ((double)1.5F + this.f6161.nextDouble() * (double)2.0F) * (double)this.f2231.m2298();
            double var16 = Math.cos(var12) * var14;
            double var18 = Math.sin(var12) * var14;
            var11.f5211 = var8[0] * var16 + var9[0] * var18 + var4.huNWcL2vaqVzDkAHANuV6b * (double)1.5F;
            var11.f0528 = var8[1] * var16 + var9[1] * var18 + var4.B62SwMSs3By9pP4z * (double)1.5F + (double)0.5F;
            var11.f4740 = var8[2] * var16 + var9[2] * var18 + var4.S9k799qa2vDFyv9ni * (double)1.5F;
            var11.f3370 = 0.4F + this.f6161.nextFloat() * 0.5F;
            var11.f8113 = (0.1F + this.f6161.nextFloat() * 0.1F) * this.f2231.m2298();
            var11.f0231 = (this.f6161.nextFloat() - 0.5F) * 10.0F;
            var11.f4949 = this.f6161.nextFloat();
            this.f2736.add(var11);
         }

         while(this.f2736.size() > Math.min(300, C0834.m2285())) {
            this.f2736.remove(0);
         }

      }
   }

   public void m0925(WorldRenderContext var1, float var2) {
      double var3 = C0705.m1166();
      float var5 = this.f5587.m2298();
      Iterator var6 = this.f6603.iterator();

      while(var6.hasNext()) {
         com_sakura_ROOT.modules.C0743 var7 = (com_sakura_ROOT.modules.C0743)var6.next();
         float var8 = (float)((var3 - var7.iZDRnKSkymsTFiA) / (double)var5);
         if (var8 >= 1.0F) {
            var6.remove();
         } else {
            int var9 = var7.fS4WbzUMuQvjGoMpViAHHmi6 ? this.f2484.m0222() : (C0819.m0946() ? C0819.m0511((float)var7.mQMAV3ecFg7WjabCfsvZB * 0.01F) : this.f4693.m0222());
            float var10 = 1.0F - var8;
            double[] var11 = m0698(var7.huNWcL2vaqVzDkAHANuV6b, var7.B62SwMSs3By9pP4z, var7.S9k799qa2vDFyv9ni);
            double[] var12 = m1282(var7.huNWcL2vaqVzDkAHANuV6b, var7.B62SwMSs3By9pP4z, var7.S9k799qa2vDFyv9ni, var11[0], var11[1], var11[2]);
            float var13 = this.f2231.m2298() * (var7.fS4WbzUMuQvjGoMpViAHHmi6 ? 1.2F : 1.0F);
            String var14 = (String)this.f5183.m1445();
            byte var15 = -1;
            switch (var14.hashCode()) {
               case -1846959536:
                  if (var14.equals(f3250)) {
                     var15 = 2;
                  }
                  break;
               case 2111573:
                  if (var14.equals(f7427)) {
                     var15 = 3;
                  }
                  break;
               case 2558810:
                  if (var14.equals(f6899)) {
                     var15 = 1;
                  }
                  break;
               case 64551168:
                  if (var14.equals(f6294)) {
                     var15 = 0;
                  }
            }

            switch (var15) {
               case 0:
                  float var33 = (0.1F + C0138.m0862(var8) * 0.6F) * var13;
                  this.m3094(var7, var11, var12, var33, 0.08F * var13, C0067.m0399(C0067.m0957(var9, -1, 0.4F), var10), 20);
                  break;
               case 1:
                  float var32 = var8 * 3.0F;
                  float var36 = 0.35F * var13;
                  this.m3094(var7, var11, var12, var36, 0.04F * var13, C0067.m0399(var9, var10 * 0.8F), 24);

                  for(int var18 = 0; var18 < 6; ++var18) {
                     double var19 = (double)var32 + (double)var18 * Math.PI / (double)3.0F;
                     double var21 = var7.xXKT8rpVMyGAZe5CXEg + (var11[0] * Math.cos(var19) + var12[0] * Math.sin(var19)) * (double)var36;
                     double var23 = var7.KENm7vPZ3S8TC + (var11[1] * Math.cos(var19) + var12[1] * Math.sin(var19)) * (double)var36;
                     double var25 = var7.CYPuoNeWXUigc6t + (var11[2] * Math.cos(var19) + var12[2] * Math.sin(var19)) * (double)var36;
                     C0327.m1911(C0760.n, var21, var23, var25, 0.14F * var13, (float)var19, C0067.m0399(var9, var10), true);
                  }
                  break;
               case 2:
                  for(int var31 = 0; var31 < 3; ++var31) {
                     float var35 = var8 - (float)var31 * 0.18F;
                     if (!(var35 <= 0.0F) && !(var35 >= 1.0F)) {
                        this.m3094(var7, var11, var12, (0.1F + var35 * 0.7F) * var13, 0.05F * var13, C0067.m0399(var9, (1.0F - var35) * 0.8F), 24);
                     }
                  }
                  break;
               case 3:
                  Quaternionf var16 = (new Quaternionf()).rotateY(var8 * 4.0F).rotateX(var8 * 3.0F);
                  float var17 = (0.3F + var8 * 0.3F) * var13;
                  C0327.BNTrkfYYJnCJ(C0354.a, var7.xXKT8rpVMyGAZe5CXEg, var7.KENm7vPZ3S8TC, var7.CYPuoNeWXUigc6t, var17, var16, C0067.m0399(var9, var10 * 0.3F), C0067.m0399(C0067.m0957(var9, -1, 0.5F), var10), 0.02F);
                  break;
               default:
                  float var34 = (0.15F + C0138.m0862(var8) * 0.55F) * var13;
                  C0327.m1911(C0760.a, var7.xXKT8rpVMyGAZe5CXEg, var7.KENm7vPZ3S8TC, var7.CYPuoNeWXUigc6t, var34 * 2.4F, 0.0F, C0067.m0399(var9, var10 * 0.4F), true);
                  this.m3094(var7, var11, var12, var34, 0.05F * var13, C0067.m0399(var9, var10 * 0.7F), 28);
                  this.m3094(var7, var11, var12, var34, 0.015F * var13, C0067.m0399(C0067.m0957(var9, -1, 0.6F), var10), 28);
            }
         }
      }

      float var27 = C0705.m0619();
      Iterator var28 = this.f2736.iterator();

      while(var28.hasNext()) {
         C0241 var29 = (C0241)var28.next();
         if (!var29.m0657(var27, 5.0F, false)) {
            var28.remove();
         } else {
            int var30 = C0067.m0957(this.f4693.m0222(), -1, 0.4F);
            C0327.m1911(var29.f5660, var29.f2710, var29.f1535, var29.f4039, var29.f8113, var29.f6615, C0067.m0399(var30, var29.m2568()), true);
         }
      }

   }

   private void m3094(com_sakura_ROOT.modules.C0743 var1, double[] var2, double[] var3, float var4, float var5, int var6, int var7) {
      double[] var8 = new double[var7 + 1];
      double[] var9 = new double[var7 + 1];
      double[] var10 = new double[var7 + 1];
      float[] var11 = new float[var7 + 1];
      int[] var12 = new int[var7 + 1];

      for(int var13 = 0; var13 <= var7; ++var13) {
         double var14 = (double)var13 * Math.PI * (double)2.0F / (double)var7;
         double var16 = Math.cos(var14) * (double)var4;
         double var18 = Math.sin(var14) * (double)var4;
         var8[var13] = var1.xXKT8rpVMyGAZe5CXEg + var2[0] * var16 + var3[0] * var18;
         var9[var13] = var1.KENm7vPZ3S8TC + var2[1] * var16 + var3[1] * var18;
         var10[var13] = var1.CYPuoNeWXUigc6t + var2[2] * var16 + var3[2] * var18;
         var11[var13] = var5;
         var12[var13] = var6;
      }

      C0327.m2274(var8, var9, var10, var7 + 1, var11, var12, C0760.a);
   }

   private static double[] m0698(double var0, double var2, double var4) {
      if (Math.abs(var2) > 0.9) {
         return new double[]{(double)1.0F, (double)0.0F, (double)0.0F};
      } else {
         double var6 = Math.hypot(var4, var0);
         return new double[]{-var4 / var6, (double)0.0F, var0 / var6};
      }
   }

   private static double[] m1282(double var0, double var2, double var4, double var6, double var8, double var10) {
      return new double[]{var2 * var10 - var4 * var8, var4 * var6 - var0 * var10, var0 * var8 - var2 * var6};
   }

   static {
      f7761 = f5206[0];
      f6015 = f5206[1];
      f2125 = f5206[2];
      f5310 = f5206[3];
      f6931 = f5206[4];
      f5532 = f5206[5];
      f7188 = f5206[6];
      f2408 = f5206[7];
      f1292 = f5206[8];
      f1765 = f5206[9];
      f4522 = f5206[10];
      f8304 = f5206[11];
      f2706 = f5206[12];
      f6010 = f5206[13];
      f4186 = f5206[14];
      f6691 = f5206[15];
      f4849 = f5206[16];
      f1175 = new String[]{f7761, f6015, f2125, f5310, f6931, f5532, f7188, f2408, f1292, f1765, f4522, f8304, f2706, f6010, f4186, f6691, f4849};
      f6687 = f1175[0];
      f4319 = f1175[1];
      f2031 = f1175[2];
      f5410 = f1175[3];
      f6294 = f1175[4];
      f6899 = f1175[5];
      f3250 = f1175[6];
      f7427 = f1175[7];
      f3775 = f1175[8];
      f7994 = f1175[9];
      f5760 = f1175[10];
      f7660 = f1175[11];
      f4328 = f1175[12];
      f5717 = f1175[13];
      f8495 = f1175[14];
      f1194 = f1175[15];
      f3588 = f1175[16];
   }

   // $FF: synthetic method
   private static int m1677(int var0) {
      return var0 ^ 735327657;
   }

   // $FF: synthetic method
   private static int m0419(int var0) {
      return var0 ^ -1318183188;
   }
}
