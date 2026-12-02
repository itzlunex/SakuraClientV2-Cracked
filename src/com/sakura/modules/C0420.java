package com.sakura.modules;

import com.sakura.gui.C0227;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1511;
import net.minecraft.class_1657;
import net.minecraft.class_1743;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1835;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3965;
import net.minecraft.class_746;
import net.minecraft.class_9362;

public final class C0420 {
   private C0420() {
   }

   public static class_310 m1434() {
      return class_310.method_1551();
   }

   public static class_1657 m2327() {
      return class_310.method_1551().field_1724;
   }

   public static class_1937 m0170() {
      return class_310.method_1551().field_1687;
   }

   public static boolean m0603(class_1297 var0, boolean var1, boolean var2, boolean var3, boolean var4, double var5) {
      class_310 var7 = m1434();
      if (var0 != null && var7.field_1724 != null && var0 != var7.field_1724 && var0.method_5805() && !var0.method_31481()) {
         if (var0 instanceof class_1657) {
            class_1657 var8 = (class_1657)var0;
            if (!var1 || var8.method_7325()) {
               return false;
            }
         } else {
            if (!(var0 instanceof class_1309)) {
               return false;
            }

            if (!var2) {
               return false;
            }
         }

         if (!var3 && var0.method_5767()) {
            return false;
         } else {
            return m2409(var7.field_1724, var0) > var5 ? false : !var4 || var7.field_1724.method_6057(var0);
         }
      } else {
         return false;
      }
   }

   public static double m2409(class_1657 var0, class_1297 var1) {
      class_243 var2 = var0.method_33571();
      class_238 var3 = var1.method_5829();
      double var4 = Math.max(var3.field_1323 - var2.field_1352, Math.max((double)0.0F, var2.field_1352 - var3.field_1320));
      double var6 = Math.max(var3.field_1322 - var2.field_1351, Math.max((double)0.0F, var2.field_1351 - var3.field_1325));
      double var8 = Math.max(var3.field_1321 - var2.field_1350, Math.max((double)0.0F, var2.field_1350 - var3.field_1324));
      return Math.sqrt(var4 * var4 + var6 * var6 + var8 * var8);
   }

   public static boolean m1329(class_1297 var0, float var1) {
      if (var1 >= 359.0F) {
         return true;
      } else {
         class_1657 var2 = m2327();
         if (var2 == null) {
            return false;
         } else {
            class_243 var3 = var0.method_5829().method_1005().method_1020(var2.method_33571());
            if (var3.method_1027() < 1.0E-6) {
               return true;
            } else {
               double var4 = var2.method_5828(1.0F).method_1029().method_1026(var3.method_1029());
               double var6 = Math.toDegrees(Math.acos(class_3532.method_15350(var4, (double)-1.0F, (double)1.0F)));
               return var6 <= (double)(var1 * 0.5F);
            }
         }
      }
   }

   public static class_1297 m1618(double var0, float var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7) {
      class_310 var8 = m1434();
      if (var8.field_1724 != null && var8.field_1687 != null) {
         class_1297 var9 = null;
         double var10 = Double.MAX_VALUE;

         for(class_1297 var13 : var8.field_1687.method_18112()) {
            if (m0603(var13, var3, var4, var5, var6, var0) && m1329(var13, var2)) {
               double var10000;
               if (var7 && var13 instanceof class_1309) {
                  class_1309 var16 = (class_1309)var13;
                  var10000 = (double)var16.method_6032() + m2409(var8.field_1724, var13) * 0.01;
               } else {
                  var10000 = m2409(var8.field_1724, var13);
               }

               double var14 = var10000;
               if (var14 < var10) {
                  var10 = var14;
                  var9 = var13;
               }
            }
         }

         return var9;
      } else {
         return null;
      }
   }

   public static List m0921(double var0, float var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7, int var8) {
      class_310 var9 = m1434();
      ArrayList var10 = new ArrayList();
      if (var9.field_1724 != null && var9.field_1687 != null) {
         for(class_1297 var12 : var9.field_1687.method_18112()) {
            if (m0603(var12, var3, var4, var5, var6, var0) && m1329(var12, var2)) {
               var10.add(var12);
            }
         }

         Comparator var13 = var7 ? Comparator.comparingDouble((var0x) -> {
            double var10000;
            if (var0x instanceof class_1309 var1) {
               var10000 = (double)var1.method_6032();
            } else {
               var10000 = Double.MAX_VALUE;
            }

            return var10000;
         }) : Comparator.comparingDouble((var1) -> m2409(var9.field_1724, var1));
         var10.sort(var13);
         return (List)(var10.size() > var8 ? var10.subList(0, var8) : var10);
      } else {
         return var10;
      }
   }

