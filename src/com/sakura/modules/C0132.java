package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.worldutil.C0819;
import com.sakura.internal.C0804;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.util.C1046;
import com.sakura.events.Events;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.HashMap;
import java.util.Map;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_3532;

public class C0132 extends C0625 {
   private final C1004 f4714;
   private final C1046 f2613;
   private final C0918 f6334;
   private final C0918 f6484;
   private final C0918 f2152;
   private final C0918 f0903;
   private final C0918 f3329;
   private final C0918 f3351;
   private final C1046 f0524;
   private final C0918 f1605;
   private final C0918 f3676;
   private final C0918 f7674;
   private final C0918 f5464;
   private final C0365 f7219;
   private final C0365 f6835;
   private final C1046 f0632;
   private final C1004 f0980;
   private final C0702 f0047;
   private final C0702 f3422;
   private final C1004 f6758;
   private final C0918 f2959;
   private final C0365 f7157;
   private final C0365 f1731;
   private final C0365 f7967;
   private final Map f2994;
   // $FF: synthetic field
   private static final String[] f4539;
   // $FF: synthetic field
   private static final String f6419;
   // $FF: synthetic field
   private static final String f2708;
   // $FF: synthetic field
   private static final String f8011;
   // $FF: synthetic field
   private static final String f5340;
   // $FF: synthetic field
   private static final String f7903;
   // $FF: synthetic field
   private static final String f6050;
   // $FF: synthetic field
   private static final String f3435;
   // $FF: synthetic field
   private static final String f4050;
   // $FF: synthetic field
   private static final String f1162;
   // $FF: synthetic field
   private static final String f8358;
   // $FF: synthetic field
   private static final String f1010;
   // $FF: synthetic field
   private static final String f0071;
   // $FF: synthetic field
   private static final String f0614;
   // $FF: synthetic field
   private static final String f4912;
   // $FF: synthetic field
   private static final String f8036;
   // $FF: synthetic field
   private static final String f0091;
   // $FF: synthetic field
   private static final String f7721;
   // $FF: synthetic field
   private static final String f8135;
   // $FF: synthetic field
   private static final String f5360;
   // $FF: synthetic field
   private static final String f2985;
   // $FF: synthetic field
   private static final String f3214;
   // $FF: synthetic field
   private static final String f6502;
   // $FF: synthetic field
   private static final String f6795;
   // $FF: synthetic field
   private static final String f0887;
   // $FF: synthetic field
   private static final String f7543;
   // $FF: synthetic field
   private static final String f4494;
   // $FF: synthetic field
   private static final String f0170;
   // $FF: synthetic field
   private static final String f4789;
   // $FF: synthetic field
   private static final String f6252;
   // $FF: synthetic field
   private static final String f7355;
   // $FF: synthetic field
   private static final String f6997;
   // $FF: synthetic field
   private static final String f2911;
   // $FF: synthetic field
   private static final String f3914;
   // $FF: synthetic field
   private static final String f5223;
   // $FF: synthetic field
   private static final String f1055;
   // $FF: synthetic field
   private static final String f1270;
   // $FF: synthetic field
   private static final String f3052;
   // $FF: synthetic field
   private static final String f0375;
   // $FF: synthetic field
   private static final int f0162 = 2137402327;
   // $FF: synthetic field
   private static final int f2442 = 1965822428;
   // $FF: synthetic field
   private static final String[] f4212 = C0804.m1289("682mHQrKLk8cdPTtS/I+Y+cAna79FhsUS5NlssiVvOTCpmzN/KWrfwpHhXTHGPnaVhXNufr9iUiSGYgFOOdLfxpP9f4FLpgLeld14T1VspmW4GPjcSF1ELl2sp0Uvn5ELll6jumRsiXbkBI5X0KXSNOqPi7/Q2e9HOR+DoBNX5YF7T9Oo0DePpNZrQe0Xi7Suv65BuQOksOfjZvPlD4oJfohhp5doW4iml20KpUO51fdbsTQsQJmPY3UIeW+mIipILb42n2ughVnzK3BZJAUGuD3TI0Ny5sz7lbJtS9KKVFXZUBhjnBDxbNX31aFnej5mBsFJvvDb09gU/adeoS0VK5VQ5Ozf4nd2OMypAiSMgt19Qq29Ha3YU6O/m6uj/MXTUdNQUlKpVl9Hag2PuhdUhn/CJInudYrh+QE1vwMca0rrLVSQiwonWoMkas0mVd1Yy5i7c+UzJkB0M3qX15CBep5UZN/iZQ+6lXEAvJfU3RvhhCtEUrXA6hri1Gz7b0cv/rYctJ3fPts3i25U1rCoJKpS2D0uPoar0b0t1eo+I76i3WT+AJOKXZF+ZnTD+C5ccuHe5GUfC9QrAigQykIW6DspAYzXdqW6V0MXptrYN8+paDjv0SPWJklu90mLBD+SLAvJtSAGuA9UGdPmcwNFxg7Wj1eQxXX40SVBokH93OmQGI93hkndJ/bgrFIczt3POA+NzM8fZjvCPnetlvAJ5ic86dew+tXFt2vnf3Eei/P3sCn3RvDv1DWOWviAhwhV8xeXyjTSBxeNXMB5rDbrXflvbOD2tjwWrdly9NsE/X8hHX9dZbr5qMtKNfnP6VzaAMsCFMVc7J8IyNWfHOjUYUG/YLoYo5SSVqCDNxeV03zEyIU7D+zUr8ZY+LEgFGeiuqmy3ERfkTwE0/7aKfaNqcYzgqbJr9qOrL1Pqvlmi74esgawtDeaishtw/9yBeW4S6RCslf+Zz/qGnoT/bJE3EcvMwcR7RHP7xpVH5FAeTz29E7FtmFQvx7LLNkalf1XP+RuYn1BzgLiNJl/FYppDvwiDr2JoNdMOVA63xB19iU3ACJ4zQ+BWVNB0IxEsIofuaiErtZEGfRq9sMymOJgoUCOYohE+mTsZwv0mPJjHCUQbdn");
   // $FF: synthetic field
   private static final String f4975;
   // $FF: synthetic field
   private static final String f0958;
   // $FF: synthetic field
   private static final String f0350;
   // $FF: synthetic field
   private static final String f4587;
   // $FF: synthetic field
   private static final String f7962;
   // $FF: synthetic field
   private static final String f7605;
   // $FF: synthetic field
   private static final String f6543;
   // $FF: synthetic field
   private static final String f2067;
   // $FF: synthetic field
   private static final String f5878;
   // $FF: synthetic field
   private static final String f5473;
   // $FF: synthetic field
   private static final String f0285;
   // $FF: synthetic field
   private static final String f4988;
   // $FF: synthetic field
   private static final String f7677;
   // $FF: synthetic field
   private static final String f4287;
   // $FF: synthetic field
   private static final String f5135;
   // $FF: synthetic field
   private static final String f6460;
   // $FF: synthetic field
   private static final String f1057;
   // $FF: synthetic field
   private static final String f2815;
   // $FF: synthetic field
   private static final String f1600;
   // $FF: synthetic field
   private static final String f8409;
   // $FF: synthetic field
   private static final String f4461;
   // $FF: synthetic field
   private static final String f3457;
   // $FF: synthetic field
   private static final String f3854;
   // $FF: synthetic field
   private static final String f3108;
   // $FF: synthetic field
   private static final String f7651;
   // $FF: synthetic field
   private static final String f6181;
   // $FF: synthetic field
   private static final String f4829;
   // $FF: synthetic field
   private static final String f3174;
   // $FF: synthetic field
   private static final String f1065;
   // $FF: synthetic field
   private static final String f2350;
   // $FF: synthetic field
   private static final String f0320;
   // $FF: synthetic field
   private static final String f4025;
   // $FF: synthetic field
   private static final String f3372;
   // $FF: synthetic field
   private static final String f0274;
   // $FF: synthetic field
   private static final String nGJmfxdWmpuMCYSVF;
   // $FF: synthetic field
   private static final String f2159;
   // $FF: synthetic field
   private static final String f0089;
   // $FF: synthetic field
   private static final String f6345;

