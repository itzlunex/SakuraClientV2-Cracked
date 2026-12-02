package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.worldutil.C0737;
import com.sakura.internal.C0176;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.events.Events;
import com.sakura.mixins.MixinMc_1536;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import com.sakura.shaders.C1039;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1536;
import net.minecraft.class_332;

public class C0612 extends C0608 {
   public static C0612 f5226;
   private final C0365 f6283;
   private final C0365 f5309;
   private final C0365 f1691;
   private final C0365 f5806;
   private final C0918 f2079;
   private boolean f0618;
   private boolean f3384;
   private float f7452;
   private float f4009;
   private int vvegvdMzspsgBFhD;
   private int f1996;
   // $FF: synthetic field
   private static final String[] f3874;
   // $FF: synthetic field
   private static final String f1574;
   // $FF: synthetic field
   private static final String f5436;
   // $FF: synthetic field
   private static final String f5329;
   // $FF: synthetic field
   private static final String f0067;
   // $FF: synthetic field
   private static final String f3432;
   // $FF: synthetic field
   private static final String f2452;
   // $FF: synthetic field
   private static final String f4076;
   // $FF: synthetic field
   private static final String f1559;
   // $FF: synthetic field
   private static final String f1337;
   // $FF: synthetic field
   private static final String f6975;
   // $FF: synthetic field
   private static final String f7984;
   // $FF: synthetic field
   private static final String f2597;
   // $FF: synthetic field
   private static final String byoojrGZZWHCs;
   // $FF: synthetic field
   private static final int f0919 = 801668072;
   // $FF: synthetic field
   private static final int f4240 = -757048325;
   // $FF: synthetic field
   private static final int f8151 = 2093926086;
   // $FF: synthetic field
   private static final String[] f1961 = new String[]{"Fishing FX", "Bite effects and a fish catch counter", "Bite Text", "Splash Ring", "Hook Glow", "Hook Marker", "Text Scale", "x", "\u0001/\u0001", "fishing-accessor", "[Sakura] Fishing FX: could not read bite state through the accessor: \u0001", "FishingFx accessor error", "BITE!"};
   // $FF: synthetic field
   private static final String f1077;
   // $FF: synthetic field
   private static final String f8108;
   // $FF: synthetic field
   private static final String f2874;
   // $FF: synthetic field
   private static final String f7282;
   // $FF: synthetic field
   private static final String f0670;
   // $FF: synthetic field
   private static final String AoQBsovoxaZpvmYEUQ;
   // $FF: synthetic field
   private static final String f0965;
   // $FF: synthetic field
   private static final String f2141;
   // $FF: synthetic field
   private static final String f7999;
   // $FF: synthetic field
   private static final String f4458;
   // $FF: synthetic field
   private static final String f5657;
   // $FF: synthetic field
   private static final String f6245;
   // $FF: synthetic field
   private static final String f7196;

   public C0612() {
      super(f1574, f5436, C0418.a, C0574.M);
      this.f6283 = (C0365)this.m1867(new C0365(f5329, true));
      this.f5309 = (C0365)this.m1867(new C0365(f0067, true));
      this.f1691 = (C0365)this.m1867(new C0365(f3432, true));
      this.f5806 = (C0365)this.m1867(new C0365(f2452, true));
      this.f2079 = (C0918)this.m1867(new C0918(f4076, (double)1.0F, (double)0.5F, (double)2.5F, 0.05, f1559));
      this.f7452 = -100.0F;
      this.f4009 = -100.0F;
      f5226 = this;
   }

   public String m1624() {
      return this.f1996 + this.vvegvdMzspsgBFhD;
   }

   protected void m0250() {
      this.f0618 = false;
      this.f3384 = false;
   }

   public static void m0099() {
      if (f5226 != null) {
         f5226.vvegvdMzspsgBFhD = 0;
         f5226.f1996 = 0;
         f5226.f0618 = false;
         f5226.f3384 = false;
      }

   }

   public void m1252() {
      if (f2862.field_1724 != null && f2862.field_1687 != null) {
         class_1536 var1 = f2862.field_1724.field_7513;
         if (var1 != null && !var1.method_31481()) {
            if (!this.f0618) {
               ++this.vvegvdMzspsgBFhD;
               this.f0618 = true;
               this.f3384 = false;
            }

            boolean var2 = false;

            try {
               var2 = ((MixinMc_1536)var1).sakura$hookCountdown() > 0;
            } catch (Throwable var4) {
               C0737.m0665(f6975, String.valueOf(var4).makeConcatWithConstants<invokedynamic>(String.valueOf(var4)));
               Events.f4280.error(f2597, var4);
               this.f3384 = false;
               return;
            }

            if (var2 && !this.f3384) {
               this.f7452 = (float)C0705.m1166();
            }

            if (!var2 && this.f3384) {
               this.f4009 = (float)C0705.m1166();
            }

            this.f3384 = var2;
         } else {
            if (this.f0618 && ((float)C0705.m1166() - this.f4009 < 4.0F || this.f3384)) {
               ++this.f1996;
            }

            this.f0618 = false;
            this.f3384 = false;
         }
      } else {
         this.f0618 = false;
         this.f3384 = false;
      }
   }

