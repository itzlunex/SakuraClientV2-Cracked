package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0138;
import com.sakura.worldutil.C0705;
import com.sakura.worldutil.C0819;
import com.sakura.internal.C0795;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.events.Events;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.Objects;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_243;
import org.joml.Vector4f;

public class C0773 extends C0002 {
   public static C0773 f8179;
   private final C1004 f3456;
   private final C0702 f7808;
   private final C0702 f5100;
   private final C0365 f5508;
   private final C0918 f5128;
   private final C0918 f7773;
   private final C0365 f5197;
   private final C0365 f3569;
   private final C0365 f7247;
   private final C0365 f2187;
   private final C0365 f0882;
   private final C0365 f3690;
   private final C1004 f6960;
   private final C0138 f6093;
   private float[] f8394;
   private float[] f2901;
   private float[] f0706;
   private int[] f8462;
   private int f4680;
   private boolean f7119;
   private int f3994;
   private float f4507;
   private static final float[][] f6371;
   private static final float[] f4445;
   private static final float[] f1023;
   private static final float[] f4385;
   // $FF: synthetic field
   private static final String[] f5349;
   // $FF: synthetic field
   private static final String f1084;
   // $FF: synthetic field
   private static final String f3613;
   // $FF: synthetic field
   private static final String f3893;
   // $FF: synthetic field
   private static final String f3207;
   // $FF: synthetic field
   private static final String f4939;
   // $FF: synthetic field
   private static final String WVnmfsisxiMFUTzYVQUoL;
   // $FF: synthetic field
   private static final String f4072;
   // $FF: synthetic field
   private static final String TPvkJLKDZTWjLF;
   // $FF: synthetic field
   private static final String f5899;
   // $FF: synthetic field
   private static final String f3552;
   // $FF: synthetic field
   private static final String f8349;
   // $FF: synthetic field
   private static final String f8400;
   // $FF: synthetic field
   private static final String f0443;
   // $FF: synthetic field
   private static final String f0662;
   // $FF: synthetic field
   private static final String f3574;
   // $FF: synthetic field
   private static final String f8150;
   // $FF: synthetic field
   private static final String f2385;
   // $FF: synthetic field
   private static final String f3005;
   // $FF: synthetic field
   private static final String f6021;
   // $FF: synthetic field
   private static final String f7033;
   // $FF: synthetic field
   private static final String f3371;
   // $FF: synthetic field
   private static final String f7189;
   // $FF: synthetic field
   private static final String f8467;
   // $FF: synthetic field
   private static final String f1346;
   // $FF: synthetic field
   private static final int f5407 = 927346634;
   // $FF: synthetic field
   private static final int f7777 = 537617984;
   // $FF: synthetic field
   private static final String[] f5166 = C0795.m1360("IVoQKa8uUuxHhKAcu2u6SKIxQNrHcXWrNXa3sXDd3GoxWg68WBVUZp6ZHL2L0lEesT2k0UTy0953Df1KozLqDYU+XIRkTa5yhiClcerczhr9MDV7zVyud6CecBmbV3CtrvmVqtzQZAMwI/XGmW1TqQSKY3rqPkxmmBSy7QRG/wBducgbaODI6VfbEhOb95mxVA0EMKH1puYKTaTob5+fAC5OLG31i2We/mErxq2Uw2rCRgVDCdT2bGC7W0drz1ynC6UVg5tGel3Y3hipZDODiEyORNcQVRPOsC3BCDXS1xmFlRsI14rbyovd0E0QWE9sMC6Qd1gCxa020A7kXNc0Tc3Qc+gZzjyiEQO0LPAsC9TIqalBM+pVOOZzM5GmUuUu+oyQIIxYDPjMEu1nqEOmvc9LiqQXdYdQZTffU6OEHLIZgdw4vaUbvVxF/vLtI9iyJRxwlKqqgmXhXk384WINz3UvNJtX/knH7NGYRw/VPlGeEKK/EgN9AjKGj0V98sO3gosN5U70YLNd/BzJ/kDzdvctj8c+22gFxQ0BSvONGTT9pDx4TIqvbHra3btgzndOdqXPT6ZjIIZwbz+JDunQwt6lwvTDU2VHAEHres6P9EYHpQkeQVqiRClglMy4G4UP89ja2PSSPLG9R8NQxsLkzkjYQbombVgzxWqby0oidul0k+avdfWZDe0oNFTpictguSzjB+h6IsIVB21xO+0IGg9sELxcTu7Y0k2Yd5jaAP0VBRGyG6igXHo1f1GKqgfDP8g=");
   // $FF: synthetic field
   private static final String f1492;
   // $FF: synthetic field
   private static final String f7248;
   // $FF: synthetic field
   private static final String f0237;
   // $FF: synthetic field
   private static final String f1310;
   // $FF: synthetic field
   private static final String f6028;
   // $FF: synthetic field
   private static final String f8106;
   // $FF: synthetic field
   private static final String f3390;
   // $FF: synthetic field
   private static final String f0602;
   // $FF: synthetic field
   private static final String f4246;
   // $FF: synthetic field
   private static final String f1642;
   // $FF: synthetic field
   private static final String f3494;
   // $FF: synthetic field
   private static final String f6824;
   // $FF: synthetic field
   private static final String f7161;
   // $FF: synthetic field
   private static final String f4927;
   // $FF: synthetic field
   private static final String f2679;
   // $FF: synthetic field
   private static final String f1620;
   // $FF: synthetic field
   private static final String f7846;
   // $FF: synthetic field
   private static final String f8214;
   // $FF: synthetic field
   private static final String f4059;
   // $FF: synthetic field
   private static final String f1814;
   // $FF: synthetic field
   private static final String f5484;
   // $FF: synthetic field
   private static final String f6600;
   // $FF: synthetic field
   private static final String f1947;
   // $FF: synthetic field
   private static final String f2204;

