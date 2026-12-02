package com.sakura.modules;

import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2769;
import net.minecraft.class_7923;

final class C0243 {
   private static final Map f4271 = new IdentityHashMap();

   static String m2659(class_2680 var0) {
      return (String)f4271.computeIfAbsent(var0.method_26204(), (var0x) -> class_7923.field_41175.method_10221(var0x).method_12832());
   }

   static int m1396(class_2680 var0, String var1, int var2) {
      for(Map.Entry var4 : var0.method_11656().entrySet()) {
         if (((class_2769)var4.getKey()).method_11899().equals(var1)) {
            Object var6 = var4.getValue();
            if (var6 instanceof Integer) {
               Integer var5 = (Integer)var6;
               return var5;
            }
         }
      }

      return var2;
   }

   static boolean m2852(class_2680 var0, String var1) {
      for(Map.Entry var3 : var0.method_11656().entrySet()) {
         if (((class_2769)var3.getKey()).method_11899().equals(var1)) {
            return Boolean.TRUE.equals(var3.getValue());
         }
      }

      return false;
   }

   static int m2635(class_2680 var0, String var1, int var2) {
      for(class_2769 var4 : var0.method_28501()) {
         if (var4.method_11899().equals(var1)) {
            int var5 = -1;

            for(Comparable var7 : var4.method_11898()) {
               if (var7 instanceof Integer) {
                  Integer var8 = (Integer)var7;
                  var5 = Math.max(var5, var8);
               }
            }

            return var5;
         }
      }

      return var2;
   }

   static class_2338 m0245(class_2338 var0, int var1, int var2, int var3) {
      return new class_2338(var0.method_10263() + var1, var0.method_10264() + var2, var0.method_10260() + var3);
   }
}
