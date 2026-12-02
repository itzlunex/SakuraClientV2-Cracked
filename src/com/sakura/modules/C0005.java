package com.sakura.modules;

import com.sakura.worldutil.C0067;
import com.sakura.internal.C0481;
import com.sakura.util.C0918;
import com.sakura.events.Events;
import com.sakura.render.C0574;
import com.sakura.shaders.C1039;
import net.minecraft.class_332;

public abstract class C0005 extends C0985 {
   public static final float f2957 = 6.0F;
   public static final int f7021 = -401403114;
   private float f4558;
   private float f5210;
   private final float f7483;
   private final float f0019;
   protected float f4265 = 80.0F;
   protected float f2740 = 20.0F;
   private final C0918 f0672;
   private final C0918 f0490;
   // $FF: synthetic field
   private static final String[] f2015;
   // $FF: synthetic field
   private static final String f0070;
   // $FF: synthetic field
   private static final String f6651;
   // $FF: synthetic field
   private static final String f5159;
   // $FF: synthetic field
   private static final int f0191 = -2037815610;
   // $FF: synthetic field
   private static final int f5764 = -279335145;
   // $FF: synthetic field
   private static final String[] f2277 = new String[]{"Scale", "x", "Opacity"};
   // $FF: synthetic field
   private static final String f2435;
   // $FF: synthetic field
   private static final String f6305;
   // $FF: synthetic field
   private static final String f1678;

   protected C0005(String var1, String var2, C0574 var3, float var4, float var5) {
      super(var1, var2, C0418.d, var3);
      this.f0672 = (C0918)this.m1867(new C0918(f0070, (double)1.0F, (double)0.5F, (double)2.0F, 0.05, f6651));
      this.f0490 = (C0918)this.m1867(new C0918(f5159, (double)1.0F, 0.15, (double)1.0F, 0.05));
      this.f4558 = var4;
      this.f5210 = var5;
      this.f7483 = var4;
      this.f0019 = var5;
   }

   public float m2171() {
      return this.f4558;
   }

   public float m1333() {
      return this.f5210;
   }

   public void m1538(float var1, float var2) {
      this.f4558 = Math.max(0.0F, Math.min(1.0F, var1));
      this.f5210 = Math.max(0.0F, Math.min(1.0F, var2));
      Events.m2000();
   }

   public void m3152() {
      this.m1538(this.f7483, this.f0019);
   }

   public void odDHFSuoxozRp() {
      super.odDHFSuoxozRp();
      this.m3152();
   }

   public boolean m1649() {
      return false;
   }

   public float m2886() {
      return Events.m1189().f8185.m2298() * this.f0672.m2298();
   }

   protected float m1293() {
      return this.f0490.m2298();
   }

   public float m2555() {
      return this.f4265 * this.m2886();
   }

   public float m0433() {
      return this.f2740 * this.m2886();
   }

   public float m0058() {
      return this.f4558 * Math.max(0.0F, (float)f2862.method_22683().method_4486() - this.m2555());
   }

   public float m2459() {
      return this.f5210 * Math.max(0.0F, (float)f2862.method_22683().method_4502() - this.m0433());
   }

   public void m2912(float var1, float var2) {
      float var3 = Math.max(1.0F, (float)f2862.method_22683().method_4486() - this.m2555());
      float var4 = Math.max(1.0F, (float)f2862.method_22683().method_4502() - this.m0433());
      this.m1538(var1 / var3, var2 / var4);
   }

   protected boolean m3118() {
      return this.f4558 > 0.55F;
   }

   public void m1804(class_332 var1, float var2) {
      this.m1115(var1, var2, false);
   }

   public void m1115(class_332 var1, float var2, boolean var3) {
      float var4 = this.m2886();
      var1.method_51448().pushMatrix();
      var1.method_51448().translate(this.m0058(), this.m2459());
      var1.method_51448().scale(var4, var4);
      float var5 = var3 ? 1.0F : this.f0490.m2298();
      C1039.m2397(var5);
      this.m1208(var1, var2, var3);
      C1039.m0792();
      var1.method_51448().popMatrix();
   }

   protected abstract void m1208(class_332 var1, float var2, boolean var3);

   protected static void m1758(class_332 var0, float var1, float var2, float var3, float var4) {
      C1039.m0323(var0, var1, var2 + 1.5F, var3, var4, 6.0F, 7.0F, 1426063360);
      C1039.m2876(var0, var1, var2, var3, var4, 6.0F, -401403114);
      C1039.m3055(var0, var1, var2, var3, var4, 6.0F, 0.8F, 385875967);
   }

   protected static float m1243(class_332 var0, C0574 var1, String var2, float var3, float var4, float var5) {
      int var6 = Events.m1148().m0222();
      C1039.m2876(var0, var3 + 5.0F, var4 + 4.0F, 12.0F, 12.0F, 3.5F, C0067.m2644(var6, 48));
      C1039.m3243(var0, var1, var3 + 7.5F, var4 + 6.5F, 7.0F, var6);
      C1039.m0299(var0, var2, var3 + 21.0F, var4 + 10.0F, 7.2F, -1, true);
      C1039.m2876(var0, var3 + 5.0F, var4 + 19.5F, var5 - 10.0F, 0.7F, 0.0F, 352321535);
      return 21.0F;
   }

   static {
      f2435 = f2277[0];
      f6305 = f2277[1];
      f1678 = f2277[2];
      f2015 = new String[]{f2435, f6305, f1678};
      f0070 = f2015[0];
      f6651 = f2015[1];
      f5159 = f2015[2];
   }

   // $FF: synthetic method
   private static int m1259(int var0) {
      return var0 ^ -79794551;
   }

   // $FF: synthetic method
   private static int m1813(int var0) {
      return var0 ^ -135338637;
   }
}
