package com.sakura.worldutil;

public final class C0705 {
   private static long f3070 = System.nanoTime();
   private static float f0303 = 0.016666668F;
   private static double f8391;
   private static long f0612;

   private C0705() {
   }

   public static void m0792() {
      long var0 = System.nanoTime();
      f0303 = Math.min(0.1F, Math.max(1.0E-4F, (float)(var0 - f3070) / 1.0E9F));
      f3070 = var0;
      f8391 += (double)f0303;
      ++f0612;
   }

   public static long m0538() {
      return f0612;
   }

   public static float m0619() {
      return f0303;
   }

   public static double m1166() {
      return f8391;
   }

   public static float m2298() {
      return (float)(f8391 % (double)100000.0F);
   }
}
