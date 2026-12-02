package com.sakura.screens;

import com.sakura.worldutil.C0067;
import com.sakura.internal.C0975;
import com.sakura.events.Events;
import com.sakura.modules.C0005;
import com.sakura.modules.C0584;
import com.sakura.modules.C0985;
import com.sakura.render.C0574;
import com.sakura.shaders.C1039;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;

public class C0647 extends class_437 {
   private final class_437 f4249;
   private C0005 f1101;
   private float f0847;
   private float f0638;
   private boolean f2417;
   private boolean f6976;
   // $FF: synthetic field
   private static final String[] f6427;
   // $FF: synthetic field
   private static final String f1510;
   // $FF: synthetic field
   private static final String f3221;
   // $FF: synthetic field
   private static final String[] f4419 = new String[]{"HUD Editor", "Drag elements with the mouse  \u2022  ESC - back"};
   // $FF: synthetic field
   private static final String f1027;
   // $FF: synthetic field
   private static final String f1140;

   public C0647(class_437 var1) {
      super(class_2561.method_43470(f1510));
      this.f4249 = var1;
   }

   public C0647() {
      this((class_437)null);
   }

   public boolean method_25421() {
      return false;
   }

   public void method_25420(class_332 var1, int var2, int var3, float var4) {
      var1.method_25296(0, 0, this.field_22789, this.field_22790, 1073741824, 1610612736);
   }

   private List m1985() {
      ArrayList var1 = new ArrayList();

      for(C0985 var3 : Events.m2115().m1985()) {
         if (var3 instanceof C0005 var4) {
            if (var4.m1868()) {
               var1.add(var4);
            }
         }
      }

      return var1;
   }

   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      float var5 = this.field_22787.method_61966().method_60637(true);
      int var6 = Events.m1148().m0222();
      if (this.f1101 != null) {
         if (this.f2417) {
            C1039.m2876(var1, (float)this.field_22789 / 2.0F - 0.5F, 0.0F, 1.0F, (float)this.field_22790, 0.0F, C0067.m2644(var6, 144));
         }

         if (this.f6976) {
            C1039.m2876(var1, 0.0F, (float)this.field_22790 / 2.0F - 0.5F, (float)this.field_22789, 1.0F, 0.0F, C0067.m2644(var6, 144));
         }
      }

      for(C0005 var8 : this.m1985()) {
         var8.m1115(var1, var5, true);
         float var9 = var8.m0058();
         float var10 = var8.m2459();
         float var11 = var8.m2555();
         float var12 = var8.m0433();
         boolean var13 = C1039.m1681((double)var2, (double)var3, var9, var10, var11, var12);
         int var14 = var8 == this.f1101 ? var6 : (var13 ? C0067.m2644(var6, 176) : 1090519039);
         C1039.m3055(var1, var9 - 2.0F, var10 - 2.0F, var11 + 4.0F, var12 + 4.0F, 5.0F, 1.0F, var14);
         if ((var13 || var8 == this.f1101) && C0584.m1358()) {
            C1039.m3188(var1, var8.m2433(), var9, var10 - 10.0F, 6.5F, -1, true);
         }
      }

      String var15 = f3221;
      float var16 = C1039.m2190(var15, 7.0F, false) + 26.0F;
      float var17 = (float)this.field_22789 / 2.0F - var16 / 2.0F;
      float var18 = (float)(this.field_22790 - 26);
      C1039.m2876(var1, var17, var18, var16, 16.0F, 6.0F, -535555049);
      C1039.m3243(var1, C0574.o, var17 + 6.0F, var18 + 4.0F, 8.0F, var6);
      C1039.m0299(var1, var15, var17 + 19.0F, var18 + 8.0F, 7.0F, -5855570, false);
   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      List var3 = this.m1985();

      for(int var4 = var3.size() - 1; var4 >= 0; --var4) {
         C0005 var5 = (C0005)var3.get(var4);
         if (C1039.m1681(var1.comp_4798(), var1.comp_4799(), var5.m0058(), var5.m2459(), var5.m2555(), var5.m0433())) {
            this.f1101 = var5;
            this.f0847 = (float)var1.comp_4798() - var5.m0058();
            this.f0638 = (float)var1.comp_4799() - var5.m2459();
            return true;
         }
      }

      return super.method_25402(var1, var2);
   }

   public boolean method_25403(class_11909 var1, double var2, double var4) {
      if (this.f1101 == null) {
         return false;
      } else {
         float var6 = (float)var1.comp_4798() - this.f0847;
         float var7 = (float)var1.comp_4799() - this.f0638;
         float var8 = this.f1101.m2555();
         float var9 = this.f1101.m0433();
         float var10 = C0584.m2171();
         this.f2417 = var10 > 0.0F && Math.abs(var6 + var8 / 2.0F - (float)this.field_22789 / 2.0F) < var10;
         this.f6976 = var10 > 0.0F && Math.abs(var7 + var9 / 2.0F - (float)this.field_22790 / 2.0F) < var10;
         if (this.f2417) {
            var6 = (float)this.field_22789 / 2.0F - var8 / 2.0F;
         }

         if (this.f6976) {
            var7 = (float)this.field_22790 / 2.0F - var9 / 2.0F;
         }

         var6 = Math.max(0.0F, Math.min((float)this.field_22789 - var8, var6));
         var7 = Math.max(0.0F, Math.min((float)this.field_22790 - var9, var7));
         this.f1101.m2912(var6, var7);
         return true;
      }
   }

   public boolean method_25406(class_11909 var1) {
      this.f1101 = null;
      this.f2417 = this.f6976 = false;
      return super.method_25406(var1);
   }

   public void method_25419() {
      Events.m3337();
      this.field_22787.method_1507(this.f4249);
   }

   static {
      f1027 = f4419[0];
      f1140 = f4419[1];
      f6427 = new String[]{f1027, f1140};
      f1510 = f6427[0];
      f3221 = f6427[1];
   }
}
