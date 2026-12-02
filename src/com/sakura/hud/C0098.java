package com.sakura.hud;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.sakura.internal.C0126;
import com.sakura.internal.C0708;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.math.BigDecimal;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

final class C0098 {
   static final int f0476 = 1048576;
   // $FF: synthetic field
   private static final String[] f3247 = new String[]{"Binary config too large", "m0054", "Invalid binary config root", "Invalid varint", "Invalid length", "m2108", "m1647", "Invalid text token", "Invalid string reference", "Invalid text length", "Invalid UTF-8", "Config too deep", "m0305", "m2601", "Invalid number", "m1561", "Invalid object size", "Duplicate key", "Invalid array size", "Invalid value tag", "m2431", "m2914"};
   // $FF: synthetic field
   private static final String f7710;
   // $FF: synthetic field
   private static final String f3963;
   // $FF: synthetic field
   private static final String f0735;
   // $FF: synthetic field
   private static final String f6318;
   // $FF: synthetic field
   private static final String f1991;
   // $FF: synthetic field
   private static final String f7127;
   // $FF: synthetic field
   private static final String f7730;
   // $FF: synthetic field
   private static final String f7190;
   // $FF: synthetic field
   private static final String f5253;
   // $FF: synthetic field
   private static final String f4423;
   // $FF: synthetic field
   private static final String f0271;
   // $FF: synthetic field
   private static final String f5299;
   // $FF: synthetic field
   private static final String f0361;
   // $FF: synthetic field
   private static final String f6385;
   // $FF: synthetic field
   private static final String f0696;
   // $FF: synthetic field
   private static final String f8302;
   // $FF: synthetic field
   private static final String f5902;
   // $FF: synthetic field
   private static final String f2643;
   // $FF: synthetic field
   private static final String f7047;
   // $FF: synthetic field
   private static final String f5784;
   // $FF: synthetic field
   private static final String f6509;
   // $FF: synthetic field
   private static final String f4957;

   // $FF: synthetic method
   private static byte[] m2431(JsonObject var0, byte[] var1) throws IOException {
      if ((-82092618 * -82092617 & 1) != 0) {
         int var10000 = 939083133;
      }

      ByteArrayOutputStream var2 = new ByteArrayOutputStream();
      DataOutputStream var3 = new DataOutputStream(var2);
      ArrayList var4 = m2175(var1);
      HashMap var5 = new HashMap();

      for(int var6 = 1488736438 ^ 1488736438; var6 < var4.size(); ++var6) {
         var5.put((String)var4.get(var6), var6);
      }

      m0440(var0, var3, var5, 1166094120 ^ 1166094120);
      if (var2.size() > 1048576) {
         throw new IOException(f7710);
      } else {
         return var2.toByteArray();
      }
   }

   static JsonObject m2780(byte[] var0, byte[] var1) throws IOException {
      if ((-1813472874 * -1813472873 & 1) != 0) {
         int var10000 = -200957119;
      }

      DataInputStream var2 = new DataInputStream(new ByteArrayInputStream(var0));
      JsonElement var3 = var2.JYzx8Fqqv4wCKABxN9GnBtb<invokedynamic>(var2, m2175(var1), 697794020 ^ 697794020);
      if (var2.available() == 0 && var3.isJsonObject()) {
         return var3.getAsJsonObject();
      } else {
         throw new IOException(f0735);
      }
   }

   private static ArrayList m2175(byte[] var0) {
      return new ArrayList(Arrays.asList((String[])(new Gson()).fromJson(new String(var0, StandardCharsets.UTF_8), String[].class)));
   }

   private static void m2108(DataOutputStream var0, long var1) throws IOException {
      while((var1 & (-2161599487609548416L ^ 2161599487609548288L)) != 0L) {
         var0.writeByte((int)var1 & 127 | -1017258813 ^ -1017258941);
         var1 >>>= 7;
      }

      var0.writeByte((int)var1);
   }

   private static long m1647(DataInputStream var0) throws IOException {
      if ((-1969185736 * -1969185735 & 1) != 0) {
         int var10000 = 1806337239;
      }

      long var1 = 0L;

      for(int var3 = 0; var3 < (-1801253207 ^ -1801253143); var3 += 7) {
         int var4 = var0.readUnsignedByte();
         if (var3 == (521653976 ^ 521653991) && (var4 & 254) != 0) {
            throw new IOException(f6318);
         }

         var1 |= (long)(var4 & 127) << var3;
         if ((var4 & 128) == 0) {
            return var1;
         }
      }

      throw new IOException(f6318);
   }

   private static int m1561(DataInputStream var0, int var1) throws IOException {
      if ((-801444032 * -801444031 & 1) != 0) {
         int var10000 = 1989754031;
      }

      long var2 = m0614(var0);
      if (var2 >= 0L && var2 <= (long)var1) {
         return (int)var2;
      } else {
         throw new IOException(f1991);
      }
   }

