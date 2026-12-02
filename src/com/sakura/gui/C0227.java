package com.sakura.gui;

import com.sakura.internal.C0139;
import com.sakura.events.Events;
import com.sakura.modules.C0297;
import com.sakura.modules.C0306;
import com.sakura.modules.C0420;
import com.sakura.modules.C0432;
import com.sakura.modules.C0484;
import com.sakura.modules.C0967;
import com.sakura.modules.C0985;
import com.sakura.modules.C0998;
import java.util.Optional;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3966;
import net.minecraft.class_746;

public final class C0227 {
   private static class_1297 f8471;
   private static class_1297 f1350;
   private static boolean f2533;
   private static boolean f5114;
   private static boolean f0066;
   private static boolean f2779;
   private static class_746 f1538;
   private static class_746 f6319;
   private static class_1937 f5977;
   private static int f2725;
   private static int f8520;
   private static int f4520;
   private static int f6110;
   private static class_746 f1002;
   private static boolean f2595;
   private static boolean f5353;
   private static float f7074;
   private static float f5708;
   // $FF: synthetic field
   private static final String[] f6579;
   // $FF: synthetic field
   private static final String f3646;
   // $FF: synthetic field
   private static final String f6450;
   // $FF: synthetic field
   private static final String f5892;
   // $FF: synthetic field
   private static final String f4738;
   // $FF: synthetic field
   private static final String f0645;
   // $FF: synthetic field
   private static final String f3428;
   // $FF: synthetic field
   private static final String f3759;
   // $FF: synthetic field
   private static final String[] f4938 = new String[]{"Kill Aura", "Silent Aim", "Breach Swap", "Criticals", "Silent Hitboxes", "Target Strafe", "Combo Strafe"};
   // $FF: synthetic field
   private static final String f6994;
   // $FF: synthetic field
   private static final String f7958;
   // $FF: synthetic field
   private static final String f6221;
   // $FF: synthetic field
   private static final String f4054;
   // $FF: synthetic field
   private static final String f0263;
   // $FF: synthetic field
   private static final String f1030;
   // $FF: synthetic field
   private static final String f1897;

   public static void m0948() {
      class_746 var0 = class_310.method_1551().field_1724;
      if (var0 != null) {
         f1002 = var0;
         f6110 = var0.field_6012;
         f2595 = !var0.method_24828() && var0.field_6017 > (double)0.0F && var0.method_18798().field_1351 < (double)0.0F;
         f5353 = var0.method_5624();
         f7074 = var0.method_36454();
         f5708 = var0.method_36455();
      }

   }

   private static boolean m1267() {
      return f1002 == class_310.method_1551().field_1724 && f2595 && !f5353;
   }

   public static C0985 m2961(String var0) {
      if (Events.m2115() != null) {
         for(C0985 var2 : Events.m2115().m1985()) {
            if (var2.m2433().equals(var0)) {
               return var2;
            }
         }
      }

      return null;
   }

   public static boolean m1830(String var0) {
      C0985 var1 = m2961(var0);
      return var1 != null && var1.m1868();
   }

   public static boolean m2554() {
      return m1830(f3646);
   }

   public static boolean m0220() {
      return f0066 && f1350 != null;
   }

   public static boolean m2157() {
      C0985 var0 = m2961(f6450);
      boolean var10000;
      if (!m0220()) {
         label28: {
            if (var0 instanceof C0484) {
               C0484 var1 = (C0484)var0;
               if (var1.m1991() && var1.m2709() != null) {
                  break label28;
               }
            }

            var10000 = false;
            return var10000;
         }
      }

      var10000 = true;
      return var10000;
   }

   public static boolean m2265() {
      return C0297.m3199() || C0972.m3267();
   }

   public static boolean m0168() {
      C0985 var0 = m2961(f6450);
      boolean var10000;
      if (!C0297.m3199() && !m0220() && !m2554()) {
         label36: {
            if (var0 instanceof C0484) {
               C0484 var1 = (C0484)var0;
               if (var1.m1991() && var1.m2709() != null) {
                  break label36;
               }
            }

            var10000 = false;
            return var10000;
         }
      }

      var10000 = true;
      return var10000;
   }

   private static void m3184() {
      f1350 = null;
      f5114 = false;
      f6319 = null;
      f5977 = null;
      if (f0066) {
         C0972.m0527();
      }

      f0066 = false;
   }

   public static void m2987() {
      f8471 = null;
      f2533 = false;
      m3184();
      f1538 = null;
      f2725 = Integer.MIN_VALUE;
      f1002 = null;
      f6110 = Integer.MIN_VALUE;
   }

   public static void m1885(class_1297 var0) {
      if (f8471 == null) {
         f8471 = var0;
      }

   }