   public C0132() {
      super(f6419, f2708, C0418.a, C0574.z);
      this.f4714 = (C1004)this.m1867(new C1004(f8011, f5340, new String[]{f5340, f7903, f6050, f3435, f4050, f1162}));
      this.f2613 = (C1046)this.m1867(new C1046(f8358));
      this.f6334 = (C0918)this.f2613.m1867(new C0918(f1010, 1.1, 0.4, (double)2.5F, 0.05, f0071));
      this.f6484 = (C0918)this.f2613.m1867(new C0918(f0614, (double)1.0F, 0.3, (double)2.5F, 0.05, f0071));
      this.f2152 = (C0918)this.f2613.m1867(new C0918(f4912, (double)14.0F, (double)6.0F, (double)24.0F, (double)1.0F));
      this.f0903 = (C0918)this.f2613.m1867(new C0918(f8036, 0.7, -0.3, 1.6, 0.05));
      this.f3329 = (C0918)this.f2613.m1867(new C0918(f0091, 0.2, -0.6, 0.8, 0.05));
      this.f3351 = (C0918)this.f2613.m1867(new C0918(f7721, (double)0.0F, -0.4, 0.4, 0.02));
      this.f0524 = (C1046)this.m1867(new C1046(f8135));
      this.f1605 = (C0918)this.f0524.m1867(new C0918(f5360, (double)1.0F, 0.2, (double)3.0F, 0.05, f0071));
      this.f3676 = (C0918)this.f0524.m1867(new C0918(f2985, 0.7, 0.3, 0.98, 0.02));
      this.f7674 = (C0918)this.f0524.m1867(new C0918(f3214, (double)1.0F, (double)0.0F, (double)4.0F, 0.1, f0071));
      this.f5464 = (C0918)this.f0524.m1867(new C0918(f6502, 0.4, (double)0.0F, (double)1.5F, 0.05));
      this.f7219 = (C0365)this.f0524.m1867(new C0365(f6795, true));
      this.f6835 = (C0365)this.f0524.m1867(new C0365(f0887, true));
      this.f0632 = (C1046)this.m1867(new C1046(f7543));
      this.f0980 = (C1004)this.f0632.m1867(new C1004(f4494, f8011, new String[]{f8011, f0170, f4789}));
      this.f0047 = (C0702)this.f0632.m1867(new C0702(f6252, -4608513, false));
      this.f3422 = (C0702)this.f0632.m1867(new C0702(f7355, -1, false));
      this.f6758 = (C1004)this.f0632.m1867(new C1004(f6997, f2911, new String[]{f2911, f3914, f5223}));
      this.f2959 = (C0918)this.f0632.m1867(new C0918(f1055, (double)1.0F, 0.1, (double)1.0F, 0.05));
      this.f7157 = (C0365)this.f0632.m1867(new C0365(f1270, true));
      this.f1731 = (C0365)this.m1867(new C0365(f3052, true));
      this.f7967 = (C0365)this.m1867(new C0365(f0375, false));
      this.f2994 = new HashMap();
      this.f0047.m1426(() -> this.f0980.m0707(f4789));
      this.f3422.m1426(() -> this.f0980.m0707(f4789));
   }

