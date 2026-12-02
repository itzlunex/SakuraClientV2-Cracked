package com.sakura.config;

import com.sakura.internal.C0540;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.DirectoryStream;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.AclEntry;
import java.nio.file.attribute.AclEntryPermission;
import java.nio.file.attribute.AclEntryType;
import java.nio.file.attribute.AclFileAttributeView;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.PosixFileAttributeView;
import java.nio.file.attribute.PosixFilePermissions;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public final class C0466 {
   private final Path f7467;
   private static final Set f6842;
   private static final Set f0301;
   // $FF: synthetic field
   private static final String[] f6688;
   // $FF: synthetic field
   private static final String f5320;
   // $FF: synthetic field
   private static final String f4412;
   // $FF: synthetic field
   private static final String f1997;
   // $FF: synthetic field
   private static final String f6822;
   // $FF: synthetic field
   private static final String f6539;
   // $FF: synthetic field
   private static final String f1949;
   // $FF: synthetic field
   private static final String f4737;
   // $FF: synthetic field
   private static final String f3319;
   // $FF: synthetic field
   private static final String f6841;
   // $FF: synthetic field
   private static final String f1730;
   // $FF: synthetic field
   private static final String f1797;
   // $FF: synthetic field
   private static final String[] f3376 = new String[]{"Configuration path is outside its root", "Directory is outside its root", "Missing configuration parent", "Configuration directory links are not supported", "Invalid configuration root", "Configuration exceeds its size limit", ".sakura-\u0001.tmp", "posix", ".listing", "rwx------", "rw-------"};
   // $FF: synthetic field
   private static final String f6193;
   // $FF: synthetic field
   private static final String f2351;
   // $FF: synthetic field
   private static final String f5636;
   // $FF: synthetic field
   private static final String f2691;
   // $FF: synthetic field
   private static final String f6507;
   // $FF: synthetic field
   private static final String f8284;
   // $FF: synthetic field
   private static final String f0059;
   // $FF: synthetic field
   private static final String f4733;
   // $FF: synthetic field
   private static final String f4947;
   // $FF: synthetic field
   private static final String f4221;
   // $FF: synthetic field
   private static final String f6493;

   public C0466(Path var1) {
      this.f7467 = var1.toAbsolutePath().normalize();
   }

   public Path m2884() {
      return this.f7467;
   }

   private Path m3084(Path var1) throws IOException {
      Path var2 = var1.toAbsolutePath().normalize();
      if (var2.startsWith(this.f7467) && !var2.equals(this.f7467)) {
         return var2;
      } else {
         throw new IOException(f5320);
      }
   }

   public synchronized void m1572(Path var1) throws IOException {
      Path var2 = var1.toAbsolutePath().normalize();
      if (!var2.startsWith(this.f7467)) {
         throw new IOException(f4412);
      } else {
         Path var3 = this.f7467.getParent();
         if (var3 != null && Files.isDirectory(var3, new LinkOption[0])) {
            Path var4 = this.f7467;

            while(true) {
               if (Files.exists(var4, new LinkOption[]{LinkOption.NOFOLLOW_LINKS})) {
                  BasicFileAttributes var5 = Files.readAttributes(var4, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
                  if (!var5.isDirectory() || var5.isSymbolicLink()) {
                     throw new IOException(f6822);
                  }
               } else {
                  try {
                     Files.createDirectory(var4, PosixFilePermissions.asFileAttribute(f6842));
                  } catch (UnsupportedOperationException var6) {
                     Files.createDirectory(var4);
                  } catch (FileAlreadyExistsException var7) {
                     if (Files.isSymbolicLink(var4) || !Files.isDirectory(var4, new LinkOption[]{LinkOption.NOFOLLOW_LINKS})) {
                        throw var7;
                     }
                  }
               }

               if (!var4.equals(this.f7467)) {
                  m2965(var4, f6842);
               }

               if (var4.equals(var2)) {
                  return;
               }

               var4 = var4.resolve(this.f7467.relativize(var2).getName(this.f7467.relativize(var4).toString().isEmpty() ? 0 : this.f7467.relativize(var4).getNameCount()));
            }
         } else {
            throw new IOException(f1997);
         }
      }
   }

   private static void m2965(Path var0, Set var1) throws IOException {
      try {
         ((PosixFileAttributeView)Files.getFileAttributeView(var0, PosixFileAttributeView.class, LinkOption.NOFOLLOW_LINKS)).setPermissions(var1);
      } catch (NullPointerException | UnsupportedOperationException var5) {
         AclFileAttributeView var3 = (AclFileAttributeView)Files.getFileAttributeView(var0, AclFileAttributeView.class, LinkOption.NOFOLLOW_LINKS);
         if (var3 != null) {
            AclEntry var4 = AclEntry.newBuilder().setType(AclEntryType.ALLOW).setPrincipal(var3.getOwner()).setPermissions(EnumSet.allOf(AclEntryPermission.class)).build();
            var3.setAcl(List.of(var4));
         }
      }

   }

   private void m2046(Path var1) throws IOException {
      Path var2 = this.f7467;
      if (!Files.isSymbolicLink(var2) && Files.isDirectory(var2, new LinkOption[]{LinkOption.NOFOLLOW_LINKS})) {
         Path var3 = this.f7467.relativize(var1);
         if (!var3.toString().isEmpty()) {
            for(Path var5 : var3) {
               var2 = var2.resolve(var5);
               if (Files.isSymbolicLink(var2) || !Files.isDirectory(var2, new LinkOption[]{LinkOption.NOFOLLOW_LINKS})) {
                  throw new IOException(f6822);
               }
            }
         }

      } else {
         throw new IOException(f6539);
      }
   }

   public byte[] m0369(Path var1, int var2) throws IOException {
      Path var3 = this.m3084(var1);

      byte[] var9;
      try (com_sakura_ROOT.config.C0903 var4 = new com_sakura_ROOT.config.C0903(this, var3, false)) {
         var4.m0035(var3.getFileName(), false);
         SeekableByteChannel var5 = var4.m0514(var3.getFileName(), Set.of(StandardOpenOption.READ, LinkOption.NOFOLLOW_LINKS));

         try {
            if (var5.size() > (long)var2) {
               throw new IOException(f1949);
            }

            ByteArrayOutputStream var6 = new ByteArrayOutputStream();
            ByteBuffer var7 = ByteBuffer.allocate(Math.min(8192, var2 + 1));

            int var8;
            while((var8 = var5.read(var7)) != -1) {
               if (var6.size() + var8 > var2) {
                  throw new IOException(f1949);
               }

               var6.write(var7.array(), 0, var8);
               var7.clear();
            }

            var9 = var6.toByteArray();
         } catch (Throwable var12) {
            if (var5 != null) {
               try {
                  var5.close();
               } catch (Throwable var11) {
                  var12.addSuppressed(var11);
               }
            }

            throw var12;
         }

         if (var5 != null) {
            var5.close();
         }
      }

      return var9;
   }

   public void m1806(Path var1, byte[] var2, int var3) throws IOException {
      if (var2.length > var3) {
         throw new IOException(f1949);
      } else {
         Path var4 = this.m3084(var1);

         try (com_sakura_ROOT.config.C0903 var5 = new com_sakura_ROOT.config.C0903(this, var4, true)) {
            var5.m0035(var4.getFileName(), true);
            Path var6 = Path.of(String.valueOf(UUID.randomUUID()).makeConcatWithConstants<invokedynamic>(String.valueOf(UUID.randomUUID())));
            boolean var7 = false;

            try {
               Set var8 = Set.of(StandardOpenOption.WRITE, StandardOpenOption.CREATE_NEW, LinkOption.NOFOLLOW_LINKS);
               FileAttribute[] var9 = Files.getFileStore(var5.f5379).supportsFileAttributeView(f3319) ? new FileAttribute[]{PosixFilePermissions.asFileAttribute(f0301)} : new FileAttribute[0];
               SeekableByteChannel var10 = var5.m0514(var6, var8, var9);

               try {
                  var7 = true;
                  ByteBuffer var11 = ByteBuffer.wrap(var2);

                  while(var11.hasRemaining()) {
                     var10.write(var11);
                  }

                  if (var10 instanceof FileChannel) {
                     FileChannel var12 = (FileChannel)var10;
                     var12.force(true);
                  }
               } catch (Throwable var21) {
                  if (var10 != null) {
                     try {
                        var10.close();
                     } catch (Throwable var20) {
                        var21.addSuppressed(var20);
                     }
                  }

                  throw var21;
               }

               if (var10 != null) {
                  var10.close();
               }

               var5.m0035(var4.getFileName(), true);
               var5.m0656(var6, var5, var4.getFileName());
               var7 = false;
               m2965(var4, f0301);
            } finally {
               if (var7) {
                  var5.m0558(var6);
               }

            }
         }

      }
   }

   public void m1629(Path var1) throws IOException {
      Path var2 = this.m3084(var1);

      try (com_sakura_ROOT.config.C0903 var3 = new com_sakura_ROOT.config.C0903(this, var2, false)) {
         var3.m0035(var2.getFileName(), false);
         var3.m0558(var2.getFileName());
      }

   }

   public void m1471(Path var1, Path var2) throws IOException {
      Path var3 = this.m3084(var1);
      Path var4 = this.m3084(var2);

      try (
         com_sakura_ROOT.config.C0903 var5 = new com_sakura_ROOT.config.C0903(this, var3, false);
         com_sakura_ROOT.config.C0903 var6 = new com_sakura_ROOT.config.C0903(this, var4, true);
      ) {
         var5.m0035(var3.getFileName(), false);

         try {
            var6.m0947(var4.getFileName());
            throw new FileAlreadyExistsException(var4.toString());
         } catch (NoSuchFileException var11) {
            var5.m0656(var3.getFileName(), var6, var4.getFileName());
         }
      }

   }

   public boolean m0890(Path var1) throws IOException {
      Path var2 = this.m3084(var1);

      try (com_sakura_ROOT.config.C0903 var3 = new com_sakura_ROOT.config.C0903(this, var2, false)) {
         var3.m0035(var2.getFileName(), false);
         return true;
      } catch (NoSuchFileException var8) {
         return false;
      }
   }

   public List m1696(Path var1, String var2) throws IOException {
      this.m1572(var1);
      ArrayList var3 = new ArrayList();

      try (com_sakura_ROOT.config.C0903 var4 = new com_sakura_ROOT.config.C0903(this, var1.resolve(f6841), false)) {
         Object var5 = var4.rMQr44A6LZNB;
         DirectoryStream var6 = null;
         if (var5 == null) {
            this.m2046(var1);
            var6 = Files.newDirectoryStream(var1);
            var5 = var6;
         }

         try {
            for(Path var8 : var5) {
               Path var9 = var8.getFileName();
               if (var9.toString().matches(var2)) {
                  try {
                     var4.m0035(var9, false);
                     var3.add(var9.toString());
                  } catch (IOException var17) {
                  }
               }
            }
         } finally {
            if (var6 != null) {
               var6.close();
            }

         }
      }

      return var3;
   }

   static {
      f6193 = f3376[0];
      f2351 = f3376[1];
      f5636 = f3376[2];
      f2691 = f3376[3];
      f6507 = f3376[4];
      f8284 = f3376[5];
      f0059 = f3376[6];
      f4733 = f3376[7];
      f4947 = f3376[8];
      f4221 = f3376[9];
      f6493 = f3376[10];
      f6688 = new String[]{f6193, f2351, f5636, f2691, f6507, f8284, f0059, f4733, f4947, f4221, f6493};
      f5320 = f6688[0];
      f4412 = f6688[1];
      f1997 = f6688[2];
      f6822 = f6688[3];
      f6539 = f6688[4];
      f1949 = f6688[5];
      f4737 = f6688[6];
      f3319 = f6688[7];
      f6841 = f6688[8];
      f1730 = f6688[9];
      f1797 = f6688[10];
      f6842 = PosixFilePermissions.fromString(f1730);
      f0301 = PosixFilePermissions.fromString(f1797);
   }

   // $FF: synthetic method
   private static CallSite m2072(MethodHandles.Lookup var0, String var1, MethodType var2, int var3, Object... var4) throws StringConcatException {
      return var0 + var1 + var2 + f6688[var3] + var4;
   }
}
