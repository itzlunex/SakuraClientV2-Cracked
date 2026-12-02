package com.sakura.modules;

import com.sakura.internal.C0607;
import com.sakura.util.C0918;
import com.sakura.render.C0574;

public class C0843 extends C0190 {
   public static C0843 f3812;
   public final C0918 f7129;
   // $FF: synthetic field
   private static final String[] f6270;
   // $FF: synthetic field
   private static final String f5045;
   // $FF: synthetic field
   private static final String f4393;
   // $FF: synthetic field
   private static final String f7640;
   // $FF: synthetic field
   private static final int f5821 = -763272132;
   // $FF: synthetic field
   private static final String[] f2546 = C0607.m0628("UoI08R/Ad/mOBs3d2W4Tk/BMin4FT0Zt/yKcsgIQIPInIHgoXVDPrkA88XyaZPZuuVv10iGGyhObfPXbb3JFV0Pdf390LbC2yCoxGX7GRRfdVyJOLYIx9cWwB7fBZZDU5XDIqNgFE2CFK1LXymcGtYmSNjqG9Jib1Lpoi0r7y/DBOPxuSoo6HVOrxbPydNpj+5ypXr2lUn4dRYbM72KWun+/qKOOLwKX0SD8ABfniq/aNRqCmT3SGw==");
   // $FF: synthetic field
   private static final String f4705;
   // $FF: synthetic field
   private static final String f8078;
   // $FF: synthetic field
   private static final String f7275;

   public C0843() {
      super(f5045, f4393, C0418.c, C0574.o);
      this.f7129 = (C0918)this.m1867(new C0918(f7640, 1.33, (double)0.5F, (double)3.0F, 0.01));
      f3812 = this;
   }

   public String m1624() {
      return this.f7129.m2405();
   }

   public static float m0264(float var0) {
      return f3812 != null && f3812.m1868() ? f3812.f7129.m2298() : var0;
   }

   static {
      f4705 = f2546[0];
      f8078 = f2546[1];
      f7275 = f2546[2];
      f6270 = new String[]{f4705, f8078, f7275};
      f5045 = f6270[0];
      f4393 = f6270[1];
      f7640 = f6270[2];
   }

   // $FF: synthetic method
   private static int m2228(int var0) {
      return var0 ^ 1201923975;
   }
}
