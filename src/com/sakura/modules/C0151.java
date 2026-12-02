package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.internal.C0237;
import com.sakura.util.C0365;
import com.sakura.events.Events;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import com.sakura.shaders.C1039;
import java.util.Locale;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_332;

public class C0151 extends C0977 {
   private final C0365 f0307;
   private final C0365 f2809;
   private boolean f4470;
   private double f6279;
   private double f3141;
   private double f4499;
   private String f3202;
   private boolean f1775;
   // $FF: synthetic field
   private static final String[] f2122;
   // $FF: synthetic field
   private static final String f8055;
   // $FF: synthetic field
   private static final String f7749;
   // $FF: synthetic field
   private static final String f4552;
   // $FF: synthetic field
   private static final String f7627;
   // $FF: synthetic field
   private static final String fDVjFENLxDkbtfwmyznz;
   // $FF: synthetic field
   private static final String f3856;
   // $FF: synthetic field
   private static final String f7628;
   // $FF: synthetic field
   private static final String f5290;
   // $FF: synthetic field
   private static final String f3955;
   // $FF: synthetic field
   private static final String f7712;
   // $FF: synthetic field
   private static final String f8388;
   // $FF: synthetic field
   private static final String f3163;
   // $FF: synthetic field
   private static final String f5745;
   // $FF: synthetic field
   private static final int f4820 = 294441059;
   // $FF: synthetic field
   private static final int f6655 = 1798558706;
   // $FF: synthetic field
   private static final String[] f2928 = new String[]{"Death Point", "Mark the location of your last death", "Show Beam", "Clear Point", "", "123m", "?", "100  64  -200", "another dimension", "%.1fkm", "%.0fm", "%.0f  %.0f  %.0f", "Death"};
   // $FF: synthetic field
   private static final String tQYJVfdrXJni;
   // $FF: synthetic field
   private static final String f7336;
   // $FF: synthetic field
   private static final String f4223;
   // $FF: synthetic field
   private static final String f6256;
   // $FF: synthetic field
   private static final String f0577;
   // $FF: synthetic field
   private static final String f6546;
   // $FF: synthetic field
   private static final String f3629;
   // $FF: synthetic field
   private static final String f1342;
   // $FF: synthetic field
   private static final String f3254;
   // $FF: synthetic field
   private static final String f7762;
   // $FF: synthetic field
   private static final String f3204;
   // $FF: synthetic field
   private static final String f3628;
   // $FF: synthetic field
   private static final String f2299;

   public C0151() {
      super(f8055, f7749, C0574.t, 0.0F, 0.8F);
      this.f0307 = (C0365)this.m1867(new C0365(f4552, true));
      this.f2809 = (C0365)this.m1867(new C0365(f7627, false));
      this.f3202 = fDVjFENLxDkbtfwmyznz;
   }

   public void m1252() {
      if (this.f2809.m0946()) {
         this.f2809.m1314(false);
         this.f4470 = false;
      }

      if (f2862.field_1724 != null && f2862.field_1687 != null) {
         boolean var1 = f2862.field_1724.method_29504();
         if (var1 && !this.f1775) {
            this.f4470 = true;
            this.f6279 = f2862.field_1724.method_23317();
            this.f3141 = f2862.field_1724.method_23318();
            this.f4499 = f2862.field_1724.method_23321();
            this.f3202 = f2862.field_1687.method_27983().method_29177().toString();
         }

         this.f1775 = var1;
      }
   }

   private boolean m1517() {
      return this.f4470 && f2862.field_1687 != null && f2862.field_1687.method_27983().method_29177().toString().equals(this.f3202);
   }