   public static float[] m1240(class_1657 var0, class_1297 var1, boolean var2) {
      class_243 var3 = var2 ? var1.method_33571() : var1.method_5829().method_1005();
      class_243 var4 = var0.method_33571();
      double var5 = var3.field_1352 - var4.field_1352;
      double var7 = var3.field_1351 - var4.field_1351;
      double var9 = var3.field_1350 - var4.field_1350;
      float var11 = (float)Math.toDegrees(Math.atan2(var9, var5)) - 90.0F;
      float var12 = (float)(-Math.toDegrees(Math.atan2(var7, Math.sqrt(var5 * var5 + var9 * var9))));
      return new float[]{class_3532.method_15393(var11), class_3532.method_15363(var12, -90.0F, 90.0F)};
   }

   public static void m2064(class_1657 var0, float var1, float var2, float var3) {
      float var4 = class_3532.method_15363(var3, 0.0F, 1.0F);
      var0.method_36456(var0.method_36454() + class_3532.method_15393(var1 - var0.method_36454()) * var4);
      var0.method_36457(var0.method_36455() + (var2 - var0.method_36455()) * var4);
   }

   public static void m2417(float var0, float var1) {
      C0227.m1764(var0, var1);
   }

   public static boolean m0066(class_1657 var0, float var1) {
      return var0.method_7261(0.5F) >= var1;
   }

   public static void m2200(class_1297 var0) {
      C0227.m1885(var0);
   }

   public static void m1395() {
      class_310 var0 = m1434();
      if (var0.field_1724 != null && var0.field_1755 == null) {
         var0.field_1724.method_6104(class_1268.field_5808);
      }

   }

   public static int m2480(class_1792 var0) {
      class_1657 var1 = m2327();
      if (var1 == null) {
         return -1;
      } else {
         for(int var2 = 0; var2 < 9; ++var2) {
            if (var1.method_31548().method_5438(var2).method_31574(var0)) {
               return var2;
            }
         }

         return -1;
      }
   }

   public static boolean m2329(class_1792 var0) {
      class_310 var1 = m1434();
      if (var1.field_1755 != null) {
         return false;
      } else {
         class_746 var2 = var1.field_1724;
         if (var2 == null) {
            return false;
         } else {
            int var3 = m2480(var0);
            if (var3 < 0) {
               return false;
            } else {
               var2.method_31548().method_61496(var3);
               return true;
            }
         }
      }
   }

   public static boolean m3304(class_1792 var0) {
      class_1657 var1 = m2327();
      return var1 != null && var1.method_6047().method_31574(var0);
   }

   public static boolean m0534() {
      class_1657 var0 = m2327();
      return var0 != null && var0.method_6047().method_7909() instanceof class_1743;
   }

   public static boolean m0062(class_1799 var0) {
      if (var0 != null && !var0.method_7960()) {
         class_1792 var1 = var0.method_7909();
         return var1 instanceof class_1743 || var1 instanceof class_1835 || var1 instanceof class_9362 || var0.method_31574(class_1802.field_22022) || var0.method_31574(class_1802.field_8802) || var0.method_31574(class_1802.field_8371) || var0.method_31574(class_1802.field_8528) || var0.method_31574(class_1802.field_8845) || var0.method_31574(class_1802.field_8091) || var0.method_31574(class_1802.field_49814) || var0.method_31574(class_1802.field_8547);
      } else {
         return false;
      }
   }

   public static boolean m2784() {
      class_1657 var0 = m2327();
      class_1937 var1 = m0170();
      if (var0 != null && var1 != null) {
         class_2338 var2 = var0.method_24515();
         return var1.method_8320(var2).method_27852(class_2246.field_10343) || var1.method_8320(var2.method_10084()).method_27852(class_2246.field_10343);
      } else {
         return false;
      }
   }

   public static class_1511 m1078(double var0) {
      class_310 var2 = m1434();
      if (var2.field_1724 != null && var2.field_1687 != null) {
         class_1511 var3 = null;
         double var4 = var0;

         for(class_1297 var7 : var2.field_1687.method_18112()) {
            if (var7 instanceof class_1511) {
               class_1511 var8 = (class_1511)var7;
               if (var8.method_5805()) {
                  double var9 = m2409(var2.field_1724, var8);
                  if (var9 <= var4) {
                     var4 = var9;
                     var3 = var8;
                  }
               }
            }
         }

         return var3;
      } else {
         return null;
      }
   }

   public static boolean m2946(class_1268 var0) {
      class_310 var1 = m1434();
      return !C0297.m3199() && var1.field_1724 != null && var1.field_1761 != null && var1.field_1755 == null ? var1.field_1761.method_2919(var1.field_1724, var0).method_23665() : false;
   }

   public static class_3965 m2716() {
      class_310 var0 = m1434();
      class_239 var2 = var0.field_1765;
      class_3965 var10000;
      if (var2 instanceof class_3965 var1) {
         var10000 = var1;
      } else {
         var10000 = null;
      }

      return var10000;
   }

   public static boolean m1708(class_2338 var0) {
      class_1937 var1 = m0170();
      if (var1 == null) {
         return false;
      } else {
         class_2680 var2 = var1.method_8320(var0);
         return var2.method_27852(class_2246.field_10540) || var2.method_27852(class_2246.field_9987);
      }
   }
}
