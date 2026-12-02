package com.sakura.gui;

import com.google.gson.JsonObject;
import com.sakura.internal.C0643;
import com.sakura.shaders.C1039;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_437;

public final class C0497 extends C0520 {
   private final class_437 f5313;
   private final boolean f0466;
   private final String f0521;
   private class_342 f0260;
   private JsonObject f2624;
   private String f3236;
   // $FF: synthetic field
   private static final String[] f1480;
   // $FF: synthetic field
   private static final String f3664;
   // $FF: synthetic field
   private static final String f3883;
   // $FF: synthetic field
   private static final String f4372;
   // $FF: synthetic field
   private static final String f4664;
   // $FF: synthetic field
   private static final String f6001;
   // $FF: synthetic field
   private static final String f6401;
   // $FF: synthetic field
   private static final String f4110;
   // $FF: synthetic field
   private static final String f4559;
   // $FF: synthetic field
   private static final String f4456;
   // $FF: synthetic field
   private static final String f1773;
   // $FF: synthetic field
   private static final String f7733;
   // $FF: synthetic field
   private static final String f0214;
   // $FF: synthetic field
   private static final String f7006;
   // $FF: synthetic field
   private static final String f5315;
   // $FF: synthetic field
   private static final String f0666;
   // $FF: synthetic field
   private static final String f3789;
   // $FF: synthetic field
   private static final String f2811;
   // $FF: synthetic field
   private static final String f4309;
   // $FF: synthetic field
   private static final String[] f3423 = C0643.m3175("f9U3n1OxbgQtL0apeHGk7YpEpgpJ91+Si/F5JTLFLttC6HN283zyMTjnoCRfkxC4DbhO/tlD9cwCSEFd8NrOhdzNE35iUivJ2919rKMsE4tVEQpH0Qg6E3cUKOBtmMtnLribzf+k2+TDz4eqwXxGsbPUYHEEMZ4AIMCRDwXHhHsVifg1gV3zMwqv10RjOdUuLAqNtabr6LGDBgjypJa1kr2REfKXuMh73WJOzWurq5tyoZkM4K5xbtmfEqaVFdUwH6iI40+xcj/lIeHig2rMZwyII0ymAjyDFQHAlC3ra8cp5SdKEzZmi1SvmEJwjMbP6rMDtDFn9tbSm2glB0ds2fGyp99kr4N0QWporF6caNgZwAjB7pn4Q/QefK/Xr/EwDYY7FkcvUaJ3efmUOpcK6baVjJVd8DLNjU8wSdDfOnsOIsZ+RILeY6mV283vgBRZf6xysKVAgox6OKO120XWGNoHJxDzpTQ6asOqCF2Aw30U2IzAZbINx2GIE9EYz0sPJLGQ0UfSqNhPO+abBJCDj+I7Af+0KOxuIIeE2qKyFBFkorNL5097B9TNjaqay5nqcVRjaIZHhqrVqVDF+cYiu0GKTWMZrw2/L5dL6wh4K2+QhVO7c514FrAfq3YwqLL8vic+4VRBeM6MxhODTfti82s33po8i1fFwZH+y2V4iXy2GMJNuwTFOI5KKJoK/Htp7lnAjDoan1cvGVCizrMGn5t0jRGlJQVcXxuHIHIjX3NzSbTdckCNa6OIa3G73gLqdA07ruf+TxFKQGrAyN8ZKuudbsY3l/OZgMWMiUjA+aBVOC3xpq5y8dpU/tUOV2ls4MYGAukCxirXH5+CV4dLyWJsyn1uh2y+/l1XcHqsVFXY4HWCk1c1e5rtzrcBPvF4lqBuXMONw8FuPl8ZSAFuEYmAnwa7wlgPMueI/sAhh84C3+gFyiWTvozv8hN1DRFE9BGahVmriBlO/cnTUAFaqCPnu1ydBPtCfzO8wN9aonKLQ62GMKFr4gdPCijSztymliAt6ng9eHw/1A+RWl2cbx6oU6AFb33XHF+1+gRPymfpXE5G0/kzFj3FitZ/9szXLeBDeFO5VnnY1D6+g1m+h8JaOibzxtn0al7AlDKDvHvXukVWtpG8QJvatKOl+V6sc/dszIeysow02RQ4W/x7wlGXW80smKVOJjwjh86hsZOKjF6Jm4nIkOj9YIuNQIeaR1gRfxHO9VhaNm6JKC5bHmWbAeiKYuKY3b3FxuKSjjlTF0o/anm69+fCTWlInqo9+2pWGTfW1qTfj8a5eNNPpDZynQKi52QUJp/AG+iVjUeqNDUYhN+Fswn0ju0=");
   // $FF: synthetic field
   private static final String f7001;
   // $FF: synthetic field
   private static final String f0240;
   // $FF: synthetic field
   private static final String f4021;
   // $FF: synthetic field
   private static final String f0431;
   // $FF: synthetic field
   private static final String f4311;
   // $FF: synthetic field
   private static final String f6750;
   // $FF: synthetic field
   private static final String f2701;
   // $FF: synthetic field
   private static final String f6070;
   // $FF: synthetic field
   private static final String f0048;
   // $FF: synthetic field
   private static final String f5506;
   // $FF: synthetic field
   private static final String f0035;
   // $FF: synthetic field
   private static final String f6008;
   // $FF: synthetic field
   private static final String f4668;
   // $FF: synthetic field
   private static final String f1913;
   // $FF: synthetic field
   private static final String f7258;
   // $FF: synthetic field
   private static final String f5968;
   // $FF: synthetic field
   private static final String f0503;
   // $FF: synthetic field
   private static final String f0104;

