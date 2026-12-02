package com.sakura.modules;

import com.sakura.internal.C0829;
import com.sakura.util.C0365;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.render.C0534;
import com.sakura.render.C0574;
import net.minecraft.class_4588;

public class C0749 extends C0339 {
   public static C0749 f8047;
   private final C0702 f1219;
   private final C0918 f4934;
   private final C0365 f3706;
   // $FF: synthetic field
   private static final String[] f6470;
   // $FF: synthetic field
   private static final String f2780;
   // $FF: synthetic field
   private static final String f1577;
   // $FF: synthetic field
   private static final String f7490;
   // $FF: synthetic field
   private static final String f0398;
   // $FF: synthetic field
   private static final String f7580;
   // $FF: synthetic field
   private static final int f6174 = -1776887959;
   // $FF: synthetic field
   private static final int f3852 = -1734459531;
   // $FF: synthetic field
   private static final String[] f1111 = C0829.m0539("e6BiSnHDKroStdooS/eBBxyfR3M9rOb/l+C9VpEq/2P5iEVnFBC1wrysjtsklmY7FgNhjFh9MpdstLruc0dc7HYqIXscKafVGX6ZokOZQfkqHBStFHNqGJFwzURo7tVGW+qF2QyQJtbjdsVv6EFzellwakp5GMi5zZGW6Qq9GF7Gst984Rm0XnjSu/jRQGzRSC99rrGSI/if8fO/7GxxnOub9mFuituqOaaJbOfJ0soacawsei+fhZjBkyB2UCSbgK5k1n8Pv0M=");
   // $FF: synthetic field
   private static final String f4117;
   // $FF: synthetic field
   private static final String f6609;
   // $FF: synthetic field
   private static final String f6037;
   // $FF: synthetic field
   private static final String f2436;
   // $FF: synthetic field
   private static final String f7813;

   public C0749() {
      super(f2780, f1577, C0418.a, C0574.h);
      this.f1219 = (C0702)this.m1867(new C0702(f7490, -5157377, true));
      this.f4934 = (C0918)this.m1867(new C0918(f0398, (double)1.0F, (double)0.0F, (double)1.0F, 0.05));
      this.f3706 = (C0365)this.m1867(new C0365(f7580, true));
      f8047 = this;
   }

   public static class_4588 m1341(class_4588 var0) {
      C0749 var1 = f8047;
      if (var1 != null && var1.m1868() && var0 != null) {
         try {
            return new C0534(var0, var1.f1219.m2586(0.0F), var1.f4934.m2298(), var1.f3706.m0946());
         } catch (RuntimeException var3) {
            return var0;
         }
      } else {
         return null;
      }
   }

   static {
      f4117 = f1111[0];
      f6609 = f1111[1];
      f6037 = f1111[2];
      f2436 = f1111[3];
      f7813 = f1111[4];
      f6470 = new String[]{f4117, f6609, f6037, f2436, f7813};
      f2780 = f6470[0];
      f1577 = f6470[1];
      f7490 = f6470[2];
      f0398 = f6470[3];
      f7580 = f6470[4];
   }

   // $FF: synthetic method
   private static int m1095(int var0) {
      return var0 ^ 977506463;
   }

   // $FF: synthetic method
   private static int m2446(int var0) {
      return var0 ^ 1767592011;
   }
}