   public C0773() {
      super(f1084, f3613, C0418.b, C0574.B);
      this.f3456 = (C1004)this.m1867(new C1004(f3893, f3207, new String[]{f3207, f4939, WVnmfsisxiMFUTzYVQUoL, f4072, TPvkJLKDZTWjLF, f5899}));
      this.f7808 = (C0702)this.m1867(new C0702(f3552, -16120288, false));
      this.f5100 = (C0702)this.m1867(new C0702(f8349, -10868102, false));
      this.f5508 = (C0365)this.m1867(new C0365(f8400, true));
      this.f5128 = (C0918)this.m1867(new C0918(f0443, (double)800.0F, (double)50.0F, (double)2500.0F, (double)50.0F));
      this.f7773 = (C0918)this.m1867(new C0918(f0662, (double)1.0F, 0.3, (double)3.0F, 0.05, f3574));
      this.f5197 = (C0365)this.m1867(new C0365(f8150, true));
      this.f3569 = (C0365)this.m1867(new C0365(f2385, true));
      this.f7247 = (C0365)this.m1867(new C0365(f3005, true));
      this.f2187 = (C0365)this.m1867(new C0365(f6021, true));
      this.f0882 = (C0365)this.m1867(new C0365(f7033, true));
      this.f3690 = (C0365)this.m1867(new C0365(f3371, true));
      this.f6960 = (C1004)this.m1867(new C1004(f7189, f8467, new String[]{f8467, f1346}));
      this.f6093 = new C0138(1.0F, 1.5F);
      this.f8394 = new float[0];
      this.f2901 = new float[0];
      this.f0706 = new float[0];
      this.f8462 = new int[0];
      this.f4680 = -1;
      this.f3994 = -12969378;
      f8179 = this;
      this.f7808.m1426(() -> this.f3456.m0707(f5899));
      this.f5100.m1426(() -> this.f3456.m0707(f5899));
      C0918 var10000 = this.f5128;
      C0365 var10001 = this.f5508;
      Objects.requireNonNull(var10001);
      var10000.m1426(var10001::m0946);
      var10000 = this.f7773;
      var10001 = this.f5508;
      Objects.requireNonNull(var10001);
      var10000.m1426(var10001::m0946);
      C0365 var2 = this.f5197;
      var10001 = this.f5508;
      Objects.requireNonNull(var10001);
      var2.m1426(var10001::m0946);
      var2 = this.f3569;
      var10001 = this.f5508;
      Objects.requireNonNull(var10001);
      var2.m1426(var10001::m0946);
   }

