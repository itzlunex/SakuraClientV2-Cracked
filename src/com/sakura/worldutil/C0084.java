package com.sakura.worldutil;

import com.sakura.internal.C1035;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import net.minecraft.class_3675.class_307;

public final class C0084 {
   // $FF: synthetic field
   private static final String[] f3523;
   // $FF: synthetic field
   private static final String f6209;
   // $FF: synthetic field
   private static final String f8522;
   // $FF: synthetic field
   private static final String[] f1506 = C1035.m2990("yRAFNV32pkPJyY/BSd1EOSAt9mZ+ci3vWO5Y8pH/0IQIrF8tYyt1zB8YBjre4bUEEGpi1A==");
   // $FF: synthetic field
   private static final String f0381;
   // $FF: synthetic field
   private static final String f5093;

   private C0084() {
   }

   public static String m1871(int var0) {
      if (var0 < 0) {
         return f6209;
      } else {
         try {
            String var1 = class_307.field_1668.method_1447(var0).method_27445().getString();
            return var1.length() == 1 ? var1.toUpperCase() : var1;
         } catch (RuntimeException var2) {
            return var0.makeConcatWithConstants<invokedynamic>(var0);
         }
      }
   }

   static {
      f0381 = f1506[0];
      f5093 = f1506[1];
      f3523 = new String[]{f0381, f5093};
      f6209 = f3523[0];
      f8522 = f3523[1];
   }

   // $FF: synthetic method
   private static CallSite m1099(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f3523[var3] + var4;
   }
}
