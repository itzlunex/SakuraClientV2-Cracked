package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0138;
import com.sakura.internal.C0074;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.events.Events;
import com.sakura.render.C0574;
import com.sakura.shaders.C1039;
import net.minecraft.class_1306;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_332;
import net.minecraft.class_746;

public class C0814 extends C0757 {
   public static C0814 f1408;
   private final C1004 f7679;
   private final C0918 f1182;
   private final C0365 f2531;
   private final C0365 f3342;
   private final C0365 f7267;
   private final C0138 f8491;
   // $FF: synthetic field
   private static final String[] f1829;
   // $FF: synthetic field
   private static final String f6908;
   // $FF: synthetic field
   private static final String f0854;
   // $FF: synthetic field
   private static final String f1887;
   // $FF: synthetic field
   private static final String f0069;
   // $FF: synthetic field
   private static final String f7023;
   // $FF: synthetic field
   private static final String f5023;
   // $FF: synthetic field
   private static final String f0474;
   // $FF: synthetic field
   private static final String f7919;
   // $FF: synthetic field
   private static final String f6719;
   // $FF: synthetic field
   private static final String f5078;
   // $FF: synthetic field
   private static final int f7521 = -1530162479;
   // $FF: synthetic field
   private static final int f8082 = -153927338;
   // $FF: synthetic field
   private static final int f4597 = 1571295062;
   // $FF: synthetic field
   private static final String[] f6850 = new String[]{"Hotbar", "A rounded hotbar with a smooth slot selector", "Style", "Rounded", "Glass", "Minimal", "Opacity", "Smooth Selector", "Slot Numbers", "Selector Glow"};
   // $FF: synthetic field
   private static final String f7066;
   // $FF: synthetic field
   private static final String f2347;
   // $FF: synthetic field
   private static final String WSLFtyQCBWUSYMn;
   // $FF: synthetic field
   private static final String f4767;
   // $FF: synthetic field
   private static final String f6162;
   // $FF: synthetic field
   private static final String f8248;
   // $FF: synthetic field
   private static final String f4728;
   // $FF: synthetic field
   private static final String f7308;
   // $FF: synthetic field
   private static final String f3393;
   // $FF: synthetic field
   private static final String f7243;

   public C0814() {
      super(f6908, f0854, C0418.d, C0574.x);
      this.f7679 = (C1004)this.m1867(new C1004(f1887, f0069, new String[]{f0069, f7023, f5023}));
      this.f1182 = (C0918)this.m1867(new C0918(f0474, 0.85, 0.2, (double)1.0F, 0.05));
      this.f2531 = (C0365)this.m1867(new C0365(f7919, true));
      this.f3342 = (C0365)this.m1867(new C0365(f6719, false));
      this.f7267 = (C0365)this.m1867(new C0365(f5078, true));
      this.f8491 = new C0138(-1.0F, 18.0F);
      f1408 = this;
   }

   public boolean m1649() {
      return false;
   }

   public static boolean m1451() {
      return f1408 != null && f1408.m1868() && f2862.field_1724 != null && !f2862.field_1724.method_7325();
   }