   public static void neKDFHYAqLNK(class_1297 var0, boolean var1) {
      if (f8471 == null || f8471 == var0) {
         f8471 = var0;
         f2533 |= var1;
      }

   }

   public static void m1764(float var0, float var1) {
      if (!C0297.m3199()) {
         class_746 var2 = class_310.method_1551().field_1724;
         if (var2 != null) {
            var2.method_36456(var2.method_36454() + class_3532.method_15393(var0 - var2.method_36454()));
            var2.method_36457(class_3532.method_15363(var1, -90.0F, 90.0F));
         }

      }
   }

   public static boolean m0143() {
      class_746 var0 = class_310.method_1551().field_1724;
      return var0 == null || f1538 != var0 || f2725 != var0.field_6012;
   }

   private static void m0443(class_1297 var0, boolean var1, boolean var2) {
      class_310 var3 = class_310.method_1551();
      if (f1350 == null || f1350 == var0) {
         boolean var4 = f1350 == null;
         f1350 = var0;
         f6319 = var3.field_1724;
         f5977 = var3.field_1687;
         if (var4) {
            f8520 = f6319.field_6012;
         }

         f4520 = f6319.field_6012 + 1;
         f5114 |= var1;
         f0066 |= var2;
      }
   }

   public static boolean m0191(class_1657 var0, class_1297 var1) {
      class_310 var2 = class_310.method_1551();
      if (var0 != var2.field_1724) {
         return true;
      } else if (!C0297.m3199() && m0143() && var2.field_1755 == null && (f1350 == null || f1350 == var1)) {
         if (!f2779) {
            C0985 var3 = m2961(f5892);
            if (var3 instanceof C0967) {
               C0967 var4 = (C0967)var3;
               if (var4.m2940(var1)) {
                  m0443(var1, false, false);
                  return false;
               }
            }
         }

         C0985 var5 = m2961(f4738);
         if (var5 instanceof C0306) {
            C0306 var6 = (C0306)var5;
            if (var6.m1868() && var1 instanceof class_1309 && var6.m0320() && (!var6.m3085() || !m1267())) {
               m0443(var1, true, false);
               var0.method_5728(false);
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static void m1721(class_1297 var0) {
      class_746 var1 = class_310.method_1551().field_1724;
      if (var1 != null) {
         f1538 = var1;
         f2725 = var1.field_6012;
      }

      C0985 var2 = m2961(f5892);
      if (var2 instanceof C0967 var3) {
         var3.m2452();
      }

   }

   public static boolean m2155() {
      class_310 var0 = class_310.method_1551();
      if (var0.field_1724 != null && var0.field_1687 != null && var0.field_1755 == null && !(var0.field_1765 instanceof class_3966)) {
         C0985 var1 = m2961(f0645);
         if (var1 instanceof C0998) {
            C0998 var2 = (C0998)var1;
            class_1297 var3 = var2.m2221();
            if (var3 != null) {
               m0443(var3, false, true);
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static boolean m1258() {
      class_310 var0 = class_310.method_1551();
      C0985 var1 = m2961(f4738);
      boolean var10000;
      if (var1 instanceof C0306 var2) {
         if (var2.m1868() && var2.m0320() && (var2.m3181() || f5114 && f1350 != null || !var2.m0071() && var0.field_1690.field_1886.method_1434() && var0.field_1692 instanceof class_1309)) {
            var10000 = true;
            return var10000;
         }
      }

      var10000 = false;
      return var10000;
   }

   public static boolean m2603() {
      C0985 var0 = m2961(f4738);
      boolean var10000;
      if (!f5114) {
         label28: {
            if (var0 instanceof C0306) {
               C0306 var1 = (C0306)var0;
               if (var1.m1868() && var1.m3181()) {
                  break label28;
               }
            }

            var10000 = false;
            return var10000;
         }
      }

      var10000 = true;
      return var10000;
   }

   private static boolean m2639(class_1297 var0) {
      class_310 var1 = class_310.method_1551();
      return var0 != null && var0.method_5805() && !var0.method_31481() && var1.field_1724.method_6057(var0) && C0420.m2409(var1.field_1724, var0) <= var1.field_1724.method_55755();
   }

   private static boolean m1182(class_1297 var0) {
      class_746 var1 = class_310.method_1551().field_1724;
      class_243 var2 = var1.method_33571();
      class_243 var3 = var2.method_1019(var1.method_5828(1.0F).method_1021(var1.method_55755()));
      Optional var4 = var0.method_5829().method_992(var2, var3);
      return var4.isPresent() && var2.method_1025((class_243)var4.get()) <= var2.method_1025(var1.method_5745(var1.method_55755(), 1.0F, false).method_17784()) + 1.0E-6;
   }

   public static void m1849() {
      class_310 var0 = class_310.method_1551();
      if (!C0297.m3199() && var0.field_1724 != null && var0.field_1687 != null && var0.field_1755 == null && var0.method_1569()) {
         for(String var4 : new String[]{f3428, f3759}) {
            C0985 var5 = m2961(var4);
            if (var5 instanceof C0432) {
               C0432 var6 = (C0432)var5;
               var6.m1849();
            }
         }

         if (f1350 != null) {
            if (f6319 != var0.field_1724 || f5977 != var0.field_1687 || var0.field_1724.field_6012 - f8520 > 60 || !m2639(f1350) || f5114 && !m1830(f4738) || f0066 && !m1830(f0645)) {
               m3184();
               return;
            }

            if (f5114) {
               var0.field_1724.method_5728(false);
            }

            if (f0066) {
               C0972.m3130();
               float[] var7 = C0420.m1240(var0.field_1724, f1350, true);
               m1764(var7[0], var7[1]);
            }
         }

      } else {
         m2987();
      }
   }

   public static void m2004(double var0) {
      if (m0220()) {
         class_310 var2 = class_310.method_1551();
         if (var2.field_1724 != null) {
            float[] var3 = C0420.m1240(var2.field_1724, f1350, true);
            m1764(var3[0], var3[1]);
         }
      }

      for(String var5 : new String[]{f3428, f3759}) {
         C0985 var6 = m2961(var5);
         if (var6 instanceof C0432 var7) {
            var7.m2004(var0);
         }
      }

   }

   public static void m0444() {
      class_310 var0 = class_310.method_1551();
      if (!C0297.m3199() && var0.field_1724 != null && var0.field_1687 != null && var0.field_1755 == null && var0.method_1569()) {
         class_1297 var1 = f8471;
         boolean var2 = f2533;
         f8471 = null;
         f2533 = false;
         boolean var3 = f1350 != null;
         if (var3) {
            if (f5114 && !m1830(f4738) || f0066 && !m1830(f0645)) {
               m3184();
               return;
            }

            if (var0.field_1724.field_6012 < f4520) {
               return;
            }

            var1 = f1350;
            var2 = true;
            if (f1002 != var0.field_1724 || f6110 < f8520 + 1) {
               return;
            }

            if (f0066 && ((double)Math.abs(class_3532.method_15393(f7074 - var0.field_1724.method_36454())) > 0.1 || (double)Math.abs(f5708 - var0.field_1724.method_36455()) > 0.1)) {
               return;
            }

            if (f5114) {
               label294: {
                  C0985 var4 = m2961(f4738);
                  if (var4 instanceof C0306) {
                     C0306 var5 = (C0306)var4;
                     if (var5.m3085() && m1267()) {
                        break label294;
                     }
                  }

                  return;
               }
            }
         } else {
            C0985 var10 = m2961(f4738);
            if (var1 == null && var10 instanceof C0306) {
               C0306 var11 = (C0306)var10;
               if (var11.m3181() && var11.m3085() && m1267() && var0.field_1692 instanceof class_1657) {
                  var1 = var11.m2084();
               }
            }

            C0985 var12 = m2961(f6450);
            if (var1 == null && var0.field_1690.field_1886.method_1434() && var12 instanceof C0484) {
               C0484 var6 = (C0484)var12;
               if (var6.m1991() && var0.field_1724.method_7261(0.0F) >= 1.0F) {
                  var1 = var6.m2709();
               }
            }
         }

         if (var1 != null && m0143() && !var0.field_1724.method_6115() && m2639(var1) && m1182(var1) && (!var2 || !(var0.field_1724.method_7261(0.0F) < 1.0F))) {
            f2779 = var3;

            try {
               var0.field_1761.method_2918(var0.field_1724, var1);
               if (f1538 == var0.field_1724 && f2725 == f1538.field_6012) {
                  f1538.method_6104(class_1268.field_5808);
                  if (var3) {
                     m3184();
                  }
               }
            } finally {
               f2779 = false;
            }

         }
      } else {
         m2987();
      }
   }

   static {
      f6994 = f4938[0];
      f7958 = f4938[1];
      f6221 = f4938[2];
      f4054 = f4938[3];
      f0263 = f4938[4];
      f1030 = f4938[5];
      f1897 = f4938[6];
      f6579 = new String[]{f6994, f7958, f6221, f4054, f0263, f1030, f1897};
      f3646 = f6579[0];
      f6450 = f6579[1];
      f5892 = f6579[2];
      f4738 = f6579[3];
      f0645 = f6579[4];
      f3428 = f6579[5];
      f3759 = f6579[6];
      f2725 = Integer.MIN_VALUE;
      f6110 = Integer.MIN_VALUE;
   }
}
