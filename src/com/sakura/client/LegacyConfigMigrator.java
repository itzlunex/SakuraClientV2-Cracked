package com.sakura.client;

import com.google.gson.JsonObject;
import com.sakura.config.ConfigPaths;
import com.sakura.internal.StringCrypt0;
import com.sakura.events.Events;
import java.nio.file.Path;

public final class LegacyConfigMigrator {
   // $FF: synthetic field
   private static final String[] f4745;
   // $FF: synthetic field
   private static final String f0332;
   // $FF: synthetic field
   private static final String f1999;
   // $FF: synthetic field
   private static final String f6616;
   // $FF: synthetic field
   private static final String[] f6398 = new String[]{"nyxvisuals.json", "sakura.json", "Could not migrate the legacy configuration"};
   // $FF: synthetic field
   private static final String f3343;
   // $FF: synthetic field
   private static final String f8314;
   // $FF: synthetic field
   private static final String f8421;

   // $FF: synthetic method
   private static void m2981() {
      try {
         Path var0 = ConfigPaths.f6351.resolve(f0332);
         Path var1 = ConfigPaths.f6351.resolve(f1999);
         if (!ConfigPaths.f7443.m0890(var1) && ConfigPaths.f7443.m0890(var0)) {
            m1870(var1, m2591(var0));
         }
      } catch (Exception var2) {
         Events.f4280.warn(f6616, var2);
      }

   }

   public static void m3230() {
      char var0 = '\ue73f';

      while(true) {
         switch (var0) {
            case '\ue73f':
               m2981();
               var0 = '\uf1bf';
               break;
            case '\uf1bf':
               return;
            default:
               throw new AssertionError();
         }
      }
   }

   // $FF: synthetic method
   private static JsonObject m2591(Path var0) {
      return ConfigPaths.m1419(var0);
   }

   // $FF: synthetic method
   private static void m1870(Path var0, JsonObject var1) {
      ConfigPaths.m0907(var0, var1);
   }

   static {
      f3343 = f6398[0];
      f8314 = f6398[1];
      f8421 = f6398[2];
      f4745 = new String[]{f3343, f8314, f8421};
      f0332 = f4745[0];
      f1999 = f4745[1];
      f6616 = f4745[2];
   }
}
