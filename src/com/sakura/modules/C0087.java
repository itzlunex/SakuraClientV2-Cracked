package com.sakura.modules;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderSystem;
import com.sakura.worldutil.C0705;
import com.sakura.worldutil.C0737;
import com.sakura.internal.C0655;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0739;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.events.Events;
import com.sakura.mixins.MixinMc_283;
import com.sakura.mixins.MixinMc_279;
import com.sakura.render.C0574;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import net.minecraft.class_11278;
import net.minecraft.class_11287;
import net.minecraft.class_276;
import net.minecraft.class_279;
import net.minecraft.class_283;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_9920;
import net.minecraft.class_9962;
import org.joml.Vector4f;

public class C0087 extends C0062 {
   public static C0087 f3699;
   private static class_11278 f8249;
   private final C1004 f3274;
   private final C0918 f5207;
   private final C0365 f6313;
   private final C0918 f1499;
   private final C0918 f6504;
   private final C0918 f7663;
   private final C0918 f4792;
   private final C0918 f0975;
   private final C0918 f3659;
   private final C0918 f5198;
   private final C0918 f0950;
   private final C0918 f7626;
   private final C0918 f7694;
   private final C0918 f3104;
   private final C0702 f4548;
   private final C0365 f1817;
   private final C0702 f6981;
   private final C0702 f5538;
   private final C0918 f4577;
   private final C0918 f3020;
   private final C0918 f5981;
   private final C0918 f1529;
   private final C0918 f4876;
   private final C0918 f1631;
   private final C0918 f1760;
   private final C0918 f1287;
   private final C0918 f3665;
   private final C0918 f4125;
   private final C0918 f2521;
   private final C0918 f7339;
   private final C0918 f4952;
   private final C0918 f1547;
   private final C0918 f5342;
   private final C0918 f8146;
   private final C0918 f6505;
   private final C0918 f4323;
   private final C0918 f0619;
   private class_279 f4621;
   private GpuBuffer f6429;
   private boolean f2379;
   private String f1644;
   // $FF: synthetic field
   private static final String[] f5355;
   // $FF: synthetic field
   private static final String f8072;
   // $FF: synthetic field
   private static final String f7943;
   // $FF: synthetic field
   private static final String f2124;
   // $FF: synthetic field
   private static final String f5026;
   // $FF: synthetic field
   private static final String f0009;
   // $FF: synthetic field
   private static final String f4159;
   // $FF: synthetic field
   private static final String f6663;
   // $FF: synthetic field
   private static final String f6565;
   // $FF: synthetic field
   private static final String f1643;
   // $FF: synthetic field
   private static final String f8343;
   // $FF: synthetic field
   private static final String f2977;
   // $FF: synthetic field
   private static final String f0650;
   // $FF: synthetic field
   private static final String f3405;
   // $FF: synthetic field
   private static final String f2275;
   // $FF: synthetic field
   private static final String f0832;
   // $FF: synthetic field
   private static final String f5261;
   // $FF: synthetic field
   private static final String f8060;
   // $FF: synthetic field
   private static final String f4436;
   // $FF: synthetic field
   private static final String f2655;
   // $FF: synthetic field
   private static final String f4501;
   // $FF: synthetic field
   private static final String f2272;
   // $FF: synthetic field
   private static final String KHobtCQJwpuvMWmiBQWx;
   // $FF: synthetic field
   private static final String f1525;
   // $FF: synthetic field
   private static final String f2178;
   // $FF: synthetic field
   private static final String f2620;
   // $FF: synthetic field
   private static final String f7220;
   // $FF: synthetic field
   private static final String f0968;
   // $FF: synthetic field
   private static final String f8231;
   // $FF: synthetic field
   private static final String f5049;
   // $FF: synthetic field
   private static final String FDgtnfiKLtrpz;
   // $FF: synthetic field
   private static final String mpNCBECHMdLFp;
   // $FF: synthetic field
   private static final String f6350;
   // $FF: synthetic field
   private static final String f6784;
   // $FF: synthetic field
   private static final String f1962;
   // $FF: synthetic field
   private static final String f8195;
   // $FF: synthetic field
   private static final String f7933;
   // $FF: synthetic field
   private static final String f8176;
   // $FF: synthetic field
   private static final String f5982;
   // $FF: synthetic field
   private static final String f3975;
   // $FF: synthetic field
   private static final String f7828;
   // $FF: synthetic field
   private static final String f4609;
   // $FF: synthetic field
   private static final String f2812;
   // $FF: synthetic field
   private static final String f5487;
   // $FF: synthetic field
   private static final String f1953;
   // $FF: synthetic field
   private static final String f5866;
   // $FF: synthetic field
   private static final String f6306;
   // $FF: synthetic field
   private static final String f2728;
   // $FF: synthetic field
   private static final String f8469;
   // $FF: synthetic field
   private static final String f4348;
   // $FF: synthetic field
   private static final String f3051;
   // $FF: synthetic field
   private static final String f5759;
   // $FF: synthetic field
   private static final String f8503;
   // $FF: synthetic field
   private static final String f1557;
   // $FF: synthetic field
   private static final String f5730;
   // $FF: synthetic field
   private static final String f5871;
   // $FF: synthetic field
   private static final String f8494;
   // $FF: synthetic field
   private static final String f0262;
   // $FF: synthetic field
   private static final String f2450;
   // $FF: synthetic field
   private static final String f0678;
   // $FF: synthetic field
   private static final String f1022;
   // $FF: synthetic field
   private static final String BLVZotEJVQJd;
   // $FF: synthetic field
   private static final String f5098;
   // $FF: synthetic field
   private static final int f4324 = -305864784;
   // $FF: synthetic field
   private static final int f3959 = -1378322537;
   // $FF: synthetic field
   private static final String[] f5887 = C0655.m3365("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");
   // $FF: synthetic field
   private static final String f8455;
   // $FF: synthetic field
   private static final String f5103;
   // $FF: synthetic field
   private static final String f4411;
   // $FF: synthetic field
   private static final String f7186;
   // $FF: synthetic field
   private static final String f4134;
   // $FF: synthetic field
   private static final String f2352;
   // $FF: synthetic field
   private static final String f7734;
   // $FF: synthetic field
   private static final String f0455;
   // $FF: synthetic field
   private static final String f5442;
   // $FF: synthetic field
   private static final String f0041;
   // $FF: synthetic field
   private static final String f1688;
   // $FF: synthetic field
   private static final String f4034;
   // $FF: synthetic field
   private static final String f2168;
   // $FF: synthetic field
   private static final String f1258;
   // $FF: synthetic field
   private static final String f3159;
   // $FF: synthetic field
   private static final String f6316;
   // $FF: synthetic field
   private static final String f2634;
   // $FF: synthetic field
   private static final String f2881;
   // $FF: synthetic field
   private static final String VffiuyVshJDTVEdbypHx;
   // $FF: synthetic field
   private static final String f0027;
   // $FF: synthetic field
   private static final String f7080;
   // $FF: synthetic field
   private static final String f6106;
   // $FF: synthetic field
   private static final String f8357;
   // $FF: synthetic field
   private static final String f0334;
   // $FF: synthetic field
   private static final String f7949;
   // $FF: synthetic field
   private static final String f7046;
   // $FF: synthetic field
   private static final String f5998;
   // $FF: synthetic field
   private static final String f2260;
   // $FF: synthetic field
   private static final String f7979;
   // $FF: synthetic field
   private static final String f7998;
   // $FF: synthetic field
   private static final String f8336;
   // $FF: synthetic field
   private static final String f8238;
   // $FF: synthetic field
   private static final String f6930;
   // $FF: synthetic field
   private static final String f4650;
   // $FF: synthetic field
   private static final String f1722;
   // $FF: synthetic field
   private static final String f7463;
   // $FF: synthetic field
   private static final String f1951;
   // $FF: synthetic field
   private static final String f3410;
   // $FF: synthetic field
   private static final String f1322;
   // $FF: synthetic field
   private static final String f5633;
   // $FF: synthetic field
   private static final String f3973;
   // $FF: synthetic field
   private static final String f3534;
   // $FF: synthetic field
   private static final String f6766;
   // $FF: synthetic field
   private static final String f2421;
   // $FF: synthetic field
   private static final String f6954;
   // $FF: synthetic field
   private static final String f4402;
   // $FF: synthetic field
   private static final String f1133;
   // $FF: synthetic field
   private static final String f2622;
   // $FF: synthetic field
   private static final String f7027;
   // $FF: synthetic field
   private static final String f7257;
   // $FF: synthetic field
   private static final String f5182;
   // $FF: synthetic field
   private static final String f0960;
   // $FF: synthetic field
   private static final String f5080;
   // $FF: synthetic field
   private static final String f6032;
   // $FF: synthetic field
   private static final String f1630;
   // $FF: synthetic field
   private static final String f4238;
   // $FF: synthetic field
   private static final String f0097;
   // $FF: synthetic field
   private static final String f7637;
   // $FF: synthetic field
   private static final String f8042;
   // $FF: synthetic field
   private static final String f4944;
   // $FF: synthetic field
   private static final String f3695;
   // $FF: synthetic field
   private static final String f6115;