   public String m1624() {
      return (String)this.f3456.m1445();
   }

   private static float[] m2911(float... var0) {
      float var1 = (float)Math.sqrt((double)(var0[0] * var0[0] + var0[1] * var0[1] + var0[2] * var0[2]));
      return new float[]{var0[0] / var1, var0[1] / var1, var0[2] / var1};
   }

   private static float[] m1669(float[] var0, float[] var1) {
      return new float[]{var0[1] * var1[2] - var0[2] * var1[1], var0[2] * var1[0] - var0[0] * var1[2], var0[0] * var1[1] - var0[1] * var1[0]};
   }

   private void m0371(int var1, boolean var2) {
      Random var3 = new Random(24301L);
      this.f8394 = new float[var1 * 3];
      this.f2901 = new float[var1];
      this.f0706 = new float[var1];
      this.f8462 = new int[var1];

      for(int var4 = 0; var4 < var1; ++var4) {
         float var5;
         float var6;
         float var7;
         if (var2 && var4 % 5 < 2) {
            double var16 = var3.nextDouble() * Math.PI * (double)2.0F;
            double var18 = var3.nextGaussian() * 0.07;
            var5 = (float)((double)f1023[0] * Math.cos(var16) + (double)f4385[0] * Math.sin(var16) + (double)f4445[0] * var18);
            var6 = (float)((double)f1023[1] * Math.cos(var16) + (double)f4385[1] * Math.sin(var16) + (double)f4445[1] * var18);
            var7 = (float)((double)f1023[2] * Math.cos(var16) + (double)f4385[2] * Math.sin(var16) + (double)f4445[2] * var18);
            float var12 = (float)Math.sqrt((double)(var5 * var5 + var6 * var6 + var7 * var7));
            var5 /= var12;
            var6 /= var12;
            var7 /= var12;
         } else {
            var6 = var3.nextFloat() * 2.0F - 1.0F;
            double var8 = var3.nextDouble() * Math.PI * (double)2.0F;
            float var10 = (float)Math.sqrt((double)(1.0F - var6 * var6));
            var5 = (float)Math.cos(var8) * var10;
            var7 = (float)Math.sin(var8) * var10;
         }

         this.f8394[var4 * 3] = var5;
         this.f8394[var4 * 3 + 1] = var6;
         this.f8394[var4 * 3 + 2] = var7;
         float var17 = var3.nextFloat();
         this.f2901[var4] = var17 < 0.04F ? 1.8F + var3.nextFloat() * 0.9F : 0.55F + var3.nextFloat() * 0.55F;
         this.f0706[var4] = var3.nextFloat() * 6.28F;
         float var9 = var3.nextFloat();
         this.f8462[var4] = var9 < 0.7F ? -1 : (var9 < 0.85F ? -4664065 : -7504);
      }

      this.f4680 = var1;
      this.f7119 = var2;
   }

