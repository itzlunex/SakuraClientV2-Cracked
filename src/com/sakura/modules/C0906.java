package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.worldutil.C0819;
import com.sakura.internal.C0145;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.util.C1046;
import com.sakura.events.Events;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1304;
import net.minecraft.class_1657;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_3532;

public class C0906 extends C0162 {
   private final C1004 f8453;
   private final C1046 f7702;
   private final C0918 f5653;
   private final C0918 f2841;
   private final C0918 f0017;
   private final C1004 f6680;
   private final C0918 f6092;
   private final C0918 f2908;
   private final C0918 f3035;
   private final C0918 f8312;
   private final C1046 f5305;
   private final C1004 f5343;
   private final C0918 f7270;
   private final C0918 f1253;
   private final C0365 f1880;
   private final C0365 f3401;
   private final C0918 f0420;
   private final C0365 f0467;
   private final C0365 f7140;
   private final C0365 f0370;
   private final C0365 f2882;
   private final C1046 f8209;
   private final C1004 f2666;
   private final C0702 f4255;
   private final C0702 f8402;
   private final C1004 f8370;
   private final C0918 f1971;
   private final C0365 f7983;
   private final C0365 f5243;
   private final C0365 f4800;
   private final C0365 f6819;
   private final C1046 f1171;
   private final C1004 f5889;
   private final C0918 f2760;
   private final C0365 f1555;
   private final C0365 f2428;
   private final C0918 f4396;
   private final C0365 f2376;
   private final C0365 f7351;
   private final C0365 f7197;
   private final Map f0098;
   private final List f2782;
   private final Random f6468;
   private int[] f2986;
   private float f5394;
   private String f1943;
   private float f0033;
   // $FF: synthetic field
   private static final String[] f3092;
   // $FF: synthetic field
   private static final String f4079;
   // $FF: synthetic field
   private static final String f1028;
   // $FF: synthetic field
   private static final String f0236;
   // $FF: synthetic field
   private static final String f1214;
   // $FF: synthetic field
   private static final String f7214;
   // $FF: synthetic field
   private static final String f7722;
   // $FF: synthetic field
   private static final String f2638;
   // $FF: synthetic field
   private static final String f5456;
   // $FF: synthetic field
   private static final String f0282;
   // $FF: synthetic field
   private static final String f7941;
   // $FF: synthetic field
   private static final String f3989;
   // $FF: synthetic field
   private static final String f3438;
   // $FF: synthetic field
   private static final String f1043;
   // $FF: synthetic field
   private static final String f4919;
   // $FF: synthetic field
   private static final String f4574;
   // $FF: synthetic field
   private static final String f5834;
   // $FF: synthetic field
   private static final String f8250;
   // $FF: synthetic field
   private static final String f7556;
   // $FF: synthetic field
   private static final String f6503;
   // $FF: synthetic field
   private static final String f1915;
   // $FF: synthetic field
   private static final String f7253;
   // $FF: synthetic field
   private static final String f7814;
   // $FF: synthetic field
   private static final String f3211;
   // $FF: synthetic field
   private static final String f3807;
   // $FF: synthetic field
   private static final String f3765;
   // $FF: synthetic field
   private static final String f2775;
   // $FF: synthetic field
   private static final String f6475;
   // $FF: synthetic field
   private static final String f2091;
   // $FF: synthetic field
   private static final String KuyBMLYPpoRbxfgBLKyv;
   // $FF: synthetic field
   private static final String f1975;
   // $FF: synthetic field
   private static final String f4560;
   // $FF: synthetic field
   private static final String f1697;
   // $FF: synthetic field
   private static final String f6017;
   // $FF: synthetic field
   private static final String f6265;
   // $FF: synthetic field
   private static final String f7815;
   // $FF: synthetic field
   private static final String f5032;
   // $FF: synthetic field
   private static final String f7472;
   // $FF: synthetic field
   private static final String f6325;
   // $FF: synthetic field
   private static final String f1228;
   // $FF: synthetic field
   private static final String f1366;
   // $FF: synthetic field
   private static final String f1866;
   // $FF: synthetic field
   private static final String f5597;
   // $FF: synthetic field
   private static final String f3411;
   // $FF: synthetic field
   private static final String f3400;
   // $FF: synthetic field
   private static final String f8278;
   // $FF: synthetic field
   private static final String f6815;
   // $FF: synthetic field
   private static final String f8099;
   // $FF: synthetic field
   private static final String vZEXpcsPiggbi;
   // $FF: synthetic field
   private static final String f4763;
   // $FF: synthetic field
   private static final String f5755;
   // $FF: synthetic field
   private static final String f5359;
   // $FF: synthetic field
   private static final String f6310;
   // $FF: synthetic field
   private static final String f2526;
   // $FF: synthetic field
   private static final String f6138;
   // $FF: synthetic field
   private static final String f1717;
   // $FF: synthetic field
   private static final String f0491;
   // $FF: synthetic field
   private static final String f6854;
   // $FF: synthetic field
   private static final String f2373;
   // $FF: synthetic field
   private static final String f6511;
   // $FF: synthetic field
   private static final String f1275;
   // $FF: synthetic field
   private static final String f0695;
   // $FF: synthetic field
   private static final String f6872;
   // $FF: synthetic field
   private static final String f6683;
   // $FF: synthetic field
   private static final String f4055;
   // $FF: synthetic field
   private static final String f2892;
   // $FF: synthetic field
   private static final String f3911;
   // $FF: synthetic field
   private static final String f3727;
   // $FF: synthetic field
   private static final String f0105;
   // $FF: synthetic field
   private static final String f3998;
   // $FF: synthetic field
   private static final String f3788;
   // $FF: synthetic field
   private static final String f5996;
   // $FF: synthetic field
   private static final String f2066;
   // $FF: synthetic field
   private static final String f3492;
   // $FF: synthetic field
   private static final int f2948 = 1551280232;
   // $FF: synthetic field
   private static final int f5288 = -1335069885;
   // $FF: synthetic field
   private static final int f5720 = 753805076;
   // $FF: synthetic field
   private static final String[] f8269 = new String[]{"Wings", "Wings with nine styles, flapping physics, folding, banking and effects", "Style", "Angel", "Demon", "Dragon", "Fairy", "Butterfly", "Phoenix", "Energy", "Crystal", "Mech", "Shape", "Size", "x", "Span", "Feather Length", "Density", "Medium", "Low", "High", "Raise Angle", "\u00b0", "Sweep", "Height Offset", "Back Offset", "Animation", "Flap Mode", "Auto", "Always", "Hover", "Static", "Flap Speed", "Flap Strength", "Breathing", "Fold When Idle", "Fold Delay", "s", "Glide When Falling", "Jump Flap", "Bank On Turn", "Sprint Spread", "Look", "Palette", "Theme", "Custom", "Color", "Tip Color", "Material", "Solid", "Glass", "Neon", "Hologram", "Opacity", "Shading", "Edge Glow", "Iridescent", "Feather Details", "Effects", "Particles", "None", "Feathers", "Sparkles", "Embers", "Petals", "Snow", "Particle Rate", "Flap Burst", "Tip Trails", "Trail Length", "Back Glow", "Other Players", "Hide With Elytra"};
   // $FF: synthetic field
   private static final String f5108;
   // $FF: synthetic field
   private static final String f3449;
   // $FF: synthetic field
   private static final String f1795;
   // $FF: synthetic field
   private static final String f6541;
   // $FF: synthetic field
   private static final String f6360;
   // $FF: synthetic field
   private static final String f0945;
   // $FF: synthetic field
   private static final String f7457;
   // $FF: synthetic field
   private static final String f5854;
   // $FF: synthetic field
   private static final String f4605;
   // $FF: synthetic field
   private static final String f2745;
   // $FF: synthetic field
   private static final String f6469;
   // $FF: synthetic field
   private static final String LJtgSYHSuwtZpBHWRK;
   // $FF: synthetic field
   private static final String f5718;
   // $FF: synthetic field
   private static final String f3288;
   // $FF: synthetic field
   private static final String f1098;
   // $FF: synthetic field
   private static final String f2130;
   // $FF: synthetic field
   private static final String f1477;
   // $FF: synthetic field
   private static final String f7507;
   // $FF: synthetic field
   private static final String f4518;
   // $FF: synthetic field
   private static final String f2676;
   // $FF: synthetic field
   private static final String f0022;
   // $FF: synthetic field
   private static final String f2473;
   // $FF: synthetic field
   private static final String f7992;
   // $FF: synthetic field
   private static final String f5715;
   // $FF: synthetic field
   private static final String f0533;
   // $FF: synthetic field
   private static final String f2903;
   // $FF: synthetic field
   private static final String f0006;
   // $FF: synthetic field
   private static final String f1657;
   // $FF: synthetic field
   private static final String f6903;
   // $FF: synthetic field
   private static final String f6396;
   // $FF: synthetic field
   private static final String f7422;
   // $FF: synthetic field
   private static final String f0914;
   // $FF: synthetic field
   private static final String f3314;
   // $FF: synthetic field
   private static final String f2228;
   // $FF: synthetic field
   private static final String f4450;
   // $FF: synthetic field
   private static final String f6506;
   // $FF: synthetic field
   private static final String f6524;
   // $FF: synthetic field
   private static final String f8193;
   // $FF: synthetic field
   private static final String f0663;
   // $FF: synthetic field
   private static final String f4801;
   // $FF: synthetic field
   private static final String f8359;
   // $FF: synthetic field
   private static final String f3105;
   // $FF: synthetic field
   private static final String f4963;
   // $FF: synthetic field
   private static final String f2658;
   // $FF: synthetic field
   private static final String f7408;
   // $FF: synthetic field
   private static final String f1290;
   // $FF: synthetic field
   private static final String f0803;
   // $FF: synthetic field
   private static final String f0553;
   // $FF: synthetic field
   private static final String f3094;
   // $FF: synthetic field
   private static final String f7442;
   // $FF: synthetic field
   private static final String f0853;
   // $FF: synthetic field
   private static final String f3197;
   // $FF: synthetic field
   private static final String f5459;
   // $FF: synthetic field
   private static final String f6999;
   // $FF: synthetic field
   private static final String f4267;
   // $FF: synthetic field
   private static final String f7868;
   // $FF: synthetic field
   private static final String f1201;
   // $FF: synthetic field
   private static final String f0593;
   // $FF: synthetic field
   private static final String f8428;
   // $FF: synthetic field
   private static final String f1546;
   // $FF: synthetic field
   private static final String f1170;
   // $FF: synthetic field
   private static final String f2217;
   // $FF: synthetic field
   private static final String f4687;
   // $FF: synthetic field
   private static final String f4321;
   // $FF: synthetic field
   private static final String f0349;
   // $FF: synthetic field
   private static final String f5160;
   // $FF: synthetic field
   private static final String f2387;
   // $FF: synthetic field
   private static final String f8091;
   // $FF: synthetic field
   private static final String f6146;
   // $FF: synthetic field
   private static final String f2988;
   // $FF: synthetic field
   private static final String f1308;
   // $FF: synthetic field
   private static final String f6624;
   // $FF: synthetic field
   private static final String f5530;

