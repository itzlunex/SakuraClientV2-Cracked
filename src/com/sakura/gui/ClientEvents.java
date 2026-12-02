package com.sakura.gui;

import com.sakura.internal.C0987;
import com.sakura.util.C0085;
import com.sakura.events.Events;
import com.sakura.modules.C0030;
import com.sakura.modules.C0043;
import com.sakura.modules.C0306;
import com.sakura.modules.C0432;
import com.sakura.modules.C0433;
import com.sakura.modules.C0484;
import com.sakura.modules.C0487;
import com.sakura.modules.C0784;
import com.sakura.modules.C0897;
import com.sakura.modules.C0907;
import com.sakura.modules.C0985;
import com.sakura.modules.C0998;
import com.sakura.modules.C1008;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.class_310;

public final class ClientEvents {
   public static final ExecutorService f6369;
   private static long f2199;
   private static boolean f7319;
   // $FF: synthetic field
   private static final String[] f2451;
   // $FF: synthetic field
   private static final String f7629;
   // $FF: synthetic field
   private static final String f1267;
   // $FF: synthetic field
   private static final String f0413;
   // $FF: synthetic field
   private static final String f1121;
   // $FF: synthetic field
   private static final String f2825;
   // $FF: synthetic field
   private static final String f3532;
   // $FF: synthetic field
   private static final String f1158;
   // $FF: synthetic field
   private static final String[] f4454 = C0987.m1705("vUNIdpjJJghxGNQEmGCiOVTi6OBvTsJPW8jbu01OfuzLY1ypZ2w67HnCHQ6jGTsy7XnAlG2aNvCsnh8ubExp35knkbNZVr72vIyIBO/l83t1lk7+QyZM2StDDRXq+1ZGcJJ4CABSEMdmL275IQ6gSD2vGtLiQRmcgSW9rDlpB39Ol7XWvZpKjM0mrSozkFUjY+jtCDHt9Fl938ZbppuVnvwmhdEx6cjX9r/7r5cVfr57WRjCIGLHJZ+zvQ39NTrO8FHfI/0zhuAsqR8pfhwRKPO26yzWkCTqP/y+/cKH+0Qg18pX69hWf473t3E7+4Fy0QSBMIORe7t56gzjDkbH08gIvZ+GF0pEEwYhtucTU/Kwzvyars/W0zD2lbhv5nmr2H8PWZsOYMpBK6CAU0f41IuzqpMbKDm3b8cuv9Ou7iCnVQ==");
   // $FF: synthetic field
   private static final String f1403;
   // $FF: synthetic field
   private static final String f0772;
   // $FF: synthetic field
   private static final String f6472;
   // $FF: synthetic field
   private static final String f3344;
   // $FF: synthetic field
   private static final String f2972;
   // $FF: synthetic field
   private static final String f1519;
   // $FF: synthetic field
   private static final String f7494;

   public static void m0408(C0043 var0) {
      C0897.m0408(var0);
      var0.m1543(new C0433());
      var0.m1543(new C0784());
      var0.m1543(new C0487());
      var0.m1543(new C0432());
      var0.m1543(new C0907());
      var0.m1543(new C0306());
      var0.m1543(new C0998());
      var0.m1543(new C1008());

      for(C0985 var2 : var0.m1985()) {
         if (var2.m2433().equals(f7629)) {
            var2.m2094().add(0, new C0085(f1267, ClientEvents::m1552));
         }
      }

   }

   public static void m3140() {
      if (!f7319) {
         f7319 = true;
         f6369.execute(C0640::m3230);
         Events.f4280.info(f0413);
      }
   }

   public static void m1552() {
      class_310 var0 = class_310.method_1551();
      var0.method_1507(new C0575(var0.field_1755));
   }

   public static void m1849() {
      C0897.m1849();
      if (Events.m2115() != null) {
         C0985 var0 = C0227.m2961(f1121);
         if (var0 instanceof C0487) {
            C0487 var1 = (C0487)var0;
            var1.m1849();
         }

         C0985 var4 = C0227.m2961(f2825);
         if (var4 instanceof C0030) {
            C0030 var2 = (C0030)var4;
            var2.m1849();
         }

         C0985 var5 = C0227.m2961(f3532);
         if (var5 instanceof C0484) {
            C0484 var3 = (C0484)var5;
            if (var3.m1868()) {
               var3.m1849();
            }
         }

         C0227.m1849();
      }
   }

   public static void m1611() {
      long var0 = System.nanoTime();
      double var2 = f2199 == 0L ? 0.016666666666666666 : Math.min(0.05, (double)(var0 - f2199) / (double)1.0E9F);
      f2199 = var0;
      C0972.m2004(var2);
      if (Events.m2115() != null) {
         C0985 var4 = C0227.m2961(f1121);
         if (var4 instanceof C0487) {
            C0487 var5 = (C0487)var4;
            var5.m1611();
         }

         C0985 var7 = C0227.m2961(f3532);
         if (var7 instanceof C0484) {
            C0484 var6 = (C0484)var7;
            var6.m2004(var2);
         }

         C0227.m2004(var2);
      }
   }

   static {
      f1403 = f4454[0];
      f0772 = f4454[1];
      f6472 = f4454[2];
      f3344 = f4454[3];
      f2972 = f4454[4];
      f1519 = f4454[5];
      f7494 = f4454[6];
      f2451 = new String[]{f1403, f0772, f6472, f3344, f2972, f1519, f7494};
      f7629 = f2451[0];
      f1267 = f2451[1];
      f0413 = f2451[2];
      f1121 = f2451[3];
      f2825 = f2451[4];
      f3532 = f2451[5];
      f1158 = f2451[6];
      f6369 = Executors.newSingleThreadExecutor((var0) -> {
         Thread var1 = new Thread(var0, f1158);
         var1.setDaemon(true);
         return var1;
      });
   }
}
