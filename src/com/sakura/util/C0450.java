package com.sakura.util;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.sakura.internal.C0240;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import java.util.Locale;

public class C0450 extends C0739 {
   private final double f1769;
   private final double f6513;
   private final double f2002;
   private final String f2750;
   // $FF: synthetic field
   private static final String[] f3751;
   // $FF: synthetic field
   private static final String f5520;
   // $FF: synthetic field
   private static final String f3618;
   // $FF: synthetic field
   private static final String f5826;
   // $FF: synthetic field
   private static final String f3687;
   // $FF: synthetic field
   private static final String f7473;
   // $FF: synthetic field
   private static final String[] f4749 = new String[]{"%.0f", "%.1f", "%.2f", "\u0001 - \u0001", "\u0001\u0001"};
   // $FF: synthetic field
   private static final String f2789;
   // $FF: synthetic field
   private static final String f0582;
   // $FF: synthetic field
   private static final String f7894;
   // $FF: synthetic field
   private static final String f4069;
   // $FF: synthetic field
   private static final String f2734;

   public C0450(String var1, double var2, double var4, double var6, double var8, double var10, String var12) {
      super(var1, new double[]{var2, var4});
      this.f1769 = var6;
      this.f6513 = var8;
      this.f2002 = var10;
      this.f2750 = var12;
   }

   public double m2293() {
      return this.f1769;
   }

   public double m2402() {
      return this.f6513;
   }

   public double m0797() {
      return ((double[])this.f1551)[0];
   }

   public double PVMmkXdyhAAK() {
      return ((double[])this.f1551)[1];
   }

   public double m0744() {
      return this.m0797() + Math.random() * (this.PVMmkXdyhAAK() - this.m0797());
   }

   public void m2413(double var1) {
      double var3 = this.m2551(this.f1769 + (this.f6513 - this.f1769) * Math.max((double)0.0F, Math.min((double)1.0F, var1)));
      this.m1314(new double[]{Math.min(var3, ((double[])this.f1551)[1]), ((double[])this.f1551)[1]});
   }

   public void m1763(double var1) {
      double var3 = this.m2551(this.f1769 + (this.f6513 - this.f1769) * Math.max((double)0.0F, Math.min((double)1.0F, var1)));
      this.m1314(new double[]{((double[])this.f1551)[0], Math.max(var3, ((double[])this.f1551)[0])});
   }

   private double m2551(double var1) {
      double var3 = (double)Math.round((var1 - this.f1769) / this.f2002) * this.f2002 + this.f1769;
      return (double)Math.round(Math.max(this.f1769, Math.min(this.f6513, var3)) * (double)1000.0F) / (double)1000.0F;
   }

   public String m2405() {
      String var1 = this.f2002 >= (double)1.0F ? f5520 : (this.f2002 >= 0.1 ? f3618 : f5826);
      String var10000 = String.format(Locale.ROOT, var1 + var1, ((double[])this.f1551)[0], ((double[])this.f1551)[1]);
      return var10000 + this.f2750;
   }

   public void m1753() {
      this.f1551 = ((double[])this.f5632).clone();
   }

   public JsonElement m1898() {
      JsonArray var1 = new JsonArray();
      var1.add(((double[])this.f1551)[0]);
      var1.add(((double[])this.f1551)[1]);
      return var1;
   }

   public void m2070(JsonElement var1) {
      if (var1.isJsonArray() && var1.getAsJsonArray().size() == 2) {
         double var2 = this.m2551(var1.getAsJsonArray().get(0).getAsDouble());
         double var4 = this.m2551(var1.getAsJsonArray().get(1).getAsDouble());
         this.f1551 = new double[]{Math.min(var2, var4), Math.max(var2, var4)};
      }

   }

   static {
      f2789 = f4749[0];
      f0582 = f4749[1];
      f7894 = f4749[2];
      f4069 = f4749[3];
      f2734 = f4749[4];
      f3751 = new String[]{f2789, f0582, f7894, f4069, f2734};
      f5520 = f3751[0];
      f3618 = f3751[1];
      f5826 = f3751[2];
      f3687 = f3751[3];
      f7473 = f3751[4];
   }

   // $FF: synthetic method
   private static CallSite m2672(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f3751[var3] + var4;
   }
}
