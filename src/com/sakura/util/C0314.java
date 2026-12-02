package com.sakura.util;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.sakura.internal.C0980;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class C0314 extends C0739 {
   private final List f0911;
   // $FF: synthetic field
   private static final String[] f6208;
   // $FF: synthetic field
   private static final String f8025;
   // $FF: synthetic field
   private static final String f3426;
   // $FF: synthetic field
   private static final String[] f2751 = new String[]{"None", "\u0001 selected"};
   // $FF: synthetic field
   private static final String f3369;
   // $FF: synthetic field
   private static final String f6730;

   public C0314(String var1, List var2, String... var3) {
      super(var1, new LinkedHashSet(List.of(var3)));
      this.f0911 = var2;
   }

   public List m1985() {
      return this.f0911;
   }

   public boolean m0707(String var1) {
      return ((Set)this.f1551).contains(var1);
   }

   public void m1606(String var1) {
      LinkedHashSet var2 = new LinkedHashSet((Collection)this.f1551);
      if (!var2.remove(var1)) {
         var2.add(var1);
      }

      this.m1314(var2);
   }

   public List m1670() {
      ArrayList var1 = new ArrayList();

      for(String var3 : this.f0911) {
         if (((Set)this.f1551).contains(var3)) {
            var1.add(var3);
         }
      }

      return var1;
   }

   public String m1092() {
      int var1 = ((Set)this.f1551).size();
      if (var1 == 0) {
         return f8025;
      } else {
         return var1 == 1 ? (String)((Set)this.f1551).iterator().next() : var1.makeConcatWithConstants<invokedynamic>(var1);
      }
   }

   public void m1753() {
      this.f1551 = new LinkedHashSet((Collection)this.f5632);
   }

   public JsonElement m1898() {
      JsonArray var1 = new JsonArray();

      for(String var3 : this.m1670()) {
         var1.add(var3);
      }

      return var1;
   }

   public void m2070(JsonElement var1) {
      if (var1.isJsonArray()) {
         LinkedHashSet var2 = new LinkedHashSet();

         for(JsonElement var4 : var1.getAsJsonArray()) {
            String var5 = var4.getAsString();

            for(String var7 : this.f0911) {
               if (var7.equalsIgnoreCase(var5)) {
                  var2.add(var7);
               }
            }
         }

         this.f1551 = var2;
      }

   }

   static {
      f3369 = f2751[0];
      f6730 = f2751[1];
      f6208 = new String[]{f3369, f6730};
      f8025 = f6208[0];
      f3426 = f6208[1];
   }

   // $FF: synthetic method
   private static CallSite m1376(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f6208[var3] + var4;
   }
}