   public C0906() {
      super(f4079, f1028, C0418.a, C0574.z);
      this.f8453 = (C1004)this.m1867(new C1004(f0236, f1214, new String[]{f1214, f7214, f7722, f2638, f5456, f0282, f7941, f3989, f3438}));
      this.f7702 = (C1046)this.m1867(new C1046(f1043));
      this.f5653 = (C0918)this.f7702.m1867(new C0918(f4919, 1.1, 0.4, (double)3.0F, 0.05, f4574));
      this.f2841 = (C0918)this.f7702.m1867(new C0918(f5834, (double)1.0F, (double)0.5F, (double)2.0F, 0.05, f4574));
      this.f0017 = (C0918)this.f7702.m1867(new C0918(f8250, (double)1.0F, (double)0.5F, (double)2.0F, 0.05, f4574));
      this.f6680 = (C1004)this.f7702.m1867(new C1004(f7556, f6503, new String[]{f1915, f6503, f7253}));
      this.f6092 = (C0918)this.f7702.m1867(new C0918(f7814, (double)18.0F, (double)-30.0F, (double)70.0F, (double)1.0F, f3211));
      this.f2908 = (C0918)this.f7702.m1867(new C0918(f3807, (double)28.0F, (double)0.0F, (double)75.0F, (double)1.0F, f3211));
      this.f3035 = (C0918)this.f7702.m1867(new C0918(f3765, (double)0.0F, -0.6, 0.6, 0.02));
      this.f8312 = (C0918)this.f7702.m1867(new C0918(f2775, (double)0.0F, -0.1, (double)0.5F, 0.01));
      this.f5305 = (C1046)this.m1867(new C1046(f6475));
      this.f5343 = (C1004)this.f5305.m1867(new C1004(f2091, KuyBMLYPpoRbxfgBLKyv, new String[]{KuyBMLYPpoRbxfgBLKyv, f1975, f4560, f1697}));
      this.f7270 = (C0918)this.f5305.m1867(new C0918(f6017, (double)1.0F, 0.2, (double)3.0F, 0.05, f4574));
      this.f1253 = (C0918)this.f5305.m1867(new C0918(f6265, (double)1.0F, (double)0.0F, (double)2.5F, 0.05, f4574));
      this.f1880 = (C0365)this.f5305.m1867(new C0365(f7815, true));
      this.f3401 = (C0365)this.f5305.m1867(new C0365(f5032, true));
      this.f0420 = (C0918)this.f5305.m1867(new C0918(f7472, (double)1.5F, (double)0.0F, (double)10.0F, (double)0.5F, f6325));
      this.f0467 = (C0365)this.f5305.m1867(new C0365(f1228, true));
      this.f7140 = (C0365)this.f5305.m1867(new C0365(f1366, true));
      this.f0370 = (C0365)this.f5305.m1867(new C0365(f1866, true));
      this.f2882 = (C0365)this.f5305.m1867(new C0365(f5597, true));
      this.f8209 = (C1046)this.m1867(new C1046(f3411));
      this.f2666 = (C1004)this.f8209.m1867(new C1004(f3400, f0236, new String[]{f0236, f8278, f6815}));
      this.f4255 = (C0702)this.f8209.m1867(new C0702(f8099, -1, false));
      this.f8402 = (C0702)this.f8209.m1867(new C0702(vZEXpcsPiggbi, -4608513, false));
      this.f8370 = (C1004)this.f8209.m1867(new C1004(f4763, f5755, new String[]{f5755, f5359, f6310, f2526}));
      this.f1971 = (C0918)this.f8209.m1867(new C0918(f6138, 0.95, 0.1, (double)1.0F, 0.05));
      this.f7983 = (C0365)this.f8209.m1867(new C0365(f1717, true));
      this.f5243 = (C0365)this.f8209.m1867(new C0365(f0491, false));
      this.f4800 = (C0365)this.f8209.m1867(new C0365(f6854, false));
      this.f6819 = (C0365)this.f8209.m1867(new C0365(f2373, true));
      this.f1171 = (C1046)this.m1867(new C1046(f6511));
      this.f5889 = (C1004)this.f1171.m1867(new C1004(f1275, KuyBMLYPpoRbxfgBLKyv, new String[]{f0695, KuyBMLYPpoRbxfgBLKyv, f6872, f6683, f4055, f2892, f3911}));
      this.f2760 = (C0918)this.f1171.m1867(new C0918(f3727, (double)1.0F, 0.1, (double)4.0F, 0.1, f4574));
      this.f1555 = (C0365)this.f1171.m1867(new C0365(f0105, true));
      this.f2428 = (C0365)this.f1171.m1867(new C0365(f3998, false));
      this.f4396 = (C0918)this.f1171.m1867(new C0918(f3788, 0.4, 0.1, (double)1.5F, 0.05, f6325));
      this.f2376 = (C0365)this.f1171.m1867(new C0365(f5996, false));
      this.f7351 = (C0365)this.m1867(new C0365(f2066, true));
      this.f7197 = (C0365)this.m1867(new C0365(f3492, true));
      this.f0098 = new HashMap();
      this.f2782 = new ArrayList();
      this.f6468 = new Random();
      this.f2986 = new int[2];
      this.f4255.m1426(() -> this.f2666.m0707(f6815));
      this.f8402.m1426(() -> this.f2666.m0707(f6815));
      C0918 var10000 = this.f0420;
      C0365 var10001 = this.f3401;
      Objects.requireNonNull(var10001);
      var10000.m1426(var10001::m0946);
      var10000 = this.f4396;
      var10001 = this.f2428;
      Objects.requireNonNull(var10001);
      var10000.m1426(var10001::m0946);
      this.f2760.m1426(() -> !this.f5889.m0707(f0695));
      this.f6819.m1426(() -> m0707((String)this.f8453.m1445()));
   }

   public String m1624() {
      return (String)this.f8453.m1445();
   }

   protected void m0250() {
      this.f0098.clear();
      this.f2782.clear();
   }

   private static boolean m0707(String var0) {
      return !var0.equals(f7214) && !var0.equals(f7722) && !var0.equals(f2638) && !var0.equals(f5456);
   }

   private int[] m0624(float var1) {
      if (C0819.m0946()) {
         return new int[]{C0819.m0511(var1), C0819.m0511(var1 + 0.35F)};
      } else if (this.f2666.m0707(f8278)) {
         return new int[]{Events.m1148().m2586(var1), Events.m1148().m2937()};
      } else if (this.f2666.m0707(f6815)) {
         return new int[]{this.f4255.m2586(var1), this.f8402.m2586(var1 + 0.5F)};
      } else {
         String var2 = (String)this.f8453.m1445();
         byte var3 = -1;
         switch (var2.hashCode()) {
            case -1582753002:
               if (var2.equals(f3989)) {
                  var3 = 6;
               }
               break;
            case 2394141:
               if (var2.equals(f3438)) {
                  var3 = 7;
               }
               break;
            case 65916619:
               if (var2.equals(f7214)) {
                  var3 = 0;
               }
               break;
            case 67640757:
               if (var2.equals(f2638)) {
                  var3 = 2;
               }
               break;
            case 1068910959:
               if (var2.equals(f0282)) {
                  var3 = 4;
               }
               break;
            case 2006435411:
               if (var2.equals(f5456)) {
                  var3 = 3;
               }
               break;
            case 2055055923:
               if (var2.equals(f7722)) {
                  var3 = 1;
               }
               break;
            case 2080120488:
               if (var2.equals(f7941)) {
                  var3 = 5;
               }
         }

         int[] var10000;
         switch (var3) {
            case 0 -> var10000 = new int[]{-12972520, -5238226};
            case 1 -> var10000 = new int[]{-14666977, -10499218};
            case 2 -> var10000 = new int[]{-4328193, -16917};
            case 3 -> var10000 = new int[]{-26066, -14937068};
            case 4 -> var10000 = new int[]{-8090, -50670};
            case 5 -> var10000 = new int[]{Events.m1148().m0222(), Events.m1148().m2937()};
            case 6 -> var10000 = new int[]{-2492673, -8408321};
            case 7 -> var10000 = new int[]{-4932405, -11643546};
            default -> var10000 = new int[]{-1, -2304257};
         }

         return var10000;
      }
   }

