package com.sakura.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.List;

public class C1004 extends C0739 {
   private final List f3490;

   public C1004(String var1, String var2, String... var3) {
      super(var1, var2);
      this.f3490 = List.of(var3);
   }

   public List m1985() {
      return this.f3490;
   }

   public boolean m0707(String var1) {
      return ((String)this.f1551).equalsIgnoreCase(var1);
   }

   public int m0222() {
      return Math.max(0, this.f3490.indexOf(this.f1551));
   }

   public void m0908(int var1) {
      int var2 = Math.floorMod(this.m0222() + var1, this.f3490.size());
      this.m1314((String)this.f3490.get(var2));
   }

   public JsonElement m1898() {
      return new JsonPrimitive((String)this.f1551);
   }

   public void m2070(JsonElement var1) {
      if (var1.isJsonPrimitive()) {
         String var2 = var1.getAsString();

         for(String var4 : this.f3490) {
            if (var4.equalsIgnoreCase(var2)) {
               this.f1551 = var4;
            }
         }
      }

   }
}