   public C0497(class_437 var1, boolean var2, String var3) {
      super(var1);
      this.f5313 = var1;
      this.f0466 = var2;
      this.f0521 = var3;
      this.f3236 = var2 ? f3664 : f3883;
   }

   protected void method_25426() {
      this.f0260 = (class_342)this.method_37063(new C0095(this.field_22793, 0, 0, 100, 24, class_2561.method_43470(f4372)));
      this.f0260.method_1880(1500000);
      this.f0260.method_1852(this.f0521);
      this.f0260.method_1870(false);
      if (this.f0466) {
         this.f0260.method_1888(false);
      }

      this.f0260.method_1863((var1) -> this.f2624 = null);
      this.method_48265(this.f0260);
   }

   private void m0412(class_332 var1, String var2, int var3, int var4, float var5) {
      C1039.m3188(var1, var2, (float)var3, (float)var4, var5, -1, false);
   }

   private void m2043(class_332 var1, String var2, int var3, int var4, int var5, int var6, int var7) {
      var1.method_71048();
      C1039.m2876(var1, (float)var3, (float)var4, (float)var5, 24.0F, this.m2012(6.0F), var6 >= var3 && var6 < var3 + var5 && var7 >= var4 && var7 < var4 + 24 ? -14013904 : -14540249);
      this.m0412(var1, var2, var3 + 8, var4 + 9, 7.0F);
   }

   protected void m0428(class_332 var1, int var2, int var3, float var4) {
      this.m1559(var1, this.f0466 ? f4664 : f6001, this.f0466 ? f6401 : f4110);
      this.m0412(var1, f4372, this.f4488 + 16, this.f6858 + 62, 7.0F);
      this.m1220(this.f0260, this.f4488 + 16, this.f6858 + 77, this.f2844 - 112, var1, var2, var3);
      this.m2043(var1, this.f0466 ? f4559 : f4456, this.f4488 + this.f2844 - 88, this.f6858 + 77, 72, var2, var3);
      if (!this.f0466) {
         this.m2043(var1, this.f2624 == null ? f1773 : f7733, this.f4488 + 16, this.f6858 + 118, 110, var2, var3);
      }

      this.m2043(var1, f0214, this.f4488 + this.f2844 - 88, this.f6858 + 118, 72, var2, var3);
      this.m0412(var1, C1039.m2984(this.f3236, (float)(this.f2844 - 32), 6.5F, false), this.f4488 + 16, this.f6858 + 164, 6.5F);
   }

