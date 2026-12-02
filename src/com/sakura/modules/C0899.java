package com.sakura.modules;

import com.sakura.internal.C0475;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.render.C0574;
import java.util.Random;

public class C0899 extends C0985 {
   private final C1004 f5471;
   private final C1004 f3360;
   private final C0918 f2968;
   private final C0918 f4190;
   private final C0918 f0719;
   private final C1004 f5567;
   private final C0365 f1092;
   private float f0107;
   private float f3606;
   private final Random f7668;
   private long f2004;
   private static C0899 f6291;
   // $FF: synthetic field
   private static final int f3644 = -1515671089;
   // $FF: synthetic field
   private static final int f3421 = 1739695813;
   // $FF: synthetic field
   private static final int f5502 = 312062940;
   // $FF: synthetic field
   private static final String[] f1490 = C0475.m1730("CHecdTyb8Afs+iQEMYtZDhgR8VJaUUACCTnlx9DDMYzXb5Q8qnGU0gPeUlvFzOVgjrG3wK51K74rRe44P0QDMcJ+D6Qa+r8zCzfnPZ7zVTKosg0QCfRAt33zEocRr17qVwncZncw1BqAi981/HgFuISO3mxACb92MEdiJXXa9mbo5qqQiEY5WTcwst0P5FZK3FsNrAdbHb2EhmDoYcw0w47eBZqT4X2SLObM4nBwnZJEYCNHxXt4MvTjk23z2inqka15TjYJu3ic7cYmBPtXSFhCQZyjLyZPrm3BlJK3cCh8miX75pPy2xm8LcuDkoNTjqbVbPc+zbPSghYTmMMzg3iyKq4cpVWu78ZFwYmKm98E7dVVNtRLrdA2Dl7oE7ojfw+dwrBkwR3ZOakmDA1t6tuoXErJkFLfuS1J6f3sIkO3zLNi6gkqwoBuV25niG5sv0+35Ktu3iKqCFgUgyjyQbeJBM2qtjMeXPj27miopDgpQJaJLj7cSAiIwD1XTtJJ2+8nzP/AaK70yP2bLKp2lXxMpq0ze35QWf6erXsoVTi3OvD+72syO5kdPe2LhBO/Vrz30u8+osChAE2iJFIN7mJ+K6xNwzbx5TSFvQCJnPLgnn5QW4IOjCBDW0VCU5y4U68uMLyc/mSqkmxycUHx+0VSTEnjzMpC6dXNYpERnVbHyiVC");
   // $FF: synthetic field
   private static final String f5482;
   // $FF: synthetic field
   private static final String f7654;
   // $FF: synthetic field
   private static final String f3965;
   // $FF: synthetic field
   private static final String f5332;
   // $FF: synthetic field
   private static final String f4241;
   // $FF: synthetic field
   private static final String f7431;
   // $FF: synthetic field
   private static final String f1436;
   // $FF: synthetic field
   private static final String f6793;
   // $FF: synthetic field
   private static final String f2989;
   // $FF: synthetic field
   private static final String f0567;
   // $FF: synthetic field
   private static final String f1527;
   // $FF: synthetic field
   private static final String DEmUNLqjrrtGYcbthv;
   // $FF: synthetic field
   private static final String f5885;
   // $FF: synthetic field
   private static final String f0552;
   // $FF: synthetic field
   private static final String f8484;
   // $FF: synthetic field
   private static final String f6247;
   // $FF: synthetic field
   private static final String f5140;
   // $FF: synthetic field
   private static final String f5449;
   // $FF: synthetic field
   private static final String f1467;
   // $FF: synthetic field
   private static final String f5422;
   // $FF: synthetic field
   private static final String f2900;
   // $FF: synthetic field
   private static final String f7185;
   // $FF: synthetic field
   private static final String f3184;

   public C0899() {
      super(f5482, f7654, C0418.PVP, C0574.s);
      this.f5471 = (C1004)this.m1867(new C1004(f3965, f5332, new String[]{f4241, f5332, f7431, f1436}));
      this.f3360 = (C1004)this.m1867(new C1004(f6793, f2989, new String[]{f2989, f0567, f1527, DEmUNLqjrrtGYcbthv, f5885}));
      this.f2968 = (C0918)this.m1867(new C0918(f0552, (double)180.0F, (double)-180.0F, (double)180.0F, (double)1.0F, f8484));
      this.f4190 = (C0918)this.m1867(new C0918(f6247, (double)15.0F, (double)1.0F, (double)90.0F, (double)1.0F, f5140));
      this.f0719 = (C0918)this.m1867(new C0918(f5449, (double)0.5F, (double)0.0F, (double)1.0F, 0.05));
      this.f5567 = (C1004)this.m1867(new C1004(f1467, f5422, new String[]{f5422, f2900, f7185, f7431}));
      this.f1092 = (C0365)this.m1867(new C0365(f3184, true));
      this.f1092.m1426(C0050.f1613);
      this.f0107 = 0.0F;
      this.f3606 = 0.0F;
      this.f7668 = new Random();
      this.f2004 = 0L;
      f6291 = this;
   }

   public static C0899 m3355() {
      return f6291;
   }

   protected void m2067() {
      this.f0107 = 0.0F;
      this.f3606 = 0.0F;
      this.f2004 = System.currentTimeMillis();
   }

