package com.sakura.modules;

import com.sakura.worldutil.C0737;
import com.sakura.internal.C0729;
import com.sakura.util.C1004;
import com.sakura.events.Events;
import com.sakura.render.C0574;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import java.util.Locale;
import net.minecraft.class_10151;
import net.minecraft.class_279;
import net.minecraft.class_310;
import net.minecraft.class_9920;
import net.minecraft.class_9960;

public class C0474 extends C0551 {
   public static C0474 f4228;
   private final C1004 f7715;
   private final C1004 f1266;
   // $FF: synthetic field
   private static final String[] f2835;
   // $FF: synthetic field
   private static final String f0419;
   // $FF: synthetic field
   private static final String f0992;
   // $FF: synthetic field
   private static final String ZoGFNbtUjvixbofiZBGm;
   // $FF: synthetic field
   private static final String f6034;
   // $FF: synthetic field
   private static final String f6983;
   // $FF: synthetic field
   private static final String f5847;
   // $FF: synthetic field
   private static final String f0951;
   // $FF: synthetic field
   private static final String f0037;
   // $FF: synthetic field
   private static final String f3169;
   // $FF: synthetic field
   private static final String f4381;
   // $FF: synthetic field
   private static final String f4766;
   // $FF: synthetic field
   private static final String f2851;
   // $FF: synthetic field
   private static final String f2355;
   // $FF: synthetic field
   private static final String f5374;
   // $FF: synthetic field
   private static final String f8487;
   // $FF: synthetic field
   private static final String f3292;
   // $FF: synthetic field
   private static final String f3145;
   // $FF: synthetic field
   private static final String f3830;
   // $FF: synthetic field
   private static final String f5844;
   // $FF: synthetic field
   private static final String f1821;
   // $FF: synthetic field
   private static final int f7539 = 189936142;
   // $FF: synthetic field
   private static final String[] f0579 = new String[]{"Color Grading", "Color filters including Vibrant, Cinematic and Noir", "Preset", "Vibrant", "Cinematic", "Warm", "Cold", "Noir", "Dreamy", "Sunset", "Visibility", "Always", "Night Only", "Day Only", "grading-vulkan", "[Sakura] Color Grading is unavailable with VulkanMod because its renderer does not support custom post-effect targets. Other modules remain available.", "grading_\u0001", "grading-error", "[Sakura] Color Grading error; effect skipped: \u0001", "Color Grading application error"};
   // $FF: synthetic field
   private static final String f6726;
   // $FF: synthetic field
   private static final String f2220;
   // $FF: synthetic field
   private static final String f3980;
   // $FF: synthetic field
   private static final String f3933;
   // $FF: synthetic field
   private static final String f7024;
   // $FF: synthetic field
   private static final String f1916;
   // $FF: synthetic field
   private static final String f5172;
   // $FF: synthetic field
   private static final String f3132;
   // $FF: synthetic field
   private static final String f0018;
   // $FF: synthetic field
   private static final String f6403;
   // $FF: synthetic field
   private static final String f6656;
   // $FF: synthetic field
   private static final String f6480;
   // $FF: synthetic field
   private static final String f3954;
   // $FF: synthetic field
   private static final String f5705;
   // $FF: synthetic field
   private static final String f1166;
   // $FF: synthetic field
   private static final String f2971;
   // $FF: synthetic field
   private static final String f2939;
   // $FF: synthetic field
   private static final String f7781;
   // $FF: synthetic field
   private static final String f5376;
   // $FF: synthetic field
   private static final String f7135;

   public C0474() {
      super(f0419, f0992, C0418.b, C0574.k);
      this.f7715 = (C1004)this.m1867(new C1004(ZoGFNbtUjvixbofiZBGm, f6034, new String[]{f6034, f6983, f5847, f0951, f0037, f3169, f4381}));
      this.f1266 = (C1004)this.m1867(new C1004(f4766, f2851, new String[]{f2851, f2355, f5374}));
      f4228 = this;
   }

   public String m1624() {
      return (String)this.f7715.m1445();
   }

   public void m1265(String var1) {
      for(String var3 : this.f7715.m1985()) {
         if (var3.equalsIgnoreCase(var1)) {
            this.f7715.m1314(var3);
            return;
         }
      }

   }

   public static void m2895(class_310 var0, class_9920 var1) {
      if (f4228 != null && f4228.m1868() && m2996(var0)) {
         if (!C0737.m0004()) {
            C0737.m0665(f8487, f3292);
         } else if (var0.method_1522() != null && var1 != null) {
            try {
               class_10151 var10000 = var0.method_62887();
               String var10001 = (String)f4228.f7715.m1445();
               class_279 var2 = var10000.method_62941(Events.m2817(var10001.toLowerCase(Locale.ROOT).makeConcatWithConstants<invokedynamic>(var10001.toLowerCase(Locale.ROOT))), class_9960.field_53902);
               if (var2 != null) {
                  var2.method_1258(var0.method_1522(), var1);
               }
            } catch (Throwable var3) {
               C0737.m0665(f3830, String.valueOf(var3).makeConcatWithConstants<invokedynamic>(String.valueOf(var3)));
               Events.f4280.debug(f1821, var3);
            }

         }
      }
   }

   private static boolean m2996(class_310 var0) {
      String var1 = (String)f4228.f1266.m1445();
      if (!var1.equalsIgnoreCase(f2851) && var0.field_1687 != null) {
         long var2 = var0.field_1687.method_8532() % 24000L;
         boolean var4 = var2 >= 12600L && var2 <= 23400L;
         return var1.equalsIgnoreCase(f2355) ? var4 : !var4;
      } else {
         return true;
      }
   }

   static {
      f6726 = f0579[0];
      f2220 = f0579[1];
      f3980 = f0579[2];
      f3933 = f0579[3];
      f7024 = f0579[4];
      f1916 = f0579[5];
      f5172 = f0579[6];
      f3132 = f0579[7];
      f0018 = f0579[8];
      f6403 = f0579[9];
      f6656 = f0579[10];
      f6480 = f0579[11];
      f3954 = f0579[12];
      f5705 = f0579[13];
      f1166 = f0579[14];
      f2971 = f0579[15];
      f2939 = f0579[16];
      f7781 = f0579[17];
      f5376 = f0579[18];
      f7135 = f0579[19];
      f2835 = new String[]{f6726, f2220, f3980, f3933, f7024, f1916, f5172, f3132, f0018, f6403, f6656, f6480, f3954, f5705, f1166, f2971, f2939, f7781, f5376, f7135};
      f0419 = f2835[0];
      f0992 = f2835[1];
      ZoGFNbtUjvixbofiZBGm = f2835[2];
      f6034 = f2835[3];
      f6983 = f2835[4];
      f5847 = f2835[5];
      f0951 = f2835[6];
      f0037 = f2835[7];
      f3169 = f2835[8];
      f4381 = f2835[9];
      f4766 = f2835[10];
      f2851 = f2835[11];
      f2355 = f2835[12];
      f5374 = f2835[13];
      f8487 = f2835[14];
      f3292 = f2835[15];
      f3145 = f2835[16];
      f3830 = f2835[17];
      f5844 = f2835[18];
      f1821 = f2835[19];
   }

   // $FF: synthetic method
   private static CallSite m2740(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f2835[var3] + var4;
   }

   // $FF: synthetic method
   private static int m0846(int var0) {
      return var0 ^ -2023371706;
   }
}