   private int[] m3240() {
      if (C0819.m0946()) {
         return new int[]{C0067.m2333(C0819.m0511(0.0F), 0.85F), C0067.m2333(C0819.m0511(0.0F), 0.3F), C0067.m2333(C0819.m0511(0.35F), 0.65F), C0067.m2333(C0819.m0511(0.6F), 0.88F)};
      } else {
         String var1 = (String)this.f3456.m1445();
         byte var2 = -1;
         switch (var1.hashCode()) {
            case -1911512999:
               if (var1.equals(f4072)) {
                  var2 = 2;
               }
               break;
            case -1807305034:
               if (var1.equals(f4939)) {
                  var2 = 0;
               }
               break;
            case -1104543772:
               if (var1.equals(WVnmfsisxiMFUTzYVQUoL)) {
                  var2 = 1;
               }
               break;
            case 80774569:
               if (var1.equals(TPvkJLKDZTWjLF)) {
                  var2 = 3;
               }
               break;
            case 2029746065:
               if (var1.equals(f5899)) {
                  var2 = 4;
               }
         }

         int[] var10000;
         switch (var2) {
            case 0:
               var10000 = new int[]{-14019552, -30116, -11916690, -15461830};
               break;
            case 1:
               var10000 = new int[]{-16645110, -15851972, -16512484, -16711160};
               break;
            case 2:
               var10000 = new int[]{-7701848, -14108, -5785345, -9532161};
               break;
            case 3:
               int var5 = Events.m1148().m0222();
               int var6 = Events.m1148().m2937();
               var10000 = new int[]{C0067.m2333(var5, 0.85F), C0067.m2333(var5, 0.35F), C0067.m2333(var6, 0.7F), C0067.m2333(var6, 0.9F)};
               break;
            case 4:
               int var3 = this.f7808.m0222();
               int var4 = this.f5100.m0222();
               var10000 = new int[]{C0067.m2333(var4, 0.7F), var4, C0067.m0957(var3, var4, 0.35F), var3};
               break;
            default:
               var10000 = new int[]{-16317169, -12969378, -15923162, -16514292};
         }

         return var10000;
      }
   }

   private int[] m3341() {
      if (C0819.m0946()) {
         return new int[]{C0819.m0511(0.0F), C0819.m0511(0.4F), C0819.m0511(0.8F)};
      } else {
         String var1 = (String)this.f3456.m1445();
         byte var2 = -1;
         switch (var1.hashCode()) {
            case -1911512999:
               if (var1.equals(f4072)) {
                  var2 = 2;
               }
               break;
            case -1807305034:
               if (var1.equals(f4939)) {
                  var2 = 0;
               }
               break;
            case -1104543772:
               if (var1.equals(WVnmfsisxiMFUTzYVQUoL)) {
                  var2 = 1;
               }
               break;
            case 80774569:
               if (var1.equals(TPvkJLKDZTWjLF)) {
                  var2 = 3;
               }
               break;
            case 2029746065:
               if (var1.equals(f5899)) {
                  var2 = 4;
               }
         }

         int[] var10000;
         switch (var2) {
            case 0:
               var10000 = new int[]{-34198, -4956929, -19620};
               break;
            case 1:
               var10000 = new int[]{-13673473, -14702337, -10732289};
               break;
            case 2:
               var10000 = new int[]{-1, -10516, -2693889};
               break;
            case 3:
            case 4:
               var10000 = new int[]{Events.m1148().m0222(), Events.m1148().m2937(), C0067.m0957(Events.m1148().m0222(), -1, 0.3F)};
               break;
            default:
               var10000 = new int[]{-45096, -8761345, -12612609};
         }

         return var10000;
      }
   }