   public C0087() {
      super(f8072, f7943, C0418.b, C0574.N);
      this.f3274 = (C1004)this.m1867(new C1004(f2124, f5026, new String[]{f5026, f0009, f4159, f6663, f6565, f1643, f8343, f2977}));
      this.f5207 = (C0918)this.m1867(new C0918(f0650, (double)1.0F, (double)0.0F, (double)1.0F, 0.05));
      this.f6313 = (C0365)this.m1867(new C0365(f3405, true));
      this.f1499 = (C0918)this.m1867(new C0918(f2275, (double)1.0F, (double)0.0F, (double)3.0F, 0.05, f0832));
      this.f6504 = (C0918)this.m1867(new C0918(f5261, (double)1.0F, (double)0.0F, (double)2.0F, 0.05, f0832));
      this.f7663 = (C0918)this.m1867(new C0918(f8060, (double)1.0F, (double)0.0F, (double)3.0F, 0.05, f0832));
      this.f4792 = (C0918)this.m1867(new C0918(f4436, (double)0.5F, (double)0.0F, (double)1.0F, 0.05));
      this.f0975 = (C0918)this.m1867(new C0918(f2655, (double)1.0F, 0.2, (double)3.0F, 0.05));
      this.f3659 = (C0918)this.m1867(new C0918(f4501, (double)1.0F, (double)0.0F, (double)3.0F, 0.05, f0832));
      this.f5198 = (C0918)this.m1867(new C0918(f2272, (double)0.0F, (double)-1.0F, (double)1.0F, 0.05));
      this.f0950 = (C0918)this.m1867(new C0918(KHobtCQJwpuvMWmiBQWx, (double)0.0F, (double)-1.0F, (double)1.0F, 0.05));
      this.f7626 = (C0918)this.m1867(new C0918(f1525, (double)0.0F, (double)-1.0F, (double)1.0F, 0.05));
      this.f7694 = (C0918)this.m1867(new C0918(f2178, (double)0.0F, (double)0.0F, (double)360.0F, (double)1.0F, f2620));
      this.f3104 = (C0918)this.m1867(new C0918(f7220, (double)0.0F, (double)0.0F, (double)1.0F, 0.05));
      this.f4548 = (C0702)this.m1867(new C0702(f0968, -39220, false));
      this.f1817 = (C0365)this.m1867(new C0365(f8231, false));
      this.f6981 = (C0702)this.m1867(new C0702(f5049, -15070418, false));
      this.f5538 = (C0702)this.m1867(new C0702(FDgtnfiKLtrpz, -15503, false));
      this.f4577 = (C0918)this.m1867(new C0918(mpNCBECHMdLFp, 0.8, (double)0.0F, (double)1.0F, 0.05));
      this.f3020 = (C0918)this.m1867(new C0918(f6350, (double)0.0F, (double)0.0F, (double)1.0F, 0.05));
      this.f5981 = (C0918)this.m1867(new C0918(f6784, (double)0.5F, (double)0.0F, (double)1.0F, 0.05));
      this.f1529 = (C0918)this.m1867(new C0918(f1962, 0.6, 0.05, (double)1.5F, 0.05));
      this.f4876 = (C0918)this.m1867(new C0918(f8195, (double)0.0F, (double)0.0F, (double)1.0F, 0.05));
      this.f1631 = (C0918)this.m1867(new C0918(f7933, (double)0.0F, (double)-1.0F, (double)1.0F, 0.05));
      this.f1760 = (C0918)this.m1867(new C0918(f8176, (double)0.0F, (double)0.0F, (double)1.0F, 0.02));
      this.f1287 = (C0918)this.m1867(new C0918(f5982, (double)0.0F, (double)0.0F, (double)3.0F, 0.05));
      this.f3665 = (C0918)this.m1867(new C0918(f3975, (double)0.0F, (double)0.0F, (double)1.0F, 0.02));
      this.f4125 = (C0918)this.m1867(new C0918(f7828, (double)0.0F, (double)0.0F, (double)1.0F, 0.05));
      this.f2521 = (C0918)this.m1867(new C0918(f4609, (double)800.0F, (double)100.0F, (double)2000.0F, (double)10.0F));
      this.f7339 = (C0918)this.m1867(new C0918(f2812, (double)0.0F, (double)0.0F, (double)2.0F, 0.05));
      this.f4952 = (C0918)this.m1867(new C0918(f5487, 0.6, (double)0.0F, (double)1.0F, 0.05));
      this.f1547 = (C0918)this.m1867(new C0918(f1953, (double)1.5F, (double)0.5F, (double)4.0F, 0.1, f5866));
      this.f5342 = (C0918)this.m1867(new C0918(f6306, (double)0.0F, (double)0.0F, (double)1.0F, 0.05));
      this.f8146 = (C0918)this.m1867(new C0918(f2728, (double)12.0F, (double)1.0F, (double)40.0F, (double)1.0F));
      this.f6505 = (C0918)this.m1867(new C0918(f8469, (double)1.0F, (double)0.0F, (double)5.0F, 0.1, f0832));
      this.f4323 = (C0918)this.m1867(new C0918(f4348, (double)0.0F, (double)0.0F, (double)1.0F, 0.05));
      this.f0619 = (C0918)this.m1867(new C0918(f3051, (double)0.0F, (double)0.0F, (double)1.0F, 0.05));
      this.f1644 = f5026;
      f3699 = this;
      this.f4548.m1426(() -> this.f3104.m2298() > 0.001F);
      C0702 var10000 = this.f6981;
      C0365 var10001 = this.f1817;
      Objects.requireNonNull(var10001);
      var10000.m1426(var10001::m0946);
      var10000 = this.f5538;
      var10001 = this.f1817;
      Objects.requireNonNull(var10001);
      var10000.m1426(var10001::m0946);
      C0918 var2 = this.f4577;
      var10001 = this.f1817;
      Objects.requireNonNull(var10001);
      var2.m1426(var10001::m0946);
      this.f5981.m1426(() -> this.f3020.m2298() > 0.001F);
      this.f1529.m1426(() -> this.f3020.m2298() > 0.001F);
      this.f4952.m1426(() -> this.f7339.m2298() > 0.001F);
      this.f1547.m1426(() -> this.f7339.m2298() > 0.001F);
      this.f8146.m1426(() -> this.f5342.m2298() > 0.001F);
      this.f6505.m1426(() -> this.f5342.m2298() > 0.001F);
      this.f2521.m1426(() -> this.f4125.m2298() > 0.001F);
   }

