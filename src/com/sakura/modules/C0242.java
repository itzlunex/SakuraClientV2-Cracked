package com.sakura.modules;

import com.sakura.internal.C0059;
import com.sakura.render.C0574;

public abstract class C0242 extends C0985 {
   private static final C0418 f7671;
   // $FF: synthetic field
   private static final String[] f6412;
   // $FF: synthetic field
   private static final String f6604;
   // $FF: synthetic field
   private static final int f2282 = 172792730;
   // $FF: synthetic field
   private static final int f7176 = 1585187516;
   // $FF: synthetic field
   private static final int f6067 = 805002707;
   // $FF: synthetic field
   private static final String[] f0502 = C0059.m0172("Qu8NMih6i/9f7nY4XyqHxxMLCB20UYcQz59hs+AnyaJyJIxVA/jVcm4b");
   // $FF: synthetic field
   private static final String f1723;

   protected C0242(String var1, String var2, C0574 var3) {
      super(var1, var2, f7671, var3);
   }

   private static C0418 m2498() {
      try {
         return C0418.valueOf(f6604);
      } catch (IllegalArgumentException var1) {
         return C0418.e;
      }
   }

   static {
      f1723 = f0502[0];
      f6412 = new String[]{f1723};
      f6604 = f6412[0];
      f7671 = m2498();
   }

   // $FF: synthetic method
   private static int m3104(int var0) {
      return var0 ^ 1363072504;
   }

   // $FF: synthetic method
   private static int m2100(int var0) {
      return var0 ^ 1953703231;
   }

   // $FF: synthetic method
   private static int m1542(int var0) {
      return var0 ^ -1599828202;
   }
}
