package com.sakura.modules;

public final class C0508 {
   private boolean f1393 = true;

   public boolean m0215(double var1, int var3) {
      if (Double.isFinite(var1) && var3 >= -60 && var3 <= 2) {
         if (var1 >= (double)(var3 + 1)) {
            this.f1393 = true;
         }

         if (this.f1393 && var1 < (double)var3) {
            this.f1393 = false;
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public void m2987() {
      this.f1393 = true;
   }
}
