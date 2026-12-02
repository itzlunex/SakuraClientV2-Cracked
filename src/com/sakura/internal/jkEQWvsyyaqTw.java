package com.sakura.internal;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class jkEQWvsyyaqTw {
   public static String[] m1616(String var0) {
      try {
         byte[] var1 = Base64.getDecoder().decode(var0);
         byte[] var2 = ByteBuffer.allocate(32).putLong(C0981.m0164() ^ DPuzrpwUrjVVSCV.m2844()).putLong(C0981.m1050() ^ DPuzrpwUrjVVSCV.m2871()).putLong(C0981.m1972() ^ DPuzrpwUrjVVSCV.m1642()).putLong(C0981.m2268() ^ DPuzrpwUrjVVSCV.m1694()).array();

         byte[] var3;
         try {
            Cipher var4 = Cipher.getInstance("ChaCha20-Poly1305");
            var4.init(2, new SecretKeySpec(var2, "ChaCha20"), new IvParameterSpec(Arrays.copyOf(var1, 12)));
            var3 = var4.doFinal(Arrays.copyOfRange(var1, 12, var1.length));
         } finally {
            Arrays.fill(var2, (byte)0);
         }

         String[] var30;
         try {
            ByteBuffer var29 = ByteBuffer.wrap(var3);
            int var5 = var29.getInt();
            if (var5 < 0 || var5 > 4096) {
               throw new IOException();
            }

            String[] var6 = new String[var5];

            for(int var7 = 0; var7 < var5; ++var7) {
               int var8 = var29.getInt();
               if (var8 < 0 || var8 > 65535) {
                  throw new IOException();
               }

               char[] var9 = new char[var8];

               try {
                  for(int var10 = 0; var10 < var8; ++var10) {
                     var9[var10] = var29.getChar();
                  }

                  var6[var7] = (new String(var9)).intern();
               } finally {
                  Arrays.fill(var9, '\u0000');
               }
            }

            var30 = var6;
         } finally {
            Arrays.fill(var3, (byte)0);
         }

         return var30;
      } catch (Exception var28) {
         throw new ExceptionInInitializerError(var28);
      }
   }
}
