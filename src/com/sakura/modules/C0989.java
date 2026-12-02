package com.sakura.modules;

import com.sakura.internal.C0071;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.render.C0574;
import net.minecraft.class_1268;
import net.minecraft.class_1802;

public final class C0989 extends C0080 {
   private final C0918 f2781;
   private final C0365 f3150;
   private final C0365 f0436;
   private long f7906;
   // $FF: synthetic field
   private static final String[] f2090;
   // $FF: synthetic field
   private static final String f3519;
   // $FF: synthetic field
   private static final String f1733;
   // $FF: synthetic field
   private static final String f4041;
   // $FF: synthetic field
   private static final String f3077;
   // $FF: synthetic field
   private static final String f4710;
   // $FF: synthetic field
   private static final String f5988;
   // $FF: synthetic field
   private static final int f6473 = 1425521603;
   // $FF: synthetic field
   private static final String[] f2796 = new String[]{"Fast EXP", "Throws experience bottles rapidly", "Delay", "ms", "Auto Switch", "Hold Use Key"};
   // $FF: synthetic field
   private static final String f2650;
   // $FF: synthetic field
   private static final String f5561;
   // $FF: synthetic field
   private static final String f7778;
   // $FF: synthetic field
   private static final String f1762;
   // $FF: synthetic field
   private static final String f6722;
   // $FF: synthetic field
   private static final String f6143;

   public C0989() {
      super(f3519, f1733, C0574.s);
      this.f2781 = (C0918)this.m1867(new C0918(f4041, (double)50.0F, (double)0.0F, (double)500.0F, (double)10.0F, f3077));
      this.f3150 = (C0365)this.m1867(new C0365(f4710, true));
      this.f0436 = (C0365)this.m1867(new C0365(f5988, true));
   }

   public void m1252() {
      if (C0420.m2327() != null) {
         if (!this.f0436.m0946() || C0420.m1434().field_1690.field_1904.method_1434()) {
            if (!C0420.m3304(class_1802.field_8287) && this.f3150.m0946()) {
               C0420.m2329(class_1802.field_8287);
            }

            if (C0420.m3304(class_1802.field_8287)) {
               long var1 = System.currentTimeMillis();
               if (var1 - this.f7906 >= (long)this.f2781.m2298()) {
                  C0420.m2946(class_1268.field_5808);
                  this.f7906 = var1;
               }
            }
         }
      }
   }

   static {
      f2650 = f2796[0];
      f5561 = f2796[1];
      f7778 = f2796[2];
      f1762 = f2796[3];
      f6722 = f2796[4];
      f6143 = f2796[5];
      f2090 = new String[]{f2650, f5561, f7778, f1762, f6722, f6143};
      f3519 = f2090[0];
      f1733 = f2090[1];
      f4041 = f2090[2];
      f3077 = f2090[3];
      f4710 = f2090[4];
      f5988 = f2090[5];
   }

   // $FF: synthetic method
   private static int m2316(int var0) {
      return var0 ^ 1532818199;
   }
}
