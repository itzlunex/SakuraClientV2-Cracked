package com.sakura.render;

final class C0649 {
   private C0649() {
   }

   static int m0399(int var0, float var1) {
      return Math.round((float)(var0 >>> 24) * var1) << 24 | var0 & 16777215;
   }
}
