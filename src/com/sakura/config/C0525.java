package com.sakura.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.sakura.gui.C0640;
import com.sakura.screens.C0239;
import com.sakura.internal.C1009;
import com.sakura.util.C0739;
import com.sakura.events.Events;
import com.sakura.modules.C0005;
import com.sakura.modules.C0043;
import com.sakura.modules.C0985;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.UUID;
import net.fabricmc.loader.api.FabricLoader;

public class C0525 {
   private static final Gson f6814;
   private final C0043 f1442;
   private final Path f3879;
   // $FF: synthetic field
   private static final String[] f8451;
   // $FF: synthetic field
   private static final String f6927;
   // $FF: synthetic field
   private static final String f6965;
   // $FF: synthetic field
   private static final String f6810;
   // $FF: synthetic field
   private static final String f4603;
   // $FF: synthetic field
   private static final String f1056;
   // $FF: synthetic field
   private static final String f5570;
   // $FF: synthetic field
   private static final String f0517;
   // $FF: synthetic field
   private static final String f5037;
   // $FF: synthetic field
   private static final String f8481;
   // $FF: synthetic field
   private static final String kuzLmENGPCYQpcpQ;
   // $FF: synthetic field
   private static final String f3797;
   // $FF: synthetic field
   private static final String f3996;
   // $FF: synthetic field
   private static final String f5699;
   // $FF: synthetic field
   private static final String f3732;
   // $FF: synthetic field
   private static final String[] f0738 = new String[]{"sakura.json", "modules", "settings", "Skipping invalid setting {}/{}", "key", "favourite", "pos", "enabled", "window", "Could not load the configuration; using defaults", "sakura-invalid-\u0001.json.bak", "Invalid configuration backed up to {}", "Could not back up the invalid configuration", "Could not save the configuration"};
   // $FF: synthetic field
   private static final String f4911;
   // $FF: synthetic field
   private static final String f3848;
   // $FF: synthetic field
   private static final String f5486;
   // $FF: synthetic field
   private static final String NRTatJghXksubqb;
   // $FF: synthetic field
   private static final String f3324;
   // $FF: synthetic field
   private static final String f5799;
   // $FF: synthetic field
   private static final String f3429;
   // $FF: synthetic field
   private static final String f6614;
   // $FF: synthetic field
   private static final String f7086;
   // $FF: synthetic field
   private static final String f1200;
   // $FF: synthetic field
   private static final String f1411;
   // $FF: synthetic field
   private static final String f4676;
   // $FF: synthetic field
   private static final String f4201;
   // $FF: synthetic field
   private static final String f0465;

   public C0525(C0043 var1) {
      this.f3879 = FabricLoader.getInstance().getConfigDir().resolve(f6927);
      this.f1442 = var1;
   }

   public void m0792() {
      if (!Files.exists(this.f3879, new LinkOption[]{LinkOption.NOFOLLOW_LINKS})) {
         this.f1442.m3171();
      } else {
         try {
            JsonObject var1 = ConfigPaths.m1419(this.f3879);
            JsonObject var2 = var1.has(f6965) ? var1.getAsJsonObject(f6965) : new JsonObject();

            for(C0985 var4 : this.f1442.m1985()) {
               if (var2.has(var4.m2433())) {
                  JsonObject var5 = var2.getAsJsonObject(var4.m2433());
                  JsonObject var6 = var5.has(f6810) ? var5.getAsJsonObject(f6810) : new JsonObject();

                  for(C0739 var8 : var4.m2094()) {
                     if (var6.has(var8.m1510())) {
                        try {
                           C0640.m2746(var8, var6.get(var8.m1510()));
                        } catch (RuntimeException var10) {
                           Events.f4280.warn(f4603, var4.m2433(), var8.m1510());
                        }
                     }
                  }

                  if (var5.has(f1056)) {
                     var4.m0908(var5.get(f1056).getAsInt());
                  }

                  if (var5.has(f5570)) {
                     var4.m0712(var5.get(f5570).getAsBoolean());
                  }

                  if (var4 instanceof C0005) {
                     C0005 var15 = (C0005)var4;
                     if (var5.has(f0517)) {
                        JsonElement var16 = var5.get(f0517);
                        var15.m1538(var16.getAsJsonArray().get(0).getAsFloat(), var16.getAsJsonArray().get(1).getAsFloat());
                     }
                  }

                  if (var5.has(f5037)) {
                     var4.m1693(var5.get(f5037).getAsBoolean(), false);
                  }
               }
            }

            if (var1.has(f8481) && var1.get(f8481).isJsonArray()) {
               JsonArray var12 = var1.getAsJsonArray(f8481);
               if (var12.size() >= 2) {
                  float var13 = var12.get(0).getAsFloat();
                  float var14 = var12.get(1).getAsFloat();
                  if (!Float.isNaN(var13) && !Float.isNaN(var14)) {
                     C0239.m1538(var13, var14);
                  }
               }

               if (var12.size() >= 4) {
                  C0239.m2912(var12.get(2).getAsFloat(), var12.get(3).getAsFloat());
               }
            }
         } catch (IOException | RuntimeException var11) {
            Events.f4280.error(kuzLmENGPCYQpcpQ, var11);
            this.m1753();
            this.f1442.m3171();
         }
      }

   }

