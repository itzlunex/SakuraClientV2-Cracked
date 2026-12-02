package com.sakura.modules;

import com.sakura.worldutil.C0138;
import com.sakura.worldutil.C0705;
import com.sakura.internal.C0264;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.render.C0574;
import net.minecraft.class_3675;

public class C0529 extends C0993 {
   public static C0529 f2933;
   private final C1004 f0216;
   private final C0918 f6012;
   private final C0365 f7128;
   private final C0365 f7986;
   private final C0365 f8365;
   private final C0138 f5615;
   private long f3063;
   private float f7557;
   private float f6311;
   private boolean f6833;
   // $FF: synthetic field
   private static final String[] f5302;
   // $FF: synthetic field
   private static final String f7960;
   // $FF: synthetic field
   private static final String f0550;
   // $FF: synthetic field
   private static final String f5281;
   // $FF: synthetic field
   private static final String f7203;
   // $FF: synthetic field
   private static final String f5195;
   // $FF: synthetic field
   private static final String f6545;
   // $FF: synthetic field
   private static final String f7430;
   // $FF: synthetic field
   private static final String f7942;
   // $FF: synthetic field
   private static final String f2150;
   // $FF: synthetic field
   private static final int f5933 = 27588879;
   // $FF: synthetic field
   private static final int f2338 = -678890644;
   // $FF: synthetic field
   private static final String[] f8126 = new String[]{"Zoom", "Camera zoom with a keybind; hold the key in Hold mode", "Mode", "Hold", "Toggle", "x", "Scroll Adjust", "Smooth", "Cinematic Camera"};
   // $FF: synthetic field
   private static final String f0877;
   // $FF: synthetic field
   private static final String f0536;
   // $FF: synthetic field
   private static final String f3863;
   // $FF: synthetic field
   private static final String f2824;
   // $FF: synthetic field
   private static final String f6449;
   // $FF: synthetic field
   private static final String f5825;
   // $FF: synthetic field
   private static final String f1197;
   // $FF: synthetic field
   private static final String f4880;
   // $FF: synthetic field
   private static final String f2550;

   public C0529() {
      super(f7960, f0550, C0418.e, C0574.i);
      this.f0216 = (C1004)this.m1867(new C1004(f5281, f7203, new String[]{f7203, f5195}));
      this.f6012 = (C0918)this.m1867(new C0918(f7960, (double)3.0F, (double)1.5F, (double)10.0F, 0.1, f6545));
      this.f7128 = (C0365)this.m1867(new C0365(f7430, true));
      this.f7986 = (C0365)this.m1867(new C0365(f7942, true));
      this.f8365 = (C0365)this.m1867(new C0365(f2150, false));
      this.f5615 = new C0138(1.0F, 12.0F);
      this.f3063 = -1L;
      this.f7557 = 1.0F;
      this.f6311 = -1.0F;
      f2933 = this;
   }

   public boolean m1649() {
      return false;
   }

   public void m1853() {
      this.m1693(!this.m1868(), false);
   }

   public String m1624() {
      return this.f6012.m2405();
   }

   protected void m2067() {
      this.f6311 = this.f6012.m2298();
      if (this.f8365.m0946()) {
         f2862.field_1690.field_1914 = true;
         this.f6833 = true;
      }

   }

   protected void m0250() {
      if (this.f6833) {
         f2862.field_1690.field_1914 = false;
         this.f6833 = false;
      }

   }

   public void m1252() {
      if (this.f0216.m0707(f7203) && this.m1025() >= 0 && f2862.field_1755 == null && !class_3675.method_15987(f2862.method_22683(), this.m1025())) {
         this.m1693(false, false);
      }

   }

   public static float m2171() {
      C0529 var0 = f2933;
      if (var0 == null) {
         return 1.0F;
      } else {
         if (var0.f3063 != C0705.m0538()) {
            var0.f3063 = C0705.m0538();
            float var1 = var0.m1868() ? (var0.f6311 > 0.0F ? var0.f6311 : var0.f6012.m2298()) : 1.0F;
            if (var0.f7986.m0946()) {
               var0.f7557 = var0.f5615.m0264(var1);
            } else {
               var0.f5615.m1337(var1);
               var0.f7557 = var1;
            }
         }

         return var0.f7557;
      }
   }

   public static boolean m3297(double var0) {
      C0529 var2 = f2933;
      if (var2 != null && var2.m1868() && var2.f7128.m0946() && var0 != (double)0.0F) {
         float var3 = var2.f6311 > 0.0F ? var2.f6311 : var2.f6012.m2298();
         var2.f6311 = Math.max(1.2F, Math.min(30.0F, var3 * (var0 > (double)0.0F ? 1.15F : 0.86956525F)));
         return true;
      } else {
         return false;
      }
   }

   static {
      f0877 = f8126[0];
      f0536 = f8126[1];
      f3863 = f8126[2];
      f2824 = f8126[3];
      f6449 = f8126[4];
      f5825 = f8126[5];
      f1197 = f8126[6];
      f4880 = f8126[7];
      f2550 = f8126[8];
      f5302 = new String[]{f0877, f0536, f3863, f2824, f6449, f5825, f1197, f4880, f2550};
      f7960 = f5302[0];
      f0550 = f5302[1];
      f5281 = f5302[2];
      f7203 = f5302[3];
      f5195 = f5302[4];
      f6545 = f5302[5];
      f7430 = f5302[6];
      f7942 = f5302[7];
      f2150 = f5302[8];
   }

   // $FF: synthetic method
   private static int m1755(int var0) {
      return var0 ^ -1242965135;
   }

   // $FF: synthetic method
   private static int m2890(int var0) {
      return var0 ^ -431812215;
   }
}
