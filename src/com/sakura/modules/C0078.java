package com.sakura.modules;

import com.sakura.internal.C0583;
import com.sakura.util.C0918;
import net.minecraft.class_2561;
import net.minecraft.class_412;
import net.minecraft.class_437;
import net.minecraft.class_442;
import net.minecraft.class_500;
import net.minecraft.class_639;
import net.minecraft.class_642;
import net.minecraft.class_9112;

public final class C0078 extends C0704 {
   private final C0918 f6519;
   private final C0918 f8477;
   private class_642 f5496;
   private class_437 f5679;
   private long f0546;
   private final C0508 f0057;
   // $FF: synthetic field
   private static final String[] f3425;
   // $FF: synthetic field
   private static final String f5746;
   // $FF: synthetic field
   private static final String f3790;
   // $FF: synthetic field
   private static final String f2913;
   // $FF: synthetic field
   private static final String f0298;
   // $FF: synthetic field
   private static final String f4870;
   // $FF: synthetic field
   private static final String f6088;
   // $FF: synthetic field
   private static final int f3172 = 1835112577;
   // $FF: synthetic field
   private static final int f8389 = 565124303;
   // $FF: synthetic field
   private static final int f6308 = 1902933883;
   // $FF: synthetic field
   private static final String[] f4496 = C0583.m0321("ceHiR4rjUz2jlWDN02H968Ou/mtNRpVbV3F9dlynYGMyIbEmTKl0fx1STXE2iYnLZqXmfzp2QFsASf4ZZ9hGsgtW+7cyEZHzZ3vPB0QIpPxT4ZxITgPGiJ1CeS4kglN4b2Lrdu4FOmaXiAhnwnYHBLjZwy3yotZIN7l6MFRBT+77Pw+T8MmPgWSLlXZPgxkVM6WfF7Pay5/lD3tnFRSRFRVnqnlFpbLarV6ewYEuNMz7c+DwjqjTuheDtaQLrz+NPIQasRy9lOxt3+SKzy7Jye7X83OUt3iQbBke14Uq4NP/Vb9LrBy0tahhJEp3zf1pjplqzxcXc+1Dhjg1UhafM8ncQ/4ASIOzIn1MllH3EbvGvO7sEWo87HQZWuV83G/NNHTqgt49NJU9Kw==");
   // $FF: synthetic field
   private static final String f0673;
   // $FF: synthetic field
   private static final String f4421;
   // $FF: synthetic field
   private static final String f1237;
   // $FF: synthetic field
   private static final String f2227;
   // $FF: synthetic field
   private static final String f1328;
   // $FF: synthetic field
   private static final String f4232;

   public C0078() {
      super(f5746, f3790);
      this.f6519 = (C0918)this.m1867(new C0918(f2913, (double)-58.0F, (double)-60.0F, (double)2.0F, (double)1.0F));
      this.f8477 = (C0918)this.m1867(new C0918(f0298, (double)3.0F, (double)1.0F, (double)15.0F, (double)0.5F, f4870));
      this.f0057 = new C0508();
   }

   public void m1849() {
      if (this.m1868()) {
         if (this.f0546 != 0L) {
            if (f2862.field_1687 == null && f2862.field_1755 == this.f5679) {
               if (System.nanoTime() >= this.f0546) {
                  class_642 var5 = this.f5496;
                  this.m1857();
                  if (var5 != null) {
                     class_412.method_36877(new class_500(new class_442()), f2862, class_639.method_2950(var5.field_3761), var5, false, (class_9112)null);
                  }
               }

            } else {
               this.m1857();
            }
         } else if (f2862.field_1724 != null && f2862.field_1687 != null) {
            double var1 = f2862.field_1724.method_23318();
            if (f2862.method_1558() != null && this.f0057.m0215(var1, this.f6519.m1886())) {
               this.f5496 = f2862.method_1558();
               long var3 = (long)((double)this.f8477.m2298() * (double)1.0E9F);
               f2862.method_73360(class_2561.method_43470(f6088));
               this.f5679 = f2862.field_1755;
               this.f0546 = System.nanoTime() + var3;
            }
         }
      }
   }

   private void m1857() {
      this.f0546 = 0L;
      this.f5496 = null;
      this.f5679 = null;
   }

   protected void m2067() {
      this.m1857();
      this.f0057.m2987();
   }

   protected void m0250() {
      this.m1857();
   }

   public void m1252() {
   }

   static {
      f0673 = f4496[0];
      f4421 = f4496[1];
      f1237 = f4496[2];
      f2227 = f4496[3];
      f1328 = f4496[4];
      f4232 = f4496[5];
      f3425 = new String[]{f0673, f4421, f1237, f2227, f1328, f4232};
      f5746 = f3425[0];
      f3790 = f3425[1];
      f2913 = f3425[2];
      f0298 = f3425[3];
      f4870 = f3425[4];
      f6088 = f3425[5];
   }

   // $FF: synthetic method
   private static int m0061(int var0) {
      return var0 ^ 367936817;
   }

   // $FF: synthetic method
   private static int m2202(int var0) {
      return var0 ^ -80472918;
   }

   // $FF: synthetic method
   private static int m3262(int var0) {
      return var0 ^ -1379693266;
   }
}
