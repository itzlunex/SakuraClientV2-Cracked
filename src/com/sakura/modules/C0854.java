package com.sakura.modules;

import com.sakura.internal.C0023;

public final class C0854 {
   // $FF: synthetic field
   private static final int f7020 = -1985331209;
   // $FF: synthetic field
   private static final String[] f4180 = new String[]{"net.minecraft.class_310", "method_1551", "method_1562", "method_45729"};
   // $FF: synthetic field
   private static final String f3583;
   // $FF: synthetic field
   private static final String f7088;
   // $FF: synthetic field
   private static final String f8085;
   // $FF: synthetic field
   private static final String f4994;

   private C0854() {
   }

   public static void m2666(String var0) {
      try {
         Class var1 = Class.forName(f3583);
         Object var2 = var1.getMethod(f7088).invoke((Object)null);
         Object var3 = var1.getMethod(f8085).invoke(var2);
         if (var3 != null) {
            var3.getClass().getMethod(f4994, String.class).invoke(var3, var0);
         }
      } catch (Throwable var4) {
      }

   }

   // $FF: synthetic method
   private static int m1828(int var0) {
      return var0 ^ 189360631;
   }

   static {
      f3583 = f4180[0];
      f7088 = f4180[1];
      f8085 = f4180[2];
      f4994 = f4180[3];
   }
}
