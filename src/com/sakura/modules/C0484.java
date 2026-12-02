package com.sakura.modules;

import com.sakura.gui.C0227;
import com.sakura.gui.C0972;
import com.sakura.internal.C0618;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.render.C0574;
import net.minecraft.class_1297;
import net.minecraft.class_1937;

public final class C0484 extends C0457 {
   private final C0918 f7604;
   private final C0918 f7211;
   private final C0365 f6767;
   private final C0365 f3551;
   private final C0365 f2289;
   private final C0365 f0252;
   private final C0365 f0161;
   private class_1297 f7202;
   private class_1937 f5328;
   // $FF: synthetic field
   private static final String[] f5986;
   // $FF: synthetic field
   private static final String f4468;
   // $FF: synthetic field
   private static final String f2631;
   // $FF: synthetic field
   private static final String f1823;
   // $FF: synthetic field
   private static final String f0781;
   // $FF: synthetic field
   private static final String f0123;
   // $FF: synthetic field
   private static final String f3634;
   // $FF: synthetic field
   private static final String f8049;
   // $FF: synthetic field
   private static final String f4995;
   // $FF: synthetic field
   private static final String f2397;
   // $FF: synthetic field
   private static final String f3742;
   // $FF: synthetic field
   private static final int f7453 = 1985301351;
   // $FF: synthetic field
   private static final String[] f5143 = C0618.uuiFJSASsgtSErba("/WI0GH3nkJu99rcfy3chuOTo1jjfTe59Y4GfleV20UmQ9E7vnnnQHYlJCk+3CANB8YzvOcDtRq0fZgGZh3TV27LHuoliARFMWzigJnn0G/QUFbU13eR39206hV9E2U69sFnWU3lQmbkTsQOIyEWxMYE/IK3Tz6mvFH/SQxKgnix/7LtfDOB1jzGv7w74VQy7+TrToHV/yqisVIq7KH4fIyUMlMcxcXqMO20h8WgMqM7LgwsExTuu4yqAaK6rdwpu73uOAsOD+6oXrPTm53Xklse7wZJ7zzHSsiV8Oft1QuiHuvdxjkPkswWf/89tLLQblmb6LmYvSNOmMrNrxMPSeQdoXbVr9NtQqXM1rej1H7SaFj6qikUST4tcDvZwrteypIBSyMJSQhpJqqHItJvISGCA9PK4PbAKJZtoBs5LTx9kNLqwe6BdM4DAlA0pqekoQs4oYA==");
   // $FF: synthetic field
   private static final String f2621;
   // $FF: synthetic field
   private static final String f5089;
   // $FF: synthetic field
   private static final String f7700;
   // $FF: synthetic field
   private static final String f5880;
   // $FF: synthetic field
   private static final String f6284;
   // $FF: synthetic field
   private static final String f5149;
   // $FF: synthetic field
   private static final String f3561;
   // $FF: synthetic field
   private static final String f0441;
   // $FF: synthetic field
   private static final String f8172;
   // $FF: synthetic field
   private static final String f3215;

   public C0484() {
      super(f4468, f2631, C0574.s);
      this.f7604 = (C0918)this.m1867(new C0918(f1823, (double)3.0F, (double)3.0F, (double)6.0F, 0.1));
      this.f7211 = (C0918)this.m1867(new C0918(f0781, (double)120.0F, (double)30.0F, (double)180.0F, (double)5.0F, f0123));
      this.f6767 = (C0365)this.m1867(new C0365(f3634, true));
      this.f3551 = (C0365)this.m1867(new C0365(f8049, true));
      this.f2289 = (C0365)this.m1867(new C0365(f4995, false));
      this.f0252 = (C0365)this.m1867(new C0365(f2397, true));
      this.f0161 = (C0365)this.m1867(new C0365(f3742, false));
   }

   public boolean m1991() {
      return this.m1868() && !C0297.m3199() && !C0227.m0220() && f2862.field_1724 != null && f2862.field_1687 != null && f2862.field_1755 == null && !C0227.m2554() && (!this.f0161.m0946() || C0420.m0062(f2862.field_1724.method_6047())) && !f2862.field_1724.method_6115();
   }

   private boolean m2639(class_1297 var1) {
      return C0420.m0603(var1, this.f6767.m0946(), this.f3551.m0946(), this.f2289.m0946(), this.f0252.m0946(), Math.min((double)this.f7604.m2298(), f2862.field_1724.method_55755()));
   }

   public void m1849() {
      if (!this.m1991()) {
         this.m1734();
      } else {
         if (this.f5328 != f2862.field_1687) {
            this.m1734();
            this.f5328 = f2862.field_1687;
         }

         if (this.f7202 == null || !this.m2639(this.f7202)) {
            this.f7202 = null;
            double var1 = Double.MAX_VALUE;

            for(class_1297 var4 : f2862.field_1687.method_18112()) {
               if (this.m2639(var4) && C0972.m1329(var4, this.f7211.m2298())) {
                  double var5 = C0420.m2409(f2862.field_1724, var4);
                  if (var5 < var1) {
                     var1 = var5;
                     this.f7202 = var4;
                  }
               }
            }
         }

         if (this.f7202 == null) {
            C0972.m0527();
         } else {
            C0972.m3130();
            this.m2061();
         }
      }
   }

   public void m2004(double var1) {
      if (this.m1991() && this.f7202 != null) {
         this.m2061();
      }

   }

   private void m2061() {
      float[] var1 = C0420.m1240(f2862.field_1724, this.f7202, true);
      C0227.m1764(var1[0], var1[1]);
   }

   public class_1297 m2709() {
      return this.f7202;
   }

   private void m1734() {
      this.f7202 = null;
      this.f5328 = null;
      C0972.m0527();
   }

   public void m1252() {
   }

   protected void m0250() {
      this.m1734();
   }

   protected void m2067() {
      this.m1734();
   }

   static {
      f2621 = f5143[0];
      f5089 = f5143[1];
      f7700 = f5143[2];
      f5880 = f5143[3];
      f6284 = f5143[4];
      f5149 = f5143[5];
      f3561 = f5143[6];
      f0441 = f5143[7];
      f8172 = f5143[8];
      f3215 = f5143[9];
      f5986 = new String[]{f2621, f5089, f7700, f5880, f6284, f5149, f3561, f0441, f8172, f3215};
      f4468 = f5986[0];
      f2631 = f5986[1];
      f1823 = f5986[2];
      f0781 = f5986[3];
      f0123 = f5986[4];
      f3634 = f5986[5];
      f8049 = f5986[6];
      f4995 = f5986[7];
      f2397 = f5986[8];
      f3742 = f5986[9];
   }

   // $FF: synthetic method
   private static int m3272(int var0) {
      return var0 ^ 1790376272;
   }
}
