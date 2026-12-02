package com.sakura.internal;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class C0874 {
   public static String[] m2101(String var0) {
      try {
         byte[] var1 = Base64.getDecoder().decode(var0);
         byte[] var2 = ByteBuffer.allocate(16).putLong(uupPSzDHwopibfarMwhy.m1173() ^ C0637.m0430()).putLong(uupPSzDHwopibfarMwhy.m0526() ^ C0637.m2625()).array();

         byte[] var3;
         try {
            Cipher var4 = Cipher.getInstance("AES/GCM/NoPadding");
            var4.init(2, new SecretKeySpec(var2, "AES"), new GCMParameterSpec(128, Arrays.copyOfRange(var1, 0, 12)));
            var3 = var4.doFinal(var1, 12, var1.length - 12);
         } finally {
            Arrays.fill(var2, (byte)0);
         }

         String[] var38;
         try {
            DataInputStream var37 = new DataInputStream(new ByteArrayInputStream(var3));

            try {
               int var5 = var37.readInt();
               if (var5 < 0 || var5 > 4096) {
                  throw new IOException();
               }

               String[] var6 = new String[var5];

               for(int var7 = 0; var7 < var5; ++var7) {
                  int var8 = var37.readInt();
                  if (var8 < 0 || var8 > 65535) {
                     throw new IOException();
                  }

                  char[] var9 = new char[var8];

                  try {
                     for(int var10 = 0; var10 < var8; ++var10) {
                        var9[var10] = var37.readChar();
                     }

                     var6[var7] = (new String(var9)).intern();
                  } finally {
                     Arrays.fill(var9, '\u0000');
                  }
               }

               var38 = var6;
            } catch (Throwable var34) {
               try {
                  var37.close();
               } catch (Throwable var31) {
                  var34.addSuppressed(var31);
               }

               throw var34;
            }

            var37.close();
         } finally {
            Arrays.fill(var3, (byte)0);
         }

         return var38;
      } catch (Exception var36) {
         throw new ExceptionInInitializerError(var36);
      }
   }
}
