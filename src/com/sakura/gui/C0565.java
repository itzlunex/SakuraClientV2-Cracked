package com.sakura.gui;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.sakura.config.C0403;
import com.sakura.internal.C0407;
import com.sakura.hud.C0301;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public final class C0565 {
   public static final int f5691 = 1048576;
   public static final int f3827 = 1500000;
   private static final Gson f3581;
   // $FF: synthetic field
   private static final String[] f0769;
   // $FF: synthetic field
   private static final String f7240;
   // $FF: synthetic field
   private static final String f6216;
   // $FF: synthetic field
   private static final String f3575;
   // $FF: synthetic field
   private static final String f0906;
   // $FF: synthetic field
   private static final String f7838;
   // $FF: synthetic field
   private static final String f2614;
   // $FF: synthetic field
   private static final String f0440;
   // $FF: synthetic field
   private static final String f6368;
   // $FF: synthetic field
   private static final String f4691;
   // $FF: synthetic field
   private static final String f4586;
   // $FF: synthetic field
   private static final String f7126;
   // $FF: synthetic field
   private static final String f4409;
   // $FF: synthetic field
   private static final String VAwmvubPjtRLNTN;
   // $FF: synthetic field
   private static final String f3252;
   // $FF: synthetic field
   private static final String f3265;
   // $FF: synthetic field
   private static final String f7414;
   // $FF: synthetic field
   private static final String f5298;
   // $FF: synthetic field
   private static final String f3638;
   // $FF: synthetic field
   private static final String f1919;
   // $FF: synthetic field
   private static final String f7493;
   // $FF: synthetic field
   private static final String f2724;
   // $FF: synthetic field
   private static final String f4530;
   // $FF: synthetic field
   private static final String f6853;
   // $FF: synthetic field
   private static final String f0986;
   // $FF: synthetic field
   private static final String f1749;
   // $FF: synthetic field
   private static final String f1072;
   // $FF: synthetic field
   private static final String f1471;
   // $FF: synthetic field
   private static final String f4349;
   // $FF: synthetic field
   private static final String f3931;
   // $FF: synthetic field
   private static final String f6249;
   // $FF: synthetic field
   private static final String f4452;
   // $FF: synthetic field
   private static final String f6027;
   // $FF: synthetic field
   private static final String UXykKPfrdaQY;
   // $FF: synthetic field
   private static final String f4905;
   // $FF: synthetic field
   private static final String f1524;
   // $FF: synthetic field
   private static final String[] f4742 = C0407.m0513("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");
   // $FF: synthetic field
   private static final String f8024;
   // $FF: synthetic field
   private static final String f8112;
   // $FF: synthetic field
   private static final String f2258;
   // $FF: synthetic field
   private static final String f2757;
   // $FF: synthetic field
   private static final String f0032;
   // $FF: synthetic field
   private static final String f3602;
   // $FF: synthetic field
   private static final String f6009;
   // $FF: synthetic field
   private static final String f3338;
   // $FF: synthetic field
   private static final String f6813;
   // $FF: synthetic field
   private static final String f3722;
   // $FF: synthetic field
   private static final String f4474;
   // $FF: synthetic field
   private static final String f2181;
   // $FF: synthetic field
   private static final String f6626;
   // $FF: synthetic field
   private static final String f4209;
   // $FF: synthetic field
   private static final String f7791;
   // $FF: synthetic field
   private static final String f1958;
   // $FF: synthetic field
   private static final String f5906;
   // $FF: synthetic field
   private static final String f7946;
   // $FF: synthetic field
   private static final String f6374;
   // $FF: synthetic field
   private static final String f2075;
   // $FF: synthetic field
   private static final String f7171;
   // $FF: synthetic field
   private static final String f5495;
   // $FF: synthetic field
   private static final String f1399;
   // $FF: synthetic field
   private static final String f3832;
   // $FF: synthetic field
   private static final String f3747;
   // $FF: synthetic field
   private static final String f6742;
   // $FF: synthetic field
   private static final String f0101;
   // $FF: synthetic field
   private static final String f6953;
   // $FF: synthetic field
   private static final String f1682;
   // $FF: synthetic field
   private static final String f8285;
   // $FF: synthetic field
   private static final String f6402;
   // $FF: synthetic field
   private static final String qCjmvpkPWLPrzxpK;
   // $FF: synthetic field
   private static final String f0325;
   // $FF: synthetic field
   private static final String f0704;
   // $FF: synthetic field
   private static final String f5766;

   // $FF: synthetic method
   private static String m2587(JsonObject var0) throws IOException {
      if ((142129298 * 142129299 & 1) != 0) {
         int var10000 = 1501416094;
      }

      m2548(var0);
      byte[] var1 = f3581.toJson(var0).getBytes(StandardCharsets.UTF_8);
      if (var1.length > (1037726141 ^ 1036677565)) {
         throw new IOException(f7240);
      } else {
         ByteArrayOutputStream var2 = new ByteArrayOutputStream();
         GZIPOutputStream var3 = new GZIPOutputStream(var2);

         try {
            var3.write(var1);
         } catch (Throwable var7) {
            try {
               var3.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
            }

            throw var7;
         }

         var3.close();
         return Base64.getUrlEncoder().withoutPadding().encodeToString(var2.toByteArray()).makeConcatWithConstants<invokedynamic>(Base64.getUrlEncoder().withoutPadding().encodeToString(var2.toByteArray()));
      }
   }

   // $FF: synthetic method
   private static JsonObject m0357(String var0) throws IOException {
      if (var0 != null && var0.length() <= (921088176 ^ 921719760)) {
         var0 = var0.strip();
         if (!var0.startsWith(f0906)) {
            throw new IOException(f7838);
         } else {
            String var1 = var0.substring(543206962 ^ 543206970);
            if (var1.matches(f2614)) {
               try {
                  byte[] var2 = Base64.getUrlDecoder().decode(var1);
                  ByteArrayOutputStream var3 = new ByteArrayOutputStream();
                  GZIPInputStream var4 = new GZIPInputStream(new ByteArrayInputStream(var2));

                  try {
                     byte[] var5 = new byte[8192];

                     int var6;
                     while((var6 = var4.read(var5)) != (908174223 ^ -908174224)) {
                        int var8 = var3.size();
                        if ((var6 ^ var8) + ((var6 & var8) << 1) > 1048576) {
                           throw new IOException(f6368);
                        }

                        var3.write(var5, -1465552660 ^ -1465552660, var6);
                     }
                  } catch (Throwable var10) {
                     try {
                        var4.close();
                     } catch (Throwable var9) {
                        var10.addSuppressed(var9);
                     }

                     throw var10;
                  }

                  var4.close();
                  return var3.toByteArray().DzWoNRJhSY8jvcebEFTTv<invokedynamic>(var3.toByteArray());
               } catch (IllegalArgumentException var11) {
                  throw new IOException(f4691, var11);
               }
            } else {
               throw new IOException(f0440);
            }
         }
      } else {
         throw new IOException(f3575);
      }
   }

   // $FF: synthetic method
   private static JsonObject m1912(byte[] var0) throws IOException {
      if ((1453300436 * 1453300437 & 1) != 0) {
         int var10000 = -97857911;
      }

      if (var0.length > (-1160825435 ^ -1159776859)) {
         throw new IOException(f7240);
      } else {
         try {
            String var1 = StandardCharsets.UTF_8.newDecoder().onMalformedInput(CodingErrorAction.REPORT).decode(ByteBuffer.wrap(var0)).toString();
            int var2 = 0;
            int var3 = 0;
            int var4 = 1199917776 ^ 1199917776;
            char[] var5 = var1.toCharArray();
            int var6 = var5.length;

            for(int var7 = 314430848 ^ 314430848; var7 < var6; ++var7) {
               char var8 = var5[var7];
               if (var3 != 0) {
                  if (var4 != 0) {
                     var4 = 0;
                  } else if (var8 != '\\') {
                     if (var8 == (1199687514 ^ 1199687544)) {
                        var3 = 973703055 ^ 973703055;
                     }
                  } else {
                     var4 = 1158495444 ^ 1158495445;
                  }
               } else if (var8 == '"') {
                  var3 = 1;
               } else if (var8 != (-455700451 ^ -455700378) && var8 != (1903447206 ^ 1903447293)) {
                  if (var8 == (524164803 ^ 524164798) || var8 == (456626693 ^ 456626776)) {
                     --var2;
                  }
               } else {
                  ++var2;
                  if (var2 > 16) {
                     throw new IOException(f4586);
                  }
               }
            }

            JsonObject var10 = C0403.m1929(var1);
            if (((JsonElement)var10).isJsonObject()) {
               JsonObject var11 = ((JsonElement)var10).getAsJsonObject();
               var11.fxsy46cSZhhJTNoLTEgq<invokedynamic>(var11);
               return var11;
            } else {
               throw new IOException(f7126);
            }
         } catch (IllegalStateException | CharacterCodingException | JsonParseException var9) {
            throw new IOException(f4409, var9);
         }
      }
   }

   public static void m2548(JsonObject var0) throws IOException {
      if (!var0.has(VAwmvubPjtRLNTN) || var0.get(VAwmvubPjtRLNTN).isJsonPrimitive() && var0.get(VAwmvubPjtRLNTN).getAsJsonPrimitive().isNumber() && var0.get(VAwmvubPjtRLNTN).getAsDouble() == (double)1.0F) {
         if (var0.has(f3265) && var0.get(f3265).isJsonObject()) {
            JsonObject var1 = var0.getAsJsonObject(f3265);
            if (var1.size() > (-2115290508 ^ -2115291020)) {
               throw new IOException(f5298);
            } else {
               for(Map.Entry var3 : var1.entrySet()) {
                  if (((String)var3.getKey()).length() <= (657293622 ^ 657293750) && ((JsonElement)var3.getValue()).isJsonObject()) {
                     JsonObject var4 = ((JsonElement)var3.getValue()).getAsJsonObject();

                     for(String var6 : List.of(f1919, f7493)) {
                        if (var4.has(var6) && (!var4.get(var6).isJsonPrimitive() || !var4.getAsJsonPrimitive(var6).isBoolean())) {
                           throw new IOException(var6.makeConcatWithConstants<invokedynamic>(var6));
                        }
                     }

                     if (var4.has(f4530)) {
                        JsonElement var8 = var4.get(f4530);
                        if (!var8.isJsonPrimitive() || !var8.getAsJsonPrimitive().isNumber() || var8.getAsDouble() != (double)var8.getAsInt() || !var8.getAsInt().smDWbz4UXr64<invokedynamic>(var8.getAsInt())) {
                           throw new IOException(f6853);
                        }
                     }

                     if (!var4.has(f0986) || var4.get(f0986).isJsonObject() && var4.getAsJsonObject(f0986).size() <= 256) {
                        if (var4.has(f1072)) {
                           m2718(var4.get(f1072), -2103924004 ^ -2103924002);
                        }
                        continue;
                     }

                     throw new IOException(f1749);
                  }

                  throw new IOException(f3638);
               }

               if (var0.has(f1471)) {
                  var0.get(f1471).HbAuMEJ7rMkaBHwm29LXDnK<invokedynamic>(var0.get(f1471), 288062894 ^ 288062890);
               }

               int[] var10000 = new int[-74642147 ^ -74642148];
               var10000[-1235148818 ^ -1235148818] = 0;
               int[] var7 = var10000;
               var0.bTCPytjoAtZyueEWMSaL<invokedynamic>(var0, 913134268 ^ 913134268, var7);
            }
         } else {
            throw new IOException(f7414);
         }
      } else {
         throw new IOException(f3252);
      }
   }

   private static void m2718(JsonElement var0, int var1) throws IOException {
      if (var0.isJsonArray() && var0.getAsJsonArray().size() >= 2 && var0.getAsJsonArray().size() <= var1) {
         for(JsonElement var3 : var0.getAsJsonArray()) {
            if (!var3.isJsonPrimitive() || !var3.getAsJsonPrimitive().isNumber() || !Double.isFinite(var3.getAsDouble()) || Math.abs(var3.getAsDouble()) > (double)100000.0F) {
               throw new IOException(f3931);
            }
         }

      } else {
         throw new IOException(f4349);
      }
   }

   // $FF: synthetic method
   private static void m1331(JsonElement var0, int var1, int[] var2) throws IOException {
      if (var1 <= (589290262 ^ 589290246) && (var2[-2097543343 ^ -2097543343] += 1449138168 ^ 1449138169) <= 100000) {
         if (!var0.isJsonObject()) {
            if (var0.isJsonArray()) {
               if (var0.getAsJsonArray().size() > (724436999 ^ 724438023)) {
                  throw new IOException(f6027);
               }

               for(JsonElement var4 : var0.getAsJsonArray()) {
                  var4.ekXNEVZU6FQeBfTkcgoHEjC<invokedynamic>(var4, var1 + (-780976550 ^ -780976549), var2);
               }
            } else if (var0.isJsonPrimitive()) {
               JsonPrimitive var7 = var0.getAsJsonPrimitive();
               if (var7.isString() && var7.getAsString().length() > (-730606814 ^ -730598622)) {
                  throw new IOException(UXykKPfrdaQY);
               }

               if (var7.isNumber() && !Double.isFinite(var7.getAsDouble())) {
                  throw new IOException(f4905);
               }
            }
         } else {
            for(Map.Entry var9 : var0.getAsJsonObject().entrySet()) {
               if (((String)var9.getKey()).length() > (-324338111 ^ -324337855)) {
                  throw new IOException(f4452);
               }

               JsonElement var10000 = (JsonElement)var9.getValue();
               int var5 = -1323720843 ^ -1323720844;
               m0112(var10000, (var5 ^ var1) + ((var5 & var1) << 1), var2);
            }
         }

      } else {
         throw new IOException(f6249);
      }
   }

   public static boolean m0567(String var0) {
      if ((-815530185 * -815530184 & 1) != 0) {
         int var10000 = -1239095667;
      }

      return var0.toLowerCase(Locale.ROOT).matches(f1524);
   }

   static {
      f8024 = f4742[0];
      f8112 = f4742[1];
      f2258 = f4742[2];
      f2757 = f4742[3];
      f0032 = f4742[4];
      f3602 = f4742[5];
      f6009 = f4742[6];
      f3338 = f4742[7];
      f6813 = f4742[8];
      f3722 = f4742[9];
      f4474 = f4742[10];
      f2181 = f4742[11];
      f6626 = f4742[12];
      f4209 = f4742[13];
      f7791 = f4742[14];
      f1958 = f4742[15];
      f5906 = f4742[16];
      f7946 = f4742[17];
      f6374 = f4742[18];
      f2075 = f4742[19];
      f7171 = f4742[20];
      f5495 = f4742[21];
      f1399 = f4742[22];
      f3832 = f4742[23];
      f3747 = f4742[24];
      f6742 = f4742[25];
      f0101 = f4742[26];
      f6953 = f4742[27];
      f1682 = f4742[28];
      f8285 = f4742[29];
      f6402 = f4742[30];
      qCjmvpkPWLPrzxpK = f4742[31];
      f0325 = f4742[32];
      f0704 = f4742[33];
      f5766 = f4742[34];
      f0769 = new String[]{f8024, f8112, f2258, f2757, f0032, f3602, f6009, f3338, f6813, f3722, f4474, f2181, f6626, f4209, f7791, f1958, f5906, f7946, f6374, f2075, f7171, f5495, f1399, f3832, f3747, f6742, f0101, f6953, f1682, f8285, f6402, qCjmvpkPWLPrzxpK, f0325, f0704, f5766};
      f7240 = f0769[0];
      f6216 = f0769[1];
      f3575 = f0769[2];
      f0906 = f0769[3];
      f7838 = f0769[4];
      f2614 = f0769[5];
      f0440 = f0769[6];
      f6368 = f0769[7];
      f4691 = f0769[8];
      f4586 = f0769[9];
      f7126 = f0769[10];
      f4409 = f0769[11];
      VAwmvubPjtRLNTN = f0769[12];
      f3252 = f0769[13];
      f3265 = f0769[14];
      f7414 = f0769[15];
      f5298 = f0769[16];
      f3638 = f0769[17];
      f1919 = f0769[18];
      f7493 = f0769[19];
      f2724 = f0769[20];
      f4530 = f0769[21];
      f6853 = f0769[22];
      f0986 = f0769[23];
      f1749 = f0769[24];
      f1072 = f0769[25];
      f1471 = f0769[26];
      f4349 = f0769[27];
      f3931 = f0769[28];
      f6249 = f0769[29];
      f4452 = f0769[30];
      f6027 = f0769[31];
      UXykKPfrdaQY = f0769[32];
      f4905 = f0769[33];
      f1524 = f0769[34];
      f3581 = new Gson();
   }

   public static String m2598(JsonObject var0) throws IOException {
      return C0301.m0128(var0);
   }

   public static JsonObject m2846(String var0) throws IOException {
      return C0301.m0634(var0);
   }

   public static JsonObject m1532(byte[] var0) throws IOException {
      JsonObject var2 = null;
      int var1 = 27101;

      while(true) {
         switch (var1) {
            case 27101:
               var2 = var0.ByZvJmW4mH4mg<invokedynamic>(var0);
               var1 = 66620;
               break;
            case 66620:
               return var2;
            default:
               throw new AssertionError();
         }
      }
   }

   private static void m0112(JsonElement var0, int var1, int[] var2) throws IOException {
      int var3 = 17535;

      while(true) {
         switch (var3) {
            case 17535:
               m1331(var0, var1, var2);
               var3 = 113208;
               break;
            case 113208:
               return;
            default:
               throw new AssertionError();
         }
      }
   }

   // $FF: synthetic method
   private static CallSite m3363(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f0769[var3] + var4;
   }

   public static String m0426(JsonObject var0) throws IOException {
      String var2 = null;
      int var1 = 52291;

      while(true) {
         switch (var1) {
            case 52291:
               var2 = m2587(var0);
               var1 = 132472;
               break;
            case 132472:
               return var2;
            default:
               throw new AssertionError();
         }
      }
   }

   public static JsonObject m0831(String var0) throws IOException {
      JsonObject var2 = null;
      int var1 = 67189;

      while(true) {
         switch (var1) {
            case 67189:
               var2 = m0357(var0);
               var1 = 117278;
               break;
            case 117278:
               return var2;
            default:
               throw new AssertionError();
         }
      }
   }
}