   public void m0925(WorldRenderContext var1, float var2) {
      if (f2862.field_1724 != null) {
         class_1536 var3 = f2862.field_1724.field_7513;
         if (var3 != null) {
            double var4 = var3.method_23317();
            double var6 = var3.method_23318();
            double var8 = var3.method_23321();
            if (this.f5806.m0946() && !this.f3384) {
               C0327.m1911(C0760.a, var4, var6 + 0.2, var8, 0.45F, 0.0F, C0067.m0399(-8519702, 0.35F), true);
            }

            if (this.f3384) {
               float var10 = (float)C0705.m1166() - this.f7452;
               if (this.f5309.m0946()) {
                  float var11 = 0.3F + var10 * 1.4F;
                  float var12 = Math.max(0.0F, 1.0F - var10 / 1.2F);
                  C0327.m0090(var4, var6 + 0.08, var8, var11, 0.09F, C0067.m0399(-8519702, var12 * 0.9F), C0760.a, var10 * 0.6F);
                  C0327.m0090(var4, var6 + 0.08, var8, var11 * 0.6F, 0.07F, C0067.m0399(-1, var12 * 0.7F), C0760.a, -var10 * 0.9F);
               }

               if (this.f1691.m0946()) {
                  float var13 = 0.7F + 0.3F * (float)Math.sin((double)var10 * (double)25.0F);
                  C0327.m1911(C0760.a, var4, var6 + (double)0.25F, var8, 0.9F * var13, 0.0F, C0067.m0399(-9907, 0.75F), true);
                  C0327.m1911(C0760.c, var4, var6 + 0.3, var8, 0.35F * var13, var10 * 3.0F, C0067.m0399(-1, 0.9F), true);
               }

            }
         }
      }
   }

   public void m1804(class_332 var1, float var2) {
      if (this.f6283.m0946() && f2862.field_1724 != null) {
         float var3 = (float)C0705.m1166();
         float var4 = this.f3384 ? var3 : this.f4009;
         float var5 = var3 - (this.f3384 ? this.f7452 : var4);
         float var6 = this.f3384 ? 60.0F : 1.5F;
         if (!(var5 > var6)) {
            float var7 = this.f3384 ? 1.0F : Math.max(0.0F, 1.0F - var5 / 1.5F);
            float var8 = this.f3384 ? 1.0F + 0.25F * (1.0F - Math.min(1.0F, var5 / 0.18F)) : 1.0F;
            float var9 = this.f2079.m2298() * var8;
            float var10 = (float)f2862.method_22683().method_4486();
            float var11 = (float)f2862.method_22683().method_4502();
            var1.method_51448().pushMatrix();
            var1.method_51448().translate(var10 / 2.0F, var11 * 0.62F);
            var1.method_51448().scale(var9, var9);
            C1039.m2397(var7);
            C1039.m0363(var1, byoojrGZZWHCs, 0.7F, 0.7F, 16.0F, -1442840576, true);
            C1039.m0363(var1, byoojrGZZWHCs, 0.0F, 0.0F, 16.0F, -9907, true);
            C1039.m0792();
            var1.method_51448().popMatrix();
         }
      }
   }

   static {
      f1077 = f1961[0];
      f8108 = f1961[1];
      f2874 = f1961[2];
      f7282 = f1961[3];
      f0670 = f1961[4];
      AoQBsovoxaZpvmYEUQ = f1961[5];
      f0965 = f1961[6];
      f2141 = f1961[7];
      f7999 = f1961[8];
      f4458 = f1961[9];
      f5657 = f1961[10];
      f6245 = f1961[11];
      f7196 = f1961[12];
      f3874 = new String[]{f1077, f8108, f2874, f7282, f0670, AoQBsovoxaZpvmYEUQ, f0965, f2141, f7999, f4458, f5657, f6245, f7196};
      f1574 = f3874[0];
      f5436 = f3874[1];
      f5329 = f3874[2];
      f0067 = f3874[3];
      f3432 = f3874[4];
      f2452 = f3874[5];
      f4076 = f3874[6];
      f1559 = f3874[7];
      f1337 = f3874[8];
      f6975 = f3874[9];
      f7984 = f3874[10];
      f2597 = f3874[11];
      byoojrGZZWHCs = f3874[12];
   }

   // $FF: synthetic method
   private static CallSite m3170(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f3874[var3] + var4;
   }

   // $FF: synthetic method
   private static int m0400(int var0) {
      return var0 ^ 280577229;
   }

   // $FF: synthetic method
   private static int m1541(int var0) {
      return var0 ^ 270403581;
   }

   // $FF: synthetic method
   private static int m0767(int var0) {
      return var0 ^ 262960751;
   }
}
