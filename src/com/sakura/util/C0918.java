package com.sakura.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.sakura.internal.C0127;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import java.util.Locale;

public class C0918 extends C0739 {
   private final double f8508;
   private final double f2560;
   private final double f7236;
   private final String f0947;
   // $FF: synthetic field
   private static final String[] f2671;
   // $FF: synthetic field
   private static final String f3512;
   // $FF: synthetic field
   private static final String f4671;
   // $FF: synthetic field
   private static final String f8098;
   // $FF: synthetic field
   private static final String f4764;
   // $FF: synthetic field
   private static final String[] f4442 = C0127.m2453("5xtz1iXjWahI5IZW1hD63VSzJYdO5hj0Cz/256T4zaOTlCQP1Y4z+fWC6rNR2aur4oXpA2vBoCvJDhr2DC3YB5d9KlI=");
   // $FF: synthetic field
   private static final String f1208;
   // $FF: synthetic field
   private static final String f0451;
   // $FF: synthetic field
   private static final String f0683;
   // $FF: synthetic field
   private static final String f0611;

   public C0918(String var1, double var2, double var4, double var6, double var8) {
      this(var1, var2, var4, var6, var8, f3512);
   }

   public C0918(String var1, double var2, double var4, double var6, double var8, String var10) {
      super(var1, var2);
      this.f8508 = var4;
      this.f2560 = var6;
      this.f7236 = var8;
      this.f0947 = var10;
   }

   public double m2293() {
      return this.f8508;
   }

   public double m2402() {
      return this.f2560;
   }

   public float m2298() {
      return ((Double)this.f1551).floatValue();
   }

   public int m1886() {
      return (int)Math.round((Double)this.f1551);
   }

   public void m2413(double var1) {
      var1 = Math.max((double)0.0F, Math.min((double)1.0F, var1));
      this.m1314(this.m2473(this.f8508 + (this.f2560 - this.f8508) * var1));
   }

   public double m0744() {
      return ((Double)this.f1551 - this.f8508) / (this.f2560 - this.f8508);
   }

   public double m2473(double var1) {
      double var3 = (double)Math.round((var1 - this.f8508) / this.f7236) * this.f7236 + this.f8508;
      var3 = Math.max(this.f8508, Math.min(this.f2560, var3));
      return (double)Math.round(var3 * (double)1000.0F) / (double)1000.0F;
   }

   public String m2405() {
      String var10000 = this.m1631((Double)this.f1551);
      return var10000 + this.f0947;
   }

   public String m1631(double var1) {
      if (this.f7236 >= (double)1.0F) {
         return String.valueOf(Math.round(var1));
      } else {
         return this.f7236 >= 0.1 ? String.format(Locale.ROOT, f8098, var1) : String.format(Locale.ROOT, f4764, var1);
      }
   }

   public JsonElement m1898() {
      return new JsonPrimitive((Number)this.f1551);
   }

   public void m2070(JsonElement var1) {
      if (var1.isJsonPrimitive()) {
         this.f1551 = this.m2473(var1.getAsDouble());
      }

   }

   static {
      f1208 = f4442[0];
      f0451 = f4442[1];
      f0683 = f4442[2];
      f0611 = f4442[3];
      f2671 = new String[]{f1208, f0451, f0683, f0611};
      f3512 = f2671[0];
      f4671 = f2671[1];
      f8098 = f2671[2];
      f4764 = f2671[3];
   }

   // $FF: synthetic method
   private static CallSite m0328(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f2671[var3] + var4;
   }
}
