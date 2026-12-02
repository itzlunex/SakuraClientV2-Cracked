package com.sakura.screens;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_332;

abstract class C0049 {
   float neVcMxRDyBp4GpDxaTXJSGNP;
   float Gr54tWZ2NZbdxc;
   float uCvSxKeuDJSnSyjHGKEQ;
   float syfiYHHnosmbQiShDeNWEZj6;
   final List f1973;
   final C0049 f2813;
   // $FF: synthetic field
   final C0239 f4713;

   private C0049(C0239 var1) {
      this.f4713 = var1;
      this.f1973 = new ArrayList();
      this.f2813 = this.f4713.f2539;
   }

   abstract void m1906(class_332 var1);

   void m2566(float var1, float var2, float var3, float var4) {
      this.neVcMxRDyBp4GpDxaTXJSGNP = var1;
      this.Gr54tWZ2NZbdxc = var2;
      this.uCvSxKeuDJSnSyjHGKEQ = var3;
      this.syfiYHHnosmbQiShDeNWEZj6 = var4;
   }

   boolean m2180(float var1, float var2) {
      return var1 >= this.neVcMxRDyBp4GpDxaTXJSGNP && var1 < this.neVcMxRDyBp4GpDxaTXJSGNP + this.uCvSxKeuDJSnSyjHGKEQ && var2 >= this.Gr54tWZ2NZbdxc && var2 < this.Gr54tWZ2NZbdxc + this.syfiYHHnosmbQiShDeNWEZj6;
   }
}
