package com.sakura.modules;

import com.sakura.internal.C1005;
import com.sakura.util.C0918;
import com.sakura.render.C0574;
import net.minecraft.class_1324;
import net.minecraft.class_5134;

public final class C0423 extends C0265 {
   private final C0918 f3021;
   private final C0918 f0856;
   private double f5523;
   private double f8097;
   // $FF: synthetic field
   private static final String[] f2794;
   // $FF: synthetic field
   private static final String f3819;
   // $FF: synthetic field
   private static final String f2685;
   // $FF: synthetic field
   private static final String f4528;
   // $FF: synthetic field
   private static final String f0776;
   // $FF: synthetic field
   private static final int f8125 = -650695591;
   // $FF: synthetic field
   private static final int f6919 = -1365365524;
   // $FF: synthetic field
   private static final String[] f4553 = new String[]{"Reach", "Extends entity and block interaction range", "Entity Range", "Block Range"};
   // $FF: synthetic field
   private static final String f7228;
   // $FF: synthetic field
   private static final String f4233;
   // $FF: synthetic field
   private static final String f4102;
   // $FF: synthetic field
   private static final String f3296;

   public C0423() {
      super(f3819, f2685, C0574.s);
      this.f3021 = (C0918)this.m1867(new C0918(f4528, (double)4.5F, (double)3.0F, (double)6.0F, 0.1));
      this.f0856 = (C0918)this.m1867(new C0918(f0776, (double)5.0F, (double)3.0F, (double)6.0F, 0.1));
      this.f5523 = Double.NaN;
      this.f8097 = Double.NaN;
   }

   protected void m2067() {
      class_1324 var1 = C0420.m2327() == null ? null : C0420.m2327().method_5996(class_5134.field_47759);
      class_1324 var2 = C0420.m2327() == null ? null : C0420.m2327().method_5996(class_5134.field_47758);
      if (var1 != null) {
         this.f5523 = var1.method_6201();
         var1.method_6192((double)this.f3021.m2298());
      }

      if (var2 != null) {
         this.f8097 = var2.method_6201();
         var2.method_6192((double)this.f0856.m2298());
      }

   }

   public void m1252() {
      if (C0420.m2327() != null) {
         class_1324 var1 = C0420.m2327().method_5996(class_5134.field_47759);
         class_1324 var2 = C0420.m2327().method_5996(class_5134.field_47758);
         if (var1 != null && Math.abs(var1.method_6201() - (double)this.f3021.m2298()) > 0.001) {
            var1.method_6192((double)this.f3021.m2298());
         }

         if (var2 != null && Math.abs(var2.method_6201() - (double)this.f0856.m2298()) > 0.001) {
            var2.method_6192((double)this.f0856.m2298());
         }

      }
   }

   protected void m0250() {
      if (C0420.m2327() != null) {
         class_1324 var1 = C0420.m2327().method_5996(class_5134.field_47759);
         class_1324 var2 = C0420.m2327().method_5996(class_5134.field_47758);
         if (var1 != null && !Double.isNaN(this.f5523)) {
            var1.method_6192(this.f5523);
         }

         if (var2 != null && !Double.isNaN(this.f8097)) {
            var2.method_6192(this.f8097);
         }

         this.f5523 = Double.NaN;
         this.f8097 = Double.NaN;
      }
   }

   static {
      f7228 = f4553[0];
      f4233 = f4553[1];
      f4102 = f4553[2];
      f3296 = f4553[3];
      f2794 = new String[]{f7228, f4233, f4102, f3296};
      f3819 = f2794[0];
      f2685 = f2794[1];
      f4528 = f2794[2];
      f0776 = f2794[3];
   }

   // $FF: synthetic method
   private static int m1344(int var0) {
      return var0 ^ -1221378027;
   }

   // $FF: synthetic method
   private static int m0364(int var0) {
      return var0 ^ 845526981;
   }
}
