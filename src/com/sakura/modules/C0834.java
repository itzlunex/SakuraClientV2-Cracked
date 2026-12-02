package com.sakura.modules;

import com.sakura.internal.C0356;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.render.C0574;

public class C0834 extends C0374 {
   public static C0834 f5671;
   public final C0918 f3988;
   public final C0918 f7195;
   public final C0365 f3491;
   public final C0365 f7829;
   private boolean f1800;
   // $FF: synthetic field
   private static final String[] f5876;
   // $FF: synthetic field
   private static final String f5179;
   // $FF: synthetic field
   private static final String f2049;
   // $FF: synthetic field
   private static final String f5245;
   // $FF: synthetic field
   private static final String f0304;
   // $FF: synthetic field
   private static final String f1822;
   // $FF: synthetic field
   private static final String f5743;
   // $FF: synthetic field
   private static final String f3270;
   // $FF: synthetic field
   private static final int f0210 = 615965066;
   // $FF: synthetic field
   private static final String[] f1320 = C0356.m0036("7p74ZePZ/b4w4VNyJEGym+dF6gJUl93pHCJNXR6L6lbOQ7b43tMvWh9ninmGtpACsnQ5/awnLpVHa/vFhVxeFYzlInbO4YLDqqR9Ji6cGDzuWEl30ZWJbq8klkk2T33MPdL02gBw4puFhhgu9eJqZyHAZl6reT8xh9rXjLfnU4VfVscRuEVCLF2hhA1M8wMAAA1FSSfrZvoWUSusgv1PCIZ3Q//S4BEMAAWI6qDfUpE5rSe0Y2SCyMSuqTqkaOoIjt7hSObTqpQmVqdDTkb06v7XuzLrYoFQH9k30TgQSxvnicWNWy/8M6XfAqrdLuGFrx3c4TdMVPQfLe7bhfZmIZMJkvOELMLNahvwwzxsaNSWK8omPbAYbxCi2JVO21+N/gHIMl9JYGtgskbevTPQ3GTAYtBUrDA4l7fcMsuUfOVQWU9G");
   // $FF: synthetic field
   private static final String f4932;
   // $FF: synthetic field
   private static final String f0136;
   // $FF: synthetic field
   private static final String f0346;
   // $FF: synthetic field
   private static final String f8527;
   // $FF: synthetic field
   private static final String f2241;
   // $FF: synthetic field
   private static final String f0319;
   // $FF: synthetic field
   private static final String f2772;

   public C0834() {
      super(f5179, f2049, C0418.e, C0574.g);
      this.f3988 = (C0918)this.m1867(new C0918(f5245, (double)600.0F, (double)100.0F, (double)2000.0F, (double)50.0F));
      this.f7195 = (C0918)this.m1867(new C0918(f0304, (double)60.0F, (double)20.0F, (double)240.0F, (double)5.0F));
      this.f3491 = (C0365)this.m1867(new C0365(f1822, true));
      this.f7829 = (C0365)this.m1867(new C0365(f5743, false));
      f5671 = this;
   }

   public boolean m1649() {
      return false;
   }

   public String m1624() {
      return this.f1800 ? f3270 : null;
   }

   public void m1252() {
      int var1 = f2862.method_47599();
      if (var1 > 0) {
         int var2 = this.f7195.m1886();
         if (!this.f1800 && var1 < var2 - 5) {
            this.f1800 = true;
         } else if (this.f1800 && var1 > var2 + 5) {
            this.f1800 = false;
         }

      }
   }

   protected void m0250() {
      this.f1800 = false;
   }

   public static int m2285() {
      if (f5671 != null && f5671.m1868()) {
         int var0 = f5671.f3988.m1886();
         if (f5671.f1800 && f5671.f3491.m0946()) {
            var0 = Math.min(var0, 250);
         }

         return var0;
      } else {
         return 600;
      }
   }

   public static boolean m1358() {
      if (f5671 != null && f5671.m1868()) {
         if (f5671.f7829.m0946()) {
            return false;
         } else {
            return !f5671.f1800 || !f5671.f3491.m0946();
         }
      } else {
         return true;
      }
   }

   static {
      f4932 = f1320[0];
      f0136 = f1320[1];
      f0346 = f1320[2];
      f8527 = f1320[3];
      f2241 = f1320[4];
      f0319 = f1320[5];
      f2772 = f1320[6];
      f5876 = new String[]{f4932, f0136, f0346, f8527, f2241, f0319, f2772};
      f5179 = f5876[0];
      f2049 = f5876[1];
      f5245 = f5876[2];
      f0304 = f5876[3];
      f1822 = f5876[4];
      f5743 = f5876[5];
      f3270 = f5876[6];
   }

   // $FF: synthetic method
   private static int m2245(int var0) {
      return var0 ^ 1147287474;
   }
}
