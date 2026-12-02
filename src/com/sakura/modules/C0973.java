package com.sakura.modules;

import com.sakura.internal.C0870;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.events.Events;
import com.sakura.render.C0574;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.class_1297;
import net.minecraft.class_2777;
import net.minecraft.class_634;

public final class C0973 extends C0836 {
   public static volatile C0973 f1588;
   public static final ThreadLocal f1993;
   private final C0918 f1759;
   private final C0918 f8048;
   private final C0365 f4568;
   private final C0365 f7491;
   private final C0365 f3262;
   private final ConcurrentLinkedQueue f3662;
   // $FF: synthetic field
   private static final String[] f4620;
   // $FF: synthetic field
   private static final String f1243;
   // $FF: synthetic field
   private static final String f7002;
   // $FF: synthetic field
   private static final String f3301;
   // $FF: synthetic field
   private static final String f3804;
   // $FF: synthetic field
   private static final String f6036;
   // $FF: synthetic field
   private static final String f5111;
   // $FF: synthetic field
   private static final String f5451;
   // $FF: synthetic field
   private static final String f7271;
   // $FF: synthetic field
   private static final String ufgdfcdDUVbKGKguMG;
   // $FF: synthetic field
   private static final int f2786 = 1389322217;
   // $FF: synthetic field
   private static final int f8232 = -159878061;
   // $FF: synthetic field
   private static final int f8092 = -770394102;
   // $FF: synthetic field
   private static final String[] f8067 = C0870.m1521("Tr1qea1lr2yKqZHM1/pcri54lEwTjZOCPxNtyxjEG+FQ9bEY6qZwCrOx589EFawcmcsYpH5iDBQgKR15cEQZYQaYe56T8dmKXO9mzeu4estWyIkXeBYzGCz2sob56U/hB+D90VOfcubwk8gYmWPPMGMtSRVnxug248PWKmIOZwAAEH8+8cLaQTl4J4+q/PDF8DcEgiQd15PCV3URAh+WnXfdlTSWmOX2+szjors1U/E8mHoTs4FEdQmRoeAublnrYsMGcpzVbid06wJmE4jbnK2cOazheQ9wvrI1vcOAT+jD9cn8QkQxu40hX4A6CIDBpniQTyfYLRW7WKZOCWlfcTU/H9vDvim8OpmMLWvqAj08BISVejz/UQyR5j+aGE9jPb01Cy4U+Fq1WfN6wRYPFRQS65pC7bkNXMLR/tElkRe5DVBmtq+A/BY7hvSd2PR+V0/qC8EuLfZuqUmjcvv6IfPH3LK27A2ucbT8r+QEYQ76bGls");
   // $FF: synthetic field
   private static final String f0278;
   // $FF: synthetic field
   private static final String f0966;
   // $FF: synthetic field
   private static final String f1894;
   // $FF: synthetic field
   private static final String f3643;
   // $FF: synthetic field
   private static final String f1207;
   // $FF: synthetic field
   private static final String f0572;
   // $FF: synthetic field
   private static final String f5744;
   // $FF: synthetic field
   private static final String f5255;
   // $FF: synthetic field
   private static final String f0209;

   public C0973() {
      super(f1243, f7002, C0574.s);
      this.f1759 = (C0918)this.m1867(new C0918(f3301, (double)4.0F, (double)3.0F, (double)6.0F, 0.1));
      this.f8048 = (C0918)this.m1867(new C0918(f3804, (double)180.0F, (double)50.0F, (double)500.0F, (double)10.0F, f6036));
      this.f4568 = (C0365)this.m1867(new C0365(f5111, true));
      this.f7491 = (C0365)this.m1867(new C0365(f5451, true));
      this.f3262 = (C0365)this.m1867(new C0365(f7271, false));
      this.f3662 = new ConcurrentLinkedQueue();
   }

   public boolean m2505(class_2777 var1, class_634 var2) {
      if (this.m1868() && !(Boolean)f1993.get()) {
         try {
            class_1297 var3 = C0420.m0170() == null ? null : C0420.m0170().method_8469(var1.comp_3237());
            if (var3 != null && C0420.m0603(var3, this.f4568.m0946(), this.f7491.m0946(), this.f3262.m0946(), false, (double)this.f1759.m2298())) {
               this.f3662.add(new com_sakura_ROOT.modules.C0405(var1, System.currentTimeMillis(), var2));
               return true;
            } else {
               return false;
            }
         } catch (RuntimeException var4) {
            return false;
         }
      } else {
         return false;
      }
   }

   public void m1252() {
      if (this.m1868()) {
         long var1 = System.currentTimeMillis();

         com_sakura_ROOT.modules.C0405 var3;
         while((var3 = (com_sakura_ROOT.modules.C0405)this.f3662.peek()) != null && var1 - var3.time >= (long)this.f8048.m2298()) {
            this.f3662.poll();
            this.m2399(var3);
         }

      }
   }

   private void m2399(com_sakura_ROOT.modules.C0405 var1) {
      f1993.set(Boolean.TRUE);

      try {
         ((com_sakura_ROOT.modules.C0175)var1.handler).sakura$onEntityPosition(var1.packet);
      } catch (RuntimeException var6) {
         Events.f4280.warn(ufgdfcdDUVbKGKguMG, var6);
      } finally {
         f1993.set(Boolean.FALSE);
      }

   }

   protected void m2067() {
      f1588 = this;
      this.f3662.clear();
   }

   protected void m0250() {
      com_sakura_ROOT.modules.C0405 var1;
      while((var1 = (com_sakura_ROOT.modules.C0405)this.f3662.poll()) != null) {
         this.m2399(var1);
      }

      if (f1588 == this) {
         f1588 = null;
      }

   }

   static {
      f0278 = f8067[0];
      f0966 = f8067[1];
      f1894 = f8067[2];
      f3643 = f8067[3];
      f1207 = f8067[4];
      f0572 = f8067[5];
      f5744 = f8067[6];
      f5255 = f8067[7];
      f0209 = f8067[8];
      f4620 = new String[]{f0278, f0966, f1894, f3643, f1207, f0572, f5744, f5255, f0209};
      f1243 = f4620[0];
      f7002 = f4620[1];
      f3301 = f4620[2];
      f3804 = f4620[3];
      f6036 = f4620[4];
      f5111 = f4620[5];
      f5451 = f4620[6];
      f7271 = f4620[7];
      ufgdfcdDUVbKGKguMG = f4620[8];
      f1993 = ThreadLocal.withInitial(() -> Boolean.FALSE);
   }

   // $FF: synthetic method
   private static int m2868(int var0) {
      return var0 ^ 1165198549;
   }

   // $FF: synthetic method
   private static int m1055(int var0) {
      return var0 ^ 1590514798;
   }

   // $FF: synthetic method
   private static int m2738(int var0) {
      return var0 ^ -2084741192;
   }
}
