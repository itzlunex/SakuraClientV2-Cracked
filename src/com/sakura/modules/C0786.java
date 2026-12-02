package com.sakura.modules;

import com.sakura.internal.C0286;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.render.C0574;
import net.minecraft.class_1268;
import net.minecraft.class_1511;
import net.minecraft.class_1802;
import net.minecraft.class_3965;

public final class C0786 extends C0136 {
   private final C0918 f4569;
   private final C0918 f8130;
   private final C0365 f1461;
   private final C0365 f6637;
   private final C0365 f8281;
   private long f3555;
   // $FF: synthetic field
   private static final String[] f1272;
   // $FF: synthetic field
   private static final String f0499;
   // $FF: synthetic field
   private static final String f2499;
   // $FF: synthetic field
   private static final String f7313;
   // $FF: synthetic field
   private static final String f5814;
   // $FF: synthetic field
   private static final String f2636;
   // $FF: synthetic field
   private static final String f6045;
   // $FF: synthetic field
   private static final String f3922;
   // $FF: synthetic field
   private static final String f5244;
   // $FF: synthetic field
   private static final int f5950 = 919211118;
   // $FF: synthetic field
   private static final String[] f6073 = C0286.m0167("RW0qJxj/ssnzqH2ESeueZj7z9Qe7/6TNrd2iCqT/ig1CLflMqVebEFmn52R4TQmjDz9UaSo6uiodPJWTLPb5UfDTua3Sxp1BDWBc1/LYOq+pJnpEVHbJiDnOj4QtgeCZuyVO/+QVYydfwXq6dalsGEDKrZ96ko+Y/27XegN/hmAd4VizrD+aeP2yJh6N93WR3WzleFpoIFB6bm196IVU5FCmxzS846tbW5iFwiyelOxHvJOTcLL3l0IcsQSjcHTG0hQ9am/HUsI8jOXxS/q60N4oSdKWPaUSmxzLMcIrhlJUkJXOPlE74CIQVUcZlzswemjUr+xrK9Gf02IdN39sbwKxoG/KONKxJ+2g9R1J+skwQhDxDRIJ+T3Aw3PYE/fEuwHL2AdfuwU=");
   // $FF: synthetic field
   private static final String f2651;
   // $FF: synthetic field
   private static final String f2616;
   // $FF: synthetic field
   private static final String f3778;
   // $FF: synthetic field
   private static final String f4622;
   // $FF: synthetic field
   private static final String f0357;
   // $FF: synthetic field
   private static final String f3554;
   // $FF: synthetic field
   private static final String f0895;
   // $FF: synthetic field
   private static final String f1544;

   public C0786() {
      super(f0499, f2499, C0574.s);
      this.f4569 = (C0918)this.m1867(new C0918(f7313, (double)4.5F, (double)2.0F, (double)6.0F, 0.1));
      this.f8130 = (C0918)this.m1867(new C0918(f5814, (double)50.0F, (double)0.0F, (double)500.0F, (double)10.0F, f2636));
      this.f1461 = (C0365)this.m1867(new C0365(f6045, true));
      this.f6637 = (C0365)this.m1867(new C0365(f3922, true));
      this.f8281 = (C0365)this.m1867(new C0365(f5244, true));
   }

   public void m1252() {
      if (C0420.m2327() != null) {
         long var1 = System.currentTimeMillis();
         if (var1 - this.f3555 >= (long)this.f8130.m2298()) {
            if (this.f1461.m0946()) {
               class_1511 var3 = C0420.m1078((double)this.f4569.m2298());
               if (var3 != null) {
                  C0420.m2200(var3);
                  this.f3555 = var1;
                  return;
               }
            }

            if (this.f6637.m0946()) {
               if (!C0420.m3304(class_1802.field_8301)) {
                  C0420.m2329(class_1802.field_8301);
               }

               if (C0420.m3304(class_1802.field_8301)) {
                  class_3965 var4 = C0420.m2716();
                  if (var4 != null) {
                     if (!this.f8281.m0946() || C0420.m1708(var4.method_17777())) {
                        if (C0420.m1434().field_1761 != null && C0420.m1434().field_1724 != null) {
                           C0420.m1434().field_1761.method_2896(C0420.m1434().field_1724, class_1268.field_5808, var4);
                           this.f3555 = var1;
                        }

                     }
                  }
               }
            }
         }
      }
   }

   static {
      f2651 = f6073[0];
      f2616 = f6073[1];
      f3778 = f6073[2];
      f4622 = f6073[3];
      f0357 = f6073[4];
      f3554 = f6073[5];
      f0895 = f6073[6];
      f1544 = f6073[7];
      f1272 = new String[]{f2651, f2616, f3778, f4622, f0357, f3554, f0895, f1544};
      f0499 = f1272[0];
      f2499 = f1272[1];
      f7313 = f1272[2];
      f5814 = f1272[3];
      f2636 = f1272[4];
      f6045 = f1272[5];
      f3922 = f1272[6];
      f5244 = f1272[7];
   }

   // $FF: synthetic method
   private static int m2533(int var0) {
      return var0 ^ -1975836067;
   }
}