   protected void m0250() {
   }

   public void m1252() {
      if (this.m1868()) {
         float var1 = this.f4190.m2298();
         float var2 = this.f0719.m2298();
         String var3 = (String)this.f5471.m1445();
         byte var5 = -1;
         switch (var3.hashCode()) {
            case -2075869940:
               if (var3.equals(f7431)) {
                  var5 = 1;
               }
               break;
            case 2583650:
               if (var3.equals(f5332)) {
                  var5 = 0;
               }
               break;
            case 1557470953:
               if (var3.equals(f1436)) {
                  var5 = 2;
               }
         }

         switch (var5) {
            case 0:
               this.f0107 = (this.f0107 + var1) % 360.0F;
               break;
            case 1:
               float var6 = var1 * 2.0F;
               float var7 = var2 * (this.f7668.nextFloat() * 2.0F - 1.0F) * 180.0F;
               this.f3606 = (this.f7668.nextBoolean() ? var6 : -var6) + var7;
               break;
            case 2:
               this.f3606 = (this.f7668.nextFloat() * 2.0F - 1.0F) * 180.0F * Math.max(0.1F, var2);
         }

      }
   }

   public String m1624() {
      return (String)this.f5471.m1445();
   }

   public float m1190(float var1) {
      if (!this.m1868()) {
         return C0050.m1824(var1);
      } else {
         String var2 = (String)this.f5471.m1445();
         byte var4 = -1;
         switch (var2.hashCode()) {
            case -2075869940:
               if (var2.equals(f7431)) {
                  var4 = 2;
               }
               break;
            case -1808614770:
               if (var2.equals(f4241)) {
                  var4 = 0;
               }
               break;
            case 2583650:
               if (var2.equals(f5332)) {
                  var4 = 1;
               }
               break;
            case 1557470953:
               if (var2.equals(f1436)) {
                  var4 = 3;
               }
         }

         switch (var4) {
            case 0:
               return C0050.m1824(var1 + this.m0150());
            case 1:
               return C0050.m1824(var1 + this.f0107);
            case 2:
            case 3:
               return C0050.m1824(var1 + this.f3606);
            default:
               return C0050.m1824(var1);
         }
      }
   }

   public float m3126(float var1) {
      if (!this.m1868()) {
         return C0050.m3220(var1);
      } else {
         String var2 = (String)this.f5567.m1445();
         float var3 = this.f0719.m2298();
         byte var5 = -1;
         switch (var2.hashCode()) {
            case -2075869940:
               if (var2.equals(f7431)) {
                  var5 = 2;
               }
               break;
            case 2747:
               if (var2.equals(f7185)) {
                  var5 = 1;
               }
               break;
            case 2136258:
               if (var2.equals(f2900)) {
                  var5 = 0;
               }
         }

         switch (var5) {
            case 0 -> {
               return C0050.m3220(90.0F);
            }
            case 1 -> {
               return C0050.m3220(-90.0F);
            }
            case 2 -> {
               return C0050.m3220(var1 + (this.f7668.nextFloat() * 2.0F - 1.0F) * 90.0F * Math.max(0.1F, var3));
            }
            default -> {
               return C0050.m3220(var1);
            }
         }
      }
   }

   public boolean m0750() {
      return this.m1868() && this.f1092.m0946();
   }

   private float m0150() {
      String var1 = (String)this.f3360.m1445();
      byte var3 = -1;
      switch (var1.hashCode()) {
         case -2108346365:
            if (var1.equals(f2989)) {
               var3 = 0;
            }
            break;
         case 2364455:
            if (var1.equals(f1527)) {
               var3 = 1;
            }
            break;
         case 78959100:
            if (var1.equals(DEmUNLqjrrtGYcbthv)) {
               var3 = 2;
            }
            break;
         case 987507365:
            if (var1.equals(f0567)) {
               var3 = 3;
            }
      }

      switch (var3) {
         case 0 -> {
            return 180.0F;
         }
         case 1 -> {
            return -90.0F;
         }
         case 2 -> {
            return 90.0F;
         }
         case 3 -> {
            return 0.0F;
         }
         default -> {
            return this.f2968.m2298();
         }
      }
   }

   // $FF: synthetic method
   private static int m2435(int var0) {
      return var0 ^ 751641387;
   }

   // $FF: synthetic method
   private static int m2371(int var0) {
      return var0 ^ -236068041;
   }

   // $FF: synthetic method
   private static int m0144(int var0) {
      return var0 ^ -363354467;
   }

   static {
      f5482 = f1490[0];
      f7654 = f1490[1];
      f3965 = f1490[2];
      f5332 = f1490[3];
      f4241 = f1490[4];
      f7431 = f1490[5];
      f1436 = f1490[6];
      f6793 = f1490[7];
      f2989 = f1490[8];
      f0567 = f1490[9];
      f1527 = f1490[10];
      DEmUNLqjrrtGYcbthv = f1490[11];
      f5885 = f1490[12];
      f0552 = f1490[13];
      f8484 = f1490[14];
      f6247 = f1490[15];
      f5140 = f1490[16];
      f5449 = f1490[17];
      f1467 = f1490[18];
      f5422 = f1490[19];
      f2900 = f1490[20];
      f7185 = f1490[21];
      f3184 = f1490[22];
   }
}