   public String m1624() {
      return (String)this.f3274.m1445();
   }

   protected void m0250() {
   }

   protected void m2067() {
      this.f2379 = false;
   }

   public static void m2895(class_310 var0, class_9920 var1) {
      C0087 var2 = f3699;
      if (var2 != null && var2.m1868() && !var2.f2379 && var0.field_1687 != null) {
         if (!C0737.m0004()) {
            C0737.m0665(f5759, f8503);
         } else {
            try {
               class_276 var3 = var0.method_1522();
               if (var3 == null || var1 == null || var3.field_1482 <= 0 || var3.field_1481 <= 0) {
                  return;
               }

               var2.m0099();
               var2.m1562(var0);
               if (var2.f4621 == null || var2.f6429 == null) {
                  return;
               }

               var2.m0896(var3.field_1482, var3.field_1481);
               var2.f4621.method_1258(var3, var1);
            } catch (Throwable var4) {
               Events.f4280.error(f1557, var4);
               var2.f2379 = true;
            }

         }
      }
   }

   private void m1562(class_310 var1) {
      if (this.f4621 == null && !this.f2379) {
         try {
            if (f8249 == null) {
               f8249 = new class_11278(f5730, 0.1F, 1000.0F, false);
            }

            ArrayList var2 = new ArrayList(12);

            for(int var3 = 0; var3 < 12; ++var3) {
               var2.add(new class_11287.class_11295(new Vector4f(0.0F)));
            }

            class_9962 var11 = m0423(var2);
            class_279 var4 = class_279.method_1256(var11, var1.method_1531(), Set.of(class_279.field_53104), Events.m2817(f5730), f8249);
            GpuBuffer var5 = RenderSystem.getDevice().createBuffer(() -> f5098, 130, 192L);

            for(class_283 var7 : ((MixinMc_279)var4).sakura$passes()) {
               Map var8 = ((MixinMc_283)var7).sakura$uniformBuffers();
               GpuBuffer var9 = (GpuBuffer)var8.get(f5871);
               if (var9 != null) {
                  var8.put(f5871, var5);
                  var9.close();
               }
            }

            this.f4621 = var4;
            this.f6429 = var5;
         } catch (Throwable var10) {
            Events.f4280.error(f8494, var10);
            this.f2379 = true;
         }

      }
   }