   private String m2234() {
      if (!this.f5889.m0707(KuyBMLYPpoRbxfgBLKyv)) {
         return (String)this.f5889.m1445();
      } else {
         String var1 = (String)this.f8453.m1445();
         byte var2 = -1;
         switch (var1.hashCode()) {
            case -1582753002:
               if (var1.equals(f3989)) {
                  var2 = 4;
               }
               break;
            case 63408097:
               if (var1.equals(f1214)) {
                  var2 = 0;
               }
               break;
            case 67640757:
               if (var1.equals(f2638)) {
                  var2 = 2;
               }
               break;
            case 1068910959:
               if (var1.equals(f0282)) {
                  var2 = 1;
               }
               break;
            case 2080120488:
               if (var1.equals(f7941)) {
                  var2 = 3;
               }
         }

         String var10000;
         switch (var2) {
            case 0:
               var10000 = f6872;
               break;
            case 1:
               var10000 = f4055;
               break;
            case 2:
            case 3:
            case 4:
               var10000 = f6683;
               break;
            default:
               var10000 = f0695;
         }

         return var10000;
      }
   }

   public void m0925(WorldRenderContext var1, float var2) {
      if (f2862.field_1724 != null && f2862.field_1687 != null) {
         double var3 = C0705.m1166();
         float var5 = Math.min(0.05F, C0705.m0619());
         if (!f2862.field_1690.method_31044().method_31034()) {
            this.m3063(f2862.field_1724, var2, var5, var3, 0.0F);
         } else {
            this.m2414(this.m3274(f2862.field_1724, var3), f2862.field_1724, var2, var5);
         }

         if (this.f7351.m0946()) {
            int var6 = 0;

            for(class_1657 var8 : f2862.field_1687.method_18456()) {
               if (var8 != f2862.field_1724 && !var8.method_5767() && var8.method_5805() && !(var8.method_5858(f2862.field_1724) > (double)2304.0F)) {
                  this.m3063(var8, var2, var5, var3, (float)(var6 + 1) * 0.37F);
                  ++var6;
                  if (var6 >= 10) {
                     break;
                  }
               }
            }
         }

         this.f0098.values().removeIf((var2x) -> var3 - var2x.LSvSoArAoFsbJeAEsSXbLB > (double)3.0F);
         this.m1337(var5);
      }
   }

   private com_sakura_ROOT.modules.C0543 m3274(class_1657 var1, double var2) {
      com_sakura_ROOT.modules.C0543 var4 = (com_sakura_ROOT.modules.C0543)this.f0098.computeIfAbsent(var1.method_5628(), (var0) -> new com_sakura_ROOT.modules.C0543());
      var4.LSvSoArAoFsbJeAEsSXbLB = var2;
      return var4;
   }

   private void m2414(com_sakura_ROOT.modules.C0543 var1, class_1657 var2, float var3, float var4) {
      class_243 var5 = var2.method_18798();
      double var6 = Math.hypot(var5.field_1352, var5.field_1350) * (double)20.0F;
      boolean var8 = var2.method_24828();
      boolean var9 = var2.method_6128() || this.f0467.m0946() && !var8 && var5.field_1351 < -0.45;
      if (var8 && var6 < 0.4) {
         var1.x6w46tSCQyU4d3P6zQ += (double)var4;
      } else {
         var1.x6w46tSCQyU4d3P6zQ = (double)0.0F;
      }

      double var10 = this.f3401.m0946() && var1.x6w46tSCQyU4d3P6zQ > (double)this.f0420.m2298() ? (double)1.0F : (double)0.0F;
      var1.GCMvTsiNiSvYzrSzZpEU86r += (var10 - var1.GCMvTsiNiSvYzrSzZpEU86r) * ((double)1.0F - Math.exp(-(var10 > var1.GCMvTsiNiSvYzrSzZpEU86r ? 2.2 : (double)6.0F) * (double)var4));
      if (this.f7140.m0946() && var1.axHPtfTWAiFbjcmU3 && !var8 && var5.field_1351 > 0.1) {
         var1.LXdvQqZk7itqzbXcSoZ = (double)1.0F;
         var1.GCMvTsiNiSvYzrSzZpEU86r = Math.min(var1.GCMvTsiNiSvYzrSzZpEU86r, 0.3);
      }

      var1.axHPtfTWAiFbjcmU3 = var8;
      var1.LXdvQqZk7itqzbXcSoZ *= Math.exp(-3.2 * (double)var4);
      String var14 = (String)this.f5343.m1445();
      byte var15 = -1;
      switch (var14.hashCode()) {
         case -1808614770:
            if (var14.equals(f1697)) {
               var15 = 2;
            }
            break;
         case 69916956:
            if (var14.equals(f4560)) {
               var15 = 1;
            }
            break;
         case 1964277295:
            if (var14.equals(f1975)) {
               var15 = 0;
            }
      }

      double var12;
      switch (var15) {
         case 0:
            var12 = (double)4.5F;
            break;
         case 1:
            var12 = (double)9.0F;
            break;
         case 2:
            var12 = 0.8;
            break;
         default:
            if (var9) {
               var12 = 1.2;
            } else if (!var8) {
               var12 = (double)5.5F;
            } else if (var6 > (double)0.5F) {
               var12 = 2.6 + Math.min((double)2.0F, var6 * (double)0.25F);
            } else {
               var12 = 1.1;
            }
      }

      if (this.f8453.m0707(f2638)) {
         var12 *= 2.6;
      }

      double var22 = Math.sin(var1.kogEmT9u3Cm8Zf);
      var1.kogEmT9u3Cm8Zf += (double)var4 * var12 * (double)this.f7270.m2298() * Math.PI * (double)2.0F;
      boolean var16 = var22 > (double)0.0F && Math.sin(var1.kogEmT9u3Cm8Zf) <= (double)0.0F;
      var1.HWEJHSxMsk8hJ8jT3qD = var16;
      float var17 = class_3532.method_17821(var3, var2.field_6220, var2.field_6283);
      if (!Float.isNaN(var1.QxATSC6G8NvHQii) && this.f0370.m0946()) {
         double var18 = (double)class_3532.method_15393(var17 - var1.QxATSC6G8NvHQii) / Math.max(0.001, (double)var4);
         double var20 = Math.max(-0.45, Math.min(0.45, var18 * 0.004));
         var1.jtE7Xphy5EKRbEAy4ypVG5w += (var20 - var1.jtE7Xphy5EKRbEAy4ypVG5w) * ((double)1.0F - Math.exp((double)(-6.0F * var4)));
      } else {
         var1.jtE7Xphy5EKRbEAy4ypVG5w *= Math.exp((double)(-6.0F * var4));
      }

      var1.QxATSC6G8NvHQii = var17;
   }

   private double[] m0929(com_sakura_ROOT.modules.C0543 var1, class_1657 var2) {
      class_243 var3 = var2.method_18798();
      double var4 = Math.hypot(var3.field_1352, var3.field_1350) * (double)20.0F;
      boolean var6 = var2.method_24828();
      boolean var7 = var2.method_6128() || this.f0467.m0946() && !var6 && var3.field_1351 < -0.45;
      String var10 = (String)this.f5343.m1445();
      byte var11 = -1;
      switch (var10.hashCode()) {
         case -1808614770:
            if (var10.equals(f1697)) {
               var11 = 2;
            }
            break;
         case 69916956:
            if (var10.equals(f4560)) {
               var11 = 1;
            }
            break;
         case 1964277295:
            if (var10.equals(f1975)) {
               var11 = 0;
            }
      }

      double var8;
      switch (var11) {
         case 0:
            var8 = 0.45;
            break;
         case 1:
            var8 = 0.3;
            break;
         case 2:
            var8 = (double)0.0F;
            break;
         default:
            if (var7) {
               var8 = 0.07;
            } else if (!var6) {
               var8 = 0.55;
            } else if (var4 > (double)0.5F) {
               var8 = 0.16 + Math.min(0.2, var4 * 0.025);
            } else {
               var8 = 0.03;
            }
      }

      var8 *= (double)this.f1253.m2298();
      double var15 = Math.toRadians((double)this.f6092.m2298());
      if (var7) {
         var15 -= 0.15;
      }

      double var12 = Math.toRadians((double)this.f2908.m2298());
      if (this.f2882.m0946() && var2.method_5624()) {
         var12 *= 0.6;
      }

      return new double[]{var8, var15, var12};
   }

