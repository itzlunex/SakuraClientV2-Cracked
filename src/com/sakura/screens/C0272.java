package com.sakura.screens;

import com.sakura.worldutil.C0138;

final class C0272 {
   final C0138 f0392;
   float CKFUueeG2t6ym3Uyy;
   float chAkoumzN6vr7Ei;
   float xekcngb4YhBGWJiBgGdN;
   // $FF: synthetic field
   final C0239 f3777;

   private C0272(C0239 var1) {
      this.f3777 = var1;
      this.f0392 = new C0138(0.0F, 16.0F);
   }

   float m2568() {
      this.CKFUueeG2t6ym3Uyy = Math.max(0.0F, Math.min(Math.max(0.0F, this.chAkoumzN6vr7Ei - this.xekcngb4YhBGWJiBgGdN), this.CKFUueeG2t6ym3Uyy));
      return this.f3777.m2684(this.f0392, this.CKFUueeG2t6ym3Uyy);
   }

   void m3171() {
      this.CKFUueeG2t6ym3Uyy = 0.0F;
      this.f0392.m1337(0.0F);
   }

   void m1538(float var1, float var2) {
      if (var1 < this.CKFUueeG2t6ym3Uyy) {
         this.CKFUueeG2t6ym3Uyy = var1;
      } else if (var2 > this.CKFUueeG2t6ym3Uyy + this.xekcngb4YhBGWJiBgGdN) {
         this.CKFUueeG2t6ym3Uyy = var2 - this.xekcngb4YhBGWJiBgGdN;
      }

   }
}