   private void m1753() {
      try {
         Path var1 = this.f3879.resolveSibling(String.valueOf(UUID.randomUUID()).makeConcatWithConstants<invokedynamic>(String.valueOf(UUID.randomUUID())));
         ConfigPaths.f7443.m1471(this.f3879, var1);
         Events.f4280.warn(f3996, var1.getFileName());
      } catch (IOException var2) {
         Events.f4280.warn(f5699, var2);
      }

   }

   public void m3171() {
      JsonObject var1 = new JsonObject();
      JsonObject var2 = new JsonObject();

      for(C0985 var4 : this.f1442.m1985()) {
         JsonObject var5 = new JsonObject();
         var5.addProperty(f5037, var4.m1868());
         var5.addProperty(f1056, var4.m1025());
         var5.addProperty(f5570, var4.m0693());
         if (var4 instanceof C0005 var6) {
            JsonArray var7 = new JsonArray();
            var7.add(var6.m2171());
            var7.add(var6.m1333());
            var5.add(f0517, var7);
         }

         JsonObject var13 = new JsonObject();

         for(C0739 var8 : var4.m2094()) {
            var13.add(var8.m1510(), var8.m1898());
         }

         var5.add(f6810, var13);
         var2.add(var4.m2433(), var5);
      }

      var1.add(f6965, var2);
      float[] var10 = C0239.m0053();
      if (!Float.isNaN(var10[0]) && !Float.isNaN(var10[1])) {
         JsonArray var11 = new JsonArray();
         var11.add(var10[0]);
         var11.add(var10[1]);
         float[] var12 = C0239.m3016();
         var11.add(var12[0]);
         var11.add(var12[1]);
         var1.add(f8481, var11);
      }

      try {
         ConfigPaths.m0907(this.f3879, var1);
      } catch (IOException var9) {
         Events.f4280.error(f3732, var9);
      }

   }

   static {
      f4911 = f0738[0];
      f3848 = f0738[1];
      f5486 = f0738[2];
      NRTatJghXksubqb = f0738[3];
      f3324 = f0738[4];
      f5799 = f0738[5];
      f3429 = f0738[6];
      f6614 = f0738[7];
      f7086 = f0738[8];
      f1200 = f0738[9];
      f1411 = f0738[10];
      f4676 = f0738[11];
      f4201 = f0738[12];
      f0465 = f0738[13];
      f8451 = new String[]{f4911, f3848, f5486, NRTatJghXksubqb, f3324, f5799, f3429, f6614, f7086, f1200, f1411, f4676, f4201, f0465};
      f6927 = f8451[0];
      f6965 = f8451[1];
      f6810 = f8451[2];
      f4603 = f8451[3];
      f1056 = f8451[4];
      f5570 = f8451[5];
      f0517 = f8451[6];
      f5037 = f8451[7];
      f8481 = f8451[8];
      kuzLmENGPCYQpcpQ = f8451[9];
      f3797 = f8451[10];
      f3996 = f8451[11];
      f5699 = f8451[12];
      f3732 = f8451[13];
      f6814 = (new GsonBuilder()).setPrettyPrinting().create();
   }

   // $FF: synthetic method
   private static CallSite m0007(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f8451[var3] + var4;
   }
}
