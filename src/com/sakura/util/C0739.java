package com.sakura.util;

import com.google.gson.JsonElement;
import com.sakura.events.Events;
import java.util.function.BooleanSupplier;

public abstract class C0739 {
   private final String f6734;
   protected Object f1551;
   protected final Object f5632;
   private BooleanSupplier f3143 = () -> true;

   protected C0739(String var1, Object var2) {
      this.f6734 = var1;
      this.f1551 = var2;
      this.f5632 = var2;
   }

   public String m1510() {
      return this.f6734;
   }

   public Object m1445() {
      return this.f1551;
   }

   public void m1314(Object var1) {
      this.f1551 = var1;
      Events.m2000();
   }

   public void m1753() {
      this.f1551 = this.f5632;
   }

   public boolean m0693() {
      return this.f3143.getAsBoolean();
   }

   public C0739 m1426(BooleanSupplier var1) {
      this.f3143 = var1;
      return this;
   }

   public abstract JsonElement m1898();

   public abstract void m2070(JsonElement var1);
}
