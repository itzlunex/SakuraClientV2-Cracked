package com.sakura.modules;

import com.sakura.internal.C0546;
import com.sakura.util.C0702;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1923;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_634;
import net.minecraft.class_2902.class_2903;

public final class C0219 extends C0004 {
   private final C0702 f4831;
   private final Set f6476;
   private final Set f2133;
   private Iterator f8423;
   private C0154 f5321;
   // $FF: synthetic field
   private static final String[] f8526;
   // $FF: synthetic field
   private static final String f8332;
   // $FF: synthetic field
   private static final String f0633;
   // $FF: synthetic field
   private static final String f4017;
   // $FF: synthetic field
   private static final String f8093;
   // $FF: synthetic field
   private static final String f3612;
   // $FF: synthetic field
   private static final String f0752;
   // $FF: synthetic field
   private static final String f4424;
   // $FF: synthetic field
   private static final String f2547;
   // $FF: synthetic field
   private static final String f7164;
   // $FF: synthetic field
   private static final int f6700 = 588310782;
   // $FF: synthetic field
   private static final String[] f1311 = C0546.m0973("MvBs9xTKVlPFG+mhATnC1DkC4GudTqQlPXObSnkI6oIkjPYxfFpmRvtIQkVYFkeZ+pKXjAvZeD9fw1KrkkG34iPJ52SnjZEyU/slHvIGHzoFHtU0r6+ioW/Y4vi4B/R6KHInGLrE1KjWIGk0x6Hc36/T7AKA6PStMfQ4R5ek3/6i2YOkwPoD2UQ/CNk+4M5jCFL53ACmUQ1QP8WxntMB4ei+37qAjSPmfW6x2o7Lg+jHkVZnFseF8/3kcPPVLmweXsSXc+G7OSASm52fzw4X8KrDDsI0GNR2DuQd+qZc+hzwR2C94YJYISYhPYtHoXklrPfbrT0XadRhwxUHeQ5RnZ7iPpP3wxM9mboCmzboSBMCwILCkaRKCEC1An290sr70hH1NhDokXezpnlpqbrQSfUQ7ADijS+d4nsO/oLxuNt4enivL8Jvp/ly6UhJCLh5jJT1niK2IZrpU68iFsX4QMU/ksz/hHdsGE4=");
   // $FF: synthetic field
   private static final String f3436;
   // $FF: synthetic field
   private static final String f1670;
   // $FF: synthetic field
   private static final String f6560;
   // $FF: synthetic field
   private static final String f3758;
   // $FF: synthetic field
   private static final String f4688;
   // $FF: synthetic field
   private static final String f8441;
   // $FF: synthetic field
   private static final String f6352;
   // $FF: synthetic field
   private static final String f1983;
   // $FF: synthetic field
   private static final String f3455;

   public C0219() {
      super(f8332, f0633, false);
      this.f4831 = (C0702)this.m1867(new C0702(f4017, -65536, false));
      this.f6476 = new HashSet();
      this.f2133 = new HashSet();
      this.f8423 = Collections.emptyIterator();
   }

   protected int m0944() {
      return f2862.field_1690.method_38521() + 3;
   }

   protected com_sakura_ROOT.modules.C0462 m3174() {
      this.f5321 = new C0154(f2862.field_1687);
      return new com_sakura_ROOT.modules.C0462();
   }

   protected boolean m0636(class_2680 var1) {
      int var2 = C0154.m2606(var1);
      return var2 >= 0;
   }

   protected void m0051(com_sakura_ROOT.modules.C0462 var1, class_2338 var2, class_2680 var3) {
      int var4 = C0154.m2606(var3);
      if (var4 == 16) {
         Boolean var5 = this.f5321.m2627();
         if (var5 != null) {
            if (C0243.m2659(var3).equals(f8093) == var5) {
               ++var1.VdRonYR3VjbJx5;
            } else {
               ++var1.utpyLgvVEc6dT8zfkeUwVY;
            }
         }
      } else if (var4 >= 0 && this.f5321.m2609(var2, var3, var4)) {
         ++var1.i9k3eQkEkPBYWo24YZZxozz;
      }

   }

   protected boolean m0611() {
      return true;
   }

   protected void m2445(com_sakura_ROOT.modules.C0462 var1, class_2818 var2, int var3, int var4) {
      int var5 = (var2.method_12004().field_9181 << 4) + var3;
      int var6 = (var2.method_12004().field_9180 << 4) + var4;
      int var7 = var2.method_12032(class_2903.field_13197).method_12603(var3, var4);
      if (this.f5321.m2767(new class_2338(var5, var7, var6), true, true)) {
         ++var1.i9k3eQkEkPBYWo24YZZxozz;
      }

   }

