package com.sakura.config;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.sakura.gui.C0565;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;

public final class ConfigPaths {
   public static final Path f6351 = FabricLoader.getInstance().getConfigDir().toAbsolutePath().normalize();
   public static final C0466 f7443;

   public static JsonObject m1419(Path var0) throws IOException {
      return C0565.m1532(f7443.m0369(var0, 1048576));
   }

   public static void m0907(Path var0, JsonObject var1) throws IOException {
      C0565.m2548(var1);
      byte[] var2 = (new GsonBuilder()).setPrettyPrinting().create().toJson(var1).getBytes(StandardCharsets.UTF_8);
      f7443.m1806(var0, var2, 1048576);
   }

   static {
      f7443 = new C0466(f6351);
   }
}
