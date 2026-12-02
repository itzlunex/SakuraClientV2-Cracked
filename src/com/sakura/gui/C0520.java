package com.sakura.gui;

import com.sakura.screens.C0239;
import com.sakura.internal.C0876;
import com.sakura.events.Events;
import com.sakura.shaders.C1039;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_364;
import net.minecraft.class_437;

public abstract class C0520 extends C0239 {
   protected final class_437 f1127;
   protected int f4488;
   protected int f6858;
   protected int f2844;
   protected int f3796;
   private float f4906 = 1.0F;
   // $FF: synthetic field
   private static final String[] f6255;
   // $FF: synthetic field
   private static final String f7323;
   // $FF: synthetic field
   private static final String[] f7301 = C0876.m1919("zrKUXJEwG009s5DewWuuSFdc+m4zCwOVkJBcSS3dVAzv1DwrFZG6xmGIKegnbTBR/O5/DnEzuTU=");
   // $FF: synthetic field
   private static final String f4433;

   protected C0520(class_437 var1) {
      this.f1127 = var1;
      C0239.m1265(f7323);
   }

   public final void m1498(class_332 var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      this.f4488 = Math.round(var2 + 42.0F);
      this.f6858 = Math.round(var3);
      this.f2844 = Math.round(var4 - 42.0F);
      this.f3796 = Math.round(var5);
      this.f4906 = var8;
      var1.method_71048();
      this.m0428(var1, (int)var6, (int)var7, 0.0F);
      var1.method_71048();
   }

   protected abstract void m0428(class_332 var1, int var2, int var3, float var4);

   protected abstract boolean m1511(class_11909 var1, boolean var2);

   protected float m2012(float var1) {
      return var1 * Events.m1189().f8360.m2298();
   }

   protected int m3166() {
      return Events.m1148().m0222();
   }

   protected void m1220(class_342 var1, int var2, int var3, int var4, class_332 var5, int var6, int var7) {
      var1.method_46421(var2);
      var1.method_46419(var3);
      var1.method_25358(Math.max(20, var4));
      var1.method_25394(var5, var6, var7, 0.0F);
   }

   protected boolean m1976(class_11909 var1, boolean var2) {
      boolean var3 = false;

      for(class_364 var5 : this.method_25396()) {
         if (var5 instanceof class_342 var6) {
            boolean var7 = var6.method_25405(var1.comp_4798(), var1.comp_4799());
            var6.method_25365(var7);
            if (var7) {
               var6.method_25402(var1, var2);
               var3 = true;
            }
         }
      }

      return var3;
   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      double var3 = (var1.comp_4798() - (double)this.field_22789 / (double)2.0F) / (double)this.f4906 + (double)this.field_22789 / (double)2.0F;
      double var5 = (var1.comp_4799() - (double)this.field_22790 / (double)2.0F) / (double)this.f4906 + (double)this.field_22790 / (double)2.0F;
      if (var3 < (double)this.f4488 && var3 >= (double)(this.f4488 - 42) && var5 >= (double)this.f6858 && var5 < (double)(this.f6858 + this.f3796)) {
         boolean var7 = super.method_25402(var1, var2);
         this.field_22787.method_1507((class_437)(this.f1127 instanceof C0520 ? new C0239() : (this.f1127 == null ? new C0239() : this.f1127)));
         return var7;
      } else {
         return var3 >= (double)this.f4488 && var3 < (double)(this.f4488 + this.f2844 - 16) && var5 >= (double)this.f6858 && var5 < (double)(this.f6858 + this.f3796 - 16) ? this.m1511(new class_11909(var3, var5, var1.comp_4800()), var2) : super.method_25402(var1, var2);
      }
   }

   public boolean method_25404(class_11908 var1) {
      if (var1.comp_4795() == 256) {
         this.method_25419();
         return true;
      } else {
         for(class_364 var3 : this.method_25396()) {
            if (var3 instanceof class_342) {
               class_342 var4 = (class_342)var3;
               if (var4.method_25370() && var4.method_25404(var1)) {
                  return true;
               }
            }
         }

         return true;
      }
   }

   public boolean method_25400(class_11905 var1) {
      for(class_364 var3 : this.method_25396()) {
         if (var3 instanceof class_342 var4) {
            if (var4.method_25370()) {
               return var4.method_25400(var1);
            }
         }
      }

      return true;
   }

   public void method_25419() {
      this.field_22787.method_1507(this.f1127);
   }

   public boolean method_25421() {
      return false;
   }

   protected void m1559(class_332 var1, String var2, String var3) {
      C1039.m3188(var1, var2, (float)(this.f4488 + 14), (float)(this.f6858 + 12), 10.5F, -1, true);
      C1039.m3188(var1, var3, (float)(this.f4488 + 14), (float)(this.f6858 + 26), 6.0F, -9803150, false);
   }

   static {
      f4433 = f7301[0];
      f6255 = new String[]{f4433};
      f7323 = f6255[0];
   }
}