   public String m1624() {
      return (String)this.f4714.m1445();
   }

   protected void m0250() {
      this.f2994.clear();
   }

   private int[] m3240() {
      if (C0819.m0946()) {
         return new int[]{C0819.m0511(0.0F), C0819.m0511(0.4F)};
      } else if (this.f0980.m0707(f0170)) {
         return new int[]{Events.m1148().m0222(), Events.m1148().m2937()};
      } else if (this.f0980.m0707(f4789)) {
         return new int[]{this.f0047.m2586(0.0F), this.f3422.m2586(0.5F)};
      } else {
         String var1 = (String)this.f4714.m1445();
         byte var2 = -1;
         switch (var1.hashCode()) {
            case -1847389962:
               if (var1.equals(f1162)) {
                  var2 = 4;
               }
               break;
            case -1676491159:
               if (var1.equals(f4050)) {
                  var2 = 3;
               }
               break;
            case 70831:
               if (var1.equals(f7903)) {
                  var2 = 0;
               }
               break;
            case 65925080:
               if (var1.equals(f3435)) {
                  var2 = 2;
               }
               break;
            case 2055055923:
               if (var1.equals(f6050)) {
                  var2 = 1;
               }
         }

         int[] var10000;
         switch (var2) {
            case 0 -> var10000 = new int[]{-2069974, -724760};
            case 1 -> var10000 = new int[]{-13730490, -6553750};
            case 2 -> var10000 = new int[]{-12972520, -50614};
            case 3 -> var10000 = new int[]{-13654332, -6491905};
            case 4 -> var10000 = new int[]{-4608513, -1};
            default -> var10000 = new int[]{-11911096, -1186064};
         }

         return var10000;
      }
   }