   private void m3063(class_1657 var1, float var2, float var3, double var4, float var6) {
      if (!this.f7197.m0946() || !var1.method_6118(class_1304.field_6174).method_31574(class_1802.field_8833) && !var1.method_6128()) {
         com_sakura_ROOT.modules.C0543 var7 = this.m3274(var1, var4);
         this.m2414(var7, var1, var2, var3);
         double[] var8 = this.m0929(var7, var1);
         double var9 = var8[0];
         double var11 = var8[1];
         double var13 = var8[2];
         float var15 = (float)var4 + var6 * 10.0F;
         double var16 = this.f1880.m0946() ? Math.sin((double)var15 * 1.3) * 0.04 : (double)0.0F;
         double var18 = Math.sin(var7.kogEmT9u3Cm8Zf) * var9 + var7.LXdvQqZk7itqzbXcSoZ * 0.55 * Math.sin(var7.kogEmT9u3Cm8Zf * (double)0.5F + 1.2) + var16;
         double var20 = Math.max((double)0.0F, Math.min((double)1.0F, var7.GCMvTsiNiSvYzrSzZpEU86r - var7.LXdvQqZk7itqzbXcSoZ * 0.8));
         float var22 = class_3532.method_17821(var2, var1.field_6220, var1.field_6283);
         double var23 = Math.toRadians((double)var22);
         double var25 = Math.sin(var23);
         double var27 = -Math.cos(var23);
         double var29 = -Math.cos(var23);
         double var31 = -Math.sin(var23);
         class_243 var33 = var1.method_30950(var2);
         boolean var34 = var1.method_18276();
         double var35 = var33.field_1351 + (double)var1.method_17682() * (var34 ? 0.72 : 0.76) + (double)this.f3035.m2298();
         double var37 = 0.14 + (double)this.f8312.m2298() + (var34 ? 0.12 : (double)0.0F);
         this.f2986 = this.m0624(var6);
         this.f5394 = this.f1971.m2298();
         this.f1943 = (String)this.f8370.m1445();
         if (this.f2376.m0946()) {
            C0327.m1911(C0760.a, var33.field_1352 + var25 * (var37 + 0.1), var35 - 0.1, var33.field_1350 + var27 * (var37 + 0.1), 1.6F * this.f5653.m2298(), 0.0F, C0067.m0399(this.f2986[0], 0.35F), true);
         }

         String var39 = (String)this.f8453.m1445();

         for(int var40 = 0; var40 < 2; ++var40) {
            double var41 = var40 == 0 ? (double)1.0F : (double)-1.0F;
            double var43 = this.f0370.m0946() ? var7.jtE7Xphy5EKRbEAy4ypVG5w * var41 : (double)0.0F;
            double var45 = var11 + var18 + var43;
            double var47 = var13 * ((double)1.0F - var20) + var20 * Math.toRadians((double)8.0F);
            if (var39.equals(f5456)) {
               double var49 = (double)0.5F + (double)0.5F * Math.sin(var7.kogEmT9u3Cm8Zf);
               var47 = Math.toRadians((double)12.0F) + ((double)1.0F - var49) * Math.toRadians((double)62.0F) * Math.min((double)1.5F, var9 * (double)3.0F + 0.3) + var20 * Math.toRadians((double)40.0F);
               var45 = var11 + var16 + var43;
            }

            var45 = var45 * ((double)1.0F - var20) - (double)0.25F * var20;
            com_sakura_ROOT.modules.C0451 var54 = this.m0939(var33.field_1352 + var25 * var37 + var29 * var41 * 0.1, var35, var33.field_1350 + var27 * var37 + var31 * var41 * 0.1, var29 * var41, var31 * var41, var25, var27, var45, var47, var41);
            byte var52 = -1;
            switch (var39.hashCode()) {
               case 65916619:
                  if (var39.equals(f7214)) {
                     var52 = 0;
                  }
                  break;
               case 67640757:
                  if (var39.equals(f2638)) {
                     var52 = 2;
                  }
                  break;
               case 2006435411:
                  if (var39.equals(f5456)) {
                     var52 = 3;
                  }
                  break;
               case 2055055923:
                  if (var39.equals(f7722)) {
                     var52 = 1;
                  }
            }

            double[] var50;
            switch (var52) {
               case 0:
               case 1:
                  var50 = this.m2813(var54, var20, var39.equals(f7722), var15, var6);
                  break;
               case 2:
               case 3:
                  var50 = this.m2543(var54, var20, var39.equals(f5456), var15, var6);
                  break;
               default:
                  var50 = this.m2957(var54, var20, var39, var15, var6);
            }

            if (this.f2428.m0946()) {
               Deque var51 = (Deque)var7.f2941.get(var40);
               var51.addLast(new double[]{var50[0], var50[1], var50[2], var4});

               while(!var51.isEmpty() && var4 - ((double[])var51.peekFirst())[3] > (double)this.f4396.m2298()) {
                  var51.pollFirst();
               }

               this.m1695(var51, var4);
            }

            this.m3235(var50, var54, var3, var7.HWEJHSxMsk8hJ8jT3qD && this.f1555.m0946() && var9 > 0.1);
         }

      }
   }

   private com_sakura_ROOT.modules.C0451 m0939(double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15, double var17, double var19) {
      double var21 = Math.cos(var17);
      double var23 = Math.sin(var17);
      double var25 = var7 * var21 + var11 * var23;
      double var27 = var9 * var21 + var13 * var23;
      double var29 = Math.cos(var15);
      double var31 = Math.sin(var15);
      com_sakura_ROOT.modules.C0451 var33 = new com_sakura_ROOT.modules.C0451();
      var33.wDWMeva5cgdUV6z5tSnGK = var1;
      var33.SKxTJrhmQxNGzQfG = var3;
      var33.vH4szHq34vyt753 = var5;
      var33.sVvJ5dUpYTz4CAo2UHrP9kjZ = var25 * var29;
      var33.Zc9arjwn6hXidL7z88SgVf = var31;
      var33.R3umPzacNa69VNt8h8Z2pr7S = var27 * var29;
      var33.dUYAupnzxAikro = -var25 * var31;
      var33.eF2Bn9K4EacnfT = var29;
      var33.HKQThpz6ye8cn = -var27 * var31;
      var33.NWxcYa4AXzFcgdKahQ = var33.Zc9arjwn6hXidL7z88SgVf * var33.HKQThpz6ye8cn - var33.R3umPzacNa69VNt8h8Z2pr7S * var33.eF2Bn9K4EacnfT;
      var33.FPF8HacNxJov4s6bTpgxB = var33.R3umPzacNa69VNt8h8Z2pr7S * var33.dUYAupnzxAikro - var33.sVvJ5dUpYTz4CAo2UHrP9kjZ * var33.HKQThpz6ye8cn;
      var33.jU8FhouM6CNuAZhc7am6nEx = var33.sVvJ5dUpYTz4CAo2UHrP9kjZ * var33.eF2Bn9K4EacnfT - var33.Zc9arjwn6hXidL7z88SgVf * var33.dUYAupnzxAikro;
      double var34 = Math.abs(var33.NWxcYa4AXzFcgdKahQ * 0.3 + var33.FPF8HacNxJov4s6bTpgxB * 0.85 + var33.jU8FhouM6CNuAZhc7am6nEx * 0.42);
      this.f0033 = this.f7983.m0946() ? (float)(0.55 + 0.45 * var34) : 1.0F;
      return var33;
   }

   private double[] m2957(com_sakura_ROOT.modules.C0451 var1, double var2, String var4, float var5, float var6) {
      double var7 = (double)this.f5653.m2298();
      double var9 = (double)this.f2841.m2298() * var7;
      double[][] var11 = new double[][]{{(double)0.0F, (double)0.0F}, {0.32, 0.16}, {0.72, 0.26}, {1.1, 0.14}};
      double[][] var12 = new double[][]{{(double)0.0F, (double)0.0F}, {0.14, -0.06}, {0.22, -0.34}, {0.2, -0.68}};
      double[][] var13 = new double[4][2];

      for(int var14 = 0; var14 < 4; ++var14) {
         var13[var14][0] = (var11[var14][0] + (var12[var14][0] - var11[var14][0]) * var2) * var9;
         var13[var14][1] = (var11[var14][1] + (var12[var14][1] - var11[var14][1]) * var2) * var7;
      }

      String var15 = (String)this.f6680.m1445();
      byte var16 = -1;
      switch (var15.hashCode()) {
         case 76596:
            if (var15.equals(f1915)) {
               var16 = 0;
            }
            break;
         case 2249154:
            if (var15.equals(f7253)) {
               var16 = 1;
            }
      }

      byte var10000;
      switch (var16) {
         case 0 -> var10000 = 8;
         case 1 -> var10000 = 17;
         default -> var10000 = 12;
      }

      int var49 = var10000;
      if (var4.equals(f3438)) {
         var49 = Math.max(6, var49 * 2 / 3);
      }

      double var50 = (double)this.f0017.m2298() * var7;
      boolean var17 = !var4.equals(f7941) && !var4.equals(f3438);
      double[] var18 = null;

      for(int var19 = 0; var19 < (var17 ? 3 : 1); ++var19) {
         int var20 = var19 == 0 ? var49 : (var19 == 1 ? Math.max(4, var49 * 7 / 10) : Math.max(3, var49 / 2));
         double var21 = var19 == 0 ? (double)1.0F : (var19 == 1 ? 0.9 : 0.78);
         double var23 = var19 == 0 ? (double)1.0F : (var19 == 1 ? (double)0.5F : 0.28);

         for(int var25 = 0; var25 < var20; ++var25) {
            double var26 = var20 == 1 ? (double)0.0F : (double)var25 / (double)(var20 - 1) * var21;
            double var28 = var4.equals(f3438) ? Math.max((double)0.0F, Math.min((double)1.0F, var2 * 1.4 - var26 * 0.4)) : var2;
            double[] var30 = m0147(var13, var26);
            double var31 = Math.toRadians((double)-100.0F + (double)85.0F * Math.pow(var26, 1.4));
            double var33 = Math.toRadians((double)-95.0F + (double)8.0F * var26);
            double var35 = var31 + (var33 - var31) * var28 + (var19 > 0 ? Math.toRadians((double)4.0F) : (double)0.0F);
            double var37 = 0.62 * (0.72 + 0.55 * Math.pow(var26, 1.6));
            double var39 = (double)0.75F * (0.8 + 0.2 * var26);
            double var41 = (var37 + (var39 - var37) * var28) * var50 * var23;
            if (var4.equals(f0282)) {
               var41 *= (double)1.0F + 0.08 * Math.sin((double)(var5 * 12.0F) + (double)var25 * 1.7);
            }

            double var43 = var30[1] + (var19 > 0 ? 0.02 * (double)var19 * var7 : (double)0.0F);
            float var45 = var19 == 0 ? 0.88F : (var19 == 1 ? 0.96F : 1.0F);
            int var46 = this.f2986[0];
            int var47 = this.f2986[1];
            if (this.f4800.m0946()) {
               float var48 = (float)Math.sin((double)var5 * 1.4 + (double)var25 * 0.35 + (double)var19) * 0.09F;
               var46 = C0067.m2040(var46, var48);
               var47 = C0067.m2040(var47, var48 + 0.05F);
            }

            double[] var54 = this.m2857(var1, var30[0], var43, var35, var41, 0.05 * var7 * (var19 == 0 ? (double)1.0F : 1.2), 0.085 * var7 * (var19 == 0 ? (double)1.0F : (double)1.25F), var46, var47, var4, var45, var25, var5);
            if (var19 == 0 && var25 == var20 - 1) {
               var18 = var54;
            }
         }
      }

      for(int var51 = 0; var51 < 3; ++var51) {
         double var52 = var13[var51][0];
         double var22 = var13[var51][1];
         double var24 = var13[var51 + 1][0];
         double var53 = var13[var51 + 1][1];
         if (!this.f1943.equals(f6310) && !this.f1943.equals(f2526) && !var4.equals(f7941)) {
            this.m1160(var1, var52, var22, var24, var53, 0.035 * var7, C0067.m0399(C0067.m2493(this.f2986[0], this.f0033 * 0.92F), this.f5394));
         } else {
            C0327.m2492(var1.m1151(var52, var22), var1.m0001(var52, var22), var1.m2038(var52, var22), var1.m1151(var24, var53), var1.m0001(var24, var53), var1.m2038(var24, var53), (float)(0.05 * var7), C0067.m0399(C0067.m0957(this.f2986[0], -1, 0.5F), this.f5394));
         }
      }

      return var18 != null ? var18 : new double[]{var1.m1151(var13[3][0], var13[3][1]), var1.m0001(var13[3][0], var13[3][1]), var1.m2038(var13[3][0], var13[3][1])};
   }

