package com.sakura.config;

import com.sakura.internal.C1001;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import java.util.Set;

public final class C0719 {
   private static final Set f0021;
   // $FF: synthetic field
   private static final String[] f6492;
   // $FF: synthetic field
   private static final String f7658;
   // $FF: synthetic field
   private static final String f3196;
   // $FF: synthetic field
   private static final String f8331;
   // $FF: synthetic field
   private static final String f6487;
   // $FF: synthetic field
   private static final String f2983;
   // $FF: synthetic field
   private static final String f5265;
   // $FF: synthetic field
   private static final String[] f0251 = C1001.m1626("3m6zP4M0T1aHGVEDHm+DRTU4b6AjAkg8joENvBYCp+zznSWqDlWF/qycA0Z3xSQL2pCOwFwoLnE7EI8PjnVi08cLyC5c+igujG47Yylw47kbcjqjMOHNuRHl52sBN74yWELlK1AJJcN9WSQ0Vu/bJHm+XwRLvOI+A7Qgb8I10T/rK5r45nL9TX5laPmtgtbHyHq7w8SlXW0gX8OkBRvztfeZrpGwbDn4/K+iaKJwRol4/W32Ha0u/6/AVagHoqhtQRJGJsP/eZyCXaujvwKe4Ussz4gs4TVgX9o91CGjUxk7MuLKm6VJapANux0v6XyIkIxz8eTYpmBz/6O91gvfF2EGE/odAoZro7z9rEx19D7wpn1/1RfNihoPns9hIgE6CjMYlIZuWlkp07cCwm1c22/r3SoR1d1b3ir3/KICeAd/8q/FcY2W09Oi9DmmadY54IVWMXXkpPLlvE9SX4uPpBuA0HgGccbsaCvu0wWsgRw8ZYbxblEAbEosdYYgSBEnOSNUa8YJyxkQTbTYeJv7ayao");
   // $FF: synthetic field
   private static final String f7409;
   // $FF: synthetic field
   private static final String f0892;
   // $FF: synthetic field
   private static final String f1360;
   // $FF: synthetic field
   private static final String f7594;
   // $FF: synthetic field
   private static final String f6699;
   // $FF: synthetic field
   private static final String f2437;

   private C0719() {
   }

   public static byte[] m2925(String var0) throws IOException {
      if (!f0021.contains(var0)) {
         throw new IOException(f7658);
      } else {
         InputStream var1 = C0719.class.getResourceAsStream(var0);

         byte[] var3;
         try {
            if (var1 == null) {
               throw new IOException(var0.makeConcatWithConstants<invokedynamic>(var0));
            }

            byte[] var2 = var1.readNBytes(32769);
            if (var2.length > 32768) {
               throw new IOException(f8331);
            }

            var3 = var2;
         } catch (Throwable var5) {
            if (var1 != null) {
               try {
                  var1.close();
               } catch (Throwable var4) {
                  var5.addSuppressed(var4);
               }
            }

            throw var5;
         }

         if (var1 != null) {
            var1.close();
         }

         return var3;
      }
   }

   static {
      f7409 = f0251[0];
      f0892 = f0251[1];
      f1360 = f0251[2];
      f7594 = f0251[3];
      f6699 = f0251[4];
      f2437 = f0251[5];
      f6492 = new String[]{f7409, f0892, f1360, f7594, f6699, f2437};
      f7658 = f6492[0];
      f3196 = f6492[1];
      f8331 = f6492[2];
      f6487 = f6492[3];
      f2983 = f6492[4];
      f5265 = f6492[5];
      f0021 = Set.of(f6487, f2983, f5265);
   }

   // $FF: synthetic method
   private static CallSite m0278(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f6492[var3] + var4;
   }
}
