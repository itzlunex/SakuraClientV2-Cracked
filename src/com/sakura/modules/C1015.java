package com.sakura.modules;

import com.sakura.internal.C0347;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;

public final class C1015 {
   private Object f2027;
   private int f4172;
   private long f3905;
   private boolean f1872;
   // $FF: synthetic field
   private static final String[] f2449;
   // $FF: synthetic field
   private static final String f1528;
   // $FF: synthetic field
   private static final String f0768;
   // $FF: synthetic field
   private static final String[] f7072 = new String[]{"delhome \u0001", "sethome \u0001"};
   // $FF: synthetic field
   private static final String f5480;
   // $FF: synthetic field
   private static final String f5413;

   public String m1653(Object var1, int var2, long var3) {
      this.m1857();
      if (var1 != null && var2 >= 1 && var2 <= 90) {
         this.f2027 = var1;
         this.f4172 = var2;
         this.f3905 = var3 + 500000000L;
         this.f1872 = true;
         return this.f4172.makeConcatWithConstants<invokedynamic>(this.f4172);
      } else {
         return null;
      }
   }

   public String m3158(Object var1, long var2) {
      if (!this.f1872) {
         return null;
      } else if (var1 != this.f2027) {
         this.m1857();
         return null;
      } else if (var2 - this.f3905 < 0L) {
         return null;
      } else {
         String var4 = this.f4172.makeConcatWithConstants<invokedynamic>(this.f4172);
         this.m1857();
         return var4;
      }
   }

   public boolean m1140() {
      return this.f1872;
   }

   public void m1857() {
      this.f1872 = false;
      this.f2027 = null;
      this.f3905 = 0L;
   }

   static {
      f5480 = f7072[0];
      f5413 = f7072[1];
      f2449 = new String[]{f5480, f5413};
      f1528 = f2449[0];
      f0768 = f2449[1];
   }

   // $FF: synthetic method
   private static CallSite m0791(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f2449[var3] + var4;
   }
}
