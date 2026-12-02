package com.sakura.loader;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.security.CodeSigner;
import java.security.MessageDigest;
import java.security.cert.Certificate;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.List;
import java.util.Set;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;

public final class Bootstrap {
   private static final String f3895 = "META-INF/sakura.integrity";
   private static final String f2254 = "06579025c47f5f5d44418fd20c6422f10205ba5fb2cc482313b2d43eb85a9080";
   private static final String f1164 = "c2777a78170ada55a5c60516ec9cd5b5699a52886fca283d1af419c948b613a1";
   private static boolean f6452;

   public static synchronized void m0254() {
      if (!f6452) {
         try {
            List var0 = ((ModContainer)FabricLoader.getInstance().getModContainer("sakura").orElseThrow()).getOrigin().getPaths();
            if (var0.size() == 1 && Files.isRegularFile((Path)var0.getFirst(), new LinkOption[]{LinkOption.NOFOLLOW_LINKS})) {
               m0826((Path)var0.getFirst());
               f6452 = true;
            } else {
               throw new SecurityException("A signed release JAR is required");
            }
         } catch (Exception var1) {
            throw new SecurityException("Sakura release integrity verification failed", var1);
         }
      }
   }

   public static void m0826(Path var0) throws Exception {
      JarFile var1 = new JarFile(var0.toFile(), true);

      try {
         HashSet var2 = new HashSet();
         Enumeration var3 = var1.entries();

         while(var3.hasMoreElements()) {
            String var4 = ((JarEntry)var3.nextElement()).getName();
            if (!var2.add(var4)) {
               throw new SecurityException("Duplicate archive entry");
            }
         }

         byte[] var15 = m1478(var1, "META-INF/sakura.integrity", 1048576, true);
         if (!m0483(var15).equals("06579025c47f5f5d44418fd20c6422f10205ba5fb2cc482313b2d43eb85a9080")) {
            throw new SecurityException("Integrity manifest changed");
         }

         String var10000 = Bootstrap.class.getName();
         String var16 = var10000.replace('.', '/') + ".class";
         m1478(var1, var16, 1048576, true);
         DataInputStream var5 = new DataInputStream(new ByteArrayInputStream(var15));

         try {
            label96: {
               int var6 = var5.readInt();
               if (var6 >= 1 && var6 <= 4096) {
                  HashSet var7 = new HashSet();

                  for(int var8 = 0; var8 < var6; ++var8) {
                     String var9 = var5.readUTF();
                     String var10 = var5.readUTF();
                     if (var9.contains("..") || var9.startsWith("/") || !var7.add(var9)) {
                        throw new SecurityException("Invalid integrity entry");
                     }

                     if (!m0483(m1478(var1, var9, 16777216, true)).equals(var10)) {
                        throw new SecurityException("Release entry changed: " + var9);
                     }
                  }

                  if (var5.read() != -1) {
                     throw new SecurityException("Invalid integrity manifest");
                  }

                  var7.add(var16);
                  var7.add("META-INF/sakura.integrity");
                  var7.add("META-INF/MANIFEST.MF");
                  Enumeration var17 = var1.entries();

                  JarEntry var18;
                  do {
                     if (!var17.hasMoreElements()) {
                        break label96;
                     }

                     var18 = (JarEntry)var17.nextElement();
                  } while(var18.isDirectory() || var7.contains(var18.getName()) || var18.getName().matches("META-INF/[A-Za-z0-9_-]{1,8}\\.(SF|RSA|DSA|EC)"));

                  throw new SecurityException("Unexpected release entry");
               }

               throw new SecurityException("Integrity entry limit");
            }
         } catch (Throwable var13) {
            try {
               var5.close();
            } catch (Throwable var12) {
               var13.addSuppressed(var12);
            }

            throw var13;
         }

         var5.close();
      } catch (Throwable var14) {
         try {
            var1.close();
         } catch (Throwable var11) {
            var14.addSuppressed(var11);
         }

         throw var14;
      }

      var1.close();
   }

   public static byte[] m2509(String var0) throws IOException {
      if (!Set.of("/sakurabridge/nowplaying.js", "/sakurabridge/nowplaying.ps1", "/sakurabridge/nowplaying-all.ps1").contains(var0)) {
         throw new IOException("Unknown bundled media code");
      } else {
         m0254();

         try {
            Path var1 = (Path)((ModContainer)FabricLoader.getInstance().getModContainer("sakura").orElseThrow()).getOrigin().getPaths().getFirst();
            JarFile var2 = new JarFile(var1.toFile(), true);

            byte[] var3;
            try {
               var3 = m1478(var2, var0.substring(1), 32768, true);
            } catch (Throwable var6) {
               try {
                  var2.close();
               } catch (Throwable var5) {
                  var6.addSuppressed(var5);
               }

               throw var6;
            }

            var2.close();
            return var3;
         } catch (Exception var7) {
            throw new IOException("Bundled media code verification failed", var7);
         }
      }
   }

   public static InputStream m0704(Class var0, String var1) throws IOException {
      return new ByteArrayInputStream(m2509(var1));
   }

   private static byte[] m1478(JarFile var0, String var1, int var2, boolean var3) throws Exception {
      JarEntry var4 = var0.getJarEntry(var1);
      if (var4 != null && !var4.isDirectory() && var4.getSize() <= (long)var2) {
         InputStream var6 = var0.getInputStream(var4);

         byte[] var5;
         try {
            var5 = var6.readNBytes(var2 + 1);
         } catch (Throwable var13) {
            if (var6 != null) {
               try {
                  var6.close();
               } catch (Throwable var12) {
                  var13.addSuppressed(var12);
               }
            }

            throw var13;
         }

         if (var6 != null) {
            var6.close();
         }

         if (var5.length > var2) {
            throw new SecurityException("Oversized release entry");
         } else {
            if (var3) {
               CodeSigner[] var14 = var4.getCodeSigners();
               boolean var7 = false;
               if (var14 != null) {
                  for(CodeSigner var11 : var14) {
                     if (m0483(((Certificate)var11.getSignerCertPath().getCertificates().getFirst()).getEncoded()).equals("c2777a78170ada55a5c60516ec9cd5b5699a52886fca283d1af419c948b613a1")) {
                        var7 = true;
                     }
                  }
               }

               if (!var7) {
                  throw new SecurityException("Release entry has no expected signature");
               }
            }

            return var5;
         }
      } else {
         throw new SecurityException("Missing or oversized release entry");
      }
   }

   private static String m0483(byte[] var0) throws Exception {
      return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(var0));
   }
}
