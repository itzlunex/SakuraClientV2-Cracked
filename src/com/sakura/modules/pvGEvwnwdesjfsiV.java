package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.worldutil.C0705;
import com.sakura.internal.C0395;
import com.sakura.util.C0702;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.render.C0327;
import com.sakura.render.C0574;
import com.sakura.render.C0760;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_243;

public class pvGEvwnwdesjfsiV extends C0562 {
   private final C1004 f2169;
   private final C0918 f1955;
   private final C0918 f5294;
   private final C0918 f0624;
   private final C0918 f6307;
   private final C0918 f7004;
   private final C0702 pqfjBPsfcwLo;
   private final List f2778;
   private final Random f7690;
   // $FF: synthetic field
   private static final String[] f7437;
   // $FF: synthetic field
   private static final String f1425;
   // $FF: synthetic field
   private static final String f4124;
   // $FF: synthetic field
   private static final String f0817;
   // $FF: synthetic field
   private static final String f3649;
   // $FF: synthetic field
   private static final String f3287;
   // $FF: synthetic field
   private static final String f0640;
   // $FF: synthetic field
   private static final String f2453;
   // $FF: synthetic field
   private static final String f7720;
   // $FF: synthetic field
   private static final String f8111;
   // $FF: synthetic field
   private static final String f2956;
   // $FF: synthetic field
   private static final String f2198;
   // $FF: synthetic field
   private static final int f5634 = 1712397485;
   // $FF: synthetic field
   private static final int f2904 = -2068853012;
   // $FF: synthetic field
   private static final String[] f2912 = C0395.m1188("8mphs4QQq3Df4Dv7QsAAq+U3ywkR4u1Kb5XrcirgCoHLUAf4kCh2UDwFOQniXS4UeMh40zPu9XF4izPXPmsTlGrhFhAXZmJV+NYGY6sqrFgXbt10GA0x71PyYh/peYuAqoWVNeWRh/7o1tX+4TccHPId57h/et4C734rv3agxVWpE8KX0VrM+kpxSrXoO1ixTuGbXgZ3bd0F+NSt0vZ8p7u+eamDdzecs8pHxCc4wzj2yZM2BqKpaPROvWVeOCMA+9JFJNtiS+ybu7MkrtUZkE0ng2K5sMSmR4Fmdsugk9VgW0P5GSEBzcWPdP0bjt4n6xIv0ZoiB3U+G/FZBBRd3z80ZpgyGaNew2Q=");
   // $FF: synthetic field
   private static final String f5083;
   // $FF: synthetic field
   private static final String f7867;
   // $FF: synthetic field
   private static final String f2646;
   // $FF: synthetic field
   private static final String f6399;
   // $FF: synthetic field
   private static final String f1130;
   // $FF: synthetic field
   private static final String f0215;
   // $FF: synthetic field
   private static final String f1217;
   // $FF: synthetic field
   private static final String f5107;
   // $FF: synthetic field
   private static final String f7767;
   // $FF: synthetic field
   private static final String f5782;
   // $FF: synthetic field
   private static final String f5926;

   public pvGEvwnwdesjfsiV() {
      super(f1425, f4124, C0418.b, C0574.C);
      this.f2169 = (C1004)this.m1867(new C1004(f0817, f1425, new String[]{f1425, f3649, f3287}));
      this.f1955 = (C0918)this.m1867(new C0918(f0640, (double)150.0F, (double)20.0F, (double)600.0F, (double)10.0F));
      this.f5294 = (C0918)this.m1867(new C0918(f2453, (double)22.0F, (double)8.0F, (double)48.0F, (double)1.0F));
      this.f0624 = (C0918)this.m1867(new C0918(f7720, (double)1.0F, 0.2, (double)3.0F, 0.1));
      this.f6307 = (C0918)this.m1867(new C0918(f8111, 0.7, 0.3, (double)2.0F, 0.1));
      this.f7004 = (C0918)this.m1867(new C0918(f2956, 0.55, 0.05, (double)1.0F, 0.05));
      this.pqfjBPsfcwLo = (C0702)this.m1867(new C0702(f2198, -6440743, false));
      this.f2778 = new ArrayList();
      this.f7690 = new Random();
   }

   public String m1624() {
      return (String)this.f2169.m1445();
   }

   protected void m0250() {
      this.f2778.clear();
   }

   private void m2776(com_sakura_ROOT.modules.C0381 var1, class_243 var2, boolean var3) {
      double var4 = (double)this.f5294.m2298();
      double var6 = this.f7690.nextDouble() * Math.PI * (double)2.0F;
      double var8 = Math.sqrt(this.f7690.nextDouble()) * var4;
      var1.MsNFzGMWmFQT6anGdk = var2.field_1352 + Math.cos(var6) * var8;
      var1.iDkosVZ2WR2Z6QkFAYoDTq = var2.field_1350 + Math.sin(var6) * var8;
      var1.pzdQb5pQxVchBd = var3 ? var2.field_1351 - (double)2.0F + this.f7690.nextDouble() * (double)14.0F : var2.field_1351 + (double)10.0F + this.f7690.nextDouble() * (double)4.0F;
      var1.gKmoUobuZREQCgfAfyd = this.f7690.nextFloat();
      var1.ZNUccRkLAPDcD = this.f2169.m0707(f3649) || this.f2169.m0707(f3287) && this.f7690.nextBoolean();
   }

