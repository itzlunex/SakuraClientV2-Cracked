package com.sakura.modules;

import com.sakura.internal.C0553;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.render.C0574;
import java.util.List;
import net.minecraft.class_1297;

public final class C0101 extends C0859 {
   private final C0918 f0138;
   private final C0918 f6979;
   private final C0918 f2536;
   private final C1004 f0497;
   private final C1004 f5074;
   private final C1004 f1372;
   private final C0918 f6198;
   private final C0365 f6674;
   private final C0365 f1206;
   private final C0365 f7764;
   private final C0365 f1462;
   private final C0365 f1908;
   private long f4962;
   private class_1297 f1864;
   // $FF: synthetic field
   private static final String[] f4756;
   // $FF: synthetic field
   private static final String f6321;
   // $FF: synthetic field
   private static final String f5134;
   // $FF: synthetic field
   private static final String f5432;
   // $FF: synthetic field
   private static final String f7159;
   // $FF: synthetic field
   private static final String f2200;
   // $FF: synthetic field
   private static final String f4242;
   // $FF: synthetic field
   private static final String f3591;
   // $FF: synthetic field
   private static final String f8224;
   // $FF: synthetic field
   private static final String f2569;
   // $FF: synthetic field
   private static final String f7839;
   // $FF: synthetic field
   private static final String f1779;
   // $FF: synthetic field
   private static final String f8326;
   // $FF: synthetic field
   private static final String f2104;
   // $FF: synthetic field
   private static final String f6785;
   // $FF: synthetic field
   private static final String f3880;
   // $FF: synthetic field
   private static final String f7249;
   // $FF: synthetic field
   private static final String f0955;
   // $FF: synthetic field
   private static final String f6585;
   // $FF: synthetic field
   private static final String f0664;
   // $FF: synthetic field
   private static final String f0115;
   // $FF: synthetic field
   private static final String f1995;
   // $FF: synthetic field
   private static final String f2432;
   // $FF: synthetic field
   private static final String f2921;
   // $FF: synthetic field
   private static final int f4719 = -1902097311;
   // $FF: synthetic field
   private static final int f0168 = 372720883;
   // $FF: synthetic field
   private static final int f2686 = 544124224;
   // $FF: synthetic field
   private static final String[] f1478 = new String[]{"Kill Aura", "Attacks nearby targets with configurable rotations and CPS", "Range", "CPS", "Max Targets", "Target Mode", "Switch", "Single", "Multi", "Sort", "Distance", "Health", "Rotation", "Client", "Silent", "None", "FOV", "\u00b0", "Players", "Mobs", "Invisible", "Visible Only", "Weapon Only"};
   // $FF: synthetic field
   private static final String f5494;
   // $FF: synthetic field
   private static final String f0479;
   // $FF: synthetic field
   private static final String f2843;
   // $FF: synthetic field
   private static final String f4222;
   // $FF: synthetic field
   private static final String f2064;
   // $FF: synthetic field
   private static final String f1793;
   // $FF: synthetic field
   private static final String f0387;
   // $FF: synthetic field
   private static final String f6806;
   // $FF: synthetic field
   private static final String f7811;
   // $FF: synthetic field
   private static final String f6535;
   // $FF: synthetic field
   private static final String f6176;
   // $FF: synthetic field
   private static final String f8300;
   // $FF: synthetic field
   private static final String f4268;
   // $FF: synthetic field
   private static final String f1830;
   // $FF: synthetic field
   private static final String f7333;
   // $FF: synthetic field
   private static final String f0839;
   // $FF: synthetic field
   private static final String f0286;
   // $FF: synthetic field
   private static final String f4612;
   // $FF: synthetic field
   private static final String f1421;
   // $FF: synthetic field
   private static final String f0835;
   // $FF: synthetic field
   private static final String f4335;
   // $FF: synthetic field
   private static final String f5888;
   // $FF: synthetic field
   private static final String f3068;

   public C0101() {
      super(f6321, f5134, C0574.s);
      this.f0138 = (C0918)this.m1867(new C0918(f5432, (double)4.0F, (double)3.0F, (double)6.0F, 0.1));
      this.f6979 = (C0918)this.m1867(new C0918(f7159, (double)10.0F, (double)1.0F, (double)20.0F, (double)1.0F));
      this.f2536 = (C0918)this.m1867(new C0918(f2200, (double)2.0F, (double)1.0F, (double)5.0F, (double)1.0F));
      this.f0497 = (C1004)this.m1867(new C1004(f4242, f3591, new String[]{f8224, f3591, f2569}));
      this.f5074 = (C1004)this.m1867(new C1004(f7839, f1779, new String[]{f1779, f8326}));
      this.f1372 = (C1004)this.m1867(new C1004(f2104, f6785, new String[]{f6785, f3880, f7249}));
      this.f6198 = (C0918)this.m1867(new C0918(f0955, (double)180.0F, (double)30.0F, (double)360.0F, (double)10.0F, f6585));
      this.f6674 = (C0365)this.m1867(new C0365(f0664, true));
      this.f1206 = (C0365)this.m1867(new C0365(f0115, true));
      this.f7764 = (C0365)this.m1867(new C0365(f1995, false));
      this.f1462 = (C0365)this.m1867(new C0365(f2432, true));
      this.f1908 = (C0365)this.m1867(new C0365(f2921, true));
   }

