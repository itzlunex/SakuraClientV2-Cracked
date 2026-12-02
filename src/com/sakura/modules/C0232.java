package com.sakura.modules;

import com.sakura.internal.C0627;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.render.C0574;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_310;

public final class C0232 extends C0938 {
   public static volatile C0232 mpxzkBzAWTQXQhDNFJJAB;
   private final C0918 f1922;
   private final C0365 f4692;
   private final C0365 f5535;
   private final C0365 f1569;
   // $FF: synthetic field
   private static final String[] f4263;
   // $FF: synthetic field
   private static final String f5425;
   // $FF: synthetic field
   private static final String f8517;
   // $FF: synthetic field
   private static final String f5372;
   // $FF: synthetic field
   private static final String f4432;
   // $FF: synthetic field
   private static final String f2644;
   // $FF: synthetic field
   private static final String f4929;
   // $FF: synthetic field
   private static final int f7166 = -2116820499;
   // $FF: synthetic field
   private static final int f4388 = 908352466;
   // $FF: synthetic field
   private static final int f1702 = 1441325833;
   // $FF: synthetic field
   private static final String[] f1131 = new String[]{"Hitboxes", "Visually expands entity hitboxes", "Expand", "Players", "Mobs", "Invisible"};
   // $FF: synthetic field
   private static final String f2598;
   // $FF: synthetic field
   private static final String f8187;
   // $FF: synthetic field
   private static final String f2223;
   // $FF: synthetic field
   private static final String f4179;
   // $FF: synthetic field
   private static final String f8199;
   // $FF: synthetic field
   private static final String f3112;

   public C0232() {
      super(f5425, f8517, C0574.s);
      this.f1922 = (C0918)this.m1867(new C0918(f5372, 0.35, (double)0.0F, (double)1.0F, 0.05));
      this.f4692 = (C0365)this.m1867(new C0365(f4432, true));
      this.f5535 = (C0365)this.m1867(new C0365(f2644, true));
      this.f1569 = (C0365)this.m1867(new C0365(f4929, false));
   }

   protected void m2067() {
      mpxzkBzAWTQXQhDNFJJAB = this;
   }

   protected void m0250() {
      if (mpxzkBzAWTQXQhDNFJJAB == this) {
         mpxzkBzAWTQXQhDNFJJAB = null;
      }

   }

   public double m2748() {
      return (double)this.f1922.m2298();
   }

   public boolean m0742(class_1297 var1) {
      if (this.m1868() && var1 != null) {
         class_310 var2 = C0420.m1434();
         if (var2.field_1724 != null && var1 != var2.field_1724 && var1.method_5805() && !var1.method_31481()) {
            if (!this.f1569.m0946() && var1.method_5767()) {
               return false;
            } else {
               if (var1 instanceof class_1657) {
                  class_1657 var3 = (class_1657)var1;
                  if (!this.f4692.m0946() || var3.method_7325()) {
                     return false;
                  }
               } else {
                  if (!(var1 instanceof class_1309)) {
                     return false;
                  }

                  if (!this.f5535.m0946()) {
                     return false;
                  }
               }

               return var1.method_5858(var2.field_1724) <= (double)2304.0F;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   static {
      f2598 = f1131[0];
      f8187 = f1131[1];
      f2223 = f1131[2];
      f4179 = f1131[3];
      f8199 = f1131[4];
      f3112 = f1131[5];
      f4263 = new String[]{f2598, f8187, f2223, f4179, f8199, f3112};
      f5425 = f4263[0];
      f8517 = f4263[1];
      f5372 = f4263[2];
      f4432 = f4263[3];
      f2644 = f4263[4];
      f4929 = f4263[5];
   }

   // $FF: synthetic method
   private static int m3060(int var0) {
      return var0 ^ 1030659196;
   }

   // $FF: synthetic method
   private static int m3116(int var0) {
      return var0 ^ 1042983468;
   }

   // $FF: synthetic method
   private static int m3290(int var0) {
      return var0 ^ -2040392459;
   }
}