   public void m0925(WorldRenderContext var1, float var2) {
      if (f2862.field_1724 != null && f2862.field_1687 != null) {
         double var3 = C0705.m1166();
         float var5 = Math.min(0.05F, C0705.m0619());
         boolean var6 = f2862.field_1690.method_31044().method_31034();
         if (!var6 || this.f7967.m0946()) {
            this.m2730(f2862.field_1724, var2, var5, var3, true);
         }

         if (this.f1731.m0946()) {
            int var7 = 0;

            for(class_1657 var9 : f2862.field_1687.method_18456()) {
               if (var9 != f2862.field_1724 && !var9.method_5767() && var9.method_5805() && !(var9.method_5858(f2862.field_1724) > (double)2304.0F)) {
                  this.m2730(var9, var2, var5, var3, true);
                  ++var7;
                  if (var7 >= 10) {
                     break;
                  }
               }
            }
         }

         this.f2994.values().removeIf((var2x) -> var3 - var2x.yALvEUDA4oU7UdCLxUG4 > (double)3.0F);
      }
   }

   private void m2730(class_1657 var1, float var2, float var3, double var4, boolean var6) {
      int var7 = this.f2152.m1886();
      com_sakura_ROOT.modules.C0654 var8 = (com_sakura_ROOT.modules.C0654)this.f2994.get(var1.method_5628());
      if (var8 == null || var8.JysD5vA77JbyD.length != var7 + 1) {
         var8 = new com_sakura_ROOT.modules.C0654();
         var8.JysD5vA77JbyD = new double[var7 + 1][3];
         var8.rck4Qi6yYeUgNfATSx8n7 = new double[var7 + 1][3];
         this.f2994.put(var1.method_5628(), var8);
      }

      var8.yALvEUDA4oU7UdCLxUG4 = var4;
      float var9 = class_3532.method_17821(var2, var1.field_6220, var1.field_6283);
      double var10 = Math.toRadians((double)var9);
      double var12 = Math.sin(var10);
      double var14 = -Math.cos(var10);
      double var16 = -Math.cos(var10);
      double var18 = -Math.sin(var10);
      class_243 var20 = var1.method_30950(var2);
      boolean var21 = var1.method_18276();
      double var22 = var20.field_1351 + (double)var1.method_17682() * (var21 ? 0.32 : 0.42) + (double)this.f3351.m2298();
      double var24 = 0.16 + (var21 ? 0.14 : (double)0.0F);
      class_243 var26 = var1.method_18798();
      double var27 = Math.hypot(var26.field_1352, var26.field_1350);
      boolean var29 = var1.method_24828();
      if (this.f6835.m0946() && !var8.NAXsGGVxNiBjy && var29) {
         var8.LB9NVdfBigG7p7fhwwWkx = (double)1.0F;
      }

      var8.NAXsGGVxNiBjy = var29;
      var8.LB9NVdfBigG7p7fhwwWkx *= Math.exp((double)(-6.0F * var3));
      double var30 = var20.field_1352 + var12 * var24;
      double var32 = var20.field_1350 + var14 * var24;
      var8.JysD5vA77JbyD[0][0] = var30;
      var8.JysD5vA77JbyD[0][1] = var22;
      var8.JysD5vA77JbyD[0][2] = var32;
      double var34 = (double)this.f6334.m2298() * (this.f4714.m0707(f1162) ? 0.11 : 0.13);
      double var36 = (double)this.f5464.m2298() * (this.f7219.m0946() ? (double)1.0F + Math.min((double)1.5F, var27 * (double)3.0F) : (double)1.0F);
      double var38 = var4 * ((double)1.5F + (double)this.f7674.m2298());
      double var40 = (double)(this.f1605.m2298() * 60.0F);
      double var42 = (double)this.f3676.m2298();

      for(int var44 = 1; var44 <= var7; ++var44) {
         double var45 = (double)var44 / (double)var7;
         double var47 = (double)0.5F;
         double var49 = -var47 * ((double)1.0F - var45) + (double)this.f0903.m2298() * var45 + (double)this.f3329.m2298() * var45 * var45 - var8.LB9NVdfBigG7p7fhwwWkx * 0.7 * var45 - Math.min(0.7, var27 * (double)3.0F) * var45;
         double var51 = Math.sin(var38 - (double)var44 * (double)0.5F) * var36 * var45 + var8.LB9NVdfBigG7p7fhwwWkx * (double)0.0F;
         double var53 = var12 * Math.cos(var49) + var16 * var51;
         double var55 = var14 * Math.cos(var49) + var18 * var51;
         double var57 = -Math.sin(var49);
         double var59 = Math.sqrt(var53 * var53 + var57 * var57 + var55 * var55);
         double var61 = var8.JysD5vA77JbyD[var44 - 1][0] + var53 / var59 * var34;
         double var63 = var8.JysD5vA77JbyD[var44 - 1][1] + var57 / var59 * var34;
         double var65 = var8.JysD5vA77JbyD[var44 - 1][2] + var55 / var59 * var34;
         double[] var67 = var8.JysD5vA77JbyD[var44];
         double[] var68 = var8.rck4Qi6yYeUgNfATSx8n7[var44];
         if (var67[0] == (double)0.0F && var67[1] == (double)0.0F && var67[2] == (double)0.0F) {
            var67[0] = var61;
            var67[1] = var63;
            var67[2] = var65;
         }

         if (Math.abs(var67[0] - var30) > (double)20.0F) {
            var67[0] = var61;
            var67[1] = var63;
            var67[2] = var65;
            var68[0] = var68[1] = var68[2] = (double)0.0F;
         }

         var68[0] += (var61 - var67[0]) * var40 * (double)var3;
         var68[1] += (var63 - var67[1]) * var40 * (double)var3;
         var68[2] += (var65 - var67[2]) * var40 * (double)var3;
         double var69 = Math.pow((double)1.0F - var42, (double)(var3 * 60.0F));
         var68[0] *= var69;
         var68[1] *= var69;
         var68[2] *= var69;
         var67[0] += var68[0] * (double)var3;
         var67[1] += var68[1] * (double)var3;
         var67[2] += var68[2] * (double)var3;
         double var71 = var67[0] - var8.JysD5vA77JbyD[var44 - 1][0];
         double var73 = var67[1] - var8.JysD5vA77JbyD[var44 - 1][1];
         double var75 = var67[2] - var8.JysD5vA77JbyD[var44 - 1][2];
         double var77 = Math.sqrt(var71 * var71 + var73 * var73 + var75 * var75);
         if (var77 > 1.0E-6) {
            double var79 = var34 / var77;
            var67[0] = var8.JysD5vA77JbyD[var44 - 1][0] + var71 * var79;
            var67[1] = var8.JysD5vA77JbyD[var44 - 1][1] + var73 * var79;
            var67[2] = var8.JysD5vA77JbyD[var44 - 1][2] + var75 * var79;
         }
      }

      if (var6) {
         this.m2847(var8, var7);
      }

   }

