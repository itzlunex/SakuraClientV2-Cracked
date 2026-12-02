package com.sakura.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;

public class C1046 extends C0739 {
   private final List f3619 = new ArrayList();

   public C1046(String var1) {
      super(var1, true);
   }

   public C0739 m1867(C0739 var1) {
      this.f3619.add(var1);
      return var1;
   }

   public List m1985() {
      return this.f3619;
   }

   public void m1753() {
      for(C0739 var2 : this.f3619) {
         var2.m1753();
      }

   }

   public JsonElement m1898() {
      JsonObject var1 = new JsonObject();

      for(C0739 var3 : this.f3619) {
         var1.add(var3.m1510(), var3.m1898());
      }

      return var1;
   }

   public void m2070(JsonElement var1) {
      if (var1.isJsonObject()) {
         JsonObject var2 = var1.getAsJsonObject();

         for(C0739 var4 : this.f3619) {
            if (var2.has(var4.m1510())) {
               try {
                  var4.m2070(var2.get(var4.m1510()));
               } catch (RuntimeException var6) {
               }
            }
         }
      }

   }
}