   private boolean m2439(class_11909 var1, int var2, int var3, int var4) {
      return var1.comp_4798() >= (double)var2 && var1.comp_4798() < (double)(var2 + var4) && var1.comp_4799() >= (double)var3 && var1.comp_4799() < (double)(var3 + 24);
   }

   protected boolean m1511(class_11909 var1, boolean var2) {
      if (this.m2439(var1, this.f4488 + this.f2844 - 88, this.f6858 + 77, 72)) {
         if (this.f0466) {
            this.field_22787.field_1774.method_1455(this.f0260.method_1882());
            this.f3236 = f7006;
         } else {
            String var5 = this.field_22787.field_1774.method_1460();
            if (var5.length() > 1500000) {
               this.f3236 = f5315;
            } else {
               this.f0260.method_1852(var5);
            }
         }

         return true;
      } else if (this.m2439(var1, this.f4488 + this.f2844 - 88, this.f6858 + 118, 72)) {
         this.method_25419();
         return true;
      } else if (!this.f0466 && this.m2439(var1, this.f4488 + 16, this.f6858 + 118, 110)) {
         if (this.f2624 != null) {
            try {
               C0640.m2442(this.f2624);
               this.f3236 = f0666;
               this.f2624 = null;
            } catch (Exception var4) {
               this.f3236 = var4.getMessage().makeConcatWithConstants<invokedynamic>(var4.getMessage());
            }
         } else {
            String var3 = this.f0260.method_1882();
            this.f3236 = f2811;
            ClientEvents.f6369.execute(() -> {
               try {
                  JsonObject var2 = C0565.m2846(var3);
                  this.field_22787.execute(() -> {
                     if (this.f0260.method_1882().equals(var3)) {
                        this.f2624 = var2;
                        this.f3236 = C0640.m0202(var2);
                     }
                  });
               } catch (Exception var3x) {
                  this.field_22787.execute(() -> this.f3236 = var3x.getMessage().makeConcatWithConstants<invokedynamic>(var3x.getMessage()));
               }

            });
         }

         return true;
      } else {
         return this.m1976(var1, var2);
      }
   }

   public void method_25419() {
      this.field_22787.method_1507(this.f5313);
   }

   public boolean method_25421() {
      return false;
   }

   static {
      f7001 = f3423[0];
      f0240 = f3423[1];
      f4021 = f3423[2];
      f0431 = f3423[3];
      f4311 = f3423[4];
      f6750 = f3423[5];
      f2701 = f3423[6];
      f6070 = f3423[7];
      f0048 = f3423[8];
      f5506 = f3423[9];
      f0035 = f3423[10];
      f6008 = f3423[11];
      f4668 = f3423[12];
      f1913 = f3423[13];
      f7258 = f3423[14];
      f5968 = f3423[15];
      f0503 = f3423[16];
      f0104 = f3423[17];
      f1480 = new String[]{f7001, f0240, f4021, f0431, f4311, f6750, f2701, f6070, f0048, f5506, f0035, f6008, f4668, f1913, f7258, f5968, f0503, f0104};
      f3664 = f1480[0];
      f3883 = f1480[1];
      f4372 = f1480[2];
      f4664 = f1480[3];
      f6001 = f1480[4];
      f6401 = f1480[5];
      f4110 = f1480[6];
      f4559 = f1480[7];
      f4456 = f1480[8];
      f1773 = f1480[9];
      f7733 = f1480[10];
      f0214 = f1480[11];
      f7006 = f1480[12];
      f5315 = f1480[13];
      f0666 = f1480[14];
      f3789 = f1480[15];
      f2811 = f1480[16];
      f4309 = f1480[17];
   }

   // $FF: synthetic method
   private static CallSite m2704(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f1480[var3] + var4;
   }
}
