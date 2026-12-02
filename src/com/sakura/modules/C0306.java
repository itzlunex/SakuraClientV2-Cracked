package com.sakura.modules;

import com.sakura.internal.C0468;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.util.C1004;
import com.sakura.render.C0574;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_746;

public final class C0306 extends C0299 {
   private final C1004 f3297;
   private final C0365 f4760;
   private final C0918 f3626;
   // $FF: synthetic field
   private static final String[] f7544;
   // $FF: synthetic field
   private static final String f5936;
   // $FF: synthetic field
   private static final String f5270;
   // $FF: synthetic field
   private static final String f6349;
   // $FF: synthetic field
   private static final String f7499;
   // $FF: synthetic field
   private static final String f5119;
   // $FF: synthetic field
   private static final String f7149;
   // $FF: synthetic field
   private static final String yrqNTjMXRupsav;
   // $FF: synthetic field
   private static final int f3192 = 1276281601;
   // $FF: synthetic field
   private static final int f8109 = -131364063;
   // $FF: synthetic field
   private static final String[] f6641 = C0468.m1751("YZhMxQquoj8T6Q8yx6ojAYwPAX6/iejlrqwMfQE3mR2jQpW20LkyvjQFDIH92Eyyp9IxLH8yu6+w4aEQ3hpaSQI50wwqKyDgLgJCMAiMgOr+eCyQdZIfatdRUyPDufj/CMzblFecKKz65O35g2eD+YFewcok5ukvkzSVn4mBnSRaxcvo7bo5RiTDFdCMJcaBMPszFUvPkJFiJmnrnQULB0P509yY7ymJvEqEp/yrULVs25T8cAMnoY6op8SS7tNgwxKh8nROOut+WpYNWKuUwLAi6t2JdGdpYF0Euorm9iVEDIqBkHjW+fHBtpANyaBtmQN7avqp6D+wTExmAu8BD+m++9PSzVNOmy+7Z3IoVI4pNQrqDgEE0VLCgNCouUms");
   // $FF: synthetic field
   private static final String f1845;
   // $FF: synthetic field
   private static final String f6140;
   // $FF: synthetic field
   private static final String f5308;
   // $FF: synthetic field
   private static final String f7555;
   // $FF: synthetic field
   private static final String f6961;
   // $FF: synthetic field
   private static final String f8444;
   // $FF: synthetic field
   private static final String f1710;

   public C0306() {
      super(f5936, f5270, C0574.s);
      this.f3297 = (C1004)this.m1867(new C1004(f6349, f7499, new String[]{f7499, f5119}));
      this.f4760 = (C0365)this.m1867(new C0365(f7149, false));
      this.f3626 = (C0918)this.m1867(new C0918(yrqNTjMXRupsav, (double)3.0F, (double)1.0F, (double)3.0F, 0.1));
   }

   public boolean m3181() {
      return this.m1868() && this.f4760.m0946();
   }

   public boolean m0071() {
      return ((String)this.f3297.m1445()).equals(f5119);
   }

   public boolean m0320() {
      class_746 var1 = f2862.field_1724;
      return var1 != null && !var1.method_5799() && !var1.method_5869() && !var1.method_6101() && !var1.method_5765() && !var1.method_6128() && !var1.method_6059(class_1294.field_5919);
   }

   public boolean m3085() {
      class_746 var1 = f2862.field_1724;
      return this.m0320() && !var1.method_24828() && var1.field_6017 > (double)0.0F && var1.method_18798().field_1351 < (double)0.0F && !var1.method_5624() && var1.method_7261(0.0F) > 0.9F;
   }

   public class_1297 m2084() {
      class_1297 var1 = f2862.field_1692;
      return this.m3181() && var1 instanceof class_1657 && C0420.m0603(var1, true, false, false, true, Math.min((double)this.f3626.m2298(), f2862.field_1724.method_55755())) ? var1 : null;
   }

   static {
      f1845 = f6641[0];
      f6140 = f6641[1];
      f5308 = f6641[2];
      f7555 = f6641[3];
      f6961 = f6641[4];
      f8444 = f6641[5];
      f1710 = f6641[6];
      f7544 = new String[]{f1845, f6140, f5308, f7555, f6961, f8444, f1710};
      f5936 = f7544[0];
      f5270 = f7544[1];
      f6349 = f7544[2];
      f7499 = f7544[3];
      f5119 = f7544[4];
      f7149 = f7544[5];
      yrqNTjMXRupsav = f7544[6];
   }

   // $FF: synthetic method
   private static int m0313(int var0) {
      return var0 ^ -1022960051;
   }

   // $FF: synthetic method
   private static int m0893(int var0) {
      return var0 ^ 2141321661;
   }
}
