package com.sakura.worldutil;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_310;

public final class C0039 {
   private static final class_310 f6989 = class_310.method_1551();
   private static final List f5599 = new ArrayList();
   private static class_1309 f4635;
   private static long f5700;
   private static boolean f0880;
   private static int f4661;
   private static int f7131;
   private static long f4279 = System.currentTimeMillis();
   private static boolean f6090;
   private static int f7242;
   private static long f4524;
   private static double f3354;

   private C0039() {
   }

   public static void m3162(Consumer var0) {
      f5599.add(var0);
   }

   public static void m2892(class_1297 var0) {
      if (var0 instanceof class_1309 var1) {
         if (var1.method_5805()) {
            if (var1 != f4635) {
               f0880 = false;
            }

            f4635 = var1;
            long var2 = System.currentTimeMillis();
            f5700 = var2;
            if (f6989.field_1724 != null) {
               f3354 = Math.sqrt(f6989.field_1724.method_5858(var0));
               f7242 = var2 - f4524 < 4000L ? f7242 + 1 : 1;
               f4524 = var2;
            }
         }
      }

   }

   public static void m0792() {
      long var0 = System.currentTimeMillis();
      if (f4635 != null) {
         boolean var2 = f4635.method_29504() || f4635.method_6032() <= 0.0F;
         if (var2 && !f0880 && var0 - f5700 < 4000L) {
            f0880 = true;
            if (f4635 instanceof class_1657) {
               ++f4661;
            }

            for(Consumer var4 : f5599) {
               var4.accept(f4635);
            }
         }

         if (var0 - f5700 > 20000L || f4635.method_31481() && var0 - f5700 > 2000L) {
            f4635 = null;
         }
      }

      if (f6989.field_1724 != null) {
         boolean var5 = f6989.field_1724.method_29504();
         if (var5 && !f6090) {
            ++f7131;
         }

         f6090 = var5;
      }

      if (f7242 > 0 && var0 - f4524 > 5000L) {
         f7242 = 0;
      }

   }

   public static class_1309 m2908(boolean var0, long var1, boolean var3) {
      return m0145(var0, var1, var3, (double)48.0F);
   }

   public static class_1309 m0145(boolean var0, long var1, boolean var3, double var4) {
      if (f6989.field_1724 == null) {
         return null;
      } else {
         if (var0) {
            class_1297 var7 = f6989.field_1692;
            if (var7 instanceof class_1309) {
               class_1309 var6 = (class_1309)var7;
               if (m0778(var6, var3)) {
                  return var6;
               }
            }
         }

         return f4635 != null && m0778(f4635, var3) && System.currentTimeMillis() - f5700 < var1 && f4635.method_5858(f6989.field_1724) < var4 * var4 ? f4635 : null;
      }
   }

   private static boolean m0778(class_1309 var0, boolean var1) {
      return var0.method_5805() && !var0.method_31481() && var0 != f6989.field_1724 && (!var1 || var0 instanceof class_1657);
   }

   public static void m3171() {
      f4661 = 0;
      f7131 = 0;
      f4279 = System.currentTimeMillis();
      f4635 = null;
      f7242 = 0;
      f3354 = (double)0.0F;
   }

   public static int m2937() {
      return f4661;
   }

   public static int m1352() {
      return f7131;
   }

   public static long m1909() {
      return System.currentTimeMillis() - f4279;
   }

   public static int m1886() {
      return f7242;
   }

   public static boolean m0441(class_1297 var0, long var1) {
      return var0 != null && var0 == f4635 && System.currentTimeMillis() - f5700 < var1;
   }

   public static double m0744() {
      return f3354;
   }
}
