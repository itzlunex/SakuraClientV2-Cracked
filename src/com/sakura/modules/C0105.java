package com.sakura.modules;

import com.sakura.internal.C0104;
import net.minecraft.class_310;
import net.minecraft.class_408;

public final class C0105 implements Runnable {
   // $FF: synthetic field
   private static final int f0379 = 2007829252;
   // $FF: synthetic field
   private static final String[] f4985 = new String[]{"/sakura-custommsg "};
   // $FF: synthetic field
   private static final String f3739;

   public void run() {
      class_310 var1 = class_310.method_1551();
      if (var1 != null) {
         var1.execute(() -> var1.method_1507(new class_408(f3739, false)));
      }

   }

   // $FF: synthetic method
   private static int m0463(int var0) {
      return var0 ^ -660700038;
   }

   static {
      f3739 = f4985[0];
   }
}