   public void m0925(WorldRenderContext var1, float var2) {
      if (f2862.field_1687 != null) {
         long var3 = Math.floorMod(f2862.field_1687.method_8532(), 24000L);
         boolean var5 = var3 > 12600L && var3 < 23400L;
         float var6 = this.f6093.m0264(!this.f6960.m0707(f8467) && !var5 ? 0.0F : 1.0F);
         this.f4507 = var6;
         if (!(var6 < 0.01F)) {
            float var7 = f2862.field_1773.method_32796();
            float var8 = Math.min(var7 * 0.85F, Math.max(180.0F, (float)(f2862.field_1690.method_38521() * 16) * 1.2F));
            int[] var9 = this.m3240();
            this.f3994 = var9[1];
            int var10 = Math.round(250.0F * var6);
            float[] var11 = new float[]{-var8 * 0.35F, -var8 * 0.03F, var8 * 0.02F, var8 * 0.3F, var8 * 0.95F};
            int[] var12 = new int[]{C0067.m2644(var9[0], var10), C0067.m2644(C0067.m0957(var9[0], var9[1], 0.6F), var10), C0067.m2644(var9[1], var10), C0067.m2644(var9[2], var10), C0067.m2644(var9[3], var10)};
            C0327.m0650(var8, var11, var12);
            class_243 var13 = C0327.m2165();
            double var14 = this.f0882.m0946() ? (double)var3 / (double)24000.0F * Math.PI * (double)2.0F : 0.7;
            float var16 = (float)Math.cos(var14);
            float var17 = (float)Math.sin(var14);
            float var18 = C0705.m2298();
            boolean var19 = this.f3456.m0707(f4072) && !C0819.m0946();
            if (this.f7247.m0946()) {
               int[] var20 = this.m3341();

               for(int var21 = 0; var21 < f6371.length; ++var21) {
                  float[] var22 = vECVAivTqewmojrQxm(f6371[var21], var16, var17);
                  if (!(var22[1] < -0.2F)) {
                     float var23 = C0138.m3138((var22[1] + 0.2F) / 0.35F);
                     int var24 = var20[var21 % var20.length];
                     float var25 = var8 * (0.5F + 0.15F * (float)Math.sin((double)var21 * 1.7));
                     C0327.m1911(C0760.a, var13.field_1352 + (double)(var22[0] * var8) * 0.96, var13.field_1351 + (double)(var22[1] * var8) * 0.96, var13.field_1350 + (double)(var22[2] * var8) * 0.96, var25, (float)var21, C0067.m0399(var24, 0.3F * var6 * var23 * (var19 ? 0.6F : 1.0F)), true);
                  }
               }
            }

            if (this.f5508.m0946() && !var19) {
               int var38 = this.f5128.m1886();
               if (var38 != this.f4680 || this.f3569.m0946() != this.f7119) {
                  this.m0371(var38, this.f3569.m0946());
               }

               float var40 = var8 * 0.012F * this.f7773.m2298();
               boolean var42 = this.f5197.m0946();
               boolean var44 = C0819.m0946();
               float[] var45 = new float[3];

               for(int var47 = 0; var47 < var38; ++var47) {
                  float var26 = this.f8394[var47 * 3];
                  float var27 = this.f8394[var47 * 3 + 1];
                  float var28 = this.f8394[var47 * 3 + 2];
                  var45[0] = var26;
                  var45[1] = var27 * var16 - var28 * var17;
                  var45[2] = var27 * var17 + var28 * var16;
                  if (!(var45[1] < -0.08F)) {
                     float var29 = C0138.m3138((var45[1] + 0.08F) / 0.25F);
                     float var30 = var6 * var29 * (var42 ? 0.55F + 0.45F * (float)Math.sin((double)(var18 * (1.5F + this.f2901[var47]) + this.f0706[var47])) : 1.0F);
                     if (!(var30 < 0.02F)) {
                        int var31 = var44 ? C0067.m0957(this.f8462[var47], C0819.m0511((float)var47 * 0.003F), 0.5F) : this.f8462[var47];
                        double var32 = var13.field_1352 + (double)(var45[0] * var8) * 0.97;
                        double var34 = var13.field_1351 + (double)(var45[1] * var8) * 0.97;
                        double var36 = var13.field_1350 + (double)(var45[2] * var8) * 0.97;
                        if (this.f2901[var47] > 1.5F) {
                           C0327.m1911(C0760.l, var32, var34, var36, var40 * this.f2901[var47] * 2.2F, this.f0706[var47], C0067.m0399(var31, var30), true);
                        } else {
                           C0327.m1911(C0760.b, var32, var34, var36, var40 * this.f2901[var47], 0.0F, C0067.m0399(var31, var30), true);
                        }
                     }
                  }
               }
            }

            if (this.f2187.m0946()) {
               float[] var39 = vECVAivTqewmojrQxm(m2911(-0.45F, 0.62F, -0.64F), var16, var17);
               if (var39[1] > -0.1F) {
                  float var41 = C0138.m3138((var39[1] + 0.1F) / 0.2F) * var6;
                  double var43 = var13.field_1352 + (double)(var39[0] * var8) * 0.9;
                  double var46 = var13.field_1351 + (double)(var39[1] * var8) * 0.9;
                  double var48 = var13.field_1350 + (double)(var39[2] * var8) * 0.9;
                  int var49 = C0819.m0946() ? C0067.m0957(-724506, C0819.m0511(0.2F), 0.35F) : -724506;
                  C0327.m1911(C0760.a, var43, var46, var48, var8 * 0.32F, 0.0F, C0067.m0399(var49, 0.22F * var41), true);
                  C0327.m1911(C0760.e, var43, var46, var48, var8 * 0.1F, -0.35F, C0067.m0399(var49, var41), false);
               }
            }

         }
      }
   }

