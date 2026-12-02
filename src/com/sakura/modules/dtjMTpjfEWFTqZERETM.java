package com.sakura.modules;

import com.sakura.internal.C0244;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.render.C0574;
import net.minecraft.class_1268;
import net.minecraft.class_1799;
import net.minecraft.class_1802;

public final class dtjMTpjfEWFTqZERETM extends C0752 {
   private final C0365 f5980;
   private final C0365 f1242;
   private final C0918 f6980;
   private long f6142;
   // $FF: synthetic field
   private static final String[] f0674;
   // $FF: synthetic field
   private static final String f5589;
   // $FF: synthetic field
   private static final String f3341;
   // $FF: synthetic field
   private static final String f1726;
   // $FF: synthetic field
   private static final String f5387;
   // $FF: synthetic field
   private static final String f8334;
   // $FF: synthetic field
   private static final String f4689;
   // $FF: synthetic field
   private static final int f2369 = 2106971440;
   // $FF: synthetic field
   private static final int f5614 = 1594408813;
   // $FF: synthetic field
   private static final String[] f0272 = new String[]{"Instant Shield", "Starts blocking with a shield immediately", "Auto Switch", "Offhand Only", "Delay", "ms"};
   // $FF: synthetic field
   private static final String f6844;
   // $FF: synthetic field
   private static final String f5805;
   // $FF: synthetic field
   private static final String f3093;
   // $FF: synthetic field
   private static final String f7123;
   // $FF: synthetic field
   private static final String f1472;
   // $FF: synthetic field
   private static final String f6860;

   public dtjMTpjfEWFTqZERETM() {
      super(f5589, f3341, C0574.s);
      this.f5980 = (C0365)this.m1867(new C0365(f1726, true));
      this.f1242 = (C0365)this.m1867(new C0365(f5387, false));
      this.f6980 = (C0918)this.m1867(new C0918(f8334, (double)0.0F, (double)0.0F, (double)250.0F, (double)10.0F, f4689));
   }

   public void m1252() {
      if (C0420.m2327() != null && C0420.m1434().field_1761 != null) {
         if (C0420.m1434().field_1690.field_1904.method_1434() && !C0420.m2327().method_6039()) {
            class_1799 var1 = C0420.m2327().method_6047();
            class_1799 var2 = C0420.m2327().method_6079();
            boolean var3 = var1.method_31574(class_1802.field_8255) || var2.method_31574(class_1802.field_8255);
            if (!var3 && this.f5980.m0946()) {
               var3 = C0420.m2329(class_1802.field_8255);
               var1 = C0420.m2327().method_6047();
               var2 = C0420.m2327().method_6079();
            }

            if (var3) {
               class_1268 var4 = var2.method_31574(class_1802.field_8255) ? class_1268.field_5810 : class_1268.field_5808;
               if (!this.f1242.m0946() || var4 == class_1268.field_5810) {
                  long var5 = System.currentTimeMillis();
                  if (var5 - this.f6142 >= (long)this.f6980.m2298()) {
                     C0420.m2946(var4);
                     this.f6142 = var5;
                  }
               }
            }
         }
      }
   }

   static {
      f6844 = f0272[0];
      f5805 = f0272[1];
      f3093 = f0272[2];
      f7123 = f0272[3];
      f1472 = f0272[4];
      f6860 = f0272[5];
      f0674 = new String[]{f6844, f5805, f3093, f7123, f1472, f6860};
      f5589 = f0674[0];
      f3341 = f0674[1];
      f1726 = f0674[2];
      f5387 = f0674[3];
      f8334 = f0674[4];
      f4689 = f0674[5];
   }

   // $FF: synthetic method
   private static int m0176(int var0) {
      return var0 ^ 1008988645;
   }

   // $FF: synthetic method
   private static int m3291(int var0) {
      return var0 ^ 1183302720;
   }
}
