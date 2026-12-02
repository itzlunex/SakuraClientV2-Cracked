package com.sakura.hud;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.sakura.gui.C0565;
import com.sakura.internal.C0126;
import com.sakura.internal.C0925;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

public final class C0301 {
   private static final int f6047 = 1048576;
   private static final int f1931 = 1500000;
   private static final String f3474;
   private static final byte[] f4535;
   // $FF: synthetic field
   private static final String[] f2313 = C0925.m1536("FGJY0e/OwKBu+3kLcHfTkSnNh77mPEXY7O6kRe6uOh9p2dK+tchBDIuv5iMxNPa1W6DxHydvty0msDnV7xcHK/ezIipvVd3BKFaMHRTiqps91uFsMc5HNYfTpJY6wKwaoYsC3MBBYp1xvWDFUtMmvNpkFRrM9fWDzHJ8JyoLBIMalQmKUce1KPjow7E0VrGRtgnT67ShaV+uwG9GlSS5QM6g+g340yqIsZSO9e95TxW6mn0mUdKykBf6eNeAOa6El9eDgoamFlpo0Dwsh2+ckpbuBcapGWWOk3OlcPyrWoeBvIcbSCzIDcJir8sH0E5vTayWRfwHv8k3XoGQ0sYgr7Q1YorZrtEioUppHLTpds0WISbdiOCQkz/ZAlotyBYc8JjyoRhnrR/MK30oEqyrthjKisWlE9+KCcjd7pUt+RGFp0evJZJPxxYt4AlnmNoA4HXwGyJqm1wqRFf8L6Gc4xzHiA0kVtzH+vTnYpjfNFf8VapxoEksKLaieTSBdlt1wB7LL5HJlF5zNbv7Y6PKYqsWY5cXFDI8FlGli2PLrxyM1mRaDHxNc2QsHQ8pDTsRDcW0ZbEiUjbs65xrdHRQ9i+Y+IckCanOfU+YdTM01uN2ue51EsEm/wS6147jJpXQ9P65vVroZFLVV2ehBuaIwiu62Ehk3nxLjySXwumm6CLK+9XuJD0fKHtuihCyxd63WzTtzyMurLjGMqFdUjQ0n2BzsGNp9vIlH0XO5lWnLaR7Cll0Qpo/rg==");
   // $FF: synthetic field
   private static final String ee4dr6dnbtgo;
   // $FF: synthetic field
   private static final String f4451;
   // $FF: synthetic field
   private static final String kYPBEDQXJWSexdxw;
   // $FF: synthetic field
   private static final String f4624;
   // $FF: synthetic field
   private static final String f0197;
   // $FF: synthetic field
   private static final String f5251;
   // $FF: synthetic field
   private static final String f6646;
   // $FF: synthetic field
   private static final String f2993;
   // $FF: synthetic field
   private static final String f5212;
   // $FF: synthetic field
   private static final String f4469;
   // $FF: synthetic field
   private static final String f1285;
   // $FF: synthetic field
   private static final String f2112;
   // $FF: synthetic field
   private static final String f2390;
   // $FF: synthetic field
   private static final String f7574;

   private static byte[] m3249() {
      return uNxwS35mfZiBCcFgJEc<invokedynamic>();
   }

   public static String m0128(JsonObject var0) throws IOException {
      if ((932866296 * 932866297 & 1) != 0) {
         int var10000 = 1825983912;
      }

      C0565.m2548(var0);
      byte[] var1 = (new Gson()).toJson(var0).getBytes(StandardCharsets.UTF_8);
      if (var1.length > (-641788869 ^ -642837445)) {
         throw new IOException(kYPBEDQXJWSexdxw);
      } else {
         String var2 = m1565(var0);
         String var3 = m1326(var1, ee4dr6dnbtgo);
         byte[] var6 = C0098.m3237(var0, f4535);
         String var4 = var6.YL5hBL7AisJK<invokedynamic>(var6, f4624);
         String var5 = var4.length() < var3.length() ? var4 : var3;
         return var5.length() < var2.length() ? var5 : var2;
      }
   }