   private static class_9962 m0423(List var0) {
      class_2960 var1 = class_279.field_53104;
      class_2960 var2 = Events.m2817(f0262);
      class_9962.class_9967 var3 = new class_9962.class_9967(class_2960.method_60656(f2450), Events.m2817(f0678), List.of(new class_9962.class_9968(f1022, var1, false, false)), var2, Map.of(f5871, var0));
      class_9962.class_9967 var4 = new class_9962.class_9967(class_2960.method_60656(f2450), Events.m2817(BLVZotEJVQJd), List.of(new class_9962.class_9968(f1022, var2, false, false)), var1, Map.of());
      Map var5 = Map.of(var2, new class_9962.class_9966(Optional.empty(), Optional.empty(), false, 0));
      return new class_9962(var5, List.of(var3, var4));
   }

   private void m0896(int var1, int var2) {
      if (this.f6429 != null) {
         float var3 = this.f6313.m0946() ? (float)(C0705.m1166() % (double)3600.0F) : 0.0F;
         float var4 = (float)Math.toRadians((double)this.f7694.m2298());
         float[] var5 = m2861(this.f4548.m0222());
         float[] var6 = m2861(this.f6981.m0222());
         float[] var7 = m2861(this.f5538.m0222());
         CommandEncoder var8 = RenderSystem.getDevice().createCommandEncoder();
         GpuBuffer.MappedView var9 = var8.mapBuffer(this.f6429, false, true);

         try {
            Std140Builder var10 = Std140Builder.intoBuffer(var9.data());
            var10.putVec4(this.f1499.m2298(), this.f6504.m2298(), this.f7663.m2298(), this.f4792.m2298());
            var10.putVec4(this.f0975.m2298(), this.f3659.m2298(), this.f5198.m2298(), this.f0950.m2298());
            var10.putVec4(this.f7626.m2298(), var4, this.f3104.m2298(), this.f3020.m2298());
            var10.putVec4(this.f5981.m2298(), this.f1529.m2298(), this.f4876.m2298(), this.f1631.m2298());
            var10.putVec4(this.f1760.m2298(), this.f1287.m2298(), this.f3665.m2298(), this.f4125.m2298());
            var10.putVec4(this.f2521.m2298(), this.f7339.m2298(), this.f4952.m2298(), this.f1547.m2298());
            var10.putVec4(this.f5342.m2298(), this.f8146.m2298(), this.f6505.m2298(), this.f4323.m2298());
            var10.putVec4(this.f0619.m2298(), this.f5207.m2298(), this.f4577.m2298(), var3);
            var10.putVec4(var5[0], var5[1], var5[2], this.f1817.m0946() ? 1.0F : 0.0F);
            var10.putVec4(var6[0], var6[1], var6[2], 0.0F);
            var10.putVec4(var7[0], var7[1], var7[2], 0.0F);
            var10.putVec4((float)var1, (float)var2, 0.0F, 0.0F);
         } catch (Throwable var13) {
            if (var9 != null) {
               try {
                  var9.close();
               } catch (Throwable var12) {
                  var13.addSuppressed(var12);
               }
            }

            throw var13;
         }

         if (var9 != null) {
            var9.close();
         }

      }
   }