   public void m0925(WorldRenderContext var1, float var2) {
      if (f2862.field_1724 != null) {
         class_243 var3 = f2862.field_1724.method_30950(var2);
         int var4 = Math.min(this.f1955.m1886(), C0834.m2285());

         while(this.f2778.size() < var4) {
            com_sakura_ROOT.modules.C0381 var5 = new com_sakura_ROOT.modules.C0381();
            this.m2776(var5, var3, true);
            this.f2778.add(var5);
         }

         while(this.f2778.size() > var4) {
            this.f2778.remove(this.f2778.size() - 1);
         }

         float var24 = C0705.m0619();
         float var6 = C0705.m2298();
         double var7 = (Double)this.f0624.m1445();
         double var9 = (double)this.f5294.m2298();
         double var11 = var9 * 1.2;
         float var13 = this.f7004.m2298();
         int var14 = this.pqfjBPsfcwLo.m2586(0.0F);

         for(com_sakura_ROOT.modules.C0381 var16 : this.f2778) {
            double var17 = var16.MsNFzGMWmFQT6anGdk - var3.field_1352;
            double var19 = var16.iDkosVZ2WR2Z6QkFAYoDTq - var3.field_1350;
            if (var17 * var17 + var19 * var19 > var11 * var11) {
               this.m2776(var16, var3, false);
            } else if (var16.ZNUccRkLAPDcD) {
               var16.pzdQb5pQxVchBd -= (0.9 + (double)var16.gKmoUobuZREQCgfAfyd * 0.7) * var7 * (double)var24;
               var16.MsNFzGMWmFQT6anGdk += Math.sin((double)var6 * 1.3 + (double)(var16.gKmoUobuZREQCgfAfyd * 20.0F)) * 0.7 * (double)var24;
               var16.iDkosVZ2WR2Z6QkFAYoDTq += Math.cos((double)var6 * 1.1 + (double)(var16.gKmoUobuZREQCgfAfyd * 17.0F)) * 0.7 * (double)var24;
               if (var16.pzdQb5pQxVchBd < var3.field_1351 - (double)2.0F) {
                  this.m2776(var16, var3, false);
               } else {
                  int var21 = C0067.m0399(C0067.m0957(var14, -1, 0.55F), var13);
                  C0327.m1911(C0760.g, var16.MsNFzGMWmFQT6anGdk, var16.pzdQb5pQxVchBd, var16.iDkosVZ2WR2Z6QkFAYoDTq, 0.14F, var16.gKmoUobuZREQCgfAfyd * 6.0F + var6 * 0.6F, var21, false);
               }
            } else {
               var16.pzdQb5pQxVchBd -= (double)(19.0F + var16.gKmoUobuZREQCgfAfyd * 6.0F) * var7 * (double)var24;
               if (var16.pzdQb5pQxVchBd < var3.field_1351 - (double)2.0F) {
                  this.m2776(var16, var3, false);
               } else {
                  double var25 = (double)this.f6307.m2298() * (0.8 + (double)var16.gKmoUobuZREQCgfAfyd * 0.4);
                  int var23 = C0067.m0399(var14, var13 * 0.8F);
                  C0327.m2492(var16.MsNFzGMWmFQT6anGdk, var16.pzdQb5pQxVchBd + var25, var16.iDkosVZ2WR2Z6QkFAYoDTq, var16.MsNFzGMWmFQT6anGdk, var16.pzdQb5pQxVchBd, var16.iDkosVZ2WR2Z6QkFAYoDTq, 0.02F, var23);
               }
            }
         }

      }
   }

   static {
      f5083 = f2912[0];
      f7867 = f2912[1];
      f2646 = f2912[2];
      f6399 = f2912[3];
      f1130 = f2912[4];
      f0215 = f2912[5];
      f1217 = f2912[6];
      f5107 = f2912[7];
      f7767 = f2912[8];
      f5782 = f2912[9];
      f5926 = f2912[10];
      f7437 = new String[]{f5083, f7867, f2646, f6399, f1130, f0215, f1217, f5107, f7767, f5782, f5926};
      f1425 = f7437[0];
      f4124 = f7437[1];
      f0817 = f7437[2];
      f3649 = f7437[3];
      f3287 = f7437[4];
      f0640 = f7437[5];
      f2453 = f7437[6];
      f7720 = f7437[7];
      f8111 = f7437[8];
      f2956 = f7437[9];
      f2198 = f7437[10];
   }

   // $FF: synthetic method
   private static int m1636(int var0) {
      return var0 ^ -1709979783;
   }

   // $FF: synthetic method
   private static int m2575(int var0) {
      return var0 ^ 439666371;
   }
}
