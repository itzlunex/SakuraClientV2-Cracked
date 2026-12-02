package com.sakura.modules;

import com.sakura.internal.C0794;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.util.C1046;
import com.sakura.render.C0574;
import net.minecraft.class_1306;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_7833;

public class C0933 extends C0344 {
   public static C0933 f7843;
   public final C1004 f4623;
   public final C0918 f4091;
   public final C0365 f2973;
   private final C1046 f4030;
   private final C0918 f3818;
   private final C0918 f0308;
   private final C0918 f6232;
   private final C0918 f0724;
   private final C0918 f6042;
   private final C0918 f0926;
   private final C0918 f3572;
   private final C1046 f3992;
   private final C0918 f5123;
   private final C0918 f0496;
   private final C0918 f7444;
   private final C0918 f6737;
   private final C0918 f4001;
   private final C0918 f3395;
   private final C0918 f7412;
   // $FF: synthetic field
   private static final String[] f4964;
   // $FF: synthetic field
   private static final String f3396;
   // $FF: synthetic field
   private static final String f3007;
   // $FF: synthetic field
   private static final String f4115;
   // $FF: synthetic field
   private static final String f7232;
   // $FF: synthetic field
   private static final String f5845;
   // $FF: synthetic field
   private static final String f5326;
   // $FF: synthetic field
   private static final String f2585;
   // $FF: synthetic field
   private static final String f5673;
   // $FF: synthetic field
   private static final String f3117;
   // $FF: synthetic field
   private static final String f0522;
   // $FF: synthetic field
   private static final String f0095;
   // $FF: synthetic field
   private static final String f0385;
   // $FF: synthetic field
   private static final String f8196;
   // $FF: synthetic field
   private static final String f1870;
   // $FF: synthetic field
   private static final String f6570;
   // $FF: synthetic field
   private static final String f5462;
   // $FF: synthetic field
   private static final String f6836;
   // $FF: synthetic field
   private static final String f1979;
   // $FF: synthetic field
   private static final String f2723;
   // $FF: synthetic field
   private static final String f2348;
   // $FF: synthetic field
   private static final String f8488;
   // $FF: synthetic field
   private static final String f3757;
   // $FF: synthetic field
   private static final String f2590;
   // $FF: synthetic field
   private static final String f0883;
   // $FF: synthetic field
   private static final int f7856 = -940195047;
   // $FF: synthetic field
   private static final int f1925 = -1229983928;
   // $FF: synthetic field
   private static final String[] f2990 = new String[]{"Animations", "Swing animations and hand positioning", "Swing Animation", "Smooth", "Vanilla", "Spin", "Stab", "Exhibition", "Slide", "Push", "Swank", "Duration Factor", "x", "No Equip Bob", "Main Hand", "Offset X", "Offset Y", "Offset Z", "Scale", "Rotate X", "\u00b0", "Rotate Y", "Rotate Z", "Off Hand"};
   // $FF: synthetic field
   private static final String f2767;
   // $FF: synthetic field
   private static final String f3337;
   // $FF: synthetic field
   private static final String f1709;
   // $FF: synthetic field
   private static final String f6571;
   // $FF: synthetic field
   private static final String f6214;
   // $FF: synthetic field
   private static final String f6097;
   // $FF: synthetic field
   private static final String f2942;
   // $FF: synthetic field
   private static final String f1073;
   // $FF: synthetic field
   private static final String f3516;
   // $FF: synthetic field
   private static final String f6809;
   // $FF: synthetic field
   private static final String f5833;
   // $FF: synthetic field
   private static final String GZkgRQEtxEXnveh;
   // $FF: synthetic field
   private static final String f7600;
   // $FF: synthetic field
   private static final String f6941;
   // $FF: synthetic field
   private static final String f6013;
   // $FF: synthetic field
   private static final String nsdUGNmrHtTAnhartto;
   // $FF: synthetic field
   private static final String jsHVzxkyaRPCvy;
   // $FF: synthetic field
   private static final String f6867;
   // $FF: synthetic field
   private static final String f7760;
   // $FF: synthetic field
   private static final String f4567;
   // $FF: synthetic field
   private static final String f3889;
   // $FF: synthetic field
   private static final String f7714;
   // $FF: synthetic field
   private static final String f4751;
   // $FF: synthetic field
   private static final String f7938;