   private static double[] m0147(double[][] var0, double var1) {
      double var3 = var1 * (double)3.0F;
      int var5 = Math.min(2, (int)Math.floor(var3));
      double var6 = var3 - (double)var5;
      return new double[]{var0[var5][0] + (var0[var5 + 1][0] - var0[var5][0]) * var6, var0[var5][1] + (var0[var5 + 1][1] - var0[var5][1]) * var6};
   }

   private double[] m2857(com_sakura_ROOT.modules.C0451 var1, double var2, double var4, double var6, double var8, double var10, double var12, int var14, int var15, String var16, float var17, int var18, float var19) {
      double var20 = Math.cos(var6);
      double var22 = Math.sin(var6);
      double var24 = var1.sVvJ5dUpYTz4CAo2UHrP9kjZ * var20 + var1.dUYAupnzxAikro * var22;
      double var26 = var1.Zc9arjwn6hXidL7z88SgVf * var20 + var1.eF2Bn9K4EacnfT * var22;
      double var28 = var1.R3umPzacNa69VNt8h8Z2pr7S * var20 + var1.HKQThpz6ye8cn * var22;
      double var30 = -var1.sVvJ5dUpYTz4CAo2UHrP9kjZ * var22 + var1.dUYAupnzxAikro * var20;
      double var32 = -var1.Zc9arjwn6hXidL7z88SgVf * var22 + var1.eF2Bn9K4EacnfT * var20;
      double var34 = -var1.R3umPzacNa69VNt8h8Z2pr7S * var22 + var1.HKQThpz6ye8cn * var20;
      double var36 = var1.m1151(var2, var4);
      double var38 = var1.m0001(var2, var4);
      double var40 = var1.m2038(var2, var4);
      double var42 = var36 + var24 * var8;
      double var44 = var38 + var26 * var8;
      double var46 = var40 + var28 * var8;
      float var48 = this.f0033 * var17;
      float var49 = this.f5394;
      boolean var50 = false;
      float var51 = var49;
      String var52 = this.f1943;
      int var53 = -1;
      switch (var52.hashCode()) {
         case -440373695:
            if (var52.equals(f2526)) {
               var53 = 2;
            }
            break;
         case 2424310:
            if (var52.equals(f6310)) {
               var53 = 1;
            }
            break;
         case 68884316:
            if (var52.equals(f5359)) {
               var53 = 0;
            }
      }

      switch (var53) {
         case 0:
            var51 = var49 * 0.45F;
            break;
         case 1:
            var51 = var49 * 0.2F;
            break;
         case 2:
            var51 = var49 * (0.35F + 0.25F * (float)Math.sin((double)var18 * 1.3 + (double)(var19 * 8.0F)));
            var50 = true;
      }

      int var72 = C0067.m0399(C0067.m2493(var14, var48), var51);
      var53 = C0067.m0399(C0067.m2493(C0067.m0957(var14, var15, 0.55F), var48), var51);
      int var54 = C0067.m0399(C0067.m2493(var15, var48), var51);
      if (var16.equals(f7941)) {
         double[] var74 = new double[]{var36, var42};
         double[] var56 = new double[]{var38, var44};
         double[] var75 = new double[]{var40, var46};
         C0327.m2274(var74, var56, var75, 2, new float[]{(float)(var12 * 3.2), (float)(var12 * 1.2)}, new int[]{C0067.m0399(var14, var49 * 0.5F), C0067.m0399(var15, var49 * 0.35F)}, C0760.a);
         C0327.m2274(var74, var56, var75, 2, new float[]{(float)(var12 * 0.7), (float)(var12 * (double)0.25F)}, new int[]{C0067.m0399(C0067.m0957(var14, -1, 0.6F), var49), C0067.m0399(C0067.m0957(var15, -1, 0.5F), var49)}, C0760.b);
         return new double[]{var42, var44, var46};
      } else {
         double var55 = var36 + var24 * var8 * 0.55;
         double var57 = var38 + var26 * var8 * 0.55;
         double var59 = var40 + var28 * var8 * 0.55;
         if (var16.equals(f3989)) {
            double var77 = var36 + var24 * var8 * 0.35;
            double var79 = var38 + var26 * var8 * 0.35;
            double var81 = var40 + var28 * var8 * 0.35;
            double var82 = var12 * 1.1;
            C0327.m0029(var36, var38, var40, var72, var77 + var30 * var82, var79 + var32 * var82, var81 + var34 * var82, var53, var42, var44, var46, var54, var77 - var30 * var82, var79 - var32 * var82, var81 - var34 * var82, var53, var50);
            int var84 = C0067.m0399(C0067.m0957(var15, -1, 0.6F), var49 * 0.8F);
            float var86 = (float)(0.012 * (double)this.f5653.m2298());
            C0327.m2492(var36, var38, var40, var77 + var30 * var82, var79 + var32 * var82, var81 + var34 * var82, var86, var84);
            C0327.m2492(var77 + var30 * var82, var79 + var32 * var82, var81 + var34 * var82, var42, var44, var46, var86, var84);
            C0327.m2492(var42, var44, var46, var77 - var30 * var82, var79 - var32 * var82, var81 - var34 * var82, var86, var84);
            C0327.m2492(var77 - var30 * var82, var79 - var32 * var82, var81 - var34 * var82, var36, var38, var40, var86, var84);
            return new double[]{var42, var44, var46};
         } else if (var16.equals(f3438)) {
            double var76 = var12 * 0.95;
            C0327.m0029(var36 + var30 * var76, var38 + var32 * var76, var40 + var34 * var76, var72, var36 - var30 * var76, var38 - var32 * var76, var40 - var34 * var76, var72, var42 - var30 * var76 * (double)0.75F, var44 - var32 * var76 * (double)0.75F, var46 - var34 * var76 * (double)0.75F, var54, var42 + var30 * var76 * (double)0.75F, var44 + var32 * var76 * (double)0.75F, var46 + var34 * var76 * (double)0.75F, var54, var50);
            int var78 = C0819.m0946() ? C0819.m0511((float)var18 * 0.1F) : Events.m1148().m0222();
            int var64 = C0067.m0399(var78, var49);
            float var80 = (float)(0.014 * (double)this.f5653.m2298());
            C0327.m2492(var36 + var30 * var76, var38 + var32 * var76, var40 + var34 * var76, var42 + var30 * var76 * (double)0.75F, var44 + var32 * var76 * (double)0.75F, var46 + var34 * var76 * (double)0.75F, var80, var64);
            C0327.m1911(C0760.b, var36, var38, var40, (float)(0.09 * (double)this.f5653.m2298()), 0.0F, var64, true);
            return new double[]{var42, var44, var46};
         } else {
            C0327.m0029(var36 + var30 * var10, var38 + var32 * var10, var40 + var34 * var10, var72, var36 - var30 * var10, var38 - var32 * var10, var40 - var34 * var10, var72, var55 - var30 * var12, var57 - var32 * var12, var59 - var34 * var12, var53, var55 + var30 * var12, var57 + var32 * var12, var59 + var34 * var12, var53, var50);
            double var61 = var36 + var24 * var8 * 0.86;
            double var63 = var38 + var26 * var8 * 0.86;
            double var65 = var40 + var28 * var8 * 0.86;
            double var67 = var12 * 0.6;
            C0327.m0029(var55 + var30 * var12, var57 + var32 * var12, var59 + var34 * var12, var53, var55 - var30 * var12, var57 - var32 * var12, var59 - var34 * var12, var53, var61 - var30 * var67, var63 - var32 * var67, var65 - var34 * var67, var54, var61 + var30 * var67, var63 + var32 * var67, var65 + var34 * var67, var54, var50);
            C0327.m0029(var61 + var30 * var67, var63 + var32 * var67, var65 + var34 * var67, var54, var61 - var30 * var67, var63 - var32 * var67, var65 - var34 * var67, var54, var42, var44, var46, var54, var42, var44, var46, var54, var50);
            if (this.f6819.m0946() && this.f1943.equals(f5755)) {
               int var69 = C0067.m0399(C0067.m2493(var14, var48 * 0.8F), var49 * 0.8F);
               double var70 = 0.006 * (double)this.f5653.m2298();
               C0327.m0029(var36 + var30 * var70, var38 + var32 * var70, var40 + var34 * var70, var69, var36 - var30 * var70, var38 - var32 * var70, var40 - var34 * var70, var69, var61 - var30 * var70 * (double)0.5F, var63 - var32 * var70 * (double)0.5F, var65 - var34 * var70 * (double)0.5F, var69, var61 + var30 * var70 * (double)0.5F, var63 + var32 * var70 * (double)0.5F, var65 + var34 * var70 * (double)0.5F, var69, false);
            }

            if (this.f5243.m0946() || this.f1943.equals(f6310) || this.f1943.equals(f2526) || this.f1943.equals(f5359)) {
               int var83 = C0067.m0399(C0067.m0957(var15, -1, 0.45F), var49 * (this.f1943.equals(f5359) ? 0.45F : 0.9F));
               float var85 = (float)((this.f1943.equals(f6310) ? 0.018 : 0.011) * (double)this.f5653.m2298());
               C0327.m2492(var55 + var30 * var12, var57 + var32 * var12, var59 + var34 * var12, var42, var44, var46, var85, var83);
               C0327.m2492(var55 - var30 * var12, var57 - var32 * var12, var59 - var34 * var12, var42, var44, var46, var85, var83);
               C0327.m2492(var36 + var30 * var10, var38 + var32 * var10, var40 + var34 * var10, var55 + var30 * var12, var57 + var32 * var12, var59 + var34 * var12, var85, var83);
            }

            return new double[]{var42, var44, var46};
         }
      }
   }

