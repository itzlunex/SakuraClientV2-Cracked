package com.sakura.screens;

import com.sakura.gui.C0520;
import com.sakura.gui.ClientEvents;
import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0084;
import com.sakura.worldutil.C0138;
import com.sakura.worldutil.C0705;
import com.sakura.worldutil.C0819;
import com.sakura.internal.C0285;
import com.sakura.internal.C0533;
import com.sakura.internal.C0572;
import com.sakura.util.C0085;
import com.sakura.util.C0314;
import com.sakura.util.C0365;
import com.sakura.util.C0450;
import com.sakura.util.C0560;
import com.sakura.util.C0702;
import com.sakura.util.C0739;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.util.C1046;
import com.sakura.events.Events;
import com.sakura.modules.C0066;
import com.sakura.modules.C0418;
import com.sakura.modules.C0714;
import com.sakura.modules.C0844;
import com.sakura.modules.C0985;
import com.sakura.render.C0335;
import com.sakura.render.C0574;
import com.sakura.render.C0692;
import com.sakura.shaders.C1039;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.class_1109;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_3417;
import net.minecraft.class_437;

public class C0239 extends class_437 {
   private static final float f5674 = 430.0F;
   private static final float f0983 = 270.0F;
   private static final float f0574 = 42.0F;
   private static final float f5689 = 20.0F;
   private static final float f7470 = 22.0F;
   private static final float f7889 = 1.0E9F;
   private static float f2604;
   private static float f5644;
   private static float f2303;
   private static float f7516;
   private static com_sakura_ROOT.screens.C0479 f7069;
   private static C0418 f7209;
   private static final Map f7686;
   private static final Set f3107;
   private final C0085 f0453;
   private final C0085 f5485;
   private String f8355;
   private boolean f0944;
   private final com_sakura_ROOT.screens.C0272 f2399;
   private final com_sakura_ROOT.screens.C0272 f3233;
   private final com_sakura_ROOT.screens.C0272 f5421;
   private final C0138 f2174;
   private boolean f8528;
   private C0985 f4415;
   private C0560 f3656;
   private com_sakura_ROOT.screens.C0049 f2539;
   private com_sakura_ROOT.screens.C0364 f8265;
   private final List f3872;
   private final Map f3657;
   private float f5747;
   private float f6661;
   private float f1885;
   private float f2221;
   private float f5557;
   private float f2020;
   private float f8062;
   private float f1412;
   private float f7435;
   private String f7011;
   private float f6234;
   private float f4595;
   private int f3995;
   private Object f3027;
   private double f5800;
   private String f6955;
   private double f4776;
   private static final int[] f3945;
   // $FF: synthetic field
   private static final String[] f2594;
   // $FF: synthetic field
   private static final String f5963;
   // $FF: synthetic field
   private static final String f0135;
   // $FF: synthetic field
   private static final String f8168;
   // $FF: synthetic field
   private static final String f0024;
   // $FF: synthetic field
   private static final String f1653;
   // $FF: synthetic field
   private static final String f3102;
   // $FF: synthetic field
   private static final String f5969;
   // $FF: synthetic field
   private static final String f3691;
   // $FF: synthetic field
   private static final String f2663;
   // $FF: synthetic field
   private static final String f7429;
   // $FF: synthetic field
   private static final String f4853;
   // $FF: synthetic field
   private static final String f3368;
   // $FF: synthetic field
   private static final String f4322;
   // $FF: synthetic field
   private static final String f2966;
   // $FF: synthetic field
   private static final String f1244;
   // $FF: synthetic field
   private static final String f3013;
   // $FF: synthetic field
   private static final String f3642;
   // $FF: synthetic field
   private static final String f2345;
   // $FF: synthetic field
   private static final String f6972;
   // $FF: synthetic field
   private static final String f7932;
   // $FF: synthetic field
   private static final String f7419;
   // $FF: synthetic field
   private static final String f7173;
   // $FF: synthetic field
   private static final String f2640;
   // $FF: synthetic field
   private static final String f7705;
   // $FF: synthetic field
   private static final String f3666;
   // $FF: synthetic field
   private static final String f0367;
   // $FF: synthetic field
   private static final String f7026;
   // $FF: synthetic field
   private static final String f0544;
   // $FF: synthetic field
   private static final String f4250;
   // $FF: synthetic field
   private static final String f4453;
   // $FF: synthetic field
   private static final String f0562;
   // $FF: synthetic field
   private static final String f7797;
   // $FF: synthetic field
   private static final String f4554;
   // $FF: synthetic field
   private static final String f0998;
   // $FF: synthetic field
   private static final String f7396;
   // $FF: synthetic field
   private static final String f5204;
   // $FF: synthetic field
   private static final String f6112;
   // $FF: synthetic field
   private static final String f7585;
   // $FF: synthetic field
   private static final String f3004;
   // $FF: synthetic field
   private static final String f5161;
   // $FF: synthetic field
   private static final String f2641;
   // $FF: synthetic field
   private static final String f2019;
   // $FF: synthetic field
   private static final String f4397;
   // $FF: synthetic field
   private static final String f8273;
   // $FF: synthetic field
   private static final String f4386;
   // $FF: synthetic field
   private static final String f7547;
   // $FF: synthetic field
   private static final String f5286;
   // $FF: synthetic field
   private static final String f3869;
   // $FF: synthetic field
   private static final String f0155;
   // $FF: synthetic field
   private static final String f2667;
   // $FF: synthetic field
   private static final String f7432;
   // $FF: synthetic field
   private static final String f6156;
   // $FF: synthetic field
   private static final String f8043;
   // $FF: synthetic field
   private static final String[] f6697 = C0572.m0499("siMVFaQtZpymHyhzy6v1cKCMpRkO1UKsJDz0OWIoOIStOwBiUryGbIxSSozV6c59dfOtiG+fp1Sst437VkftpnV4oOJGq0UxA1ZT/0ZsYbGDuafTBFXWSrjjgHn7E45QpJEzzo/iNEGXYjHZyLIx4o56XoOZDitmudWxQTZS4CMwxG6wd4SZ66YkrY+1106mOAewmH9UJlzt0H6QcIZfjiwvkipB6/lAaHQGr2LF8jrQLVLfkC3F6udWVAiXjSuPb6na2qEgsHtP/Awks8RrhWLQR4o8pIIidai3s4Vyq9X3zE4+gfJGB5s0DlVxzvW6+ijLYiMTmMirLks15NW8xomqmpG8aHr4P9cVeoAAi3DGwVndiZgbxTuAu8kOu70EYI3DqlJ0/3i63OrXWTjYdfPzsziQ7b4mdNpJbht8s1TxVMQiT1MHRud44bsbC/zpRH2TX2zISrFI7h0N/qCYnSG3RX//7FjJ/Nep+Tbuk5dizaW7cDPL5qUDiIRn9ggzztuT5jfVk7lVuiWLrgW3Zf+byl9HRhZc+o9aLEyApBF508I3qf1OFUamOXRxj1F9WQpSPJw0eKZbEY90sbuaSgVkv6ln/QbY+wIw8fPf7zjHNUUlflwtw3Bv3W2hQbHXJD+Ta803/ANPcfnEHBlbwDSNQwuMLOWrrsHfGBAEgULPS2CTHvC3lAj5EcG6M0Yb6P9zPFl0ffUqHpL9+ezqUE53x5a/h8VLHEAnWtASMy4Ydw5JQ9i8rWawI0NmF52OJ4ZlrUlulxFjd2UJZPe8bwtu42yM9bttjGorLOc5zt0I5oO9/M/6xlE7pxZYrHOc7LHoYs6406MrPrrQ/C/5Zl2EvaM7hXVYLlgdO7emhlcUz5OCtV/7Yk2As9OE3unPNdDwNidgHPbHtGWvxL9TqdMmYC/wdiULtR8IYwIs2FwDEJUVQ7ZHmo6ZMUybsLmY211E6nQwFCVBvqMiGYfC4g+MI5LCvlrLqXkmeKOkXvilsqUZisIu+FagjzMUeyz7pBO7lIKJ5ez7RQDotU+gQnJmg1Grare0Kdsq42Y6KzbnaGKzrajg11NIKJQCnTLTaRhI91J2GyTEd5QqSqsoksLFWwi6k2BNtl7ZLP3Es+97HZLHYdcqmnAisWMOfiIgQZ4/CYPkcb2CSaW7bE1XRkqCR6aJkhUEpnWowsu/2uLDjnssXtKA/5TDEEsn7JhGBBaCAFQsG/ATAK9DWPv/LF2uQE6BWhtsK542k/EYJgXSTkb7ldcGKmGfmHTS7uTL4L13BEQusC4OOjgFAuC7ptiuGO6dA7XhQk9Ue8j8iIXPbn5BS4c97nT4qLGUuygYYVqiDM4tfLExLDIxtc8yL8cDdchWQHUEuMi6625gDjqAgZSeFVXV9HidXgGH/2RLQVH/n6qE0EzKpHdkYz7KCJoTT7s/vkV7EHGTBJpYdyfjVVD6Yz7fAZObO04NiIxvo1xQGuFTgYE2CBBdG+n53S/J7gZCowLFuUjjDLBjBt7gU7A22BIh2I1IzLb1FnfoQ/rz7xOYtB4ZId9a/0XBeyiurp/cMnPcCU0mSOcfcnDyBxOlRRudf4AcdA/lpAFHjNbEFVMhFLeBvM55wgDVm+HaaovoneouUdw7cVRYgqfM6IyM/iYseZwraVRJacrE3K8M28oX5/c3I8tOXOKC7F9TzeQlDh+Iw7zNaRjW+qHYh6psQ632APliCZ7nLMMvT7SDMgzQfcfTF98gPMyOwisZNVhA1TGs4ZNQSTqYpANPhXyqq4/GUtcF52wpFunkLFdyjLNBjPdN5FipiGXXES9Ivh639SaWGqedt0SdIkMhkPnTyrWtYeYY4dOkXevNqs0wp71/E3Nf3NCvAH2qx1T5X47He2R4hdd3+UOhiXzv36IPp0NdMY/ZoiGj/muIufcsCS1XIgRHS04lxZ6kj25zH1MOK92KRsX0Lx5Koehh4Nr/Rbq6uKnaU6/LWBnTg7T+/5dQ0ZxdnnR3LSqaudWD6lVPsxaxXgCSMZyCtKgg4KqJTPxSlF0ECoy+d1IyVKV0KzB/piJ+VG731jlhcmv69V4vwcd7wYrifrlUyjROnKvRqIckD6uk9Hf9Lbfx5Bf6Qz6pvyLwvd3wJVn0IfcuGV/I9mh0AuA=");
   // $FF: synthetic field
   private static final String f3932;
   // $FF: synthetic field
   private static final String f3248;
   // $FF: synthetic field
   private static final String f5168;
   // $FF: synthetic field
   private static final String f1783;
   // $FF: synthetic field
   private static final String f1078;
   // $FF: synthetic field
   private static final String f6832;
   // $FF: synthetic field
   private static final String f2506;
   // $FF: synthetic field
   private static final String f3463;
   // $FF: synthetic field
   private static final String f4363;
   // $FF: synthetic field
   private static final String f4884;
   // $FF: synthetic field
   private static final String f7170;
   // $FF: synthetic field
   private static final String f7280;
   // $FF: synthetic field
   private static final String f5680;
   // $FF: synthetic field
   private static final String BBmeubosqYyateawQpg;
   // $FF: synthetic field
   private static final String f1377;
   // $FF: synthetic field
   private static final String f1564;
   // $FF: synthetic field
   private static final String f1144;
   // $FF: synthetic field
   private static final String f2517;
   // $FF: synthetic field
   private static final String rnigthgpTEZptog;
   // $FF: synthetic field
   private static final String f1379;
   // $FF: synthetic field
   private static final String f6528;
   // $FF: synthetic field
   private static final String f8411;
   // $FF: synthetic field
   private static final String f0200;
   // $FF: synthetic field
   private static final String f7389;
   // $FF: synthetic field
   private static final String f0315;
   // $FF: synthetic field
   private static final String f2721;
   // $FF: synthetic field
   private static final String f8372;
   // $FF: synthetic field
   private static final String f5174;
   // $FF: synthetic field
   private static final String f4058;
   // $FF: synthetic field
   private static final String f5731;
   // $FF: synthetic field
   private static final String f7133;
   // $FF: synthetic field
   private static final String f0884;
   // $FF: synthetic field
   private static final String f5804;
   // $FF: synthetic field
   private static final String f0347;
   // $FF: synthetic field
   private static final String f2719;
   // $FF: synthetic field
   private static final String f1874;
   // $FF: synthetic field
   private static final String f5264;
   // $FF: synthetic field
   private static final String f8246;
   // $FF: synthetic field
   private static final String f7565;
   // $FF: synthetic field
   private static final String f0542;
   // $FF: synthetic field
   private static final String f4685;
   // $FF: synthetic field
   private static final String f7263;
   // $FF: synthetic field
   private static final String f2938;
   // $FF: synthetic field
   private static final String f1362;
   // $FF: synthetic field
   private static final String f3718;
   // $FF: synthetic field
   private static final String f1306;
   // $FF: synthetic field
   private static final String f8205;
   // $FF: synthetic field
   private static final String f6016;
   // $FF: synthetic field
   private static final String f4882;
   // $FF: synthetic field
   private static final String f2214;
   // $FF: synthetic field
   private static final String f8040;
   // $FF: synthetic field
   private static final String f1881;
   // $FF: synthetic field
   private static final String CTHWautiqtuRtLFv;

