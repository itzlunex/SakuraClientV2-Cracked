package com.sakura.config;

import com.sakura.internal.C0569;
import java.io.IOException;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.SecureDirectoryStream;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributeView;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

final class C0903 implements AutoCloseable {
   final Path f5379;
   final List f8182;
   SecureDirectoryStream rMQr44A6LZNB;
   // $FF: synthetic field
   final C0466 f4866;
   // $FF: synthetic field
   private static final String[] f0121;
   // $FF: synthetic field
   private static final String f7675;
   // $FF: synthetic field
   private static final String[] f6180 = C0569.m0148("i755Zw2ZgMzs6WTOUluANjYvDPBS2lIWRVYWxGaZz5poonob/WBou9eB7aHDgo+EV94IA/shYUBRsTf0aArrxk3LeiTYxr2ygogPJXWwiCSt7vR4Ue3xx+T74M9THJm5GMNse3N16REzIudCVa4glEWJQmcved9FmtFWZT8EWSM=");
   // $FF: synthetic field
   private static final String f2672;

   C0903(C0466 var1, Path var2, boolean var3) throws IOException {
      this.f4866 = var1;
      this.f8182 = new ArrayList();
      this.f5379 = var1.m3084(var2).getParent();
      if (var3) {
         var1.m1572(this.f5379);
      } else {
         if (!Files.isDirectory(this.f5379, new LinkOption[]{LinkOption.NOFOLLOW_LINKS})) {
            throw new NoSuchFileException(this.f5379.toString());
         }

         var1.m2046(this.f5379);
      }

      try {
         DirectoryStream var4 = Files.newDirectoryStream(var1.f7467.getParent());
         this.f8182.add(var4);
         if (var4 instanceof SecureDirectoryStream var5) {
            this.rMQr44A6LZNB = var5.newDirectoryStream(var1.f7467.getFileName(), LinkOption.NOFOLLOW_LINKS);
            this.f8182.add(this.rMQr44A6LZNB);
            Path var6 = var1.f7467.relativize(this.f5379);
            if (!var6.toString().isEmpty()) {
               for(Path var8 : var6) {
                  SecureDirectoryStream var9 = this.rMQr44A6LZNB.newDirectoryStream(var8, LinkOption.NOFOLLOW_LINKS);
                  this.f8182.add(var9);
                  this.rMQr44A6LZNB = var9;
               }
            }
         } else {
            var1.m2046(this.f5379);
         }

      } catch (RuntimeException | IOException var11) {
         try {
            this.close();
         } catch (IOException var10) {
            ((Exception)var11).addSuppressed(var10);
         }

         throw var11;
      }
   }

   public void close() throws IOException {
      IOException var1 = null;

      for(int var2 = this.f8182.size() - 1; var2 >= 0; --var2) {
         try {
            ((DirectoryStream)this.f8182.get(var2)).close();
         } catch (IOException var4) {
            var1 = var4;
         }
      }

      if (var1 != null) {
         throw var1;
      }
   }

   BasicFileAttributes m0947(Path var1) throws IOException {
      return this.rMQr44A6LZNB == null ? Files.readAttributes(this.f5379.resolve(var1), BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS) : ((BasicFileAttributeView)this.rMQr44A6LZNB.getFileAttributeView(var1, BasicFileAttributeView.class, LinkOption.NOFOLLOW_LINKS)).readAttributes();
   }

   void m0035(Path var1, boolean var2) throws IOException {
      try {
         BasicFileAttributes var3 = this.m0947(var1);
         if (!var3.isRegularFile() || var3.isSymbolicLink()) {
            throw new IOException(f7675);
         }
      } catch (NoSuchFileException var4) {
         if (!var2) {
            throw var4;
         }
      }

   }

   SeekableByteChannel m0514(Path var1, Set var2, FileAttribute... var3) throws IOException {
      return this.rMQr44A6LZNB == null ? Files.newByteChannel(this.f5379.resolve(var1), var2, var3) : this.rMQr44A6LZNB.newByteChannel(var1, var2, var3);
   }

   void m0558(Path var1) throws IOException {
      if (this.rMQr44A6LZNB == null) {
         this.f4866.m2046(this.f5379);
         Files.delete(this.f5379.resolve(var1));
      } else {
         this.rMQr44A6LZNB.deleteFile(var1);
      }

   }

   void m0656(Path var1, C0903 var2, Path var3) throws IOException {
      if (this.rMQr44A6LZNB != null && var2.rMQr44A6LZNB != null) {
         this.rMQr44A6LZNB.move(var1, var2.rMQr44A6LZNB, var3);
      } else {
         this.f4866.m2046(this.f5379);
         this.f4866.m2046(var2.f5379);

         try {
            Files.move(this.f5379.resolve(var1), var2.f5379.resolve(var3), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
         } catch (AtomicMoveNotSupportedException var5) {
            Files.move(this.f5379.resolve(var1), var2.f5379.resolve(var3), StandardCopyOption.REPLACE_EXISTING);
         }
      }

   }

   static {
      f2672 = f6180[0];
      f0121 = new String[]{f2672};
      f7675 = f0121[0];
   }
}
