package com.sakura.worldutil;

import com.sakura.gui.C0212;
import com.sakura.internal.C0437;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;

public final class C0824 {
   private final boolean f1413;
   private final boolean f2674;
   private final boolean f1593;
   private final boolean f6254;
   private final String f0407;
   private final String f1935;
   private final String f0692;
   private final C0212 f6444;
   // $FF: synthetic field
   private static final String[] f4368;
   // $FF: synthetic field
   private static final String f0245;
   // $FF: synthetic field
   private static final String f4230;
   // $FF: synthetic field
   private static final String[] f3483 = new String[]{"", "\u0001 - \u0001"};
   // $FF: synthetic field
   private static final String f6386;
   // $FF: synthetic field
   private static final String f2402;

   public C0824(boolean var1, boolean var2, boolean var3, boolean var4, String var5, String var6, String var7, long var8, long var10) {
      this(var1, var2, var3, var4, var5, var6, var7, (double)var8, (double)var10);
   }

   private C0824(boolean var1, boolean var2, boolean var3, boolean var4, String var5, String var6, String var7, double var8, double var10) {
      this.f1413 = var1;
      this.f2674 = var2;
      this.f1593 = var3;
      this.f6254 = var4;
      this.f0407 = var5 == null ? f0245 : var5;
      this.f1935 = var6 == null ? f0245 : var6;
      this.f0692 = var7 == null ? f0245 : var7;
      this.f6444 = new C0212(var8, var10, var3, System.nanoTime());
   }

   public boolean m0946() {
      return !this.f0407.isEmpty();
   }

   public String m1155() {
      return this.f0407.isEmpty() ? f0245 : (this.f1935.isEmpty() ? this.f0407 : this.f1935 + this.f0407);
   }

   public float m0619() {
      return this.f6444.m1052(System.nanoTime());
   }

   public boolean m2156() {
      return this.f1413;
   }

   public boolean m3208() {
      return this.f2674;
   }

   public boolean m2510() {
      return this.f1593;
   }

   public boolean m1649() {
      return this.f6254;
   }

   public String m2405() {
      return this.f0407;
   }

   public String m1510() {
      return this.f1935;
   }

   public String m1172() {
      return this.f0692;
   }

   public long m1180() {
      return (long)this.f6444.m1370(System.nanoTime());
   }

   public long m1741() {
      return this.f6444.m3153();
   }

   static {
      f6386 = f3483[0];
      f2402 = f3483[1];
      f4368 = new String[]{f6386, f2402};
      f0245 = f4368[0];
      f4230 = f4368[1];
   }

   // $FF: synthetic method
   private static CallSite m0982(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f4368[var3] + var4;
   }
}
