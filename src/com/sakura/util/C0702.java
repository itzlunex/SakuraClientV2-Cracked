package com.sakura.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0819;
import com.sakura.internal.C0370;
import com.sakura.events.Events;

public class C0702 extends C0739 {
   private boolean f0699;
   private final boolean f4243;
   // $FF: synthetic field
   private static final String[] f2830;
   // $FF: synthetic field
   private static final String f1185;
   // $FF: synthetic field
   private static final String f2929;
   // $FF: synthetic field
   private static final String[] f6384 = C0370.m1133("5sKvLe4nxhMdIMHAvbLuzbF9s/sCUqAR3ngpD9EsLLSzbGApg4h5o9A8ZwHK6ZFHtSOY7RW3FqL81A==");
   // $FF: synthetic field
   private static final String f7789;
   // $FF: synthetic field
   private static final String f4405;

   public C0702(String var1, int var2, boolean var3) {
      super(var1, var2);
      this.f0699 = var3;
      this.f4243 = var3;
   }

   public boolean m0946() {
      return this.f0699;
   }

   public void m0712(boolean var1) {
      this.f0699 = var1;
      Events.m2000();
   }

   public int m2586(float var1) {
      if (C0819.m0946()) {
         return C0819.m2547(var1, C0067.m1130((Integer)this.f1551));
      } else {
         return this.f0699 ? Events.m1148().m2586(var1) : (Integer)this.f1551;
      }
   }

   public int m0222() {
      return this.m2586(0.0F);
   }

   public void m1753() {
      super.m1753();
      this.f0699 = this.f4243;
   }

   public JsonElement m1898() {
      JsonObject var1 = new JsonObject();
      var1.addProperty(f1185, (Number)this.f1551);
      var1.addProperty(f2929, this.f0699);
      return var1;
   }

   public void m2070(JsonElement var1) {
      if (var1.isJsonObject()) {
         JsonObject var2 = var1.getAsJsonObject();
         if (var2.has(f1185)) {
            this.f1551 = var2.get(f1185).getAsInt();
         }

         if (var2.has(f2929)) {
            this.f0699 = var2.get(f2929).getAsBoolean();
         }
      }

   }

   static {
      f7789 = f6384[0];
      f4405 = f6384[1];
      f2830 = new String[]{f7789, f4405};
      f1185 = f2830[0];
      f2929 = f2830[1];
   }
}