   public C0933() {
      super(f3396, f3007, C0418.c, C0574.E);
      this.f4623 = (C1004)this.m1867(new C1004(f4115, f7232, new String[]{f5845, f7232, f5326, f2585, f5673, f3117, f0522, f0095}));
      this.f4091 = (C0918)this.m1867(new C0918(f0385, 1.4, (double)0.5F, (double)4.0F, 0.05, f8196));
      this.f2973 = (C0365)this.m1867(new C0365(f1870, false));
      this.f4030 = (C1046)this.m1867(new C1046(f6570));
      this.f3818 = (C0918)this.f4030.m1867(new C0918(f5462, (double)0.0F, (double)-1.0F, (double)1.0F, 0.01));
      this.f0308 = (C0918)this.f4030.m1867(new C0918(f6836, (double)0.0F, (double)-1.0F, (double)1.0F, 0.01));
      this.f6232 = (C0918)this.f4030.m1867(new C0918(f1979, (double)0.0F, (double)-1.0F, (double)1.0F, 0.01));
      this.f0724 = (C0918)this.f4030.m1867(new C0918(f2723, (double)1.0F, 0.3, (double)2.0F, 0.01));
      this.f6042 = (C0918)this.f4030.m1867(new C0918(f2348, (double)0.0F, (double)-180.0F, (double)180.0F, (double)1.0F, f8488));
      this.f0926 = (C0918)this.f4030.m1867(new C0918(f3757, (double)0.0F, (double)-180.0F, (double)180.0F, (double)1.0F, f8488));
      this.f3572 = (C0918)this.f4030.m1867(new C0918(f2590, (double)0.0F, (double)-180.0F, (double)180.0F, (double)1.0F, f8488));
      this.f3992 = (C1046)this.m1867(new C1046(f0883));
      this.f5123 = (C0918)this.f3992.m1867(new C0918(f5462, (double)0.0F, (double)-1.0F, (double)1.0F, 0.01));
      this.f0496 = (C0918)this.f3992.m1867(new C0918(f6836, (double)0.0F, (double)-1.0F, (double)1.0F, 0.01));
      this.f7444 = (C0918)this.f3992.m1867(new C0918(f1979, (double)0.0F, (double)-1.0F, (double)1.0F, 0.01));
      this.f6737 = (C0918)this.f3992.m1867(new C0918(f2723, (double)1.0F, 0.3, (double)2.0F, 0.01));
      this.f4001 = (C0918)this.f3992.m1867(new C0918(f2348, (double)0.0F, (double)-180.0F, (double)180.0F, (double)1.0F, f8488));
      this.f3395 = (C0918)this.f3992.m1867(new C0918(f3757, (double)0.0F, (double)-180.0F, (double)180.0F, (double)1.0F, f8488));
      this.f7412 = (C0918)this.f3992.m1867(new C0918(f2590, (double)0.0F, (double)-180.0F, (double)180.0F, (double)1.0F, f8488));
      f7843 = this;
   }

   public String m1624() {
      return (String)this.f4623.m1445();
   }

   public static boolean m1451() {
      return f7843 != null && f7843.m1868();
   }

   public boolean m3342(class_4587 var1, class_1306 var2, float var3) {
      if (this.f4623.m0707(f5845)) {
         return false;
      } else {
         int var4 = var2 == class_1306.field_6183 ? 1 : -1;
         float var5 = class_3532.method_15374((double)(var3 * var3 * (float)Math.PI));
         float var6 = class_3532.method_15374((double)(class_3532.method_15355(var3) * (float)Math.PI));
         float var7 = class_3532.method_15374((double)(var3 * (float)Math.PI));
         String var8 = (String)this.f4623.m1445();
         byte var9 = -1;
         switch (var8.hashCode()) {
            case -1814666802:
               if (var8.equals(f7232)) {
                  var9 = 0;
               }
               break;
            case -352259601:
               if (var8.equals(f5673)) {
                  var9 = 3;
               }
               break;
            case 2499386:
               if (var8.equals(f0522)) {
                  var9 = 5;
               }
               break;
            case 2583650:
               if (var8.equals(f5326)) {
                  var9 = 1;
               }
               break;
            case 2587234:
               if (var8.equals(f2585)) {
                  var9 = 2;
               }
               break;
            case 79973777:
               if (var8.equals(f3117)) {
                  var9 = 4;
               }
               break;
            case 80294106:
               if (var8.equals(f0095)) {
                  var9 = 6;
               }
         }

         switch (var9) {
            case 0:
               var1.method_46416((float)var4 * -0.18F * var6, 0.08F * var6, -0.16F * var7);
               var1.method_22907(class_7833.field_40716.rotationDegrees((float)var4 * (45.0F - 25.0F * var5)));
               var1.method_22907(class_7833.field_40718.rotationDegrees((float)var4 * var6 * -14.0F));
               var1.method_22907(class_7833.field_40714.rotationDegrees(var6 * -55.0F));
               var1.method_22907(class_7833.field_40716.rotationDegrees((float)var4 * -45.0F));
               break;
            case 1:
               var1.method_46416(0.0F, 0.06F * var6, -0.12F * var6);
               var1.method_22907(class_7833.field_40714.rotationDegrees(-var3 * 360.0F));
               break;
            case 2:
               var1.method_46416((float)var4 * -0.05F * var6, 0.05F * var6, -0.45F * var6);
               var1.method_22907(class_7833.field_40714.rotationDegrees(-12.0F * var6));
               break;
            case 3:
               var1.method_46416(0.0F, -0.12F * var6, 0.05F * var6);
               var1.method_22907(class_7833.field_40716.rotationDegrees((float)var4 * 45.0F));
               var1.method_22907(class_7833.field_40718.rotationDegrees((float)var4 * var6 * -30.0F));
               var1.method_22907(class_7833.field_40714.rotationDegrees(var6 * -70.0F));
               var1.method_22907(class_7833.field_40716.rotationDegrees((float)var4 * -45.0F));
               break;
            case 4:
               var1.method_46416((float)var4 * -0.42F * var6, 0.0F, -0.05F * var6);
               var1.method_22907(class_7833.field_40716.rotationDegrees((float)var4 * 45.0F));
               var1.method_22907(class_7833.field_40718.rotationDegrees((float)var4 * var6 * -45.0F));
               var1.method_22907(class_7833.field_40716.rotationDegrees((float)var4 * -45.0F));
               break;
            case 5:
               var1.method_46416(0.0F, 0.05F * var6, -0.32F * var6);
               var1.method_22907(class_7833.field_40714.rotationDegrees(-85.0F * var6));
               break;
            case 6:
               var1.method_46416((float)var4 * -0.3F * var6, 0.12F * var6, -0.1F * var7);
               var1.method_22907(class_7833.field_40716.rotationDegrees((float)var4 * (45.0F + var5 * -35.0F)));
               var1.method_22907(class_7833.field_40718.rotationDegrees((float)var4 * var6 * -65.0F));
               var1.method_22907(class_7833.field_40714.rotationDegrees(var6 * -25.0F));
               var1.method_22907(class_7833.field_40716.rotationDegrees((float)var4 * -45.0F));
               break;
            default:
               return false;
         }

         return true;
      }
   }

