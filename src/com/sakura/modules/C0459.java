package com.sakura.modules;

import com.sakura.internal.C0768;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.render.C0574;
import net.minecraft.class_243;

public final class C0459 extends C0027 {
   private final C1004 f7122;
   private final C0918 fmCZKFDjtoJquxC;
   private final C0365 f7737;
   // $FF: synthetic field
   private static final String[] f5409;
   // $FF: synthetic field
   private static final String f6356;
   // $FF: synthetic field
   private static final String f5900;
   // $FF: synthetic field
   private static final String f6556;
   // $FF: synthetic field
   private static final String f6191;
   // $FF: synthetic field
   private static final String f0603;
   // $FF: synthetic field
   private static final String f5617;
   // $FF: synthetic field
   private static final String f3908;
   // $FF: synthetic field
   private static final int f3962 = 133419294;
   // $FF: synthetic field
   private static final String[] f8363 = new String[]{"Anti Web", "Adjusts cobweb drag at its source instead of multiplying already-cleared velocity", "Mode", "Motion", "Jump", "Speed", "Only Moving"};
   // $FF: synthetic field
   private static final String f1279;
   // $FF: synthetic field
   private static final String f5474;
   // $FF: synthetic field
   private static final String f0736;
   // $FF: synthetic field
   private static final String f2747;
   // $FF: synthetic field
   private static final String f3399;
   // $FF: synthetic field
   private static final String f7038;
   // $FF: synthetic field
   private static final String f2114;

   public C0459() {
      super(f6356, f5900, C0574.s);
      this.f7122 = (C1004)this.m1867(new C1004(f6556, f6191, new String[]{f6191, f0603}));
      this.fmCZKFDjtoJquxC = (C0918)this.m1867(new C0918(f5617, (double)4.0F, (double)1.0F, (double)4.0F, 0.1));
      this.f7737 = (C0365)this.m1867(new C0365(f3908, true));
   }

   public boolean m1014() {
      return !this.f7737.m0946() || f2862.field_1690.field_1894.method_1434() || f2862.field_1690.field_1881.method_1434() || f2862.field_1690.field_1913.method_1434() || f2862.field_1690.field_1849.method_1434();
   }

   public boolean m0206() {
      return this.m1868() && this.m1014() && ((String)this.f7122.m1445()).equals(f6191) && (double)this.fmCZKFDjtoJquxC.m2298() >= 3.99;
   }

   public class_243 m0651(class_243 var1) {
      if (this.m1868() && this.m1014()) {
         return ((String)this.f7122.m1445()).equals(f6191) ? new class_243(Math.min((double)1.0F, var1.field_1352 * (double)this.fmCZKFDjtoJquxC.m2298()), var1.field_1351, Math.min((double)1.0F, var1.field_1350 * (double)this.fmCZKFDjtoJquxC.m2298())) : new class_243(var1.field_1352, Math.max(var1.field_1351, 0.15), var1.field_1350);
      } else {
         return var1;
      }
   }

   public boolean m2594() {
      return this.m1868() && ((String)this.f7122.m1445()).equals(f0603) && this.m1014() && C0420.m2784();
   }

   static {
      f1279 = f8363[0];
      f5474 = f8363[1];
      f0736 = f8363[2];
      f2747 = f8363[3];
      f3399 = f8363[4];
      f7038 = f8363[5];
      f2114 = f8363[6];
      f5409 = new String[]{f1279, f5474, f0736, f2747, f3399, f7038, f2114};
      f6356 = f5409[0];
      f5900 = f5409[1];
      f6556 = f5409[2];
      f6191 = f5409[3];
      f0603 = f5409[4];
      f5617 = f5409[5];
      f3908 = f5409[6];
   }

   // $FF: synthetic method
   private static int m2664(int var0) {
      return var0 ^ 491373969;
   }
}