   private void m1160(com_sakura_ROOT.modules.C0451 var1, double var2, double var4, double var6, double var8, double var10, int var12) {
      double var13 = var6 - var2;
      double var15 = var8 - var4;
      double var17 = Math.sqrt(var13 * var13 + var15 * var15);
      if (!(var17 < 1.0E-6)) {
         double var19 = -var15 / var17 * var10;
         double var21 = var13 / var17 * var10;
         C0327.m0029(var1.m1151(var2 + var19, var4 + var21), var1.m0001(var2 + var19, var4 + var21), var1.m2038(var2 + var19, var4 + var21), var12, var1.m1151(var2 - var19, var4 - var21), var1.m0001(var2 - var19, var4 - var21), var1.m2038(var2 - var19, var4 - var21), var12, var1.m1151(var6 - var19 * 0.7, var8 - var21 * 0.7), var1.m0001(var6 - var19 * 0.7, var8 - var21 * 0.7), var1.m2038(var6 - var19 * 0.7, var8 - var21 * 0.7), var12, var1.m1151(var6 + var19 * 0.7, var8 + var21 * 0.7), var1.m0001(var6 + var19 * 0.7, var8 + var21 * 0.7), var1.m2038(var6 + var19 * 0.7, var8 + var21 * 0.7), var12, false);
      }
   }

   private void m1838(com_sakura_ROOT.modules.C0451 var1, double[] var2, double[] var3, double[] var4, int var5, int var6, int var7, boolean var8) {
      C0327.m0029(var1.m1151(var2[0], var2[1]), var1.m0001(var2[0], var2[1]), var1.m2038(var2[0], var2[1]), var5, var1.m1151(var3[0], var3[1]), var1.m0001(var3[0], var3[1]), var1.m2038(var3[0], var3[1]), var6, var1.m1151(var4[0], var4[1]), var1.m0001(var4[0], var4[1]), var1.m2038(var4[0], var4[1]), var7, var1.m1151(var4[0], var4[1]), var1.m0001(var4[0], var4[1]), var1.m2038(var4[0], var4[1]), var7, var8);
   }

   private double[] m2813(com_sakura_ROOT.modules.C0451 var1, double var2, boolean var4, float var5, float var6) {
      double var7 = (double)this.f5653.m2298();
      double var9 = (double)this.f2841.m2298() * var7;
      double[][] var11 = new double[][]{{(double)0.0F, (double)0.0F}, {0.35, 0.24}, {0.8, 0.34}};
      double[][] var12 = new double[][]{{(double)0.0F, (double)0.0F}, {0.1, -0.04}, {0.15, -0.3}};
      double[][] var13 = new double[3][2];

      for(int var14 = 0; var14 < 3; ++var14) {
         var13[var14][0] = (var11[var14][0] + (var12[var14][0] - var11[var14][0]) * var2) * var9;
         var13[var14][1] = (var11[var14][1] + (var12[var14][1] - var11[var14][1]) * var2) * var7;
      }

      int var42 = var4 ? 5 : 4;
      double[] var15 = new double[]{(double)-18.0F, (double)-48.0F, (double)-78.0F, (double)-108.0F, (double)-132.0F};
      double[] var16 = new double[]{(double)1.0F, 0.95, 0.85, 0.72, 0.6};
      double var17 = (double)this.f0017.m2298() * var7 * (var4 ? 0.95 : 0.8);
      double[][] var19 = new double[var42][2];
      double[] var20 = var13[2];

      for(int var21 = 0; var21 < var42; ++var21) {
         double var22 = Math.toRadians(var15[var21] + ((double)(-96 - var21 * 2) - var15[var21]) * var2);
         double var24 = var16[var21] * var17 * ((double)1.0F - (double)0.5F * var2);
         var19[var21][0] = var20[0] + Math.cos(var22) * var24;
         var19[var21][1] = var20[1] + Math.sin(var22) * var24;
      }

      float var43 = this.f0033;
      boolean var44 = this.f1943.equals(f2526);
      String var45 = this.f1943;
      int var25 = -1;
      switch (var45.hashCode()) {
         case -440373695:
            if (var45.equals(f2526)) {
               var25 = 2;
            }
            break;
         case 2424310:
            if (var45.equals(f6310)) {
               var25 = 1;
            }
            break;
         case 68884316:
            if (var45.equals(f5359)) {
               var25 = 0;
            }
      }

      float var10000;
      switch (var25) {
         case 0 -> var10000 = this.f5394 * 0.45F;
         case 1 -> var10000 = this.f5394 * 0.22F;
         case 2 -> var10000 = this.f5394 * 0.45F;
         default -> var10000 = this.f5394 * 0.9F;
      }

      float var23 = var10000;
      int var46 = this.f2986[1];
      var25 = this.f2986[0];
      int var26 = C0067.m0399(C0067.m2493(var46, var43 * 0.8F), var23);
      int var27 = C0067.m0399(C0067.m2493(C0067.m0957(var46, -16777216, 0.35F), var43), var23);

      for(int var28 = 0; var28 < var42 - 1; ++var28) {
         double[] var29 = var19[var28];
         double[] var30 = var19[var28 + 1];
         double[] var31 = new double[]{(var29[0] + var30[0]) / (double)2.0F + (var20[0] - (var29[0] + var30[0]) / (double)2.0F) * 0.24, (var29[1] + var30[1]) / (double)2.0F + (var20[1] - (var29[1] + var30[1]) / (double)2.0F) * 0.24};
         this.m1838(var1, var20, var29, var31, var26, var27, var27, var44);
         this.m1838(var1, var20, var31, var30, var26, var27, var27, var44);
      }

      double[] var48 = new double[]{0.02 * var7, -0.62 * var7 * ((double)1.0F - 0.3 * var2)};
      double[] var49 = var19[var42 - 1];
      double[] var50 = new double[]{(var49[0] + var48[0]) / (double)2.0F + 0.05 * var7, (var49[1] + var48[1]) / (double)2.0F + 0.05 * var7};
      this.m1838(var1, var13[0], var20, var50, var26, var26, var27, var44);
      this.m1838(var1, var20, var49, var50, var26, var27, var27, var44);
      this.m1838(var1, var13[0], var50, var48, var26, var27, var27, var44);
      this.m1838(var1, var13[0], var13[1], var20, var26, var26, var26, var44);
      boolean var51 = this.f1943.equals(f6310) || this.f1943.equals(f2526) || this.f5243.m0946();
      int var32 = C0067.m0399(C0067.m2493(var25, var43), this.f5394);
      int var33 = C0067.m0399(C0067.m0957(var46, -1, 0.4F), this.f5394);

      for(int var34 = 0; var34 < 2; ++var34) {
         this.m0959(var1, var13[var34], var13[var34 + 1], 0.04 * var7, var32, var51, var33);
      }

      for(int var52 = 0; var52 < var42; ++var52) {
         this.m0959(var1, var20, var19[var52], 0.022 * var7, var32, var51, var33);
      }

      double[] var53 = new double[]{var20[0] + 0.02 * var7, var20[1] + 0.16 * var7};
      double[] var35 = new double[]{var20[0] - 0.035 * var7, var20[1]};
      double[] var36 = new double[]{var20[0] + 0.05 * var7, var20[1] - 0.01 * var7};
      this.m1838(var1, var35, var36, var53, var32, var32, C0067.m0957(var32, -1, 0.3F), false);
      if (var4) {
         for(int var37 = 1; var37 <= 4; ++var37) {
            double[] var38 = m1127(var13, (double)var37 / (double)5.0F);
            double[] var39 = new double[]{var38[0] - 0.03 * var7, var38[1]};
            double[] var40 = new double[]{var38[0] + 0.03 * var7, var38[1]};
            double[] var41 = new double[]{var38[0] + 0.01 * var7, var38[1] + 0.09 * var7};
            this.m1838(var1, var39, var40, var41, var32, var32, C0067.m0957(var32, this.f2986[1], 0.5F), false);
         }
      }

      double[] var54 = var19[0];
      return new double[]{var1.m1151(var54[0], var54[1]), var1.m0001(var54[0], var54[1]), var1.m2038(var54[0], var54[1])};
   }

