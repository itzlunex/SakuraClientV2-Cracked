package com.sakura.modules;

import com.sakura.render.C0574;

final class C0883 extends Record {
   private final C0574 f8008;
   private final String f4634;
   private final String f1851;

   private C0883(C0574 var1, String var2, String var3) {
      this.f8008 = var1;
      this.f4634 = var2;
      this.f1851 = var3;
   }

   public final String toString() {
      return this.toString<invokedynamic>(this);
   }

   public final int hashCode() {
      return this.hashCode<invokedynamic>(this);
   }

   public final boolean equals(Object var1) {
      return this.equals<invokedynamic>(this, var1);
   }

   public C0574 m0074() {
      return this.f8008;
   }

   public String m1155() {
      return this.f4634;
   }

   public String m0637() {
      return this.f1851;
   }
}