   private void m2847(com_sakura_ROOT.modules.C0654 var1, int var2) {
      int[] var3 = this.m3240();
      float var4 = this.f2959.m2298();
      int var5 = var2 + 1;
      double[] var6 = new double[var5];
      double[] var7 = new double[var5];
      double[] var8 = new double[var5];
      float[] var9 = new float[var5];
      int[] var10 = new int[var5];
      float var11 = this.f6484.m2298();
      String var12 = (String)this.f4714.m1445();

      for(int var13 = 0; var13 <= var2; ++var13) {
         float var14 = (float)var13 / (float)var2;
         var6[var13] = var1.JysD5vA77JbyD[var13][0];
         var7[var13] = var1.JysD5vA77JbyD[var13][1];
         var8[var13] = var1.JysD5vA77JbyD[var13][2];
         byte var17 = -1;
         switch (var12.hashCode()) {
            case -1676491159:
               if (var12.equals(f4050)) {
                  var17 = 4;
               }
               break;
            case 67510:
               if (var12.equals(f5340)) {
                  var17 = 0;
               }
               break;
            case 70831:
               if (var12.equals(f7903)) {
                  var17 = 1;
               }
               break;
            case 65925080:
               if (var12.equals(f3435)) {
                  var17 = 3;
               }
               break;
            case 2055055923:
               if (var12.equals(f6050)) {
                  var17 = 2;
               }
         }

         float var10000;
         switch (var17) {
            case 0:
            case 1:
               var10000 = 0.7F + 0.5F * (float)Math.sin((double)var14 * Math.PI * 0.6);
               break;
            case 2:
               var10000 = 1.0F - 0.85F * var14;
               break;
            case 3:
               var10000 = 0.5F * (1.0F - var14) + (var14 > 0.82F ? 1.6F : 0.0F);
               break;
            case 4:
               var10000 = 0.5F + 0.3F * var14;
               break;
            default:
               var10000 = 1.0F - 0.8F * var14;
         }

         float var15 = var10000;
         var9[var13] = 0.15F * var11 * Math.max(0.05F, var15);
         int var16 = C0067.m0957(var3[0], var3[1], var12.equals(f7903) ? (var14 > 0.7F ? 1.0F : 0.0F) : var14);
         var10[var13] = C0067.m0399(var16, var4);
      }

      boolean var49 = this.f6758.m0707(f3914);
      boolean var50 = this.f6758.m0707(f5223);
      boolean var51 = var12.equals(f5340) || var12.equals(f7903);
      if (var51) {
         float[] var52 = new float[var5];
         int[] var56 = new int[var5];

         for(int var18 = 0; var18 < var5; ++var18) {
            var52[var18] = var9[var18] * 3.2F;
            var56[var18] = C0067.m0399(var10[var18], var4 * 0.5F);
         }

         C0327.m2274(var6, var7, var8, var5, var52, var56, C0760.a);
      }

      if (this.f6758.m0707(f2911)) {
         C0327.m2274(var6, var7, var8, var5, var9, var10, C0760.b);
      } else {
         float[] var53 = new float[var5];

         for(int var57 = 0; var57 < var5; ++var57) {
            var53[var57] = var9[var57] * (var49 ? 2.2F : 3.0F);
         }

         C0327.m2274(var6, var7, var8, var5, var53, var10, C0760.a);
         if (var49) {
            float[] var58 = new float[var5];
            int[] var62 = new int[var5];

            for(int var19 = 0; var19 < var5; ++var19) {
               var58[var19] = var9[var19] * 0.5F;
               var62[var19] = C0067.m0399(C0067.m0957(var10[var19], -1, 0.6F), var4);
            }

            C0327.m2274(var6, var7, var8, var5, var58, var62, C0760.b);
         }
      }

      if (this.f7157.m0946()) {
         for(int var54 = 1; var54 < var2; ++var54) {
            double var59 = var1.JysD5vA77JbyD[var54 + 1][0] - var1.JysD5vA77JbyD[var54 - 1][0];
            double var65 = var1.JysD5vA77JbyD[var54 + 1][1] - var1.JysD5vA77JbyD[var54 - 1][1];
            double var21 = var1.JysD5vA77JbyD[var54 + 1][2] - var1.JysD5vA77JbyD[var54 - 1][2];
            double var23 = Math.sqrt(var59 * var59 + var65 * var65 + var21 * var21);
            if (!(var23 < 1.0E-6)) {
               var59 /= var23;
               var65 /= var23;
               var21 /= var23;
               double var25 = var21;
               double var27 = (double)0.0F;
               double var29 = -var59;
               double var31 = Math.hypot(var21, var29);
               if (var31 > 1.0E-6) {
                  var25 = var21 / var31;
                  var29 /= var31;
               }

               double var33 = var65 * var29 - var21 * var27;
               double var35 = var21 * var25 - var59 * var29;
               double var37 = var59 * var27 - var65 * var25;
               float var39 = (float)var54 / (float)var2;
               int var40 = C0067.m0399(C0067.m0957(var3[0], var3[1], var39), var4);
               double var41 = (double)var9[var54] * 3.2;
               byte var44 = -1;
               switch (var12.hashCode()) {
                  case 2055055923:
                     if (var12.equals(f6050)) {
                        var44 = 0;
                     }
                  default:
                     switch (var44) {
                        case 0:
                           double var45 = var41 * 1.4 * (double)(1.0F - var39);
                           C0327.m2492(var1.JysD5vA77JbyD[var54][0], var1.JysD5vA77JbyD[var54][1], var1.JysD5vA77JbyD[var54][2], var1.JysD5vA77JbyD[var54][0] + var33 * var45, var1.JysD5vA77JbyD[var54][1] + var35 * var45, var1.JysD5vA77JbyD[var54][2] + var37 * var45, (float)((double)var9[var54] * 0.8), C0067.m0399(C0067.m0957(var3[1], -1, 0.3F), var4));
                           if (var54 % 2 == 0) {
                              C0327.m1911(C0760.n, var1.JysD5vA77JbyD[var54][0] + var33 * var41 * 0.3, var1.JysD5vA77JbyD[var54][1] + var35 * var41 * 0.3, var1.JysD5vA77JbyD[var54][2] + var37 * var41 * 0.3, (float)(var41 * 1.1), 0.0F, C0067.m0399(var40, var4 * 0.6F), false);
                           }
                     }
               }
            }
         }

         double[] var55 = var1.JysD5vA77JbyD[var2];
         double[] var61 = var1.JysD5vA77JbyD[var2 - 1];
         double var63 = var55[0] - var61[0];
         double var20 = var55[1] - var61[1];
         double var22 = var55[2] - var61[2];
         double var24 = Math.max(1.0E-6, Math.sqrt(var63 * var63 + var20 * var20 + var22 * var22));
         var63 /= var24;
         var20 /= var24;
         var22 /= var24;
         double var28 = -var63;
         double var30 = Math.max(1.0E-6, Math.hypot(var22, var28));
         double var26 = var22 / var30;
         var28 /= var30;
         double var78 = var20 * var28;
         double var34 = var22 * var26 - var63 * var28;
         double var36 = -var20 * var26;
         int var38 = C0067.m0399(var3[1], var4);
         byte var71 = -1;
         switch (var12.hashCode()) {
            case -1676491159:
               if (var12.equals(f4050)) {
                  var71 = 1;
               }
               break;
            case 67510:
               if (var12.equals(f5340)) {
                  var71 = 3;
               }
               break;
            case 70831:
               if (var12.equals(f7903)) {
                  var71 = 2;
               }
               break;
            case 65925080:
               if (var12.equals(f3435)) {
                  var71 = 0;
               }
         }

         switch (var71) {
            case 0:
               double var73 = (double)this.f6484.m2298() * 0.2;
               double var74 = var55[0] + var63 * var73 * 1.6;
               double var77 = var55[1] + var20 * var73 * 1.6;
               double var47 = var55[2] + var22 * var73 * 1.6;
               C0327.m0029(var74, var77, var47, var38, var55[0] + var26 * var73, var55[1], var55[2] + var28 * var73, var38, var55[0] - var63 * var73 * (double)0.5F, var55[1] - var20 * var73 * (double)0.5F, var55[2] - var22 * var73 * (double)0.5F, var38, var55[0] - var26 * var73, var55[1], var55[2] - var28 * var73, var38, false);
               break;
            case 1:
               double var72 = (double)this.f6484.m2298() * 0.45;
               int var43 = C0067.m0399(var3[1], var4 * 0.6F);

               for(int var75 = 0; var75 < 2; ++var75) {
                  double var76 = var75 == 0 ? (double)1.0F : (double)-1.0F;
                  C0327.m0029(var55[0], var55[1], var55[2], C0067.m0399(var3[0], var4), var55[0] + (var63 * (double)0.5F + var26 * var76) * var72, var55[1] + var20 * (double)0.5F * var72 + 0.02, var55[2] + (var22 * (double)0.5F + var28 * var76) * var72, var43, var55[0] + (var63 - var26 * var76 * 0.3) * var72, var55[1] + (var20 - 0.6) * var72, var55[2] + (var22 - var28 * var76 * 0.3) * var72, var43, var55[0] + var63 * var72 * 0.3, var55[1] + var20 * var72 * 0.3 - var72 * 0.4, var55[2] + var22 * var72 * 0.3, C0067.m0399(var3[0], var4), true);
               }
               break;
            case 2:
            case 3:
               C0327.m1911(C0760.a, var55[0], var55[1], var55[2], (float)((double)this.f6484.m2298() * 0.35), 0.0F, C0067.m0399(var12.equals(f7903) ? -1 : var3[1], var4 * 0.6F), true);
         }

      }
   }

