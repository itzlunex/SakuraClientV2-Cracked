package com.sakura.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public class C0560 extends C0739 {
   public C0560(String var1) {
      super(var1, -1);
   }

   public int m1791() {
      return (Integer)this.f1551;
   }

   public JsonElement m1898() {
      return new JsonPrimitive((Number)this.f1551);
   }

   public void m2070(JsonElement var1) {
      if (var1.isJsonPrimitive()) {
         this.f1551 = var1.getAsInt();
      }

   }
}
