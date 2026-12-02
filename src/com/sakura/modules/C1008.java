package com.sakura.modules;

import com.sakura.internal.xsyvKwKDayjf;
import com.sakura.util.C0918;

public final class C1008 extends C0949 {
   private final C0918 f5381;
   // $FF: synthetic field
   private static final String[] f0374;
   // $FF: synthetic field
   private static final String f0345;
   // $FF: synthetic field
   private static final String f1685;
   // $FF: synthetic field
   private static final String f7295;
   // $FF: synthetic field
   private static final String f6409;
   // $FF: synthetic field
   private static final int f0354 = 530766334;
   // $FF: synthetic field
   private static final int f8439 = 1198824621;
   // $FF: synthetic field
   private static final int f5194 = -1574605219;
   // $FF: synthetic field
   private static final String[] f2795 = new String[]{"Combo Strafe", "Alternates left and right around a player while holding distance", "Switch Every", "ticks"};
   // $FF: synthetic field
   private static final String f1892;
   // $FF: synthetic field
   private static final String f6215;
   // $FF: synthetic field
   private static final String f4202;
   // $FF: synthetic field
   private static final String f4093;

   public C1008() {
      super(f0345, f1685);
      this.f5381 = (C0918)this.m1867(new C0918(f7295, (double)6.0F, (double)2.0F, (double)20.0F, (double)1.0F, f6409));
   }

   protected int m2187() {
      return super.m2187() * (f2862.field_1724.field_6012 / Math.max(2, Math.round(this.f5381.m2298())) % 2 == 0 ? 1 : -1);
   }

   static {
      f1892 = f2795[0];
      f6215 = f2795[1];
      f4202 = f2795[2];
      f4093 = f2795[3];
      f0374 = new String[]{f1892, f6215, f4202, f4093};
      f0345 = f0374[0];
      f1685 = f0374[1];
      f7295 = f0374[2];
      f6409 = f0374[3];
   }

   // $FF: synthetic method
   private static int m3050(int var0) {
      return var0 ^ 225888818;
   }

   // $FF: synthetic method
   private static int m0787(int var0) {
      return var0 ^ 1027164151;
   }

   // $FF: synthetic method
   private static int m1992(int var0) {
      return var0 ^ 686812033;
   }
}