   private static double[] m1127(double[][] var0, double var1) {
      double var3 = var1 * (double)2.0F;
      int var5 = Math.min(1, (int)Math.floor(var3));
      double var6 = var3 - (double)var5;
      return new double[]{var0[var5][0] + (var0[var5 + 1][0] - var0[var5][0]) * var6, var0[var5][1] + (var0[var5 + 1][1] - var0[var5][1]) * var6};
   }

   private void m0959(com_sakura_ROOT.modules.C0451 var1, double[] var2, double[] var3, double var4, int var6, boolean var7, int var8) {
      if (var7) {
         C0327.m2492(var1.m1151(var2[0], var2[1]), var1.m0001(var2[0], var2[1]), var1.m2038(var2[0], var2[1]), var1.m1151(var3[0], var3[1]), var1.m0001(var3[0], var3[1]), var1.m2038(var3[0], var3[1]), (float)(var4 * 1.6), var8);
      } else {
         this.m1160(var1, var2[0], var2[1], var3[0], var3[1], var4, var6);
      }

   }

   private double[] m2543(com_sakura_ROOT.modules.C0451 var1, double var2, boolean var4, float var5, float var6) {
      double var7 = (double)(this.f5653.m2298() * this.f2841.m2298());
      double var9 = (var4 ? 0.8 : 0.9) * var7 * ((double)1.0F - 0.35 * var2) * (double)this.f0017.m2298();
      double var11 = (var4 ? 0.6 : 0.7) * var7 * ((double)1.0F - 0.35 * var2) * (double)this.f0017.m2298();
      byte var13 = 14;
      boolean var14 = this.f1943.equals(f2526) || this.f1943.equals(f6310);
      String var16 = this.f1943;
      byte var17 = -1;
      switch (var16.hashCode()) {
         case -440373695:
            if (var16.equals(f2526)) {
               var17 = 2;
            }
            break;
         case 2424310:
            if (var16.equals(f6310)) {
               var17 = 1;
            }
            break;
         case 68884316:
            if (var16.equals(f5359)) {
               var17 = 0;
            }
      }

      float var10000;
      switch (var17) {
         case 0 -> var10000 = this.f5394 * 0.4F;
         case 1 -> var10000 = this.f5394 * 0.3F;
         case 2 -> var10000 = this.f5394 * 0.4F;
         default -> var10000 = this.f5394 * (var4 ? 0.95F : 0.6F);
      }

      float var15 = var10000;
      double[] var35 = null;

      for(int var36 = 0; var36 < 2; ++var36) {
         boolean var18 = var36 == 0;
         double var19 = var18 ? (double)4.0F : (double)-82.0F;
         double var21 = var18 ? (double)86.0F : (double)-6.0F;
         double var23 = var18 ? var9 : var11;
         double[][] var25 = new double[var13 + 1][2];

         for(int var26 = 0; var26 <= var13; ++var26) {
            double var27 = (double)var26 / (double)var13;
            double var29 = Math.toRadians(var19 + (var21 - var19) * var27);
            double var31;
            if (var4) {
               var31 = var23 * Math.pow(Math.sin(Math.PI * var27), 0.55) * (var18 ? (double)0.75F + (double)0.25F * var27 : (double)1.0F - 0.2 * var27);
            } else {
               double var33 = var18 ? 0.35 : 0.7;
               var31 = var23 * Math.pow(Math.sin(Math.PI * var27), 0.8) * (0.6 + 0.4 * Math.exp(-Math.pow((var27 - var33) / (double)0.25F, (double)2.0F)));
            }

            var25[var26][0] = Math.cos(var29) * var31;
            var25[var26][1] = Math.sin(var29) * var31;
         }

         double[] var37 = new double[]{(double)0.0F, (double)0.0F};

         for(int var38 = 0; var38 < var13; ++var38) {
            float var28 = (float)var38 / (float)var13;
            int var46 = this.f2986[0];
            int var30 = this.f2986[1];
            if (this.f4800.m0946() || !var4) {
               float var48 = (float)Math.sin((double)(var5 * 2.0F) + (double)var38 * 0.4 + (double)var36 * (double)1.5F) * 0.12F;
               var46 = C0067.m2040(var46, var48);
               var30 = C0067.m2040(var30, -var48);
            }

            int var49 = C0067.m0399(C0067.m2493(var4 ? var30 : var46, this.f0033 * 0.85F), var15);
            int var32 = C0067.m0399(C0067.m2493(var4 ? var46 : var30, this.f0033), var15);
            if (var4) {
               var49 = C0067.m0399(C0067.m2493(this.f2986[1], this.f0033), var15);
               var32 = C0067.m0399(C0067.m2493(this.f2986[0], this.f0033), var15);
            }

            this.m1838(var1, var37, var25[var38], var25[var38 + 1], var49, var32, var32, var14);
         }

         if (var4 && this.f1943.equals(f5755)) {
            int var40 = C0067.m0399(C0067.m2493(this.f2986[1], this.f0033), this.f5394);

            for(int var43 = 0; var43 < var13; ++var43) {
               this.m1160(var1, var25[var43][0], var25[var43][1], var25[var43 + 1][0], var25[var43 + 1][1], 0.03 * var7, var40);
            }

            for(int var44 = 2; var44 < var13 - 1; var44 += 3) {
               double var47 = var25[var44][0] * 0.9;
               double var50 = var25[var44][1] * 0.9;
               C0327.m1911(C0760.b, var1.m1151(var47, var50), var1.m0001(var47, var50), var1.m2038(var47, var50), (float)(0.05 * var7), 0.0F, C0067.m0399(-1, this.f5394 * 0.9F), false);
            }
         } else {
            int var39 = C0067.m0399(C0067.m0957(this.f2986[1], -1, 0.5F), this.f5394 * 0.85F);

            for(int var41 = 0; var41 < var13; ++var41) {
               C0327.m2492(var1.m1151(var25[var41][0], var25[var41][1]), var1.m0001(var25[var41][0], var25[var41][1]), var1.m2038(var25[var41][0], var25[var41][1]), var1.m1151(var25[var41 + 1][0], var25[var41 + 1][1]), var1.m0001(var25[var41 + 1][0], var25[var41 + 1][1]), var1.m2038(var25[var41 + 1][0], var25[var41 + 1][1]), (float)(0.012 * var7), var39);
            }

            for(int var42 = 3; var42 < var13; var42 += 4) {
               C0327.m2492(var1.m1151((double)0.0F, (double)0.0F), var1.m0001((double)0.0F, (double)0.0F), var1.m2038((double)0.0F, (double)0.0F), var1.m1151(var25[var42][0] * 0.85, var25[var42][1] * 0.85), var1.m0001(var25[var42][0] * 0.85, var25[var42][1] * 0.85), var1.m2038(var25[var42][0] * 0.85, var25[var42][1] * 0.85), (float)(0.006 * var7), C0067.m0399(var39, 0.5F));
            }
         }

         if (var18) {
            double[] var45 = var25[var13 / 2];
            var35 = new double[]{var1.m1151(var45[0], var45[1]), var1.m0001(var45[0], var45[1]), var1.m2038(var45[0], var45[1])};
         }
      }

      return var35;
   }

   private void m1695(Deque var1, double var2) {
      int var4 = var1.size();
      if (var4 >= 2) {
         double[] var5 = new double[var4];
         double[] var6 = new double[var4];
         double[] var7 = new double[var4];
         float[] var8 = new float[var4];
         int[] var9 = new int[var4];
         int var10 = 0;

         for(double[] var12 : var1) {
            float var13 = (float)var10 / (float)(var4 - 1);
            var5[var10] = var12[0];
            var6[var10] = var12[1];
            var7[var10] = var12[2];
            var8[var10] = (float)(0.12 * (double)this.f5653.m2298() * (double)var13);
            var9[var10] = C0067.m0399(C0067.m0957(this.f2986[1], -1, 0.3F), var13 * var13 * 0.8F);
            ++var10;
         }

         C0327.m2274(var5, var6, var7, var4, var8, var9, C0760.a);
      }
   }