   public static float[] m0053() {
      return new float[]{f2604, f5644};
   }

   public static void m1538(float var0, float var1) {
      f2604 = var0;
      f5644 = var1;
   }

   public static float[] m3016() {
      return new float[]{f2303, f7516};
   }

   public static void m2912(float var0, float var1) {
      if (!Float.isNaN(var0) && !Float.isNaN(var1) && var0 > 0.0F && var1 > 0.0F) {
         f2303 = Math.max(430.0F, var0);
         f7516 = Math.max(298.0F, var1);
      }

   }

   public static void m1265(String var0) {
      String var1 = var0.toLowerCase(Locale.ROOT);
      byte var2 = -1;
      switch (var1.hashCode()) {
         case -1609594047:
            if (var1.equals(f8168)) {
               var2 = 2;
            }
            break;
         case 586052842:
            if (var1.equals(f0135)) {
               var2 = 1;
            }
            break;
         case 1796717668:
            if (var1.equals(f5963)) {
               var2 = 0;
            }
      }

      switch (var2) {
         case 0:
            f7069 = com_sakura_ROOT.screens.C0479.d;
            break;
         case 1:
            f7069 = com_sakura_ROOT.screens.C0479.b;
            break;
         case 2:
            f7069 = com_sakura_ROOT.screens.C0479.c;
            break;
         default:
            for(C0418 var6 : C0418.values()) {
               if (var6.f4056.equalsIgnoreCase(var0) || var6.name().equalsIgnoreCase(var0)) {
                  f7069 = com_sakura_ROOT.screens.C0479.a;
                  f7209 = var6;
               }
            }
      }

   }

   public static void m1543(C0985 var0) {
      f7069 = com_sakura_ROOT.screens.C0479.a;
      f7209 = var0.m1316();
      f7686.put(f7209.name().makeConcatWithConstants<invokedynamic>(f7209.name()), var0);
   }

   public static void m0817(C0985 var0) {
      for(C0739 var2 : var0.m2094()) {
         if (var2 instanceof C1046 var3) {
            f3107.add(var3);
         }
      }

   }

   public C0239() {
      super(class_2561.method_43470(f1653));
      this.f0453 = new C0085(f3102, () -> ClientEvents.m1552());
      this.f5485 = new C0085(f5969, () -> this.field_22787.method_1507(new C0647(this)));
      this.f8355 = f3691;
      this.f2399 = new com_sakura_ROOT.screens.C0272(this);
      this.f3233 = new com_sakura_ROOT.screens.C0272(this);
      this.f5421 = new com_sakura_ROOT.screens.C0272(this);
      this.f2174 = new C0138(0.0F, 11.0F);
      this.f3872 = new ArrayList();
      this.f3657 = new HashMap();
      this.f8062 = 1.0F;
   }

   private C0066 m1189() {
      return Events.m1189();
   }

   public boolean method_25421() {
      return false;
   }

   public void method_25420(class_332 var1, int var2, int var3, float var4) {
      if (this.m1189().f1116.m0946()) {
         super.method_25420(var1, var2, var3, var4);
      } else {
         var1.method_25296(0, 0, this.field_22789, this.field_22790, 1342177280, 1879048192);
      }

   }

   public void method_25419() {
      if (this.f2539 != null) {
         this.f2539 = this.f2539.f2813;
      } else {
         this.f8528 = true;
      }
   }

   private float m2684(C0138 var1, float var2) {
      if (!this.m1189().f5654.m0946()) {
         var1.m1337(var2);
         return var2;
      } else {
         return var1.m0264(var2);
      }
   }

   private float m1366(Object var1, float var2, float var3) {
      return this.m2684((C0138)this.f3657.computeIfAbsent(var1, (var2x) -> new C0138(var2, var3)), var2);
   }

   private float m0264(float var1) {
      return var1 * this.m1189().f8360.m2298();
   }

   private int m1352() {
      return Events.m1148().m0222();
   }

   private int m0360() {
      return Events.m1148().m2937();
   }

   private boolean m2541(float var1, float var2, float var3, float var4) {
      return this.f2539 == null && C1039.m1681((double)this.f5747, (double)this.f6661, var1, var2, var3, var4);
   }

   private boolean m2107(float var1, float var2, float var3, float var4, float var5, float var6) {
      return this.m2541(var1, var2, var3, var4) && this.f6661 >= var5 && this.f6661 < var6;
   }

   private void m3337() {
      if (this.m1189().f4649.m0946() && this.field_22787 != null) {
         this.field_22787.method_1483().method_4873(class_1109.method_47978(class_3417.field_15015, 1.6F));
      }

   }

   private void m3027(String var1, float var2, float var3) {
      this.f7011 = var1;
      this.f6234 = var2;
      this.f4595 = var3;
   }

   private void m1606(String var1) {
      this.f6955 = var1;
      this.f4776 = C0705.m1166() + 1.6;
   }

   private boolean m0418(Object var1) {
      return this.f3027 == var1 && C0705.m1166() < this.f5800;
   }

   private void m2770(Object var1, Runnable var2) {
      if (this.m0418(var1)) {
         this.f3027 = null;
         var2.run();
      } else {
         this.f3027 = var1;
         this.f5800 = C0705.m1166() + (double)3.0F;
      }

   }

   private com_sakura_ROOT.screens.C0251 m2815() {
      return (var1, var2, var3) -> {
         this.f0944 = false;
         float var4 = var1 - f2604;
         float var5 = var2 - f5644;
         this.f8265 = (var2x, var3x) -> {
            f2604 = var2x - var4;
            f5644 = var3x - var5;
         };
      };
   }

