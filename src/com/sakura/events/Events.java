package com.sakura.events;

import com.sakura.screens.C0239;
import com.sakura.screens.C0647;
import com.sakura.config.C0525;
import com.sakura.worldutil.C0039;
import com.sakura.worldutil.C0683;
import com.sakura.internal.C0900;
import com.sakura.modules.C0005;
import com.sakura.modules.C0043;
import com.sakura.modules.C0066;
import com.sakura.modules.C0302;
import com.sakura.modules.C0382;
import com.sakura.modules.C0386;
import com.sakura.modules.C0567;
import com.sakura.modules.C0612;
import com.sakura.modules.C0636;
import com.sakura.modules.C0728;
import com.sakura.modules.C0734;
import com.sakura.modules.C0771;
import com.sakura.modules.C0814;
import com.sakura.modules.C0825;
import com.sakura.modules.C0985;
import com.sakura.render.C0327;
import com.sakura.render.C0692;
import com.sakura.shaders.C1039;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.fabric.api.event.client.player.ClientPlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.class_1263;
import net.minecraft.class_1269;
import net.minecraft.class_1747;
import net.minecraft.class_2338;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class Events {
   public static final String f5018;
   public static final Logger f4280;
   private static C0043 f0791;
   private static C0692 f0915;
   private static C0525 f4696;
   private static boolean f2117;
   private static long f0751;
   private static boolean f5884;
   // $FF: synthetic field
   private static final String[] f6377;
   // $FF: synthetic field
   private static final String f1064;
   // $FF: synthetic field
   private static final String f4237;
   // $FF: synthetic field
   private static final String f7224;
   // $FF: synthetic field
   private static final String f5883;
   // $FF: synthetic field
   private static final String f7774;
   // $FF: synthetic field
   private static final String f7327;
   // $FF: synthetic field
   private static final String f5478;
   // $FF: synthetic field
   private static final String f7554;
   // $FF: synthetic field
   private static final String f8328;
   // $FF: synthetic field
   private static final String f1615;
   // $FF: synthetic field
   private static final String f3175;
   // $FF: synthetic field
   private static final String f0991;
   // $FF: synthetic field
   private static final String f3088;
   // $FF: synthetic field
   private static final String f7297;
   // $FF: synthetic field
   private static final String[] f3750 = C0900.m0851("5BWcU58HNWRihnpSp2TuZ0GvmelDyyQbAJgj1wqDp5Oz/0RW66mUaMryW5Ot6H7z/6fG0rkTnSGX/OVGMW9jE8N6SKSJY//C5egTk578na5GsfCoVO8N4HLnHBQam4khXPmJKwt43pKS7IjOMfZ/vugJp5Q6uziZCghHbfG+YnuL5nqjMUQL+VsGdHfjI2p/35KgTQflFgyvDormNCE2MZxbtxng+oQyN+XjqecXqfqsJKOsbdHRbQhCGVRT0PIUFkqRF8CPq6ojgzWpk60ovRpWB0VkoS7qGf+y0EnZ3QqS7Mys/nUIv4hEIWrMCUETyRnaynTYmXBTw08hXCOEoRxS68dP4T47pvOCMVBvCmRnzA69Eijl8LzjCbG/xdlLa5vE62Gm7GBlboNtk7mPXSnaCsFGaK7rrRnfw4gysOQa+BObVhodFGY+PiX8L6wYH3wE2k1IzlNHrMQ/g0OL1ysKpHmbb5nbINFCFWG89eTZi0BwHiIB+ze11fTPwSy4HMnTWjxNOQ4ZlXWrtc1Xm4xe4NDrOAS02ZHowUhvwlDY7gnh6Zl+rGFb6iQ37NVmcDdskbVVq9736Zjv8TWbeufv4ZIwAyrqZQZgHtowiyC+2eCriT9bSS5N4dYAJtWWl67HeWru5tOlnMwiBaY9J68IYGQjPDrEoJB1a5x95adr93gwk4rF15/QkQzctl4wWtz5yd3CgoJhraR0V1mgZfLpS7g25pmkLgksc0K2vMRYigWQcQ8oTdqnlHH4gKWj0gcNevRmQBStinMmSFfLZgzzhkT/hBAiQBFWDXmCb1g9dlZJqEnwrhqN/yCqPlFLqdmSp2J9ftjodw48Iw487LjR");
   // $FF: synthetic field
   private static final String f1024;
   // $FF: synthetic field
   private static final String f3850;
   // $FF: synthetic field
   private static final String f0509;
   // $FF: synthetic field
   private static final String f6522;
   // $FF: synthetic field
   private static final String f1976;
   // $FF: synthetic field
   private static final String f3157;
   // $FF: synthetic field
   private static final String f8456;
   // $FF: synthetic field
   private static final String f4277;
   // $FF: synthetic field
   private static final String f1683;
   // $FF: synthetic field
   private static final String f5643;
   // $FF: synthetic field
   private static final String f1782;
   // $FF: synthetic field
   private static final String f5454;
   // $FF: synthetic field
   private static final String f3333;
   // $FF: synthetic field
   private static final String f6192;

   private Events() {
   }

   public static class_2960 m2817(String var0) {
      return class_2960.method_60655(f1064, var0);
   }

   public static C0043 m2115() {
      return f0791;
   }

   public static C0692 m1148() {
      return f0915;
   }

   public static C0066 m1189() {
      return (C0066)f0791.m0009(C0066.class);
   }

   public static void m2384() {
      f0791 = new C0043();
      f0915 = new C0692((C0066)f0791.m0009(C0066.class));
      f4696 = new C0525(f0791);
      f5884 = true;
      f4696.m0792();
      f5884 = false;
      f2117 = false;
      m1189().m0099();
      ClientTickEvents.END_CLIENT_TICK.register((ClientTickEvents.EndTick)(var0) -> {
         if (var0.field_1724 != null && var0.field_1687 != null) {
            C0039.m0792();

            for(C0985 var2 : f0791.m1985()) {
               if (var2.m1868()) {
                  try {
                     var2.m1252();
                  } catch (RuntimeException var4) {
                     f4280.error(f3088, var2.m2433(), var4);
                  }
               }
            }

            if (f2117 && System.currentTimeMillis() - f0751 > m2215()) {
               m3337();
            }

         }
      });
      WorldRenderEvents.END_MAIN.register((WorldRenderEvents.EndMain)(var0) -> {
         class_310 var1 = class_310.method_1551();
         if (var1.field_1687 != null && var1.field_1724 != null) {
            try {
               float var2 = var1.method_61966().method_60637(true);
               C0327.m1285(var0);

               for(C0985 var4 : f0791.m1985()) {
                  if (var4.m1868()) {
                     try {
                        var4.m0925(var0, var2);
                     } catch (RuntimeException var15) {
                        f4280.error(f1615, var4.m2433(), var15);
                     }
                  }
               }
            } catch (Throwable var16) {
               f4280.error(f0991, var16);
            } finally {
               try {
                  C0327.m0792();
               } catch (Throwable var14) {
                  f4280.error(f3175, var14);
               }

            }

         }
      });
      HudElementRegistry.addLast(m2817(f4237), (var0, var1) -> {
         class_310 var2 = class_310.method_1551();
         if (var2.field_1724 != null && !var2.field_1690.field_1842 && !(var2.field_1755 instanceof C0647)) {
            if (!C0302.m1451()) {
               float var3 = var1.method_60637(true);
               C1039.f0049 = 1.0F;
               boolean var4 = C0728.m1451();

               for(C0985 var6 : f0791.m1985()) {
                  if (var6.m1868() && (!var4 || !(var6 instanceof C0005))) {
                     try {
                        var6.m1804(var0, var3);
                     } catch (RuntimeException var8) {
                        f4280.error(f8328, var6.m2433(), var8);
                     }
                  }
               }

            }
         }
      });
      HudElementRegistry.addLast(m2817(f7224), (var0, var1) -> C0728.m3120(var0, false));
      HudElementRegistry.attachElementAfter(VanillaHudElements.SLEEP, m2817(f5883), (var0, var1) -> C0728.m3120(var0, true));
      HudElementRegistry.replaceElement(VanillaHudElements.HOTBAR, (var0) -> (var1, var2) -> {
            if (C0814.m1451()) {
               C0814.f1408.m1906(var1);
            } else {
               var0.render(var1, var2);
            }

         });
      HudElementRegistry.replaceElement(VanillaHudElements.BOSS_BAR, (var0) -> m0824(var0, f7554));
      HudElementRegistry.replaceElement(VanillaHudElements.SCOREBOARD, (var0) -> m0824(var0, f5478));
      HudElementRegistry.replaceElement(VanillaHudElements.CROSSHAIR, (var0) -> (var1, var2) -> {
            C0734 var3 = (C0734)f0791.m0009(C0734.class);
            if (!C0825.m0707(f7327) && (var3 == null || !var3.m1451())) {
               var0.render(var1, var2);
            }

         });
      AttackEntityCallback.EVENT.register((AttackEntityCallback)(var0, var1, var2, var3, var4) -> {
         if (var1.method_8608()) {
            C0039.m2892(var3);

            for(C0985 var6 : f0791.m1985()) {
               if (var6.m1868()) {
                  var6.m2892(var3);
               }
            }
         }

         return class_1269.field_5811;
      });
      UseBlockCallback.EVENT.register((UseBlockCallback)(var0, var1, var2, var3) -> {
         if (var1.method_8608() && var0 == class_310.method_1551().field_1724) {
            class_2338 var4 = var3.method_17777();
            boolean var5 = var1.method_8321(var4) instanceof class_1263;
            boolean var6 = var0.method_5998(var2).method_7909() instanceof class_1747;
            C0386.m3218(var4, var3.method_17780(), var5, var6);
            if (var6) {
               C0382.m2032((double)var4.method_10263() + (double)0.5F, (double)var4.method_10260() + (double)0.5F, 0.8F);
            }
         }

         return class_1269.field_5811;
      });
      ClientPlayerBlockBreakEvents.AFTER.register((ClientPlayerBlockBreakEvents.After)(var0, var1, var2, var3) -> {
         C0567 var4 = (C0567)f0791.m0009(C0567.class);
         if (var4 != null && var1 == class_310.method_1551().field_1724) {
            var4.m0208(var2, var3);
         }

         if (var1 == class_310.method_1551().field_1724) {
            C0382.m2032((double)var2.method_10263() + (double)0.5F, (double)var2.method_10260() + (double)0.5F, 1.0F);
         }

      });
      ClientPlayConnectionEvents.JOIN.register((ClientPlayConnectionEvents.Join)(var0, var1, var2) -> {
         C0039.m3171();
         C0612.m0099();
      });
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientLifecycleEvents.ClientStopping)(var0) -> {
         C0683.m2000();
         m3337();
      });
   }

   private static HudElement m0824(HudElement var0, String var1) {
      return (var2, var3) -> {
         if (!C0825.m0707(var1)) {
            var0.render(var2, var3);
         }

      };
   }

   public static void m0908(int var0) {
      class_310 var1 = class_310.method_1551();
      if (var1.field_1755 == null && var1.field_1724 != null && var0 != -1) {
         C0066 var2 = m1189();
         if (var0 != var2.m1025() && (var2.m1025() != -1 || var0 != 344)) {
            for(C0985 var4 : f0791.m1985()) {
               if (var4.m2510() && var4.m1025() == var0) {
                  var4.m1853();
               }

               if (var4.m1868()) {
                  try {
                     var4.m1381(var0);
                  } catch (RuntimeException var6) {
                     f4280.error(f7774, var4.m2433(), var6);
                  }
               }
            }

         } else {
            var1.method_1507(new C0239());
         }
      }
   }

   public static void m1543(C0985 var0) {
      if (!f5884) {
         C0771 var1 = (C0771)f0791.m0009(C0771.class);
         if (var1 != null && var1.m1868()) {
            var1.m1543(var0);
         }

         C0636.m1543(var0);
      }
   }

   public static void m2000() {
      if (!f5884) {
         if (!f2117) {
            f0751 = System.currentTimeMillis();
         }

         f2117 = true;
      }
   }

   public static void m3337() {
      if (f4696 != null) {
         f4696.m3171();
      }

      f2117 = false;
   }

   private static long m2215() {
      try {
         C0066 var0 = m1189();
         return var0 != null ? (long)(var0.f5773.m2298() * 1000.0F) : 2000L;
      } catch (RuntimeException var1) {
         return 2000L;
      }
   }

   static {
      f1024 = f3750[0];
      f3850 = f3750[1];
      f0509 = f3750[2];
      f6522 = f3750[3];
      f1976 = f3750[4];
      f3157 = f3750[5];
      f8456 = f3750[6];
      f4277 = f3750[7];
      f1683 = f3750[8];
      f5643 = f3750[9];
      f1782 = f3750[10];
      f5454 = f3750[11];
      f3333 = f3750[12];
      f6192 = f3750[13];
      f6377 = new String[]{f1024, f3850, f0509, f6522, f1976, f3157, f8456, f4277, f1683, f5643, f1782, f5454, f3333, f6192};
      f1064 = f6377[0];
      f4237 = f6377[1];
      f7224 = f6377[2];
      f5883 = f6377[3];
      f7774 = f6377[4];
      f7327 = f6377[5];
      f5478 = f6377[6];
      f7554 = f6377[7];
      f8328 = f6377[8];
      f1615 = f6377[9];
      f3175 = f6377[10];
      f0991 = f6377[11];
      f3088 = f6377[12];
      f7297 = f6377[13];
      f5018 = f1064;
      f4280 = LoggerFactory.getLogger(f7297);
   }
}