   public void m0925(WorldRenderContext var1, float var2) {
      if (this.m1868() && this.f0307.m0946() && this.m1517() && f2862.field_1724 != null) {
         if (!(f2862.field_1724.method_5649(this.f6279, this.f3141, this.f4499) < (double)9.0F)) {
            float var3 = C0705.m2298();
            int var4 = Events.m1148().m2586(0.3F);
            C0327.m2492(this.f6279, this.f3141, this.f4499, this.f6279, this.f3141 + (double)40.0F, this.f4499, 0.3F, C0067.m0399(var4, 0.5F));
            C0327.m2879(C0760.j, this.f6279, this.f3141 + 0.05, this.f4499, 2.2F, var3 * 0.8F, C0067.m0399(var4, 0.8F), true);
            double var5 = Math.sin((double)(var3 * 2.0F)) * (double)0.25F;
            C0327.m1911(C0760.a, this.f6279, this.f3141 + 1.6 + var5, this.f4499, 2.4F, 0.0F, C0067.m0399(var4, 0.4F), true);
            C0327.m1911(C0760.k, this.f6279, this.f3141 + 1.6 + var5, this.f4499, 0.9F, (float)Math.sin((double)var3) * 0.1F, C0067.m0399(C0067.m0957(var4, -1, 0.5F), 0.95F), true);
         }
      }
   }

   protected void m1208(class_332 var1, float var2, boolean var3) {
      if (!this.f4470 && !var3) {
         this.f4265 = 80.0F;
         this.f2740 = 18.0F;
      } else {
         String var4;
         String var5;
         if (!var3 && this.m1517() && f2862.field_1724 != null) {
            double var6 = Math.sqrt(f2862.field_1724.method_5649(this.f6279, this.f3141, this.f4499));
            var4 = var6 >= (double)1000.0F ? String.format(Locale.ROOT, f7712, var6 / (double)1000.0F) : String.format(Locale.ROOT, f8388, var6);
            var5 = String.format(Locale.ROOT, f3163, this.f6279, this.f3141, this.f4499);
         } else {
            var4 = var3 ? f3856 : f7628;
            var5 = var3 ? f5290 : (this.f3202.isEmpty() ? f3955 : this.f3202);
         }

         float var9 = Math.max(110.0F, Math.max(C1039.m2190(f5745, 6.5F, true) + C1039.m2190(var4, 6.5F, false), C1039.m2190(var5, 6.5F, false)) + 26.0F);
         float var7 = 11.0F;
         float var8 = var7 * 2.0F + 6.0F;
         m1758(var1, 0.0F, 0.0F, var9, var8);
         C1039.m3243(var1, C0574.t, 6.0F, 5.0F, 8.0F, Events.m1148().m2586(0.0F));
         C1039.m0299(var1, f5745, 18.0F, 3.0F + var7 / 2.0F, 6.5F, -5855570, true);
         C1039.ksbgSHwzHREtLRaYAKGYF(var1, var4, var9 - 7.0F, 3.0F + var7 / 2.0F, 6.5F, -1, true);
         C1039.m0299(var1, var5, 7.0F, 3.0F + var7 + var7 / 2.0F, 6.5F, -5855570, false);
         this.f4265 = var9;
         this.f2740 = var8;
      }
   }

   static {
      tQYJVfdrXJni = f2928[0];
      f7336 = f2928[1];
      f4223 = f2928[2];
      f6256 = f2928[3];
      f0577 = f2928[4];
      f6546 = f2928[5];
      f3629 = f2928[6];
      f1342 = f2928[7];
      f3254 = f2928[8];
      f7762 = f2928[9];
      f3204 = f2928[10];
      f3628 = f2928[11];
      f2299 = f2928[12];
      f2122 = new String[]{tQYJVfdrXJni, f7336, f4223, f6256, f0577, f6546, f3629, f1342, f3254, f7762, f3204, f3628, f2299};
      f8055 = f2122[0];
      f7749 = f2122[1];
      f4552 = f2122[2];
      f7627 = f2122[3];
      fDVjFENLxDkbtfwmyznz = f2122[4];
      f3856 = f2122[5];
      f7628 = f2122[6];
      f5290 = f2122[7];
      f3955 = f2122[8];
      f7712 = f2122[9];
      f8388 = f2122[10];
      f3163 = f2122[11];
      f5745 = f2122[12];
   }

   // $FF: synthetic method
   private static int m0126(int var0) {
      return var0 ^ -1274846050;
   }

   // $FF: synthetic method
   private static int m2182(int var0) {
      return var0 ^ 96785961;
   }
}