   private static List m0573(String var0, float var1, float var2, int var3) {
      ArrayList var4 = new ArrayList();
      if (var0 != null && !var0.isEmpty()) {
         StringBuilder var5 = new StringBuilder();
         String[] var6 = var0.split(f2663);

         int var7;
         for(var7 = 0; var7 < var6.length; ++var7) {
            String var8 = var5.isEmpty() ? var6[var7] : String.valueOf(var5) + var6[var7];
            if (!(C1039.m2190(var8, var2, false) <= var1) && !var5.isEmpty()) {
               var4.add(var5.toString());
               var5.setLength(0);
               var5.append(var6[var7]);
               if (var4.size() == var3) {
                  break;
               }
            } else {
               var5.setLength(0);
               var5.append(var8);
            }
         }

         if (var4.size() < var3 && !var5.isEmpty()) {
            var4.add(var5.toString());
         } else if (var4.size() == var3 && var7 < var6.length) {
            int var9 = var4.size() - 1;
            String var10002 = (String)var4.get(var9);
            var4.set(var9, C1039.m2984(var10002 + String.valueOf(var5), var1, var2, false));
         }

         for(int var10 = 0; var10 < var4.size(); ++var10) {
            var4.set(var10, C1039.m2984((String)var4.get(var10), var1, var2, false));
         }

         return var4;
      } else {
         return var4;
      }
   }

   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      float var5 = this.m2684(this.f2174, this.f8528 ? 0.0F : 1.0F);
      if (this.f8528 && var5 < 0.03F) {
         Events.m3337();
         super.method_25419();
      } else {
         this.m1189().m0099();
         float var6 = m2648(this.field_22789, this.field_22790);
         this.f8062 = var6 * (0.95F + 0.05F * C0138.m0862(var5));
         float var7 = (float)this.field_22789 / 2.0F;
         float var8 = (float)this.field_22790 / 2.0F;
         this.f1885 = var7 - var7 / var6;
         this.f2221 = var7 + ((float)this.field_22789 - var7) / var6;
         this.f5557 = var8 - var8 / var6;
         this.f2020 = var8 + ((float)this.field_22790 - var8) / var6;
         this.f1412 = Math.min(f2303, this.f2221 - this.f1885 - 12.0F);
         this.f7435 = Math.min(f7516, this.f2020 - this.f5557 - 12.0F);
         if (Float.isNaN(f2604)) {
            f2604 = var7 - this.f1412 / 2.0F;
            f5644 = var8 - this.f7435 / 2.0F;
         }

         f2604 = Math.max(this.f1885 - this.f1412 + 80.0F, Math.min(this.f2221 - 80.0F, f2604));
         f5644 = Math.max(this.f5557 + 4.0F, Math.min(this.f2020 - 40.0F, f5644));
         this.f5747 = ((float)var2 - var7) / this.f8062 + var7;
         this.f6661 = ((float)var3 - var8) / this.f8062 + var8;
         this.f3872.clear();
         this.f7011 = null;
         var1.method_51448().pushMatrix();
         var1.method_51448().translate(var7, var8);
         var1.method_51448().scale(this.f8062, this.f8062);
         var1.method_51448().translate(-var7, -var8);
         C1039.f0049 = C0138.m0862(var5);
         this.m1906(var1);
         this.m3124(var1);
         if (this instanceof C0520) {
            ((C0520)this).m1498(var1, f2604, f5644, this.f1412, this.f7435, this.f5747, this.f6661, this.f8062);
         } else if (f7069 == com_sakura_ROOT.screens.C0479.d && this.f8355.isEmpty()) {
            this.m3348(var1);
         } else {
            List var9 = this.m0761();
            C0985 var10 = this.m1139(var9);
            this.m0452(var1, var9, var10);
            this.m0382(var1, var10);
         }

         this.m2364(var1);
         this.m2249(var1);
         if (this.f2539 != null) {
            this.f2539.f1973.clear();
            this.f2539.m1906(var1);
         }

         this.m2800(var1);
         C1039.f0049 = 1.0F;
         var1.method_51448().popMatrix();
      }
   }

   public static float m2648(int var0, int var1) {
      float var2 = Math.min(((float)var1 - 16.0F) / 298.0F, ((float)var0 - 16.0F) / 430.0F);
      return Math.max(0.3F, Math.min(Events.m1189().f0979.m2298(), var2));
   }

   private int h() {
      return Math.round(255.0F * this.m1189().f7672.m2298());
   }

   private void m1906(class_332 var1) {
      C1039.m0323(var1, f2604, f5644 + 6.0F, this.f1412, this.f7435, this.m0264(12.0F), 26.0F, -1879048192);
      C1039.m2876(var1, f2604, f5644, this.f1412, this.f7435, this.m0264(12.0F), C0067.m2644(-183430892, this.h()));
      C1039.m3055(var1, f2604, f5644, this.f1412, this.f7435, this.m0264(12.0F), 1.0F, 385875967);
   }

   private void m3124(class_332 var1) {
      float var2 = f2604;
      float var3 = f5644;
      int var4 = C0067.m2644(-15461353, this.h());
      C1039.m2876(var1, var2, var3, 42.0F, this.f7435, this.m0264(12.0F), var4);
      C1039.m2876(var1, var2 + 42.0F - this.m0264(12.0F), var3, this.m0264(12.0F), this.f7435, 0.0F, var4);
      C1039.m2876(var1, var2 + 42.0F, var3 + 10.0F, 0.8F, this.f7435 - 20.0F, 0.0F, 318767103);
      this.f3872.add(new com_sakura_ROOT.screens.C0186(var2, var3, 42.0F, this.f7435, -1.0E9F, 1.0E9F, this.m2815()));
      int var5 = this.m1352();
      C1039.m0323(var1, var2 + 9.0F, var3 + 11.0F, 24.0F, 24.0F, this.m0264(7.0F), 8.0F, C0067.m2644(var5, 80));
      C1039.m2916(var1, var2 + 9.0F, var3 + 10.0F, 24.0F, 24.0F, this.m0264(7.0F), var5, this.m0360());
      C1039.m3243(var1, C0574.a, var2 + 14.0F, var3 + 15.0F, 14.0F, -1);
      if (this.m2541(var2 + 9.0F, var3 + 10.0F, 24.0F, 24.0F)) {
         this.m3027(f1653, var2 + 42.0F + 4.0F, var3 + 22.0F);
      }

      float var6 = var3 + 46.0F;
      boolean var7 = !this.f8355.isEmpty();

      for(C0418 var11 : C0418.values()) {
         int var12 = 0;

         for(C0985 var14 : Events.m2115().m1985()) {
            if (var14.m1316() == var11 && var14.m2510() && var14.m1868()) {
               ++var12;
            }
         }

         this.f3995 = var12;
         this.m2144(var1, var2, var6, var11.f5469, var11.f4056, !var7 && f7069 == com_sakura_ROOT.screens.C0479.a && f7209 == var11, () -> {
            f7069 = com_sakura_ROOT.screens.C0479.a;
            f7209 = var11;
            this.m1853();
         });
         var6 += 20.0F;
      }

      C1039.m2876(var1, var2 + 13.0F, var6 + 2.0F, 16.0F, 0.8F, 0.0F, 385875967);
      var6 += 8.0F;
      this.m2144(var1, var2, var6, C0574.h, f3368, !var7 && f7069 == com_sakura_ROOT.screens.C0479.b, () -> {
         f7069 = com_sakura_ROOT.screens.C0479.b;
         this.m1853();
      });
      var6 += 20.0F;
      this.m2144(var1, var2, var6, C0574.H, f4322, !var7 && f7069 == com_sakura_ROOT.screens.C0479.c, () -> {
         f7069 = com_sakura_ROOT.screens.C0479.c;
         this.m1853();
      });
      float var17 = var3 + this.f7435 - 58.0F;
      if (var17 >= var6 + 26.0F) {
         this.m2144(var1, var2, var17, C0574.k, f2966, !var7 && f7069 == com_sakura_ROOT.screens.C0479.d, () -> {
            f7069 = com_sakura_ROOT.screens.C0479.d;
            this.m1853();
         });
         this.m2144(var1, var2, var17 + 25.0F, C0574.o, f1244, false, () -> this.field_22787.method_1507(new C0647(this)));
      } else {
         this.m2144(var1, var2, var6 + 26.0F, C0574.k, f2966, !var7 && f7069 == com_sakura_ROOT.screens.C0479.d, () -> {
            f7069 = com_sakura_ROOT.screens.C0479.d;
            this.m1853();
         });
      }

   }

   private void m1853() {
      this.f8355 = f3691;
      this.f0944 = false;
      this.f2399.m3171();
      this.f3233.m3171();
      this.f5421.m3171();
   }

   private void m2144(class_332 var1, float var2, float var3, C0574 var4, String var5, boolean var6, Runnable var7) {
      float var8 = var2 + 8.0F;
      float var9 = 26.0F;
      float var10 = 20.0F;
      boolean var11 = this.m2541(var8, var3, var9, var10);
      float var12 = this.m1366(var5.makeConcatWithConstants<invokedynamic>(var5), var6 ? 1.0F : (var11 ? 0.45F : 0.0F), 14.0F);
      int var13 = this.m1352();
      if (var12 > 0.01F) {
         C1039.m2876(var1, var8, var3, var9, var10, this.m0264(7.0F), var6 ? C0067.m2644(var13, Math.round(44.0F * var12)) : C0067.m0399(-14013904, var12));
      }

      if (var6) {
         C1039.m2876(var1, var2 + 2.0F, var3 + 7.0F, 2.2F, var10 - 14.0F, 1.1F, var13);
      }

      C1039.m3243(var1, var4, var8 + var9 / 2.0F - 5.0F, var3 + var10 / 2.0F - 5.0F, 10.0F, var6 ? var13 : (var11 ? -1 : -9803150));
      if (this.f3995 > 0) {
         String var14 = String.valueOf(this.f3995);
         float var15 = Math.max(7.0F, C1039.m2190(var14, 4.6F, true) + 4.0F);
         float var16 = var8 + var9 - var15 + 2.0F;
         float var17 = var3 + 1.0F;
         C1039.m2876(var1, var16, var17, var15, 7.0F, 3.5F, var6 ? var13 : -14013904);
         C1039.m0363(var1, var14, var16 + var15 / 2.0F, var17 + 3.5F, 4.6F, var6 ? -15724524 : -5855570, true);
      }

      this.f3995 = 0;
      if (var11) {
         this.m3027(var5, var2 + 42.0F + 4.0F, var3 + var10 / 2.0F);
      }

      this.f3872.add(new com_sakura_ROOT.screens.C0186(var8, var3, var9, var10, -1.0E9F, 1.0E9F, (var2x, var3x, var4x) -> {
         this.m3337();
         var7.run();
      }));
   }

   private float m1119() {
      return Math.max(150.0F, Math.min(220.0F, (this.f1412 - 42.0F) * 0.4F));
   }

   private List m0761() {
      ArrayList var1 = new ArrayList();
      String var2 = this.f8355.toLowerCase(Locale.ROOT).trim();

      for(C0985 var4 : Events.m2115().m1985()) {
         boolean var5;
         if (!var2.isEmpty()) {
            var5 = m2489(var4, var2);
         } else {
            boolean var10000;
            switch (f7069.ordinal()) {
               case 1:
                  var10000 = var4.m0693();
                  break;
               case 2:
                  if (var4.m2510() && var4.m1868()) {
                     var10000 = true;
                     break;
                  }

                  var10000 = false;
                  break;
               default:
                  var10000 = var4.m1316() == f7209;
            }

            var5 = var10000;
         }

         if (var5) {
            var1.add(var4);
         }
      }

      if (this.m1189().f5529.m0707(f3642)) {
         var1.sort(Comparator.comparing(C0985::m2433));
      } else if (this.m1189().f5529.m0707(f2345)) {
         var1.sort(Comparator.comparing((var0) -> !var0.m1868() && var0.m2510()));
      }

      return var1;
   }

   private static boolean m2489(C0985 var0, String var1) {
      return !var0.m2433().toLowerCase(Locale.ROOT).contains(var1) && !var0.m1155().toLowerCase(Locale.ROOT).contains(var1) && !var0.m1316().f4056.toLowerCase(Locale.ROOT).contains(var1) ? m0296(var0.m2094(), var1) : true;
   }

   private static boolean m0296(List var0, String var1) {
      for(C0739 var3 : var0) {
         if (var3.m1510().toLowerCase(Locale.ROOT).contains(var1)) {
            return true;
         }

         if (var3 instanceof C1046 var4) {
            if (m0296(var4.m1985(), var1)) {
               return true;
            }
         }
      }

      return false;
   }

   private String m1624() {
      if (!this.f8355.isEmpty()) {
         return f6972;
      } else {
         return f7069 == com_sakura_ROOT.screens.C0479.a ? f7209.name().makeConcatWithConstants<invokedynamic>(f7209.name()) : f7069.name();
      }
   }

   private C0985 m1139(List var1) {
      C0985 var2 = (C0985)f7686.get(this.m1624());
      if (var2 == null || !var1.contains(var2)) {
         var2 = var1.isEmpty() ? null : (C0985)var1.get(0);
      }

      return var2;
   }

   private void m2777(C0985 var1) {
      if (f7686.get(this.m1624()) != var1) {
         f7686.put(this.m1624(), var1);
         this.f3233.m3171();
      }

   }

   private void m0452(class_332 var1, List var2, C0985 var3) {
      float var4 = f2604 + 42.0F;
      float var5 = f5644;
      float var6 = this.m1119();
      C1039.m2876(var1, var4 + var6, var5 + 10.0F, 0.8F, this.f7435 - 20.0F, 0.0F, 318767103);
      this.m1758(var1, var4 + 10.0F, var5 + 10.0F, var6 - 20.0F, 20.0F);
      String var10000;
      if (!this.f8355.isEmpty()) {
         var10000 = f7932;
      } else {
         switch (f7069.ordinal()) {
            case 1 -> var10000 = f3368;
            case 2 -> var10000 = f4322;
            default -> var10000 = f7209.f4056;
         }
      }

      String var7 = var10000;
      int var8 = 0;
      int var9 = 0;

      for(C0985 var11 : var2) {
         if (var11.m2510()) {
            ++var9;
            if (var11.m1868()) {
               ++var8;
            }
         }
      }

      C1039.m0299(var1, var7, var4 + 12.0F, var5 + 43.0F, 8.6F, -1, true);
      if (var9 > 0) {
         C1039.ksbgSHwzHREtLRaYAKGYF(var1, var8 + var9, var4 + var6 - 12.0F, var5 + 43.0F, 6.0F, -9803150, false);
      }

      this.f3872.add(new com_sakura_ROOT.screens.C0186(var4, var5 + 33.0F, var6, 20.0F, -1.0E9F, 1.0E9F, this.m2815()));
      boolean var17 = this.m1189().f2346.m0946();
      float var18 = var5 + 54.0F;
      float var12 = var5 + this.f7435 - (float)(var17 ? 20 : 8);
      this.f2399.xekcngb4YhBGWJiBgGdN = var12 - var18;
      this.f2399.chAkoumzN6vr7Ei = (float)var2.size() * 22.0F;
      float var13 = this.f2399.m2568();
      C1039.m1758(var1, var4 + 4.0F, var18, var6 - 8.0F, var12 - var18);
      float var14 = var18 - var13;

      for(C0985 var16 : var2) {
         if (var14 + 22.0F > var18 - 2.0F && var14 < var12 + 2.0F) {
            this.m2581(var1, var16, var4 + 6.0F, var14, var6 - 12.0F, 20.0F, var16 == var3, var18, var12);
         } else {
            var16.f2229.m0264(!var16.m1868() && var16.m2510() ? 0.0F : 1.0F);
         }

         var14 += 22.0F;
      }

      if (var2.isEmpty()) {
         float var19 = var18 + (var12 - var18) / 2.0F;
         if (!this.f8355.isEmpty()) {
            C1039.m0363(var1, f7173, var4 + var6 / 2.0F, var19, 7.0F, -9803150, false);
         } else if (f7069 == com_sakura_ROOT.screens.C0479.b) {
            C1039.m0363(var1, f2640, var4 + var6 / 2.0F, var19 - 5.0F, 7.0F, -9803150, false);
            C1039.m0363(var1, f7705, var4 + var6 / 2.0F, var19 + 5.0F, 6.0F, -9803150, false);
         } else {
            C1039.m0363(var1, f3666, var4 + var6 / 2.0F, var19, 7.0F, -9803150, false);
         }
      }

      C1039.m1906(var1);
      this.m1756(var1, this.f2399, var4 + var6 - 4.0F, var18, var12 - var18);
      if (var17) {
         C1039.m0299(var1, f0367, var4 + 12.0F, var5 + this.f7435 - 11.0F, 5.4F, -9803150, false);
      }

   }

   private void m1758(class_332 var1, float var2, float var3, float var4, float var5) {
      boolean var6 = this.m2541(var2, var3, var4, var5);
      int var7 = this.m1352();
      C1039.m2876(var1, var2, var3, var4, var5, this.m0264(6.0F), !var6 && !this.f0944 ? -14540249 : -14013904);
      if (this.f0944) {
         C1039.m3055(var1, var2, var3, var4, var5, this.m0264(6.0F), 1.0F, C0067.m2644(var7, 160));
      }

      C1039.m3243(var1, C0574.i, var2 + 7.0F, var3 + var5 / 2.0F - 4.0F, 8.0F, this.f0944 ? var7 : -9803150);
      float var8 = var4 - (float)(this.f8355.isEmpty() ? 26 : 38);
      if (this.f8355.isEmpty() && !this.f0944) {
         C1039.m0299(var1, f7026, var2 + 20.0F, var3 + var5 / 2.0F, 6.4F, -9803150, false);
      } else {
         String var9;
         for(var9 = this.f8355; C1039.m2190(var9, 6.6F, false) > var8 && var9.length() > 1; var9 = var9.substring(1)) {
         }

         float var10 = C1039.m0299(var1, var9, var2 + 20.0F, var3 + var5 / 2.0F, 6.6F, -1, false);
         if (this.f0944 && C0705.m1166() % (double)1.0F < 0.55) {
            C1039.m2876(var1, var2 + 21.0F + var10, var3 + 6.0F, 0.8F, var5 - 12.0F, 0.0F, -1);
         }
      }

      this.f3872.add(new com_sakura_ROOT.screens.C0186(var2, var3, var4, var5, -1.0E9F, 1.0E9F, (var1x, var2x, var3x) -> {
         if (var3x == 1) {
            this.f8355 = f3691;
         }

         this.f0944 = true;
      }));
      if (!this.f8355.isEmpty()) {
         float var11 = var2 + var4 - 14.0F;
         boolean var12 = this.m2541(var11 - 2.0F, var3, 14.0F, var5);
         C1039.m3243(var1, C0574.n, var11, var3 + var5 / 2.0F - 3.5F, 7.0F, var12 ? -1 : -9803150);
         this.f3872.add(new com_sakura_ROOT.screens.C0186(var11 - 3.0F, var3, 16.0F, var5, -1.0E9F, 1.0E9F, (var1x, var2x, var3x) -> {
            this.m3337();
            this.f8355 = f3691;
            this.f2399.m3171();
         }));
      }

   }

   private void m2581(class_332 var1, C0985 var2, float var3, float var4, float var5, float var6, boolean var7, float var8, float var9) {
      boolean var10 = this.m2107(var3, var4, var5, var6, var8, var9);
      float var11 = this.m1366(var2.m2433().makeConcatWithConstants<invokedynamic>(var2.m2433()), var7 ? 1.0F : (var10 ? 0.5F : 0.0F), 16.0F);
      if (var11 > 0.01F) {
         C1039.m2876(var1, var3, var4, var5, var6, this.m0264(6.0F), C0067.m0399(var7 ? -14671835 : -14540249, Math.min(1.0F, var11)));
      }

      int var12 = this.m1352();
      if (var7) {
         C1039.m2876(var1, var3, var4 + 5.0F, 2.2F, var6 - 10.0F, 1.1F, var12);
      }

      float var13 = var2.f2229.m0264(!var2.m1868() && var2.m2510() ? 0.0F : 1.0F);
      if (!this.m1189().f5654.m0946()) {
         var13 = !var2.m1868() && var2.m2510() ? 0.0F : 1.0F;
      }

      float var14 = var4 + var6 / 2.0F;
      C1039.m3243(var1, var2.m0260(), var3 + 8.0F, var14 - 4.5F, 9.0F, var2.m2510() ? C0067.m0957(-9803150, var12, var13) : -5855570);
      float var15 = var3 + var5 - 6.0F;
      if (var2.m2510()) {
         float var16 = 16.0F;
         float var17 = 9.0F;
         this.m2236(var1, var15 - var16, var14 - var17 / 2.0F, var16, var17, var13);
         float var18 = var15 - var16;
         this.f3872.add(new com_sakura_ROOT.screens.C0186(var18 - 3.0F, var4, var16 + 6.0F, var6, var8, var9, (var2x, var3x, var4x) -> {
            this.m3337();
            var2.m1853();
         }));
         var15 -= var16 + 6.0F;
      } else {
         C1039.m3243(var1, C0574.N, var15 - 8.0F, var14 - 4.0F, 8.0F, -9803150);
         var15 -= 13.0F;
      }

      String var20 = !this.f8355.isEmpty() ? var2.m1316().f4056 : (this.f4415 == var2 ? f4250 : (var2.m1025() >= 0 ? C0084.m1871(var2.m1025()) : null));
      if (var20 != null) {
         float var21 = C1039.m2190(var20, 5.4F, false);
         C1039.ksbgSHwzHREtLRaYAKGYF(var1, var20, var15, var14, 5.4F, this.f4415 == var2 ? var12 : -9803150, false);
         var15 -= var21 + 5.0F;
      }

      boolean var22 = var7 || var2.m1868() || !var2.m2510();
      C1039.m0299(var1, C1039.m2984(var2.m2433(), var15 - (var3 + 22.0F), 7.0F, var7), var3 + 22.0F, var14, 7.0F, var22 ? -1 : C0067.m0957(-5855570, -1, var11 * 0.6F), var7);
      this.f3872.add(this.f3872.size() - (var2.m2510() ? 1 : 0), new com_sakura_ROOT.screens.C0186(var3, var4, var5, var6, var8, var9, (var2x, var3x, var4x) -> {
         if (var4x == 1) {
            if (var2.m2510()) {
               this.m3337();
               var2.m1853();
            } else {
               this.m2777(var2);
            }
         } else if (var4x == 2) {
            this.m2777(var2);
            this.f4415 = var2;
         } else {
            this.m3337();
            this.m2777(var2);
         }

      }));
   }

   private void m2236(class_332 var1, float var2, float var3, float var4, float var5, float var6) {
      C1039.m2876(var1, var2, var3, var4, var5, var5 / 2.0F, -14013904);
      if (var6 > 0.01F) {
         C1039.m2397(var6);
         C1039.m1211(var1, var2, var3, var4, var5, var5 / 2.0F, this.m1352(), this.m0360());
         C1039.m0792();
      }

      float var7 = var5 / 2.0F - 2.0F;
      float var8 = var2 + var5 / 2.0F + (var4 - var5) * C0138.m3083(var6);
      C1039.m1461(var1, var8, var3 + var5 / 2.0F, var7, C0067.m0957(-9803150, -1, var6));
   }

   private void m1756(class_332 var1, com_sakura_ROOT.screens.C0272 var2, float var3, float var4, float var5) {
      float var6 = var2.chAkoumzN6vr7Ei - var2.xekcngb4YhBGWJiBgGdN;
      if (!(var6 <= 0.5F)) {
         float var7 = Math.max(18.0F, var5 * var2.xekcngb4YhBGWJiBgGdN / var2.chAkoumzN6vr7Ei);
         float var8 = var4 + (var5 - var7) * C0138.m3138(var2.f0392.m2568() / var6);
         C1039.m2876(var1, var3, var8, 2.2F, var7, 1.1F, 822083583);
      }
   }

   private void m0382(class_332 var1, C0985 var2) {
      float var3 = f2604 + 42.0F + this.m1119();
      float var4 = f5644;
      float var5 = this.f1412 - 42.0F - this.m1119();
      float var6 = 14.0F;
      this.f3872.add(0, new com_sakura_ROOT.screens.C0186(var3, var4, var5, 12.0F, -1.0E9F, 1.0E9F, this.m2815()));
      if (var2 == null) {
         C1039.m0363(var1, f4453, var3 + var5 / 2.0F, var4 + this.f7435 / 2.0F, 7.0F, -9803150, false);
      } else {
         int var7 = this.m1352();
         float var8 = var2.m2510() ? var2.f2229.m2568() : 1.0F;
         float var9 = var3 + var6;
         float var10 = var4 + 12.0F;
         C1039.m2876(var1, var9, var10, 26.0F, 26.0F, this.m0264(8.0F), C0067.m0957(-14540249, C0067.m2644(var7, 56), var8));
         C1039.m3243(var1, var2.m0260(), var9 + 7.0F, var10 + 7.0F, 12.0F, C0067.m0957(-9803150, var7, var8));
         float var11 = var9 + 34.0F;
         float var12 = var3 + var5 - var6;
         if (var2.m2510()) {
            float var13 = 26.0F;
            float var14 = 14.0F;
            this.m2236(var1, var12 - var13, var10 + 6.0F, var13, var14, var8);
            this.f3872.add(new com_sakura_ROOT.screens.C0186(var12 - var13 - 3.0F, var10 + 3.0F, var13 + 6.0F, var14 + 6.0F, -1.0E9F, 1.0E9F, (var2x, var3x, var4x) -> {
               this.m3337();
               var2.m1853();
            }));
            var12 -= var13 + 8.0F;
         }

         C1039.m3188(var1, C1039.m2984(var2.m2433(), var12 - var11, 10.0F, true), var11, var10 + 1.0F, 10.0F, -1, true);
         String var27 = !var2.m2510() ? f0562 : (var2.m1868() ? f4322 : f7797);
         String var28 = var2.m1868() ? var2.m1624() : null;
         float var15 = C1039.m3188(var1, var27, var11, var10 + 15.0F, 6.0F, !var2.m1868() && var2.m2510() ? -9803150 : var7, false);
         if (var28 != null && !var28.isEmpty()) {
            C1039.m3188(var1, C1039.m2984(var28.makeConcatWithConstants<invokedynamic>(var28), var12 - var11 - var15 - 4.0F, 6.0F, false), var11 + var15 + 4.0F, var10 + 15.0F, 6.0F, -9803150, false);
         }

         float var16 = var10 + 34.0F;

         for(String var18 : m0573(var2.m1155(), var5 - var6 * 2.0F, 6.2F, 2)) {
            C1039.m3188(var1, var18, var9, var16, 6.2F, -5855570, false);
            var16 += 9.0F;
         }

         float var29 = var16 + 3.0F;
         String var19 = this.f4415 == var2 ? f0998 : (var2.m1025() < 0 ? f7396 : C0084.m1871(var2.m1025()));
         float var30 = var9 + this.m2404(var1, var9, var29, C0574.j, var19, this.f4415 == var2, (var2x, var3x, var4x) -> {
            this.m3337();
            if (var4x == 1) {
               var2.m0908(-1);
               this.f4415 = null;
            } else {
               this.f4415 = this.f4415 == var2 ? null : var2;
            }

         }) + 4.0F;
         var30 += this.m2404(var1, var30, var29, C0574.h, var2.m0693() ? f5204 : f6112, var2.m0693(), (var2x, var3x, var4x) -> {
            this.m3337();
            var2.m0712(!var2.m0693());
         }) + 4.0F;
         boolean var20 = this.m0418(var2);
         this.m2404(var1, var30, var29, C0574.G, var20 ? f7585 : f3004, var20, (var2x, var3x, var4x) -> {
            this.m3337();
            this.m2770(var2, () -> {
               var2.odDHFSuoxozRp();
               this.m1606(var2.m2433().makeConcatWithConstants<invokedynamic>(var2.m2433()));
            });
         });
         float var21 = var29 + 22.0F;
         C1039.m2876(var1, var9, var21 - 5.0F, var5 - var6 * 2.0F, 0.7F, 0.0F, 318767103);
         boolean var22 = this.m1189().f2346.m0946();
         float var23 = var4 + this.f7435 - (float)(var22 ? 20 : 8);
         float var24 = var5 - var6 * 2.0F;
         List var25 = var2.m2094();
         this.f3233.xekcngb4YhBGWJiBgGdN = var23 - var21;
         this.f3233.chAkoumzN6vr7Ei = this.m1065(var25, var24) + 6.0F;
         float var26 = this.f3233.m2568();
         C1039.m1758(var1, var3 + 2.0F, var21, var5 - 4.0F, var23 - var21);
         if (this.m1065(var25, var24) <= 0.0F) {
            C1039.m0363(var1, f5161, var3 + var5 / 2.0F, var21 + 24.0F, 6.6F, -9803150, false);
         }

         this.m1008(var1, var25, var9, var21 + 2.0F - var26, var24, var21, var23, this.f3872);
         C1039.m1906(var1);
         this.m1756(var1, this.f3233, var3 + var5 - 5.0F, var21, var23 - var21);
         if (var22) {
            C1039.m0299(var1, f2641, var9, var4 + this.f7435 - 11.0F, 5.4F, -9803150, false);
         }

      }
   }

   private float m2404(class_332 var1, float var2, float var3, C0574 var4, String var5, boolean var6, com_sakura_ROOT.screens.C0251 var7) {
      float var8 = C1039.m2190(var5, 6.0F, false) + 22.0F;
      float var9 = 15.0F;
      boolean var10 = this.m2541(var2, var3, var8, var9);
      int var11 = this.m1352();
      C1039.m2876(var1, var2, var3, var8, var9, this.m0264(5.0F), var6 ? C0067.m2644(var11, 48) : (var10 ? -14013904 : -14540249));
      C1039.m3243(var1, var4, var2 + 6.0F, var3 + var9 / 2.0F - 3.5F, 7.0F, var6 ? var11 : (var10 ? -1 : -5855570));
      C1039.m0299(var1, var5, var2 + 16.0F, var3 + var9 / 2.0F, 6.0F, !var6 && !var10 ? -5855570 : -1, false);
      this.f3872.add(new com_sakura_ROOT.screens.C0186(var2, var3, var8, var9, -1.0E9F, 1.0E9F, var7));
      return var8;
   }

   private float m1065(List var1, float var2) {
      float var3 = 0.0F;

      for(C0739 var5 : var1) {
         if (var5.m0693()) {
            var3 += this.m2827(var5, var2);
         }
      }

      return var3;
   }

   private float m2827(C0739 var1, float var2) {
      if (!(var1 instanceof C0918) && !(var1 instanceof C0450)) {
         if (var1 instanceof C1004) {
            C1004 var5 = (C1004)var1;
            return m0154(var5.m1985()) ? (float)(16 + m1414(var5.m1985(), var2) * 16 + 4) : 20.0F;
         } else if (var1 instanceof C0314) {
            C0314 var4 = (C0314)var1;
            return m0154(var4.m1985()) ? (float)(16 + m1414(var4.m1985(), var2) * 16 + 4) : 20.0F;
         } else if (var1 instanceof C1046) {
            C1046 var3 = (C1046)var1;
            return 22.0F + (f3107.contains(var3) ? this.m1065(var3.m1985(), var2 - 10.0F) + 4.0F : 0.0F);
         } else {
            return var1 instanceof C0085 ? 24.0F : 20.0F;
         }
      } else {
         return 28.0F;
      }
   }

   private static boolean m0154(List var0) {
      return var0.size() <= 16;
   }

   private static float m0488(String var0) {
      return C1039.m2190(var0, 6.2F, false) + 12.0F;
   }

   private static int m1414(List var0, float var1) {
      float var2 = 0.0F;
      int var3 = 1;

      for(String var5 : var0) {
         float var6 = m0488(var5);
         if (var2 > 0.0F && var2 + var6 > var1) {
            ++var3;
            var2 = 0.0F;
         }

         var2 += var6 + 3.0F;
      }

      return var3;
   }

   private void m1008(class_332 var1, List var2, float var3, float var4, float var5, float var6, float var7, List var8) {
      float var9 = var4;

      for(C0739 var11 : var2) {
         if (var11.m0693()) {
            float var12 = this.m2827(var11, var5);
            if (var9 + var12 >= var6 - 2.0F && var9 <= var7 + 2.0F) {
               this.m0407(var1, var11, var3, var9, var5, var12, var6, var7, var8);
            }

            var9 += var12;
         }
      }

   }

   private void m3317(C0739 var1) {
      this.m3337();
      var1.m1753();
      Events.m2000();
   }

   private void m0407(class_332 var1, C0739 var2, float var3, float var4, float var5, float var6, float var7, float var8, List var9) {
      boolean var10 = this.f2539 == null ? this.m2107(var3, var4, var5, var6, var7, var8) : C1039.m1681((double)this.f5747, (double)this.f6661, var3, var4, var5, var6);
      int var11 = var10 ? -1 : -5855570;
      int var12 = this.m1352();
      float var13 = 6.6F;
      if (!(var2 instanceof C1046) && !(var2 instanceof C0085)) {
         var9.add(new com_sakura_ROOT.screens.C0186(var3, var4, var5, var6, var7, var8, (var2x, var3x, var4x) -> {
            if (var4x == 1) {
               this.m3317(var2);
            }

         }));
      }

      if (var2 instanceof C0365 var14) {
         float var25 = this.m1366(var14, var14.m0946() ? 1.0F : 0.0F, 14.0F);
         C1039.m0299(var1, var14.m1510(), var3, var4 + var6 / 2.0F, var13, var11, false);
         this.m2236(var1, var3 + var5 - 18.0F, var4 + var6 / 2.0F - 5.0F, 18.0F, 10.0F, var25);
         var9.add(new com_sakura_ROOT.screens.C0186(var3, var4, var5, var6, var7, var8, (var2x, var3x, var4x) -> {
            if (var4x == 1) {
               this.m3317(var14);
            } else {
               this.m3337();
               var14.m3171();
            }
         }));
      } else if (var2 instanceof C0918 var15) {
         C1039.m0299(var1, var15.m1510(), var3, var4 + 8.0F, var13, var11, false);
         C1039.ksbgSHwzHREtLRaYAKGYF(var1, var15.m2405(), var3 + var5, var4 + 8.0F, var13, -1, false);
         float var35 = var4 + 17.5F;
         float var26 = 3.5F;
         float var27 = this.m1366(var15, (float)var15.m0744(), 18.0F);
         C1039.m2876(var1, var3, var35, var5, var26, var26 / 2.0F, -14013904);
         C1039.m1211(var1, var3, var35, Math.max(var26, var5 * var27), var26, var26 / 2.0F, var12, this.m0360());
         float var28 = var3 + var5 * var27;
         boolean var29 = this.m2107(var3 - 3.0F, var4 + 11.0F, var5 + 6.0F, 14.0F, var7, var8);
         C1039.m1461(var1, var28, var35 + var26 / 2.0F, var29 ? 5.0F : 4.2F, C0067.m2644(var12, 80));
         C1039.m1461(var1, var28, var35 + var26 / 2.0F, 2.9F, -1);
         var9.add(new com_sakura_ROOT.screens.C0186(var3 - 3.0F, var4 + 11.0F, var5 + 6.0F, 14.0F, var7, var8, (var4x, var5x, var6x) -> {
            if (var6x == 1) {
               this.m3317(var15);
            } else {
               com_sakura_ROOT.screens.C0364 var7 = (var3x, var4) -> var15.m2413((double)((var3x - var3) / var5));
               var7.m0059(var4x, var5x);
               this.f8265 = var7;
            }
         }));
      } else if (var2 instanceof C0450 var16) {
         C1039.m0299(var1, var16.m1510(), var3, var4 + 8.0F, var13, var11, false);
         C1039.ksbgSHwzHREtLRaYAKGYF(var1, var16.m2405(), var3 + var5, var4 + 8.0F, var13, -1, false);
         float var36 = var4 + 17.5F;
         float var43 = 3.5F;
         double var50 = var16.m2402() - var16.m2293();
         float var59 = (float)((var16.m0797() - var16.m2293()) / var50);
         float var30 = (float)((var16.PVMmkXdyhAAK() - var16.m2293()) / var50);
         C1039.m2876(var1, var3, var36, var5, var43, var43 / 2.0F, -14013904);
         C1039.m1211(var1, var3 + var5 * var59, var36, Math.max(var43, var5 * (var30 - var59)), var43, var43 / 2.0F, var12, this.m0360());

         for(float var34 : new float[]{var59, var30}) {
            C1039.m1461(var1, var3 + var5 * var34, var36 + var43 / 2.0F, 4.2F, C0067.m2644(var12, 80));
            C1039.m1461(var1, var3 + var5 * var34, var36 + var43 / 2.0F, 2.9F, -1);
         }

         var9.add(new com_sakura_ROOT.screens.C0186(var3 - 3.0F, var4 + 11.0F, var5 + 6.0F, 14.0F, var7, var8, (var6x, var7x, var8x) -> {
            if (var8x == 1) {
               this.m3317(var16);
            } else {
               float var9 = (var6x - var3) / var5;
               boolean var10 = Math.abs(var9 - var59) < Math.abs(var9 - var30);
               com_sakura_ROOT.screens.C0364 var11 = var10 ? (var3x, var4) -> var16.m2413((double)((var3x - var3) / var5)) : (var3x, var4) -> var16.m1763((double)((var3x - var3) / var5));
               var11.m0059(var6x, var7x);
               this.f8265 = var11;
            }
         }));
      } else {
         if (var2 instanceof C1004 var17) {
            if (m0154(var17.m1985())) {
               C1039.m0299(var1, var17.m1510(), var3, var4 + 8.0F, var13, var11, false);
               List var69 = var17.m1985();
               Objects.requireNonNull(var17);
               this.m1417(var1, var69, var17::m0707, (var1x) -> var17.m1314(var1x), var3, var4 + 16.0F, var5, var7, var8, var9, var2);
               return;
            }
         }

         if (var2 instanceof C1004 var18) {
            C1039.m0299(var1, var18.m1510(), var3, var4 + var6 / 2.0F, var13, var11, false);
            float var37 = this.m1179(var1, (String)var18.m1445(), var3 + var5, var4 + var6 / 2.0F, var10);
            float var44 = var3 + var5 - var37;
            var9.add(new com_sakura_ROOT.screens.C0186(var44, var4 + 2.0F, var37, var6 - 4.0F, var7, var8, (var6x, var7x, var8x) -> {
               if (var8x == 1) {
                  this.m3317(var18);
               } else {
                  this.m3337();
                  float var10002 = var4 + var6;
                  List var10004 = var18.m1985();
                  Objects.requireNonNull(var18);
                  this.m1586(var44, var10002, var37, var10004, var18::m0707, (var2) -> {
                     var18.m1314(var2);
                     this.f2539 = this.f2539 != null ? this.f2539.f2813 : null;
                  });
               }
            }));
         } else {
            if (var2 instanceof C0314 var19) {
               if (m0154(var19.m1985())) {
                  C1039.m0299(var1, var19.m1510(), var3, var4 + 8.0F, var13, var11, false);
                  C1039.ksbgSHwzHREtLRaYAKGYF(var1, var19.m1670().size() + var19.m1985().size(), var3 + var5, var4 + 8.0F, 5.6F, -9803150, false);
                  List var10002 = var19.m1985();
                  Objects.requireNonNull(var19);
                  Predicate var10003 = var19::m0707;
                  Objects.requireNonNull(var19);
                  this.m1417(var1, var10002, var10003, var19::m1606, var3, var4 + 16.0F, var5, var7, var8, var9, var2);
                  return;
               }
            }

            if (var2 instanceof C0314 var20) {
               C1039.m0299(var1, var20.m1510(), var3, var4 + var6 / 2.0F, var13, var11, false);
               float var38 = this.m1179(var1, var20.m1092(), var3 + var5, var4 + var6 / 2.0F, var10);
               float var45 = var3 + var5 - var38;
               var9.add(new com_sakura_ROOT.screens.C0186(var45, var4 + 2.0F, var38, var6 - 4.0F, var7, var8, (var6x, var7x, var8x) -> {
                  this.m3337();
                  float var10002 = var4 + var6;
                  List var10004 = var20.m1985();
                  Objects.requireNonNull(var20);
                  Predicate var10005 = var20::m0707;
                  Objects.requireNonNull(var20);
                  this.m1586(var45, var10002, var38, var10004, var10005, var20::m1606);
               }));
            } else if (var2 instanceof C0702 var21) {
               C1039.m0299(var1, var21.m1510(), var3, var4 + var6 / 2.0F, var13, var11, false);
               float var39 = 22.0F;
               float var46 = 11.0F;
               float var51 = var3 + var5 - var39;
               float var55 = var4 + var6 / 2.0F - var46 / 2.0F;
               C1039.m1211(var1, var51, var55, var39, var46, this.m0264(4.0F), var21.m2586(0.0F), var21.m2586(0.5F));
               C1039.m3055(var1, var51, var55, var39, var46, this.m0264(4.0F), 0.8F, 822083583);
               String var60 = C0819.m0946() ? f2019 : (var21.m0946() ? f4397 : null);
               if (var60 != null) {
                  C1039.ksbgSHwzHREtLRaYAKGYF(var1, var60, var51 - 5.0F, var4 + var6 / 2.0F, 5.6F, -9803150, false);
               }

               var9.add(new com_sakura_ROOT.screens.C0186(var3, var4, var5, var6, var7, var8, (var5x, var6x, var7x) -> {
                  if (var7x == 1) {
                     this.m3317(var21);
                  } else {
                     this.m3337();
                     this.m0978(var21, var3, var3 + var5, var4);
                  }
               }));
            } else if (var2 instanceof C1046 var22) {
               boolean var40 = f3107.contains(var22);
               float var47 = 18.0F;
               boolean var52 = this.m2107(var3, var4 + 1.0F, var5, var47, var7, var8);
               C1039.m2876(var1, var3 - 4.0F, var4 + 1.0F, var5 + 8.0F, var47, this.m0264(6.0F), var52 ? -14013904 : C0067.m0399(-14540249, 0.7F));
               C1039.m0299(var1, var22.m1510(), var3 + 2.0F, var4 + 1.0F + var47 / 2.0F, 6.8F, !var40 && !var52 ? -5855570 : -1, true);
               int var56 = 0;

               for(C0739 var65 : var22.m1985()) {
                  if (var65.m0693()) {
                     ++var56;
                  }
               }

               float var62 = var3 + var5 - 2.0F;
               C1039.m3243(var1, var40 ? C0574.K : C0574.J, var62 - 7.0F, var4 + 1.0F + var47 / 2.0F - 3.5F, 7.0F, var40 ? var12 : -9803150);
               C1039.ksbgSHwzHREtLRaYAKGYF(var1, String.valueOf(var56), var62 - 11.0F, var4 + 1.0F + var47 / 2.0F, 5.6F, -9803150, false);
               var9.add(new com_sakura_ROOT.screens.C0186(var3 - 4.0F, var4 + 1.0F, var5 + 8.0F, var47, var7, var8, (var2x, var3x, var4x) -> {
                  this.m3337();
                  if (var4x == 1) {
                     var22.m1753();
                     Events.m2000();
                  } else {
                     if (!f3107.remove(var22)) {
                        f3107.add(var22);
                     }

                  }
               }));
               if (var40) {
                  float var66 = var4 + 20.0F + 2.0F;
                  float var68 = this.m1065(var22.m1985(), var5 - 10.0F);
                  C1039.m2876(var1, var3 + 2.0F, var66, 1.0F, var68, 0.5F, C0067.m2644(var12, 80));
                  this.m1008(var1, var22.m1985(), var3 + 10.0F, var66, var5 - 10.0F, var7, var8, var9);
               }
            } else if (var2 instanceof C0560 var23) {
               C1039.m0299(var1, var23.m1510(), var3, var4 + var6 / 2.0F, var13, var11, false);
               boolean var41 = this.f3656 == var23;
               String var48 = var41 ? f0998 : (var23.m1791() < 0 ? f8273 : C0084.m1871(var23.m1791()));
               float var53 = C1039.m2190(var48, 6.2F, false) + 20.0F;
               float var57 = var3 + var5 - var53;
               float var63 = var4 + var6 / 2.0F - 6.5F;
               C1039.m2876(var1, var57, var63, var53, 13.0F, this.m0264(4.5F), var41 ? C0067.m2644(var12, 64) : (var10 ? -14013904 : -14540249));
               C1039.m3243(var1, C0574.j, var57 + 5.0F, var63 + 3.0F, 7.0F, var41 ? var12 : -9803150);
               C1039.m0299(var1, var48, var57 + 15.0F, var63 + 6.5F, 6.2F, var41 ? var12 : -1, false);
               var9.add(new com_sakura_ROOT.screens.C0186(var3, var4, var5, var6, var7, var8, (var2x, var3x, var4x) -> {
                  this.m3337();
                  if (var4x == 1) {
                     var23.m1314(-1);
                     this.f3656 = null;
                  } else {
                     this.f3656 = this.f3656 == var23 ? null : var23;
                  }
               }));
            } else if (var2 instanceof C0085 var24) {
               boolean var42 = this.m0418(var24);
               float var49 = var4 + 3.0F;
               float var54 = 18.0F;
               boolean var58 = this.m2107(var3, var49, var5, var54, var7, var8);
               int var64 = var42 ? 1358912090 : (var58 ? -14013904 : -14540249);
               C1039.m2876(var1, var3, var49, var5, var54, this.m0264(6.0F), var64);
               if (var58 && !var42) {
                  C1039.m3055(var1, var3, var49, var5, var54, this.m0264(6.0F), 0.8F, C0067.m2644(var12, 112));
               }

               String var67 = var42 ? f4386 : var24.m1510();
               C1039.m0363(var1, var67, var3 + var5 / 2.0F, var49 + var54 / 2.0F, 6.6F, var42 ? -20304 : -1, !var42);
               var9.add(new com_sakura_ROOT.screens.C0186(var3, var49, var5, var54, var7, var8, (var2x, var3x, var4x) -> {
                  this.m3337();
                  if (var24.m0946()) {
                     Objects.requireNonNull(var24);
                     this.m2770(var24, var24::m3171);
                  } else {
                     var24.m3171();
                     if (var24 == this.f0453 || var24 == this.f5485) {
                        return;
                     }

                     this.m1606(var24.m1510().makeConcatWithConstants<invokedynamic>(var24.m1510()));
                  }

               }));
            }
         }
      }

   }

   private void m1417(class_332 var1, List var2, Predicate var3, Consumer var4, float var5, float var6, float var7, float var8, float var9, List var10, C0739 var11) {
      int var12 = this.m1352();
      float var13 = var5;
      float var14 = var6;

      for(String var16 : var2) {
         float var17 = m0488(var16);
         if (var13 > var5 && var13 + var17 > var5 + var7) {
            var13 = var5;
            var14 += 16.0F;
         }

         boolean var18 = var3.test(var16);
         boolean var19 = this.m2107(var13, var14, var17, 13.0F, var8, var9);
         C1039.m2876(var1, var13, var14, var17, 13.0F, this.m0264(4.5F), var18 ? C0067.m2644(var12, 52) : (var19 ? -14013904 : -14540249));
         if (var18) {
            C1039.m3055(var1, var13, var14, var17, 13.0F, this.m0264(4.5F), 0.8F, C0067.m2644(var12, 128));
         }

         C1039.m0363(var1, var16, var13 + var17 / 2.0F, var14 + 6.5F, 6.2F, var18 ? -1 : (var19 ? -1 : -5855570), false);
         var10.add(new com_sakura_ROOT.screens.C0186(var13, var14, var17, 13.0F, var8, var9, (var4x, var5x, var6x) -> {
            if (var6x == 1) {
               this.m3317(var11);
            } else {
               this.m3337();
               var4.accept(var16);
            }
         }));
         var13 += var17 + 3.0F;
      }

   }

   private float m1179(class_332 var1, String var2, float var3, float var4, boolean var5) {
      var2 = C1039.m2984(var2, 110.0F, 6.2F, false);
      float var6 = C1039.m2190(var2, 6.2F, false);
      float var7 = var6 + 20.0F;
      float var8 = var3 - var7;
      C1039.m2876(var1, var8, var4 - 6.5F, var7, 13.0F, this.m0264(4.5F), var5 ? -14013904 : -14540249);
      C1039.m0299(var1, var2, var8 + 6.0F, var4, 6.2F, -1, false);
      C1039.m3243(var1, C0574.l, var3 - 10.0F, var4 - 3.0F, 6.0F, -9803150);
      return var7;
   }

   private void m3348(class_332 var1) {
      float var2 = f2604 + 42.0F + 14.0F;
      float var3 = f5644 + 12.0F;
      float var4 = this.f1412 - 42.0F - 28.0F;
      C1039.m3188(var1, f2966, var2, var3, 10.5F, -1, true);
      C1039.m3188(var1, f7547, var2, var3 + 14.0F, 6.0F, -9803150, false);
      this.f3872.add(0, new com_sakura_ROOT.screens.C0186(f2604 + 42.0F, f5644, this.f1412 - 42.0F, 34.0F, -1.0E9F, 1.0E9F, this.m2815()));
      float var5 = var3 + 28.0F;
      float var6 = f5644 + this.f7435 - 8.0F;
      float var7 = 10.0F;
      boolean var8 = var4 > 330.0F;
      float var9 = var8 ? (var4 - var7) / 2.0F : var4;
      C0066 var10 = this.m1189();
      final C0844 var11 = (C0844)Events.m2115().m0009(C0844.class);
      C0714 var12 = (C0714)Events.m2115().m0009(C0714.class);
      final ArrayList var13 = new ArrayList(List.of(var10.f8262, var10.f0585));
      if (var10.f0809.m0707(f5286)) {
         var13.add(var10.f4926);
         var13.add(var10.f7321);
      }

      com_sakura_ROOT.screens.C0060 var14 = new com_sakura_ROOT.screens.C0060(f4397, C0574.k, new com_sakura_ROOT.screens.C0412() {
         public float m0264(float var1) {
            return (float)(C0239.this.m0511(var1) * 22 + 4) + C0239.this.m1065(var13, var1);
         }

         public void m2236(class_332 var1, float var2, float var3, float var4, float var5, float var6) {
            C0239.this.m1497(var1, var2, var3, var4, var5, var6);
            C0239.this.m1008(var1, var13, var2, var3 + (float)(C0239.this.m0511(var4) * 22) + 4.0F, var4, var5, var6, C0239.this.f3872);
         }
      });
      final List var15 = var11 != null ? var11.m2094() : List.of();
      com_sakura_ROOT.screens.C0060 var16 = new com_sakura_ROOT.screens.C0060(f2019, C0574.y, new com_sakura_ROOT.screens.C0412() {
         // $FF: synthetic field
         private static final String[] f0964;
         // $FF: synthetic field
         private static final String f0190;
         // $FF: synthetic field
         private static final String f6257;
         // $FF: synthetic field
         private static final String f0328;
         // $FF: synthetic field
         private static final String[] f3258 = C0285.m0741("JWDeNI4hFiRg+mJptdoSldOmHZ5Sp3TEHtxPVIBH2fBV8WI7cEjqwZGjILCibyXDZjD2zyq6h9kYrsMhjaetH9LJnEgYA1qs+lTrfgD/a4dGPsJ1RuDcbBPm2VZaJX0dqsEibQDenCMlfLqDqFvs7Q5edvkfOyhyL79i3xsRRE6C1Gu/7lv8UnVdF5awCNH2YR43y2TOY+285Ez3fv+uIFjHZW9Q2VNhWGGCemTIbWpNLe9fYdA5+A==");
         // $FF: synthetic field
         private static final String f1397;
         // $FF: synthetic field
         private static final String f1434;
         // $FF: synthetic field
         private static final String f3896;

         public float m0264(float var1) {
            return 34.0F + (var11 != null && var11.m1868() ? C0239.this.m1065(var15, var1) : 0.0F);
         }

         public void m2236(class_332 var1, float var2, float var3, float var4, float var5, float var6) {
            if (var11 != null) {
               byte var7 = 32;
               float var8 = var4 / (float)var7;

               for(int var9 = 0; var9 < var7; ++var9) {
                  int var10 = var11.m1868() ? C0819.m1759((float)var9 / (float)var7, 255) : C0067.m0449((float)var9 / (float)var7, 0.35F, 0.5F, 255);
                  int var11x = var11.m1868() ? C0819.m1759((float)(var9 + 1) / (float)var7, 255) : C0067.m0449((float)(var9 + 1) / (float)var7, 0.35F, 0.5F, 255);
                  C1039.m1211(var1, var2 + var8 * (float)var9, var3 + 1.0F, var8, 4.0F, 0.0F, var10, var11x);
               }

               float var12 = C0239.this.m1366(f0190, var11.m1868() ? 1.0F : 0.0F, 14.0F);
               boolean var13 = C0239.this.m2107(var2, var3 + 9.0F, var4, 22.0F, var5, var6);
               C1039.m0299(var1, f6257, var2, var3 + 16.0F, 6.8F, var13 ? -1 : -5855570, true);
               C1039.m0299(var1, f0328, var2, var3 + 26.0F, 5.6F, -9803150, false);
               C0239.this.m2236(var1, var2 + var4 - 22.0F, var3 + 15.0F, 22.0F, 12.0F, var12);
               C0239.this.f3872.add(new com_sakura_ROOT.screens.C0186(var2, var3 + 9.0F, var4, 22.0F, var5, var6, (var2x, var3x, var4x) -> {
                  C0239.this.m3337();
                  var11.m1853();
               }));
               if (var11.m1868()) {
                  C0239.this.m1008(var1, var15, var2, var3 + 34.0F, var4, var5, var6, C0239.this.f3872);
               }

            }
         }

         static {
            f1397 = f3258[0];
            f1434 = f3258[1];
            f3896 = f3258[2];
            f0964 = new String[]{f1397, f1434, f3896};
            f0190 = f0964[0];
            f6257 = f0964[1];
            f0328 = f0964[2];
         }
      });
      List var17 = List.of(var10.f5848, var10.f0979, var10.f8185, var10.f8360, var10.f7672, var10.f1116, var10.f5654, var10.f4649, var10.f2346, var10.f5529, var10.f5773);
      com_sakura_ROOT.screens.C0060 var18 = new com_sakura_ROOT.screens.C0060(f3869, C0574.e, this.m1711(var17));
      ArrayList var19 = new ArrayList();
      if (var12 != null) {
         var19.addAll(var12.m2094());
      }

      var19.add(this.f0453);
      var19.add(this.f5485);
      com_sakura_ROOT.screens.C0060 var20 = new com_sakura_ROOT.screens.C0060(f0155, C0574.x, this.m1711(var19));
      List var21 = var8 ? List.of(var14, var16) : List.of(var14, var16, var18, var20);
      List var22 = var8 ? List.of(var18, var20) : List.of();
      float var23 = this.m3009(var21, var9, var7);
      float var24 = this.m3009(var22, var9, var7);
      this.f5421.xekcngb4YhBGWJiBgGdN = var6 - var5;
      this.f5421.chAkoumzN6vr7Ei = Math.max(var23, var24);
      float var25 = this.f5421.m2568();
      C1039.m1758(var1, f2604 + 42.0F + 2.0F, var5, this.f1412 - 42.0F - 4.0F, var6 - var5);
      this.m1072(var1, var21, var2, var5 - var25, var9, var7, var5, var6);
      this.m1072(var1, var22, var2 + var9 + var7, var5 - var25, var9, var7, var5, var6);
      C1039.m1906(var1);
      this.m1756(var1, this.f5421, f2604 + this.f1412 - 5.0F, var5, var6 - var5);
   }

   private com_sakura_ROOT.screens.C0412 m1711(final List var1) {
      return new com_sakura_ROOT.screens.C0412() {
         public float m0264(float var1x) {
            return C0239.this.m1065(var1, var1x);
         }

         public void m2236(class_332 var1x, float var2, float var3, float var4, float var5, float var6) {
            C0239.this.m1008(var1x, var1, var2, var3, var4, var5, var6, C0239.this.f3872);
         }
      };
   }

   private float m1914(com_sakura_ROOT.screens.C0060 var1, float var2) {
      return 28.0F + var1.m1643().m0264(var2 - 20.0F) + 8.0F;
   }

   private float m3009(List var1, float var2, float var3) {
      float var4 = 0.0F;

      for(com_sakura_ROOT.screens.C0060 var6 : var1) {
         var4 += this.m1914(var6, var2) + var3;
      }

      return Math.max(0.0F, var4 - var3);
   }

   private void m1072(class_332 var1, List var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var9 = var4;

      for(com_sakura_ROOT.screens.C0060 var11 : var2) {
         float var12 = this.m1914(var11, var5);
         if (var9 + var12 > var7 && var9 < var8) {
            C1039.m2876(var1, var3, var9, var5, var12, this.m0264(10.0F), C0067.m2644(-15066594, this.h()));
            C1039.m3055(var1, var3, var9, var5, var12, this.m0264(10.0F), 0.8F, 285212671);
            C1039.m3243(var1, var11.m0531(), var3 + 10.0F, var9 + 10.0F, 8.0F, this.m1352());
            C1039.m3188(var1, var11.m2433(), var3 + 23.0F, var9 + 9.5F, 7.6F, -1, true);
            var11.m1643().m2236(var1, var3 + 10.0F, var9 + 26.0F, var5 - 20.0F, var7, var8);
         }

         var9 += var12 + var6;
      }

   }

   private int m0511(float var1) {
      int var2 = Math.max(1, (int)((var1 + 5.0F) / 31.0F));
      return (C0692.f2574.size() + 1 + var2 - 1) / var2;
   }

   private void m1497(class_332 var1, float var2, float var3, float var4, float var5, float var6) {
      int var7 = Math.max(1, (int)((var4 + 5.0F) / 31.0F));
      float var8 = (var4 - (float)((var7 - 1) * 5)) / (float)var7;
      ArrayList var9 = new ArrayList();

      for(C0335 var11 : C0692.f2574) {
         var9.add(var11.m2433());
      }

      var9.add(f5286);

      for(int var18 = 0; var18 < var9.size(); ++var18) {
         String var19 = (String)var9.get(var18);
         float var12 = var2 + (float)(var18 % var7) * (var8 + 5.0F);
         float var13 = var3 + (float)(var18 / var7 * 22);
         int var14;
         int var15;
         if (var18 < C0692.f2574.size()) {
            var14 = ((C0335)C0692.f2574.get(var18)).m0222();
            var15 = ((C0335)C0692.f2574.get(var18)).m2937();
         } else {
            var14 = (Integer)this.m1189().f4926.m1445();
            var15 = (Integer)this.m1189().f7321.m1445();
         }

         boolean var16 = this.m1189().f0809.m0707(var19);
         boolean var17 = this.m2107(var12, var13, var8, 17.0F, var5, var6);
         if (var16) {
            C1039.m3055(var1, var12 - 1.5F, var13 - 1.5F, var8 + 3.0F, 20.0F, this.m0264(6.5F), 1.2F, -1);
         }

         C1039.m1211(var1, var12, var13, var8, 17.0F, this.m0264(5.0F), var14, var15);
         if (var18 == C0692.f2574.size()) {
            C1039.m3243(var1, C0574.p, var12 + var8 / 2.0F - 3.5F, var13 + 5.0F, 7.0F, -520093697);
         }

         if (var17) {
            this.m3027(var19, var12 + var8 / 2.0F, var13 - 9.0F);
         }

         this.f3872.add(new com_sakura_ROOT.screens.C0186(var12, var13, var8, 17.0F, var5, var6, (var2x, var3x, var4x) -> {
            this.m3337();
            this.m1189().f0809.m1314(var19);
         }));
      }

   }

   private void m2364(class_332 var1) {
      float var2 = f2604 + this.f1412 - 11.0F;
      float var3 = f5644 + this.f7435 - 11.0F;
      boolean var4 = this.m2541(var2 - 3.0F, var3 - 3.0F, 14.0F, 14.0F);
      int var5 = var4 ? -5855570 : 1090519039;

      for(int var6 = 0; var6 < 3; ++var6) {
         for(int var7 = 0; var7 <= var6; ++var7) {
            C1039.m1461(var1, var2 + 6.0F - (float)(var7 * 3), var3 + 6.0F - (float)((var6 - var7) * 3), 0.8F, var5);
         }
      }

      this.f3872.add(new com_sakura_ROOT.screens.C0186(var2 - 3.0F, var3 - 3.0F, 14.0F, 14.0F, -1.0E9F, 1.0E9F, (var1x, var2x, var3x) -> {
         if (var3x == 1) {
            f2303 = 520.0F;
            f7516 = 330.0F;
            Events.m2000();
         } else {
            float var4 = f2604 + this.f1412 - var1x;
            float var5 = f5644 + this.f7435 - var2x;
            this.f8265 = (var3, var4x) -> {
               f2303 = Math.max(430.0F, Math.min(this.f2221 - f2604 - 4.0F, var3 + var4 - f2604));
               f7516 = Math.max(298.0F, Math.min(this.f2020 - f5644 - 4.0F, var4x + var5 - f5644));
               Events.m2000();
            };
         }
      }));
      if (var4) {
         this.m3027(f2667, var2 + 14.0F, var3 + 4.0F);
      }

   }

   private void m2249(class_332 var1) {
      if (this.f6955 != null) {
         double var2 = this.f4776 - C0705.m1166();
         if (var2 <= (double)0.0F) {
            this.f6955 = null;
         } else {
            float var4 = (float)Math.min((double)1.0F, var2 / 0.3);
            C1039.m2397(var4);
            float var5 = C1039.m2190(this.f6955, 6.4F, false) + 24.0F;
            float var6 = f2604 + this.f1412 / 2.0F - var5 / 2.0F;
            float var7 = f5644 + this.f7435 - 30.0F;
            C1039.m0323(var1, var6, var7 + 2.0F, var5, 18.0F, this.m0264(7.0F), 10.0F, Integer.MIN_VALUE);
            C1039.m2876(var1, var6, var7, var5, 18.0F, this.m0264(7.0F), -15198181);
            C1039.m3055(var1, var6, var7, var5, 18.0F, this.m0264(7.0F), 0.8F, C0067.m2644(this.m1352(), 128));
            C1039.m3243(var1, C0574.m, var6 + 7.0F, var7 + 5.5F, 7.0F, this.m1352());
            C1039.m0299(var1, this.f6955, var6 + 18.0F, var7 + 9.0F, 6.4F, -1, false);
            C1039.m0792();
         }
      }
   }

   private void m2800(class_332 var1) {
      if (this.f7011 != null) {
         float var2 = C1039.m2190(this.f7011, 6.2F, false) + 12.0F;
         float var3 = Math.min(this.f6234, this.f2221 - var2 - 4.0F);
         C1039.m0323(var1, var3, this.f4595 - 7.0F, var2, 15.0F, this.m0264(5.0F), 8.0F, 1879048192);
         C1039.m2876(var1, var3, this.f4595 - 7.5F, var2, 15.0F, this.m0264(5.0F), -15198181);
         C1039.m3055(var1, var3, this.f4595 - 7.5F, var2, 15.0F, this.m0264(5.0F), 0.8F, 587202559);
         C1039.m0299(var1, this.f7011, var3 + 6.0F, this.f4595, 6.2F, -1, false);
      }
   }

   private float[] m2966(float var1, float var2, float var3, float var4) {
      float var5 = 4.0F;
      float var6 = Math.max(this.f1885 + var5, Math.min(var1, this.f2221 - var3 - var5));
      float var7 = Math.max(this.f5557 + var5, Math.min(var2, this.f2020 - var4 - var5));
      return new float[]{var6, var7};
   }

   private float[] m0869(float var1, float var2, float var3, float var4, float var5) {
      float var6 = var2 + 14.0F;
      if (var6 + var4 > this.f2221 - 4.0F) {
         var6 = var1 - var4 - 14.0F;
      }

      return this.m2966(var6, var3 - 6.0F, var4, var5);
   }

   private void m0032(class_332 var1, com_sakura_ROOT.screens.C0049 var2, float var3) {
      C1039.m0323(var1, var2.neVcMxRDyBp4GpDxaTXJSGNP, var2.Gr54tWZ2NZbdxc + 4.0F, var2.uCvSxKeuDJSnSyjHGKEQ, var2.syfiYHHnosmbQiShDeNWEZj6, var3, 16.0F, -1610612736);
      C1039.m2876(var1, var2.neVcMxRDyBp4GpDxaTXJSGNP, var2.Gr54tWZ2NZbdxc, var2.uCvSxKeuDJSnSyjHGKEQ, var2.syfiYHHnosmbQiShDeNWEZj6, var3, -15198181);
      C1039.m3055(var1, var2.neVcMxRDyBp4GpDxaTXJSGNP, var2.Gr54tWZ2NZbdxc, var2.uCvSxKeuDJSnSyjHGKEQ, var2.syfiYHHnosmbQiShDeNWEZj6, var3, 0.8F, 587202559);
   }

   private void m1586(final float var1, final float var2, final float var3, final List var4, final Predicate var5, final Consumer var6) {
      final float var7 = var3;

      for(String var9 : var4) {
         var7 = Math.max(var7, C1039.m2190(var9, 6.6F, false) + 28.0F);
      }

      final float var10 = (float)var4.size() * 15.0F + 6.0F;
      this.f2539 = new com_sakura_ROOT.screens.C0049() {
         void m1906(class_332 var1x) {
            float[] var2x = C0239.this.m2966(var1 + var3 - var7, var2 + 2.0F, var7, var10);
            this.m2566(var2x[0], var2x[1], var7, var10);
            C0239.this.m0032(var1x, this, C0239.this.m0264(7.0F));
            float var3x = this.Gr54tWZ2NZbdxc + 3.0F;
            int var4x = C0239.this.m1352();

            for(String var6x : var4) {
               boolean var7x = var5.test(var6x);
               boolean var8 = C1039.m1681((double)C0239.this.f5747, (double)C0239.this.f6661, this.neVcMxRDyBp4GpDxaTXJSGNP + 3.0F, var3x, this.uCvSxKeuDJSnSyjHGKEQ - 6.0F, 15.0F);
               if (var8) {
                  C1039.m2876(var1x, this.neVcMxRDyBp4GpDxaTXJSGNP + 3.0F, var3x, this.uCvSxKeuDJSnSyjHGKEQ - 6.0F, 15.0F, C0239.this.m0264(5.0F), -14013904);
               }

               if (var7x) {
                  C1039.m3243(var1x, C0574.m, this.neVcMxRDyBp4GpDxaTXJSGNP + 8.0F, var3x + 7.5F - 3.5F, 7.0F, var4x);
               }

               C1039.m0299(var1x, var6x, this.neVcMxRDyBp4GpDxaTXJSGNP + 20.0F, var3x + 7.5F, 6.6F, var7x ? -1 : -5855570, var7x);
               this.f1973.add(new com_sakura_ROOT.screens.C0186(this.neVcMxRDyBp4GpDxaTXJSGNP + 3.0F, var3x, this.uCvSxKeuDJSnSyjHGKEQ - 6.0F, 15.0F, -1.0E9F, 1.0E9F, (var3xx, var4xx, var5x) -> {
                  C0239.this.m3337();
                  var6.accept(var6x);
               }));
               var3x += 15.0F;
            }

         }
      };
   }

   private void m0978(final C0702 var1, final float var2, final float var3, final float var4) {
      final float[] var5 = C0067.m0801((Integer)var1.m1445());
      final float[] var6 = new float[]{(float)C0067.m1130((Integer)var1.m1445()) / 255.0F};
      this.f2539 = new com_sakura_ROOT.screens.C0049() {
         // $FF: synthetic field
         private static final String[] f6359;
         // $FF: synthetic field
         private static final String f1572;
         // $FF: synthetic field
         private static final String f3755;
         // $FF: synthetic field
         private static final String f2669;
         // $FF: synthetic field
         private static final String f2482;
         // $FF: synthetic field
         private static final String[] f6329 = C0533.m3229("2pqNDbXLr9R5ruJG/MrxdqYieRW/uhUTWv4Iui8cHoTcHD7ZfvEOMp0QNhiyxT8utXIbjXPbUUqFZoJLhuN+k+X4KjEFNKdAd9/w8mAlD5zlvLMtWyEnf7fVSKw97pt8XFgma2mYcIOWw47AMEcMxh2VVL86/xxU0oypxppZQjUt7TerNyjgaw==");
         // $FF: synthetic field
         private static final String f3415;
         // $FF: synthetic field
         private static final String f1732;
         // $FF: synthetic field
         private static final String f3356;
         // $FF: synthetic field
         private static final String f5067;

         void m1906(class_332 var1x) {
            float[] var2x = C0239.this.m0869(var2, var3, var4, 156.0F, 170.0F);
            this.m2566(var2x[0], var2x[1], 156.0F, 170.0F);
            C0239.this.m0032(var1x, this, C0239.this.m0264(9.0F));
            C1039.m3188(var1x, var1.m1510(), this.neVcMxRDyBp4GpDxaTXJSGNP + 10.0F, this.Gr54tWZ2NZbdxc + 7.0F, 7.0F, -1, true);
            float var3x = this.neVcMxRDyBp4GpDxaTXJSGNP + 10.0F;
            float var4x = this.Gr54tWZ2NZbdxc + 20.0F;
            float var5x = 120.0F;
            float var6x = 70.0F;
            int var7 = C0067.m0449(var5[0], 1.0F, 1.0F, 255);
            C1039.m1211(var1x, var3x, var4x, var5x, var6x, 4.0F, -1, var7);
            C1039.m2916(var1x, var3x, var4x, var5x, var6x, 4.0F, 0, -16777216);
            float var8 = var3x + var5x * var5[1];
            float var9 = var4x + var6x * (1.0F - var5[2]);
            C1039.m1461(var1x, var8, var9, 3.5F, -1);
            C1039.m1461(var1x, var8, var9, 2.3F, C0067.m0449(var5[0], var5[1], var5[2], 255));
            this.f1973.add(new com_sakura_ROOT.screens.C0186(var3x, var4x, var5x, var6x, -1.0E9F, 1.0E9F, (var8x, var9x, var10x) -> {
               com_sakura_ROOT.screens.C0364 var11 = (var7, var8) -> {
                  var5[1] = C0138.m3138((var7 - var3x) / var5x);
                  var5[2] = 1.0F - C0138.m3138((var8 - var4x) / var6x);
                  C0239.m0845(var1, var5, var6[0]);
               };
               var11.m0059(var8x, var9x);
               C0239.this.f8265 = var11;
            }));
            float var10 = var3x + var5x + 6.0F;
            float var11 = 10.0F;
            byte var12 = 6;

            for(int var13 = 0; var13 < var12; ++var13) {
               int var14 = C0067.m0449((float)var13 / (float)var12, 1.0F, 1.0F, 255);
               int var15 = C0067.m0449((float)(var13 + 1) / (float)var12, 1.0F, 1.0F, 255);
               C1039.m2916(var1x, var10, var4x + var6x * (float)var13 / (float)var12, var11, var6x / (float)var12 + 0.5F, var13 != 0 && var13 != var12 - 1 ? 0.0F : 3.0F, var14, var15);
            }

            float var22 = var4x + var6x * var5[0];
            C1039.m2876(var1x, var10 - 1.0F, var22 - 1.5F, var11 + 2.0F, 3.0F, 1.5F, -1);
            this.f1973.add(new com_sakura_ROOT.screens.C0186(var10 - 2.0F, var4x, var11 + 4.0F, var6x, -1.0E9F, 1.0E9F, (var6xx, var7x, var8x) -> {
               com_sakura_ROOT.screens.C0364 var9 = (var5x, var6xxx) -> {
                  var5[0] = C0138.m3138((var6xxx - var4x) / var6x) * 0.999F;
                  C0239.m0845(var1, var5, var6[0]);
               };
               var9.m0059(var6xx, var7x);
               C0239.this.f8265 = var9;
            }));
            float var23 = var4x + var6x + 7.0F;
            float var24 = var5x + 16.0F;
            int var16 = C0067.m0449(var5[0], var5[1], var5[2], 255);
            C1039.m1211(var1x, var3x, var23, var24, 7.0F, 3.5F, C0067.m2644(var16, 20), var16);
            C1039.m1461(var1x, var3x + var24 * var6[0], var23 + 3.5F, 3.5F, -1);
            this.f1973.add(new com_sakura_ROOT.screens.C0186(var3x, var23 - 2.0F, var24, 11.0F, -1.0E9F, 1.0E9F, (var6xx, var7x, var8x) -> {
               com_sakura_ROOT.screens.C0364 var9 = (var5x, var6x) -> {
                  var6[0] = C0138.m3138((var5x - var3x) / var24);
                  C0239.m0845(var1, var5, var6[0]);
               };
               var9.m0059(var6xx, var7x);
               C0239.this.f8265 = var9;
            }));
            float var17 = var23 + 13.0F;
            float var18 = (var24 - (float)((C0239.f3945.length - 1) * 3)) / (float)C0239.f3945.length;

            for(int var19 = 0; var19 < C0239.f3945.length; ++var19) {
               int var20 = C0239.f3945[var19];
               float var21 = var3x + (float)var19 * (var18 + 3.0F);
               C1039.m2876(var1x, var21, var17, var18, var18, var18 / 2.0F, var20);
               this.f1973.add(new com_sakura_ROOT.screens.C0186(var21, var17, var18, var18, -1.0E9F, 1.0E9F, (var5xx, var6xx, var7x) -> {
                  C0239.this.m3337();
                  float[] var8 = C0067.m0801(var20);
                  var5[0] = var8[0];
                  var5[1] = var8[1];
                  var5[2] = var8[2];
                  C0239.m0845(var1, var5, var6[0]);
               }));
            }

            float var25 = var17 + var18 + 6.0F;
            C0239 var10000 = C0239.this;
            int var10001 = System.identityHashCode(var1);
            float var26 = var10000.m1366(var10001.makeConcatWithConstants<invokedynamic>(var10001), var1.m0946() ? 1.0F : 0.0F, 14.0F);
            C1039.m0299(var1x, f3755, var3x, var25 + 6.0F, 6.4F, -5855570, false);
            C0239.this.m2236(var1x, var3x + var24 - 18.0F, var25 + 1.0F, 18.0F, 10.0F, var26);
            this.f1973.add(new com_sakura_ROOT.screens.C0186(var3x, var25, var24, 12.0F, -1.0E9F, 1.0E9F, (var2xx, var3xx, var4xx) -> {
               C0239.this.m3337();
               var1.m0712(!var1.m0946());
            }));
            String var27 = String.format(Locale.ROOT, f2669, (Integer)var1.m1445() & 16777215);
            C1039.m0299(var1x, var27, var3x, var25 + 19.0F, 6.0F, -9803150, false);
            if (C0819.m0946()) {
               C1039.ksbgSHwzHREtLRaYAKGYF(var1x, f2482, var3x + var24, var25 + 19.0F, 5.6F, -9803150, false);
            }

         }

         static {
            f3415 = f6329[0];
            f1732 = f6329[1];
            f3356 = f6329[2];
            f5067 = f6329[3];
            f6359 = new String[]{f3415, f1732, f3356, f5067};
            f1572 = f6359[0];
            f3755 = f6359[1];
            f2669 = f6359[2];
            f2482 = f6359[3];
         }

         // $FF: synthetic method
         private static CallSite m1941(MethodHandles.Lookup var0, String var1x, MethodType var2x, int var3x, Object... var4x) throws StringConcatException {
            return var0 + var1x + var2x + f6359[var3x] + var4x;
         }
      };
   }

   private static void m0845(C0702 var0, float[] var1, float var2) {
      var0.m0712(false);
      var0.m1314(C0067.m0449(var1[0], var1[1], var1[2], Math.round(var2 * 255.0F)));
   }

   private float m1640(double var1) {
      return (float)((var1 - (double)this.field_22789 / (double)2.0F) / (double)this.f8062 + (double)this.field_22789 / (double)2.0F);
   }

   private float m3013(double var1) {
      return (float)((var1 - (double)this.field_22790 / (double)2.0F) / (double)this.f8062 + (double)this.field_22790 / (double)2.0F);
   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      float var3 = this.m1640(var1.comp_4798());
      float var4 = this.m3013(var1.comp_4799());
      int var5 = var1.method_74245();
      if (this.f3656 != null) {
         if (var5 == 1) {
            this.f3656.m1314(-1);
         }

         this.f3656 = null;
         return true;
      } else if (this.f4415 != null) {
         if (var5 == 1) {
            this.f4415.m0908(-1);
         }

         this.f4415 = null;
         return true;
      } else if (this.f2539 != null) {
         if (this.f2539.m2180(var3, var4)) {
            for(int var8 = this.f2539.f1973.size() - 1; var8 >= 0; --var8) {
               com_sakura_ROOT.screens.C0186 var9 = (com_sakura_ROOT.screens.C0186)this.f2539.f1973.get(var8);
               if (var9.m2180(var3, var4)) {
                  var9.m2815().m3247(var3, var4, var5);
                  return true;
               }
            }

            return true;
         } else {
            this.f2539 = this.f2539.f2813;
            return true;
         }
      } else {
         this.f0944 = false;

         for(int var6 = this.f3872.size() - 1; var6 >= 0; --var6) {
            com_sakura_ROOT.screens.C0186 var7 = (com_sakura_ROOT.screens.C0186)this.f3872.get(var6);
            if (var7.m2180(var3, var4)) {
               var7.m2815().m3247(var3, var4, var5);
               return true;
            }
         }

         return super.method_25402(var1, var2);
      }
   }

   public boolean method_25403(class_11909 var1, double var2, double var4) {
      if (this.f8265 != null) {
         this.f8265.m0059(this.m1640(var1.comp_4798()), this.m3013(var1.comp_4799()));
         return true;
      } else {
         return super.method_25403(var1, var2, var4);
      }
   }

   public boolean method_25406(class_11909 var1) {
      this.f8265 = null;
      return super.method_25406(var1);
   }

   public boolean method_25401(double var1, double var3, double var5, double var7) {
      if (this.f2539 != null) {
         return true;
      } else {
         float var9 = this.m1640(var1);
         float var10 = (float)var7 * 30.0F;
         if (f7069 == com_sakura_ROOT.screens.C0479.d && this.f8355.isEmpty()) {
            com_sakura_ROOT.screens.C0272 var12 = this.f5421;
            var12.CKFUueeG2t6ym3Uyy -= var10;
         } else if (var9 < f2604 + 42.0F + this.m1119()) {
            com_sakura_ROOT.screens.C0272 var10000 = this.f2399;
            var10000.CKFUueeG2t6ym3Uyy -= var10;
         } else {
            com_sakura_ROOT.screens.C0272 var11 = this.f3233;
            var11.CKFUueeG2t6ym3Uyy -= var10;
         }

         return true;
      }
   }

   private boolean m1544(int var1) {
      if (f7069 == com_sakura_ROOT.screens.C0479.d && this.f8355.isEmpty()) {
         return false;
      } else {
         List var2 = this.m0761();
         if (var2.isEmpty()) {
            return false;
         } else {
            C0985 var3 = this.m1139(var2);
            int var4 = Math.max(0, var2.indexOf(var3));
            if (var1 != 264 && var1 != 265) {
               if ((var1 == 257 || var1 == 32) && var3 != null && var3.m2510()) {
                  this.m3337();
                  var3.m1853();
                  return true;
               } else {
                  return false;
               }
            } else {
               var4 = Math.floorMod(var4 + (var1 == 264 ? 1 : -1), var2.size());
               this.m2777((C0985)var2.get(var4));
               this.f2399.m1538((float)var4 * 22.0F, (float)(var4 + 1) * 22.0F);
               return true;
            }
         }
      }
   }

   public boolean method_25404(class_11908 var1) {
      int var2 = var1.comp_4795();
      if (this.f3656 != null) {
         this.f3656.m1314(var2 != 256 && var2 != 259 && var2 != 261 ? var2 : -1);
         this.f3656 = null;
         return true;
      } else if (this.f4415 != null) {
         if (var2 != 256 && var2 != 259 && var2 != 261) {
            this.f4415.m0908(var2);
         } else {
            this.f4415.m0908(-1);
         }

         this.f4415 = null;
         return true;
      } else {
         if (this.f0944) {
            if (var2 == 259) {
               if (!this.f8355.isEmpty()) {
                  this.f8355 = var1.method_74240() ? f3691 : this.f8355.substring(0, this.f8355.length() - 1);
                  this.f2399.m3171();
               }

               return true;
            }

            if (var2 == 256) {
               this.f0944 = false;
               this.f8355 = f3691;
               return true;
            }

            if (var2 == 257) {
               this.f0944 = false;
               return true;
            }

            if (var2 == 264 || var2 == 265) {
               return this.m1544(var2);
            }
         } else if (this.f2539 == null && this.m1544(var2)) {
            return true;
         }

         if (var2 == 70 && var1.method_74240()) {
            this.f0944 = true;
            return true;
         } else {
            int var3 = this.m1189().m1025() < 0 ? 344 : this.m1189().m1025();
            if (var2 == var3 && !this.f0944) {
               this.method_25419();
               return true;
            } else {
               return super.method_25404(var1);
            }
         }
      }
   }

   public boolean method_25400(class_11905 var1) {
      if (this.f4415 == null && this.f3656 == null && this.f2539 == null && var1.method_74227()) {
         String var2 = var1.method_74226();
         if (!this.f0944 && var2.isBlank()) {
            return false;
         } else {
            this.f0944 = true;
            if (this.f8355.length() < 32) {
               this.f8355 = this.f8355 + var2;
               this.f2399.m3171();
            }

            return true;
         }
      } else {
         return false;
      }
   }

   static {
      f3932 = f6697[0];
      f3248 = f6697[1];
      f5168 = f6697[2];
      f1783 = f6697[3];
      f1078 = f6697[4];
      f6832 = f6697[5];
      f2506 = f6697[6];
      f3463 = f6697[7];
      f4363 = f6697[8];
      f4884 = f6697[9];
      f7170 = f6697[10];
      f7280 = f6697[11];
      f5680 = f6697[12];
      BBmeubosqYyateawQpg = f6697[13];
      f1377 = f6697[14];
      f1564 = f6697[15];
      f1144 = f6697[16];
      f2517 = f6697[17];
      rnigthgpTEZptog = f6697[18];
      f1379 = f6697[19];
      f6528 = f6697[20];
      f8411 = f6697[21];
      f0200 = f6697[22];
      f7389 = f6697[23];
      f0315 = f6697[24];
      f2721 = f6697[25];
      f8372 = f6697[26];
      f5174 = f6697[27];
      f4058 = f6697[28];
      f5731 = f6697[29];
      f7133 = f6697[30];
      f0884 = f6697[31];
      f5804 = f6697[32];
      f0347 = f6697[33];
      f2719 = f6697[34];
      f1874 = f6697[35];
      f5264 = f6697[36];
      f8246 = f6697[37];
      f7565 = f6697[38];
      f0542 = f6697[39];
      f4685 = f6697[40];
      f7263 = f6697[41];
      f2938 = f6697[42];
      f1362 = f6697[43];
      f3718 = f6697[44];
      f1306 = f6697[45];
      f8205 = f6697[46];
      f6016 = f6697[47];
      f4882 = f6697[48];
      f2214 = f6697[49];
      f8040 = f6697[50];
      f1881 = f6697[51];
      CTHWautiqtuRtLFv = f6697[52];
      f2594 = new String[]{f3932, f3248, f5168, f1783, f1078, f6832, f2506, f3463, f4363, f4884, f7170, f7280, f5680, BBmeubosqYyateawQpg, f1377, f1564, f1144, f2517, rnigthgpTEZptog, f1379, f6528, f8411, f0200, f7389, f0315, f2721, f8372, f5174, f4058, f5731, f7133, f0884, f5804, f0347, f2719, f1874, f5264, f8246, f7565, f0542, f4685, f7263, f2938, f1362, f3718, f1306, f8205, f6016, f4882, f2214, f8040, f1881, CTHWautiqtuRtLFv};
      f5963 = f2594[0];
      f0135 = f2594[1];
      f8168 = f2594[2];
      f0024 = f2594[3];
      f1653 = f2594[4];
      f3102 = f2594[5];
      f5969 = f2594[6];
      f3691 = f2594[7];
      f2663 = f2594[8];
      f7429 = f2594[9];
      f4853 = f2594[10];
      f3368 = f2594[11];
      f4322 = f2594[12];
      f2966 = f2594[13];
      f1244 = f2594[14];
      f3013 = f2594[15];
      f3642 = f2594[16];
      f2345 = f2594[17];
      f6972 = f2594[18];
      f7932 = f2594[19];
      f7419 = f2594[20];
      f7173 = f2594[21];
      f2640 = f2594[22];
      f7705 = f2594[23];
      f3666 = f2594[24];
      f0367 = f2594[25];
      f7026 = f2594[26];
      f0544 = f2594[27];
      f4250 = f2594[28];
      f4453 = f2594[29];
      f0562 = f2594[30];
      f7797 = f2594[31];
      f4554 = f2594[32];
      f0998 = f2594[33];
      f7396 = f2594[34];
      f5204 = f2594[35];
      f6112 = f2594[36];
      f7585 = f2594[37];
      f3004 = f2594[38];
      f5161 = f2594[39];
      f2641 = f2594[40];
      f2019 = f2594[41];
      f4397 = f2594[42];
      f8273 = f2594[43];
      f4386 = f2594[44];
      f7547 = f2594[45];
      f5286 = f2594[46];
      f3869 = f2594[47];
      f0155 = f2594[48];
      f2667 = f2594[49];
      f7432 = f2594[50];
      f6156 = f2594[51];
      f8043 = f2594[52];
      f2604 = Float.NaN;
      f5644 = Float.NaN;
      f2303 = 520.0F;
      f7516 = 330.0F;
      f7069 = com_sakura_ROOT.screens.C0479.a;
      f7209 = C0418.a;
      f7686 = new HashMap();
      f3107 = new HashSet();
      f3945 = new int[]{-1, -42386, -26052, -8090, -8519768, -9443329, -9798401, -5010689, -29992};
   }

   // $FF: synthetic method
   private static CallSite m0322(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f2594[var3] + var4;
   }
}