   private static void m0305(String var0, DataOutputStream var1, Map var2) throws IOException {
      if ((-1276762412 * -1276762411 & 1) != 0) {
         int var10000 = 1943756147;
      }

      Integer var3 = (Integer)var2.get(var0);
      if (var3 != null) {
         var1.BA8MDEDhjCMdWeFeAUkA<invokedynamic>(var1, (long)var3 * (7287410113480687091L ^ 7287410113480687089L));
      } else {
         byte[] var4 = var0.getBytes(StandardCharsets.UTF_8);
         m2108(var1, (long)var4.length * (973409547076888269L ^ 973409547076888271L) + 1L);
         var1.write(var4);
         var2.put(var0, var2.size());
      }
   }

   // $FF: synthetic method
   private static String m2914(DataInputStream var0, List var1) throws IOException {
      long var2 = var0.fB54FxNaMXE2UH5aFLEYxuh<invokedynamic>(var0);
      if (var2 < 0L) {
         throw new IOException(f7190);
      } else if ((var2 & 1L) == 0L) {
         long var9 = var2 >>> 1;
         if (var9 >= (long)var1.size()) {
            throw new IOException(f5253);
         } else {
            return (String)var1.get((int)var9);
         }
      } else {
         long var4 = var2 >>> 1;
         if (var4 <= (6248304823391075456L ^ 6248304823390026880L) && var4 <= (long)var0.available()) {
            String var6;
            try {
               var6 = StandardCharsets.UTF_8.newDecoder().onMalformedInput(CodingErrorAction.REPORT).decode(ByteBuffer.wrap(var0.readNBytes((int)var4))).toString();
            } catch (CharacterCodingException var8) {
               throw new IOException(f0271, var8);
            }

            var1.add(var6);
            return var6;
         } else {
            throw new IOException(f4423);
         }
      }
   }

   private static void m0037(JsonElement var0, DataOutputStream var1, Map var2, int var3) throws IOException {
      if (var3 > (-27007018 ^ -27007034)) {
         throw new IOException(f5299);
      } else if (var0.isJsonNull()) {
         var1.writeByte(556626498 ^ 556626498);
      } else if (var0.isJsonObject()) {
         var1.writeByte(1640076278 ^ 1640076275);
         m2108(var1, (long)var0.getAsJsonObject().size());

         for(Map.Entry var16 : var0.getAsJsonObject().entrySet()) {
            ((String)var16.getKey()).AhFFLKsKAjEZYZwKFog<invokedynamic>((String)var16.getKey(), var1, var2);
            JsonElement var10000 = (JsonElement)var16.getValue();
            int var8 = -1435324865 ^ -1435324866;
            m0037(var10000, var1, var2, (var8 ^ var3) + ((var8 & var3) << 1));
         }

      } else if (!var0.isJsonArray()) {
         JsonPrimitive var13 = var0.getAsJsonPrimitive();
         if (!var13.isBoolean()) {
            if (!var13.isString()) {
               String var15 = var13.getAsString();

               try {
                  long var6 = Long.parseLong(var15);
                  if (Long.toString(var6).equals(var15)) {
                     var1.writeByte(1531768462 ^ 1531768457);
                     var1.jBvkGA2ts9HXunmPVpyh<invokedynamic>(var1, var6 << (1468163851 ^ 1468163850) ^ var6 >> (-1939776916 ^ -1939776941));
                     return;
                  }
               } catch (NumberFormatException var12) {
               }

               var1.writeByte(4);
               m0305(var15, var1, var2);
            } else {
               var1.writeByte(3);
               var13.getAsString().itEvX4HXNrfLFyMbHjQ8<invokedynamic>(var13.getAsString(), var1, var2);
            }
         } else {
            var1.writeByte(var13.getAsBoolean() ? 2 : 525951672 ^ 525951673);
         }
      } else {
         var1.writeByte(1615521903 ^ 1615521897);
         var1.F8KUqo5tshdrWs<invokedynamic>(var1, (long)var0.getAsJsonArray().size());

         for(JsonElement var5 : var0.getAsJsonArray()) {
            int var10 = 1135088295 ^ 1135088294;
            m1207(var5, var1, var2, (var10 ^ var3) + ((var10 & var3) << 1));
         }

      }
   }

