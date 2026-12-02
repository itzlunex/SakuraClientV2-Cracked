package com.sakura.gui;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.sakura.screens.C0239;
import com.sakura.config.ConfigPaths;
import com.sakura.internal.C0827;
import com.sakura.util.C0085;
import com.sakura.util.C0739;
import com.sakura.util.C0918;
import com.sakura.util.C1046;
import com.sakura.events.Events;
import com.sakura.modules.C0005;
import com.sakura.modules.C0043;
import com.sakura.modules.C0985;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public final class C0640 {
   public static final Path f4990;
   private static volatile JsonObject f5602;
   // $FF: synthetic field
   private static final String[] f7296;
   // $FF: synthetic field
   private static final String f3636;
   // $FF: synthetic field
   private static final String f4344;
   // $FF: synthetic field
   private static final String f6278;
   // $FF: synthetic field
   private static final String f3912;
   // $FF: synthetic field
   private static final String f4158;
   // $FF: synthetic field
   private static final String f4628;
   // $FF: synthetic field
   private static final String f7863;
   // $FF: synthetic field
   private static final String f0229;
   // $FF: synthetic field
   private static final String f3724;
   // $FF: synthetic field
   private static final String f2213;
   // $FF: synthetic field
   private static final String f3566;
   // $FF: synthetic field
   private static final String f5256;
   // $FF: synthetic field
   private static final String f8379;
   // $FF: synthetic field
   private static final String f5798;
   // $FF: synthetic field
   private static final String f4598;
   // $FF: synthetic field
   private static final String f7743;
   // $FF: synthetic field
   private static final String f4439;
   // $FF: synthetic field
   private static final String f2327;
   // $FF: synthetic field
   private static final String f7917;
   // $FF: synthetic field
   private static final String f7287;
   // $FF: synthetic field
   private static final String f0092;
   // $FF: synthetic field
   private static final String f1063;
   // $FF: synthetic field
   private static final String f8344;
   // $FF: synthetic field
   private static final String f3500;
   // $FF: synthetic field
   private static final String[] f3708 = new String[]{"version", "modules", "enabled", "key", "favourite", "pos", "settings", "window", "\u0001 compatible modules; \u0001 unknown modules retained", "Import was rolled back: \u0001", "Setting type mismatch", "[A-Za-z0-9 _-]{1,64}", "Use 1\u201364 letters, numbers, spaces, underscores or hyphens", "\u0001.json", "Invalid profile path", "Profile is outside its directory", "sakura.json", "[A-Za-z0-9 _-]{1,64}\\.json", ".legacy-backup.json", "Migrated legacy.json", ".compatibility-retained.json", "Could not migrate profiles; original files were preserved", "Could not retain unknown configuration fields", "sakura-profiles"};
   // $FF: synthetic field
   private static final String f5851;
   // $FF: synthetic field
   private static final String f7070;
   // $FF: synthetic field
   private static final String f3913;
   // $FF: synthetic field
   private static final String fYsqeaKTxbijfwvS;
   // $FF: synthetic field
   private static final String f4799;
   // $FF: synthetic field
   private static final String f2934;
   // $FF: synthetic field
   private static final String f1263;
   // $FF: synthetic field
   private static final String f6014;
   // $FF: synthetic field
   private static final String f5555;
   // $FF: synthetic field
   private static final String LMJNrbUYkVTGTH;
   // $FF: synthetic field
   private static final String f8213;
   // $FF: synthetic field
   private static final String f0078;
   // $FF: synthetic field
   private static final String f2932;
   // $FF: synthetic field
   private static final String f2252;
   // $FF: synthetic field
   private static final String f2126;
   // $FF: synthetic field
   private static final String f0422;
   // $FF: synthetic field
   private static final String f5929;
   // $FF: synthetic field
   private static final String f2333;
   // $FF: synthetic field
   private static final String f5300;
   // $FF: synthetic field
   private static final String f3055;
   // $FF: synthetic field
   private static final String f4741;
   // $FF: synthetic field
   private static final String f7372;
   // $FF: synthetic field
   private static final String f2776;
   // $FF: synthetic field
   private static final String f7907;

   public static JsonObject m2450() {
      JsonObject var0 = new JsonObject();
      var0.addProperty(f3636, -1016917954 ^ -1016917953);
      JsonObject var1 = new JsonObject();
      JsonObject var2 = f5602.has(f4344) ? f5602.getAsJsonObject(f4344) : new JsonObject();

      for(Map.Entry var4 : var2.entrySet()) {
         if (!m0159((String)var4.getKey())) {
            var1.add((String)var4.getKey(), ((JsonElement)var4.getValue()).j5eLLoxRX7hwKy<invokedynamic>((JsonElement)var4.getValue()));
         }
      }

      for(C0985 var11 : Events.m2115().m1985()) {
         JsonObject var5 = var1.has(var11.m2433()) && var1.get(var11.m2433()).isJsonObject() ? var1.getAsJsonObject(var11.m2433()) : new JsonObject();
         var5.addProperty(f6278, var11.m1868());
         var5.addProperty(f3912, var11.m1025());
         var5.addProperty(f4158, var11.m0693());
         if (var11 instanceof C0005 var6) {
            JsonArray var7 = new JsonArray();
            var7.add(var6.m2171());
            var7.add(var6.m1333());
            var5.add(f4628, var7);
         }

         JsonObject var14 = var5.has(f7863) && var5.get(f7863).isJsonObject() ? var5.getAsJsonObject(f7863) : new JsonObject();

         for(C0739 var8 : var11.m2094()) {
            if (!var8.m1510().gBZj5deZszSnpnW<invokedynamic>(var8.m1510()) && !(var8 instanceof C0085)) {
               var14.add(var8.m1510(), var8.m1898().AVkomaYkaxA8mJzVAtTBX7k<invokedynamic>(var8.m1898()));
            }
         }

         var5.add(f7863, var14);
         var1.add(var11.m2433(), var5);
      }

      var0.add(f4344, var1);
      float[] var10 = C0239.m0053();
      float[] var12 = C0239.m3016();
      if (Float.isFinite(var10[0]) && Float.isFinite(var10[1])) {
         JsonArray var13 = new JsonArray();
         var13.add(var10[-1934097356 ^ -1934097356]);
         var13.add(var10[1]);
         var13.add(var12[-861327649 ^ -861327649]);
         var13.add(var12[-1621006799 ^ -1621006800]);
         var0.add(f0229, var13);
      }

      return JsonParser.parseString((new Gson()).toJson(var0)).getAsJsonObject();
   }

   private static JsonElement m1176(JsonElement var0) {
      if (var0.isJsonObject()) {
         JsonObject var4 = new JsonObject();

         for(Map.Entry var6 : var0.getAsJsonObject().entrySet()) {
            if (!C0565.m0567((String)var6.getKey())) {
               var4.add((String)var6.getKey(), ((JsonElement)var6.getValue()).SZ3KAdJvH7oo9wAnfRyPKC4A<invokedynamic>((JsonElement)var6.getValue()));
            }
         }

         return var4;
      } else if (!var0.isJsonArray()) {
         return var0.deepCopy();
      } else {
         JsonArray var1 = new JsonArray();

         for(JsonElement var3 : var0.getAsJsonArray()) {
            var1.add(var3.yYNq3qeYYVXg5MQga7<invokedynamic>(var3));
         }

         return var1;
      }
   }

   public static String m0202(JsonObject var0) {
      if ((1175545302 * 1175545303 & 1) != 0) {
         int var10000 = 289487079;
      }

      int var1 = 1627332434 ^ 1627332434;
      int var2 = 709625590 ^ 709625590;

      for(String var4 : var0.getAsJsonObject(f4344).keySet()) {
         if (var4.TpniKHGiQ4Fr88pREW9fd9br<invokedynamic>(var4) != null) {
            ++var1;
         } else {
            ++var2;
         }
      }

      return var1 + var2;
   }

   public static void m2442(JsonObject param0) throws IOException {
      // $FF: Couldn't be decompiled
   }

   private static void m1218(JsonElement var0, JsonElement var1) throws IOException {
      if (!var0.isJsonNull()) {
         if (var0.isJsonPrimitive()) {
            if (!var1.isJsonPrimitive()) {
               throw new IOException(f3566);
            }

            JsonPrimitive var2 = var0.getAsJsonPrimitive();
            JsonPrimitive var3 = var1.getAsJsonPrimitive();
            if (var2.isBoolean() != var3.isBoolean() || var2.isNumber() != var3.isNumber() || var2.isString() != var3.isString()) {
               throw new IOException(f3566);
            }
         } else if (!var0.isJsonObject()) {
            if (!var1.isJsonArray()) {
               throw new IOException(f3566);
            }
         } else {
            if (!var1.isJsonObject()) {
               throw new IOException(f3566);
            }

            for(Map.Entry var5 : var0.getAsJsonObject().entrySet()) {
               if (var1.getAsJsonObject().has((String)var5.getKey())) {
                  ((JsonElement)var5.getValue()).HfA7rxLBB8JNZ8smojUttEa<invokedynamic>((JsonElement)var5.getValue(), var1.getAsJsonObject().get((String)var5.getKey()));
               }
            }
         }

      }
   }

   public static void m2746(C0739 var0, JsonElement var1) {
      if ((1955050838 * 1955050839 & 1) != 0) {
         int var10000 = -1895183214;
      }

      if (var0 instanceof C1046 var2) {
         if (var1.isJsonObject()) {
            for(C0739 var5 : var2.m1985()) {
               if (var1.getAsJsonObject().has(var5.m1510()) && !(var5 instanceof C0085)) {
                  m2746(var5, var1.getAsJsonObject().get(var5.m1510()));
               }
            }

            return;
         }
      }

      if (!(var0 instanceof C0918 var3)) {
         var0.m2070(var1);
      } else {
         double var4 = Math.max(var3.m2293(), Math.min(var3.m2402(), var1.getAsDouble()));
         var3.m1314(var4);
      }

   }

   // $FF: synthetic method
   private static JsonObject m0940(JsonObject var0, C0985 var1) {
      if ((491410950 * 491410951 & 1) != 0) {
         int var10000 = 968847010;
      }

      JsonElement var2 = var0.getAsJsonObject(f4344).get(var1.m2433());
      return var2 != null && var2.isJsonObject() ? var2.getAsJsonObject() : null;
   }

   private static void m2534(JsonObject param0) {
      // $FF: Couldn't be decompiled
   }

   public static Path m1275(String var0) throws IOException {
      if (var0 != null && var0.matches(f5256)) {
         Path var1 = f4990.resolve(var0.makeConcatWithConstants<invokedynamic>(var0)).normalize();
         if (!var1.getParent().equals(f4990)) {
            throw new IOException(f4598);
         } else {
            return var1;
         }
      } else {
         throw new IOException(f8379);
      }
   }

   public static void m0907(Path var0, JsonObject var1) throws IOException {
      if ((813276060 * 813276061 & 1) != 0) {
         int var10000 = 455478876;
      }

      if (var0.toAbsolutePath().normalize().getParent().equals(f4990)) {
         ConfigPaths.m0907(var0, var1);
      } else {
         throw new IOException(f7743);
      }
   }

   public static JsonObject m1419(Path var0) throws IOException {
      Path var1 = var0.toAbsolutePath().normalize();
      if (!var1.getParent().equals(f4990) && !var1.equals(ConfigPaths.f6351.resolve(f4439))) {
         throw new IOException(f7743);
      } else {
         return m1157(var1);
      }
   }

   public static List m2619() throws IOException {
      return ConfigPaths.f7443.m1696(f4990, f2327).stream().map((var0) -> var0.substring(1733444008 ^ 1733444008, var0.length() - (-494943796 ^ -494943799))).sorted(String.CASE_INSENSITIVE_ORDER).toList();
   }

   private static void m0324() {
      if ((1271379723 * 1271379724 & 1) != 0) {
         int var10000 = -299246919;
      }

      JsonObject var0 = m1623();
      ClientEvents.f6369.execute(() -> {
         try {
            m0907(f4990.resolve(f0092), var0);
         } catch (IOException var2) {
            Events.f4280.warn(f8344, var2);
         }

      });
   }

   public static void m3230() {
      try {
         ConfigPaths.f7443.m1572(f4990);
         Path var0 = ConfigPaths.f6351.resolve(f4439);
         Path var1 = f4990.resolve(f7917);
         if (ConfigPaths.f7443.m0890(var0) && !ConfigPaths.f7443.m0890(var1)) {
            JsonObject var2 = m1419(var0);
            var1.pCFbBMvb39h9C92D4eWDFiG7<invokedynamic>(var1, var2);
            var2.addProperty(f3636, 1899600173 ^ 1899600172);
            m0252(f4990.resolve(f7287), var2);
         }

         Path var4 = f4990.resolve(f0092);
         if (ConfigPaths.f7443.m0890(var4)) {
            f5602 = m1419(var4);
         }
      } catch (RuntimeException | IOException var3) {
         Events.f4280.warn(f1063, var3);
      }

   }

   static {
      f5851 = f3708[0];
      f7070 = f3708[1];
      f3913 = f3708[2];
      fYsqeaKTxbijfwvS = f3708[3];
      f4799 = f3708[4];
      f2934 = f3708[5];
      f1263 = f3708[6];
      f6014 = f3708[7];
      f5555 = f3708[8];
      LMJNrbUYkVTGTH = f3708[9];
      f8213 = f3708[10];
      f0078 = f3708[11];
      f2932 = f3708[12];
      f2252 = f3708[13];
      f2126 = f3708[14];
      f0422 = f3708[15];
      f5929 = f3708[16];
      f2333 = f3708[17];
      f5300 = f3708[18];
      f3055 = f3708[19];
      f4741 = f3708[20];
      f7372 = f3708[21];
      f2776 = f3708[22];
      f7907 = f3708[23];
      f7296 = new String[]{f5851, f7070, f3913, fYsqeaKTxbijfwvS, f4799, f2934, f1263, f6014, f5555, LMJNrbUYkVTGTH, f8213, f0078, f2932, f2252, f2126, f0422, f5929, f2333, f5300, f3055, f4741, f7372, f2776, f7907};
      f3636 = f7296[0];
      f4344 = f7296[1];
      f6278 = f7296[2];
      f3912 = f7296[3];
      f4158 = f7296[4];
      f4628 = f7296[5];
      f7863 = f7296[6];
      f0229 = f7296[7];
      f3724 = f7296[8];
      f2213 = f7296[9];
      f3566 = f7296[10];
      f5256 = f7296[11];
      f8379 = f7296[12];
      f5798 = f7296[13];
      f4598 = f7296[14];
      f7743 = f7296[15];
      f4439 = f7296[16];
      f2327 = f7296[17];
      f7917 = f7296[18];
      f7287 = f7296[19];
      f0092 = f7296[20];
      f1063 = f7296[21];
      f8344 = f7296[22];
      f3500 = f7296[23];
      f4990 = ConfigPaths.f6351.resolve(f3500);
      f5602 = new JsonObject();
   }

   private static JsonObject m2798(JsonObject var0, C0985 var1) {
      JsonObject var3 = null;
      int var2 = 53287;

      while(true) {
         switch (var2) {
            case 53287:
               var3 = var0.ACZLfXWz3c2iAsxq67<invokedynamic>(var0, var1);
               var2 = 107398;
               break;
            case 107398:
               return var3;
            default:
               throw new AssertionError();
         }
      }
   }

   // $FF: synthetic method
   private static boolean m0159(String var0) {
      return C0565.m0567(var0);
   }

   // $FF: synthetic method
   private static void m1874(JsonObject var0) {
      C0565.m2548(var0);
   }

   // $FF: synthetic method
   private static void m1359() {
      m0324();
   }

   // $FF: synthetic method
   private static C0043 m0670() {
      return Events.m2115();
   }

   // $FF: synthetic method
   private static JsonObject m2057(JsonObject var0, C0985 var1) {
      return m2798(var0, var1);
   }

   // $FF: synthetic method
   private static void m1234(float var0, float var1) {
      C0239.m2912(var0, var1);
   }

   // $FF: synthetic method
   private static JsonObject m0858(JsonObject var0, C0985 var1) {
      return m2798(var0, var1);
   }

   // $FF: synthetic method
   private static JsonObject m1157(Path var0) {
      return ConfigPaths.m1419(var0);
   }

   // $FF: synthetic method
   private static JsonObject m1623() {
      return m2450();
   }

   // $FF: synthetic method
   private static void m0252(Path var0, JsonObject var1) {
      m0907(var0, var1);
   }

   // $FF: synthetic method
   private static CallSite m2410(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f7296[var3] + var4;
   }
}