   public void m1252() {
      if (C0420.m2327() != null && C0420.m0170() != null && (!this.f1908.m0946() || C0420.m0062(C0420.m2327().method_6047()))) {
         long var1 = System.currentTimeMillis();
         long var3 = (long)((double)1000.0F / Math.max((double)1.0F, (double)this.f6979.m2298()));
         if (var1 - this.f4962 >= var3) {
            List var5 = C0420.m0921((double)this.f0138.m2298(), this.f6198.m2298(), this.f6674.m0946(), this.f1206.m0946(), this.f7764.m0946(), this.f1462.m0946(), ((String)this.f5074.m1445()).equals(f8326), (int)this.f2536.m2298());
            if (var5.isEmpty()) {
               this.f1864 = null;
            } else {
               this.f4962 = var1;
               String var6 = (String)this.f0497.m1445();
               class_1297 var7;
               if (var6.equals(f8224) && this.f1864 != null && this.f1864.method_5805() && !this.f1864.method_31481() && C0420.m0603(this.f1864, this.f6674.m0946(), this.f1206.m0946(), this.f7764.m0946(), this.f1462.m0946(), (double)this.f0138.m2298())) {
                  var7 = this.f1864;
               } else {
                  var7 = (class_1297)var5.get(0);
                  this.f1864 = var6.equals(f8224) ? var7 : null;
               }

               if (!var6.equals(f2569)) {
                  if (C0420.m0066(C0420.m2327(), 0.9F)) {
                     this.m2713(var7);
                     C0420.m2200(var7);
                  }
               } else {
                  for(class_1297 var9 : var5) {
                     if (!C0420.m0066(C0420.m2327(), 0.9F)) {
                        break;
                     }

                     this.m2713(var9);
                     C0420.m2200(var9);
                  }
               }
            }
         }
      }

   }

   private void m2713(class_1297 var1) {
      String var2 = (String)this.f1372.m1445();
      if (!var2.equals(f7249)) {
         float[] var3 = C0420.m1240(C0420.m2327(), var1, true);
         if (var2.equals(f3880)) {
            C0420.m2417(var3[0], var3[1]);
         } else {
            C0420.m2064(C0420.m2327(), var3[0], var3[1], 0.5F);
         }
      }

   }

   protected void m2067() {
      this.f4962 = 0L;
      this.f1864 = null;
   }

   static {
      f5494 = f1478[0];
      f0479 = f1478[1];
      f2843 = f1478[2];
      f4222 = f1478[3];
      f2064 = f1478[4];
      f1793 = f1478[5];
      f0387 = f1478[6];
      f6806 = f1478[7];
      f7811 = f1478[8];
      f6535 = f1478[9];
      f6176 = f1478[10];
      f8300 = f1478[11];
      f4268 = f1478[12];
      f1830 = f1478[13];
      f7333 = f1478[14];
      f0839 = f1478[15];
      f0286 = f1478[16];
      f4612 = f1478[17];
      f1421 = f1478[18];
      f0835 = f1478[19];
      f4335 = f1478[20];
      f5888 = f1478[21];
      f3068 = f1478[22];
      f4756 = new String[]{f5494, f0479, f2843, f4222, f2064, f1793, f0387, f6806, f7811, f6535, f6176, f8300, f4268, f1830, f7333, f0839, f0286, f4612, f1421, f0835, f4335, f5888, f3068};
      f6321 = f4756[0];
      f5134 = f4756[1];
      f5432 = f4756[2];
      f7159 = f4756[3];
      f2200 = f4756[4];
      f4242 = f4756[5];
      f3591 = f4756[6];
      f8224 = f4756[7];
      f2569 = f4756[8];
      f7839 = f4756[9];
      f1779 = f4756[10];
      f8326 = f4756[11];
      f2104 = f4756[12];
      f6785 = f4756[13];
      f3880 = f4756[14];
      f7249 = f4756[15];
      f0955 = f4756[16];
      f6585 = f4756[17];
      f0664 = f4756[18];
      f0115 = f4756[19];
      f1995 = f4756[20];
      f2432 = f4756[21];
      f2921 = f4756[22];
   }

   // $FF: synthetic method
   private static int m0887(int var0) {
      return var0 ^ -1555449841;
   }

   // $FF: synthetic method
   private static int m3192(int var0) {
      return var0 ^ 1402764412;
   }

   // $FF: synthetic method
   private static int m0874(int var0) {
      return var0 ^ -2024578108;
   }
}
