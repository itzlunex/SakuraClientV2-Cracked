package com.sakura.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public class C0365 extends C0739 {
   public C0365(String var1, boolean var2) {
      super(var1, var2);
   }

   public boolean m0946() {
      return (Boolean)this.f1551;
   }

   public void m3171() {
      this.m1314(!(Boolean)this.f1551);
   }

   public JsonElement m1898() {
      return new JsonPrimitive((Boolean)this.f1551);
   }

   public void m2070(JsonElement var1) {
      if (var1.isJsonPrimitive()) {
         this.f1551 = var1.getAsBoolean();
      }

   }
}
