package com.sakura.modules;

import com.sakura.gui.C0972;
import com.sakura.internal.PVmFYupsQBUQ;
import com.sakura.util.C0918;
import com.sakura.render.C0574;
import java.util.Optional;
import net.minecraft.class_1297;
import net.minecraft.class_243;

public final class C0998 extends C0220 {
   private final C0918 f7369;
   private final C0918 f6365;
   // $FF: synthetic field
   private static final String[] f3785;
   // $FF: synthetic field
   private static final String f7191;
   // $FF: synthetic field
   private static final String f4806;
   // $FF: synthetic field
   private static final String f8234;
   // $FF: synthetic field
   private static final String LEKvoqSSBeywW;
   // $FF: synthetic field
   private static final int f8397 = 988177451;
   // $FF: synthetic field
   private static final String[] f4678 = PVmFYupsQBUQ.m2253("W0Bj5yUA/40YqZwJDekpGCj6p43QM45+ikmdU9BVTCdpjWciF5R0k0r6mPYJ0ronk0m5DHe/n7itlHWWjC1k3mWuM486LQvqdksF4Wu+7A0NI6uRwuLfxAS7nH+Ev1Vjq/oy4/zftLUXHXUDhgvmEHo8Iac0nKXIARYf6GFulgt6HSifMvG23cwSSmaQfewD/JKla+jW7tqQLsmFZcNBAKW5ggnW3U5EsY8tjsmozZPvdaGRkMSGuhvMmlAVHwSUy4na51YUhrYtskHKUI6VPFpGoccW8JA1UvQsPF2zjc58RYLhmmjiR3K9QgVQbKHKyHBWAaSXNOrIvImwYs35Qo4El6TjwWWv/qv7fKVubAYZTvKUlbM2y7G+rBYhsAvDIbTJOzY+FCLBhg==");
   // $FF: synthetic field
   private static final String f8512;
   // $FF: synthetic field
   private static final String f5188;
   // $FF: synthetic field
   private static final String f5528;
   // $FF: synthetic field
   private static final String f5252;

   public C0998() {
      super(f7191, f4806, C0574.s);
      this.f7369 = (C0918)this.m1867(new C0918(f8234, (double)0.25F, 0.05, (double)1.0F, 0.05));
      this.f6365 = (C0918)this.m1867(new C0918(LEKvoqSSBeywW, (double)3.0F, (double)1.0F, (double)3.0F, 0.1));
   }

   public class_1297 m2221() {
      if (this.m1868() && f2862.field_1724 != null && f2862.field_1687 != null) {
         class_1297 var1 = null;
         double var2 = Double.MAX_VALUE;
         class_243 var4 = f2862.field_1724.method_33571();
         class_243 var5 = f2862.field_1724.method_5828(1.0F).method_1021(Math.min((double)this.f6365.m2298(), f2862.field_1724.method_55755()));

         for(class_1297 var7 : f2862.field_1687.method_18112()) {
            if (C0420.m0603(var7, true, false, false, true, Math.min((double)this.f6365.m2298(), f2862.field_1724.method_55755())) && C0972.m1329(var7, 90.0F)) {
               Optional var8 = var7.method_5829().method_1014((double)this.f7369.m2298()).method_992(var4, var4.method_1019(var5));
               if (var8.isPresent()) {
                  double var9 = var4.method_1025((class_243)var8.get());
                  if (var9 < var2) {
                     var2 = var9;
                     var1 = var7;
                  }
               }
            }
         }

         return var1;
      } else {
         return null;
      }
   }

   static {
      f8512 = f4678[0];
      f5188 = f4678[1];
      f5528 = f4678[2];
      f5252 = f4678[3];
      f3785 = new String[]{f8512, f5188, f5528, f5252};
      f7191 = f3785[0];
      f4806 = f3785[1];
      f8234 = f3785[2];
      LEKvoqSSBeywW = f3785[3];
   }

   // $FF: synthetic method
   private static int m2927(int var0) {
      return var0 ^ -1741756269;
   }
}
