package com.sakura.modules;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.sakura.internal.C0254;
import com.sakura.util.C0739;

public final class C0694 extends C0739 {
   // $FF: synthetic field
   private static final int f0406 = -677848896;
   // $FF: synthetic field
   private static final String[] f5514 = C0254.m1390("4aXWtKUHWFxWNKy15Yy+Jyk+K59JjH2afo1o+MFjtN/KGAv6");
   // $FF: synthetic field
   private static final String f0360;

   public C0694(String var1, String var2) {
      super(var1, var2);
   }

   public JsonElement m1898() {
      Object var1 = this.m1445();
      return new JsonPrimitive(var1 == null ? f0360 : var1.toString());
   }

   public void m2070(JsonElement var1) {
      if (var1 != null && var1.isJsonPrimitive()) {
         this.m1314(var1.getAsString());
      }

   }

   // $FF: synthetic method
   private static int m2153(int var0) {
      return var0 ^ -1208629192;
   }

   static {
      f0360 = f5514[0];
   }
}