   private static float[] vECVAivTqewmojrQxm(float[] var0, float var1, float var2) {
      return new float[]{var0[0], var0[1] * var1 - var0[2] * var2, var0[1] * var2 + var0[2] * var1};
   }

   public static void m0681(Vector4f var0) {
      C0773 var1 = f8179;
      if (var1 != null && var1.m1868() && var1.f3690.m0946() && !(var1.f4507 < 0.01F)) {
         int var2 = var1.f3994;
         float var3 = 0.85F * var1.f4507;
         var0.set(var0.x + ((float)C0067.m2001(var2) / 255.0F - var0.x) * var3, var0.y + ((float)C0067.m2588(var2) / 255.0F - var0.y) * var3, var0.z + ((float)C0067.m2938(var2) / 255.0F - var0.z) * var3, var0.w);
      }
   }

   static {
      f1492 = f5166[0];
      f7248 = f5166[1];
      f0237 = f5166[2];
      f1310 = f5166[3];
      f6028 = f5166[4];
      f8106 = f5166[5];
      f3390 = f5166[6];
      f0602 = f5166[7];
      f4246 = f5166[8];
      f1642 = f5166[9];
      f3494 = f5166[10];
      f6824 = f5166[11];
      f7161 = f5166[12];
      f4927 = f5166[13];
      f2679 = f5166[14];
      f1620 = f5166[15];
      f7846 = f5166[16];
      f8214 = f5166[17];
      f4059 = f5166[18];
      f1814 = f5166[19];
      f5484 = f5166[20];
      f6600 = f5166[21];
      f1947 = f5166[22];
      f2204 = f5166[23];
      f5349 = new String[]{f1492, f7248, f0237, f1310, f6028, f8106, f3390, f0602, f4246, f1642, f3494, f6824, f7161, f4927, f2679, f1620, f7846, f8214, f4059, f1814, f5484, f6600, f1947, f2204};
      f1084 = f5349[0];
      f3613 = f5349[1];
      f3893 = f5349[2];
      f3207 = f5349[3];
      f4939 = f5349[4];
      WVnmfsisxiMFUTzYVQUoL = f5349[5];
      f4072 = f5349[6];
      TPvkJLKDZTWjLF = f5349[7];
      f5899 = f5349[8];
      f3552 = f5349[9];
      f8349 = f5349[10];
      f8400 = f5349[11];
      f0443 = f5349[12];
      f0662 = f5349[13];
      f3574 = f5349[14];
      f8150 = f5349[15];
      f2385 = f5349[16];
      f3005 = f5349[17];
      f6021 = f5349[18];
      f7033 = f5349[19];
      f3371 = f5349[20];
      f7189 = f5349[21];
      f8467 = f5349[22];
      f1346 = f5349[23];
      f6371 = new float[8][];
      f4445 = m2911(0.35F, 0.55F, 0.76F);
      f1023 = m2911(m1669(f4445, new float[]{0.0F, 1.0F, 0.0F}));
      f4385 = m1669(f4445, f1023);

      for(int var0 = 0; var0 < f6371.length; ++var0) {
         double var1 = (double)var0 / (double)f6371.length * Math.PI * (double)2.0F + 0.4;
         float[] var3 = new float[3];

         for(int var4 = 0; var4 < 3; ++var4) {
            var3[var4] = (float)((double)f1023[var4] * Math.cos(var1) + (double)f4385[var4] * Math.sin(var1) + (double)f4445[var4] * 0.06 * Math.sin((double)var0 * 2.3));
         }

         f6371[var0] = m2911(var3);
      }

   }

   // $FF: synthetic method
   private static int m1053(int var0) {
      return var0 ^ 1240015313;
   }

   // $FF: synthetic method
   private static int m2267(int var0) {
      return var0 ^ -1207475344;
   }
}
