package com.sakura.modules;

import com.sakura.internal.C0940;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.render.C0574;
import net.minecraft.class_1297;
import net.minecraft.class_1802;

public final class C0385 extends C0099 {
   private final C0918 f5476;
   private final C0918 f3783;
   private final C0365 f8483;
   private final C0365 f1652;
   private final C0365 f5813;
   private final C0365 XYZfknoocDQVx;
   private final C0365 f1445;
   // $FF: synthetic field
   private static final String[] f6653;
   // $FF: synthetic field
   private static final String f5872;
   // $FF: synthetic field
   private static final String f3178;
   // $FF: synthetic field
   private static final String f5626;
   // $FF: synthetic field
   private static final String f3442;
   // $FF: synthetic field
   private static final String f1774;
   // $FF: synthetic field
   private static final String f6617;
   // $FF: synthetic field
   private static final String f5232;
   // $FF: synthetic field
   private static final String f7751;
   // $FF: synthetic field
   private static final String f1202;
   // $FF: synthetic field
   private static final int f6114 = 2044834612;
   // $FF: synthetic field
   private static final int f1129 = 1555975157;
   // $FF: synthetic field
   private static final String[] f6906 = C0940.m1852("1bq4EArzqTLiC9zoTBouHhn1luP98sKZj6JJQefPBLGomdTZZEkIYwwzmPzIEpmdEjFHundSN/nu7/WYRWqN9AoFMFyKzleEgiLaFWKhCniLIpo2YvFhXMeOcdB2QCeaTYyYAjpzt78+GsvgASo4cksWYH1rxdjT12c1+2cWX0VZruiVkBrv/9q/RiSxAqgGg32pSYnqLo336N2mRVtCPgDQ3hwfePSOmDNuDoEmh00GHX5REryv3LWph8UiWbEdJGDJKZ3BAWIhaTNZiPBdNj90NsrRnLuQlFRhfpOwsFRIusF9nEUsKYBJAVJj39xZUsSoFGxD7d6dhMq8bvQdEjruF6UpbnFM");
   // $FF: synthetic field
   private static final String f2711;
   // $FF: synthetic field
   private static final String f3232;
   // $FF: synthetic field
   private static final String f6514;
   // $FF: synthetic field
   private static final String f3990;
   // $FF: synthetic field
   private static final String f4088;
   // $FF: synthetic field
   private static final String f2859;
   // $FF: synthetic field
   private static final String f5184;
   // $FF: synthetic field
   private static final String f1873;
   // $FF: synthetic field
   private static final String f6577;

   public C0385() {
      super(f5872, f3178, C0574.s);
      this.f5476 = (C0918)this.m1867(new C0918(f5626, (double)4.0F, (double)3.0F, (double)6.0F, 0.1));
      this.f3783 = (C0918)this.m1867(new C0918(f3442, (double)0.5F, (double)0.0F, (double)5.0F, 0.1));
      this.f8483 = (C0365)this.m1867(new C0365(f1774, true));
      this.f1652 = (C0365)this.m1867(new C0365(f6617, true));
      this.f5813 = (C0365)this.m1867(new C0365(f5232, false));
      this.XYZfknoocDQVx = (C0365)this.m1867(new C0365(f7751, true));
      this.f1445 = (C0365)this.m1867(new C0365(f1202, true));
   }

   public void m1252() {
      if (C0420.m2327() != null && C0420.m0170() != null) {
         if (!(C0420.m2327().field_6017 < (double)this.f3783.m2298())) {
            if (C0420.m3304(class_1802.field_49814) || this.f1445.m0946() && C0420.m2329(class_1802.field_49814)) {
               class_1297 var1 = C0420.m1618((double)this.f5476.m2298(), 180.0F, this.f8483.m0946(), this.f1652.m0946(), this.f5813.m0946(), this.XYZfknoocDQVx.m0946(), false);
               if (var1 != null && C0420.m0066(C0420.m2327(), 0.9F)) {
                  float[] var2 = C0420.m1240(C0420.m2327(), var1, true);
                  C0420.m2064(C0420.m2327(), var2[0], var2[1], 0.6F);
                  C0420.m2200(var1);
               }
            }
         }
      }
   }

   static {
      f2711 = f6906[0];
      f3232 = f6906[1];
      f6514 = f6906[2];
      f3990 = f6906[3];
      f4088 = f6906[4];
      f2859 = f6906[5];
      f5184 = f6906[6];
      f1873 = f6906[7];
      f6577 = f6906[8];
      f6653 = new String[]{f2711, f3232, f6514, f3990, f4088, f2859, f5184, f1873, f6577};
      f5872 = f6653[0];
      f3178 = f6653[1];
      f5626 = f6653[2];
      f3442 = f6653[3];
      f1774 = f6653[4];
      f6617 = f6653[5];
      f5232 = f6653[6];
      f7751 = f6653[7];
      f1202 = f6653[8];
   }

   // $FF: synthetic method
   private static int m0031(int var0) {
      return var0 ^ -370502224;
   }

   // $FF: synthetic method
   private static int m1893(int var0) {
      return var0 ^ -1562325860;
   }
}