   protected void m1397(long var1, com_sakura_ROOT.modules.C0462 var3) {
      if (var3.utpyLgvVEc6dT8zfkeUwVY >= 3 && var3.VdRonYR3VjbJx5 == 0) {
         var3.i9k3eQkEkPBYWo24YZZxozz += var3.utpyLgvVEc6dT8zfkeUwVY;
      }

      com_sakura_ROOT.modules.C0462 var4 = (com_sakura_ROOT.modules.C0462)this.f3362.get(var1);
      if (var4 != null) {
         var3.i9k3eQkEkPBYWo24YZZxozz = Math.max(var3.i9k3eQkEkPBYWo24YZZxozz, var4.i9k3eQkEkPBYWo24YZZxozz);
      }

      super.m1969(var1, var3);
   }

   protected void m0477() {
      this.f6476.clear();
      this.f2133.clear();
      this.f8423 = Collections.emptyIterator();
      this.f5321 = null;
   }

   public void m0549(class_2338 var1, class_2680 var2) {
      super.m0549(var1, var2);
      class_634 var3 = f2862.method_1562();
      if (C0243.m2659(var2).equals(f3612) && var3 != null && var3.method_52790() != null && var3.method_52790().contains(f0752) && C0243.m1396(var2, f4424, 0) > 0 && C0243.m1396(var2, f4424, 25) < 25 && C0243.m2659(f2862.field_1687.method_8320(C0243.m0245(var1, 0, 1, 0))).equals(f2547) && this.f2133.add(var1.method_10063())) {
         long var4 = class_1923.method_8331(var1.method_10263() >> 4, var1.method_10260() >> 4);
         com_sakura_ROOT.modules.C0462 var6 = (com_sakura_ROOT.modules.C0462)this.f3362.computeIfAbsent(var4, (var0) -> new com_sakura_ROOT.modules.C0462());
         var6.i9k3eQkEkPBYWo24YZZxozz = Math.max(1, var6.i9k3eQkEkPBYWo24YZZxozz);
      }

   }

   protected void m1023() {
      this.f6476.retainAll(this.f3362.keySet());
      if (!this.f8423.hasNext()) {
         this.f8423 = (new ArrayList(this.f3362.keySet())).iterator();
      }

      byte var1 = 4;
      int var2 = 2 * var1 + 2;

      for(int var3 = 0; var3 < 32 && this.f8423.hasNext(); ++var3) {
         long var4 = (Long)this.f8423.next();
         int var6 = class_1923.method_8325(var4);
         int var7 = class_1923.method_8332(var4);
         int var8 = 0;
         int var9 = 0;
         boolean var10 = false;

         for(Map.Entry var12 : this.f3362.entrySet()) {
            int var13 = class_1923.method_8325((Long)var12.getKey()) - var6;
            int var14 = class_1923.method_8332((Long)var12.getKey()) - var7;
            com_sakura_ROOT.modules.C0462 var15 = (com_sakura_ROOT.modules.C0462)var12.getValue();
            if (var15.i9k3eQkEkPBYWo24YZZxozz > 0) {
               var10 |= C0840.m2098(var13, var14, var1);
               if (C0840.m2098(var13, var14, var2)) {
                  var8 += var15.i9k3eQkEkPBYWo24YZZxozz;
               }

               var9 |= C0840.m1033(var13, var14, var1, var2);
            }
         }

         if (C0840.m0974(var10, false, var8, 40, var9)) {
            this.f6476.add(var4);
         } else {
            this.f6476.remove(var4);
         }
      }

   }

   public void m0925(WorldRenderContext var1, float var2) {
      for(long var4 : this.f6476) {
         if (f2862.field_1687 != null && f2862.field_1687.method_8393(class_1923.method_8325(var4), class_1923.method_8332(var4))) {
            int var6 = class_1923.method_8325(var4) << 4;
            int var7 = class_1923.method_8332(var4) << 4;
            C0953.m2754(new class_238((double)var6, (double)63.0F, (double)var7, (double)(var6 + 16), 63.05, (double)(var7 + 16)), this.f4831.m0222(), 100, true, true);
         }
      }

   }

   public String m1624() {
      return this.f6476.size().makeConcatWithConstants<invokedynamic>(this.f6476.size());
   }

   static {
      f3436 = f1311[0];
      f1670 = f1311[1];
      f6560 = f1311[2];
      f3758 = f1311[3];
      f4688 = f1311[4];
      f8441 = f1311[5];
      f6352 = f1311[6];
      f1983 = f1311[7];
      f3455 = f1311[8];
      f8526 = new String[]{f3436, f1670, f6560, f3758, f4688, f8441, f6352, f1983, f3455};
      f8332 = f8526[0];
      f0633 = f8526[1];
      f4017 = f8526[2];
      f8093 = f8526[3];
      f3612 = f8526[4];
      f0752 = f8526[5];
      f4424 = f8526[6];
      f2547 = f8526[7];
      f7164 = f8526[8];
   }

   // $FF: synthetic method
   private static CallSite m0963(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f8526[var3] + var4;
   }

   // $FF: synthetic method
   private static int m0818(int var0) {
      return var0 ^ 956382730;
   }
}
