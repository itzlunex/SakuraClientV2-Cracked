package com.sakura.modules;

import com.sakura.internal.C0550;
import com.sakura.util.C0365;
import com.sakura.util.C0918;
import com.sakura.render.C0574;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1743;
import net.minecraft.class_746;

public final class C0967 extends C0524 {
   private final C0918 f1341;
   private final C0365 f3929;
   private final C0365 f5648;
   private int f6416;
   private int f5126;
   private int f7090;
   private class_746 f7107;
   // $FF: synthetic field
   private static final String[] f0596;
   // $FF: synthetic field
   private static final String f1090;
   // $FF: synthetic field
   private static final String f0667;
   // $FF: synthetic field
   private static final String f1459;
   // $FF: synthetic field
   private static final String f8147;
   // $FF: synthetic field
   private static final String f4192;
   // $FF: synthetic field
   private static final String f0012;
   // $FF: synthetic field
   private static final int f2791 = -2053380754;
   // $FF: synthetic field
   private static final int f3870 = 1047022244;
   // $FF: synthetic field
   private static final int f4404 = -735216972;
   // $FF: synthetic field
   private static final String[] f5301 = new String[]{"Breach Swap", "Swaps before a shield-breaking attack and restores the original hotbar slot", "Delay", "ms", "Switch Back", "Players Only"};
   // $FF: synthetic field
   private static final String f6749;
   // $FF: synthetic field
   private static final String f0622;
   // $FF: synthetic field
   private static final String f3187;
   // $FF: synthetic field
   private static final String f4429;
   // $FF: synthetic field
   private static final String f4114;
   // $FF: synthetic field
   private static final String f4051;

   public C0967() {
      super(f1090, f0667, C0574.s);
      this.f1341 = (C0918)this.m1867(new C0918(f1459, (double)150.0F, (double)0.0F, (double)500.0F, (double)10.0F, f8147));
      this.f3929 = (C0365)this.m1867(new C0365(f4192, true));
      this.f5648 = (C0365)this.m1867(new C0365(f0012, true));
      this.f6416 = -1;
      this.f5126 = -1;
   }

   public boolean m2940(class_1297 var1) {
      if (this.m1868() && f2862.field_1724 != null && this.f6416 < 0 && (!this.f5648.m0946() || var1 instanceof class_1657) && var1 instanceof class_1309 var2) {
         if (var2.method_6039() && !C0420.m0534()) {
            for(int var3 = 0; var3 < 9; ++var3) {
               if (f2862.field_1724.method_31548().method_5438(var3).method_7909() instanceof class_1743) {
                  this.f7107 = f2862.field_1724;
                  this.f6416 = this.f7107.method_31548().method_67532();
                  this.f5126 = var3;
                  this.f7107.method_31548().method_61496(var3);
                  this.f7090 = this.f7107.field_6012 + Math.max(3, (int)Math.ceil((double)(this.f1341.m2298() / 50.0F)) + 2);
                  return true;
               }
            }

            return false;
         }
      }

      return false;
   }

   public void m2452() {
      if (this.f7107 != null && this.f6416 >= 0) {
         this.f7090 = this.f7107.field_6012 + Math.max(1, (int)Math.ceil((double)(this.f1341.m2298() / 50.0F)));
      }

   }

   public void m1252() {
      if (this.f7107 == f2862.field_1724 && f2862.field_1724 != null) {
         if (this.f6416 >= 0 && this.f7107.field_6012 >= this.f7090) {
            this.m0674();
         }

      } else {
         this.m0104();
      }
   }

   private void m0674() {
      if (this.f3929.m0946() && this.f7107 == f2862.field_1724 && this.f7107 != null && this.f6416 >= 0 && this.f7107.method_31548().method_67532() == this.f5126) {
         this.f7107.method_31548().method_61496(this.f6416);
      }

      this.m0104();
   }

   private void m0104() {
      this.f7107 = null;
      this.f6416 = -1;
      this.f5126 = -1;
   }

   public void m2892(class_1297 var1) {
   }

   protected void m2067() {
      this.m0104();
   }

   protected void m0250() {
      this.m0674();
   }

   static {
      f6749 = f5301[0];
      f0622 = f5301[1];
      f3187 = f5301[2];
      f4429 = f5301[3];
      f4114 = f5301[4];
      f4051 = f5301[5];
      f0596 = new String[]{f6749, f0622, f3187, f4429, f4114, f4051};
      f1090 = f0596[0];
      f0667 = f0596[1];
      f1459 = f0596[2];
      f8147 = f0596[3];
      f4192 = f0596[4];
      f0012 = f0596[5];
   }

   // $FF: synthetic method
   private static int m1801(int var0) {
      return var0 ^ -542499686;
   }

   // $FF: synthetic method
   private static int m1318(int var0) {
      return var0 ^ -977904234;
   }

   // $FF: synthetic method
   private static int m0190(int var0) {
      return var0 ^ -252946611;
   }
}
