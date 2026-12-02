package com.sakura.modules;

import com.sakura.internal.C0122;
import com.sakura.util.C0918;
import net.minecraft.class_634;

public final class C0075 extends C0355 {
   private final C0918 f2328;
   private class_634 f3668;
   private final C1015 f1739;
   // $FF: synthetic field
   private static final String[] f2155;
   // $FF: synthetic field
   private static final String f6056;
   // $FF: synthetic field
   private static final String f0448;
   // $FF: synthetic field
   private static final String f1539;
   // $FF: synthetic field
   private static final int f5703 = 350943174;
   // $FF: synthetic field
   private static final int f6838 = 722680153;
   // $FF: synthetic field
   private static final String[] f7934 = C0122.m1121("uoCXOdpf6jkT6y5VhyYbbsrdf1xVPipP/vsbsY63KWDY0zSwKUoC3p3fh7kQsoIZhJ99xdgklXlrozU7+x3VZDfjpyRy4Qc32Pyl7rrZj6RiqF9w1aKf8o/q3OtytVP0FRW/6XQIR0QVfOmeW/8Vx+zPFL5nBA0M/He7oUvrwUzZOd74oc2t87BWJ+rQk6UE+KxGwToarMDAyLjRvV6XsGdqW2/4Ee6vTn7uknOqkxna6zs5NWrkvRW8TRAVJqJb2MlfX8DAdntQlc6T");
   // $FF: synthetic field
   private static final String f7869;
   // $FF: synthetic field
   private static final String f6777;
   // $FF: synthetic field
   private static final String f5919;

   public C0075() {
      super(f6056, f0448);
      this.f2328 = (C0918)this.m1867(new C0918(f1539, (double)1.0F, (double)1.0F, (double)90.0F, (double)1.0F));
      this.f1739 = new C1015();
   }

   protected void m2067() {
      this.f3668 = f2862.method_1562();
      this.f1739.m1857();
      if (this.f3668 != null && f2862.field_1724 != null && f2862.field_1687 != null) {
         String var1 = this.f1739.m1653(this.f3668, this.f2328.m1886(), System.nanoTime());
         if (var1 != null) {
            this.f3668.method_45730(var1);
         }
      }

   }

   public void m1849() {
      if (this.m1868()) {
         if (this.f1739.m1140() && this.f3668 == f2862.method_1562() && f2862.field_1724 != null && f2862.field_1687 != null) {
            String var1 = this.f1739.m3158(f2862.method_1562(), System.nanoTime());
            if (var1 != null) {
               this.f3668.method_45730(var1);
               this.m1693(false, false);
            }

         } else {
            this.m1693(false, false);
         }
      }
   }

   public void m1252() {
   }

   protected void m0250() {
      this.f3668 = null;
      this.f1739.m1857();
   }

   static {
      f7869 = f7934[0];
      f6777 = f7934[1];
      f5919 = f7934[2];
      f2155 = new String[]{f7869, f6777, f5919};
      f6056 = f2155[0];
      f0448 = f2155[1];
      f1539 = f2155[2];
   }

   // $FF: synthetic method
   private static int m3325(int var0) {
      return var0 ^ 1449950749;
   }

   // $FF: synthetic method
   private static int m1323(int var0) {
      return var0 ^ 625550422;
   }
}