   private void m3235(double[] var1, com_sakura_ROOT.modules.C0451 var2, float var3, boolean var4) {
      String var5 = this.m2234();
      if (!var5.equals(f0695) && (C0834.m1358() || this.f2782.size() <= 80)) {
         double var6 = (double)(this.f2760.m2298() * 6.0F * var3);
         int var8 = (int)var6 + (this.f6468.nextDouble() < var6 - (double)((int)var6) ? 1 : 0);
         if (var4) {
            var8 += 5;
         }

         for(int var9 = 0; var9 < var8; ++var9) {
            C0241 var10 = new C0241();
            byte var12 = -1;
            switch (var5.hashCode()) {
               case -1907807159:
                  if (var5.equals(f2892)) {
                     var12 = 1;
                  }
                  break;
               case -226414512:
                  if (var5.equals(f6872)) {
                     var12 = 0;
                  }
                  break;
               case 2581923:
                  if (var5.equals(f3911)) {
                     var12 = 3;
                  }
                  break;
               case 2079095436:
                  if (var5.equals(f4055)) {
                     var12 = 2;
                  }
            }

            C0760 var10001;
            switch (var12) {
               case 0:
               case 1:
                  var10001 = C0760.h;
                  break;
               case 2:
                  var10001 = C0760.b;
                  break;
               case 3:
                  var10001 = C0760.g;
                  break;
               default:
                  var10001 = C0760.l;
            }

            var10.f5660 = var10001;
            double var11 = 0.3 + this.f6468.nextDouble() * 0.7;
            var10.f2710 = var2.wDWMeva5cgdUV6z5tSnGK + (var1[0] - var2.wDWMeva5cgdUV6z5tSnGK) * var11 + (this.f6468.nextDouble() - (double)0.5F) * 0.15;
            var10.f1535 = var2.SKxTJrhmQxNGzQfG + (var1[1] - var2.SKxTJrhmQxNGzQfG) * var11 + (this.f6468.nextDouble() - (double)0.5F) * 0.15;
            var10.f4039 = var2.vH4szHq34vyt753 + (var1[2] - var2.vH4szHq34vyt753) * var11 + (this.f6468.nextDouble() - (double)0.5F) * 0.15;
            var10.f5211 = (this.f6468.nextDouble() - (double)0.5F) * 0.4;
            var10.f0528 = var5.equals(f4055) ? 0.6 + this.f6468.nextDouble() : (var4 ? -0.8 : -0.1);
            var10.f4740 = (this.f6468.nextDouble() - (double)0.5F) * 0.4;
            var10.f3370 = 0.9F + this.f6468.nextFloat() * 0.9F;
            var10.f8113 = (float)((var5.equals(f6872) ? 0.16 : 0.1) * (double)this.f5653.m2298() * (0.7 + this.f6468.nextDouble() * 0.6));
            var10.f6615 = this.f6468.nextFloat() * 6.28F;
            var10.f0231 = (this.f6468.nextFloat() - 0.5F) * (float)(var5.equals(f6872) ? 3 : 8);
            var10.f4949 = this.f6468.nextFloat();
            this.f2782.add(var10);
         }

         while(this.f2782.size() > Math.min(400, C0834.m2285())) {
            this.f2782.remove(0);
         }

      }
   }

   private void m1337(float var1) {
      String var2 = this.m2234();
      boolean var3 = var2.equals(f4055);
      Iterator var4 = this.f2782.iterator();

      while(var4.hasNext()) {
         C0241 var5 = (C0241)var4.next();
         if (!var5.m0657(var1, var3 ? -0.6F : (var2.equals(f6872) ? 0.5F : 0.9F), false)) {
            var4.remove();
         } else {
            if (var2.equals(f6872)) {
               var5.f5211 += Math.sin((double)(var5.f1581 * 3.0F + var5.f4949 * 6.0F)) * (double)var1 * 0.8;
            }

            int var6 = var3 ? C0067.m0957(this.f2986[1], -8090, var5.f4949) : (var2.equals(f6872) ? C0067.m0957(this.f2986[0], -1, 0.5F) : C0067.m0957(this.f2986[1], -1, 0.35F));
            int var7 = C0067.m0399(var6, var5.m2568());
            boolean var8 = !var2.equals(f6872);
            if (var3) {
               C0327.m1911(C0760.a, var5.f2710, var5.f1535, var5.f4039, var5.f8113 * 3.0F, 0.0F, C0067.m0399(var7, 0.5F), true);
            }

            C0327.m1911(var5.f5660, var5.f2710, var5.f1535, var5.f4039, var5.f8113, var5.f6615, var7, var8);
         }
      }

   }

   static {
      f5108 = f8269[0];
      f3449 = f8269[1];
      f1795 = f8269[2];
      f6541 = f8269[3];
      f6360 = f8269[4];
      f0945 = f8269[5];
      f7457 = f8269[6];
      f5854 = f8269[7];
      f4605 = f8269[8];
      f2745 = f8269[9];
      f6469 = f8269[10];
      LJtgSYHSuwtZpBHWRK = f8269[11];
      f5718 = f8269[12];
      f3288 = f8269[13];
      f1098 = f8269[14];
      f2130 = f8269[15];
      f1477 = f8269[16];
      f7507 = f8269[17];
      f4518 = f8269[18];
      f2676 = f8269[19];
      f0022 = f8269[20];
      f2473 = f8269[21];
      f7992 = f8269[22];
      f5715 = f8269[23];
      f0533 = f8269[24];
      f2903 = f8269[25];
      f0006 = f8269[26];
      f1657 = f8269[27];
      f6903 = f8269[28];
      f6396 = f8269[29];
      f7422 = f8269[30];
      f0914 = f8269[31];
      f3314 = f8269[32];
      f2228 = f8269[33];
      f4450 = f8269[34];
      f6506 = f8269[35];
      f6524 = f8269[36];
      f8193 = f8269[37];
      f0663 = f8269[38];
      f4801 = f8269[39];
      f8359 = f8269[40];
      f3105 = f8269[41];
      f4963 = f8269[42];
      f2658 = f8269[43];
      f7408 = f8269[44];
      f1290 = f8269[45];
      f0803 = f8269[46];
      f0553 = f8269[47];
      f3094 = f8269[48];
      f7442 = f8269[49];
      f0853 = f8269[50];
      f3197 = f8269[51];
      f5459 = f8269[52];
      f6999 = f8269[53];
      f4267 = f8269[54];
      f7868 = f8269[55];
      f1201 = f8269[56];
      f0593 = f8269[57];
      f8428 = f8269[58];
      f1546 = f8269[59];
      f1170 = f8269[60];
      f2217 = f8269[61];
      f4687 = f8269[62];
      f4321 = f8269[63];
      f0349 = f8269[64];
      f5160 = f8269[65];
      f2387 = f8269[66];
      f8091 = f8269[67];
      f6146 = f8269[68];
      f2988 = f8269[69];
      f1308 = f8269[70];
      f6624 = f8269[71];
      f5530 = f8269[72];
      f3092 = new String[]{f5108, f3449, f1795, f6541, f6360, f0945, f7457, f5854, f4605, f2745, f6469, LJtgSYHSuwtZpBHWRK, f5718, f3288, f1098, f2130, f1477, f7507, f4518, f2676, f0022, f2473, f7992, f5715, f0533, f2903, f0006, f1657, f6903, f6396, f7422, f0914, f3314, f2228, f4450, f6506, f6524, f8193, f0663, f4801, f8359, f3105, f4963, f2658, f7408, f1290, f0803, f0553, f3094, f7442, f0853, f3197, f5459, f6999, f4267, f7868, f1201, f0593, f8428, f1546, f1170, f2217, f4687, f4321, f0349, f5160, f2387, f8091, f6146, f2988, f1308, f6624, f5530};
      f4079 = f3092[0];
      f1028 = f3092[1];
      f0236 = f3092[2];
      f1214 = f3092[3];
      f7214 = f3092[4];
      f7722 = f3092[5];
      f2638 = f3092[6];
      f5456 = f3092[7];
      f0282 = f3092[8];
      f7941 = f3092[9];
      f3989 = f3092[10];
      f3438 = f3092[11];
      f1043 = f3092[12];
      f4919 = f3092[13];
      f4574 = f3092[14];
      f5834 = f3092[15];
      f8250 = f3092[16];
      f7556 = f3092[17];
      f6503 = f3092[18];
      f1915 = f3092[19];
      f7253 = f3092[20];
      f7814 = f3092[21];
      f3211 = f3092[22];
      f3807 = f3092[23];
      f3765 = f3092[24];
      f2775 = f3092[25];
      f6475 = f3092[26];
      f2091 = f3092[27];
      KuyBMLYPpoRbxfgBLKyv = f3092[28];
      f1975 = f3092[29];
      f4560 = f3092[30];
      f1697 = f3092[31];
      f6017 = f3092[32];
      f6265 = f3092[33];
      f7815 = f3092[34];
      f5032 = f3092[35];
      f7472 = f3092[36];
      f6325 = f3092[37];
      f1228 = f3092[38];
      f1366 = f3092[39];
      f1866 = f3092[40];
      f5597 = f3092[41];
      f3411 = f3092[42];
      f3400 = f3092[43];
      f8278 = f3092[44];
      f6815 = f3092[45];
      f8099 = f3092[46];
      vZEXpcsPiggbi = f3092[47];
      f4763 = f3092[48];
      f5755 = f3092[49];
      f5359 = f3092[50];
      f6310 = f3092[51];
      f2526 = f3092[52];
      f6138 = f3092[53];
      f1717 = f3092[54];
      f0491 = f3092[55];
      f6854 = f3092[56];
      f2373 = f3092[57];
      f6511 = f3092[58];
      f1275 = f3092[59];
      f0695 = f3092[60];
      f6872 = f3092[61];
      f6683 = f3092[62];
      f4055 = f3092[63];
      f2892 = f3092[64];
      f3911 = f3092[65];
      f3727 = f3092[66];
      f0105 = f3092[67];
      f3998 = f3092[68];
      f3788 = f3092[69];
      f5996 = f3092[70];
      f2066 = f3092[71];
      f3492 = f3092[72];
   }

   // $FF: synthetic method
   private static int m0885(int var0) {
      return var0 ^ 77138487;
   }

   // $FF: synthetic method
   private static int m0969(int var0) {
      return var0 ^ -944557039;
   }

   // $FF: synthetic method
   private static int m1164(int var0) {
      return var0 ^ 854833917;
   }
}