   private static float[] m2861(int var0) {
      return new float[]{(float)(var0 >> 16 & 255) / 255.0F, (float)(var0 >> 8 & 255) / 255.0F, (float)(var0 & 255) / 255.0F};
   }

   private void m0099() {
      String var1 = (String)this.f3274.m1445();
      if (!var1.equals(this.f1644)) {
         this.f1644 = var1;
         if (!var1.equals(f5026)) {
            this.m3299();
            byte var3 = -1;
            switch (var1.hashCode()) {
               case -692503587:
                  if (var1.equals(f0009)) {
                     var3 = 0;
                  }
                  break;
               case 2433738:
                  if (var1.equals(f1643)) {
                     var3 = 4;
                  }
                  break;
               case 65290811:
                  if (var1.equals(f8343)) {
                     var3 = 5;
                  }
                  break;
               case 66295779:
                  if (var1.equals(f6565)) {
                     var3 = 3;
                  }
                  break;
               case 315109239:
                  if (var1.equals(f2977)) {
                     var3 = 6;
                  }
                  break;
               case 334573217:
                  if (var1.equals(f4159)) {
                     var3 = 1;
                  }
                  break;
               case 986273059:
                  if (var1.equals(f6663)) {
                     var3 = 2;
                  }
            }

            switch (var3) {
               case 0:
                  this.f7663.m1314(1.15);
                  this.f3659.m1314(0.95);
                  this.f0950.m1314(0.1);
                  this.f7626.m1314(-0.04);
                  this.f3020.m1314(0.4);
                  this.f7339.m1314(0.3);
                  this.f4952.m1314(0.7);
                  break;
               case 1:
                  this.f1817.m1314(true);
                  this.f6981.m1314(-14022070);
                  this.f5538.m1314(-16718337);
                  this.f4577.m1314(0.6);
                  this.f3659.m1314(1.3);
                  this.f7694.m1314((double)300.0F);
                  this.f7339.m1314(0.45);
                  this.f4952.m1314(0.55);
                  this.f3020.m1314((double)0.25F);
                  break;
               case 2:
                  this.f4125.m1314((double)0.5F);
                  this.f2521.m1314((double)600.0F);
                  this.f4876.m1314((double)0.25F);
                  this.f1631.m1314(0.15);
                  this.f3020.m1314((double)0.5F);
                  this.f7663.m1314(1.1);
                  this.f1760.m1314(0.12);
                  break;
               case 3:
                  this.f7339.m1314(0.8);
                  this.f4952.m1314(0.45);
                  this.f1547.m1314(2.2);
                  this.f3659.m1314(1.15);
                  this.f6504.m1314(1.05);
                  this.f3020.m1314(0.3);
                  this.f3665.m1314(0.05);
                  break;
               case 4:
                  this.f3659.m1314((double)0.0F);
                  this.f7663.m1314(1.4);
                  this.f3020.m1314(0.6);
                  this.f3665.m1314(0.15);
                  break;
               case 5:
                  this.f4323.m1314(0.6);
                  this.f3659.m1314(1.4);
                  this.f1287.m1314(1.2);
                  this.f7663.m1314(1.2);
                  break;
               case 6:
                  this.f1817.m1314(true);
                  this.f6981.m1314(-16774566);
                  this.f5538.m1314(-50432);
                  this.f4577.m1314((double)1.0F);
                  this.f3659.m1314(1.2);
                  this.f7663.m1314(1.15);
            }

         }
      }
   }