   private static String m2284(byte[] var0, String var1) throws IOException {
      if ((-1114072283 * -1114072282 & 1) != 0) {
         int var10000 = 822025279;
      }

      Deflater var2 = new Deflater(9);

      String var9;
      try {
         var2.setDictionary(f4535);
         var2.setInput(var0);
         var2.finish();
         ByteArrayOutputStream var3 = new ByteArrayOutputStream();
         byte[] var4 = new byte[1454065413 ^ 1454069509];

         while(!var2.finished()) {
            int var5 = var2.deflate(var4);
            if (var5 == 0 && !var2.finished()) {
               throw new IOException(f5251);
            }

            var3.write(var4, 1711819823 ^ 1711819823, var5);
         }

         var9 = var1 + Base64.getUrlEncoder().withoutPadding().encodeToString(var3.toByteArray());
      } finally {
         var2.end();
      }

      return var9;
   }

   public static JsonObject m0634(String var0) throws IOException {
      if ((-1104841796 * -1104841795 & 1) != 0) {
         int var10000 = 633838865;
      }

      if (var0 != null && var0.length() <= (1182635127 ^ 1181447959)) {
         var0 = var0.strip();
         boolean var1 = var0.startsWith(f4624);
         if (!var1 && !var0.startsWith(ee4dr6dnbtgo)) {
            return var0.TBZRVGn5J2mA7gr<invokedynamic>(var0);
         } else {
            String var2 = var0.substring(ee4dr6dnbtgo.length());
            if (!var2.isEmpty() && var2.matches(f4469)) {
               Inflater var3 = new Inflater();

               JsonObject var7;
               try {
                  var3.setInput(Base64.getUrlDecoder().decode(var2));
                  ByteArrayOutputStream var4 = new ByteArrayOutputStream();
                  byte[] var5 = new byte[1361720270 ^ 1361716174];

                  while(!var3.finished()) {
                     int var6 = var3.inflate(var5);
                     if (var6 > 0) {
                        if (var4.size() + var6 > (1621790918 ^ 1622839494)) {
                           throw new IOException(kYPBEDQXJWSexdxw);
                        }

                        var4.write(var5, 0, var6);
                     } else if (var3.needsDictionary()) {
                        var3.setDictionary(f4535);
                     } else if (!var3.finished()) {
                        throw new IOException(f2112);
                     }
                  }

                  if (var3.getRemaining() != 0) {
                     throw new IOException(f2390);
                  }

                  byte[] var14 = var4.toByteArray();
                  if (var1) {
                     var14 = (new Gson()).toJson(C0098.m2780(var14, f4535)).getBytes(StandardCharsets.UTF_8);
                  }

                  var7 = var14.UvnbkiaVLDHP<invokedynamic>(var14);
               } catch (DataFormatException | IllegalArgumentException var11) {
                  throw new IOException(f1285, var11);
               } finally {
                  var3.end();
               }

               return var7;
            } else {
               throw new IOException(f1285);
            }
         }
      } else {
         throw new IOException(f2993);
      }
   }

   static {
      ee4dr6dnbtgo = f2313[0];
      f4451 = f2313[1];
      kYPBEDQXJWSexdxw = f2313[2];
      f4624 = f2313[3];
      f0197 = f2313[4];
      f5251 = f2313[5];
      f6646 = f2313[6];
      f2993 = f2313[7];
      f5212 = f2313[8];
      f4469 = f2313[9];
      f1285 = f2313[10];
      f2112 = f2313[11];
      f2390 = f2313[12];
      f7574 = f2313[13];
      f3474 = ee4dr6dnbtgo;
      f4535 = m3249();
   }

   // $FF: synthetic method
   private static String m1565(JsonObject var0) {
      return C0565.m0426(var0);
   }

   // $FF: synthetic method
   private static String m1326(byte[] var0, String var1) {
      return m2284(var0, var1);
   }

   // $FF: synthetic method
   private static CallSite m3141(MethodHandles.Lookup var0, String var1, MethodType var2, Class var3, int var4) throws NoSuchMethodException, IllegalAccessException {
      return C0126.m3123(var0, var1, var2, var3, f2313[var4]);
   }

   // $FF: synthetic method
   private static CallSite m2388(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f2313[var3] + var4;
   }
}
