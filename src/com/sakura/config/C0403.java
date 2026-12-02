package com.sakura.config;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.Strictness;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.sakura.internal.C0711;
import java.io.IOException;
import java.io.StringReader;
import java.math.BigDecimal;
import java.util.HashSet;

public final class C0403 {
   // $FF: synthetic field
   private static final String[] f2896;
   // $FF: synthetic field
   private static final String f6410;
   // $FF: synthetic field
   private static final String f1633;
   // $FF: synthetic field
   private static final String f4417;
   // $FF: synthetic field
   private static final String f6613;
   // $FF: synthetic field
   private static final String f2648;
   // $FF: synthetic field
   private static final String f4062;
   // $FF: synthetic field
   private static final String f5084;
   // $FF: synthetic field
   private static final String f8377;
   // $FF: synthetic field
   private static final String f4825;
   // $FF: synthetic field
   private static final String[] f0671 = new String[]{"Expected one JSON object", "Invalid strict JSON", "JSON complexity limit exceeded", "Duplicate or oversized JSON key", "JSON array limit exceeded", "JSON string limit exceeded", "JSON number limit exceeded", "Nonfinite JSON number", "Invalid JSON token"};
   // $FF: synthetic field
   private static final String f3179;
   // $FF: synthetic field
   private static final String f0267;
   // $FF: synthetic field
   private static final String f4573;
   // $FF: synthetic field
   private static final String f7577;
   // $FF: synthetic field
   private static final String f1428;
   // $FF: synthetic field
   private static final String f2906;
   // $FF: synthetic field
   private static final String f3293;
   // $FF: synthetic field
   private static final String f6315;
   // $FF: synthetic field
   private static final String f6230;

   public static JsonObject m1929(String var0) throws IOException {
      try {
         JsonReader var1 = new JsonReader(new StringReader(var0));

         JsonObject var3;
         try {
            var1.setStrictness(Strictness.STRICT);
            JsonElement var2 = m2870(var1, 0, new int[1]);
            if (var1.peek() != JsonToken.END_DOCUMENT || !var2.isJsonObject()) {
               throw new IOException(f6410);
            }

            var3 = var2.getAsJsonObject();
         } catch (Throwable var5) {
            try {
               var1.close();
            } catch (Throwable var4) {
               var5.addSuppressed(var4);
            }

            throw var5;
         }

         var1.close();
         return var3;
      } catch (NumberFormatException | IllegalStateException var6) {
         throw new IOException(f1633, var6);
      }
   }

   private static JsonElement m2870(JsonReader var0, int var1, int[] var2) throws IOException {
      if (var1 <= 16 && ++var2[0] <= 100000) {
         switch (var0.peek()) {
            case BEGIN_OBJECT:
               var0.beginObject();
               JsonObject var8 = new JsonObject();
               HashSet var9 = new HashSet();

               while(var0.hasNext()) {
                  String var5 = var0.nextName();
                  if (var5.length() > 256 || !var9.add(var5)) {
                     throw new IOException(f6613);
                  }

                  var8.add(var5, m2870(var0, var1 + 1, var2));
               }

               var0.endObject();
               return var8;
            case BEGIN_ARRAY:
               var0.beginArray();
               JsonArray var7 = new JsonArray();

               while(var0.hasNext()) {
                  if (var7.size() >= 1024) {
                     throw new IOException(f2648);
                  }

                  var7.add(m2870(var0, var1 + 1, var2));
               }

               var0.endArray();
               return var7;
            case STRING:
               String var6 = var0.nextString();
               if (var6.length() > 8192) {
                  throw new IOException(f4062);
               }

               return new JsonPrimitive(var6);
            case NUMBER:
               String var3 = var0.nextString();
               if (var3.length() > 128) {
                  throw new IOException(f5084);
               } else {
                  BigDecimal var4 = new BigDecimal(var3);
                  if (!Double.isFinite(var4.doubleValue())) {
                     throw new IOException(f8377);
                  }

                  return new JsonPrimitive(var4);
               }
            case BOOLEAN:
               return new JsonPrimitive(var0.nextBoolean());
            case NULL:
               var0.nextNull();
               return JsonNull.INSTANCE;
            default:
               throw new IOException(f4825);
         }
      } else {
         throw new IOException(f4417);
      }
   }

   static {
      f3179 = f0671[0];
      f0267 = f0671[1];
      f4573 = f0671[2];
      f7577 = f0671[3];
      f1428 = f0671[4];
      f2906 = f0671[5];
      f3293 = f0671[6];
      f6315 = f0671[7];
      f6230 = f0671[8];
      f2896 = new String[]{f3179, f0267, f4573, f7577, f1428, f2906, f3293, f6315, f6230};
      f6410 = f2896[0];
      f1633 = f2896[1];
      f4417 = f2896[2];
      f6613 = f2896[3];
      f2648 = f2896[4];
      f4062 = f2896[5];
      f5084 = f2896[6];
      f8377 = f2896[7];
      f4825 = f2896[8];
   }
}