   static {
      f4975 = f4212[0];
      f0958 = f4212[1];
      f0350 = f4212[2];
      f4587 = f4212[3];
      f7962 = f4212[4];
      f7605 = f4212[5];
      f6543 = f4212[6];
      f2067 = f4212[7];
      f5878 = f4212[8];
      f5473 = f4212[9];
      f0285 = f4212[10];
      f4988 = f4212[11];
      f7677 = f4212[12];
      f4287 = f4212[13];
      f5135 = f4212[14];
      f6460 = f4212[15];
      f1057 = f4212[16];
      f2815 = f4212[17];
      f1600 = f4212[18];
      f8409 = f4212[19];
      f4461 = f4212[20];
      f3457 = f4212[21];
      f3854 = f4212[22];
      f3108 = f4212[23];
      f7651 = f4212[24];
      f6181 = f4212[25];
      f4829 = f4212[26];
      f3174 = f4212[27];
      f1065 = f4212[28];
      f2350 = f4212[29];
      f0320 = f4212[30];
      f4025 = f4212[31];
      f3372 = f4212[32];
      f0274 = f4212[33];
      nGJmfxdWmpuMCYSVF = f4212[34];
      f2159 = f4212[35];
      f0089 = f4212[36];
      f6345 = f4212[37];
      f4539 = new String[]{f4975, f0958, f0350, f4587, f7962, f7605, f6543, f2067, f5878, f5473, f0285, f4988, f7677, f4287, f5135, f6460, f1057, f2815, f1600, f8409, f4461, f3457, f3854, f3108, f7651, f6181, f4829, f3174, f1065, f2350, f0320, f4025, f3372, f0274, nGJmfxdWmpuMCYSVF, f2159, f0089, f6345};
      f6419 = f4539[0];
      f2708 = f4539[1];
      f8011 = f4539[2];
      f5340 = f4539[3];
      f7903 = f4539[4];
      f6050 = f4539[5];
      f3435 = f4539[6];
      f4050 = f4539[7];
      f1162 = f4539[8];
      f8358 = f4539[9];
      f1010 = f4539[10];
      f0071 = f4539[11];
      f0614 = f4539[12];
      f4912 = f4539[13];
      f8036 = f4539[14];
      f0091 = f4539[15];
      f7721 = f4539[16];
      f8135 = f4539[17];
      f5360 = f4539[18];
      f2985 = f4539[19];
      f3214 = f4539[20];
      f6502 = f4539[21];
      f6795 = f4539[22];
      f0887 = f4539[23];
      f7543 = f4539[24];
      f4494 = f4539[25];
      f0170 = f4539[26];
      f4789 = f4539[27];
      f6252 = f4539[28];
      f7355 = f4539[29];
      f6997 = f4539[30];
      f2911 = f4539[31];
      f3914 = f4539[32];
      f5223 = f4539[33];
      f1055 = f4539[34];
      f1270 = f4539[35];
      f3052 = f4539[36];
      f0375 = f4539[37];
   }

   // $FF: synthetic method
   private static int m2900(int var0) {
      return var0 ^ -1434697190;
   }

   // $FF: synthetic method
   private static int m1387(int var0) {
      return var0 ^ -1476423586;
   }
}
