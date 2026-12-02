package com.sakura.modules;

import com.sakura.gui.C0088;
import com.sakura.internal.xaVEgwURJcbYSBJ;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.render.C0574;
import net.minecraft.class_243;

public final class C0433 extends C0021 {
   private final C0918 f2109;
   private final C0918 f8220;
   private final C0365 f7803;
   // $FF: synthetic field
   private static final String[] f5224;
   // $FF: synthetic field
   private static final String f0608;
   // $FF: synthetic field
   private static final String f8063;
   // $FF: synthetic field
   private static final String f0758;
   // $FF: synthetic field
   private static final String f0516;
   // $FF: synthetic field
   private static final String f6038;
   // $FF: synthetic field
   private static final String f7152;
   // $FF: synthetic field
   private static final int f5908 = 394484288;
   // $FF: synthetic field
   private static final String[] f8459 = new String[]{"Velocity", "Scales server-applied velocity changes for your own player", "Horizontal", "%", "Vertical", "Explosions"};
   // $FF: synthetic field
   private static final String f1858;
   // $FF: synthetic field
   private static final String f7106;
   // $FF: synthetic field
   private static final String f8368;
   // $FF: synthetic field
   private static final String f7087;
   // $FF: synthetic field
   private static final String f1259;
   // $FF: synthetic field
   private static final String f0435;

   public C0433() {
      super(f0608, f8063, C0574.s);
      this.f2109 = (C0918)this.m1867(new C0918(f0758, (double)0.0F, (double)0.0F, (double)100.0F, (double)5.0F, f0516));
      this.f8220 = (C0918)this.m1867(new C0918(f6038, (double)100.0F, (double)0.0F, (double)100.0F, (double)5.0F, f0516));
      this.f7803 = (C0365)this.m1867(new C0365(f7152, false));
   }

   public class_243 m1603(class_243 var1, class_243 var2) {
      return this.m1868() ? new class_243(C0088.m1531(var1.field_1352, var2.field_1352, (double)this.f2109.m2298()), C0088.m1531(var1.field_1351, var2.field_1351, (double)this.f8220.m2298()), C0088.m1531(var1.field_1350, var2.field_1350, (double)this.f2109.m2298())) : var2;
   }

   public class_243 m0703(class_243 var1) {
      return this.m1868() && this.f7803.m0946() ? new class_243(C0088.m0105(var1.field_1352, (double)this.f2109.m2298()), C0088.m0105(var1.field_1351, (double)this.f8220.m2298()), C0088.m0105(var1.field_1350, (double)this.f2109.m2298())) : var1;
   }

   static {
      f1858 = f8459[0];
      f7106 = f8459[1];
      f8368 = f8459[2];
      f7087 = f8459[3];
      f1259 = f8459[4];
      f0435 = f8459[5];
      f5224 = new String[]{f1858, f7106, f8368, f7087, f1259, f0435};
      f0608 = f5224[0];
      f8063 = f5224[1];
      f0758 = f5224[2];
      f0516 = f5224[3];
      f6038 = f5224[4];
      f7152 = f5224[5];
   }

   // $FF: synthetic method
   private static int m3307(int var0) {
      return var0 ^ -2066161960;
   }
}