   private void m3299() {
      for(C0739 var2 : this.m2094()) {
         if (var2 != this.f3274 && var2 != this.f5207 && var2 != this.f6313) {
            var2.m1753();
         }
      }

   }

   static {
      f8455 = f5887[0];
      f5103 = f5887[1];
      f4411 = f5887[2];
      f7186 = f5887[3];
      f4134 = f5887[4];
      f2352 = f5887[5];
      f7734 = f5887[6];
      f0455 = f5887[7];
      f5442 = f5887[8];
      f0041 = f5887[9];
      f1688 = f5887[10];
      f4034 = f5887[11];
      f2168 = f5887[12];
      f1258 = f5887[13];
      f3159 = f5887[14];
      f6316 = f5887[15];
      f2634 = f5887[16];
      f2881 = f5887[17];
      VffiuyVshJDTVEdbypHx = f5887[18];
      f0027 = f5887[19];
      f7080 = f5887[20];
      f6106 = f5887[21];
      f8357 = f5887[22];
      f0334 = f5887[23];
      f7949 = f5887[24];
      f7046 = f5887[25];
      f5998 = f5887[26];
      f2260 = f5887[27];
      f7979 = f5887[28];
      f7998 = f5887[29];
      f8336 = f5887[30];
      f8238 = f5887[31];
      f6930 = f5887[32];
      f4650 = f5887[33];
      f1722 = f5887[34];
      f7463 = f5887[35];
      f1951 = f5887[36];
      f3410 = f5887[37];
      f1322 = f5887[38];
      f5633 = f5887[39];
      f3973 = f5887[40];
      f3534 = f5887[41];
      f6766 = f5887[42];
      f2421 = f5887[43];
      f6954 = f5887[44];
      f4402 = f5887[45];
      f1133 = f5887[46];
      f2622 = f5887[47];
      f7027 = f5887[48];
      f7257 = f5887[49];
      f5182 = f5887[50];
      f0960 = f5887[51];
      f5080 = f5887[52];
      f6032 = f5887[53];
      f1630 = f5887[54];
      f4238 = f5887[55];
      f0097 = f5887[56];
      f7637 = f5887[57];
      f8042 = f5887[58];
      f4944 = f5887[59];
      f3695 = f5887[60];
      f6115 = f5887[61];
      f5355 = new String[]{f8455, f5103, f4411, f7186, f4134, f2352, f7734, f0455, f5442, f0041, f1688, f4034, f2168, f1258, f3159, f6316, f2634, f2881, VffiuyVshJDTVEdbypHx, f0027, f7080, f6106, f8357, f0334, f7949, f7046, f5998, f2260, f7979, f7998, f8336, f8238, f6930, f4650, f1722, f7463, f1951, f3410, f1322, f5633, f3973, f3534, f6766, f2421, f6954, f4402, f1133, f2622, f7027, f7257, f5182, f0960, f5080, f6032, f1630, f4238, f0097, f7637, f8042, f4944, f3695, f6115};
      f8072 = f5355[0];
      f7943 = f5355[1];
      f2124 = f5355[2];
      f5026 = f5355[3];
      f0009 = f5355[4];
      f4159 = f5355[5];
      f6663 = f5355[6];
      f6565 = f5355[7];
      f1643 = f5355[8];
      f8343 = f5355[9];
      f2977 = f5355[10];
      f0650 = f5355[11];
      f3405 = f5355[12];
      f2275 = f5355[13];
      f0832 = f5355[14];
      f5261 = f5355[15];
      f8060 = f5355[16];
      f4436 = f5355[17];
      f2655 = f5355[18];
      f4501 = f5355[19];
      f2272 = f5355[20];
      KHobtCQJwpuvMWmiBQWx = f5355[21];
      f1525 = f5355[22];
      f2178 = f5355[23];
      f2620 = f5355[24];
      f7220 = f5355[25];
      f0968 = f5355[26];
      f8231 = f5355[27];
      f5049 = f5355[28];
      FDgtnfiKLtrpz = f5355[29];
      mpNCBECHMdLFp = f5355[30];
      f6350 = f5355[31];
      f6784 = f5355[32];
      f1962 = f5355[33];
      f8195 = f5355[34];
      f7933 = f5355[35];
      f8176 = f5355[36];
      f5982 = f5355[37];
      f3975 = f5355[38];
      f7828 = f5355[39];
      f4609 = f5355[40];
      f2812 = f5355[41];
      f5487 = f5355[42];
      f1953 = f5355[43];
      f5866 = f5355[44];
      f6306 = f5355[45];
      f2728 = f5355[46];
      f8469 = f5355[47];
      f4348 = f5355[48];
      f3051 = f5355[49];
      f5759 = f5355[50];
      f8503 = f5355[51];
      f1557 = f5355[52];
      f5730 = f5355[53];
      f5871 = f5355[54];
      f8494 = f5355[55];
      f0262 = f5355[56];
      f2450 = f5355[57];
      f0678 = f5355[58];
      f1022 = f5355[59];
      BLVZotEJVQJd = f5355[60];
      f5098 = f5355[61];
   }

   // $FF: synthetic method
   private static int m0684(int var0) {
      return var0 ^ 69747064;
   }

   // $FF: synthetic method
   private static int m0551(int var0) {
      return var0 ^ -1486304504;
   }
}
