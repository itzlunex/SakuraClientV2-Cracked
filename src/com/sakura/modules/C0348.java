package com.sakura.modules;

import com.sakura.gui.C0227;
import com.sakura.internal.jkEQWvsyyaqTw;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.render.C0574;
import net.minecraft.class_1297;

public final class C0348 extends C0275 {
   private final C0918 f5667;
   private final C0918 f8301;
   private final C0365 f0631;
   private final C0918 f3331;
   private final C0365 f1177;
   private final C0365 f0316;
   private final C0365 f4187;
   private final C0365 f7393;
   private final C0365 f2287;
   private long f6529;
   // $FF: synthetic field
   private static final String[] f4859;
   // $FF: synthetic field
   private static final String f6288;
   // $FF: synthetic field
   private static final String f2070;
   // $FF: synthetic field
   private static final String f7558;
   // $FF: synthetic field
   private static final String f4225;
   // $FF: synthetic field
   private static final String f0655;
   // $FF: synthetic field
   private static final String f5811;
   // $FF: synthetic field
   private static final String f0062;
   // $FF: synthetic field
   private static final String f2156;
   // $FF: synthetic field
   private static final String f6561;
   // $FF: synthetic field
   private static final String f8403;
   // $FF: synthetic field
   private static final String f0606;
   // $FF: synthetic field
   private static final String f6970;
   // $FF: synthetic field
   private static final int f6675 = -162130339;
   // $FF: synthetic field
   private static final int f6417 = -39205791;
   // $FF: synthetic field
   private static final int f2393 = 35893074;
   // $FF: synthetic field
   private static final String[] f5642 = new String[]{"Triggerbot", "Attacks the entity under your crosshair when the attack cooldown is ready", "Range", "Delay", "ms", "Respect Cooldown", "Cooldown", "Players", "Mobs", "Invisible", "Visible Only", "Weapon Only"};
   // $FF: synthetic field
   private static final String f5457;
   // $FF: synthetic field
   private static final String f8319;
   // $FF: synthetic field
   private static final String f3098;
   // $FF: synthetic field
   private static final String f6943;
   // $FF: synthetic field
   private static final String f4565;
   // $FF: synthetic field
   private static final String f0941;
   // $FF: synthetic field
   private static final String f0482;
   // $FF: synthetic field
   private static final String f3235;
   // $FF: synthetic field
   private static final String f4326;
   // $FF: synthetic field
   private static final String f3571;
   // $FF: synthetic field
   private static final String f8396;
   // $FF: synthetic field
   private static final String f2746;

   public C0348() {
      super(f6288, f2070, C0574.s);
      this.f5667 = (C0918)this.m1867(new C0918(f7558, (double)3.5F, (double)3.0F, (double)6.0F, 0.1));
      this.f8301 = (C0918)this.m1867(new C0918(f4225, (double)60.0F, (double)0.0F, (double)500.0F, (double)5.0F, f0655));
      this.f0631 = (C0365)this.m1867(new C0365(f5811, true));
      this.f3331 = (C0918)this.m1867(new C0918(f0062, 0.9, (double)0.5F, (double)1.0F, 0.05));
      this.f1177 = (C0365)this.m1867(new C0365(f2156, true));
      this.f0316 = (C0365)this.m1867(new C0365(f6561, true));
      this.f4187 = (C0365)this.m1867(new C0365(f8403, false));
      this.f7393 = (C0365)this.m1867(new C0365(f0606, true));
      this.f2287 = (C0365)this.m1867(new C0365(f6970, true));
      this.f3331.m1426(() -> !this.f0631.m0946());
      this.f8301.m1426(() -> !this.f0631.m0946());
   }

   public void m1252() {
      if (C0420.m2327() != null) {
         class_1297 var1 = C0420.m1434().field_1692;
         if (var1 != null && C0420.m0603(var1, this.f1177.m0946(), this.f0316.m0946(), this.f4187.m0946(), this.f7393.m0946(), (double)this.f5667.m2298()) && (!this.f2287.m0946() || C0420.m0062(C0420.m2327().method_6047()))) {
            if (this.f0631.m0946()) {
               if (!(C0420.m2327().method_7261(0.0F) >= 1.0F)) {
                  return;
               }
            } else if (!C0420.m0066(C0420.m2327(), this.f3331.m2298())) {
               return;
            }

            long var2 = System.currentTimeMillis();
            if (this.f0631.m0946() || var2 - this.f6529 >= (long)this.f8301.m2298()) {
               C0227.neKDFHYAqLNK(var1, this.f0631.m0946());
               this.f6529 = var2;
            }
         }
      }

   }

   static {
      f5457 = f5642[0];
      f8319 = f5642[1];
      f3098 = f5642[2];
      f6943 = f5642[3];
      f4565 = f5642[4];
      f0941 = f5642[5];
      f0482 = f5642[6];
      f3235 = f5642[7];
      f4326 = f5642[8];
      f3571 = f5642[9];
      f8396 = f5642[10];
      f2746 = f5642[11];
      f4859 = new String[]{f5457, f8319, f3098, f6943, f4565, f0941, f0482, f3235, f4326, f3571, f8396, f2746};
      f6288 = f4859[0];
      f2070 = f4859[1];
      f7558 = f4859[2];
      f4225 = f4859[3];
      f0655 = f4859[4];
      f5811 = f4859[5];
      f0062 = f4859[6];
      f2156 = f4859[7];
      f6561 = f4859[8];
      f8403 = f4859[9];
      f0606 = f4859[10];
      f6970 = f4859[11];
   }

   // $FF: synthetic method
   private static int m1780(int var0) {
      return var0 ^ -281620369;
   }

   // $FF: synthetic method
   private static int m0311(int var0) {
      return var0 ^ 900980933;
   }

   // $FF: synthetic method
   private static int m0410(int var0) {
      return var0 ^ -1262104555;
   }
}