   // $FF: synthetic method
   private static JsonElement m2370(DataInputStream var0, List var1, int var2) throws IOException {
      if (var2 > (599321866 ^ 599321882)) {
         throw new IOException(f5299);
      } else {
         switch (var0.readUnsignedByte()) {
            case 0:
               return JsonNull.INSTANCE;
            case 1:
               return new JsonPrimitive(Boolean.valueOf((boolean)(920305572 ^ 920305572)));
            case 2:
               return new JsonPrimitive(true);
            case 3:
               return new JsonPrimitive(var0.KPackLRAVBgnkZx<invokedynamic>(var0, var1));
            case 4:
               try {
                  return new JsonPrimitive(new BigDecimal(var0.vUoVsWzeMkRrc8xhEyU32H<invokedynamic>(var0, var1)));
               } catch (NumberFormatException var9) {
                  throw new IOException(f0696, var9);
               }
            case 5:
               int var10 = var0.d7BeKPh2D5fjNJcSDm<invokedynamic>(var0, 1048576);
               if (var10 > var0.available() / 2) {
                  throw new IOException(f5902);
               } else {
                  JsonObject var11 = new JsonObject();

                  for(int var12 = 0; var12 < var10; ++var12) {
                     String var8 = var0.rYw7ZdGjXLLzN<invokedynamic>(var0, var1);
                     if (var11.has(var8)) {
                        throw new IOException(f2643);
                     }

                     var11.add(var8, var0.wzwiVQw5t2suy7iVM8PvUu<invokedynamic>(var0, var1, var2 + (134167789 ^ 134167788)));
                  }

                  return var11;
               }
            case 6:
               int var5 = m1561(var0, 1048576);
               if (var5 > var0.available()) {
                  throw new IOException(f7047);
               }

               JsonArray var6 = new JsonArray();

               for(int var7 = 0; var7 < var5; ++var7) {
                  var6.add(m0054(var0, var1, var2 + (-401385995 ^ -401385996)));
               }

               return var6;
            case 7:
               long var3 = var0.SAA7uivpYQmjjJCqMb<invokedynamic>(var0);
               return new JsonPrimitive(var3 >>> (659653109 ^ 659653108) ^ -(var3 & 1L));
            default:
               throw new IOException(f5784);
         }
      }
   }

   static byte[] m3237(JsonObject var0, byte[] var1) throws IOException {
      byte[] var3 = null;
      int var2 = 98160;

      while(true) {
         switch (var2) {
            case 98160:
               var3 = var0.uxJQDevZBD6xztg<invokedynamic>(var0, var1);
               var2 = 168256;
               break;
            case 168256:
               return var3;
            default:
               throw new AssertionError();
         }
      }
   }

   private static String m2601(DataInputStream var0, List var1) throws IOException {
      String var3 = null;
      int var2 = 52458;

      while(true) {
         switch (var2) {
            case 52458:
               var3 = var0.BDz2DfeGSFuX9vq5SM2AP<invokedynamic>(var0, var1);
               var2 = 74591;
               break;
            case 74591:
               return var3;
            default:
               throw new AssertionError();
         }
      }
   }

   private static JsonElement m0054(DataInputStream var0, List var1, int var2) throws IOException {
      JsonElement var4 = null;
      char var3 = 3622;

      while(true) {
         switch (var3) {
            case 'ฦ':
               var4 = m1242(var0, var1, var2);
               var3 = 'ꖰ';
               break;
            case 'ꖰ':
               return var4;
            default:
               throw new AssertionError();
         }
      }
   }

   // $FF: synthetic method
   private static void m0440(JsonElement var0, DataOutputStream var1, Map var2, int var3) {
      m0037(var0, var1, var2, var3);
   }

   // $FF: synthetic method
   private static long m0614(DataInputStream var0) {
      return m1647(var0);
   }

   // $FF: synthetic method
   private static void m1207(JsonElement var0, DataOutputStream var1, Map var2, int var3) {
      m0037(var0, var1, var2, var3);
   }

   // $FF: synthetic method
   private static JsonElement m1242(DataInputStream var0, List var1, int var2) {
      return m2370(var0, var1, var2);
   }

   static {
      f7710 = f3247[0];
      f3963 = f3247[1];
      f0735 = f3247[2];
      f6318 = f3247[3];
      f1991 = f3247[4];
      f7127 = f3247[5];
      f7730 = f3247[6];
      f7190 = f3247[7];
      f5253 = f3247[8];
      f4423 = f3247[9];
      f0271 = f3247[10];
      f5299 = f3247[11];
      f0361 = f3247[12];
      f6385 = f3247[13];
      f0696 = f3247[14];
      f8302 = f3247[15];
      f5902 = f3247[16];
      f2643 = f3247[17];
      f7047 = f3247[18];
      f5784 = f3247[19];
      f6509 = f3247[20];
      f4957 = f3247[21];
   }

   // $FF: synthetic method
   private static CallSite m2097(MethodHandles.Lookup var0, String var1, MethodType var2, Class var3, int var4) throws NoSuchMethodException, IllegalAccessException {
      return C0126.m3123(var0, var1, var2, var3, f3247[var4]);
   }
}
