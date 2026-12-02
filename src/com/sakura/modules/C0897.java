package com.sakura.modules;

import com.sakura.gui.C0227;
import com.sakura.internal.C0521;
import com.sakura.events.Events;
import net.minecraft.class_2338;
import net.minecraft.class_2680;

public final class C0897 {
   // $FF: synthetic field
   private static final String[] f6682;
   // $FF: synthetic field
   private static final String f0452;
   // $FF: synthetic field
   private static final String f6166;
   // $FF: synthetic field
   private static final String[] f0148 = C0521.m2283("r8i3LHpwM3krMfma+TmI95+NFDN9ZwEJ+qhhJvV5YyxGx/dSyq/YyA+BN1KSHr5cfYOyqWvoPaiTzfDH32qfNc1hHw5ZFByV5XkNPeKHKHhdeih7wF/okVUFwzGFDg==");
   // $FF: synthetic field
   private static final String f6052;
   // $FF: synthetic field
   private static final String trYHEkPTwezz;

   public static void m0408(C0043 var0) {
      var0.m1543(new C0336());
      var0.m1543(new C0219());
      var0.m1543(new C0078());
      var0.m1543(new C0297());
      var0.m1543(new C0909());
      var0.m1543(new C0075());
   }

   public static void m1849() {
      if (Events.m2115() != null) {
         for(C0985 var1 : Events.m2115().m1985()) {
            if (var1 instanceof C0776) {
               C0776 var2 = (C0776)var1;
               var2.m1849();
            } else if (var1 instanceof C0078) {
               C0078 var3 = (C0078)var1;
               var3.m1849();
            } else if (var1 instanceof C0075) {
               C0075 var4 = (C0075)var1;
               var4.m1849();
            } else if (var1 instanceof C0297) {
               C0297 var5 = (C0297)var1;
               var5.m1849();
            }
         }

      }
   }

   public static void m1466(int var0, int var1) {
      for(String var5 : new String[]{f0452, f6166}) {
         C0985 var6 = C0227.m2961(var5);
         if (var6 instanceof C0776 var7) {
            var7.m2380(var0, var1);
         }
      }

   }

   public static void m0549(class_2338 var0, class_2680 var1) {
      for(String var5 : new String[]{f0452, f6166}) {
         C0985 var6 = C0227.m2961(var5);
         if (var6 instanceof C0776 var7) {
            if (var6.m1868()) {
               var7.m0549(var0, var1);
            }
         }
      }

   }

   static {
      f6052 = f0148[0];
      trYHEkPTwezz = f0148[1];
      f6682 = new String[]{f6052, trYHEkPTwezz};
      f0452 = f6682[0];
      f6166 = f6682[1];
   }
}
