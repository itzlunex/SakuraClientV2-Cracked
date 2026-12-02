package com.sakura.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;

public class C0085 extends C0739 {
   private final Runnable f7461;
   private final boolean f0651;

   public C0085(String var1, Runnable var2) {
      this(var1, false, var2);
   }

   public C0085(String var1, boolean var2, Runnable var3) {
      super(var1, false);
      this.f7461 = var3;
      this.f0651 = var2;
   }

   public boolean m0946() {
      return this.f0651;
   }

   public void m3171() {
      this.f7461.run();
   }

   public void m1753() {
   }

   public JsonElement m1898() {
      return JsonNull.INSTANCE;
   }

   public void m2070(JsonElement var1) {
   }
}
