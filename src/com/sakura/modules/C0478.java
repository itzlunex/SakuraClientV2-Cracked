package com.sakura.modules;

import com.sakura.internal.C0685;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.render.C0574;
import net.minecraft.class_1297;

public final class C0478 extends C0710 {
   private final C0918 f3462;
   private final C0365 f5337;
   private long f5740;
   private boolean f6071;
   // $FF: synthetic field
   private static final String[] f5820;
   // $FF: synthetic field
   private static final String f0709;
   // $FF: synthetic field
   private static final String f4896;
   // $FF: synthetic field
   private static final String f1917;
   // $FF: synthetic field
   private static final String f5757;
   // $FF: synthetic field
   private static final String f0139;
   // $FF: synthetic field
   private static final int f3843 = -1861445698;
   // $FF: synthetic field
   private static final int f8226 = 689874311;
   // $FF: synthetic field
   private static final int f4141 = -193437883;
   // $FF: synthetic field
   private static final String[] f2870 = new String[]{"W-Tap", "Resets your sprint with a short forward-key release", "Release", "ms", "Only Sprinting"};
   // $FF: synthetic field
   private static final String f3803;
   // $FF: synthetic field
   private static final String f0868;
   // $FF: synthetic field
   private static final String f8057;
   // $FF: synthetic field
   private static final String f6320;
   // $FF: synthetic field
   private static final String f3409;

   public C0478() {
      super(f0709, f4896, C0574.s);
      this.f3462 = (C0918)this.m1867(new C0918(f1917, (double)120.0F, (double)50.0F, (double)500.0F, (double)10.0F, f5757));
      this.f5337 = (C0365)this.m1867(new C0365(f0139, true));
   }

   public void m2892(class_1297 var1) {
      if (C0420.m2327() != null && C0420.m1434().field_1690 != null) {
         if (!this.f5337.m0946() || C0420.m2327().method_5624()) {
            if (C0420.m1434().field_1690.field_1894.method_1434()) {
               C0420.m1434().field_1690.field_1894.method_23481(false);
               this.f6071 = true;
               this.f5740 = System.currentTimeMillis() + (long)this.f3462.m2298();
            }
         }
      }
   }

   public void m1252() {
      if (this.f6071 && System.currentTimeMillis() >= this.f5740) {
         if (C0420.m1434().field_1690 != null) {
            C0420.m1434().field_1690.field_1894.method_23481(true);
         }

         this.f6071 = false;
      }

   }

   protected void m0250() {
      if (this.f6071 && C0420.m1434().field_1690 != null) {
         C0420.m1434().field_1690.field_1894.method_23481(true);
      }

      this.f6071 = false;
   }

   static {
      f3803 = f2870[0];
      f0868 = f2870[1];
      f8057 = f2870[2];
      f6320 = f2870[3];
      f3409 = f2870[4];
      f5820 = new String[]{f3803, f0868, f8057, f6320, f3409};
      f0709 = f5820[0];
      f4896 = f5820[1];
      f1917 = f5820[2];
      f5757 = f5820[3];
      f0139 = f5820[4];
   }

   // $FF: synthetic method
   private static int m1505(int var0) {
      return var0 ^ -159443979;
   }

   // $FF: synthetic method
   private static int m1724(int var0) {
      return var0 ^ 2021011711;
   }

   // $FF: synthetic method
   private static int m0683(int var0) {
      return var0 ^ -768067514;
   }
}
