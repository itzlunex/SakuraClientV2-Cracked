package com.sakura.render;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.worldutil.C0819;
import com.sakura.internal.C0489;
import com.sakura.modules.C0066;
import java.util.List;

public final class C0692 {
   public static final int f8239 = -183430892;
   public static final int f5201 = -15461353;
   public static final int f2759 = -15198181;
   public static final int f7693 = -15066594;
   public static final int f6926 = -14671835;
   public static final int f5838 = -14540249;
   public static final int f0297 = -14013904;
   public static final int f7053 = -14277076;
   public static final int f3276 = 318767103;
   public static final int f1941 = -1;
   public static final int f7199 = -5855570;
   public static final int f5841 = -9803150;
   public static final int f7861 = -9803150;
   public static final List f2574;
   private final C0066 f0568;
   // $FF: synthetic field
   private static final String[] f0620;
   // $FF: synthetic field
   private static final String f3477;
   // $FF: synthetic field
   private static final String f7446;
   // $FF: synthetic field
   private static final String f8241;
   // $FF: synthetic field
   private static final String f1473;
   // $FF: synthetic field
   private static final String f3056;
   // $FF: synthetic field
   private static final String f4715;
   // $FF: synthetic field
   private static final String f2296;
   // $FF: synthetic field
   private static final String f8311;
   // $FF: synthetic field
   private static final String f4204;
   // $FF: synthetic field
   private static final String f2448;
   // $FF: synthetic field
   private static final String f0411;
   // $FF: synthetic field
   private static final String f6113;
   // $FF: synthetic field
   private static final String f6407;
   // $FF: synthetic field
   private static final String f0913;
   // $FF: synthetic field
   private static final String f1622;
   // $FF: synthetic field
   private static final String f2705;
   // $FF: synthetic field
   private static final String[] f5608 = new String[]{"Custom", "Static", "Lavender", "Sakura", "Sunset", "Mint", "Ocean", "Crimson", "Aurora", "Mono", "Neon", "Gold", "Forest", "Ice", "Vapor", "Blood"};
   // $FF: synthetic field
   private static final String f1743;
   // $FF: synthetic field
   private static final String f5771;
   // $FF: synthetic field
   private static final String f2444;
   // $FF: synthetic field
   private static final String f1718;
   // $FF: synthetic field
   private static final String f1868;
   // $FF: synthetic field
   private static final String f0179;
   // $FF: synthetic field
   private static final String f8490;
   // $FF: synthetic field
   private static final String YQEuhiHqayeK;
   // $FF: synthetic field
   private static final String f2749;
   // $FF: synthetic field
   private static final String f2095;
   // $FF: synthetic field
   private static final String f6816;
   // $FF: synthetic field
   private static final String f3375;
   // $FF: synthetic field
   private static final String f0693;
   // $FF: synthetic field
   private static final String f1128;
   // $FF: synthetic field
   private static final String f7589;
   // $FF: synthetic field
   private static final String f2372;

   public C0692(C0066 var1) {
      this.f0568 = var1;
   }

   public static String[] m1410() {
      String[] var0 = new String[f2574.size() + 1];

      for(int var1 = 0; var1 < f2574.size(); ++var1) {
         var0[var1] = ((com_sakura_ROOT.render.C0335)f2574.get(var1)).m2433();
      }

      var0[f2574.size()] = f3477;
      return var0;
   }

   private com_sakura_ROOT.render.C0335 m1392() {
      String var1 = (String)this.f0568.f0809.m1445();

      for(com_sakura_ROOT.render.C0335 var3 : f2574) {
         if (var3.m2433().equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   public int m0222() {
      if (C0819.m0946()) {
         return C0819.m0511(0.0F);
      } else {
         com_sakura_ROOT.render.C0335 var1 = this.m1392();
         return var1 != null ? var1.m0222() : (Integer)this.f0568.f4926.m1445();
      }
   }

   public int m2937() {
      if (C0819.m0946()) {
         return C0819.m0511(0.5F);
      } else {
         com_sakura_ROOT.render.C0335 var1 = this.m1392();
         return var1 != null ? var1.m2937() : (Integer)this.f0568.f7321.m1445();
      }
   }

   public int m2586(float var1) {
      if (C0819.m0946()) {
         return C0819.m0511(var1);
      } else if (this.f0568.f8262.m0707(f7446)) {
         return this.m0222();
      } else {
         float var2 = this.f0568.f0585.m2298();
         double var3 = (C0705.m1166() * (double)var2 * (double)0.25F + (double)var1) % (double)1.0F;
         if (var3 < (double)0.0F) {
            ++var3;
         }

         float var5 = (float)((double)0.5F - (double)0.5F * Math.cos(var3 * Math.PI * (double)2.0F));
         return C0067.m0957(this.m0222(), this.m2937(), var5);
      }
   }

   static {
      f1743 = f5608[0];
      f5771 = f5608[1];
      f2444 = f5608[2];
      f1718 = f5608[3];
      f1868 = f5608[4];
      f0179 = f5608[5];
      f8490 = f5608[6];
      YQEuhiHqayeK = f5608[7];
      f2749 = f5608[8];
      f2095 = f5608[9];
      f6816 = f5608[10];
      f3375 = f5608[11];
      f0693 = f5608[12];
      f1128 = f5608[13];
      f7589 = f5608[14];
      f2372 = f5608[15];
      f0620 = new String[]{f1743, f5771, f2444, f1718, f1868, f0179, f8490, YQEuhiHqayeK, f2749, f2095, f6816, f3375, f0693, f1128, f7589, f2372};
      f3477 = f0620[0];
      f7446 = f0620[1];
      f8241 = f0620[2];
      f1473 = f0620[3];
      f3056 = f0620[4];
      f4715 = f0620[5];
      f2296 = f0620[6];
      f8311 = f0620[7];
      f4204 = f0620[8];
      f2448 = f0620[9];
      f0411 = f0620[10];
      f6113 = f0620[11];
      f6407 = f0620[12];
      f0913 = f0620[13];
      f1622 = f0620[14];
      f2705 = f0620[15];
      f2574 = List.of(new com_sakura_ROOT.render.C0335(f8241, -4608513, -7702273), new com_sakura_ROOT.render.C0335(f1473, -20260, -36946), new com_sakura_ROOT.render.C0335(f3056, -17042, -38264), new com_sakura_ROOT.render.C0335(f4715, -7536688, -13644902), new com_sakura_ROOT.render.C0335(f2296, -8333569, -9798401), new com_sakura_ROOT.render.C0335(f8311, -33396, -2871477), new com_sakura_ROOT.render.C0335(f4204, -8585291, -5010689), new com_sakura_ROOT.render.C0335(f2448, -855310, -7434602), new com_sakura_ROOT.render.C0335(f0411, -12716545, -49680), new com_sakura_ROOT.render.C0335(f6113, -8054, -22232), new com_sakura_ROOT.render.C0335(f6407, -4653190, -13651093), new com_sakura_ROOT.render.C0335(f0913, -1837313, -8408321), new com_sakura_ROOT.render.C0335(f1622, -25362, -8718849), new com_sakura_ROOT.render.C0335(f2705, -44462, -7729366));
   }
}