   public void m1866(class_4587 var1, class_1306 var2, boolean var3) {
      int var4 = var2 == class_1306.field_6183 ? 1 : -1;
      if (var3) {
         var1.method_46416((float)var4 * this.f3818.m2298(), this.f0308.m2298(), this.f6232.m2298());
         m2720(var1, var4, this.f6042.m2298(), this.f0926.m2298(), this.f3572.m2298());
         float var5 = this.f0724.m2298();
         var1.method_22905(var5, var5, var5);
      } else {
         var1.method_46416((float)var4 * this.f5123.m2298(), this.f0496.m2298(), this.f7444.m2298());
         m2720(var1, var4, this.f4001.m2298(), this.f3395.m2298(), this.f7412.m2298());
         float var6 = this.f6737.m2298();
         var1.method_22905(var6, var6, var6);
      }

   }

   private static void m2720(class_4587 var0, int var1, float var2, float var3, float var4) {
      if (var2 != 0.0F) {
         var0.method_22907(class_7833.field_40714.rotationDegrees(var2));
      }

      if (var3 != 0.0F) {
         var0.method_22907(class_7833.field_40716.rotationDegrees((float)var1 * var3));
      }

      if (var4 != 0.0F) {
         var0.method_22907(class_7833.field_40718.rotationDegrees((float)var1 * var4));
      }

   }

   static {
      f2767 = f2990[0];
      f3337 = f2990[1];
      f1709 = f2990[2];
      f6571 = f2990[3];
      f6214 = f2990[4];
      f6097 = f2990[5];
      f2942 = f2990[6];
      f1073 = f2990[7];
      f3516 = f2990[8];
      f6809 = f2990[9];
      f5833 = f2990[10];
      GZkgRQEtxEXnveh = f2990[11];
      f7600 = f2990[12];
      f6941 = f2990[13];
      f6013 = f2990[14];
      nsdUGNmrHtTAnhartto = f2990[15];
      jsHVzxkyaRPCvy = f2990[16];
      f6867 = f2990[17];
      f7760 = f2990[18];
      f4567 = f2990[19];
      f3889 = f2990[20];
      f7714 = f2990[21];
      f4751 = f2990[22];
      f7938 = f2990[23];
      f4964 = new String[]{f2767, f3337, f1709, f6571, f6214, f6097, f2942, f1073, f3516, f6809, f5833, GZkgRQEtxEXnveh, f7600, f6941, f6013, nsdUGNmrHtTAnhartto, jsHVzxkyaRPCvy, f6867, f7760, f4567, f3889, f7714, f4751, f7938};
      f3396 = f4964[0];
      f3007 = f4964[1];
      f4115 = f4964[2];
      f7232 = f4964[3];
      f5845 = f4964[4];
      f5326 = f4964[5];
      f2585 = f4964[6];
      f5673 = f4964[7];
      f3117 = f4964[8];
      f0522 = f4964[9];
      f0095 = f4964[10];
      f0385 = f4964[11];
      f8196 = f4964[12];
      f1870 = f4964[13];
      f6570 = f4964[14];
      f5462 = f4964[15];
      f6836 = f4964[16];
      f1979 = f4964[17];
      f2723 = f4964[18];
      f2348 = f4964[19];
      f8488 = f4964[20];
      f3757 = f4964[21];
      f2590 = f4964[22];
      f0883 = f4964[23];
   }

   // $FF: synthetic method
   private static int m1888(int var0) {
      return var0 ^ -1663951396;
   }

   // $FF: synthetic method
   private static int m3053(int var0) {
      return var0 ^ -179620814;
   }
}
