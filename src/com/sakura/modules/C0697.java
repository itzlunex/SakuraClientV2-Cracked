package com.sakura.modules;

import com.sakura.internal.C0338;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.render.C0574;
import net.minecraft.class_1297;

public final class C0697 extends C0446 {
   private final C0918 f4101;
   private final C0918 f3394;
   private final C0365 f5962;
   private final C0365 f5522;
   private long f2722;
   // $FF: synthetic field
   private static final String[] f3430;
   // $FF: synthetic field
   private static final String f1679;
   // $FF: synthetic field
   private static final String f3397;
   // $FF: synthetic field
   private static final String f8000;
   // $FF: synthetic field
   private static final String f0594;
   // $FF: synthetic field
   private static final String f8420;
   // $FF: synthetic field
   private static final String f7370;
   // $FF: synthetic field
   private static final int f4570 = -454852407;
   // $FF: synthetic field
   private static final int f4300 = 670165780;
   // $FF: synthetic field
   private static final int f4174 = 1383538517;
   // $FF: synthetic field
   private static final String[] f4625 = C0338.m2350("Dwks0akdeuYx+CnWkZ0JvRv7UEr8Lu75BhGj5UyXt2jdIr2NNlQItvBFKS+LGVH6aF5+/t5qbvc++pNQ6xRwSlC6D5V7qNfjHBVTIwEUV6hSiQfeCPrr2r/XZgq99KdUjpaddclU+hgY7xsf3sp2HiNMQrQ11kZGvnIRpmFu3fLgSrpqIN+fIlXX5IYUqNkPlT0w9wQc40b4hP4Lr9Rj8c7mGmzcJWlT9pfJjvP0d/HKCk1TleQtrv0vuwVC1bqtWoZF+RoqQ+ix1IUzbZeAPXMuAxTV//SXXZFr/5dDr8xQU9gP6NnMY7RsB6Z2xFQl");
   // $FF: synthetic field
   private static final String f5604;
   // $FF: synthetic field
   private static final String f0806;
   // $FF: synthetic field
   private static final String f6895;
   // $FF: synthetic field
   private static final String f7800;
   // $FF: synthetic field
   private static final String f5237;
   // $FF: synthetic field
   private static final String f0925;

   public C0697() {
      super(f1679, f3397, C0574.s);
      this.f4101 = (C0918)this.m1867(new C0918(f8000, (double)12.0F, (double)1.0F, (double)20.0F, (double)1.0F));
      this.f3394 = (C0918)this.m1867(new C0918(f0594, 0.9, (double)0.5F, (double)1.0F, 0.05));
      this.f5962 = (C0365)this.m1867(new C0365(f8420, true));
      this.f5522 = (C0365)this.m1867(new C0365(f7370, true));
   }

   public void m1252() {
      if (C0420.m2327() != null && C0420.m1434().field_1761 != null) {
         if (C0420.m1434().field_1690.field_1886.method_1434()) {
            if (!this.f5522.m0946() || C0420.m0062(C0420.m2327().method_6047())) {
               if (C0420.m0066(C0420.m2327(), this.f3394.m2298())) {
                  long var1 = System.currentTimeMillis();
                  if (var1 - this.f2722 >= (long)((double)1000.0F / Math.max((double)1.0F, (double)this.f4101.m2298()))) {
                     class_1297 var3 = C0420.m1434().field_1692;
                     if (!this.f5962.m0946() || var3 != null) {
                        if (var3 != null) {
                           C0420.m2200(var3);
                        } else {
                           C0420.m1395();
                        }

                        this.f2722 = var1;
                     }
                  }
               }
            }
         }
      }
   }

   static {
      f5604 = f4625[0];
      f0806 = f4625[1];
      f6895 = f4625[2];
      f7800 = f4625[3];
      f5237 = f4625[4];
      f0925 = f4625[5];
      f3430 = new String[]{f5604, f0806, f6895, f7800, f5237, f0925};
      f1679 = f3430[0];
      f3397 = f3430[1];
      f8000 = f3430[2];
      f0594 = f3430[3];
      f8420 = f3430[4];
      f7370 = f3430[5];
   }

   // $FF: synthetic method
   private static int m1575(int var0) {
      return var0 ^ 1267139019;
   }

   // $FF: synthetic method
   private static int m1658(int var0) {
      return var0 ^ -1491965656;
   }

   // $FF: synthetic method
   private static int m1607(int var0) {
      return var0 ^ -409790654;
   }
}