   public void m1906(class_332 var1) {
      class_746 var2 = f2862.field_1724;
      if (var2 != null) {
         int var3 = var1.method_51421();
         int var4 = var1.method_51443();
         int var5 = var3 / 2;
         float var6 = (float)(var5 - 91);
         float var7 = (float)(var4 - 22);
         int var8 = Events.m1148().m0222();
         int var9 = Events.m1148().m2937();
         float var10 = this.f1182.m2298();
         int var11 = C0067.m2644(921106, Math.round(235.0F * var10));
         int var12 = C0067.m2644(16777215, Math.round(14.0F * var10));
         String var13 = (String)this.f7679.m1445();
         byte var14 = -1;
         switch (var13.hashCode()) {
            case -1565776511:
               if (var13.equals(f5023)) {
                  var14 = 1;
               }
               break;
            case 68884316:
               if (var13.equals(f7023)) {
                  var14 = 0;
               }
         }

         switch (var14) {
            case 0:
               C1039.m0323(var1, var6, var7 + 1.0F, 182.0F, 22.0F, 7.0F, 8.0F, C0067.m2644(0, Math.round(96.0F * var10)));
               C1039.m2916(var1, var6, var7, 182.0F, 22.0F, 7.0F, C0067.m2644(2763316, Math.round(200.0F * var10)), C0067.m2644(1052692, Math.round(220.0F * var10)));
               C1039.m3296(var1, var6, var7, 182.0F, 22.0F, 7.0F, 0.8F, C0067.m2644(var8, 112), C0067.m2644(var9, 112));
            case 1:
               break;
            default:
               C1039.m0323(var1, var6, var7 + 1.0F, 182.0F, 22.0F, 7.0F, 8.0F, C0067.m2644(0, Math.round(96.0F * var10)));
               C1039.m2876(var1, var6, var7, 182.0F, 22.0F, 7.0F, var11);
               C1039.m3055(var1, var6, var7, 182.0F, 22.0F, 7.0F, 0.8F, 385875967);
         }

         int var21 = ((class_1657)var2).method_31548().method_67532();
         float var22 = var6 + 1.0F + (float)(var21 * 20);
         float var15 = !(this.f8491.m2568() < 0.0F) && this.f2531.m0946() ? this.f8491.m0264(var22) : var22;
         if (this.f8491.m2568() < 0.0F || !this.f2531.m0946()) {
            this.f8491.m1337(var22);
         }

         for(int var16 = 0; var16 < 9; ++var16) {
            float var17 = var6 + 1.0F + (float)(var16 * 20);
            if (this.f7679.m0707(f5023)) {
               C1039.m2876(var1, var17 + 1.0F, var7 + 2.0F, 18.0F, 18.0F, 5.0F, C0067.m2644(921106, Math.round(170.0F * var10)));
            } else {
               C1039.m2876(var1, var17 + 1.0F, var7 + 2.0F, 18.0F, 18.0F, 5.0F, var12);
            }
         }

         if (this.f7267.m0946()) {
            C1039.m0323(var1, var15, var7 + 1.0F, 20.0F, 20.0F, 6.0F, 7.0F, C0067.m2644(var8, 112));
         }

         C1039.m2916(var1, var15, var7 + 1.0F, 20.0F, 20.0F, 6.0F, C0067.m2644(var8, 72), C0067.m2644(var9, 48));
         C1039.m3296(var1, var15, var7 + 1.0F, 20.0F, 20.0F, 6.0F, 1.0F, var8, var9);
         int var23 = var4 - 19;

         for(int var24 = 0; var24 < 9; ++var24) {
            class_1799 var18 = ((class_1657)var2).method_31548().method_5438(var24);
            int var19 = var5 - 90 + var24 * 20 + 2;
            if (!var18.method_7960()) {
               var1.method_51427(var18, var19, var23);
               var1.method_51431(f2862.field_1772, var18, var19, var23);
            }

            if (this.f3342.m0946()) {
               C1039.m3188(var1, String.valueOf(var24 + 1), var6 + 3.0F + (float)(var24 * 20), var7 + 2.5F, 4.6F, var24 == var21 ? -1 : -9803150, false);
            }
         }

         class_1799 var25 = ((class_1657)var2).method_6079();
         if (!var25.method_7960()) {
            boolean var26 = ((class_1657)var2).method_6068() == class_1306.field_6183;
            float var27 = var26 ? var6 - 26.0F : var6 + 182.0F + 4.0F;
            if (!this.f7679.m0707(f5023)) {
               C1039.m0323(var1, var27, var7 + 1.0F, 22.0F, 22.0F, 7.0F, 8.0F, C0067.m2644(0, Math.round(96.0F * var10)));
            }

            C1039.m2876(var1, var27, var7, 22.0F, 22.0F, 7.0F, this.f7679.m0707(f5023) ? C0067.m2644(921106, Math.round(170.0F * var10)) : var11);
            C1039.m3055(var1, var27, var7, 22.0F, 22.0F, 7.0F, 0.8F, 385875967);
            int var20 = Math.round(var27) + 3;
            var1.method_51427(var25, var20, var23);
            var1.method_51431(f2862.field_1772, var25, var20, var23);
         }

      }
   }

   static {
      f7066 = f6850[0];
      f2347 = f6850[1];
      WSLFtyQCBWUSYMn = f6850[2];
      f4767 = f6850[3];
      f6162 = f6850[4];
      f8248 = f6850[5];
      f4728 = f6850[6];
      f7308 = f6850[7];
      f3393 = f6850[8];
      f7243 = f6850[9];
      f1829 = new String[]{f7066, f2347, WSLFtyQCBWUSYMn, f4767, f6162, f8248, f4728, f7308, f3393, f7243};
      f6908 = f1829[0];
      f0854 = f1829[1];
      f1887 = f1829[2];
      f0069 = f1829[3];
      f7023 = f1829[4];
      f5023 = f1829[5];
      f0474 = f1829[6];
      f7919 = f1829[7];
      f6719 = f1829[8];
      f5078 = f1829[9];
   }

   // $FF: synthetic method
   private static int m1453(int var0) {
      return var0 ^ 1901596208;
   }

   // $FF: synthetic method
   private static int m2974(int var0) {
      return var0 ^ 1787939633;
   }

   // $FF: synthetic method
   private static int m1815(int var0) {
      return var0 ^ -2031713214;
   }
}
