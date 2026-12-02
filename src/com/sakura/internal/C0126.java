package com.sakura.internal;

import java.lang.invoke.CallSite;
import java.lang.invoke.ConstantCallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public final class C0126 {
   public static CallSite m3123(MethodHandles.Lookup var0, String var1, MethodType var2, Class var3, String var4) throws NoSuchMethodException, IllegalAccessException {
      return new ConstantCallSite(var0.findStatic(var3, var4, var2));
   }
}
